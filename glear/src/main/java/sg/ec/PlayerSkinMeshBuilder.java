package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.floats.FloatArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.client.resources.PlayerSkin;

public final class PlayerSkinMeshBuilder {
   public static final PlayerSkinMeshBuilder field_417__N6o3bYRviO5iOIsi_1g0v7t3 = new PlayerSkinMeshBuilder();
   private static final int ф1 = 24000;
   private static final float лР = 0.0F;
   private static final float лз = 0.0F;
   private static final int фн = 0;
   private static final PlayerSkinMeshBuilder.MeshBuilder field_417__N6o3bYRviO5iOIsi_ds7vdvNMwwrpar7Y_1kksr1 = new PlayerSkinMeshBuilder.MeshBuilder();
   private static float[] п = new float[64];
   private static final int аСы = 15728880;
   private static final float аСш = 9.0E-4F;
   private static final float аСц = 1.05F;
   private static final float адЕ = 180.0F;
   private static final float адЗ = 3.0F;
   private static final float адН = 4.0F;
   private static final float адЩ = 0.5F;
   private static final float ада = -7.0F;
   private static final float адс = -8.0F;
   private static final float адх = -4.0F;
   private static final float ад必 = -8.0F;
   private static final float адП = -4.0F;
   private static final float адф = 8.0F;
   private static final float адл = 8.0F;
   private static final float адД = 8.0F;
   private static final float адШ = -4.0F;
   private static final float адР = -8.0F;
   private static final float адз = -4.0F;
   private static final float адр = 8.0F;
   private static final float адГ = 8.0F;
   private static final float адт = 8.0F;
   private static final float адА = 32.0F;
   private static final float адг = 0.5F;
   private static final float адЖ = -4.0F;
   private static final float адЭ = -2.0F;
   private static final float адЙ = 8.0F;
   private static final float адФ = 12.0F;
   private static final float адЮ = 4.0F;
   private static final float адъ = 16.0F;
   private static final float адЛ = 16.0F;
   private static final float адO = -4.0F;
   private static final float адТ = -2.0F;
   private static final float адЧ = 8.0F;
   private static final float адв = 12.0F;
   private static final float адж = 4.0F;
   private static final float адщ = 16.0F;
   private static final float ад7 = 32.0F;
   private static final float адl = 0.25F;
   private static final float адо = -2.0F;
   private static final float адЪ = 12.0F;
   private static final float адй = 4.0F;
   private static final float адЯ = 40.0F;
   private static final float адЦ = 16.0F;
   private static final float ад4 = -2.0F;
   private static final float адя = 12.0F;
   private static final float ад5 = 4.0F;
   private static final float адэ = 40.0F;
   private static final float ад2 = 32.0F;
   private static final float ад6 = 0.25F;
   private static final float ад8 = 4.0F;
   private static final float адю = -2.0F;
   private static final float адм = 12.0F;
   private static final float адь = 4.0F;
   private static final float ади = 32.0F;
   private static final float аде = 48.0F;
   private static final float адМ = 4.0F;
   private static final float адч = -2.0F;
   private static final float адп = 12.0F;
   private static final float адЫ = 4.0F;
   private static final float ад诶 = 48.0F;
   private static final float адБ = 48.0F;
   private static final float ад西 = 0.25F;
   private static final float адК = -3.9F;
   private static final float ад弟 = 12.0F;
   private static final float адО = -2.0F;
   private static final float адВ = 4.0F;
   private static final float адЬ = 12.0F;
   private static final float адУ = 4.0F;
   private static final float адб = 16.0F;
   private static final float адС = -3.9F;
   private static final float адд = 12.0F;
   private static final float адИ = -2.0F;
   private static final float ад9 = 4.0F;
   private static final float адк = 12.0F;
   private static final float ад3 = 4.0F;
   private static final float ад衣 = 32.0F;
   private static final float адХ = 0.25F;
   private static final float ад1 = -0.1F;
   private static final float адн = 12.0F;
   private static final float ад_ = -2.0F;
   private static final float ад0 = 4.0F;
   private static final float аду = 12.0F;
   private static final float адI = 4.0F;
   private static final float ады = 16.0F;
   private static final float адш = 48.0F;
   private static final float адц = -0.1F;
   private static final float аИЕ = 12.0F;
   private static final float аИЗ = -2.0F;
   private static final float аИН = 4.0F;
   private static final float аИЩ = 12.0F;
   private static final float аИа = 4.0F;
   private static final float аИс = 48.0F;
   private static final float аИх = 0.25F;
   private static final float аИ必 = 16.0F;
   private static final float аИП = 1.501F;
   private static final float аИф = 16.0F;
   private static final float аИл = 16.0F;
   private static final float аИД = 64.0F;
   private static final float аИШ = 64.0F;
   private static final float аИР = 1.0E-4F;
   private static final float аИз = 1.0E-4F;
   private static final float аИр = 1.0E-4F;
   private static final float аИГ = 1.0E-6F;
   private static final float аИт = 1.0E-6F;
   private static final float аИА = 0.9F;
   private static final float аИг = 0.9F;
   private static final float аИЖ = 1.0E-6F;
   private static final float аИЭ = 0.004F;
   private static final float аИЙ = 0.004F;
   private static final float аИФ = 0.004F;
   private static final float аИЮ = 512.0F;

