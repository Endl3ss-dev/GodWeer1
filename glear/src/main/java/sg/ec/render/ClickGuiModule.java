package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import net.minecraft.client.gui.screens.Screen;

public class ClickGuiModule extends Module {
   private final ModeSetting guiTypeSetting;
   private final BooleanSetting highlightSetting;
   private final SliderSetting animationSpeedSetting;
   private final BooleanSetting backgroundShaderSetting;
   private static final String MODULE_NAME = new String("ClickGui");
   private static final String MODULE_DESCRIPTION = new String("Главное меню чита");
   private static final String GUI_TYPE_LABEL = new String("Тип GUI");
   private static final String DROPDOWN_OPTION = new String("DropDown");
   private static final String MODULE_BROWSER_OPTION = new String("CS");
   private static final String HIGHLIGHT_LABEL = new String("Блик");
   private static final String ANIMATION_SPEED_LABEL = new String("Скорость анимации");
   private static final float MIN_ANIMATION_SPEED = 0.1F;
   private static final float MAX_ANIMATION_SPEED = 3.0F;
   private static final float ANIMATION_SPEED_STEP = 0.1F;
   private static final String BACKGROUND_SHADER_LABEL = new String("Фоновый шейдер");
   private static final String MODULE_BROWSER_SELECTION = new String("CS");
   private static final String SAVED_INTERFACE_KEY = new String("Interface");
   private static final String INTERFACE_PRESENT_KEY = new String("Interface");
   private static final String INTERFACE_TYPE_KEY = new String("Interface");
   private static final String INTERFACE_VALUE_KEY = new String("Interface");
   private static final String LEGACY_SETTINGS_PRESENT_KEY = new String("Settings");
   private static final String LEGACY_SETTINGS_TYPE_KEY = new String("Settings");
   private static final String LEGACY_SETTINGS_VALUE_KEY = new String("Settings");
   private static final String LEGACY_LANGUAGE_PRESENT_KEY = new String("Язык");
   private static final String ENGLISH_LANGUAGE_VALUE = new String("English");
   private static final String LEGACY_LANGUAGE_VALUE_KEY = new String("Язык");
   private static final float MIN_ANIMATION_SPEED_DIVISOR = 0.1F;
   private static final float ANIMATION_PERIOD_MILLIS = 2000.0F;
   private static final float HIGHLIGHT_OPACITY_SCALE = 0.55F;
   private static final float OPACITY_NORMALIZATION = 255.0F;
   private static final float HIGHLIGHT_OPACITY_EPSILON = 0.001F;
   private static final float GLARE_SOFTNESS = 0.45F;

   public boolean isEnglish() {
      return ClickGuiConfig.isEnglish();
   }

   public SliderSetting getAnimationSpeedSetting() {
      return this.animationSpeedSetting;
   }

   public void drawHighlight(float x, float y, float width, float height, float radius) {
      if (this.isHighlightEnabled()) {
         float opacity = this.getHighlightOpacity();
         if (!(opacity <= 0.001F)) {
            GuiRenderContext.drawGlare(x, y, width, height, this.getHighlightPhase(), opacity, 0.45F, radius);
         }
      }
   }

   @Override
   public void toggle() {
      this.applyLanguage();
      ScriptManager scripts = ScriptManager.getInstance();
      if (scripts == null || !scripts.openScriptClickGui()) {
         MC.gui
            .setScreen(
               (Screen)(this.guiTypeSetting.is(MODULE_BROWSER_SELECTION)
                  ? DimasikClient.getInstance().getGuiScreens().getModuleBrowser()
                  : DimasikClient.getInstance().getGuiScreens().getDropdown())
            );
      }
   }

   public ModeSetting getGuiTypeSetting() {
      return this.guiTypeSetting;
   }

   public float getHighlightPhase() {
      float speed = Math.max(0.1F, this.animationSpeedSetting.getValue());
      float periodMillis = 2000.0F / speed;
      return (float)(System.currentTimeMillis() % (long)periodMillis) / periodMillis;
   }

   public ClickGuiModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.guiTypeSetting = new ModeSetting(GUI_TYPE_LABEL, new SettingOption(DROPDOWN_OPTION), new SettingOption(MODULE_BROWSER_OPTION));
      this.highlightSetting = new BooleanSetting(HIGHLIGHT_LABEL, false);
      this.animationSpeedSetting = new SliderSetting(ANIMATION_SPEED_LABEL, 1.0F, 0.1F, 3.0F).withStep(0.1F).visibleWhen(this.highlightSetting::getValue);
      this.backgroundShaderSetting = new BooleanSetting(BACKGROUND_SHADER_LABEL, true);
      this.getKeyBinding().setKeyCode(344);
      this.addSettings(new Setting[]{this.guiTypeSetting, this.animationSpeedSetting, this.backgroundShaderSetting});
   }

   public BooleanSetting getHighlightSetting() {
      return this.highlightSetting;
   }

   @Override
   public void loadSettings(JsonObject json) {
      super.loadSettings(json);
      if (json != null) {
         if (json.has(INTERFACE_PRESENT_KEY) && json.get(INTERFACE_TYPE_KEY).isJsonObject()) {
            ClickGuiConfig.fromJson(json.getAsJsonObject(INTERFACE_VALUE_KEY));
         } else if (json.has(LEGACY_SETTINGS_PRESENT_KEY) && json.get(LEGACY_SETTINGS_TYPE_KEY).isJsonObject()) {
            JsonObject legacySettings = json.getAsJsonObject(LEGACY_SETTINGS_VALUE_KEY);
            if (legacySettings.has(LEGACY_LANGUAGE_PRESENT_KEY)) {
               ClickGuiConfig.setEnglish(ENGLISH_LANGUAGE_VALUE.equals(legacySettings.get(LEGACY_LANGUAGE_VALUE_KEY).getAsString()));
            }
         }

         this.applyLanguage();
      }
   }

   @Override
   public JsonObject saveSettings() {
      JsonObject json = super.saveSettings();
      json.add(SAVED_INTERFACE_KEY, ClickGuiConfig.toJson());
      return json;
   }

   public boolean isHighlightEnabled() {
      return this.highlightSetting.getValue();
   }

   public void applyLanguage() {
      Localization.setEnglish(this.isEnglish());
   }

   public boolean isBackgroundShaderEnabled() {
      return this.backgroundShaderSetting.getValue();
   }

   public float getHighlightOpacity() {
      return 0.55F * (GuiRenderContext.getOpacity() / 255.0F);
   }

   public BooleanSetting getBackgroundShaderSetting() {
      return this.backgroundShaderSetting;
   }
}
