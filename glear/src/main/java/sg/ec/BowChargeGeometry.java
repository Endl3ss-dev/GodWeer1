package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class BowChargeGeometry {
   private static final double НХЩ = -1.0;
   private static final double НХа = 0.5;
   private static final double НХс = 0.5;
   private static final double НХх = 0.5;
   private static final double НХ必 = 0.48;
   private static final double НХП = 0.025;
   private static final double НХф = 3.0;
   private static final double НХл = -0.18;
   private static final double НХД = 0.62;
   private static final float НХШ = 5.0F;
   private static final float НХР = 0.4F;
   private static final float НХз = 0.6F;
   private static final double НХр = 0.013;
   private static final double НХГ = 0.009;
   private static final double НХт = -0.08;
   private static final double НХА = 20.0;
   private static final double НХг = 0.38;
   private static final double НХЖ = Math.PI;
   private static final double НХЭ = 0.5;
   private static final double НХЙ = 1.6;
   private static final float НХФ = 0.5F;
   private static final float НХЮ = 0.1F;
   private static final double НХъ = Math.PI;
   private static final double НХЛ = 2.0;
   private static final double НХO = 0.4;
   private static final double НХТ = 20.0;
   private static final double НХЧ = Math.PI;
   private static final double НХв = 5.0;
   private static final float НХж = 3.0F;
   private static final double НХщ = 0.24;
   private static final double НХ7 = 0.035;
   private static final double НХl = 0.5;
   private static final double НХо = 0.5;
   private static final double НХЪ = 0.8;
   private static final double НХй = 0.17;
   private static final double НХЯ = Math.PI;
   private static final double НХЦ = 2.0;
   private static final double НХ4 = 0.3;
   private static final double НХя = 0.65;
   private static final float НХ5 = 0.35F;
   private static final double НХэ = 0.8;
   private static final double НХ2 = 0.65;
   private static final float НХ6 = 0.7F;
   private static final float НХ8 = 0.65F;
   private static final double НХю = 0.035;
   private static final double НХм = 0.025;
   private static final double НХь = 0.999;
   private static final double НХи = 0.006;
   private static final float НХе = 7.0F;
   private static final float НХМ = 0.1F;
   private static final double НХч = 1.8;
   private static final double НХп = 2.2;
   private static final double НХЫ = 0.3;
   private static final double НХ诶 = 0.07;
   private static final double НХБ = Math.PI;
   private static final double НХ西 = 0.5;
   private static final double НХК = 0.35;
   private static final double НХ弟 = 0.55;
   private static final double НХО = 0.018;
   private static final double НХВ = Math.PI;
   private static final double НХЬ = 4.0;
   private static final double НХУ = 0.55;
   private static final double НХб = 0.6;
   private static final double НХС = 0.25;
   private static final double НХд = 0.6;
   private static final double НХИ = 0.6;
   private static final double НХ9 = 0.012;
   private static final float НХк = 0.55F;
   private static final double НХ3 = Math.PI;
   private static final double НХ衣 = 2.0;
   private static final double НХХ = 40.0;
   private static final float НХ1 = 0.55F;

   private static Vec3 Ъ(Matrix4fc var0, Vec3 var1) {
      Vector3f var2 = var0.transformPosition((float)var1.x, (float)var1.y, (float)var1.z, new Vector3f());
      return new Vec3((double)var2.x, (double)var2.y, (double)var2.z);
   }

   private static void Ъ(BowChargeGeometry.BowFrame var0, Vec3 var1, double var2, double var4, float var6, BowChargeGeometry.SegmentSink var7) {
      Vec3 var8 = var1.add(var0.up.scale(var2 * var0.halfHeight));

      for (int var9 = 1; var9 <= 40; var9++) {
         double var10 = (double)var9 * Math.PI * 2.0 / 40.0;
         Vec3 var12 = var1.add(var0.up.scale(Math.cos(var10) * var2 * var0.halfHeight)).add(var0.side.scale(Math.sin(var10) * var2 * var0.halfHeight));
         var7.method_5f(var8, var12, var4, var6, 0.55F);
         var8 = var12;
      }
   }

   private static Vec3 е(Matrix4fc var0, Vec3 var1) {
      Vector3f var2 = var0.transformDirection((float)var1.x, (float)var1.y, (float)var1.z, new Vector3f());
      return new Vec3((double)var2.x, (double)var2.y, (double)var2.z);
   }

   public static void Ъ(BowChargeGeometry.BowFrame var0, float var1, float var2, int var3, BowChargeGeometry.SegmentSink var4) {
      if (!(var1 <= 0.0F)) {
         Vec3 var5 = var0.point(0.0, -0.18 - 0.62 * (double)var1, 0.0);
         float var6 = Math.min(1.0F, var1 * 5.0F) * (0.4F + 0.6F * var1);
         double var7 = var0.halfHeight * (0.013 + 0.009 * (double)var1);

         for (int var12 : new int[]{-1, 1}) {
            Vec3 var13 = var0.point((double)var12, -0.08, 0.0);
            Vec3 var14 = var13;

            for (int var15 = 1; var15 <= 20; var15++) {
               double var16 = (double)var15 / 20.0;
               Vec3 var18 = var0.point((double)var12 * (1.0 - var16), 0.38 * Math.sin(var16 * Math.PI * 0.5), 0.0);
               var4.method_5f(var14, var18, var7 * 1.6, var6 * 0.5F, 0.1F);
               var14 = var18;
            }

            for (int var32 = 0; var32 < var3; var32++) {
               double var33 = (double)var32 * Math.PI * 2.0 / (double)var3 + (double)var12 * 0.4;
               var14 = var13;

               for (int var34 = 1; var34 <= 20; var34++) {
                  double var19 = (double)var34 / 20.0;
                  double var21 = Math.sin(var19 * Math.PI);
                  double var23 = var33 + var19 * 5.0 - (double)(var2 * (2.0F + var1 * 3.0F));
                  double var25 = (0.24 * (double)(1.0F - var1) + 0.035) * var21;
                  Vec3 var27 = var13.lerp(var5, var19)
                     .add(var0.side.scale(Math.sin(var23) * var25 * var0.halfHeight))
                     .add(var0.forward.scale(Math.cos(var23) * var25 * var0.halfHeight));
                  double var28 = 0.5 + 0.5 * Math.cos((var19 - (double)var2 * 0.8 + (double)var32 * 0.17) * Math.PI * 2.0);
                  var4.method_5f(var14, var27, var7, var6 * (float)(0.3 + 0.65 * var28), var1 * 0.35F);
                  var14 = var27;
               }
            }
         }

         var4.method_5f(var5, var0.point(0.0, 0.8, 0.0), var7 * 0.65, var6 * 0.7F, 0.65F);
         double var30 = 0.035 + 0.025 * (double)var1 + ((double)var1 >= 0.999 ? 0.006 * Math.sin((double)(var2 * 7.0F)) : 0.0);
         Ъ(var0, var5, var30, var7, var6, var4);
      }
   }

   public static BowChargeGeometry.BowFrame Ъ(Matrix4fc var0) {
      Vec3 var1 = е(var0, new Vec3(1.0, 1.0, 0.0).normalize());
      Vec3 var2 = е(var0, new Vec3(-1.0, 1.0, 0.0).normalize());
      Vec3 var3 = var1.cross(var2).normalize();
      return new BowChargeGeometry.BowFrame(
         Ъ(var0, new Vec3(0.5, 0.5, 0.5)), var1.normalize(), var2.normalize(), var3, Math.clamp(var1.length() * 0.48, 0.025, 3.0)
      );
   }

   public static void Ъ(BowChargeGeometry.BowFrame var0, float var1, float var2, BowChargeGeometry.SegmentSink var3) {
      if (!(var1 < 0.0F) && !(var1 >= 1.0F) && !(var2 < 0.1F)) {
         float var4 = (1.0F - var1) * (1.0F - var1);
         double var5 = (double)var1 * (1.8 + 2.2 * (double)var2);
         Vec3 var7 = var0.point(0.0, var5 - 0.3, 0.0);
         double var8 = 0.07 + Math.sin((double)var1 * Math.PI * 0.5) * (0.35 + 0.55 * (double)var2);
         Ъ(var0, var7, var8, var0.halfHeight * 0.018, var4 * var2, var3);

         for (int var10 = 0; var10 < 8; var10++) {
            double var11 = (double)var10 * Math.PI / 4.0;
            double var13 = Math.cos(var11);
            double var15 = Math.sin(var11);
            Vec3 var17 = var0.point(var13 * var8, var5 - 0.55, var15 * var8);
            Vec3 var18 = var0.point(var13 * var8 * 0.6, var5 + 0.25 + (double)var2 * 0.6, var15 * var8 * 0.6);
            var3.method_5f(var17, var18, var0.halfHeight * 0.012, var4 * var2, 0.55F);
         }
      }
   }

   private BowChargeGeometry() {
   }

   public static record BowFrame(Vec3 center, Vec3 up, Vec3 forward, Vec3 side, double halfHeight) {
      public BowChargeGeometry.BowFrame scaled(float var1) {
         return new BowChargeGeometry.BowFrame(this.center, this.up, this.forward, this.side, this.halfHeight * (double)var1);
      }

      public Vec3 point(double var1, double var3, double var5) {
         return this.center
            .add(this.up.scale(var1 * this.halfHeight))
            .add(this.forward.scale(var3 * this.halfHeight))
            .add(this.side.scale(var5 * this.halfHeight));
      }

      public BowChargeGeometry.BowFrame transform(Matrix4fc var1) {
         return new BowChargeGeometry.BowFrame(
            BowChargeGeometry.Ъ(var1, this.center),
            BowChargeGeometry.е(var1, this.up).normalize(),
            BowChargeGeometry.е(var1, this.forward).normalize(),
            BowChargeGeometry.е(var1, this.side).normalize(),
            this.halfHeight
         );
      }
   }

   @FunctionalInterface
   public interface SegmentSink {
      void method_5f(Vec3 var1, Vec3 var2, double var3, float var5, float var6);
   }
}