   private void в(
      PlayerSkinMeshBuilder.MeshBuilder var1,
      float[] var2,
      float[] var3,
      float[] var4,
      float[] var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11
   ) {
      this.в(var1, var2, var8, var7, var10, var11);
      this.в(var1, var3, var6, var7, var10, var11);
      this.в(var1, var4, var6, var9, var10, var11);
      this.в(var1, var5, var8, var9, var10, var11);
   }

   private boolean в(int[] var1, int var2, int var3) {
      int var4 = var1[var2 * 4];

      for (int var5 = 1; var5 < var3; var5++) {
         if (var1[(var2 + var5) * 4] != var4) {
            return false;
         }
      }

      return true;
   }

   private PlayerSkinMeshBuilder() {
   }

   private List<PlayerSkinMeshBuilder.Mesh> Б(List<PlayerSkinMeshBuilder.Mesh> var1) {
      int var2 = var1.size();
      if (var2 < 2) {
         return var1;
      } else {
         if (п.length < var2) {
            п = new float[var2];
         }

         float[] var3 = п;

         for (int var4 = 0; var4 < var2; var4++) {
            float[] var5 = var1.get(var4).field_41f__floatArray1;
            var3[var4] = var5[0] * var5[1] * var5[2];
         }

         ArrayList var13 = new ArrayList(var2);

         label39:
         for (int var14 = 0; var14 < var2; var14++) {
            PlayerSkinMeshBuilder.Mesh var6 = var1.get(var14);
            float var7 = var3[var14];

            for (int var8 = 0; var8 < var2; var8++) {
               if (var14 != var8) {
                  PlayerSkinMeshBuilder.Mesh var9 = var1.get(var8);
                  float var10 = var6.ЕХ - var9.ЕХ;
                  float var11 = var6.Е1 - var9.Е1;
                  float var12 = var6.Ен - var9.Ен;
                  if (var10 * var10 + var11 * var11 + var12 * var12 <= 9.0E-4F && var7 > var3[var8] * 1.05F) {
                     continue label39;
                  }
               }
            }

            var13.add(var6);
         }

         return var13;
      }
   }

