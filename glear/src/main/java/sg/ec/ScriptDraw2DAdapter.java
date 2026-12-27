package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.spi.Draw2D;
import net.minecraft.client.Minecraft;
public final class ScriptDraw2DAdapter implements Draw2D {
   private static final String MATERIAL_VERSION_KEY = new String("gui.materialVersion");
   private static final String GUI_SCALE_KEY = new String("gui.scale100");
   private static final String PALETTE_VERSION_KEY = new String("gui.paletteVersion");
   private static final String BLUR_KEY = new String("gui.blur");
   private static final String ACCENT_KEY = new String("accent");
   private static final String MUTED_KEY = new String("muted");
   private static final String BACKGROUND_KEY = new String("background");
   private static final String GUI_BACKGROUND_KEY = new String("gui.background");
   private static final String GUI_TEXT_KEY = new String("gui.text");
   private static final String GUI_MUTED_KEY = new String("gui.muted");
   private static final String GUI_OUTLINE_KEY = new String("gui.outline");
   private static final String GUI_LINE_KEY = new String("gui.line");
   private static final String GUI_SELECTED_KEY = new String("gui.selected");
   private static final String GUI_ACTIVE_KEY = new String("gui.active");
   private static final String GUI_INACTIVE_KEY = new String("gui.inactive");
   private static final String GUI_CIRCLE_KEY = new String("gui.circle");
   private static final String GUI_SCROLL_KEY = new String("gui.scroll");
   private static final String GUI_CATEGORY_KEY = new String("gui.category");
   private static final String GUI_CATEGORY_MUTED_KEY = new String("gui.categoryMuted");
   private static final String REGULAR_FONT = new String("regular");
   private static final String ICONS_FONT = new String("icons");
   private static final float TEXT_WEIGHT = 0.5F;

   public void outline(float x, float y, float width, float height, float radius, float thickness, int color) {
      GuiRenderContext.drawOutline(x, y, width, height, thickness, radius, color);
   }

   public void rect(float x, float y, float width, float height, float radius, int color) {
      GuiRenderContext.drawRoundedRect(x, y, width, height, radius, color);
   }

   public void textScaled(String text, float x, float y, float size, int color, String fontName) {
      GuiRenderContext.drawStyledText(this.font(fontName), text, x, y, size, color, 0.0F, 0.5F, 1.0F);
   }

   public float textWidth(String text, int size, String fontName) {
      return GuiRenderContext.getTextWidth(this.font(fontName), text, size);
   }

   public float textWidthScaled(String text, float size, String fontName) {
      return GuiRenderContext.getTextWidth(this.font(fontName), text, size, 1.0F);
   }

   public int theme(String key) {
      if (key.equals(MATERIAL_VERSION_KEY)) {
         return 2;
      } else if (key.equals(GUI_SCALE_KEY)) {
         return Math.round((float)(Minecraft.getInstance().getWindow().getGuiScale() * 100));
      } else if (key.equals(PALETTE_VERSION_KEY)) {
         return 1;
      } else if (key.equals(BLUR_KEY)) {
         return 1;
      } else {
         return ThemeEditor.Я(switch (key) {
            case "accent" -> ThemeColorRole.MAIN;
            case "muted" -> ThemeColorRole.WINDOW_SUR_TEXT;
            case "background" -> ThemeColorRole.WINDOW_BACKGROUND;
            case "gui.background" -> ThemeColorRole.BACKGROUND;
            case "gui.text" -> ThemeColorRole.ACTIVE_TEXT;
            case "gui.muted" -> ThemeColorRole.DEACTIVE_TEXT;
            case "gui.outline" -> ThemeColorRole.OUTLINE;
            case "gui.line" -> ThemeColorRole.LINE;
            case "gui.selected" -> ThemeColorRole.SELECTED;
            case "gui.active" -> ThemeColorRole.ACTIVE_STATE;
            case "gui.inactive" -> ThemeColorRole.DEACTIVE_STATE;
            case "gui.circle" -> ThemeColorRole.CIRCLE;
            case "gui.scroll" -> ThemeColorRole.SCROLL;
            case "gui.category" -> ThemeColorRole.CATEGORY_TEXT;
            case "gui.categoryMuted" -> ThemeColorRole.DESELECT_CATEGORY_TEXT;
            default -> ThemeColorRole.WINDOW_TEXT;
         });
      }
   }

   public void text(String text, float x, float y, int size, int color, String fontName) {
      GuiRenderContext.drawText(this.font(fontName), text, x, y, size, color);
   }

   private SdfFont font(String name) {
      return switch (name) {
         case "regular" -> SdfFonts.regular();
         case "icons" -> SdfFonts.icons();
         default -> SdfFonts.medium();
      };
   }
}
