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
import sg.ec.compat.GpuBufferSlice$MappedView;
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
import java.util.function.Consumer;
import org.joml.Vector2f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class ViewModelEditorRenderer {
   private static final String ЗУт = new String("view-model-editor-hands");
   private static final String ЗУА = new String("view-model-editor-items");
   private TextureTarget к;
   private TextureTarget field_33;
   private GpuBuffer Б;
   private GpuBuffer 西;
   private boolean П2;
   private boolean П6;
   private static final String ЗУФ = new String("HandSampler");
   private static final String ЗУЮ = new String("ItemSampler");
   private static final float ЗУг = 255.0F;
   private static final float ЗУЖ = 255.0F;
   private static final float ЗУЭ = 255.0F;
   private static final float ЗУЙ = 255.0F;
   private static final String ЗУъ = new String("HandDepthSampler");
   private static final String ЗУЛ = new String("ItemDepthSampler");
   private static final String ЗУO = new String("ViewModelEditor");
   private static final String ЗУТ = new String("viewModelEditorHitReadback");
   private static final String ЗУЧ = new String("viewModelEditorComposite");
   private static final String ЗУв = new String("viewModelEditorUniforms");
   private static final String ЗУж = new String("dimasik/view_model_editor");
   private static final String ЗУщ = new String("hands_fullscreen");
   private static final String ЗУ7 = new String("view_model_editor");
   private static final String ЗУl = new String("ViewModelEditor");
   private static final String ЗУо = new String("HandSampler");
   private static final String ЗУЪ = new String("ItemSampler");
   private static final String ЗУй = new String("HandDepthSampler");
   private static final String ЗУЯ = new String("ItemDepthSampler");
   public static final ViewModelEditorRenderer З = new ViewModelEditorRenderer();
   private static final RenderPipeline З8 = RenderPipelineBuilder.create()
      .withLocation(ЗУж)
      .withVertexShader(ResourceIdentifiers.core(ЗУщ))
      .withFragmentShader(ResourceIdentifiers.core(ЗУ7))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(ЗУl, UniformType.UNIFORM_BUFFER)
      .withSampler(ЗУо)
      .withSampler(ЗУЪ)
      .withSampler(ЗУй)
      .withSampler(ЗУЯ)
      .build();

   private ViewModelEditorRenderer() {
   }

   public void к(int var1, int var2, Consumer<Boolean> var3) {
      if (!this.П6) {
         this.П6 = true;
         this.西 = this.method_32(this.field_33, this.西, var1, var2, var3, () -> this.П6 = false);
      }
   }

   public RenderTarget method_8bf6__RenderTarget_rwzmmh() {
      RenderSystem.getDevice()
         .createCommandEncoder()
         .clearColorAndDepthTextures(sg.ec.compat.RenderSystem.getColorTexture(this.field_33), new Vector4f(0.0F), sg.ec.compat.RenderSystem.getDepthTexture(this.field_33), 0.0);
      return this.field_33;
   }

   private GpuBuffer method_32(TextureTarget var1, GpuBuffer var2, int var3, int var4, Consumer<Boolean> var5, Runnable var6) {
      if (var1 != null && sg.ec.compat.RenderSystem.getColorTexture(var1) != null) {
         int var7 = var1.width;
         int var8 = var1.height;
         int var9 = Math.clamp((long)(var3 - 2), 0, Math.max(0, var7 - 1));
         int var10 = Math.clamp((long)(var4 - 2), 0, Math.max(0, var8 - 1));
         int var11 = Math.min(5, var7 - var9);
         int var12 = Math.min(5, var8 - var10);
         int var13 = sg.ec.compat.RenderSystem.getColorTexture(var1).getFormat().blockSize();
         long var14 = (long)var7 * (long)var8 * (long)var13;
         if (var2 == null || var2.size() < var14) {
            if (var2 != null) {
               var2.close();
            }

            var2 = RenderSystem.getDevice().createBuffer(() -> ЗУТ, 9, var14);
         }

         GpuBuffer var16 = var2;
         CommandEncoder var17 = RenderSystem.getDevice().createCommandEncoder();
         RenderSystem.getDevice().createCommandEncoder().copyTextureToBuffer(sg.ec.compat.RenderSystem.getColorTexture(var1), var16, 0L, () -> {
            boolean var6x = false;

            try {
               MappedView var7x = var16.slice().map(true, false);

               try {
                  ByteBuffer var8x = var7x.data();
                  int var9x = var11 * var12;

                  for (int var10x = 0; var10x < var9x; var10x++) {
                     int var11x = var10x * var13;

                     for (int var12x = 0; var12x < var13; var12x++) {
                        if (var8x.get(var11x + var12x) != 0) {
                           var6x = true;
                           break;
                        }
                     }

                     if (var6x) {
                        break;
                     }
                  }
               } catch (Throwable var18) {
                  if (var7x != null) {
                     try {
                        var7x.close();
                     } catch (Throwable var17x) {
                        var18.addSuppressed(var17x);
                     }
                  }

                  throw var18;
               }

               if (var7x != null) {
                  var7x.close();
               }
            } finally {
               var6.run();
            }

            var5.accept(var6x);
         }, 0, var9, var10, var11, var12);
         return var2;
      } else {
         var6.run();
         return var2;
      }
   }

   public void в(int var1, int var2) {
      if (this.к == null) {
         this.к = new TextureTarget(ЗУт, var1, var2, true, GpuFormat.RGBA8_UNORM);
         this.field_33 = new TextureTarget(ЗУА, var1, var2, true, GpuFormat.RGBA8_UNORM);
      } else if (this.к.width != var1 || this.к.height != var2) {
         this.к.resize(var1, var2);
         this.field_33.resize(var1, var2);
      }
   }

   public void method_32(int var1, int var2, Consumer<Boolean> var3) {
      if (!this.П2) {
         this.П2 = true;
         this.Б = this.method_32(this.к, this.Б, var1, var2, var3, () -> this.П2 = false);
      }
   }

   public RenderTarget method_41a__RenderTarget_rwzmmh() {
      RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(sg.ec.compat.RenderSystem.getColorTexture(this.к), new Vector4f(0.0F), sg.ec.compat.RenderSystem.getDepthTexture(this.к), 0.0);
      return this.к;
   }

   public void method_32(RenderTarget var1, float var2, float var3, float var4, float var5, Vector2f var6, Vector2f var7, int var8) {
      if (this.к != null
         && this.field_33 != null
         && var1 != null
         && sg.ec.compat.RenderSystem.getColorTextureView(this.к) != null
         && sg.ec.compat.RenderSystem.getColorTextureView(this.field_33) != null
         && sg.ec.compat.RenderSystem.getDepthTextureView(this.к) != null
         && sg.ec.compat.RenderSystem.getDepthTextureView(this.field_33) != null
         && sg.ec.compat.RenderSystem.getColorTextureView(var1) != null) {
         CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
         MemoryStack var10 = MemoryStack.stackPush();

         try {
            ByteBuffer var11 = Std140Builder.onStack(var10, 48)
               .putVec4(var2, var3, var4, var5)
               .putVec4(var6.x, var6.y, var7.x, var7.y)
               .putVec4(
                  (float)ColorUtils.red(var8) / 255.0F,
                  (float)ColorUtils.green(var8) / 255.0F,
                  (float)ColorUtils.blue(var8) / 255.0F,
                  (float)ColorUtils.alpha(var8) / 255.0F
               )
               .get();
            GpuBuffer var12 = RenderSystem.getDevice().createBuffer(() -> ЗУв, 128, var11);

            try {
               RenderPass var13 = var9.createRenderPass(() -> ЗУЧ, sg.ec.compat.RenderSystem.getColorTextureView(var1), Optional.empty());

               try {
                  var13.setPipeline(З8);
                  var13.bindTexture(ЗУФ, sg.ec.compat.RenderSystem.getColorTextureView(this.к), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var13.bindTexture(ЗУЮ, sg.ec.compat.RenderSystem.getColorTextureView(this.field_33), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var13.bindTexture(ЗУъ, sg.ec.compat.RenderSystem.getDepthTextureView(this.к), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var13.bindTexture(ЗУЛ, sg.ec.compat.RenderSystem.getDepthTextureView(this.field_33), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var13.setUniform(ЗУO, var12);
                  var13.draw(3, 1, 0, 0);
               } catch (Throwable var19) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var18) {
                        var19.addSuppressed(var18);
                     }
                  }

                  throw var19;
               }

               if (var13 != null) {
                  var13.close();
               }
            } catch (Throwable var20) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var17) {
                     var20.addSuppressed(var17);
                  }
               }

               throw var20;
            }

            if (var12 != null) {
               var12.close();
            }
         } catch (Throwable var21) {
            if (var10 != null) {
               try {
                  var10.close();
               } catch (Throwable var16) {
                  var21.addSuppressed(var16);
               }
            }

            throw var21;
         }

         if (var10 != null) {
            var10.close();
         }
      }
   }

   public void method_36_412() {
      if (this.к != null) {
         this.к.destroyBuffers();
         this.к = null;
      }

      if (this.field_33 != null) {
         this.field_33.destroyBuffers();
         this.field_33 = null;
      }

      if (this.Б != null) {
         this.Б.close();
      }

      if (this.西 != null) {
         this.西.close();
      }

      this.Б = null;
      this.西 = null;
      this.П2 = false;
      this.П6 = false;
   }
}
