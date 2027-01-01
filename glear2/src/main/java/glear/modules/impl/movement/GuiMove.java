package glear.modules.impl.movement;

import com.mojang.blaze3d.platform.InputConstants;
import glear.mixins.accessor.KeyMappingAccessor;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.world.inventory.ClickType;

/**
 * GuiMove — свободное перемещение в GUI. Порт модуля из клиента glear (26.2) на 1.21.4.
 *
 * <p>Ядро: пока открыт экран (инвентарь/контейнер), пробрасываем физические клавиши движения
 * в KeyMapping каждый тик — ванильный KeyboardInput читает их как обычно, и игрок ходит
 * с открытым инвентарём. Исключения как в исходнике: чат, таблички и сфокусированный EditBox
 * клавиши не трогают (в EditBox движение наоборот глушится, чтобы не ломать ввод текста).</p>
 *
 * <p>Настройки (все из исходного модуля):</p>
 * <ul>
 *   <li>{@code bypass} («Обход»): Никакой / Grim / Grim2. Grim2 включает очередь кликов по
 *       контейнеру с остановкой движения (см. {@link InventoryMoveController}) и игнорирует
 *       серверное закрытие контейнера 0. В исходнике все проверки обхода внутри GuiMove идут
 *       по Grim2; Grim дополнительно только подавляет спринт в GUI (см. {@link #isSprintSuppressed()}).</li>
 *   <li>{@code swapMode} («Режим свапов»): Рейджовый / Легитный (по умолчанию).</li>
 *   <li>{@code stopTicks} («Тики остановки», 0–20, по умолчанию 1) — пауза перед флешем кликов;
 *       видна/применима только в легитном режиме свапов, в рейджовом всегда 2 тика.</li>
 * </ul>
 *
 * <p>Автономный модуль без менеджера: сам подписывается на клиентский тик в {@link #init()}.
 * Внешним системам (как InventoryActionPause/макросы в исходнике) доступны
 * {@link #setExternallyPaused(boolean)} и {@link #addBlocker(Object)}/{@link #removeBlocker(Object)}:
 * пока модуль «заблокирован», он не трогает клавиши движения.</p>
 */
public final class GuiMove {

	/** Режим обхода («Обход»). */
	public enum BypassMode {
		NONE("Никакой"),
		GRIM("Grim"),
		GRIM2("Grim2");

		private final String label;

		BypassMode(String label) {
			this.label = label;
		}

		public String getLabel() {
			return label;
		}
	}

	/** Режим свапов («Режим свапов»). */
	public enum SwapMode {
		RAGE("Рейджовый"),
		LEGIT("Легитный");

		private final String label;

		SwapMode(String label) {
			this.label = label;
		}

		public String getLabel() {
			return label;
		}
	}

	public static final int MIN_STOP_TICKS = 0;
	public static final int MAX_STOP_TICKS = 20;
	public static final int DEFAULT_STOP_TICKS = 1;
	private static final int RAGE_STOP_TICKS = 2;

	private static final GuiMove INSTANCE = new GuiMove();

	private boolean enabled = true;
	private BypassMode bypassMode = BypassMode.NONE;
	private SwapMode swapMode = SwapMode.LEGIT;
	private int stopTicks = DEFAULT_STOP_TICKS;
	private boolean externallyPaused;
	private boolean registered;

	private final Set<Object> blockers = Collections.newSetFromMap(new IdentityHashMap<>());
	private final InventoryMoveController controller = new InventoryMoveController();

	private GuiMove() {
	}

	public static GuiMove getInstance() {
		return INSTANCE;
	}

	/** Подписывает модуль на клиентский тик. Вызывать один раз при инициализации клиента. */
	public static void init() {
		getInstance().register();
	}

	private void register() {
		if (registered) {
			return;
		}
		registered = true;
		ClientTickEvents.START_CLIENT_TICK.register(client -> onClientTick(client));
	}

