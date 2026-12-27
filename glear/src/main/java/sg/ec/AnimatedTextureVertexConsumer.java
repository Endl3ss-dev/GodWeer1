package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.List;
public final class AnimatedTextureVertexConsumer implements VertexConsumer {
   private final VertexConsumer delegate;
   private final List<CosmeticModel.TextureAnimation> animations;
   private final double timeTicks = (double)System.nanoTime() / 5.0E7;
   private static final double NANOS_PER_TICK = 5.0E7;

   public VertexConsumer setUv(float u, float v) {
      for (CosmeticModel.TextureAnimation var4 : this.animations) {
         if (!(u < var4.uMin()) && !(u > var4.uMax())) {
            int sx = (int)((long)(this.timeTicks / (double)var4.ticks()) % (long)var4.frames());
            v = (v + (float)sx * var4.height()) / (float)var4.frames();
            break;
         }
      }

      this.delegate.setUv(u, v);
      return this;
   }

   public VertexConsumer addVertex(float x, float y, float z) {
      this.delegate.addVertex(x, y, z);
      return this;
   }

   public VertexConsumer setColor(int color) {
      this.delegate.setColor(color);
      return this;
   }

   public VertexConsumer setUv1(int u, int v) {
      this.delegate.setUv1(u, v);
      return this;
   }

   public VertexConsumer setLineWidth(float lineWidth) {
      this.delegate.setLineWidth(lineWidth);
      return this;
   }

   AnimatedTextureVertexConsumer(VertexConsumer delegate, List<CosmeticModel.TextureAnimation> animations) {
      this.delegate = delegate;
      this.animations = animations;
   }

   public VertexConsumer setColor(int red, int green, int blue, int alpha) {
      this.delegate.setColor(red, green, blue, alpha);
      return this;
   }

   public VertexConsumer setNormal(float x, float y, float z) {
      this.delegate.setNormal(x, y, z);
      return this;
   }

   public VertexConsumer setUv2(int u, int v) {
      this.delegate.setUv2(u, v);
      return this;
   }
}
