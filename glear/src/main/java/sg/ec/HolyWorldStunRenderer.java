package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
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
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class HolyWorldStunRenderer {
   private static final String НР西 = new String("dimasik/hw_stan_bloom");
   private static final String НРК = new String("dead_chams");
   private static final long Нш = 520L;
   private final List<HolyWorldStunRenderer.StunPulse> Еи = new ArrayList<>();
   private TextureTarget ю;
   private final RenderPipeline ЕЬ;
   private static final String НР弟 = new String("dead_chams");
   private static final String НРО = new String("Sampler0");
   private static final String Нзх = new String("Sampler0");
   private static final String Нз必 = new String("holy-world-stun-glow");
   private static final float НРВ = 520.0F;
   private static final float НРЬ = 0.025F;
   private static final float НРУ = 0.92F;
   private static final float НРб = 30.0F;
   private static final float НРС = 30.0F;
   private static final float НРд = 30.0F;
   private static final float НРИ = 0.045F;
   private static final float НР9 = 0.001F;
   private static final float НРк = 0.001F;
   private static final float НР3 = 255.0F;
   private static final float НР衣 = 255.0F;
   private static final float НРХ = 255.0F;
   private static final float НР1 = 255.0F;
   private static final float НРн = 0.5F;
   private static final float НР_ = 0.5F;
   private static final float НР0 = 0.5F;
   private static final float НРу = 0.5F;
   private static final float НРI = 0.5F;
   private static final float НРы = 0.5F;
   private static final float НРш = 0.5F;
   private static final float НРц = 0.5F;
   private static final float НзЕ = 6.0F;
   private static final float НзЗ = 15.0F;
   private static final float НзН = 10.0F;
   private static final float НзЩ = 5.5F;
   private static final float Нза = 0.72F;
   private static final float Нзс = 1.05F;
   private static final String НзП = new String("hwStanFx");
   private static final String Нзф = new String("hwStanFx");
   private static final String НзД = new String("dimasik");
   private static final String НзШ = new String("images/fireflies/bloom.png");
   private static final double Нзл = 0.01;
   private static final Identifier е = Identifier.fromNamespaceAndPath(НзД, НзШ);
   private static final float[][] х = new float[][]{
      {15.0F, -15.0F, 15.0F, 0.0F, 1.0F, 0.0F},
      {-15.0F, -15.0F, 15.0F, 0.0F, 1.0F, 0.0F},
      {15.0F, -15.0F, -15.0F, 0.0F, 1.0F, 0.0F},
      {-15.0F, -15.0F, -15.0F, 0.0F, 1.0F, 0.0F},
      {-15.0F, 15.0F, 15.0F, 1.0F, 0.0F, 0.0F},
      {-15.0F, -15.0F, 15.0F, 1.0F, 0.0F, 0.0F},
      {-15.0F, 15.0F, -15.0F, 1.0F, 0.0F, 0.0F},
      {-15.0F, -15.0F, -15.0F, 1.0F, 0.0F, 0.0F},
      {15.0F, 15.0F, -15.0F, 0.0F, 0.0F, 1.0F},
      {-15.0F, 15.0F, -15.0F, 0.0F, 0.0F, 1.0F},
      {15.0F, -15.0F, -15.0F, 0.0F, 0.0F, 1.0F},
      {-15.0F, -15.0F, -15.0F, 0.0F, 0.0F, 1.0F}
   };
   private static final float НзР = 15.0F;
   private static final float Нзз = -15.0F;
   private static final float Нзр = 15.0F;
   private static final float НзГ = -15.0F;
   private static final float Нзт = -15.0F;
   private static final float НзА = 15.0F;
   private static final float Нзг = 15.0F;
   private static final float НзЖ = -15.0F;
   private static final float НзЭ = -15.0F;
   private static final float НзЙ = -15.0F;
   private static final float НзФ = -15.0F;
   private static final float НзЮ = -15.0F;
   private static final float Нзъ = -15.0F;
   private static final float НзЛ = 15.0F;
   private static final float НзO = 15.0F;
   private static final float НзТ = -15.0F;
   private static final float НзЧ = -15.0F;
   private static final float Нзв = 15.0F;
   private static final float Нзж = -15.0F;
   private static final float Нзщ = 15.0F;
   private static final float Нз7 = -15.0F;
   private static final float Нзl = -15.0F;
   private static final float Нзо = -15.0F;
   private static final float НзЪ = -15.0F;
   private static final float Нзй = 15.0F;
   private static final float НзЯ = 15.0F;
   private static final float НзЦ = -15.0F;
   private static final float Нз4 = -15.0F;
   private static final float Нзя = 15.0F;
   private static final float Нз5 = -15.0F;
   private static final float Нзэ = 15.0F;
   private static final float Нз2 = -15.0F;
   private static final float Нз6 = -15.0F;
   private static final float Нз8 = -15.0F;
   private static final float Нзю = -15.0F;
   private static final float Нзм = -15.0F;

   private void Ы(BufferBuilder var1, int var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         if (var2 == 0) {
            var3.close();
         } else {
            GpuBuffer sx = null;

            try {
               DrawState sxx = var3.drawState();
               int sxxx = sxx.indexCount();
               AutoStorageIndexBuffer sxxxx = RenderSystem.getSequentialBuffer(sxx.primitiveTopology());
               GpuBuffer sxxxxx = sxxxx.getBuffer(sxxx);
               IndexType sxxxxxx = sxxxx.type();
               sx = RenderSystem.getDevice().createBuffer(() -> Нзф, 32, var3.vertexBuffer());
               RenderTarget sxxxxxxx = Minecraft.getInstance().gameRenderer.mainRenderTarget();
               this.т(sxxxxxxx.width, sxxxxxxx.height);
               CommandEncoder sxxxxxxxx = RenderSystem.getDevice().createCommandEncoder();
               sxxxxxxxx.clearColorTexture(this.ю.getColorTexture(), new Vector4f(0.0F));
               this.ю.copyDepthFrom(sxxxxxxx);
               AbstractTexture sxxxxxxxxx = Minecraft.getInstance().getTextureManager().getTexture(е);
               this.б(sxxxxxxxx, this.ю, sx, sxxxxx, sxxxxxx, sxxx, sxxxxxxxxx);
               EntityEspGlowRenderer.method_30(this.ю, sxxxxxxx, ThemeEditor.Я(ThemeColorRole.MAIN), 5.5F, 0.72F, 1.05F, true, 0.0F, 0, 0.0F);
               this.б(RenderSystem.getDevice().createCommandEncoder(), sxxxxxxx, sx, sxxxxx, sxxxxxx, sxxx, sxxxxxxxxx);
            } finally {
               if (sx != null) {
                  sx.close();
               }

               var3.close();
            }
         }
      }
   }

   private static float пщ(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   private void т(int var1, int var2) {
      var1 = Math.max(1, var1);
      var2 = Math.max(1, var2);
      if (this.ю == null) {
         this.ю = new TextureTarget(Нз必, var1, var2, true, GpuFormat.RGBA8_UNORM);
      } else if (this.ю.width != var1 || this.ю.height != var2) {
         this.ю.resize(var1, var2);
      }
   }

   public void method_37_44f() {
      this.Еи.clear();
   }

   public void Д(Vec3 var1) {
      this.Еи.removeIf(var1xx -> var1xx.center.distanceToSqr(var1) < 0.01);
      this.Еи.add(new HolyWorldStunRenderer.StunPulse(var1, System.currentTimeMillis()));
   }

   private int б(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = (float)ColorUtils.red(var9) / 255.0F;
      float var11 = (float)ColorUtils.green(var9) / 255.0F;
      float var12 = (float)ColorUtils.blue(var9) / 255.0F;
      float var13 = (float)ColorUtils.alpha(var9) / 255.0F;
      int var14 = 0;
      var14 += this.б(var1, var2, var3, var4, var5, var3, var7, var5, var3, var7, var8, var3, var4, var8, var10, var11, var12, var13);
      var14 += this.б(var1, var2, var6, var4, var8, var6, var7, var8, var6, var7, var5, var6, var4, var5, var10, var11, var12, var13);
      var14 += this.б(var1, var2, var3, var4, var8, var6, var4, var8, var6, var4, var5, var3, var4, var5, var10, var11, var12, var13);
      var14 += this.б(var1, var2, var3, var7, var5, var6, var7, var5, var6, var7, var8, var3, var7, var8, var10, var11, var12, var13);
      var14 += this.б(var1, var2, var6, var4, var5, var6, var7, var5, var3, var7, var5, var3, var4, var5, var10, var11, var12, var13);
      return var14 + this.б(var1, var2, var3, var4, var8, var3, var7, var8, var6, var7, var8, var6, var4, var8, var10, var11, var12, var13);
   }

   private void б(CommandEncoder var1, RenderTarget var2, GpuBuffer var3, GpuBuffer var4, IndexType var5, int var6, AbstractTexture var7) {
      RenderPass var8 = var1.createRenderPass(() -> НзП, var2.getColorTextureView(), Optional.empty(), var2.getDepthTextureView(), OptionalDouble.empty());

      try {
         RenderSystem.bindDefaultUniforms(var8);
         var8.setPipeline(this.ЕЬ);
         var8.bindTexture(Нзх, var7.getTextureView(), var7.getSampler());
         var8.setVertexBuffer(0, var3.slice());
         var8.setIndexBuffer(var4, var5);
         var8.drawIndexed(var6, 1, 0, 0, 0);
      } catch (Throwable var12) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   public void б(WorldRenderEvent var1, List<Vec3> var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player == null || var3.level == null) {
         this.method_37_44f();
      } else if (!var2.isEmpty() || !this.Еи.isEmpty()) {
         Vec3 var4 = var1.getCameraPosition();
         Matrix4f var5 = var1.getPoseStack().last().pose();
         int var6 = ThemeEditor.Я(ThemeColorRole.MAIN);
         BufferBuilder var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var8 = 0;

         for (Vec3 var10 : var2) {
            var8 += this.б(var7, var5, var4, var10, var6, 1.0F, 1.0F);
         }

         long var15 = System.currentTimeMillis();
         Iterator var11 = this.Еи.iterator();

         while (var11.hasNext()) {
            HolyWorldStunRenderer.StunPulse var12 = (HolyWorldStunRenderer.StunPulse)var11.next();
            float var13 = Mth.clamp((float)(var15 - var12.startedAt) / 520.0F, 0.0F, 1.0F);
            if (var13 >= 1.0F) {
               var11.remove();
            } else {
               float var14 = пщ(var13);
               var8 += this.б(var7, var5, var4, var12.center, var6, 1.0F - var14, 1.0F - var14 * 0.025F);
            }
         }

         this.Ы(var7, var8);
      }
   }

   private int б(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, int var5, float var6, float var7) {
      int var8 = 0;
      int var9 = ThemeEditor.Я(ThemeColorRole.MAIN_TWO);

      for (int var10 = 0; var10 < х.length; var10++) {
         float[] var11 = х[var10];
         int var12 = ColorUtils.lerpRgbaVector(var5, var9, (float)var10 / (float)(х.length - 1));
         int var13 = ColorUtils.withOpacity(var12, 0.92F * var6);
         double var14 = var4.x + (double)(var11[0] * var7);
         double var16 = var4.y + (double)(var11[1] * var7);
         double var18 = var4.z + (double)(var11[2] * var7);
         double var20 = var14 + (double)(30.0F * var11[3] * var7);
         double var22 = var16 + (double)(30.0F * var11[4] * var7);
         double var24 = var18 + (double)(30.0F * var11[5] * var7);
         var8 += this.Ы(var1, var2, var3, var14, var16, var18, var20, var22, var24, 0.045F, var13);
      }

      return var8;
   }

   public HolyWorldStunRenderer() {
      this.ЕЬ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(НР西)
         .withVertexShader(ResourceIdentifiers.core(НРК))
         .withFragmentShader(ResourceIdentifiers.core(НР弟))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(НРО)
         .build();
   }

   private int б(
      BufferBuilder var1,
      Matrix4f var2,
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
      float var18
   ) {
      var1.addVertex(var2, var3, var4, var5).setUv(0.5F, 0.5F).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var6, var7, var8).setUv(0.5F, 0.5F).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var9, var10, var11).setUv(0.5F, 0.5F).setColor(var15, var16, var17, var18);
      var1.addVertex(var2, var12, var13, var14).setUv(0.5F, 0.5F).setColor(var15, var16, var17, var18);
      return 4;
   }

   private int Ы(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, double var4, double var6, double var8, double var10, double var12, double var14, float var16, int var17
   ) {
      float var18 = (float)(Math.min(var4, var10) - var3.x);
      float var19 = (float)(Math.min(var6, var12) - var3.y);
      float var20 = (float)(Math.min(var8, var14) - var3.z);
      float var21 = (float)(Math.max(var4, var10) - var3.x);
      float var22 = (float)(Math.max(var6, var12) - var3.y);
      float var23 = (float)(Math.max(var8, var14) - var3.z);
      if (var21 - var18 >= 0.001F) {
         var19 -= var16;
         var22 += var16;
         var20 -= var16;
         var23 += var16;
      } else if (var22 - var19 >= 0.001F) {
         var18 -= var16;
         var21 += var16;
         var20 -= var16;
         var23 += var16;
      } else {
         var18 -= var16;
         var21 += var16;
         var19 -= var16;
         var22 += var16;
      }

      return this.б(var1, var2, var18, var19, var20, var21, var22, var23, var17);
   }

   private static record StunPulse(Vec3 center, long startedAt) {
   }
}
