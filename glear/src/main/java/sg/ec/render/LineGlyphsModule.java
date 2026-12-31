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
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class LineGlyphsModule extends Module {
   private static final String MODULE_NAME = new String("LineGlyphs");
   private static final float Гт = 0.02F;
   private final SliderSetting lineCountSetting;
   private final BooleanSetting slowSpeedSetting;
   private final BooleanSetting dashedLinesSetting;
   private final SliderSetting dashStepSetting;
   private final Random Г;
   private final List<LineGlyphsModule.GlyphPath> На;
   private final List<LineGlyphsModule.GlyphPath> Нс;
   private final List<LineGlyphsModule.GlyphParticle> Нх;
   private int ГГ;
   private final RenderPipeline ЗВ;
   private final RenderPipeline ЗЬ;
   private final LineGlyphsModule.PassParameters[] field_417__LineGlyphsModule_XDuAy0KR2HAeMC59_1ewa69yArray1;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_DESCRIPTION = new String("Неоновые ломаные линии вокруг игрока");
   private static final String а5л = new String("Количество Линий");
   private static final String а5р = new String("Медленная Скорость");
   private static final float а5Д = 70.0F;
   private static final float а5Ш = 5.0F;
   private static final float а5Р = 200.0F;
   private static final float а5з = 5.0F;
   private static final String а5Г = new String("Пунктирные Линии");
   private static final String а5т = new String("Шаг Пунктира");
   private static final String а5Ф = new String("dimasik/line_glyphs_glow");
   private static final float а5А = 3.0F;
   private static final float а5г = 0.5F;
   private static final float а5Ж = 20.0F;
   private static final float а5Э = 0.5F;
   private static final long а5Й = 93882L;
   private static final String а5Ю = new String("target_esp_crystal");
   private static final String а5ъ = new String("target_esp_crystal");
   private static final String а5Л = new String("dimasik/line_glyphs_core");
   private static final String а5O = new String("target_esp_crystal");
   private static final String а5Т = new String("target_esp_crystal");
   private static final String а5В = new String("lineGlyphs");
   private static final float а5Ч = 4.0F;
   private static final float а5в = 0.08F;
   private static final float а5ж = 2.5F;
   private static final float а5щ = 0.15F;
   private static final float а57 = 1.5F;
   private static final float а5l = 0.25F;
   private static final float а5о = 0.01F;
   private static final float а5Ъ = 0.04F;
   private static final float а5й = 0.08F;
   private static final float а5Я = 0.85F;
   private static final float а5Ц = 0.01F;
   private static final float а54 = 0.25F;
   private static final float а5я = 1.75F;
   private static final float а55 = 0.018F;
   private static final float а5э = 0.01F;
   private static final float а52 = 0.25F;
   private static final float а56 = 1.75F;
   private static final float а58 = 255.0F;
   private static final double а5ю = 1.0E-4;
   private static final float а5м = -135.0F;
   private static final float а5ь = 135.0F;
   private static final float а5и = 0.02F;
   private static final float а5е = 0.5F;
   private static final double а5М = 1.0E-10;
   private static final double а5ч = 0.5;
   private static final double а5п = 0.5;
   private static final double а5Ы = 0.5;
   private static final double а5诶 = 1.0E-8;
   private static final double а5Б = 1.0E-8;
   private static final float а5西 = 255.0F;
   private static final float а5К = 255.0F;
   private static final float а5弟 = 255.0F;
   private static final float а5О = 255.0F;
   private static final String а5Ь = new String("lineGlyphsVertices");
   private static final Vec3i[] field_417__Vec3i_1ymnzhqArray1 = new Vec3i[]{
      new Vec3i(1, 0, 0), new Vec3i(-1, 0, 0), new Vec3i(0, 1, 0), new Vec3i(0, -1, 0), new Vec3i(0, 0, 1), new Vec3i(0, 0, -1)
   };

   private void method_34_42e() {
      if (MC.player == null || MC.level == null) {
         this.На.clear();
         this.ГГ = -1;
      } else if (MC.player.tickCount != this.ГГ) {
         this.ГГ = MC.player.tickCount;
         this.method_34_8bf6();
         this.method_34_410();
      }
   }

   private void method_39_411(PlayerTickEvent var1) {
      this.method_34_42e();
   }

   private void method_39(List<LineGlyphsModule.GlyphParticle> var1, Vec3 var2, Vec3 var3, int var4, float var5, float var6) {
      double var7 = var3.x - var2.x;
      double var9 = var3.y - var2.y;
      double var11 = var3.z - var2.z;
      double var13 = Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
      if (!(var13 < 1.0E-4)) {
         double var15 = var7 / var13;
         double var17 = var9 / var13;
         double var19 = var11 / var13;
         double var21 = 0.0;

         for (boolean var23 = true; var21 < var13; var23 = !var23) {
            double var24 = var23 ? (double)var5 : (double)var6;
            double var26 = Math.min(var13, var21 + var24);
            if (var23) {
               var1.add(new LineGlyphsModule.GlyphParticle(var2.x + var15 * var21, var2.y + var17 * var21, var2.z + var19 * var21, var4));
               var1.add(new LineGlyphsModule.GlyphParticle(var2.x + var15 * var26, var2.y + var17 * var26, var2.z + var19 * var26, var4));
            }

            var21 = var26;
         }
      }
   }

   private float method_39(int var1, int var2, float var3) {
      if (var1 <= 0) {
         return 1.0F;
      } else {
         float var4 = 1.0F - ((float)var2 - var3) / (float)var1;
         return Mth.clamp(var4, 0.0F, 1.0F);
      }
   }

   private void method_39(List<LineGlyphsModule.GlyphParticle> var1, Matrix4f var2, Vec3 var3, float var4, RenderPipeline var5) {
      if (var1.size() >= 2) {
         float var6 = 0.02F * var4 * 0.5F;
         BufferBuilder var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var8 = 0;

         for (int segmentStart = 0; segmentStart + 1 < var1.size(); segmentStart += 2) {
            var8 += this.method_39(var7, var2, var3, var1.get(segmentStart), var1.get(segmentStart + 1), var6);
         }

         this.Н(var7, var8, var5);
      }
   }

   private Vec3i method_39__Vec3i_1ymnzhq() {
      Vec3 var1 = this.method_448__Vec3_1tpvibv();

      for (int var2 = 0; var2 < 16; var2++) {
         int var3 = this.Ж(6, 25);
         float var4 = MC.player != null ? MC.player.getYRot() : 0.0F;
         float var5 = var4 + this.method_35__float(-135.0F, 135.0F);
         float var6 = (float)Math.toRadians((double)var5);
         int var7 = (int)(-(Mth.sin((double)var6) * (float)var3));
         int var8 = this.Ж(0, 13);
         int var9 = (int)(Mth.cos((double)var6) * (float)var3);
         Vec3i var10 = new Vec3i((int)Math.floor(var1.x) + var7, (int)Math.floor(var1.y) + var8, (int)Math.floor(var1.z) + var9);
         if (this.method_39__boolean(var10)) {
            return var10;
         }
      }

      return new Vec3i((int)Math.floor(var1.x), (int)Math.floor(var1.y), (int)Math.floor(var1.z));
   }

   private void method_34_410() {
      int var1 = this.гч();

      int var2;
      for (var2 = this.гО(); var2 < var1; var2++) {
         this.На.add(new LineGlyphsModule.GlyphPath(this.method_39__Vec3i_1ymnzhq(), this.Ж(7, 13)));
      }

      if (var2 > var1) {
         for (LineGlyphsModule.GlyphPath var4 : this.На) {
            if (var2 <= var1) {
               break;
            }

            if (!var4.еш()) {
               var4.п1();
               var2--;
            }
         }
      }
   }

   private Vec3 method_448__Vec3_1tpvibv() {
      Camera var1 = MC.gameRenderer.mainCamera();
      return var1 != null ? var1.position() : MC.player.position();
   }

   private float method_35__float(float var1, float var2) {
      return var2 <= var1 ? var1 : var1 + this.Г.nextFloat() * (var2 - var1);
   }

   @Override
   public void onDisable() {
      this.На.clear();
      this.Нс.clear();
      this.Нх.clear();
   }

   private static double Ж(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private void яБ(WorldRenderEvent var1) {
      this.Нс.clear();
      this.Нх.clear();
      if (MC.player != null && MC.level != null) {
         this.method_34_42e();
         float var2 = var1.getPartialTick();

         for (LineGlyphsModule.GlyphPath var4 : this.На) {
            if (var4.ъЮ() > 0.01F && var4.кР() >= 2) {
               var4.method_33_443(var2);
               this.Нс.add(var4);
            }
         }

         if (!this.Нс.isEmpty()) {
            Matrix4f var13 = var1.getPoseStack().last().pose();
            Vec3 var14 = var1.getCameraPosition();

            try {
               for (LineGlyphsModule.PassParameters var8 : this.field_417__LineGlyphsModule_XDuAy0KR2HAeMC59_1ewa69yArray1) {
                  List var9 = this.method_39(this.Нс, var8.widthMul, var8.alphaMul);
                  this.method_39(var9, var13, var14, var8.widthMul, var8.pipeline);
               }
            } finally {
               this.Нс.clear();
               this.Нх.clear();
            }
         }
      }
   }

   private int Ж(int var1, int var2) {
      return var2 <= var1 ? var1 : this.Г.nextInt(var2 - var1) + var1;
   }

   private boolean method_39__boolean(Vec3i var1) {
      if (MC.level == null) {
         return true;
      } else {
         BlockPos var2 = new BlockPos(var1.getX(), var1.getY(), var1.getZ());
         BlockState var3 = MC.level.getBlockState(var2);
         if (var3.isAir()) {
            return true;
         } else {
            return !var3.getFluidState().isEmpty() ? false : var3.getCollisionShape(MC.level, var2).isEmpty();
         }
      }
   }

   @Override
   public void onEnable() {
      this.На.clear();
      this.Нс.clear();
      this.Нх.clear();
      this.ГГ = -1;
   }

   private void method_34_8bf6() {
      Iterator var1 = this.На.iterator();

      while (var1.hasNext()) {
         LineGlyphsModule.GlyphPath var2 = (LineGlyphsModule.GlyphPath)var1.next();
         var2.пГ();
         if (var2.еР()) {
            var1.remove();
         }
      }
   }

   private List<LineGlyphsModule.GlyphParticle> method_39(List<LineGlyphsModule.GlyphPath> var1, float var2, float var3) {
      boolean var4 = this.dashedLinesSetting.getValue();
      float var5 = Math.max(0.04F, this.dashStepSetting.getValue() * 0.08F);
      float var6 = var5 * 0.85F;
      List var7 = this.Нх;
      var7.clear();

      for (LineGlyphsModule.GlyphPath var9 : var1) {
         float var10 = var9.ъЮ() * var3;
         if (!(var10 <= 0.01F)) {
            List var11 = var9.Зl;
            int var12 = var11.size();
            if (var12 >= 2) {
               for (int var13 = 0; var13 < var12 - 1; var13++) {
                  Vec3 var14 = (Vec3)var11.get(var13);
                  Vec3 var15 = (Vec3)var11.get(var13 + 1);
                  float var16 = var10 * (0.25F + (float)var13 / (float)var12 / 1.75F);
                  int var17 = this.ф(var16);
                  if (var4) {
                     this.method_39(var7, var14, var15, var17, var5, var6);
                  } else {
                     this.method_39(var7, var14, var15, var17);
                  }
               }
            }
         }
      }

      float var18 = 0.018F * var2;

      for (LineGlyphsModule.GlyphPath var20 : var1) {
         float var21 = var20.ъЮ() * var3;
         if (!(var21 <= 0.01F)) {
            List var22 = var20.Зl;
            int var23 = var22.size();
            if (var23 >= 2) {
               for (int var24 = 0; var24 < var23; var24++) {
                  Vec3 var25 = (Vec3)var22.get(var24);
                  float var26 = var21 * (0.25F + (float)var24 / (float)var23 / 1.75F);
                  int var27 = this.ф(var26);
                  this.method_39(var7, var25, var27, var18);
               }
            }
         }
      }

      return var7;
   }

   private int method_39(BufferBuilder var1, Matrix4f var2, Vec3 var3, LineGlyphsModule.GlyphParticle var4, LineGlyphsModule.GlyphParticle var5, float var6) {
      double var7 = var4.Зж - var3.x;
      double var9 = var4.Зщ - var3.y;
      double var11 = var4.З7 - var3.z;
      double var13 = var5.Зж - var3.x;
      double var15 = var5.Зщ - var3.y;
      double var17 = var5.З7 - var3.z;
      double var19 = var13 - var7;
      double var21 = var15 - var9;
      double var23 = var17 - var11;
      double var25 = var19 * var19 + var21 * var21 + var23 * var23;
      if (var25 < 1.0E-10) {
         return 0;
      } else {
         double var27 = (var7 + var13) * 0.5;
         double var29 = (var9 + var15) * 0.5;
         double var31 = (var11 + var17) * 0.5;
         double var33 = var21 * var31 - var23 * var29;
         double var35 = var23 * var27 - var19 * var31;
         double var37 = var19 * var29 - var21 * var27;
         double var39 = Math.sqrt(var33 * var33 + var35 * var35 + var37 * var37);
         if (var39 < 1.0E-8) {
            var33 = -var23;
            var35 = 0.0;
            var37 = var19;
            var39 = Math.sqrt(var33 * var33 + var19 * var19);
            if (var39 < 1.0E-8) {
               var33 = (double)var6;
               var35 = 0.0;
               var37 = 0.0;
               var39 = (double)var6;
            }
         }

         float var41 = (float)((double)var6 / var39);
         float var42 = (float)(var33 * (double)var41);
         float var43 = (float)(var35 * (double)var41);
         float var44 = (float)(var37 * (double)var41);
         float var45 = (float)var4.аЖ / 255.0F;
         float var46 = (float)var4.аЭ / 255.0F;
         float var47 = (float)var4.аЙ / 255.0F;
         float var48 = (float)var4.аФ / 255.0F;
         var1.addVertex(var2, (float)var7 - var42, (float)var9 - var43, (float)var11 - var44).setUv(0.0F, 0.0F).setColor(var45, var46, var47, var48);
         var1.addVertex(var2, (float)var7 + var42, (float)var9 + var43, (float)var11 + var44).setUv(1.0F, 0.0F).setColor(var45, var46, var47, var48);
         var1.addVertex(var2, (float)var13 + var42, (float)var15 + var43, (float)var17 + var44).setUv(1.0F, 1.0F).setColor(var45, var46, var47, var48);
         var1.addVertex(var2, (float)var13 - var42, (float)var15 - var43, (float)var17 - var44).setUv(0.0F, 1.0F).setColor(var45, var46, var47, var48);
         return 4;
      }
   }

   public LineGlyphsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.lineCountSetting = new SliderSetting(а5л, 70.0F, 5.0F, 200.0F).withStep(5.0F);
      this.slowSpeedSetting = new BooleanSetting(а5р, false);
      this.dashedLinesSetting = new BooleanSetting(а5Г, false);
      this.dashStepSetting = new SliderSetting(а5т, 3.0F, 0.5F, 20.0F).withStep(0.5F).visibleWhen(() -> this.dashedLinesSetting.getValue());
      this.Г = new Random(93882L);
      this.На = new ArrayList<>();
      this.Нс = new ArrayList<>();
      this.Нх = new ArrayList<>();
      this.ГГ = -1;
      this.ЗВ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(а5Ф)
         .withVertexShader(ResourceIdentifiers.core(а5Ю))
         .withFragmentShader(ResourceIdentifiers.core(а5ъ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.ЗЬ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(а5Л)
         .withVertexShader(ResourceIdentifiers.core(а5O))
         .withFragmentShader(ResourceIdentifiers.core(а5Т))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.field_417__LineGlyphsModule_XDuAy0KR2HAeMC59_1ewa69yArray1 = new LineGlyphsModule.PassParameters[]{
         new LineGlyphsModule.PassParameters(4.0F, 0.08F, this.ЗВ),
         new LineGlyphsModule.PassParameters(2.5F, 0.15F, this.ЗВ),
         new LineGlyphsModule.PassParameters(1.5F, 0.25F, this.ЗВ),
         new LineGlyphsModule.PassParameters(1.0F, 1.0F, this.ЗЬ)
      };
      this.playerTickEventListener = this::method_39_411;
      this.worldRenderEventListener = this::яБ;
      this.addSettings(new Setting[]{this.lineCountSetting, this.slowSpeedSetting, this.dashedLinesSetting, this.dashStepSetting});
   }

   private void method_39(List<LineGlyphsModule.GlyphParticle> var1, Vec3 var2, int var3, float var4) {
      var1.add(new LineGlyphsModule.GlyphParticle(var2.x - (double)var4, var2.y, var2.z, var3));
      var1.add(new LineGlyphsModule.GlyphParticle(var2.x + (double)var4, var2.y, var2.z, var3));
      var1.add(new LineGlyphsModule.GlyphParticle(var2.x, var2.y - (double)var4, var2.z, var3));
      var1.add(new LineGlyphsModule.GlyphParticle(var2.x, var2.y + (double)var4, var2.z, var3));
      var1.add(new LineGlyphsModule.GlyphParticle(var2.x, var2.y, var2.z - (double)var4, var3));
      var1.add(new LineGlyphsModule.GlyphParticle(var2.x, var2.y, var2.z + (double)var4, var3));
   }

   private int ф(float var1) {
      int var2 = ThemeEditor.Я(ThemeColorRole.MAIN);
      float var3 = Mth.clamp(var1, 0.0F, 1.0F);
      int var4 = var2 >> 16 & 0xFF;
      int var5 = var2 >> 8 & 0xFF;
      int var6 = var2 & 0xFF;
      int var7 = (int)(var3 * 255.0F);
      return var7 << 24 | var4 << 16 | var5 << 8 | var6;
   }

   private void Н(BufferBuilder var1, int var2, RenderPipeline var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var2 == 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> а5Ь, 32, var4.vertexBuffer());
               RenderTarget var11 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var13 = var12.createRenderPass(
                  () -> а5В, var11.getColorTextureView(), Optional.empty(), var11.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var13);
                  var13.setPipeline(var3);
                  var13.setVertexBuffer(0, var5.slice());
                  var13.setIndexBuffer(var9, var10);
                  var13.drawIndexed(var7, 1, 0, 0, 0);
               } catch (Throwable var21) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var13 != null) {
                  var13.close();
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

   private Vec3i method_39__Vec3i_1ymnzhq(Vec3i var1) {
      for (int var2 = 0; var2 < 12; var2++) {
         Vec3i var3 = this.method_433__Vec3i_1ymnzhq();
         int var4 = var3.getX() * var1.getX() + var3.getY() * var1.getY() + var3.getZ() * var1.getZ();
         if (var4 == 0) {
            return var3;
         }
      }

      return this.method_433__Vec3i_1ymnzhq();
   }

   private int гч() {
      return Math.max(1, Math.round(this.lineCountSetting.getValue()));
   }

   private void method_39(List<LineGlyphsModule.GlyphParticle> var1, Vec3 var2, Vec3 var3, int var4) {
      var1.add(new LineGlyphsModule.GlyphParticle(var2.x, var2.y, var2.z, var4));
      var1.add(new LineGlyphsModule.GlyphParticle(var3.x, var3.y, var3.z, var4));
   }

   private Vec3i method_433__Vec3i_1ymnzhq() {
      return field_417__Vec3i_1ymnzhqArray1[this.Г.nextInt(field_417__Vec3i_1ymnzhqArray1.length)];
   }

   private int гО() {
      int var1 = 0;

      for (LineGlyphsModule.GlyphPath var3 : this.На) {
         if (!var3.еш()) {
            var1++;
         }
      }

      return var1;
   }

   private static class GlyphParticle {
      final double Зж;
      final double Зщ;
      final double З7;
      final int аЖ;
      final int аЭ;
      final int аЙ;
      final int аФ;

      GlyphParticle(double var1, double var3, double var5, int var7) {
         this.Зж = var1;
         this.Зщ = var3;
         this.З7 = var5;
         this.аФ = var7 >> 24 & 0xFF;
         this.аЖ = var7 >> 16 & 0xFF;
         this.аЭ = var7 >> 8 & 0xFF;
         this.аЙ = var7 & 0xFF;
      }
   }

   private class GlyphPath {
      private final List<Vec3i> З7;
      private final List<Vec3> Зl;
      private Vec3i З;
      private int ШС;
      private int Шд;
      private int ШИ;
      private boolean 必Й;
      private final long сэ;
      private long с2;
      private static final double Щть = 0.5;
      private static final double Щти = 0.5;
      private static final double Щте = 0.5;
      private static final double ЩтМ = 0.5;
      private static final double Щтч = 0.5;
      private static final double Щтп = 0.5;
      private static final float ЩтЫ = 0.33F;
      private static final float Щт诶 = 400.0F;
      private static final float ЩтБ = 600.0F;
      private static final float Щт西 = 0.03F;

      void п1() {
         if (!this.必Й) {
            this.必Й = true;
            this.с2 = System.currentTimeMillis();
         }
      }

      boolean еР() {
         return this.必Й && this.ъЮ() <= 0.03F;
      }

      boolean еш() {
         return this.必Й;
      }

      void method_33_443(float var1) {
         this.Зl.clear();
         float var2 = LineGlyphsModule.this.method_39(this.Шд, this.ШС, var1);

         for (int var3 = 0; var3 < this.З7.size(); var3++) {
            Vec3i var4 = this.З7.get(var3);
            double var5 = (double)var4.getX() + 0.5;
            double var7 = (double)var4.getY() + 0.5;
            double var9 = (double)var4.getZ() + 0.5;
            if (this.З7.size() >= 2 && var3 == this.З7.size() - 1) {
               Vec3i var11 = this.З7.get(this.З7.size() - 2);
               var5 = LineGlyphsModule.Ж((double)var11.getX() + 0.5, var5, (double)var2);
               var7 = LineGlyphsModule.Ж((double)var11.getY() + 0.5, var7, (double)var2);
               var9 = LineGlyphsModule.Ж((double)var11.getZ() + 0.5, var9, (double)var2);
            }

            this.Зl.add(new Vec3(var5, var7, var9));
         }
      }

      GlyphPath(Vec3i var2, int var3) {
         Objects.requireNonNull(LineGlyphsModule.this);
         super();
         this.З7 = new ArrayList<>();
         this.Зl = new ArrayList<>();
         this.сэ = System.currentTimeMillis();
         this.З7.add(var2);
         this.З = LineGlyphsModule.this.method_433__Vec3i_1ymnzhq();
         this.ШИ = var3;
         this.пГ();
      }

      void пГ() {
         if (!this.必Й) {
            if (this.ШИ <= 0) {
               this.п1();
            } else if (this.ШС > 0) {
               this.ШС = this.ШС - (LineGlyphsModule.this.slowSpeedSetting.getValue() ? 1 : 2);
               if (this.ШС < 0) {
                  this.ШС = 0;
               }
            } else {
               Vec3i var1 = this.З7.get(this.З7.size() - 1);
               boolean var2 = false;

               for (int var3 = 0; var3 < 8; var3++) {
                  Vec3i var4 = LineGlyphsModule.this.method_39__Vec3i_1ymnzhq(this.З);
                  int var5 = LineGlyphsModule.this.Ж(1, 4);
                  Vec3i var6 = new Vec3i(var1.getX() + var4.getX() * var5, var1.getY() + var4.getY() * var5, var1.getZ() + var4.getZ() * var5);
                  if (LineGlyphsModule.this.method_39__boolean(var6)) {
                     this.З = var4;
                     this.Шд = var5;
                     this.ШС = var5;
                     this.З7.add(var6);
                     this.ШИ--;
                     var2 = true;
                     break;
                  }
               }

               if (!var2) {
                  this.п1();
               }
            }
         }
      }

      float ъЮ() {
         float var1 = LineGlyphsModule.this.slowSpeedSetting.getValue() ? 0.33F : 1.0F;
         if (this.必Й) {
            long var4 = System.currentTimeMillis() - this.с2;
            return Math.max(0.0F, 1.0F - (float)var4 * var1 / 400.0F);
         } else {
            long var2 = System.currentTimeMillis() - this.сэ;
            return Math.min(1.0F, (float)var2 * var1 / 600.0F);
         }
      }

      int кР() {
         return this.З7.size();
      }
   }

   private static record PassParameters(float widthMul, float alphaMul, RenderPipeline pipeline) {
   }
}
