package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.BufferBuilder;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector4f;
public final class JumpLogoRenderer {
   private final List<JumpLogoRenderer.JumpEffect> Ф = new ArrayList<>();
   private Object ф;
   private boolean ЕР;
   private static final double ЦЛ = 0.025;
   private static final float ЦO = 4.0F;
   private static final float ЦТ = 4.0F;
   private static final double ЦЧ = 0.65;
   private static final double Цв = -1.25;
   private static final double Цж = 0.025;
   private static final float Цщ = 180.0F;
   private static final double Ц7 = 2304.0;
   private static final double Цl = 1.0E9;
   private static final float Цо = 0.055F;
   private static final float ЦЪ = 0.89F;
   private static final float Цй = 0.11F;
   private static final float ЦЯ = 0.88F;
   private static final float ЦЦ = 0.025F;
   private static final float Ц4 = 0.22F;
   private static final float Ця = 0.7F;
   private static final float Ц5 = 0.19F;
   private static final double Цэ = 2.3999632297;
   private static final double Ц2 = 0.25;
   private static final double Ц6 = 0.65;
   private static final double Ц8 = 0.25;
   private static final double Цю = 0.65;
   private static final double Цм = 0.045;
   private static final float Ць = 0.04F;
   private static final float Ци = 0.28F;
   private static final float Це = 0.56F;
   private static final float ЦМ = 0.28F;
   private static final float Цч = 0.67F;
   private static final double Цп = 0.025;
   private static final float ЦЫ = 55.0F;
   private static final float Ц诶 = 18.0F;
   private static final float ЦБ = 0.025F;
   private static final double Ц西 = 0.25;
   private static final double ЦК = 0.15;
   private static final double Ц弟 = 0.02;
   private static final double ЦО = 0.006;
   private static final double ЦВ = 2.1;
   private static final double ЦЬ = 0.021;
   private static final double ЦУ = 0.012;
   private static final double Цб = 0.78;
   private static final double ЦС = 0.22;
   private static final double Цд = 2304.0;
   private static final double ЦИ = 1.0E9;
   private static final float Ц9 = 0.001F;
   private static final double Цк = 0.8307692307692308;
   private static final float Ц3 = 8.0F;
   private static final float Ц衣 = 8.0F;
   private static final float ЦХ = 8.0F;
   private static final float Ц1 = 8.0F;
   private static final float Цн = 8.0F;
   private static final float Ц_ = 8.0F;
   private static final float Ц0 = 8.0F;
   private static final float Цу = 8.0F;
   private static final double ЦI = 0.9;
   private static final double Цы = 0.018;
   private static final float Цш = 0.14F;
   private static final float Цц = 0.16F;
   private static final float field_34_415 = 0.66F;
   private static final float field_34_417 = 0.2F;
   private static final double field_34_41d = 4.0;
   private static final double field_34_429 = 4.0;
   private static final double field_34_430 = 8.0;
   private static final double field_34_441 = 4.0;
   private static final double field_34_445 = 4.0;
   private static final double field_34_5fc5 = 8.0;
   private static final float field_34_41f = 3.0F;
   private static final double field_34_444 = 127.1;
   private static final double field_34_43b = 19.7;
   private static final double field_34_414 = 43758.5453;
   private static final double field_34_428 = 1.0E9;

