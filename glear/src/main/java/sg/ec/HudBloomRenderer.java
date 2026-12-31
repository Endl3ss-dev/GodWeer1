package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class HudBloomRenderer implements AutoCloseable {
   private final RenderPipeline Еи;
   private final RenderPipeline Ее;
   private TextureTarget о;
   private TextureTarget Ъ;
   private TextureTarget й;
   private TextureTarget Я;
   private TextureTarget Ц;
   private static final String field_37_439 = new String("dimasik/hud_bloom_gaussian");
   private static final String field_37_42f = new String("hands_fullscreen");
   private static final String field_37_426 = new String("hands_gaussian");
   private static final String field_37_34 = new String("HandsBlur");
   private static final String field_37_44f = new String("Sampler0");
   private static final String field_37_35 = new String("dimasik/hud_bloom_composite");
   private static final String field_37_44d = new String("hands_fullscreen");
   private static final String field_37_32 = new String("hit_glow_composite");
   private static final String field_37_36 = new String("BloomSampler");
   private static final String field_37_38 = new String("HUD bloom emission");
   private static final String field_37_44e = new String("HUD bloom near horizontal");
   private static final String field_37_43c = new String("HUD bloom near glow");
   private static final String field_37_44c = new String("HUD bloom far horizontal");
   private static final String field_37_438 = new String("HUD bloom far glow");
   private static final float field_37_435 = 6.0F;
   private static final float field_37_41c = 0.19967563F;
   private static final float field_37_447 = 0.2973225F;
   private static final float field_37_43f = 0.09184834F;
   private static final float field_37_42b = 0.01099133F;
   private static final float field_37_8bf6 = 1.4073334F;
   private static final float field_37_411 = 3.294215F;
   private static final float field_37_897f = 5.201813F;
   private static final String field_37_41a = new String("HandsBlur");
   private static final String field_37_5f1f = new String("Sampler0");
   private static final String field_37_41e = new String("BloomSampler");
   private static final String field_37_412 = new String("Add HUD bloom light");
   private static final String field_37_42c = new String("Gaussian HUD bloom");
   private static final String field_37_423 = new String("Clear HUD bloom emission");

   private void method_33(TextureTarget var1) {
      RenderTarget var2 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      RenderPass sx = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> field_37_412, var2.getColorTextureView(), Optional.empty());

      try {
         sx.setPipeline(this.Ее);
         sx.bindTexture(field_37_41e, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         sx.draw(3, 1, 0, 0);
      } catch (Throwable var7) {
         if (sx != null) {
            try {
               sx.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (sx != null) {
         sx.close();
      }
   }

   private TextureTarget у(TextureTarget var1, String var2, int var3, int var4) {
      if (var1 == null) {
         return new TextureTarget(var2, var3, var4, false, GpuFormat.RGBA8_UNORM);
      } else {
         if (var1.width != var3 || var1.height != var4) {
            var1.resize(var3, var4);
         }

         return var1;
      }
   }

   @Override
   public void close() {
      if (this.о != null) {
         this.о.destroyBuffers();
      }

      if (this.Ъ != null) {
         this.Ъ.destroyBuffers();
      }

      if (this.й != null) {
         this.й.destroyBuffers();
      }

      if (this.Я != null) {
         this.Я.destroyBuffers();
      }

      if (this.Ц != null) {
         this.Ц.destroyBuffers();
      }

      this.о = this.Ъ = this.й = this.Я = this.Ц = null;
   }

   public void Н弟(float var1) {
      GuiDrawing.setRenderTarget((RenderTarget)null);
      this.у(this.о, this.Ъ, var1 / (float)this.о.width, 0.0F);
      this.у(this.Ъ, this.й, 0.0F, var1 / (float)this.о.height);
      this.method_33(this.й);
   }

   public HudBloomRenderer() {
      this.Еи = RenderPipelineBuilder.create()
         .withLocation(field_37_439)
         .withVertexShader(ResourceIdentifiers.core(field_37_42f))
         .withFragmentShader(ResourceIdentifiers.core(field_37_426))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(field_37_34, UniformType.UNIFORM_BUFFER)
         .withSampler(field_37_44f)
         .build();
      this.Ее = RenderPipelineBuilder.create()
         .withLocation(field_37_35)
         .withVertexShader(ResourceIdentifiers.core(field_37_44d))
         .withFragmentShader(ResourceIdentifiers.core(field_37_32))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withSampler(field_37_36)
         .build();
   }

   public void method_38_38() {
      RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      this.о = this.у(this.о, field_37_38, var1.width, var1.height);
      int var2 = Math.max(1, (var1.width + 1) / 2);
      int var3 = Math.max(1, (var1.height + 1) / 2);
      int var4 = Math.max(1, (var1.width + 3) / 4);
      int var5 = Math.max(1, (var1.height + 3) / 4);
      this.Ъ = this.у(this.Ъ, field_37_44e, var2, var3);
      this.й = this.у(this.й, field_37_43c, var2, var3);
      this.Я = this.у(this.Я, field_37_44c, var4, var5);
      this.Ц = this.у(this.Ц, field_37_438, var4, var5);
      GuiDrawing.setLightningBlend(false);
      GuiDrawing.setRenderTarget(this.о);
      RenderPass var6 = RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(() -> field_37_423, this.о.getColorTextureView(), Optional.of(new Vector4f()));
      if (var6 != null) {
         var6.close();
      }
   }

   public void Н8(float var1) {
      GuiDrawing.setRenderTarget((RenderTarget)null);
      float var2 = 2.0F * var1;
      float var3 = 6.0F * var1;
      this.у(this.о, this.Ъ, var2 / (float)this.о.width, 0.0F);
      this.у(this.Ъ, this.й, 0.0F, var2 / (float)this.о.height);
      this.у(this.й, this.Я, var3 / (float)this.о.width, 0.0F);
      this.у(this.Я, this.Ц, 0.0F, var3 / (float)this.о.height);
      this.method_33(this.й);
      this.method_33(this.Ц);
   }

   private void у(TextureTarget var1, TextureTarget var2, float var3, float var4) {
      MemoryStack var5 = MemoryStack.stackPush();

      try {
         GpuBufferSlice var6 = GpuStaging.uploadUniforms(
            Std140Builder.onStack(var5, 48)
               .putVec4(var3, var4, 0.0F, 0.0F)
               .putVec4(0.19967563F, 0.2973225F, 0.09184834F, 0.01099133F)
               .putVec4(1.4073334F, 3.294215F, 5.201813F, 0.0F)
               .get()
         );
         RenderPass var7 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> field_37_42c, var2.getColorTextureView(), Optional.empty());

         try {
            var7.setPipeline(this.Еи);
            var7.setUniform(field_37_41a, var6);
            var7.bindTexture(field_37_5f1f, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var7.draw(3, 1, 0, 0);
         } catch (Throwable var12) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (var7 != null) {
            var7.close();
         }
      } catch (Throwable var13) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var10) {
               var13.addSuppressed(var10);
            }
         }

         throw var13;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   public RenderTarget у() {
      return this.о;
   }
}
