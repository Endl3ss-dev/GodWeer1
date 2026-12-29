package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

public class ClientSoundsModule extends Module {
   private final ModeSetting soundModeSetting;
   private final BooleanSetting keyboardSoundSetting;
   private final SliderSetting keyboardVolumeSetting;
   private final BooleanSetting clickGuiSoundsSetting;
   private final SliderSetting clickGuiVolumeSetting;
   private final RandomSource random;
   private long lastThrottledUiSoundNanos;
   private final List<SoundInstance> activeUiSounds;
   private static final String MODULE_NAME = new String("ClientSounds");
   private static final String MODULE_DESCRIPTION = new String("Звуки модулей, клавиатуры и ClickGui");
   private static final String SOUND_MODE_LABEL = new String("Мод звука");
   private static final String FIRST_MODE_OPTION = new String("Первый");
   private static final String SECOND_MODE_OPTION = new String("Второй");
   private static final String THIRD_MODE_OPTION = new String("Третий");
   private static final String FOURTH_MODE_OPTION = new String("Четвёртый");
   private static final String KEYBOARD_SOUND_LABEL = new String("Звук клавиатуры");
   private static final String KEYBOARD_VOLUME_LABEL = new String("Громкость клавиатуры");
   private static SoundInstance lastToggleSound;
   private static final float DEFAULT_KEYBOARD_VOLUME = 0.35F;
   private static final float KEYBOARD_VOLUME_STEP = 0.05F;
   private static final String CLICK_GUI_SOUNDS_LABEL = new String("Звуки для ClickGui");
   private static final String CLICK_GUI_VOLUME_LABEL = new String("Громкость ClickGui");
   private static final float DEFAULT_CLICK_GUI_VOLUME = 0.35F;
   private static final float CLICK_GUI_VOLUME_STEP = 0.05F;
   private static final float DEFAULT_PITCH_POSITION = 0.5F;
   private static final float TAB_PITCH_BASE = 0.97F;
   private static final float TAB_PITCH_RANGE = 0.08F;
   private static final float THEME_PITCH_BASE = 0.95F;
   private static final float THEME_PITCH_RANGE = 0.14F;
   private static final float MODE_PITCH_BASE = 0.95F;
   private static final float MODE_PITCH_RANGE = 0.15F;
   private static final float SLIDER_PITCH_BASE = 0.9F;
   private static final float SLIDER_PITCH_RANGE = 0.35F;
   private static final float SLIDER_RELEASE_PITCH = 1.25F;
   private static final float UI_VOLUME_NORMALIZATION = 0.35F;
   private static final String SECOND_MODE_SELECTION = new String("Второй");
   private static final String THIRD_MODE_SELECTION = new String("Третий");
   private static final String FOURTH_MODE_SELECTION = new String("Четвёртый");
   private static final float TOGGLE_VOLUME = 44.0F;
   private static final String FIRST_ENABLE_NAMESPACE = new String("dimasik");
   private static final String FIRST_ENABLE_PATH = new String("module_enable");
   private static final String FIRST_DISABLE_NAMESPACE = new String("dimasik");
   private static final String FIRST_DISABLE_PATH = new String("module_disable");
   private static final String SECOND_ENABLE_NAMESPACE = new String("dimasik");
   private static final String SECOND_ENABLE_PATH = new String("module_enable1");
   private static final String SECOND_DISABLE_NAMESPACE = new String("dimasik");
   private static final String SECOND_DISABLE_PATH = new String("module_disable1");
   private static final String THIRD_ENABLE_NAMESPACE = new String("dimasik");
   private static final String THIRD_ENABLE_PATH = new String("module_enable2");
   private static final String THIRD_DISABLE_NAMESPACE = new String("dimasik");
   private static final String THIRD_DISABLE_PATH = new String("module_disable2");
   private static final String FOURTH_ENABLE_NAMESPACE = new String("dimasik");
   private static final String FOURTH_ENABLE_PATH = new String("module_enable3");
   private static final String FOURTH_DISABLE_NAMESPACE = new String("dimasik");
   private static final String FOURTH_DISABLE_PATH = new String("module_disable3");
   private static final String KEYBOARD_NAMESPACE = new String("dimasik");
   private static final String KEYBOARD_PATH = new String("keyboard_typing");
   private static final SoundEvent FIRST_ENABLE_SOUND = SoundEvent.createVariableRangeEvent(
      ResourceLocation.fromNamespaceAndPath(FIRST_ENABLE_NAMESPACE, FIRST_ENABLE_PATH)
   );
   private static final SoundEvent FIRST_DISABLE_SOUND = SoundEvent.createVariableRangeEvent(
      ResourceLocation.fromNamespaceAndPath(FIRST_DISABLE_NAMESPACE, FIRST_DISABLE_PATH)
   );
   private static final SoundEvent SECOND_ENABLE_SOUND = SoundEvent.createVariableRangeEvent(
      ResourceLocation.fromNamespaceAndPath(SECOND_ENABLE_NAMESPACE, SECOND_ENABLE_PATH)
   );
   private static final SoundEvent SECOND_DISABLE_SOUND = SoundEvent.createVariableRangeEvent(
      ResourceLocation.fromNamespaceAndPath(SECOND_DISABLE_NAMESPACE, SECOND_DISABLE_PATH)
   );
   private static final SoundEvent THIRD_ENABLE_SOUND = SoundEvent.createVariableRangeEvent(
      ResourceLocation.fromNamespaceAndPath(THIRD_ENABLE_NAMESPACE, THIRD_ENABLE_PATH)
   );
   private static final SoundEvent THIRD_DISABLE_SOUND = SoundEvent.createVariableRangeEvent(
      ResourceLocation.fromNamespaceAndPath(THIRD_DISABLE_NAMESPACE, THIRD_DISABLE_PATH)
   );
   private static final SoundEvent FOURTH_ENABLE_SOUND = SoundEvent.createVariableRangeEvent(
      ResourceLocation.fromNamespaceAndPath(FOURTH_ENABLE_NAMESPACE, FOURTH_ENABLE_PATH)
   );
   private static final SoundEvent FOURTH_DISABLE_SOUND = SoundEvent.createVariableRangeEvent(
      ResourceLocation.fromNamespaceAndPath(FOURTH_DISABLE_NAMESPACE, FOURTH_DISABLE_PATH)
   );
   private static final SoundEvent KEYBOARD_SOUND = SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(KEYBOARD_NAMESPACE, KEYBOARD_PATH));

   @Override
   public void onDisable() {
      this.activeUiSounds.forEach(MC.getSoundManager()::stop);
      this.activeUiSounds.clear();
      this.lastThrottledUiSoundNanos = 0L;
   }

   public static void playToggleSound(boolean enabled) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         ClientSoundsModule module = DimasikClient.getInstance().getManagers().getModules().getClientSounds();
         if (module != null && module.isEnabled() && MC.getSoundManager() != null) {
            if (lastToggleSound != null) {
               MC.getSoundManager().stop(lastToggleSound);
            }

            SoundEvent event;
            if (module.soundModeSetting.is(SECOND_MODE_SELECTION)) {
               event = enabled ? SECOND_ENABLE_SOUND : SECOND_DISABLE_SOUND;
            } else if (module.soundModeSetting.is(THIRD_MODE_SELECTION)) {
               event = enabled ? THIRD_ENABLE_SOUND : THIRD_DISABLE_SOUND;
            } else if (module.soundModeSetting.is(FOURTH_MODE_SELECTION)) {
               event = enabled ? FOURTH_ENABLE_SOUND : FOURTH_DISABLE_SOUND;
            } else {
               event = enabled ? FIRST_ENABLE_SOUND : FIRST_DISABLE_SOUND;
            }

            lastToggleSound = new SimpleSoundInstance(
               event.location(), SoundSource.MASTER, 44.0F, 1.0F, RandomSource.create(), false, 0, Attenuation.NONE, 0.0, 0.0, 0.0, true
            );
            MC.getSoundManager().play(lastToggleSound);
         }
      }
   }

   public ClientSoundsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.soundModeSetting = new ModeSetting(
         SOUND_MODE_LABEL,
         new SettingOption(FIRST_MODE_OPTION),
         new SettingOption(SECOND_MODE_OPTION),
         new SettingOption(THIRD_MODE_OPTION),
         new SettingOption(FOURTH_MODE_OPTION)
      );
      this.keyboardSoundSetting = new BooleanSetting(KEYBOARD_SOUND_LABEL, true);
      this.keyboardVolumeSetting = new SliderSetting(KEYBOARD_VOLUME_LABEL, 0.35F, 0.0F, 1.0F).withStep(0.05F).visibleWhen(this.keyboardSoundSetting::getValue);
      this.clickGuiSoundsSetting = new BooleanSetting(CLICK_GUI_SOUNDS_LABEL, false);
      this.clickGuiVolumeSetting = new SliderSetting(CLICK_GUI_VOLUME_LABEL, 0.35F, 0.0F, 1.0F)
         .withStep(0.05F)
         .visibleWhen(this.clickGuiSoundsSetting::getValue);
      this.random = RandomSource.create();
      this.activeUiSounds = new ArrayList<>();
      this.addSettings(
         new Setting[]{this.soundModeSetting, this.keyboardSoundSetting, this.keyboardVolumeSetting, this.clickGuiSoundsSetting, this.clickGuiVolumeSetting}
      );
   }

   public static void playUiSound(ClientSoundsModule.UiSound event, float position) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         ClientSoundsModule module = DimasikClient.getInstance().getManagers().getModules().getClientSounds();
         if (module != null
            && module.isEnabled()
            && module.clickGuiSoundsSetting.getValue()
            && !(module.clickGuiVolumeSetting.getValue() <= 0.0F)
            && (MC.screen instanceof GuiViewportContext || event == ClientSoundsModule.UiSound.OPEN)) {
            long nowNanos = System.nanoTime();
            if (event.cooldownNanos > 0L) {
               if (nowNanos - module.lastThrottledUiSoundNanos < event.cooldownNanos) {
                  return;
               }

               module.lastThrottledUiSoundNanos = nowNanos;
            }

            float normalizedPosition = Math.clamp(position, 0.0F, 1.0F);

            float pitch = switch (event) {
               case TAB -> 0.97F + 0.08F * normalizedPosition;
               case THEME -> 0.95F + 0.14F * normalizedPosition;
               default -> 1.0F;
               case MODE -> 0.95F + 0.15F * normalizedPosition;
               case SLIDER, COLOR -> 0.9F + 0.35F * normalizedPosition;
               case SLIDER_RELEASE -> 1.25F;
            };
            SoundManager soundManager = MC.getSoundManager();
            module.activeUiSounds.removeIf(candidateSound -> !soundManager.isActive(candidateSound));
            SimpleSoundInstance sound = new SimpleSoundInstance(
               event.soundId,
               SoundSource.MASTER,
               event.baseVolume * module.clickGuiVolumeSetting.getValue() / 0.35F,
               pitch,
               module.random,
               false,
               0,
               Attenuation.NONE,
               0.0,
               0.0,
               0.0,
               true
            );
            soundManager.play(sound);
            module.activeUiSounds.add(sound);
         }
      }
   }

   public static void playUiSound(ClientSoundsModule.UiSound event) {
      playUiSound(event, 0.5F);
   }

   public static void playKeyboardSound() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         ClientSoundsModule module = DimasikClient.getInstance().getManagers().getModules().getClientSounds();
         if (module != null
            && module.isEnabled()
            && module.keyboardSoundSetting.getValue()
            && !CreamyKeysModule.isModuleEnabled()
            && MC.getSoundManager() != null) {
            SimpleSoundInstance sound = new SimpleSoundInstance(
               KEYBOARD_SOUND.location(),
               SoundSource.MASTER,
               module.keyboardVolumeSetting.getValue(),
               1.0F,
               RandomSource.create(),
               false,
               0,
               Attenuation.NONE,
               0.0,
               0.0,
               0.0,
               true
            );
            MC.getSoundManager().play(sound);
         }
      }
   }

   public static enum UiSound {
      OPEN("gui_open", 0.45F),
      CLOSE("gui_close", 0.45F),
      EDITOR("gui_anime", 0.4F),
      TAB("gui_category", 0.45F),
      THEME("gui_theme", 0.45F),
      SETTINGS_OPEN("gui_module_open", 0.45F),
      SETTINGS_CLOSE("gui_module_close", 0.45F),
      CHECKBOX_ON("gui_boolean_enable", 0.4F),
      CHECKBOX_OFF("gui_boolean_disable", 0.4F),
      MULTI_ON("gui_boolean2_enable", 0.4F),
      MULTI_OFF("gui_boolean2_disable", 0.4F),
      MODE("gui_mode_multi", 0.45F),
      BUTTON("gui_open_button", 0.4F),
      SLIDER_GRAB("gui_click", 0.35F),
      SLIDER("gui_slider", 0.35F, 22),
      SLIDER_RELEASE("gui_slider", 0.3F),
      COLOR("gui_slider", 0.3F, 28),
      PICKER_OPEN("gui_multi_open", 0.4F),
      PICKER_CLOSE("gui_multi_close", 0.4F),
      BIND_START("gui_binding", 0.45F),
      BIND_SET("gui_bind", 0.4F),
      BIND_RESET("gui_clear", 0.4F),
      SCROLL("gui_scroll", 0.35F, 55);

      private final ResourceLocation soundId;
      private final float baseVolume;
      private final long cooldownNanos;

      private UiSound(String path, float baseVolume) {
         this(path, baseVolume, 0);
      }

      private UiSound(String path, float baseVolume, int cooldownMillis) {
         this.soundId = ResourceLocation.fromNamespaceAndPath("dimasik", "clickgui." + path);
         this.baseVolume = baseVolume;
         this.cooldownNanos = (long)cooldownMillis * 1000000L;
      }
   }
}
