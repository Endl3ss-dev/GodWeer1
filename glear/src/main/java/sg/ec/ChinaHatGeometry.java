package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.BufferBuilder;
import net.minecraft.util.Mth;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
public final class ChinaHatGeometry {
   private static final int Шш = 256;
   private static final int Шц = 0;
   private static final float Шю = 0.0F;
   private static final float Шм = (float)Math.sqrt(0.17626953F) + 0.14F;
   private static final float Шь = 0.0F;
   private static final float[] 衣 = new float[257];
   private static final float[] Х = new float[257];
   private static final float[] field_31 = new float[19];
   private static final float[] н = new float[19];
   private static final float ЕТl = 0.286F;
   private static final int ЕТо = 16777215;
   private static final int ЕТЪ = 16777215;
   private static final float ЕТй = 0.07F;
   private static final float ЕТЯ = 256.0F;
   private static final float ЕТЦ = 256.0F;
   private static final float ЕТ4 = -0.769105F;
   private static final float ЕТя = 0.286F;
   private static final float ЕТ5 = 0.286F;
   private static final float ЕТэ = 0.035F;
   private static final float ЕТ2 = 0.58F;
   private static final float ЕТ6 = -0.769105F;
   private static final float ЕТ8 = 0.286F;
   private static final float ЕТю = 0.286F;
   private static final float ЕТм = 0.035F;
   private static final float ЕТь = 0.58F;
   private static final float ЕТи = -0.503125F;
   private static final float ЕТе = 0.286F;
   private static final float ЕТМ = 0.286F;
   private static final float ЕТч = 0.985F;
   private static final float ЕТп = -0.503125F;
   private static final float ЕТЫ = 0.286F;
   private static final float ЕТ诶 = 0.286F;
   private static final float ЕТБ = 0.985F;
   private static final float ЕТ西 = 0.055F;
   private static final float ЕТК = 0.085F;
   private static final float ЕТ弟 = 0.235F;
   private static final float ЕТО = 0.155F;
   private static final float ЕТВ = -0.789125F;
   private static final float ЕТЬ = 0.286F;
   private static final float ЕТУ = -0.789125F;
   private static final float ЕТб = 0.286F;
   private static final float ЕТС = 0.42F;
   private static final float ЕТд = 0.68F;
   private static final float ЕТИ = 256.0F;
   private static final float ЕТ9 = 256.0F;
   private static final float ЕТк = 0.286F;
   private static final float ЕТ3 = 0.286F;
   private static final float ЕТ衣 = 0.055F;
   private static final float ЕТХ = 0.48F;
   private static final float ЕТ1 = 0.286F;
   private static final float ЕТн = 0.286F;
   private static final float ЕТ_ = 0.055F;
   private static final float ЕТ0 = 0.48F;
   private static final float ЕТу = 0.286F;
   private static final float ЕТI = 0.286F;
   private static final float ЕТы = 0.82F;
   private static final float ЕТш = 0.286F;
   private static final float ЕТц = 0.286F;
   private static final float ЕЧЕ = 0.82F;
   private static final float ЕЧЗ = 0.972F;
   private static final float ЕЧН = 1.052F;
   private static final float ЕЧЩ = 256.0F;
   private static final float ЕЧа = 256.0F;
   private static final float ЕЧс = -0.500625F;
   private static final float ЕЧх = -1.0F;
   private static final float ЕЧ必 = 1.1800001F;
   private static final float ЕЧП = 0.2F;
   private static final float ЕЧф = -0.500625F;
   private static final float ЕЧл = -1.0F;
   private static final float ЕЧД = 1.1800001F;
   private static final float ЕЧШ = 0.2F;
   private static final float ЕЧР = -0.500625F;
   private static final float ЕЧз = -0.045F;
   private static final float ЕЧр = 1.9200001F;
   private static final float ЕЧГ = -0.500625F;
   private static final float ЕЧт = -0.045F;
   private static final float ЕЧА = 1.9200001F;
   private static final float ЕЧг = 1.072F;
   private static final float ЕЧЖ = 0.07F;
   private static final float ЕЧЭ = 1.36F;
   private static final float ЕЧЙ = 0.38F;
   private static final float ЕЧФ = 256.0F;
   private static final float ЕЧЮ = 256.0F;
   private static final float ЕЧъ = -0.77210504F;
   private static final float ЕЧЛ = 0.286F;
   private static final float ЕЧO = 0.286F;
   private static final float ЕЧТ = 2.035F;
   private static final float ЕЧЧ = 0.1F;
   private static final float ЕЧв = -0.77210504F;
   private static final float ЕЧж = 0.286F;
   private static final float ЕЧщ = 0.286F;
   private static final float ЕЧ7 = 2.035F;
   private static final float ЕЧl = 0.1F;
   private static final float ЕЧо = -0.504625F;
   private static final float ЕЧЪ = 0.286F;
   private static final float ЕЧй = 0.286F;
   private static final float ЕЧЯ = 2.325F;
   private static final float ЕЧЦ = -0.504625F;
   private static final float ЕЧ4 = 0.286F;
   private static final float ЕЧя = 0.286F;
   private static final float ЕЧ5 = 2.325F;
   private static final float ЕЧэ = 0.97F;
   private static final float ЕЧ2 = 1.075F;
   private static final float ЕЧ6 = 1.02F;
   private static final float ЕЧ8 = 0.44F;
   private static final float ЕЧю = 0.94F;
   private static final float ЕЧм = 0.34F;
   private static final float ЕЧь = 256.0F;
   private static final float ЕЧи = 256.0F;
   private static final float ЕЧе = -0.501625F;
   private static final float ЕЧМ = -1.0F;
   private static final float ЕЧч = 2.02F;
   private static final float ЕЧп = 0.42F;
   private static final float ЕЧЫ = -0.501625F;
   private static final float ЕЧ诶 = -1.0F;
   private static final float ЕЧБ = 2.02F;
   private static final float ЕЧ西 = 0.42F;
   private static final float ЕЧК = -0.501625F;
   private static final float ЕЧ弟 = -0.045F;
   private static final float ЕЧО = 2.72F;
   private static final float ЕЧВ = -0.501625F;
   private static final float ЕЧЬ = -0.045F;
   private static final float ЕЧУ = 2.72F;
   private static final float ЕЧб = -0.500125F;
   private static final float ЕЧС = 0.122F;
   private static final float ЕЧд = -0.500125F;
   private static final float ЕЧИ = 2.035F;
   private static final float ЕЧ9 = -0.500125F;
   private static final float ЕЧк = 2.035F;
   private static final float ЕЧ3 = 2.995F;
   private static final float ЕЧ衣 = 0.18F;
   private static final float ЕЧХ = 2.995F;
   private static final float ЕЧ1 = 0.18F;
   private static final float ЕЧн = 1.0E-6F;
   private static final float ЕЧ_ = 255.0F;
   private static final float ЕЧ0 = 255.0F;
   private static final float ЕЧу = 255.0F;
   private static final double ЕЧI = 0.17626953F;
   private static final float ЕЧы = 0.14F;
   private static final float ЕЧш = (float) (Math.PI * 2);
   private static final float ЕЧц = 256.0F;
   private static final float ЕвЕ = (float) (Math.PI * 2);
   private static final float ЕвЗ = 18.0F;

