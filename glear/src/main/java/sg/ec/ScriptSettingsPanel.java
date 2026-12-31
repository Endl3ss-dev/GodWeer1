package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
public final class ScriptSettingsPanel {
   private final List<SettingsWidget<?>> Зн = new ArrayList<>();
   private SettingsWidget<?> settingsWidget;
   private float зЬ;
   private float зУ;
   private static final String аТД = new String("Включён");
   private static final String аТШ = new String("Клавиша");
   private static final float аТР = 10.0F;
   private static final float аТз = 6.0F;
   private static final float аТр = 12.0F;
   private static final float аТГ = 8.0F;
   private static final float аТт = 10.0F;

   private static void М(dimasik.script.api.Setting<?> var0, String var1) {
      if (!var0.serialized().equals(var1)) {
         var0.parse(var1);
         ScriptManager.getInstance().markStateDirty();
      }
   }

   private boolean method_41c__boolean(SettingsWidget<?> var1) {
      return var1.getY() + var1.getHeight() >= this.зЬ && var1.getY() <= this.зУ;
   }

   void с(float var1, float var2, int var3) {
      this.Зн.forEach(var3xx -> var3xx.mouseReleased(var1, var2, var3));
   }

   ScriptSettingsPanel(final ScriptManager.ScriptInstance var1) {
      if (var1.error.isEmpty()) {
         this.Зн.add(new BooleanSettingWidget(new BooleanSetting(аТД, var1.enabled) {
            {
               Objects.requireNonNull(ScriptSettingsPanel.this);
            }

            public void setValue(Boolean var1x) {
               ScriptManager.getInstance().setEnabled(var1, var1x);
            }

            public Boolean getValue() {
               return var1.enabled;
            }
         }));
      }

      this.Зн.add(new KeybindSettingWidget(new KeybindSetting(аТШ, var1.keyCode) {
         {
            Objects.requireNonNull(ScriptSettingsPanel.this);
         }

         public Integer getValue() {
            return var1.keyCode;
         }

         public void setValue(Integer var1x) {
            var1.keyCode = var1x;
            ScriptManager.getInstance().markStateDirty();
         }
      }));

      for (final dimasik.script.api.Setting<?> var3 : var1.settings()) {
         SettingsWidget var4 = (SettingsWidget)(switch (var3.kind()) {
            case BOOLEAN -> new BooleanSettingWidget(new BooleanSetting(var3.label(), (Boolean)var3.value()) {
            {
               Objects.requireNonNull(ScriptSettingsPanel.this);
            }

            public void setValue(Boolean var1) {
               ScriptSettingsPanel.М(var3, var1.toString());
            }

            public Boolean getValue() {
               return (Boolean)var3.value();
            }
         });
            case NUMBER -> new SliderSettingWidget(
            (new SliderSetting(var3.label(), ((Number)var3.value()).floatValue(), (float)var3.min(), (float)var3.max()) {
                  {
                     Objects.requireNonNull(ScriptSettingsPanel.this);
                  }

                  @Override
                  public void setClampedValue(float var1) {
                     ScriptSettingsPanel.М(var3, Float.toString(var1));
                  }

                  @Override
                  public void setValue(Float var1) {
                     ScriptSettingsPanel.М(
                        var3,
                        Double.toString(
                           Math.clamp(
                              var3.min() + (double)Math.round(((double)var1.floatValue() - var3.min()) / var3.step()) * var3.step(), var3.min(), var3.max()
                           )
                        )
                     );
                  }

                  public Float getValue() {
                     return ((Number)var3.value()).floatValue();
                  }
               })
               .withStep((float)var3.step())
         );
            case TEXT -> new TextSettingWidget(new TextSetting(var3.label(), (String)var3.value()) {
            {
               Objects.requireNonNull(ScriptSettingsPanel.this);
            }

            public String getValue() {
               return (String)var3.value();
            }

            public void setValue(String var1) {
               ScriptSettingsPanel.М(var3, var1.substring(0, Math.min(2048, var1.length())));
            }
         });
            case COLOR -> new ColorSettingWidget(new ColorSetting(var3.label(), (Integer)var3.value()) {
            private static final String Е5А = new String("%08X");

            {
               Objects.requireNonNull(ScriptSettingsPanel.this);
            }

            public Integer getValue() {
               return (Integer)var3.value();
            }

            public void setValue(Integer var1) {
               ScriptSettingsPanel.М(var3, String.format(Е5А, var1));
            }
         });
            case CHOICE -> new ModeSettingWidget(new ModeSetting(var3.label(), var3.options().stream().map(SettingOption::new).toArray(SettingOption[]::new)) {
            {
               Objects.requireNonNull(ScriptSettingsPanel.this);
            }

            @Override
            public SettingOption getSelectedOption() {
               return this.getValue().stream().filter(var1 -> var1.getName().equals(var3.value())).findFirst().orElse(null);
            }

            @Override
            public void select(SettingOption var1) {
               ScriptSettingsPanel.М(var3, var1.getName());
            }
         });
            default -> throw new MatchException(null, null);
         });
         this.Зн.add(var4);
      }
   }

