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
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class ColorGradeRenderer implements MinecraftAccess {
   private static final String PIPELINE_LOCATION = new String("dimasik/color_plus_grade");
   private final RenderPipeline pipeline;
   private TextureTarget sceneTarget;
   private static final String VERTEX_SHADER = new String("world_grade");
   private static final String FRAGMENT_SHADER = new String("world_grade");
   private static final String UNIFORM_DECLARATION = new String("ColorPlusGrade");
   private static final String SAMPLER_DECLARATION = new String("Sampler0");
   private static final String SAMPLER_BINDING = new String("Sampler0");
   private static final String UNIFORM_BINDING = new String("ColorPlusGrade");
   private static final String SCENE_TARGET_NAME = new String("color-plus-scene");
   private static final String PASS_NAME = new String("colorPlusGrade");
   private static final String UNIFORM_BUFFER_NAME = new String("colorPlusGradeData");
   public static final ColorGradeRenderer INSTANCE = new ColorGradeRenderer();

   private void ensureSceneTarget(int width, int height) {
      if (this.sceneTarget == null) {
         this.sceneTarget = new TextureTarget(SCENE_TARGET_NAME, width, height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.sceneTarget.width != width || this.sceneTarget.height != height) {
         this.sceneTarget.resize(width, height);
      }
   }

   private void draw(
      CommandEncoder encoder,
      RenderTarget target,
      float strength,
      float exposure,
      float contrast,
      float saturation,
      float vibrance,
      float gamma,
      float temperature,
      float hue,
      float sharpness,
      float vignette
   ) {
      MemoryStack stack = MemoryStack.stackPush();

      try {
         ByteBuffer uniformData = Std140Builder.onStack(stack, 112)
            .putVec2((float)target.width, (float)target.height)
            .putVec4(strength, exposure, contrast, saturation)
            .putVec4(vibrance, gamma, temperature, hue)
            .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
            .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
            .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
            .putVec4(sharpness, vignette, 0.0F, 0.0F)
            .get();
         GpuBuffer uniformBuffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_NAME, 128, uniformData);

         try {
            RenderPass pass = encoder.createRenderPass(() -> PASS_NAME, target.getColorTextureView(), Optional.empty());

            try {
               pass.setPipeline(this.pipeline);
               pass.bindTexture(SAMPLER_BINDING, this.sceneTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               pass.setUniform(UNIFORM_BINDING, uniformBuffer);
               pass.draw(3, 1, 0, 0);
            } catch (Throwable var22) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var21) {
                     var22.addSuppressed(var21);
                  }
               }

               throw var22;
            }

            if (pass != null) {
               pass.close();
            }
         } catch (Throwable var23) {
            if (uniformBuffer != null) {
               try {
                  uniformBuffer.close();
               } catch (Throwable var20) {
                  var23.addSuppressed(var20);
               }
            }

            throw var23;
         }

         if (uniformBuffer != null) {
            uniformBuffer.close();
         }
      } catch (Throwable var24) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var19) {
               var24.addSuppressed(var19);
            }
         }

         throw var24;
      }

      if (stack != null) {
         stack.close();
      }
   }

   public void render(
      float strength,
      float exposure,
      float contrast,
      float saturation,
      float vibrance,
      float gamma,
      float temperature,
      float hue,
      float sharpness,
      float vignette
   ) {
      RenderTarget mainTarget = MC.gameRenderer.mainRenderTarget();
      this.ensureSceneTarget(mainTarget.width, mainTarget.height);
      CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
      encoder.copyTextureToTexture(mainTarget.getColorTexture(), this.sceneTarget.getColorTexture(), 0, 0, 0, 0, 0, mainTarget.width, mainTarget.height);
      this.draw(encoder, mainTarget, strength, exposure, contrast, saturation, vibrance, gamma, temperature, hue, sharpness, vignette);
   }

   private ColorGradeRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(SAMPLER_DECLARATION)
         .build();
   }
}
