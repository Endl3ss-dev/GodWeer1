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
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.util.Optional;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class AnimatedIntegerRenderer implements GuiRenderSupport, MinecraftAccess {
   private final RenderPipeline pipeline;
   private static final String хШI = new String("dimasik/number_flip");
   private static final String хШы = new String("font");
   private static final String хШш = new String("number_flip");
   private static final String хШц = new String("Params");
   private static final String хРЕ = new String("Scissors");
   private static final String хРЗ = new String("Motion");
   private static final String хРН = new String("Sampler0");
   private static final float хРЩ = 0.5F;
   private static final float хРа = 4.0F;
   private static final float хРс = 0.8F;
   private static final float хРх = 0.5F;
   private static final double хР必 = Math.PI;
   private static final double хРП = 0.5;
   private static final float хРф = 0.5F;
   private static final double хРл = Math.PI;
   private static final double хРД = 0.5;
   private static final float хРШ = 0.5F;
   private static final double хРР = Math.PI;
   private static final float хРз = 1.25F;
   private static final String хРр = new String("Sampler0");
   private static final String хРГ = new String("Params");
   private static final String хРт = new String("Scissors");
   private static final String хРА = new String("Motion");
   private static final float хРг = 0.005F;
   private static final float хРЖ = 0.025F;
   private static final int хРЭ = 16777215;
   private static final String хРЙ = new String("numberFlip");

   private void writeGlyph(
      SdfFont font, BufferBuilder vertices, String text, float x, float y, int fontSize, int color, float opacity, float verticalScale, Matrix4f matrix
   ) {
      if (!text.isEmpty() && !(opacity < 0.005F) && !(verticalScale < 0.025F)) {
         float pivotY = 1.0F - (y + font.getRenderer().getVerticalCenter((float)fontSize)) * 2.0F / (float)MC.getWindow().getScreenHeight();
         GuiRenderContext.getMatrix().set(matrix).translate(0.0F, pivotY, 0.0F).scale(1.0F, verticalScale, 1.0F).translate(0.0F, -pivotY, 0.0F);
         int alpha = Math.round((float)(color >>> 24) * opacity);
         font.getRenderer()
            .render(
               vertices,
               text,
               (float)fontSize,
               0.0F,
               0.0F,
               x,
               y + font.getRenderer().getMetrics().getBaselineOffset() * (float)fontSize,
               color & 16777215 | alpha << 24
            );
      }
   }

   public AnimatedIntegerRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(хШI)
         .withVertexShader(ResourceIdentifiers.core(хШы))
         .withFragmentShader(ResourceIdentifiers.core(хШш))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(хШц, UniformType.UNIFORM_BUFFER)
         .withUniform(хРЕ, UniformType.UNIFORM_BUFFER)
         .withUniform(хРЗ, UniformType.UNIFORM_BUFFER)
         .withSampler(хРН)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
   }

   public static float width(SdfFont font, AnimatedIntegerTransition transition, int fontSize) {
      float currentWidth = font.getRenderer().getWidth(transition.getCurrentText(), (float)fontSize, 0.0F);
      if (!transition.isAnimating()) {
         return currentWidth;
      } else {
         float previousWidth = font.getRenderer().getWidth(transition.getPreviousText(), (float)fontSize, 0.0F);
         return previousWidth + (currentWidth - previousWidth) * transition.easedProgress();
      }
   }

   private static String alignedDigit(String text, int maximumLength, int index) {
      int offset = index - maximumLength + text.length();
      return offset < 0 ? "" : text.substring(offset, offset + 1);
   }

   private void renderTransition(SdfFont font, AnimatedIntegerTransition transition, float x, float y, float width, int fontSize, int color) {
      String previousText = transition.getPreviousText();
      String currentText = transition.getCurrentText();
      int maximumLength = Math.max(previousText.length(), currentText.length());
      float progress = transition.easedProgress();
      float cursorX = x;

      for (int staticIndex = 0; staticIndex < maximumLength; staticIndex++) {
         String previousDigit = alignedDigit(previousText, maximumLength, staticIndex);
         String currentDigit = alignedDigit(currentText, maximumLength, staticIndex);
         float previousWidth = font.getRenderer().getWidth(previousDigit, (float)fontSize, 0.0F);
         float currentWidth = font.getRenderer().getWidth(currentDigit, (float)fontSize, 0.0F);
         if (previousDigit.equals(currentDigit)) {
            GuiDrawing.drawText(font, currentDigit, cursorX, y, fontSize, color);
         }

         cursorX += previousWidth + (currentWidth - previousWidth) * progress;
      }

      GuiDrawing.flush(SdfFonts.medium(), SdfFonts.icons());
      Matrix4f matrix = new Matrix4f(GuiRenderContext.getMatrix());
      GuiRenderContext.pushScissor(x - 2.0F, y - 1.0F, width + 4.0F, (float)(fontSize + 2));

      try {
         BufferBuilder vertices = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         cursorX = x;
         float travel = (float)(transition.direction() * fontSize) * 0.8F;

         for (int animatedIndex = 0; animatedIndex < maximumLength; animatedIndex++) {
            String oldDigit = alignedDigit(previousText, maximumLength, animatedIndex);
            String newDigit = alignedDigit(currentText, maximumLength, animatedIndex);
            float oldWidth = font.getRenderer().getWidth(oldDigit, (float)fontSize, 0.0F);
            float newWidth = font.getRenderer().getWidth(newDigit, (float)fontSize, 0.0F);
            float digitWidth = oldWidth + (newWidth - oldWidth) * progress;
            if (!oldDigit.equals(newDigit)) {
               this.writeGlyph(
                  font,
                  vertices,
                  oldDigit,
                  cursorX + (digitWidth - oldWidth) * 0.5F,
                  y + travel * progress,
                  fontSize,
                  color,
                  1.0F - progress,
                  (float)Math.cos((double)progress * Math.PI * 0.5),
                  matrix
               );
               this.writeGlyph(
                  font,
                  vertices,
                  newDigit,
                  cursorX + (digitWidth - newWidth) * 0.5F,
                  y - travel * (1.0F - progress),
                  fontSize,
                  color,
                  progress,
                  (float)Math.sin((double)progress * Math.PI * 0.5),
                  matrix
               );
            }

            cursorX += digitWidth;
         }

         GuiRenderContext.getMatrix().set(matrix);
         MemoryStack stack = MemoryStack.stackPush();

         GpuBufferSlice fontUniforms;
         GpuBufferSlice scissorUniforms;
         GpuBufferSlice motionUniforms;
         try {
            fontUniforms = GpuStaging.uploadUniforms(
               Std140Builder.onStack(stack, 16).putFloat(font.getRenderer().getAtlas().getDistanceRange()).putFloat(0.0F).putFloat(0.5F).get()
            );
            Vector4f scissor = GuiRenderContext.getScissor();
            float screenWidth = (float)MC.getWindow().getScreenWidth();
            float screenHeight = (float)MC.getWindow().getScreenHeight();
            Vector3f scissorMin = matrix.transformPosition(
               scissor.x * 2.0F / screenWidth - 1.0F, 1.0F - (scissor.y + scissor.w) * 2.0F / screenHeight, 0.0F, new Vector3f()
            );
            Vector3f scissorMax = matrix.transformPosition(
               (scissor.x + scissor.z) * 2.0F / screenWidth - 1.0F, 1.0F - scissor.y * 2.0F / screenHeight, 0.0F, new Vector3f()
            );
            scissorUniforms = GpuStaging.uploadUniforms(
               Std140Builder.onStack(stack, 32)
                  .putVec4(new Vector4f(scissorMin.x, scissorMin.y, scissorMax.x, scissorMax.y))
                  .putVec2(screenWidth, screenHeight)
                  .putFloat(1.0F)
                  .get()
            );
            float motionScale = (float)Math.sin((double)progress * Math.PI) * 1.25F * Math.abs(matrix.m11());
            Std140Builder motionBuilder = Std140Builder.onStack(stack, 176).putVec4(motionScale, 0.0F, 0.0F, 0.0F);

            for (int digit = 0; digit < 10; digit++) {
               Vector4f glyphUv = font.getRenderer().getGlyphUv(48 + digit);
               motionBuilder.putVec4(glyphUv == null ? new Vector4f() : glyphUv);
            }

            motionUniforms = GpuStaging.uploadUniforms(motionBuilder.get());
         } catch (Throwable var38) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var36) {
                  var38.addSuppressed(var36);
               }
            }

            throw var38;
         }

         if (stack != null) {
            stack.close();
         }

         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         RenderPass pass = encoder.createRenderPass(() -> хРЙ, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());

         try {
            RenderSystem.bindDefaultUniforms(pass);
            pass.bindTexture(хРр, font.getRenderer().getTexture().getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.setUniform(хРГ, fontUniforms);
            pass.setUniform(хРт, scissorUniforms);
            pass.setUniform(хРА, motionUniforms);
            this.drawMesh(vertices, pass, this.pipeline);
         } catch (Throwable var37) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var35) {
                  var37.addSuppressed(var35);
               }
            }

            throw var37;
         }

         if (pass != null) {
            pass.close();
         }
      } finally {
         GuiRenderContext.getMatrix().set(matrix);
         GuiRenderContext.popScissor();
      }
   }

   public static void draw(SdfFont font, AnimatedIntegerTransition transition, float x, float y, int fontSize, int color, boolean centered) {
      if (fontSize > 0 && color >>> 24 != 0 && !(GuiRenderContext.getOpacity() <= 0.0F)) {
         float measuredWidth = width(font, transition, fontSize);
         if (centered) {
            x -= measuredWidth * 0.5F;
         }

         if (!transition.isAnimating()) {
            GuiDrawing.drawText(font, transition.getCurrentText(), x, y, fontSize, color);
         } else {
            AnimatedIntegerRenderer.Holder.INSTANCE.renderTransition(font, transition, x, y, measuredWidth, fontSize, color);
         }
      }
   }

   private static final class Holder {
      private static final AnimatedIntegerRenderer INSTANCE = new AnimatedIntegerRenderer();
   }
}