   void Я4() {
      this.Зн.forEach(var0 -> {
         var0.mouseReleased(0.0F, 0.0F, 0);
         var0.keyPressed(var0 instanceof KeybindSettingWidget ? 256 : 257);
         var0.resetInteraction();
      });
      this.settingsWidget = null;
   }

   boolean O(int var1) {
      if (this.settingsWidget == null) {
         return false;
      } else if (var1 == 256) {
         this.Я4();
         return true;
      } else {
         this.settingsWidget.keyPressed(var1);
         if (var1 == 257) {
            this.settingsWidget = null;
         }

         return true;
      }
   }

   void ф(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.зЬ = var4;
      this.зУ = var4 + var5;
      GuiRenderContext.pushScissor(var1 - 6.0F, var4, var3 + 12.0F, var5);
      float var9 = 0.0F;

      for (SettingsWidget var11 : this.Зн) {
         var11.setX(var1);
         var11.setY(var2 + var9 - var6);
         var11.setWidth(var3);
         var11.updateLayout();
         if (this.method_41c__boolean(var11)) {
            var11.render(var7, var8, 0.0F);
         }

         var9 += var11.getHeight() + 8.0F;
         if (var11 instanceof KeybindSettingWidget) {
            var9 += 10.0F;
         }
      }

      GuiRenderContext.popScissor();
   }

   boolean ФЭ(String var1) {
      if (this.settingsWidget == null) {
         return false;
      } else {
         this.settingsWidget.charTyped(var1, var1.isEmpty() ? 0 : var1.codePointAt(0), 0);
         return true;
      }
   }

   boolean д(float var1, float var2, int var3) {
      for (SettingsWidget var5 : this.Зн) {
         if (this.method_41c__boolean(var5)
            && (var3 == 0 || var5 instanceof KeybindSettingWidget || var5 instanceof ColorSettingWidget)
            && var5.handleOverlayClick(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   boolean method_39(float var1, float var2, int var3) {
      if (!(var2 < this.зЬ) && !(var2 > this.зУ)) {
         boolean var4 = false;

         for (SettingsWidget var6 : this.Зн) {
            if (this.method_41c__boolean(var6)) {
               boolean var7 = var1 >= var6.getX() && var1 <= var6.getX() + var6.getWidth() && var2 >= var6.getY() && var2 <= var6.getY() + var6.getHeight();
               if (var3 == 0 || var6 instanceof KeybindSettingWidget || var6 instanceof ColorSettingWidget) {
                  var6.mouseClicked(var1, var2, var3);
               }

               if (var7) {
                  this.settingsWidget = var6;
                  var4 = true;
               }
            }
         }

         return var4;
      } else {
         return false;
      }
   }

   void Фн(int var1) {
      this.Зн.forEach(var1xx -> var1xx.keyReleased(var1));
   }

   boolean Х(float var1, float var2, double var3) {
      for (SettingsWidget var6 : this.Зн) {
         if (this.method_41c__boolean(var6) && var6.mouseScrolled(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   void ЯЭ() {
      this.Зн.forEach(SettingsWidget::tickAnimations);
   }

   void т(float var1, float var2) {
      float var3 = GuiRenderContext.getOpacity();

      for (SettingsWidget var5 : this.Зн) {
         if (this.method_41c__boolean(var5)) {
            var5.renderOverlay(var1, var2, 0.0F);
            GuiRenderContext.setOpacity(var3);
         }
      }
   }

   float Ыт() {
      return this.Зн.stream().map(SettingsWidget::getHeight).reduce(0.0F, Float::sum) + (float)(this.Зн.size() * 8) + 10.0F;
   }
}
