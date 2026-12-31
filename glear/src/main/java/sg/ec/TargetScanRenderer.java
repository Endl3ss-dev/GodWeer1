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
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Optional;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.GameRenderState;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class TargetScanRenderer implements MinecraftAccess {
   private static final int UNIFORM_SIZE = 112;
   private static final float ЕОП = 0.01F;
   private static final double ЕОф = 20.0;
   private static final double ЕОл = 2.0;
   private static final double ЕОД = Math.PI;
   public static volatile boolean renderingMask;
   public static RenderTarget maskOutputOverride;
   private static TextureTarget maskTarget;
   private static GpuBuffer uniformBuffer;
   private static final float ЕОШ = 0.1F;
   private static final int ЕОР = -16777216;
   private static final long ЕОз = 112L;
   private static final float ЕОр = -1.0F;
   private static final double ЕОГ = Math.PI * 10;
   private static final String ЕОт = new String("MaskSampler");
   private static final String ЕОА = new String("DepthSampler");
   private static final String ЕОг = new String("TargetScan");
   private static final float ЕОЖ = 0.35F;
   private static final String ЕОЭ = new String("Dimasik TargetESP scan");
   private static final int ЕОЙ = 15728880;
   private static final String ЕОФ = new String("Dimasik TargetESP scan");
   private static final String ЕОЮ = new String("Dimasik TargetESP scan uniforms");
   private static final String ЕОъ = new String("dimasik/target_esp_scan");
   private static final String ЕОЛ = new String("hands_fullscreen");
   private static final String ЕОO = new String("target_esp_scan");
   private static final String ЕОТ = new String("TargetScan");
   private static final String ЕОЧ = new String("MaskSampler");
   private static final String ЕОв = new String("DepthSampler");
   private static final RenderPipeline pipeline = RenderPipelineBuilder.create()
      .withLocation(ЕОъ)
      .withVertexShader(ResourceIdentifiers.core(ЕОЛ))
      .withFragmentShader(ResourceIdentifiers.core(ЕОO))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(ЕОТ, UniformType.UNIFORM_BUFFER)
      .withSampler(ЕОЧ)
      .withSampler(ЕОв)
      .build();
   private static final SubmitNodeStorage submitNodes = new SubmitNodeStorage();
   private static final Matrix4f inverseViewProjection = new Matrix4f();
   private static final Matrix4f viewProjection = new Matrix4f();

   private static void renderComposite(WorldRenderEvent event, LivingEntity entity, Vec3 position, int color, float opacity, RenderTarget target) {
      Vec3 cameraPosition = event.getCameraPosition();
      float relativeX = (float)(position.x - cameraPosition.x);
      float relativeY = (float)(position.y - cameraPosition.y);
      float relativeZ = (float)(position.z - cameraPosition.z);
      float entityHeight = entity.getBbHeight();
      double seconds = (double)((float)MC.level.getGameTime() + event.getPartialTick()) / 20.0;
      double phase = seconds % 2.0 * Math.PI;
      float scanY = relativeY + entityHeight / 2.0F + (float)Math.sin(phase) * (entityHeight / 2.0F + 0.1F);
      float verticalVelocity = (float)Math.cos(phase);
      if (renderMask(event, entity, position, cameraPosition, target)) {
         viewProjection.set(event.getProjectionMatrix()).mul(event.getViewRotationMatrix());
         if (inverseViewProjection.set(viewProjection).invert().isFinite()) {
            Vector4f tint = ColorUtils.normalizedArgb(color | 0xFF000000);
            if (uniformBuffer == null || uniformBuffer.isClosed()) {
               uniformBuffer = RenderSystem.getDevice().createBuffer(() -> ЕОЮ, 136, 112L);
            }

            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            MemoryStack stack = MemoryStack.stackPush();

            try {
               encoder.writeToBuffer(
                  uniformBuffer.slice(),
                  Std140Builder.onStack(stack, 112)
                     .putMat4f(inverseViewProjection)
                     .putVec4(relativeX, relativeY, relativeZ, scanY)
                     .putVec4(verticalVelocity > 0.0F ? 1.0F : -1.0F, Math.abs(verticalVelocity), (float)(seconds % (Math.PI * 10)), opacity)
                     .putVec4(tint.x, tint.y, tint.z, tint.w)
                     .get()
               );
            } catch (Throwable var25) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var23) {
                     var25.addSuppressed(var23);
                  }
               }

               throw var25;
            }

            if (stack != null) {
               stack.close();
            }

            RenderPass pass = encoder.createRenderPass(() -> ЕОФ, target.getColorTextureView(), Optional.empty());

            try {
               pass.setPipeline(pipeline);
               pass.bindTexture(ЕОт, maskTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               pass.bindTexture(ЕОА, maskTarget.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               pass.setUniform(ЕОг, uniformBuffer);
               pass.draw(3, 1, 0, 0);
            } catch (Throwable var24) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var22) {
                     var24.addSuppressed(var22);
                  }
               }

               throw var24;
            }

            if (pass != null) {
               pass.close();
            }

            event.getPoseStack().pushPose();
            event.getPoseStack().translate(relativeX, scanY, relativeZ);
            SurfaceLightingRenderer.addLight(
               event.getPoseStack().last().pose(), 0.0F, 0.0F, 0.0F, Math.max(0.35F, entity.getBbWidth()), ColorUtils.withOpacity(color, opacity)
            );
            event.getPoseStack().popPose();
         }
      }
   }

   public static void render(WorldRenderEvent event, LivingEntity entity, Vec3 position, int color, float opacity) {
      if (event != null && entity != null && MC.level != null && MC.gameRenderer != null && !(opacity <= 0.01F) && !entity.isInvisible()) {
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         if (target != null && target.getColorTexture() != null && target.getDepthTexture() != null) {
            try {
               renderComposite(event, entity, position, color, opacity, target);
            } catch (Throwable var7) {
               renderingMask = false;
               maskOutputOverride = null;
            }
         }
      }
   }

   public static void release() {
      renderingMask = false;
      maskOutputOverride = null;
      if (maskTarget != null) {
         maskTarget.destroyBuffers();
         maskTarget = null;
      }

      if (uniformBuffer != null && !uniformBuffer.isClosed()) {
         uniformBuffer.close();
      }

      uniformBuffer = null;
   }

   private static void prepareMaskState(EntityRenderState state) {
      state.outlineColor = 0;
      state.nameTag = null;
      state.nameTagAttachment = null;
      state.shadowPieces.clear();
      state.lightCoords = 15728880;
      if (state instanceof LivingEntityRenderState livingState) {
         livingState.isInvisible = false;
         livingState.isInvisibleToPlayer = false;
      }
   }

   private TargetScanRenderer() {
   }

   private static boolean renderMask(WorldRenderEvent event, LivingEntity entity, Vec3 position, Vec3 cameraPosition, RenderTarget target) {
      int width = Math.max(1, target.width);
      int height = Math.max(1, target.height);
      if (maskTarget == null) {
         maskTarget = new TextureTarget(ЕОЭ, width, height, true, GpuFormat.RGBA8_UNORM);
      } else if (maskTarget.width != width || maskTarget.height != height) {
         maskTarget.resize(width, height);
      }

      if (maskTarget.getColorTexture() != null
         && maskTarget.getDepthTexture() != null
         && maskTarget.getColorTextureView() != null
         && maskTarget.getDepthTextureView() != null) {
         GameRenderState gameState = MC.gameRenderer.gameRenderState();
         if (gameState != null && gameState.levelRenderState != null) {
            EntityRenderDispatcher dispatcher = MC.getEntityRenderDispatcher();
            EntityRenderState state = dispatcher.extractEntity(entity, event.getPartialTick());
            if (state instanceof LivingEntityRenderState livingState && !livingState.isInvisible) {
               prepareMaskState(state);
               CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
               encoder.clearColorAndDepthTextures(maskTarget.getColorTexture(), new Vector4f(0.0F), maskTarget.getDepthTexture(), 0.0);
               WorldRenderBuffers.Buffer buffers = WorldRenderBuffers.shared();
               buffers.flush();
               Matrix4fStack modelView = RenderSystem.getModelViewStack();
               modelView.pushMatrix();
               GpuTextureView previousColorView = RenderSystem.outputColorTextureOverride;
               GpuTextureView previousDepthView = RenderSystem.outputDepthTextureOverride;
               renderingMask = true;
               maskOutputOverride = maskTarget;
               RenderSystem.outputColorTextureOverride = maskTarget.getColorTextureView();
               RenderSystem.outputDepthTextureOverride = maskTarget.getDepthTextureView();

               try {
                  modelView.mul(event.getViewRotationMatrix());
                  dispatcher.submit(
                     state,
                     gameState.levelRenderState.cameraRenderState,
                     position.x - cameraPosition.x,
                     position.y - cameraPosition.y,
                     position.z - cameraPosition.z,
                     new PoseStack(),
                     submitNodes
                  );
                  MC.gameRenderer.featureRenderDispatcher().renderAllFeatures(submitNodes);
                  buffers.flush();
               } finally {
                  RenderSystem.outputColorTextureOverride = previousColorView;
                  RenderSystem.outputDepthTextureOverride = previousDepthView;
                  renderingMask = false;
                  maskOutputOverride = null;
                  modelView.popMatrix();
               }

               return true;
            }

            return false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
