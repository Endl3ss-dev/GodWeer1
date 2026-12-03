package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.geom.ModelPart.Polygon;
import net.minecraft.client.model.geom.ModelPart.Vertex;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import sg.mx.ModelPartAccessor;

public final class ModelBendingRenderer {
   private static final float ЕФр = 1.0E-4F;
   private static final float ЕФГ = 1.0E-4F;
   private static final float ЕФт = 0.375F;
   private static final float ЕФА = -0.375F;
   private static final float ЕФг = 16.0F;
   private static final float ЕФЖ = 16.0F;
   private static final float ЕФЭ = 16.0F;
   private static final double ЕФЙ = 0.001F;
   private static final float ЕФФ = -1.0F;
   private static final float ЕФЮ = 0.5F;
   private static final float ЕФъ = 1.0E-4F;
   private static final float ЕФЛ = 0.5F;
   private static final float ЕФO = -1.0F;
   private static final float ЕФТ = 1.0E-6F;
   private static final float ЕФЧ = 0.5F;
   private static final float ЕФв = 0.5F;
   private static final float ЕФж = 0.5F;
   private static final Map<Cube, ModelBendingRenderer.Bend> cubeBends = Collections.synchronizedMap(new WeakHashMap<>());
   private static final Map<ModelPart, ModelBendingRenderer.Bend> partBends = Collections.synchronizedMap(new WeakHashMap<>());
   private static final Map<ModelPart, Object> partOwners = Collections.synchronizedMap(new WeakHashMap<>());
   private static final ThreadLocal<Object> currentOwner = new ThreadLocal<>();

   private static Vector3f computeNormal(ModelBendingRenderer.BentVertex[] vertices, Polygon polygon) {
      Vector3f firstDiagonal = new Vector3f(vertices[0].position).sub(vertices[2].position);
      Vector3f secondDiagonal = new Vector3f(vertices[1].position).sub(vertices[3].position);
      Vector3f normal = firstDiagonal.cross(secondDiagonal);
      if (normal.lengthSquared() < 1.0E-6F) {
         normal.set(polygon.normal());
      } else {
         normal.normalize();
      }

      if (normal.dot(polygon.normal()) < 0.0F) {
         normal.negate();
      }

      return normal;
   }

   private static ModelBendingRenderer.BentVertex interpolateVertex(
      Vertex[] vertices, float u, float v, ModelBendingRenderer.CubeBounds bounds, ModelBendingRenderer.Bend bend
   ) {
      float firstWeight = (1.0F - u) * (1.0F - v);
      float secondWeight = u * (1.0F - v);
      float thirdWeight = u * v;
      float fourthWeight = (1.0F - u) * v;
      Vector3f position = new Vector3f(
         vertices[0].x() * firstWeight + vertices[1].x() * secondWeight + vertices[2].x() * thirdWeight + vertices[3].x() * fourthWeight,
         vertices[0].y() * firstWeight + vertices[1].y() * secondWeight + vertices[2].y() * thirdWeight + vertices[3].y() * fourthWeight,
         vertices[0].z() * firstWeight + vertices[1].z() * secondWeight + vertices[2].z() * thirdWeight + vertices[3].z() * fourthWeight
      );
      float textureU = vertices[0].u() * firstWeight + vertices[1].u() * secondWeight + vertices[2].u() * thirdWeight + vertices[3].u() * fourthWeight;
      float textureV = vertices[0].v() * firstWeight + vertices[1].v() * secondWeight + vertices[2].v() * thirdWeight + vertices[3].v() * fourthWeight;
      return new ModelBendingRenderer.BentVertex(bendPosition(position, bounds, bend), textureU, textureV);
   }

   public static void clearPartBend(ModelPart part) {
      partBends.remove(part);
   }

   public static void applyPartBend(ModelPart part, PoseStack poseStack) {
      Object owner = currentOwner.get();
      if (owner != null) {
         ModelBendingRenderer.Bend bend = partBends.get(part);
         if (bend != null && bend.owner == owner) {
            float axisAngle = -bend.direction;
            poseStack.translate(0.0F, 0.375F, 0.0F);
            poseStack.mulPose(new Quaternionf().rotateAxis(bend.angle, (float)Math.cos((double)axisAngle), 0.0F, (float)Math.sin((double)axisAngle)));
            poseStack.translate(0.0F, -0.375F, 0.0F);
         }
      }
   }

   public static Object pushOwnerForPart(ModelPart part) {
      Object previousOwner = currentOwner.get();
      setCurrentOwner(partOwners.get(part));
      return previousOwner;
   }

   public static void clearCubeBends(ModelPart part) {
      for (Cube cube : ((ModelPartAccessor)(Object)part).dimasik$getCuboids()) {
         cubeBends.remove(cube);
      }
   }

   public static void setPartBend(ModelPart part, Object owner, float direction, float angle) {
      if (Math.abs(angle) < 1.0E-4F) {
         partBends.remove(part);
      } else {
         partBends.put(part, new ModelBendingRenderer.Bend(owner, false, direction, angle));
      }
   }

