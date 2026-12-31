package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.joml.Vector2f;
import org.joml.Vector4i;

public final class DropdownThemePanel extends DropdownCategoryPanel implements MinecraftAccess {
   private final List<DropdownComponent> colorWidgets = new ArrayList<>();
   private final List<DropdownThemePanel.ThemeRow> rows = new ArrayList<>();
   private final TimedAnimation tabAnimation = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation nameFocusAnimation = new TimedAnimation(0.0F, 10.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation contentAnimation = new TimedAnimation(1.0F, 8.0F, DoubleEasings.CUBIC_OUT);
   private final TimedAnimation createPulseAnimation = new TimedAnimation(0.0F, 4.0F, DoubleEasings.CUBIC_OUT);
   private final Map<String, TimedAnimation> hoverAnimations = new HashMap<>();
   private final Map<ThemePalette, TimedAnimation> deletionAnimations = new HashMap<>();
   private boolean editingColors;
   private boolean editingName;
   private String themeName = "";
   private float settingsContentHeight;
   private static final float Нщг = 10.0F;
   private static final float НщЖ = 10.0F;
   private static final float НщЭ = 8.0F;
   private static final float НщЙ = 4.0F;
   private static final float НщФ = 122.0F;
   private static final float НщЮ = 130.0F;
   private static final float Нщъ = 8.0F;
   private static final float НщЛ = 16.0F;
   private static final float НщO = 24.0F;
   private static final float НщТ = 0.5F;
   private static final float НщЧ = 8.0F;
   private static final float Нщв = 8.0F;
   private static final float Нщж = 51.0F;
   private static final float Нщщ = 27.0F;
   private static final float Нщ7 = 6.0F;
   private static final float Нщl = 0.22F;
   private static final String Нщо = new String("Темы");
   private static final String НщЪ = new String("\ue13a");
   private static final float Нщй = 8.0F;
   private static final float НщЯ = 51.0F;
   private static final String НщЦ = new String("Цвета");
   private static final String Нщ4 = new String("\ue13b");
   private static final float Нщя = 16.0F;
   private static final float Нщ5 = 51.0F;
   private static final float Нщэ = 8.0F;
   private static final float Нщ2 = 86.0F;
   private static final float Нщ6 = 16.0F;
   private static final float Нщ8 = 27.0F;
   private static final float Нщю = 6.0F;
   private static final float Нщм = 0.08F;
   private static final float Нщь = 0.1F;
   private static final float Нщи = 8.0F;
   private static final float Нще = 86.0F;
   private static final float НщМ = 16.0F;
   private static final float Нщч = 27.0F;
   private static final float Нщп = 6.0F;
   private static final float НщЫ = 0.6F;
   private static final float Нщ诶 = 0.4F;
   private static final String НщБ = new String("Своя тема");
   private static final float Нщ西 = 16.0F;
   private static final float НщК = 93.0F;
   private static final float Нщ弟 = 5.0F;
   private static final String НщО = new String("Название темы");
   private static final long НщВ = 1000L;
   private static final long НщЬ = 500L;
   private static final String НщУ = new String("|");
   private static final float Нщб = 16.0F;
   private static final float НщС = 93.0F;
   private static final float Нщд = 5.0F;
   private static final float НщИ = 63.0F;
   private static final String Нщ9 = new String("+");
   private static final float Нщк = 29.0F;
   private static final float Нщ3 = 89.0F;
   private static final float Нщ衣 = 18.0F;
   private static final float НщХ = 8.0F;
   private static final float Нщ1 = 16.0F;
   private static final float Нщн = 4.0F;
   private static final float Нщ_ = 8.0F;
   private static final float Нщ0 = 16.0F;
   private static final float Нщу = 8.0F;
   private static final String НщI = new String("Создай свою тему");
   private static final float Нщы = 15.0F;
   private static final float Нщш = 8.0F;
   private static final String Нщц = new String("для настройки цветов");
   private static final float Н7Е = 15.0F;
   private static final float Н7З = 25.0F;
   private static final float Н7Н = 48.0F;
   private static final float Н7Щ = 38.0F;
   private static final float Н7а = 8.0F;
   private static final String Н7с = new String("Готовые темы");
   private static final float Н7х = 14.0F;
   private static final float Н7必 = 4.0F;
   private static final float Н7П = 26.0F;
   private static final float Н7ф = 38.0F;
   private static final float Н7л = 5.0F;
   private static final double Н7Д = 27.0;
   private static final float Н7Ш = 27.0F;
   private static final float Н7Р = 6.0F;
   private static final float Н7з = 0.08F;
   private static final float Н7р = 0.025F;
   private static final float Н7Г = 12.0F;
   private static final float Н7т = 16.0F;
   private static final float Н7А = 0.5F;
   private static final float Н7г = 13.5F;
   private static final float Н7Ж = 12.0F;
   private static final float Н7Э = 30.0F;
   private static final float Н7Й = 7.0F;
   private static final float Н7Ф = 38.0F;
   private static final float Н7Ю = 20.0F;
   private static final float Н7ъ = 8.0F;
   private static final float Н7Л = 16.0F;
   private static final double Н7O = 32.0;
   private static final String Н7Т = new String("theme:");
   private static final String Н7Ч = new String("preset:");
   private static final float Н7в = 8.0F;
   private static final float Н7ж = 16.0F;
   private static final float Н7щ = 32.0F;
   private static final float Н77 = 6.0F;
   private static final float Н7l = 0.2F;
   private static final float Н7о = 0.04F;
   private static final float Н7Ъ = 0.08F;
   private static final float Н7й = 14.0F;
   private static final float Н7Я = 7.0F;
   private static final float Н7Ц = 20.0F;
   private static final float Н74 = 18.0F;
   private static final float Н7я = 4.0F;
   private static final float Н75 = 42.0F;
   private static final float Н7э = 9.0F;
   private static final float Н72 = 36.0F;
   private static final float Н76 = 5.0F;
   private static final double Н78 = 23.0;
   private static final double Н7ю = 22.0;
   private static final double Н7м = 255.0;
   private static final float Н7ь = 36.0F;
   private static final float Н7и = 5.0F;
   private static final float Н7е = 23.0F;
   private static final float Н7М = 22.0F;
   private static final float Н7ч = 5.0F;
   private static final float Н7п = 0.04F;
   private static final float Н7Ы = 0.1F;
   private static final String Н7诶 = new String("\ue138");
   private static final float Н7Б = 32.0F;
   private static final String Н7西 = new String("\ue138");
   private static final float Н7К = 16.0F;
   private static final float Н7弟 = 11.0F;
   private static final float Н7О = 5.0F;
   private static final float Н7В = 24.0F;
   private static final float Н7Ь = 0.5F;
   private static final float Н7У = 8.0F;
   private static final float Н7б = 51.0F;
   private static final float Н7С = 16.0F;
   private static final double Н7д = 27.0;
   private static final float Н7И = 16.0F;
   private static final float Н79 = 8.0F;
   private static final float Н7к = 86.0F;
   private static final float Н73 = 16.0F;
   private static final double Н7衣 = 27.0;
   private static final float Н7Х = 34.0F;
   private static final float Н71 = 8.0F;
   private static final float Н7н = 16.0F;
   private static final float Н7_ = 8.0F;
   private static final float Н70 = 16.0F;
   private static final double Н7у = 32.0;
   private static final float Н7I = 36.0F;
   private static final float Н7ы = 5.0F;
   private static final double Н7ш = 23.0;
   private static final double Н7ц = 22.0;
   private static final float НlЕ = 8.0F;
   private static final float НlЗ = 0.005F;
   private static final float НlН = 8.0F;
   private static final float НlЩ = 8.0F;
   private static final float Нlа = 12.0F;
   private static final float Нlс = 12.0F;

   private float getViewportY() {
      return this.y + 122.0F;
   }

   public void finishDeletions() {
      for (ThemePalette theme : this.deletionAnimations.keySet()) {
         this.getThemes().delete(theme);
      }

      this.deletionAnimations.clear();
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
      if (!ScreenProjection.containsPoint(
         (double)((float)mouseX),
         (double)((float)mouseY),
         (double)(this.x + 8.0F),
         (double)this.getViewportY(),
         (double)(this.width - 8.0F),
         (double)this.getViewportHeight()
      )) {
         return false;
      } else {
         this.mouseReleased((float)mouseX, (float)mouseY, 0);
         this.scroll.scroll(amount);
         return true;
      }
   }

   @Override
   public void render(float mouseX, float mouseY, float opacity) {
      this.updateDeletions();
      this.renderHeader();
      this.tabAnimation.update(this.editingColors ? 1.0F : 0.0F);
      this.nameFocusAnimation.update(this.editingName ? 1.0F : 0.0F);
      this.contentAnimation.update(1.0F);
      this.createPulseAnimation.update(0.0F);
      float tabWidth = (this.width - 24.0F) * 0.5F;
      GuiRenderContext.drawRoundedRect(
         this.x + 8.0F + (tabWidth + 8.0F) * this.tabAnimation.getValue(),
         this.y + 51.0F,
         tabWidth,
         27.0F,
         6.0F,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.22F)
      );
      this.renderTab(Localization.translate(Нщо), НщЪ, this.x + 8.0F, this.y + 51.0F, tabWidth, mouseX, mouseY);
      this.renderTab(Localization.translate(НщЦ), Нщ4, this.x + 16.0F + tabWidth, this.y + 51.0F, tabWidth, mouseX, mouseY);
      GuiRenderContext.drawRoundedRect(
         this.x + 8.0F,
         this.y + 86.0F,
         this.width - 16.0F,
         27.0F,
         6.0F,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), 0.08F + this.nameFocusAnimation.getValue() * 0.1F)
      );
      GuiRenderContext.drawOutline(
         this.x + 8.0F,
         this.y + 86.0F,
         this.width - 16.0F,
         27.0F,
         1.0F,
         6.0F,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), this.nameFocusAnimation.getValue() * 0.6F + this.createPulseAnimation.getValue() * 0.4F)
      );
      float focusProgress = this.nameFocusAnimation.getValue();
      GuiRenderContext.drawText(
         SdfFonts.suisseIntl(),
         Localization.translate(НщБ),
         this.x + 16.0F,
         this.y + 93.0F - focusProgress * 5.0F,
         12,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.TEXT), 1.0F - focusProgress)
      );
      String nameLabel = this.themeName.isEmpty() && !this.editingName
         ? Localization.translate(НщО)
         : this.themeName + (this.editingName && System.currentTimeMillis() % 1000L < 500L ? НщУ : "");
      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(),
         nameLabel,
         this.x + 16.0F,
         this.y + 93.0F + (1.0F - focusProgress) * 5.0F,
         12,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.TEXT), focusProgress),
         this.editingName,
         this.width - 63.0F
      );
      GuiRenderContext.drawText(
         SdfFonts.suisseIntl(), Нщ9, this.x + this.width - 29.0F, this.y + 89.0F, 16, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), focusProgress)
      );
      this.scroll.update(this.settingsContentHeight, this.getViewportHeight());
      float slideOffset = (1.0F - this.contentAnimation.getValue()) * 18.0F;
      float cursorY = this.getViewportY() - this.scroll.getOffset() + slideOffset;
      float previousOpacity = GuiRenderContext.getOpacity();
      this.rows.clear();
      GuiRenderContext.pushScissor(this.x + 8.0F, this.getViewportY(), this.width - 16.0F, this.getViewportHeight());
      GuiRenderContext.setOpacity(previousOpacity * this.contentAnimation.getValue());

      try {
         if (this.editingColors) {
            if (this.getThemes().isEditable()) {
               for (DropdownComponent widget : this.colorWidgets) {
                  widget.setX(this.x + 2.0F);
                  widget.setY(cursorY);
                  widget.setWidth(this.width - 4.0F);
                  widget.getVisibilityAnimation().reset(1.0F);
                  boolean insideViewport = ScreenProjection.containsPoint(
                     (double)mouseX,
                     (double)mouseY,
                     (double)(this.x + 8.0F),
                     (double)this.getViewportY(),
                     (double)(this.width - 16.0F),
                     (double)this.getViewportHeight()
                  );
                  widget.render(insideViewport ? mouseX : Float.NaN, insideViewport ? mouseY : Float.NaN, 1.0F);
                  cursorY += widget.getHeight() + 8.0F;
               }
            } else {
               GuiRenderContext.drawText(
                  SdfFonts.suisseIntl(), Localization.translate(НщI), this.x + 15.0F, cursorY + 8.0F, 12, ThemeEditor.Я(ThemeColorRole.SUR_TEXT)
               );
               GuiRenderContext.drawText(
                  SdfFonts.suisseIntl(), Localization.translate(Нщц), this.x + 15.0F, cursorY + 25.0F, 11, ThemeEditor.Я(ThemeColorRole.SUR_TEXT)
               );
               cursorY += 48.0F;
            }
         } else {
            for (ThemePalette theme : this.getThemes()) {
               TimedAnimation deletionAnimation = this.deletionAnimations.get(theme);
               float rowOpacity = deletionAnimation == null ? 1.0F : deletionAnimation.getValue();
               int[] colors = theme.getColors();
               this.renderRow(
                  new DropdownThemePanel.ThemeRow(
                     theme.getName(), colors[ThemeColorRole.MAIN.ordinal()], colors[ThemeColorRole.MAIN_TWO.ordinal()], theme, null, cursorY
                  ),
                  mouseX,
                  mouseY,
                  rowOpacity
               );
               cursorY += 38.0F * rowOpacity;
            }

            cursorY += 8.0F;
            GuiRenderContext.drawText(
               SdfFonts.suisseIntl(), Localization.translate(Н7с), this.x + 14.0F, cursorY + 4.0F, 12, ThemeEditor.Я(ThemeColorRole.SUR_TEXT)
            );
            cursorY += 26.0F;

            for (ThemePresets.Preset preset : ThemePresets.getAll()) {
               this.renderRow(
                  new DropdownThemePanel.ThemeRow(preset.getName(), preset.getPrimary(), preset.getSecondary(), null, preset, cursorY), mouseX, mouseY, 1.0F
               );
               cursorY += 38.0F;
            }
         }
      } finally {
         GuiRenderContext.setOpacity(previousOpacity);
         GuiRenderContext.popScissor();
      }

      this.settingsContentHeight = Math.max(0.0F, cursorY - this.getViewportY() + this.scroll.getOffset() - slideOffset);
      this.scroll.render(this.x + this.width - 5.0F, this.getViewportY(), mouseX, mouseY);
   }

   @Override
   public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      if (button == 0 && this.scroll.drag((float)mouseY, this.getViewportY())) {
         return true;
      } else if (this.editingColors && this.getThemes().isEditable()) {
         for (DropdownComponent widget : this.colorWidgets) {
            widget.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
         }

         return this.containsViewport((float)mouseX, (float)mouseY);
      } else {
         return false;
      }
   }

   private void renderTab(String label, String icon, float x, float y, float width, float mouseX, float mouseY) {
      boolean hovered = ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)x, (double)y, (double)width, 27.0);
      GuiRenderContext.drawRoundedRect(x, y, width, 27.0F, 6.0F, ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), hovered ? 0.08F : 0.025F));
      float iconWidth = SdfFonts.icons().getRenderer().getGlyphWidth(icon.charAt(0), 12.0F);
      GuiRenderContext.drawText(
         SdfFonts.icons(),
         icon,
         x + 16.0F - iconWidth * 0.5F,
         GuiRenderContext.getTextCenteredY(SdfFonts.icons(), icon, y + 13.5F, 12.0F),
         12,
         ThemeEditor.Я(ThemeColorRole.MAIN)
      );
      GuiRenderContext.drawMarqueeText(SdfFonts.suisseIntl(), label, x + 30.0F, y + 7.0F, 12, ThemeEditor.Я(ThemeColorRole.TEXT), hovered, width - 38.0F);
   }

   @Override
   public boolean charTyped(char character, int modifiers) {
      if (!this.editingName) {
         return false;
      } else {
         if (!Character.isISOControl(character) && !Character.isSurrogate(character) && this.themeName.length() < 32) {
            this.themeName = this.themeName + character;
         }

         return true;
      }
   }

   private ThemeRegistry getThemes() {
      return DimasikClient.getInstance().getManagers().getThemes();
   }

   private void renderRow(DropdownThemePanel.ThemeRow row, float mouseX, float mouseY, float opacity) {
      this.rows.add(row);
      float previousOpacity = GuiRenderContext.getOpacity();
      GuiRenderContext.setOpacity(previousOpacity * opacity);
      float slideOffset = (1.0F - opacity) * 20.0F;
      boolean deletable = row.theme != null && row.theme.isEditable();
      boolean selected = row.name.equals(this.getThemes().getCurrentName());
      boolean hovered = ScreenProjection.containsPoint(
         (double)mouseX, (double)mouseY, (double)(this.x + 8.0F), (double)row.y, (double)(this.width - 16.0F), 32.0
      );
      TimedAnimation hoverAnimation = this.hoverAnimations
         .computeIfAbsent((row.preset == null ? Н7Т : Н7Ч) + row.name, var0 -> new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
      hoverAnimation.update(hovered && this.containsViewport(mouseX, mouseY) ? 1.0F : 0.0F);
      GuiRenderContext.drawRoundedRect(
         this.x + 8.0F + slideOffset,
         row.y,
         this.width - 16.0F,
         32.0F,
         6.0F,
         ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), (selected ? 0.2F : 0.04F) + hoverAnimation.getValue() * 0.08F)
      );
      GuiRenderContext.drawRoundedRect(
         this.x + 14.0F + slideOffset, row.y + 7.0F, 20.0F, 18.0F, 4.0F, new Vector4i(row.primary, row.primary, row.secondary, row.secondary)
      );
      GuiRenderContext.drawMarqueeText(
         SdfFonts.suisseIntl(),
         Localization.translate(row.name),
         this.x + 42.0F + slideOffset,
         row.y + 9.0F,
         12,
         ThemeEditor.Я(ThemeColorRole.TEXT),
         hovered,
         this.width - (float)(deletable ? 88 : 60)
      );
      if (deletable) {
         TimedAnimation deleteAnimation = this.hoverAnimations
            .computeIfAbsent("delete:" + row.name, var0 -> new TimedAnimation(0.0F, 12.0F, DoubleEasings.CUBIC_OUT));
         deleteAnimation.update(
            this.containsViewport(mouseX, mouseY)
                  && ScreenProjection.containsPoint((double)mouseX, (double)mouseY, (double)(this.x + this.width - 36.0F), (double)(row.y + 5.0F), 23.0, 22.0)
               ? 1.0F
               : 0.0F
         );
         int deleteColor = ColorUtils.lerpRgbaVector(
            ThemeEditor.Я(ThemeColorRole.SUR_TEXT), ColorUtils.packArgb(255, 98, 110, 255.0), deleteAnimation.getValue()
         );
         GuiRenderContext.drawRoundedRect(
            this.x + this.width - 36.0F + slideOffset,
            row.y + 5.0F,
            23.0F,
            22.0F,
            5.0F,
            ColorUtils.withOpacity(deleteColor, 0.04F + deleteAnimation.getValue() * 0.1F)
         );
         GuiRenderContext.drawText(
            SdfFonts.icons(),
            Н7诶,
            this.x + this.width - 32.0F + slideOffset,
            GuiRenderContext.getTextCenteredY(SdfFonts.icons(), Н7西, row.y + 16.0F, 11.0F),
            11,
            deleteColor
         );
      }

      GuiRenderContext.setOpacity(previousOpacity);
   }

   private void updateDeletions() {
      ArrayList<ThemePalette> completed = new ArrayList<>();

      for (Entry entry : this.deletionAnimations.entrySet()) {
         ((TimedAnimation)entry.getValue()).update(0.0F);
         if (((TimedAnimation)entry.getValue()).getValue() < 0.005F) {
            completed.add((ThemePalette)entry.getKey());
         }
      }

      for (ThemePalette theme : completed) {
         this.getThemes().delete(theme);
         this.deletionAnimations.remove(theme);
         this.hoverAnimations.remove("theme:" + theme.getName());
         this.hoverAnimations.remove("delete:" + theme.getName());
      }
   }

   public DropdownThemePanel() {
      super(ModuleCategory.THEMES);

      for (ThemeColorRole role : ThemeColorRole.values()) {
         DropdownComponent widget = DropdownSettingWidgets.create(this.getThemes().getColorSetting(role));
         if (widget != null) {
            this.colorWidgets.add(widget);
         }
      }
   }

   private void setEditingColors(boolean editing) {
      DropdownColorWidget.closeActive(false);
      this.editingColors = editing;
      this.scroll.reset();
      this.settingsContentHeight = 0.0F;
      this.contentAnimation.reset(0.0F);
   }

   @Override
   public void mouseReleased(float mouseX, float mouseY, int button) {
      if (button == 0) {
         this.scroll.release();
      }

      for (DropdownComponent widget : this.colorWidgets) {
         widget.mouseReleased(mouseX, mouseY, button);
      }

      this.getThemes().commitEdits();
   }

   private float getViewportHeight() {
      return this.height - 130.0F;
   }

   @Override
   public boolean containsViewport(float mouseX, float mouseY) {
      return ScreenProjection.containsPoint(
         (double)mouseX, (double)mouseY, (double)(this.x + 8.0F), (double)this.getViewportY(), (double)(this.width - 16.0F), (double)this.getViewportHeight()
      );
   }

   @Override
   public void clearFocus() {
      this.scroll.release();
      this.editingName = false;

      for (DropdownComponent widget : this.colorWidgets) {
         widget.clearFocus();
      }
   }

   private void createTheme() {
      if (this.getThemes().create(this.themeName.trim()) != null) {
         this.editingName = false;
         this.themeName = "";
         this.createPulseAnimation.reset(1.0F);
         this.setEditingColors(true);
      }
   }

   @Override
   public void mouseClicked(float mouseX, float mouseY, int button) {
      if (!this.scroll.mouseClicked(mouseX, mouseY, button, this.x + this.width - 5.0F, this.getViewportY())) {
         float tabWidth = (this.width - 24.0F) * 0.5F;
         if (button == 0
            && ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)(this.x + 8.0F), (double)(this.y + 51.0F), (double)(this.width - 16.0F), 27.0
            )) {
            boolean nextEditingColors = mouseX >= this.x + 16.0F + tabWidth;
            if (this.editingColors != nextEditingColors) {
               this.setEditingColors(nextEditingColors);
            }

            this.editingName = false;
            this.mouseReleased(mouseX, mouseY, button);
         } else if (button == 0
            && ScreenProjection.containsPoint(
               (double)mouseX, (double)mouseY, (double)(this.x + 8.0F), (double)(this.y + 86.0F), (double)(this.width - 16.0F), 27.0
            )) {
            DropdownColorWidget.closeActive(false);
            if (this.editingName && mouseX > this.x + this.width - 34.0F) {
               this.createTheme();
            } else {
               this.editingName = true;
            }
         } else {
            this.editingName = false;
            if (ScreenProjection.containsPoint(
               (double)mouseX,
               (double)mouseY,
               (double)(this.x + 8.0F),
               (double)this.getViewportY(),
               (double)(this.width - 16.0F),
               (double)this.getViewportHeight()
            )) {
               if (this.editingColors) {
                  if (this.getThemes().isEditable()) {
                     for (DropdownComponent widget : this.colorWidgets) {
                        if (widget.contains(mouseX, mouseY)) {
                           widget.mouseClicked(mouseX, mouseY, button);
                        }
                     }
                  }
               } else {
                  for (DropdownThemePanel.ThemeRow row : this.rows) {
                     if (ScreenProjection.containsPoint(
                           (double)mouseX, (double)mouseY, (double)(this.x + 8.0F), (double)row.y, (double)(this.width - 16.0F), 32.0
                        )
                        && !this.deletionAnimations.containsKey(row.theme)) {
                        if (row.theme == null
                           || !row.theme.isEditable()
                           || button != 1
                              && (
                                 button != 0
                                    || !ScreenProjection.containsPoint(
                                       (double)mouseX, (double)mouseY, (double)(this.x + this.width - 36.0F), (double)(row.y + 5.0F), 23.0, 22.0
                                    )
                              )) {
                           int[] previousColors = this.getThemes().getColors();
                           if (button == 0) {
                              if (row.preset != null) {
                                 this.getThemes().applyPreset(row.preset.getName(), row.preset.getColors(), row.preset.isRainbow());
                              } else {
                                 this.getThemes().select(row.theme);
                              }

                              if (MC.gui.screen() instanceof DropdownGuiScreen screen) {
                                 Vector2f screenPosition = screen.toScreenPosition(mouseX, mouseY);
                                 ThemeWaveRenderer.INSTANCE.start(screenPosition.x, screenPosition.y, previousColors, this.getThemes().getColors());
                              }

                              return;
                           }

                           return;
                        }

                        this.deletionAnimations.put(row.theme, new TimedAnimation(1.0F, 8.0F, DoubleEasings.CUBIC_OUT));
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean keyPressed(int key, int scancode, int modifiers) {
      if (!this.editingName) {
         if (this.editingColors && this.getThemes().isEditable()) {
            for (DropdownComponent widget : this.colorWidgets) {
               if (widget.keyPressed(key, scancode, modifiers)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         if (key == 256) {
            this.editingName = false;
         } else if (key == 257 || key == 335) {
            this.createTheme();
         } else if (key == 259 && !this.themeName.isEmpty()) {
            this.themeName = this.themeName.substring(0, this.themeName.offsetByCodePoints(this.themeName.length(), -1));
         }

         return true;
      }
   }

   private static record ThemeRow(String name, int primary, int secondary, ThemePalette theme, ThemePresets.Preset preset, float y) {
   }
}
