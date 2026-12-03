package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class WorldGeometryRenderer {
   private static final float MIN_LINE_LENGTH_SQUARED = 1.0E-6F;

   public static void drawLineWithNormal(
      Pose pose, VertexConsumer vertices, float startX, float startY, float startZ, float endX, float endY, float endZ, int color
   ) {
      float deltaX = endX - startX;
      float deltaY = endY - startY;
      float deltaZ = endZ - startZ;
      float lengthSquared = deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ;
      if (!(lengthSquared <= 1.0E-6F)) {
         float inverseLength = 1.0F / (float)Math.sqrt((double)lengthSquared);
         deltaX *= inverseLength;
         deltaY *= inverseLength;
         deltaZ *= inverseLength;
         vertices.addVertex(pose, startX, startY, startZ).setColor(color).setNormal(pose, deltaX, deltaY, deltaZ).setLineWidth(2.0F);
         vertices.addVertex(pose, endX, endY, endZ).setColor(color).setNormal(pose, deltaX, deltaY, deltaZ).setLineWidth(2.0F);
      }
   }

   private WorldGeometryRenderer() {
   }

   public static void drawLine(Pose pose, VertexConsumer vertices, float startX, float startY, float startZ, float endX, float endY, float endZ, int color) {
      if (Float.isFinite(startX) && Float.isFinite(startY) && Float.isFinite(startZ) && Float.isFinite(endX) && Float.isFinite(endY) && Float.isFinite(endZ)) {
         vertices.addVertex(pose, startX, startY, startZ).setColor(color);
         vertices.addVertex(pose, endX, endY, endZ).setColor(color);
      }
   }

   private static void emitQuad(
      Pose pose,
      VertexConsumer vertices,
      float x1,
      float y1,
      float z1,
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
      float x4,
      float y4,
      float z4,
      int color
   ) {
      vertices.addVertex(pose, x1, y1, z1).setColor(color);
      vertices.addVertex(pose, x2, y2, z2).setColor(color);
      vertices.addVertex(pose, x3, y3, z3).setColor(color);
      vertices.addVertex(pose, x4, y4, z4).setColor(color);
   }

   public static Matrix4f getMatrix(PoseStack poseStack) {
      return poseStack.last().pose();
   }

   public static void drawBoxOutlineWithNormals(
      PoseStack poseStack, VertexConsumer vertices, Vec3 camera, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, int color
   ) {
      float relativeMinX = (float)(minX - camera.x);
      float relativeMinY = (float)(minY - camera.y);
      float relativeMinZ = (float)(minZ - camera.z);
      float relativeMaxX = (float)(maxX - camera.x);
      float relativeMaxY = (float)(maxY - camera.y);
      float relativeMaxZ = (float)(maxZ - camera.z);
      Pose pose = poseStack.last();
      drawLineWithNormal(pose, vertices, relativeMinX, relativeMinY, relativeMinZ, relativeMaxX, relativeMinY, relativeMinZ, color);
      drawLineWithNormal(pose, vertices, relativeMaxX, relativeMinY, relativeMinZ, relativeMaxX, relativeMinY, relativeMaxZ, color);
      drawLineWithNormal(pose, vertices, relativeMaxX, relativeMinY, relativeMaxZ, relativeMinX, relativeMinY, relativeMaxZ, color);
      drawLineWithNormal(pose, vertices, relativeMinX, relativeMinY, relativeMaxZ, relativeMinX, relativeMinY, relativeMinZ, color);
      drawLineWithNormal(pose, vertices, relativeMinX, relativeMaxY, relativeMinZ, relativeMaxX, relativeMaxY, relativeMinZ, color);
      drawLineWithNormal(pose, vertices, relativeMaxX, relativeMaxY, relativeMinZ, relativeMaxX, relativeMaxY, relativeMaxZ, color);
      drawLineWithNormal(pose, vertices, relativeMaxX, relativeMaxY, relativeMaxZ, relativeMinX, relativeMaxY, relativeMaxZ, color);
      drawLineWithNormal(pose, vertices, relativeMinX, relativeMaxY, relativeMaxZ, relativeMinX, relativeMaxY, relativeMinZ, color);
      drawLineWithNormal(pose, vertices, relativeMinX, relativeMinY, relativeMinZ, relativeMinX, relativeMaxY, relativeMinZ, color);
      drawLineWithNormal(pose, vertices, relativeMaxX, relativeMinY, relativeMinZ, relativeMaxX, relativeMaxY, relativeMinZ, color);
      drawLineWithNormal(pose, vertices, relativeMaxX, relativeMinY, relativeMaxZ, relativeMaxX, relativeMaxY, relativeMaxZ, color);
      drawLineWithNormal(pose, vertices, relativeMinX, relativeMinY, relativeMaxZ, relativeMinX, relativeMaxY, relativeMaxZ, color);
   }

   public static void drawBox(
      PoseStack poseStack,
      VertexConsumer vertices,
      Vec3 camera,
      double minX,
      double minY,
      double minZ,
      double maxX,
      double maxY,
      double maxZ,
      int color,
      boolean filled
   ) {
      float relativeMinX = (float)(minX - camera.x);
      float relativeMinY = (float)(minY - camera.y);
      float relativeMinZ = (float)(minZ - camera.z);
      float relativeMaxX = (float)(maxX - camera.x);
      float relativeMaxY = (float)(maxY - camera.y);
      float relativeMaxZ = (float)(maxZ - camera.z);
      Pose pose = poseStack.last();
      if (filled) {
         emitQuad(
            pose,
            vertices,
            relativeMinX,
            relativeMinY,
            relativeMinZ,
            relativeMaxX,
            relativeMinY,
            relativeMinZ,
            relativeMaxX,
            relativeMinY,
            relativeMaxZ,
            relativeMinX,
            relativeMinY,
            relativeMaxZ,
            color
         );
         emitQuad(
            pose,
            vertices,
            relativeMinX,
            relativeMaxY,
            relativeMinZ,
            relativeMinX,
            relativeMaxY,
            relativeMaxZ,
            relativeMaxX,
            relativeMaxY,
            relativeMaxZ,
            relativeMaxX,
            relativeMaxY,
            relativeMinZ,
            color
         );
         emitQuad(
            pose,
            vertices,
            relativeMinX,
            relativeMinY,
            relativeMinZ,
            relativeMinX,
            relativeMaxY,
            relativeMinZ,
            relativeMaxX,
            relativeMaxY,
            relativeMinZ,
            relativeMaxX,
            relativeMinY,
            relativeMinZ,
            color
         );
         emitQuad(
            pose,
            vertices,
            relativeMinX,
            relativeMinY,
            relativeMaxZ,
            relativeMaxX,
            relativeMinY,
            relativeMaxZ,
            relativeMaxX,
            relativeMaxY,
            relativeMaxZ,
            relativeMinX,
            relativeMaxY,
            relativeMaxZ,
            color
         );
         emitQuad(
            pose,
            vertices,
            relativeMinX,
            relativeMinY,
            relativeMinZ,
            relativeMinX,
            relativeMinY,
            relativeMaxZ,
            relativeMinX,
            relativeMaxY,
            relativeMaxZ,
            relativeMinX,
            relativeMaxY,
            relativeMinZ,
            color
         );
         emitQuad(
            pose,
            vertices,
            relativeMaxX,
            relativeMinY,
            relativeMinZ,
            relativeMaxX,
            relativeMaxY,
            relativeMinZ,
            relativeMaxX,
            relativeMaxY,
            relativeMaxZ,
            relativeMaxX,
            relativeMinY,
            relativeMaxZ,
            color
         );
      } else {
         drawLine(pose, vertices, relativeMinX, relativeMinY, relativeMinZ, relativeMaxX, relativeMinY, relativeMinZ, color);
         drawLine(pose, vertices, relativeMaxX, relativeMinY, relativeMinZ, relativeMaxX, relativeMinY, relativeMaxZ, color);
         drawLine(pose, vertices, relativeMaxX, relativeMinY, relativeMaxZ, relativeMinX, relativeMinY, relativeMaxZ, color);
         drawLine(pose, vertices, relativeMinX, relativeMinY, relativeMaxZ, relativeMinX, relativeMinY, relativeMinZ, color);
         drawLine(pose, vertices, relativeMinX, relativeMaxY, relativeMinZ, relativeMaxX, relativeMaxY, relativeMinZ, color);
         drawLine(pose, vertices, relativeMaxX, relativeMaxY, relativeMinZ, relativeMaxX, relativeMaxY, relativeMaxZ, color);
         drawLine(pose, vertices, relativeMaxX, relativeMaxY, relativeMaxZ, relativeMinX, relativeMaxY, relativeMaxZ, color);
         drawLine(pose, vertices, relativeMinX, relativeMaxY, relativeMaxZ, relativeMinX, relativeMaxY, relativeMinZ, color);
         drawLine(pose, vertices, relativeMinX, relativeMinY, relativeMinZ, relativeMinX, relativeMaxY, relativeMinZ, color);
         drawLine(pose, vertices, relativeMaxX, relativeMinY, relativeMinZ, relativeMaxX, relativeMaxY, relativeMinZ, color);
         drawLine(pose, vertices, relativeMaxX, relativeMinY, relativeMaxZ, relativeMaxX, relativeMaxY, relativeMaxZ, color);
         drawLine(pose, vertices, relativeMinX, relativeMinY, relativeMaxZ, relativeMinX, relativeMaxY, relativeMaxZ, color);
      }
   }
}