	public void onClientTick(Minecraft client) {
		if (!enabled || client == null) {
			return;
		}

		controller.tick(bypassMode == BypassMode.GRIM2, swapMode == SwapMode.LEGIT ? stopTicks : RAGE_STOP_TICKS);

		if (client.player == null || client.level == null || client.options == null) {
			return;
		}

		Screen screen = client.screen;
		KeyMapping[] movementKeys = {client.options.keyUp, client.options.keyDown, client.options.keyLeft,
				client.options.keyRight, client.options.keyJump};

		if (screen != null && screen.getFocused() instanceof EditBox editBox && editBox.isFocused()) {
			for (KeyMapping key : movementKeys) {
				key.setDown(false);
			}
		} else if (!isMovementBlocked()
				&& !(screen instanceof ChatScreen)
				&& !(screen instanceof AbstractSignEditScreen)) {
			long window = client.getWindow().getWindow();
			for (KeyMapping key : movementKeys) {
				key.setDown(InputConstants.isKeyDown(window, ((KeyMappingAccessor) key).glear$key().getValue()));
			}
		}
	}

	/** Движение сейчас заблокировано извне или контроллером остановки — клавиши не трогаем. */
	public boolean isMovementBlocked() {
		return externallyPaused || !blockers.isEmpty() || controller.isStopping();
	}

	public boolean isStopping() {
		return enabled && controller.isStopping();
	}

	/** Спринт надо подавлять: идёт остановка контроллера или режим Grim при открытом экране. */
	public boolean isSprintSuppressed() {
		if (!enabled) {
			return false;
		}
		if (controller.isStopping()) {
			return true;
		}
		Minecraft client = Minecraft.getInstance();
		return bypassMode == BypassMode.GRIM && client != null && client.screen != null;
	}

	/** Миксин Connection (send): true — пакет надо отменить (клик встал в очередь контроллера). */
	public boolean handlePacketSend(Packet<?> packet) {
		if (!enabled) {
			return false;
		}
		if (controller.consumeSilent(packet)) {
			return false;
		}
		if (packet instanceof ServerboundContainerClickPacket click
				&& (bypassMode == BypassMode.GRIM2 || controller.isActive())) {
			return controller.queueClickPacket(click);
		}
		return false;
	}

	/** Миксин Connection (receive): true — пакет надо отменить (серверное закрытие контейнера 0 в Grim2). */
	public boolean shouldCancelPacketReceive(Packet<?> packet) {
		return enabled
				&& bypassMode == BypassMode.GRIM2
				&& packet instanceof ClientboundContainerClosePacket close
				&& close.getContainerId() == 0;
	}

	/** Миксин MultiPlayerGameMode: true — ванильную обработку клика надо отменить. */
	public boolean shouldCancelContainerInput(int button, ClickType type) {
		return enabled
				&& (bypassMode == BypassMode.GRIM2 || controller.isActive())
				&& controller.shouldCancelContainerInput(button, type);
	}

	/** Миксин AbstractContainerScreen.onClose: true — закрытие отменить, контроллер разберётся сам. */
	public boolean tryBeginStopOnClose() {
		return enabled
				&& (bypassMode == BypassMode.GRIM2 || controller.isActive())
				&& controller.tryBeginStopOnClose(bypassMode == BypassMode.GRIM2);
	}

	public void setExternallyPaused(boolean externallyPaused) {
		this.externallyPaused = externallyPaused;
	}

	public boolean isExternallyPaused() {
		return externallyPaused;
	}

	public void addBlocker(Object blocker) {
		if (blocker != null) {
			blockers.add(blocker);
		}
	}

	public void removeBlocker(Object blocker) {
		if (blocker != null) {
			blockers.remove(blocker);
		}
	}

	public InventoryMoveController getController() {
		return controller;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
		if (!enabled) {
			controller.flushAndReset();
		}
	}

	public void toggle() {
		setEnabled(!enabled);
	}

	public BypassMode getBypassMode() {
		return bypassMode;
	}

	public void setBypassMode(BypassMode bypassMode) {
		this.bypassMode = bypassMode == null ? BypassMode.NONE : bypassMode;
	}

	public SwapMode getSwapMode() {
		return swapMode;
	}

	public void setSwapMode(SwapMode swapMode) {
		this.swapMode = swapMode == null ? SwapMode.LEGIT : swapMode;
	}

	public int getStopTicks() {
		return stopTicks;
	}

	public void setStopTicks(int stopTicks) {
		this.stopTicks = Math.max(MIN_STOP_TICKS, Math.min(MAX_STOP_TICKS, stopTicks));
	}
}
