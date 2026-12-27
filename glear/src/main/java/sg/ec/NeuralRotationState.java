package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.ThreadLocalRandom;
import java.util.random.RandomGenerator;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;

public final class NeuralRotationState {
   private float[] l;
   private float аЭ;
   private float аЙ;
   private float аФ;
   private float аЮ;
   private float аъ;
   private float аЛ;
   private float аO;
   private float аТ;
   private float аЧ;
   private float ав;
   private float аж;
   private float ащ;
   private float а7;
   private boolean НЛ;
   private float аl;
   private float ао;
   private float аЪ;
   private float ай;
   private boolean НO;
   private float аЯ = 5.0F;
   private float аЦ = 15.0F;
   private double Зl = 3.0;
   private static final float Етщ = 5.0F;
   private static final float Ет7 = 15.0F;
   private static final double Етl = 3.0;
   private static final float Ето = 20.0F;
   private static final float ЕтЪ = 20.0F;
   private static final float Етй = Float.MAX_VALUE;
   private static final float ЕтЯ = -90.0F;
   private static final float ЕтЦ = 90.0F;
   private static final float Ет4 = 1.0E-4F;
   private static final float Етя = 1.0E-4F;
   private static final double Ет5 = 0.05;
   private static final double Етэ = 0.5;
   private static final float Ет2 = 3.0F;
   private static final float Ет6 = 20.0F;
   private static final double Ет8 = 3.0;
   private static final double Етю = 0.6;
   private static final double Етм = 0.2;
   private static final double Еть = 1.2;

   public void бЧ() {
      this.аЭ = 0.0F;
   }

   boolean э(
      BundledGruModel var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      double var8,
      float var10,
      int var11,
      float var12,
      int var13,
      float var14,
      float[] var15,
      float var16,
      RandomGenerator var17
   ) {
      if (var1 == null) {
         return false;
      } else {
         if (this.l == null) {
            this.э(var1, var2, var3, var4, var5);
         }

         this.щ(var2, var3);
         this.аl = var2;
         this.ао = var3;
         this.ащ = this.а7;
         this.аЯ = var6;
         this.аЦ = var7;
         this.Зl = var8;
         float var18 = Mth.wrapDegrees(var4 - this.аЙ);
         float var19 = var5 - this.аФ;
         this.аЙ = var4;
         this.аФ = var5;
         float var20 = Mth.wrapDegrees(var4 - var2);
         float var21 = var5 - var3;
         float[] var22 = var1.и(this.э(var1, var18, var19), this.l);
         float var23 = BundledGruModel.Ю(var22[0]);
         float var24 = 0.0F;
         float var25 = 0.0F;
         boolean var26 = this.а7 >= (float)Math.min(var11, var1.method_42f__int());
         if (var26 || var17.nextFloat() >= var23) {
            float var27 = Float.MAX_VALUE;

            for (int var28 = var13; var28 > 0; var28--) {
               int var29 = 1 + 6 * var1.и(var22, var17.nextFloat());
               float var30 = BundledGruModel.method_32(var22[var29 + 5]);
               float var31 = (float)Math.sqrt((double)Math.max(0.0F, 1.0F - var30 * var30));
               float var32 = (float)var17.nextGaussian();
               float var33 = var30 * var32 + var31 * (float)var17.nextGaussian();
               float var34 = А(var14 * var1.и(var22[var29 + 1], var22[var29 + 3], true, var32, var12), var16);
               float var35 = А(var14 * var1.и(var22[var29 + 2], var22[var29 + 4], false, var33, var12), var16);
               float var36 = Math.abs((float)Math.hypot((double)(Mth.wrapDegrees(var20 - var34) / this.аЯ), (double)((var21 - var35) / this.аЦ)) - var10);
               if (var36 < var27) {
                  var27 = var36;
                  var24 = var34;
                  var25 = var35;
               }
            }
         }

         if (var26 && var24 == 0.0F && var25 == 0.0F) {
            if (Math.abs(var20) >= Math.abs(var21)) {
               var24 = Math.copySign(var16, var20);
            } else {
               var25 = Math.copySign(var16, var21);
            }
         }

         this.а7 = var24 == 0.0F && var25 == 0.0F ? this.а7 + 1.0F : 0.0F;
         float var38 = Mth.clamp(var3 + var25, -90.0F, 90.0F);
         var25 = var38 - var3;
         this.ав = this.аТ;
         this.аж = this.аЧ;
         this.аТ = var24;
         this.аЧ = var25;
         this.аЛ = this.аЮ;
         this.аO = this.аъ;
         this.аЮ = Mth.wrapDegrees(var4 - (var2 + var24));
         this.аъ = var5 - var38;
         this.НЛ = Math.abs(this.аЮ) <= this.аЯ && Math.abs(this.аъ) <= this.аЦ;
         this.аЪ = var2 + var24;
         this.ай = var38;
         this.НO = true;
         var15[0] = var24;
         var15[1] = var25;
         return true;
      }
   }

