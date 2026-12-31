package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.joml.Vector4f;

public class DropdownModeWidget extends DropdownComponent {
   private final Setting<List<SettingOption>> setting;
   private final Map<SettingOption, Vector4f> optionBounds = new LinkedHashMap<>();
   private SettingOption bindingOption;
   private static final float Зьс = 10.0F;
   private static final float Зьх = 12.0F;
   private static final float Зь必 = 4.0F;
   private static final float ЗьП = 20.0F;
   private static final String Зьф = new String("...");
   private static final float Зьл = 12.0F;
   private static final float ЗьД = 12.0F;
   private static final float ЗьШ = 10.0F;
   private static final float ЗьР = 10.0F;
   private static final float Зьз = 10.0F;
   private static final float Зьр = 24.0F;
   private static final float ЗьГ = 22.0F;
   private static final float Зьт = 12.0F;
   private static final float ЗьА = 22.0F;
   private static final double Зьг = 2.55;
   private static final double ЗьЖ = 12.75;
   private static final double ЗьЭ = 5.1;
   private static final float ЗьЙ = 0.12F;
   private static final double ЗьФ = 5.1;
   private static final double ЗьЮ = 25.5;
   private static final double Зьъ = 10.2;
   private static final float ЗьЛ = 0.24F;
   private static final double ЗьO = 61.2;
   private static final double ЗьТ = 122.4;
   private static final double ЗьЧ = 61.2;
   private static final double Зьв = 10.2;
   private static final float Зьж = 4.0F;
   private static final float Зьщ = 4.0F;
   private static final String Зь7 = new String("...");
   private static final float Зьl = 6.0F;
   private static final float Зьо = 11.0F;
   private static final float ЗьЪ = 12.0F;
   private static final float Зьй = 12.0F;
   private static final float ЗьЯ = 12.0F;
   private static final float ЗьЦ = 10.0F;
   private static final double Зь4 = 122.4;
   private static final double Зья = 132.6;
   private static final float Зь5 = 30.0F;
   private static final float Зьэ = 10.0F;
   private static final double Зь2 = 91.8;
   private static final double Зь6 = 91.8;

   @Override
   public boolean captureBinding(int keyOrButton) {
      if (this.bindingOption == null) {
         return false;
      } else {
         this.bindingOption.getBinding().setKeyCode(keyOrButton);
         this.bindingOption = null;
         return true;
      }
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (this.isVisible() && this.contains(mouseX, mouseY)) {
         for (Entry entry : this.optionBounds.entrySet()) {
            SettingOption option = (SettingOption)entry.getKey();
            Vector4f bounds = (Vector4f)entry.getValue();
            if (option.getVisibility().getAsBoolean()
               && ScreenProjection.containsPoint(
                  (double)mouseX, (double)mouseY, (double)(this.getX() + bounds.x), (double)(this.getY() + bounds.y), (double)bounds.z, (double)bounds.w
               )) {
               if (button == 0) {
                  if (this.setting instanceof ModeSetting mode) {
                     mode.select(option);
                  } else {
                     option.setSelected(!option.isSelected());
                  }
               } else if (button == 2) {
                  this.bindingOption = option;
               }

               return;
            }
         }
      }
   }

   @Override
   public float getHeight() {
      if (this.bindingOption != null && !this.bindingOption.getVisibility().getAsBoolean()) {
         this.bindingOption = null;
      }

      this.optionBounds.clear();
      float cursorX = 10.0F;
      float cursorY = SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) + 4.0F;
      float availableWidth = Math.max(1.0F, this.getWidth() - 20.0F);

      for (SettingOption option : this.setting.getValue()) {
         if (option.getVisibility().getAsBoolean()) {
            String label = this.bindingOption == option
               ? "Bind: " + (option.getBinding().getKeyCode() == -1 ? Зьф : KeyDisplayNames.getLabel(option.getBinding().getKeyCode()))
               : option.getName();
            float optionWidth = Math.min(availableWidth, SdfFonts.suisseIntl().getRenderer().getWidth(label, 12.0F, 0.0F) + 12.0F);
            if (cursorX > 10.0F && cursorX + optionWidth > this.getWidth() - 10.0F) {
               cursorX = 10.0F;
               cursorY += 24.0F;
            }

            this.optionBounds.put(option, new Vector4f(cursorX, cursorY, optionWidth, 22.0F));
            cursorX += optionWidth + 2.0F;
         }
      }

