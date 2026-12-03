package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class HitGlassRenderer {
   private static final int сЬ = 96;
   private static final int сУ = 0;
   private static final int сб = 0;
   private static final String сЕ_ = new String("dimasik-hit-glass-scene");
   private static final String сЕ0 = new String("_bloom");
   private static final String сЕу = new String("HIT_GLOW_PASS");
   private static final String сЗЖ = new String("Projection");
   private static final String сЗЭ = new String("SceneSampler");
   private static final String сЗЙ = new String("BlurredSceneSampler");
   private final HitGlassBlurRenderer field_417__bIQk5pcolAqWVe6r_19ogy1w = new HitGlassBlurRenderer(сЕ_);
   private GpuBuffer о;
   private GpuBuffer Ъ;
   private static final String сЗФ = new String("JumpWaveUniforms");
   private static final String сЗЮ = new String("Projection");
   private static final String сЗъ = new String("SceneSampler");
   private static final float сЕI = 0.5F;
   private static final float сЕы = 12.0F;
   private static final double сЕш = Math.PI * 2;
   private static final double сЕц = 96.0;
   private static final double сЗЕ = Math.PI * 2;
   private static final double сЗЗ = 16.0;
   private static final float сЗН = -1.0F;
   private static final float сЗЩ = -1.0F;
   private static final float сЗа = -1.0F;
   private static final float сЗс = -1.0F;
   private static final float сЗх = -1.0F;
   private static final float сЗ必 = -1.0F;
   private static final float сЗП = 0.003F;
   private static final float сЗф = 0.09F;
   private static final float сЗл = 0.075F;
   private static final float сЗД = 0.09F;
   private static final float сЗШ = 0.7F;
   private static final float сЗР = 0.5F;
   private static final float сЗз = 0.12F;
   private static final float сЗр = 3.0F;
   private static final float сЗГ = 0.003F;
   private static final float сЗт = 0.1F;
   private static final float сЗА = 0.72F;
   private static final float сЗг = 0.88F;
   private static final String сЗЛ = new String("BlurredSceneSampler");
   private static final String сЗO = new String("JumpWaveUniforms");
   private static final String сЗщ = new String("dimasik Hit Glow Mask");
   private static final String сЗ7 = new String("dimasik Hit Glow Mask");
   private static final String сЗl = new String("dimasik Hit Glass");
   private static final String сЗо = new String("dimasik Hit Glass");
   private static final String сЗЪ = new String("dimasik Hit Aura");
   private static final String сЗй = new String("dimasik Hit Glass Torus");
   private static final float сЗТ = 255.0F;
   private static final float сЗЧ = 255.0F;
   private static final float сЗв = 255.0F;
   private static final float сЗж = 255.0F;
   private static final String сЗЯ = new String("SceneSampler");
   private static final String сЗЦ = new String("BlurredSceneSampler");
   private static final String сЗ4 = new String("JumpWaveUniforms");
   private static final String сЗя = new String("hit_shader_wave");
   private static final String сЗ5 = new String("hit_shader_wave");
   private static final String сЗэ = new String("hit_impact_aura");
   private static final String сЗ2 = new String("hit_impact_aura");
   private static final int сС = new Std140SizeCalculator().putVec4().putVec4().putVec4().putVec4().putVec4().putVec4().putVec4().get();
   private static final BindGroupLayout field_417__BindGroupLayout_aq1je = BindGroupLayout.builder()
      .withSampler(сЗЯ)
      .withSampler(сЗЦ)
      .withUniform(сЗ4, UniformType.UNIFORM_BUFFER)
      .build();
   private static final RenderPipeline Еж = I(сЗя, false, false);
   private static final RenderPipeline Ещ = I(сЗ5, false, true);
   private static final RenderPipeline Е7 = I(сЗэ, true, false);
   private static final RenderPipeline Еl = I(сЗ2, true, true);

   public HitGlassBlurRenderer.RenderInputs я(boolean var1) {
      return this.field_417__bIQk5pcolAqWVe6r_19ogy1w.西(var1);
   }

   private static void я(BufferBuilder var0, int var1, int var2, float var3) {
      double var4 = (Math.PI * 2) * (double)var1 / 96.0;
      double var6 = (Math.PI * 2) * (double)var2 / 16.0;
      var0.addVertex((float)Math.cos(var4), (float)Math.sin(var4), var3).setUv((float)Math.cos(var6), (float)Math.sin(var6));
   }

   private GpuBuffer method_32__GpuBuffer_wss5np() {
      if (this.Ъ == null) {
         ByteBufferBuilder var1 = ByteBufferBuilder.exactlySized(6 * DefaultVertexFormat.POSITION_TEX.getVertexSize());

         try {
            BufferBuilder var2 = new BufferBuilder(var1, PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX);
            var2.addVertex(-1.0F, -1.0F, 0.0F).setUv(0.0F, 0.0F);
            var2.addVertex(1.0F, -1.0F, 0.0F).setUv(1.0F, 0.0F);
            var2.addVertex(1.0F, 1.0F, 0.0F).setUv(1.0F, 1.0F);
            var2.addVertex(-1.0F, -1.0F, 0.0F).setUv(0.0F, 0.0F);
            var2.addVertex(1.0F, 1.0F, 0.0F).setUv(1.0F, 1.0F);
            var2.addVertex(-1.0F, 1.0F, 0.0F).setUv(0.0F, 1.0F);
            MeshData var3 = var2.buildOrThrow();

            try {
               this.Ъ = RenderSystem.getDevice().createBuffer(() -> сЗЪ, 40, var3.vertexBuffer());
            } catch (Throwable var8) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                  }
               }

               throw var8;
            }

            if (var3 != null) {
               var3.close();
            }
         } catch (Throwable var9) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var6) {
                  var9.addSuppressed(var6);
               }
            }

            throw var9;
         }

         if (var1 != null) {
            var1.close();
         }
      }

      return this.Ъ;
   }

   public void я(HitGlassBlurRenderer.RenderInputs var1) {
      this.field_417__bIQk5pcolAqWVe6r_19ogy1w.西(var1);
   }

   private GpuBuffer method_49__GpuBuffer_wss5np() {
      if (this.о == null) {
         ByteBufferBuilder var1 = ByteBufferBuilder.exactlySized(9216 * DefaultVertexFormat.POSITION_TEX.getVertexSize());

         try {
            BufferBuilder var2 = new BufferBuilder(var1, PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX);

            for (int var3 = 0; var3 < 96; var3++) {
               float var4 = ((float)(var3 / 8) + 0.5F) / 12.0F;

               for (int var5 = 0; var5 < 16; var5++) {
                  я(var2, var3, var5, var4);
                  я(var2, var3 + 1, var5, var4);
                  я(var2, var3 + 1, var5 + 1, var4);
                  я(var2, var3, var5, var4);
                  я(var2, var3 + 1, var5 + 1, var4);
                  я(var2, var3, var5 + 1, var4);
               }
            }

            MeshData var10 = var2.buildOrThrow();

            try {
               this.о = RenderSystem.getDevice().createBuffer(() -> сЗй, 40, var10.vertexBuffer());
            } catch (Throwable var8) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                  }
               }

               throw var8;
            }

            if (var10 != null) {
               var10.close();
            }
         } catch (Throwable var9) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var6) {
                  var9.addSuppressed(var6);
               }
            }

            throw var9;
         }

         if (var1 != null) {
            var1.close();
         }
      }

      return this.о;
   }

   public void я(
      HitGlassBlurRenderer.RenderInputs var1,
      Vec3 var2,
      Vec3 var3,
      Vec3 var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      float var11,
      boolean var12,
      boolean var13
   ) {
      Minecraft var14 = Minecraft.getInstance();
      if (var1 != null && var14.level != null && var14.player != null && !(var8 < 0.003F)) {
         RenderTarget var15 = var14.gameRenderer.mainRenderTarget();
         GpuTextureView var16 = var15 == null ? null : var15.getColorTextureView();
         if (var16 != null) {
            Camera var17 = var14.gameRenderer.mainCamera();
            Matrix4f var18 = WorldToViewTransform.getViewRotation(var17);
            Vector4f var19 = WorldToViewTransform.transform(var2, var17.position(), var18);
            Vector4f var20 = new Vector4f((float)var3.x, (float)var3.y, (float)var3.z, 0.0F).mul(var18);
            Vector4f var21 = new Vector4f((float)var4.x, (float)var4.y, (float)var4.z, 0.0F).mul(var18);
            Vec3 var22 = var3.cross(var4).normalize();
            Vector4f var23 = new Vector4f((float)var22.x, (float)var22.y, (float)var22.z, 0.0F).mul(var18);
            GpuBuffer var24 = this.method_49__GpuBuffer_wss5np();
            GpuBuffer var25 = this.method_32__GpuBuffer_wss5np();
            boolean var26 = var10 == HitGlassEffects.Style.LENS.ordinal();
            int var27 = var26 ? 3 : 2;
            GpuBufferSlice[] var28 = new GpuBufferSlice[var27];

            for (int var29 = 0; var29 < var27; var29++) {
               float var30 = (float)var29 * (var26 ? 0.09F : 0.075F);
               if (!(var6 < var30)) {
                  float var31 = (var6 - var30) / (1.0F - var30);
                  float var32 = Math.clamp(var31 / 0.09F, 0.0F, 1.0F);
                  float var33 = var29 == 0 ? 1.0F : (var29 == 1 ? 0.7F : 0.5F) + (var13 ? 0.12F : 0.0F);
                  float var34 = var29 == 0 ? var8 : var8 * var33 * var32 * var32 * (3.0F - 2.0F * var32);
                  if (!(var34 < 0.003F)) {
                     float var35 = var29 == 0
                        ? 1.0F
                        : (var26 ? 1.0F - (float)var29 * 0.1F : (var10 == HitGlassEffects.Style.FRACTURE.ordinal() ? 0.72F : 0.88F));
                     var28[var29] = this.я(var19, var20, var21, var23, var5 * var35, var31, var7, var34, var9, var10, var11, var12, var13, var29);
                  }
               }
            }

            GpuTextureView var40 = var15.getDepthTextureView();
            CommandEncoder var41 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var42 = var40 != null
               ? var41.createRenderPass(() -> сЗо, var16, Optional.empty(), var40, OptionalDouble.empty())
               : var41.createRenderPass(() -> сЗl, var16, Optional.empty());
            RenderPass var44 = var42;

            try {
               this.я(var42, var1, var24, var25, var28, false);
            } catch (Throwable var39) {
               if (var42 != null) {
                  try {
                     var44.close();
                  } catch (Throwable var37) {
                     var39.addSuppressed(var37);
                  }
               }

               throw var39;
            }

            if (var42 != null) {
               var42.close();
            }

            if (var12 && var1.glowMask() != null) {
               var44 = var40 != null
                  ? var41.createRenderPass(() -> сЗ7, var1.glowMask(), Optional.empty(), var40, OptionalDouble.empty())
                  : var41.createRenderPass(() -> сЗщ, var1.glowMask(), Optional.empty());
               RenderPass var45 = var44;

               try {
                  this.я(var44, var1, var24, var25, var28, true);
               } catch (Throwable var38) {
                  if (var44 != null) {
                     try {
                        var45.close();
                     } catch (Throwable var36) {
                        var38.addSuppressed(var36);
                     }
                  }

                  throw var38;
               }

               if (var44 != null) {
                  var44.close();
               }
            }
         }
      }
   }

   private GpuBufferSlice я(
      Vector4f var1,
      Vector4f var2,
      Vector4f var3,
      Vector4f var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      float var11,
      boolean var12,
      boolean var13,
      int var14
   ) {
      MemoryStack var15 = MemoryStack.stackPush();

      GpuBufferSlice var17;
      try {
         ByteBuffer var16 = Std140Builder.onStack(var15, сС)
            .putVec4(var6, var7, var8, (float)var10)
            .putVec4(
               (float)PackedColorMath.red(var9) / 255.0F,
               (float)PackedColorMath.green(var9) / 255.0F,
               (float)PackedColorMath.blue(var9) / 255.0F,
               (float)PackedColorMath.alpha(var9) / 255.0F
            )
            .putVec4(var11, var12 ? 1.0F : 0.0F, var13 ? 1.0F : 0.0F, (float)var14)
            .putVec4(var1.x, var1.y, var1.z, var5)
            .putVec4(var2.x, var2.y, var2.z, 0.0F)
            .putVec4(var3.x, var3.y, var3.z, 0.0F)
            .putVec4(var4.x, var4.y, var4.z, 0.0F)
            .get();
         var17 = GpuStaging.uploadUniforms(var16);
      } catch (Throwable var19) {
         if (var15 != null) {
            try {
               var15.close();
            } catch (Throwable var18) {
               var19.addSuppressed(var18);
            }
         }

         throw var19;
      }

      if (var15 != null) {
         var15.close();
      }

      return var17;
   }

   private static RenderPipeline I(String var0, boolean var1, boolean var2) {
      Builder var3 = RenderPipeline.builder(new Snippet[0])
         .withLocation(Identifier.parse("dimasik:pipeline/world/" + var0 + (var2 ? сЕ0 : "")))
         .withVertexShader(Identifier.parse("dimasik:core/" + var0))
         .withFragmentShader(Identifier.parse("dimasik:core/" + var0))
         .withBindGroupLayout(BindGroupLayouts.PROJECTION)
         .withBindGroupLayout(field_417__BindGroupLayout_aq1je)
         .withColorTargetState(new ColorTargetState(var2 ? BlendFunction.ADDITIVE : BlendFunction.TRANSLUCENT))
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
         .withVertexBinding(0, DefaultVertexFormat.POSITION_TEX)
         .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
         .withCull(!var1);
      if (var2) {
         var3.withShaderDefine(сЕу);
      }

      return var3.build();
   }

   private void я(RenderPass var1, HitGlassBlurRenderer.RenderInputs var2, GpuBuffer var3, GpuBuffer var4, GpuBufferSlice[] var5, boolean var6) {
      GpuSampler var7 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
      var1.setPipeline(var6 ? Еl : Е7);
      var1.setUniform(сЗЖ, RenderSystem.getProjectionMatrixBuffer());
      var1.bindTexture(сЗЭ, var2.sharp(), var7);
      var1.bindTexture(сЗЙ, var2.blurred(), var7);
      if (var5[0] != null) {
         var1.setUniform(сЗФ, var5[0]);
         var1.setVertexBuffer(0, var4.slice());
         var1.draw(6, 1, 0, 0);
      }

      var1.setPipeline(var6 ? Ещ : Еж);
      var1.setUniform(сЗЮ, RenderSystem.getProjectionMatrixBuffer());
      var1.bindTexture(сЗъ, var2.sharp(), var7);
      var1.bindTexture(сЗЛ, var2.blurred(), var7);
      var1.setVertexBuffer(0, var3.slice());

      for (int var8 = var5.length - 1; var8 >= 0; var8--) {
         if (var5[var8] != null) {
            var1.setUniform(сЗO, var5[var8]);
            var1.draw(9216, 1, 0, 0);
         }
      }
   }

   public void йМ() {
      this.field_417__bIQk5pcolAqWVe6r_19ogy1w.Ду();
      if (this.о != null) {
         this.о.close();
         this.о = null;
      }

      if (this.Ъ != null) {
         this.Ъ.close();
         this.Ъ = null;
      }
   }
}
