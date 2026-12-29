package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import org.joml.Vector4f;

public final class MaskPreviewRenderer {
   private static final Map<ResourceLocation, MaskPreviewRenderer.TextureRegion> regionsByTexture = new HashMap<>();
   private static final MaskPreviewRenderer.TextureRegion DEFAULT_REGION = new MaskPreviewRenderer.TextureRegion(0.15625F, 0.15625F, 0.15625F, 0.15625F, 1.0F);
   private static final float HORIZONTAL_CENTER_FACTOR = 0.5F;
   private static final float VERTICAL_CENTER_FACTOR = 0.5F;
   private static final float ALPHA_SCALE = 255.0F;
   private static final float DEFAULT_U = 0.15625F;
   private static final float DEFAULT_V = 0.15625F;
   private static final float DEFAULT_WIDTH = 0.15625F;
   private static final float DEFAULT_HEIGHT = 0.15625F;

   private MaskPreviewRenderer() {
   }

   private static MaskPreviewRenderer.TextureRegion findOpaqueRegion(ResourceLocation texture) {
      Optional resource = Minecraft.getInstance().getResourceManager().getResource(texture);
      if (resource.isEmpty()) {
         return DEFAULT_REGION;
      } else {
         try {
            MaskPreviewRenderer.TextureRegion var21;
            try (InputStream stream = ((Resource)resource.get()).open()) {
               NativeImage image = NativeImage.read(stream);

               try {
                  int imageWidth = image.getWidth();
                  int imageHeight = image.getHeight();
                  int regionMinX = (int)((float)imageWidth * DEFAULT_REGION.u());
                  int regionMinY = (int)((float)imageHeight * DEFAULT_REGION.v());
                  int regionMaxX = Math.min(imageWidth, (int)Math.ceil((double)((float)imageWidth * (DEFAULT_REGION.u() + DEFAULT_REGION.width()))));
                  int regionMaxY = Math.min(imageHeight, (int)Math.ceil((double)((float)imageHeight * (DEFAULT_REGION.v() + DEFAULT_REGION.height()))));
                  int opaqueMinX = regionMaxX;
                  int opaqueMinY = regionMaxY;
                  int opaqueMaxX = regionMinX - 1;
                  int opaqueMaxY = regionMinY - 1;

                  for (int pixelY = regionMinY; pixelY < regionMaxY; pixelY++) {
                     for (int pixelX = regionMinX; pixelX < regionMaxX; pixelX++) {
                        if (image.getPixel(pixelX, pixelY) >>> 24 > 8) {
                           opaqueMinX = Math.min(opaqueMinX, pixelX);
                           opaqueMinY = Math.min(opaqueMinY, pixelY);
                           opaqueMaxX = Math.max(opaqueMaxX, pixelX);
                           opaqueMaxY = Math.max(opaqueMaxY, pixelY);
                        }
                     }
                  }

                  var21 = opaqueMaxX >= opaqueMinX && opaqueMaxY >= opaqueMinY
                     ? new MaskPreviewRenderer.TextureRegion(
                        (float)opaqueMinX / (float)imageWidth,
                        (float)opaqueMinY / (float)imageHeight,
                        (float)(opaqueMaxX - opaqueMinX + 1) / (float)imageWidth,
                        (float)(opaqueMaxY - opaqueMinY + 1) / (float)imageHeight,
                        (float)(opaqueMaxX - opaqueMinX + 1) / (float)(opaqueMaxY - opaqueMinY + 1)
                     )
                     : DEFAULT_REGION;
               } catch (Throwable var18) {
                  if (image != null) {
                     try {
                        image.close();
                     } catch (Throwable var17) {
                        var18.addSuppressed(var17);
                     }
                  }

                  throw var18;
               }

               if (image != null) {
                  image.close();
               }
            }

            return var21;
         } catch (IOException var20) {
            return DEFAULT_REGION;
         }
      }
   }

   public static void draw(MaskVariant variant, float x, float y, float width, float height, float opacity) {
      MaskPreviewRenderer.TextureRegion region = regionsByTexture.computeIfAbsent(variant.getTexture(), MaskPreviewRenderer::findOpaqueRegion);
      float drawWidth = Math.min(width, height * region.aspect());
      float drawHeight = drawWidth / region.aspect();
      GuiRenderContext.drawTexture(
         x + (width - drawWidth) * 0.5F,
         y + (height - drawHeight) * 0.5F,
         drawWidth,
         drawHeight,
         0.0F,
         new Vector4f(region.u(), region.v(), region.width(), region.height()),
         ColorUtils.packArgb(255, 255, 255, (double)(255.0F * opacity)),
         variant.getTexture()
      );
   }

   public static void clearCache() {
      regionsByTexture.clear();
   }

   private static record TextureRegion(float u, float v, float width, float height, float aspect) {
   }
}