   private float[] э(BundledGruModel var1, float var2, float var3) {
      return new float[]{
         ж(this.аЮ),
         ж(this.аъ),
         ж(Mth.wrapDegrees(this.аЮ - this.аЛ)),
         ж(this.аъ - this.аO),
         ж(var2),
         ж(var3),
         ж(this.аТ),
         ж(this.аЧ),
         ж(this.ав),
         ж(this.аж),
         ж(this.аЮ / this.аЯ),
         ж(this.аъ / this.аЦ),
         (float)Math.log(Math.max(this.Зl, 0.05) + 0.5) / 2.0F,
         (float)Math.log((double)this.аЯ) / 3.0F,
         this.НЛ ? 1.0F : 0.0F,
         this.аЭ / 20.0F,
         this.а7 / (float)var1.method_42f__int()
      };
   }

   public boolean э(
      BundledGruModel var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      double var8,
      float var10,
      int var11,
      float var12,
      int var13,
      float var14,
      float[] var15
   ) {
      return this.э(var1, var2, var3, var4, var5, var6, var7, var8, var10, var11, var12, var13, var14, var15, method_35_37(), ThreadLocalRandom.current());
   }

   private static float А(float var0, float var1) {
      return var1 > 0.0F ? (float)Math.round(var0 / var1) * var1 : var0;
   }

   public void э(BundledGruModel var1, float var2, float var3, float var4, float var5) {
      this.l = var1.method_438__floatArray1();
      this.аЭ = 20.0F;
      this.аЙ = var4;
      this.аФ = var5;
      this.а7 = 0.0F;
      this.ав = this.аж = 0.0F;
      this.аТ = this.аЧ = 0.0F;
      this.аЮ = this.аЛ = Mth.wrapDegrees(var4 - var2);
      this.аъ = this.аO = var5 - var3;
      this.НЛ = false;
      this.НO = false;
   }

   public void бе() {
      this.аЭ = Math.min(this.аЭ + 1.0F, 20.0F);
   }

   public boolean ъС() {
      return this.НЛ;
   }

   static float method_35_37() {
      double var0 = (Double)Minecraft.getInstance().options.sensitivity().get();
      double var2 = var0 * 0.6 + 0.2;
      return (float)(var2 * var2 * var2 * 1.2);
   }

   void ъ(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.аl = var1;
      this.ао = var2;
      this.аЪ = var1 + var5;
      this.ай = var2 + var6;
      this.НO = true;
      this.аТ = var5;
      this.аЧ = var6;
      this.а7 = var5 == 0.0F && var6 == 0.0F ? this.ащ + 1.0F : 0.0F;
      this.аЮ = Mth.wrapDegrees(var3 - (var1 + var5));
      this.аъ = var4 - (var2 + var6);
      this.НЛ = Math.abs(this.аЮ) <= this.аЯ && Math.abs(this.аъ) <= this.аЦ;
   }

   public boolean ъ9() {
      return this.l != null;
   }

   private void щ(float var1, float var2) {
      if (this.НO && (!(Math.abs(Mth.wrapDegrees(var1 - this.аЪ)) <= 1.0E-4F) || !(Math.abs(var2 - this.ай) <= 1.0E-4F))) {
         this.аТ = Mth.wrapDegrees(var1 - this.аl);
         this.аЧ = var2 - this.ао;
         this.а7 = this.аТ == 0.0F && this.аЧ == 0.0F ? this.ащ + 1.0F : 0.0F;
         this.аЮ = Mth.wrapDegrees(this.аЙ - var1);
         this.аъ = this.аФ - var2;
         this.НЛ = Math.abs(this.аЮ) <= this.аЯ && Math.abs(this.аъ) <= this.аЦ;
      }
   }

   private static float ж(float var0) {
      return (float)(Math.log((double)var0 + Math.sqrt((double)(var0 * var0) + 1.0)) / 3.0);
   }

   public void бя() {
      this.l = null;
      this.а7 = 0.0F;
      this.НO = false;
   }
}
