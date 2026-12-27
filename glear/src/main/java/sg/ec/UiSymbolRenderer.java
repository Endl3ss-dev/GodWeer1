package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;

public final class UiSymbolRenderer {
   private static final String COLOR_MEMBER = new String("color");
   private static final String REPLY_SYMBOL = new String("reply");
   private static final String FORWARD_SYMBOL = new String("forward");
   private static final String COPY_SYMBOL = new String("copy");
   private static final int ACTION_COLOR = -637534209;
   private static final String DELETE_SYMBOL = new String("delete");
   private static final int DELETE_COLOR = -38551;
   private static final String MENU_TIP_SYMBOL = new String("menu_tip");
   private static final int MENU_TIP_COLOR = -233168591;
   private static final int RGB_MASK = 16777215;
   private static final String WIDTH_MEMBER = new String("width");
   private static final String HEIGHT_MEMBER = new String("height");
   private static final String CODEPOINT_MEMBER = new String("code");
   private static final String LEFT_BEARING_MEMBER = new String("left");
   private static final float TEXT_VERTICAL_ANCHOR = 0.5F;

   private UiSymbolRenderer() {
   }

   public static void drawColored(String symbol, float x, float y, float width, float height, int argb) {
      drawGlyph(getSymbolMetadata(symbol), x, y, width, height, argb);
   }

   private static void drawGlyph(JsonObject metadata, float x, float y, float width, float height, int argb) {
      if (!(width <= 0.0F) && !(height <= 0.0F)) {
         float horizontalScale = width / (height * metadata.get(WIDTH_MEMBER).getAsFloat() / metadata.get(HEIGHT_MEMBER).getAsFloat());
         String glyph = Character.toString(metadata.get(CODEPOINT_MEMBER).getAsInt());
         float leftBearing = metadata.get(LEFT_BEARING_MEMBER).getAsFloat() * height;
         Matrix4f matrix = GuiRenderContext.getMatrix();
         Matrix4f savedMatrix = new Matrix4f(matrix);
         float anchorX = x * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() - 1.0F;

         try {
            matrix.translate(anchorX, 0.0F, 0.0F).scale(horizontalScale, 1.0F, 1.0F).translate(-anchorX, 0.0F, 0.0F);
            GuiRenderContext.drawStyledText(UiSymbolRenderer.Resources.font, glyph, x + leftBearing, y, height, argb, 0.0F, 0.5F, 1.0F);
         } finally {
            matrix.set(savedMatrix);
         }
      }
   }

   public static void draw(String symbol, float x, float y, float width, float height) {
      drawWithOpacity(symbol, x, y, width, height, 1.0F);
   }

   public static void drawWithOpacity(String symbol, float x, float y, float width, float height, float opacity) {
      JsonObject metadata = getSymbolMetadata(symbol);
      int argb = metadata.get(COLOR_MEMBER).getAsInt();
      if (symbol.equals(REPLY_SYMBOL) || symbol.equals(FORWARD_SYMBOL) || symbol.equals(COPY_SYMBOL)) {
         argb = -637534209;
      }

      if (symbol.equals(DELETE_SYMBOL)) {
         argb = -38551;
      }

      if (symbol.equals(MENU_TIP_SYMBOL)) {
         argb = -233168591;
      }

      argb = argb & 16777215 | Math.round((float)(argb >>> 24) * Math.clamp(opacity, 0.0F, 1.0F)) << 24;
      drawGlyph(metadata, x, y, width, height, argb);
   }

   private static JsonObject getSymbolMetadata(String symbol) {
      if (!UiSymbolRenderer.Resources.symbols.has(symbol)) {
         throw new IllegalArgumentException("Unknown UI symbol: " + symbol);
      } else {
         return UiSymbolRenderer.Resources.symbols.getAsJsonObject(symbol);
      }
   }

   private static final class Resources {
      private static final String FONT_NAME = new String("ui_symbols");
      private static final String SYMBOL_MAP_FILE = new String("ui_symbols-map.json");
      private static final SdfFont font = new SdfFont(FONT_NAME);
      private static final JsonObject symbols = ResourceText.readJson(ResourceIdentifiers.font(SYMBOL_MAP_FILE));
   }
}
