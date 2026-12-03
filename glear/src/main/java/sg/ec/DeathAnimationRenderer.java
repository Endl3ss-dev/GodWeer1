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
import com.mojang.blaze3d.textures.GpuTexture;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class DeathAnimationRenderer implements MinecraftAccess {
   private static final int UNIFORM_BYTES = 48;
   private static final String SAMPLER_NAME = new String("Sampler0");
   private static TextureTarget sceneTarget;
   private static boolean failed;
   private static final long TIME_WRAP_MILLIS = 100000L;
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final long UNIFORM_BUFFER_BYTES = 48L;
   private static final String UNIFORM_NAME = new String("WastedData");
   private static final String SCENE_TARGET_LABEL = new String("death-animation-scene");
   private static final String RENDER_PASS_LABEL = new String("deathAnimation");
   private static final String UNIFORM_BUFFER_LABEL = new String("deathAnimationUniform");
   private static final String PIPELINE_ID = new String("dimasik/death_animation");
   private static final String VERTEX_SHADER = new String("wasted");
   private static final String FRAGMENT_SHADER = new String("wasted");
   private static final String PIPELINE_UNIFORM_NAME = new String("WastedData");
   private static final String PIPELINE_SAMPLER_NAME = new String("Sampler0");
   private static final RenderPipeline pipeline = RenderPipelineBuilder.create()
      .withLocation(PIPELINE_ID)
      .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
      .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(PIPELINE_UNIFORM_NAME, UniformType.UNIFORM_BUFFER)
      .withSampler(PIPELINE_SAMPLER_NAME)
      .build();

   public static void render(float var0, float var1, float var2, float var3) {
      if (!failed && DeathAnimationState.isActive()) {
         RenderTarget mainTarget = MC.gameRenderer.mainRenderTarget();
         if (mainTarget != null) {
            GpuTexture colorTexture = mainTarget.getColorTexture();
            if (colorTexture != null && !colorTexture.isClosed()) {
               int width = colorTexture.getWidth(0);
               int height = colorTexture.getHeight(0);
               if (width > 0 && height > 0) {
                  try {
                     MemoryStack sxxxx = MemoryStack.stackPush();

                     try {
                        ensureSceneTarget(width, height);
                        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
                        encoder.copyTextureToTexture(colorTexture, sceneTarget.getColorTexture(), 0, 0, 0, 0, 0, width, height);
                        ByteBuffer uniformData = Std140Builder.onStack(sxxxx, 48)
                           .putVec4(
                              DeathAnimationState.getProgress(),
                              (float)(System.currentTimeMillis() % 100000L) / 1000.0F,
                              (float)width / (float)Math.max(1, height),
                              DeathAnimationState.getTransitionProgress()
                           )
                           .putVec4(var0, var1, var2, var3)
                           .putVec4(DeathAnimationState.getShortImpulse(), DeathAnimationState.getLongImpulse(), 0.0F, 0.0F)
                           .get();
                        GpuBuffer uniformBuffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_LABEL, 136, 48L);

                        try {
                           encoder.writeToBuffer(uniformBuffer.slice(), uniformData);
                           RenderPass pass = encoder.createRenderPass(() -> RENDER_PASS_LABEL, mainTarget.getColorTextureView(), Optional.empty());

                           try {
                              pass.setPipeline(pipeline);
                              pass.bindTexture(
                                 SAMPLER_NAME, sceneTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                              );
                              pass.setUniform(UNIFORM_NAME, uniformBuffer);
                              pass.draw(3, 1, 0, 0);
                           } catch (Throwable var24) {
                              if (pass != null) {
                                 try {
                                    pass.close();
                                 } catch (Throwable var23) {
                                    var24.addSuppressed(var23);
                                 }
                              }

                              throw var24;
                           }

                           if (pass != null) {
                              pass.close();
                           }
                        } finally {
                           uniformBuffer.close();
                        }
                     } catch (Throwable var26) {
                        if (sxxxx != null) {
                           try {
                              sxxxx.close();
                           } catch (Throwable var22) {
                              var26.addSuppressed(var22);
                           }
                        }

                        throw var26;
                     }

                     if (sxxxx != null) {
                        sxxxx.close();
                     }
                  } catch (Throwable var27) {
                     failed = true;
                     destroySceneTarget();
                  }
               }
            }
         }
      }
   }

   private DeathAnimationRenderer() {
   }

   private static void destroySceneTarget() {
      if (sceneTarget != null) {
         sceneTarget.destroyBuffers();
         sceneTarget = null;
      }
   }

   private static void ensureSceneTarget(int width, int height) {
      if (sceneTarget == null) {
         sceneTarget = new TextureTarget(SCENE_TARGET_LABEL, width, height, true, GpuFormat.RGBA8_UNORM);
      } else if (sceneTarget.width != width || sceneTarget.height != height) {
         sceneTarget.resize(width, height);
      }
   }
}
