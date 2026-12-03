package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;

public final class ClickGuiConfig {
   private static boolean english;
   private static final float НРР = 720.0F;
   private static final float НРз = 1910.0F;
   private static final float НРр = 504.0F;
   private static final float НРГ = 1200.0F;
   private static final float НРт = 100.0F;
   public static final float сЧ = 720.0F;
   public static final float св = 0.0F;
   public static final float сж = 0.0F;
   public static final float сщ = 0.0F;
   private static boolean customSize;
   private static final float НРА = 100.0F;
   private static final float НРг = 0.7F;
   private static final float НРЖ = 1.2F;
   private static final String НРЭ = new String("DesignVersion");
   private static final String НРЙ = new String("Language");
   private static final String НРФ = new String("English");
   private static final String НРЮ = new String("Русский");
   private static final String НРъ = new String("Hints");
   private static final String НРЛ = new String("Scale");
   private static final String НРO = new String("Quality");
   private static final String НРТ = new String("Layout");
   private static final String НРЧ = new String("ModuleView");
   private static final String НРв = new String("ModulesCollapsed");
   private static final String НРж = new String("CustomWidth");
   private static final String НРщ = new String("CustomHeight");
   private static final String НР7 = new String("Language");
   private static final String НРl = new String("English");
   private static final String НРо = new String("Language");
   private static final String НРЪ = new String("Hints");
   private static final String НРй = new String("Hints");
   private static final String НРЯ = new String("Scale");
   private static final String НРЦ = new String("Scale");
   private static final String НР4 = new String("Quality");
   private static final String НРя = new String("Quality");
   private static final String НР5 = new String("ModuleView");
   private static final String НРэ = new String("ModuleView");
   private static final String НР2 = new String("ModuleView");
   private static final String НР6 = new String("Layout");
   private static final String НР8 = new String("Layout");
   private static final String НРю = new String("Layout");
   private static final String НРм = new String("DesignVersion");
   private static final String НРь = new String("DesignVersion");
   private static final float НРи = 910.0F;
   private static final float НРе = 596.0F;
   private static final String НРМ = new String("CustomWidth");
   private static final String НРч = new String("CustomHeight");
   private static final String НРп = new String("CustomWidth");
   private static final String НРЫ = new String("CustomHeight");
   private static final float НР诶 = 910.0F;
   private static final float НРБ = 596.0F;
   private static boolean hintsEnabled = true;
   private static float scale = 1.0F;
   private static int quality = 2;
   private static ClickGuiConfig.LayoutMode layout = ClickGuiConfig.LayoutMode.FULL_SETTINGS;
   private static ClickGuiConfig.ModuleViewMode moduleView = ClickGuiConfig.ModuleViewMode.GROUPS;
   private static float customWidth = 910.0F;
   private static float customHeight = 596.0F;

   public static JsonObject toJson() {
      JsonObject json = new JsonObject();
      json.addProperty(НРЭ, 5);
      json.addProperty(НРЙ, english ? НРФ : НРЮ);
      json.addProperty(НРъ, hintsEnabled);
      json.addProperty(НРЛ, scale);
      json.addProperty(НРO, quality);
      json.addProperty(НРТ, layout.id);
      json.addProperty(НРЧ, moduleView.id);
      json.addProperty(НРв, areModulesCollapsed());
      if (customSize) {
         json.addProperty(НРж, customWidth);
         json.addProperty(НРщ, customHeight);
      }

      return json;
   }

   public static void setModuleView(ClickGuiConfig.ModuleViewMode view) {
      moduleView = view == null ? ClickGuiConfig.ModuleViewMode.GROUPS : view;
   }

   public static float getScale() {
      return scale;
   }

   public static void setScale(float value) {
      if (Float.isFinite(value)) {
         scale = Math.clamp((float)Math.round(value * 100.0F) / 100.0F, 0.7F, 1.2F);
      }
   }

   public static ClickGuiConfig.LayoutMode getLayout() {
      return layout;
   }

   public static boolean hasCustomSize() {
      return customSize;
   }

   public static float getCustomHeight() {
      return customHeight;
   }

   public static boolean areModulesCollapsed() {
      return moduleView == ClickGuiConfig.ModuleViewMode.GROUPS;
   }

   public static void setEnglish(boolean value) {
      english = value;
      Localization.setEnglish(value);
   }

   public static ClickGuiConfig.ModuleViewMode getModuleView() {
      return moduleView;
   }

   private ClickGuiConfig() {
   }

   public static boolean isEnglish() {
      return english;
   }