      return this.optionBounds.isEmpty() ? SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) : cursorY + 22.0F;
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      this.getHeight();
      int accentColor = ThemeEditor.Я(ThemeColorRole.MAIN);

      for (Entry entry : this.optionBounds.entrySet()) {
         SettingOption option = (SettingOption)entry.getKey();
         Vector4f bounds = (Vector4f)entry.getValue();
         boolean selected = this.setting instanceof ModeSetting mode ? mode.getSelectedOption() == option : option.isSelected();
         option.getSelectionAnimation().update(selected ? 1.0F : 0.0F);
         float selectionProgress = option.getSelectionAnimation().getValue();
         int fillColor = ColorUtils.lerpRgbaVector(
            ThemeAlphaColors.outline(2.55 + 12.75 * (double)selectionProgress),
            ColorUtils.lerpRgbaVector(ThemeAlphaColors.outline(5.1), ColorUtils.withOpacity(accentColor, 0.12F), selectionProgress),
            opacity
         );
         int outlineColor = ColorUtils.lerpRgbaVector(
            ThemeAlphaColors.outline(5.1 + 25.5 * (double)selectionProgress),
            ColorUtils.lerpRgbaVector(ThemeAlphaColors.outline(10.2), ColorUtils.withOpacity(accentColor, 0.24F), selectionProgress),
            opacity
         );
         int textColor = ThemeAlphaColors.text(
            61.2 + 122.4 * (double)opacity + 61.2 * (double)selectionProgress + 10.2 * (double)selectionProgress * (double)opacity
         );
         GuiRenderContext.drawRoundedRect(this.getX() + bounds.x, this.getY() + bounds.y, bounds.z, bounds.w, 4.0F, fillColor);
         GuiRenderContext.drawOutline(this.getX() + bounds.x, this.getY() + bounds.y, bounds.z, bounds.w, 1.0F, 4.0F, outlineColor);
         String label = this.bindingOption == option
            ? "Bind: " + (option.getBinding().getKeyCode() == -1 ? Зь7 : KeyDisplayNames.getLabel(option.getBinding().getKeyCode()))
            : option.getName();
         GuiRenderContext.drawMarqueeText(
            SdfFonts.suisseIntl(),
            label,
            this.getX() + bounds.x + 6.0F,
            this.getY() + bounds.y + 11.0F - SdfFonts.suisseIntl().getRenderer().getLineBoxHeight(12.0F) / 2.0F,
            12,
            textColor,
            ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)(this.getX() + bounds.x), (double)(this.getY() + bounds.y), (double)bounds.z, (double)bounds.w
            ),
            Math.max(0.0F, bounds.z - 12.0F)
         );
      }

      String countLabel = this.setting instanceof MultiToggleSetting
         ? this.setting.getValue().stream().filter(SettingOption::isSelected).count() + "/" + this.setting.getValue().size()
         : "";
      float countWidth = SdfFonts.suisseIntl().getRenderer().getWidth(countLabel, 12.0F, 0.0F);
      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(),
         this.setting.getName(),
         this.getX() + 10.0F,
         this.getY(),
         12,
         ThemeAlphaColors.text(122.4 + 132.6 * (double)opacity),
         this.contains(mouseX, mouseY),
         Math.max(0.0F, this.getWidth() - countWidth - 30.0F)
      );
      if (!countLabel.isEmpty()) {
         GuiRenderContext.drawText(
            SdfFonts.suisseIntl(),
            countLabel,
            this.getX() + this.getWidth() - countWidth - 10.0F,
            this.getY(),
            12,
            ThemeAlphaColors.text(91.8 + 91.8 * (double)opacity)
         );
      }
   }

   public DropdownModeWidget(Setting<List<SettingOption>> setting) {
      this.setting = setting;
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      if (this.bindingOption == null) {
         return false;
      } else {
         if (key != 256) {
            this.bindingOption.getBinding().setKeyCode(key == 261 ? -1 : key);
         }

         this.bindingOption = null;
         return true;
      }
   }

   @Override
   public void clearFocus() {
      this.bindingOption = null;
   }
}
