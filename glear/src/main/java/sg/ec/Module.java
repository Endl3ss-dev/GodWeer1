package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.joml.Vector2f;

public class Module implements MinecraftAccess {
   private ArrayList<Setting<?>> displaySettings;
   private final ArrayList<Setting<?>> settings = new ArrayList<>();
   private final Consumer<Throwable> errorHandler = Throwable::printStackTrace;
   private final KeyBinding keyBinding = new KeyBinding(KeyBindMode.TOGGLE, -1);
   private final TimedAnimation animation = new TimedAnimation(0.0F, 15.0F);
   private final String name;
   private final String description;
   private final ModuleCategory category;
   public boolean enabled = false;
   private boolean favorite = false;
   private static final float Нъы = 15.0F;
   private static final String Нъш = new String("Модуль ");
   private static final String Нъц = new String(" включён");
   private static final String НЛЕ = new String("H");
   private static final String НЛЗ = new String("Модуль ");
   private static final String НЛН = new String(" выключен");
   private static final String НЛЩ = new String("I");
   private static final String НЛа = new String("State");
   private static final String НЛс = new String("Favorite");
   private static final String НЛх = new String("Key");
   private static final String НЛ必 = new String("Type");
   private static final String НЛП = new String(":");
   private static final String НЛф = new String("Settings");
   private static final String НЛл = new String("State");
   private static final String НЛД = new String("State");
   private static final String НЛШ = new String("Favorite");
   private static final String НЛР = new String("Favorite");
   private static final String НЛз = new String("Key");
   private static final String НЛр = new String("Key");
   private static final String НЛГ = new String("Type");
   private static final String НЛт = new String("Type");
   private static final String НЛА = new String("Settings");
   private static final String НЛг = new String("Settings");
   private static final String НЛЖ = new String(":");
   private static final String НЛЭ = new String(":");

   public void toggle() {
      if (this.enabled) {
         this.disable();
      } else {
         this.enable();
      }
   }

   public ArrayList<Setting<?>> getMutableSettings() {
      return this.settings;
   }

   public void loadSettings(JsonObject var1) {
      if (var1 != null) {
         if (var1.has(НЛл) && this.enabled != var1.get(НЛД).getAsBoolean()) {
            this.toggle();
         }

         if (var1.has(НЛШ)) {
            this.favorite = var1.get(НЛР).getAsBoolean();
         }

         if (var1.has(НЛз)) {
            this.keyBinding.setKeyCode(var1.get(НЛр).getAsInt());
         } else {
            this.keyBinding.setKeyCode(-1);
         }

         if (var1.has(НЛГ)) {
            this.keyBinding.setMode(KeyBindMode.fromLabel(var1.get(НЛт).getAsString()));
         }

         if (var1.has(НЛА)) {
            JsonObject var2 = var1.getAsJsonObject(НЛг);

            for (Setting var4 : this.settings) {
               if (!(var4 instanceof SettingLabel) && var2.has(var4.getName())) {
                  try {
                     Objects.requireNonNull(var4);
                     switch (var4) {
                        case BooleanSetting var7:
                           var7.setValue(Boolean.valueOf(var2.get(var4.getName()).getAsBoolean()));
                           var7.getBinding().setKeyCode(-1);
                           if (var2.has(var7.getName() + " Bind")) {
                              var7.getBinding().setKeyCode(var2.get(var7.getName() + " Bind").getAsInt());
                           }
                           break;
                        case ColorSetting var8:
                           var8.setValue(Integer.valueOf(var2.get(var4.getName()).getAsInt()));
                           break;
                        case SliderSetting var9:
                           var9.setRawValue(var2.get(var9.getName()).getAsFloat());
                           break;
                        case TextSetting var10:
                           var10.setValue(var2.get(var4.getName()).getAsString());
                           break;
                        case KeybindSetting var11:
                           var11.setValue(Integer.valueOf(var2.get(var4.getName()).getAsInt()));
                           break;
                        case Vector2Setting var12:
                           String[] var23 = var2.get(var4.getName()).getAsString().split(НЛЖ);
                           Vector2f var25x = new Vector2f(Float.parseFloat(var23[0]), Float.parseFloat(var23[1]));
                           var12.setValue(var25x);
                           break;
                        case ModeSetting var13:
                           String var24 = var2.get(var4.getName()).getAsString();

                           for (SettingOption var29 : var13.getValue()) {
                              var29.getBinding().setKeyCode(-1);
                           }

                           var13.selectByName(var24);
                           if (var2.has(var13.getName() + " Binds")) {
                              JsonObject var27 = var2.getAsJsonObject(var13.getName() + " Binds");

                              for (SettingOption var32 : var13.getValue()) {
                                 if (var27.has(var32.getName())) {
                                    var32.getBinding().setKeyCode(var27.get(var32.getName()).getAsInt());
                                 }
                              }
                           }
                           break;
                        case MultiToggleSetting var14:
                           String[] var15 = var2.get(var4.getName()).getAsString().split(НЛЭ);

                           for (SettingOption var17 : var14.getValue()) {
                              var17.setSelected(false);
                              var17.getBinding().setKeyCode(-1);

                              for (String var21 : var15) {
                                 if (var17.getName().equals(var21)) {
                                    var17.setSelected(true);
                                 }
                              }
                           }

                           if (var2.has(var14.getName() + " Binds")) {
                              JsonObject var28 = var2.getAsJsonObject(var14.getName() + " Binds");

                              for (SettingOption var33 : var14.getValue()) {
                                 if (var28.has(var33.getName())) {
                                    var33.getBinding().setKeyCode(var28.get(var33.getName()).getAsInt());
                                 }
                              }
                           }
                           break;
                        default:
                           break;
                     }
                  } catch (Exception var251) {
                     System.out.println(var251.getMessage());
                  }
               }
            }
         }
      }
      if (displaySettings != null) {
         for (Setting<?> row : displaySettings) if (row instanceof MinMaxSetting range) range.normalize();
      }
   }