   public static void setQuality(int value) {
      quality = Math.clamp((long)value, 0, 2);
   }

   public static void setHintsEnabled(boolean enabled) {
      hintsEnabled = enabled;
   }

   public static boolean areHintsEnabled() {
      return hintsEnabled;
   }

   public static void fromJson(JsonObject json) {
      if (json != null) {
         if (json.has(НР7)) {
            setEnglish(НРl.equals(json.get(НРо).getAsString()));
         }

         if (json.has(НРЪ)) {
            setHintsEnabled(json.get(НРй).getAsBoolean());
         }

         if (json.has(НРЯ)) {
            setScale(json.get(НРЦ).getAsFloat());
         }

         if (json.has(НР4)) {
            setQuality(json.get(НРя).getAsInt());
         }

         moduleView = ClickGuiConfig.ModuleViewMode.GROUPS;
         if (json.has(НР5) && json.get(НРэ).isJsonPrimitive()) {
            String viewId = json.get(НР2).getAsString();

            for (ClickGuiConfig.ModuleViewMode candidateView : ClickGuiConfig.ModuleViewMode.values()) {
               if (candidateView.id.equals(viewId)) {
                  moduleView = candidateView;
                  break;
               }
            }
         }

         layout = ClickGuiConfig.LayoutMode.FULL_SETTINGS;
         if (json.has(НР6) && json.get(НР8).isJsonPrimitive()) {
            String layoutId = json.get(НРю).getAsString();

            for (ClickGuiConfig.LayoutMode candidateLayout : ClickGuiConfig.LayoutMode.values()) {
               if (candidateLayout.id.equals(layoutId)) {
                  layout = candidateLayout;
                  break;
               }
            }
         }

         if (!json.has(НРм) || json.get(НРь).getAsInt() < 5) {
            layout = ClickGuiConfig.LayoutMode.FULL_SETTINGS;
         }

         customSize = false;
         customWidth = 910.0F;
         customHeight = 596.0F;
         if (json.has(НРМ) && json.has(НРч)) {
            setCustomSize(json.get(НРп).getAsFloat(), json.get(НРЫ).getAsFloat());
         }
      }
   }

   public static float getCustomWidth() {
      return customWidth;
   }

   public static void setCustomSize(float width, float height) {
      if (Float.isFinite(width) && Float.isFinite(height)) {
         customWidth = Math.clamp((float)Math.round(width), 720.0F, 1910.0F);
         customHeight = Math.clamp((float)Math.round(height), 504.0F, 1200.0F);
         customSize = true;
      }
   }

   public static int getQuality() {
      return quality;
   }

   public static void setLayout(ClickGuiConfig.LayoutMode mode) {
      layout = mode == null ? ClickGuiConfig.LayoutMode.FULL_SETTINGS : mode;
   }

   public static enum LayoutMode {
      COMPACT("compact", "Компактный", "Compact", "\ue121", true, false),
      COMPACT_SETTINGS("compact_settings", "Компактный с настройками", "Compact with settings", "\ue122", true, true),
      FULL_SETTINGS("full_settings", "Полный с настройками", "Full with settings", "\ue123", false, true),
      DEFAULT("default", "Обычный", "Default", "\ue124", false, false),
      CUSTOM("custom", "Свой размер", "Custom size", "\ue125", false, false);

      private final String id;
      private final String russianLabel;
      private final String englishLabel;
      private final String icon;
      private final boolean compact;
      private final boolean settingsVisible;

      private LayoutMode(String id, String russianLabel, String englishLabel, String icon, boolean compact, boolean settingsVisible) {
         this.id = id;
         this.russianLabel = russianLabel;
         this.englishLabel = englishLabel;
         this.icon = icon;
         this.compact = compact;
         this.settingsVisible = settingsVisible;
      }

      public String getLabel() {
         return Localization.choose(this.russianLabel, this.englishLabel);
      }

      public String getIcon() {
         return this.icon;
      }

      public boolean isCompact() {
         return this.compact;
      }

      public boolean showsSettings() {
         return this.settingsVisible;
      }
   }

   public static enum ModuleViewMode {
      CARDS("cards", "Открытые модули", "Open modules"),
      GROUPS("groups", "Закрытые модули", "Closed modules");

      private final String id;
      private final String russianLabel;
      private final String englishLabel;

      private ModuleViewMode(String id, String russianLabel, String englishLabel) {
         this.id = id;
         this.russianLabel = russianLabel;
         this.englishLabel = englishLabel;
      }

      public String getLabel() {
         return Localization.choose(this.russianLabel, this.englishLabel);
      }
   }
}
