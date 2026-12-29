package sg.ec.compat;

import java.util.Objects;
import org.lwjgl.opengl.GL11;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 com.mojang.blaze3d.textures.GpuSampler.
 */
public final class GpuSampler {
   public enum Wrap {
      CLAMP_TO_EDGE(GL11.GL_CLAMP_TO_EDGE),
      REPEAT(GL11.GL_REPEAT),
      MIRRORED_REPEAT(GL11.GL_MIRRORED_REPEAT),
      CLAMP_TO_BORDER(GL11.GL_CLAMP_TO_BORDER);

      private final int glWrap;

      Wrap(int glWrap) {
         this.glWrap = glWrap;
      }

      public int glWrap() {
         return this.glWrap;
      }
   }

   private final FilterMode minFilter;
   private final FilterMode magFilter;
   private final Wrap wrapS;
   private final Wrap wrapT;

   public GpuSampler(FilterMode minFilter, FilterMode magFilter, Wrap wrapS, Wrap wrapT) {
      this.minFilter = minFilter;
      this.magFilter = magFilter;
      this.wrapS = wrapS;
      this.wrapT = wrapT;
   }

   public GpuSampler(FilterMode filter, Wrap wrap) {
      this(filter, filter, wrap, wrap);
   }

   public FilterMode getMinFilter() {
      return this.minFilter;
   }

   public FilterMode getMagFilter() {
      return this.magFilter;
   }

   public Wrap getWrapS() {
      return this.wrapS;
   }

   public Wrap getWrapT() {
      return this.wrapT;
   }

   public int glMinFilter() {
      return this.minFilter == FilterMode.NEAREST ? GL11.GL_NEAREST : GL11.GL_LINEAR;
   }

   public int glMagFilter() {
      return this.magFilter == FilterMode.NEAREST ? GL11.GL_NEAREST : GL11.GL_LINEAR;
   }

   @Override
   public boolean equals(Object other) {
      if (this == other) {
         return true;
      }
      if (!(other instanceof GpuSampler sampler)) {
         return false;
      }
      return this.minFilter == sampler.minFilter
          && this.magFilter == sampler.magFilter
          && this.wrapS == sampler.wrapS
          && this.wrapT == sampler.wrapT;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.minFilter, this.magFilter, this.wrapS, this.wrapT);
   }
}