   private static void renderPolygon(
      Polygon polygon,
      ModelBendingRenderer.CubeBounds bounds,
      ModelBendingRenderer.Bend bend,
      Pose pose,
      VertexConsumer vertices,
      int light,
      int overlay,
      int color
   ) {
      Vertex[] sourceVertices = polygon.vertices();
      int columns = getSubdivisionCount(sourceVertices[0], sourceVertices[1]);
      int rows = getSubdivisionCount(sourceVertices[1], sourceVertices[2]);

      for (int row = 0; row < rows; row++) {
         float startV = (float)row / (float)rows;
         float endV = (float)(row + 1) / (float)rows;

         for (int column = 0; column < columns; column++) {
            float startU = (float)column / (float)columns;
            float endU = (float)(column + 1) / (float)columns;
            ModelBendingRenderer.BentVertex[] quad = new ModelBendingRenderer.BentVertex[]{
               interpolateVertex(sourceVertices, startU, startV, bounds, bend),
               interpolateVertex(sourceVertices, endU, startV, bounds, bend),
               interpolateVertex(sourceVertices, endU, endV, bounds, bend),
               interpolateVertex(sourceVertices, startU, endV, bounds, bend)
            };
            Vector3f normal = computeNormal(quad, polygon);
            pose.transformNormal(normal, normal).normalize();

            for (ModelBendingRenderer.BentVertex vertex : quad) {
               Vector3f transformedPosition = pose.pose()
                  .transformPosition(vertex.position.x / 16.0F, vertex.position.y / 16.0F, vertex.position.z / 16.0F, new Vector3f());
               vertices.addVertex(
                  transformedPosition.x, transformedPosition.y, transformedPosition.z, color, vertex.u, vertex.v, overlay, light, normal.x, normal.y, normal.z
               );
            }
         }
      }
   }

   public static Object getOrCreateOwner(ModelPart part) {
      return partOwners.computeIfAbsent(part, var0x -> new Object());
   }

   private static ModelBendingRenderer.CubeBounds getBounds(Cube cube) {
      float minY = Float.POSITIVE_INFINITY;
      float maxY = Float.NEGATIVE_INFINITY;

      for (Polygon polygon : cube.polygons) {
         for (Vertex vertex : polygon.vertices()) {
            minY = Math.min(minY, vertex.y());
            maxY = Math.max(maxY, vertex.y());
         }
      }

      return new ModelBendingRenderer.CubeBounds(
         (cube.minX + cube.maxX) * 0.5F, (cube.minY + cube.maxY) * 0.5F, (cube.minZ + cube.maxZ) * 0.5F, minY, maxY, maxY - minY
      );
   }

   public static void setCubeBends(ModelPart part, Object owner, boolean down, float direction, float angle) {
      for (Cube cube : ((ModelPartAccessor)(Object)part).dimasik$getCuboids()) {
         if (Math.abs(angle) < 1.0E-4F) {
            cubeBends.remove(cube);
         } else {
            cubeBends.put(cube, new ModelBendingRenderer.Bend(owner, down, direction, angle));
         }
      }
   }

   private static Vector3f bendPosition(Vector3f position, ModelBendingRenderer.CubeBounds bounds, ModelBendingRenderer.Bend bend) {
      float verticalSign = bend.down ? -1.0F : 1.0F;
      float axisX = (float)Math.cos((double)bend.direction);
      float axisZ = (float)Math.sin((double)bend.direction) * verticalSign;
      float perpendicularX = verticalSign * axisZ;
      float perpendicularZ = -verticalSign * axisX;
      float perpendicularOffset = perpendicularX * (position.x - bounds.centerX) + perpendicularZ * (position.z - bounds.centerZ);
      if (!bend.down) {
         perpendicularOffset = -perpendicularOffset;
      }

      float firstEndDistance = bend.down ? bounds.minY - position.y : position.y - bounds.maxY;
      float secondEndDistance = bend.down ? bounds.maxY - position.y : position.y - bounds.minY;
      float shear = (float)Math.tan((double)(bend.angle * 0.5F)) * perpendicularOffset;
      Vector3f result = new Vector3f(position);
      float halfHeight = Math.max(1.0E-4F, bounds.height * 0.5F) * (bend.down ? -1.0F : 1.0F);
      if (Math.abs(firstEndDistance) < Math.abs(secondEndDistance)) {
         result.y += verticalSign * -firstEndDistance / halfHeight * shear;
         result.sub(bounds.centerX, bounds.centerY, bounds.centerZ)
            .rotateAxis(bend.angle, axisX, 0.0F, axisZ)
            .add(bounds.centerX, bounds.centerY, bounds.centerZ);
      } else {
         result.y += verticalSign * -secondEndDistance / halfHeight * shear;
      }

      return result;
   }

   private static int getSubdivisionCount(Vertex start, Vertex end) {
      float deltaX = end.x() - start.x();
      float deltaY = end.y() - start.y();
      float deltaZ = end.z() - start.z();
      return Math.max(1, (int)Math.floor(Math.sqrt((double)(deltaX * deltaX + deltaY * deltaY + deltaZ * deltaZ)) + 0.001F));
   }

   private ModelBendingRenderer() {
   }

   public static void setCurrentOwner(Object owner) {
      if (owner == null) {
         currentOwner.remove();
      } else {
         currentOwner.set(owner);
      }
   }

   public static boolean renderCube(Cube cube, Pose pose, VertexConsumer vertices, int light, int overlay, int color) {
      Object owner = currentOwner.get();
      if (owner == null) {
         return false;
      } else {
         ModelBendingRenderer.Bend bend = cubeBends.get(cube);
         if (bend != null && bend.owner == owner) {
            ModelBendingRenderer.CubeBounds bounds = getBounds(cube);

            for (Polygon polygon : cube.polygons) {
               renderPolygon(polygon, bounds, bend, pose, vertices, light, overlay, color);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private static record Bend(Object owner, boolean down, float direction, float angle) {
   }

   private static record BentVertex(Vector3f position, float u, float v) {
   }

   private static record CubeBounds(float centerX, float centerY, float centerZ, float minY, float maxY, float height) {
   }
}
