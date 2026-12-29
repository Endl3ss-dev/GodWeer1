package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBuffer;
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
import java.nio.ByteBuffer;
import java.util.Optional;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class EntityEspGlowRenderer implements MinecraftAccess, AutoCloseable {
   private static final int Н6 = 32;
   private static final int Н8 = 0;
   private static final String Зъю = new String("InSampler");
   private static final String Зъм = new String("BloomSampler");
   private static final String Зъь = new String("MaskSampler");
   private static TextureTarget р;
   private static TextureTarget Г;
   private static GpuBuffer г;
   private static GpuBuffer Ж;
   private static GpuBuffer Э;
   private static final float Зъ8 = 12.0F;
   private static final String Зъи = new String("EspOuterGlow");
   private static final String Зъе = new String("InSampler");
   private static final String ЗъМ = new String("EspBlur");
   private static final String Зъч = new String("entityEspOtherBlurHorizontalUniforms");
   private static final String Зъп = new String("entityEspOtherBlurVerticalUniforms");
   private static final String ЗъЫ = new String("entityEspOtherGlowUniforms");
   private static final String ЗъК = new String("entity-esp-other-blur-horizontal");
   private static final String Зъ弟 = new String("entity-esp-other-blur-vertical");
   private static final String Зъб = new String("entityEspOtherBlur");
   private static final float Зъ诶 = 0.5F;
   private static final float ЗъБ = 0.5F;
   private static final float Зъ西 = 0.5F;
   private static final String ЗъС = new String("entityEspOtherGlow");
   private static final String Зъд = new String("entityEspOtherMask");
   private static final float ЗъО = 255.0F;
   private static final float ЗъВ = 255.0F;
   private static final float ЗъЬ = 255.0F;
   private static final float ЗъУ = 255.0F;
   private static final String ЗъИ = new String("dimasik/entity_esp_other_mask");
   private static final String Зъ9 = new String("hands_fullscreen");
   private static final String Зък = new String("entity_esp_mask");
   private static final String Зъ3 = new String("InSampler");
   private static final String Зъ衣 = new String("dimasik/entity_esp_other_blur");
   private static final String ЗъХ = new String("hands_fullscreen");
   private static final String Зъ1 = new String("entity_esp_gaussian_blur");
   private static final String Зън = new String("EspBlur");
   private static final String Зъ_ = new String("InSampler");
   private static final String Зъ0 = new String("dimasik/entity_esp_other_glow");
   private static final String Зъу = new String("hands_fullscreen");
   private static final String ЗъI = new String("entity_esp_outer_glow");
   private static final String Зъы = new String("EspOuterGlow");
   private static final String Зъш = new String("BloomSampler");
   private static final String Зъц = new String("MaskSampler");
   private static final RenderPipeline Б = RenderPipelineBuilder.create()
      .withLocation(ЗъИ)
      .withVertexShader(ResourceIdentifiers.core(Зъ9))
      .withFragmentShader(ResourceIdentifiers.core(Зък))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(Зъ3)
      .build();
   private static final RenderPipeline 西 = RenderPipelineBuilder.create()
      .withLocation(Зъ衣)
      .withVertexShader(ResourceIdentifiers.core(ЗъХ))
      .withFragmentShader(ResourceIdentifiers.core(Зъ1))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(Зън, UniformType.UNIFORM_BUFFER)
      .withSampler(Зъ_)
      .build();
   private static final RenderPipeline К = RenderPipelineBuilder.create()
      .withLocation(Зъ0)
      .withVertexShader(ResourceIdentifiers.core(Зъу))
      .withFragmentShader(ResourceIdentifiers.core(ЗъI))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(Зъы, UniformType.UNIFORM_BUFFER)
      .withSampler(Зъш)
      .withSampler(Зъц)
      .build();

   private static void method_30(CommandEncoder var0, RenderTarget var1, int var2, float var3, float var4, boolean var5, float var6, int var7, float var8) {
      Э = Е(Э, 80, ЗъЫ);
      float var9 = Е(var2);
      float sx = ш(var2);
      float sxx = method_36(var2);
      MemoryStack sxxx = MemoryStack.stackPush();

      try {
         ByteBuffer sxxxx = Std140Builder.onStack(sxxx, 80)
            .putVec4(var3, var5 ? 1.0F : 0.0F, var4, var6)
            .putVec4(var9, sx, sxx, 1.0F)
            .putVec4(var9 * 0.5F, sx * 0.5F, sxx * 0.5F, var8)
            .putVec4(Е(var7), ш(var7), method_36(var7), п(var7))
            .putVec4((float)var1.width, (float)var1.height, var8, 0.0F)
            .get();
         var0.writeToBuffer(Э.slice(), sxxxx);
      } catch (Throwable var16) {
         if (sxxx != null) {
            try {
               sxxx.close();
            } catch (Throwable var15) {
               var16.addSuppressed(var15);
            }
         }

         throw var16;
      }

      if (sxxx != null) {
         sxxx.close();
      }
   }

   private static float method_36(int var0) {
      return (float)(var0 & 0xFF) / 255.0F;
   }

   private static boolean method_30(RenderTarget var0) {
      return var0 != null && sg.ec.compat.RenderSystem.getColorTextureView(var0) != null;
   }

   private static float п(int var0) {
      return (float)(var0 >>> 24 & 0xFF) / 255.0F;
   }

   private static GpuBuffer Е(GpuBuffer var0, int var1, String var2) {
      return var0 != null && !var0.isClosed() ? var0 : RenderSystem.getDevice().createBuffer(() -> var2, 136, (long)var1);
   }

   @Override
   public void close() {
      if (р != null) {
         р.destroyBuffers();
         р = null;
      }

      if (Г != null) {
         Г.destroyBuffers();
         Г = null;
      }

      if (г != null) {
         г.close();
         г = null;
      }

      if (Ж != null) {
         Ж.close();
         Ж = null;
      }

      if (Э != null) {
         Э.close();
         Э = null;
      }
   }

   public static void method_30(RenderTarget var0, RenderTarget var1, int var2, float var3, float var4, float var5) {
      method_30(var0, var1, var2, var3, var4, var5, false, 0.0F, 0, 0.0F);
   }

   private static void method_30(CommandEncoder var0, int var1, int var2, float var3) {
      г = Е(г, 32, Зъч);
      Ж = Е(Ж, 32, Зъп);
      MemoryStack var4 = MemoryStack.stackPush();

      try {
         ByteBuffer var5 = Std140Builder.onStack(var4, 32).putVec2(1.0F / (float)var1, 1.0F / (float)var2).putVec2(1.0F, 0.0F).putFloat(var3).align(16).get();
         var0.writeToBuffer(г.slice(), var5);
         ByteBuffer var6 = Std140Builder.onStack(var4, 32).putVec2(1.0F / (float)var1, 1.0F / (float)var2).putVec2(0.0F, 1.0F).putFloat(var3).align(16).get();
         var0.writeToBuffer(Ж.slice(), var6);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   public static void method_30(
      RenderTarget var0, RenderTarget var1, int var2, float var3, float var4, float var5, boolean var6, float var7, int var8, float var9
   ) {
      if (method_30(var0) && method_30(var1)) {
         int var10 = Math.max(1, var0.width / 2);
         int var11 = Math.max(1, var0.height / 2);
         float var12 = Math.clamp(var3, 1.0F, 12.0F);
         щ(var10, var11);
         CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
         method_30(var13, var10, var11, var12);
         method_30(var13, var0, var2, var4, var5, var6, var7, var8, var9);
         RenderPass var14 = var13.createRenderPass(() -> Зъд, sg.ec.compat.RenderSystem.getColorTextureView(р), Optional.of(new Vector4f(0.0F)));

         try {
            var14.setPipeline(Б);
            var14.bindTexture(Зъю, sg.ec.compat.RenderSystem.getColorTextureView(var0), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var14.draw(3, 1, 0, 0);
         } catch (Throwable var20) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var18) {
                  var20.addSuppressed(var18);
               }
            }

            throw var20;
         }

         if (var14 != null) {
            var14.close();
         }

         Е(var13, р, Г, г);
         Е(var13, Г, р, Ж);
         var14 = var13.createRenderPass(() -> ЗъС, sg.ec.compat.RenderSystem.getColorTextureView(var1), Optional.empty());

         try {
            var14.setPipeline(К);
            var14.bindTexture(Зъм, sg.ec.compat.RenderSystem.getColorTextureView(р), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var14.bindTexture(Зъь, sg.ec.compat.RenderSystem.getColorTextureView(var0), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var14.setUniform(Зъи, Э);
            var14.draw(3, 1, 0, 0);
         } catch (Throwable var19) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var17) {
                  var19.addSuppressed(var17);
               }
            }

            throw var19;
         }

         if (var14 != null) {
            var14.close();
         }
      }
   }

   private static float Е(int var0) {
      return (float)(var0 >>> 16 & 0xFF) / 255.0F;
   }

   private static float ш(int var0) {
      return (float)(var0 >>> 8 & 0xFF) / 255.0F;
   }

   private static void щ(int var0, int var1) {
      if (р == null || Г == null) {
         р = new TextureTarget(ЗъК, var0, var1, false, GpuFormat.RGBA8_UNORM);
         Г = new TextureTarget(Зъ弟, var0, var1, false, GpuFormat.RGBA8_UNORM);
      } else if (р.width != var0 || р.height != var1) {
         р.resize(var0, var1);
         Г.resize(var0, var1);
      }
   }

   private static void Е(CommandEncoder var0, RenderTarget var1, RenderTarget var2, GpuBuffer var3) {
      RenderPass var4 = var0.createRenderPass(() -> Зъб, sg.ec.compat.RenderSystem.getColorTextureView(var2), Optional.of(new Vector4f(0.0F)));

      try {
         var4.setPipeline(西);
         var4.bindTexture(Зъе, sg.ec.compat.RenderSystem.getColorTextureView(var1), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var4.setUniform(ЗъМ, var3);
         var4.draw(3, 1, 0, 0);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }
}
