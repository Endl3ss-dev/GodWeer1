package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class GradientBoxRenderer {
   private static final float сФГ = 0.002F;
   private static final double сФт = 0.015;
   private static final float сФА = 0.16F;
   private static final float сФг = 0.035F;
   private static final double сФЖ = 0.28;
   private static final double сФЭ = 0.16;
   private static final double сФЙ = 0.46;
   private static final double сФФ = 0.0012;
   private static final double сФЮ = 0.004;
   private static final double сФъ = 0.014;
   private static final double сФЛ = 0.5;
   private static final float сФO = 0.28F;
   private static final float сФТ = 0.28F;
   private static final double сФЧ = 0.12;
   private static final double сФв = 0.76;
   private static final double сФж = 0.09;
   private static final double сФщ = 0.07;
   private static final float сФ7 = 0.28F;
   private static final double сФl = 0.7;
   private static final float сФо = 0.5F;
   private static final double сФЪ = 0.7;
   private static final float сФй = 0.5F;
   private static final double сФЯ = 0.7;
   private static final float сФЦ = 0.5F;
   private static final double сФ4 = 0.7;
   private static final float сФя = 0.5F;
   private static final float сФ5 = 0.1F;
   private static final float сФэ = 0.25F;
   private static final float сФ2 = 0.16F;
   private static final float сФ6 = 0.95F;
   private static final float сФ8 = 2.4F;
   private static final double сФю = 4.0;
   private static final double сФм = 2.0;
   private static final double сФь = 1.0E-12;
   private static final double сФи = -0.5;
   private static final double сФе = 1.0E-12;
   private static final double сФМ = 0.9;
   private static final double сФч = 0.5;

   private static void drawGlowLine(Pose pose, VertexConsumer vertices, Vec3 start, Vec3 end, double width, int color, float opacity) {
      int outerColor = ColorUtils.withOpacity(color, opacity * 0.1F);
      int middleColor = ColorUtils.withOpacity(color, opacity * 0.25F);
      int innerColor = ColorUtils.withOpacity(ColorUtils.lerpRgba(color, -1, 0.16F), Math.min(0.95F, opacity * 2.4F));
      drawRibbon(pose, vertices, start, end, width * 4.0, outerColor, outerColor);
      drawRibbon(pose, vertices, start, end, width * 2.0, middleColor, middleColor);
      drawRibbon(pose, vertices, start, end, width, innerColor, innerColor);
   }

   private static void emitVertex(Pose pose, VertexConsumer vertices, double x, double y, double z, int color) {
      vertices.addVertex(pose, (float)x, (float)y, (float)z).setColor(color);
   }

   private static void drawSide(
      Pose pose, VertexConsumer vertices, double startX, double startZ, double endX, double endZ, double bottomY, double topY, int bottomColor, int topColor
   ) {
      emitVertex(pose, vertices, startX, bottomY, startZ, bottomColor);
      emitVertex(pose, vertices, endX, bottomY, endZ, bottomColor);
      emitVertex(pose, vertices, endX, topY, endZ, topColor);
      emitVertex(pose, vertices, startX, topY, startZ, topColor);
   }

   private GradientBoxRenderer() {
   }

   private static void drawSides(Pose pose, VertexConsumer vertices, AABB bounds, int bottomColor, int topColor) {
      drawSide(pose, vertices, bounds.minX, bounds.minZ, bounds.maxX, bounds.minZ, bounds.minY, bounds.maxY, bottomColor, topColor);
      drawSide(pose, vertices, bounds.maxX, bounds.minZ, bounds.maxX, bounds.maxZ, bounds.minY, bounds.maxY, bottomColor, topColor);
      drawSide(pose, vertices, bounds.maxX, bounds.maxZ, bounds.minX, bounds.maxZ, bounds.minY, bounds.maxY, bottomColor, topColor);
      drawSide(pose, vertices, bounds.minX, bounds.maxZ, bounds.minX, bounds.minZ, bounds.minY, bounds.maxY, bottomColor, topColor);
   }

   private static void drawRibbon(Pose pose, VertexConsumer vertices, Vec3 start, Vec3 end, double width, int startColor, int endColor) {
      Vec3 delta = end.subtract(start);
      if (!(delta.lengthSqr() < 1.0E-12)) {
         Vec3 towardCamera = start.add(end).scale(-0.5);
         Vec3 halfWidthOffset = delta.cross(towardCamera);
         if (halfWidthOffset.lengthSqr() < 1.0E-12) {
            halfWidthOffset = delta.cross(Math.abs(delta.y) < delta.length() * 0.9 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0));
         }

         halfWidthOffset = halfWidthOffset.scale(width * 0.5 / Math.sqrt(halfWidthOffset.lengthSqr()));
         emitVertex(pose, vertices, start.x - halfWidthOffset.x, start.y - halfWidthOffset.y, start.z - halfWidthOffset.z, startColor);
         emitVertex(pose, vertices, end.x - halfWidthOffset.x, end.y - halfWidthOffset.y, end.z - halfWidthOffset.z, endColor);
         emitVertex(pose, vertices, end.x + halfWidthOffset.x, end.y + halfWidthOffset.y, end.z + halfWidthOffset.z, endColor);
         emitVertex(pose, vertices, start.x + halfWidthOffset.x, start.y + halfWidthOffset.y, start.z + halfWidthOffset.z, startColor);
      }
   }

   public static void render(
      PoseStack poseStack, VertexConsumer vertices, Vec3 camera, AABB bounds, int bottomColor, int topColor, float opacity, float scanPhase
   ) {
      opacity = Math.clamp(opacity, 0.0F, 1.0F);
      if (!(opacity < 0.002F)) {
         AABB relativeBounds = bounds.inflate(0.015).move(-camera.x, -camera.y, -camera.z);
         Pose pose = poseStack.last();
         int bottomTint = ColorUtils.withOpacity(bottomColor, opacity * 0.16F);
         int topTint = ColorUtils.withOpacity(topColor, opacity * 0.035F);
         drawSides(pose, vertices, relativeBounds, bottomTint, topTint);
         double horizontalSize = Math.min(relativeBounds.getXsize(), relativeBounds.getZsize());
         double cornerLength = horizontalSize * 0.28;
         double cornerHeight = Math.min(relativeBounds.getYsize() * 0.16, horizontalSize * 0.46);
         double lineWidth = Math.clamp(relativeBounds.getCenter().length() * 0.0012, 0.004, 0.014);

         for (int xSide = 0; xSide < 2; xSide++) {
            for (int zSide = 0; zSide < 2; zSide++) {
               double cornerX = xSide == 0 ? relativeBounds.minX : relativeBounds.maxX;
               double cornerZ = zSide == 0 ? relativeBounds.minZ : relativeBounds.maxZ;
               Vec3 bottomCorner = new Vec3(cornerX, relativeBounds.minY, cornerZ);
               Vec3 topCorner = new Vec3(cornerX, relativeBounds.maxY, cornerZ);
               drawRibbon(
                  pose,
                  vertices,
                  bottomCorner,
                  topCorner,
                  lineWidth * 0.5,
                  ColorUtils.withOpacity(bottomColor, opacity * 0.28F),
                  ColorUtils.withOpacity(topColor, opacity * 0.28F)
               );

               for (int ySide = 0; ySide < 2; ySide++) {
                  Vec3 corner = ySide == 0 ? bottomCorner : topCorner;
                  int cornerColor = ySide == 0 ? bottomColor : topColor;
                  drawGlowLine(pose, vertices, corner, corner.add(xSide == 0 ? cornerLength : -cornerLength, 0.0, 0.0), lineWidth, cornerColor, opacity);
                  drawGlowLine(pose, vertices, corner, corner.add(0.0, 0.0, zSide == 0 ? cornerLength : -cornerLength), lineWidth, cornerColor, opacity);
                  drawGlowLine(pose, vertices, corner, corner.add(0.0, ySide == 0 ? cornerHeight : -cornerHeight, 0.0), lineWidth, cornerColor, opacity);
               }
            }
         }

         if (scanPhase >= 0.0F) {
            float phase = Math.clamp(scanPhase, 0.0F, 1.0F);
            double scanY = relativeBounds.minY + relativeBounds.getYsize() * (0.12 + (double)phase * 0.76);
            int scanColor = ColorUtils.lerpRgba(bottomColor, topColor, phase);
            double bandHeight = Math.min(0.09, relativeBounds.getYsize() * 0.07);
            AABB bandBounds = new AABB(relativeBounds.minX, scanY - bandHeight, relativeBounds.minZ, relativeBounds.maxX, scanY, relativeBounds.maxZ);
            drawSides(pose, vertices, bandBounds, ColorUtils.withOpacity(scanColor, 0.0F), ColorUtils.withOpacity(scanColor, opacity * 0.28F));
            Vec3 firstCorner = new Vec3(relativeBounds.minX, scanY, relativeBounds.minZ);
            Vec3 secondCorner = new Vec3(relativeBounds.maxX, scanY, relativeBounds.minZ);
            Vec3 thirdCorner = new Vec3(relativeBounds.maxX, scanY, relativeBounds.maxZ);
            Vec3 fourthCorner = new Vec3(relativeBounds.minX, scanY, relativeBounds.maxZ);
            drawGlowLine(pose, vertices, firstCorner, secondCorner, lineWidth * 0.7, scanColor, opacity * 0.5F);
            drawGlowLine(pose, vertices, secondCorner, thirdCorner, lineWidth * 0.7, scanColor, opacity * 0.5F);
            drawGlowLine(pose, vertices, thirdCorner, fourthCorner, lineWidth * 0.7, scanColor, opacity * 0.5F);
            drawGlowLine(pose, vertices, fourthCorner, firstCorner, lineWidth * 0.7, scanColor, opacity * 0.5F);
         }
      }
   }
}