   private int в(float[] var1, int var2, int var3) {
      int var4 = var3 * 4;
      int var5 = var2 * 12;
      int var6 = 0;

      for (int var7 = 0; var7 < var4; var7++) {
         int var8 = var5 + var7 * 3;
         float var9 = var1[var8];
         float var10 = var1[var8 + 1];
         float var11 = var1[var8 + 2];
         boolean var12 = false;

         for (int var13 = 0; var13 < var7; var13++) {
            int var14 = var5 + var13 * 3;
            if (Math.abs(var1[var14] - var9) < 1.0E-4F && Math.abs(var1[var14 + 1] - var10) < 1.0E-4F && Math.abs(var1[var14 + 2] - var11) < 1.0E-4F) {
               var12 = true;
               break;
            }
         }

         if (!var12) {
            if (++var6 > 8) {
               return var6;
            }
         }
      }

      return var6;
   }

   private void в(PlayerSkinMeshBuilder.MeshBuilder var1, float[] var2, float var3, float var4, float var5, float var6) {
      float var7 = -var2[0] / 16.0F;
      float var8 = 1.501F - var2[1] / 16.0F;
      float var9 = var2[2] / 16.0F;
      float var10 = var7 * var5 + var9 * var6;
      float var11 = -var7 * var6 + var9 * var5;
      var1.д(var10, var8, var11);
      var1.г(var3 / 64.0F, var4 / 64.0F);
      var1.фх(-1);
   }

   private static boolean и(float var0) {
      return Float.isFinite(var0) && Math.abs(var0) < 512.0F;
   }

   public static List<PlayerSkinMeshBuilder.Mesh> в(LivingEntity var0, float var1, boolean var2) {
      if (var0 instanceof AbstractClientPlayer var3) {
         List var4 = field_417__N6o3bYRviO5iOIsi_1g0v7t3.в(var3, var1, 15728880);
         return var2 ? field_417__N6o3bYRviO5iOIsi_1g0v7t3.Б(var4) : var4;
      } else {
         return List.of();
      }
   }

   private List<PlayerSkinMeshBuilder.Mesh> в(PlayerSkinMeshBuilder.MeshBuilder var1) {
      float[] var2 = var1.field_417__FloatArrayList_ho1o1q.elements();
      float[] var3 = var1.field_41d__FloatArrayList_ho1o1q.elements();
      int[] var4 = var1.field_417__IntArrayList_17hkyam.elements();
      int[] var5 = var1.field_41d__IntArrayList_17hkyam.elements();
      int[] var6 = var1.Щ.elements();
      int[] var7 = var1.а.elements();
      ArrayList var8 = var1.р;
      int var9 = var1.field_417__FloatArrayList_ho1o1q.size() / 12;
      ArrayList var10 = new ArrayList();
      byte var11 = 0;

      while (var11 < var9) {
         byte var12 = 1;
         if (var11 + 6 <= var9 && this.в(var7, var11, 6) && this.в(var2, var11, 6) == 8) {
            var12 = 6;
         }

         ResourceLocation var13 = (ResourceLocation)var8.get(var7[var11 * 4]);
         var10.add(this.в(var2, var3, var4, var5, var6, var11, var12, var13));
         var11 += var12;
      }

      return var10;
   }

   private void в(
      PlayerSkinMeshBuilder.MeshBuilder var1,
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
      float var12
   ) {
      float var13 = var2 - var10;
      float var14 = var3 - var10;
      float var15 = var4 - var10;
      float var16 = var2 + var5 + var10;
      float var17 = var3 + var6 + var10;
      float var18 = var4 + var7 + var10;
      float var20 = var8 + var7;
      float var21 = var20 + var5;
      float var22 = var21 + var5;
      float var23 = var21 + var7;
      float var24 = var23 + var5;
      float var26 = var9 + var7;
      float var27 = var26 + var6;
      float[][] var28 = new float[][]{
         {var13, var14, var15},
         {var16, var14, var15},
         {var16, var17, var15},
         {var13, var17, var15},
         {var13, var14, var18},
         {var16, var14, var18},
         {var16, var17, var18},
         {var13, var17, var18}
      };
      this.в(var1, var28[5], var28[4], var28[0], var28[1], var20, var9, var21, var26, var11, var12);
      this.в(var1, var28[2], var28[3], var28[7], var28[6], var21, var26, var22, var9, var11, var12);
      this.в(var1, var28[0], var28[4], var28[7], var28[3], var8, var26, var20, var27, var11, var12);
      this.в(var1, var28[1], var28[0], var28[3], var28[2], var20, var26, var21, var27, var11, var12);
      this.в(var1, var28[5], var28[1], var28[2], var28[6], var21, var26, var23, var27, var11, var12);
      this.в(var1, var28[4], var28[5], var28[6], var28[7], var23, var26, var24, var27, var11, var12);
   }

