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
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import sg.ec.compat.EnvironmentAttributes;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class FogAtmosphereModule extends Module {
   private static final int OPTIMIZED_UNIFORM_BYTES = 256;
   private static final int field_41f_41f__int = 0;
   private final ModeSetting renderModeSetting;
   private final BooleanSetting fogOnlySetting;
   private final ModeSetting lightAtmosphereStyleSetting;
   private final SliderSetting lightFogDensitySetting;
   private final SliderSetting lightFogHeightSetting;
   private final BooleanSetting fastRaysSetting;
   private final SliderSetting fastRayBrightnessSetting;
   private final BooleanSetting fastRayShadingSetting;
   private final BooleanSetting moonHazeSetting;
   private final SliderSetting lightFogSoftnessSetting;
   private final BooleanSetting lightFogThemeColorsSetting;
   private final ColorSetting lightFogCoolTintSetting;
   private final ColorSetting lightFogWarmTintSetting;
   private final ModeSetting paletteSetting;
   private final SliderSetting atmosphereSaturationSetting;
   private final SliderSetting hazeUpperBoundSetting;
   private final SliderSetting sunRayGlowSetting;
   private final SliderSetting softnessSetting;
   private final ColorSetting dawnLineTintSetting;
   private final RenderPipeline fogLayerPipeline;
   private final RenderPipeline fogCompositePipeline;
   private final RenderPipeline fastRaysPipeline;
   private final RenderPipeline powerfulPipeline;
   private final RenderPipeline powerfulFogOnlyPipeline;
   private TextureTarget fogLayerTarget;
   private TextureTarget sceneCopyTarget;
   private GpuBuffer optimizedUniformBuffer;
   private GpuBuffer powerfulUniformBuffer;
   private ClientLevel smoothedGroundLevel;
   private ClientLevel groundCacheLevel;
   private float smoothedGroundHeight;
   private float smoothedCameraHeight;
   private float cachedGroundHeight;
   private int cachedGroundX;
   private int cachedGroundZ;
   private final EventListener<FogRenderEvent> fogRenderEventListener;
   private static final String MODULE_NAME = new String("FogAtmosphere");
   private static final String MODULE_DESCRIPTION = new String("Низкий объёмный туман и солнечные лучи");
   private static final String RENDER_MODE_LABEL = new String("Режим рендера");
   private static final String RENDER_MODE_OPTIMIZED_OPTION = new String("Optimized");
   private static final String RENDER_MODE_POWERFUL_OPTION = new String("Powerful");
   private static final String FOG_ONLY_LABEL = new String("Только туман");
   private static final String LIGHT_ATMOSPHERE_STYLE_LABEL = new String("Стиль лёгкой атмосферы");
   private static final String LIGHT_ATMOSPHERE_STYLE_VOLUMETRIC_FOG_OPTION = new String("Объёмный туман");
   private static final String LIGHT_ATMOSPHERE_STYLE_NIGHT_HAZE_OPTION = new String("Ночная дымка");
   private static final String LIGHT_FOG_DENSITY_LABEL = new String("Густота лёгкого тумана");
   private static final float LIGHT_FOG_DENSITY_MIN = 0.05F;
   private static final float LIGHT_FOG_DENSITY_MAX = 1.5F;
   private static final float LIGHT_FOG_DENSITY_STEP = 0.05F;
   private static final String LIGHT_FOG_HEIGHT_LABEL = new String("Высота лёгкого тумана");
   private static final float LIGHT_FOG_HEIGHT_DEFAULT = 14.0F;
   private static final float LIGHT_FOG_HEIGHT_MAX = 64.0F;
   private static final String FAST_RAYS_LABEL = new String("Быстрые лучи");
   private static final String FAST_RAY_BRIGHTNESS_LABEL = new String("Яркость быстрых лучей");
   private static final float FAST_RAY_BRIGHTNESS_MIN = 0.05F;
   private static final float FAST_RAY_BRIGHTNESS_STEP = 0.05F;
   private static final String FAST_RAY_SHADING_LABEL = new String("Затенение быстрых лучей");
   private static final String MOON_HAZE_LABEL = new String("Лунная дымка");
   private static final String LIGHT_FOG_SOFTNESS_LABEL = new String("Мягкость лёгкого тумана");
   private static final float LIGHT_FOG_SOFTNESS_DEFAULT = 0.7F;
   private static final float LIGHT_FOG_SOFTNESS_MIN = 0.1F;
   private static final float LIGHT_FOG_SOFTNESS_MAX = 1.5F;
   private static final float LIGHT_FOG_SOFTNESS_STEP = 0.05F;
   private static final String LIGHT_FOG_THEME_COLORS_LABEL = new String("Цвета клиента для лёгкого тумана");
   private static final String LIGHT_FOG_COOL_TINT_LABEL = new String("Холодный оттенок лёгкого тумана");
   private static final int LIGHT_FOG_COOL_TINT_DEFAULT = -4275002;
   private static final String LIGHT_FOG_WARM_TINT_LABEL = new String("Тёплый оттенок лёгкого тумана");
   private static final String PALETTE_LABEL = new String("Палитра");
   private static final String PALETTE_DAWN_OPTION = new String("Рассвет");
   private static final String PALETTE_DUSK_OPTION = new String("Сумерки");
   private static final String PALETTE_THEME_OPTION = new String("Цвет клиента");
   private static final String ATMOSPHERE_SATURATION_LABEL = new String("Насыщенность атмосферы");
   private static final float ATMOSPHERE_SATURATION_DEFAULT = 0.35F;
   private static final float ATMOSPHERE_SATURATION_MIN = 0.05F;
   private static final float ATMOSPHERE_SATURATION_MAX = 0.8F;
   private static final float ATMOSPHERE_SATURATION_STEP = 0.01F;
   private static final String HAZE_UPPER_BOUND_LABEL = new String("Верхняя граница дымки");
   private static final float HAZE_UPPER_BOUND_DEFAULT = 76.0F;
   private static final float HAZE_UPPER_BOUND_MIN = 60.0F;
   private static final float HAZE_UPPER_BOUND_MAX = 120.0F;
   private static final String SUN_RAY_GLOW_LABEL = new String("Сияние солнечных лучей");
   private static final float SUN_RAY_GLOW_DEFAULT = 0.75F;
   private static final float SUN_RAY_GLOW_STEP = 0.01F;
   private static final String SOFTNESS_LABEL = new String("Мягкость");
   private static final float SOFTNESS_DEFAULT = 0.6F;
   private static final float SOFTNESS_STEP = 0.01F;
   private static final String DAWN_LINE_TINT_LABEL = new String("Оттенок линии рассвета");
   private static final String FOG_LAYER_PIPELINE_ID = new String("dimasik/fog_atmosphere");
   private static final String FOG_LAYER_VERTEX_SHADER = new String("fog_atmosphere");
   private static final String FOG_LAYER_FRAGMENT_SHADER = new String("fog_atmosphere");
   private static final String FOG_LAYER_UNIFORM_DECLARATION = new String("FogAtmosphere");
   private static final String FOG_LAYER_DEPTH_DECLARATION = new String("DepthSampler");
   private static final String COMPOSITE_PIPELINE_ID = new String("dimasik/fog_atmosphere_composite");
   private static final String COMPOSITE_VERTEX_SHADER = new String("fog_atmosphere");
   private static final String COMPOSITE_FRAGMENT_SHADER = new String("fog_atmosphere_composite");
   private static final String COMPOSITE_UNIFORM_DECLARATION = new String("FogAtmosphere");
   private static final String COMPOSITE_FOG_DECLARATION = new String("FogSampler");
   private static final String FAST_RAYS_PIPELINE_ID = new String("dimasik/fog_atmosphere_light");
   private static final String FAST_RAYS_VERTEX_SHADER = new String("fog_atmosphere");
   private static final String FAST_RAYS_FRAGMENT_SHADER = new String("fog_atmosphere_light");
   private static final String FAST_RAYS_UNIFORM_DECLARATION = new String("FogAtmosphere");
   private static final String FAST_RAYS_FOG_DECLARATION = new String("FogSampler");
   private static final String POWERFUL_PIPELINE_ID = new String("dimasik/fog_atmosphere_powerful");
   private static final String POWERFUL_VERTEX_SHADER = new String("fog_atmosphere");
   private static final String POWERFUL_FRAGMENT_SHADER = new String("fog_atmosphere_powerful");
   private static final String POWERFUL_UNIFORM_DECLARATION = new String("PowerfulAtmosphere");
   private static final String POWERFUL_SCENE_DECLARATION = new String("SceneSampler");
   private static final String POWERFUL_DEPTH_DECLARATION = new String("DepthSampler");
   private static final String FOG_ONLY_PIPELINE_ID = new String("dimasik/fog_atmosphere_powerful_fog_only");
   private static final String FOG_ONLY_VERTEX_SHADER = new String("fog_atmosphere");
   private static final String FOG_ONLY_FRAGMENT_SHADER = new String("fog_atmosphere_powerful_fog_only");
   private static final String FOG_ONLY_UNIFORM_DECLARATION = new String("PowerfulAtmosphere");
   private static final String FOG_ONLY_SCENE_DECLARATION = new String("SceneSampler");
   private static final String FOG_ONLY_DEPTH_DECLARATION = new String("DepthSampler");
   private static final int INITIAL_GROUND_X = Integer.MIN_VALUE;
   private static final int INITIAL_GROUND_Z = Integer.MIN_VALUE;
   private static final String POWERFUL_RENDER_MODE = new String("Powerful");
   private static final float MAX_GROUND_SMOOTHING_DELTA = 96.0F;
   private static final float GROUND_HEIGHT_LERP_FACTOR = 0.075F;
   private static final double MAX_CAMERA_SMOOTHING_DELTA = 96.0;
   private static final float CAMERA_HEIGHT_LERP_FACTOR = 0.12F;
   private static final float SUN_ANGLE_TO_RADIANS = (float) (Math.PI / 180.0);
   private static final float DAYLIGHT_FADE_START = -0.08F;
   private static final float DAYLIGHT_FADE_END = 0.2F;
   private static final float MOONLIGHT_FADE_START = -0.08F;
   private static final float MOONLIGHT_FADE_END = 0.2F;
   private static final float MOONLIGHT_SCALE = 0.75F;
   private static final float DEFAULT_LIGHT_SCREEN_X = 0.5F;
   private static final float DEFAULT_LIGHT_SCREEN_Y = 0.5F;
   private static final float LIGHT_PROJECTION_W_EPSILON = 1.0E-4F;
   private static final float LIGHT_SCREEN_X_SCALE = 0.5F;
   private static final float LIGHT_SCREEN_X_OFFSET = 0.5F;
   private static final float LIGHT_SCREEN_Y_SCALE = 0.5F;
   private static final float LIGHT_SCREEN_Y_OFFSET = 0.5F;
   private static final float SCREEN_CENTER_X = 0.5F;
   private static final double SCREEN_DISTANCE_X_EXPONENT = 2.0;
   private static final float SCREEN_CENTER_Y = 0.5F;
   private static final double SCREEN_DISTANCE_Y_EXPONENT = 2.0;
   private static final float LIGHT_FACING_FADE_START = 0.015F;
   private static final float LIGHT_FACING_FADE_END = 0.12F;
   private static final float LIGHT_EDGE_FADE_START = 0.68F;
   private static final float LIGHT_EDGE_FADE_END = 1.55F;
   private static final long OPTIMIZED_TIME_WRAP_TICKS = 240000L;
   private static final float TICKS_PER_SECOND = 20.0F;
   private static final float FOG_ONLY_RAY_MODE = -1.0F;
   private static final float OPTIMIZED_BLOCKS_PER_CHUNK = 16.0F;
   private static final String FOG_LAYER_DEPTH_BINDING = new String("DepthSampler");
   private static final String FOG_LAYER_UNIFORM_BINDING = new String("FogAtmosphere");
   private static final String COMPOSITE_UNIFORM_BINDING = new String("FogAtmosphere");
   private static final String COMPOSITE_FOG_BINDING = new String("FogSampler");
   private static final String FAST_RAYS_UNIFORM_BINDING = new String("FogAtmosphere");
   private static final String FAST_RAYS_FOG_BINDING = new String("FogSampler");
   private static final float POWERFUL_SUN_ANGLE_TO_RADIANS = (float) (Math.PI / 180.0);
   private static final String DUSK_LIGHT_DIRECTION_MODE = new String("Сумерки");
   private static final float DUSK_LIGHT_ALTITUDE = -0.045F;
   private static final String THEME_LIGHT_DIRECTION_MODE = new String("Цвет клиента");
   private static final float THEME_LIGHT_ALTITUDE = 0.13F;
   private static final float DAWN_LIGHT_ALTITUDE = 0.11F;
   private static final float NEGATIVE_LIGHT_SIDE_SIGN = -1.0F;
   private static final float POWERFUL_DEFAULT_LIGHT_SCREEN_X = 0.5F;
   private static final float POWERFUL_DEFAULT_LIGHT_SCREEN_Y = 0.5F;
   private static final float LIGHT_FRONT_VISIBILITY_SCALE = 4.0F;
   private static final float LIGHT_FRONT_EPSILON = 1.0E-4F;
   private static final float LIGHT_PROJECTION_DISTANCE_X = 1000.0F;
   private static final float LIGHT_PROJECTION_DISTANCE_Y = 1000.0F;
   private static final float LIGHT_PROJECTION_DISTANCE_Z = 1000.0F;
   private static final float POWERFUL_PROJECTION_W_EPSILON = 1.0E-4F;
   private static final float POWERFUL_SCREEN_X_SCALE = 0.5F;
   private static final float POWERFUL_SCREEN_X_OFFSET = 0.5F;
   private static final float POWERFUL_SCREEN_Y_SCALE = 0.5F;
   private static final float POWERFUL_SCREEN_Y_OFFSET = 0.5F;
   private static final float HAZE_VERTICAL_RANGE = 18.0F;
   private static final long POWERFUL_TIME_WRAP_TICKS = 100000L;
   private static final float POWERFUL_TICK_TO_SECONDS = 0.05F;
   private static final float POWERFUL_BLOCKS_PER_CHUNK = 16.0F;
   private static final String POWERFUL_UNIFORM_BINDING = new String("PowerfulAtmosphere");
   private static final String POWERFUL_SCENE_BINDING = new String("SceneSampler");
   private static final String POWERFUL_DEPTH_BINDING = new String("DepthSampler");
   private static final String DUSK_PALETTE_MODE = new String("Сумерки");
   private static final float DUSK_SLOT0_RED = 0.135F;
   private static final float DUSK_SLOT0_GREEN = 0.125F;
   private static final float DUSK_SLOT0_BLUE = 0.3F;
   private static final float DUSK_SLOT1_RED = 0.89F;
   private static final float DUSK_SLOT1_GREEN = 0.46F;
   private static final float DUSK_SLOT1_BLUE = 0.55F;
   private static final float DUSK_SLOT2_RED = 0.38F;
   private static final float DUSK_SLOT2_GREEN = 0.35F;
   private static final float DUSK_SLOT2_BLUE = 0.56F;
   private static final float DUSK_SLOT3_RED = 0.8F;
   private static final float DUSK_SLOT3_GREEN = 0.52F;
   private static final float DUSK_SLOT3_BLUE = 0.62F;
   private static final float DUSK_SLOT4_RED = 0.47F;
   private static final float DUSK_SLOT4_GREEN = 0.44F;
   private static final float DUSK_SLOT4_BLUE = 0.64F;
   private static final float DUSK_SLOT5_RED = 0.92F;
   private static final float DUSK_SLOT5_GREEN = 0.56F;
   private static final float DUSK_SLOT5_BLUE = 0.72F;
   private static final String THEME_PALETTE_COLOR_MODE = new String("Цвет клиента");
   private static final float RED_NORMALIZATION = 255.0F;
   private static final float GREEN_NORMALIZATION = 255.0F;
   private static final float BLUE_NORMALIZATION = 255.0F;
   private static final String THEME_PALETTE_MIX_MODE = new String("Цвет клиента");
   private static final float THEME_SLOT0_FROM_RED = 0.085F;
   private static final float THEME_SLOT0_FROM_GREEN = 0.1F;
   private static final float THEME_SLOT0_FROM_BLUE = 0.2F;
   private static final float THEME_SLOT0_BLEND = 0.3F;
   private static final float THEME_SLOT1_TO_GREEN = 0.93F;
   private static final float THEME_SLOT1_TO_BLUE = 0.82F;
   private static final float THEME_SLOT1_BLEND = 0.35F;
   private static final float THEME_SLOT2_FROM_RED = 0.52F;
   private static final float THEME_SLOT2_FROM_GREEN = 0.58F;
   private static final float THEME_SLOT2_FROM_BLUE = 0.74F;
   private static final float THEME_SLOT2_BLEND = 0.28F;
   private static final float THEME_SLOT3_TO_RED = 0.97F;
   private static final float THEME_SLOT3_TO_GREEN = 0.93F;
   private static final float THEME_SLOT3_TO_BLUE = 0.88F;
   private static final float THEME_SLOT3_BLEND = 0.45F;
   private static final float THEME_SLOT4_FROM_RED = 0.58F;
   private static final float THEME_SLOT4_FROM_GREEN = 0.63F;
   private static final float THEME_SLOT4_FROM_BLUE = 0.76F;
   private static final float THEME_SLOT4_BLEND = 0.35F;
   private static final float THEME_SLOT5_TO_GREEN = 0.96F;
   private static final float THEME_SLOT5_TO_BLUE = 0.88F;
   private static final float THEME_SLOT5_BLEND = 0.3F;
   private static final float DAWN_SLOT0_FROM_RED = 0.16F;
   private static final float DAWN_SLOT0_FROM_GREEN = 0.19F;
   private static final float DAWN_SLOT0_FROM_BLUE = 0.38F;
   private static final float DAWN_SLOT0_BLEND = 0.14F;
   private static final float DAWN_SLOT1_RED_GAIN = 1.12F;
   private static final float DAWN_SLOT1_GREEN_GAIN = 0.88F;
   private static final float DAWN_SLOT1_BLUE_GAIN = 0.62F;
   private static final float DAWN_SLOT2_RED = 0.56F;
   private static final float DAWN_SLOT2_GREEN = 0.62F;
   private static final float DAWN_SLOT2_BLUE = 0.8F;
   private static final float DAWN_SLOT3_TO_RED = 0.95F;
   private static final float DAWN_SLOT3_TO_GREEN = 0.55F;
   private static final float DAWN_SLOT3_TO_BLUE = 0.63F;
   private static final float DAWN_SLOT3_BLEND = 0.42F;
   private static final float DAWN_SLOT4_RED = 0.6F;
   private static final float DAWN_SLOT4_GREEN = 0.67F;
   private static final float DAWN_SLOT4_BLUE = 0.82F;
   private static final float DAWN_SLOT5_RED_GAIN = 1.08F;
   private static final float DAWN_SLOT5_GREEN_GAIN = 0.94F;
   private static final float DAWN_SLOT5_BLUE_GAIN = 0.72F;
   private static final float SOURCE_RGB_TO_LMS_L_R = 0.41222146F;
   private static final float SOURCE_RGB_TO_LMS_L_G = 0.53633255F;
   private static final float SOURCE_RGB_TO_LMS_L_B = 0.051445995F;
   private static final float SOURCE_RGB_TO_LMS_M_R = 0.2119035F;
   private static final float SOURCE_RGB_TO_LMS_M_G = 0.6806995F;
   private static final float SOURCE_RGB_TO_LMS_M_B = 0.10739696F;
   private static final float SOURCE_RGB_TO_LMS_S_R = 0.08830246F;
   private static final float SOURCE_RGB_TO_LMS_S_G = 0.28171885F;
   private static final float SOURCE_RGB_TO_LMS_S_B = 0.6299787F;
   private static final float TARGET_RGB_TO_LMS_L_R = 0.41222146F;
   private static final float TARGET_RGB_TO_LMS_L_G = 0.53633255F;
   private static final float TARGET_RGB_TO_LMS_L_B = 0.051445995F;
   private static final float TARGET_RGB_TO_LMS_M_R = 0.2119035F;
   private static final float TARGET_RGB_TO_LMS_M_G = 0.6806995F;
   private static final float TARGET_RGB_TO_LMS_M_B = 0.10739696F;
   private static final float TARGET_RGB_TO_LMS_S_R = 0.08830246F;
   private static final float TARGET_RGB_TO_LMS_S_G = 0.28171885F;
   private static final float TARGET_RGB_TO_LMS_S_B = 0.6299787F;
   private static final float LMS_TO_LINEAR_RGB_R_L = 4.0767417F;
   private static final float LMS_TO_LINEAR_RGB_R_M = 3.3077116F;
   private static final float LMS_TO_LINEAR_RGB_R_S = 0.23096994F;
   private static final float LMS_TO_LINEAR_RGB_G_L = -1.268438F;
   private static final float LMS_TO_LINEAR_RGB_G_M = 2.6097574F;
   private static final float LMS_TO_LINEAR_RGB_G_S = 0.34131938F;
   private static final float LMS_TO_LINEAR_RGB_B_L = -0.0041960864F;
   private static final float LMS_TO_LINEAR_RGB_B_M = 0.7034186F;
   private static final float LMS_TO_LINEAR_RGB_B_S = 1.7076147F;
   private static final float SRGB_LINEAR_THRESHOLD = 0.04045F;
   private static final float SRGB_LINEAR_DIVISOR = 12.92F;
   private static final float SRGB_GAMMA_OFFSET = 0.055F;
   private static final float SRGB_GAMMA_DIVISOR = 1.055F;
   private static final double SRGB_GAMMA_EXPONENT = 2.4;
   private static final float LINEAR_SRGB_THRESHOLD = 0.0031308F;
   private static final float LINEAR_SRGB_SCALE = 12.92F;
   private static final double LINEAR_SRGB_GAMMA_SCALE = 1.055;
   private static final double LINEAR_SRGB_GAMMA_EXPONENT = 0.4166666666666667;
   private static final double LINEAR_SRGB_GAMMA_OFFSET = 0.055;
   private static final float MIN_GROUND_SEARCH_DEPTH = 8.0F;
   private static final float HEIGHT_SEARCH_DEPTH_FACTOR = 0.85F;
   private static final float MAX_GROUND_ABOVE_CAMERA = 4.0F;
   private static final float VANILLA_FOG_START_OVERRIDE = 1.0E7F;
   private static final float VANILLA_FOG_END_OVERRIDE = 1.0E7F;
   private static final String FOG_LAYER_TARGET_LABEL = new String("FogAtmosphere layer");
   private static final String SCENE_COPY_TARGET_LABEL = new String("FogAtmosphere powerful scene");
   private static final long OPTIMIZED_BUFFER_BYTES = 256L;
   private static final long POWERFUL_BUFFER_BYTES = 320L;
   private static final double WORLD_COORDINATE_PERIOD = 8192.0;
   private static final double NEGATIVE_COORDINATE_WRAP = 8192.0;
   private static final float SMOOTHSTEP_CUBIC_COEFFICIENT = 3.0F;
   private static final String NIGHT_HAZE_STYLE = new String("Ночная дымка");
   private static final int RESET_GROUND_X = Integer.MIN_VALUE;
   private static final int RESET_GROUND_Z = Integer.MIN_VALUE;
   private static final String POWERFUL_BUFFER_LABEL = new String("FogAtmosphere powerful uniforms");
   private static final String OPTIMIZED_BUFFER_LABEL = new String("FogAtmosphere uniforms");
   private static final String POWERFUL_PASS_LABEL = new String("FogAtmosphere powerful");
   private static final String FAST_RAYS_PASS_LABEL = new String("FogAtmosphere light");
   private static final String COMPOSITE_PASS_LABEL = new String("FogAtmosphere composite");
   private static final String FOG_LAYER_PASS_LABEL = new String("FogAtmosphere layer");
   private static final String RENDER_MODE_POWERFUL_FOR_DAWN_LINE_TINT = new String("Powerful");
   private static final String PALETTE_DAWN_FOR_DAWN_LINE_TINT = new String("Рассвет");
   private static final String RENDER_MODE_POWERFUL_FOR_SOFTNESS = new String("Powerful");
   private static final String RENDER_MODE_POWERFUL_FOR_SUN_RAY_GLOW = new String("Powerful");
   private static final String RENDER_MODE_POWERFUL_FOR_HAZE_UPPER_BOUND = new String("Powerful");
   private static final String RENDER_MODE_POWERFUL_FOR_ATMOSPHERE_SATURATION = new String("Powerful");
   private static final String RENDER_MODE_POWERFUL_FOR_PALETTE = new String("Powerful");
   private static final String RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_WARM_TINT = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_COOL_TINT = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_THEME_COLORS = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_SOFTNESS = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_MOON_HAZE = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_FAST_RAY_SHADING = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_FAST_RAY_BRIGHTNESS = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_FAST_RAYS = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_HEIGHT = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_DENSITY = new String("Optimized");
   private static final String RENDER_MODE_OPTIMIZED_FOR_LIGHT_ATMOSPHERE_STYLE = new String("Optimized");

   private void ensureFogLayerTarget(int width, int height) {
      if (this.fogLayerTarget == null) {
         this.fogLayerTarget = new TextureTarget(FOG_LAYER_TARGET_LABEL, width, height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.fogLayerTarget.width != width || this.fogLayerTarget.height != height) {
         this.fogLayerTarget.resize(width, height);
      }
   }

   private void ensureOptimizedUniformBuffer() {
      if (this.optimizedUniformBuffer == null || this.optimizedUniformBuffer.isClosed()) {
         this.optimizedUniformBuffer = RenderSystem.getDevice().createBuffer(() -> OPTIMIZED_BUFFER_LABEL, 136, 256L);
      }
   }

   public void renderAtmosphere(Matrix4f projection, Matrix4f viewRotation, DeltaTracker tickCounter) {
      if (this.canRenderAtmosphere() && projection != null && viewRotation != null && tickCounter != null) {
         if (this.renderModeSetting.is(POWERFUL_RENDER_MODE)) {
            this.renderPowerfulAtmosphere(projection, viewRotation, tickCounter);
         } else {
            RenderTarget target = MC.gameRenderer.mainRenderTarget();
            if (target != null && sg.ec.compat.RenderSystem.getColorTexture(target) != null && sg.ec.compat.RenderSystem.getDepthTexture(target) != null && !sg.ec.compat.RenderSystem.getDepthTexture(target).isClosed()) {
               int width = Math.max(1, target.width);
               int height = Math.max(1, target.height);
               this.ensureFogLayerTarget(Math.max(1, (width + 1) / 2), Math.max(1, (height + 1) / 2));
               this.ensureOptimizedUniformBuffer();
               float partialTick = tickCounter.getGameTimeDeltaPartialTick(false);
               Vec3 cameraPosition = MC.gameRenderer.mainCamera().position();
               float groundHeight = this.sampleGroundHeight(cameraPosition);
               if (MC.player.onGround()) {
                  this.smoothedGroundLevel = MC.level;
                  this.smoothedGroundHeight = groundHeight;
               } else if (this.smoothedGroundLevel == MC.level
                  && Float.isFinite(this.smoothedGroundHeight)
                  && !(Math.abs(groundHeight - this.smoothedGroundHeight) > 96.0F)) {
                  this.smoothedGroundHeight = Mth.lerp(0.075F, this.smoothedGroundHeight, groundHeight);
               } else {
                  this.smoothedGroundLevel = MC.level;
                  this.smoothedGroundHeight = groundHeight;
               }

               if (Float.isFinite(this.smoothedCameraHeight) && !(Math.abs(cameraPosition.y - (double)this.smoothedCameraHeight) > 96.0)) {
                  this.smoothedCameraHeight = Mth.lerp(0.12F, this.smoothedCameraHeight, (float)cameraPosition.y);
               } else {
                  this.smoothedCameraHeight = (float)cameraPosition.y;
               }

               float sunAngle = 0.0F
                  * (float) (Math.PI / 180.0);
               float sunDirectionX = -Mth.sin((double)sunAngle);
               float sunDirectionY = Mth.cos((double)sunAngle);
               float daylight = smoothStep(-0.08F, 0.2F, sunDirectionY);
               float moonlight = this.moonHazeSetting.getValue() ? smoothStep(-0.08F, 0.2F, -sunDirectionY) * 0.75F : 0.0F;
               boolean useSun = daylight >= moonlight;
               float lightDirectionX = useSun ? sunDirectionX : -sunDirectionX;
               float lightDirectionY = useSun ? sunDirectionY : -sunDirectionY;
               float lightStrength = useSun ? daylight : moonlight;
               boolean includeLight = !this.fogOnlySetting.getValue();
               Vector4f projectedLight = new Vector4f(lightDirectionX, lightDirectionY, 0.0F, 0.0F);
               new Matrix4f(viewRotation).transform(projectedLight);
               new Matrix4f(projection).transform(projectedLight);
               float lightScreenX = 0.5F;
               float lightScreenY = 0.5F;
               float rayVisibility = 0.0F;
               if (projectedLight.w > 1.0E-4F) {
                  lightScreenX = projectedLight.x / projectedLight.w * 0.5F + 0.5F;
                  lightScreenY = projectedLight.y / projectedLight.w * 0.5F + 0.5F;
                  float aspectRatio = (float)width / (float)height;
                  float screenDistance = (float)Math.sqrt(
                     Math.pow((double)((lightScreenX - 0.5F) * aspectRatio), 2.0) + Math.pow((double)(lightScreenY - 0.5F), 2.0)
                  );
                  float facingVisibility = smoothStep(0.015F, 0.12F, projectedLight.w);
                  rayVisibility = lightStrength * facingVisibility * (1.0F - smoothStep(0.68F, 1.55F, screenDistance));
               }

               float timeSeconds = ((float)(MC.level.getGameTime() % 240000L) + partialTick) / 20.0F;
               Vector4f coolTint = ColorUtils.normalizedArgb(
                  this.lightFogThemeColorsSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.lightFogCoolTintSetting.getValue()
               );
               Vector4f warmTint = ColorUtils.normalizedArgb(
                  this.lightFogThemeColorsSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : this.lightFogWarmTintSetting.getValue()
               );
               Matrix4f inverseProjection = new Matrix4f(projection).invert();
               Matrix4f inverseViewRotation = new Matrix4f(viewRotation).invert();
               CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
               MemoryStack stack = MemoryStack.stackPush();

               try {
                  ByteBuffer uniformData = Std140Builder.onStack(stack, 256)
                     .putMat4f(inverseProjection)
                     .putMat4f(inverseViewRotation)
                     .putVec4(
                        wrapWorldCoordinate(cameraPosition.x), this.smoothedCameraHeight, wrapWorldCoordinate(cameraPosition.z), this.smoothedGroundHeight
                     )
                     .putVec4(lightDirectionX, lightDirectionY, 0.0F, lightStrength)
                     .putVec4(
                        lightScreenX,
                        lightScreenY,
                        rayVisibility,
                        !includeLight ? -1.0F : (this.fastRaysSetting.getValue() && this.fastRayShadingSetting.getValue() ? 1.0F : 0.0F)
                     )
                     .putVec4(daylight, moonlight, this.getLightStyleMode(), useSun ? 1.0F : 0.0F)
                     .putVec4(
                        this.lightFogDensitySetting.getValue(),
                        this.lightFogHeightSetting.getValue(),
                        this.lightFogSoftnessSetting.getValue(),
                        includeLight && this.fastRaysSetting.getValue() ? this.fastRayBrightnessSetting.getValue() : 0.0F
                     )
                     .putVec4((float)width, (float)height, timeSeconds, (float)MC.options.getEffectiveRenderDistance() * 16.0F)
                     .putVec4(coolTint.x, coolTint.y, coolTint.z, 1.0F)
                     .putVec4(warmTint.x, warmTint.y, warmTint.z, 1.0F)
                     .get();
                  encoder.writeToBuffer(this.optimizedUniformBuffer.slice(), uniformData);
                  RenderPass fogPass = encoder.createRenderPass(() -> FOG_LAYER_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(this.fogLayerTarget), Optional.empty());

                  try {
                     fogPass.setPipeline(this.fogLayerPipeline);
                     fogPass.bindTexture(
                        FOG_LAYER_DEPTH_BINDING, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST)
                     );
                     fogPass.setUniform(FOG_LAYER_UNIFORM_BINDING, this.optimizedUniformBuffer);
                     fogPass.draw(3, 1, 0, 0);
                  } catch (Throwable var41) {
                     if (fogPass != null) {
                        try {
                           fogPass.close();
                        } catch (Throwable var38) {
                           var41.addSuppressed(var38);
                        }
                     }

                     throw var41;
                  }

                  if (fogPass != null) {
                     fogPass.close();
                  }
               } catch (Throwable var42) {
                  if (stack != null) {
                     try {
                        stack.close();
                     } catch (Throwable var37) {
                        var42.addSuppressed(var37);
                     }
                  }

                  throw var42;
               }

               if (stack != null) {
                  stack.close();
               }

               RenderPass compositePass = encoder.createRenderPass(() -> COMPOSITE_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty());

               try {
                  compositePass.setPipeline(this.fogCompositePipeline);
                  compositePass.setUniform(COMPOSITE_UNIFORM_BINDING, this.optimizedUniformBuffer);
                  compositePass.bindTexture(
                     COMPOSITE_FOG_BINDING, sg.ec.compat.RenderSystem.getColorTextureView(this.fogLayerTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                  );
                  compositePass.draw(3, 1, 0, 0);
               } catch (Throwable var40) {
                  if (compositePass != null) {
                     try {
                        compositePass.close();
                     } catch (Throwable var36) {
                        var40.addSuppressed(var36);
                     }
                  }

                  throw var40;
               }

               if (compositePass != null) {
                  compositePass.close();
               }

               if (includeLight && this.fastRaysSetting.getValue()) {
                  RenderPass raysPass = encoder.createRenderPass(() -> FAST_RAYS_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty());

                  try {
                     raysPass.setPipeline(this.fastRaysPipeline);
                     raysPass.setUniform(FAST_RAYS_UNIFORM_BINDING, this.optimizedUniformBuffer);
                     raysPass.bindTexture(
                        FAST_RAYS_FOG_BINDING, sg.ec.compat.RenderSystem.getColorTextureView(this.fogLayerTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                     );
                     raysPass.draw(3, 1, 0, 0);
                  } catch (Throwable var39) {
                     if (raysPass != null) {
                        try {
                           raysPass.close();
                        } catch (Throwable var35) {
                           var39.addSuppressed(var35);
                        }
                     }

                     throw var39;
                  }

                  if (raysPass != null) {
                     raysPass.close();
                  }
               }
            }
         }
      }
   }

   private static float smoothStep(float start, float end, float value) {
      float t = Mth.clamp((value - start) / (end - start), 0.0F, 1.0F);
      return t * t * (3.0F - 2.0F * t);
   }

   private void onFogRender(FogRenderEvent event) {
      if (!DimasikClient.getInstance().getManagers().getModules().getFogBloom().isEnabled()
         && event.getCamera() != null
         && event.getCamera().getFluidInCamera() == FogType.NONE) {
         event.setDistances(1.0E7F, 1.0E7F);
      }
   }

   private static float linearToSrgb(float linear) {
      linear = clampUnit(linear);
      return linear <= 0.0031308F ? linear * 12.92F : (float)(1.055 * Math.pow((double)linear, 0.4166666666666667) - 0.055);
   }

   @Override
   public void onDisable() {
      this.smoothedGroundLevel = null;
      this.groundCacheLevel = null;
      this.smoothedGroundHeight = Float.NaN;
      this.smoothedCameraHeight = Float.NaN;
      this.cachedGroundHeight = Float.NaN;
      this.cachedGroundX = Integer.MIN_VALUE;
      this.cachedGroundZ = Integer.MIN_VALUE;
      if (this.fogLayerTarget != null) {
         this.fogLayerTarget.destroyBuffers();
         this.fogLayerTarget = null;
      }

      if (this.sceneCopyTarget != null) {
         this.sceneCopyTarget.destroyBuffers();
         this.sceneCopyTarget = null;
      }

      if (this.optimizedUniformBuffer != null) {
         this.optimizedUniformBuffer.close();
         this.optimizedUniformBuffer = null;
      }

      if (this.powerfulUniformBuffer != null) {
         this.powerfulUniformBuffer.close();
         this.powerfulUniformBuffer = null;
      }
   }

   private static float clampUnit(float value) {
      return Mth.clamp(value, 0.0F, 1.0F);
   }

   private static float wrapWorldCoordinate(double coordinate) {
      double wrapped = coordinate % 8192.0;
      return (float)(wrapped < 0.0 ? wrapped + 8192.0 : wrapped);
   }

   public FogAtmosphereModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.renderModeSetting = new ModeSetting(
         RENDER_MODE_LABEL, new SettingOption(RENDER_MODE_OPTIMIZED_OPTION), new SettingOption(RENDER_MODE_POWERFUL_OPTION)
      );
      this.fogOnlySetting = new BooleanSetting(FOG_ONLY_LABEL, false);
      this.lightAtmosphereStyleSetting = new ModeSetting(
            LIGHT_ATMOSPHERE_STYLE_LABEL,
            new SettingOption(LIGHT_ATMOSPHERE_STYLE_VOLUMETRIC_FOG_OPTION),
            new SettingOption(LIGHT_ATMOSPHERE_STYLE_NIGHT_HAZE_OPTION)
         )
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_LIGHT_ATMOSPHERE_STYLE));
      this.lightFogDensitySetting = new SliderSetting(LIGHT_FOG_DENSITY_LABEL, 1.0F, 0.05F, 1.5F)
         .withStep(0.05F)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_DENSITY));
      this.lightFogHeightSetting = new SliderSetting(LIGHT_FOG_HEIGHT_LABEL, 14.0F, 2.0F, 64.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_HEIGHT));
      this.fastRaysSetting = new BooleanSetting(FAST_RAYS_LABEL, true)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_FAST_RAYS) && !this.fogOnlySetting.getValue());
      this.fastRayBrightnessSetting = new SliderSetting(FAST_RAY_BRIGHTNESS_LABEL, 1.0F, 0.05F, 2.0F)
         .withStep(0.05F)
         .visibleWhen(
            () -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_FAST_RAY_BRIGHTNESS)
                  && !this.fogOnlySetting.getValue()
                  && this.fastRaysSetting.getValue()
         );
      this.fastRayShadingSetting = new BooleanSetting(FAST_RAY_SHADING_LABEL, true)
         .visibleWhen(
            () -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_FAST_RAY_SHADING) && !this.fogOnlySetting.getValue() && this.fastRaysSetting.getValue()
         );
      this.moonHazeSetting = new BooleanSetting(MOON_HAZE_LABEL, true).visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_MOON_HAZE));
      this.lightFogSoftnessSetting = new SliderSetting(LIGHT_FOG_SOFTNESS_LABEL, 0.7F, 0.1F, 1.5F)
         .withStep(0.05F)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_SOFTNESS));
      this.lightFogThemeColorsSetting = new BooleanSetting(LIGHT_FOG_THEME_COLORS_LABEL, true)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_THEME_COLORS));
      this.lightFogCoolTintSetting = new ColorSetting(LIGHT_FOG_COOL_TINT_LABEL, false, -4275002)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_COOL_TINT) && !this.lightFogThemeColorsSetting.getValue());
      this.lightFogWarmTintSetting = new ColorSetting(LIGHT_FOG_WARM_TINT_LABEL, false, -21126)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_OPTIMIZED_FOR_LIGHT_FOG_WARM_TINT) && !this.lightFogThemeColorsSetting.getValue());
      this.paletteSetting = new ModeSetting(
            PALETTE_LABEL, new SettingOption(PALETTE_DAWN_OPTION), new SettingOption(PALETTE_DUSK_OPTION), new SettingOption(PALETTE_THEME_OPTION)
         )
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_POWERFUL_FOR_PALETTE));
      this.atmosphereSaturationSetting = new SliderSetting(ATMOSPHERE_SATURATION_LABEL, 0.35F, 0.05F, 0.8F)
         .withStep(0.01F)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_POWERFUL_FOR_ATMOSPHERE_SATURATION));
      this.hazeUpperBoundSetting = new SliderSetting(HAZE_UPPER_BOUND_LABEL, 76.0F, 60.0F, 120.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_POWERFUL_FOR_HAZE_UPPER_BOUND));
      this.sunRayGlowSetting = new SliderSetting(SUN_RAY_GLOW_LABEL, 0.75F, 0.0F, 1.0F)
         .withStep(0.01F)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_POWERFUL_FOR_SUN_RAY_GLOW) && !this.fogOnlySetting.getValue());
      this.softnessSetting = new SliderSetting(SOFTNESS_LABEL, 0.6F, 0.0F, 1.0F)
         .withStep(0.01F)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_POWERFUL_FOR_SOFTNESS) && !this.fogOnlySetting.getValue());
      this.dawnLineTintSetting = new ColorSetting(DAWN_LINE_TINT_LABEL, false, -21126)
         .visibleWhen(() -> this.renderModeSetting.is(RENDER_MODE_POWERFUL_FOR_DAWN_LINE_TINT) && this.paletteSetting.is(PALETTE_DAWN_FOR_DAWN_LINE_TINT));
      this.fogLayerPipeline = RenderPipelineBuilder.create()
         .withLocation(FOG_LAYER_PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(FOG_LAYER_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FOG_LAYER_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(FOG_LAYER_UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(FOG_LAYER_DEPTH_DECLARATION)
         .build();
      this.fogCompositePipeline = RenderPipelineBuilder.create()
         .withLocation(COMPOSITE_PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(COMPOSITE_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(COMPOSITE_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(COMPOSITE_UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(COMPOSITE_FOG_DECLARATION)
         .build();
      this.fastRaysPipeline = RenderPipelineBuilder.create()
         .withLocation(FAST_RAYS_PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(FAST_RAYS_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FAST_RAYS_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(FAST_RAYS_UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(FAST_RAYS_FOG_DECLARATION)
         .build();
      this.powerfulPipeline = RenderPipelineBuilder.create()
         .withLocation(POWERFUL_PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(POWERFUL_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(POWERFUL_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(POWERFUL_UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(POWERFUL_SCENE_DECLARATION)
         .withSampler(POWERFUL_DEPTH_DECLARATION)
         .build();
      this.powerfulFogOnlyPipeline = RenderPipelineBuilder.create()
         .withLocation(FOG_ONLY_PIPELINE_ID)
         .withVertexShader(ResourceIdentifiers.core(FOG_ONLY_VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FOG_ONLY_FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(FOG_ONLY_UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(FOG_ONLY_SCENE_DECLARATION)
         .withSampler(FOG_ONLY_DEPTH_DECLARATION)
         .build();
      this.smoothedGroundHeight = Float.NaN;
      this.smoothedCameraHeight = Float.NaN;
      this.cachedGroundHeight = Float.NaN;
      this.cachedGroundX = Integer.MIN_VALUE;
      this.cachedGroundZ = Integer.MIN_VALUE;
      this.fogRenderEventListener = this::onFogRender;
      this.addSettings(
         new Setting[]{
            this.renderModeSetting,
            this.fogOnlySetting,
            this.lightAtmosphereStyleSetting,
            this.lightFogDensitySetting,
            this.lightFogHeightSetting,
            this.fastRaysSetting,
            this.fastRayBrightnessSetting,
            this.fastRayShadingSetting,
            this.moonHazeSetting,
            this.lightFogSoftnessSetting,
            this.lightFogThemeColorsSetting,
            this.lightFogCoolTintSetting,
            this.lightFogWarmTintSetting,
            this.paletteSetting,
            this.atmosphereSaturationSetting,
            this.hazeUpperBoundSetting,
            this.sunRayGlowSetting,
            this.softnessSetting,
            this.dawnLineTintSetting
         }
      );
   }

   private float sampleGroundHeight(Vec3 cameraPosition) {
      int playerX = Mth.floor(MC.player.getX());
      int playerZ = Mth.floor(MC.player.getZ());
      if (MC.player.onGround()) {
         this.groundCacheLevel = MC.level;
         this.cachedGroundX = playerX;
         this.cachedGroundZ = playerZ;
         this.cachedGroundHeight = (float)MC.player.getY();
         return this.cachedGroundHeight;
      } else {
         float minimumGroundHeight = (float)MC.player.getY() - Math.max(8.0F, this.lightFogHeightSetting.getValue() * 0.85F);
         if (this.groundCacheLevel == MC.level
            && Math.abs(this.cachedGroundX - playerX) <= 8
            && Math.abs(this.cachedGroundZ - playerZ) <= 8
            && Float.isFinite(this.cachedGroundHeight)) {
            return Math.max(this.cachedGroundHeight, minimumGroundHeight);
         } else {
            this.groundCacheLevel = MC.level;
            this.cachedGroundX = playerX;
            this.cachedGroundZ = playerZ;
            float highestGround = Float.NEGATIVE_INFINITY;
            float maximumSampleHeight = (float)cameraPosition.y + 4.0F;

            for (byte offsetX = -4; offsetX <= 4; offsetX = (byte)(offsetX + 4)) {
               for (byte offsetZ = -4; offsetZ <= 4; offsetZ = (byte)(offsetZ + 4)) {
                  float sampledHeight = (float)MC.level.getHeight(Types.MOTION_BLOCKING_NO_LEAVES, playerX + offsetX, playerZ + offsetZ);
                  if (sampledHeight <= maximumSampleHeight) {
                     highestGround = Math.max(highestGround, sampledHeight);
                  }
               }
            }

            this.cachedGroundHeight = Float.isFinite(highestGround) ? highestGround : minimumGroundHeight;
            return Math.max(this.cachedGroundHeight, minimumGroundHeight);
         }
      }
   }

   private void renderPowerfulAtmosphere(Matrix4f projection, Matrix4f viewRotation, DeltaTracker tickCounter) {
      RenderTarget target = MC.gameRenderer.mainRenderTarget();
      if (target != null && sg.ec.compat.RenderSystem.getColorTexture(target) != null && sg.ec.compat.RenderSystem.getDepthTexture(target) != null && !sg.ec.compat.RenderSystem.getDepthTexture(target).isClosed()) {
         int width = Math.max(1, target.width);
         int height = Math.max(1, target.height);
         this.ensureSceneCopyTarget(width, height);
         this.ensurePowerfulUniformBuffer();
         float partialTick = tickCounter.getGameTimeDeltaPartialTick(false);
         Vec3 cameraPosition = MC.gameRenderer.mainCamera().position();
         float sunAngle = 0.0F
            * (float) (Math.PI / 180.0);
         float sunDirectionX = -Mth.sin((double)sunAngle);
         float lightAltitude = this.paletteSetting.is(DUSK_LIGHT_DIRECTION_MODE)
            ? -0.045F
            : (this.paletteSetting.is(THEME_LIGHT_DIRECTION_MODE) ? 0.13F : 0.11F);
         float lightSideSign = sunDirectionX >= 0.0F ? 1.0F : -1.0F;
         float lightDirectionX = lightSideSign * Mth.cos((double)lightAltitude);
         float lightDirectionY = Mth.sin((double)lightAltitude);
         Vector4f viewLightDirection = new Vector4f(lightDirectionX, lightDirectionY, 0.0F, 0.0F);
         new Matrix4f(viewRotation).transform(viewLightDirection);
         float lightScreenX = 0.5F;
         float lightScreenY = 0.5F;
         float lightVisibility = Mth.clamp(-viewLightDirection.z * 4.0F, 0.0F, 1.0F);
         if (-viewLightDirection.z > 1.0E-4F) {
            Vector4f projectedLight = new Vector4f(viewLightDirection.x * 1000.0F, viewLightDirection.y * 1000.0F, viewLightDirection.z * 1000.0F, 1.0F);
            new Matrix4f(projection).transform(projectedLight);
            if (projectedLight.w > 1.0E-4F) {
               lightScreenX = projectedLight.x / projectedLight.w * 0.5F + 0.5F;
               lightScreenY = projectedLight.y / projectedLight.w * 0.5F + 0.5F;
            }
         }

         float[] palette = this.getPowerfulPalette();
         float hazeTop = this.hazeUpperBoundSetting.getValue();
         float hazeBottom = hazeTop - 18.0F;
         float timeSeconds = ((float)(MC.level.getGameTime() % 100000L) + partialTick) * 0.05F;
         float renderDistance = (float)MC.options.getEffectiveRenderDistance() * 16.0F;
         Matrix4f inverseProjection = new Matrix4f(projection).invert();
         Matrix4f inverseView = new Matrix4f(viewRotation).invert();
         inverseView.m30((float)cameraPosition.x);
         inverseView.m31((float)cameraPosition.y);
         inverseView.m32((float)cameraPosition.z);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         encoder.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(target), sg.ec.compat.RenderSystem.getColorTexture(this.sceneCopyTarget), 0, 0, 0, 0, 0, width, height);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer uniformData = Std140Builder.onStack(stack, 320)
               .putMat4f(inverseProjection)
               .putMat4f(inverseView)
               .putVec4((float)cameraPosition.x, (float)cameraPosition.y, (float)cameraPosition.z, 0.0F)
               .putVec4(lightDirectionX, lightDirectionY, 0.0F, 0.0F)
               .putVec4(lightScreenX, lightScreenY, lightVisibility, 0.0F)
               .putVec4(this.atmosphereSaturationSetting.getValue(), hazeBottom, hazeTop, renderDistance)
               .putVec4((float)width, (float)height, timeSeconds, this.softnessSetting.getValue())
               .putVec4(this.sunRayGlowSetting.getValue(), 0.0F, 0.0F, 0.0F)
               .putVec4(palette[0], palette[1], palette[2], 1.0F)
               .putVec4(palette[3], palette[4], palette[5], 1.0F)
               .putVec4(palette[6], palette[7], palette[8], 1.0F)
               .putVec4(palette[9], palette[10], palette[11], 1.0F)
               .putVec4(palette[12], palette[13], palette[14], 1.0F)
               .putVec4(palette[15], palette[16], palette[17], 1.0F)
               .get();
            encoder.writeToBuffer(this.powerfulUniformBuffer.slice(), uniformData);
         } catch (Throwable var33) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var31) {
                  var33.addSuppressed(var31);
               }
            }

            throw var33;
         }

         if (stack != null) {
            stack.close();
         }

         RenderPass renderPass = encoder.createRenderPass(() -> POWERFUL_PASS_LABEL, sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty());

         try {
            renderPass.setPipeline(this.fogOnlySetting.getValue() ? this.powerfulFogOnlyPipeline : this.powerfulPipeline);
            renderPass.setUniform(POWERFUL_UNIFORM_BINDING, this.powerfulUniformBuffer);
            renderPass.bindTexture(
               POWERFUL_SCENE_BINDING, sg.ec.compat.RenderSystem.getColorTextureView(this.sceneCopyTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            renderPass.bindTexture(POWERFUL_DEPTH_BINDING, sg.ec.compat.RenderSystem.getDepthTextureView(target), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            renderPass.draw(3, 1, 0, 0);
         } catch (Throwable var32) {
            if (renderPass != null) {
               try {
                  renderPass.close();
               } catch (Throwable var30) {
                  var32.addSuppressed(var30);
               }
            }

            throw var32;
         }

         if (renderPass != null) {
            renderPass.close();
         }
      }
   }

   private float getLightStyleMode() {
      return this.lightAtmosphereStyleSetting.is(NIGHT_HAZE_STYLE) ? 1.0F : 0.0F;
   }

   private void ensurePowerfulUniformBuffer() {
      if (this.powerfulUniformBuffer == null || this.powerfulUniformBuffer.isClosed()) {
         this.powerfulUniformBuffer = RenderSystem.getDevice().createBuffer(() -> POWERFUL_BUFFER_LABEL, 136, 320L);
      }
   }

   private static float srgbToLinear(float srgb) {
      return srgb <= 0.04045F ? srgb / 12.92F : (float)Math.pow((double)((srgb + 0.055F) / 1.055F), 2.4);
   }

   private boolean canRenderAtmosphere() {
      return this.isEnabled()
         && !DimasikClient.getInstance().getManagers().getModules().getFogBloom().isEnabled()
         && MC.level != null
         && MC.player != null
         && MC.gameRenderer != null
         && MC.gameRenderer.mainCamera() != null
         && MC.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE;
   }

   private static void writePaletteColor(float[] palette, int offset, float red, float green, float blue) {
      palette[offset] = red;
      palette[offset + 1] = green;
      palette[offset + 2] = blue;
   }

   private void ensureSceneCopyTarget(int width, int height) {
      if (this.sceneCopyTarget == null) {
         this.sceneCopyTarget = new TextureTarget(SCENE_COPY_TARGET_LABEL, width, height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.sceneCopyTarget.width != width || this.sceneCopyTarget.height != height) {
         this.sceneCopyTarget.resize(width, height);
      }
   }

   private float[] getPowerfulPalette() {
      float[] palette = new float[18];
      if (this.paletteSetting.is(DUSK_PALETTE_MODE)) {
         writePaletteColor(palette, 0, 0.135F, 0.125F, 0.3F);
         writePaletteColor(palette, 3, 0.89F, 0.46F, 0.55F);
         writePaletteColor(palette, 6, 0.38F, 0.35F, 0.56F);
         writePaletteColor(palette, 9, 0.8F, 0.52F, 0.62F);
         writePaletteColor(palette, 12, 0.47F, 0.44F, 0.64F);
         writePaletteColor(palette, 15, 0.92F, 0.56F, 0.72F);
         return palette;
      } else {
         int argb = this.paletteSetting.is(THEME_PALETTE_COLOR_MODE) ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.dawnLineTintSetting.getValue();
         float red = (float)(argb >> 16 & 0xFF) / 255.0F;
         float green = (float)(argb >> 8 & 0xFF) / 255.0F;
         float blue = (float)(argb & 0xFF) / 255.0F;
         if (this.paletteSetting.is(THEME_PALETTE_MIX_MODE)) {
            writeMixedPaletteColor(palette, 0, 0.085F, 0.1F, 0.2F, red, green, blue, 0.3F);
            writeMixedPaletteColor(palette, 3, red, green, blue, 1.0F, 0.93F, 0.82F, 0.35F);
            writeMixedPaletteColor(palette, 6, 0.52F, 0.58F, 0.74F, red, green, blue, 0.28F);
            writeMixedPaletteColor(palette, 9, red, green, blue, 0.97F, 0.93F, 0.88F, 0.45F);
            writeMixedPaletteColor(palette, 12, 0.58F, 0.63F, 0.76F, red, green, blue, 0.35F);
            writeMixedPaletteColor(palette, 15, red, green, blue, 1.0F, 0.96F, 0.88F, 0.3F);
         } else {
            writeMixedPaletteColor(palette, 0, 0.16F, 0.19F, 0.38F, red, green, blue, 0.14F);
            writePaletteColor(palette, 3, clampUnit(red * 1.12F), clampUnit(green * 0.88F), clampUnit(blue * 0.62F));
            writePaletteColor(palette, 6, 0.56F, 0.62F, 0.8F);
            writeMixedPaletteColor(palette, 9, red, green, blue, 0.95F, 0.55F, 0.63F, 0.42F);
            writePaletteColor(palette, 12, 0.6F, 0.67F, 0.82F);
            writePaletteColor(palette, 15, clampUnit(red * 1.08F), clampUnit(green * 0.94F), clampUnit(blue * 0.72F));
         }

         return palette;
      }
   }

   private static void writeMixedPaletteColor(
      float[] palette, int offset, float fromRed, float fromGreen, float fromBlue, float toRed, float toGreen, float toBlue, float blend
   ) {
      float fromRedLinear = srgbToLinear(fromRed);
      float fromGreenLinear = srgbToLinear(fromGreen);
      float fromBlueLinear = srgbToLinear(fromBlue);
      float toRedLinear = srgbToLinear(toRed);
      float toGreenLinear = srgbToLinear(toGreen);
      float toBlueLinear = srgbToLinear(toBlue);
      float fromL = (float)Math.cbrt(
         (double)(0.41222146F * fromRedLinear + 0.53633255F * fromGreenLinear + 0.051445995F * fromBlueLinear)
      );
      float fromM = (float)Math.cbrt((double)(0.2119035F * fromRedLinear + 0.6806995F * fromGreenLinear + 0.10739696F * fromBlueLinear));
      float fromS = (float)Math.cbrt(
         (double)(0.08830246F * fromRedLinear + 0.28171885F * fromGreenLinear + 0.6299787F * fromBlueLinear)
      );
      float toL = (float)Math.cbrt((double)(0.41222146F * toRedLinear + 0.53633255F * toGreenLinear + 0.051445995F * toBlueLinear));
      float toM = (float)Math.cbrt((double)(0.2119035F * toRedLinear + 0.6806995F * toGreenLinear + 0.10739696F * toBlueLinear));
      float toS = (float)Math.cbrt((double)(0.08830246F * toRedLinear + 0.28171885F * toGreenLinear + 0.6299787F * toBlueLinear));
      float mixedL = Mth.lerp(clampUnit(blend), fromL, toL);
      float mixedM = Mth.lerp(clampUnit(blend), fromM, toM);
      float mixedS = Mth.lerp(clampUnit(blend), fromS, toS);
      float linearL = mixedL * mixedL * mixedL;
      float linearM = mixedM * mixedM * mixedM;
      float linearS = mixedS * mixedS * mixedS;
      palette[offset] = linearToSrgb(4.0767417F * linearL - 3.3077116F * linearM + 0.23096994F * linearS);
      palette[offset + 1] = linearToSrgb(-1.268438F * linearL + 2.6097574F * linearM - 0.34131938F * linearS);
      palette[offset + 2] = linearToSrgb(-0.0041960864F * linearL - 0.7034186F * linearM + 1.7076147F * linearS);
   }
}
