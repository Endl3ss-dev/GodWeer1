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
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public class CubesModule extends Module {
   private static final float сь = 12.0F;
   private static final float си = 0.0F;
   private static final float се = 0.0F;
   private static final float сМ = 0.0F;
   private static final float сч = 0.0F;
   private static final long НД = 0L;
   private final ModeSetting animationSetting;
   private final ModeSetting shapeSetting;
   private final SliderSetting countSetting;
   private final SliderSetting sizeSetting;
   private final SliderSetting speedSetting;
   private final List<CubesModule.ParticleState> Ез;
   private final List<CubesModule.ParticleState> Ер;
   private final Random П;
   private boolean Щг;
   private float сп;
   private float сЫ;
   private float с诶;
   private int сы;
   private int сш;
   private ClientLevel г;
   private final GpuBuffer[] а;
   private final long[] field_41d__longArray1;
   private float сБ;
   private float[] field_42f__floatArray1;
   private float[] field_426__floatArray1;
   private final RenderPipeline Ео;
   private final RenderPipeline ЕЪ;
   private final RenderPipeline Ей;
   private final RenderPipeline ЕЯ;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private static final String MODULE_NAME = new String("Cubes");
   private static final String MODULE_DESCRIPTION = new String("Парящие кубы и треугольники вокруг игрока");
   private static final String Щлт = new String("Анимация");
   private static final String ЩлА = new String("Разлет");
   private static final String Щлг = new String("Падение");
   private static final String ЩлЖ = new String("Форма");
   private static final String ЩлЭ = new String("Кубы");
   private static final String ЩлЙ = new String("Треугольники");
   private static final String ЩлФ = new String("Количество");
   private static final float ЩлЮ = 30.0F;
   private static final float Щлъ = 5.0F;
   private static final float ЩлЛ = 1000.0F;
   private static final String ЩлO = new String("Размер");
   private static final float ЩлТ = 0.1F;
   private static final float ЩлЧ = 3.0F;
   private static final float Щлв = 0.1F;
   private static final String Щлж = new String("Скорость");
   private static final float Щлщ = 0.1F;
   private static final float Щл7 = 5.0F;
   private static final float Щлl = 0.1F;
   private static final int Щло = Integer.MIN_VALUE;
   private static final String ЩлЪ = new String("dimasik/cubes_glow");
   private static final String Щлй = new String("dead_chams");
   private static final String ЩлЯ = new String("dead_chams");
   private static final String ЩлЦ = new String("Sampler0");
   private static final String Щл4 = new String("dimasik/cubes_faces");
   private static final String Щля = new String("target_esp_crystal");
   private static final String Щл5 = new String("target_esp_crystal");
   private static final String Щлэ = new String("dimasik/cubes_triangle_faces");
   private static final String Щл2 = new String("target_esp_crystal");
   private static final String Щл6 = new String("target_esp_crystal");
   private static final String Щл8 = new String("dimasik/cubes_edges");
   private static final String Щлю = new String("target_esp_crystal");
   private static final String Щлм = new String("cubes_edges");
   private static final double Щль = Double.MAX_VALUE;
   private static final double Щли = 128.0;
   private static final double Щле = 1.32;
   private static final double ЩлМ = 0.08;
   private static final double Щлч = 0.02;
   private static final float Щлп = 0.25F;
   private static final float ЩлЫ = 12.0F;
   private static final String Щл诶 = new String("Падение");
   private static final double ЩлБ = 6.25;
   private static final float Щл西 = 0.06F;
   private static final double ЩлК = 0.0024F;
   private static final float Щл弟 = 0.8F;
   private static final double ЩлО = 0.002F;
   private static final float ЩлВ = 8.0E-5F;
   private static final float ЩлЬ = -0.032F;
   private static final float ЩлУ = 0.2F;
   private static final float Щлб = 0.2F;
   private static final float ЩлС = 0.2F;
   private static final float Щлд = 0.995F;
   private static final float ЩлИ = 0.995F;
   private static final float Щл9 = 0.995F;
   private static final double Щлк = 2.5;
   private static final float Щл3 = 0.18F;
   private static final float Щл衣 = 1.7F;
   private static final float ЩлХ = 255.0F;
   private static final float Щл1 = 255.0F;
   private static final float Щлн = 255.0F;
   private static final double Щл_ = 900.0;
   private static final double Щл0 = -1.0;
   private static final float Щлу = 0.001F;
   private static final String ЩлI = new String("Кубы");
   private static final float Щлы = 0.5F;
   private static final String Щлш = new String("cubesGlow");
   private static final float Щлц = 20.0F;
   private static final float ЩДЕ = 0.4F;
   private static final float ЩДЗ = 0.001F;
   private static final String ЩДН = new String("cubesFaces");
   private static final float ЩДЩ = 0.4F;
   private static final float ЩДа = 0.001F;
   private static final String ЩДс = new String("cubesTriangleFaces");
   private static final float ЩДх = 0.0025F;
   private static final float ЩД必 = 0.866F;
   private static final float ЩДП = 0.5F;
   private static final float ЩДф = 0.5F;
   private static final float ЩДл = 0.5F;
   private static final float ЩДД = 0.5F;
   private static final String ЩДШ = new String("cubesEdges");
   private static final String ЩДР = new String("cubesTriangleEdges");
   private static final float ЩДз = 1.5F;
   private static final float ЩДр = 1.5F;
   private static final float ЩДГ = 1.5F;
   private static final float ЩДт = 1.5F;
   private static final float ЩДА = 1.5F;
   private static final float ЩДг = 1.5F;
   private static final float ЩДЖ = 0.3F;
   private static final float ЩДЭ = 0.25F;
   private static final float ЩДЙ = 0.866F;
   private static final float ЩДФ = 0.001F;
   private static final float ЩДЮ = 12.0F;
   private static final String ЩДъ = new String("Падение");
   private static final double ЩДЛ = 2.0;
   private static final double ЩДO = 4.0;
   private static final double ЩДТ = 0.55;
   private static final double ЩДЧ = 2.0;
   private static final double ЩДв = 0.8;
   private static final double ЩДж = 2.0;
   private static final float ЩДщ = 0.5F;
   private static final float ЩД7 = 0.008F;
   private static final float ЩДl = -0.012F;
   private static final float ЩДо = 0.012F;
   private static final float ЩДЪ = 0.5F;
   private static final float ЩДй = 0.008F;
   private static final float ЩДЯ = 360.0F;
   private static final float ЩДЦ = 0.01F;
   private static final float ЩД4 = 0.02F;
   private static final float ЩДя = 0.5F;
   private static final float ЩД5 = 0.01F;
   private static final float ЩДэ = 360.0F;
   private static final float ЩД2 = 360.0F;
   private static final float ЩД6 = 360.0F;
   private static final float ЩД8 = 0.5F;
   private static final float ЩДю = 1.5F;
   private static final float ЩДм = 0.5F;
   private static final float ЩДь = 1.5F;
   private static final float ЩДи = 0.5F;
   private static final float ЩДе = 1.5F;
   private static final double ЩДМ = Math.PI;
   private static final double ЩДч = 2.0;
   private static final float ЩДп = 10.0F;
   private static final String ЩДЫ = new String("Sampler0");
   private static final long ЩД诶 = 65536L;
   private static final String ЩДБ = new String("dimasik");
   private static final String ЩД西 = new String("images/fireflies/bloom.png");
   private static final float ЩДК = 10.0F;
   private static final float ЩД弟 = 6.0F;
   private static final float ЩДО = 3.5F;
   private static final float ЩДВ = 0.06F;
   private static final float ЩДЬ = 0.14F;
   private static final float ЩДУ = 0.25F;
   private static final Identifier field_42f__Identifier_1cexznr = Identifier.fromNamespaceAndPath(ЩДБ, ЩД西);
   private static final byte[][] field_41d__byteArray2 = new byte[][]{
      {-1, -1, -1, 1, -1, -1},
      {1, -1, -1, 1, -1, 1},
      {1, -1, 1, -1, -1, 1},
      {-1, -1, 1, -1, -1, -1},
      {-1, 1, -1, 1, 1, -1},
      {1, 1, -1, 1, 1, 1},
      {1, 1, 1, -1, 1, 1},
      {-1, 1, 1, -1, 1, -1},
      {-1, -1, -1, -1, 1, -1},
      {1, -1, -1, 1, 1, -1},
      {1, -1, 1, 1, 1, 1},
      {-1, -1, 1, -1, 1, 1}
   };
   private static final byte[][] Щ = new byte[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}, {1, 2}, {2, 3}, {3, 4}, {4, 1}};
   private static final float[] Ъ = new float[]{10.0F, 6.0F, 3.5F};
   private static final float[] й = new float[]{0.06F, 0.14F, 0.25F};

   private int method_37(BufferBuilder var1, Matrix4f var2, float var3, float var4) {
      float var5 = Math.min(1.0F, this.сп * 1.5F);
      float sx = Math.min(1.0F, this.сЫ * 1.5F);
      float sxx = Math.min(1.0F, this.с诶 * 1.5F);
      this.па(var3);
      return this.method_5f(var1, var2, this.field_426__floatArray1, var5, sx, sxx, var4);
   }

   private void method_5f(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(this.сп, this.сЫ, this.с诶, var8);
   }

   private void р(AttackEntityEvent var1) {
      if (var1.getStage() == AttackEntityEvent.Stage.PRE) {
         this.р8();
      }
   }

   public CubesModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.animationSetting = new ModeSetting(Щлт, new SettingOption(ЩлА), new SettingOption(Щлг));
      this.shapeSetting = new ModeSetting(ЩлЖ, new SettingOption(ЩлЭ), new SettingOption(ЩлЙ));
      this.countSetting = new SliderSetting(ЩлФ, 30.0F, 5.0F, 1000.0F).withStep(1.0F);
      this.sizeSetting = new SliderSetting(ЩлO, 1.0F, 0.1F, 3.0F).withStep(0.1F);
      this.speedSetting = new SliderSetting(Щлж, 1.0F, 0.1F, 5.0F).withStep(0.1F);
      this.Ез = new ArrayList<>();
      this.Ер = new ArrayList<>();
      this.П = new Random();
      this.сы = Integer.MIN_VALUE;
      this.а = new GpuBuffer[3];
      this.field_41d__longArray1 = new long[3];
      this.сБ = Float.NaN;
      this.field_42f__floatArray1 = new float[0];
      this.field_426__floatArray1 = new float[0];
      this.Ео = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЩлЪ)
         .withVertexShader(ResourceIdentifiers.core(Щлй))
         .withFragmentShader(ResourceIdentifiers.core(ЩлЯ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЩлЦ)
         .build();
      this.ЕЪ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(Щл4)
         .withVertexShader(ResourceIdentifiers.core(Щля))
         .withFragmentShader(ResourceIdentifiers.core(Щл5))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.Ей = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(Щлэ)
         .withVertexShader(ResourceIdentifiers.core(Щл2))
         .withFragmentShader(ResourceIdentifiers.core(Щл6))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES)
         .build();
      this.ЕЯ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(Щл8)
         .withVertexShader(ResourceIdentifiers.core(Щлю))
         .withFragmentShader(ResourceIdentifiers.core(Щлм))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.DEBUG_LINES)
         .build();
      this.worldRenderEventListener = this::Ъ;
      this.attackEntityEventListener = this::р;
      this.addSettings(new Setting[]{this.animationSetting, this.shapeSetting, this.countSetting, this.sizeSetting, this.speedSetting});
   }

   @Override
   public void onDisable() {
      this.Ез.clear();
      this.Ер.clear();
      this.г = null;
      this.ру();
   }

   private void method_5f(BufferBuilder var1, Identifier var2, int var3, RenderPipeline var4, String var5, CommandEncoder var6) {
      MeshData var7 = var1.build();
      if (var7 != null) {
         if (var3 == 0) {
            var7.close();
         } else {
            try {
               DrawState var8 = var7.drawState();
               int var9 = var8.indexCount();
               AutoStorageIndexBuffer var10 = RenderSystem.getSequentialBuffer(var8.primitiveTopology());
               GpuBuffer var11 = var10.getBuffer(var9);
               IndexType var12 = var10.type();
               int var13 = var7.vertexBuffer().remaining();
               GpuBuffer var14 = this.method_5f(0, var13, var5);
               var6.writeToBuffer(var14.slice(0L, (long)var13), var7.vertexBuffer());
               RenderTarget var15 = MC.gameRenderer.mainRenderTarget();
               AbstractTexture var16 = MC.getTextureManager().getTexture(var2);
               RenderPass var17 = var6.createRenderPass(
                  () -> var5, var15.getColorTextureView(), Optional.empty(), var15.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var17);
                  var17.setPipeline(var4);
                  var17.bindTexture(ЩДЫ, var16.getTextureView(), var16.getSampler());
                  var17.setVertexBuffer(0, var14.slice());
                  var17.setIndexBuffer(var11, var12);
                  var17.drawIndexed(var9, 1, 0, 0, 0);
               } catch (Throwable var25) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var24) {
                        var25.addSuppressed(var24);
                     }
                  }

                  throw var25;
               }

               if (var17 != null) {
                  var17.close();
               }
            } finally {
               var7.close();
            }
         }
      }
   }

   private void method_5f(float var1, CommandEncoder var2) {
      if (this.аЭ()) {
         BufferBuilder var3 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var4 = 0;
         int var5 = this.Ер.size();

         for (int var6 = 0; var6 < var5; var6++) {
            CubesModule.ParticleState var7 = this.Ер.get(var6);
            float var8 = var7.必Ж * 0.4F;
            if (!(var8 <= 0.001F)) {
               var4 += this.method_5f(var3, var7.Э, var1, var8);
            }
         }

         this.method_5f(var3, var4, this.ЕЪ, ЩДН, var2);
      }
   }

   private CubesModule.ParticleState method_5f__CubesModule_NFpbbFCXSU4RmyZg_ocyf8i() {
      float var1 = 12.0F;
      boolean var2 = this.animationSetting.is(ЩДъ);
      int var3 = var2 ? 260 + this.П.nextInt(220) : 420 + this.П.nextInt(420);
      double var4 = MC.player.getX() + (this.П.nextDouble() * 2.0 - 1.0) * (double)var1;
      double var6 = var2
         ? MC.player.getY() + 4.0 + this.П.nextDouble() * (double)var1 * 0.55
         : MC.player.getY() + 2.0 + this.П.nextDouble() * (double)var1 * 0.8;
      double var8 = MC.player.getZ() + (this.П.nextDouble() * 2.0 - 1.0) * (double)var1;
      float var10 = this.speedSetting.getValue();
      float var11;
      float var12;
      float var13;
      if (var2) {
         var11 = (this.П.nextFloat() - 0.5F) * 0.008F * var10;
         var12 = (-0.012F - this.П.nextFloat() * 0.012F) * var10;
         var13 = (this.П.nextFloat() - 0.5F) * 0.008F * var10;
      } else {
         float var14 = this.П.nextFloat() * 360.0F;
         float var15 = (0.01F + this.П.nextFloat() * 0.02F) * var10;
         var11 = -Mth.sin((double)((float)Math.toRadians((double)var14))) * var15;
         var13 = Mth.cos((double)((float)Math.toRadians((double)var14))) * var15;
         var12 = (this.П.nextFloat() - 0.5F) * 0.01F * var10;
      }

      return new CubesModule.ParticleState(
         var4,
         var6,
         var8,
         var11,
         var12,
         var13,
         this.П.nextFloat() * 360.0F,
         this.П.nextFloat() * 360.0F,
         this.П.nextFloat() * 360.0F,
         (this.П.nextFloat() - 0.5F) * 1.5F,
         (this.П.nextFloat() - 0.5F) * 1.5F,
         (this.П.nextFloat() - 0.5F) * 1.5F,
         var3,
         (float)(this.П.nextDouble() * Math.PI * 2.0),
         this.П.nextFloat() * 10.0F
      );
   }

   private int method_5f(BufferBuilder var1, Matrix4f var2, float var3, float var4) {
      this.method_5f(var1, var2, -var3, -var3, var3, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, var3, -var3, var3, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, var3, var3, var3, 1.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var3, var3, var3, 0.0F, 1.0F, var4);
      this.method_5f(var1, var2, var3, -var3, -var3, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, -var3, -var3, -var3, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, -var3, var3, -var3, 1.0F, 1.0F, var4);
      this.method_5f(var1, var2, var3, var3, -var3, 0.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var3, var3, var3, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, var3, var3, var3, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, var3, var3, -var3, 1.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var3, var3, -var3, 0.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var3, -var3, -var3, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, var3, -var3, -var3, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, var3, -var3, var3, 1.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var3, -var3, var3, 0.0F, 1.0F, var4);
      this.method_5f(var1, var2, var3, -var3, var3, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, var3, -var3, -var3, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, var3, var3, -var3, 1.0F, 1.0F, var4);
      this.method_5f(var1, var2, var3, var3, var3, 0.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var3, -var3, -var3, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, -var3, -var3, var3, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, -var3, var3, var3, 1.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var3, var3, -var3, 0.0F, 1.0F, var4);
      return 24;
   }

   private int Ж(BufferBuilder var1, Matrix4f var2, float var3, float var4) {
      float var6 = -var3;
      float var7 = var3 * 0.866F;
      this.method_5f(var1, var2, 0.0F, var3, 0.0F, 0.5F, 1.0F, var4);
      this.method_5f(var1, var2, -var7, var6, var7, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, var7, var6, var7, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, 0.0F, var3, 0.0F, 0.5F, 1.0F, var4);
      this.method_5f(var1, var2, var7, var6, var7, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, var7, var6, -var7, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, 0.0F, var3, 0.0F, 0.5F, 1.0F, var4);
      this.method_5f(var1, var2, var7, var6, -var7, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, -var7, var6, -var7, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, 0.0F, var3, 0.0F, 0.5F, 1.0F, var4);
      this.method_5f(var1, var2, -var7, var6, -var7, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, -var7, var6, var7, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, -var7, var6, var7, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, var7, var6, var7, 1.0F, 0.0F, var4);
      this.method_5f(var1, var2, var7, var6, -var7, 1.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var7, var6, var7, 0.0F, 0.0F, var4);
      this.method_5f(var1, var2, var7, var6, -var7, 1.0F, 1.0F, var4);
      this.method_5f(var1, var2, -var7, var6, -var7, 0.0F, 1.0F, var4);
      return 18;
   }

   private GpuBuffer method_5f(int var1, int var2, String var3) {
      GpuBuffer var4 = this.а[var1];
      if (var4 != null && !var4.isClosed() && this.field_41d__longArray1[var1] >= (long)var2) {
         return var4;
      } else {
         if (var4 != null && !var4.isClosed()) {
            var4.close();
         }

         long var5 = 65536L;

         while (var5 < (long)var2) {
            var5 <<= 1;
         }

         var4 = RenderSystem.getDevice().createBuffer(() -> var3 + "Vertices", 40, var5);
         this.а[var1] = var4;
         this.field_41d__longArray1[var1] = var5;
         return var4;
      }
   }

   private void method_5f(float var1, float var2, CommandEncoder var3) {
      BufferBuilder var4 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int vertexCount = 0;
      int var6 = this.Ер.size();

      for (int var7 = 0; var7 < var6; var7++) {
         CubesModule.ParticleState var8 = this.Ер.get(var7);
         float var9 = var8.必Ж;
         Matrix4f var10 = var8.Й;

         for (int var11 = 0; var11 < 3; var11++) {
            float var12 = var1 * Ъ[var11] * var2;
            float var13 = var9 * й[var11] * var2;
            float var14 = var12 * 0.5F;
            var4.addVertex(var10, -var14, var14, 0.0F).setUv(0.0F, 1.0F).setColor(this.сп, this.сЫ, this.с诶, var13);
            var4.addVertex(var10, var14, var14, 0.0F).setUv(1.0F, 1.0F).setColor(this.сп, this.сЫ, this.с诶, var13);
            var4.addVertex(var10, var14, -var14, 0.0F).setUv(1.0F, 0.0F).setColor(this.сп, this.сЫ, this.с诶, var13);
            var4.addVertex(var10, -var14, -var14, 0.0F).setUv(0.0F, 0.0F).setColor(this.сп, this.сЫ, this.с诶, var13);
            vertexCount += 4;
         }
      }

      this.method_5f(var4, field_42f__Identifier_1cexznr, vertexCount, this.Ео, Щлш, var3);
   }

   private void а(float var1, CommandEncoder var2) {
      BufferBuilder var3 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.DEBUG_LINES, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var4 = 0;
      int var5 = this.Ер.size();

      for (int var6 = 0; var6 < var5; var6++) {
         CubesModule.ParticleState var7 = this.Ер.get(var6);
         var4 += this.а(var3, var7.Э, var1, var7.必Ж);
      }

      this.method_5f(var3, var4, this.ЕЯ, ЩДШ, var2);
   }

   @Override
   public void onEnable() {
      this.Ез.clear();
      this.Ер.clear();
      this.Щг = false;
      this.сш = 0;
   }

   private void method_5f(ArrayList<Float> var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float var10 = var5 - var2;
      float var11 = var6 - var3;
      float var12 = var7 - var4;
      float var13 = Mth.sqrt(var10 * var10 + var11 * var11 + var12 * var12);
      if (!(var13 < 0.001F)) {
         float var14 = var10 / var13;
         float var15 = var11 / var13;
         float var16 = var12 / var13;
         float var17 = 0.0F;

         for (boolean var18 = true; var17 < var13; var18 = !var18) {
            float var19 = var18 ? var8 : var9;
            float var20 = Math.min(var17 + var19, var13);
            if (var18) {
               var1.add(var2 + var14 * var17);
               var1.add(var3 + var15 * var17);
               var1.add(var4 + var16 * var17);
               var1.add(var2 + var14 * var20);
               var1.add(var3 + var15 * var20);
               var1.add(var4 + var16 * var20);
            }

            var17 = var20;
         }
      }
   }

   private float ы(int var1, float var2) {
      if (var1 != 1 && var1 != 4) {
         return var1 != 2 && var1 != 3 ? 0.0F : var2;
      } else {
         return -var2;
      }
   }

   private void ру() {
      for (int var1 = 0; var1 < this.а.length; var1++) {
         GpuBuffer var2 = this.а[var1];
         if (var2 != null && !var2.isClosed()) {
            var2.close();
         }

         this.а[var1] = null;
         this.field_41d__longArray1[var1] = 0L;
      }
   }

   private boolean аЭ() {
      int var1 = this.Ер.size();

      for (int var2 = 0; var2 < var1; var2++) {
         if (this.Ер.get(var2).必Ж > 0.0025F) {
            return true;
         }
      }

      return false;
   }

   private void Ж(float var1, CommandEncoder var2) {
      if (this.аЭ()) {
         BufferBuilder var3 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var4 = 0;
         int var5 = this.Ер.size();

         for (int var6 = 0; var6 < var5; var6++) {
            CubesModule.ParticleState var7 = this.Ер.get(var6);
            float var8 = var7.必Ж * 0.4F;
            if (!(var8 <= 0.001F)) {
               var4 += this.Ж(var3, var7.Э, var1, var8);
            }
         }

         this.method_5f(var3, var4, this.Ей, ЩДс, var2);
      }
   }

   private void Ъ(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.г != null && this.г != MC.level) {
            this.Ез.clear();
         }

         this.г = MC.level;
         if (MC.player.tickCount == 1) {
            this.Ез.clear();
         }

         boolean var2 = MC.options.keyAttack.isDown();
         if (var2 && !this.Щг) {
            this.р8();
         }

         this.Щг = var2;
         this.сш++;
         if (this.сш % 2 == 0) {
            this.рл();
         }

         this.ч(var1);
      } else {
         this.Ез.clear();
         this.г = null;
      }
   }

   private void р8() {
      Camera var1 = MC.gameRenderer.mainCamera();
      if (!this.Ез.isEmpty() && var1 != null) {
         Vec3 var2 = var1.position();
         double var3 = var2.x;
         double var5 = var2.y;
         double var7 = var2.z;
         float var9 = (float)Math.toRadians((double)var1.yRot());
         float var10 = (float)Math.toRadians((double)var1.xRot());
         double var11 = (double)(-Mth.sin((double)var9) * Mth.cos((double)var10));
         double var13 = (double)(-Mth.sin((double)var10));
         double var15 = (double)(Mth.cos((double)var9) * Mth.cos((double)var10));
         CubesModule.ParticleState var17 = null;
         double var18 = Double.MAX_VALUE;
         int var20 = this.Ез.size();

         for (int var21 = 0; var21 < var20; var21++) {
            CubesModule.ParticleState var22 = this.Ез.get(var21);
            double var23 = var22.Нй - var3;
            double var25 = var22.НЯ - var5;
            double var27 = var22.НЦ - var7;
            double var29 = var23 * var11 + var25 * var13 + var27 * var15;
            if (!(var29 < 0.0) && !(var29 > 128.0)) {
               double var31 = var3 + var11 * var29;
               double var33 = var5 + var13 * var29;
               double var35 = var7 + var15 * var29;
               double var37 = var22.Нй - var31;
               double var39 = var22.НЯ - var33;
               double var41 = var22.НЦ - var35;
               double var43 = var37 * var37 + var39 * var39 + var41 * var41;
               if (!(var43 > 1.32) && !(var29 >= var18)) {
                  var18 = var29;
                  var17 = var22;
               }
            }
         }

         if (var17 != null) {
            double var45 = 0.08 * (double)this.speedSetting.getValue().floatValue();
            var17.必ф += (float)(var11 * var45);
            var17.必л += (float)(var13 * var45 + 0.02);
            var17.必Д += (float)(var15 * var45);
         }
      }
   }

   private void method_37(float var1, CommandEncoder var2) {
      BufferBuilder var3 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.DEBUG_LINES, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var4 = 0;
      int var5 = this.Ер.size();

      for (int var6 = 0; var6 < var5; var6++) {
         CubesModule.ParticleState var7 = this.Ер.get(var6);
         var4 += this.method_37(var3, var7.Э, var1, var7.必Ж);
      }

      this.method_5f(var3, var4, this.ЕЯ, ЩДР, var2);
   }

   private void ч(WorldRenderEvent var1) {
      if (MC.player != null) {
         PoseStack var2 = var1.getPoseStack();
         Vec3 var3 = var1.getCameraPosition();
         double var4 = var3.x;
         double var6 = var3.y;
         double var8 = var3.z;
         float var10 = 0.18F * this.sizeSetting.getValue();
         float var11 = 1.7F;
         int var12 = ThemeEditor.Я(ThemeColorRole.MAIN);
         if (var12 != this.сы) {
            this.сы = var12;
            this.сп = (float)(var12 >> 16 & 0xFF) / 255.0F;
            this.сЫ = (float)(var12 >> 8 & 0xFF) / 255.0F;
            this.с诶 = (float)(var12 & 0xFF) / 255.0F;
         }

         this.Ер.clear();
         Camera var13 = MC.gameRenderer.mainCamera();
         float var14 = (float)Math.toRadians((double)var13.yRot());
         float var15 = (float)Math.toRadians((double)var13.xRot());
         double var16 = (double)(-Mth.sin((double)var14) * Mth.cos((double)var15));
         double var18 = (double)(-Mth.sin((double)var15));
         double var20 = (double)(Mth.cos((double)var14) * Mth.cos((double)var15));
         int var22 = this.Ез.size();

         for (int var23 = 0; var23 < var22; var23++) {
            CubesModule.ParticleState var24 = this.Ез.get(var23);
            double var25 = var24.Нй - var4;
            double var27 = var24.НЯ - var6;
            double var29 = var24.НЦ - var8;
            double var31 = var25 * var25 + var27 * var27 + var29 * var29;
            if (!(var31 > 900.0) && !(var25 * var16 + var27 * var18 + var29 * var20 < -1.0)) {
               var24.必Ж = this.method_5f(var24);
               if (!(var24.必Ж <= 0.001F)) {
                  var24.Э
                     .set(var2.last().pose())
                     .translate((float)var25, (float)var27, (float)var29)
                     .rotateX((float)Math.toRadians((double)var24.必Ш))
                     .rotateY((float)Math.toRadians((double)var24.必Р))
                     .rotateZ((float)Math.toRadians((double)var24.必з));
                  var24.Й
                     .set(var2.last().pose())
                     .translate((float)var25, (float)var27, (float)var29)
                     .rotateY((float)Math.toRadians((double)(-var13.yRot())))
                     .rotateX((float)Math.toRadians((double)var13.xRot()));
                  this.Ер.add(var24);
               }
            }
         }

         if (!this.Ер.isEmpty()) {
            CommandEncoder var33 = RenderSystem.getDevice().createCommandEncoder();
            this.method_5f(var10, var11, var33);
            boolean var34 = this.shapeSetting.is(ЩлI);
            if (var34) {
               this.method_5f(var10, var33);
               this.а(var10, var33);
            } else {
               this.Ж(var10, var33);
               this.method_37(var10, var33);
            }
         }
      }
   }

   private int а(BufferBuilder var1, Matrix4f var2, float var3, float var4) {
      float var5 = Math.min(1.0F, this.сп * 1.5F);
      float var6 = Math.min(1.0F, this.сЫ * 1.5F);
      float var7 = Math.min(1.0F, this.с诶 * 1.5F);
      this.па(var3);
      return this.method_5f(var1, var2, this.field_42f__floatArray1, var5, var6, var7, var4);
   }

   private static float[] method_5f(ArrayList<Float> var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         var1[var2] = var0.get(var2);
      }

      return var1;
   }

   private void па(float var1) {
      if (Float.compare(this.сБ, var1) != 0) {
         this.сБ = var1;
         ArrayList var2 = new ArrayList();
         float var3 = var1 * 0.3F;
         float var4 = var1 * 0.25F;

         for (byte[] var8 : field_41d__byteArray2) {
            this.method_5f(
               var2,
               (float)var8[0] * var1,
               (float)var8[1] * var1,
               (float)var8[2] * var1,
               (float)var8[3] * var1,
               (float)var8[4] * var1,
               (float)var8[5] * var1,
               var3,
               var4
            );
         }

         this.field_42f__floatArray1 = method_5f(var2);
         ArrayList var15 = new ArrayList();
         float var16 = var1;
         float var17 = -var1;
         float var18 = var1 * 0.866F;

         for (byte[] var12 : Щ) {
            byte var13 = var12[0];
            byte var14 = var12[1];
            this.method_5f(
               var15,
               this.ы(var13, var18),
               var13 == 0 ? var16 : var17,
               this.р(var13, var18),
               this.ы(var14, var18),
               var14 == 0 ? var16 : var17,
               this.р(var14, var18),
               var3,
               var4
            );
         }

         this.field_426__floatArray1 = method_5f(var15);
      }
   }

   private int method_5f(BufferBuilder var1, Matrix4f var2, float[] var3, float var4, float var5, float var6, float var7) {
      for (int coordinateIndex = 0; coordinateIndex < var3.length; coordinateIndex += 6) {
         var1.addVertex(var2, var3[coordinateIndex], var3[coordinateIndex + 1], var3[coordinateIndex + 2]).setUv(0.0F, 0.0F).setColor(var4, var5, var6, var7);
         var1.addVertex(var2, var3[coordinateIndex + 3], var3[coordinateIndex + 4], var3[coordinateIndex + 5])
            .setUv(1.0F, 1.0F)
            .setColor(var4, var5, var6, var7);
      }

      return var3.length / 3;
   }

   private void method_5f(BufferBuilder var1, int var2, RenderPipeline var3, String var4, CommandEncoder var5) {
      MeshData var6 = var1.build();
      if (var6 != null) {
         if (var2 == 0) {
            var6.close();
         } else {
            try {
               DrawState var7 = var6.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               int var12 = var3 == this.ЕЯ ? 2 : 1;
               int var13 = var6.vertexBuffer().remaining();
               GpuBuffer var14 = this.method_5f(var12, var13, var4);
               var5.writeToBuffer(var14.slice(0L, (long)var13), var6.vertexBuffer());
               RenderTarget var15 = MC.gameRenderer.mainRenderTarget();
               RenderPass var16 = var5.createRenderPass(
                  () -> var4, var15.getColorTextureView(), Optional.empty(), var15.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var16);
                  var16.setPipeline(var3);
                  var16.setVertexBuffer(0, var14.slice());
                  var16.setIndexBuffer(var10, var11);
                  var16.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var24) {
                  if (var16 != null) {
                     try {
                        var16.close();
                     } catch (Throwable var23) {
                        var24.addSuppressed(var23);
                     }
                  }

                  throw var24;
               }

               if (var16 != null) {
                  var16.close();
               }
            } finally {
               var6.close();
            }
         }
      }
   }

   private float р(int var1, float var2) {
      if (var1 != 1 && var1 != 2) {
         return var1 != 3 && var1 != 4 ? 0.0F : -var2;
      } else {
         return var2;
      }
   }

   private void рл() {
      int var1 = this.countSetting.getValue().intValue();
      int var2 = this.Ез.size();
      if (var2 < var1) {
         int var3 = Math.min(var1 - var2, 5);

         for (int var4 = 0; var4 < var3; var4++) {
            this.Ез.add(this.method_5f__CubesModule_NFpbbFCXSU4RmyZg_ocyf8i());
         }
      } else if (var2 > var1) {
         this.Ез.subList(var1, var2).clear();
      }

      float var24 = 0.25F * this.speedSetting.getValue();
      float var25 = 12.0F;
      boolean var5 = this.animationSetting.is(Щл诶);
      double var6 = MC.player.getX();
      double var8 = MC.player.getY();
      double var10 = MC.player.getZ();
      double var12 = (double)(var25 * var25) * 6.25;

      for (int var14 = this.Ез.size() - 1; var14 >= 0; var14--) {
         CubesModule.ParticleState var15 = this.Ез.get(var14);
         if (var5) {
            var15.必А += 0.06F * var24;
            var15.Нй = var15.Нй + (double)(var15.必ф * var24) + Math.sin((double)(var15.必А + var15.必г)) * 0.0024F * (double)var24;
            var15.НЯ = var15.НЯ + (double)(var15.必л * var24);
            var15.НЦ = var15.НЦ + (double)(var15.必Д * var24) + Math.cos((double)(var15.必А * 0.8F + var15.必г)) * 0.002F * (double)var24;
            var15.必л = Math.max(var15.必л - 8.0E-5F * var24, -0.032F);
            var15.必Ш = var15.必Ш + var15.必р * 0.2F * var24;
            var15.必Р = var15.必Р + var15.必Г * 0.2F * var24;
            var15.必з = var15.必з + var15.必т * 0.2F * var24;
         } else {
            var15.Нй = var15.Нй + (double)(var15.必ф * var24);
            var15.НЯ = var15.НЯ + (double)(var15.必л * var24);
            var15.НЦ = var15.НЦ + (double)(var15.必Д * var24);
            var15.必Ш = var15.必Ш + var15.必р * var24;
            var15.必Р = var15.必Р + var15.必Г * var24;
            var15.必з = var15.必з + var15.必т * var24;
            var15.必ф *= 0.995F;
            var15.必л *= 0.995F;
            var15.必Д *= 0.995F;
         }

         var15.хБ--;
         double var16 = var15.Нй - var6;
         double var18 = var15.НЯ - var8;
         double var20 = var15.НЦ - var10;
         double var22 = var16 * var16 + var18 * var18 + var20 * var20;
         if (var15.хБ <= 0 || var22 > var12 || var5 && var15.НЯ < var8 - 2.5) {
            this.Ез.remove(var14);
            this.Ез.add(this.method_5f__CubesModule_NFpbbFCXSU4RmyZg_ocyf8i());
         }
      }
   }

   private float method_5f(CubesModule.ParticleState var1) {
      float var2 = Mth.clamp((float)var1.хБ / (float)var1.х西, 0.0F, 1.0F);
      float var3 = Math.min(1.0F, (float)(var1.х西 - var1.хБ) / 20.0F);
      return var2 * var3;
   }

   private static class ParticleState {
      double Нй;
      double НЯ;
      double НЦ;
      float 必ф;
      float 必л;
      float 必Д;
      float 必Ш;
      float 必Р;
      float 必з;
      float 必р;
      float 必Г;
      float 必т;
      float 必А;
      float 必г;
      float 必Ж;
      final Matrix4f Э = new Matrix4f();
      final Matrix4f Й = new Matrix4f();
      int хБ;
      int х西;

      ParticleState(
         double var1,
         double var3,
         double var5,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13,
         float var14,
         float var15,
         int var16,
         float var17,
         float var18
      ) {
         this.Нй = var1;
         this.НЯ = var3;
         this.НЦ = var5;
         this.必ф = var7;
         this.必л = var8;
         this.必Д = var9;
         this.必Ш = var10;
         this.必Р = var11;
         this.必з = var12;
         this.必р = var13;
         this.必Г = var14;
         this.必т = var15;
         this.хБ = this.х西 = var16;
         this.必А = var17;
         this.必г = var18;
      }
   }
}
