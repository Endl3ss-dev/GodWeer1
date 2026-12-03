package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class ChamsGlowRenderer implements AutoCloseable {
   private final RenderPipeline Зр;
   private final RenderPipeline ЗГ;
   private TextureTarget Ы;
   private final TextureTarget[] Н;
   private final GpuBuffer[] с;
   private GpuBuffer м;
   private static final String field_34_433 = new String("dimasik/chams_glow_blur");
   private static final String field_34_416 = new String("hands_fullscreen");
   private static final String field_34_42d = new String("hands_gaussian");
   private static final String field_34_419 = new String("HandsBlur");
   private static final String field_34_424 = new String("Sampler0");
   private static final String field_34_42e = new String("dimasik/chams_glow");
   private static final String field_34_44a = new String("hands_fullscreen");
   private static final String field_34_41b = new String("chams_glow");
   private static final String field_34_4f = new String("ChamsGlow");
   private static final String field_34_422 = new String("MaskSampler");
   private static final String field_34_427 = new String("NearSampler");
   private static final String field_34_432 = new String("WideSampler");
   private static final String field_34_436 = new String("Chams emission");
   private static final float field_34_449 = 1.5F;
   private static final float field_34_37 = 1.5F;
   private static final long field_34_6c = 16L;
   private static final String field_34_43e = new String("ChamsGlow");
   private static final String field_34_42a = new String("MaskSampler");
   private static final String field_34_439 = new String("NearSampler");
   private static final String field_34_42f = new String("WideSampler");
   private static final long field_34_426 = 48L;
   private static final float field_34_34 = 0.19967563F;
   private static final float field_34_44f = 0.2973225F;
   private static final float field_34_35 = 0.09184834F;
   private static final float field_34_44d = 0.01099133F;
   private static final float field_34_32 = 1.4073334F;
   private static final float field_34_36 = 3.294215F;
   private static final float field_34_38 = 5.201813F;
   private static final String field_34_44e = new String("HandsBlur");
   private static final String field_34_43c = new String("Sampler0");
   private static final String field_34_44c = new String("Chams glow blur");
   private static final String field_34_438 = new String("Chams glow blur settings");
   private static final String field_34_435 = new String("Chams glow composite");
   private static final String field_34_41c = new String("Chams glow settings");

   private void п(CommandEncoder var1, int var2, TextureTarget var3, TextureTarget var4, float var5, float var6) {
      if (this.с[var2] == null || this.с[var2].isClosed()) {
         this.с[var2] = RenderSystem.getDevice().createBuffer(() -> field_34_438, 136, 48L);
      }

      MemoryStack var7 = MemoryStack.stackPush();

      try {
         var1.writeToBuffer(
            this.с[var2].slice(),
            Std140Builder.onStack(var7, 48)
               .putVec4(var5, var6, 0.0F, 0.0F)
               .putVec4(0.19967563F, 0.2973225F, 0.09184834F, 0.01099133F)
               .putVec4(1.4073334F, 3.294215F, 5.201813F, 0.0F)
               .get()
         );
      } catch (Throwable var13) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var11) {
               var13.addSuppressed(var11);
            }
         }

         throw var13;
      }

      if (var7 != null) {
         var7.close();
      }

      RenderPass var14 = var1.createRenderPass(() -> field_34_44c, var4.getColorTextureView(), Optional.empty());

      try {
         var14.setPipeline(this.Зр);
         var14.setUniform(field_34_44e, this.с[var2]);
         var14.bindTexture(field_34_43c, var3.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var14.draw(3, 1, 0, 0);
      } catch (Throwable var12) {
         if (var14 != null) {
            try {
               var14.close();
            } catch (Throwable var10) {
               var12.addSuppressed(var10);
            }
         }

         throw var12;
      }

      if (var14 != null) {
         var14.close();
      }
   }

   @Override
   public void close() {
      if (this.Ы != null) {
         this.Ы.destroyBuffers();
      }

      this.Ы = null;

      for (int var1 = 0; var1 < this.Н.length; var1++) {
         if (this.Н[var1] != null) {
            this.Н[var1].destroyBuffers();
         }

         this.Н[var1] = null;
         if (this.с[var1] != null && !this.с[var1].isClosed()) {
            this.с[var1].close();
         }

         this.с[var1] = null;
      }

      if (this.м != null && !this.м.isClosed()) {
         this.м.close();
      }

      this.м = null;
   }

   public void Б(RenderTarget var1) {
      if (this.Ы == null) {
         this.Ы = new TextureTarget(field_34_436, var1.width, var1.height, false, GpuFormat.RGBA16_FLOAT);
      } else if (this.Ы.width != var1.width || this.Ы.height != var1.height) {
         this.Ы.resize(var1.width, var1.height);
      }

      RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.Ы.getColorTexture(), new Vector4f());

      for (int var2 = 0; var2 < this.Н.length; var2++) {
         int var3 = var2 < 2 ? 2 : 4;
         int var4 = Math.max(1, (var1.width + var3 - 1) / var3);
         int var5 = Math.max(1, (var1.height + var3 - 1) / var3);
         if (this.Н[var2] == null) {
            this.Н[var2] = new TextureTarget("Chams glow " + var2, var4, var5, false, GpuFormat.RGBA16_FLOAT);
         } else if (this.Н[var2].width != var4 || this.Н[var2].height != var5) {
            this.Н[var2].resize(var4, var5);
         }
      }
   }

   public ChamsGlowRenderer() {
      this.Зр = RenderPipelineBuilder.create()
         .withLocation(field_34_433)
         .withVertexShader(ResourceIdentifiers.core(field_34_416))
         .withFragmentShader(ResourceIdentifiers.core(field_34_42d))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withColorFormat(GpuFormat.RGBA16_FLOAT)
         .withUniform(field_34_419, UniformType.UNIFORM_BUFFER)
         .withSampler(field_34_424)
         .build();
      this.ЗГ = RenderPipelineBuilder.create()
         .withLocation(field_34_42e)
         .withVertexShader(ResourceIdentifiers.core(field_34_44a))
         .withFragmentShader(ResourceIdentifiers.core(field_34_41b))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ZERO, BlendFactor.ONE))
         .withUniform(field_34_4f, UniformType.UNIFORM_BUFFER)
         .withSampler(field_34_422)
         .withSampler(field_34_427)
         .withSampler(field_34_432)
         .build();
      this.Н = new TextureTarget[4];
      this.с = new GpuBuffer[4];
   }

   public TextureTarget п() {
      return this.Ы;
   }

   public void к(RenderTarget var1, float var2, float var3) {
      if (this.Ы != null) {
         CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
         this.п(var4, 0, this.Ы, this.Н[0], var3 / (float)this.Н[0].width, 0.0F);
         this.п(var4, 1, this.Н[0], this.Н[1], 0.0F, var3 / (float)this.Н[1].height);
         this.п(var4, 2, this.Н[1], this.Н[2], var3 * 1.5F / (float)this.Н[2].width, 0.0F);
         this.п(var4, 3, this.Н[2], this.Н[3], 0.0F, var3 * 1.5F / (float)this.Н[3].height);
         if (this.м == null || this.м.isClosed()) {
            this.м = RenderSystem.getDevice().createBuffer(() -> field_34_41c, 136, 16L);
         }

         MemoryStack var5 = MemoryStack.stackPush();

         try {
            var4.writeToBuffer(this.м.slice(), Std140Builder.onStack(var5, 16).putVec4(var2, 0.0F, 0.0F, 0.0F).get());
         } catch (Throwable var11) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var9) {
                  var11.addSuppressed(var9);
               }
            }

            throw var11;
         }

         if (var5 != null) {
            var5.close();
         }

         RenderPass var12 = var4.createRenderPass(() -> field_34_435, var1.getColorTextureView(), Optional.empty());

         try {
            var12.setPipeline(this.ЗГ);
            var12.setUniform(field_34_43e, this.м);
            GpuSampler var6 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            var12.bindTexture(field_34_42a, this.Ы.getColorTextureView(), var6);
            var12.bindTexture(field_34_439, this.Н[1].getColorTextureView(), var6);
            var12.bindTexture(field_34_42f, this.Н[3].getColorTextureView(), var6);
            var12.draw(3, 1, 0, 0);
         } catch (Throwable var10) {
            if (var12 != null) {
               try {
                  var12.close();
               } catch (Throwable var8) {
                  var10.addSuppressed(var8);
               }
            }

            throw var10;
         }

         if (var12 != null) {
            var12.close();
         }
      }
   }
}
