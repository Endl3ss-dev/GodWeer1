// glear seam of the LB Scaffold port (transfer plan phase 6): the ModeSetting factory and
// the range sampler used to live on the old glear ScaffoldModule/ScaffoldBridge; both old
// classes are deleted in phase 6, so the helpers move here for ScaffoldClicker/ScaffoldEffects
// and the Kotlin port (sg.ec.movement.scaffold).
package sg.ec.movement;

import java.util.concurrent.ThreadLocalRandom;
import sg.ec.ModeSetting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;

public final class ScaffoldSettings {
   private ScaffoldSettings() {
   }

   /** Old glear ScaffoldModule.choice factory. */
   public static ModeSetting choice(String name, String... labels) {
      SettingOption[] options = new SettingOption[labels.length];
      for (int i = 0; i < labels.length; i++) options[i] = new SettingOption(labels[i]);
      return new ModeSetting(name, options);
   }

   /** Old glear ScaffoldBridge.sample range sampler (plan §5.8). */
   public static int sample(SliderSetting low, SliderSetting high) {
      int min = low.getValue().intValue();
      int max = high.getValue().intValue();
      return max <= min ? min : ThreadLocalRandom.current().nextInt(min, max + 1);
   }
}