   public String getDescription() {
      return this.description;
   }

   public boolean isFavorite() {
      return this.favorite;
   }

   public void disable() {
      this.enabled = false;

      try {
         this.onDisable();
      } catch (Throwable var2) {
         this.errorHandler.accept(var2);
      }

      DimasikClient.getInstance().getEventBus().unregister(this);
      if (!UnhookState.诶Б() && MC.level != null && MC.player != null) {
         MutableComponent var1 = Component.empty()
            .append(Component.literal(Localization.translate(НЛЗ)))
            .append(Component.literal(this.name))
            .append(Component.literal(Localization.translate(НЛН)));
         NotificationOverlay.З(НЛЩ, var1, -1, NotificationCategory.MODULES);
         ClientSoundsModule.playToggleSound(false);
      }
   }

   public JsonObject saveSettings() {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();
      var1.addProperty(НЛа, this.enabled);
      var1.addProperty(НЛс, this.favorite);
      var1.addProperty(НЛх, this.keyBinding.getKeyCode());
      var1.addProperty(НЛ必, this.keyBinding.getMode().getLabel());

      for (Setting var4 : this.settings) {
         if (var4 instanceof BooleanSetting var5) {
            var2.addProperty(var5.getName(), var5.getValue());
            var2.addProperty(var5.getName() + " Bind", var5.getBinding().getKeyCode());
         } else if (var4 instanceof ColorSetting var6) {
            var2.addProperty(var6.getName(), var6.getValue());
         } else if (var4 instanceof SliderSetting var7) {
            var2.addProperty(var7.getName(), Math.clamp(var7.getValue(), var7.getMinimum(), var7.getMaximum()));
         } else if (var4 instanceof TextSetting var8) {
            var2.addProperty(var8.getName(), var8.getValue());
         } else if (var4 instanceof KeybindSetting var9) {
            var2.addProperty(var9.getName(), var9.getValue());
         } else if (var4 instanceof Vector2Setting var10) {
            var2.addProperty(var10.getName(), var10.getValue().x + ":" + var10.getValue().y);
         } else if (var4 instanceof ModeSetting var11) {
            JsonObject var17 = new JsonObject();
            var2.addProperty(var11.getName(), var11.getSelectedOption().getName());

            for (SettingOption var19 : var11.getValue()) {
               var17.addProperty(var19.getName(), var19.getBinding().getKeyCode());
            }

            var2.add(var11.getName() + " Binds", var17);
         } else if (var4 instanceof MultiToggleSetting var12) {
            JsonObject var13 = new JsonObject();
            StringBuilder var14 = new StringBuilder();

            for (SettingOption var16 : var12.getValue()) {
               var13.addProperty(var16.getName(), var16.getBinding().getKeyCode());
               if (var16.isSelected()) {
                  var14.append(var16.getName());
                  if (var16 != var12.getValue().getLast()) {
                     var14.append(НЛП);
                  }
               }
            }

            var2.addProperty(var12.getName(), var14.toString());
            var2.add(var12.getName() + " Binds", var13);
         }
      }

      var1.add(НЛф, var2);
      return var1;
   }

   public void setFavorite(boolean favorite) {
      this.favorite = favorite;
   }

   public Consumer<Throwable> getErrorHandler() {
      return this.errorHandler;
   }

   public void setEnabledState(boolean enabled) {
      this.enabled = enabled;
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public TimedAnimation getAnimation() {
      return this.animation;
   }

   public void addSettings(Setting<?>... var1) {
      for (Setting<?> setting : var1) {
         if (displaySettings == null && (setting instanceof MinMaxSetting || setting instanceof SettingGroup)) {
            displaySettings = new ArrayList<>(settings);
         }
         if (displaySettings != null) displaySettings.add(setting);
         if (setting instanceof MinMaxSetting range) {
            settings.add(range.low);
            settings.add(range.high);
         } else if (!(setting instanceof SettingGroup)) {
            settings.add(setting);
         }
      }
   }

   public List<Setting<?>> getDisplaySettings() {
      return displaySettings == null ? getSettings() : displaySettings;
   }

   public void addGroup(String name, Setting<?>... children) {
      SettingGroup group = new SettingGroup(name);
      for (Setting<?> child : children) group.include(child);
      addSettings(group);
      addSettings(children);
   }

   public void toggleFavorite() {
      this.favorite = !this.favorite;
   }

   public String getName() {
      return this.name;
   }

   public Module(String name, String description, ModuleCategory category) {
      this.name = name;
      this.description = description;
      this.category = category;
   }

   public void enable() {
      this.enabled = true;

      try {
         this.onEnable();
      } catch (Throwable var2) {
         this.errorHandler.accept(var2);
      }

      DimasikClient.getInstance().getEventBus().register(this);
      if (!UnhookState.诶Б() && MC.level != null && MC.player != null) {
         MutableComponent var1 = Component.empty()
            .append(Component.literal(Localization.translate(Нъш)))
            .append(Component.literal(this.name))
            .append(Component.literal(Localization.translate(Нъц)));
         NotificationOverlay.З(НЛЕ, var1, -1, NotificationCategory.MODULES);
         ClientSoundsModule.playToggleSound(true);
      }
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public KeyBinding getKeyBinding() {
      return this.keyBinding;
   }

   public List<Setting<?>> getSettings() {
      return this.settings;
   }

   public ModuleCategory getCategory() {
      return this.category;
   }
}
