package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.Window;
import sg.ec.compat.FilterMode;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Path2D;
import java.awt.geom.Path2D.Double;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector4f;
public final class MusicControlIcons {
   private static final int РЮ = 256;
   private static int atlasCellSize;
   private static ResourceLocation textureId;
   private static final float REFERENCE_CELL_SIZE = 25.0F;
   private static final float REFERENCE_SCREEN_WIDTH = 1280.0F;
   private static final float REFERENCE_SCREEN_HEIGHT = 720.0F;
   private static final String PLAY_ACTION = new String("play");
   private static final String PAUSE_ACTION = new String("pause");
   private static final String PREVIOUS_ACTION = new String("previous");
   private static final String NEXT_ACTION = new String("next");
   private static final float ATLAS_CELL_COUNT = 5.0F;
   private static final float ATLAS_CELL_UV_WIDTH = 0.2F;
   private static final int ICON_COLOR = -328966;
   private static final double DESIGN_WIDTH = 256.0;
   private static final double DESIGN_HEIGHT = 256.0;
   private static final double PLAY_FIRST_X = 77.0;
   private static final double PLAY_FIRST_Y = 40.0;
   private static final double PLAY_SECOND_X = 77.0;
   private static final double PLAY_SECOND_Y = 216.0;
   private static final double PLAY_THIRD_X = 210.0;
   private static final double PLAY_THIRD_Y = 128.0;
   private static final double PREVIOUS_MIRROR_X = -1.0;
   private static final double SKIP_FIRST_TRIANGLE_FIRST_X = 25.0;
   private static final double SKIP_FIRST_TRIANGLE_FIRST_Y = 61.0;
   private static final double SKIP_FIRST_TRIANGLE_SECOND_X = 25.0;
   private static final double SKIP_FIRST_TRIANGLE_SECOND_Y = 195.0;
   private static final double SKIP_FIRST_TRIANGLE_THIRD_X = 125.0;
   private static final double SKIP_FIRST_TRIANGLE_THIRD_Y = 128.0;
   private static final double SKIP_SECOND_TRIANGLE_FIRST_X = 125.0;
   private static final double SKIP_SECOND_TRIANGLE_FIRST_Y = 61.0;
   private static final double SKIP_SECOND_TRIANGLE_SECOND_X = 125.0;
   private static final double SKIP_SECOND_TRIANGLE_SECOND_Y = 195.0;
   private static final double SKIP_SECOND_TRIANGLE_THIRD_X = 225.0;
   private static final double SKIP_SECOND_TRIANGLE_THIRD_Y = 128.0;
   private static final float CLOSE_STROKE_WIDTH = 17.0F;
   private static final String IMAGE_FORMAT = new String("png");
   private static final String TEXTURE_NAMESPACE = new String("dimasik");
   private static final String TEXTURE_PATH = new String("music/pezda_controls");
   private static final String CREATE_ERROR_MESSAGE = new String("Unable to create music controls");
   private static final String TEXTURE_LABEL = new String("pezda-controls");

   private static Path2D createTriangle(double x1, double y1, double x2, double y2, double x3, double y3) {
      Double triangle = new Double();
      triangle.moveTo(x1, y1);
      triangle.lineTo(x2, y2);
      triangle.lineTo(x3, y3);
      triangle.closePath();
      return triangle;
   }

   private static void createAtlas(int cellSize) {
      BufferedImage image = new BufferedImage(cellSize * 5, cellSize, 2);
      Graphics2D graphics = image.createGraphics();

      try {
         graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         graphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
         graphics.setColor(Color.WHITE);

         for (int cellIndex = 0; cellIndex < 5; cellIndex++) {
            Graphics2D cellGraphics = (Graphics2D)graphics.create(cellIndex * cellSize, 0, cellSize, cellSize);

            try {
               cellGraphics.scale((double)cellSize / 256.0, (double)cellSize / 256.0);
               switch (cellIndex) {
                  case 0:
                     cellGraphics.fill(createTriangle(77.0, 40.0, 77.0, 216.0, 210.0, 128.0));
                     break;
                  case 1:
                     cellGraphics.fillRoundRect(66, 42, 42, 172, 10, 10);
                     cellGraphics.fillRoundRect(148, 42, 42, 172, 10, 10);
                     break;
                  case 2:
                  case 3:
                     if (cellIndex == 2) {
                        cellGraphics.translate(256, 0);
                        cellGraphics.scale(-1.0, 1.0);
                     }

                     cellGraphics.fill(createTriangle(25.0, 61.0, 25.0, 195.0, 125.0, 128.0));
                     cellGraphics.fill(createTriangle(125.0, 61.0, 125.0, 195.0, 225.0, 128.0));
                     break;
                  default:
                     cellGraphics.setStroke(new BasicStroke(17.0F, 1, 1));
                     cellGraphics.drawLine(64, 64, 192, 192);
                     cellGraphics.drawLine(192, 64, 64, 192);
               }
            } finally {
               cellGraphics.dispose();
            }
         }
      } finally {
         graphics.dispose();
      }

      try {
         ByteArrayOutputStream png = new ByteArrayOutputStream();
         ImageIO.write(image, IMAGE_FORMAT, png);
         NativeImage nativeImage = NativeImage.read(png.toByteArray());
         textureId = ResourceLocation.fromNamespaceAndPath(TEXTURE_NAMESPACE, TEXTURE_PATH);
         Minecraft.getInstance().getTextureManager().register(textureId, new DynamicTexture(() -> TEXTURE_LABEL, nativeImage));
         atlasCellSize = cellSize;
      } catch (IOException var13) {
         throw new IllegalStateException(CREATE_ERROR_MESSAGE, var13);
      }
   }

   static void draw(String action, float centerX, float centerY, float size) {
      Window window = Minecraft.getInstance().getWindow();
      int cellSize = Math.max(
         16, (int)Math.ceil((double)(25.0F * Math.min((float)window.getScreenWidth() / 1280.0F, (float)window.getScreenHeight() / 720.0F)))
      );
      if (textureId == null || atlasCellSize != cellSize) {
         createAtlas(cellSize);
      }
      byte cellIndex = switch (action) {
         case "play" -> 0;
         case "pause" -> 1;
         case "previous" -> 2;
         case "next" -> 3;
         default -> 4;
      };
      GuiRenderContext.drawTexture(
         centerX - size / 2.0F,
         centerY - size / 2.0F,
         size,
         size,
         0.0F,
         new Vector4f((float)cellIndex / 5.0F, 0.0F, 0.2F, 1.0F),
         -328966,
         textureId,
         FilterMode.LINEAR
      );
   }
}
