package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
public final class CloudNoiseTexture implements AutoCloseable {
   private static final int NOISE_SIZE = 64;
   private static final int ДН = 0;
   private static final int ДЩ = 0;
   private static final int Да = 0;
   private GpuTexture texture;
   private GpuTextureView view;
   private static final int OPAQUE_ALPHA = -16777216;
   private static final int X_HASH = -1918454973;
   private static final int Y_HASH = -669632447;
   private static final int Z_HASH = -887442657;
   private static final int FIRST_MIX = 2146121005;
   private static final int SECOND_MIX = -2073254261;
   private static final String SAMPLER_NAME = new String("CloudNoiseSampler");
   private static final String TEXTURE_LABEL = new String("Volumetric cloud noise");

   void bind(RenderPass pass) {
      pass.bindTexture(SAMPLER_NAME, this.view, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
   }

   void ensureUploaded(CommandEncoder encoder) {
      if (this.texture == null || this.texture.isClosed() || this.view == null || this.view.isClosed()) {
         this.close();

         try {
            NativeImage image = new NativeImage(Format.RGBA, 528, 528, false);

            try {
               for (int slice = 0; slice < 64; slice++) {
                  int tileX = slice % 8 * 66;
                  int tileY = slice / 8 * 66;

                  for (int row = 0; row < 66; row++) {
                     for (int column = 0; column < 66; column++) {
                        int currentNoise = noiseByte(column - 1, row - 1, slice);
                        int nextNoise = noiseByte(column - 1, row - 1, slice + 1);
                        image.setPixel(tileX + column, tileY + row, 0xFF000000 | currentNoise << 16 | nextNoise << 8);
                     }
                  }
               }

               this.texture = RenderSystem.getDevice().createTexture(() -> TEXTURE_LABEL, 5, GpuFormat.RGBA8_UNORM, 528, 528, 1, 1);
               this.view = RenderSystem.getDevice().createTextureView(this.texture);
               encoder.writeToTexture(this.texture, image);
            } catch (Throwable var11) {
               try {
                  image.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }

               throw var11;
            }

            image.close();
         } catch (Error | RuntimeException var12) {
            this.close();
            throw var12;
         }
      }
   }

   private static int noiseByte(int x, int y, int z) {
      int hash = (x & 63) * -1918454973 ^ (y & 63) * -669632447 ^ (z & 63) * -887442657;
      hash ^= hash >>> 16;
      hash *= 2146121005;
      hash ^= hash >>> 15;
      hash *= -2073254261;
      return (hash ^ hash >>> 16) >>> 24;
   }

   @Override
   public void close() {
      if (this.view != null) {
         this.view.close();
      }

      if (this.texture != null) {
         this.texture.close();
      }

      this.view = null;
      this.texture = null;
   }
}
