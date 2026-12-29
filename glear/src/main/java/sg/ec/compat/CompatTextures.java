package sg.ec.compat;

import java.nio.ByteBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;

/**
 * Порт 1.21.4: служебные текстуры compat-рендера (белый/чёрный 16x16, лайтмап, текстура по ResourceLocation).
 */
final class CompatTextures {
   private static int whiteTextureId;
   private static int blackTextureId;

   private CompatTextures() {
   }

   static GpuTextureView viewFromLocation(net.minecraft.resources.ResourceLocation location) {
      AbstractTexture texture = Minecraft.getInstance().getTextureManager().getTexture(location);
      int glId = texture.getId();
      int width = 16;
      int height = 16;
      try {
         java.lang.reflect.Field widthField = AbstractTexture.class.getDeclaredField("width");
         widthField.setAccessible(true);
         width = widthField.getInt(texture);
         java.lang.reflect.Field heightField = AbstractTexture.class.getDeclaredField("height");
         heightField.setAccessible(true);
         height = heightField.getInt(texture);
      } catch (Throwable ignored) {
         // Оставляем 16x16: размер нужен только для viewport, не для биндинга.
      }
      if (width <= 0) {
         width = 16;
      }
      if (height <= 0) {
         height = 16;
      }
      return GpuTextureView.ofTexture(GpuTexture.wrapExisting(glId, GpuFormat.RGBA8_UNORM, width, height));
   }

   static GpuTextureView white() {
      if (whiteTextureId == 0) {
         whiteTextureId = solidTexture(255, 255, 255, 255);
      }
      return GpuTextureView.ofTexture(GpuTexture.wrapExisting(whiteTextureId, GpuFormat.RGBA8_UNORM, 16, 16));
   }

   static GpuTextureView black() {
      if (blackTextureId == 0) {
         blackTextureId = solidTexture(0, 0, 0, 255);
      }
      return GpuTextureView.ofTexture(GpuTexture.wrapExisting(blackTextureId, GpuFormat.RGBA8_UNORM, 16, 16));
   }

   static GpuTextureView lightmap() {
      try {
         Object lightTexture = Minecraft.getInstance().gameRenderer.lightTexture();
         if (lightTexture instanceof AbstractTexture abstractTexture) {
            return GpuTextureView.ofTexture(GpuTexture.wrapExisting(abstractTexture.getId(), GpuFormat.RGBA8_UNORM, 16, 16));
         }
      } catch (Throwable ignored) {
      }
      return white();
   }

   private static int solidTexture(int r, int g, int b, int a) {
      int glId = GL11.glGenTextures();
      GL11.glBindTexture(GL11.GL_TEXTURE_2D, glId);
      GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
      GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
      GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_CLAMP_TO_EDGE);
      GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_CLAMP_TO_EDGE);
      ByteBuffer pixels = MemoryUtil.memAlloc(16 * 16 * 4);
      for (int i = 0; i < 16 * 16; i++) {
         pixels.put((byte) r).put((byte) g).put((byte) b).put((byte) a);
      }
      pixels.flip();
      GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, GL11.GL_RGBA8, 16, 16, 0, GL11.GL_RGBA, GL11.GL_UNSIGNED_BYTE, pixels);
      MemoryUtil.memFree(pixels);
      GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
      return glId;
   }
}