   private PlayerSkinMeshBuilder.Mesh в(float[] var1, float[] var2, int[] var3, int[] var4, int[] var5, int var6, int var7, ResourceLocation var8) {
      int var9 = var7 * 4;
      int var10 = var6 * 12;
      float var11 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;

      for (int var14 = 0; var14 < var9; var14++) {
         var11 += var1[var10 + var14 * 3];
         var12 += var1[var10 + var14 * 3 + 1];
         var13 += var1[var10 + var14 * 3 + 2];
      }

      var11 /= (float)var9;
      var12 /= (float)var9;
      var13 /= (float)var9;
      float var38 = var1[var10 + 3] - var1[var10];
      float var15 = var1[var10 + 4] - var1[var10 + 1];
      float var16 = var1[var10 + 5] - var1[var10 + 2];
      float var17 = (float)Math.sqrt((double)(var38 * var38 + var15 * var15 + var16 * var16));
      if (var17 < 1.0E-6F) {
         var38 = 1.0F;
         var15 = 0.0F;
         var16 = 0.0F;
         var17 = 1.0F;
      }

      var38 /= var17;
      var15 /= var17;
      var16 /= var17;
      float var18 = var1[var10 + 9] - var1[var10];
      float var19 = var1[var10 + 10] - var1[var10 + 1];
      float var20 = var1[var10 + 11] - var1[var10 + 2];
      float var21 = var38 * var18 + var15 * var19 + var16 * var20;
      var18 -= var38 * var21;
      var19 -= var15 * var21;
      var20 -= var16 * var21;
      float var22 = (float)Math.sqrt((double)(var18 * var18 + var19 * var19 + var20 * var20));
      if (var22 < 1.0E-6F) {
         float var23 = Math.abs(var15) < 0.9F ? 0.0F : 1.0F;
         float var24 = Math.abs(var15) < 0.9F ? 1.0F : 0.0F;
         var18 = var15 * 0.0F - var16 * var24;
         var19 = var16 * var23 - var38 * 0.0F;
         var20 = var38 * var24 - var15 * var23;
         var22 = (float)Math.sqrt((double)(var18 * var18 + var19 * var19 + var20 * var20));
         if (var22 < 1.0E-6F) {
            var18 = 0.0F;
            var19 = 1.0F;
            var20 = 0.0F;
            var22 = 1.0F;
         }
      }

      var18 /= var22;
      var19 /= var22;
      var20 /= var22;
      float var48 = var15 * var20 - var16 * var19;
      float var49 = var16 * var18 - var38 * var20;
      float var25 = var38 * var19 - var15 * var18;
      float var26 = 0.0F;
      float var27 = 0.0F;
      float var28 = 0.0F;
      float[] var29 = new float[var9 * 3];
      float[] var30 = new float[var9 * 2];

      for (int var31 = 0; var31 < var9; var31++) {
         float var32 = var1[var10 + var31 * 3] - var11;
         float var33 = var1[var10 + var31 * 3 + 1] - var12;
         float var34 = var1[var10 + var31 * 3 + 2] - var13;
         var29[var31 * 3] = var32;
         var29[var31 * 3 + 1] = var33;
         var29[var31 * 3 + 2] = var34;
         var30[var31 * 2] = var2[(var6 * 4 + var31) * 2];
         var30[var31 * 2 + 1] = var2[(var6 * 4 + var31) * 2 + 1];
         var26 = Math.max(var26, Math.abs(var32 * var38 + var33 * var15 + var34 * var16));
         var27 = Math.max(var27, Math.abs(var32 * var18 + var33 * var19 + var34 * var20));
         var28 = Math.max(var28, Math.abs(var32 * var48 + var33 * var49 + var34 * var25));
      }

      int[] var50 = new int[var7];
      int[] var51 = new int[var7];
      int[] var52 = new int[var7];

      for (int var53 = 0; var53 < var7; var53++) {
         var50[var53] = var3[(var6 + var53) * 4];
         var51[var53] = var4[(var6 + var53) * 4];
         var52[var53] = var5[(var6 + var53) * 4];
      }

      return new PlayerSkinMeshBuilder.Mesh(
         var11,
         var12,
         var13,
         new float[]{var38, var15, var16, var18, var19, var20, var48, var49, var25},
         new float[]{Math.max(var26, 0.004F), Math.max(var27, 0.004F), Math.max(var28, 0.004F)},
         var29,
         var30,
         var50,
         var51,
         var52,
         var8
      );
   }

