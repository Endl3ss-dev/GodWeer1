package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.awt.Color;
import java.util.Locale;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class DropdownColorWidget extends DropdownComponent {
   private static DropdownColorWidget activePicker;
   private final ColorSetting setting;
   private final TimedAnimation openAnimation = new TimedAnimation(0.0F, 11.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation hoverAnimation = new TimedAnimation(0.0F, 15.0F);
   private boolean open;
   private boolean editingHex;
   private boolean selectAllHex;
   private String hexText = "";
   private int dragTarget;
   private float hue;
   private float saturation;
   private float brightness;
   private float alpha;
   private float popupX;
   private float popupY;
   private static final float Зч = 188.0F;
   private static final float Зп = 0.0F;
   private static final float ЗЫ = 0.0F;
   private static final float field_417_8bf6__float = 0.0F;
   private static final float field_417_411__float = 0.0F;
   private static final float З西 = 0.0F;
   private int lastColor;
   private static final float Е西б = 11.0F;
   private static final float Е西С = 15.0F;
   private static final float Е西д = 24.0F;
   private static final float Е西И = 255.0F;
   private static final float Е西9 = 10.0F;
   private static final float Е西к = 5.0F;
   private static final float Е西3 = 56.0F;
   private static final float Е西衣 = 35.0F;
   private static final float Е西Х = 3.0F;
   private static final float Е西1 = 25.0F;
   private static final float Е西н = 18.0F;
   private static final float Е西_ = 6.0F;
   private static final float Е西0 = 0.1F;
   private static final float Е西у = 5.0F;
   private static final float Е西I = 21.0F;
   private static final float Е西ы = 14.0F;
   private static final float Е西ш = 4.0F;
   private static final float Е西ц = 3.0F;
   private static final float ЕКЕ = 25.0F;
   private static final float ЕКЗ = 18.0F;
   private static final float ЕКН = 6.0F;
   private static final float ЕКЩ = 0.3F;
   private static final float ЕКа = 0.65F;
   private static final float ЕКс = 210.0F;
   private static final float ЕКх = 190.0F;
   private static final float ЕК必 = 10.0F;
   private static final float ЕКП = 168.0F;
   private static final float ЕКф = 0.005F;
   private static final float ЕКл = 0.005F;
   private static final float ЕКД = 0.1F;
   private static final float ЕКШ = 0.1F;
   private static final float ЕКР = 12.0F;
   private static final float ЕКз = 188.0F;
   private static final float ЕКр = 8.0F;
   private static final float ЕКГ = 188.0F;
   private static final float ЕКт = 12.0F;
   private static final float ЕКА = 8.0F;
   private static final float ЕКг = 8.0F;
   private static final float ЕКЖ = 188.0F;
   private static final float ЕКЭ = 8.0F;
   private static final float ЕКЙ = 8.0F;
   private static final float ЕКФ = 8.0F;
   private static final float ЕКЮ = 8.0F;
   private static final float ЕКъ = 20.0F;
   private static final float ЕКЛ = 12.0F;
   private static final float ЕКO = 188.0F;
   private static final float ЕКТ = 10.0F;
   private static final float ЕКЧ = 10.0F;
   private static final float ЕКв = 11.0F;
   private static final float ЕКж = 145.0F;
   private static final String ЕКщ = new String("s");
   private static final float ЕК7 = 188.0F;
   private static final float ЕКl = 23.0F;
   private static final float ЕКо = 12.0F;
   private static final float ЕКЪ = 34.0F;
   private static final float ЕКй = 90.0F;
   private static final float ЕКЯ = 5.0F;
   private static final float ЕКЦ = 90.0F;
   private static final float ЕК4 = 5.0F;
   private static final int ЕКя = 16777215;
   private static final int ЕК5 = 16777215;
   private static final float ЕКэ = 90.0F;
   private static final float ЕК2 = 5.0F;
   private static final int ЕК6 = -16777216;
   private static final int ЕК8 = -16777216;
   private static final float ЕКю = 4.0F;
   private static final float ЕКм = 4.0F;
   private static final float ЕКь = 90.0F;
   private static final float ЕКи = 4.0F;
   private static final float ЕКе = 86.0F;
   private static final float ЕКМ = 4.5F;
   private static final float ЕКч = 4.5F;
   private static final float ЕКп = 9.0F;
   private static final float ЕКЫ = 9.0F;
   private static final float ЕК诶 = 1.5F;
   private static final float ЕКБ = 4.5F;
   private static final int ЕК西 = -872415232;
   private static final float ЕКК = 3.5F;
   private static final float ЕК弟 = 3.5F;
   private static final float ЕКО = 7.0F;
   private static final float ЕКВ = 7.0F;
   private static final float ЕКЬ = 1.5F;
   private static final float ЕКУ = 3.5F;
   private static final float ЕКб = 136.0F;
   private static final float ЕКС = 10.0F;
   private static final float ЕКд = 5.0F;
   private static final String ЕКИ = new String("hud/hue");
   private static final float ЕК9 = 3.0F;
   private static final float ЕКк = 3.0F;
   private static final float ЕК3 = 136.0F;
   private static final float ЕК衣 = 5.0F;
   private static final float ЕКХ = 158.0F;
   private static final float ЕК1 = 5.0F;
   private static final float ЕКн = 5.0F;
   private static final int ЕК_ = -12500671;
   private static final int ЕК0 = -8947849;
   private static final int ЕКу = 16777215;
   private static final float ЕКI = 158.0F;
   private static final float ЕКы = 10.0F;
   private static final int ЕКш = -16777216;
   private static final int ЕКц = -16777216;
   private static final float Е弟Е = 3.0F;
   private static final float Е弟З = 3.0F;
   private static final float Е弟Н = 158.0F;
   private static final float Е弟Щ = 22.0F;
   private static final float Е弟а = 5.0F;
   private static final float Е弟с = 0.18F;
   private static final float Е弟х = 0.07F;
   private static final float Е弟必 = 22.0F;
   private static final float Е弟П = 5.0F;
   private static final long Е弟ф = 1000L;
   private static final long Е弟л = 500L;
   private static final String Е弟Д = new String("|");
   private static final float Е弟Ш = 8.0F;
   private static final float Е弟Р = 6.0F;
   private static final float Е弟з = 2.5F;
   private static final float Е弟р = 5.0F;
   private static final float Е弟Г = 14.0F;
   private static final float Е弟т = 2.5F;
   private static final float Е弟А = 2.5F;
   private static final float Е弟г = 5.0F;
   private static final float Е弟Ж = 14.0F;
   private static final float Е弟Э = 2.5F;
   private static final int Е弟Й = -1291845632;
   private static final String Е弟Ф = new String("#%08X");
   private static final String Е弟Ю = new String("#%06X");
   private static final int Е弟ъ = 16777215;
   private static final double Е弟Л = 188.0;
   private static final float Е弟O = 188.0F;
   private static final float Е弟Т = 30.0F;
   private static final float Е弟Ч = 4.0F;
   private static final double Е弟в = 24.0;
   private static final double Е弟ж = 24.0;
   private static final double Е弟щ = 22.0;
   private static final float Е弟7 = 34.0F;
   private static final double Е弟l = 90.0;
   private static final float Е弟о = 136.0F;
   private static final float Е弟Ъ = 4.0F;
   private static final double Е弟й = 18.0;
   private static final float Е弟Я = 158.0F;
   private static final float Е弟Ц = 4.0F;
   private static final double Е弟4 = 18.0;
   private static final float Е弟я = 34.0F;
   private static final float Е弟5 = 90.0F;
   private static final float Е弟э = 255.0F;
   private static final int Е弟2 = 16777215;
   private static final String Е弟6 = new String("^#");
   private static final String Е弟8 = new String("[0-9a-fA-F]{6}|[0-9a-fA-F]{8}");
   private static final int Е弟ю = -16777216;
   private static final double Е弟м = 188.0;
   private static final float Е弟ь = 136.0F;
   private static final float Е弟и = 4.0F;
   private static final double Е弟е = 18.0;
   private static final float Е弟М = 0.01F;
   private static final float Е弟ч = 158.0F;
   private static final float Е弟п = 4.0F;
   private static final float Е弟Ы = 158.0F;
   private static final float Е弟诶 = 14.0F;
   private static final float Е弟Б = 0.01F;
   private static final float Е弟西 = 34.0F;
   private static final float Е弟К = 34.0F;
   private static final float Е弟弟 = 90.0F;
   private static final float Е弟О = 0.01F;
   private static final String Е弟В = new String("[0-9a-fA-F#]+");

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      return activePicker == this && keyPressedActive(key, modifiers);
   }

   private void updateFromMouse(float mouseX, float mouseY) {
      float fraction = Math.clamp((mouseX - this.getPickerX()) / this.getPickerWidth(), 0.0F, 1.0F);
      if (this.dragTarget == 1) {
         this.saturation = fraction;
         this.brightness = 1.0F - Math.clamp((mouseY - this.popupY - 34.0F) / 90.0F, 0.0F, 1.0F);
      } else if (this.dragTarget == 2) {
         this.hue = fraction;
      } else if (this.dragTarget == 3) {
         this.alpha = fraction;
      }

      this.applyColor();
   }

   public static void releaseActive(int button) {
      if (activePicker != null && button == 0) {
         activePicker.dragTarget = 0;
      }
   }

   public static boolean scrollActive(float mouseX, float mouseY, double amount) {
      if (activePicker != null && activePicker.open) {
         if (!ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)activePicker.popupX, (double)activePicker.popupY, 188.0, (double)activePicker.getPopupHeight()
         )) {
            closeActive(false);
            return false;
         } else {
            if (ScreenProjection.containsPoint(
               (double)mouseX,
               (double)mouseY,
               (double)activePicker.getPickerX(),
               (double)(activePicker.popupY + 136.0F - 4.0F),
               (double)activePicker.getPickerWidth(),
               18.0
            )) {
               activePicker.hue = Math.clamp(activePicker.hue + (float)amount * 0.01F, 0.0F, 1.0F);
            } else if (activePicker.setting.allowsAlpha() && mouseY >= activePicker.popupY + 158.0F - 4.0F && mouseY <= activePicker.popupY + 158.0F + 14.0F) {
               activePicker.alpha = Math.clamp(activePicker.alpha + (float)amount * 0.01F, 0.0F, 1.0F);
            } else if (mouseY >= activePicker.popupY + 34.0F && mouseY <= activePicker.popupY + 34.0F + 90.0F) {
               activePicker.brightness = Math.clamp(activePicker.brightness + (float)amount * 0.01F, 0.0F, 1.0F);
            }

            activePicker.applyColor();
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean typeActive(String text) {
      if (activePicker != null && activePicker.open) {
         if (activePicker.editingHex && text.matches(Е弟В)) {
            String candidate = (activePicker.selectAllHex ? "" : activePicker.hexText) + text;
            if (candidate.length() <= 9) {
               activePicker.hexText = candidate;
               activePicker.selectAllHex = false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean isVisible() {
      return this.setting.getVisibility().getAsBoolean();
   }

   private void commitHex() {
      String hexDigits = this.hexText.trim().replaceFirst(Е弟6, "");
      if (hexDigits.matches(Е弟8)) {
         int color = (int)Long.parseLong(hexDigits, 16);
         if (hexDigits.length() == 6 || !this.setting.allowsAlpha()) {
            color |= -16777216;
         }

         this.setting.setValue(Integer.valueOf(color));
         this.syncFromSetting();
      }
   }

   private float getPickerWidth() {
      return 168.0F;
   }

   public static boolean dragActive(float mouseX, float mouseY, int button) {
      if (activePicker != null && activePicker.open && activePicker.dragTarget != 0 && button == 0) {
         activePicker.updateFromMouse(mouseX, mouseY);
         return true;
      } else {
         return false;
      }
   }

   private void drawSliderHandle(float x, float y) {
      GuiRenderContext.drawRoundedRect(x - 2.5F, y, 5.0F, 14.0F, 2.5F, -1);
      GuiRenderContext.drawOutline(x - 2.5F, y, 5.0F, 14.0F, 1.0F, 2.5F, -1291845632);
   }

   private float getPickerX() {
      return this.popupX + 10.0F;
   }

   private void renderPopup(float mouseX, float mouseY) {
      if (this.setting.getValue() != this.lastColor) {
         this.syncFromSetting();
      }

      this.openAnimation.update(this.open ? 1.0F : 0.0F);
      float openProgress = this.openAnimation.getValue();
      if (!(openProgress < 0.005F)) {
         float screenScale = MinecraftAccess.MC.gui.screen() instanceof DropdownGuiScreen screen ? screen.toScreenPosition(1.0F, 1.0F).x : 1.0F;
         float screenWidth = (float)MinecraftAccess.MC.getWindow().getScreenWidth() / Math.max(0.1F, screenScale);
         float screenHeight = (float)MinecraftAccess.MC.getWindow().getScreenHeight() / Math.max(0.1F, screenScale);
         this.popupX = this.getX() + this.getWidth() + 12.0F;
         if (this.popupX + 188.0F > screenWidth - 8.0F) {
            this.popupX = this.getX() - 188.0F - 12.0F;
         }

         this.popupX = Math.clamp(this.popupX, 8.0F, Math.max(8.0F, screenWidth - 188.0F - 8.0F));
         float targetY = Math.clamp(this.getY() - 8.0F, 8.0F, Math.max(8.0F, screenHeight - this.getPopupHeight() - 20.0F));
         this.popupY = targetY + (1.0F - openProgress) * 12.0F;
         float previousOpacity = GuiRenderContext.getOpacity();
         GuiRenderContext.setOpacity(previousOpacity * openProgress);

         try {
            ThemePanels.drawGlassCard(this.popupX, this.popupY, 188.0F, this.getPopupHeight(), 10.0F);
            GuiRenderContext.drawMarqueeText(
               SdfFonts.medium(), this.setting.getName(), this.popupX + 10.0F, this.popupY + 11.0F, 11, ThemeEditor.Я(ThemeColorRole.TEXT), true, 145.0F
            );
            GuiRenderContext.drawText(SdfFonts.icons(), ЕКщ, this.popupX + 188.0F - 23.0F, this.popupY + 12.0F, 9, ThemeEditor.Я(ThemeColorRole.SUR_TEXT));
            float pickerX = this.getPickerX();
            float pickerWidth = this.getPickerWidth();
            float saturationY = this.popupY + 34.0F;
            int hueColor = Color.HSBtoRGB(this.hue, 1.0F, 1.0F);
            GuiRenderContext.drawRoundedRect(pickerX, saturationY, pickerWidth, 90.0F, 5.0F, hueColor);
            GuiRenderContext.drawRoundedRect(pickerX, saturationY, pickerWidth, 90.0F, 5.0F, new Vector4i(-1, -1, 16777215, 16777215));
            GuiRenderContext.drawRoundedRect(pickerX, saturationY, pickerWidth, 90.0F, 5.0F, new Vector4i(-16777216, 0, -16777216, 0));
            float selectionX = pickerX + Math.clamp(this.saturation * pickerWidth, 4.0F, pickerWidth - 4.0F);
            float selectionY = saturationY + Math.clamp((1.0F - this.brightness) * 90.0F, 4.0F, 86.0F);
            GuiRenderContext.drawOutline(selectionX - 4.5F, selectionY - 4.5F, 9.0F, 9.0F, 1.5F, 4.5F, -872415232);
            GuiRenderContext.drawOutline(selectionX - 3.5F, selectionY - 3.5F, 7.0F, 7.0F, 1.5F, 3.5F, -1);
            GuiRenderContext.drawTexture(pickerX, this.popupY + 136.0F, pickerWidth, 10.0F, new Vector4f(5.0F), -1, ResourceIdentifiers.image(ЕКИ));
            this.drawSliderHandle(pickerX + Math.clamp(this.hue * pickerWidth, 3.0F, pickerWidth - 3.0F), this.popupY + 136.0F - 2.0F);
            if (this.setting.allowsAlpha()) {
               for (int row = 0; row < 2; row++) {
                  for (int column = 0; column < (int)Math.ceil((double)(pickerWidth / 5.0F)); column++) {
                     GuiRenderContext.drawRoundedRect(
                        pickerX + (float)(column * 5),
                        this.popupY + 158.0F + (float)(row * 5),
                        Math.min(5.0F, pickerWidth - (float)(column * 5)),
                        5.0F,
                        0.0F,
                        (row + column) % 2 == 0 ? -12500671 : -8947849
                     );
                  }
               }

               int rgb = this.setting.getValue() & 16777215;
               GuiRenderContext.drawRoundedRect(
                  pickerX, this.popupY + 158.0F, pickerWidth, 10.0F, 0.0F, new Vector4i(rgb, rgb, rgb | 0xFF000000, rgb | 0xFF000000)
               );
               this.drawSliderHandle(pickerX + Math.clamp(this.alpha * pickerWidth, 3.0F, pickerWidth - 3.0F), this.popupY + 158.0F - 2.0F);
            }

            GuiRenderContext.drawRoundedRect(
               pickerX,
               this.getHexInputY(),
               pickerWidth,
               22.0F,
               5.0F,
               ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), this.editingHex ? 0.18F : 0.07F)
            );
            GuiRenderContext.drawOutline(pickerX, this.getHexInputY(), pickerWidth, 22.0F, 1.0F, 5.0F, ThemeEditor.Я(ThemeColorRole.OUTLINE));
            String hexLabel = this.editingHex ? this.hexText + (System.currentTimeMillis() % 1000L < 500L ? Е弟Д : "") : this.formatHex();
            GuiRenderContext.drawText(SdfFonts.suisseIntl(), hexLabel, pickerX + 8.0F, this.getHexInputY() + 6.0F, 11, ThemeEditor.Я(ThemeColorRole.TEXT));
         } finally {
            GuiRenderContext.setOpacity(previousOpacity);
         }
      }
   }

   private float getHexInputY() {
      return this.popupY + (float)(this.setting.allowsAlpha() ? 180 : 158);
   }

   @Override
   public void clearFocus() {
      this.dragTarget = 0;
   }

   public DropdownColorWidget(ColorSetting setting) {
      this.setting = setting;
      this.setHeight(24.0F);
      this.syncFromSetting();
   }

   private void syncFromSetting() {
      this.lastColor = this.setting.getValue();
      float[] hsb = Color.RGBtoHSB(this.lastColor >> 16 & 0xFF, this.lastColor >> 8 & 0xFF, this.lastColor & 0xFF, null);
      this.hue = hsb[0];
      this.saturation = hsb[1];
      this.brightness = hsb[2];
      this.alpha = this.setting.allowsAlpha() ? (float)(this.lastColor >>> 24) / 255.0F : 1.0F;
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      if (this.setting.getValue() != this.lastColor) {
         this.syncFromSetting();
      }

      this.hoverAnimation.update(!this.contains(mouseX, mouseY) && !this.open ? 0.0F : 1.0F);
      float x = this.getX();
      float y = this.getY();
      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(),
         this.setting.getName(),
         x + 10.0F,
         y + 5.0F,
         12,
         ThemeEditor.Я(ThemeColorRole.TEXT),
         this.contains(mouseX, mouseY),
         Math.max(0.0F, this.getWidth() - 56.0F)
      );
      float previewX = x + this.getWidth() - 35.0F;
      GuiRenderContext.drawRoundedRect(previewX, y + 3.0F, 25.0F, 18.0F, 6.0F, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.TEXT), 0.1F));
      GuiRenderContext.drawRoundedRect(previewX + 2.0F, y + 5.0F, 21.0F, 14.0F, 4.0F, this.setting.getValue());
      GuiRenderContext.drawOutline(
         previewX,
         y + 3.0F,
         25.0F,
         18.0F,
         1.0F,
         6.0F,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.3F + this.hoverAnimation.getValue() * 0.65F)
      );
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (button == 0) {
         this.dragTarget = 0;
      }
   }

   public static void renderActive(float mouseX, float mouseY) {
      if (activePicker != null) {
         activePicker.renderPopup(mouseX, mouseY);
         if (!activePicker.open && activePicker.openAnimation.getValue() < 0.005F) {
            activePicker = null;
         }
      }
   }

   private String formatHex() {
      return String.format(
         Locale.ROOT, this.setting.allowsAlpha() ? Е弟Ф : Е弟Ю, this.setting.allowsAlpha() ? this.setting.getValue() : this.setting.getValue() & 16777215
      );
   }

   private float getPopupHeight() {
      return this.setting.allowsAlpha() ? 210.0F : 190.0F;
   }

   private void clickPopup(float mouseX, float mouseY, int button) {
      if (button == 0) {
         if (ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.popupX + 188.0F - 30.0F), (double)(this.popupY + 4.0F), 24.0, 24.0)) {
            closeActive(false);
         } else if (ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)this.getPickerX(), (double)this.getHexInputY(), (double)this.getPickerWidth(), 22.0
         )) {
            this.editingHex = true;
            this.selectAllHex = true;
            this.hexText = this.formatHex();
         } else {
            if (this.editingHex) {
               this.commitHex();
            }

            this.editingHex = false;
            if (ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)this.getPickerX(), (double)(this.popupY + 34.0F), (double)this.getPickerWidth(), 90.0
            )) {
               this.dragTarget = 1;
            } else if (ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)this.getPickerX(), (double)(this.popupY + 136.0F - 4.0F), (double)this.getPickerWidth(), 18.0
            )) {
               this.dragTarget = 2;
            } else if (this.setting.allowsAlpha()
               && ScreenProjection.containsPoint(
                  (double)mouseX, (double)mouseY, (double)this.getPickerX(), (double)(this.popupY + 158.0F - 4.0F), (double)this.getPickerWidth(), 18.0
               )) {
               this.dragTarget = 3;
            }

            if (this.dragTarget != 0) {
               this.updateFromMouse(mouseX, mouseY);
            }
         }
      }
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (button == 0 && this.isVisible() && this.contains(mouseX, mouseY)) {
         if (activePicker == this && this.open) {
            closeActive(false);
         } else {
            closeActive(true);
            activePicker = this;
            this.open = true;
            this.openAnimation.reset(0.0F);
            this.syncFromSetting();
         }
      }
   }

   private void applyColor() {
      this.lastColor = Math.round(this.alpha * 255.0F) << 24 | Color.HSBtoRGB(this.hue, this.saturation, this.brightness) & 16777215;
      this.setting.setValue(Integer.valueOf(this.lastColor));
   }

   public static boolean hasActivePicker() {
      return activePicker != null && activePicker.open;
   }

   public static void closeActive(boolean discardReference) {
      if (activePicker != null) {
         if (activePicker.editingHex) {
            activePicker.commitHex();
         }

         activePicker.editingHex = false;
         activePicker.dragTarget = 0;
         activePicker.open = false;
         if (discardReference) {
            activePicker = null;
         }
      }
   }

   public static boolean clickActive(float mouseX, float mouseY, int button) {
      if (activePicker != null && activePicker.open) {
         DropdownColorWidget picker = activePicker;
         if (ScreenProjection.containsPoint(
            (double)mouseX, (double)mouseY, (double)picker.popupX, (double)picker.popupY, 188.0, (double)picker.getPopupHeight()
         )) {
            picker.clickPopup(mouseX, mouseY, button);
            return true;
         } else {
            boolean overWidget = picker.contains(mouseX, mouseY);
            closeActive(false);
            return overWidget;
         }
      } else {
         return false;
      }
   }

   public static boolean keyPressedActive(int key, int modifiers) {
      if (activePicker != null && activePicker.open) {
         boolean controlDown = (modifiers & 2) != 0;
         if (key == 256) {
            closeActive(false);
         } else if (controlDown && key == 67) {
            MinecraftAccess.MC.keyboardHandler.setClipboard(activePicker.formatHex());
         } else if (controlDown && key == 86) {
            activePicker.hexText = MinecraftAccess.MC.keyboardHandler.getClipboard().trim();
            activePicker.commitHex();
            activePicker.hexText = activePicker.formatHex();
         } else if (controlDown && key == 65 && activePicker.editingHex) {
            activePicker.selectAllHex = true;
         } else if (key == 261 && !activePicker.editingHex) {
            activePicker.setting.setValue(Integer.valueOf(activePicker.setting.getDefaultColor()));
            activePicker.syncFromSetting();
         } else if (!activePicker.editingHex || key != 257 && key != 335) {
            if (activePicker.editingHex && (key == 259 || key == 261)) {
               String text = activePicker.hexText;
               activePicker.hexText = !activePicker.selectAllHex && key != 261 && !text.isEmpty() ? text.substring(0, text.length() - 1) : "";
               activePicker.selectAllHex = false;
            }
         } else {
            activePicker.commitHex();
            activePicker.editingHex = false;
         }

         return true;
      } else {
         return false;
      }
   }
}
