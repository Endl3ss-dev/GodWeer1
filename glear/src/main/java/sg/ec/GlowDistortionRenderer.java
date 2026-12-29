package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.IndexType;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBuffer;
import sg.ec.compat.GpuBufferSlice;
import sg.ec.compat.Std140Builder;
import sg.ec.compat.BlendFunction;
import sg.ec.compat.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import sg.ec.compat.CompareOp;
import sg.ec.compat.UniformType;
import sg.ec.compat.CommandEncoder;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.AutoStorageIndexBuffer;
import sg.ec.compat.FilterMode;
import sg.ec.compat.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import sg.ec.compat.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class GlowDistortionRenderer implements MinecraftAccess {
   private static final String field_32_39 = new String("dead_chams");
   private static final String field_32_43a = new String("target_esp_rhomb_distortion_mask");
   private static final String field_32_33 = new String("SceneSampler");
   private static final String field_32_8863 = new String("GlowSampler");
   private TextureTarget ь;
   private TextureTarget и;
   private static final String field_32_425 = new String("GlowDistortion");
   private static final String field_32_31 = new String("glow-distortion-scene");
   private static final String field_32_43d = new String("glow-distortion-mask");
   private static final String field_32_5f = new String("glowDistortionComposite");
   private static final String field_32_30 = new String("glowDistortionMask");
   private static final String field_32_443 = new String("dimasik/glow_distortion_mask");
   private static final String field_32_49 = new String("dimasik/glow_distortion_mask_triangles");
   private static final String field_32_44b = new String("dimasik/glow_distortion");
   private static final String field_32_448 = new String("hands_fullscreen");
   private static final String field_32_446 = new String("target_esp_rhomb_distortion");
   private static final String field_36_415 = new String("GlowDistortion");
   private static final String field_36_417 = new String("SceneSampler");
   private static final String field_36_41d = new String("GlowSampler");
   public static final GlowDistortionRenderer З = new GlowDistortionRenderer();
   private static final RenderPipeline Ец = У(field_32_443, PrimitiveTopology.QUADS);
   private static final RenderPipeline ЗЕ = У(field_32_49, PrimitiveTopology.TRIANGLES);
   private static final RenderPipeline ЗЗ = RenderPipelineBuilder.create()
      .withLocation(field_32_44b)
      .withVertexShader(ResourceIdentifiers.core(field_32_448))
      .withFragmentShader(ResourceIdentifiers.core(field_32_446))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(field_36_415, UniformType.UNIFORM_BUFFER)
      .withSampler(field_36_417)
      .withSampler(field_36_41d)
      .build();

   public void У(BufferBuilder var1, float var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         try {
            if (var2 <= 0.0F) {
               return;
            }

            DrawState sx = var3.drawState();
            int sxx = sx.indexCount();
            AutoStorageIndexBuffer sxxx = RenderSystem.getSequentialBuffer(sx.primitiveTopology());
            GpuBuffer sxxxx = sxxx.getBuffer(sxx);
            IndexType sxxxxx = sxxx.type();
            GpuBufferSlice sxxxxxx = GpuStaging.uploadVertices(var3.vertexBuffer(), sx.format().getVertexSize());
            this.У(sxxxxxx, sxxxx, sxxxxx, sxx, var2, sx.primitiveTopology());
         } finally {
            var3.close();
         }
      }
   }

   public void У(RenderTarget var1, float var2) {
      if (!(var2 <= 0.0F)) {
         RenderTarget var3 = MC.gameRenderer.mainRenderTarget();
         if (var3 != null && sg.ec.compat.RenderSystem.getColorTextureView(var3) != null && var1 != null && sg.ec.compat.RenderSystem.getColorTextureView(var1) != null) {
            this.У(var3.width, var3.height, false);
            this.У(var1, var3, var2, RenderSystem.getDevice().createCommandEncoder());
         }
      }
   }

   private static RenderPipeline У(String var0, PrimitiveTopology var1) {
      return RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(var0)
         .withVertexShader(ResourceIdentifiers.core(field_32_39))
         .withFragmentShader(ResourceIdentifiers.core(field_32_43a))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, var1)
         .build();
   }

   private void У(GpuBufferSlice var1, GpuBuffer var2, IndexType var3, int var4, float var5, PrimitiveTopology var6) {
      RenderTarget var7 = MC.gameRenderer.mainRenderTarget();
      if (var7 != null && sg.ec.compat.RenderSystem.getColorTextureView(var7) != null && var4 > 0 && !(var5 <= 0.0F)) {
         this.У(var7.width, var7.height, true);
         CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
         RenderPass var9 = var8.createRenderPass(() -> field_32_30, sg.ec.compat.RenderSystem.getColorTextureView(this.ь), Optional.of(new Vector4f(0.0F)));

         try {
            RenderSystem.bindDefaultUniforms(var9);
            var9.setPipeline(var6 == PrimitiveTopology.TRIANGLES ? ЗЕ : Ец);
            var9.setVertexBuffer(0, var1);
            var9.setIndexBuffer(var2, var3);
            var9.drawIndexed(var4, 1, 0, 0, 0);
         } catch (Throwable var13) {
            if (var9 != null) {
               try {
                  var9.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var9 != null) {
            var9.close();
         }

         this.У(this.ь, var7, var5, var8);
      }
   }

   public void У(GpuBuffer var1, GpuBuffer var2, IndexType var3, int var4, float var5, PrimitiveTopology var6) {
      this.У(var1.slice(), var2, var3, var4, var5, var6);
   }

   public void У(GpuBuffer var1, GpuBuffer var2, IndexType var3, int var4, float var5) {
      this.У(var1, var2, var3, var4, var5, PrimitiveTopology.QUADS);
   }

   private void У(RenderTarget var1, RenderTarget var2, float var3, CommandEncoder var4) {
      var4.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(var2), sg.ec.compat.RenderSystem.getColorTexture(this.и), 0, 0, 0, 0, 0, var2.width, var2.height);
      MemoryStack var5 = MemoryStack.stackPush();

      try {
         ByteBuffer var6 = Std140Builder.onStack(var5, 16).putFloat(var3).align(16).get();
         GpuBufferSlice var7 = GpuStaging.uploadUniforms(var6);
         RenderPass var8 = var4.createRenderPass(() -> field_32_5f, sg.ec.compat.RenderSystem.getColorTextureView(var2), Optional.empty());

         try {
            var8.setPipeline(ЗЗ);
            var8.bindTexture(field_32_33, sg.ec.compat.RenderSystem.getColorTextureView(this.и), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var8.bindTexture(field_32_8863, sg.ec.compat.RenderSystem.getColorTextureView(var1), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var8.setUniform(field_32_425, var7);
            var8.draw(3, 1, 0, 0);
         } catch (Throwable var13) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var8 != null) {
            var8.close();
         }
      } catch (Throwable var14) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var11) {
               var14.addSuppressed(var11);
            }
         }

         throw var14;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   private void У(int var1, int var2, boolean var3) {
      if (this.и == null) {
         this.и = new TextureTarget(field_32_31, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.и.width != var1 || this.и.height != var2) {
         this.и.resize(var1, var2);
      }

      if (var3) {
         if (this.ь == null) {
            this.ь = new TextureTarget(field_32_43d, var1, var2, false, GpuFormat.RGBA8_UNORM);
         } else if (this.ь.width != var1 || this.ь.height != var2) {
            this.ь.resize(var1, var2);
         }
      }
   }

   private GlowDistortionRenderer() {
   }
}
