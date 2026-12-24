package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class WorldParticlesModule extends Module {
   private static final float ШЭ = 1.4142135F;
   private static final String MODULE_NAME = new String("WorldParticles");
   private static final String MODULE_DESCRIPTION = new String("Частицы вокруг игрока");
   private static final String field_35_43c = new String("Форма");
   private final ModeSetting shapeSetting;
   private final ModeSetting animationSetting;
   private final SliderSetting animationSpeedSetting;
   private final SliderSetting animationStrengthSetting;
   private final SliderSetting countSetting;
   private final SliderSetting lifetimeSetting;
   private final SliderSetting sizeSetting;
   private final ModeSetting glowTypeSetting;
   private final SliderSetting glowSetting;
   private final SliderSetting glowSizeSetting;
   private final SliderSetting rangeSetting;
   private final BooleanSetting physicsSetting;
   private final BooleanSetting animatedAlphaSetting;
   private final BooleanSetting randomColorSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting colorSetting;
   private final List<WorldParticlesModule.Particle> Зщ;
   private final RenderPipeline ЗЖ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private Vec3 ЕШ;
   private WorldParticlesModule.Shape Н;
   private final float[] к;
   private final float[] field_33;
   private static final String field_35_44c = new String("Корона");
   private static final String field_35_438 = new String("Взрыв куба");
   private static final String field_35_435 = new String("Доллар");
   private static final String field_35_41c = new String("Сердце");
   private static final String field_35_447 = new String("Молния");
   private static final String field_35_43f = new String("Линия");
   private static final String field_35_42b = new String("Ромб");
   private static final String field_35_8bf6 = new String("Снежинка");
   private static final String field_35_411 = new String("Звезда");
   private static final String field_35_897f = new String("Звезда 2");
   private static final String field_35_41a = new String("Треугольник");
   private static final String field_35_5f1f = new String("Свечение");
   private static final String field_35_41e = new String("Рандом");
   private static final String field_35_412 = new String("Анимация");
   private static final String field_35_42c = new String("Обычная");
   private static final String field_35_423 = new String("Парение");
   private static final String field_35_431 = new String("Маятник");
   private static final String field_35_421 = new String("Кувырок");
   private static final String field_35_434 = new String("Пульсация");
   private static final String field_35_418 = new String("Скорость анимации");
   private static final String field_35_8863 = new String("Сила анимации");
   private static final String field_35_43d = new String("Количество");
   private static final String field_35_49 = new String("Время жизни");
   private static final float field_35_39 = 0.25F;
   private static final float field_35_43a = 3.0F;
   private static final float field_35_33 = 0.05F;
   private static final String field_35_446 = new String("Размер");
   private static final float field_35_425 = 0.2F;
   private static final float field_35_31 = 0.05F;
   private static final String эа = new String("Тип свечения");
   private static final float field_35_5f = 100.0F;
   private static final float field_35_30 = 10.0F;
   private static final float field_35_443 = 300.0F;
   private static final String эс = new String("Тип 1");
   private static final float field_35_44b = 10.0F;
   private static final float field_35_448 = 60.0F;
   private static final String эх = new String("Тип 2");
   private static final float эЕ = 1.5F;
   private static final float эЗ = 0.1F;
   private static final float эН = 1.5F;
   private static final float эЩ = 0.05F;
   private static final String э必 = new String("Свечение");
   private static final String эШ = new String("Размер свечения");
   private static final String эз = new String("Дальность");
   private static final String эА = new String("Физика");
   private static final float эП = 1.5F;
   private static final float эф = 0.1F;
   private static final float эл = 5.0F;
   private static final float эД = 0.1F;
   private static final String эг = new String("Анимированная альфа");
   private static final float эР = 3.0F;
   private static final String эЖ = new String("Случайный цвет");
   private static final float эр = 48.0F;
   private static final float эГ = 16.0F;
   private static final float эт = 96.0F;
   private static final String эЭ = new String("Авто цвет под тему");
   private static final String эЙ = new String("Цвет");
   private static final String эЮ = new String("dimasik/world_particles");
   private static final String эъ = new String("dead_chams");
   private static final String эЛ = new String("dead_chams");
   private static final int эФ = -10962689;
   private static final String эO = new String("Sampler0");
   private static final String эТ = new String("Парение");
   private static final String эЧ = new String("Маятник");
   private static final String эв = new String("Кувырок");
   private static final String эж = new String("Пульсация");
   private static final String эо = new String("Тип 2");
   private static final String эВ = new String("Корона");
   private static final String эЬ = new String("Взрыв куба");
   private static final float эщ = 0.25F;
   private static final float э7 = 0.22F;
   private static final float эl = 12.0F;
   private static final String эУ = new String("Доллар");
   private static final float эЪ = 0.25F;
   private static final float эй = 0.25F;
   private static final float эЯ = 0.36F;
   private static final float эЦ = 1.4142135F;
   private static final double э4 = 0.08;
   private static final double эя = 0.015;
   private static final double э5 = 3.0;
   private static final double ээ = 5.0;
   private static final double э2 = 0.72;
   private static final double э6 = Math.PI * 2;
   private static final double э8 = 0.015;
   private static final double эю = 1.0E-4;
   private static final double эм = 0.45;
   private static final double эь = 0.45;
   private static final double эи = -1.25;
   private static final double эе = 1.25;
   private static final double эМ = 4.0;
   private static final double эч = 20.0;
   private static final float эп = 0.25F;
   private static final double эЫ = -0.035;
   private static final double э诶 = 0.035;
   private static final double эБ = -0.006;
   private static final double э西 = 0.018;
   private static final double эК = -0.035;
   private static final double э弟 = 0.035;
   private static final float эО = 1000.0F;
   private static final String эб = new String("Сердце");
   private static final String эС = new String("Молния");
   private static final String эд = new String("Линия");
   private static final String эИ = new String("Ромб");
   private static final String э9 = new String("Снежинка");
   private static final String эк = new String("Звезда");
   private static final String э3 = new String("Звезда 2");
   private static final String э衣 = new String("Треугольник");
   private static final String эХ = new String("Свечение");
   private static final String э1 = new String("Рандом");
   private static final String эн = new String("Тип 2");
   private static final String э_ = new String("Тип 2");
   private static final String field_32_42d = new String("Sampler0");
   private static final String field_32_427 = new String("worldParticles");
   private static final String field_32_432 = new String("worldParticlesVertices");
   private static final double э0 = 0.04;
   private static final double эу = 200.0;
   private static final double эI = 2.0;
   private static final float эы = 0.01F;
   private static final float эш = (float) (Math.PI / 180.0);
   private static final float эц = 0.001F;
   private static final float field_32_415 = 0.22F;
   private static final float field_32_417 = 2.4F;
   private static final float field_32_41d = 0.72F;
   private static final float field_32_429 = 0.5F;
   private static final float field_32_430 = 1.4142135F;
   private static final float field_32_441 = 0.01F;
   private static final float field_32_445 = 0.34F;
   private static final float field_32_5fc5 = 255.0F;
   private static final float field_32_41f = 0.001F;
   private static final float field_32_444 = 18.0F;
   private static final float field_32_43b = 0.8F;
   private static final float field_32_414 = 0.001F;
   private static final float field_32_428 = 55.0F;
   private static final float field_32_420 = 0.001F;
   private static final float field_32_437 = 150.0F;
   private static final float field_32_440 = 75.0F;
   private static final float field_32_413 = 1.7F;
   private static final float field_32_442 = 0.001F;
   private static final float field_32_410 = 150.0F;
   private static final float field_32_433 = 95.0F;
   private static final float field_32_416 = 1.1F;
   private static final String field_32_436 = new String("Тип 2");
   private static final float field_32_419 = (float) (Math.PI / 180.0);
   private static final float field_32_424 = (float) (Math.PI / 180.0);
   private static final float field_32_42e = 0.5F;
   private static final float field_32_44a = 255.0F;
   private static final float field_32_41b = 255.0F;
   private static final float field_32_4f = 255.0F;
   private static final float field_32_422 = 255.0F;
   private static final String field_32_449 = new String("Тип 2");
   private static final String field_32_37 = new String("Обычная");
   private static final String field_32_6c = new String("Обычная");
   private static final float[] И = new float[]{1.5F, 2.25F, 3.375F};
   private static final float[] field_39 = new float[]{0.7F, 0.45F, 0.28F};
   private static final int[] field_35 = new int[]{-41121, -19361, -142, -9830517, -9901825, -9202689, -5018625, -35610, -1, -10092590};
   private static final float field_32_43e = 1.5F;
   private static final float field_32_42a = 2.25F;
   private static final float field_32_439 = 3.375F;
   private static final float field_32_42f = 0.7F;
   private static final float field_32_426 = 0.45F;
   private static final float field_32_34 = 0.28F;
   private static final int field_32_44f = -41121;
   private static final int field_32_35 = -9830517;
   private static final int field_32_44d = -9901825;
   private static final int field_32_32 = -9202689;
   private static final int field_32_36 = -5018625;
   private static final int field_32_38 = -35610;
   private static final int field_32_44e = -10092590;

   private WorldParticlesModule.Shape method_415__WorldParticlesModule_S3YpsYL2KgTAJKNE_10g2c1u() {
      String var1 = this.shapeSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Корона" -> WorldParticlesModule.Shape.CROWN;
         case "Взрыв куба" -> WorldParticlesModule.Shape.CUBE_BLAST;
         case "Доллар" -> WorldParticlesModule.Shape.DOLLAR;
         case "Сердце" -> WorldParticlesModule.Shape.HEART;
         case "Молния" -> WorldParticlesModule.Shape.LIGHTNING;
         case "Линия" -> WorldParticlesModule.Shape.LINE;
         case "Ромб" -> WorldParticlesModule.Shape.RHOMBUS;
         case "Снежинка" -> WorldParticlesModule.Shape.SNOWFLAKE;
         case "Звезда" -> WorldParticlesModule.Shape.STAR;
         case "Звезда 2" -> WorldParticlesModule.Shape.STAR_ALT;
         case "Треугольник" -> WorldParticlesModule.Shape.TRIANGLE;
         case "Свечение" -> WorldParticlesModule.Shape.GLOW;
         case "Рандом" -> WorldParticlesModule.Shape.RANDOM;
         default -> WorldParticlesModule.Shape.STAR;
      };
   }

   private void Е(
      BufferBuilder var1,
      Matrix4f var2,
      Matrix4f var3,
      Matrix4f var4,
      double var5,
      double var7,
      double var9,
      float var11,
      float var12,
      float var13,
      float var14,
      int var15
   ) {
      var4.set(var2).translate((float)var5, (float)var7, (float)var9).mul(var3).rotateZ((float)Math.toRadians((double)var12));
      if (var13 != 0.0F) {
         var4.rotateX(var13 * (float) (Math.PI / 180.0));
      }

      if (var14 != 0.0F) {
         var4.rotateY(var14 * (float) (Math.PI / 180.0));
      }

      this.г(var1, var4, var11, var15);
   }

   private void в(BufferBuilder var1, Identifier var2, int var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var3 == 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> field_32_432, 32, var4.vertexBuffer());
               RenderTarget var11 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var13 = MC.getTextureManager().getTexture(var2);
               RenderPass var14 = var12.createRenderPass(
                  () -> field_32_427, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setPipeline(this.ЗЖ);
                  var14.bindTexture(field_32_42d, var13.getTextureView(), var13.getSampler());
                  var14.setVertexBuffer(0, var5.slice());
                  var14.setIndexBuffer(var9, var10);
                  var14.drawIndexed(var7, 1, 0, 0, 0);
               } catch (Throwable var22) {
                  if (var14 != null) {
                     try {
                        var14.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var14 != null) {
                  var14.close();
               }
            } finally {
               if (var5 != null) {
                  var5.close();
               }

               var4.close();
            }
         }
      }
   }

   private void Е(
      Identifier var1,
      WorldParticlesModule.Shape var2,
      boolean var3,
      float var4,
      Vec3 var5,
      double var6,
      float var8,
      boolean var9,
      boolean var10,
      int var11,
      long var12,
      Matrix4f var14,
      Matrix4f var15,
      Matrix4f var16
   ) {
      BufferBuilder var17 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int vertexCount = 0;
      float var19 = this.animationStrengthSetting.getValue();
      float var20 = Mth.lerp(var4, this.field_33[1], this.к[1]) * var19;
      float var21 = Mth.lerp(var4, this.field_33[2], this.к[2]);
      float var22 = Mth.lerp(var4, this.field_33[3], this.к[3]);
      float var23 = Mth.lerp(var4, this.field_33[4], this.к[4]) * var19;
      int var24 = !var3 && this.glowTypeSetting.is(э_) ? this.Ею() : 0;

      for (WorldParticlesModule.Particle var26 : this.Зщ) {
         if (var2 == null || var26.З == var2) {
            double var27 = Mth.lerp((double)var4, var26.НГ, var26.НР);
            double var29 = Mth.lerp((double)var4, var26.Нт, var26.Нз);
            double var31 = Mth.lerp((double)var4, var26.НА, var26.Нр);
            double var33 = var27 - var5.x;
            double var35 = var29 - var5.y;
            double var37 = var31 - var5.z;
            double var39 = var33 * var33 + var35 * var35 + var37 * var37;
            if (!(var39 > var6) && !(var39 < 0.04)) {
               float var41 = var26.method_39(var12);
               if (var9) {
                  var41 *= (float)((Math.sin((double)(var12 - var26.method_438__long()) / 200.0) + 1.0) / 2.0);
               }

               if (!(var41 <= 0.01F)) {
                  float var42 = Mth.lerp(var4, var26.см, var26.сю);
                  float var43 = var26.с2 * (float) (Math.PI / 180.0);
                  float var44 = var23 > 0.001F ? 1.0F + 0.22F * var23 * (float)Math.sin((double)(var42 * 2.4F + var43)) : 1.0F;
                  float var45 = var3 ? var26.сэ * var8 * 0.72F : var26.сэ * 0.5F;
                  var45 *= var44;
                  var45 = Math.min(var45, var26.с8 * 1.4142135F);
                  if (!(var45 <= 0.01F)) {
                     float var46 = var3 ? var41 * 0.34F : var41;
                     int var47 = var26.т(var11, var10);
                     var47 = ColorUtils.packArgb(ColorUtils.red(var47), ColorUtils.green(var47), ColorUtils.blue(var47), (double)(255.0F * var46));
                     float var48 = var26.Щ(var12);
                     if (var20 > 0.001F) {
                        var48 += var20 * 18.0F * (float)Math.sin((double)(var42 * 0.8F + var43));
                     }

                     if (var21 > 0.001F) {
                        float var49 = var26.с2 + 55.0F * var19 * (float)Math.sin((double)(var42 * 2.0F + var43));
                        var48 += Mth.wrapDegrees(var49 - var48) * var21;
                     }

                     float var57 = !var3 && var22 > 0.001F ? var22 * Math.min(150.0F, 75.0F * var19) * (float)Math.sin((double)(var42 * 1.7F + var43)) : 0.0F;
                     float var50 = !var3 && var22 > 0.001F ? var22 * Math.min(150.0F, 95.0F * var19) * (float)Math.cos((double)(var42 * 1.1F + var43)) : 0.0F;
                     this.Е(var17, var14, var15, var16, var33, var35, var37, var45, var48, var57, var50, var47);
                     vertexCount += 4;

                     for (int var51 = 0; var51 < var24; var51++) {
                        float var52 = var45 * И[var51];
                        int var53 = ColorUtils.withOpacity(var47, var46 * field_39[var51]);
                        if (ColorUtils.alpha(var53) != 0) {
                           this.г(var17, var16, var52, var53);
                           vertexCount += 4;
                        }
                     }
                  }
               }
            }
         }
      }

      this.в(var17, var1, vertexCount);
   }

   private void г(BufferBuilder var1, Matrix4f var2, float var3, int var4) {
      float var5 = var3 * 0.5F;
      float var6 = (float)ColorUtils.red(var4) / 255.0F;
      float var7 = (float)ColorUtils.green(var4) / 255.0F;
      float var8 = (float)ColorUtils.blue(var4) / 255.0F;
      float var9 = (float)ColorUtils.alpha(var4) / 255.0F;
      var1.addVertex(var2, -var5, -var5, 0.0F).setUv(0.0F, 0.0F).setColor(var6, var7, var8, var9);
      var1.addVertex(var2, -var5, var5, 0.0F).setUv(0.0F, 1.0F).setColor(var6, var7, var8, var9);
      var1.addVertex(var2, var5, var5, 0.0F).setUv(1.0F, 1.0F).setColor(var6, var7, var8, var9);
      var1.addVertex(var2, var5, -var5, 0.0F).setUv(1.0F, 0.0F).setColor(var6, var7, var8, var9);
   }

   private void Е(Vec3 var1, Vec3 var2, double var3, WorldParticlesModule.Shape var5, long var6) {
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      WorldParticlesModule.Shape var9 = var5 == WorldParticlesModule.Shape.RANDOM ? WorldParticlesModule.Shape.l() : var5;
      int var10 = field_35[var8.nextInt(field_35.length)];
      float var11 = this.sizeSetting.getValue();

      for (int var12 = 0; var12 < 8; var12++) {
         double var13 = 3.0 + var8.nextDouble() * Math.max(5.0, (double)this.rangeSetting.getValue().floatValue() * 0.72);
         double var15 = var8.nextDouble(Math.PI * 2);
         double var17 = var1.x;
         double var19 = var1.z;
         if (var3 > 0.015) {
            double var21 = Math.max(var2.horizontalDistance(), 1.0E-4);
            var17 += var2.x / var21 * var13 * 0.45;
            var19 += var2.z / var21 * var13 * 0.45;
            double var23 = Math.atan2(var2.z, var2.x);
            var15 = var23 + var8.nextDouble(-1.25, 1.25);
         }

         double var27 = var17 + Math.cos(var15) * var13;
         double var28 = var1.y - 4.0 + var8.nextDouble(20.0);
         double var25 = var19 + Math.sin(var15) * var13;
         if (WorldParticlesModule.Particle.б(var27, var28, var25, (double)(var11 * 0.25F))) {
            this.Зщ
               .add(
                  new WorldParticlesModule.Particle(
                     var27,
                     var28,
                     var25,
                     var8.nextDouble(-0.035, 0.035),
                     var8.nextDouble(-0.006, 0.018),
                     var8.nextDouble(-0.035, 0.035),
                     var6,
                     (long)(this.lifetimeSetting.getValue() * 1000.0F),
                     var11,
                     var10,
                     var9
                  )
               );
            return;
         }
      }
   }

   private void И(WorldRenderEvent var1) {
      if (!this.Зщ.isEmpty() && MC.player != null) {
         WorldParticlesModule.Shape var2 = this.Н;
         float var3 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var4 = MC.gameRenderer.mainCamera().position();
         float var5 = MC.gameRenderer.mainCamera().yRot();
         float var6 = MC.gameRenderer.mainCamera().xRot();
         double var7 = (double)this.rangeSetting.getValue().floatValue();
         double var9 = var7 * var7;
         float var11 = this.glowSetting.getValue();
         boolean var12 = this.animatedAlphaSetting.getValue();
         boolean var13 = this.randomColorSetting.getValue();
         int var14 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue();
         long var15 = System.currentTimeMillis();
         Matrix4f var17 = var1.getPoseStack().last().pose();
         Matrix4f var18 = new Matrix4f().rotateY((float)Math.toRadians((double)(-var5))).rotateX((float)Math.toRadians((double)var6));
         Matrix4f var19 = new Matrix4f();
         if (var2 == WorldParticlesModule.Shape.RANDOM) {
            for (WorldParticlesModule.Shape var23 : WorldParticlesModule.Shape.З) {
               this.Е(var23.field_31, var23, false, var3, var4, var9, var11, var12, var13, var14, var15, var17, var18, var19);
            }
         } else if (var2 != null) {
            this.Е(var2.field_31, var2, false, var3, var4, var9, var11, var12, var13, var14, var15, var17, var18, var19);
         }

         if (!this.glowTypeSetting.is(эн)) {
            this.Е(WorldParticlesModule.Shape.Х, null, true, var3, var4, var9, var11, var12, var13, var14, var15, var17, var18, var19);
         }
      }
   }

   private void Г弟(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         long var2 = System.currentTimeMillis();
         String animName = this.animationSetting.getSelectedOption().getName();

         byte var4 = switch (animName) {
            case "Парение" -> 1;
            case "Маятник" -> 2;
            case "Кувырок" -> 3;
            case "Пульсация" -> 4;
            default -> 0;
         };

         for (int var21 = 0; var21 < this.к.length; var21++) {
            this.field_33[var21] = this.к[var21];
            this.к[var21] = this.к[var21] + ((float)(var21 == var4 ? 1 : 0) - this.к[var21]) * 0.25F;
         }

         float var22 = this.animationStrengthSetting.getValue();
         float var23 = 1.0F + 0.22F * var22 * this.к[4];
         Vec3 var7 = MC.player.position();
         Vec3 var8 = this.ЕШ == null ? Vec3.ZERO : var7.subtract(this.ЕШ);
         this.ЕШ = var7;
         WorldParticlesModule.Shape var9 = this.method_415__WorldParticlesModule_S3YpsYL2KgTAJKNE_10g2c1u();
         if (this.Н != var9) {
            this.Зщ.clear();
            this.Н = var9;
         }

         double var10 = (double)(this.rangeSetting.getValue() + 12.0F);
         double var12 = var10 * var10;
         float var14 = this.glowTypeSetting.is(эо) ? 0.25F * И[this.Ею() - 1] : Math.max(0.25F, this.glowSetting.getValue() * 0.36F);
         // Keep the update before expiry checks, including for particles removed this tick.
         int retained = 0;
         int index = 0;
         int particleCount = this.Зщ.size();
         try {
            for (; index < particleCount; index++) {
               WorldParticlesModule.Particle particle = this.Зщ.get(index);
               particle.т(this.physicsSetting.getValue(), particle.сэ * var14 * 1.4142135F * var23, this.animationSpeedSetting.getValue(), this.к[1] * var22);
               if (particle.ф(var2) || particle.т(var7) > var12) continue;
               if (retained != index) this.Зщ.set(retained, particle);
               retained++;
            }
         } finally {
            // Keep the unprocessed suffix intact if a particle update fails.
            if (retained < index) this.Зщ.subList(retained, index).clear();
         }

         int var24 = Math.round(this.countSetting.getValue());
         if (this.Зщ.size() < var24) {
            double var17 = var8.horizontalDistance();
            int var19 = var17 > 0.08 ? 3 : (var17 > 0.015 ? 2 : 1);
            var19 = Math.min(var19, var24 - this.Зщ.size());

            for (int var20 = 0; var20 < var19; var20++) {
               this.Е(var7, var8, var17, var9, var2);
            }
         }
      } else {
         this.хю();
      }
   }

   @Override
   public void onDisable() {
      this.хю();
   }

   private void хю() {
      this.Зщ.clear();
      this.ЕШ = null;
      this.Н = null;

      for (int var1 = 0; var1 < this.к.length; var1++) {
         this.к[var1] = this.field_33[var1] = var1 == 0 ? 1.0F : 0.0F;
      }
   }

   private int Ею() {
      return Math.clamp((long)Math.round(this.glowSizeSetting.getValue()), 1, И.length);
   }

   public WorldParticlesModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.shapeSetting = new ModeSetting(
         field_35_43c,
         8,
         new SettingOption(field_35_44c),
         new SettingOption(field_35_438),
         new SettingOption(field_35_435),
         new SettingOption(field_35_41c),
         new SettingOption(field_35_447),
         new SettingOption(field_35_43f),
         new SettingOption(field_35_42b),
         new SettingOption(field_35_8bf6),
         new SettingOption(field_35_411),
         new SettingOption(field_35_897f),
         new SettingOption(field_35_41a),
         new SettingOption(field_35_5f1f),
         new SettingOption(field_35_41e)
      );
      this.animationSetting = new ModeSetting(
         field_35_412,
         new SettingOption(field_35_42c),
         new SettingOption(field_35_423),
         new SettingOption(field_35_431),
         new SettingOption(field_35_421),
         new SettingOption(field_35_434)
      );
      this.animationSpeedSetting = new SliderSetting(field_35_418, 1.0F, 0.25F, 3.0F).withStep(0.05F).visibleWhen(() -> !this.animationSetting.is(field_32_6c));
      this.animationStrengthSetting = new SliderSetting(field_35_8863, 1.0F, 0.2F, 2.0F)
         .withStep(0.05F)
         .visibleWhen(() -> !this.animationSetting.is(field_32_37));
      this.countSetting = new SliderSetting(field_35_43d, 100.0F, 10.0F, 300.0F).withStep(1.0F);
      this.lifetimeSetting = new SliderSetting(field_35_49, 10.0F, 2.0F, 60.0F).withStep(1.0F);
      this.sizeSetting = new SliderSetting(field_35_446, 1.5F, 0.1F, 1.5F).withStep(0.05F);
      this.glowTypeSetting = new ModeSetting(эа, new SettingOption(эс), new SettingOption(эх));
      this.glowSetting = new SliderSetting(э必, 1.5F, 0.1F, 5.0F).withStep(0.1F).visibleWhen(() -> !this.glowTypeSetting.is(field_32_449));
      this.glowSizeSetting = new SliderSetting(эШ, 2.0F, 1.0F, 3.0F).withStep(1.0F).visibleWhen(() -> this.glowTypeSetting.is(field_32_436));
      this.rangeSetting = new SliderSetting(эз, 48.0F, 16.0F, 96.0F).withStep(1.0F);
      this.physicsSetting = new BooleanSetting(эА, false);
      this.animatedAlphaSetting = new BooleanSetting(эг, false);
      this.randomColorSetting = new BooleanSetting(эЖ, false);
      this.useThemeColorSetting = new BooleanSetting(эЭ, true).visibleWhen(() -> !this.randomColorSetting.getValue());
      this.colorSetting = new ColorSetting(эЙ, false, -10962689)
         .visibleWhen(() -> !this.randomColorSetting.getValue() && !this.useThemeColorSetting.getValue());
      this.Зщ = new ArrayList<>();
      this.ЗЖ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(эЮ)
         .withVertexShader(ResourceIdentifiers.core(эъ))
         .withFragmentShader(ResourceIdentifiers.core(эЛ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(эO)
         .build();
      this.playerTickEventListener = this::Г弟;
      this.worldRenderEventListener = this::И;
      this.к = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F};
      this.field_33 = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F};
      this.addSettings(
         new Setting[]{
            this.shapeSetting,
            this.animationSetting,
            this.animationSpeedSetting,
            this.animationStrengthSetting,
            this.countSetting,
            this.lifetimeSetting,
            this.sizeSetting,
            this.glowTypeSetting,
            this.glowSetting,
            this.glowSizeSetting,
            this.rangeSetting,
            this.physicsSetting,
            this.animatedAlphaSetting,
            this.randomColorSetting,
            this.useThemeColorSetting,
            this.colorSetting
         }
      );
   }

   private static final class Particle {
      private double НР;
      private double Нз;
      private double Нр;
      private double НГ;
      private double Нт;
      private double НА;
      private double Нг;
      private double НЖ;
      private double НЭ;
      private final long Нф;
      private final long Нл;
      private final float сэ;
      private final int су;
      private final WorldParticlesModule.Shape З;
      private final float с2 = ThreadLocalRandom.current().nextFloat() * 360.0F;
      private final float с6 = 0.5F + ThreadLocalRandom.current().nextFloat() * 1.5F;
      private float с8;
      private int сI;
      private float сю;
      private float см;
      private static final float Е5е = 360.0F;
      private static final float Е5М = 0.5F;
      private static final float Е5ч = 1.5F;
      private static final float Е5п = 0.25F;
      private static final float Е5Ы = 1.4142135F;
      private static final float Е5诶 = 0.05F;
      private static final double Е5Б = 5.94E-4;
      private static final float Е5西 = 0.25F;
      private static final double Е5К = 2.9701;
      private static final double Е5弟 = 2.9701;
      private static final double Е5О = 2.9701;
      private static final float Е5В = 0.001F;
      private static final double Е5Ь = Math.PI;
      private static final double Е5У = 180.0;
      private static final double Е5б = 0.9;
      private static final double Е5С = 0.9;
      private static final double Е5д = 0.8;
      private static final double Е5И = 1.3;
      private static final double Е59 = 1.3;
      private static final double Е5к = 0.55;
      private static final double Е53 = 0.7;
      private static final double Е5衣 = 0.7;
      private static final double Е5Х = 0.65;
      private static final double Е51 = -0.32;
      private static final double Е5н = 0.003;
      private static final double Е5_ = 0.28;
      private static final double Е50 = 0.012;
      private static final double Е5у = 0.28;
      private static final double Е5I = 0.88;
      private static final double Е5ы = 0.88;
      private static final double Е5ш = -0.32;
      private static final double Е5ц = 0.970299;
      private static final double ЕэЕ = 0.970299;
      private static final double ЕэЗ = 0.970299;
      private static final float ЕэН = 0.5F;
      private static final float ЕэЩ = 0.92F;
      private static final float Еэа = 600.0F;
      private static final float Еэс = 400.0F;
      private static final long Еэх = 400L;
      private static final float Еэ必 = 0.06F;
      private static final float ЕэП = 0.5F;
      private static final float Еэф = -2.0F;
      private static final double Еэл = 2.0;
      private static final float ЕэД = 0.5F;

      private void т(boolean var1, float var2, float var3, float var4) {
         this.НГ = this.НР;
         this.Нт = this.Нз;
         this.НА = this.Нр;
         this.см = this.сю;
         this.сю += 0.05F * var3;
         if (var1) {
            this.НЖ -= 5.94E-4;
         }

         double var5 = (double)(this.сэ * 0.25F);
         double sx = this.Нг * 2.9701;
         double sxx = this.НЖ * 2.9701;
         double sxxx = this.НЭ * 2.9701;
         if (var4 > 0.001F) {
            double sxxxx = (double)this.с2 * Math.PI / 180.0;
            sx += (Math.sin((double)this.сю * 0.9 + sxxxx) - Math.sin((double)this.см * 0.9 + sxxxx)) * 0.8 * (double)var4;
            sxx += (Math.sin((double)this.сю * 1.3 + sxxxx) - Math.sin((double)this.см * 1.3 + sxxxx)) * 0.55 * (double)var4;
            sxxx += (Math.cos((double)this.сю * 0.7 + sxxxx) - Math.cos((double)this.см * 0.7 + sxxxx)) * 0.65 * (double)var4;
         }

         if (б(this.НР + sx, this.Нз + sxx, this.Нр + sxxx, var5)) {
            this.НР += sx;
            this.Нз += sxx;
            this.Нр += sxxx;
         } else {
            if (б(this.НР + sx, this.Нз, this.Нр, var5)) {
               this.НР += sx;
            } else {
               this.Нг *= -0.32;
            }

            if (б(this.НР, this.Нз + sxx, this.Нр, var5)) {
               this.Нз += sxx;
            } else {
               double sxxxx = Math.abs(this.НЖ);
               this.НЖ = !(sxx < 0.0) || !var1 ? -this.НЖ * 0.28 : (sxxxx > 0.003 ? Math.min(sxxxx * 0.28, 0.012) : 0.0);
               this.Нг *= 0.88;
               this.НЭ *= 0.88;
            }

            if (б(this.НР, this.Нз, this.Нр + sxxx, var5)) {
               this.Нр += sxxx;
            } else {
               this.НЭ *= -0.32;
            }
         }

         this.Нг *= 0.970299;
         this.НЖ *= 0.970299;
         this.НЭ *= 0.970299;
         if (this.сI-- <= 0) {
            this.с8 = т(this.НР, this.Нз, this.Нр, Math.max((float)var5, var2));
            this.сI = 4;
         }
      }

      private static float т(double var0, double var2, double var4, float var6) {
         if (б(var0, var2, var4, (double)var6)) {
            return var6;
         } else {
            float var7 = 0.0F;
            float var8 = var6;

            for (int var9 = 0; var9 < 5; var9++) {
               float var10 = (var7 + var8) * 0.5F;
               if (б(var0, var2, var4, (double)var10)) {
                  var7 = var10;
               } else {
                  var8 = var10;
               }
            }

            return var7 * 0.92F;
         }
      }

      private double т(Vec3 var1) {
         double var2 = this.НР - var1.x;
         double var4 = this.Нз - var1.y;
         double var6 = this.Нр - var1.z;
         return var2 * var2 + var4 * var4 + var6 * var6;
      }

      private static boolean б(double var0, double var2, double var4, double var6) {
         return MinecraftAccess.MC.level == null
            ? false
            : MinecraftAccess.MC.level.noCollision(new AABB(var0 - var6, var2 - var6, var4 - var6, var0 + var6, var2 + var6, var4 + var6));
      }

      private long method_438__long() {
         return this.Нф;
      }

      private int т(int var1, boolean var2) {
         return var2 ? this.су : var1;
      }

      private float Щ(long var1) {
         return this.с2 + this.с6 * (float)(var1 - this.Нф) * 0.06F;
      }

      private boolean ф(long var1) {
         return var1 - this.Нф > this.Нл + 400L;
      }

      private Particle(
         double var1,
         double var3,
         double var5,
         double var7,
         double var9,
         double var11,
         long var13,
         long var15,
         float var17,
         int var18,
         WorldParticlesModule.Shape var19
      ) {
         this.НР = this.НГ = var1;
         this.Нз = this.Нт = var3;
         this.Нр = this.НА = var5;
         this.Нг = var7;
         this.НЖ = var9;
         this.НЭ = var11;
         this.Нф = var13;
         this.Нл = var15;
         this.сэ = var17;
         this.су = var18;
         this.З = var19;
         this.с8 = var17 * 0.25F * 1.4142135F;
      }

      private float method_39(long var1) {
         long var3 = var1 - this.Нф;
         float var5 = this.ИИ(Mth.clamp((float)var3 / 600.0F, 0.0F, 1.0F));
         float var6 = 1.0F - this.ИИ(Mth.clamp((float)(var3 - this.Нл) / 400.0F, 0.0F, 1.0F));
         return var5 * var6;
      }

      private float ИИ(float var1) {
         return var1 < 0.5F ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow((double)(-2.0F * var1 + 2.0F), 2.0) * 0.5F;
      }
   }

   private static enum Shape {
      CROWN("crown.png"),
      CUBE_BLAST("cubeblast1.png"),
      DOLLAR("dollar.png"),
      HEART("heart.png"),
      LIGHTNING("lightning.png"),
      LINE("line.png"),
      RHOMBUS("rhombus.png"),
      SNOWFLAKE("snowflake.png"),
      STAR("star.png"),
      STAR_ALT("star1.png"),
      TRIANGLE("triangle.png"),
      GLOW("glow.png"),
      RANDOM(null);

      private static final WorldParticlesModule.Shape[] З = new WorldParticlesModule.Shape[]{
         CROWN, CUBE_BLAST, DOLLAR, HEART, LIGHTNING, LINE, RHOMBUS, SNOWFLAKE, STAR, STAR_ALT, TRIANGLE, GLOW
      };
      private static final Identifier Х = Identifier.fromNamespaceAndPath("dimasik", "textures/world/dashbloomsample.png");
      private final Identifier field_31;

      private Shape(String var3) {
         this.field_31 = var3 == null ? null : Identifier.fromNamespaceAndPath("dimasik", "textures/world/" + var3);
      }

      private static WorldParticlesModule.Shape l() {
         return З[ThreadLocalRandom.current().nextInt(З.length)];
      }
   }
}
