package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

public class CreamyKeysModule extends Module {
   private final ModeSetting keyboardSetting;
   private final ModeSetting mouseSetting;
   private final BooleanSetting allKeysSetting;
   private final BooleanSetting mouseSoundsSetting;
   private final SliderSetting volumeSetting;
   private final SliderSetting amplificationSetting;
   private final EventListener<InputKeyEvent> keyListener;
   private static final String BLUE_ABS_OPTION = new String("Blue ABS");
   private static final String BLUE_ABS_2_OPTION = new String("Blue ABS 2");
   private static final String BLACK_ABS_OPTION = new String("Black ABS");
   private static final String BLACK_PBT_OPTION = new String("Black PBT");
   private static final String BROWN_ABS_OPTION = new String("Brown ABS");
   private static final String BROWN_PBT_OPTION = new String("Brown PBT");
   private static final String RED_ABS_OPTION = new String("Red ABS");
   private static final String MODULE_NAME = new String("CreamyKeys");
   private static final String MODULE_DESCRIPTION = new String("Механические звуки нажатий клавиатуры и мыши");
   private static final String KEYBOARD_LABEL = new String("Клавиатура");
   private static final String MOUSE_LABEL = new String("Мышь");
   private static final String ALL_KEYS_LABEL = new String("Все клавиши");
   private static final String MOUSE_SOUNDS_LABEL = new String("Звуки мыши");
   private static final String VOLUME_LABEL = new String("Громкость");
   private static final float VOLUME_STEP = 0.05F;
   private static final String AMPLIFICATION_LABEL = new String("Усиление");
   private static final float MAX_AMPLIFICATION = 8.0F;
   private static final String SOUND_NAMESPACE = new String("dimasik");
   private static final String BLUE_ABS_LABEL = new String("Blue ABS");
   private static final String BLUE_ABS_PROFILE = new String("cherrymx_blue_abs");
   private static final String BLUE_ABS_2_LABEL = new String("Blue ABS 2");
   private static final String BLUE_ABS_2_PROFILE = new String("cherrymx_blue_abs_2");
   private static final String BLACK_ABS_LABEL = new String("Black ABS");
   private static final String BLACK_ABS_PROFILE = new String("cherrymx_black_abs");
   private static final String BLACK_PBT_LABEL = new String("Black PBT");
   private static final String BLACK_PBT_PROFILE = new String("cherrymx_black_pbt");
   private static final String BROWN_ABS_LABEL = new String("Brown ABS");
   private static final String BROWN_ABS_PROFILE = new String("cherrymx_brown_abs");
   private static final String BROWN_PBT_LABEL = new String("Brown PBT");
   private static final String BROWN_PBT_PROFILE = new String("cherrymx_brown_pbt");
   private static final String RED_ABS_LABEL = new String("Red ABS");
   private static final String RED_ABS_PROFILE = new String("cherrymx_red_abs");
   private static final String FALLBACK_PROFILE = new String("cherrymx_black_pbt");

   private void onInputKey(InputKeyEvent event) {
      if (event.getAction() == 1) {
         int keyCode = event.getKeyCode();
         if (keyCode >= 0 && keyCode <= 7) {
            if (this.mouseSoundsSetting.getValue() && (keyCode == 0 || keyCode == 1)) {
               this.playKeySound(getSoundProfile(this.mouseSetting));
            }
         } else if (this.allKeysSetting.getValue() && keyCode != -1) {
            this.playKeySound(getSoundProfile(this.keyboardSetting));
         }
      }
   }

   private void playKeySound(String profile) {
      if (MC.getSoundManager() != null && profile != null) {
         int sampleIndex = ThreadLocalRandom.current().nextInt(1, 41);
         String sampleSuffix = sampleIndex < 10 ? "0" + sampleIndex : Integer.toString(sampleIndex);
         ResourceLocation soundId = ResourceLocation.fromNamespaceAndPath(SOUND_NAMESPACE, "keyboards." + profile + ".key_" + sampleSuffix);
         float volume = Math.max(0.0F, Math.min(1.0F, this.volumeSetting.getValue()));
         int layers = Math.max(1, Math.round(this.amplificationSetting.getValue()));

         for (int layer = 0; layer < layers; layer++) {
            SimpleSoundInstance sound = new SimpleSoundInstance(
               soundId, SoundSource.MASTER, volume, 1.0F, RandomSource.create(), false, 0, Attenuation.NONE, 0.0, 0.0, 0.0, true
            );
            MC.getSoundManager().play(sound);
         }
      }
   }

   public static boolean isModuleEnabled() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         CreamyKeysModule module = DimasikClient.getInstance().getManagers().getModules().getCreamyKeys();
         return module != null && module.isEnabled();
      } else {
         return false;
      }
   }

   private static String getSoundProfile(ModeSetting setting) {
      if (setting.is(BLUE_ABS_LABEL)) {
         return BLUE_ABS_PROFILE;
      } else if (setting.is(BLUE_ABS_2_LABEL)) {
         return BLUE_ABS_2_PROFILE;
      } else if (setting.is(BLACK_ABS_LABEL)) {
         return BLACK_ABS_PROFILE;
      } else if (setting.is(BLACK_PBT_LABEL)) {
         return BLACK_PBT_PROFILE;
      } else if (setting.is(BROWN_ABS_LABEL)) {
         return BROWN_ABS_PROFILE;
      } else if (setting.is(BROWN_PBT_LABEL)) {
         return BROWN_PBT_PROFILE;
      } else {
         return setting.is(RED_ABS_LABEL) ? RED_ABS_PROFILE : FALLBACK_PROFILE;
      }
   }

   private static SettingOption[] createKeyboardOptions() {
      return new SettingOption[]{
         new SettingOption(BLUE_ABS_OPTION),
         new SettingOption(BLUE_ABS_2_OPTION),
         new SettingOption(BLACK_ABS_OPTION),
         new SettingOption(BLACK_PBT_OPTION),
         new SettingOption(BROWN_ABS_OPTION),
         new SettingOption(BROWN_PBT_OPTION),
         new SettingOption(RED_ABS_OPTION)
      };
   }

   public CreamyKeysModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.keyboardSetting = new ModeSetting(KEYBOARD_LABEL, 3, createKeyboardOptions());
      this.mouseSetting = new ModeSetting(MOUSE_LABEL, 1, createKeyboardOptions());
      this.allKeysSetting = new BooleanSetting(ALL_KEYS_LABEL, true);
      this.mouseSoundsSetting = new BooleanSetting(MOUSE_SOUNDS_LABEL, true);
      this.volumeSetting = new SliderSetting(VOLUME_LABEL, 1.0F, 0.0F, 1.0F).withStep(0.05F);
      this.amplificationSetting = new SliderSetting(AMPLIFICATION_LABEL, 1.0F, 1.0F, 8.0F).withStep(1.0F).withValueType(SliderValueType.INTEGER);
      this.keyListener = this::onInputKey;
      this.addSettings(
         new Setting[]{this.keyboardSetting, this.mouseSetting, this.allKeysSetting, this.mouseSoundsSetting, this.volumeSetting, this.amplificationSetting}
      );
   }
}
