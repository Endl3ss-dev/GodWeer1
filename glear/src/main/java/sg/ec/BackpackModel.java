package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector3f;

public final class BackpackModel {
   private static final String амэ = new String("dimasik");
   private static final String ам2 = new String("textures/cosmetics/backpacks/backpack.png");
   private static final float а8е = 3.0F;
   private static final float а8М = 6.0F;
   private static final float а8ч = 13.0F;
   private static final float а8п = 9.0F;
   private static final float а8Ы = 11.0F;
   private static final float а8诶 = 2.5F;
   private static final float а8Б = 4.0F;
   private static final float а8西 = 7.5F;
   private static final float а8К = 6.5F;
   private static final float а8弟 = 7.5F;
   private static final float а8О = 4.0F;
   private static final float а8В = 12.5F;
   private static final float а8Ь = 6.5F;
   private static final float а8У = 2.5F;
   private static final float а8б = 6.5F;
   private static final float а8С = 7.5F;
   private static final float а8д = 11.0F;
   private static final float а8И = 10.0F;
   private static final float а89 = 6.5F;
   private static final float а8к = 15.0F;
   private static final float а83 = 11.0F;
   private static final float а8衣 = 7.5F;
   private static final float а8Х = 6.5F;
   private static final float а81 = 10.0F;
   private static final float а8н = 11.0F;
   private static final float а8_ = 6.5F;
   private static final float а80 = 2.5F;
   private static final float а8у = 11.0F;
   private static final float а8I = 4.0F;
   private static final float а8ы = 4.0F;
   private static final float а8ш = 12.0F;
   private static final float а8ц = 7.0F;
   private static final float аюЕ = 6.0F;
   private static final float аюЗ = 5.0F;
   private static final float аюН = 11.0F;
   private static final float аюЩ = 9.0F;
   private static final float аюа = 12.0F;
   private static final float аюс = 11.0F;
   private static final float аюх = 5.0F;
   private static final float аю必 = 12.0F;
   private static final float аюП = 12.0F;
   private static final float аюф = 5.0F;
   private static final float аюл = 15.0F;
   private static final float аюД = 5.0F;
   private static final float аюШ = 12.0F;
   private static final float аюР = 6.0F;
   private static final float аюз = 15.0F;
   private static final float аюр = 12.0F;
   private static final float аюГ = 15.0F;
   private static final float ают = 11.0F;
   private static final float аюА = 11.0F;
   private static final float аюг = 11.5F;
   private static final float аюЖ = 11.5F;
   private static final float аюЭ = 10.5F;
   private static final float аюЙ = 11.0F;
   private static final float аюФ = 11.0F;
   private static final float аюЮ = 11.5F;
   private static final float аюъ = 10.5F;
   private static final float аюЛ = 11.5F;
   private static final float аюO = 11.0F;
   private static final float аюТ = 15.5F;
   private static final float аюЧ = 10.0F;
   private static final float аюв = 11.5F;
   private static final float аюж = 10.5F;
   private static final float ающ = 15.5F;
   private static final float аю7 = 11.0F;
   private static final float аюl = 11.5F;
   private static final float аюо = 11.5F;
   private static final float аюЪ = 15.5F;
   private static final float аюй = 4.0F;
   private static final float аюЯ = 3.0F;
   private static final float аюЦ = 11.0F;
   private static final float аю4 = 5.0F;
   private static final float аюя = 11.0F;
   private static final float аю5 = 12.0F;
   private static final float аюэ = 11.0F;
   private static final float аю2 = 3.0F;
   private static final float аю6 = 11.0F;
   private static final float аю8 = 12.0F;
   private static final float аюю = 11.0F;
   private static final float аюм = 12.0F;
   private static final float аюь = 3.0F;
   private static final float аюи = 9.0F;
   private static final float аюе = 6.0F;
   private static final float аюМ = 13.0F;
   private static final float аюч = 12.0F;
   private static final float аюп = 11.0F;
   private static final float аюЫ = 7.5F;
   private static final float аю诶 = 12.5F;
   private static final float аюБ = 2.5F;
   private static final float аю西 = 2.5F;
   private static final float аюК = 7.5F;
   private static final float аю弟 = 2.5F;
   private static final float аюО = 2.5F;
   private static final float аюВ = 2.5F;
   private static final float аюЬ = 7.5F;
   private static final float аюУ = 4.0F;
   private static final float аюб = 10.0F;
   private static final float аюС = 2.5F;
   private static final float аюд = 15.0F;
   private static final float аюИ = 4.0F;
   private static final float аю9 = 7.5F;
   private static final float аюк = 2.5F;
   private static final float аю3 = 10.0F;
   private static final float аю衣 = 4.0F;
   private static final float аюХ = 2.5F;
   private static final float аю1 = 2.5F;
   private static final float аюн = 4.0F;
   private static final float аю_ = 4.0F;
   private static final float аю0 = 3.995F;
   private static final float аюу = 12.0F;
   private static final float аюI = 7.0F;
   private static final float аюы = 12.0F;
   private static final float аюш = 5.0F;
   private static final float аюц = 15.0F;
   private static final float амЕ = 3.0F;
   private static final float амЗ = 9.0F;
   private static final float амН = 5.995F;
   private static final float амЩ = 13.0F;
   private static final float ама = 12.0F;
   private static final float амс = 2.5F;
   private static final float амх = 2.5F;
   private static final float ам必 = 7.5F;
   private static final float амП = 4.0F;
   private static final float амф = 16.0F;
   private static final float амл = 16.0F;
   private static final float амД = 16.0F;
   private static final float амШ = 16.0F;
   private static final float амР = 16.0F;
   private static final float амз = 16.0F;
   private static final float амр = 16.0F;
   private static final float амГ = 16.0F;
   private static final float амт = 8.0F;
   private static final float амА = 16.0F;
   private static final float амг = 8.0F;
   private static final float амЖ = 16.0F;
   private static final float амЭ = 12.0F;
   private static final float амЙ = 16.0F;
   private static final float амФ = 12.0F;
   private static final float амЮ = 16.0F;
   private static final float амъ = 8.0F;
   private static final float амЛ = 16.0F;
   private static final float амO = 8.0F;
   private static final float амТ = 16.0F;
   private static final float амЧ = -1.0F;
   private static final float амв = -1.0F;
   private static final float амж = -1.0F;
   private static final float амщ = 8.0F;
   private static final float ам7 = 16.0F;
   private static final float амl = 8.0F;
   private static final float амо = 16.0F;
   private static final float амЪ = 12.0F;
   private static final float амй = 16.0F;
   private static final float амЯ = 12.0F;
   private static final float амЦ = 16.0F;
   private static final float ам4 = 8.0F;
   private static final float амя = 16.0F;
   private static final float ам5 = -1.0F;
   private static final String ам6 = new String("dimasik");
   private static final String ам8 = new String("textures/cosmetics/backpacks/backpack_overlay.png");
   public static final ResourceLocation BASE_TEXTURE = ResourceLocation.fromNamespaceAndPath(амэ, ам2);
   public static final ResourceLocation OVERLAY_TEXTURE = ResourceLocation.fromNamespaceAndPath(ам6, ам8);

