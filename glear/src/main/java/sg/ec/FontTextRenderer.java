package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.ShaderSource;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class FontTextRenderer implements MinecraftAccess, GuiRenderSupport {
   private final RenderPipeline ЗШ;
   private final RenderPipeline ЗР;
   private final CommandEncoder П;
   private final HudBloomRenderer З;
   private static final String сжю = new String("dimasik/font");
   private static final String сжм = new String("font");
   private static final String сжь = new String("font");
   private static final String сжи = new String("Params");
   private static final String сже = new String("Scissors");
   private static final String сжМ = new String("Sampler0");
   private static final String сжч = new String("dimasik/loading_logo");
   private static final String сжп = new String("loading_logo");
   private static final String сжЫ = new String("loading_logo");
   private static final String сж诶 = new String("LogoParams");
   private static final String сжБ = new String("Sampler0");
   private static final float сж西 = 1.25F;
   private static final float сжК = 1.25F;
   private static final float сж弟 = 0.5F;
   private static final float сжО = 0.5F;
   private static final String сжВ = new String("Sampler0");
   private static final String сжЬ = new String("Params");
   private static final String сжУ = new String("Scissors");
   private static final String сжб = new String("Scroll");
   private static final String сжС = new String("Sampler0");
   private static final String сжд = new String("LogoParams");
   private static final float сжИ = 0.5F;
   private static final float сж9 = 0.5F;
   private static final float сжк = 1.25F;
   private static final float сж3 = 1.25F;
   private static final float сж衣 = 1.25F;
   private static final String сжХ = new String("Sampler0");
   private static final String сж1 = new String("Params");
   private static final String сжн = new String("Scissors");
   private static final int сж_ = 16777215;
   private static final float сж0 = 1.25F;
   private static final float сжу = 0.5F;
   private static final float сжI = 0.15F;
   private static final float сжы = 1.25F;
   private static final float сжш = -1.0F;
   private static final float сжц = -1.0F;
   private static final float сщЕ = 0.001F;
   private static final float сщЗ = 0.8660254F;
   private static final float сщН = 0.5F;
   private static final float сщЩ = -1.0F;
   private static final String сща = new String("Sampler0");
   private static final String сщс = new String("Params");
   private static final String сщх = new String("Scissors");
   private static final String сщ必 = new String("Shine");
   private static final float сщП = 0.14F;
   private static final float сщф = 0.14F;
   private static final float сщл = 1.25F;
   private static final float сщД = 0.5F;
   private static final String сщШ = new String("Sampler0");
   private static final float сщР = 0.15F;
   private static final float сщз = 1.25F;
   private static final String сщр = new String("Params");
   private static final String сщГ = new String("Scissors");
   private static final float сщт = -1.0F;
   private static final String сщА = new String("fontPass");
   private static final String сщг = new String("shinyText");
   private static final String сщЖ = new String("font_text_pass");
   private static final String сщЭ = new String("loading_logo_pass");
   private static final String сщЙ = new String("scrolledText");

   @Override
   public GpuBufferSlice uploadScissor(Vector4f var1, MemoryStack var2) {
      Vector4f var3 = GuiRenderContext.getScissor();
      float sx = var1.x;
      float sxx = var1.y;
      float sxxx = var1.x + var1.z;
      float sxxxx = var1.y + var1.w;
      float sxxxxx = var3.x;
      float sxxxxxx = var3.y;
      float sxxxxxxx = var3.x + var3.z;
      float sxxxxxxxx = var3.y + var3.w;
      float sxxxxxxxxx = Math.max(sx, sxxxxx);
      float sxxxxxxxxxx = Math.max(sxx, sxxxxxx);
      float sxxxxxxxxxxx = Math.min(sxxx, sxxxxxxx);
      float sxxxxxxxxxxxx = Math.min(sxxxx, sxxxxxxxx);
      float sxxxxxxxxxxxxxxx = sxxxxxxxxxxx - sxxxxxxxxx;
      float sxxxxxxxxxxxxxxxx = sxxxxxxxxxxxx - sxxxxxxxxxx;
      float sxxxxxxxxxxxxxxxxx = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth() * sxxxxxxxxxxxxxxx;
      float sxxxxxxxxxxxxxxxxxx = 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() * sxxxxxxxxxxxxxxxx;
      float sxxxxxxxxxxxxxxxxxxx = -1.0F + sxxxxxxxxx * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenWidth();
      float sxxxxxxxxxxxxxxxxxxxx = 1.0F - sxxxxxxxxxx * 2.0F / (float)Minecraft.getInstance().getWindow().getScreenHeight() - sxxxxxxxxxxxxxxxxxx;
      Vector3f sxxxxxxxxxxxxxxxxxxxxx = GuiRenderContext.getMatrix().transformPosition(sxxxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxx, 0.0F, new Vector3f());
      Vector3f sxxxxxxxxxxxxxxxxxxxxxx = GuiRenderContext.getMatrix()
         .transformPosition(sxxxxxxxxxxxxxxxxxxx + sxxxxxxxxxxxxxxxxx, sxxxxxxxxxxxxxxxxxxxx + sxxxxxxxxxxxxxxxxxx, 0.0F, new Vector3f());
      Vector4f sxxxxxxxxxxxxxxxxxxxxxxx = new Vector4f(sxxxxxxxxxxxxxxxxxxxxx.x, sxxxxxxxxxxxxxxxxxxxxx.y, sxxxxxxxxxxxxxxxxxxxxxx.x, sxxxxxxxxxxxxxxxxxxxxxx.y);
      ByteBuffer sxxxxxxxxxxxxxxxxxxxxxxxx = Std140Builder.onStack(var2, 32)
         .putVec4(new Vector4f(sxxxxxxxxxxxxxxxxxxxxxxx))
         .putVec2(GuiRenderContext.getVerticalFade().x, GuiRenderContext.getVerticalFade().y)
         .putFloat(GuiRenderContext.isScissorEnabled() ? 1.0F : 0.0F)
         .putFloat(GuiRenderContext.getVerticalFade().z)
         .get();
      return GpuStaging.uploadUniforms(sxxxxxxxxxxxxxxxxxxxxxxxx);
   }

   private float 衣(SdfFont var1, BufferBuilder var2, String var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      int var11 = var9;
      int var12 = 0;

      for (int var13 = 0; var13 < var3.length() - 1; var13++) {
         if (var3.charAt(var13) == 167) {
            if (var12 < var13) {
               var4 = this.衣(var1, var2, var3.substring(var12, var13), var4, var5, var6, var7, var8, var11);
            }

            ChatFormatting var14 = ChatFormatting.getByCode(Character.toLowerCase(var3.charAt(var13 + 1)));
            if (var14 != null) {
               if (TextColor.fromLegacyFormat(var14) != null) {
                  Integer var15 = TextColor.fromLegacyFormat(var14).getValue();
                  if (var15 != null) {
                     var11 = this.I(var15, var10);
                  }
               } else if (var14 == ChatFormatting.RESET) {
                  var11 = var9;
               }
            }

            var12 = ++var13 + 1;
         }
      }

      if (var12 < var3.length()) {
         var4 = this.衣(var1, var2, var12 == 0 ? var3 : var3.substring(var12), var4, var5, var6, var7, var8, var11);
      }

      return var4;
   }

   public void 衣(
      SdfFont var1,
      String var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      this.э(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, Math.min(var12, var11), Math.min(var12, Math.max(0.0F, var13 - var10 - var11)));
   }

   private int I(int var1, int var2) {
      return var2 << 24 | var1 & 16777215;
   }

   private void Ъ(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         var2.close();
      }
   }

   public void 衣(SdfFont var1, String var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      this.衣(var1, var2, var3, var4, var5, var6, var7, var8, var3, var4, var1.getRenderer().getWidth(var2, var5, 0.0F, 1.0F), var5);
   }

   public void э(SdfFont var1, Component var2, float var3, float var4, int var5, int var6) {
      this.衣(var1, var2, var3, var4, (float)var5, var6, 0.0F, 0.5F, 1.0F);
   }

   public void 衣(SdfFont var1, Component var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9) {
      // Nonzero alpha already passes this guard. Do not flatten and measure the whole
      // component before visiting its styled runs; their actual width is clipped below.
      if (ColorUtils.alpha(var6) != 0 || !this.isClipped(var3, var4, var1.getRenderer().getWidth(var2.getString(), var5, 0.0F), var5 * 1.25F)) {
         BufferBuilder var10 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         float var11 = var4 + var1.getRenderer().getMetrics().getBaselineOffset() * var5;
         float[] var12 = new float[]{var3};
         int var13 = var6 >>> 24;
         var2.visit((var10xx, var11xx) -> {
            if (!var11xx.isEmpty()) {
               int var12x = var10xx.getColor() == null ? var6 : this.I(var10xx.getColor().getValue(), var13);
               var12[0] = this.衣(var1, var10, var11xx, var12[0], var11, var5, var7, var9, var12x, var13);
            }

            return Optional.empty();
         }, Style.EMPTY);
         float var14 = var12[0] - var3;
         if (!(var14 <= 0.0F) && !this.isClipped(var3, var4, var14, var5 * 1.25F)) {
            GpuBufferSlice var15 = null;
            GpuBufferSlice var16 = null;
            RenderPass var17 = null;

            try {
               MemoryStack var18 = MemoryStack.stackPush();

               try {
                  ByteBuffer var19 = Std140Builder.onStack(var18, 16)
                     .putFloat(var1.getRenderer().getAtlas().getDistanceRange())
                     .putFloat(var7)
                     .putFloat(var8)
                     .get();
                  var15 = GpuStaging.uploadUniforms(var19);
                  var16 = this.uploadScissor(new Vector4f(var3, var4, var14, var5 * 1.25F), var18);
               } catch (Throwable var26) {
                  if (var18 != null) {
                     try {
                        var18.close();
                     } catch (Throwable var25) {
                        var26.addSuppressed(var25);
                     }
                  }

                  throw var26;
               }

               if (var18 != null) {
                  var18.close();
               }

               var17 = this.П.createRenderPass(() -> сщЖ, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
               RenderSystem.bindDefaultUniforms(var17);
               var17.bindTexture(сжХ, var1.getRenderer().getTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var17.setUniform(сж1, var15);
               var17.setUniform(сжн, var16);
               this.drawMesh(var10, var17, this.ЗШ);
            } finally {
               if (var17 != null) {
                  var17.close();
               }
            }
         } else {
            this.Ъ(var10);
         }
      }
   }

   public void ф(ShaderSource var1) {
      RenderSystem.getDevice().precompilePipeline(this.ЗШ, var1);
      RenderSystem.getDevice().precompilePipeline(this.ЗР, var1);
   }

   public void 衣(
      SdfFont var1, String var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9, float var10, float var11, float var12
   ) {
      if (var2 != null && !var2.isEmpty() && !(var5 <= 0.0F) && ColorUtils.alpha(var6) != 0 && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         float var13 = var1.getRenderer().getWidth(var2, var5, 0.0F, 1.0F);
         if (!(var13 <= 0.0F) && !this.isClipped(var3, var4, var13, var5 * 1.25F)) {
            for (int var14 = 0; var14 < 2; var14++) {
               if (var14 == 0) {
                  this.З.method_38_38();
               }

               RenderPipeline var15 = FontTextRenderer.ShinyPipelines.б;
               MemoryStack var19 = MemoryStack.stackPush();

               GpuBufferSlice var16;
               GpuBufferSlice var17;
               GpuBufferSlice var18;
               try {
                  var16 = GpuStaging.uploadUniforms(
                     Std140Builder.onStack(var19, 16).putFloat(var1.getRenderer().getAtlas().getDistanceRange()).putFloat(0.0F).putFloat(0.5F).get()
                  );
                  var17 = this.uploadScissor(new Vector4f(var3, var4, var13 + var5 * 0.15F, var5 * 1.25F), var19);
                  float var20 = (float)MC.getWindow().getScreenWidth();
                  float var21 = (float)MC.getWindow().getScreenHeight();
                  Vector3f var22 = GuiRenderContext.getMatrix()
                     .transformPosition(-1.0F + var9 * 2.0F / var20, 1.0F - var10 * 2.0F / var21, 0.0F, new Vector3f());
                  Vector3f var23 = GuiRenderContext.getMatrix()
                     .transformPosition(-1.0F + (var9 + var11) * 2.0F / var20, 1.0F - (var10 + var12) * 2.0F / var21, 0.0F, new Vector3f());
                  var18 = GpuStaging.uploadUniforms(
                     Std140Builder.onStack(var19, 48)
                        .putVec4(new Vector4f(var22.x, var22.y, var23.x - var22.x, var23.y - var22.y))
                        .putVec4(new Vector4f(Mth.clamp(var8, 0.0F, 1.0F), var12 / Math.max(var11, 0.001F), 0.8660254F, 0.5F))
                        .putVec4(
                           new Vector4f(
                              ColorUtils.normalizedArgb(var7).x,
                              ColorUtils.normalizedArgb(var7).y,
                              ColorUtils.normalizedArgb(var7).z,
                              var14 == 0 ? -1.0F : 1.0F
                           )
                        )
                        .get()
                  );
               } catch (Throwable var33) {
                  if (var19 != null) {
                     try {
                        var19.close();
                     } catch (Throwable var31) {
                        var33.addSuppressed(var31);
                     }
                  }

                  throw var33;
               }

               if (var19 != null) {
                  var19.close();
               }

               BufferBuilder var36 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
               var1.getRenderer().render(var36, var2, var5, 0.0F, 0.0F, var3, var4 + var1.getRenderer().getMetrics().getBaselineOffset() * var5, var6);

               try {
                  RenderPass var37 = this.П
                     .createRenderPass(() -> сщг, (var14 == 0 ? this.З.у() : MC.gameRenderer.mainRenderTarget()).getColorTextureView(), Optional.empty());

                  try {
                     RenderSystem.bindDefaultUniforms(var37);
                     var37.bindTexture(сща, var1.getRenderer().getTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var37.setUniform(сщс, var16);
                     var37.setUniform(сщх, var17);
                     var37.setUniform(сщ必, var18);
                     this.drawMesh(var36, var37, var15);
                  } catch (Throwable var32) {
                     if (var37 != null) {
                        try {
                           var37.close();
                        } catch (Throwable var30) {
                           var32.addSuppressed(var30);
                        }
                     }

                     throw var32;
                  }

                  if (var37 != null) {
                     var37.close();
                  }
               } finally {
                  if (var14 == 0) {
                     this.З.Н弟(var5 * 0.14F * Math.abs(GuiRenderContext.getMatrix().m11()));
                  }
               }
            }
         }
      }
   }

   private float 衣(SdfFont var1, BufferBuilder var2, String var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      if (var3 != null && !var3.isEmpty()) {
         var1.getRenderer().render(var2, var3, var6, var7, 0.0F, var4, var5, var9);
         return var4 + var1.getRenderer().getWidth(var3, var6, 0.0F, var8);
      } else {
         return var4;
      }
   }

   public void э(
      SdfFont var1,
      String var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      if (var2 != null
         && !var2.isEmpty()
         && ColorUtils.alpha(var6) != 0
         && !(GuiRenderContext.getOpacity() <= 0.0F)
         && !this.isClipped(var3, var4, var10, var5 * 1.25F)) {
         RenderPipeline var14 = FontTextRenderer.NormalPipelines.С;
         MemoryStack var18 = MemoryStack.stackPush();

         GpuBufferSlice var15;
         GpuBufferSlice var16;
         GpuBufferSlice var17;
         try {
            var15 = GpuStaging.uploadUniforms(
               Std140Builder.onStack(var18, 16).putFloat(var1.getRenderer().getAtlas().getDistanceRange()).putFloat(var7).putFloat(var8).get()
            );
            var16 = this.uploadScissor(new Vector4f(var3, var4, var10, var5 * 1.25F), var18);
            Matrix4f var19 = new Matrix4f(GuiRenderContext.getMatrix()).invert();
            float var20 = (float)MC.getWindow().getScreenWidth() * 0.5F;
            Vector4f var21 = new Vector4f(var19.m00() * var20, var19.m10() * var20, var19.m30() * var20 + var20 - var3, var10);
            var17 = GpuStaging.uploadUniforms(Std140Builder.onStack(var18, 32).putVec4(var21).putVec4(new Vector4f(var12, var13, 0.0F, 0.0F)).get());
         } catch (Throwable var25) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var23) {
                  var25.addSuppressed(var23);
               }
            }

            throw var25;
         }

         if (var18 != null) {
            var18.close();
         }

         BufferBuilder var26 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         var1.getRenderer()
            .render(var26, var2, var5, var7 * 0.5F * var5, 0.0F, var3 - var11, var4 + var1.getRenderer().getMetrics().getBaselineOffset() * var5, var6);
         RenderPass var27 = this.П.createRenderPass(() -> сщЙ, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());

         try {
            RenderSystem.bindDefaultUniforms(var27);
            var27.bindTexture(сжВ, var1.getRenderer().getTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var27.setUniform(сжЬ, var15);
            var27.setUniform(сжУ, var16);
            var27.setUniform(сжб, var17);
            this.drawMesh(var26, var27, var14);
         } catch (Throwable var24) {
            if (var27 != null) {
               try {
                  var27.close();
               } catch (Throwable var22) {
                  var24.addSuppressed(var22);
               }
            }

            throw var24;
         }

         if (var27 != null) {
            var27.close();
         }
      }
   }

   public void 衣(SdfFont var1, String var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9) {
      if (var2 == null || var2.isEmpty()) {
         return;
      }

      float textWidth = var1.getRenderer().getWidth(var2, var5, 0.0F, var9);
      if (!this.isClipped(var3, var4, textWidth, var5 * 1.25F) && ColorUtils.alpha(var6) != 0) {
         BufferBuilder var10 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         var1.getRenderer().render(var10, var2, var5, var7 * 0.5F * var5, 0.0F, var3, var4 + var1.getRenderer().getMetrics().getBaselineOffset() * var5, var6);
         RenderPass var11 = this.П.createRenderPass(() -> сщА, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(var11);
         var11.bindTexture(сщШ, var1.getRenderer().getTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         MemoryStack var14 = MemoryStack.stackPush();

         try {
            ByteBuffer var15 = Std140Builder.onStack(var14, 16).putFloat(var1.getRenderer().getAtlas().getDistanceRange()).putFloat(var7).putFloat(var8).get();
            GpuBufferSlice var12 = GpuStaging.uploadUniforms(var15);
            float var17 = var5 * 0.15F;
            GpuBufferSlice var13 = this.uploadScissor(new Vector4f(var3, var4, textWidth + var17, var5 * 1.25F), var14);
            var11.setUniform(сщр, var12);
            var11.setUniform(сщГ, var13);
         } catch (Throwable var19) {
            if (var14 != null) {
               try {
                  var14.close();
               } catch (Throwable var18) {
                  var19.addSuppressed(var18);
               }
            }

            throw var19;
         }

         if (var14 != null) {
            var14.close();
         }

         this.drawMesh(var10, var11, this.ЗШ);
         var11.close();
      }
   }

   public void 衣(SdfFont var1, int var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9, float var10) {
      Vector4f var11 = var1.getRenderer().getGlyphUv(var2);
      if (var11 != null && ColorUtils.alpha(var6) != 0) {
         BufferBuilder var12 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         var1.getRenderer()
            .render(var12, Character.toString(var2), var5, 0.0F, 0.0F, var3, var4 + var1.getRenderer().getMetrics().getBaselineOffset() * var5, var6);
         GpuBufferSlice var13 = null;
         RenderPass var14 = null;

         try {
            MemoryStack var15 = MemoryStack.stackPush();

            try {
               Vector4f var16 = ColorUtils.normalizedArgb(var7);
               ByteBuffer var17 = Std140Builder.onStack(var15, 48)
                  .putVec4(var11)
                  .putVec4(
                     new Vector4f(
                        var1.getRenderer().getAtlas().getDistanceRange(),
                        Mth.clamp(var8, 0.0F, 1.0F),
                        Mth.clamp(var9, 0.0F, 1.0F),
                        Mth.clamp(var10, 0.0F, 1.0F)
                     )
                  )
                  .putVec4(var16)
                  .get();
               var13 = GpuStaging.uploadUniforms(var17);
            } catch (Throwable var23) {
               if (var15 != null) {
                  try {
                     var15.close();
                  } catch (Throwable var22) {
                     var23.addSuppressed(var22);
                  }
               }

               throw var23;
            }

            if (var15 != null) {
               var15.close();
            }

            var14 = this.П.createRenderPass(() -> сщЭ, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
            RenderSystem.bindDefaultUniforms(var14);
            var14.bindTexture(сжС, var1.getRenderer().getTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var14.setUniform(сжд, var13);
            this.drawMesh(var12, var14, this.ЗР);
         } finally {
            if (var14 != null) {
               var14.close();
            }
         }
      }
   }

   public FontTextRenderer() {
      this.ЗШ = RenderPipelineBuilder.create()
         .withLocation(сжю)
         .withVertexShader(ResourceIdentifiers.core(сжм))
         .withFragmentShader(ResourceIdentifiers.core(сжь))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(сжи, UniformType.UNIFORM_BUFFER)
         .withUniform(сже, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(сжМ)
         .build();
      this.ЗР = RenderPipelineBuilder.create()
         .withLocation(сжч)
         .withVertexShader(ResourceIdentifiers.core(сжп))
         .withFragmentShader(ResourceIdentifiers.core(сжЫ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(сж诶, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(сжБ)
         .build();
      this.П = RenderSystem.getDevice().createCommandEncoder();
      this.З = new HudBloomRenderer();
   }

   public void ш(SdfFont var1, String var2, float var3, float var4, int var5, int var6) {
      this.衣(var1, var2, var3, var4, (float)var5, var6, 0.0F, 0.5F, 1.0F);
   }

   private static final class NormalPipelines {
      private static final String ЗАА = new String("dimasik/scrolled_text");
      private static final String ЗАг = new String("font");
      private static final String ЗАЖ = new String("scrolled_text");
      private static final String ЗАЭ = new String("Params");
      private static final String ЗАЙ = new String("Scissors");
      private static final String ЗАФ = new String("Scroll");
      private static final String ЗАЮ = new String("Sampler0");
      private static final RenderPipeline С = RenderPipelineBuilder.create()
         .withLocation(ЗАА)
         .withVertexShader(ResourceIdentifiers.core(ЗАг))
         .withFragmentShader(ResourceIdentifiers.core(ЗАЖ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(ЗАЭ, UniformType.UNIFORM_BUFFER)
         .withUniform(ЗАЙ, UniformType.UNIFORM_BUFFER)
         .withUniform(ЗАФ, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(ЗАЮ)
         .build();
   }

   private static final class ShinyPipelines {
      private static final String с弟О = new String("dimasik/shiny_text");
      private static final String с弟В = new String("font");
      private static final String с弟Ь = new String("shiny_text");
      private static final String с弟У = new String("Params");
      private static final String с弟б = new String("Scissors");
      private static final String с弟С = new String("Shine");
      private static final String с弟д = new String("Sampler0");
      private static final RenderPipeline б = RenderPipelineBuilder.create()
         .withLocation(с弟О)
         .withVertexShader(ResourceIdentifiers.core(с弟В))
         .withFragmentShader(ResourceIdentifiers.core(с弟Ь))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(с弟У, UniformType.UNIFORM_BUFFER)
         .withUniform(с弟б, UniformType.UNIFORM_BUFFER)
         .withUniform(с弟С, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withSampler(с弟д)
         .build();
   }
}
