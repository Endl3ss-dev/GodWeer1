package glear.modules.impl.movement;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

/**
 * AutoSprint — автономный модуль движения без зависимости от ClickGUI и менеджера модулей.
 *
 * <p>Сейчас модуль сам регистрирует клиентский тик в {@link #init()} и читает клавиши
 * напрямую из {@code Minecraft.options}. Когда появится ClickGUI/ModuleManager,
 * достаточно будет перенести вызов {@code init()} (или {@link #tick(Minecraft)})
 * в обычную регистрацию модуля — публичные геттеры/сеттеры для настроек уже готовы.
 *
 * <p>Реализация нарочно держит зажатой клавишу спринта ({@code keySprint}), а не вызывает
 * {@code player.setSprinting(true)}: тогда ванильная логика сама решает, можно ли спринтовать
 * (голод, слепота, использование предмета, крауч, столкновение и т.п.), и модуль не даёт
 * рывков скорости между тиками.</p>
 */
public final class AutoSprint {

	public enum Mode {
		/** Спринт только при зажатой W (движение вперёд). */
		FORWARD,
		/** Держать спринт при любой зажатой клавише движения WASD (ванильные гейты всё равно решают). */
		ALL_DIRECTIONS
	}

	private static final AutoSprint INSTANCE = new AutoSprint();

	private boolean enabled = true;
	private Mode mode = Mode.FORWARD;
	private boolean registered;
	private boolean sprintKeyForced;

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
			releaseSprintKey(client);
			return;
		}

		boolean shouldSprint = enabled
				&& client.screen == null
				&& !client.player.isSpectator()
				&& !client.player.isPassenger()
				&& isMovementKeyDown(client);

		if (shouldSprint) {
			client.options.keySprint.setDown(true);
			sprintKeyForced = true;
		} else {
			releaseSprintKey(client);
		}
	}

	private boolean isMovementKeyDown(Minecraft client) {
		if (client.options.keyUp.isDown()) {
			return true;
		}
		return mode == Mode.ALL_DIRECTIONS
				&& (client.options.keyDown.isDown()
						|| client.options.keyLeft.isDown()
						|| client.options.keyRight.isDown());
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

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
		if (!enabled) {
			releaseSprintKey(Minecraft.getInstance());
		}
	}

	public void toggle() {
		setEnabled(!enabled);
	}

	public Mode getMode() {
		return mode;
	}

	public void setMode(Mode mode) {
		this.mode = mode == null ? Mode.FORWARD : mode;
	}
}
