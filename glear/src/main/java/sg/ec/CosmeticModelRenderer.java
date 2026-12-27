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
import java.util.Collection;
import java.util.EnumSet;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.geom.ModelPart.Polygon;
import net.minecraft.client.model.geom.ModelPart.Vertex;
import net.minecraft.core.Direction;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class CosmeticModelRenderer {
   private static final String PROCEDURAL_BONE_NAME = new String("clawd_procedural");
   private static final String ЫЙ = new String("down");
   private static final float пш = 16.0F;
   private static final float пц = 16.0F;
   private static final float ЫЕ = 16.0F;
   private static final float ЫЗ = 16.0F;
   private static final float ЫН = 16.0F;
   private static final float ЫЩ = 16.0F;
   private static final float Ыа = 16.0F;
   private static final float Ыс = 16.0F;
   private static final float Ых = 16.0F;
   private static final float Ы必 = 16.0F;
   private static final float ЫП = 16.0F;
   private static final float Ыф = 16.0F;
   private static final float Ыл = 16.0F;
   private static final float ЫД = 16.0F;
   private static final float ЫШ = 16.0F;
   private static final float ЫР = 16.0F;
   private static final float Ыз = 16.0F;
   private static final float Ыр = 16.0F;
   private static final float ЫГ = 255.0F;
   private static final float Ыт = 255.0F;
   private static final float ЫА = 255.0F;
   private static final float Ыг = 255.0F;
   private static final float ЫЖ = 255.0F;
   private static final float ЫЭ = 255.0F;
   private static final String ЫФ = new String("up");
   private static final String ЫЮ = new String("north");
   private static final String Ыъ = new String("south");
   private static final String ЫЛ = new String("west");
   private static final String ЫO = new String("east");
   private static final String ЫТ = new String("west");
   private static final String ЫЧ = new String("east");
   private static final String Ыв = new String("west");
   private static final String Ым = new String("north");
   private static final float Ыж = 16.0F;
   private static final float Ыщ = 16.0F;
   private static final float Ы7 = 16.0F;
   private static final float Ыl = 16.0F;
   private static final float Ыо = 16.0F;
   private static final float ЫЪ = 16.0F;
   private static final float Ый = 16.0F;
   private static final float ЫЯ = 16.0F;
   private static final float ЫЦ = 16.0F;
   private static final float Ы4 = 16.0F;
   private static final float Ыя = 16.0F;
   private static final float Ы5 = 5.0E-5F;
   private static final float Ыэ = 1.0E-4F;
   private static final float Ы2 = 5.0E-5F;
   private static final float Ы6 = 1.0E-4F;
   private static final float Ы8 = 5.0E-5F;
   private static final float Ыю = 1.0E-4F;
   private static final String Ыи = new String("south");
   private static final float Ыь = -1.0F;
   private static final String Ые = new String("west");
   private static final String Ыч = new String("east");
   private static final float ЫМ = -1.0F;
   private static final String Ып = new String("up");
   private static final String ЫЫ = new String("down");
   private static final Map<CosmeticModel.Cube, Cube[]> javaCubeCache = new WeakHashMap<>();
   private static final float Ы诶 = -1.0F;
   private static final float ЫБ = -1.0F;
   private static final float Ы西 = -1.0F;
   private static final float ЫК = -1.0F;
   private static final float Ы弟 = -1.0F;

   private static void emitTexturedFace(
      CosmeticModel.FaceUv var0,
      PoseStack var1,
      VertexConsumer var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      int var18,
      int var19,
      int var20,
      int var21,
      float var22,
      float var23,
      float var24,
      float var25,
      boolean var26
   ) {
      if (var0 != null) {
         float var27 = var0.u() / (float)var18;
         float sx = var0.v() / (float)var19;
         float sxx = (var0.u() + var0.width()) / (float)var18;
         float sxxx = (var0.v() + var0.height()) / (float)var19;
         if (var26) {
            float sxxxx = var27;
            var27 = sxx;
            sxx = sxxxx;
         }

         if (var0.rotation() == 0) {
            emitQuad(
               var1,
               var2,
               var3,
               var4,
               var5,
               var6,
               var7,
               var8,
               var9,
               var10,
               var11,
               var12,
               var13,
               var14,
               var27,
               sx,
               sxx,
               sxxx,
               var15,
               var16,
               var17,
               var20,
               var21,
               var22,
               var23,
               var24,
               var25
            );
         } else {
            float[] sxxxx = new float[]{var27, var27, sxx, sxx};
            float[] sxxxxx = new float[]{sx, sxxx, sxxx, sx};
            float[] sxxxxxx = new float[]{var3, var6, var9, var12};
            float[] sxxxxxxx = new float[]{var4, var7, var10, var13};
            float[] sxxxxxxxx = new float[]{var5, var8, var11, var14};
            int sxxxxxxxxx = Math.floorMod(var0.rotation() / 90, 4);
            Pose sxxxxxxxxxx = var1.last();
            Vector3f sxxxxxxxxxxx = sxxxxxxxxxx.normal().transform(new Vector3f(var15, var16, var17)).normalize();

            for (int sxxxxxxxxxxxx = 0; sxxxxxxxxxxxx < 4; sxxxxxxxxxxxx++) {
               int sxxxxxxxxxxxxx = (sxxxxxxxxxxxx + sxxxxxxxxx) % 4;
               emitVertex(
                  sxxxxxxxxxx,
                  var2,
                  sxxxxxx[sxxxxxxxxxxxx],
                  sxxxxxxx[sxxxxxxxxxxxx],
                  sxxxxxxxx[sxxxxxxxxxxxx],
                  sxxxx[sxxxxxxxxxxxxx],
                  sxxxxx[sxxxxxxxxxxxxx],
                  sxxxxxxxxxxx,
                  var20,
                  var21,
                  var22,
                  var23,
                  var24,
                  var25
               );
            }
         }
      }
   }

   private static void emitQuad(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      int var21,
      int var22,
      float var23,
      float var24,
      float var25,
      float var26
   ) {
      Pose var27 = var0.last();
      Vector3f var28 = var27.normal().transform(new Vector3f(var18, var19, var20)).normalize();
      emitVertex(var27, var1, var2, var3, var4, var14, var15, var28, var21, var22, var23, var24, var25, var26);
      emitVertex(var27, var1, var5, var6, var7, var14, var17, var28, var21, var22, var23, var24, var25, var26);
      emitVertex(var27, var1, var8, var9, var10, var16, var17, var28, var21, var22, var23, var24, var25, var26);
      emitVertex(var27, var1, var11, var12, var13, var16, var15, var28, var21, var22, var23, var24, var25, var26);
   }

   private static void renderRelativeBone(
      CosmeticModel.Bone var0, PoseStack var1, VertexConsumer var2, int var3, int var4, int var5, int var6, float var7, float var8, float var9, float var10
   ) {
      var1.pushPose();
      var1.translate(var0.pivotX / 16.0F, -var0.pivotY / 16.0F, var0.pivotZ / 16.0F);
      if (var0.rotationZ != 0.0F) {
         var1.mulPose(Axis.ZP.rotationDegrees(var0.rotationZ));
      }

      if (var0.rotationY != 0.0F) {
         var1.mulPose(Axis.YP.rotationDegrees(var0.rotationY));
      }

      if (var0.rotationX != 0.0F) {
         var1.mulPose(Axis.XP.rotationDegrees(var0.rotationX));
      }

      for (CosmeticModel.Cube var12 : var0.cubes) {
         renderCube(var12, var1, var2, var3, var4, var0.mirror || var12.mirror, var5, var6, var7, var8, var9, var10, true);
      }

      for (CosmeticModel.Bone var14 : var0.children) {
         renderRelativeBone(var14, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      }

      var1.popPose();
   }

   private static void renderFaceUvCube(
      PoseStack var0,
      VertexConsumer var1,
      CosmeticModel.Cube var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      int var12,
      int var13,
      int var14,
      int var15,
      float var16,
      float var17,
      float var18,
      float var19,
      boolean var20
   ) {
      float var21 = var3 - var9;
      float var22 = var4 - var10;
      float var23 = var5 - var11;
      float var24 = var3 + var6 + var9;
      float var25 = var4 + var7 + var10;
      float var26 = var5 + var8 + var11;
      emitTexturedFace(
         var2.faceUv.get(Ым),
         var0,
         var1,
         var24,
         var25,
         var23,
         var24,
         var22,
         var23,
         var21,
         var22,
         var23,
         var21,
         var25,
         var23,
         0.0F,
         0.0F,
         -1.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      emitTexturedFace(
         var2.faceUv.get(Ыи),
         var0,
         var1,
         var21,
         var25,
         var26,
         var21,
         var22,
         var26,
         var24,
         var22,
         var26,
         var24,
         var25,
         var26,
         0.0F,
         0.0F,
         1.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      emitTexturedFace(
         var2.faceUv.get(Ые),
         var0,
         var1,
         var21,
         var25,
         var23,
         var21,
         var22,
         var23,
         var21,
         var22,
         var26,
         var21,
         var25,
         var26,
         -1.0F,
         0.0F,
         0.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      emitTexturedFace(
         var2.faceUv.get(Ыч),
         var0,
         var1,
         var24,
         var25,
         var26,
         var24,
         var22,
         var26,
         var24,
         var22,
         var23,
         var24,
         var25,
         var23,
         1.0F,
         0.0F,
         0.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      emitTexturedFace(
         var2.faceUv.get(Ып),
         var0,
         var1,
         var21,
         var25,
         var23,
         var21,
         var25,
         var26,
         var24,
         var25,
         var26,
         var24,
         var25,
         var23,
         0.0F,
         1.0F,
         0.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
      emitTexturedFace(
         var2.faceUv.get(ЫЫ),
         var0,
         var1,
         var24,
         var22,
         var23,
         var24,
         var22,
         var26,
         var21,
         var22,
         var26,
         var21,
         var22,
         var23,
         0.0F,
         -1.0F,
         0.0F,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20
      );
   }

   private static void renderBoxUvCube(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      int var16,
      int var17,
      int var18,
      int var19,
      float var20,
      float var21,
      float var22,
      float var23,
      boolean var24,
      boolean var25,
      boolean var26,
      boolean var27
   ) {
      float var28 = 1.0F / (float)var16;
      float var29 = 1.0F / (float)var17;
      float var30 = var2 - var8;
      float var31 = var3 - var9;
      float var32 = var4 - var10;
      float var33 = var2 + var5 + var8;
      float var34 = var3 + var6 + var9;
      float var35 = var4 + var7 + var10;
      float var36 = (var11 + var15) * var28;
      float var37 = (var11 + var15 + var13) * var28;
      float var38 = var12 * var29;
      float var39 = (var12 + var15) * var29;
      float var40 = (var11 + var15 + var13) * var28;
      float var41 = (var11 + var15 + var13 * 2.0F) * var28;
      float var42 = var12 * var29;
      float var43 = (var12 + var15) * var29;
      float var44 = (var11 + var15) * var28;
      float var45 = (var11 + var15 + var13) * var28;
      float var46 = (var12 + var15) * var29;
      float var47 = (var12 + var15 + var14) * var29;
      float var48 = (var11 + var15 + var13 + var15) * var28;
      float var49 = (var11 + var15 + var13 + var15 + var13) * var28;
      float var50 = (var12 + var15) * var29;
      float var51 = (var12 + var15 + var14) * var29;
      float var52 = (var11 + var15 + var13) * var28;
      float var53 = (var11 + var15 + var13 + var15) * var28;
      float var54 = (var12 + var15) * var29;
      float var55 = (var12 + var15 + var14) * var29;
      float var56 = var11 * var28;
      float var57 = (var11 + var15) * var28;
      float var58 = (var12 + var15) * var29;
      float var59 = (var12 + var15 + var14) * var29;
      if (var24) {
         float var60 = var56;
         var56 = var57;
         var57 = var60;
         var60 = var52;
         var52 = var53;
         var53 = var60;
         var60 = var44;
         var44 = var45;
         var45 = var60;
         var60 = var48;
         var48 = var49;
         var49 = var60;
         var60 = var36;
         var36 = var37;
         var37 = var60;
         var60 = var40;
         var40 = var41;
         var41 = var60;
      }

      if (var26) {
         emitQuad(
            var0,
            var1,
            var30,
            var34,
            var35,
            var30,
            var34,
            var32,
            var33,
            var34,
            var32,
            var33,
            var34,
            var35,
            var36,
            var38,
            var37,
            var39,
            0.0F,
            1.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
         emitQuad(
            var0,
            var1,
            var30,
            var31,
            var35,
            var30,
            var31,
            var32,
            var33,
            var31,
            var32,
            var33,
            var31,
            var35,
            var36,
            var38,
            var37,
            var39,
            0.0F,
            -1.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      } else {
         emitQuad(
            var0,
            var1,
            var30,
            var34,
            var32,
            var30,
            var34,
            var35,
            var33,
            var34,
            var35,
            var33,
            var34,
            var32,
            var40,
            var42,
            var41,
            var43,
            0.0F,
            1.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
         emitQuad(
            var0,
            var1,
            var30,
            var31,
            var35,
            var30,
            var31,
            var32,
            var33,
            var31,
            var32,
            var33,
            var31,
            var35,
            var36,
            var38,
            var37,
            var39,
            0.0F,
            -1.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      }

      emitQuad(
         var0,
         var1,
         var30,
         var31,
         var32,
         var30,
         var34,
         var32,
         var33,
         var34,
         var32,
         var33,
         var31,
         var32,
         var44,
         var46,
         var45,
         var47,
         0.0F,
         0.0F,
         -1.0F,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23
      );
      if (var27) {
         emitQuad(
            var0,
            var1,
            var30,
            var31,
            var35,
            var30,
            var34,
            var35,
            var33,
            var34,
            var35,
            var33,
            var31,
            var35,
            var44,
            var46,
            var45,
            var47,
            0.0F,
            0.0F,
            1.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      } else {
         emitQuad(
            var0,
            var1,
            var33,
            var31,
            var35,
            var33,
            var34,
            var35,
            var30,
            var34,
            var35,
            var30,
            var31,
            var35,
            var48,
            var50,
            var49,
            var51,
            0.0F,
            0.0F,
            1.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      }

      emitQuad(
         var0,
         var1,
         var30,
         var31,
         var35,
         var30,
         var34,
         var35,
         var30,
         var34,
         var32,
         var30,
         var31,
         var32,
         var56,
         var58,
         var57,
         var59,
         -1.0F,
         0.0F,
         0.0F,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23
      );
      if (var25) {
         emitQuad(
            var0,
            var1,
            var33,
            var31,
            var35,
            var33,
            var34,
            var35,
            var33,
            var34,
            var32,
            var33,
            var31,
            var32,
            var56,
            var58,
            var57,
            var59,
            1.0F,
            0.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      } else {
         emitQuad(
            var0,
            var1,
            var33,
            var31,
            var32,
            var33,
            var34,
            var32,
            var33,
            var34,
            var35,
            var33,
            var31,
            var35,
            var52,
            var54,
            var53,
            var55,
            1.0F,
            0.0F,
            0.0F,
            var18,
            var19,
            var20,
            var21,
            var22,
            var23
         );
      }
   }

   public static void render(
      PoseStack pose,
      VertexConsumer output,
      CosmeticModel model,
      CosmeticAnimationClip animation,
      float time,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha
   ) {
      render(pose, output, model, animation, time, light, overlay, red, green, blue, alpha, null);
   }

   public static void render(
      PoseStack pose, VertexConsumer output, CosmeticModel model, int light, int overlay, float red, float green, float blue, float alpha
   ) {
      render(pose, output, model, null, 0.0F, light, overlay, red, green, blue, alpha);
   }

   private static void emitVertex(
      Pose var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Vector3f var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      var1.addVertex(var0.pose(), var2, var3, var4)
         .setColor(var10, var11, var12, var13)
         .setUv(var5, var6)
         .setOverlay(var9)
         .setLight(var8)
         .setNormal(var7.x, var7.y, var7.z);
   }

   private CosmeticModelRenderer() {
   }

   private static void renderCube(
      CosmeticModel.Cube var0,
      PoseStack var1,
      VertexConsumer var2,
      int var3,
      int var4,
      boolean var5,
      int var6,
      int var7,
      float var8,
      float var9,
      float var10,
      float var11,
      boolean var12
   ) {
      float var13 = var0.originX / 16.0F;
      float var14 = var12 ? -var0.originY / 16.0F - var0.sizeY / 16.0F : var0.originY / 16.0F;
      float var15 = var0.originZ / 16.0F;
      float var16 = var0.sizeX / 16.0F;
      float var17 = var0.sizeY / 16.0F;
      float var18 = var0.sizeZ / 16.0F;
      float var19 = var0.inflateX / 16.0F;
      float var20 = var0.inflateY / 16.0F;
      float var21 = var0.inflateZ / 16.0F;
      boolean var22 = var16 == 0.0F;
      boolean var23 = var17 == 0.0F;
      boolean var24 = var18 == 0.0F;
      if (var22) {
         var13 -= 5.0E-5F;
         var16 = 1.0E-4F;
      }

      if (var23) {
         var14 -= 5.0E-5F;
         var17 = 1.0E-4F;
      }

      if (var24) {
         var15 -= 5.0E-5F;
         var18 = 1.0E-4F;
      }

      if (!var0.faceUv.isEmpty()) {
         renderFaceUvCube(
            var1, var2, var0, var13, var14, var15, var16, var17, var18, var19, var20, var21, var6, var7, var3, var4, var8, var9, var10, var11, var5
         );
      } else {
         renderBoxUvCube(
            var1,
            var2,
            var13,
            var14,
            var15,
            var16,
            var17,
            var18,
            var19,
            var20,
            var21,
            var0.textureU,
            var0.textureV,
            var0.sizeX,
            var0.sizeY,
            var0.sizeZ,
            var6,
            var7,
            var3,
            var4,
            var8,
            var9,
            var10,
            var11,
            var5,
            var22,
            var23,
            var24
         );
      }
   }

   private static void renderJavaUvCube(
      CosmeticModel.Cube var0,
      PoseStack var1,
      VertexConsumer var2,
      int var3,
      int var4,
      boolean var5,
      int var6,
      int var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      Cube[] var12 = javaCubeCache.computeIfAbsent(var0, var0x -> new Cube[2]);
      int var13 = var5 ? 1 : 0;
      Cube var14 = var12[var13];
      if (var14 == null) {
         var14 = new Cube(
            (int)var0.textureU,
            (int)var0.textureV,
            -var0.originX - var0.sizeX,
            var0.originY,
            var0.originZ,
            var0.sizeX,
            var0.sizeY,
            var0.sizeZ,
            var0.inflateX,
            var0.inflateY,
            var0.inflateZ,
            var5,
            (float)var6,
            (float)var7,
            EnumSet.allOf(Direction.class)
         );

         for (int var15 = 0; var15 < var14.polygons.length && !var0.faceUv.isEmpty(); var15++) {
            Polygon var16 = var14.polygons[var15];
            Vector3fc var17 = var16.normal();
            String var18 = var17.y() < 0.0F ? ЫЙ : (var17.y() > 0.0F ? ЫФ : (var17.z() < 0.0F ? ЫЮ : (var17.z() > 0.0F ? Ыъ : (var17.x() < 0.0F ? ЫЛ : ЫO))));
            if (var5 && var17.x() != 0.0F) {
               var18 = var18.equals(ЫТ) ? ЫЧ : Ыв;
            }

            CosmeticModel.FaceUv var19 = var0.faceUv.get(var18);
            if (var19 != null) {
               float var20 = Float.POSITIVE_INFINITY;
               float var21 = Float.NEGATIVE_INFINITY;
               float var22 = Float.POSITIVE_INFINITY;
               float var23 = Float.NEGATIVE_INFINITY;

               for (Vertex var27 : var16.vertices()) {
                  var20 = Math.min(var20, var27.u());
                  var21 = Math.max(var21, var27.u());
                  var22 = Math.min(var22, var27.v());
                  var23 = Math.max(var23, var27.v());
               }

               Vertex[] var38 = new Vertex[4];

               for (int var39 = 0; var39 < var38.length; var39++) {
                  Vertex var40 = var16.vertices()[var39];
                  float var41 = var21 == var20 ? 0.0F : (var40.u() - var20) / (var21 - var20);
                  float var28 = var23 == var22 ? 0.0F : (var40.v() - var22) / (var23 - var22);
                  var38[var39] = var40.remap((var19.u() + var19.width() * var41) / (float)var6, (var19.v() + var19.height() * var28) / (float)var7);
               }

               var14.polygons[var15] = new Polygon(var38, var17);
            }
         }

         var12[var13] = var14;
      }

      Pose var29 = var1.last();

      for (Polygon var33 : var14.polygons) {
         Vector3fc var34 = var33.normal();
         Vector3f var35 = var29.normal().transform(new Vector3f(-var34.x(), var34.y(), var34.z())).normalize();

         for (int var36 = var33.vertices().length - 1; var36 >= 0; var36--) {
            Vertex var37 = var33.vertices()[var36];
            emitVertex(var29, var2, -var37.worldX(), var37.worldY(), var37.worldZ(), var37.u(), var37.v(), var35, var3, var4, var8, var9, var10, var11);
         }
      }
   }

   public static void render(
      PoseStack pose,
      VertexConsumer output,
      CosmeticModel model,
      CosmeticAnimationClip animation,
      float time,
      int light,
      int overlay,
      float red,
      float green,
      float blue,
      float alpha,
      Collection<String> hiddenBones
   ) {
      if (!model.rootBones.isEmpty() && PROCEDURAL_BONE_NAME.equals(model.rootBones.getFirst().name)) {
         ClawdPetGeometry.method_36(pose, output, animation, time, light, red, green, blue, alpha);
      } else {
         if (!model.textureAnimations.isEmpty()) {
            output = new AnimatedTextureVertexConsumer(output, model.textureAnimations);
         }

         if (!model.absolutePivots) {
            for (CosmeticModel.Bone var15 : model.rootBones) {
               renderRelativeBone(var15, pose, output, light, overlay, model.textureWidth, model.textureHeight, red, green, blue, alpha);
            }
         } else {
            for (CosmeticModel.Bone var13 : model.rootBones) {
               renderAbsoluteBone(
                  var13,
                  pose,
                  output,
                  light,
                  overlay,
                  model.textureWidth,
                  model.textureHeight,
                  red,
                  green,
                  blue,
                  alpha,
                  animation,
                  time,
                  hiddenBones,
                  model.javaUv
               );
            }
         }
      }
   }

   private static void renderAbsoluteBone(
      CosmeticModel.Bone var0,
      PoseStack var1,
      VertexConsumer var2,
      int var3,
      int var4,
      int var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10,
      CosmeticAnimationClip var11,
      float var12,
      Collection<String> var13,
      boolean var14
   ) {
      if (var13 == null || !var13.contains(var0.name)) {
         var1.pushPose();
         CosmeticAnimationClip.BoneTransform var15 = var11 == null ? null : var11.sampleBone(var0.name, var12);
         float[] var16 = var15 == null ? null : var15.position();
         float[] var17 = var15 == null ? null : var15.rotation();
         float[] var18 = var15 == null ? null : var15.scale();
         float var19 = var16 == null ? 0.0F : -var16[0];
         float var20 = var16 == null ? 0.0F : var16[1];
         float var21 = var16 == null ? 0.0F : var16[2];
         float var22 = var0.rotationX + (var17 == null ? 0.0F : (var14 ? var17[0] : -var17[0]));
         float var23 = var0.rotationY + (var17 == null ? 0.0F : -var17[1]);
         float var24 = var0.rotationZ + (var17 == null ? 0.0F : (var14 ? -var17[2] : var17[2]));
         var1.translate(var19 / 16.0F, var20 / 16.0F, var21 / 16.0F);
         var1.translate(var0.pivotX / 16.0F, var0.pivotY / 16.0F, var0.pivotZ / 16.0F);
         if (var24 != 0.0F) {
            var1.mulPose(Axis.ZP.rotationDegrees(var24));
         }

         if (var23 != 0.0F) {
            var1.mulPose(Axis.YP.rotationDegrees(var23));
         }

         if (var22 != 0.0F) {
            var1.mulPose(Axis.XP.rotationDegrees(var22));
         }

         if (var18 != null) {
            var1.scale(var18[0], var18[1], var18[2]);
         }

         var1.translate(-var0.pivotX / 16.0F, -var0.pivotY / 16.0F, -var0.pivotZ / 16.0F);

         for (CosmeticModel.Cube var26 : var0.cubes) {
            var1.pushPose();
            var1.translate(var26.pivotX / 16.0F, var26.pivotY / 16.0F, var26.pivotZ / 16.0F);
            if (var26.rotationZ != 0.0F) {
               var1.mulPose(Axis.ZP.rotationDegrees(var26.rotationZ));
            }

            if (var26.rotationY != 0.0F) {
               var1.mulPose(Axis.YP.rotationDegrees(var26.rotationY));
            }

            if (var26.rotationX != 0.0F) {
               var1.mulPose(Axis.XP.rotationDegrees(var26.rotationX));
            }

            var1.translate(-var26.pivotX / 16.0F, -var26.pivotY / 16.0F, -var26.pivotZ / 16.0F);
            if (var14) {
               renderJavaUvCube(
                  var26,
                  var1,
                  var2,
                  var3,
                  var4,
                  var0.mirror || var26.mirror,
                  var5,
                  var6,
                  var7 * ((float)(var0.tint >> 16 & 0xFF) / 255.0F),
                  var8 * ((float)(var0.tint >> 8 & 0xFF) / 255.0F),
                  var9 * ((float)(var0.tint & 0xFF) / 255.0F),
                  var10
               );
            } else {
               renderCube(
                  var26,
                  var1,
                  var2,
                  var3,
                  var4,
                  var0.mirror || var26.mirror,
                  var5,
                  var6,
                  var7 * ((float)(var0.tint >> 16 & 0xFF) / 255.0F),
                  var8 * ((float)(var0.tint >> 8 & 0xFF) / 255.0F),
                  var9 * ((float)(var0.tint & 0xFF) / 255.0F),
                  var10,
                  false
               );
            }

            var1.popPose();
         }

         Vector3f var35 = var0.meshFaces.isEmpty() ? null : new Vector3f();

         for (MeshFace var27 : var0.meshFaces) {
            Pose var28 = var1.last();

            for (MeshVertex var32 : var27.vertices) {
               MeshVector3 var33 = var32.normal == null ? var27.normal : var32.normal;
               Vector3f var34 = var28.normal().transform(var33.x, var33.y, var33.z, var35).normalize();
               emitVertex(var28, var2, var32.position.x, var32.position.y, var32.position.z, var32.u, var32.v, var34, var3, var4, var7, var8, var9, var10);
            }
         }

         for (CosmeticModel.Bone var38 : var0.children) {
            renderAbsoluteBone(var38, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
         }

         var1.popPose();
      }
   }
}