   public static int Ц(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = 0;
      var8 += у(var0, var1, var2, var3, var4, var5, var6, var7);
      var8 += щ(var0, var1, var2, var3, var4, var5, true, var6, var7);
      return var8 + р(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   static float Ц5() {
      return 0.286F;
   }

   private static int А(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = var3 >> 16 & 0xFF;
      int var9 = var3 >> 8 & 0xFF;
      int var10 = var3 & 0xFF;
      int var11 = var4 >> 16 & 0xFF;
      int var12 = var4 >> 8 & 0xFF;
      int var13 = var4 & 0xFF;
      float var14 = Шм * 0.972F;
      float var15 = Шм * 1.052F;
      int var16 = 0;

      for (int var17 = 0; var17 < 256; var17++) {
         int var18 = var17 + 1;
         float var19 = (float)var17 / 256.0F;
         float var20 = (float)var18 / 256.0F;
         var16 += щ(
            var0,
            var1,
            var2,
            var6,
            var7,
            衣[var17] * var14,
            -0.500625F,
            Х[var17] * var14,
            0.0F,
            -1.0F,
            0.0F,
            var19,
            1.1800001F,
            var8,
            var9,
            var10,
            var5 * 0.2F,
            衣[var18] * var14,
            -0.500625F,
            Х[var18] * var14,
            0.0F,
            -1.0F,
            0.0F,
            var20,
            1.1800001F,
            var8,
            var9,
            var10,
            var5 * 0.2F,
            衣[var18] * var15,
            -0.500625F,
            Х[var18] * var15,
            衣[var18],
            -0.045F,
            Х[var18],
            var20,
            1.9200001F,
            var11,
            var12,
            var13,
            var5,
            衣[var17] * var15,
            -0.500625F,
            Х[var17] * var15,
            衣[var17],
            -0.045F,
            Х[var17],
            var19,
            1.9200001F,
            var11,
            var12,
            var13,
            var5
         );
      }

      return var16;
   }

   public static int щ(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = 0;
      var8 += Я(var0, var1, var2, var3, var4, var5, var6, var7);
      var8 += щ(var0, var1, var2, var3, var4, var5, false, var6, var7);
      return var8 + А(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   static int й(int var0, float var1) {
      float var2 = Mth.clamp(var1, 0.0F, 1.0F);
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      var3 = Math.min(255, Math.round((float)var3 + (float)(255 - var3) * var2));
      var4 = Math.min(255, Math.round((float)var4 + (float)(255 - var4) * var2));
      var5 = Math.min(255, Math.round((float)var5 + (float)(255 - var5) * var2));
      return var3 << 16 | var4 << 8 | var5;
   }

   static int у(int var0, int var1, float var2) {
      var2 = Mth.clamp(var2, 0.0F, 1.0F);
      int var3 = var0 >> 16 & 0xFF;
      int var4 = var0 >> 8 & 0xFF;
      int var5 = var0 & 0xFF;
      int var6 = var1 >> 16 & 0xFF;
      int var7 = var1 >> 8 & 0xFF;
      int var8 = var1 & 0xFF;
      int var9 = Math.round((float)var3 + (float)(var6 - var3) * var2);
      int var10 = Math.round((float)var4 + (float)(var7 - var4) * var2);
      int var11 = Math.round((float)var5 + (float)(var8 - var5) * var2);
      return var9 << 16 | var10 << 8 | var11;
   }

   private static int р(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = var3 >> 16 & 0xFF;
      int var9 = var3 >> 8 & 0xFF;
      int var10 = var3 & 0xFF;
      int var11 = var4 >> 16 & 0xFF;
      int var12 = var4 >> 8 & 0xFF;
      int var13 = var4 & 0xFF;
      float var14 = Шм * 0.97F;
      float var15 = Шм * 1.075F;
      float var16 = Шм * 1.02F;
      float var17 = Шм * 0.44F;
      float var18 = var5 * 0.94F;
      float var19 = var5 * 0.34F;
      int var20 = 0;

      for (int var21 = 0; var21 < 256; var21++) {
         int var22 = var21 + 1;
         float var23 = (float)var21 / 256.0F;
         float var24 = (float)var22 / 256.0F;
         var20 += щ(
            var0,
            var1,
            var2,
            var6,
            var7,
            衣[var21] * var14,
            -0.501625F,
            Х[var21] * var14,
            0.0F,
            -1.0F,
            0.0F,
            var23,
            2.02F,
            var8,
            var9,
            var10,
            var18 * 0.42F,
            衣[var22] * var14,
            -0.501625F,
            Х[var22] * var14,
            0.0F,
            -1.0F,
            0.0F,
            var24,
            2.02F,
            var8,
            var9,
            var10,
            var18 * 0.42F,
            衣[var22] * var15,
            -0.501625F,
            Х[var22] * var15,
            衣[var22],
            -0.045F,
            Х[var22],
            var24,
            2.72F,
            var11,
            var12,
            var13,
            var18,
            衣[var21] * var15,
            -0.501625F,
            Х[var21] * var15,
            衣[var21],
            -0.045F,
            Х[var21],
            var23,
            2.72F,
            var11,
            var12,
            var13,
            var18
         );

         for (int var25 = 0; var25 < 18; var25++) {
            float var26 = н[var25];
            float var27 = field_31[var25];
            float var28 = var16 + var27 * var17;
            float var29 = -0.500125F + var26 * 0.122F;
            var20 += щ(
               var0,
               var1,
               var2,
               var6,
               var7,
               衣[var21] * var16,
               -0.500125F,
               Х[var21] * var16,
               衣[var21],
               0.0F,
               Х[var21],
               var23,
               2.035F,
               var8,
               var9,
               var10,
               var19,
               衣[var22] * var16,
               -0.500125F,
               Х[var22] * var16,
               衣[var22],
               0.0F,
               Х[var22],
               var24,
               2.035F,
               var8,
               var9,
               var10,
               var19,
               衣[var22] * var28,
               var29,
               Х[var22] * var28,
               衣[var22] * var27,
               var26,
               Х[var22] * var27,
               var24,
               2.995F,
               var11,
               var12,
               var13,
               var19 * 0.18F,
               衣[var21] * var28,
               var29,
               Х[var21] * var28,
               衣[var21] * var27,
               var26,
               Х[var21] * var27,
               var23,
               2.995F,
               var11,
               var12,
               var13,
               var19 * 0.18F
            );
         }
      }

      return var20;
   }

   static int щ(int[] var0, float var1) {
      float var2 = var1 - (float)Math.floor((double)var1);
      float var3 = var2 * (float)(var0.length - 1);
      int var4 = Math.min(var0.length - 2, Math.max(0, (int)Math.floor((double)var3)));
      return у(var0[var4] & 16777215, var0[var4 + 1] & 16777215, var3 - (float)var4);
   }

   private ChinaHatGeometry() {
   }

   private static int Я(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = var3 >> 16 & 0xFF;
      int var9 = var3 >> 8 & 0xFF;
      int var10 = var3 & 0xFF;
      int var11 = var4 >> 16 & 0xFF;
      int var12 = var4 >> 8 & 0xFF;
      int var13 = var4 & 0xFF;
      float var14 = Шм * 0.07F;
      int var15 = 0;

      for (int var16 = 0; var16 < 256; var16++) {
         int var17 = var16 + 1;
         float var18 = (float)var16 / 256.0F;
         float var19 = (float)var17 / 256.0F;
         var15 += щ(
            var0,
            var1,
            var2,
            var6,
            var7,
            衣[var16] * var14,
            -0.769105F,
            Х[var16] * var14,
            衣[var16] * 0.286F,
            -Шм,
            Х[var16] * 0.286F,
            var18,
            0.035F,
            var8,
            var9,
            var10,
            var5 * 0.58F,
            衣[var17] * var14,
            -0.769105F,
            Х[var17] * var14,
            衣[var17] * 0.286F,
            -Шм,
            Х[var17] * 0.286F,
            var19,
            0.035F,
            var8,
            var9,
            var10,
            var5 * 0.58F,
            衣[var17] * Шм,
            -0.503125F,
            Х[var17] * Шм,
            衣[var17] * 0.286F,
            -Шм,
            Х[var17] * 0.286F,
            var19,
            0.985F,
            var11,
            var12,
            var13,
            var5,
            衣[var16] * Шм,
            -0.503125F,
            Х[var16] * Шм,
            衣[var16] * 0.286F,
            -Шм,
            Х[var16] * 0.286F,
            var18,
            0.985F,
            var11,
            var12,
            var13,
            var5
         );
      }

      return var15;
   }

   private static int щ(
      BufferBuilder var0,
      Matrix4f var1,
      Matrix3f var2,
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
      int var13,
      int var14,
      int var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21,
      float var22,
      float var23,
      float var24,
      int var25,
      int var26,
      int var27,
      float var28,
      float var29,
      float var30,
      float var31,
      float var32,
      float var33,
      float var34,
      float var35,
      float var36,
      int var37,
      int var38,
      int var39,
      float var40,
      float var41,
      float var42,
      float var43,
      float var44,
      float var45,
      float var46,
      float var47,
      float var48,
      int var49,
      int var50,
      int var51,
      float var52
   ) {
      щ(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
      щ(var0, var1, var2, var3, var4, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26, var27, var28);
      щ(var0, var1, var2, var3, var4, var29, var30, var31, var32, var33, var34, var35, var36, var37, var38, var39, var40);
      щ(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16);
      щ(var0, var1, var2, var3, var4, var29, var30, var31, var32, var33, var34, var35, var36, var37, var38, var39, var40);
      щ(var0, var1, var2, var3, var4, var41, var42, var43, var44, var45, var46, var47, var48, var49, var50, var51, var52);
      return 6;
   }

   static float ЦО() {
      return Шм;
   }

   private static int щ(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, boolean var6, float var7, float var8) {
      int var9 = var3 >> 16 & 0xFF;
      int var10 = var3 >> 8 & 0xFF;
      int var11 = var3 & 0xFF;
      int var12 = var4 >> 16 & 0xFF;
      int var13 = var4 >> 8 & 0xFF;
      int var14 = var4 & 0xFF;
      float var15 = var6 ? 0.055F : 0.085F;
      float var16 = var6 ? 0.235F : 0.155F;
      float var17 = Шм * var15;
      float var18 = Шм * var16;
      float var19 = -0.789125F + 0.286F * var15;
      float var20 = -0.789125F + 0.286F * var16;
      float var21 = var6 ? 2.0F : 1.0F;
      float var22 = var5 * (var6 ? 0.42F : 0.68F);
      int var23 = 0;

      for (int var24 = 0; var24 < 256; var24++) {
         int var25 = var24 + 1;
         float var26 = (float)var24 / 256.0F;
         float var27 = (float)var25 / 256.0F;
         var23 += щ(
            var0,
            var1,
            var2,
            var7,
            var8,
            衣[var24] * var17,
            var19,
            Х[var24] * var17,
            衣[var24] * 0.286F,
            -Шм,
            Х[var24] * 0.286F,
            var26,
            var21 + 0.055F,
            var9,
            var10,
            var11,
            var22 * 0.48F,
            衣[var25] * var17,
            var19,
            Х[var25] * var17,
            衣[var25] * 0.286F,
            -Шм,
            Х[var25] * 0.286F,
            var27,
            var21 + 0.055F,
            var9,
            var10,
            var11,
            var22 * 0.48F,
            衣[var25] * var18,
            var20,
            Х[var25] * var18,
            衣[var25] * 0.286F,
            -Шм,
            Х[var25] * 0.286F,
            var27,
            var21 + 0.82F,
            var12,
            var13,
            var14,
            var22,
            衣[var24] * var18,
            var20,
            Х[var24] * var18,
            衣[var24] * 0.286F,
            -Шм,
            Х[var24] * 0.286F,
            var26,
            var21 + 0.82F,
            var12,
            var13,
            var14,
            var22
         );
      }

      return var23;
   }

   private static int у(BufferBuilder var0, Matrix4f var1, Matrix3f var2, int var3, int var4, float var5, float var6, float var7) {
      int var8 = var3 >> 16 & 0xFF;
      int var9 = var3 >> 8 & 0xFF;
      int var10 = var3 & 0xFF;
      int var11 = var4 >> 16 & 0xFF;
      int var12 = var4 >> 8 & 0xFF;
      int var13 = var4 & 0xFF;
      float var14 = Шм * 1.072F;
      float var15 = Шм * 0.07F * 1.36F;
      float var16 = var5 * 0.38F;
      int var17 = 0;

      for (int var18 = 0; var18 < 256; var18++) {
         int var19 = var18 + 1;
         float var20 = (float)var18 / 256.0F;
         float var21 = (float)var19 / 256.0F;
         var17 += щ(
            var0,
            var1,
            var2,
            var6,
            var7,
            衣[var18] * var15,
            -0.77210504F,
            Х[var18] * var15,
            衣[var18] * 0.286F,
            -var14,
            Х[var18] * 0.286F,
            var20,
            2.035F,
            var8,
            var9,
            var10,
            var16 * 0.1F,
            衣[var19] * var15,
            -0.77210504F,
            Х[var19] * var15,
            衣[var19] * 0.286F,
            -var14,
            Х[var19] * 0.286F,
            var21,
            2.035F,
            var8,
            var9,
            var10,
            var16 * 0.1F,
            衣[var19] * var14,
            -0.504625F,
            Х[var19] * var14,
            衣[var19] * 0.286F,
            -var14,
            Х[var19] * 0.286F,
            var21,
            2.325F,
            var11,
            var12,
            var13,
            var16,
            衣[var18] * var14,
            -0.504625F,
            Х[var18] * var14,
            衣[var18] * 0.286F,
            -var14,
            Х[var18] * 0.286F,
            var20,
            2.325F,
            var11,
            var12,
            var13,
            var16
         );
      }

      return var17;
   }

   private static void щ(
      BufferBuilder var0,
      Matrix4f var1,
      Matrix3f var2,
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
      int var13,
      int var14,
      int var15,
      float var16
   ) {
      float var17 = var5 * var3;
      float var18 = -var6 * var4;
      float var19 = var7 * var3;
      float var21 = -var9;
      float var23 = var2.m00() * var8 + var2.m10() * var21 + var2.m20() * var10;
      float var24 = var2.m01() * var8 + var2.m11() * var21 + var2.m21() * var10;
      float var25 = var2.m02() * var8 + var2.m12() * var21 + var2.m22() * var10;
      float var26 = var23 * var23 + var24 * var24 + var25 * var25;
      float var27 = var26 <= 1.0E-6F ? 1.0F : (float)(1.0 / Math.sqrt((double)var26));
      float var28 = Mth.clamp(var16, 0.0F, 1.0F);
      var0.addVertex(var1, var17, var18, var19)
         .setUv(var11, var12)
         .setColor((float)var13 / 255.0F, (float)var14 / 255.0F, (float)var15 / 255.0F, var28)
         .setNormal(var23 * var27, var24 * var27, var25 * var27);
   }

   static {
      for (int var0 = 0; var0 <= 256; var0++) {
         float var1 = (float) (Math.PI * 2) * (float)var0 / 256.0F;
         Х[var0] = (float)Math.sin((double)var1);
         衣[var0] = (float)Math.cos((double)var1);
      }

      for (int var2 = 0; var2 <= 18; var2++) {
         float var3 = (float) (Math.PI * 2) * (float)var2 / 18.0F;
         н[var2] = (float)Math.sin((double)var3);
         field_31[var2] = (float)Math.cos((double)var3);
      }
   }
}
