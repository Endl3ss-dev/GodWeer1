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
import sg.ec.compat.GpuDevice;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.FilterMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemUseAnimation;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class HandsEffectRenderer {
   private static final String COMPOSITE_PIPELINE_BASE_LOCATION = new String("base");
   private static final int BLUR_UNIFORM_BYTES = 48;
   private static final int DEFAULT_STYLE_ID = 0;
   private static final float ZERO = 0.0F;
   private final RenderPipeline baseCompositePipeline = createCompositePipeline(-1);
   private final RenderPipeline[] styleCompositePipelines = new RenderPipeline[6];
   private final RenderPipeline nothingCompositePipeline;
   private final RenderPipeline maskPipeline;
   private final RenderPipeline sceneDownsamplePipeline;
   private final RenderPipeline maskDownsamplePipeline;
   private final RenderPipeline maskUpsamplePipeline;
   private final RenderPipeline sceneGaussianPipeline;
   private final RenderPipeline maskGaussianPipeline;
   private final RenderPipeline supportPipeline;
   private final RenderPipeline itemDownsamplePipeline;
   private final RenderPipeline itemUpsamplePipeline;
   private final RenderPipeline itemGaussianPipeline;
   private final RenderPipeline itemColorPipeline;
   private final RenderPipeline outerGlowPipeline;
   private final RenderPipeline outlinePipeline;
   private final RenderPipeline glowOutlinePipeline;
   private final RenderPipeline trailDisplacePipeline;
   private final RenderPipeline energyDisplacePipeline;
   private final RenderPipeline flameTrailPipeline;
   private final RenderPipeline energyTrailPipeline;
   private final RenderPipeline ribbonDisplacePipeline;
   private final RenderPipeline ribbonTrailPipeline;
   private final RenderPipeline trailBlitPipeline;
   private RenderTarget handMask;
   private RenderTarget handSupport;
   private final HandsEffectRenderer.BlurPyramid maskBloom;
   private final HandsEffectRenderer.BlurPyramid itemBloom;
   private final HandsEffectRenderer.BlurPyramid mirrorBlur;
   private TextureTarget trailReadTarget;
   private TextureTarget trailWriteTarget;
   private TextureTarget attachedTrailTarget;
   private GpuBuffer compositeUniforms;
   private GpuBuffer glowUniforms;
   private GpuBuffer outlineUniforms;
   private GpuBuffer displacementUniforms;
   private GpuBuffer flameUniforms;
   private GpuBuffer energyUniforms;
   private GpuBuffer ribbonUniforms;
   private long lastTrailFrameNanos;
   private double ribbonPhase;
   private int ribbonFrame;
   private float smoothedRibbonLength;
   private float smoothedRibbonBrightness;
   private boolean ribbonStateInitialized;
   private float previousCameraYaw;
   private float previousCameraPitch;
   private boolean cameraStateInitialized;
   private int lastTrailMode;
   private boolean lastUseItemColor;
   private final HandsEffectRenderer.GlowUniformCache glowCache;
   private final HandsEffectRenderer.GlowUniformCache outlineCache;
   private static final String COMPOSITE_PIPELINE_HANDS_COMPOSITE_VERTEX_SHADER = new String("hands_composite");
   private static final String COMPOSITE_PIPELINE_HANDS_COMPOSITE_FRAGMENT_SHADER = new String("hands_composite");
   private static final String COMPOSITE_PIPELINE_HANDS_DATA_UNIFORM = new String("HandsData");
   private static final String COMPOSITE_PIPELINE_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final String COMPOSITE_PIPELINE_HAND_DEPTH_SAMPLER_SAMPLER = new String("HandDepthSampler");
   private static final String COMPOSITE_PIPELINE_HAND_MASK_SAMPLER_SAMPLER = new String("HandMaskSampler");
   private static final String COMPOSITE_PIPELINE_HAND_SUPPORT_SAMPLER_SAMPLER = new String("HandSupportSampler");
   private static final String COMPOSITE_PIPELINE_BLURRED_SCENE_SAMPLER_SAMPLER = new String("BlurredSceneSampler");
   private static final String COMPOSITE_PIPELINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String COMPOSITE_PIPELINE_HANDS_STYLE_DEFINE = new String("HANDS_STYLE");
   private static final String BLUR_PIPELINE_MASK_LOCATION = new String("_mask");
   private static final String BLUR_PIPELINE_ITEM_LOCATION = new String("_item");
   private static final String BLUR_PIPELINE_SCENE_LOCATION = new String("_scene");
   private static final String BLUR_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String BLUR_PIPELINE_SAMPLER0_SAMPLER = new String("Sampler0");
   private static final String BLUR_PIPELINE_HANDS_MASK_DEFINE = new String("HANDS_MASK");
   private static final String BLUR_PIPELINE_HANDS_BLUR_UNIFORM = new String("HandsBlur");
   private static final String NOTHING_COMPOSITE_PIPELINE_DIMASIK_HANDS_NOTHING_COMPOSITE_LOCATION = new String("dimasik/hands_nothing_composite");
   private static final String NOTHING_COMPOSITE_PIPELINE_HANDS_COMPOSITE_VERTEX_SHADER = new String("hands_composite");
   private static final String NOTHING_COMPOSITE_PIPELINE_HANDS_NOTHING_COMPOSITE_FRAGMENT_SHADER = new String("hands_nothing_composite");
   private static final String NOTHING_COMPOSITE_PIPELINE_HANDS_DATA_UNIFORM = new String("HandsData");
   private static final String NOTHING_COMPOSITE_PIPELINE_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final String NOTHING_COMPOSITE_PIPELINE_HAND_MASK_SAMPLER_SAMPLER = new String("HandMaskSampler");
   private static final String NOTHING_COMPOSITE_PIPELINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String MASK_PIPELINE_DIMASIK_HANDS_MASK_LOCATION = new String("dimasik/hands_mask");
   private static final String MASK_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String MASK_PIPELINE_HANDS_MASK_FRAGMENT_SHADER = new String("hands_mask");
   private static final String MASK_PIPELINE_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final String MASK_PIPELINE_HAND_DEPTH_SAMPLER_SAMPLER = new String("HandDepthSampler");
   private static final String SCENE_DOWNSAMPLE_PIPELINE_HANDS_DOWNSAMPLE_LABEL = new String("hands_downsample");
   private static final String MASK_DOWNSAMPLE_PIPELINE_HANDS_DOWNSAMPLE_LABEL = new String("hands_downsample");
   private static final String MASK_UPSAMPLE_PIPELINE_HANDS_UPSAMPLE_LABEL = new String("hands_upsample");
   private static final String SCENE_GAUSSIAN_PIPELINE_HANDS_GAUSSIAN_LABEL = new String("hands_gaussian");
   private static final String MASK_GAUSSIAN_PIPELINE_HANDS_GAUSSIAN_LABEL = new String("hands_gaussian");
   private static final String SUPPORT_PIPELINE_HANDS_SUPPORT_LABEL = new String("hands_support");
   private static final String ITEM_DOWNSAMPLE_PIPELINE_HANDS_DOWNSAMPLE_LABEL = new String("hands_downsample");
   private static final String ITEM_UPSAMPLE_PIPELINE_HANDS_UPSAMPLE_LABEL = new String("hands_upsample");
   private static final String ITEM_GAUSSIAN_PIPELINE_HANDS_GAUSSIAN_LABEL = new String("hands_gaussian");
   private static final String ITEM_COLOR_PIPELINE_DIMASIK_HANDS_ITEM_COLOR_LOCATION = new String("dimasik/hands_item_color");
   private static final String ITEM_COLOR_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String ITEM_COLOR_PIPELINE_HANDS_ITEM_COLOR_FRAGMENT_SHADER = new String("hands_item_color");
   private static final String ITEM_COLOR_PIPELINE_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final String ITEM_COLOR_PIPELINE_HAND_MASK_SAMPLER_SAMPLER = new String("HandMaskSampler");
   private static final String OUTER_GLOW_PIPELINE_DIMASIK_HANDS_OUTER_GLOW_LOCATION = new String("dimasik/hands_outer_glow");
   private static final String OUTER_GLOW_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String OUTER_GLOW_PIPELINE_HANDS_OUTER_GLOW_FRAGMENT_SHADER = new String("hands_outer_glow");
   private static final String OUTER_GLOW_PIPELINE_HANDS_GLOW_UNIFORM = new String("HandsGlow");
   private static final String OUTER_GLOW_PIPELINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String OUTER_GLOW_PIPELINE_HAND_MASK_SAMPLER_SAMPLER = new String("HandMaskSampler");
   private static final String OUTLINE_PIPELINE_DIMASIK_HANDS_OUTLINE_LOCATION = new String("dimasik/hands_outline");
   private static final String OUTLINE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String OUTLINE_PIPELINE_HANDS_OUTLINE_FRAGMENT_SHADER = new String("hands_outline");
   private static final String OUTLINE_PIPELINE_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final String OUTLINE_PIPELINE_HANDS_GLOW_UNIFORM = new String("HandsGlow");
   private static final String OUTLINE_PIPELINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String OUTLINE_PIPELINE_HAND_MASK_SAMPLER_SAMPLER = new String("HandMaskSampler");
   private static final String GLOW_OUTLINE_PIPELINE_DIMASIK_HANDS_GLOW_OUTLINE_LOCATION = new String("dimasik/hands_glow_outline");
   private static final String GLOW_OUTLINE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String GLOW_OUTLINE_PIPELINE_HANDS_GLOW_OUTLINE_FRAGMENT_SHADER = new String("hands_glow_outline");
   private static final String GLOW_OUTLINE_PIPELINE_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final String GLOW_OUTLINE_PIPELINE_HANDS_GLOW_UNIFORM = new String("HandsGlow");
   private static final String GLOW_OUTLINE_PIPELINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String GLOW_OUTLINE_PIPELINE_HAND_MASK_SAMPLER_SAMPLER = new String("HandMaskSampler");
   private static final String TRAIL_DISPLACE_PIPELINE_DIMASIK_HANDS_TRAIL_DISPLACE_LOCATION = new String("dimasik/hands_trail_displace");
   private static final String TRAIL_DISPLACE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String TRAIL_DISPLACE_PIPELINE_HANDS_TRAIL_DISPLACE_FRAGMENT_SHADER = new String("hands_trail_displace");
   private static final String TRAIL_DISPLACE_PIPELINE_TRAIL_DISPLACE_UNIFORM = new String("TrailDisplace");
   private static final String TRAIL_DISPLACE_PIPELINE_TRAIL_SAMPLER_SAMPLER = new String("TrailSampler");
   private static final String ENERGY_DISPLACE_PIPELINE_DIMASIK_HANDS_TRAIL_ENERGY_DISPLACE_LOCATION = new String("dimasik/hands_trail_energy_displace");
   private static final String ENERGY_DISPLACE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String ENERGY_DISPLACE_PIPELINE_HANDS_TRAIL_ENERGY_DISPLACE_FRAGMENT_SHADER = new String("hands_trail_energy_displace");
   private static final String ENERGY_DISPLACE_PIPELINE_TRAIL_DISPLACE_UNIFORM = new String("TrailDisplace");
   private static final String ENERGY_DISPLACE_PIPELINE_TRAIL_SAMPLER_SAMPLER = new String("TrailSampler");
   private static final String FLAME_TRAIL_PIPELINE_DIMASIK_HANDS_TRAIL_FLAME_LOCATION = new String("dimasik/hands_trail_flame");
   private static final String FLAME_TRAIL_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String FLAME_TRAIL_PIPELINE_HANDS_TRAIL_FLAME_FRAGMENT_SHADER = new String("hands_trail_flame");
   private static final String FLAME_TRAIL_PIPELINE_TRAIL_FLAME_UNIFORM = new String("TrailFlame");
   private static final String FLAME_TRAIL_PIPELINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String ENERGY_TRAIL_PIPELINE_DIMASIK_HANDS_TRAIL_ENERGY_LOCATION = new String("dimasik/hands_trail_energy");
   private static final String ENERGY_TRAIL_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String ENERGY_TRAIL_PIPELINE_HANDS_TRAIL_ENERGY_FRAGMENT_SHADER = new String("hands_trail_energy");
   private static final String ENERGY_TRAIL_PIPELINE_TRAIL_ENERGY_UNIFORM = new String("TrailEnergy");
   private static final String ENERGY_TRAIL_PIPELINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String RIBBON_DISPLACE_PIPELINE_DIMASIK_HANDS_TRAIL_RIBBON_DISPLACE_LOCATION = new String("dimasik/hands_trail_ribbon_displace");
   private static final String RIBBON_DISPLACE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String RIBBON_DISPLACE_PIPELINE_HANDS_TRAIL_RIBBON_DISPLACE_FRAGMENT_SHADER = new String("hands_trail_ribbon_displace");
   private static final String RIBBON_DISPLACE_PIPELINE_TRAIL_DISPLACE_UNIFORM = new String("TrailDisplace");
   private static final String RIBBON_DISPLACE_PIPELINE_TRAIL_SAMPLER_SAMPLER = new String("TrailSampler");
   private static final String RIBBON_TRAIL_PIPELINE_DIMASIK_HANDS_TRAIL_RIBBON_LOCATION = new String("dimasik/hands_trail_ribbon");
   private static final String RIBBON_TRAIL_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String RIBBON_TRAIL_PIPELINE_HANDS_TRAIL_RIBBON_FRAGMENT_SHADER = new String("hands_trail_ribbon");
   private static final String RIBBON_TRAIL_PIPELINE_TRAIL_RIBBON_UNIFORM = new String("TrailRibbon");
   private static final String RIBBON_TRAIL_PIPELINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String TRAIL_BLIT_PIPELINE_DIMASIK_HANDS_TRAIL_BLIT_LOCATION = new String("dimasik/hands_trail_blit");
   private static final String TRAIL_BLIT_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER = new String("hands_fullscreen");
   private static final String TRAIL_BLIT_PIPELINE_HANDS_TRAIL_BLIT_FRAGMENT_SHADER = new String("hands_trail_blit");
   private static final String TRAIL_BLIT_PIPELINE_TRAIL_SAMPLER_SAMPLER = new String("TrailSampler");
   private static final String MASK_BLOOM_HANDS_BLOOM_LABEL = new String("hands-bloom");
   private static final String ITEM_BLOOM_HANDS_ITEM_BLOOM_LABEL = new String("hands-item-bloom");
   private static final String MIRROR_BLUR_HANDS_MIRROR_LABEL = new String("hands-mirror");
   private static final String HAND_SUPPORT_HANDS_SUPPORT_TARGET_LABEL = new String("hands-support");
   private static final float MIN_OUTER_GLOW_BRIGHTNESS = 0.001F;
   private static final float MIN_INNER_GLOW = 0.001F;
   private static final float MIN_OUTLINE_THICKNESS = 0.001F;
   private static final float MIN_MIRROR_BLEND = 0.001F;
   private static final float MIRROR_BLUR_BASE = 0.6F;
   private static final float MIRROR_BLUR_STRENGTH_SCALE = 3.8F;
   private static final float MIRROR_BLUR_SIGMA_SCALE = 0.25F;
   private static final String COMPOSITE_UNIFORMS_HANDS_DATA_BUFFER_LABEL = new String("handsData");
   private static final float MAX_BLOOM_BLUR_LEVEL = 5.0F;
   private static final float MIN_ENERGY_BLUR_LEVEL = 3.0F;
   private static final float BLOOM_SIGMA_BASE = 1.5F;
   private static final float BLOOM_SIGMA_STEP = 2.5F;
   private static final float OUTLINE_BLUR_SIGMA = 0.75F;
   private static final double HALF_FOV_SCALE = 0.5;
   private static final String COMPOSITE_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final float MIN_SHADER_OPACITY = 0.001F;
   private static final String COMPOSITE_NOTHING_HAND_MASK_SAMPLER = new String("HandMaskSampler");
   private static final String COMPOSITE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String COMPOSITE_HAND_SUPPORT_SAMPLER_SAMPLER = new String("HandSupportSampler");
   private static final String COMPOSITE_HAND_DEPTH_SAMPLER_SAMPLER = new String("HandDepthSampler");
   private static final String COMPOSITE_EFFECT_HAND_MASK_SAMPLER = new String("HandMaskSampler");
   private static final String COMPOSITE_BLURRED_SCENE_SAMPLER_SAMPLER = new String("BlurredSceneSampler");
   private static final String COMPOSITE_HANDS_DATA_UNIFORM = new String("HandsData");
   private static final String MASK_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final String MASK_HAND_DEPTH_SAMPLER_SAMPLER = new String("HandDepthSampler");
   private static final String EXTRACT_ITEM_COLOR_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final float BLUR_FAST_PATH_MAX_SIGMA = 0.75F;
   private static final String EXTRACT_ITEM_COLOR_HAND_MASK_SAMPLER_SAMPLER = new String("HandMaskSampler");
   private static final String BLUR_PASS_SAMPLER0_SAMPLER = new String("Sampler0");
   private static final String BLUR_PASS_HANDS_BLUR_UNIFORM = new String("HandsBlur");
   private static final String GLOW_OUTLINE_HANDS_OUTLINE_DATA_BUFFER_LABEL = new String("handsOutlineData");
   private static final String GLOW_OUTLINE_HANDS_GLOW_DATA_BUFFER_LABEL = new String("handsGlowData");
   private static final String GLOW_OUTLINE_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String GLOW_OUTLINE_HAND_MASK_SAMPLER_SAMPLER = new String("HandMaskSampler");
   private static final String GLOW_OUTLINE_HAND_SAMPLER_SAMPLER = new String("HandSampler");
   private static final String GLOW_OUTLINE_HANDS_GLOW_UNIFORM = new String("HandsGlow");
   private static final String DISPLACEMENT_UNIFORMS_HANDS_TRAIL_DISPLACE_DATA_BUFFER_LABEL = new String("handsTrailDisplaceData");
   private static final float MAX_FRAME_DELTA_SECONDS = 0.1F;
   private static final float NANOS_PER_DELTA_SECOND = 1.0E9F;
   private static final float INITIAL_FRAME_DELTA_SECONDS = 0.016666668F;
   private static final long TRAIL_TIME_WRAP_NANOS = 100000000000L;
   private static final float NANOS_PER_PHASE_SECOND = 1.0E9F;
   private static final float SWAY_ANGULAR_FREQUENCY = (float) (Math.PI * 8.0 / 5.0);
   private static final float ENERGY_RISE_SCALE = 0.035F;
   private static final float ENERGY_SWAY_SCALE = 0.018F;
   private static final float MAX_YAW_DELTA_DEGREES = 180.0F;
   private static final float POSITIVE_YAW_WRAP_DEGREES = 360.0F;
   private static final float MIN_YAW_DELTA_DEGREES = -180.0F;
   private static final float NEGATIVE_YAW_WRAP_DEGREES = 360.0F;
   private static final float MIN_CAMERA_OFFSET_X = -0.25F;
   private static final float MAX_CAMERA_OFFSET_X = 0.25F;
   private static final float MIN_CAMERA_OFFSET_Y = -0.25F;
   private static final float MAX_CAMERA_OFFSET_Y = 0.25F;
   private static final float RIBBON_FADE_NUMERATOR = 0.045F;
   private static final float MIN_RIBBON_FADE_LENGTH = 0.15F;
   private static final float ENERGY_FADE_NUMERATOR = 0.048F;
   private static final float MIN_ENERGY_FADE_LENGTH = 0.4F;
   private static final float ENERGY_TURBULENCE_SCALE = 0.32F;
   private static final String TRAIL_HISTORY_SAMPLER = new String("TrailSampler");
   private static final String TRAIL_TRAIL_DISPLACE_UNIFORM = new String("TrailDisplace");
   private static final String TRAIL_BLIT_SAMPLER = new String("TrailSampler");
   private static final String ATTACHED_TRAIL_BLIT_SAMPLER = new String("TrailSampler");
   private static final float ATTACHED_TRAIL_DELTA_SECONDS = 0.016666668F;
   private static final String FLAME_UNIFORMS_HANDS_TRAIL_FLAME_DATA_BUFFER_LABEL = new String("handsTrailFlameData");
   private static final String FLAME_TRAIL_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String FLAME_TRAIL_TRAIL_FLAME_UNIFORM = new String("TrailFlame");
   private static final String ENERGY_UNIFORMS_HANDS_TRAIL_ENERGY_DATA_BUFFER_LABEL = new String("handsTrailEnergyData");
   private static final String ENERGY_TRAIL_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String ENERGY_TRAIL_TRAIL_ENERGY_UNIFORM = new String("TrailEnergy");
   private static final String RIBBON_UNIFORMS_HANDS_TRAIL_RIBBON_DATA_BUFFER_LABEL = new String("handsTrailRibbonData");
   private static final float MIN_RIBBON_BRIGHTNESS = 0.001F;
   private static final String RIBBON_TRAIL_BLOOM_SAMPLER_SAMPLER = new String("BloomSampler");
   private static final String RIBBON_TRAIL_TRAIL_RIBBON_UNIFORM = new String("TrailRibbon");
   private static final String TRAIL_READ_TARGET_HANDS_TRAIL_A_LABEL = new String("hands-trail-a");
   private static final float EATING_RIBBON_LENGTH = 0.65F;
   private static final float EATING_RIBBON_BRIGHTNESS = 0.7F;
   private static final float ATTACK_RIBBON_LENGTH = 0.15F;
   private static final float ATTACK_RIBBON_BRIGHTNESS = 1.15F;
   private static final float RIBBON_SMOOTHING_RATE = 16.0F;
   private static final String TRAIL_WRITE_TARGET_HANDS_TRAIL_B_LABEL = new String("hands-trail-b");
   private static final String ATTACHED_TRAIL_TARGET_HANDS_ATTACHED_TRAIL_LABEL = new String("hands-attached-trail");
   private static final String HAND_MASK_HANDS_MASK_LABEL = new String("hands-mask");
   private static final String RIBBON_TRAIL_HANDS_TRAIL_RIBBON_PASS_LABEL = new String("handsTrailRibbon");
   private static final float RED_NORMALIZATION = 255.0F;
   private static final float GREEN_NORMALIZATION = 255.0F;
   private static final float BLUE_NORMALIZATION = 255.0F;
   private static final float ALPHA_NORMALIZATION = 255.0F;
   private static final String ENERGY_TRAIL_HANDS_TRAIL_ENERGY_PASS_LABEL = new String("handsTrailEnergy");
   private static final String FLAME_TRAIL_HANDS_TRAIL_FLAME_PASS_LABEL = new String("handsTrailFlame");
   private static final String TRAIL_HANDS_ATTACHED_TRAIL_PASS_LABEL = new String("handsAttachedTrail");
   private static final String TRAIL_HANDS_TRAIL_BLIT_PASS_LABEL = new String("handsTrailBlit");
   private static final String TRAIL_HANDS_TRAIL_DISPLACE_PASS_LABEL = new String("handsTrailDisplace");
   private static final String GLOW_OUTLINE_HANDS_GLOW_OUTLINE_PASS_LABEL = new String("handsGlowOutline");
   private static final String GLOW_OUTLINE_HANDS_OUTLINE_PASS_LABEL = new String("handsOutline");
   private static final String GLOW_OUTLINE_HANDS_OUTER_GLOW_PASS_LABEL = new String("handsOuterGlow");
   private static final String BLUR_PASS_HANDS_BLUR_PASS_LABEL = new String("handsBlur");
   private static final String EXTRACT_ITEM_COLOR_HANDS_ITEM_COLOR_PASS_LABEL = new String("handsItemColor");
   private static final String MASK_HANDS_MASK_PASS_LABEL = new String("handsMask");
   private static final String COMPOSITE_HANDS_COMPOSITE_PASS_LABEL = new String("handsComposite");
   public static final HandsEffectRenderer INSTANCE = new HandsEffectRenderer();

   private void renderFlameTrail(CommandEncoder encoder, RenderTarget bloom, RenderTarget output, HandsModule settings, float deltaSeconds) {
      MemoryStack stack = MemoryStack.stackPush();

      try {
         Std140Builder uniforms = Std140Builder.onStack(stack, 48)
            .putVec4(settings.getBrightness(), settings.usesItemColor() ? 1.0F : 0.0F, 0.0F, deltaSeconds);
         putColor(uniforms, settings.getPrimaryGlowColor());
         putColor(uniforms, settings.getSecondaryGlowColor());
         ByteBuffer data = uniforms.get();
         this.flameUniforms = this.ensureUniformBuffer(this.flameUniforms, 48, FLAME_UNIFORMS_HANDS_TRAIL_FLAME_DATA_BUFFER_LABEL);
         encoder.writeToBuffer(this.flameUniforms.slice(), data);
         RenderPass pass = encoder.createRenderPass(() -> FLAME_TRAIL_HANDS_TRAIL_FLAME_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(output), Optional.empty());

         try {
            pass.setPipeline(this.flameTrailPipeline);
            pass.bindTexture(FLAME_TRAIL_BLOOM_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(bloom), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.setUniform(FLAME_TRAIL_TRAIL_FLAME_UNIFORM, this.flameUniforms);
            pass.draw(3, 1, 0, 0);
         } catch (Throwable var14) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var13) {
                  var14.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (pass != null) {
            pass.close();
         }
      } catch (Throwable var15) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var12) {
               var15.addSuppressed(var12);
            }
         }

         throw var15;
      }

      if (stack != null) {
         stack.close();
      }
   }

   public void releaseResources() {
      if (this.handMask != null) {
         this.handMask.destroyBuffers();
      }

      if (this.handSupport != null) {
         this.handSupport.destroyBuffers();
      }

      this.handMask = null;
      this.handSupport = null;
      this.releasePyramid(this.maskBloom);
      this.releasePyramid(this.itemBloom);
      this.releasePyramid(this.mirrorBlur);
      if (this.trailReadTarget != null) {
         this.trailReadTarget.destroyBuffers();
      }

      if (this.trailWriteTarget != null) {
         this.trailWriteTarget.destroyBuffers();
      }

      if (this.attachedTrailTarget != null) {
         this.attachedTrailTarget.destroyBuffers();
      }

      this.attachedTrailTarget = null;
      this.trailReadTarget = null;
      this.trailWriteTarget = null;
      this.resetTrailState();
      this.lastTrailMode = -1;
      this.lastUseItemColor = false;
      this.glowCache.invalidate();
      this.outlineCache.invalidate();
      this.closeBuffer(this.compositeUniforms);
      this.closeBuffer(this.glowUniforms);
      this.closeBuffer(this.outlineUniforms);
      this.closeBuffer(this.displacementUniforms);
      this.closeBuffer(this.flameUniforms);
      this.closeBuffer(this.energyUniforms);
      this.closeBuffer(this.ribbonUniforms);
      this.compositeUniforms = null;
      this.glowUniforms = null;
      this.outlineUniforms = null;
      this.displacementUniforms = null;
      this.flameUniforms = null;
      this.energyUniforms = null;
      this.ribbonUniforms = null;
   }

   private static RenderPipeline createCompositePipeline(int styleId) {
      RenderPipelineBuilder builder = RenderPipelineBuilder.create()
         .withLocation("dimasik/hands_composite_" + (styleId < 0 ? COMPOSITE_PIPELINE_BASE_LOCATION : styleId))
         .withVertexShader(ResourceIdentifiers.core(COMPOSITE_PIPELINE_HANDS_COMPOSITE_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(COMPOSITE_PIPELINE_HANDS_COMPOSITE_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withColorWrite(true, true)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(COMPOSITE_PIPELINE_HANDS_DATA_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(COMPOSITE_PIPELINE_HAND_SAMPLER_SAMPLER)
         .withSampler(COMPOSITE_PIPELINE_HAND_DEPTH_SAMPLER_SAMPLER)
         .withSampler(COMPOSITE_PIPELINE_HAND_MASK_SAMPLER_SAMPLER)
         .withSampler(COMPOSITE_PIPELINE_HAND_SUPPORT_SAMPLER_SAMPLER)
         .withSampler(COMPOSITE_PIPELINE_BLURRED_SCENE_SAMPLER_SAMPLER)
         .withSampler(COMPOSITE_PIPELINE_BLOOM_SAMPLER_SAMPLER);
      builder.withShaderDefine(COMPOSITE_PIPELINE_HANDS_STYLE_DEFINE, styleId);
      return builder.build();
   }

   private void resetTrailState() {
      this.lastTrailFrameNanos = 0L;
      this.cameraStateInitialized = false;
      this.ribbonPhase = 0.0;
      this.ribbonFrame = 0;
      this.ribbonStateInitialized = false;
   }

   public void composite(RenderTarget capture, RenderTarget output, HandsModule settings) {
      CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
      if (this.lastUseItemColor != settings.usesItemColor()) {
         this.lastUseItemColor = settings.usesItemColor();
         this.glowCache.invalidate();
         this.outlineCache.invalidate();
         this.clearTrailHistory(encoder);
         this.releasePyramid(this.lastUseItemColor ? this.maskBloom : this.itemBloom);
      }

      boolean mirrorEnabled = settings.usesMirror();
      boolean trailEnabled = settings.isTrailEnabled();
      boolean outerGlowEnabled = settings.isGlowEnabled() && settings.getBrightness() > 0.001F;
      boolean bloomNeeded = settings.isGlowEnabled() && (outerGlowEnabled || settings.getInnerGlow() > 0.001F || trailEnabled);
      int outlineColor = settings.getOutlineColor();
      boolean outlineEnabled = settings.isOutlineEnabled() && settings.getOutlineThickness() > 0.001F && outlineColor >>> 24 != 0;
      boolean combineGlowOutline = outerGlowEnabled && outlineEnabled && outlineColor >>> 24 == 255;
      RenderTarget mirrorScene = capture;
      if (mirrorEnabled && settings.getBlending() > 0.001F) {
         mirrorScene = this.blur(output, this.mirrorBlur, 2, (0.6F + settings.getBlurStrength() * 3.8F) * 0.25F, false, encoder);
      }

      this.ensureMaskTarget(capture.width, capture.height);
      this.renderMask(capture, encoder);
      boolean nothingMode = settings.isNothingMode();
      boolean fastMode = settings.isFastModeEnabled();
      if (!nothingMode) {
         this.handSupport = this.ensureTarget(
            this.handSupport, HAND_SUPPORT_HANDS_SUPPORT_TARGET_LABEL, Math.max(2, (capture.width + 1) / 2), Math.max(2, (capture.height + 1) / 2), true
         );
         if (fastMode) {
            encoder.clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.handSupport), new Vector4f(0.0F));
         } else {
            this.renderBlurPass(this.handMask, this.handSupport, this.supportPipeline, null, encoder);
         }
      }

      if (!trailEnabled && this.lastTrailMode != -1) {
         this.clearTrailHistory(encoder);
         this.lastTrailMode = -1;
         this.resetTrailState();
      }

      RenderTarget bloom = null;
      if (bloomNeeded) {
         float blurLevel = Math.clamp(settings.getBlur(), 1.0F, 5.0F);
         if (settings.isEnergyTrail()) {
            blurLevel = Math.max(3.0F, blurLevel);
         }

         int downsampleLevels = blurLevel <= 1.0F ? 1 : 2;
         if (fastMode && downsampleLevels < 3) {
            downsampleLevels++;
         }

         float sigma = (1.5F + (blurLevel - 1.0F) * 2.5F) / (float)(1 << downsampleLevels);
         bloom = this.prepareBloom(capture, settings, downsampleLevels, sigma, trailEnabled, encoder);
         if (trailEnabled) {
            this.renderTrail(bloom, output, settings, encoder);
         }

         if (outerGlowEnabled && !combineGlowOutline) {
            this.renderGlowOutline(bloom, this.handMask, capture, output, settings, true, false, this.outerGlowPipeline, encoder);
         }
      }

      if (outlineEnabled) {
         if (bloom == null) {
            bloom = this.prepareBloom(capture, settings, 1, 0.75F, false, encoder);
         }

         this.renderGlowOutline(
            bloom,
            this.handMask,
            capture,
            output,
            settings,
            combineGlowOutline,
            true,
            combineGlowOutline ? this.glowOutlinePipeline : this.outlinePipeline,
            encoder
         );
      }

      MemoryStack stack = MemoryStack.stackPush();

      try {
         float fov = (float)((Integer)Minecraft.getInstance().options.fov().get()).intValue();
         float tanHalfFov = (float)Math.tan(Math.toRadians((double)fov) * 0.5);
         float aspectRatio = (float)output.width / (float)Math.max(1, output.height);
         Std140Builder uniforms = Std140Builder.onStack(stack, 240)
            .putVec4((float)settings.getEffectModeId(), (float)settings.getShaderStyleId(), settings.getElapsedSeconds(), settings.getShaderSpeed())
            .putVec4(settings.getShaderScale(), settings.getShaderGlow(), settings.getShaderOpacity(), settings.getShaderShadowStrength())
            .putVec4(
               settings.areStarsEnabled() ? 1.0F : 0.0F,
               settings.preservesShaderShadows() ? 1.0F : 0.0F,
               settings.isRainbowEnabled() ? 1.0F : 0.0F,
               settings.preservesShadows() ? 1.0F : 0.0F
            )
            .putVec4(settings.getFillOpacity(), settings.getShadowStrength(), settings.getRainbowSpeed(), settings.getRainbowScale())
            .putVec4(settings.getBlending(), settings.getMirrorDistortion(), bloomNeeded ? 1.0F : 0.0F, settings.getBlur())
            .putVec4(settings.getBrightness(), settings.usesItemColor() ? 1.0F : 0.0F, 0.0F, settings.getInnerGlow())
            .putVec4(aspectRatio, tanHalfFov, (float)settings.getShaderSampleCount(), settings.getBlurStrength());
         putColor(uniforms, settings.getPrimaryShaderColor());
         putColor(uniforms, settings.getSecondaryShaderColor());
         putColor(uniforms, settings.getFillColor());
         putColor(uniforms, settings.getThemeColor());
         putColor(uniforms, settings.getPrimaryGlowColor());
         putColor(uniforms, settings.getSecondaryGlowColor());
         ByteBuffer data = uniforms.putVec2((float)capture.width, (float)capture.height).get();
         this.compositeUniforms = this.ensureUniformBuffer(this.compositeUniforms, 240, COMPOSITE_UNIFORMS_HANDS_DATA_BUFFER_LABEL);
         encoder.writeToBuffer(this.compositeUniforms.slice(), data);
      } catch (Throwable var23) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var22) {
               var23.addSuppressed(var22);
            }
         }

         throw var23;
      }

      if (stack != null) {
         stack.close();
      }

      RenderPipeline pipeline = nothingMode ? this.nothingCompositePipeline : this.baseCompositePipeline;
      if (!nothingMode && settings.usesShader() && settings.getShaderOpacity() > 0.001F) {
         int style = Math.clamp((long)settings.getShaderStyleId(), 0, this.styleCompositePipelines.length - 1);
         if (this.styleCompositePipelines[style] == null) {
            this.styleCompositePipelines[style] = createCompositePipeline(style);
         }

         pipeline = this.styleCompositePipelines[style];
      }

      RenderPass pass = encoder.createRenderPass(() -> COMPOSITE_HANDS_COMPOSITE_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(output), Optional.empty());

      try {
         RenderSystem.bindDefaultUniforms(pass);
         pass.bindTexture(COMPOSITE_HAND_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(capture), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         if (nothingMode) {
            pass.bindTexture(
               COMPOSITE_NOTHING_HAND_MASK_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.handMask), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
         }

         pass.bindTexture(
            COMPOSITE_BLOOM_SAMPLER_SAMPLER,
            sg.ec.compat.RenderSystem.getColorTextureView((bloom != null ? bloom : this.handMask)),
            RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
         );
         if (!nothingMode) {
            pass.bindTexture(
               COMPOSITE_HAND_SUPPORT_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.handSupport), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            pass.bindTexture(
               COMPOSITE_HAND_DEPTH_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getDepthTextureView(capture), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
            pass.bindTexture(
               COMPOSITE_EFFECT_HAND_MASK_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.handMask), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
            pass.bindTexture(
               COMPOSITE_BLURRED_SCENE_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(mirrorScene), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
         }

         pass.setUniform(COMPOSITE_HANDS_DATA_UNIFORM, this.compositeUniforms);
         pass.setPipeline(pipeline);
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var24) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var21) {
               var24.addSuppressed(var21);
            }
         }

         throw var24;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private void renderEnergyTrail(CommandEncoder encoder, RenderTarget bloom, RenderTarget output, HandsModule settings, float deltaSeconds, float timeSeconds) {
      MemoryStack stack = MemoryStack.stackPush();

      try {
         Std140Builder uniforms = Std140Builder.onStack(stack, 64)
            .putVec4(settings.getBrightness(), settings.usesItemColor() ? 1.0F : 0.0F, 0.0F, deltaSeconds)
            .putVec4(timeSeconds, settings.getEnergyBrightness(), settings.getEnergyPulse(), 0.0F);
         putColor(uniforms, settings.getPrimaryGlowColor());
         putColor(uniforms, settings.getSecondaryGlowColor());
         ByteBuffer data = uniforms.get();
         this.energyUniforms = this.ensureUniformBuffer(this.energyUniforms, 64, ENERGY_UNIFORMS_HANDS_TRAIL_ENERGY_DATA_BUFFER_LABEL);
         encoder.writeToBuffer(this.energyUniforms.slice(), data);
         RenderPass pass = encoder.createRenderPass(() -> ENERGY_TRAIL_HANDS_TRAIL_ENERGY_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(output), Optional.empty());

         try {
            pass.setPipeline(this.energyTrailPipeline);
            pass.bindTexture(ENERGY_TRAIL_BLOOM_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(bloom), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            pass.setUniform(ENERGY_TRAIL_TRAIL_ENERGY_UNIFORM, this.energyUniforms);
            pass.draw(3, 1, 0, 0);
         } catch (Throwable var15) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var14) {
                  var15.addSuppressed(var14);
               }
            }

            throw var15;
         }

         if (pass != null) {
            pass.close();
         }
      } catch (Throwable var16) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var13) {
               var16.addSuppressed(var13);
            }
         }

         throw var16;
      }

      if (stack != null) {
         stack.close();
      }
   }

   private void renderRibbonTrail(CommandEncoder encoder, RenderTarget bloom, RenderTarget output, HandsModule settings, float deltaSeconds, float timeSeconds) {
      float brightness = settings.getBrightness() * settings.getRibbonBrightness() * this.smoothedRibbonBrightness;
      if (!(brightness <= 0.001F)) {
         MemoryStack stack = MemoryStack.stackPush();

         try {
            Std140Builder uniforms = Std140Builder.onStack(stack, 64)
               .putVec4(brightness, timeSeconds, deltaSeconds, settings.getRibbonWidth())
               .putVec4(settings.getRibbonBend(), (float)bloom.width / (float)Math.max(1, bloom.height), settings.usesItemColor() ? 1.0F : 0.0F, 0.0F);
            putColor(uniforms, settings.getPrimaryGlowColor());
            putColor(uniforms, settings.getSecondaryGlowColor());
            this.ribbonUniforms = this.ensureUniformBuffer(this.ribbonUniforms, 64, RIBBON_UNIFORMS_HANDS_TRAIL_RIBBON_DATA_BUFFER_LABEL);
            encoder.writeToBuffer(this.ribbonUniforms.slice(), uniforms.get());
            RenderPass pass = encoder.createRenderPass(() -> RIBBON_TRAIL_HANDS_TRAIL_RIBBON_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(output), Optional.empty());

            try {
               pass.setPipeline(this.ribbonTrailPipeline);
               pass.bindTexture(
                  RIBBON_TRAIL_BLOOM_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(bloom), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
               );
               pass.setUniform(RIBBON_TRAIL_TRAIL_RIBBON_UNIFORM, this.ribbonUniforms);
               pass.draw(3, 1, 0, 0);
            } catch (Throwable var15) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            if (pass != null) {
               pass.close();
            }
         } catch (Throwable var16) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var13) {
                  var16.addSuppressed(var13);
               }
            }

            throw var16;
         }

         if (stack != null) {
            stack.close();
         }
      }
   }

   private void extractItemColor(RenderTarget capture, RenderTarget output, CommandEncoder encoder) {
      RenderPass pass = encoder.createRenderPass(() -> EXTRACT_ITEM_COLOR_HANDS_ITEM_COLOR_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(output), Optional.empty());

      try {
         pass.setPipeline(this.itemColorPipeline);
         pass.bindTexture(
            EXTRACT_ITEM_COLOR_HAND_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(capture), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
         );
         pass.bindTexture(
            EXTRACT_ITEM_COLOR_HAND_MASK_SAMPLER_SAMPLER,
            sg.ec.compat.RenderSystem.getColorTextureView(this.handMask),
            RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
         );
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var8) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private RenderTarget blur(RenderTarget input, HandsEffectRenderer.BlurPyramid pyramid, int levels, float sigma, boolean upsample, CommandEncoder encoder) {
      return this.blur(input, pyramid, levels, sigma, upsample, null, encoder);
   }

   private void renderTrail(RenderTarget bloom, RenderTarget output, HandsModule settings, CommandEncoder encoder) {
      this.ensureTrailTargets(bloom.width, bloom.height, encoder);
      boolean energyMode = settings.isEnergyTrail();
      boolean ribbonMode = settings.isRibbonTrail();
      if (this.lastTrailMode != settings.getTrailModeId()) {
         this.clearTrailHistory(encoder);
         this.lastTrailMode = settings.getTrailModeId();
         this.resetTrailState();
      }

      boolean emitTrail = this.shouldEmitTrail(settings);
      long nowNanos = System.nanoTime();
      float frameDelta = this.lastTrailFrameNanos > 0L ? Math.min(0.1F, (float)(nowNanos - this.lastTrailFrameNanos) / 1.0E9F) : 0.016666668F;
      this.lastTrailFrameNanos = nowNanos;
      float deltaSeconds = frameDelta;
      float timeSeconds = (float)(nowNanos % 100000000000L) / 1.0E9F;
      Minecraft client = Minecraft.getInstance();
      if (ribbonMode) {
         this.updateRibbonState(settings, client, frameDelta);
         timeSeconds = (float)this.ribbonPhase;
      }

      float swayFrequency = (float) (Math.PI * 8.0 / 5.0);
      float energyMotion = settings.getEnergyMotion();
      float riseSpeed = ribbonMode ? settings.getRibbonRise() : (energyMode ? 0.035F * energyMotion : settings.getRise());
      float swayAmount = ribbonMode ? 0.0F : (energyMode ? 0.018F * energyMotion : settings.getSway());
      float cameraStrength = ribbonMode ? settings.getCameraRibbonStrength() : (energyMode ? settings.getTrailBehindCamera() : settings.getCameraTrail());
      float verticalDisplacement = riseSpeed * frameDelta;
      float horizontalDisplacement = (
            (float)Math.sin((double)(timeSeconds * swayFrequency)) - (float)Math.sin((double)((timeSeconds - frameDelta) * swayFrequency))
         )
         * swayAmount;
      float cameraOffsetX = 0.0F;
      float cameraOffsetY = 0.0F;
      Camera camera = client.gameRenderer != null ? client.gameRenderer.mainCamera() : null;
      if (camera != null) {
         float yaw = camera.yRot();
         float pitch = camera.xRot();
         if (this.cameraStateInitialized) {
            float yawDelta = yaw - this.previousCameraYaw;

            while (yawDelta > 180.0F) {
               yawDelta -= 360.0F;
            }

            while (yawDelta < -180.0F) {
               yawDelta += 360.0F;
            }

            float pitchDelta = pitch - this.previousCameraPitch;
            float fov = Math.max(1.0F, (float)((Integer)client.options.fov().get()).intValue());
            cameraOffsetX = Math.clamp(-(yawDelta / fov) * cameraStrength, -0.25F, 0.25F);
            cameraOffsetY = Math.clamp(pitchDelta / fov * cameraStrength, -0.25F, 0.25F);
         }

         this.previousCameraYaw = yaw;
         this.previousCameraPitch = pitch;
         this.cameraStateInitialized = true;
      }

      float fade = ribbonMode
         ? 0.045F / Math.max(0.15F, this.smoothedRibbonLength)
         : (energyMode ? 0.048F / Math.max(0.4F, settings.getEnergyLength()) : settings.getFadeSpeed());
      float turbulence = ribbonMode ? settings.getRibbonBend() : (energyMode ? 0.32F * energyMotion : settings.getTurbulence());
      float flicker = !ribbonMode && !energyMode ? settings.getFlicker() : 0.0F;
      MemoryStack stack = MemoryStack.stackPush();

      try {
         ByteBuffer data = Std140Builder.onStack(stack, 48)
            .putVec2(horizontalDisplacement + cameraOffsetX, verticalDisplacement + cameraOffsetY)
            .putVec2((float)this.trailReadTarget.width, (float)this.trailReadTarget.height)
            .putVec4(fade, timeSeconds, deltaSeconds, turbulence)
            .putVec4(ribbonMode ? settings.getWaveSpeed() : flicker, ribbonMode ? (float)this.ribbonFrame : 0.0F, 0.0F, 0.0F)
            .get();
         this.displacementUniforms = this.ensureUniformBuffer(this.displacementUniforms, 48, DISPLACEMENT_UNIFORMS_HANDS_TRAIL_DISPLACE_DATA_BUFFER_LABEL);
         encoder.writeToBuffer(this.displacementUniforms.slice(), data);
         RenderPass displacePass = encoder.createRenderPass(
            () -> TRAIL_HANDS_TRAIL_DISPLACE_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(this.trailWriteTarget), Optional.of(new Vector4f(0.0F))
         );

         try {
            displacePass.setPipeline(ribbonMode ? this.ribbonDisplacePipeline : (energyMode ? this.energyDisplacePipeline : this.trailDisplacePipeline));
            displacePass.bindTexture(
               TRAIL_HISTORY_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.trailReadTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            displacePass.setUniform(TRAIL_TRAIL_DISPLACE_UNIFORM, this.displacementUniforms);
            displacePass.draw(3, 1, 0, 0);
         } catch (Throwable var38) {
            if (displacePass != null) {
               try {
                  displacePass.close();
               } catch (Throwable var35) {
                  var38.addSuppressed(var35);
               }
            }

            throw var38;
         }

         if (displacePass != null) {
            displacePass.close();
         }
      } catch (Throwable var39) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var34) {
               var39.addSuppressed(var34);
            }
         }

         throw var39;
      }

      if (stack != null) {
         stack.close();
      }

      if (emitTrail) {
         this.renderTrailSource(encoder, bloom, this.trailWriteTarget, settings, frameDelta, timeSeconds);
      }

      RenderPass blitPass = encoder.createRenderPass(() -> TRAIL_HANDS_TRAIL_BLIT_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(output), Optional.empty());

      try {
         blitPass.setPipeline(this.trailBlitPipeline);
         blitPass.bindTexture(TRAIL_BLIT_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.trailWriteTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         blitPass.draw(3, 1, 0, 0);
      } catch (Throwable var37) {
         if (blitPass != null) {
            try {
               blitPass.close();
            } catch (Throwable var33) {
               var37.addSuppressed(var33);
            }
         }

         throw var37;
      }

      if (blitPass != null) {
         blitPass.close();
      }

      if (!emitTrail) {
         encoder.clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.attachedTrailTarget), new Vector4f(0.0F));
         this.renderTrailSource(encoder, bloom, this.attachedTrailTarget, settings, 0.016666668F, timeSeconds);
         RenderPass attachedPass = encoder.createRenderPass(() -> TRAIL_HANDS_ATTACHED_TRAIL_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(output), Optional.empty());

         try {
            attachedPass.setPipeline(this.trailBlitPipeline);
            attachedPass.bindTexture(
               ATTACHED_TRAIL_BLIT_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.attachedTrailTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            attachedPass.draw(3, 1, 0, 0);
         } catch (Throwable var36) {
            if (attachedPass != null) {
               try {
                  attachedPass.close();
               } catch (Throwable var32) {
                  var36.addSuppressed(var32);
               }
            }

            throw var36;
         }

         if (attachedPass != null) {
            attachedPass.close();
         }
      }

      TextureTarget previousReadTarget = this.trailReadTarget;
      this.trailReadTarget = this.trailWriteTarget;
      this.trailWriteTarget = previousReadTarget;
   }

   private void renderGlowOutline(
      RenderTarget bloom,
      RenderTarget mask,
      RenderTarget capture,
      RenderTarget output,
      HandsModule settings,
      boolean glow,
      boolean outline,
      RenderPipeline pipeline,
      CommandEncoder encoder
   ) {
      float brightness = glow ? settings.getBrightness() : 0.0F;
      int primaryColor = settings.getPrimaryGlowColor();
      int secondaryColor = settings.getSecondaryGlowColor();
      int outlineColor = settings.getOutlineColor();
      float thickness = outline ? settings.getOutlineThickness() : 0.0F;
      GpuBuffer previousUniforms = outline ? this.outlineUniforms : this.glowUniforms;
      GpuBuffer uniformBuffer = this.ensureUniformBuffer(
         previousUniforms, 80, outline ? GLOW_OUTLINE_HANDS_OUTLINE_DATA_BUFFER_LABEL : GLOW_OUTLINE_HANDS_GLOW_DATA_BUFFER_LABEL
      );
      HandsEffectRenderer.GlowUniformCache cache = outline ? this.outlineCache : this.glowCache;
      if (uniformBuffer != previousUniforms
         || !cache.matches(brightness, primaryColor, secondaryColor, outlineColor, mask.width, mask.height, thickness, outline)) {
         MemoryStack stack = MemoryStack.stackPush();

         try {
            Std140Builder uniforms = Std140Builder.onStack(stack, 80).putVec4(brightness, settings.usesItemColor() ? 1.0F : 0.0F, 0.0F, 0.0F);
            putColor(uniforms, primaryColor);
            putColor(uniforms, secondaryColor);
            putColor(uniforms, outlineColor);
            ByteBuffer data = uniforms.putVec4((float)mask.width, (float)mask.height, thickness, outline ? 1.0F : 0.0F).get();
            encoder.writeToBuffer(uniformBuffer.slice(), data);
         } catch (Throwable var23) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var22) {
                  var23.addSuppressed(var22);
               }
            }

            throw var23;
         }

         if (stack != null) {
            stack.close();
         }

         cache.set(brightness, primaryColor, secondaryColor, outlineColor, mask.width, mask.height, thickness, outline);
      }

      if (outline) {
         this.outlineUniforms = uniformBuffer;
      } else {
         this.glowUniforms = uniformBuffer;
      }

      RenderPass pass = encoder.createRenderPass(
         () -> glow && outline
               ? GLOW_OUTLINE_HANDS_GLOW_OUTLINE_PASS_LABEL
               : (outline ? GLOW_OUTLINE_HANDS_OUTLINE_PASS_LABEL : GLOW_OUTLINE_HANDS_OUTER_GLOW_PASS_LABEL),
         sg.ec.compat.RenderSystem.getColorTextureView(output),
         Optional.empty()
      );

      try {
         pass.setPipeline(pipeline);
         pass.bindTexture(GLOW_OUTLINE_BLOOM_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(bloom), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         pass.bindTexture(GLOW_OUTLINE_HAND_MASK_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(mask), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         if (outline) {
            pass.bindTexture(
               GLOW_OUTLINE_HAND_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(capture), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
            );
         }

         pass.setUniform(GLOW_OUTLINE_HANDS_GLOW_UNIFORM, uniformBuffer);
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var24) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var21) {
               var24.addSuppressed(var21);
            }
         }

         throw var24;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private HandsEffectRenderer() {
      this.nothingCompositePipeline = RenderPipelineBuilder.create()
         .withLocation(NOTHING_COMPOSITE_PIPELINE_DIMASIK_HANDS_NOTHING_COMPOSITE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(NOTHING_COMPOSITE_PIPELINE_HANDS_COMPOSITE_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(NOTHING_COMPOSITE_PIPELINE_HANDS_NOTHING_COMPOSITE_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withColorWrite(true, true)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(NOTHING_COMPOSITE_PIPELINE_HANDS_DATA_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(NOTHING_COMPOSITE_PIPELINE_HAND_SAMPLER_SAMPLER)
         .withSampler(NOTHING_COMPOSITE_PIPELINE_HAND_MASK_SAMPLER_SAMPLER)
         .withSampler(NOTHING_COMPOSITE_PIPELINE_BLOOM_SAMPLER_SAMPLER)
         .build();
      this.maskPipeline = RenderPipelineBuilder.create()
         .withLocation(MASK_PIPELINE_DIMASIK_HANDS_MASK_LOCATION)
         .withColorFormat(GpuFormat.R8_UNORM)
         .withVertexShader(ResourceIdentifiers.core(MASK_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(MASK_PIPELINE_HANDS_MASK_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withSampler(MASK_PIPELINE_HAND_SAMPLER_SAMPLER)
         .withSampler(MASK_PIPELINE_HAND_DEPTH_SAMPLER_SAMPLER)
         .build();
      this.sceneDownsamplePipeline = createBlurPipeline(SCENE_DOWNSAMPLE_PIPELINE_HANDS_DOWNSAMPLE_LABEL, false, false);
      this.maskDownsamplePipeline = createBlurPipeline(MASK_DOWNSAMPLE_PIPELINE_HANDS_DOWNSAMPLE_LABEL, true, false);
      this.maskUpsamplePipeline = createBlurPipeline(MASK_UPSAMPLE_PIPELINE_HANDS_UPSAMPLE_LABEL, true, false);
      this.sceneGaussianPipeline = createBlurPipeline(SCENE_GAUSSIAN_PIPELINE_HANDS_GAUSSIAN_LABEL, false, true);
      this.maskGaussianPipeline = createBlurPipeline(MASK_GAUSSIAN_PIPELINE_HANDS_GAUSSIAN_LABEL, true, true);
      this.supportPipeline = createBlurPipeline(SUPPORT_PIPELINE_HANDS_SUPPORT_LABEL, true, false);
      this.itemDownsamplePipeline = createBlurPipeline(ITEM_DOWNSAMPLE_PIPELINE_HANDS_DOWNSAMPLE_LABEL, GpuFormat.RGBA16_FLOAT, false);
      this.itemUpsamplePipeline = createBlurPipeline(ITEM_UPSAMPLE_PIPELINE_HANDS_UPSAMPLE_LABEL, GpuFormat.RGBA16_FLOAT, false);
      this.itemGaussianPipeline = createBlurPipeline(ITEM_GAUSSIAN_PIPELINE_HANDS_GAUSSIAN_LABEL, GpuFormat.RGBA16_FLOAT, true);
      this.itemColorPipeline = RenderPipelineBuilder.create()
         .withLocation(ITEM_COLOR_PIPELINE_DIMASIK_HANDS_ITEM_COLOR_LOCATION)
         .withColorFormat(GpuFormat.RGBA16_FLOAT)
         .withVertexShader(ResourceIdentifiers.core(ITEM_COLOR_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(ITEM_COLOR_PIPELINE_HANDS_ITEM_COLOR_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withSampler(ITEM_COLOR_PIPELINE_HAND_SAMPLER_SAMPLER)
         .withSampler(ITEM_COLOR_PIPELINE_HAND_MASK_SAMPLER_SAMPLER)
         .build();
      this.outerGlowPipeline = RenderPipelineBuilder.create()
         .withLocation(OUTER_GLOW_PIPELINE_DIMASIK_HANDS_OUTER_GLOW_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(OUTER_GLOW_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(OUTER_GLOW_PIPELINE_HANDS_OUTER_GLOW_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(OUTER_GLOW_PIPELINE_HANDS_GLOW_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(OUTER_GLOW_PIPELINE_BLOOM_SAMPLER_SAMPLER)
         .withSampler(OUTER_GLOW_PIPELINE_HAND_MASK_SAMPLER_SAMPLER)
         .build();
      this.outlinePipeline = RenderPipelineBuilder.create()
         .withLocation(OUTLINE_PIPELINE_DIMASIK_HANDS_OUTLINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(OUTLINE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(OUTLINE_PIPELINE_HANDS_OUTLINE_FRAGMENT_SHADER))
         .withSampler(OUTLINE_PIPELINE_HAND_SAMPLER_SAMPLER)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(OUTLINE_PIPELINE_HANDS_GLOW_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(OUTLINE_PIPELINE_BLOOM_SAMPLER_SAMPLER)
         .withSampler(OUTLINE_PIPELINE_HAND_MASK_SAMPLER_SAMPLER)
         .build();
      this.glowOutlinePipeline = RenderPipelineBuilder.create()
         .withLocation(GLOW_OUTLINE_PIPELINE_DIMASIK_HANDS_GLOW_OUTLINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(GLOW_OUTLINE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(GLOW_OUTLINE_PIPELINE_HANDS_GLOW_OUTLINE_FRAGMENT_SHADER))
         .withSampler(GLOW_OUTLINE_PIPELINE_HAND_SAMPLER_SAMPLER)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(GLOW_OUTLINE_PIPELINE_HANDS_GLOW_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(GLOW_OUTLINE_PIPELINE_BLOOM_SAMPLER_SAMPLER)
         .withSampler(GLOW_OUTLINE_PIPELINE_HAND_MASK_SAMPLER_SAMPLER)
         .build();
      this.trailDisplacePipeline = RenderPipelineBuilder.create()
         .withLocation(TRAIL_DISPLACE_PIPELINE_DIMASIK_HANDS_TRAIL_DISPLACE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(TRAIL_DISPLACE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(TRAIL_DISPLACE_PIPELINE_HANDS_TRAIL_DISPLACE_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(TRAIL_DISPLACE_PIPELINE_TRAIL_DISPLACE_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(TRAIL_DISPLACE_PIPELINE_TRAIL_SAMPLER_SAMPLER)
         .build();
      this.energyDisplacePipeline = RenderPipelineBuilder.create()
         .withLocation(ENERGY_DISPLACE_PIPELINE_DIMASIK_HANDS_TRAIL_ENERGY_DISPLACE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(ENERGY_DISPLACE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(ENERGY_DISPLACE_PIPELINE_HANDS_TRAIL_ENERGY_DISPLACE_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(ENERGY_DISPLACE_PIPELINE_TRAIL_DISPLACE_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(ENERGY_DISPLACE_PIPELINE_TRAIL_SAMPLER_SAMPLER)
         .build();
      this.flameTrailPipeline = RenderPipelineBuilder.create()
         .withLocation(FLAME_TRAIL_PIPELINE_DIMASIK_HANDS_TRAIL_FLAME_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(FLAME_TRAIL_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FLAME_TRAIL_PIPELINE_HANDS_TRAIL_FLAME_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(FLAME_TRAIL_PIPELINE_TRAIL_FLAME_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(FLAME_TRAIL_PIPELINE_BLOOM_SAMPLER_SAMPLER)
         .build();
      this.energyTrailPipeline = RenderPipelineBuilder.create()
         .withLocation(ENERGY_TRAIL_PIPELINE_DIMASIK_HANDS_TRAIL_ENERGY_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(ENERGY_TRAIL_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(ENERGY_TRAIL_PIPELINE_HANDS_TRAIL_ENERGY_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(ENERGY_TRAIL_PIPELINE_TRAIL_ENERGY_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(ENERGY_TRAIL_PIPELINE_BLOOM_SAMPLER_SAMPLER)
         .build();
      this.ribbonDisplacePipeline = RenderPipelineBuilder.create()
         .withLocation(RIBBON_DISPLACE_PIPELINE_DIMASIK_HANDS_TRAIL_RIBBON_DISPLACE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(RIBBON_DISPLACE_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(RIBBON_DISPLACE_PIPELINE_HANDS_TRAIL_RIBBON_DISPLACE_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(RIBBON_DISPLACE_PIPELINE_TRAIL_DISPLACE_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(RIBBON_DISPLACE_PIPELINE_TRAIL_SAMPLER_SAMPLER)
         .build();
      this.ribbonTrailPipeline = RenderPipelineBuilder.create()
         .withLocation(RIBBON_TRAIL_PIPELINE_DIMASIK_HANDS_TRAIL_RIBBON_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(RIBBON_TRAIL_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(RIBBON_TRAIL_PIPELINE_HANDS_TRAIL_RIBBON_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(RIBBON_TRAIL_PIPELINE_TRAIL_RIBBON_UNIFORM, UniformType.UNIFORM_BUFFER)
         .withSampler(RIBBON_TRAIL_PIPELINE_BLOOM_SAMPLER_SAMPLER)
         .build();
      this.trailBlitPipeline = RenderPipelineBuilder.create()
         .withLocation(TRAIL_BLIT_PIPELINE_DIMASIK_HANDS_TRAIL_BLIT_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(TRAIL_BLIT_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(TRAIL_BLIT_PIPELINE_HANDS_TRAIL_BLIT_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withSampler(TRAIL_BLIT_PIPELINE_TRAIL_SAMPLER_SAMPLER)
         .build();
      this.maskBloom = new HandsEffectRenderer.BlurPyramid(MASK_BLOOM_HANDS_BLOOM_LABEL, true);
      this.itemBloom = new HandsEffectRenderer.BlurPyramid(ITEM_BLOOM_HANDS_ITEM_BLOOM_LABEL, GpuFormat.RGBA16_FLOAT);
      this.mirrorBlur = new HandsEffectRenderer.BlurPyramid(MIRROR_BLUR_HANDS_MIRROR_LABEL, false);
      this.lastTrailMode = -1;
      this.glowCache = new HandsEffectRenderer.GlowUniformCache();
      this.outlineCache = new HandsEffectRenderer.GlowUniformCache();
   }

   private void renderTrailSource(CommandEncoder encoder, RenderTarget bloom, RenderTarget output, HandsModule settings, float deltaSeconds, float timeSeconds) {
      if (settings.isRibbonTrail()) {
         this.renderRibbonTrail(encoder, bloom, output, settings, deltaSeconds, timeSeconds);
      } else if (settings.isEnergyTrail()) {
         this.renderEnergyTrail(encoder, bloom, output, settings, deltaSeconds, timeSeconds);
      } else {
         this.renderFlameTrail(encoder, bloom, output, settings, deltaSeconds);
      }
   }

   private void ensureTrailTargets(int width, int height, CommandEncoder encoder) {
      if (this.trailReadTarget == null) {
         this.trailReadTarget = new TextureTarget(TRAIL_READ_TARGET_HANDS_TRAIL_A_LABEL, width, height, false, GpuFormat.RGBA8_UNORM);
         this.trailWriteTarget = new TextureTarget(TRAIL_WRITE_TARGET_HANDS_TRAIL_B_LABEL, width, height, false, GpuFormat.RGBA8_UNORM);
         this.attachedTrailTarget = new TextureTarget(ATTACHED_TRAIL_TARGET_HANDS_ATTACHED_TRAIL_LABEL, width, height, false, GpuFormat.RGBA8_UNORM);
         encoder.clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.trailReadTarget), new Vector4f(0.0F));
         encoder.clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.trailWriteTarget), new Vector4f(0.0F));
      } else if (this.trailReadTarget.width != width || this.trailReadTarget.height != height) {
         this.trailReadTarget.resize(width, height);
         this.trailWriteTarget.resize(width, height);
         this.attachedTrailTarget.resize(width, height);
         encoder.clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.trailReadTarget), new Vector4f(0.0F));
         encoder.clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.trailWriteTarget), new Vector4f(0.0F));
      }
   }

   private RenderTarget blur(
      RenderTarget input, HandsEffectRenderer.BlurPyramid pyramid, int levels, float sigma, boolean upsample, RenderTarget itemCapture, CommandEncoder encoder
   ) {
      RenderTarget current = input;

      for (int level = 0; level < levels; level++) {
         int width = Math.max(2, (current.width + 1) / 2);
         int height = Math.max(2, (current.height + 1) / 2);
         if (pyramid.levels.size() <= level) {
            pyramid.levels.add(null);
         }

         RenderTarget target = this.ensureTarget(pyramid.levels.get(level), pyramid.label + "-" + level, width, height, pyramid.format);
         pyramid.levels.set(level, target);
         if (itemCapture != null && level == 0) {
            this.extractItemColor(itemCapture, target, encoder);
         } else {
            this.renderBlurPass(
               current,
               target,
               pyramid.singleChannel ? this.maskDownsamplePipeline : (pyramid == this.itemBloom ? this.itemDownsamplePipeline : this.sceneDownsamplePipeline),
               null,
               encoder
            );
         }

         current = target;
      }

      if (pyramid != this.mirrorBlur && levels == 1 && sigma <= 0.75F) {
         return current;
      } else {
         pyramid.scratch = this.ensureTarget(pyramid.scratch, pyramid.label + "-scratch", current.width, current.height, pyramid.format);
         this.updateGaussianUniforms(pyramid, current.width, current.height, sigma, encoder);
         RenderPipeline gaussianPipeline = pyramid.singleChannel
            ? this.maskGaussianPipeline
            : (pyramid == this.itemBloom ? this.itemGaussianPipeline : this.sceneGaussianPipeline);
         this.renderBlurPass(current, pyramid.scratch, gaussianPipeline, pyramid.horizontalUniforms, encoder);
         this.renderBlurPass(pyramid.scratch, current, gaussianPipeline, pyramid.verticalUniforms, encoder);
         if (upsample && levels > 1) {
            RenderTarget firstLevel = pyramid.levels.getFirst();
            this.renderBlurPass(current, firstLevel, pyramid == this.itemBloom ? this.itemUpsamplePipeline : this.maskUpsamplePipeline, null, encoder);
            return firstLevel;
         } else {
            return current;
         }
      }
   }

   private static RenderPipeline createBlurPipeline(String shader, GpuFormat format, boolean gaussian) {
      boolean singleChannel = format == GpuFormat.R8_UNORM;
      RenderPipelineBuilder builder = RenderPipelineBuilder.create()
         .withLocation(
            "dimasik/"
               + shader
               + (singleChannel ? BLUR_PIPELINE_MASK_LOCATION : (format == GpuFormat.RGBA16_FLOAT ? BLUR_PIPELINE_ITEM_LOCATION : BLUR_PIPELINE_SCENE_LOCATION))
         )
         .withColorFormat(format)
         .withVertexShader(ResourceIdentifiers.core(BLUR_PIPELINE_HANDS_FULLSCREEN_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(shader))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withSampler(BLUR_PIPELINE_SAMPLER0_SAMPLER);
      if (singleChannel) {
         builder.withShaderDefine(BLUR_PIPELINE_HANDS_MASK_DEFINE);
      }

      if (gaussian) {
         builder.withUniform(BLUR_PIPELINE_HANDS_BLUR_UNIFORM, UniformType.UNIFORM_BUFFER);
      }

      return builder.build();
   }

   private void clearTrailHistory(CommandEncoder encoder) {
      if (this.trailReadTarget != null && this.trailWriteTarget != null) {
         encoder.clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.trailReadTarget), new Vector4f(0.0F));
         encoder.clearColorTexture(sg.ec.compat.RenderSystem.getColorTexture(this.trailWriteTarget), new Vector4f(0.0F));
      }
   }

   private boolean isEatingOrDrinking(Minecraft client) {
      if (client.player == null) {
         return false;
      } else if (!client.player.isUsingItem()) {
         return false;
      } else {
         ItemUseAnimation animation = client.player.getUseItem().getUseAnimation();
         return animation == ItemUseAnimation.EAT || animation == ItemUseAnimation.DRINK;
      }
   }

   private RenderTarget prepareBloom(RenderTarget capture, HandsModule settings, int levels, float sigma, boolean upsample, CommandEncoder encoder) {
      return this.blur(
         this.handMask, settings.usesItemColor() ? this.itemBloom : this.maskBloom, levels, sigma, upsample, settings.usesItemColor() ? capture : null, encoder
      );
   }

   private void closeBuffer(GpuBuffer buffer) {
      if (buffer != null && !buffer.isClosed()) {
         buffer.close();
      }
   }

   private static Std140Builder putColor(Std140Builder builder, int argb) {
      return builder.putVec4(
         (float)(argb >>> 16 & 0xFF) / 255.0F, (float)(argb >>> 8 & 0xFF) / 255.0F, (float)(argb & 0xFF) / 255.0F, (float)(argb >>> 24 & 0xFF) / 255.0F
      );
   }

   private GpuBuffer ensureUniformBuffer(GpuBuffer buffer, int size, String label) {
      return buffer != null && !buffer.isClosed() ? buffer : RenderSystem.getDevice().createBuffer(() -> label, 136, (long)size);
   }

   private RenderTarget ensureTarget(RenderTarget target, String label, int width, int height, GpuFormat format) {
      if (target == null) {
         return (RenderTarget)(format == GpuFormat.R8_UNORM
            ? new HandsEffectRenderer.SingleChannelTarget(label, width, height)
            : new TextureTarget(label, width, height, false, format));
      } else {
         if (target.width != width || target.height != height) {
            target.resize(width, height);
         }

         return target;
      }
   }

   private void renderMask(RenderTarget capture, CommandEncoder encoder) {
      RenderPass pass = encoder.createRenderPass(() -> MASK_HANDS_MASK_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(this.handMask), Optional.empty());

      try {
         pass.setPipeline(this.maskPipeline);
         pass.bindTexture(MASK_HAND_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(capture), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         pass.bindTexture(MASK_HAND_DEPTH_SAMPLER_SAMPLER, sg.ec.compat.RenderSystem.getDepthTextureView(capture), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         pass.draw(3, 1, 0, 0);
      } catch (Throwable var7) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private static RenderPipeline createBlurPipeline(String shader, boolean singleChannel, boolean gaussian) {
      return createBlurPipeline(shader, singleChannel ? GpuFormat.R8_UNORM : GpuFormat.RGBA8_UNORM, gaussian);
   }

   private RenderTarget ensureTarget(RenderTarget target, String label, int width, int height, boolean singleChannel) {
      return this.ensureTarget(target, label, width, height, singleChannel ? GpuFormat.R8_UNORM : GpuFormat.RGBA8_UNORM);
   }

   private boolean shouldEmitTrail(HandsModule settings) {
      Minecraft client = Minecraft.getInstance();
      boolean swinging = client.player != null && client.player.swinging;
      boolean eatingOrDrinking = this.isEatingOrDrinking(client);
      return eatingOrDrinking ? settings.isTrailWhileEatingEnabled() : !swinging || settings.isTrailOnAttackEnabled();
   }

   private void updateGaussianUniforms(HandsEffectRenderer.BlurPyramid pyramid, int width, int height, float sigma, CommandEncoder encoder) {
      boolean buffersValid = pyramid.horizontalUniforms != null
         && !pyramid.horizontalUniforms.isClosed()
         && pyramid.verticalUniforms != null
         && !pyramid.verticalUniforms.isClosed();
      if (!buffersValid || pyramid.cachedWidth != width || pyramid.cachedHeight != height || Float.compare(pyramid.cachedSigma, sigma) != 0) {
         pyramid.horizontalUniforms = this.ensureUniformBuffer(pyramid.horizontalUniforms, 48, pyramid.label + "-horizontal");
         pyramid.verticalUniforms = this.ensureUniformBuffer(pyramid.verticalUniforms, 48, pyramid.label + "-vertical");
         float[] weights = new float[7];
         float weightSum = 1.0F;
         weights[0] = 1.0F;

         for (int sample = 1; sample < weights.length; sample++) {
            weights[sample] = (float)Math.exp((double)((float)(-(sample * sample)) / (2.0F * sigma * sigma)));
            weightSum += weights[sample] * 2.0F;
         }

         float[] offsets = new float[3];
         float[] pairedWeights = new float[3];

         for (int pair = 0; pair < pairedWeights.length; pair++) {
            int sampleIndex = pair * 2 + 1;
            float pairWeight = weights[sampleIndex] + weights[sampleIndex + 1];
            offsets[pair] = (float)sampleIndex + (pairWeight > 0.0F ? weights[sampleIndex + 1] / pairWeight : 0.0F);
            pairedWeights[pair] = pairWeight / weightSum;
         }

         MemoryStack stack = MemoryStack.stackPush();

         try {
            for (int axis = 0; axis < 2; axis++) {
               ByteBuffer data = Std140Builder.onStack(stack, 48)
                  .putVec4(axis == 0 ? 1.0F / (float)width : 0.0F, axis == 1 ? 1.0F / (float)height : 0.0F, 0.0F, 0.0F)
                  .putVec4(1.0F / weightSum, pairedWeights[0], pairedWeights[1], pairedWeights[2])
                  .putVec4(offsets[0], offsets[1], offsets[2], 0.0F)
                  .get();
               encoder.writeToBuffer((axis == 0 ? pyramid.horizontalUniforms : pyramid.verticalUniforms).slice(), data);
            }
         } catch (Throwable var15) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var14) {
                  var15.addSuppressed(var14);
               }
            }

            throw var15;
         }

         if (stack != null) {
            stack.close();
         }

         pyramid.cachedWidth = width;
         pyramid.cachedHeight = height;
         pyramid.cachedSigma = sigma;
      }
   }

   private void updateRibbonState(HandsModule settings, Minecraft client, float deltaSeconds) {
      float targetLength = settings.getRibbonLength();
      float targetBrightness = 1.0F;
      boolean eatingOrDrinking = this.isEatingOrDrinking(client);
      if (eatingOrDrinking && settings.isTrailWhileEatingEnabled()) {
         targetLength = 0.65F;
         targetBrightness = 0.7F;
      } else if (!eatingOrDrinking && client.player != null && client.player.swinging && settings.isTrailOnAttackEnabled()) {
         targetLength = 0.15F;
         targetBrightness = 1.15F;
      }

      float smoothing = this.ribbonStateInitialized ? (float)(-Math.expm1((double)(-deltaSeconds * 16.0F))) : 1.0F;
      this.smoothedRibbonLength = this.smoothedRibbonLength + (targetLength - this.smoothedRibbonLength) * smoothing;
      this.smoothedRibbonBrightness = this.smoothedRibbonBrightness + (targetBrightness - this.smoothedRibbonBrightness) * smoothing;
      this.ribbonStateInitialized = true;
      this.ribbonPhase = this.ribbonPhase + (double)(deltaSeconds * settings.getWaveSpeed());
      this.ribbonFrame = this.ribbonFrame + 1 & 4095;
   }

   private void ensureMaskTarget(int width, int height) {
      if (this.handMask == null) {
         this.handMask = new HandsEffectRenderer.SingleChannelTarget(HAND_MASK_HANDS_MASK_LABEL, width, height);
      } else if (this.handMask.width != width || this.handMask.height != height) {
         this.handMask.resize(width, height);
         this.glowCache.invalidate();
         this.outlineCache.invalidate();
      }
   }

   private void releasePyramid(HandsEffectRenderer.BlurPyramid pyramid) {
      for (RenderTarget target : pyramid.levels) {
         target.destroyBuffers();
      }

      pyramid.levels.clear();
      if (pyramid.scratch != null) {
         pyramid.scratch.destroyBuffers();
      }

      pyramid.scratch = null;
      this.closeBuffer(pyramid.horizontalUniforms);
      this.closeBuffer(pyramid.verticalUniforms);
      pyramid.horizontalUniforms = null;
      pyramid.verticalUniforms = null;
      pyramid.cachedSigma = Float.NaN;
   }

   private void renderBlurPass(RenderTarget input, RenderTarget output, RenderPipeline pipeline, GpuBuffer uniforms, CommandEncoder encoder) {
      RenderPass pass = encoder.createRenderPass(() -> BLUR_PASS_HANDS_BLUR_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(output), Optional.empty());

      try {
         pass.setPipeline(pipeline);
         pass.bindTexture(BLUR_PASS_SAMPLER0_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(input), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         if (uniforms != null) {
            pass.setUniform(BLUR_PASS_HANDS_BLUR_UNIFORM, uniforms);
         }

         pass.draw(3, 1, 0, 0);
      } catch (Throwable var10) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private static final class BlurPyramid {
      private final String label;
      private final boolean singleChannel;
      private final GpuFormat format;
      private final List<RenderTarget> levels = new ArrayList<>(2);
      private RenderTarget scratch;
      private GpuBuffer horizontalUniforms;
      private GpuBuffer verticalUniforms;
      private int cachedWidth;
      private int cachedHeight;
      private float cachedSigma = Float.NaN;

      private BlurPyramid(String label, boolean singleChannel) {
         this(label, singleChannel ? GpuFormat.R8_UNORM : GpuFormat.RGBA8_UNORM);
      }

      private BlurPyramid(String label, GpuFormat format) {
         this.label = label;
         this.format = format;
         this.singleChannel = format == GpuFormat.R8_UNORM;
      }
   }

   private static final class GlowUniformCache {
      private float brightness = Float.NaN;
      private int primaryColor;
      private int secondaryColor;
      private int outlineColor;
      private int width = -1;
      private int height = -1;
      private float outlineThickness = Float.NaN;
      private boolean outlineEnabled;

      private void set(
         float brightness, int primaryColor, int secondaryColor, int outlineColor, int width, int height, float outlineThickness, boolean outlineEnabled
      ) {
         this.brightness = brightness;
         this.primaryColor = primaryColor;
         this.secondaryColor = secondaryColor;
         this.outlineColor = outlineColor;
         this.width = width;
         this.height = height;
         this.outlineThickness = outlineThickness;
         this.outlineEnabled = outlineEnabled;
      }

      private boolean matches(
         float brightness, int primaryColor, int secondaryColor, int outlineColor, int width, int height, float outlineThickness, boolean outlineEnabled
      ) {
         return Float.compare(this.brightness, brightness) == 0
            && this.primaryColor == primaryColor
            && this.secondaryColor == secondaryColor
            && this.outlineColor == outlineColor
            && this.width == width
            && this.height == height
            && Float.compare(this.outlineThickness, outlineThickness) == 0
            && this.outlineEnabled == outlineEnabled;
      }

      private void invalidate() {
         this.brightness = Float.NaN;
         this.width = -1;
         this.height = -1;
         this.outlineThickness = Float.NaN;
      }
   }

   private static final class SingleChannelTarget extends RenderTarget {
      private SingleChannelTarget(String label, int width, int height) {
         super(label, false, GpuFormat.R8_UNORM);
         this.resize(width, height);
      }

      public void createBuffers(int width, int height) {
         RenderSystem.assertOnRenderThread();
         GpuDevice device = RenderSystem.getDevice();
         int maxTextureSize = device.getDeviceInfo().limits().maxTextureSize();
         if (width > 0 && height > 0 && width <= maxTextureSize && height <= maxTextureSize) {
            this.width = width;
            this.height = height;
            this.colorTexture = device.createTexture(() -> this.label + " color", 13, GpuFormat.R8_UNORM, width, height, 1, 1);
            this.colorTextureView = device.createTextureView(this.colorTexture);
         } else {
            throw new IllegalArgumentException("Invalid single-channel framebuffer size " + width + "x" + height);
         }
      }
   }
}
