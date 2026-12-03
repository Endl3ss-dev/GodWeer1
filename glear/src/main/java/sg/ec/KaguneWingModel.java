package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class KaguneWingModel extends WingModel {
   private static final int Дк = 18;
   private static final float[][] 必 = new float[][]{
      {0.08438F, 0.1F, 0.0125F},
      {0.14911F, 0.07842F, 0.06928F},
      {0.22179F, 0.04038F, 0.11723F},
      {0.30059F, -0.01158F, 0.15561F},
      {0.38368F, -0.07488F, 0.18368F},
      {0.46925F, -0.14701F, 0.20068F},
      {0.55547F, -0.22539F, 0.20586F},
      {0.64052F, -0.30749F, 0.19848F},
      {0.72257F, -0.39074F, 0.17778F},
      {0.79981F, -0.47261F, 0.14302F},
      {0.8704F, -0.55054F, 0.09344F},
      {0.93253F, -0.62198F, 0.02831F}
   };
   private static final float[][] П = Ч(必);
   private static final float[][] ф = new float[][]{
      {0.07813F, 0.31563F, 0.0125F},
      {0.14968F, 0.32694F, 0.07296F},
      {0.22736F, 0.35176F, 0.12276F},
      {0.30962F, 0.38809F, 0.16138F},
      {0.39491F, 0.43391F, 0.18831F},
      {0.48167F, 0.48724F, 0.20305F},
      {0.56836F, 0.54609F, 0.20508F},
      {0.65342F, 0.60846F, 0.19389F},
      {0.7353F, 0.67234F, 0.16898F},
      {0.81245F, 0.73574F, 0.12983F},
      {0.88332F, 0.79668F, 0.07594F},
      {0.94635F, 0.85313F, 0.00679F}
   };
   private static final float[][] л = Ч(ф);
   private static final float З2м = 1.0E9F;
   private static final float З2ь = 1.6F;
   private static final float З2и = 3.2F;
   private static final float З2е = 4.8F;
   private static final float З2М = 0.215F;
   private static final float З2ч = -0.025F;
   private static final float З2п = 0.38F;
   private static final float З2Ы = 0.018F;
   private static final float З2诶 = 0.035F;
   private static final float З2Б = 0.34906587F;
   private static final float З2西 = 0.34906587F;
   private static final float З2К = 18.0F;
   private static final float З2弟 = 18.0F;
   private static final float З2О = 18.0F;
   private static final float З2В = 18.0F;
   private static final float З2Ь = 0.92F;
   private static final float З2У = 0.018F;
   private static final float З2б = 0.092F;
   private static final float З2С = 0.08438F;
   private static final float З2д = 0.1F;
   private static final float З2И = 0.0125F;
   private static final float З29 = 0.14911F;
   private static final float З2к = 0.07842F;
   private static final float З23 = 0.06928F;
   private static final float З2衣 = 0.22179F;
   private static final float З2Х = 0.04038F;
   private static final float З21 = 0.11723F;
   private static final float З2н = 0.30059F;
   private static final float З2_ = -0.01158F;
   private static final float З20 = 0.15561F;
   private static final float З2у = 0.38368F;
   private static final float З2I = -0.07488F;
   private static final float З2ы = 0.18368F;
   private static final float З2ш = 0.46925F;
   private static final float З2ц = -0.14701F;
   private static final float З6Е = 0.20068F;
   private static final float З6З = 0.55547F;
   private static final float З6Н = -0.22539F;
   private static final float З6Щ = 0.20586F;
   private static final float З6а = 0.64052F;
   private static final float З6с = -0.30749F;
   private static final float З6х = 0.19848F;
   private static final float З6必 = 0.72257F;
   private static final float З6П = -0.39074F;
   private static final float З6ф = 0.17778F;
   private static final float З6л = 0.79981F;
   private static final float З6Д = -0.47261F;
   private static final float З6Ш = 0.14302F;
   private static final float З6Р = 0.8704F;
   private static final float З6з = -0.55054F;
   private static final float З6р = 0.09344F;
   private static final float З6Г = 0.93253F;
   private static final float З6т = -0.62198F;
   private static final float З6А = 0.02831F;
   private static final float З6г = 0.07813F;
   private static final float З6Ж = 0.31563F;
   private static final float З6Э = 0.0125F;
   private static final float З6Й = 0.14968F;
   private static final float З6Ф = 0.32694F;
   private static final float З6Ю = 0.07296F;
   private static final float З6ъ = 0.22736F;
   private static final float З6Л = 0.35176F;
   private static final float З6O = 0.12276F;
   private static final float З6Т = 0.30962F;
   private static final float З6Ч = 0.38809F;
   private static final float З6в = 0.16138F;
   private static final float З6ж = 0.39491F;
   private static final float З6щ = 0.43391F;
   private static final float З67 = 0.18831F;
   private static final float З6l = 0.48167F;
   private static final float З6о = 0.48724F;
   private static final float З6Ъ = 0.20305F;
   private static final float З6й = 0.56836F;
   private static final float З6Я = 0.54609F;
   private static final float З6Ц = 0.20508F;
   private static final float З64 = 0.65342F;
   private static final float З6я = 0.60846F;
   private static final float З65 = 0.19389F;
   private static final float З6э = 0.7353F;
   private static final float З62 = 0.67234F;
   private static final float З66 = 0.16898F;
   private static final float З68 = 0.81245F;
   private static final float З6ю = 0.73574F;
   private static final float З6м = 0.12983F;
   private static final float З6ь = 0.88332F;
   private static final float З6и = 0.79668F;
   private static final float З6е = 0.07594F;
   private static final float З6М = 0.94635F;
   private static final float З6ч = 0.85313F;
   private static final float З6п = 0.00679F;

   private static float[][] Ч(float[][] var0) {
      float[][] var1 = new float[var0.length][3];

      for (int sx = 0; sx < var0.length; sx++) {
         var1[sx][0] = -var0[sx][0];
         var1[sx][1] = var0[sx][1];
         var1[sx][2] = var0[sx][2];
      }

      return var1;
   }

   private void Ч(
      Pose var1,
      VertexConsumer var2,
      KaguneWingModel.WingPoint var3,
      KaguneWingModel.WingSection var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      float var15 = (float)Math.cos((double)var6);
      float var16 = (float)Math.sin((double)var6);
      Vector3f var17 = new Vector3f(var4.side).mul(var15).add(new Vector3f(var4.up).mul(var16)).normalize();
      Vector3f var18 = new Vector3f(var17).mul(var5).add(var3.x, var3.y, var3.z);
      Matrix4f var19 = var1.pose();
      Matrix3f var20 = var1.normal();
      Vector3f var21 = var19.transformPosition(var18);
      Vector3f var22 = var20.transform(var17).normalize();
      var2.addVertex(var21.x, var21.y, var21.z)
         .setColor(var11, var12, var13, var14)
         .setUv(var7 * 2.0F, var8)
         .setOverlay(var10)
         .setLight(var9)
         .setNormal(var22.x, var22.y, var22.z);
   }

   private float method_31_897f(float var1) {
      float var2 = 1.0F - var1 * var1;
      return 0.018F + 0.092F * var2;
   }

   private void Ч(Pose var1, VertexConsumer var2, float[][] var3, float var4, float var5, int var6, int var7, float var8, float var9, float var10, float var11) {
      KaguneWingModel.WingPoint[] var12 = new KaguneWingModel.WingPoint[var3.length + 1];
      var12[0] = new KaguneWingModel.WingPoint(0.0F, 0.215F, -0.025F);

      for (int var13 = 0; var13 < var3.length; var13++) {
         float var14 = ((float)var13 + 1.0F) / (float)var3.length;
         float var15 = (float)Math.sin((double)(var4 * 2.0F + var5 + (float)var13 * 0.38F)) * var14;
         var12[var13 + 1] = new KaguneWingModel.WingPoint(var3[var13][0], var3[var13][1] + var15 * 0.018F, var3[var13][2] + var15 * 0.035F);
      }

      for (int var25 = 0; var25 < var12.length - 1; var25++) {
         KaguneWingModel.WingPoint var26 = var12[var25];
         KaguneWingModel.WingPoint var27 = var12[var25 + 1];
         KaguneWingModel.WingSection var16 = this.Ч(var12, var25);
         KaguneWingModel.WingSection var17 = this.Ч(var12, var25 + 1);
         float var18 = (float)var25 / (float)(var12.length - 1);
         float var19 = ((float)var25 + 1.0F) / (float)(var12.length - 1);
         float var20 = this.method_31_897f(var18);
         float var21 = this.method_31_897f(var19);

         for (int var22 = 0; var22 < 18; var22++) {
            float var23 = (float)var22 * 0.34906587F;
            float var24 = (float)(var22 + 1) * 0.34906587F;
            this.Ч(var1, var2, var26, var16, var20, var23, var18, (float)var22 / 18.0F, var6, var7, var8, var9, var10, var11);
            this.Ч(var1, var2, var26, var16, var20, var24, var18, ((float)var22 + 1.0F) / 18.0F, var6, var7, var8, var9, var10, var11);
            this.Ч(var1, var2, var27, var17, var21, var24, var19, ((float)var22 + 1.0F) / 18.0F, var6, var7, var8, var9, var10, var11);
            this.Ч(var1, var2, var27, var17, var21, var23, var19, (float)var22 / 18.0F, var6, var7, var8, var9, var10, var11);
         }
      }
   }

   @Override
   public void render(
      WingAnimator animator, float delta, PoseStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha
   ) {
      float var11 = (float)System.nanoTime() / 1.0E9F;
      this.Ч(matrices.last(), vertices, 必, var11, 0.0F, light, overlay, red, green, blue, alpha);
      this.Ч(matrices.last(), vertices, П, var11, 1.6F, light, overlay, red, green, blue, alpha);
      this.Ч(matrices.last(), vertices, ф, var11, 3.2F, light, overlay, red, green, blue, alpha);
      this.Ч(matrices.last(), vertices, л, var11, 4.8F, light, overlay, red, green, blue, alpha);
   }

   private KaguneWingModel.WingSection Ч(KaguneWingModel.WingPoint[] var1, int var2) {
      KaguneWingModel.WingPoint var3 = var1[Math.max(0, var2 - 1)];
      KaguneWingModel.WingPoint var4 = var1[Math.min(var1.length - 1, var2 + 1)];
      Vector3f var5 = new Vector3f(var4.x - var3.x, var4.y - var3.y, var4.z - var3.z).normalize();
      Vector3f var6 = Math.abs(var5.y) > 0.92F ? new Vector3f(1.0F, 0.0F, 0.0F) : new Vector3f(0.0F, 1.0F, 0.0F);
      Vector3f var7 = new Vector3f(var5).cross(var6).normalize();
      Vector3f var8 = new Vector3f(var7).cross(var5).normalize();
      return new KaguneWingModel.WingSection(var7, var8);
   }

   private static record WingPoint(float x, float y, float z) {
   }

   private static record WingSection(Vector3f side, Vector3f up) {
   }
}
