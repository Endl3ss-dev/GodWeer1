package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;

public final class BoundsVertexConsumer implements VertexConsumer {
   private float minX = Float.POSITIVE_INFINITY;
   private float minY = Float.POSITIVE_INFINITY;
   private float minZ = Float.POSITIVE_INFINITY;
   private float maxX = Float.NEGATIVE_INFINITY;
   private float maxY = Float.NEGATIVE_INFINITY;
   private float maxZ = Float.NEGATIVE_INFINITY;
   private static final float авв = -1.0F;
   private static final float авж = 180.0F;
   private static final float авщ = 1.0E-4F;
   private static final float ав7 = 1.0E-4F;
   private static final float авl = 0.5F;
   private static final float аво = 0.5F;
   private static final float авЪ = 0.5F;

   public VertexConsumer setUv(float u, float v) {
      return this;
   }

   public static void orient(PoseStack pose, float pitch, float yaw, boolean rotate180) {
      orient(pose, pitch, yaw, rotate180, false);
   }

   public VertexConsumer setUv1(int u, int v) {
      return this;
   }

   public VertexConsumer setColor(int color) {
      return this;
   }

   public VertexConsumer setNormal(float x, float y, float z) {
      return this;
   }

   public VertexConsumer addVertex(float x, float y, float z) {
      if (Float.isFinite(x) && Float.isFinite(y) && Float.isFinite(z)) {
         this.minX = Math.min(this.minX, x);
         this.minY = Math.min(this.minY, y);
         this.minZ = Math.min(this.minZ, z);
         this.maxX = Math.max(this.maxX, x);
         this.maxY = Math.max(this.maxY, y);
         this.maxZ = Math.max(this.maxZ, z);
      }

      return this;
   }

   public VertexConsumer setUv2(int u, int v) {
      return this;
   }

   public void fit(PoseStack pose, float centerX, float centerY, float width, float height) {
      if (!Float.isFinite(this.minX)) {
         pose.translate(centerX, centerY, 0.0F);
      } else {
         float var6 = Math.min(width / Math.max(1.0E-4F, this.maxX - this.minX), height / Math.max(1.0E-4F, this.maxY - this.minY));
         pose.translate(
            centerX - (this.minX + this.maxX) * 0.5F * var6, centerY - (this.minY + this.maxY) * 0.5F * var6, -(this.minZ + this.maxZ) * 0.5F * var6
         );
         pose.scale(var6, var6, var6);
      }
   }

   public static void orient(PoseStack pose, float pitch, float yaw, boolean rotate180, boolean suppressRotation) {
      pose.scale(1.0F, 1.0F, -1.0F);
      pose.mulPose(Axis.XP.rotationDegrees(pitch));
      pose.mulPose(Axis.YP.rotationDegrees(yaw));
      if (rotate180 && !suppressRotation) {
         pose.mulPose(Axis.ZP.rotationDegrees(180.0F));
      }
   }

   public VertexConsumer setLineWidth(float lineWidth) {
      return this;
   }

   public VertexConsumer setColor(int red, int green, int blue, int alpha) {
      return this;
   }
}
