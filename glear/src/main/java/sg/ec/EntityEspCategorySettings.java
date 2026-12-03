package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public final class EntityEspCategorySettings {
   public static final String Еl = "Обычный";
   public static final String Ео = null;
   public static final String ЕЪ = null;
   public static final String Ей = null;
   public static final String ЕЯ = null;
   public static final String ЕЦ = null;
   private final String displayName;
   private final String configKey;
   private final EntityEspCategorySettings.EntityKind entityKind;
   private final JsonObject defaults;
   private final List<Setting<?>> settings = new ArrayList<>();
   private final BooleanSetting enabled;
   private final BooleanSetting nameTag;
   private final BooleanSetting clientBadge;
   private final BooleanSetting armor;
   private final BooleanSetting enchantments;
   private final BooleanSetting themeColor;
   private final BooleanSetting fill;
   private final ModeSetting fillMode;
   private final ColorSetting fillColor;
   private final SliderSetting fillOpacity;
   private final BooleanSetting outline;
   private final ColorSetting outlineColor;
   private final SliderSetting outlineWidth;
   private final BooleanSetting glow;
   private final SliderSetting glowRadius;
   private final SliderSetting innerGlow;
   private final ModeSetting glowMode;
   private final SliderSetting glowBrightness;
   private final SliderSetting glowSoftness;
   private final SliderSetting auraDensity;
   private final SliderSetting auraSwirlSize;
   private final SliderSetting auraSpeed;
   private final BooleanSetting twoColorGlow;
   private final ColorSetting firstGlowColor;
   private final ColorSetting secondGlowColor;
   private final SliderSetting colorCycleSpeed;
   private static final String ЗйЦ = new String("Отображать");
   private static final String Зй4 = new String("Ник");
   private static final String Зйя = new String("Значок Pulse");
   private static final String Зй5 = new String("Броня");
   private static final String Зйэ = new String("Зачарования");
   private static final String Зй2 = new String("Цвет под тему");
   private static final String Зй6 = new String("Заливка");
   private static final String Зй8 = new String("Режим заливки");
   private static final String Зйю = new String("Обычный");
   private static final String Зйм = new String("Космос");
   private static final String Зйь = new String("Плазма");
   private static final String Зйи = new String("Стекло");
   private static final String Зйе = new String("Цвет заливки");
   private static final String ЗйМ = new String("Прозрачность заливки");
   private static final float Зйч = 0.45F;
   private static final float Зйп = 0.05F;
   private static final float ЗйЫ = 0.05F;
   private static final String Зй诶 = new String("Обводка");
   private static final String ЗйБ = new String("Свечение");
   private static final String Зй西 = new String("Вид свечения");
   private static final String ЗйК = new String("Обычное");
   private static final String Зй弟 = new String("Огонь");
   private static final String ЗйО = new String("Радиус свечения");
   private static final float ЗйВ = 8.0F;
   private static final float ЗйЬ = 25.0F;
   private static final String ЗйУ = new String("Яркость свечения");
   private static final float Зйб = 3.0F;
   private static final float ЗйС = 0.05F;
   private static final String Зйд = new String("Мягкость свечения");
   private static final float ЗйИ = 0.7F;
   private static final float Зй9 = 0.1F;
   private static final float Зйк = 1.5F;
   private static final float Зй3 = 0.05F;
   private static final String Зй衣 = new String("Плотность ауры");
   private static final float ЗйХ = 0.2F;
   private static final float Зй1 = 2.5F;
   private static final float Зйн = 0.05F;
   private static final String Зй_ = new String("Размер завихрений");
   private static final float Зй0 = 0.3F;
   private static final float Зйу = 3.0F;
   private static final float ЗйI = 0.05F;
   private static final String Зйы = new String("Скорость ауры");
   private static final float Зйш = 0.4F;
   private static final float Зйц = 0.05F;
   private static final String ЗЯЕ = new String("Двухцветное свечение");
   private static final String ЗЯЗ = new String("Первый цвет свечения");
   private static final int ЗЯН = -10176769;
   private static final String ЗЯЩ = new String("Второй цвет свечения");
   private static final int ЗЯа = -3770113;
   private static final String ЗЯс = new String("Скорость перелива");
   private static final float ЗЯх = 0.3F;
   private static final float ЗЯ必 = 0.05F;
   private static final String ЗЯП = new String("Внутреннее свечение");
   private static final float ЗЯф = 0.5F;
   private static final float ЗЯл = 0.5F;
   private static final float ЗЯД = 0.05F;
   private static final String ЗЯШ = new String("Цвет обводки");
   private static final String ЗЯР = new String("Толщина");
   private static final float ЗЯз = 3.0F;
   private static final String ЗЯр = new String("Огонь");
   private static final String ЗЯГ = new String("Дымчатая аура");
   private static final String ЗЯт = new String("Огонь");
   private static final String ЗЯА = new String("Дымчатая аура");
   private static final String ЗЯг = new String("Огонь");
   private static final String ЗЯЖ = new String("Обычное");
   private static final String ЗЯЭ = new String("Огонь");
   private static final String ЗЯЙ = new String("Огонь");
   private static final String ЗЯФ = new String("Огонь");
   private static final String ЗЯЮ = new String("Обычное");

   public EntityEspCategorySettings.EntityKind getEntityKind() {
      return this.entityKind;
   }

   public ModeSetting getGlowMode() {
      return this.glowMode;
   }

   public String getConfigKey() {
      return this.configKey;
   }

   public SliderSetting getInnerGlow() {
      return this.innerGlow;
   }

   public SliderSetting getOutlineWidth() {
      return this.outlineWidth;
   }

   public SliderSetting getGlowBrightness() {
      return this.glowBrightness;
   }

   public BooleanSetting getFill() {
      return this.fill;
   }

   public BooleanSetting getEnabled() {
      return this.enabled;
   }

   public SliderSetting getFillOpacity() {
      return this.fillOpacity;
   }

   public void resetToDefaults() {
      this.loadJson(this.defaults.deepCopy());
   }

   public SliderSetting getAuraDensity() {
      return this.auraDensity;
   }

   public BooleanSetting getArmor() {
      return this.armor;
   }

   public SliderSetting getColorCycleSpeed() {
      return this.colorCycleSpeed;
   }

   public SliderSetting getAuraSwirlSize() {
      return this.auraSwirlSize;
   }

   public ColorSetting getSecondGlowColor() {
      return this.secondGlowColor;
   }

   public BooleanSetting getClientBadge() {
      return this.clientBadge;
   }

   public BooleanSetting getNameTag() {
      return this.nameTag;
   }

   public BooleanSetting getThemeColor() {
      return this.themeColor;
   }

   public ModeSetting getFillMode() {
      return this.fillMode;
   }

   public JsonObject getDefaults() {
      return this.defaults;
   }

   private String normalizeMode(ModeSetting setting, String value) {
      if (setting != this.glowMode) {
         return value;
      } else {
         return switch (value) {
            case "Огонь", "Дымчатая аура" -> ЗЯг;
            default -> ЗЯЖ;
         };
      }
   }

   private <S extends Setting<?>> S register(S setting) {
      this.settings.add(setting);
      return setting;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public ColorSetting getFirstGlowColor() {
      return this.firstGlowColor;
   }

   public JsonObject toJson() {
      JsonObject json = new JsonObject();

      for (Setting setting : this.settings) {
         String key = setting.getName();
         if (setting instanceof BooleanSetting booleanSetting) {
            json.addProperty(key, booleanSetting.getValue());
            json.addProperty(key + " Bind", booleanSetting.getBinding().getKeyCode());
         } else if (setting instanceof ColorSetting colorSetting) {
            json.addProperty(key, colorSetting.getValue());
         } else if (setting instanceof SliderSetting sliderSetting) {
            json.addProperty(key, sliderSetting.getValue());
         } else if (setting instanceof ModeSetting modeSetting) {
            json.addProperty(key, modeSetting.getSelectedOption().getName());
            JsonObject bindings = new JsonObject();

            for (SettingOption option : modeSetting.getValue()) {
               bindings.addProperty(option.getName(), option.getBinding().getKeyCode());
            }

            json.add(key + " Binds", bindings);
         }
      }

      return json;
   }

   public void loadJson(JsonObject json) {
      for (Setting setting : this.settings) {
         String key = setting.getName();
         JsonElement value = json.get(key);
         if (value != null && value.isJsonPrimitive()) {
            try {
               if (setting instanceof BooleanSetting booleanSetting) {
                  if (value.getAsJsonPrimitive().isBoolean()) {
                     booleanSetting.setValue(Boolean.valueOf(value.getAsBoolean()));
                  }

                  JsonElement binding = json.get(key + " Bind");
                  if (binding != null && binding.isJsonPrimitive()) {
                     booleanSetting.getBinding().setKeyCode(binding.getAsInt());
                  }
               } else if (setting instanceof ColorSetting colorSetting) {
                  if (value.getAsJsonPrimitive().isNumber()) {
                     colorSetting.setValue(Integer.valueOf(value.getAsInt()));
                  }
               } else if (setting instanceof SliderSetting sliderSetting) {
                  float number = value.getAsFloat();
                  if (Float.isFinite(number)) {
                     sliderSetting.setValue(Math.clamp(number, sliderSetting.getMinimum(), sliderSetting.getMaximum()));
                  }
               } else if (setting instanceof ModeSetting modeSetting) {
                  for (SettingOption option : modeSetting.getValue()) {
                     if (option.getName().equals(this.normalizeMode(modeSetting, value.getAsString()))) {
                        modeSetting.selectByName(option.getName());
                     }
                  }

                  JsonElement bindings = json.get(key + " Binds");
                  if (bindings != null && bindings.isJsonObject()) {
                     for (SettingOption boundOption : modeSetting.getValue()) {
                        JsonElement optionBinding = bindings.getAsJsonObject().get(boundOption.getName());
                        if (optionBinding == null && modeSetting == this.glowMode) {
                           String legacyName = boundOption.getName().equals(ЗЯр) ? ЗЯГ : boundOption.getName();
                           optionBinding = bindings.getAsJsonObject().get(legacyName);
                        }

                        if (optionBinding != null && optionBinding.isJsonPrimitive()) {
                           boundOption.getBinding().setKeyCode(optionBinding.getAsInt());
                        }
                     }
                  }
               }
            } catch (UnsupportedOperationException | IllegalArgumentException var15) {
            }
         }
      }
   }

   public List<Setting<?>> getSettings() {
      return this.settings;
   }

   public SliderSetting getGlowRadius() {
      return this.glowRadius;
   }

   public SliderSetting getGlowSoftness() {
      return this.glowSoftness;
   }

   public ColorSetting getOutlineColor() {
      return this.outlineColor;
   }

   public BooleanSetting getTwoColorGlow() {
      return this.twoColorGlow;
   }

   public ColorSetting getFillColor() {
      return this.fillColor;
   }

   public EntityEspCategorySettings(String displayName, String configKey, EntityEspCategorySettings.EntityKind entityKind, boolean enabled) {
      this.displayName = displayName;
      this.configKey = configKey;
      this.entityKind = entityKind;
      this.enabled = this.register(new BooleanSetting(ЗйЦ, enabled));
      this.nameTag = this.register(new BooleanSetting(Зй4, true));
      if (entityKind == EntityEspCategorySettings.EntityKind.PLAYER) {
         this.clientBadge = this.register(new BooleanSetting(Зйя, true).visibleWhen(this.nameTag::getValue));
         this.armor = this.register(new BooleanSetting(Зй5, true));
         this.enchantments = this.register(new BooleanSetting(Зйэ, false).visibleWhen(this.armor::getValue));
      } else {
         this.clientBadge = null;
         this.armor = null;
         this.enchantments = null;
      }

      this.themeColor = this.register(new BooleanSetting(Зй2, false));
      this.fill = this.register(new BooleanSetting(Зй6, false));
      this.fillMode = this.register(
         new ModeSetting(Зй8, new SettingOption(Зйю), new SettingOption(Зйм), new SettingOption(Зйь), new SettingOption(Зйи)).visibleWhen(this.fill::getValue)
      );
      this.fillColor = this.register(new ColorSetting(Зйе, false, -1).visibleWhen(() -> this.fill.getValue() && !this.themeColor.getValue()));
      this.fillOpacity = this.register(new SliderSetting(ЗйМ, 0.45F, 0.05F, 1.0F).withStep(0.05F).visibleWhen(this.fill::getValue));
      this.outline = this.register(new BooleanSetting(Зй诶, false));
      this.glow = this.register(new BooleanSetting(ЗйБ, false));
      this.glowMode = this.register(new ModeSetting(Зй西, new SettingOption(ЗйК), new SettingOption(Зй弟)).visibleWhen(this.glow::getValue));
      this.glowRadius = this.register(new SliderSetting(ЗйО, 8.0F, 1.0F, 25.0F).withStep(1.0F).visibleWhen(() -> this.glow.getValue()));
      this.glowBrightness = this.register(new SliderSetting(ЗйУ, 1.0F, 0.0F, 3.0F).withStep(0.05F).visibleWhen(this.glow::getValue));
      this.glowSoftness = this.register(
         new SliderSetting(Зйд, 0.7F, 0.1F, 1.5F).withStep(0.05F).visibleWhen(() -> this.glow.getValue() && !this.glowMode.is(ЗЯЮ))
      );
      this.auraDensity = this.register(
         new SliderSetting(Зй衣, 1.0F, 0.2F, 2.5F).withStep(0.05F).visibleWhen(() -> this.glow.getValue() && this.glowMode.is(ЗЯФ))
      );
      this.auraSwirlSize = this.register(
         new SliderSetting(Зй_, 1.0F, 0.3F, 3.0F).withStep(0.05F).visibleWhen(() -> this.glow.getValue() && this.glowMode.is(ЗЯЙ))
      );
      this.auraSpeed = this.register(new SliderSetting(Зйы, 0.4F, 0.0F, 2.0F).withStep(0.05F).visibleWhen(() -> this.glow.getValue() && this.glowMode.is(ЗЯЭ)));
      this.twoColorGlow = this.register(new BooleanSetting(ЗЯЕ, false).visibleWhen(this.glow::getValue));
      this.firstGlowColor = this.register(
         new ColorSetting(ЗЯЗ, false, -10176769).visibleWhen(() -> this.glow.getValue() && this.twoColorGlow.getValue() && !this.themeColor.getValue())
      );
      this.secondGlowColor = this.register(
         new ColorSetting(ЗЯЩ, false, -3770113).visibleWhen(() -> this.glow.getValue() && this.twoColorGlow.getValue() && !this.themeColor.getValue())
      );
      this.colorCycleSpeed = this.register(
         new SliderSetting(ЗЯс, 0.3F, 0.0F, 2.0F).withStep(0.05F).visibleWhen(() -> this.glow.getValue() && this.twoColorGlow.getValue())
      );
      this.innerGlow = this.register(new SliderSetting(ЗЯП, 0.5F, 0.0F, 0.5F).withStep(0.05F).visibleWhen(() -> this.glow.getValue()));
      this.outlineColor = this.register(
         new ColorSetting(ЗЯШ, -1).visibleWhen(() -> (this.outline.getValue() || this.glow.getValue()) && !this.themeColor.getValue())
      );
      this.outlineWidth = this.register(new SliderSetting(ЗЯР, 2.0F, 1.0F, 3.0F).withStep(1.0F).visibleWhen(this.outline::getValue));
      this.defaults = this.toJson().deepCopy();
   }

   public BooleanSetting getGlow() {
      return this.glow;
   }

   public SliderSetting getAuraSpeed() {
      return this.auraSpeed;
   }

   public BooleanSetting getOutline() {
      return this.outline;
   }

   public BooleanSetting getEnchantments() {
      return this.enchantments;
   }

   public static enum EntityKind {
      PLAYER,
      LIVING,
      ITEM;
   }
}
