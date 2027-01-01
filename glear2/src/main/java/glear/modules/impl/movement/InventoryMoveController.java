package glear.modules.impl.movement;

import com.mojang.blaze3d.platform.InputConstants;
import glear.mixins.accessor.KeyMappingAccessor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractCommandBlockEditScreen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.gui.screens.inventory.StructureBlockEditScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;

/**
 * Контроллер остановки движения для {@link GuiMove} — порт InventoryMoveController из клиента glear.
 *
 * <p>Когда в открытом контейнере приходит клик по инвентарю во время движения, клик нельзя сразу
 * отправлять на сервер (античиты уровня Grim палят движение в GUI). Контроллер ставит движение на
 * паузу (фазы STOPPING → WAIT_STOP → RESUME: клавиши и спринт сброшены), дожидается тиков
 * остановки, молча отправляет накопленные клики, форсит PICKUP_ALL и синтетически закрывает
 * контейнер. Адаптации под 1.21.4: {@code ClickType} вместо ContainerInput 26.2, без бот-контекстов,
 * а начало остановки не закрывает экран через setScreen(null) — в 1.21.4 это отправило бы пакет
 * закрытия контейнера раньше отправки кликов; закрытие происходит синтетически после флеша.</p>
 */
public final class InventoryMoveController {

	private static final Set<Packet<?>> SILENT_PACKETS = Collections.newSetFromMap(new IdentityHashMap<>());

	private final List<ServerboundContainerClickPacket> queuedClicks = new ArrayList<>();

	private PausePhase phase = PausePhase.READY;
	private LocalPlayer capturedPlayer;
	private ClientLevel capturedLevel;
	private ClientPacketListener capturedConnection;
	private AbstractContainerMenu capturedMenu;
	private int capturedContainerId;
	private int stopTicks;
	private int resumeTicks;
	private boolean stopped;
	private boolean sending;

	public boolean isStopping() {
		return stopped;
	}

	public boolean isActive() {
		return phase != PausePhase.READY || !queuedClicks.isEmpty();
	}

	public boolean isSending() {
		return sending;
	}

	/** Пакет уходит «молча» (наш флеш) — миксин Connection не должен пытаться его перехватить. */
	public static boolean consumeSilent(Packet<?> packet) {
		return SILENT_PACKETS.remove(packet);
	}

	public static void sendSilently(Packet<?> packet) {
		Minecraft client = Minecraft.getInstance();
		if (client == null || client.getConnection() == null) {
			return;
		}
		SILENT_PACKETS.add(packet);
		client.getConnection().send(packet);
	}

	/** Ставит клик по контейнеру в очередь вместо немедленной отправки; true — отправку надо отменить. */
	public boolean queueClickPacket(ServerboundContainerClickPacket packet) {
		Minecraft client = Minecraft.getInstance();
		if (sending || client.player == null || !isEligibleGui(client)) {
			return false;
		}
		if (queuedClicks.isEmpty() && !hasMovementInput(client.player)) {
			return false;
		}
		captureContext(client);
		if (isValidContext(client) && capturedMenu == client.player.containerMenu) {
			queuedClicks.add(packet);
			return true;
		}
		resetAll(client);
		return false;
	}

	/** Надо ли отменять ванильный handleInventoryMouseClick (клик уйдёт через очередь контроллера). */
	public boolean shouldCancelContainerInput(int button, ClickType type) {
		Minecraft client = Minecraft.getInstance();
		return !sending
				&& client.player != null
				&& isEligibleGui(client)
				&& (!queuedClicks.isEmpty() || hasMovementInput(client.player))
				&& (button == 1 && type != ClickType.SWAP && type != ClickType.THROW
						|| type == ClickType.PICKUP_ALL);
	}

	/**
	 * Попытка начать остановку при закрытии экрана контейнера (аналог method_38 в исходнике).
	 * true — закрытие экрана надо отменить, контроллер сам закроет контейнер после флеша.
	 */
	public boolean tryBeginStopOnClose(boolean grim2) {
		Minecraft client = Minecraft.getInstance();
		if (sending || client.player == null || !isEligibleGui(client)) {
			return false;
		}
		if (phase == PausePhase.READY) {
			if ((!grim2 || !hasMovementInput(client.player)) && queuedClicks.isEmpty()) {
				return false;
			}
			captureContext(client);
			phase = PausePhase.STOPPING;
		}
		return true;
	}

