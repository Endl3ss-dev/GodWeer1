package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuFence;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.DeviceInfo;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MotionBlurModule extends Module {
   private static final String MODULE_NAME = new String("MotionBlur");
   private static final int UNIFORM_BYTES = 336;
   private static final float MIN_SMOOTHNESS = 0.0F;
   private final SliderSetting smoothnessSetting;
   private final RenderPipeline pipeline;
   private final Matrix4f projectionMatrix;
   private final Matrix4f viewRotationMatrix;
   private final Matrix4f previousProjection;
   private final Matrix4f previousViewRotation;
   private final Matrix4f inverseProjection;
   private final Matrix4f inverseViewRotation;
   private final CameraFrameHistory cameraFrameHistory;
   private final GpuBuffer[] uniformBuffers;
   private final GpuFence[] uniformFences;
   private TextureTarget outputTarget;
   private int nextUniformSlot;
   private int frameWidth;
   private int frameHeight;
   private boolean renderFailed;
   private Vec3 previousCameraPosition;
   private float previousYaw;
   private float previousPitch;
   private CameraType cameraType;
   private static final String MODULE_DESCRIPTION = new String("Физически основанный MotionBlur, очень сильно повышает плавность картинки.");
   private static final String SMOOTHNESS_LABEL = new String("Плавность");
   private static final String PIPELINE_ID = new String("dimasik/motion_blur");
   private static final float DEFAULT_SMOOTHNESS = 0.68F;
   private static final float SMOOTHNESS_STEP = 0.01F;
   private static final String FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String FRAGMENT_SHADER = new String("motion_blur");
   private static final String UNIFORM_DECLARATION = new String("MotionBlur");
   private static final String SCENE_SAMPLER_DECLARATION = new String("SceneSampler");
   private static final String DEPTH_SAMPLER_DECLARATION = new String("DepthSampler");
   private static final String INVALID_PIPELINE_MESSAGE = new String("MotionBlur shader pipeline is invalid");
   private static final float STRENGTH_EPSILON = 1.0E-5F;
   private static final float PROJECTION_DETERMINANT_EPSILON = 1.0E-8F;
   private static final float VIEW_DETERMINANT_EPSILON = 1.0E-8F;
   private static final float YAW_BLUR_SCALE = 0.0062F;
   private static final float PITCH_BLUR_SCALE = -0.0074F;
   private static final float MOTION_ACTIVATION_SCALE = 4.0E-5F;
   private static final String MISSING_OUTPUT_MESSAGE = new String("MotionBlur output is unavailable");
   private static final String SCENE_SAMPLER_BINDING = new String("SceneSampler");
   private static final long UNIFORM_BUFFER_BYTES = 336L;
   private static final String DEPTH_SAMPLER_BINDING = new String("DepthSampler");
   private static final String UNIFORM_BINDING = new String("MotionBlur");
   private static final String APPLY_FAILURE_MESSAGE = new String("MotionBlur apply failed on {} / {} ({})");
   private static final String OUTPUT_LABEL = new String("MotionBlur output");
   private static final float SMOOTHSTEP_CUBIC_COEFFICIENT = 3.0F;
   private static final float STRENGTH_BASE = 0.38F;
   private static final float STRENGTH_SCALE = 0.92F;
   private static final float TEMPORAL_SCALE_BASE = 1.1F;
   private static final float TEMPORAL_SCALE_RANGE = 2.25F;
   private static final float SAMPLE_COUNT_RANGE = 7.0F;
   private static final float MAX_RADIUS_BASE = 24.0F;
   private static final float MAX_RADIUS_RANGE = 82.0F;
   private static final float EDGE_FOCUS_BASE = 0.3F;
   private static final float EDGE_FOCUS_RANGE = 0.42F;
   private static final float CHROMATIC_BASE = 0.22F;
   private static final float CHROMATIC_RANGE = 1.12F;
   private static final float DEPTH_GUARD = 0.68F;
   private static final float DECAY_BASE = 2.85F;
   private static final float DECAY_RANGE = 1.35F;
   private static final float ACTIVATION_BASE = 0.035F;
   private static final float ACTIVATION_RANGE = 0.075F;
   private static final float YAW_MOTION_WEIGHT = 0.00175F;
   private static final float PITCH_MOTION_WEIGHT = 0.00225F;
   private static final double MAX_TRANSLATION_MOTION = 0.12;
   private static final double TRANSLATION_MOTION_SCALE = 0.045;
   private static final String RENDER_PASS_LABEL = new String("MotionBlur");
   private static final float MIN_ANGULAR_BLUR = -0.24F;
   private static final float MAX_ANGULAR_BLUR = 0.24F;
   private static final String UNIFORM_BUFFER_LABEL = new String("MotionBlur uniforms");
   private static final Logger LOGGER = LoggerFactory.getLogger(MotionBlurModule.class);

   public void renderBlur(Matrix4fc projection, Matrix4fc viewRotation) {
      if (!this.renderFailed
         && this.isEnabled()
         && MC.level != null
         && MC.player != null
         && MC.gui.screen() == null
         && projection != null
         && viewRotation != null
         && projection.isFinite()
         && viewRotation.isFinite()) {
         this.projectionMatrix.set(projection);
         this.viewRotationMatrix.set(viewRotation);
         Camera camera = MC.gameRenderer.mainCamera();
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         if (target != null && camera != null) {
            GpuTexture colorTexture = target.getColorTexture();
            GpuTextureView colorView = target.getColorTextureView();
            GpuTexture depthTexture = target.getDepthTexture();
            GpuTextureView depthView = target.getDepthTextureView();
            if (colorTexture != null
               && !colorTexture.isClosed()
               && colorView != null
               && !colorView.isClosed()
               && depthTexture != null
               && !depthTexture.isClosed()
               && depthView != null
               && !depthView.isClosed()) {
               int width = colorTexture.getWidth(0);
               int height = colorTexture.getHeight(0);
               if (width > 1
                  && height > 1
                  && target.width == width
                  && target.height == height
                  && depthTexture.getWidth(0) == width
                  && depthTexture.getHeight(0) == height
                  && colorTexture.getFormat() == GpuFormat.RGBA8_UNORM) {
                  MotionBlurModule.BlurParameters parameters = this.calculateParameters();
                  if (parameters.strength <= 1.0E-5F) {
                     this.resetFrameHistory();
                  } else {
                     if (this.frameWidth != width || this.frameHeight != height) {
                        this.resetFrameHistory();
                        this.frameWidth = width;
                        this.frameHeight = height;
                     }

                     if (!(Math.abs(this.projectionMatrix.determinant()) <= 1.0E-8F) && !(Math.abs(this.viewRotationMatrix.determinant()) <= 1.0E-8F)) {
                        if (this.cameraType != MC.options.getCameraType()) {
                           this.resetFrameHistory();
                        }

                        this.cameraType = MC.options.getCameraType();
                        Vec3 cameraPosition = camera.position();
                        if (this.cameraFrameHistory
                           .recordFrame(
                              System.nanoTime(),
                              this.projectionMatrix,
                              this.viewRotationMatrix,
                              cameraPosition.x,
                              cameraPosition.y,
                              cameraPosition.z,
                              camera.yRot(),
                              camera.xRot()
                           )) {
                           this.previousProjection.set(this.cameraFrameHistory.interpolatedMatrix());
                           this.previousViewRotation.set(this.cameraFrameHistory.interpolatedRotation());
                           this.previousCameraPosition = new Vec3(
                              this.cameraFrameHistory.interpolatedPosition().x(),
                              this.cameraFrameHistory.interpolatedPosition().y(),
                              this.cameraFrameHistory.interpolatedPosition().z()
                           );
                           this.previousYaw = this.cameraFrameHistory.interpolatedYaw();
                           this.previousPitch = this.cameraFrameHistory.interpolatedPitch();
                           float motionAmount = this.measureCameraMotion(camera);
                           float yawBlur = clampAngularBlur(wrapYawDelta(camera.yRot() - this.previousYaw) * 0.0062F);
                           float pitchBlur = clampAngularBlur((camera.xRot() - this.previousPitch) * -0.0074F);
                           if (!(motionAmount < parameters.activation * 4.0E-5F)) {
                              this.inverseProjection.set(this.projectionMatrix).invert();
                              this.inverseViewRotation.set(this.viewRotationMatrix).invert();
                              if (this.inverseProjection.isFinite()
                                 && this.inverseViewRotation.isFinite()
                                 && this.previousProjection.isFinite()
                                 && this.previousViewRotation.isFinite()) {
                                 Vec3 cameraDisplacement = cameraPosition.subtract(this.previousCameraPosition);

                                 try {
                                    MemoryStack stack = MemoryStack.stackPush();

                                    label221: {
                                       try {
                                          int uniformSlot = this.acquireUniformSlot();
                                          if (uniformSlot < 0) {
                                             break label221;
                                          }

                                          if (!RenderSystem.getDevice().precompilePipeline(this.pipeline).isValid()) {
                                             throw new IllegalStateException(INVALID_PIPELINE_MESSAGE);
                                          }

                                          TextureTarget output = this.getOutputTarget(width, height);
                                          GpuTexture outputTexture = output.getColorTexture();
                                          GpuTextureView outputView = output.getColorTextureView();
                                          if (outputTexture == null || outputTexture.isClosed() || outputView == null || outputView.isClosed()) {
                                             throw new IllegalStateException(MISSING_OUTPUT_MESSAGE);
                                          }

                                          CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
                                          ByteBuffer uniformData = Std140Builder.onStack(stack, 336)
                                             .putMat4f(this.inverseProjection)
                                             .putMat4f(this.inverseViewRotation)
                                             .putMat4f(this.previousProjection)
                                             .putMat4f(this.previousViewRotation)
                                             .putVec4(
                                                (float)cameraDisplacement.x, (float)cameraDisplacement.y, (float)cameraDisplacement.z, parameters.strength
                                             )
                                             .putVec4(parameters.temporalScale, 0.0F, 0.0F, 0.0F)
                                             .putVec4(parameters.maxRadius, parameters.edgeFocus, parameters.chromatic, parameters.depthGuard)
                                             .putVec4(parameters.decay, parameters.activation, motionAmount, (float)parameters.samples)
                                             .putVec4(yawBlur, pitchBlur, (float)width, (float)height)
                                             .get();
                                          GpuBuffer uniformBuffer = this.uniformBuffers[uniformSlot];
                                          if (uniformBuffer == null || uniformBuffer.isClosed()) {
                                             uniformBuffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_LABEL, 136, 336L);
                                             this.uniformBuffers[uniformSlot] = uniformBuffer;
                                          }

                                          encoder.writeToBuffer(uniformBuffer.slice(), uniformData);
                                          RenderPass renderPass = encoder.createRenderPass(() -> RENDER_PASS_LABEL, outputView, Optional.empty());

                                          try {
                                             renderPass.setPipeline(this.pipeline);
                                             renderPass.bindTexture(
                                                SCENE_SAMPLER_BINDING, colorView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                                             );
                                             renderPass.bindTexture(
                                                DEPTH_SAMPLER_BINDING, depthView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
                                             );
                                             renderPass.setUniform(UNIFORM_BINDING, uniformBuffer);
                                             renderPass.draw(3, 1, 0, 0);
                                          } catch (Throwable var30) {
                                             if (renderPass != null) {
                                                try {
                                                   renderPass.close();
                                                } catch (Throwable var29) {
                                                   var30.addSuppressed(var29);
                                                }
                                             }

                                             throw var30;
                                          }

                                          if (renderPass != null) {
                                             renderPass.close();
                                          }

                                          encoder.copyTextureToTexture(outputTexture, colorTexture, 0, 0, 0, 0, 0, width, height);
                                          this.uniformFences[uniformSlot] = encoder.createFence();
                                          this.nextUniformSlot = (uniformSlot + 1) % this.uniformBuffers.length;
                                       } catch (Throwable var31) {
                                          if (stack != null) {
                                             try {
                                                stack.close();
                                             } catch (Throwable var28) {
                                                var31.addSuppressed(var28);
                                             }
                                          }

                                          throw var31;
                                       }

                                       if (stack != null) {
                                          stack.close();
                                       }

                                       return;
                                    }

                                    if (stack != null) {
                                       stack.close();
                                    }

                                    return;
                                 } catch (Throwable var32) {
                                    if (!this.renderFailed) {
                                       DeviceInfo deviceInfo = RenderSystem.getDevice().getDeviceInfo();
                                       LOGGER.error(
                                          APPLY_FAILURE_MESSAGE, new Object[]{deviceInfo.name(), deviceInfo.backendName(), deviceInfo.driverInfo(), var32}
                                       );
                                       this.renderFailed = true;
                                    }

                                    this.resetFrameHistory();
                                 }
                              } else {
                                 this.resetFrameHistory();
                              }
                           }
                        }
                     } else {
                        this.resetFrameHistory();
                     }
                  }
               } else {
                  this.resetFrameHistory();
               }
            } else {
               this.resetFrameHistory();
            }
         } else {
            this.resetFrameHistory();
         }
      } else {
         this.resetFrameHistory();
      }
   }

   @Override
   public void onDisable() {
      this.releaseResources();
   }

   private MotionBlurModule.BlurParameters calculateParameters() {
      float smoothness = Math.clamp(this.smoothnessSetting.getValue(), 0.0F, 1.0F);
      float easedSmoothness = smoothness * smoothness * (3.0F - 2.0F * smoothness);
      return new MotionBlurModule.BlurParameters(
         0.38F + easedSmoothness * 0.92F,
         1.1F + easedSmoothness * 2.25F,
         5 + Math.round(easedSmoothness * 7.0F),
         24.0F + easedSmoothness * 82.0F,
         0.3F + easedSmoothness * 0.42F,
         0.22F + easedSmoothness * 1.12F,
         0.68F,
         2.85F - easedSmoothness * 1.35F,
         0.035F + (1.0F - easedSmoothness) * 0.075F
      );
   }

   @Override
   public void onEnable() {
      this.renderFailed = false;
      this.resetFrameHistory();
   }

   private float measureCameraMotion(Camera camera) {
      float yawDelta = wrapYawDelta(camera.yRot() - this.previousYaw);
      float pitchDelta = camera.xRot() - this.previousPitch;
      double translationDistance = camera.position().distanceTo(this.previousCameraPosition);
      float rotationMotion = Math.abs(yawDelta) * 0.00175F + Math.abs(pitchDelta) * 0.00225F;
      float translationMotion = (float)Math.min(0.12, translationDistance * 0.045);
      return rotationMotion + translationMotion;
   }

   private static float clampAngularBlur(float blur) {
      return !Float.isFinite(blur) ? 0.0F : Math.clamp(blur, -0.24F, 0.24F);
   }

   private int acquireUniformSlot() {
      int offset = 0;

      int slot;
      while (true) {
         if (offset >= this.uniformBuffers.length) {
            return -1;
         }

         slot = (this.nextUniformSlot + offset) % this.uniformBuffers.length;
         GpuFence fence = this.uniformFences[slot];
         if (fence == null) {
            break;
         }

         if (fence.awaitCompletion(0L)) {
            fence.close();
            this.uniformFences[slot] = null;
            break;
         }

         offset++;
      }

      return slot;
   }

   private static float wrapYawDelta(float angle) {
      return Mth.wrapDegrees(angle);
   }

   public MotionBlurModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.smoothnessSetting = new SliderSetting(SMOOTHNESS_LABEL, 0.68F, 0.0F, 1.0F).withStep(0.01F);
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(SCENE_SAMPLER_DECLARATION)
         .withSampler(DEPTH_SAMPLER_DECLARATION)
         .build();
      this.projectionMatrix = new Matrix4f();
      this.viewRotationMatrix = new Matrix4f();
      this.previousProjection = new Matrix4f();
      this.previousViewRotation = new Matrix4f();
      this.inverseProjection = new Matrix4f();
      this.inverseViewRotation = new Matrix4f();
      this.cameraFrameHistory = new CameraFrameHistory();
      this.uniformBuffers = new GpuBuffer[3];
      this.uniformFences = new GpuFence[this.uniformBuffers.length];
      this.previousCameraPosition = Vec3.ZERO;
      this.addSettings(new Setting[]{this.smoothnessSetting});
   }

   private TextureTarget getOutputTarget(int width, int height) {
      if (this.outputTarget != null && (this.outputTarget.width != width || this.outputTarget.height != height)) {
         this.releaseOutputTarget();
      }

      if (this.outputTarget == null) {
         this.outputTarget = new TextureTarget(OUTPUT_LABEL, width, height, false, GpuFormat.RGBA8_UNORM);
      }

      return this.outputTarget;
   }

   private void resetFrameHistory() {
      this.cameraFrameHistory.clear();
      this.cameraType = null;
      this.previousCameraPosition = Vec3.ZERO;
      this.previousYaw = 0.0F;
      this.previousPitch = 0.0F;
      this.previousProjection.identity();
      this.previousViewRotation.identity();
   }

   public void releaseResources() {
      if (!RenderSystem.isOnRenderThread()) {
         MC.execute(this::releaseResources);
      } else {
         this.resetFrameHistory();
         this.renderFailed = false;
         this.nextUniformSlot = 0;

         for (int slot = 0; slot < this.uniformBuffers.length; slot++) {
            if (this.uniformFences[slot] != null) {
               this.uniformFences[slot].close();
               this.uniformFences[slot] = null;
            }

            GpuBuffer buffer = this.uniformBuffers[slot];
            this.uniformBuffers[slot] = null;
            if (buffer != null && !buffer.isClosed()) {
               RenderSystem.queueFencedTask(buffer::close);
            }
         }

         this.releaseOutputTarget();
      }
   }

   private void releaseOutputTarget() {
      TextureTarget target = this.outputTarget;
      this.outputTarget = null;
      if (target != null) {
         RenderSystem.queueFencedTask(target::destroyBuffers);
      }
   }

   private static record BlurParameters(
      float strength, float temporalScale, int samples, float maxRadius, float edgeFocus, float chromatic, float depthGuard, float decay, float activation
   ) {
   }
}