   private List<PlayerSkinMeshBuilder.Mesh> в(AbstractClientPlayer var1, float var2, int var3) {
      PlayerSkin var4 = var1.getSkin();
      ResourceLocation var5 = var4.body().texturePath();
      boolean var6 = var4.model() == net.minecraft.client.resources.PlayerSkin.Model.SLIM;
      float var7 = Mth.rotLerp(var2, var1.yBodyRotO, var1.yBodyRot);
      double var8 = Math.toRadians((double)(180.0F - var7));
      float var10 = (float)Math.cos(var8);
      float var11 = (float)Math.sin(var8);
      PlayerSkinMeshBuilder.MeshBuilder var12 = field_417__N6o3bYRviO5iOIsi_ds7vdvNMwwrpar7Y_1kksr1;
      var12.г(24000, var3);
      var12.O(var5);
      float var13 = var6 ? 3.0F : 4.0F;
      float var14 = var6 ? 0.5F : 0.0F;
      float var15 = var6 ? -7.0F : -8.0F;
      float[][] var16 = new float[][]{
         {-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.0F, 0.0F, 0.0F},
         {-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 32.0F, 0.0F, 0.5F},
         {-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 16.0F, 16.0F, 0.0F},
         {-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 16.0F, 32.0F, 0.25F},
         {var15, var14, -2.0F, var13, 12.0F, 4.0F, 40.0F, 16.0F, 0.0F},
         {var15, var14, -2.0F, var13, 12.0F, 4.0F, 40.0F, 32.0F, 0.25F},
         {4.0F, var14, -2.0F, var13, 12.0F, 4.0F, 32.0F, 48.0F, 0.0F},
         {4.0F, var14, -2.0F, var13, 12.0F, 4.0F, 48.0F, 48.0F, 0.25F},
         {-3.9F, 12.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, 16.0F, 0.0F},
         {-3.9F, 12.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, 32.0F, 0.25F},
         {-0.1F, 12.0F, -2.0F, 4.0F, 12.0F, 4.0F, 16.0F, 48.0F, 0.0F},
         {-0.1F, 12.0F, -2.0F, 4.0F, 12.0F, 4.0F, 0.0F, 48.0F, 0.25F}
      };

      for (float[] var20 : var16) {
         this.в(var12, var20[0], var20[1], var20[2], var20[3], var20[4], var20[5], var20[6], var20[7], var20[8], var10, var11);
      }

      return this.в(var12);
   }

