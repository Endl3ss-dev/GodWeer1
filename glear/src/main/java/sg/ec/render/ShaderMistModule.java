package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBuffer;
import sg.ec.compat.Std140Builder;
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
import net.minecraft.client.DeltaTracker;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class ShaderMistModule extends Module {
   private static final int Гп = 80;
   private final SliderSetting speedSetting;
   private final SliderSetting sizeSetting;
   private final SliderSetting intensitySetting;
   private final SliderSetting opacitySetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting colorSetting;
   private final RenderPipeline pipeline;
   private TextureTarget sceneTarget;
   private long startedAtMillis;
   private static final String MODULE_NAME = new String("ShaderMist");
   private static final String MODULE_DESCRIPTION = new String("Шейдерное небо Pulsar");
   private static final String SPEED_LABEL = new String("Скорость");
   private static final float MIN_SPEED = 0.1F;
   private static final float MAX_SPEED = 5.0F;
   private static final float SPEED_STEP = 0.1F;
   private static final String SIZE_LABEL = new String("Размер");
   private static final float DEFAULT_SIZE = 5.0F;
   private static final float MAX_SIZE = 20.0F;
   private static final float SIZE_STEP = 0.5F;
   private static final String INTENSITY_LABEL = new String("Интенсивность");
   private static final float DEFAULT_INTENSITY = 0.01F;
   private static final float MIN_INTENSITY = 0.001F;
   private static final float MAX_INTENSITY = 0.05F;
   private static final float INTENSITY_STEP = 0.001F;
   private static final String OPACITY_LABEL = new String("Прозрачность");
   private static final float MIN_OPACITY = 0.3F;
   private static final float OPACITY_STEP = 0.05F;
   private static final String THEME_COLOR_LABEL = new String("Авто цвет под тему");
   private static final String COLOR_LABEL = new String("Цвет");
   private static final int DEFAULT_COLOR = -11885569;
   private static final String PIPELINE_LOCATION = new String("dimasik/shader_mist_pulsar");
   private static final String VERTEX_SHADER = new String("hands_fullscreen");
   private static final String FRAGMENT_SHADER = new String("shader_mist_pulsar");
   private static final String UNIFORM_DECLARATION = new String("ShaderMist");
   private static final String SCENE_SAMPLER_DECLARATION = new String("SceneSampler");
   private static final String DEPTH_SAMPLER_DECLARATION = new String("DepthSampler");
   private static final long INITIAL_START_TIME = -1L;
   private static final float MILLIS_PER_SECOND = 1000.0F;
   private static final float MIN_FOG_DISTANCE = 16.0F;
   private static final float BLOCKS_PER_CHUNK = 16.0F;
   private static final float FOG_START_DISTANCE_SCALE = 0.98F;
   private static final float FOG_END_DISTANCE_SCALE = 1.05F;
   private static final float MIN_FOG_DEPTH_GAP = 5.0E-4F;
   private static final String SCENE_SAMPLER_BINDING = new String("SceneSampler");
   private static final String DEPTH_SAMPLER_BINDING = new String("DepthSampler");
   private static final String UNIFORM_BINDING = new String("ShaderMist");
   private static final String SCENE_TARGET_NAME = new String("ShaderMist scene");
   private static final long RESET_START_TIME = -1L;
   private static final String PASS_NAME = new String("ShaderMist");
   private static final String UNIFORM_BUFFER_NAME = new String("ShaderMist uniforms");

   private void ensureSceneTarget(int width, int height) {
      if (this.sceneTarget == null) {
         this.sceneTarget = new TextureTarget(SCENE_TARGET_NAME, width, height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.sceneTarget.width != width || this.sceneTarget.height != height) {
         this.sceneTarget.resize(width, height);
      }
   }

   @Override
   public void onDisable() {
      this.startedAtMillis = -1L;
      if (this.sceneTarget != null) {
         this.sceneTarget.destroyBuffers();
         this.sceneTarget = null;
      }
   }

   public boolean isMistEnabled() {
      return this.isEnabled();
   }

   public ShaderMistModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.speedSetting = new SliderSetting(SPEED_LABEL, 1.0F, 0.1F, 5.0F).withStep(0.1F);
      this.sizeSetting = new SliderSetting(SIZE_LABEL, 5.0F, 1.0F, 20.0F).withStep(0.5F);
      this.intensitySetting = new SliderSetting(INTENSITY_LABEL, 0.01F, 0.001F, 0.05F).withStep(0.001F);
      this.opacitySetting = new SliderSetting(OPACITY_LABEL, 1.0F, 0.3F, 1.0F).withStep(0.05F);
      this.useThemeColorSetting = new BooleanSetting(THEME_COLOR_LABEL, true);
      this.colorSetting = new ColorSetting(COLOR_LABEL, false, -11885569).visibleWhen(() -> !this.useThemeColorSetting.getValue());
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
         .withSampler(SCENE_SAMPLER_DECLARATION)
         .withSampler(DEPTH_SAMPLER_DECLARATION)
         .build();
      this.startedAtMillis = -1L;
      this.addSettings(
         new Setting[]{this.speedSetting, this.sizeSetting, this.intensitySetting, this.opacitySetting, this.useThemeColorSetting, this.colorSetting}
      );
   }

   public void renderMist(Matrix4f projection, Matrix4f view, DeltaTracker deltaTracker) {
      if (this.isEnabled() && MC.player != null && MC.level != null && projection != null && view != null) {
         RenderTarget mainTarget = MC.gameRenderer.mainRenderTarget();
         if (mainTarget != null && sg.ec.compat.RenderSystem.getColorTexture(mainTarget) != null && sg.ec.compat.RenderSystem.getDepthTexture(mainTarget) != null && !sg.ec.compat.RenderSystem.getDepthTexture(mainTarget).isClosed()) {
            if (this.startedAtMillis < 0L) {
               this.startedAtMillis = System.currentTimeMillis();
            }

            int width = Math.max(1, mainTarget.width);
            int height = Math.max(1, mainTarget.height);
            this.ensureSceneTarget(width, height);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(mainTarget), sg.ec.compat.RenderSystem.getColorTexture(this.sceneTarget), 0, 0, 0, 0, 0, width, height);
            float elapsedSeconds = (float)(System.currentTimeMillis() - this.startedAtMillis) / 1000.0F;
            Vector4f color = ColorUtils.normalizedArgb(this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue());
            float yawRadians = (float)Math.toRadians((double)(-MC.gameRenderer.mainCamera().yRot()));
            float pitchRadians = (float)Math.toRadians((double)MC.gameRenderer.mainCamera().xRot());
            float fov = (float)((Integer)MC.options.fov().get()).intValue();
            float projectionM22 = projection.m22();
            float projectionM32 = projection.m32();
            float fogDistance = Math.max(16.0F, (float)MC.options.getEffectiveRenderDistance() * 16.0F);
            float fogStartDepth = projectFogDepth(fogDistance * 0.98F, projectionM22, projectionM32);
            float fogEndDepth = Math.max(projectFogDepth(fogDistance * 1.05F, projectionM22, projectionM32), fogStartDepth + 5.0E-4F);
            MemoryStack stack = MemoryStack.stackPush();

            try {
               ByteBuffer uniformData = Std140Builder.onStack(stack, 80)
                  .putVec4((float)width, (float)height, elapsedSeconds, fov)
                  .putVec4(color.x, color.y, color.z, this.opacitySetting.getValue())
                  .putVec4(this.speedSetting.getValue(), this.sizeSetting.getValue(), this.intensitySetting.getValue(), 0.0F)
                  .putVec4(yawRadians, pitchRadians, 0.0F, 0.0F)
                  .putVec4(0.0F, fogStartDepth, fogEndDepth, 0.0F)
                  .get();
               GpuBuffer uniformBuffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_NAME, 128, uniformData);

               try {
                  RenderPass pass = encoder.createRenderPass(() -> PASS_NAME, sg.ec.compat.RenderSystem.getColorTextureView(mainTarget), Optional.empty());

                  try {
                     pass.setPipeline(this.pipeline);
                     pass.bindTexture(
                        SCENE_SAMPLER_BINDING, sg.ec.compat.RenderSystem.getColorTextureView(this.sceneTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                     );
                     pass.bindTexture(
                        DEPTH_SAMPLER_BINDING, sg.ec.compat.RenderSystem.getDepthTextureView(mainTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
                     );
                     pass.setUniform(UNIFORM_BINDING, uniformBuffer);
                     pass.draw(3, 1, 0, 0);
                  } catch (Throwable var27) {
                     if (pass != null) {
                        try {
                           pass.close();
                        } catch (Throwable var26) {
                           var27.addSuppressed(var26);
                        }
                     }

                     throw var27;
                  }

                  if (pass != null) {
                     pass.close();
                  }
               } catch (Throwable var28) {
                  if (uniformBuffer != null) {
                     try {
                        uniformBuffer.close();
                     } catch (Throwable var25) {
                        var28.addSuppressed(var25);
                     }
                  }

                  throw var28;
               }

               if (uniformBuffer != null) {
                  uniformBuffer.close();
               }
            } catch (Throwable var29) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var24) {
                     var29.addSuppressed(var24);
                  }
               }

               throw var29;
            }

            if (stack != null) {
               stack.close();
            }
         }
      }
   }

   private static float projectFogDepth(float distance, float projectionM22, float projectionM32) {
      return 1.0F - DepthProjection.normalize(distance, projectionM22, projectionM32, RenderSystem.getDevice().getDeviceInfo().isZZeroToOne());
   }
}
