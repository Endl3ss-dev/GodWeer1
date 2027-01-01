package glear.modules.impl.movement;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;

/**
 * AutoSprint — автономный модуль движения без зависимости от ClickGUI и менеджера модулей.
 *
 * <p>Сейчас модуль сам регистрирует клиентский тик в {@link #init()} и читает клавиши
 * напрямую из {@code Minecraft.options}. Когда появится ClickGUI/ModuleManager,
 * достаточно будет перенести вызов {@code init()} (или {@link #tick(Minecraft)})
 * в обычную регистрацию модуля — публичные геттеры/сеттеры для настроек уже готовы.</p>
 *
 * <p>Модуль продуманный: ни в одном режиме он не спринтит при голоде &le; 6 (кроме креатива),
 * пока игрок ест/пьёт/использует предмет, в крауче, под слепотой, на транспорте, на элитрах
 * и в спектаторе — см. {@link #canSprint(Minecraft, LocalPlayer)}.</p>
 */
public final class AutoSprint {

	/** Направление, в котором модуль держит спринт. */
	public enum DirectionMode {
		/** Только вперёд (зажата W). */
		FORWARD_ONLY,
		/**
		 * Во все стороны: спринт стартует от любой клавиши WASD.
		 * Полноценный старт вбок/назад дают режимы {@link KeepSprintMode#SMART} и
		 * {@link KeepSprintMode#FORCE}; в {@link KeepSprintMode#VANILLA} во все стороны
		 * работает только удержание уже начатого спринта, потому что ванильный старт
		 * требует импульса вперёд.
		 */
		ALL_DIRECTIONS
	}

	/** Как именно модуль удерживает спринт (KeepSprint). */
	public enum KeepSprintMode {
		/**
		 * Легитный: держать зажатой ванильную клавишу спринта, пока игрок движется.
		 * Старт, прыжки и сброс — полностью на совести игры, рывков скорости нет.
		 */
		VANILLA,
		/**
		 * Умный: форсировать спринт только там, где игра разрешила бы его начать
		 * (на земле или под водой, по своим проверкам как в ванильном canStartSprinting,
		 * но без условия «импульс вперёд» — поэтому работает во все стороны),
		 * а в воздухе удерживать, если спринт уже идёт (KeepSprint через прыжок).
		 */
		SMART,
		/**
		 * Форсированный: {@code setSprinting(true)} каждый тик, пока игрок движется
		 * и не сработал ни один запрет. Стартует спринт даже в воздухе. Самый агрессивный.
		 */
		FORCE
	}

	private static final AutoSprint INSTANCE = new AutoSprint();

	private boolean enabled = true;
	private DirectionMode directionMode = DirectionMode.ALL_DIRECTIONS;
	private KeepSprintMode keepMode = KeepSprintMode.SMART;
	private boolean registered;
	private boolean sprintKeyForced;
	private boolean sprintForcedByModule;

	private AutoSprint() {
	}

	public static AutoSprint getInstance() {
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
		ClientTickEvents.END_CLIENT_TICK.register(client -> tick(client));
	}

	public void tick(Minecraft client) {
		if (client == null || client.player == null || client.level == null || client.options == null) {
			releaseAll(client);
			return;
		}

		LocalPlayer player = client.player;
		boolean allowed = isMovementKeyDown(client) && canSprint(client, player);
		if (!allowed) {
			releaseAll(client);
			return;
		}

		switch (keepMode) {
			case VANILLA -> {
				releaseForcedSprint(client);
				client.options.keySprint.setDown(true);
				sprintKeyForced = true;
			}
			case SMART -> {
				releaseSprintKey(client);
				if (player.onGround() || player.isUnderWater() || player.isSprinting()) {
					forceSprint(player);
				} else {
					// В воздухе и спринта нет — ванилла его сама выключила, флаг больше не наш.
					sprintForcedByModule = false;
				}
			}
			case FORCE -> {
				releaseSprintKey(client);
				forceSprint(player);
			}
		}
	}

	/**
	 * Жёсткие запреты спринта во всех режимах: открытый экран, спектатор, транспорт,
	 * элитры, крауч, слепота, использование предмета (еда, зелья, лук, щит) и голод &le; 6.
	 * В креативе голод игнорируется, как в самой игре.
	 */
	private boolean canSprint(Minecraft client, LocalPlayer player) {
		if (!enabled || client.screen != null) {
			return false;
		}
		if (GuiMove.getInstance().isSprintSuppressed()) {
			return false;
		}
		if (player.isSpectator() || player.isPassenger() || player.isFallFlying()) {
			return false;
		}
		if (player.isUsingItem() || player.isCrouching()) {
			return false;
		}
		if (player.hasEffect(MobEffects.BLINDNESS)) {
			return false;
		}
		return player.isCreative() || player.getFoodData().getFoodLevel() > 6;
	}

	private boolean isMovementKeyDown(Minecraft client) {
		if (client.options.keyUp.isDown()) {
			return true;
		}
		return directionMode == DirectionMode.ALL_DIRECTIONS
				&& (client.options.keyDown.isDown()
						|| client.options.keyLeft.isDown()
						|| client.options.keyRight.isDown());
	}

	private void forceSprint(LocalPlayer player) {
		player.setSprinting(true);
		sprintForcedByModule = true;
	}

	private void releaseAll(Minecraft client) {
		releaseSprintKey(client);
		releaseForcedSprint(client);
	}

	private void releaseSprintKey(Minecraft client) {
		if (!sprintKeyForced) {
			return;
		}
		sprintKeyForced = false;
		if (client != null && client.options != null) {
			client.options.keySprint.setDown(false);
		}
	}

	private void releaseForcedSprint(Minecraft client) {
		if (!sprintForcedByModule) {
			return;
		}
		sprintForcedByModule = false;
		if (client != null && client.player != null) {
			client.player.setSprinting(false);
		}
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
		if (!enabled) {
			releaseAll(Minecraft.getInstance());
		}
	}

	public void toggle() {
		setEnabled(!enabled);
	}

	public DirectionMode getDirectionMode() {
		return directionMode;
	}

	public void setDirectionMode(DirectionMode directionMode) {
		this.directionMode = directionMode == null ? DirectionMode.FORWARD_ONLY : directionMode;
	}

	public KeepSprintMode getKeepMode() {
		return keepMode;
	}

	public void setKeepMode(KeepSprintMode keepMode) {
		this.keepMode = keepMode == null ? KeepSprintMode.VANILLA : keepMode;
	}
}