   private static void С(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      BackpackModel.UvRegion var8,
      BackpackModel.UvRegion var9,
      BackpackModel.UvRegion var10,
      BackpackModel.UvRegion var11,
      BackpackModel.UvRegion var12,
      BackpackModel.UvRegion var13,
      int var14,
      int var15,
      float var16,
      float var17,
      float var18,
      float var19
   ) {
      float var20 = (var2 - 8.0F) / 16.0F;
      float sx = (var5 - 8.0F) / 16.0F;
      float sxx = (12.0F - var6) / 16.0F;
      float sxxx = (12.0F - var3) / 16.0F;
      float sxxxx = (var4 - 8.0F) / 16.0F;
      float sxxxxx = (var7 - 8.0F) / 16.0F;
      С(var0, var1, var8, var20, sxx, sxxxxx, var20, sxx, sxxxx, sx, sxx, sxxxx, sx, sxx, sxxxxx, 0.0F, -1.0F, 0.0F, var14, var15, var16, var17, var18, var19);
      С(
         var0,
         var1,
         var9,
         var20,
         sxxx,
         sxxxx,
         var20,
         sxxx,
         sxxxxx,
         sx,
         sxxx,
         sxxxxx,
         sx,
         sxxx,
         sxxxx,
         0.0F,
         1.0F,
         0.0F,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
      С(var0, var1, var10, var20, sxx, sxxxx, var20, sxxx, sxxxx, sx, sxxx, sxxxx, sx, sxx, sxxxx, 0.0F, 0.0F, -1.0F, var14, var15, var16, var17, var18, var19);
      С(
         var0,
         var1,
         var11,
         sx,
         sxx,
         sxxxxx,
         sx,
         sxxx,
         sxxxxx,
         var20,
         sxxx,
         sxxxxx,
         var20,
         sxx,
         sxxxxx,
         0.0F,
         0.0F,
         1.0F,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
      С(
         var0,
         var1,
         var12,
         var20,
         sxx,
         sxxxxx,
         var20,
         sxxx,
         sxxxxx,
         var20,
         sxxx,
         sxxxx,
         var20,
         sxx,
         sxxxx,
         -1.0F,
         0.0F,
         0.0F,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19
      );
      С(var0, var1, var13, sx, sxx, sxxxx, sx, sxxx, sxxxx, sx, sxxx, sxxxxx, sx, sxx, sxxxxx, 1.0F, 0.0F, 0.0F, var14, var15, var16, var17, var18, var19);
   }

   private static void С(
      PoseStack var0,
      VertexConsumer var1,
      BackpackModel.UvRegion var2,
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
      float var20,
      float var21,
      float var22,
      float var23
   ) {
      if (var2 != null) {
         Pose var24 = var0.last();
         Vector3f var25 = var24.normal().transform(new Vector3f(var15, var16, var17)).normalize();
         if (var2.rotate) {
            С(var24, var1, var3, var4, var5, var2.u1, var2.v1, var25, var18, var19, var20, var21, var22, var23);
            С(var24, var1, var6, var7, var8, var2.u1, var2.v0, var25, var18, var19, var20, var21, var22, var23);
            С(var24, var1, var9, var10, var11, var2.u0, var2.v0, var25, var18, var19, var20, var21, var22, var23);
            С(var24, var1, var12, var13, var14, var2.u0, var2.v1, var25, var18, var19, var20, var21, var22, var23);
         } else {
            С(var24, var1, var3, var4, var5, var2.u0, var2.v0, var25, var18, var19, var20, var21, var22, var23);
            С(var24, var1, var6, var7, var8, var2.u0, var2.v1, var25, var18, var19, var20, var21, var22, var23);
            С(var24, var1, var9, var10, var11, var2.u1, var2.v1, var25, var18, var19, var20, var21, var22, var23);
            С(var24, var1, var12, var13, var14, var2.u1, var2.v0, var25, var18, var19, var20, var21, var22, var23);
         }
      }
   }

   public static void renderBase(PoseStack matrices, VertexConsumer vertices, int light, int overlay, BackpackVariant variant, float alpha) {
      float var6 = variant.getRed();
      float var7 = variant.getGreen();
      float var8 = variant.getBlue();
      С(
         matrices,
         vertices,
         3.0F,
         0.0F,
         6.0F,
         13.0F,
         9.0F,
         11.0F,
         С(2.5F, 4.0F, 7.5F, 6.5F, true),
         С(7.5F, 4.0F, 12.5F, 6.5F, true),
         С(2.5F, 6.5F, 7.5F, 11.0F),
         С(10.0F, 6.5F, 15.0F, 11.0F),
         С(7.5F, 6.5F, 10.0F, 11.0F),
         С(0.0F, 6.5F, 2.5F, 11.0F),
         light,
         overlay,
         var6,
         var7,
         var8,
         alpha
      );
      С(
         matrices,
         vertices,
         4.0F,
         1.0F,
         4.0F,
         12.0F,
         7.0F,
         6.0F,
         С(5.0F, 11.0F, 9.0F, 12.0F, true),
         С(1.0F, 11.0F, 5.0F, 12.0F, true),
         С(1.0F, 12.0F, 5.0F, 15.0F),
         null,
         С(5.0F, 12.0F, 6.0F, 15.0F),
         С(0.0F, 12.0F, 1.0F, 15.0F),
         light,
         overlay,
         var6,
         var7,
         var8,
         alpha
      );
      BackpackModel.UvRegion var9 = С(11.0F, 11.0F, 11.5F, 11.5F, true);
      BackpackModel.UvRegion var10 = С(10.5F, 11.0F, 11.0F, 11.5F, true);
      BackpackModel.UvRegion var11 = С(10.5F, 11.5F, 11.0F, 15.5F);
      BackpackModel.UvRegion var12 = С(10.0F, 11.5F, 10.5F, 15.5F);
      BackpackModel.UvRegion var13 = С(11.0F, 11.5F, 11.5F, 15.5F);
      С(matrices, vertices, 4.0F, 3.0F, 11.0F, 5.0F, 11.0F, 12.0F, var9, var10, null, var11, var12, var13, light, overlay, var6, var7, var8, alpha);
      С(matrices, vertices, 11.0F, 3.0F, 11.0F, 12.0F, 11.0F, 12.0F, var9, var10, null, var11, var12, var13, light, overlay, var6, var7, var8, alpha);
      С(
         matrices,
         vertices,
         3.0F,
         9.0F,
         6.0F,
         13.0F,
         12.0F,
         11.0F,
         С(7.5F, 0.0F, 12.5F, 2.5F, true),
         С(2.5F, 0.0F, 7.5F, 2.5F, true),
         С(2.5F, 2.5F, 7.5F, 4.0F),
         С(10.0F, 2.5F, 15.0F, 4.0F),
         С(7.5F, 2.5F, 10.0F, 4.0F),
         С(0.0F, 2.5F, 2.5F, 4.0F),
         light,
         overlay,
         var6,
         var7,
         var8,
         alpha
      );
   }

   private static void С(
      PoseStack var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      BackpackModel.UvRegion var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      float var14 = (var2 - 8.0F) / 16.0F;
      float var15 = (var5 - 8.0F) / 16.0F;
      float var16 = (12.0F - var6) / 16.0F;
      float var17 = (12.0F - var3) / 16.0F;
      float var18 = (var4 - 8.0F) / 16.0F;
      С(
         var0,
         var1,
         var7,
         var14,
         var16,
         var18,
         var14,
         var17,
         var18,
         var15,
         var17,
         var18,
         var15,
         var16,
         var18,
         0.0F,
         0.0F,
         -1.0F,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13
      );
   }

   private static BackpackModel.UvRegion С(float var0, float var1, float var2, float var3, boolean var4) {
      return new BackpackModel.UvRegion(var0 / 16.0F, var1 / 16.0F, var2 / 16.0F, var3 / 16.0F, var4);
   }

   private BackpackModel() {
   }

   private static void С(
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
      Vector3f var14 = var0.pose().transformPosition(new Vector3f(var2, var3, var4));
      var1.addVertex(var14.x, var14.y, var14.z)
         .setColor(var10, var11, var12, var13)
         .setUv(var5, var6)
         .setOverlay(var9)
         .setLight(var8)
         .setNormal(var7.x, var7.y, var7.z);
   }

   private static BackpackModel.UvRegion С(float var0, float var1, float var2, float var3) {
      return new BackpackModel.UvRegion(var0 / 16.0F, var1 / 16.0F, var2 / 16.0F, var3 / 16.0F, false);
   }

   public static void renderOverlay(PoseStack matrices, VertexConsumer vertices, int light, int overlay, float alpha) {
      С(matrices, vertices, 4.0F, 1.0F, 3.995F, 12.0F, 7.0F, С(1.0F, 12.0F, 5.0F, 15.0F), light, overlay, 1.0F, 1.0F, 1.0F, alpha);
      С(matrices, vertices, 3.0F, 9.0F, 5.995F, 13.0F, 12.0F, С(2.5F, 2.5F, 7.5F, 4.0F), light, overlay, 1.0F, 1.0F, 1.0F, alpha);
   }

   private static record UvRegion(float u0, float v0, float u1, float v1, boolean rotate) {
   }
}