   public static final class Mesh {
      public final float ЕХ;
      public final float Е1;
      public final float Ен;
      public final float[] field_5fc5__floatArray1;
      public final float[] field_41f__floatArray1;
      public final float[] ф;
      public final float[] л;
      public final int[] х;
      public final int[] field_5fc5__intArray1;
      public final int[] field_41f__intArray1;
      public final ResourceLocation field_41f__Identifier_1cexznr;

      public int Ь() {
         return this.х.length;
      }

      public Mesh(
         float var1, float var2, float var3, float[] var4, float[] var5, float[] var6, float[] var7, int[] var8, int[] var9, int[] var10, ResourceLocation var11
      ) {
         this.ЕХ = var1;
         this.Е1 = var2;
         this.Ен = var3;
         this.field_5fc5__floatArray1 = var4;
         this.field_41f__floatArray1 = var5;
         this.ф = var6;
         this.л = var7;
         this.х = var8;
         this.field_5fc5__intArray1 = var9;
         this.field_41f__intArray1 = var10;
         this.field_41f__Identifier_1cexznr = var11;
      }
   }

   private static final class MeshBuilder {
      final FloatArrayList field_417__FloatArrayList_ho1o1q = new FloatArrayList();
      final FloatArrayList field_41d__FloatArrayList_ho1o1q = new FloatArrayList();
      final IntArrayList field_417__IntArrayList_17hkyam = new IntArrayList();
      final IntArrayList field_41d__IntArrayList_17hkyam = new IntArrayList();
      final IntArrayList Щ = new IntArrayList();
      final IntArrayList а = new IntArrayList();
      final ArrayList<ResourceLocation> р = new ArrayList<>();
      private int Шь;
      private int Ши = 15728880;
      private int Ше = -1;
      private boolean 必р;
      private static final int ЗоД = 15728880;

      void г(float var1, float var2) {
         if (this.必р) {
            this.field_41d__FloatArrayList_ho1o1q.set(this.field_41d__FloatArrayList_ho1o1q.size() - 2, var1);
            this.field_41d__FloatArrayList_ho1o1q.set(this.field_41d__FloatArrayList_ho1o1q.size() - 1, var2);
         }
      }

      void O(ResourceLocation var1) {
         if (var1 == null) {
            this.Ше = -1;
         } else {
            int var2 = this.р.indexOf(var1);
            if (var2 < 0) {
               var2 = this.р.size();
               this.р.add(var1);
            }

            this.Ше = var2;
         }
      }

      void фх(int var1) {
         if (this.必р) {
            this.field_417__IntArrayList_17hkyam.set(this.field_417__IntArrayList_17hkyam.size() - 1, var1);
         }
      }

      void г(int var1, int var2) {
         this.Шь = var1;
         this.Ши = var2;
         this.field_417__FloatArrayList_ho1o1q.clear();
         this.field_41d__FloatArrayList_ho1o1q.clear();
         this.field_417__IntArrayList_17hkyam.clear();
         this.field_41d__IntArrayList_17hkyam.clear();
         this.Щ.clear();
         this.а.clear();
         this.р.clear();
         this.Ше = -1;
         this.必р = false;
      }

      void д(float var1, float var2, float var3) {
         this.必р = this.Ше >= 0 && this.а.size() < this.Шь && PlayerSkinMeshBuilder.и(var1) && PlayerSkinMeshBuilder.и(var2) && PlayerSkinMeshBuilder.и(var3);
         if (this.必р) {
            this.field_417__FloatArrayList_ho1o1q.add(var1);
            this.field_417__FloatArrayList_ho1o1q.add(var2);
            this.field_417__FloatArrayList_ho1o1q.add(var3);
            this.field_41d__FloatArrayList_ho1o1q.add(0.0F);
            this.field_41d__FloatArrayList_ho1o1q.add(0.0F);
            this.field_417__IntArrayList_17hkyam.add(-1);
            this.field_41d__IntArrayList_17hkyam.add(this.Ши);
            this.Щ.add(0);
            this.а.add(this.Ше);
         }
      }
   }
}
