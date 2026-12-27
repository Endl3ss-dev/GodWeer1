package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class AvianWingModel extends WingModel {
   private final TexturedModelPart texturedModelPart = createPart(0, 0);
   private final TexturedModelPart[] field_417__UAGcy5BsI13S8sOI_1gabydkArray1;
   private final TexturedModelPart[] Н;
   private final TexturedModelPart[] Щ;
   private final TexturedModelPart[] а;
   private static final float ЩмЖ = -1.5F;
   private static final float ЩмЭ = -1.5F;
   private static final float ЩмЙ = 1.5F;
   private static final float ЩмФ = 5.5F;
   private static final float ЩмЮ = 2.5F;
   private static final float Щмъ = -5.0F;
   private static final float ЩмЛ = -1.5F;
   private static final float ЩмO = -1.5F;
   private static final float ЩмТ = -1.5F;
   private static final float ЩмЧ = 5.5F;
   private static final float Щмв = 2.5F;
   private static final float Щмж = -0.1F;
   private static final float Щмщ = -1.1F;
   private static final float Щм7 = -2.0F;
   private static final float Щмl = 4.7F;
   private static final float Щмо = -0.6F;
   private static final float ЩмЪ = 0.1F;
   private static final float Щмй = -6.9F;
   private static final float ЩмЯ = -1.1F;
   private static final float ЩмЦ = -2.0F;
   private static final float Щм4 = -4.7F;
   private static final float Щмя = -0.6F;
   private static final float Щм5 = 0.1F;
   private static final float Щмэ = -1.5F;
   private static final float Щм2 = -1.5F;
   private static final float Щм6 = 6.5F;
   private static final float Щм8 = 0.2F;
   private static final float Щмю = 0.1F;
   private static final float Щмм = -9.0F;
   private static final float Щмь = -1.5F;
   private static final float Щми = -1.5F;
   private static final float Щме = -6.5F;
   private static final float ЩмМ = 0.2F;
   private static final float Щмч = 0.1F;
   private static final float Щмп = -1.0F;
   private static final float ЩмЫ = -1.0F;
   private static final float Щм诶 = 8.5F;
   private static final float ЩмБ = -5.0F;
   private static final float Щм西 = -1.0F;
   private static final float ЩмК = -1.0F;
   private static final float Щм弟 = -8.5F;
   private static final float ЩмО = -1.0F;
   private static final float ЩмВ = 0.4F;
   private static final float ЩмЬ = -6.0F;
   private static final float ЩмУ = -1.0F;
   private static final float Щмб = -0.4F;
   private static final float ЩмС = -0.5F;
   private static final float Щмд = 1.5F;
   private static final float ЩмИ = -10.0F;
   private static final float Щм9 = -0.5F;
   private static final float Щмк = 1.5F;
   private static final float Щм3 = -2.0F;
   private static final float Щм衣 = -0.5F;
   private static final float ЩмХ = -9.0F;
   private static final float Щм1 = -0.5F;
   private static final float Щмн = -2.1F;
   private static final float Щм_ = -0.5F;
   private static final float Щм0 = -11.0F;
   private static final float Щму = -2.1F;
   private static final float ЩмI = -0.5F;

   public AvianWingModel() {
      TexturedModelPart var1 = Д(0, 28, 0.0F, -1.5F, -1.5F, 5, 3, 3, 1.5F, 5.5F, 2.5F);
      TexturedModelPart sx = Д(0, 34, -5.0F, -1.5F, -1.5F, 5, 3, 3, -1.5F, 5.5F, 2.5F);
      TexturedModelPart sxx = Д(0, 0, -0.1F, -1.1F, -2.0F, 7, 3, 4, 4.7F, -0.6F, 0.1F);
      TexturedModelPart sxxx = Д(0, 7, -6.9F, -1.1F, -2.0F, 7, 3, 4, -4.7F, -0.6F, 0.1F);
      TexturedModelPart sxxxx = Д(22, 0, 0.0F, -1.5F, -1.5F, 9, 3, 3, 6.5F, 0.2F, 0.1F);
      TexturedModelPart sxxxxx = Д(22, 6, -9.0F, -1.5F, -1.5F, 9, 3, 3, -6.5F, 0.2F, 0.1F);
      TexturedModelPart sxxxxxx = Д(46, 0, 0.0F, -1.0F, -1.0F, 5, 2, 2, 8.5F, 0.0F, 0.0F);
      TexturedModelPart sxxxxxxx = Д(46, 4, -5.0F, -1.0F, -1.0F, 5, 2, 2, -8.5F, 0.0F, 0.0F);
      var1.addChild(sxx);
      sx.addChild(sxxx);
      sxx.addChild(sxxxx);
      sxxx.addChild(sxxxxx);
      sxxxx.addChild(sxxxxxx);
      sxxxxx.addChild(sxxxxxxx);
      TexturedModelPart sxxxxxxxx = Д(0.0F, 0.0F, -1.0F, 6, 8, 6, 40, 0.4F, 0.0F, 1.0F);
      TexturedModelPart sxxxxxxxxx = Д(-6.0F, 0.0F, -1.0F, 6, 8, 0, 40, -0.4F, 0.0F, 1.0F);
      TexturedModelPart sxxxxxxxxxx = Д(0.0F, 0.0F, -0.5F, 10, 14, 10, 14, 0.0F, 1.5F, 1.0F);
      TexturedModelPart sxxxxxxxxxxx = Д(-10.0F, 0.0F, -0.5F, 10, 14, 0, 14, 0.0F, 1.5F, 1.0F);
      TexturedModelPart sxxxxxxxxxxxx = Д(-2.0F, 0.0F, -0.5F, 11, 12, 31, 14, 0.0F, 1.0F, 0.0F);
      TexturedModelPart sxxxxxxxxxxxxx = Д(-9.0F, 0.0F, -0.5F, 11, 12, 20, 14, 0.0F, 1.0F, 0.0F);
      TexturedModelPart sxxxxxxxxxxxxxx = Д(0.0F, -2.1F, -0.5F, 11, 11, 53, 14, 0.0F, 0.0F, 0.0F);
      TexturedModelPart sxxxxxxxxxxxxxxx = Д(-11.0F, -2.1F, -0.5F, 11, 11, 42, 14, 0.0F, 0.0F, 0.0F);
      var1.addChild(sxxxxxxxx);
      sx.addChild(sxxxxxxxxx);
      sxx.addChild(sxxxxxxxxxx);
      sxxx.addChild(sxxxxxxxxxxx);
      sxxxx.addChild(sxxxxxxxxxxxx);
      sxxxxx.addChild(sxxxxxxxxxxxxx);
      sxxxxxx.addChild(sxxxxxxxxxxxxxx);
      sxxxxxxx.addChild(sxxxxxxxxxxxxxxx);
      this.texturedModelPart.addChild(var1);
      this.texturedModelPart.addChild(sx);
      this.field_417__UAGcy5BsI13S8sOI_1gabydkArray1 = new TexturedModelPart[]{var1, sxx, sxxxx, sxxxxxx};
      this.Н = new TexturedModelPart[]{sx, sxxx, sxxxxx, sxxxxxxx};
      this.Щ = new TexturedModelPart[]{sxxxxxxxx, sxxxxxxxxxx, sxxxxxxxxxxxx, sxxxxxxxxxxxxxx};
      this.а = new TexturedModelPart[]{sxxxxxxxxx, sxxxxxxxxxxx, sxxxxxxxxxxxxx, sxxxxxxxxxxxxxxx};
   }

   private static TexturedModelPart Д(float var0, float var1, float var2, int var3, int var4, int var5, int var6, float var7, float var8, float var9) {
      ExtrudedSpriteModelPart var10 = ExtrudedSpriteModelPart.create(var0, var1, var2, var3, var4, var5, var6, 64, 64);
      var10.setPivot(var7, var8, var9);
      return var10;
   }

   @Override
   public void render(
      WingAnimator animator, float delta, PoseStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha
   ) {
      AvianWingAnimator var11 = (AvianWingAnimator)animator;

      for (int var12 = 0; var12 < this.field_417__UAGcy5BsI13S8sOI_1gabydkArray1.length; var12++) {
         applyMirroredRotation(this.field_417__UAGcy5BsI13S8sOI_1gabydkArray1[var12], this.Н[var12], var11.getBoneRotation(var12, delta));
      }

      for (int var13 = 0; var13 < this.Щ.length; var13++) {
         applyMirroredRotation(this.Щ[var13], this.а[var13], var11.getFeatherRotation(var13, delta));
      }

      this.texturedModelPart.render(matrices, vertices, light, overlay, red, green, blue, alpha);
   }

   private static TexturedModelPart Д(int var0, int var1, float var2, float var3, float var4, int var5, int var6, int var7, float var8, float var9, float var10) {
      TexturedModelPart var11 = createPart(var0, var1);
      var11.addBox(var2, var3, var4, var5, var6, var7);
      var11.setPivot(var8, var9, var10);
      return var11;
   }
}
