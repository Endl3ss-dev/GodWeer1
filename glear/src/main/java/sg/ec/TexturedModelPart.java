package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.List;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class TexturedModelPart {
   public float pivotX;
   public float pivotY;
   public float pivotZ;
   public float rotationX;
   public float rotationY;
   public float rotationZ;
   public boolean visible = true;
   protected final List<TexturedModelPart> children = new ArrayList<>();
   protected final List<TexturedModelPart.Quad> quads = new ArrayList<>();
   protected final int textureWidth;
   protected final int textureHeight;
   protected final int textureU;
   protected final int textureV;
   private static final float ЩКм = -1.0F;
   private static final float ЩКь = -1.0F;
   private static final float ЩКи = -1.0F;
   private static final float ЩКе = 16.0F;
   private static final float ЩКМ = 16.0F;
   private static final float ЩКч = 16.0F;

   protected void addQuad(float[][] positions, float u0, float v0, float u1, float v1, Vector3f normal) {
      TexturedModelPart.Vertex[] var7 = new TexturedModelPart.Vertex[]{
         new TexturedModelPart.Vertex(positions[0][0], positions[0][1], positions[0][2], u1 / (float)this.textureWidth, v0 / (float)this.textureHeight),
         new TexturedModelPart.Vertex(positions[1][0], positions[1][1], positions[1][2], u0 / (float)this.textureWidth, v0 / (float)this.textureHeight),
         new TexturedModelPart.Vertex(positions[2][0], positions[2][1], positions[2][2], u0 / (float)this.textureWidth, v1 / (float)this.textureHeight),
         new TexturedModelPart.Vertex(positions[3][0], positions[3][1], positions[3][2], u1 / (float)this.textureWidth, v1 / (float)this.textureHeight)
      };
      this.quads.add(new TexturedModelPart.Quad(var7, normal));
   }

   public void addBox(float x, float y, float z, int width, int height, int depth) {
      float var7 = x + (float)width;
      float var8 = y + (float)height;
      float var9 = z + (float)depth;
      float[] var10 = new float[]{x, y, z};
      float[] var11 = new float[]{var7, y, z};
      float[] var12 = new float[]{var7, var8, z};
      float[] var13 = new float[]{x, var8, z};
      float[] var14 = new float[]{x, y, var9};
      float[] var15 = new float[]{var7, y, var9};
      float[] var16 = new float[]{var7, var8, var9};
      float[] var17 = new float[]{x, var8, var9};
      float var18 = (float)this.textureU;
      float var19 = (float)this.textureV;
      float var21 = var18 + (float)depth;
      float var22 = var18 + (float)depth + (float)width;
      float var23 = var18 + (float)depth + (float)width + (float)width;
      float var24 = var18 + (float)depth + (float)width + (float)depth;
      float var25 = var18 + (float)depth + (float)width + (float)depth + (float)width;
      float var27 = var19 + (float)depth;
      float var28 = var19 + (float)depth + (float)height;
      this.addQuad(new float[][]{var15, var14, var10, var11}, var21, var19, var22, var27, new Vector3f(0.0F, -1.0F, 0.0F));
      this.addQuad(new float[][]{var12, var13, var17, var16}, var22, var27, var23, var19, new Vector3f(0.0F, 1.0F, 0.0F));
      this.addQuad(new float[][]{var10, var14, var17, var13}, var18, var27, var21, var28, new Vector3f(-1.0F, 0.0F, 0.0F));
      this.addQuad(new float[][]{var11, var10, var13, var12}, var21, var27, var22, var28, new Vector3f(0.0F, 0.0F, -1.0F));
      this.addQuad(new float[][]{var15, var11, var12, var16}, var22, var27, var24, var28, new Vector3f(1.0F, 0.0F, 0.0F));
      this.addQuad(new float[][]{var14, var15, var16, var17}, var24, var27, var25, var28, new Vector3f(0.0F, 0.0F, 1.0F));
   }

   public void render(PoseStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha) {
      if (this.visible) {
         matrices.pushPose();
         this.applyTransform(matrices);
         Pose var9 = matrices.last();

         for (TexturedModelPart.Quad var11 : this.quads) {
            var11.render(var9, vertices, light, overlay, red, green, blue, alpha);
         }

         for (TexturedModelPart var13 : this.children) {
            var13.render(matrices, vertices, light, overlay, red, green, blue, alpha);
         }

         matrices.popPose();
      }
   }

   public TexturedModelPart(int textureWidth, int textureHeight, int textureU, int textureV) {
      this.textureWidth = textureWidth;
      this.textureHeight = textureHeight;
      this.textureU = textureU;
      this.textureV = textureV;
   }

   public void setPivot(float x, float y, float z) {
      this.pivotX = x;
      this.pivotY = y;
      this.pivotZ = z;
   }

   public void addChild(TexturedModelPart child) {
      this.children.add(child);
   }

   public void applyTransform(PoseStack matrices) {
      matrices.translate(this.pivotX / 16.0F, this.pivotY / 16.0F, this.pivotZ / 16.0F);
      if (this.rotationZ != 0.0F) {
         matrices.mulPose(Axis.ZP.rotation(this.rotationZ));
      }

      if (this.rotationY != 0.0F) {
         matrices.mulPose(Axis.YP.rotation(this.rotationY));
      }

      if (this.rotationX != 0.0F) {
         matrices.mulPose(Axis.XP.rotation(this.rotationX));
      }
   }

   protected static final class Quad {
      final TexturedModelPart.Vertex[] vertices;
      final Vector3f normal;
      private static final float НъЦ = 16.0F;
      private static final float Нъ4 = 16.0F;
      private static final float Нъя = 16.0F;

      void render(Pose pose, VertexConsumer consumer, int light, int overlay, float red, float green, float blue, float alpha) {
         Matrix4f var9 = pose.pose();
         Matrix3f sx = pose.normal();
         Vector3f sxx = sx.transform(new Vector3f(this.normal.x, this.normal.y, this.normal.z));

         for (TexturedModelPart.Vertex sxxx : this.vertices) {
            Vector3f sxxxx = var9.transformPosition(new Vector3f(sxxx.x() / 16.0F, sxxx.y() / 16.0F, sxxx.z() / 16.0F));
            consumer.addVertex(sxxxx.x, sxxxx.y, sxxxx.z)
               .setColor(red, green, blue, alpha)
               .setUv(sxxx.u(), sxxx.v())
               .setOverlay(overlay)
               .setLight(light)
               .setNormal(sxx.x, sxx.y, sxx.z);
         }
      }

      Quad(TexturedModelPart.Vertex[] vertices, Vector3f normal) {
         this.vertices = vertices;
         this.normal = normal;
      }
   }

   protected static record Vertex(float x, float y, float z, float u, float v) {
   }
}
