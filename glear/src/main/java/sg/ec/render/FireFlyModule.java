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
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class FireFlyModule extends Module {
   private static final String MODULE_NAME = new String("FireFly");
   private static final String MODULE_DESCRIPTION = new String("Светлячки вокруг игрока");
   private static final long Зт = 5500L;
   private static final long ЗА = 0L;
   private static final long Зг = 0L;
   private static final int аН = 0;
   private static final int аЩ = 0;
   private static final int аа = 0;
   private static final int ас = 0;
   private final ModeSetting colorModeSetting;
   private final ColorSetting colorSetting;
   private final BooleanSetting darkTrailSetting;
   private final BooleanSetting glowSetting;
   private final SliderSetting spawnDelaySetting;
   private final List<FireFlyModule.FireflyTrail> field_39;
   private float Щк;
   private float Щ3;
   private float Щ衣;
   private float ЩХ;
   private float Щ1;
   private float Щн;
   private final RenderPipeline У;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String ш7 = new String("Режим цвета");
   private static final String шl = new String("Случайный");
   private static final String шо = new String("Свой");
   private static final String шЪ = new String("Клиент");
   private static final String шй = new String("Цвет");
   private static final int шЯ = -47616;
   private static final String шЦ = new String("Тёмный след");
   private static final String ш4 = new String("Свечение");
   private static final String шя = new String("Задержка спавна");
   private static final float ш5 = 3.0F;
   private static final float шэ = 10.0F;
   private static final String ш2 = new String("dimasik/fire_fly_add");
   private static final String ш6 = new String("dead_chams");
   private static final String ш8 = new String("dead_chams");
   private static final String шю = new String("Sampler0");
   private static final double шм = 10.0;
   private static final double шь = 4.0;
   private static final double ши = 6.0;
   private static final double ше = 5.0;
   private static final String шМ = new String("Случайный");
   private static final int шч = -16777216;
   private static final String шп = new String("Клиент");
   private static final double шЫ = 3.0;
   private static final double ш诶 = 3.0;
   private static final double шБ = 3.0;
   private static final float ш西 = 0.004F;
   private static final double шК = 1.6;
   private static final float ш弟 = 255.0F;
   private static final float шО = 0.3F;
   private static final float шВ = 1.0E-5F;
   private static final float шЬ = 5.5F;
   private static final float шУ = 3.0F;
   private static final float шб = 20.0F;
   private static final float шС = 0.012F;
   private static final float шд = 255.0F;
   private static final float шИ = 0.25F;
   private static final float ш9 = 255.0F;
   private static final float шк = 255.0F;
   private static final float ш3 = 0.25F;
   private static final float ш衣 = 5.0F;
   private static final float шХ = 3.0F;
   private static final float ш1 = 10.0F;
   private static final float шн = 0.012F;
   private static final float ш_ = 255.0F;
   private static final float ш0 = 255.0F;
   private static final float шу = 255.0F;
   private static final float шI = 0.3F;
   private static final float шы = 255.0F;
   private static final float шш = 0.1F;
   private static final float шц = 255.0F;
   private static final float цЕ = 0.25F;
   private static final float цЗ = 0.5F;
   private static final float цН = 5.0F;
   private static final float цЩ = 0.004F;
   private static final float ца = 255.0F;
   private static final float цс = 0.5F;
   private static final float цх = 255.0F;
   private static final float ц必 = 0.3F;
   private static final float цП = 255.0F;
   private static final double цф = 1.0E-8;
   private static final double цл = 1.0E-8;
   private static final float цД = 255.0F;
   private static final float цШ = 255.0F;
   private static final float цР = 255.0F;
   private static final float цз = 255.0F;
   private static final float цр = 0.5F;
   private static final float цГ = 0.5F;
   private static final float цт = 255.0F;
   private static final float цА = 255.0F;
   private static final float цг = 255.0F;
   private static final float цЖ = 255.0F;
   private static final String цЭ = new String("Sampler0");
   private static final float цЙ = 765.0F;
   private static final float цФ = 0.5F;
   private static final float цЮ = -2.0F;
   private static final double цъ = 2.0;
   private static final String цЛ = new String("fireFly");
   private static final String цO = new String("fireFly");
   private static final String цТ = new String("Свой");
   private static final String цЧ = new String("dimasik");
   private static final String цв = new String("images/fireflies/firepart.png");
   private static final String цж = new String("dimasik");
   private static final String цщ = new String("images/fireflies/bloom.png");
   private static final Identifier Й = Identifier.fromNamespaceAndPath(цЧ, цв);
   private static final Identifier Ф = Identifier.fromNamespaceAndPath(цж, цщ);

   private static int а(int var0, float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      return ColorUtils.packArgb(
         (int)((float)ColorUtils.red(var0) * var1),
         (int)((float)ColorUtils.green(var0) * var1),
         (int)((float)ColorUtils.blue(var0) * var1),
         (double)ColorUtils.alpha(var0)
      );
   }

   private static float ц(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 < 0.5F ? 2.0F * var0 * var0 : 1.0F - (float)Math.pow((double)(-2.0F * var0 + 2.0F), 2.0) / 2.0F;
   }

   private void х(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (MC.player.tickCount == 1) {
            for (FireFlyModule.FireflyTrail var3 : this.field_39) {
               var3.лю = true;
            }
         }

         long var7 = System.currentTimeMillis();
         int var4 = MC.player.tickCount;
         int var5 = 0;

         for (int var6 = this.field_39.size(); var5 < var6; var5++) {
            this.field_39.get(var5).method_33(var7, var4);
         }

         this.field_39.removeIf(var0 -> var0.лю);
         var5 = Math.round(this.spawnDelaySetting.getValue());
         if (var4 % (var5 + 1) == 0 && this.field_39.size() < 40) {
            int var9 = this.Оа();
            this.field_39.add(new FireFlyModule.FireflyTrail(this, this.ж(10.0, 4.0), var9));
            if (this.field_39.size() < 40) {
               this.field_39.add(new FireFlyModule.FireflyTrail(this, this.ж(6.0, 5.0), var9));
            }
         }
      } else {
         this.field_39.clear();
      }
   }

   private void ф(WorldRenderEvent var1) {
      if (!this.field_39.isEmpty() && MC.player != null) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Camera var3 = MC.gameRenderer.mainCamera();
         Vec3 var4 = var3.position();
         this.Ь(var3.yRot(), var3.xRot());
         long var5 = System.currentTimeMillis();
         Vec3 var7 = MC.player.getEyePosition();
         Matrix4f var8 = var1.getPoseStack().last().pose();
         boolean var9 = this.darkTrailSetting.getValue();
         boolean var10 = this.glowSetting.getValue();
         int var11 = this.field_39.size() > 24 ? 2 : 1;
         BufferBuilder var12 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var13 = 0;

         for (FireFlyModule.FireflyTrail var15 : this.field_39) {
            float var16 = var15.Аъ;
            if (!(var16 < 0.004F)) {
               double var17 = var15.ЕБ.x - var7.x;
               double var19 = var15.ЕБ.y + 1.6 - var7.y;
               double var21 = var15.ЕБ.z - var7.z;
               float var23 = (float)(var17 * var17 + var19 * var19 + var21 * var21);
               float var24 = Mth.sqrt(var23);
               int var25 = var15.АМ;
               if (var25 >= 2) {
                  int var26 = ColorUtils.withOpacity(var15.Ап, (float)ColorUtils.alpha(var15.Ап) / 255.0F * var16);
                  int var27 = var9 ? а(var26, 0.3F) : var26;
                  float var28 = 1.0E-5F + 5.5F * Mth.clamp(1.0F - (var24 - 3.0F) / 20.0F, 0.0F, 1.0F) * 0.012F;

                  for (int var29 = var11; var29 < var25; var29 += var11) {
                     int var30 = var29 - var11;
                     float var31 = (float)var29 / (float)var25;
                     float var32 = ц(var31);
                     int var33 = ColorUtils.withOpacity(var27, (float)ColorUtils.alpha(var27) / 255.0F * var16 * var32);
                     float var34 = в(var33) * 0.25F * var31 * ((float)ColorUtils.alpha(var33) / 255.0F);
                     var33 = ColorUtils.lerpRgbaVector(var33, ColorUtils.withOpacity(-1, (float)ColorUtils.alpha(var33) / 255.0F), var34);
                     var13 += this.ж(
                        var12, var8, var4, var15.Й[var30], var15.Ф[var30], var15.Ю[var30], var15.Й[var29], var15.Ф[var29], var15.Ю[var29], var28, var33
                     );
                  }
               }

               float var44 = (0.25F + 5.0F * Mth.clamp(1.0F - (var24 - 3.0F) / 10.0F, 0.0F, 1.0F)) * 0.012F;

               for (int var46 = 0; var46 < var15.Ач; var46++) {
                  FireFlyModule.FireflyParticle var49 = var15.З[var46];
                  float var52 = (float)var49.method_6c__double(var5);
                  if (!(var52 >= 1.0F)) {
                     int var54 = ColorUtils.lerpRgbaVector(-1, var15.Ап, var52);
                     var54 = ColorUtils.withOpacity(var54, (float)ColorUtils.alpha(var15.Ап) / 255.0F * var16 * (1.0F - var52 * var52 * var52));
                     double var58 = Mth.lerp((double)var2, var49.field_34, var49.й) - var4.x;
                     double var61 = Mth.lerp((double)var2, var49.я, var49.field_42f__double) - var4.y;
                     double var35 = Mth.lerp((double)var2, var49.field_35, var49.Ц) - var4.z;
                     this.ж(var12, var8, var58, var61, var35, var44, var44, var54);
                     var13 += 4;
                  }
               }

               if (var10) {
                  int var47 = ColorUtils.withOpacity(var15.Ап, (float)ColorUtils.alpha(var15.Ап) / 255.0F * var16);
                  float var50 = (float)ColorUtils.alpha(var47) / 255.0F * в(var47) * 0.3F;
                  int var53 = ColorUtils.lerpRgbaVector(var47, ColorUtils.withOpacity(-1, (float)ColorUtils.alpha(var47) / 255.0F), var50);
                  int var56 = а(var53, 0.1F);
                  var56 = ColorUtils.withOpacity(var56, (float)ColorUtils.alpha(var56) / 255.0F * 0.25F);
                  double var59 = Mth.lerp((double)var2, var15.Е诶.x, var15.ЕБ.x) - var4.x;
                  double var62 = Mth.lerp((double)var2, var15.Е诶.y, var15.ЕБ.y) - var4.y;
                  double var63 = Mth.lerp((double)var2, var15.Е诶.z, var15.ЕБ.z) - var4.z;
                  float var37 = 0.5F * var16 * 5.0F;
                  this.ж(var12, var8, var59, var62, var63, var37, var37, var56);
                  var13 += 4;
               }
            }
         }

         this.ж(var12, Ф, var13);
         BufferBuilder var38 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int vertexCount = 0;

         for (FireFlyModule.FireflyTrail var41 : this.field_39) {
            float var18 = var41.Аъ;
            if (!(var18 < 0.004F)) {
               int var42 = ColorUtils.withOpacity(var41.Ап, (float)ColorUtils.alpha(var41.Ап) / 255.0F * var18);
               double var20 = Mth.lerp((double)var2, var41.Е诶.x, var41.ЕБ.x) - var4.x;
               double var22 = Mth.lerp((double)var2, var41.Е诶.y, var41.ЕБ.y) - var4.y;
               double var43 = Mth.lerp((double)var2, var41.Е诶.z, var41.ЕБ.z) - var4.z;
               float var45 = 0.5F * var18;
               float var48 = (float)ColorUtils.alpha(var42) / 255.0F * в(var42) * 0.3F;
               int var51 = ColorUtils.lerpRgbaVector(var42, ColorUtils.withOpacity(-1, (float)ColorUtils.alpha(var42) / 255.0F), var48);
               this.ж(var38, var8, var20, var22, var43, var45, var45, var51);
               vertexCount += 4;
            }
         }

         this.ж(var38, Й, vertexCount);
      }
   }

   private int ж(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, double var4, double var6, double var8, double var10, double var12, double var14, float var16, int var17
   ) {
      double var18 = var10 - var4;
      double var20 = var12 - var6;
      double var22 = var14 - var8;
      if (var18 * var18 + var20 * var20 + var22 * var22 < 1.0E-8) {
         return 0;
      } else {
         double var24 = -var22;
         double var28 = Math.sqrt(var24 * var24 + var18 * var18);
         double var26;
         if (var28 < 1.0E-8) {
            var24 = (double)var16;
            var26 = 0.0;
         } else {
            var24 = var24 / var28 * (double)var16;
            var26 = var18 / var28 * (double)var16;
         }

         float var30 = (float)ColorUtils.red(var17) / 255.0F;
         float var31 = (float)ColorUtils.green(var17) / 255.0F;
         float var32 = (float)ColorUtils.blue(var17) / 255.0F;
         float var33 = (float)ColorUtils.alpha(var17) / 255.0F;
         var1.addVertex(var2, (float)(var4 - var3.x + var24), (float)(var6 - var3.y), (float)(var8 - var3.z + var26))
            .setUv(0.0F, 0.0F)
            .setColor(var30, var31, var32, var33);
         var1.addVertex(var2, (float)(var4 - var3.x - var24), (float)(var6 - var3.y), (float)(var8 - var3.z - var26))
            .setUv(0.0F, 1.0F)
            .setColor(var30, var31, var32, var33);
         var1.addVertex(var2, (float)(var10 - var3.x - var24), (float)(var12 - var3.y), (float)(var14 - var3.z - var26))
            .setUv(1.0F, 1.0F)
            .setColor(var30, var31, var32, var33);
         var1.addVertex(var2, (float)(var10 - var3.x + var24), (float)(var12 - var3.y), (float)(var14 - var3.z + var26))
            .setUv(1.0F, 0.0F)
            .setColor(var30, var31, var32, var33);
         return 4;
      }
   }

   private void ж(BufferBuilder var1, Identifier var2, int var3) {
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
               var5 = RenderSystem.getDevice().createBuffer(() -> цO, 32, var4.vertexBuffer());
               RenderTarget var11 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var13 = MC.getTextureManager().getTexture(var2);
               RenderPass var14 = var12.createRenderPass(
                  () -> цЛ, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setPipeline(this.У);
                  var14.bindTexture(цЭ, var13.getTextureView(), var13.getSampler());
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

   private static float ж(ThreadLocalRandom var0, double var1, double var3) {
      return (float)(var1 + var0.nextDouble() * (var3 - var1));
   }

   private void Ь(float var1, float var2) {
      float var3 = (float)Math.toRadians((double)(-var1));
      float var4 = (float)Math.toRadians((double)var2);
      float var5 = Mth.cos((double)var3);
      float var6 = Mth.sin((double)var3);
      float var7 = Mth.cos((double)var4);
      float var8 = Mth.sin((double)var4);
      this.Щк = var5;
      this.Щ3 = 0.0F;
      this.Щ衣 = -var6;
      this.ЩХ = var8 * var6;
      this.Щ1 = var7;
      this.Щн = var8 * var5;
   }

   private Vec3 ж(double var1, double var3) {
      Vec3 var5 = MC.player.position();
      ThreadLocalRandom var6 = ThreadLocalRandom.current();
      Vec3 var7 = var5.add((double)ж(var6, -var1, var1), (double)ж(var6, -var3 / 3.0, var3), (double)ж(var6, -var1, var1));
      double var8 = var1 / 3.0;

      for (int var10 = 0; var10 < 8; var10++) {
         BlockPos var11 = BlockPos.containing(var7);
         boolean var12 = !MC.level.getBlockState(var11).getCollisionShape(MC.level, var11).isEmpty();
         double var13 = Math.hypot(var7.x - var5.x, var7.z - var5.z);
         if (!var12 && var13 >= var8) {
            break;
         }

         var7 = var5.add((double)ж(var6, -var1, var1), (double)ж(var6, -var3 / 3.0, var3), (double)ж(var6, -var1, var1));
      }

      return var7;
   }

   @Override
   public void onDisable() {
      this.field_39.clear();
   }

   private int Оа() {
      if (this.colorModeSetting.is(шМ)) {
         return Color.getHSBColor(ThreadLocalRandom.current().nextFloat(), 1.0F, 1.0F).getRGB() | 0xFF000000;
      } else {
         return this.colorModeSetting.is(шп) ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue();
      }
   }

   public FireFlyModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.colorModeSetting = new ModeSetting(ш7, new SettingOption(шl), new SettingOption(шо), new SettingOption(шЪ));
      this.colorSetting = new ColorSetting(шй, false, -47616).visibleWhen(() -> this.colorModeSetting.is(цТ));
      this.darkTrailSetting = new BooleanSetting(шЦ, false);
      this.glowSetting = new BooleanSetting(ш4, false);
      this.spawnDelaySetting = new SliderSetting(шя, 3.0F, 1.0F, 10.0F).withStep(1.0F);
      this.field_39 = new ArrayList<>(40);
      this.У = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ш2)
         .withVertexShader(ResourceIdentifiers.core(ш6))
         .withFragmentShader(ResourceIdentifiers.core(ш8))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(шю)
         .build();
      this.playerTickEventListener = this::х;
      this.worldRenderEventListener = this::ф;
      this.addSettings(new Setting[]{this.colorModeSetting, this.colorSetting, this.darkTrailSetting, this.glowSetting, this.spawnDelaySetting});
   }

   private static float в(int var0) {
      return (float)(ColorUtils.red(var0) + ColorUtils.green(var0) + ColorUtils.blue(var0)) / 765.0F;
   }

   private void ж(BufferBuilder var1, Matrix4f var2, double var3, double var5, double var7, float var9, float var10, int var11) {
      float var12 = var9 * 0.5F;
      float var13 = var10 * 0.5F;
      float var14 = (float)ColorUtils.red(var11) / 255.0F;
      float var15 = (float)ColorUtils.green(var11) / 255.0F;
      float var16 = (float)ColorUtils.blue(var11) / 255.0F;
      float var17 = (float)ColorUtils.alpha(var11) / 255.0F;
      float var18 = this.Щк * var12;
      float var19 = this.Щ3 * var12;
      float var20 = this.Щ衣 * var12;
      float var21 = this.ЩХ * var13;
      float var22 = this.Щ1 * var13;
      float var23 = this.Щн * var13;
      float var24 = (float)var3;
      float var25 = (float)var5;
      float var26 = (float)var7;
      var1.addVertex(var2, var24 - var18 - var21, var25 - var19 - var22, var26 - var20 - var23).setUv(0.0F, 0.0F).setColor(var14, var15, var16, var17);
      var1.addVertex(var2, var24 - var18 + var21, var25 - var19 + var22, var26 - var20 + var23).setUv(0.0F, 1.0F).setColor(var14, var15, var16, var17);
      var1.addVertex(var2, var24 + var18 + var21, var25 + var19 + var22, var26 + var20 + var23).setUv(1.0F, 1.0F).setColor(var14, var15, var16, var17);
      var1.addVertex(var2, var24 + var18 - var21, var25 + var19 - var22, var26 + var20 - var23).setUv(1.0F, 0.0F).setColor(var14, var15, var16, var17);
   }

   private static float Т(double var0, double var2) {
      return ж(ThreadLocalRandom.current(), var0, var2);
   }

   private static final class FireflyParticle {
      private double й;
      private double field_42f__double;
      private double Ц;
      private double field_34;
      private double я;
      private double field_35;
      private double э;
      private float Е4;
      private float Ея;
      private float Е5;
      private long field_42f__long;
      private int field_30;
      private static final float БЫ = (float) (Math.PI * 2);
      private static final float Б诶 = -135.0F;
      private static final float ББ = 90.0F;
      private static final double Б西 = 50.0;
      private static final double БК = 1.2;

      private void l(Vec3 var1, long var2, int var4) {
         ThreadLocalRandom var5 = ThreadLocalRandom.current();
         float sx = var5.nextFloat() * (float) (Math.PI * 2);
         float sxx = (float)Math.toRadians((double)(-135.0F + var5.nextFloat() * 90.0F));
         this.Е4 = Mth.sin((double)sx);
         this.Ея = Mth.cos((double)sxx);
         this.Е5 = Mth.cos((double)sx);
         this.field_42f__long = var2;
         this.field_30 = var4;
         this.э = var5.nextDouble() / 50.0;
         this.й = this.field_34 = var1.x;
         this.field_42f__double = this.я = var1.y;
         this.Ц = this.field_35 = var1.z;
      }

      private void В4() {
         this.field_34 = this.й;
         this.я = this.field_42f__double;
         this.field_35 = this.Ц;
         this.й = this.й + (double)this.Е4 * this.э;
         this.field_42f__double = this.field_42f__double + (double)this.Ея * this.э;
         this.Ц = this.Ц + (double)this.Е5 * this.э;
         this.э /= 1.2;
      }

      private boolean method_6c__boolean(long var1) {
         return var1 - this.field_42f__long >= (long)this.field_30;
      }

      private double method_6c__double(long var1) {
         return (double)Mth.clamp((float)(var1 - this.field_42f__long) / (float)this.field_30, 0.0F, 1.0F);
      }
   }

   private final class FireflyTrail {
      private final double[] Й;
      private final double[] Ф;
      private final double[] Ю;
      private final long[] П;
      private int АМ;
      private final FireFlyModule.FireflyParticle[] З;
      private int Ач;
      private Vec3 Е诶;
      private Vec3 ЕБ;
      private final int Ап;
      private float АЭ;
      private float АЙ;
      private float АФ;
      private float АЮ;
      private final long 必С;
      private long 必д;
      private int АЫ;
      private float Аъ;
      private float АЛ;
      private boolean лю;
      private float АO;
      private int А诶;
      private static final double ЯЪ = 360.0;
      private static final double Яй = 0.08;
      private static final double ЯЯ = 0.175;
      private static final double ЯЦ = -0.075;
      private static final double Я4 = 0.1;
      private static final double Яя = 300.5;
      private static final double Я5 = 900.5;
      private static final float Яэ = 5500.0F;
      private static final float Я2 = 0.02F;
      private static final double Я6 = 300.5;
      private static final double Я8 = 900.5;
      private static final double Яю = 360.0;
      private static final float Ям = 0.065F;
      private static final float Яь = 1.005F;
      private static final float Яи = 1.02F;
      private static final float Яе = 0.1F;
      private static final float ЯМ = 0.3F;
      private static final float Яч = 0.003921569F;
      private static final long Яп = 400L;

      private void method_33(long var1, int var3) {
         this.шЩ();
         if (var1 - this.必д >= (long)this.АЫ) {
            this.АЫ = (int)FireFlyModule.Т(300.5, 900.5);
            this.必д = var1;
            this.АЭ = FireFlyModule.Т(0.0, 360.0);
         }

         this.АЙ = Mth.lerp(0.065F, this.АЙ, this.АЭ);
         this.АФ /= 1.005F;
         this.АЮ /= 1.02F;
         float var4 = -Mth.sin((double)((float)Math.toRadians((double)this.АЙ))) * this.АФ;
         float sx = Mth.cos((double)((float)Math.toRadians((double)this.АЙ))) * this.АФ;
         this.Е诶 = this.ЕБ;
         if (--this.А诶 <= 0) {
            this.А诶 = 3;
            if (MinecraftAccess.MC.level != null) {
               float sxx = 0.1F;
               AABB sxxx = new AABB(
                  this.ЕБ.x - (double)(sxx / 2.0F),
                  this.ЕБ.y,
                  this.ЕБ.z - (double)(sxx / 2.0F),
                  this.ЕБ.x + (double)(sxx / 2.0F),
                  this.ЕБ.y + (double)sxx,
                  this.ЕБ.z + (double)(sxx / 2.0F)
               );
               this.АO = MinecraftAccess.MC.level.noCollision(sxxx) ? 1.0F : 0.3F;
            } else {
               this.АO = 1.0F;
            }
         }

         this.ЕБ = this.ЕБ.add((double)(var4 / this.АO), (double)(this.АЮ / this.АO), (double)(sx / this.АO));
         if (this.ь(var1) >= 1.0F) {
            this.АЛ = 0.0F;
            if (this.Аъ < 0.003921569F) {
               this.лю = true;
            }
         }

         this.О(this.ЕБ.x, this.ЕБ.y, this.ЕБ.z, var1 + 400L);
         this.яЮ(var1);
         if ((var3 & 1) == 0) {
            this.method_33(this.ЕБ, var1);
         }

         for (int sxx = 0; sxx < this.Ач; sxx++) {
            this.З[sxx].В4();
         }

         this.яА(var1);
      }

      private void method_33(Vec3 var1, long var2) {
         if (this.Ач >= 6) {
            FireFlyModule.FireflyParticle var4 = this.З[0];
            System.arraycopy(this.З, 1, this.З, 0, 5);
            this.З[5] = var4;
            this.Ач = 5;
         }

         this.З[this.Ач++].l(var1, var2, 450);
      }

      private void яА(long var1) {
         int var3 = 0;

         for (int var4 = 0; var4 < this.Ач; var4++) {
            FireFlyModule.FireflyParticle var5 = this.З[var4];
            if (!var5.method_6c__boolean(var1)) {
               if (var3 != var4) {
                  FireFlyModule.FireflyParticle var6 = this.З[var3];
                  this.З[var3] = var5;
                  this.З[var4] = var6;
               }

               var3++;
            }
         }

         this.Ач = var3;
      }

      private void О(double var1, double var3, double var5, long var7) {
         if (this.АМ == 8) {
            System.arraycopy(this.Й, 1, this.Й, 0, 7);
            System.arraycopy(this.Ф, 1, this.Ф, 0, 7);
            System.arraycopy(this.Ю, 1, this.Ю, 0, 7);
            System.arraycopy(this.П, 1, this.П, 0, 7);
            this.АМ = 7;
         }

         this.Й[this.АМ] = var1;
         this.Ф[this.АМ] = var3;
         this.Ю[this.АМ] = var5;
         this.П[this.АМ] = var7;
         this.АМ++;
      }

      private FireflyTrail(FireFlyModule var1, Vec3 var2, int var3) {
         Objects.requireNonNull(var1);
         Objects.requireNonNull(FireFlyModule.this);
         super();
         this.Й = new double[8];
         this.Ф = new double[8];
         this.Ю = new double[8];
         this.П = new long[8];
         this.З = new FireFlyModule.FireflyParticle[6];
         this.АЭ = FireFlyModule.Т(0.0, 360.0);
         this.АЙ = this.АЭ;
         this.АФ = FireFlyModule.Т(0.08, 0.175);
         this.АЮ = FireFlyModule.Т(-0.075, 0.1);
         this.必С = System.currentTimeMillis();
         this.必д = this.必С;
         this.АЫ = (int)FireFlyModule.Т(300.5, 900.5);
         this.Аъ = 0.0F;
         this.АЛ = 1.0F;
         this.АO = 1.0F;
         this.ЕБ = var2;
         this.Е诶 = var2;
         this.Ап = var3;

         for (int var4 = 0; var4 < 6; var4++) {
            this.З[var4] = new FireFlyModule.FireflyParticle();
         }
      }

      private float ь(long var1) {
         return Mth.clamp((float)(var1 - this.必С) / 5500.0F, 0.0F, 1.0F);
      }

      private void яЮ(long var1) {
         int var3 = 0;

         for (int var4 = 0; var4 < this.АМ; var4++) {
            if (this.П[var4] > var1) {
               if (var3 != var4) {
                  this.Й[var3] = this.Й[var4];
                  this.Ф[var3] = this.Ф[var4];
                  this.Ю[var3] = this.Ю[var4];
                  this.П[var3] = this.П[var4];
               }

               var3++;
            }
         }

         this.АМ = var3;
      }

      private void шЩ() {
         float var1 = 0.02F;
         if (this.Аъ < this.АЛ) {
            this.Аъ = Math.min(this.АЛ, this.Аъ + var1);
         } else if (this.Аъ > this.АЛ) {
            this.Аъ = Math.max(this.АЛ, this.Аъ - var1);
         }
      }
   }
}
