package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;
public final class ScriptHudText {
   private static final String INPUT_LIMIT_MESSAGE = new String("HUD text exceeds limit");
   private static final String SPEC_SEPARATOR = new String(":");
   private static final String SPEC_FORMAT_MESSAGE = new String("Expected built-in HUD font:size:text");
   private static final String BOLD_FONT = new String("rogalik-bold");
   private static final String MEDIUM_FONT = new String("rogalik-medium");
   private static final String SEMIBOLD_FONT = new String("rogalik-semibold");
   private static final String ICONS_FONT = new String("icons");
   private static final String UNKNOWN_FONT_MESSAGE = new String("Unknown HUD font");
   private static final float MAX_FONT_SIZE = 512.0F;
   private static final String FONT_SIZE_MESSAGE = new String("HUD font size: 0..512");
   private static final String TEXT_LIMIT_MESSAGE = new String("HUD text exceeds limit");
   private static final float SCISSOR_TOP_FACTOR = 0.25F;
   private static final float SCISSOR_HEIGHT_FACTOR = 1.75F;
   private static final float TEXT_WEIGHT = 0.5F;

   static String measure(String spec) {
      ScriptHudText.TextSpec parsed = parse(spec);
      return Float.toString(GuiRenderContext.getTextWidth(parsed.font, parsed.value, parsed.size, 1.0F));
   }

   static void preloadFonts() {
      SdfFont var0 = ScriptHudText.Fonts.BOLD;
      SdfFonts.icons();
   }

   private static ScriptHudText.TextSpec parse(String spec) {
      if (spec.length() > 2300) {
         throw new IllegalArgumentException(INPUT_LIMIT_MESSAGE);
      } else {
         String[] parts = spec.split(SPEC_SEPARATOR, 5);
         if (parts.length != 5) {
            throw new IllegalArgumentException(SPEC_FORMAT_MESSAGE);
         } else {
            String fontName = parts[2];

            SdfFont font = switch (fontName) {
               case "rogalik-bold" -> ScriptHudText.Fonts.BOLD;
               case "rogalik-medium" -> ScriptHudText.Fonts.MEDIUM;
               case "rogalik-semibold" -> ScriptHudText.Fonts.SEMIBOLD;
               case "icons" -> SdfFonts.icons();
               default -> throw new IllegalArgumentException(UNKNOWN_FONT_MESSAGE);
            };
            float size = Float.parseFloat(parts[3]);
            if (Float.isFinite(size) && !(size < 0.0F) && !(size > 512.0F)) {
               if (parts[4].length() > 2048) {
                  throw new IllegalArgumentException(TEXT_LIMIT_MESSAGE);
               } else {
                  return new ScriptHudText.TextSpec(font, size, parts[4]);
               }
            } else {
               throw new IllegalArgumentException(FONT_SIZE_MESSAGE);
            }
         }
      }
   }

   static void draw(String spec, float x, float y, float width, int color) {
      ScriptHudText.TextSpec parsed = parse(spec);
      if (!(parsed.size <= 0.0F) && !(width <= 0.0F) && color >>> 24 != 0) {
         GuiRenderContext.pushScissor(x, y - parsed.size * 0.25F, width, parsed.size * 1.75F);

         try {
            GuiRenderContext.drawStyledText(parsed.font, parsed.value, x, y, parsed.size, color, 0.0F, 0.5F, 1.0F);
         } finally {
            GuiRenderContext.popScissor();
         }
      }
   }

   private static final class Fonts {
      private static final String BOLD_PATH = new String("rogalik/sf_bold.ttf");
      private static final String MEDIUM_PATH = new String("rogalik/sf_medium.ttf");
      private static final String SEMIBOLD_PATH = new String("rogalik/sf_semibold.ttf");
      static final SdfFont BOLD = new SdfFont(BOLD_PATH);
      static final SdfFont MEDIUM = new SdfFont(MEDIUM_PATH);
      static final SdfFont SEMIBOLD = new SdfFont(SEMIBOLD_PATH);
   }

   private static record TextSpec(SdfFont font, float size, String value) {
   }
}