   private static float method_33(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static float Ф(float var0) {
      return method_33((var0 - 0.14F) / 0.16F) * (1.0F - method_33((var0 - 0.66F) / 0.2F));
   }

   public int emitParticles(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vector4f var4) {
      int vertexCount = 0;
      long var6 = System.nanoTime();

      for (JumpLogoRenderer.JumpEffect var9 : this.Ф) {
         if (!(var9.origin.distanceToSqr(var3) > 2304.0)) {
            float var10 = (float)((double)(var6 - var9.born) / 1.0E9 / (double)var9.duration);
            if (!(var10 < 0.0F) && !(var10 >= 1.0F)) {
               float var11 = method_33(var10 / 0.055F) * (1.0F - method_33((var10 - 0.89F) / 0.11F)) * (1.0F - 0.88F * Ф(var10));
               float var12 = method_33((var10 - 0.025F) / 0.22F) * (1.0F - method_33((var10 - 0.7F) / 0.19F));
               double var13 = Math.cos(var9.heading);
               double var15 = Math.sin(var9.heading);
               float[][] var17 = LogoParticleLayout.PARTICLES;

               for (int var18 = 0; var18 < var17.length; var18++) {
                  float[] var19 = var17[var18];
                  double var20 = (double)var18 * 2.3999632297;
                  double var22 = Math.cos(var20) * (0.25 + 0.65 * Б(var18));
                  double var24 = Math.sin(var20) * (0.25 + 0.65 * Б(var18 + 17));
                  double var26 = Mth.lerp((double)var12, var22, (double)var19[0]);
                  double var28 = Mth.lerp((double)var12, var24, (double)var19[1]);
                  double var30 = var26 * var13 - var28 * var15;
                  double var32 = var26 * var15 + var28 * var13;
                  float var34 = var10 - (float)(0.045 * (1.0 + var32));
                  float var35 = method_33((var34 - 0.04F) / 0.28F) * (1.0F - method_33((var34 - 0.56F) / 0.28F));
                  float var36 = Math.max(0.0F, var34 - 0.67F);
                  double var37 = 0.025 * Math.abs(Math.sin((double)(var36 * 55.0F))) * Math.exp((double)(-var36 * 18.0F)) * (double)method_33(var36 / 0.025F);
                  double var39 = (double)var19[2] + var9.heading;
                  double var41 = (double)var35 * (0.25 + 0.15 * Б(var18 + 9));
                  double var43 = (0.02 + 0.006 * Б(var18 + 3)) * (double)var9.radius;
                  Vec3 var45 = new Vec3(Math.cos(var39) * Math.cos(var41), Math.sin(var41), Math.sin(var39) * Math.cos(var41)).scale(var43 * 2.1);
                  Vec3 var46 = new Vec3(-Math.sin(var39), 0.0, Math.cos(var39)).scale(0.021 * (double)var9.radius);
                  Vec3 var47 = var9.origin
                     .add(
                        var30 * (double)var9.radius,
                        O(var9.ground, var30, var32) + var37 + Math.abs(var45.y) + 0.012 * (double)var35,
                        var32 * (double)var9.radius
                     )
                     .subtract(var3);
                  float var48 = (float)(0.78 + 0.22 * Б(var18 + 31));
                  O(var1, var2, var47.subtract(var45).subtract(var46), 0.0F, 0.0F, var4, var11 * var48);
                  O(var1, var2, var47.add(var45).subtract(var46), 1.0F, 0.0F, var4, var11 * var48);
                  O(var1, var2, var47.add(var45).add(var46), 1.0F, 1.0F, var4, var11 * var48);
                  O(var1, var2, var47.subtract(var45).add(var46), 0.0F, 1.0F, var4, var11 * var48);
                  vertexCount += 4;
               }
            }
         }
      }

      return vertexCount;
   }

   public int emitLogo(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vector4f var4, Vector4f var5) {
      int vertexCount = 0;
      long var7 = System.nanoTime();

      for (JumpLogoRenderer.JumpEffect var10 : this.Ф) {
         if (!(var10.origin.distanceToSqr(var3) > 2304.0)) {
            float var11 = (float)((double)(var7 - var10.born) / 1.0E9 / (double)var10.duration);
            float var12 = Ф(var11);
            if (!(var12 <= 0.001F)) {
               double var13 = 0.8307692307692308;
               double var15 = Math.cos(var10.heading);
               double var17 = Math.sin(var10.heading);

               for (int var19 = 0; var19 < 8; var19++) {
                  for (int var20 = 0; var20 < 8; var20++) {
                     O(var1, var2, var3, var10, var4, var5, (float)var20 / 8.0F, (float)var19 / 8.0F, var13, var15, var17, var12);
                     O(var1, var2, var3, var10, var4, var5, (float)(var20 + 1) / 8.0F, (float)var19 / 8.0F, var13, var15, var17, var12);
                     O(var1, var2, var3, var10, var4, var5, (float)(var20 + 1) / 8.0F, (float)(var19 + 1) / 8.0F, var13, var15, var17, var12);
                     O(var1, var2, var3, var10, var4, var5, (float)var20 / 8.0F, (float)(var19 + 1) / 8.0F, var13, var15, var17, var12);
                     vertexCount += 4;
                  }
               }
            }
         }
      }

      return vertexCount;
   }

   public void updateContext(Object var1, boolean var2) {
      if (this.ф != var1 || this.ЕР != var2) {
         this.clear();
      }

      this.ф = var1;
      this.ЕР = var2;
      long var3 = System.nanoTime();
      this.Ф.removeIf(var2x -> (double)(var3 - var2x.born) / 1.0E9 >= (double)var2x.duration);
   }

   private static double Б(int var0) {
      double var1 = Math.sin((double)var0 * 127.1 + 19.7) * 43758.5453;
      return var1 - Math.floor(var1);
   }

   public void clear() {
      this.Ф.clear();
      this.ф = null;
   }

   private static void O(
      BufferBuilder var0,
      Matrix4f var1,
      Vec3 var2,
      JumpLogoRenderer.JumpEffect var3,
      Vector4f var4,
      Vector4f var5,
      float var6,
      float var7,
      double var8,
      double var10,
      double var12,
      float var14
   ) {
      double var15 = (double)(var6 * 2.0F - 1.0F) * var8;
      double var17 = (double)(var7 * 2.0F - 1.0F) * 0.9;
      double var19 = var15 * var10 - var17 * var12;
      double var21 = var15 * var12 + var17 * var10;
      Vec3 var23 = var3.origin.add(var19 * (double)var3.radius, O(var3.ground, var19, var21) + 0.018, var21 * (double)var3.radius).subtract(var2);
      O(var0, var1, var23, Mth.lerp(var6, var5.x, var5.z), Mth.lerp(var7, var5.y, var5.w), var4, var14);
   }

   private static double O(double[] var0, double var1, double var3) {
      double var5 = Mth.clamp(var1 * 4.0 + 4.0, 0.0, 8.0);
      double var7 = Mth.clamp(var3 * 4.0 + 4.0, 0.0, 8.0);
      int var9 = Math.min(7, (int)var5);
      int var10 = Math.min(7, (int)var7);
      return Mth.lerp(
         var7 - (double)var10,
         Mth.lerp(var5 - (double)var9, var0[var10 * 9 + var9], var0[var10 * 9 + var9 + 1]),
         Mth.lerp(var5 - (double)var9, var0[(var10 + 1) * 9 + var9], var0[(var10 + 1) * 9 + var9 + 1])
      );
   }

   public void spawnJumpEffect(Minecraft var1, float var2, float var3) {
      if (var1.player != null && var1.level != null && !var1.player.isInWater() && !var1.player.isInLava() && !var1.player.getAbilities().flying) {
         Vec3 var4 = new Vec3(var1.player.getX(), var1.player.getY() + 0.025, var1.player.getZ());
         double[] var5 = new double[81];

         for (int var6 = 0; var6 < 9; var6++) {
            for (int var7 = 0; var7 < 9; var7++) {
               Vec3 var8 = var4.add((double)((float)(var7 - 4) * var2 / 4.0F), 0.0, (double)((float)(var6 - 4) * var2 / 4.0F));
               BlockHitResult var9 = var1.level
                  .clip(new ClipContext(var8.add(0.0, 0.65, 0.0), var8.add(0.0, -1.25, 0.0), Block.COLLIDER, Fluid.NONE, var1.player));
               var5[var6 * 9 + var7] = var9.getType() == Type.BLOCK && var9.getDirection() == Direction.UP ? var9.getLocation().y + 0.025 - var4.y : 0.0;
            }
         }

         if (this.Ф.size() >= 6) {
            this.Ф.removeFirst();
         }

         this.Ф.add(new JumpLogoRenderer.JumpEffect(var4, var2, var3, System.nanoTime(), Math.toRadians((double)(var1.player.getYRot() + 180.0F)), var5));
      }
   }

   private static void O(BufferBuilder var0, Matrix4f var1, Vec3 var2, float var3, float var4, Vector4f var5, float var6) {
      var0.addVertex(var1, (float)var2.x, (float)var2.y, (float)var2.z).setUv(var3, var4).setColor(var5.x, var5.y, var5.z, var5.w * var6);
   }

   private static record JumpEffect(Vec3 origin, float radius, float duration, long born, double heading, double[] ground) {
   }
}
