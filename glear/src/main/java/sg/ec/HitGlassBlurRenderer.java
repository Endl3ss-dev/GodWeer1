package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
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
import sg.ec.compat.FilterMode;
import sg.ec.compat.GpuSampler;
import sg.ec.compat.GpuTextureView;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class HitGlassBlurRenderer {
   private static final String хиГ = new String("SceneSampler");
   private static final String хиЭ = new String("BloomSampler");
   private static final String хиЙ = new String("HitGlassBlur");
   private final String лЫ;
   private TextureTarget В;
   private TextureTarget Ь;
   private TextureTarget У;
   private TextureTarget б;
   private TextureTarget С;
   private TextureTarget д;
   private TextureTarget И;
   private static final float хиШ = 1080.0F;
   private static final float хиР = 0.6F;
   private static final float хиз = 2.5F;
   private static final float хир = 6.0F;
   private static final String хиФ = new String("SceneSampler");
   private static final float хит = 1080.0F;
   private static final float хиА = 0.6F;
   private static final float хиг = 2.5F;
   private static final float хиЖ = 7.0F;
   private static final String хиЮ = new String("dimasik Hit Glass Blur");
   private static final String хиъ = new String("dimasik Composite Hit Glow");
   private static final String хиЛ = new String("dimasik Downsample Hit Glow");
   private static final String хиO = new String("dimasik Clear Hit Glow");
   private static final String хиТ = new String("dimasik/hit_glass_blur");
   private static final String хиЧ = new String("hands_fullscreen");
   private static final String хив = new String("hit_glass_blur");
   private static final String хиж = new String("SceneSampler");
   private static final String хищ = new String("HitGlassBlur");
   private static final String хи7 = new String("dimasik/hit_glow_downsample");
   private static final String хиl = new String("hands_fullscreen");
   private static final String хио = new String("hit_glow_downsample");
   private static final String хиЪ = new String("SceneSampler");
   private static final String хий = new String("dimasik/hit_glow_composite");
   private static final String хиЯ = new String("hands_fullscreen");
   private static final String хиЦ = new String("hit_glow_composite");
   private static final String хи4 = new String("BloomSampler");
   private static final RenderPipeline Зя = RenderPipelineBuilder.create()
      .withLocation(хиТ)
      .withVertexShader(ResourceIdentifiers.core(хиЧ))
      .withFragmentShader(ResourceIdentifiers.core(хив))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(хиж)
      .withUniform(хищ, UniformType.UNIFORM_BUFFER)
      .build();
   private static final RenderPipeline З5 = RenderPipelineBuilder.create()
      .withLocation(хи7)
      .withVertexShader(ResourceIdentifiers.core(хиl))
      .withFragmentShader(ResourceIdentifiers.core(хио))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(хиЪ)
      .build();
   private static final RenderPipeline Зэ = RenderPipelineBuilder.create()
      .withLocation(хий)
      .withVertexShader(ResourceIdentifiers.core(хиЯ))
      .withFragmentShader(ResourceIdentifiers.core(хиЦ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(хи4)
      .build();

   public HitGlassBlurRenderer(String var1) {
      this.лЫ = var1;
   }

   public void 西(HitGlassBlurRenderer.RenderInputs var1) {
      if (var1 != null && var1.glowMask() != null) {
         RenderTarget var2 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
         if (var2 != null && sg.ec.compat.RenderSystem.getColorTextureView(var2) != null) {
            int var3 = Math.max(1, (this.б.width + 3) / 4);
            int var4 = Math.max(1, (this.б.height + 3) / 4);
            this.С = this.西(this.С, this.лЫ + "-glow-small", var3, var4);
            this.д = this.西(this.д, this.лЫ + "-glow-horizontal", var3, var4);
            this.И = this.西(this.И, this.лЫ + "-glow-vertical", var3, var4);
            GpuSampler var5 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
            CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var7 = var6.createRenderPass(() -> хиЛ, sg.ec.compat.RenderSystem.getColorTextureView(this.С), Optional.empty());

            try {
               var7.setPipeline(З5);
               var7.bindTexture(хиГ, var1.glowMask(), var5);
               var7.draw(3, 1, 0, 0);
            } catch (Throwable var14) {
               if (var7 != null) {
                  try {
                     var7.close();
                  } catch (Throwable var12) {
                     var14.addSuppressed(var12);
                  }
               }

               throw var14;
            }

            if (var7 != null) {
               var7.close();
            }

            float var15 = Math.clamp((float)this.б.height / 1080.0F, 0.6F, 2.5F) * 7.0F;
            this.西(this.С, this.д, var15 / (float)this.б.width, 0.0F);
            this.西(this.д, this.И, 0.0F, var15 / (float)this.б.height);
            RenderPass var8 = var6.createRenderPass(() -> хиъ, sg.ec.compat.RenderSystem.getColorTextureView(var2), Optional.empty());

            try {
               var8.setPipeline(Зэ);
               var8.bindTexture(хиЭ, sg.ec.compat.RenderSystem.getColorTextureView(this.И), var5);
               var8.draw(3, 1, 0, 0);
            } catch (Throwable var13) {
               if (var8 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var11) {
                     var13.addSuppressed(var11);
                  }
               }

               throw var13;
            }

            if (var8 != null) {
               var8.close();
            }
         }
      }
   }

   public TextureTarget Ь() {
      RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      if (var1 != null && sg.ec.compat.RenderSystem.getColorTexture(var1) != null && sg.ec.compat.RenderSystem.getColorTextureView(var1) != null) {
         if (this.В == null || this.В.width != var1.width || this.В.height != var1.height) {
            if (this.В != null) {
               this.В.destroyBuffers();
            }

            this.В = new TextureTarget(this.лЫ, var1.width, var1.height, false, GpuFormat.RGBA8_UNORM);
         }

         if (sg.ec.compat.RenderSystem.getColorTexture(this.В) != null && sg.ec.compat.RenderSystem.getColorTextureView(this.В) != null) {
            RenderSystem.getDevice()
               .createCommandEncoder()
               .copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(var1), sg.ec.compat.RenderSystem.getColorTexture(this.В), 0, 0, 0, 0, 0, var1.width, var1.height);
            return this.В;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void 西(TextureTarget var1, TextureTarget var2, float var3, float var4) {
      MemoryStack var5 = MemoryStack.stackPush();

      try {
         GpuBufferSlice var6 = GpuStaging.uploadUniforms(Std140Builder.onStack(var5, 16).putVec4(var3, var4, 0.0F, 0.0F).get());
         RenderPass var7 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> хиЮ, sg.ec.compat.RenderSystem.getColorTextureView(var2), Optional.empty());

         try {
            var7.setPipeline(Зя);
            var7.setUniform(хиЙ, var6);
            var7.bindTexture(хиФ, sg.ec.compat.RenderSystem.getColorTextureView(var1), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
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

   private TextureTarget 西(TextureTarget var1, String var2, int var3, int var4) {
      if (var1 == null) {
         return new TextureTarget(var2, var3, var4, false, GpuFormat.RGBA8_UNORM);
      } else {
         if (var1.width != var3 || var1.height != var4) {
            var1.resize(var3, var4);
         }

         return var1;
      }
   }

   public HitGlassBlurRenderer.RenderInputs 西(boolean var1) {
      TextureTarget var2 = this.Ь();
      if (var2 == null) {
         return null;
      } else {
         int var3 = Math.max(1, (var2.width + 1) / 2);
         int var4 = Math.max(1, (var2.height + 1) / 2);
         this.Ь = this.西(this.Ь, this.лЫ + "-blur-horizontal", var3, var4);
         this.У = this.西(this.У, this.лЫ + "-blur-vertical", var3, var4);
         float var5 = Math.clamp((float)var2.height / 1080.0F, 0.6F, 2.5F) * 6.0F;
         this.西(var2, this.Ь, var5 / (float)var2.width, 0.0F);
         this.西(this.Ь, this.У, 0.0F, var5 / (float)var2.height);
         if (var1) {
            this.б = this.西(this.б, this.лЫ + "-glow-mask", var2.width, var2.height);
            RenderPass var6 = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> хиO, sg.ec.compat.RenderSystem.getColorTextureView(this.б), Optional.of(new Vector4f()));
            if (var6 != null) {
               var6.close();
            }
         }

         return new HitGlassBlurRenderer.RenderInputs(sg.ec.compat.RenderSystem.getColorTextureView(var2), sg.ec.compat.RenderSystem.getColorTextureView(this.У), var1 ? sg.ec.compat.RenderSystem.getColorTextureView(this.б) : null);
      }
   }

   public void Ду() {
      if (this.В != null) {
         this.В.destroyBuffers();
         this.В = null;
      }

      if (this.Ь != null) {
         this.Ь.destroyBuffers();
         this.Ь = null;
      }

      if (this.У != null) {
         this.У.destroyBuffers();
         this.У = null;
      }

      if (this.б != null) {
         this.б.destroyBuffers();
         this.б = null;
      }

      if (this.С != null) {
         this.С.destroyBuffers();
         this.С = null;
      }

      if (this.д != null) {
         this.д.destroyBuffers();
         this.д = null;
      }

      if (this.И != null) {
         this.И.destroyBuffers();
         this.И = null;
      }
   }

   public static record RenderInputs(GpuTextureView sharp, GpuTextureView blurred, GpuTextureView glowMask) {
   }
}
