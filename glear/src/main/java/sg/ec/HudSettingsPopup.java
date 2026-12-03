package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.network.chat.Component;
import org.joml.Matrix4f;

public final class HudSettingsPopup implements MinecraftAccess {
   private static final float Щ8 = 192.0F;
   private static final float Щю = 0.0F;
   private static final float Щм = 0.0F;
   private static final float Щь = 0.0F;
   private static final float Щи = 0.0F;
   private static final float Ще = 0.0F;
   private static final float ЩМ = 0.0F;
   private final String title;
   private final List<Setting<?>> settings;
   private final List<HudSettingsPopup.Row> rows = new ArrayList<>();
   private final TimedAnimation openAnimation = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final IdentityHashMap<BooleanSetting, TimedAnimation> toggleAnimations = new IdentityHashMap<>();
   private final IdentityHashMap<SettingOption, TimedAnimation> selectionAnimations = new IdentityHashMap<>();
   private final IdentityHashMap<SettingOption, TimedAnimation> hoverAnimations = new IdentityHashMap<>();
   private final IdentityHashMap<SliderSetting, TimedAnimation> sliderAnimations = new IdentityHashMap<>();
   private final EventListener<HudRenderEvent> renderListener = new EventListener<HudRenderEvent>() {
      {
         Objects.requireNonNull(HudSettingsPopup.this);
      }

      public void onEvent(HudRenderEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(HudRenderEvent event) {
         HudSettingsPopup.this.render(event);
      }

      @Override
      public int getPriority() {
         return -100;
      }
   };
   private boolean open;
   private SliderSetting draggedSlider;
   private float x;
   private float y;
   private float renderY;
   private float renderHeight;
   private float renderScale = 1.0F;
   private float contentHeight = 43.0F;
   private static final float ННl = 10.0F;
   private static final float ННо = 43.0F;
   private static final float ННЪ = 6.0F;
   private static final float ННй = 4.0F;
   private static final float ННЯ = 192.0F;
   private static final float ННЦ = 4.0F;
   private static final float НН4 = 6.0F;
   private static final float ННя = 4.0F;
   private static final float НН5 = 4.0F;
   private static final float ННэ = 192.0F;
   private static final float НН2 = 4.0F;
   private static final float НН6 = 4.0F;
   private static final float НН8 = 8.0F;
   private static final float ННю = 192.0F;
   private static final float ННм = 4.0F;
   private static final float ННь = 4.0F;
   private static final float ННи = 4.0F;
   private static final float ННе = 4.0F;
   private static final float ННМ = 4.0F;
   private static final double ННч = 192.0;
   private static final float ННп = 11.0F;
   private static final float ННЫ = 170.0F;
   private static final float НН诶 = 22.0F;
   private static final float ННБ = 8.0F;
   private static final double НН西 = 20.0;
   private static final double ННК = 192.0;
   private static final float НН弟 = 0.01F;
   private static final float ННО = 192.0F;
   private static final float ННВ = 192.0F;
   private static final float ННЬ = 12.0F;
   private static final float ННУ = 11.0F;
   private static final float ННб = 8.0F;
   private static final String ННС = new String("F");
   private static final String ННд = new String("F");
   private static final float ННИ = 192.0F;
   private static final float НН9 = 11.0F;
   private static final float ННк = 8.0F;
   private static final float НН3 = 36.0F;
   private static final float НН衣 = 26.0F;
   private static final float ННХ = 26.0F;
   private static final float НН1 = 48.0F;
   private static final float ННн = 48.0F;
   private static final float НН_ = 26.0F;
   private static final float НН0 = 26.0F;
   private static final float ННу = 26.0F;
   private static final float ННI = 26.0F;
   private static final float ННы = 26.0F;
   private static final float ННш = 26.0F;
   private static final float ННц = 26.0F;
   private static final float НЩЕ = 26.0F;
   private static final float НЩЗ = 7.0F;
   private static final float НЩН = 11.0F;
   private static final float НЩЩ = 5.0F;
   private static final float НЩа = 132.0F;
   private static final float НЩс = 11.0F;
   private static final float НЩх = 192.0F;
   private static final float НЩ必 = 11.0F;
   private static final float НЩП = 10.0F;
   private static final float НЩф = 5.0F;
   private static final float НЩл = 5.0F;
   private static final float НЩД = 7.0F;
   private static final double НЩШ = 178.0;
   private static final double НЩР = 26.0;
   private static final float НЩз = 0.35F;
   private static final String НЩр = new String("r");
   private static final float НЩГ = 11.0F;
   private static final float НЩт = 4.0F;
   private static final float НЩА = 6.0F;
   private static final float НЩг = 12.0F;
   private static final float НЩЖ = 16.0F;
   private static final float НЩЭ = 4.0F;
   private static final float НЩЙ = 192.0F;
   private static final float НЩФ = 11.0F;
   private static final float НЩЮ = 11.0F;
   private static final float НЩъ = 192.0F;
   private static final float НЩЛ = 11.0F;
   private static final float НЩO = 10.0F;
   private static final String НЩТ = new String("Размер");
   private static final String НЩЧ = new String("3D");
   private static final String НЩв = new String("Размер");
   private static final float НЩж = 192.0F;
   private static final float НЩщ = 11.0F;
   private static final float НЩ7 = 22.0F;
   private static final float НЩl = 255.0F;
   private static final float НЩо = 255.0F;
   private static final float НЩЪ = 192.0F;
   private static final float НЩй = 41.0F;
   private static final float НЩЯ = 30.0F;
   private static final float НЩЦ = 18.0F;
   private static final float НЩ4 = 7.0F;
   private static final float НЩя = 12.0F;
   private static final float НЩ5 = 4.0F;
   private static final float НЩэ = 14.0F;
   private static final float НЩ2 = 14.0F;
   private static final float НЩ6 = 6.0F;
   private static final float НЩ8 = 11.0F;
   private static final float НЩю = 170.0F;
   private static final float НЩм = 4.0F;
   private static final float НЩь = 13.0F;
   private static final float НЩи = 6.5F;
   private static final float НЩе = 0.35F;
   private static final float НЩМ = 5.5F;
   private static final float НЩч = 11.0F;
   private static final float НЩп = 170.0F;
   private static final String НЩЫ = new String("Размер");
   private static final String НЩ诶 = new String("3D");
   private static final String НЩБ = new String("%.2fx");
   private static final String НЩ西 = new String("%.2f");
   private static final float НЩК = 0.96F;
   private static final float НЩ弟 = 0.04F;
   private static final float НЩО = 69.0F;
   private static final float НЩВ = 96.0F;
   private static final float НЩЬ = 0.5F;
   private static final float НЩУ = 16.0F;
   private static final float НЩб = 255.0F;
   private static final float НЩС = 14.0F;
   private static final float НЩд = 12.0F;
   private static final float НЩИ = 7.0F;
   private static final float НЩ9 = 7.0F;

   private void drawSlider(SliderSetting slider, float rowY, float opacity) {
      String valueText = formatSliderValue(slider, slider.getValue());
      float valueWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), valueText, 11);
      float labelX = this.x + 11.0F;
      float labelWidth = this.x + 192.0F - 11.0F - valueWidth - 10.0F - labelX;
      String label = slider.getName().startsWith(НЩТ) && !slider.getName().contains(НЩЧ) ? НЩв : slider.getName();
      this.drawClippedLabel(Localization.translate(label), labelX, rowY, 11, labelWidth, themeColor(ThemeColorRole.WINDOW_TEXT, opacity));
      GuiDrawing.drawText(SdfFonts.medium(), valueText, this.x + 192.0F - 11.0F - valueWidth, rowY, 11, themeColor(ThemeColorRole.WINDOW_SUR_TEXT, opacity));
      this.drawSliderTrack(slider, rowY + 22.0F, opacity);
   }

   private void drawBoolean(BooleanSetting setting, float rowY, float opacity) {
      TimedAnimation animation = this.toggleAnimations.computeIfAbsent(setting, var0 -> new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_IN_OUT));
      animation.update(setting.getValue() ? 1.0F : 0.0F);
      this.drawClippedLabel(Localization.translate(setting.getName()), this.x + 11.0F, rowY + 5.0F, 11, 132.0F, themeColor(ThemeColorRole.WINDOW_TEXT, opacity));
      this.drawToggle(rowY, animation.getValue(), opacity);
   }

   private void updateRenderTransform() {
      this.renderY = this.y;
      this.renderHeight = this.getHeight();
      this.renderScale = 0.96F + 0.04F * Math.clamp(this.openAnimation.getValue(), 0.0F, 1.0F);
   }

   public HudSettingsPopup(String title, List<Setting<?>> settings) {
      this.title = title;
      this.settings = settings;
   }

   private static float normalizedSliderValue(SliderSetting slider) {
      float range = slider.getMaximum() - slider.getMinimum();
      return range == 0.0F ? 0.0F : (slider.getValue() - slider.getMinimum()) / range;
   }

   private float unscaleMouseY(float mouseY) {
      float center = this.renderY + this.renderHeight * 0.5F;
      return center + (mouseY - center) / this.renderScale;
   }

   private float unscaleMouseX(float mouseX) {
      float center = this.x + 96.0F;
      return center + (mouseX - center) / this.renderScale;
   }

   private static String formatSliderValue(SliderSetting slider, float value) {
      if (slider.getStep() >= 1.0F) {
         return Math.round(value) + "";
      } else {
         String name = slider.getName();
         return name.startsWith(НЩЫ) && !name.contains(НЩ诶) ? String.format(Locale.US, НЩБ, value) : String.format(Locale.US, НЩ西, value);
      }
   }

   public boolean mouseClicked(float mouseX, float mouseY, int button) {
      if (!this.open) {
         return false;
      } else {
         mouseX = this.unscaleMouseX(mouseX);
         mouseY = this.unscaleMouseY(mouseY);
         this.layoutRows();
         if (button == 0) {
            for (HudSettingsPopup.Row row : this.rows) {
               if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)(this.renderY + row.y), 192.0, (double)row.height)) {
                  if (row.setting instanceof BooleanSetting toggle && row.mode == null) {
                     toggle.setValue(Boolean.valueOf(!toggle.getValue()));
                     return true;
                  }

                  if (row.setting instanceof SliderSetting slider && row.mode == null) {
                     float trackX = this.x + 11.0F;
                     float trackWidth = 170.0F;
                     float trackY = this.renderY + row.y + 22.0F;
                     if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)trackX, (double)(trackY - 8.0F), (double)trackWidth, 20.0)) {
                        this.draggedSlider = slider;
                        this.updateSliderFromMouse(slider, mouseX);
                     }

                     return true;
                  }

                  if (row.mode != null && row.setting instanceof ModeSetting modeSetting) {
                     modeSetting.select(row.mode);
                     return true;
                  }

                  if (row.mode != null && row.setting instanceof MultiToggleSetting) {
                     row.mode.setSelected(!row.mode.isSelected());
                     return true;
                  }
               }
            }
         }

         if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)this.x, (double)this.renderY, 192.0, (double)this.getHeight())) {
            return true;
         } else {
            this.close();
            return false;
         }
      }
   }

   private void drawOptionSummary(Setting<?> setting, float rowY, float opacity) {
      String selectedText;
      label28: {
         selectedText = "";
         if (setting instanceof ModeSetting modeSetting && modeSetting.getSelectedOption() != null) {
            selectedText = modeSetting.getSelectedOption().getName();
            break label28;
         }

         if (setting instanceof MultiToggleSetting multiSetting) {
            long selectedCount = multiSetting.getValue().stream().filter(SettingOption::isSelected).count();
            selectedText = selectedCount + "/" + multiSetting.getValue().size();
         }
      }

      String translatedValue = Localization.translate(selectedText);
      float valueWidth = translatedValue.isEmpty() ? 0.0F : GuiRenderContext.getTextWidth(SdfFonts.medium(), translatedValue, 11);
      float labelX = this.x + 11.0F;
      float right = this.x + 192.0F - 11.0F;
      float labelWidth = right - valueWidth - (translatedValue.isEmpty() ? 0.0F : 10.0F) - labelX;
      this.drawClippedLabel(Localization.translate(setting.getName()), labelX, rowY + 5.0F, 11, labelWidth, themeColor(ThemeColorRole.WINDOW_TEXT, opacity));
      if (!translatedValue.isEmpty()) {
         GuiDrawing.drawText(SdfFonts.medium(), translatedValue, right - valueWidth, rowY + 5.0F, 11, themeColor(ThemeColorRole.WINDOW_SUR_TEXT, opacity));
      }
   }

   private void drawClippedLabel(String text, float x, float y, int fontSize, float maximumWidth, int color) {
      if (text != null && !text.isEmpty() && !(maximumWidth <= 1.0F)) {
         if (GuiRenderContext.getTextWidth(SdfFonts.medium(), text, fontSize) <= maximumWidth) {
            GuiDrawing.drawText(SdfFonts.medium(), text, x, y, fontSize, color);
         } else {
            GuiDrawing.drawTextFaded(SdfFonts.medium(), Component.literal(text), x, y, fontSize, color, maximumWidth, 16.0F);
         }
      }
   }

   public void releaseMouse() {
      if (this.draggedSlider instanceof DiscreteSliderSetting discreteSlider) {
         discreteSlider.snapToStop();
      }

      this.draggedSlider = null;
   }

   public void toggleBeside(float anchorX, float anchorY, float anchorWidth) {
      if (this.open) {
         this.close();
      } else {
         this.layoutRows();
         float height = this.getHeight();
         float screenWidth = (float)MC.getWindow().getScreenWidth();
         float screenHeight = (float)MC.getWindow().getScreenHeight();
         float maximumX = screenWidth - 192.0F - 4.0F;
         float maximumY = screenHeight - height - 4.0F;
         float gap = 8.0F;
         float rightX = anchorX + anchorWidth + gap;
         float leftX = anchorX - 192.0F - gap;
         if (rightX <= maximumX) {
            this.x = Math.max(4.0F, rightX);
         } else if (leftX >= 4.0F) {
            this.x = Math.min(leftX, maximumX);
         } else {
            this.x = Math.clamp(rightX, 4.0F, maximumX);
         }

         this.y = Math.clamp(anchorY, 4.0F, Math.max(4.0F, maximumY));
         this.open = true;
         this.updateRenderTransform();
      }
   }

   private static int themeColor(ThemeColorRole role, float opacity) {
      int color = ThemeEditor.Я(role);
      return ColorUtils.withOpacity(color, (float)ColorUtils.alpha(color) / 255.0F * Math.clamp(opacity, 0.0F, 1.0F));
   }

   private void drawToggle(float rowY, float progress, float opacity) {
      int trackColor = ColorUtils.lerpRgbaVector(themeColor(ThemeColorRole.DEACTIVE_STATE, opacity), themeColor(ThemeColorRole.ACTIVE_STATE, opacity), progress);
      int thumbColor = ColorUtils.lerpRgbaVector(
         ColorUtils.packArgb(125, 135, 145, (double)(opacity * 255.0F)), ColorUtils.packArgb(255, 255, 255, (double)(opacity * 255.0F)), progress
      );
      float trackX = this.x + 192.0F - 41.0F;
      GuiDrawing.drawRoundedRect(trackX, rowY + 2.0F, 30.0F, 18.0F, 7.0F, trackColor);
      GuiDrawing.drawRoundedRect(trackX + 2.0F + 12.0F * progress, rowY + 4.0F, 14.0F, 14.0F, 6.0F, thumbColor);
   }

   private void drawSliderTrack(SliderSetting slider, float rowY, float opacity) {
      TimedAnimation animation = this.sliderAnimations
         .computeIfAbsent(slider, var1x -> new TimedAnimation(normalizedSliderValue(slider), 14.0F, DoubleEasings.CUBIC_OUT));
      animation.update(normalizedSliderValue(slider));
      float progress = Math.clamp(animation.getValue(), 0.0F, 1.0F);
      float trackX = this.x + 11.0F;
      float trackWidth = 170.0F;
      float trackHeight = 4.0F;
      GuiDrawing.drawRoundedRect(trackX, rowY, trackWidth, trackHeight, 2.0F, themeColor(ThemeColorRole.WINDOW_BACKGROUND_TWO, opacity));
      GuiDrawing.drawRoundedRect(trackX, rowY, Math.max(trackHeight, trackWidth * progress), trackHeight, 2.0F, themeColor(ThemeColorRole.MAIN, opacity));
      float thumbSize = 13.0F;
      float thumbX = trackX + trackWidth * progress - thumbSize / 2.0F;
      float thumbY = rowY + trackHeight / 2.0F - thumbSize / 2.0F;
      GuiDrawing.drawRoundedRect(thumbX - 1.0F, thumbY - 1.0F, thumbSize + 2.0F, thumbSize + 2.0F, 6.5F, themeColor(ThemeColorRole.MAIN, 0.35F * opacity));
      GuiDrawing.drawRoundedRect(thumbX, thumbY, thumbSize, thumbSize, 5.5F, themeColor(ThemeColorRole.CIRCLE, opacity));
   }

   private void drawOption(SettingOption option, boolean selected, float rowY, float opacity, float mouseX, float mouseY) {
      TimedAnimation selectionAnimation = this.selectionAnimations.computeIfAbsent(option, var0 -> new TimedAnimation(0.0F, 7.0F, DoubleEasings.CUBIC_IN_OUT));
      TimedAnimation hoverAnimation = this.hoverAnimations.computeIfAbsent(option, var0 -> new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
      selectionAnimation.update(selected ? 1.0F : 0.0F);
      boolean hovered = this.open && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + 7.0F), (double)rowY, 178.0, 26.0);
      hoverAnimation.update(hovered ? 1.0F : 0.0F);
      float selectionProgress = selectionAnimation.getValue();
      float hoverProgress = hoverAnimation.getValue();
      int textColor = ColorUtils.lerpRgbaVector(
         themeColor(ThemeColorRole.WINDOW_SUR_TEXT, opacity),
         themeColor(ThemeColorRole.WINDOW_TEXT, opacity),
         Math.max(selectionProgress, hoverProgress * 0.35F)
      );
      GuiDrawing.drawText(
         SdfFonts.icons(),
         НЩр,
         this.x + 11.0F + 4.0F * (1.0F - selectionProgress),
         rowY + 6.0F,
         11,
         themeColor(ThemeColorRole.MAIN, selectionProgress * opacity)
      );
      float labelX = this.x + 12.0F + 16.0F * selectionProgress + 2.0F * hoverProgress;
      this.drawClippedLabel(Localization.translate(option.getName()), labelX, rowY + 4.0F, 11, this.x + 192.0F - 11.0F - labelX, textColor);
   }

   private void render(HudRenderEvent event) {
      if (MC.player != null && MC.level != null) {
         if (!(MC.gui.screen() instanceof ChatScreen)) {
            this.close();
         }

         this.openAnimation.update(this.open ? 1.0F : 0.0F);
         float opacity = Math.clamp(this.openAnimation.getValue(), 0.0F, 1.0F);
         if (!(opacity <= 0.01F) && MC.getWindow().getScreenWidth() > 0 && MC.getWindow().getScreenHeight() > 0) {
            this.layoutRows();
            this.updateRenderTransform();
            float mouseX = this.unscaleMouseX(event.getMouseX());
            if (this.draggedSlider != null) {
               this.updateSliderFromMouse(this.draggedSlider, mouseX);
            }

            Matrix4f previousMatrix = new Matrix4f(GuiRenderContext.getMatrix());
            float previousOpacity = GuiRenderContext.getOpacity();

            try {
               GuiRenderContext.setMatrix(new Matrix4f());
               ScreenProjection.scaleAroundRect(this.x, this.renderY, 192.0F, this.renderHeight, this.renderScale);
               GuiRenderContext.setOpacity(previousOpacity * opacity);
               GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());

               try {
                  GuiDrawing.drawThemedPanel(this.x, this.renderY, 192.0F, this.renderHeight, 12.0F);
                  GuiDrawing.drawText(
                     SdfFonts.medium(), Localization.translate(this.title), this.x + 11.0F, this.renderY + 8.0F, 13, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT)
                  );
                  float iconWidth = GuiRenderContext.getTextWidth(SdfFonts.icons(), ННС, 12);
                  GuiDrawing.drawText(SdfFonts.icons(), ННд, this.x + 192.0F - 11.0F - iconWidth, this.renderY + 8.0F, 13, ThemeEditor.Я(ThemeColorRole.MAIN));

                  for (HudSettingsPopup.Row row : this.rows) {
                     float rowY = this.renderY + row.y;
                     if (row.setting instanceof BooleanSetting toggle && row.mode == null) {
                        this.drawBoolean(toggle, rowY, opacity);
                        continue;
                     }

                     if (row.setting instanceof SliderSetting slider && row.mode == null) {
                        this.drawSlider(slider, rowY, opacity);
                        continue;
                     }

                     if (row.mode == null) {
                        this.drawOptionSummary(row.setting, rowY, opacity);
                     } else {
                        boolean selected = row.setting instanceof ModeSetting modeSetting ? modeSetting.getSelectedOption() == row.mode : row.mode.isSelected();
                        this.drawOption(row.mode, selected, rowY, opacity, mouseX, this.unscaleMouseY(event.getMouseY()));
                     }
                  }
               } finally {
                  GuiDrawing.endBatch(SdfFonts.medium(), SdfFonts.icons());
                  ThemePanels.flushDeferredShine();
               }
            } finally {
               GuiRenderContext.getMatrix().set(previousMatrix);
               GuiRenderContext.setOpacity(previousOpacity);
            }
         }
      } else {
         this.close();
         this.openAnimation.reset(0.0F);
      }
   }

   private void updateSliderFromMouse(SliderSetting slider, float mouseX) {
      float trackX = this.x + 11.0F;
      float trackWidth = 170.0F;
      float value = (mouseX - trackX) / trackWidth * (slider.getMaximum() - slider.getMinimum()) + slider.getMinimum();
      if (slider.getStep() > 0.0F) {
         value = (float)MathUtils.roundToStep((double)value, (double)slider.getStep());
      }

      slider.setValue(value);
   }

   public void close() {
      if (this.draggedSlider instanceof DiscreteSliderSetting discreteSlider) {
         discreteSlider.snapToStop();
      }

      this.open = false;
      this.draggedSlider = null;
   }

   public void toggleAt(float mouseX, float mouseY) {
      if (this.open) {
         this.close();
      } else {
         this.layoutRows();
         float height = this.getHeight();
         this.x = Math.clamp(mouseX + 6.0F, 4.0F, (float)MC.getWindow().getScreenWidth() - 192.0F - 4.0F);
         this.y = Math.clamp(mouseY + 6.0F, 4.0F, (float)MC.getWindow().getScreenHeight() - height - 4.0F);
         this.open = true;
         this.updateRenderTransform();
      }
   }

   private void layoutRows() {
      this.rows.clear();
      float rowY = 36.0F;

      for (Setting setting : this.settings) {
         if (setting.getVisibility() == null || setting.getVisibility().getAsBoolean()) {
            if (setting instanceof BooleanSetting) {
               this.rows.add(new HudSettingsPopup.Row(setting, null, rowY, 26.0F));
               rowY += 26.0F;
            } else if (setting instanceof SliderSetting) {
               this.rows.add(new HudSettingsPopup.Row(setting, null, rowY, 48.0F));
               rowY += 48.0F;
            } else if (setting instanceof ModeSetting modeSetting) {
               this.rows.add(new HudSettingsPopup.Row(setting, null, rowY, 26.0F));
               rowY += 26.0F;

               for (SettingOption mode : modeSetting.getValue()) {
                  this.rows.add(new HudSettingsPopup.Row(setting, mode, rowY, 26.0F));
                  rowY += 26.0F;
               }
            } else if (setting instanceof MultiToggleSetting multiSetting) {
               this.rows.add(new HudSettingsPopup.Row(setting, null, rowY, 26.0F));
               rowY += 26.0F;

               for (SettingOption option : multiSetting.getValue()) {
                  this.rows.add(new HudSettingsPopup.Row(setting, option, rowY, 26.0F));
                  rowY += 26.0F;
               }
            }
         }
      }

      this.contentHeight = rowY + 7.0F;
   }

   private float getHeight() {
      return Math.max(69.0F, this.contentHeight);
   }

   private static record Row(Setting<?> setting, SettingOption mode, float y, float height) {
   }
}