	/** Тик контроллера: двигает фазы остановки. Вызывается из тика модуля каждый клиентский тик. */
	public void tick(boolean grim2, int stopTicksSetting) {
		Minecraft client = Minecraft.getInstance();
		if (client.player == null || !isValidContext(client)) {
			resetAll(client);
			return;
		}
		if (isActive() && capturedMenu != client.player.containerMenu) {
			resetAll(client);
			return;
		}
		if (!grim2 && !queuedClicks.isEmpty() && phase == PausePhase.READY) {
			phase = PausePhase.STOPPING;
		}

		switch (phase) {
			case STOPPING -> {
				stopMovement(client);
				stopTicks = Math.max(0, stopTicksSetting);
				phase = PausePhase.WAIT_STOP;
			}
			case WAIT_STOP -> {
				stopMovement(client);
				if (!hasMovementInput(client.player)) {
					if (!queuedClicks.isEmpty()) {
						flushQueuedClicks(client);
					}
					resumeTicks = 0;
					phase = PausePhase.RESUME;
					if (resumeTicks >= stopTicks) {
						closeContainerSynthetic(client);
					}
				}
			}
			case RESUME -> {
				stopMovement(client);
				resumeTicks++;
				if (!hasMovementInput(client.player) && resumeTicks >= stopTicks) {
					closeContainerSynthetic(client);
				}
			}
			default -> {
			}
		}
	}

	/** Вызывается при выключении модуля: доотправить накопленные клики и сбросить состояние. */
	public void flushAndReset() {
		Minecraft client = Minecraft.getInstance();
		if (isValidContext(client) && client.player != null
				&& capturedMenu == client.player.containerMenu && !queuedClicks.isEmpty()) {
			stopMovement(client);
			flushQueuedClicks(client);
		}
		resetAll(client);
	}

	private void captureContext(Minecraft client) {
		if (!isActive()) {
			capturedPlayer = client.player;
			capturedLevel = client.level;
			capturedConnection = client.getConnection();
			capturedMenu = client.player.containerMenu;
			capturedContainerId = client.player.containerMenu.containerId;
		}
	}

	private boolean isValidContext(Minecraft client) {
		return capturedPlayer == client.player
				&& capturedLevel == client.level
				&& capturedConnection == client.getConnection();
	}

	private boolean isEligibleGui(Minecraft client) {
		Screen screen = client.screen;
		return screen != null
				&& !(screen instanceof ChatScreen)
				&& !(screen instanceof AbstractSignEditScreen)
				&& !(screen instanceof AnvilScreen)
				&& !(screen instanceof AbstractCommandBlockEditScreen)
				&& !(screen instanceof StructureBlockEditScreen)
				&& !(screen.getFocused() instanceof EditBox editBox && editBox.isFocused());
	}

	private boolean hasMovementInput(LocalPlayer player) {
		return player != null && player.input.getMoveVector().lengthSquared() > 0.0F;
	}

	private void stopMovement(Minecraft client) {
		stopped = true;
		for (KeyMapping key : movementKeys(client, true)) {
			key.setDown(false);
		}
		client.player.setSprinting(false);
	}

	private void flushQueuedClicks(Minecraft client) {
		sending = true;
		try {
			for (ServerboundContainerClickPacket packet : List.copyOf(queuedClicks)) {
				sendSilently(packet);
			}
			queuedClicks.clear();
			if (client.gameMode != null && client.player != null) {
				client.gameMode.handleInventoryMouseClick(capturedContainerId, 0, 0, ClickType.PICKUP_ALL, client.player);
			}
		} finally {
			sending = false;
		}
	}

	private void closeContainerSynthetic(Minecraft client) {
		sending = true;
		try {
			if (client.player != null) {
				client.player.closeContainer();
			}
		} finally {
			sending = false;
			resetAll(client);
		}
	}

	private void resetAll(Minecraft client) {
		if (stopped && isValidContext(client) && client.player != null) {
			long window = client.getWindow().getWindow();
			for (KeyMapping key : movementKeys(client, true)) {
				key.setDown(InputConstants.isKeyDown(window, ((KeyMappingAccessor) key).glear$key().getValue()));
			}
		}
		queuedClicks.clear();
		phase = PausePhase.READY;
		stopped = false;
		sending = false;
		resumeTicks = 0;
		capturedPlayer = null;
		capturedLevel = null;
		capturedConnection = null;
		capturedMenu = null;
	}

	private KeyMapping[] movementKeys(Minecraft client, boolean includeSprint) {
		return includeSprint
				? new KeyMapping[]{client.options.keyUp, client.options.keyDown, client.options.keyLeft,
						client.options.keyRight, client.options.keyJump, client.options.keySprint}
				: new KeyMapping[]{client.options.keyUp, client.options.keyDown, client.options.keyLeft,
						client.options.keyRight, client.options.keyJump};
	}

	private enum PausePhase {
		READY,
		STOPPING,
		WAIT_STOP,
		RESUME
	}
}
