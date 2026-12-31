package sg.ec.combat;

import sg.ec.ModeSetting;
import sg.ec.Setting;
import sg.ec.SettingOption;

/**
 * Click-mode selector ported from sk 26.2 Aura
 * (sk 26.2/src/main/java/net/skycore/client/module/combat/AuraClicks.java):
 * {@code 1.12} keeps the vanilla cooldown cadence, {@code 1.8} enables the retained
 * NoDelay burst clock (see {@link AuraBurst}).
 *
 * <p>The setting is named "Режим атак" instead of the skycore "Click mode" translation
 * "Режим кликов" on purpose: "Режим кликов" is the separate human-click imitation mode
 * ({@link AuraHumanClicks}) that only applies while this selector is on {@code 1.8}.
 */
final class AuraClicks {
   static final String NORMAL_MODE = "1.12";
   static final String BURST_MODE = "1.8";

   final ModeSetting mode = new ModeSetting("Режим атак",
      new SettingOption(NORMAL_MODE), new SettingOption(BURST_MODE));
   final Setting<?>[] settings = {mode};

   boolean usesBurst() {
      return mode.is(BURST_MODE);
   }
}
