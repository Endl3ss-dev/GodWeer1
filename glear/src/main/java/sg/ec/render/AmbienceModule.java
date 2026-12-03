package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class AmbienceModule extends Module {
   private final NightixAuroraRenderer auroraRenderer = new NightixAuroraRenderer();
   private final ShineSkyRenderer shineSkyRenderer = new ShineSkyRenderer();
   private final FogBlurRenderer fogBlurRenderer = new FogBlurRenderer();
   private final VolumetricCloudRenderer volumetricCloudRenderer = new VolumetricCloudRenderer();
   private final RainRoofHeightmap rainRoofHeightmap = new RainRoofHeightmap();
   private static final String MODULE_NAME = new String("Ambience");
   private static final int ЕР = 240;
   private static final int Ез = 0;
   private static final int Ер = 0;
   private static final int ЕГ = 0;
   private static final int Ет = 0;
   private static final int ЕА = 0;
   private static final long field_5f1f__long = 0L;
   private static final int Ег = 0;
   private static final int ЕЖ = 0;
   private static final int ЕЭ = 0;
   private static final int ЕЙ = 0;
   private static final int ЕФ = 0;
   private final RenderPipeline field_445__RenderPipeline_1e5847u;
   private final RenderPipeline field_5fc5__RenderPipeline_1e5847u;
   private final RenderPipeline field_41f__RenderPipeline_1e5847u;
   private final RenderPipeline field_444__RenderPipeline_1e5847u;
   private final RenderPipeline field_43b__RenderPipeline_1e5847u;
   private final RenderPipeline field_414__RenderPipeline_1e5847u;
   private final RenderPipeline field_428__RenderPipeline_1e5847u;
   private final RenderPipeline field_420__RenderPipeline_1e5847u;
   private final RenderPipeline field_437__RenderPipeline_1e5847u;
   private final RenderPipeline field_440__RenderPipeline_1e5847u;
   private final RenderPipeline field_413__RenderPipeline_1e5847u;
   private final RenderPipeline field_442__RenderPipeline_1e5847u;
   private final RenderPipeline field_410__RenderPipeline_1e5847u;
   private final RenderPipeline field_433__RenderPipeline_1e5847u;
   private final RenderPipeline field_416__RenderPipeline_1e5847u;
   private final RenderPipeline field_42d__RenderPipeline_1e5847u;
   private GpuBuffer field_417__GpuBuffer_wss5np;
   private int ЕЮ;
   private float ЕС;
   private TextureTarget field_429__TextureTarget_1m9mgy2;
   private GpuBuffer field_41d__GpuBuffer_wss5np;
   private GpuBuffer field_429__GpuBuffer_wss5np;
   private GpuBuffer field_430__GpuBuffer_wss5np;
   private GpuBuffer field_441__GpuBuffer_wss5np;
   private TextureTarget field_430__TextureTarget_1m9mgy2;
   private GpuBuffer field_445__GpuBuffer_wss5np;
   private int Еъ;
   private long field_41e__long;
   private TextureTarget field_441__TextureTarget_1m9mgy2;
   private TextureTarget field_445__TextureTarget_1m9mgy2;
   private TextureTarget field_5fc5__TextureTarget_1m9mgy2;
   private GpuBuffer field_5fc5__GpuBuffer_wss5np;
   private GpuBuffer field_41f__GpuBuffer_wss5np;
   private GpuBuffer field_444__GpuBuffer_wss5np;
   private GpuBuffer field_43b__GpuBuffer_wss5np;
   private final GpuBuffer[] field_417__GpuBuffer_wss5npArray1;
   private final long[] field_417__longArray1;
   private final GpuBuffer[] field_41d__GpuBuffer_wss5npArray1;
   private final List<AmbienceModule.FogRange> field_413__List_1wvunsu;
   private final Matrix4f field_429__Matrix4f_1s5ad83;
   private final Matrix4f field_430__Matrix4f_1s5ad83;
   private final Matrix4f field_441__Matrix4f_1s5ad83;
   private final Matrix4f field_445__Matrix4f_1s5ad83;
   private double К;
   private long field_412__long;
   private double field_5f1f__double;
   private double field_41e__double;
   private double field_412__double;
   private double field_42c__double;
   private long field_42c__long;
   private long У;
   private Vec3 field_441__Vec3_1tpvibv;
   private Vec3 field_445__Vec3_1tpvibv;
   private int ЕЛ;
   private Vec3 field_5fc5__Vec3_1tpvibv;
   private AmbienceModule.AmbientLoop field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d;
   private final ModeSetting fogSetting;
   private final SliderSetting fogEndSetting;
   private final SliderSetting fogStartSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting fogColorSetting;
   private final BooleanSetting fogBlurSetting;
   private final SliderSetting fogBlurStrengthSetting;
   private final SliderSetting fogBlurDistanceSetting;
   private final ModeSetting skyShaderSetting;
   private final SliderSetting shaderIntensitySetting;
   private final SliderSetting shaderSpeedSetting;
   private final BooleanSetting starsSetting;
   private final SliderSetting skySpeedSetting;
   private final SliderSetting skySizeSetting;
   private final SliderSetting skyIntensitySetting;
   private final SliderSetting skyOpacitySetting;
   private final SliderSetting auroraStrengthSetting;
   private final SliderSetting auroraSpeedSetting;
   private final SliderSetting auroraScaleSetting;
   private final SliderSetting auroraStarsSetting;
   private final ColorSetting auroraColorSetting;
   private final ColorSetting secondaryAuroraColorSetting;
   private final BooleanSetting vanillaSkySetting;
   private final SliderSetting radianceStrengthSetting;
   private final SliderSetting radianceSoftnessSetting;
   private final SliderSetting radianceCoverageSetting;
   private final SliderSetting radianceSpeedSetting;
   private final ModeSetting radianceQualitySetting;
   private final ColorSetting primaryRadianceColorSetting;
   private final ColorSetting secondaryRadianceColorSetting;
   private final ModeSetting weatherSetting;
   private final WorldTimeSetting worldTimeSetting;
   private final ModeSetting worldColorSetting;
   private final ColorSetting worldTintSetting;
   private final SliderSetting worldColorStrengthSetting;
   private final SliderSetting weatherIntensitySetting;
   private final SliderSetting weatherDistanceSetting;
   private final SliderSetting fallSpeedSetting;
   private final SliderSetting weatherParticleSizeSetting;
   private final SliderSetting windSpeedSetting;
   private final SliderSetting windDirectionSetting;
   private final BooleanSetting groundWeatherEffectsSetting;
   private final SliderSetting groundEffectLifetimeSetting;
   private final SliderSetting groundEffectSizeSetting;
   private final ColorSetting rainColorSetting;
   private final ColorSetting snowColorSetting;
   private final BooleanSetting lightningSetting;
   private final SliderSetting spawnRateSetting;
   private final SliderSetting lightningCountSetting;
   private final BooleanSetting thunderSoundsSetting;
   private final SliderSetting thunderVolumeSetting;
   private final BooleanSetting volumetricCloudsSetting;
   private final SliderSetting cloudCountSetting;
   private final SliderSetting cloudSpeedSetting;
   private final ModeSetting cloudQualitySetting;
   private final BooleanSetting removeCloudsSetting;
   private final EventListener<FogRenderEvent> fogRenderEventListener;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private long б;
   private static final String MODULE_DESCRIPTION = new String("Изменение погоды мира");
   private static final String суь = new String("dimasik/weather_particles");
   private static final String суи = new String("weather_particles");
   private static final String суе = new String("weather_particles");
   private static final String суМ = new String("Weather");
   private static final String суч = new String("Fog");
   private static final String суп = new String("dimasik/weather_rain");
   private static final String суЫ = new String("weather_particles");
   private static final String су诶 = new String("weather_particles");
   private static final String суБ = new String("DIMASIK_RAIN");
   private static final String су西 = new String("Weather");
   private static final String суК = new String("Fog");
   private static final String су弟 = new String("RainRoof");
   private static final String суО = new String("RoofSampler");
   private static final String суВ = new String("dimasik/weather_rain_ground");
   private static final String суЬ = new String("weather_ground");
   private static final String суУ = new String("weather_ground");
   private static final String суб = new String("DIMASIK_RAIN");
   private static final String суС = new String("Weather");
   private static final String суд = new String("Fog");
   private static final String суИ = new String("RainRoof");
   private static final String су9 = new String("DepthSampler");
   private static final String сук = new String("RoofSampler");
   private static final String су3 = new String("dimasik/weather_ground");
   private static final String су衣 = new String("weather_ground");
   private static final String суХ = new String("weather_ground");
   private static final String су1 = new String("Weather");
   private static final String сун = new String("Fog");
   private static final String су_ = new String("DepthSampler");
   private static final String су0 = new String("dimasik/ambience_blizzard");
   private static final String суу = new String("hands_fullscreen");
   private static final String суI = new String("ambience_blizzard");
   private static final String суы = new String("Blizzard");
   private static final String суш = new String("DepthSampler");
   private static final String суц = new String("dimasik/ambience_shader_fog");
   private static final String сIЕ = new String("hands_fullscreen");
   private static final String сIЗ = new String("ambience_shader_fog");
   private static final String сIН = new String("ShaderFog");
   private static final String сIЩ = new String("DepthSampler");
   private static final String сIа = new String("dimasik/shader_mist_pulsar");
   private static final String сIс = new String("hands_fullscreen");
   private static final String сIх = new String("shader_mist_pulsar");
   private static final String сI必 = new String("ShaderMist");
   private static final String сIП = new String("DepthSampler");
   private static final String сIф = new String("dimasik/ambience_shader_sky_composite");
   private static final String сIл = new String("hands_fullscreen");
   private static final String сIД = new String("ambience_shader_sky_composite");
   private static final String сIШ = new String("Fog");
   private static final String сIР = new String("SkyTransform");
   private static final String сIз = new String("SkySampler");
   private static final String сIр = new String("DepthSampler");
   private static final String сIГ = new String("dimasik/ambience_world_color");
   private static final String сIт = new String("hands_fullscreen");
   private static final String сIА = new String("ambience_world_color");
   private static final String сIг = new String("WorldColor");
   private static final String сIЖ = new String("dimasik/ambience_lightning");
   private static final String сIЭ = new String("ambience_lightning");
   private static final String сIЙ = new String("ambience_lightning");
   private static final String сIФ = new String("Lightning");
   private static final String сIЮ = new String("dimasik/ambience_lightning_core");
   private static final String сIъ = new String("ambience_lightning");
   private static final String сIЛ = new String("ambience_lightning_core");
   private static final String сIO = new String("Lightning");
   private static final String сIТ = new String("dimasik/ambience_lightning_flash");
   private static final String сIЧ = new String("hands_fullscreen");
   private static final String сIв = new String("ambience_lightning_flash");
   private static final String сIж = new String("LightningFlash");
   private static final String сIщ = new String("DepthSampler");
   private static final String сI7 = new String("dimasik/weather_ground_composite");
   private static final String сIl = new String("hands_pass");
   private static final String сIо = new String("weather_ground_composite");
   private static final String сIЪ = new String("Sampler0");
   private static final String сIй = new String("dimasik/ambience_lightning_glow_mask");
   private static final String сIЯ = new String("hands_fullscreen");
   private static final String сIЦ = new String("ambience_lightning_glow_mask");
   private static final String сI4 = new String("InSampler");
   private static final String сIя = new String("dimasik/ambience_lightning_glow_blur");
   private static final String сI5 = new String("hands_fullscreen");
   private static final String сIэ = new String("ambience_lightning_glow_blur");
   private static final String сI2 = new String("LightningGlowBlur");
   private static final String сI6 = new String("InSampler");
   private static final String сI8 = new String("dimasik/ambience_lightning_glow_composite");
   private static final String сIю = new String("hands_fullscreen");
   private static final String сIм = new String("ambience_lightning_glow_composite");
   private static final String сIь = new String("LightningGlowComposite");
   private static final String сIи = new String("BloomSampler");
   private static final String сIч = new String("Туман");
   private static final int сIе = Integer.MIN_VALUE;
   private static final long сIМ = -1L;
   private static final String сIп = new String("Ничего не делать");
   private static final String сIЫ = new String("Очистить");
   private static final String сI诶 = new String("Переопределить");
   private static final String сIБ = new String("Конец тумана");
   private static final String сIО = new String("Начало тумана");
   private static final float сI西 = 0.1F;
   private static final float сIК = 1.5F;
   private static final float сI弟 = 0.1F;
   private static final String сIС = new String("Авто цвет под тему");
   private static final float сIВ = 0.5F;
   private static final float сIЬ = 0.1F;
   private static final float сIУ = 1.4F;
   private static final float сIб = 0.1F;
   private static final String сIд = new String("Цвет тумана");
   private static final String сIИ = new String("FogBlur");
   private static final String сI9 = new String("Сила FogBlur");
   private static final String сIХ = new String("Дальность FogBlur");
   private static final float сIк = 0.5F;
   private static final float сI3 = 3.0F;
   private static final float сI衣 = 0.1F;
   private static final String сIу = new String("Шейдер неба");
   private static final float сI1 = 64.0F;
   private static final float сIн = 55.0F;
   private static final float сI_ = 256.0F;
   private static final float сI0 = 8.0F;
   private static final String сII = new String("Ничего");
   private static final String сIы = new String("Аврора");
   private static final String сIш = new String("Аврора 2");
   private static final String сIц = new String("Грозовое небо");
   private static final String сыЕ = new String("Перламутр");
   private static final String сыЗ = new String("Облачный горизонт");
   private static final String сыН = new String("Световой разлом");
   private static final String сыЩ = new String("Интенсивность шейдера");
   private static final String сых = new String("Скорость шейдера");
   private static final float сыа = 1.5F;
   private static final float сыс = 0.05F;
   private static final String сыл = new String("Звёзды");
   private static final float сы必 = 0.1F;
   private static final float сыП = 5.0F;
   private static final float сыф = 0.05F;
   private static final String сыД = new String("Скорость неба");
   private static final String сыр = new String("Размер неба");
   private static final float сыШ = 0.1F;
   private static final float сыР = 5.0F;
   private static final float сыз = 0.1F;
   private static final String сыг = new String("Интенсивность неба");
   private static final float сыГ = 5.0F;
   private static final float сыт = 20.0F;
   private static final float сыА = 0.5F;
   private static final String сыЮ = new String("Прозрачность неба");
   private static final float сыЖ = 0.01F;
   private static final float сыЭ = 0.001F;
   private static final float сыЙ = 0.05F;
   private static final float сыФ = 0.001F;
   private static final String сыO = new String("Сила Авроры");
   private static final float сыъ = 0.3F;
   private static final float сыЛ = 0.05F;
   private static final String сыв = new String("Скорость Авроры");
   private static final float сыТ = 0.1F;
   private static final float сыЧ = 0.05F;
   private static final String сыl = new String("Масштаб Авроры");
   private static final float сыж = 0.1F;
   private static final float сыщ = 3.0F;
   private static final float сы7 = 0.1F;
   private static final String сыЦ = new String("Звёзды Авроры");
   private static final float сыо = 1.1F;
   private static final float сыЪ = 0.45F;
   private static final float сый = 3.0F;
   private static final float сыЯ = 0.05F;
   private static final String сы5 = new String("Цвет Авроры 1");
   private static final float сы4 = 0.75F;
   private static final float сыя = 0.05F;
   private static final String сы2 = new String("Цвет Авроры 2");
   private static final int сыэ = -8788225;
   private static final String сы8 = new String("Ванильное небо");
   private static final int сы6 = -34074;
   private static final String сыю = new String("Сила сияния");
   private static final String сые = new String("Мягкость сияния");
   private static final float сым = 1.5F;
   private static final float сыь = 3.0F;
   private static final float сыи = 0.05F;
   private static final String сып = new String("Покрытие сияния");
   private static final float сыМ = 0.4F;
   private static final float сыч = 0.01F;
   private static final String сы西 = new String("Скорость сияния");
   private static final float сыЫ = 0.5F;
   private static final float сы诶 = 0.67F;
   private static final float сыБ = 0.01F;
   private static final String сыО = new String("Качество сияния");
   private static final float сыК = 5.0F;
   private static final float сы弟 = 0.05F;
   private static final String сыВ = new String("1x");
   private static final String сыЬ = new String("2x");
   private static final String сыУ = new String("4x");
   private static final String сыб = new String("8x");
   private static final String сыС = new String("Цвет сияния 1");
   private static final String сыИ = new String("Цвет сияния 2");
   private static final int сыд = -14434190;
   private static final String сык = new String("Погода");
   private static final int сы9 = -8766209;
   private static final String сы3 = new String("Ничего не делать");
   private static final String сы衣 = new String("Очистить");
   private static final String сыХ = new String("Дождь");
   private static final String сы1 = new String("Снег");
   private static final String сын = new String("Пурга");
   private static final String сы_ = new String("Время");
   private static final String сы0 = new String("Обычное");
   private static final String сыу = new String("Утро");
   private static final String сыI = new String("День");
   private static final String сыы = new String("Вечер");
   private static final String сыш = new String("Закат");
   private static final String сыц = new String("Ночь");
   private static final String сшЕ = new String("Цикл");
   private static final String сшЗ = new String("Цвет мира");
   private static final String сшН = new String("Ничего");
   private static final String сшЩ = new String("Тема");
   private static final String сша = new String("Свой");
   private static final String сшс = new String("Оттенок мира");
   private static final String сшх = new String("Сила цвета мира");
   private static final String сшл = new String("Интенсивность погоды");
   private static final float сш必 = 0.08F;
   private static final float сшП = 0.25F;
   private static final float сшф = 0.01F;
   private static final String сшз = new String("Дальность погоды");
   private static final float сшД = 0.65F;
   private static final float сшШ = 0.1F;
   private static final float сшР = 0.05F;
   private static final String сшА = new String("Скорость падения");
   private static final float сшр = 32.0F;
   private static final float сшГ = 12.0F;
   private static final float сшт = 64.0F;
   private static final String сшЭ = new String("Размер частиц погоды");
   private static final float сшг = 0.25F;
   private static final float сшЖ = 0.05F;
   private static final String сшЮ = new String("Скорость ветра");
   private static final float сшЙ = 0.5F;
   private static final float сшФ = 0.05F;
   private static final String сшТ = new String("Направление ветра");
   private static final float сшъ = 1.5F;
   private static final float сшЛ = 12.0F;
   private static final float сшO = 0.1F;
   private static final String сшщ = new String("Эффекты погоды на земле");
   private static final float сшЧ = -180.0F;
   private static final float сшв = 180.0F;
   private static final float сшж = 5.0F;
   private static final String сш7 = new String("Время эффекта на земле");
   private static final String сшЯ = new String("Размер эффекта на земле");
   private static final float сшl = 0.6F;
   private static final float сшо = 0.15F;
   private static final float сшЪ = 1.5F;
   private static final float сшй = 0.05F;
   private static final String сшэ = new String("Цвет дождя");
   private static final float сшЦ = 0.45F;
   private static final float сш4 = 0.15F;
   private static final float сшя = 1.2F;
   private static final float сш5 = 0.05F;
   private static final String сш6 = new String("Цвет снега");
   private static final int сш2 = -4799020;
   private static final String сш8 = new String("Молнии");
   private static final String сшю = new String("Скорость появления");
   private static final String сше = new String("Количество молний");
   private static final float сшм = 0.25F;
   private static final float сшь = 4.0F;
   private static final float сши = 0.05F;
   private static final String сшч = new String("Звуки грома");
   private static final float сшМ = 6.0F;
   private static final String сшп = new String("Громкость грома");
   private static final String сшБ = new String("Объёмные облака");
   private static final float сшЫ = 0.5F;
   private static final float сш诶 = 0.05F;
   private static final String сш西 = new String("Количество облаков");
   private static final String сшЬ = new String("Скорость облаков");
   private static final float сшК = 55.0F;
   private static final float сш弟 = 10.0F;
   private static final float сшО = 100.0F;
   private static final float сшВ = 5.0F;
   private static final String сшС = new String("Качество облаков");
   private static final float сшУ = 5.0F;
   private static final float сшб = 0.1F;
   private static final String сшд = new String("Низкое");
   private static final String сшИ = new String("Среднее");
   private static final String сш9 = new String("Высокое");
   private static final String сшк = new String("Удалять Облака");
   private static final String сш3 = new String("Settings");
   private static final String сш衣 = new String("Settings");
   private static final String сшХ = new String("Туман");
   private static final String сш1 = new String("Glow");
   private static final String сшн = new String("Туман");
   private static final String сш_ = new String("Туман");
   private static final String сш0 = new String("Ничего не делать");
   private static final String сшу = new String("Покрытие облаками");
   private static final String сшI = new String("Покрытие облаками");
   private static final String сцЕ = new String("Шейдерное небо");
   private static final float сшы = 100.0F;
   private static final float сшш = 10.0F;
   private static final float сшц = 100.0F;
   private static final String сцЗ = new String("Шейдерное небо");
   private static final String сцН = new String("Пульсар");
   private static final String сцЩ = new String("Шейдер тумана");
   private static final String сца = new String("Шейдер тумана");
   private static final String сцс = new String("Ничего");
   private static final String сцх = new String("Очистить");
   private static final String сц必 = new String("Переопределить");
   private static final String сцП = new String("Ничего не делать");
   private static final String сцф = new String("Дождь");
   private static final String сцД = new String("Дождь");
   private static final float сцл = 0.4F;
   private static final String сцШ = new String("Снег");
   private static final String сцР = new String("Пурга");
   private static final String сцз = new String("Пурга");
   private static final String сцр = new String("Ничего не делать");
   private static final String сцг = new String("День");
   private static final long сцГ = 24000L;
   private static final long сцт = 24000L;
   private static final long сцА = 24000L;
   private static final String сцЖ = new String("Вечер");
   private static final String сцЭ = new String("Утро");
   private static final String сцЙ = new String("Закат");
   private static final String сцФ = new String("Ночь");
   private static final String сцТ = new String("День");
   private static final float сцЮ = 0.82F;
   private static final float сцъ = 0.74F;
   private static final float сцЛ = 0.46F;
   private static final long сцO = 24000L;
   private static final String сцЧ = new String("Вечер");
   private static final String сцв = new String("Утро");
   private static final String сцж = new String("Закат");
   private static final String сцщ = new String("Ночь");
   private static final String сця = new String("Утро");
   private static final int сц7 = -8869889;
   private static final int сцl = -5652225;
   private static final int сцо = -7690507;
   private static final int сцЪ = -12964779;
   private static final int сцй = -16447988;
   private static final int сцЯ = -16315626;
   private static final int сцЦ = -8869889;
   private static final long сц4 = 24000L;
   private static final String сц5 = new String("Вечер");
   private static final String сцэ = new String("Закат");
   private static final String сц2 = new String("Цикл");
   private static final String сць = new String("Ночь");
   private static final int сц6 = -1326004886;
   private static final int сц8 = 1727054458;
   private static final int сцю = -789142966;
   private static final long сцм = 24000L;
   private static final String сци = new String("Закат");
   private static final String сце = new String("Цикл");
   private static final String сцы = new String("Цикл");
   private static final float сцМ = 0.5F;
   private static final float сцч = 0.08F;
   private static final long сцп = 24000L;
   private static final float сцЫ = 0.42F;
   private static final float сц诶 = 0.42F;
   private static final float сцБ = 0.42F;
   private static final float сц西 = 0.5F;
   private static final long сцК = 1000L;
   private static final float сц弟 = 0.72F;
   private static final float сцО = 0.28F;
   private static final float сцВ = 1000.0F;
   private static final long сцЬ = 11000L;
   private static final long сцУ = 14000L;
   private static final long сцб = 11000L;
   private static final float сцС = 3000.0F;
   private static final long сцд = 22000L;
   private static final float сцИ = 0.45F;
   private static final float сц9 = 0.55F;
   private static final long сцк = 22000L;
   private static final float сц3 = 2000.0F;
   private static final long сц衣 = 12650L;
   private static final long сцХ = 1700L;
   private static final long сц1 = 23200L;
   private static final long сцн = 1700L;
   private static final float сц_ = 0.02F;
   private static final float сц0 = 180.0F;
   private static final int сцу = 16172394;
   private static final long сцI = 24000L;
   private static final String сцш = new String("Ничего не делать");
   private static final String хЕл = new String("Очистить");
   private static final float сцц = 1.0E7F;
   private static final float хЕЕ = 1.0E7F;
   private static final float хЕЗ = 16.0F;
   private static final float хЕН = 8.0F;
   private static final int хЕЩ = -16777216;
   private static final float хЕа = 0.1F;
   private static final float хЕс = 0.85F;
   private static final float хЕх = 0.38F;
   private static final float хЕ必 = 0.12F;
   private static final int хЕП = -3418914;
   private static final float хЕф = (float) (Math.PI / 180.0);
   private static final String хЕД = new String("Высокое");
   private static final String хЕШ = new String("Среднее");
   private static final String хЕъ = new String("Тема");
   private static final float хЕР = 100.0F;
   private static final float хЕз = 0.18F;
   private static final float хЕр = 8.0F;
   private static final float хЕГ = 0.24F;
   private static final float хЕт = 12.0F;
   private static final float хЕА = 64.0F;
   private static final float хЕг = 3.0F;
   private static final float хЕЖ = 16.0F;
   private static final float хЕЭ = 16.0F;
   private static final float хЕЙ = 0.25F;
   private static final float хЕФ = 0.2F;
   private static final long хЕЮ = -1L;
   private static final String хЕl = new String("WorldColor");
   private static final int хЕЛ = -16777216;
   private static final float хЕO = 0.2126F;
   private static final float хЕТ = 0.7152F;
   private static final float хЕЧ = 0.0722F;
   private static final float хЕв = 0.08F;
   private static final float хЕж = 0.32F;
   private static final float хЕщ = 0.32F;
   private static final float хЕ7 = 0.32F;
   private static final String хЕо = new String("Ничего");
   private static final String хЕ2 = new String("Fog");
   private static final long хЕЪ = 16L;
   private static final int хЕй = Integer.MIN_VALUE;
   private static final int хЕЯ = Integer.MIN_VALUE;
   private static final float хЕЦ = 0.25F;
   private static final float хЕ4 = 0.25F;
   private static final float хЕя = 0.25F;
   private static final double хЕ5 = 255.0;
   private static final float хЕэ = 1000.0F;
   private static final String хЕ6 = new String("SkyTransform");
   private static final String хЕ8 = new String("SkySampler");
   private static final String хЕю = new String("DepthSampler");
   private static final String хЕи = new String("DepthSampler");
   private static final float хЕм = 1000.0F;
   private static final float хЕь = 0.999999F;
   private static final String хЕе = new String("ShaderMist");
   private static final String хЕМ = new String("Ambience shader sky layer");
   private static final String хЕК = new String("Аврора");
   private static final long хЕч = 80L;
   private static final long хЕп = 240L;
   private static final long хЕЫ = 128L;
   private static final long хЕ诶 = -1L;
   private static final long хЕБ = 240000L;
   private static final float хЕ西 = 20.0F;
   private static final String хЕ弟 = new String("Грозовое небо");
   private static final String хЕО = new String("Облачный горизонт");
   private static final String хЕВ = new String("Световой разлом");
   private static final String хЕк = new String("DepthSampler");
   private static final int хЕЬ = -16777216;
   private static final int хЕУ = -16777216;
   private static final float хЕб = 0.5F;
   private static final long хЕС = 1000000L;
   private static final float хЕд = 1000.0F;
   private static final float хЕИ = 0.999999F;
   private static final float хЕ9 = 0.5222222F;
   private static final String хЕ3 = new String("ShaderFog");
   private static final String хЕ衣 = new String("Пурга");
   private static final String хЗх = new String("DepthSampler");
   private static final float хЕХ = 4.0F;
   private static final float хЕ1 = 3.5F;
   private static final float хЕн = 0.7F;
   private static final float хЕ_ = 2.2F;
   private static final float хЕ0 = 0.23F;
   private static final float хЕу = 1.7F;
   private static final float хЕI = 3.0F;
   private static final float хЕы = 0.11F;
   private static final float хЕш = 14.0F;
   private static final float хЕц = 12.0F;
   private static final float хЗЕ = 0.55F;
   private static final float хЗЗ = 1.25F;
   private static final double хЗН = 4096.0;
   private static final double хЗЩ = 4096.0;
   private static final double хЗа = 4096.0;
   private static final double хЗс = 4096.0;
   private static final String хЗ必 = new String("Blizzard");
   private static final String хЗЭ = new String("DepthSampler");
   private static final float хЗП = 2.0E9F;
   private static final float хЗф = 0.52F;
   private static final float хЗл = 0.001F;
   private static final int хЗД = -16777216;
   private static final float хЗШ = 0.28F;
   private static final float хЗР = 0.72F;
   private static final float хЗз = 0.34F;
   private static final float хЗр = 3.8F;
   private static final float хЗГ = 4.6F;
   private static final float хЗт = 0.105F;
   private static final float хЗА = 0.034F;
   private static final float хЗг = 0.27F;
   private static final long хЗЖ = 48L;
   private static final String хЗЙ = new String("LightningFlash");
   private static final String хЗТ = new String("Ambience lightning glow");
   private static final float хЗФ = 1.0E-4F;
   private static final float хЗЮ = 0.5F;
   private static final float хЗъ = 0.5F;
   private static final float хЗЛ = 0.5F;
   private static final float хЗO = 0.5F;
   private static final String хЗв = new String("InSampler");
   private static final float хЗЧ = 0.001F;
   private static final String хЗж = new String("BloomSampler");
   private static final String хЗщ = new String("LightningGlowComposite");
   private static final String хЗ7 = new String("InSampler");
   private static final String хЗl = new String("LightningGlowBlur");
   private static final String хЗя = new String("Ambience lightning glow horizontal");
   private static final float хЗо = 12.0F;
   private static final float хЗЪ = 10.0F;
   private static final float хЗй = 12.0F;
   private static final float хЗЯ = 10.0F;
   private static final int хЗЦ = -16777216;
   private static final int хЗ4 = -16777216;
   private static final String хЗ5 = new String("Ambience lightning glow vertical");
   private static final String хЗ诶 = new String("Lightning");
   private static final long хЗэ = 32L;
   private static final long хЗ2 = 32L;
   private static final long хЗ6 = 48L;
   private static final double хЗ8 = 1.0E-8;
   private static final double хЗю = 0.5;
   private static final double хЗм = 1.0E-8;
   private static final double хЗь = 1.0E-8;
   private static final double хЗи = 2.0;
   private static final float хЗе = 0.1F;
   private static final float хЗМ = 1.35F;
   private static final float хЗч = 1.5F;
   private static final float хЗп = -1.0F;
   private static final float хЗЫ = -1.0F;
   private static final String хНO = new String("Дождь");
   private static final long хЗБ = 131072L;
   private static final long хЗ西 = 144L;
   private static final double хЗК = 343.0;
   private static final double хЗ弟 = 20.0;
   private static final double хЗО = -1.7278759594743864;
   private static final double хЗВ = 1.7278759594743864;
   private static final double хЗЬ = 52.0;
   private static final double хЗУ = 96.0;
   private static final double хЗб = 6.0;
   private static final double хЗС = 58.0;
   private static final double хЗд = 92.0;
   private static final double хЗИ = 36.0;
   private static final double хЗ9 = -8.0;
   private static final double хЗк = 8.0;
   private static final double хЗ3 = -8.0;
   private static final double хЗ衣 = 8.0;
   private static final double хЗХ = 0.5;
   private static final double хЗ1 = 8.5;
   private static final double хЗн = 8.5;
   private static final double хЗ_ = 0.5;
   private static final float хЗ0 = 0.68F;
   private static final double хЗу = Math.PI * 2;
   private static final float хЗI = 0.7F;
   private static final double хЗы = 1.35;
   private static final double хЗш = 0.34;
   private static final double хЗц = -0.65;
   private static final double хНЕ = 0.65;
   private static final double хНЗ = 1.7;
   private static final double хНН = 3.5;
   private static final double хНЩ = -0.65;
   private static final double хНа = 0.65;
   private static final float хНс = 0.18F;
   private static final double хНх = 0.5;
   private static final double хН必 = 2.0;
   private static final double хНП = 0.57;
   private static final double хНф = 0.57;
   private static final double хНл = 0.82;
   private static final double хНД = 1.18;
   private static final float хНШ = 0.25F;
   private static final float хНР = 0.25F;
   private static final double хНз = 1.0E9;
   private static final float хНр = 0.045F;
   private static final float хНГ = 0.045F;
   private static final float хНт = 0.095F;
   private static final float хНА = 0.165F;
   private static final float хНг = 0.095F;
   private static final float хНЖ = 0.07F;
   private static final float хНЭ = 0.58F;
   private static final float хНЙ = 0.52F;
   private static final float хНФ = 0.165F;
   private static final float хНЮ = 0.355F;
   private static final float хНъ = 0.58F;
   private static final float хНЛ = 3.0F;
   private static final String хНТ = new String("Снег");
   private static final String хНу = new String("Дождь");
   private static final float хНЧ = 1.0E9F;
   private static final float хНв = 0.05F;
   private static final float хНж = 4.0F;
   private static final float хНщ = 3.5F;
   private static final float хН7 = 0.7F;
   private static final float хНl = 2.2F;
   private static final float хНо = 0.23F;
   private static final float хНЪ = 1.7F;
   private static final float хНй = 3.0F;
   private static final float хНЯ = 0.11F;
   private static final float хНЦ = 14.0F;
   private static final float хН4 = 0.85F;
   private static final float хНя = 0.15F;
   private static final float хН5 = 0.47F;
   private static final float хНэ = -10.0F;
   private static final float хН2 = -4.5F;
   private static final float хН6 = 0.01F;
   private static final float хН8 = 0.5F;
   private static final float хНю = 1.0E-4F;
   private static final float хНм = (float) (Math.PI / 180.0);
   private static final float хНь = 0.12F;
   private static final float хНи = 0.34F;
   private static final float хНе = 0.24F;
   private static final float хНМ = 0.68F;
   private static final float хНч = 10.0F;
   private static final float хНп = 4.5F;
   private static final float хНЫ = 1.8F;
   private static final float хН诶 = 0.001F;
   private static final float хНБ = 1.1F;
   private static final float хН西 = 20.0F;
   private static final float хНК = 48.0F;
   private static final float хН弟 = 64.0F;
   private static final float хНО = 0.5F;
   private static final double хНВ = 32.0;
   private static final double хНЬ = 32.0;
   private static final double хНУ = 4096.0;
   private static final double хНб = 4096.0;
   private static final float хНС = 0.85F;
   private static final float хНд = 2.6F;
   private static final float хНИ = 1.25F;
   private static final double хН9 = 4096.0;
   private static final float хНк = 0.12F;
   private static final float хН3 = 0.88F;
   private static final float хН衣 = 8192.0F;
   private static final double хНХ = 4096.0;
   private static final double хН1 = 4096.0;
   private static final double хНн = 4096.0;
   private static final float хН_ = 0.38F;
   private static final float хН0 = 0.39999998F;
   private static final String хНI = new String("Weather");
   private static final String хНы = new String("Fog");
   private static final String хНш = new String("Дождь");
   private static final String хНц = new String("DepthSampler");
   private static final String хЩЕ = new String("Weather");
   private static final String хЩЗ = new String("Fog");
   private static final String хЩН = new String("Sampler0");
   private static final String хЩа = new String("Ambience weather ground layer");
   private static final long хЩЩ = 400L;
   private static final String хЩс = new String("Ничего");
   private static final String хЩх = new String("Origin");
   private static final String хЩ必 = new String("Источник");
   private static final String хЩП = new String("Nebula");
   private static final String хЩф = new String("Небула");
   private static final String хЩл = new String("Галактика");
   private static final String хЩД = new String("Закат");
   private static final String хЩШ = new String("Сок");
   private static final String хЩР = new String("Грозовое небо");
   private static final String хЩз = new String("Туманность");
   private static final String хЩр = new String("Лунная ночь");
   private static final String хЩГ = new String("Ничего");
   private static final String хЩт = new String("Аврора");
   private static final String хЩА = new String("Аврора 2");
   private static final String хЩг = new String("Грозовое небо");
   private static final String хЩЖ = new String("Перламутр");
   private static final String хЩЭ = new String("Облачный горизонт");
   private static final String хЩЙ = new String("Световой разлом");
   private static final String хЩФ = new String("Сок");
   private static final String хЩЮ = new String("Грозовое небо");
   private static final String хЩъ = new String("Ничего");
   private static final String хЩЛ = new String("Перламутр");
   private static final String хЩO = new String("Облачный горизонт");
   private static final String хЩТ = new String("Световой разлом");
   private static final String хЩЧ = new String("Аврора 2");
   private static final String хЩв = new String("2x");
   private static final String хЩж = new String("4x");
   private static final String хЩщ = new String("8x");
   private static final String хЩ4 = new String("Ambience shared fullscreen quad");
   private static final float хЩ7 = 1.0E-4F;
   private static final float хЩl = 70.0F;
   private static final double хЩо = 2.0;
   private static final float хЩЪ = -1.0F;
   private static final float хЩй = -1.0F;
   private static final float хЩЯ = -1.0F;
   private static final float хЩЦ = -1.0F;
   private static final String хЩя = new String("Ambience custom weather uniforms");
   private static final String хЩ5 = new String("Ambience custom weather ground composite");
   private static final String хЩэ = new String("Ambience custom weather ground effects");
   private static final String хЩ2 = new String("Ambience custom weather particles");
   private static final String хЩ6 = new String("Ambience lightning");
   private static final String хЩ8 = new String("Ambience lightning glow composite uniforms");
   private static final String хЩю = new String("Ambience lightning vertical glow uniforms");
   private static final String хЩм = new String("Ambience lightning horizontal glow uniforms");
   private static final String хЩь = new String("Ambience lightning dual glow blur");
   private static final String хЩи = new String("Ambience lightning glow composite");
   private static final String хЩе = new String("Ambience lightning glow mask");
   private static final String хЩМ = new String("Ambience lightning flash");
   private static final String хЩч = new String("Ambience lightning flash uniforms");
   private static final String хЩп = new String("Ambience blizzard overlay");
   private static final String хЩЫ = new String("Ambience blizzard overlay uniforms");
   private static final String хЩ诶 = new String("Ambience procedural sky");
   private static final String хЩБ = new String("Ambience sky fog transforms");
   private static final String хЩ西 = new String("Ambience procedural sky uniforms");
   private static final String хЩК = new String("Ambience shader sky uniforms");
   private static final String хЩ弟 = new String("Ambience shader sky");
   private static final String хЩО = new String("Ambience shader sky composite");
   private static final String хЩВ = new String("Ambience world color uniforms");
   private static final String хЩЬ = new String("Ambience world color");
   private static final String хЩУ = new String("Снег");
   private static final String хЩб = new String("Пурга");
   private static final String хЩС = new String("Дождь");
   private static final String хЩд = new String("Ничего");
   private static final String хЩИ = new String("Свой");
   private static final String хЩ9 = new String("Переопределить");
   private static final String хЩк = new String("Переопределить");
   private static final String хЩ3 = new String("Переопределить");
   private static final BlendFunction field_417__BlendFunction_iqyvbb = new BlendFunction(
      BlendFactor.DST_COLOR, BlendFactor.SRC_COLOR, BlendFactor.ZERO, BlendFactor.ONE
   );

   private void ЛФ() {
      if (this.field_417__GpuBuffer_wss5np != null) {
         this.field_417__GpuBuffer_wss5np.close();
         this.field_417__GpuBuffer_wss5np = null;
      }

      this.ЕЮ = Integer.MIN_VALUE;
      this.ЕС = Float.NaN;
   }

   private static float а(long var0, long var2, long var4) {
      long var6 = Math.abs(var0 - var2);
      var6 = Math.min(var6, 24000L - var6);
      return var6 >= var4 ? 0.0F : 1.0F - (float)var6 / (float)var4;
   }

   private int method_420__int() {
      String var1 = this.worldTimeSetting.getSelectedOption().getName();

      return switch (var1) {
         case "День" -> -8869889;
         case "Вечер" -> -5652225;
         case "Утро" -> -7690507;
         case "Закат" -> -12964779;
         case "Ночь" -> -16447988;
         default -> ColorUtils.lerpRgba(-16315626, -8869889, Т(Math.floorMod(this.worldTimeSetting.getWorldTime(this.б), 24000L)));
      };
   }

   private void а(RenderTarget var1, GpuBuffer var2, GpuBufferSlice var3, CommandEncoder var4) {
      TextureTarget var5 = this.Т(Math.max(1, (var1.width + 2 - 1) / 2), Math.max(1, (var1.height + 2 - 1) / 2));
      RenderPass var6 = var4.createRenderPass(() -> хЩэ, var5.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

      try {
         boolean var7 = this.weatherSetting.is(хНш);
         var6.setPipeline(var7 ? this.field_41f__RenderPipeline_1e5847u : this.field_444__RenderPipeline_1e5847u);
         if (var7) {
            this.rainRoofHeightmap.bind(var6);
         }

         var6.bindTexture(хНц, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var6.setUniform(хЩЕ, var2);
         var6.setUniform(хЩЗ, var3);
         this.а(var6, 1);
      } catch (Throwable var12) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var10) {
               var12.addSuppressed(var10);
            }
         }

         throw var12;
      }

      if (var6 != null) {
         var6.close();
      }

      var6 = var4.createRenderPass(() -> хЩ5, var1.getColorTextureView(), Optional.empty());

      try {
         var6.setPipeline(this.field_410__RenderPipeline_1e5847u);
         var6.bindTexture(хЩН, var5.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         this.а(var6);
      } catch (Throwable var11) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var11.addSuppressed(var9);
            }
         }

         throw var11;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private void Лн() {
      if (this.field_441__GpuBuffer_wss5np != null && !this.field_441__GpuBuffer_wss5np.isClosed()) {
         this.field_441__GpuBuffer_wss5np.close();
      }

      this.field_441__GpuBuffer_wss5np = null;
   }

   private void а(RenderTarget var1, CommandEncoder var2, int var3, int var4, float var5, RenderPipeline var6) {
      float var7 = (float)(System.currentTimeMillis() - this.field_41e__long) / 1000.0F;
      Vector4f var8 = ColorUtils.normalizedArgb(ThemeEditor.Я(ThemeColorRole.MAIN));
      float var9 = (float)Math.toRadians((double)(-MC.gameRenderer.mainCamera().yRot()));
      float var10 = (float)Math.toRadians((double)MC.gameRenderer.mainCamera().xRot());
      float var11 = var5;
      MemoryStack var12 = MemoryStack.stackPush();

      try {
         ByteBuffer var13 = Std140Builder.onStack(var12, 80)
            .putVec4((float)var3, (float)var4, var7, var11)
            .putVec4(var8.x, var8.y, var8.z, this.skyOpacitySetting.getValue())
            .putVec4(this.skySpeedSetting.getValue(), this.skySizeSetting.getValue(), this.skyIntensitySetting.getValue(), 0.0F)
            .putVec4(var9, var10, 0.0F, 0.0F)
            .putVec4(0.0F, 0.999999F, 1.0F, 0.0F)
            .get();
         var2.writeToBuffer(this.field_429__GpuBuffer_wss5np.slice(), var13);
         RenderPass var14 = var2.createRenderPass(() -> хЩ弟, this.field_429__TextureTarget_1m9mgy2.getColorTextureView(), Optional.empty());

         try {
            var14.setPipeline(var6);
            var14.bindTexture(хЕи, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var14.setUniform(хЕе, this.field_429__GpuBuffer_wss5np);
            var14.draw(3, 1, 0, 0);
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
   }

   private void 弟(int var1, int var2) {
      if (this.field_445__TextureTarget_1m9mgy2 == null || this.field_5fc5__TextureTarget_1m9mgy2 == null) {
         this.field_445__TextureTarget_1m9mgy2 = new TextureTarget(хЗя, var1, var2, false, GpuFormat.RGBA8_UNORM);
         this.field_5fc5__TextureTarget_1m9mgy2 = new TextureTarget(хЗ5, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.field_445__TextureTarget_1m9mgy2.width != var1 || this.field_445__TextureTarget_1m9mgy2.height != var2) {
         this.field_445__TextureTarget_1m9mgy2.resize(var1, var2);
         this.field_5fc5__TextureTarget_1m9mgy2.resize(var1, var2);
      }
   }

   private GpuBuffer method_430__GpuBuffer_wss5np() {
      if (this.field_441__GpuBuffer_wss5np == null || this.field_441__GpuBuffer_wss5np.isClosed()) {
         this.field_441__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩя, 136, 400L);
      }

      return this.field_441__GpuBuffer_wss5np;
   }

   private void Л_() {
      if (this.field_5fc5__GpuBuffer_wss5np == null || this.field_5fc5__GpuBuffer_wss5np.isClosed()) {
         this.field_5fc5__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩм, 136, 32L);
      }

      if (this.field_41f__GpuBuffer_wss5np == null || this.field_41f__GpuBuffer_wss5np.isClosed()) {
         this.field_41f__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩю, 136, 32L);
      }

      if (this.field_444__GpuBuffer_wss5np == null || this.field_444__GpuBuffer_wss5np.isClosed()) {
         this.field_444__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩ8, 136, 48L);
      }
   }

   private int О() {
      String var1 = this.worldTimeSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Утро" -> -1326004886;
         case "Вечер" -> 1727054458;
         case "Закат" -> -789142966;
         case "Цикл" -> method_430__int(Math.floorMod(this.worldTimeSetting.getWorldTime(this.б), 24000L));
         default -> 0;
      };
   }

   private void ЛЯ() {
      this.ЕЛ = -1;
      this.field_5fc5__Vec3_1tpvibv = null;
      if (this.field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d != null) {
         this.field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d.finish();
         MC.getSoundManager().stop(this.field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d);
         this.field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d = null;
      }
   }

   public void а(Matrix4f var1, Matrix4f var2, GpuBufferSlice var3) {
      this.Т(var1, var2, var3);
   }

   private float у() {
      String var1 = this.worldTimeSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Ночь" -> 0.5F;
         case "Закат" -> 0.08F;
         case "Цикл" -> {
            float var3 = Т(Math.floorMod(this.worldTimeSetting.getWorldTime(this.б), 24000L));
            yield var3 >= 0.42F ? 0.0F : (0.42F - var3) / 0.42F * 0.5F;
         }
         default -> 0.0F;
      };
   }

   private void Л诶() {
      if (this.field_445__GpuBuffer_wss5np != null && !this.field_445__GpuBuffer_wss5np.isClosed()) {
         this.field_445__GpuBuffer_wss5np.close();
      }

      this.field_445__GpuBuffer_wss5np = null;
      this.Еъ = 0;
   }

   private int а(int var1, ThemeColorRole var2) {
      return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(var2) : var1;
   }

   private static int method_430__int(long var0) {
      float var2 = Math.max(а(var0, 12650L, 1700L), а(var0, 23200L, 1700L));
      if (var2 <= 0.02F) {
         return 0;
      } else {
         int var3 = Math.round(Math.clamp(var2, 0.0F, 1.0F) * 180.0F);
         return var3 << 24 | 16172394;
      }
   }

   private boolean method_41b_422__boolean() {
      return this.weatherSetting.is(сцД) || this.weatherSetting.is(сцШ) || this.weatherSetting.is(сцР);
   }

   public AmbienceModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.field_445__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(суь)
         .withVertexShader(ResourceIdentifiers.core(суи))
         .withFragmentShader(ResourceIdentifiers.core(суе))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(суМ, UniformType.UNIFORM_BUFFER)
         .withUniform(суч, UniformType.UNIFORM_BUFFER)
         .build();
      this.field_5fc5__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(суп)
         .withVertexShader(ResourceIdentifiers.core(суЫ))
         .withFragmentShader(ResourceIdentifiers.core(су诶))
         .withShaderDefine(суБ)
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(су西, UniformType.UNIFORM_BUFFER)
         .withUniform(суК, UniformType.UNIFORM_BUFFER)
         .withUniform(су弟, UniformType.UNIFORM_BUFFER)
         .withSampler(суО)
         .build();
      this.field_41f__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(суВ)
         .withVertexShader(ResourceIdentifiers.core(суЬ))
         .withFragmentShader(ResourceIdentifiers.core(суУ))
         .withShaderDefine(суб)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(суС, UniformType.UNIFORM_BUFFER)
         .withUniform(суд, UniformType.UNIFORM_BUFFER)
         .withUniform(суИ, UniformType.UNIFORM_BUFFER)
         .withSampler(су9)
         .withSampler(сук)
         .build();
      this.field_444__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(су3)
         .withVertexShader(ResourceIdentifiers.core(су衣))
         .withFragmentShader(ResourceIdentifiers.core(суХ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withUniform(су1, UniformType.UNIFORM_BUFFER)
         .withUniform(сун, UniformType.UNIFORM_BUFFER)
         .withSampler(су_)
         .build();
      this.field_43b__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(су0)
         .withVertexShader(ResourceIdentifiers.core(суу))
         .withFragmentShader(ResourceIdentifiers.core(суI))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(суы, UniformType.UNIFORM_BUFFER)
         .withSampler(суш)
         .build();
      this.field_414__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(суц)
         .withVertexShader(ResourceIdentifiers.core(сIЕ))
         .withFragmentShader(ResourceIdentifiers.core(сIЗ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(сIН, UniformType.UNIFORM_BUFFER)
         .withSampler(сIЩ)
         .build();
      this.field_428__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сIа)
         .withVertexShader(ResourceIdentifiers.core(сIс))
         .withFragmentShader(ResourceIdentifiers.core(сIх))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(сI必, UniformType.UNIFORM_BUFFER)
         .withSampler(сIП)
         .build();
      this.field_420__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сIф)
         .withVertexShader(ResourceIdentifiers.core(сIл))
         .withFragmentShader(ResourceIdentifiers.core(сIД))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(сIШ, UniformType.UNIFORM_BUFFER)
         .withUniform(сIР, UniformType.UNIFORM_BUFFER)
         .withSampler(сIз)
         .withSampler(сIр)
         .build();
      this.field_437__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сIГ)
         .withVertexShader(ResourceIdentifiers.core(сIт))
         .withFragmentShader(ResourceIdentifiers.core(сIА))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(field_417__BlendFunction_iqyvbb)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(сIг, UniformType.UNIFORM_BUFFER)
         .build();
      this.field_440__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сIЖ)
         .withVertexShader(ResourceIdentifiers.core(сIЭ))
         .withFragmentShader(ResourceIdentifiers.core(сIЙ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX, PrimitiveTopology.QUADS)
         .withUniform(сIФ, UniformType.UNIFORM_BUFFER)
         .build();
      this.field_413__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сIЮ)
         .withVertexShader(ResourceIdentifiers.core(сIъ))
         .withFragmentShader(ResourceIdentifiers.core(сIЛ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX, PrimitiveTopology.QUADS)
         .withUniform(сIO, UniformType.UNIFORM_BUFFER)
         .build();
      this.field_442__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сIТ)
         .withVertexShader(ResourceIdentifiers.core(сIЧ))
         .withFragmentShader(ResourceIdentifiers.core(сIв))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(сIж, UniformType.UNIFORM_BUFFER)
         .withSampler(сIщ)
         .build();
      this.field_410__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сI7)
         .withVertexShader(ResourceIdentifiers.core(сIl))
         .withFragmentShader(ResourceIdentifiers.core(сIо))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.QUADS)
         .withSampler(сIЪ)
         .build();
      this.field_433__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сIй)
         .withVertexShader(ResourceIdentifiers.core(сIЯ))
         .withFragmentShader(ResourceIdentifiers.core(сIЦ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withSampler(сI4)
         .build();
      this.field_416__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сIя)
         .withVertexShader(ResourceIdentifiers.core(сI5))
         .withFragmentShader(ResourceIdentifiers.core(сIэ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(сI2, UniformType.UNIFORM_BUFFER)
         .withSampler(сI6)
         .build();
      this.field_42d__RenderPipeline_1e5847u = RenderPipelineBuilder.create()
         .withLocation(сI8)
         .withVertexShader(ResourceIdentifiers.core(сIю))
         .withFragmentShader(ResourceIdentifiers.core(сIм))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(сIь, UniformType.UNIFORM_BUFFER)
         .withSampler(сIи)
         .build();
      this.ЕЮ = Integer.MIN_VALUE;
      this.ЕС = Float.NaN;
      this.field_41e__long = -1L;
      this.field_417__GpuBuffer_wss5npArray1 = new GpuBuffer[3];
      this.field_417__longArray1 = new long[3];
      this.field_41d__GpuBuffer_wss5npArray1 = new GpuBuffer[3];
      this.field_413__List_1wvunsu = new ArrayList<>();
      this.field_429__Matrix4f_1s5ad83 = new Matrix4f();
      this.field_430__Matrix4f_1s5ad83 = new Matrix4f();
      this.field_441__Matrix4f_1s5ad83 = new Matrix4f();
      this.field_445__Matrix4f_1s5ad83 = new Matrix4f();
      this.ЕЛ = -1;
      this.fogSetting = new ModeSetting(сIч, new SettingOption(сIп), new SettingOption(сIЫ), new SettingOption(сI诶));
      this.fogEndSetting = new SliderSetting(сIБ, 1.0F, 0.1F, 1.5F).withStep(0.1F).visibleWhen(() -> this.fogSetting.is(хЩ3));
      this.fogStartSetting = new SliderSetting(сIО, 0.5F, 0.1F, 1.4F).withStep(0.1F).visibleWhen(() -> this.fogSetting.is(хЩк)).maximumFrom(this.fogEndSetting);
      this.useThemeColorSetting = new BooleanSetting(сIС, true);
      this.fogColorSetting = new ColorSetting(сIд, false, -1).visibleWhen(() -> this.fogSetting.is(хЩ9));
      this.fogBlurSetting = new BooleanSetting(сIИ, true);
      this.fogBlurStrengthSetting = new SliderSetting(сI9, 1.0F, 0.5F, 3.0F).withStep(0.1F).visibleWhen(this.fogBlurSetting::getValue);
      this.fogBlurDistanceSetting = new SliderSetting(сIХ, 64.0F, 55.0F, 256.0F).withStep(8.0F).visibleWhen(this.fogBlurSetting::getValue);
      this.skyShaderSetting = new ModeSetting(
         сIу,
         new SettingOption(сII),
         new SettingOption(сIы),
         new SettingOption(сIш),
         new SettingOption(сIц),
         new SettingOption(сыЕ),
         new SettingOption(сыЗ),
         new SettingOption(сыН)
      );
      this.shaderIntensitySetting = new SliderSetting(сыЩ, 1.0F, 0.0F, 1.5F).withStep(0.05F).visibleWhen(this::method_41b_41d__boolean);
      this.shaderSpeedSetting = new SliderSetting(сых, 0.1F, 0.0F, 5.0F).withStep(0.05F).visibleWhen(this::method_41b_41d__boolean);
      this.starsSetting = new BooleanSetting(сыл, false).visibleWhen(this::method_41b_436__boolean);
      this.skySpeedSetting = new SliderSetting(сыД, 1.0F, 0.1F, 5.0F).withStep(0.1F).visibleWhen(this::method_41b_447__boolean);
      this.skySizeSetting = new SliderSetting(сыр, 5.0F, 1.0F, 20.0F).withStep(0.5F).visibleWhen(this::method_41b_447__boolean);
      this.skyIntensitySetting = new SliderSetting(сыг, 0.01F, 0.001F, 0.05F).withStep(0.001F).visibleWhen(this::method_41b_447__boolean);
      this.skyOpacitySetting = new SliderSetting(сыЮ, 1.0F, 0.3F, 1.0F).withStep(0.05F).visibleWhen(this::method_41b_447__boolean);
      this.auroraStrengthSetting = new SliderSetting(сыO, 1.0F, 0.1F, 1.0F).withStep(0.05F).visibleWhen(this::method_41b_35__boolean);
      this.auroraSpeedSetting = new SliderSetting(сыв, 1.0F, 0.1F, 3.0F).withStep(0.1F).visibleWhen(this::method_41b_35__boolean);
      this.auroraScaleSetting = new SliderSetting(сыl, 1.1F, 0.45F, 3.0F).withStep(0.05F).visibleWhen(this::method_41b_35__boolean);
      this.auroraStarsSetting = new SliderSetting(сыЦ, 0.75F, 0.0F, 1.0F).withStep(0.05F).visibleWhen(this::method_41b_35__boolean);
      this.auroraColorSetting = new ColorSetting(сы5, false, -8788225)
         .visibleWhen(() -> this.method_41b_35__boolean() && !this.useThemeColorSetting.getValue());
      this.secondaryAuroraColorSetting = new ColorSetting(сы2, false, -34074)
         .visibleWhen(() -> this.method_41b_35__boolean() && !this.useThemeColorSetting.getValue());
      this.vanillaSkySetting = new BooleanSetting(сы8, false).visibleWhen(this::method_41b_35__boolean);
      this.radianceStrengthSetting = new SliderSetting(сыю, 1.5F, 0.0F, 3.0F).withStep(0.05F).visibleWhen(this::method_41b_5f1f__boolean);
      this.radianceSoftnessSetting = new SliderSetting(сые, 0.4F, 0.0F, 1.0F).withStep(0.01F).visibleWhen(this::method_41b_5f1f__boolean);
      this.radianceCoverageSetting = new SliderSetting(сып, 0.5F, 0.0F, 0.67F).withStep(0.01F).visibleWhen(this::method_41b_5f1f__boolean);
      this.radianceSpeedSetting = new SliderSetting(сы西, 1.0F, 0.0F, 5.0F).withStep(0.05F).visibleWhen(this::method_41b_5f1f__boolean);
      this.radianceQualitySetting = new ModeSetting(сыО, new SettingOption(сыВ), new SettingOption(сыЬ), new SettingOption(сыУ), new SettingOption(сыб))
         .visibleWhen(this::method_41b_5f1f__boolean);
      this.primaryRadianceColorSetting = new ColorSetting(сыС, false, -14434190)
         .visibleWhen(() -> this.method_41b_5f1f__boolean() && !this.useThemeColorSetting.getValue());
      this.secondaryRadianceColorSetting = new ColorSetting(сыИ, false, -8766209)
         .visibleWhen(() -> this.method_41b_5f1f__boolean() && !this.useThemeColorSetting.getValue());
      this.weatherSetting = new ModeSetting(
         сык, new SettingOption(сы3), new SettingOption(сы衣), new SettingOption(сыХ), new SettingOption(сы1), new SettingOption(сын)
      );
      this.worldTimeSetting = new WorldTimeSetting(
         сы_,
         new SettingOption(сы0),
         new SettingOption(сыу),
         new SettingOption(сыI),
         new SettingOption(сыы),
         new SettingOption(сыш),
         new SettingOption(сыц),
         new SettingOption(сшЕ)
      );
      this.worldColorSetting = new ModeSetting(сшЗ, new SettingOption(сшН), new SettingOption(сшЩ), new SettingOption(сша));
      this.worldTintSetting = new ColorSetting(сшс, false, -1).visibleWhen(() -> this.worldColorSetting.is(хЩИ));
      this.worldColorStrengthSetting = new SliderSetting(сшх, 0.08F, 0.0F, 0.25F).withStep(0.01F).visibleWhen(() -> !this.worldColorSetting.is(хЩд));
      this.weatherIntensitySetting = new SliderSetting(сшл, 0.65F, 0.1F, 1.0F).withStep(0.05F).visibleWhen(this::method_41b_422__boolean);
      this.weatherDistanceSetting = new SliderSetting(сшз, 32.0F, 12.0F, 64.0F).withStep(1.0F).visibleWhen(this::method_41b_422__boolean);
      this.fallSpeedSetting = new SliderSetting(сшА, 1.0F, 0.25F, 2.0F).withStep(0.05F).visibleWhen(this::method_41b_422__boolean);
      this.weatherParticleSizeSetting = new SliderSetting(сшЭ, 1.0F, 0.5F, 2.0F).withStep(0.05F).visibleWhen(this::method_41b_422__boolean);
      this.windSpeedSetting = new SliderSetting(сшЮ, 1.5F, 0.0F, 12.0F).withStep(0.1F).visibleWhen(this::method_41b_422__boolean);
      this.windDirectionSetting = new SliderSetting(сшТ, 0.0F, -180.0F, 180.0F).withStep(5.0F).visibleWhen(this::method_41b_422__boolean);
      this.groundWeatherEffectsSetting = new BooleanSetting(сшщ, true).visibleWhen(this::method_41b_422__boolean);
      this.groundEffectLifetimeSetting = new SliderSetting(сш7, 0.6F, 0.15F, 1.5F)
         .withStep(0.05F)
         .visibleWhen(() -> this.method_41b_422__boolean() && this.groundWeatherEffectsSetting.getValue());
      this.groundEffectSizeSetting = new SliderSetting(сшЯ, 0.45F, 0.15F, 1.2F)
         .withStep(0.05F)
         .visibleWhen(() -> this.method_41b_422__boolean() && this.groundWeatherEffectsSetting.getValue());
      this.rainColorSetting = new ColorSetting(сшэ, false, -4799020).visibleWhen(() -> this.weatherSetting.is(хЩС) && !this.useThemeColorSetting.getValue());
      this.snowColorSetting = new ColorSetting(сш6, false, -1)
         .visibleWhen(() -> (this.weatherSetting.is(хЩУ) || this.weatherSetting.is(хЩб)) && !this.useThemeColorSetting.getValue());
      this.lightningSetting = new BooleanSetting(сш8, true);
      this.spawnRateSetting = new SliderSetting(сшю, 1.0F, 0.25F, 4.0F).withStep(0.05F).visibleWhen(this.lightningSetting::getValue);
      this.lightningCountSetting = new SliderSetting(сше, 1.0F, 1.0F, 6.0F).withStep(1.0F).visibleWhen(this.lightningSetting::getValue);
      this.thunderSoundsSetting = new BooleanSetting(сшч, false).visibleWhen(this.lightningSetting::getValue);
      this.thunderVolumeSetting = new SliderSetting(сшп, 0.5F, 0.0F, 1.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.lightningSetting.getValue() && this.thunderSoundsSetting.getValue());
      this.volumetricCloudsSetting = new BooleanSetting(сшБ, false);
      this.cloudCountSetting = new SliderSetting(сш西, 55.0F, 10.0F, 100.0F).withStep(5.0F).visibleWhen(this.volumetricCloudsSetting::getValue);
      this.cloudSpeedSetting = new SliderSetting(сшЬ, 1.0F, 0.0F, 5.0F).withStep(0.1F).visibleWhen(this.volumetricCloudsSetting::getValue);
      this.cloudQualitySetting = new ModeSetting(сшС, 1, new SettingOption(сшд), new SettingOption(сшИ), new SettingOption(сш9))
         .visibleWhen(this.volumetricCloudsSetting::getValue);
      this.removeCloudsSetting = new BooleanSetting(сшк, false).visibleWhen(() -> !this.volumetricCloudsSetting.getValue());
      this.fogRenderEventListener = this::а;
      this.clientWorldTickEventListener = var1 -> {
         this.Лр();
         this.Лъ();
      };
      this.addSettings(
         new Setting[]{
            this.fogSetting,
            this.fogStartSetting,
            this.fogEndSetting,
            this.useThemeColorSetting,
            this.fogColorSetting,
            this.fogBlurSetting,
            this.fogBlurStrengthSetting,
            this.fogBlurDistanceSetting,
            this.skyShaderSetting,
            this.shaderIntensitySetting,
            this.shaderSpeedSetting,
            this.starsSetting,
            this.skySpeedSetting,
            this.skySizeSetting,
            this.skyIntensitySetting,
            this.skyOpacitySetting,
            this.auroraStrengthSetting,
            this.auroraSpeedSetting,
            this.auroraScaleSetting,
            this.auroraStarsSetting,
            this.auroraColorSetting,
            this.secondaryAuroraColorSetting,
            this.vanillaSkySetting,
            this.radianceStrengthSetting,
            this.radianceSoftnessSetting,
            this.radianceCoverageSetting,
            this.radianceSpeedSetting,
            this.radianceQualitySetting,
            this.primaryRadianceColorSetting,
            this.secondaryRadianceColorSetting,
            this.worldTimeSetting,
            this.worldColorSetting,
            this.worldTintSetting,
            this.worldColorStrengthSetting,
            this.weatherSetting,
            this.weatherIntensitySetting,
            this.weatherDistanceSetting,
            this.fallSpeedSetting,
            this.weatherParticleSizeSetting,
            this.windSpeedSetting,
            this.windDirectionSetting,
            this.groundWeatherEffectsSetting,
            this.groundEffectLifetimeSetting,
            this.groundEffectSizeSetting,
            this.rainColorSetting,
            this.snowColorSetting,
            this.lightningSetting,
            this.spawnRateSetting,
            this.lightningCountSetting,
            this.thunderSoundsSetting,
            this.thunderVolumeSetting,
            this.volumetricCloudsSetting,
            this.cloudCountSetting,
            this.cloudSpeedSetting,
            this.cloudQualitySetting,
            this.removeCloudsSetting
         }
      );
   }

   private void а(CommandEncoder var1, RenderTarget var2, RenderTarget var3, GpuBuffer var4) {
      RenderPass var5 = var1.createRenderPass(() -> хЩь, var3.getColorTextureView(), Optional.empty());

      try {
         var5.setPipeline(this.field_416__RenderPipeline_1e5847u);
         var5.bindTexture(хЗ7, var2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
         var5.setUniform(хЗl, var4);
         var5.draw(3, 1, 0, 0);
      } catch (Throwable var9) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   private static String 弟(String var0) {
      return switch (var0) {
         case "Ничего", "Аврора", "Аврора 2", "Грозовое небо", "Перламутр", "Облачный горизонт", "Световой разлом" -> var0;
         case "Сок" -> хЩЮ;
         default -> хЩъ;
      };
   }

   private void а(Vec3 var1, long var2) {
      this.field_413__List_1wvunsu.clear();
      int var4 = Math.max(1, Math.round(this.lightningCountSetting.getValue()));

      for (int var5 = 0; var5 < var4; var5++) {
         this.Е(var1);
      }

      this.field_42c__long = var2;
      this.Т(var1);
   }

   private void Лд() {
      if (this.field_445__TextureTarget_1m9mgy2 != null) {
         this.field_445__TextureTarget_1m9mgy2.destroyBuffers();
      }

      if (this.field_5fc5__TextureTarget_1m9mgy2 != null) {
         this.field_5fc5__TextureTarget_1m9mgy2.destroyBuffers();
      }

      this.field_445__TextureTarget_1m9mgy2 = null;
      this.field_5fc5__TextureTarget_1m9mgy2 = null;
      if (this.field_5fc5__GpuBuffer_wss5np != null && !this.field_5fc5__GpuBuffer_wss5np.isClosed()) {
         this.field_5fc5__GpuBuffer_wss5np.close();
      }

      if (this.field_41f__GpuBuffer_wss5np != null && !this.field_41f__GpuBuffer_wss5np.isClosed()) {
         this.field_41f__GpuBuffer_wss5np.close();
      }

      if (this.field_444__GpuBuffer_wss5np != null && !this.field_444__GpuBuffer_wss5np.isClosed()) {
         this.field_444__GpuBuffer_wss5np.close();
      }

      this.field_5fc5__GpuBuffer_wss5np = null;
      this.field_41f__GpuBuffer_wss5np = null;
      this.field_444__GpuBuffer_wss5np = null;
   }

   private boolean method_41b_5f1f__boolean() {
      return false;
   }

   private void а(RenderTarget var1, GpuBuffer var2, GpuBufferSlice var3, CommandEncoder var4, int var5) {
      RenderPass var6 = var4.createRenderPass(() -> хЩ2, var1.getColorTextureView(), Optional.empty(), var1.getDepthTextureView(), OptionalDouble.empty());

      try {
         boolean var7 = this.weatherSetting.is(хНу);
         var6.setPipeline(var7 ? this.field_5fc5__RenderPipeline_1e5847u : this.field_445__RenderPipeline_1e5847u);
         if (var7) {
            this.rainRoofHeightmap.bind(var6);
         }

         var6.setUniform(хНI, var2);
         var6.setUniform(хНы, var3);
         this.а(var6, var5);
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private GpuBuffer method_430__GpuBuffer_wss5np(int var1) {
      GpuBuffer var2 = this.field_41d__GpuBuffer_wss5npArray1[var1];
      if (var2 != null && !var2.isClosed()) {
         return var2;
      } else {
         var2 = RenderSystem.getDevice().createBuffer(() -> "Ambience lightning layer uniforms " + var1, 136, 144L);
         this.field_41d__GpuBuffer_wss5npArray1[var1] = var2;
         return var2;
      }
   }

   public boolean method_437__boolean() {
      return this.isEnabled() && this.fogSetting.is(сц必);
   }

   private void Лъ() {
      if (!this.method_41b_448__boolean() || !this.thunderSoundsSetting.getValue() || this.thunderVolumeSetting.getValue() <= 0.0F) {
         this.ЛЯ();
      } else if (!MC.isPaused() && this.ЕЛ >= 0 && this.ЕЛ-- <= 0) {
         this.field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d = new AmbienceModule.AmbientLoop(this.field_5fc5__Vec3_1tpvibv);
         this.field_5fc5__Vec3_1tpvibv = null;
         MC.getSoundManager().play(this.field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d);
      }
   }

   public void Т(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      this.Т(var1, var2);
      this.Лщ();
      this.Е(var1, var2, var3);
   }

   public boolean method_41b_430__boolean() {
      return this.isEnabled() && this.method_41b_42a__boolean() && (!this.method_41b_35__boolean() || !this.vanillaSkySetting.getValue());
   }

   public int method_445__int() {
      return this.method_420__int();
   }

   public boolean method_49__boolean() {
      return this.isEnabled() && !this.weatherSetting.is(сцП);
   }

   private void Т(Matrix4f var1, Matrix4f var2) {
      if (this.method_41b_43e__boolean() && this.weatherSetting.is(хЕ衣) && var1 != null && var2 != null) {
         RenderTarget var3 = MC.gameRenderer.mainRenderTarget();
         if (var3 != null && var3.getColorTexture() != null && var3.getDepthTexture() != null && !var3.getDepthTexture().isClosed()) {
            Vec3 var4 = MC.gameRenderer.mainCamera().position();
            Matrix4f var5 = this.field_441__Matrix4f_1s5ad83.set(var1).invert();
            Matrix4f var6 = this.field_445__Matrix4f_1s5ad83.set(var2).invert();
            float var7 = (float)this.К;
            float var8 = Math.max(this.windSpeedSetting.getValue(), 4.0F)
               + 3.5F
               + (float)Math.sin((double)(var7 * 0.7F)) * 2.2F
               + (float)Math.sin((double)(var7 * 0.23F + 1.7F)) * 3.0F;
            float var9 = this.windDirectionSetting.getValue() + (float)Math.sin((double)(var7 * 0.11F)) * 14.0F;
            float var10 = (float)Math.toRadians((double)var9);
            float var11 = (float)Math.sin((double)var10);
            float var12 = (float)Math.cos((double)var10);
            float var13 = Math.clamp(var8 / 12.0F, 0.55F, 1.25F);
            Vector4f var14 = ColorUtils.normalizedArgb(this.Ю(this.snowColorSetting.getValue()));
            MemoryStack var15 = MemoryStack.stackPush();

            try {
               ByteBuffer var16 = Std140Builder.onStack(var15, 208)
                  .putMat4f(var5)
                  .putMat4f(var6)
                  .putVec4(а(var4.x, 4096.0), (float)var4.y, а(var4.z, 4096.0), var7)
                  .putVec4(this.weatherIntensitySetting.getValue(), var13, this.weatherDistanceSetting.getValue(), 0.0F)
                  .putVec4((float)(this.field_41e__double % 4096.0), (float)(this.field_412__double % 4096.0), var11, var12)
                  .putVec4(var14.x, var14.y, var14.z, 1.0F)
                  .get();
               GpuBuffer var17 = RenderSystem.getDevice().createBuffer(() -> хЩЫ, 128, var16);

               try {
                  RenderPass var18 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> хЩп, var3.getColorTextureView(), Optional.empty());

                  try {
                     var18.setPipeline(this.field_43b__RenderPipeline_1e5847u);
                     var18.bindTexture(хЗх, var3.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var18.setUniform(хЗ必, var17);
                     var18.draw(3, 1, 0, 0);
                  } catch (Throwable var24) {
                     if (var18 != null) {
                        try {
                           var18.close();
                        } catch (Throwable var23) {
                           var24.addSuppressed(var23);
                        }
                     }

                     throw var24;
                  }

                  if (var18 != null) {
                     var18.close();
                  }
               } catch (Throwable var25) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var22) {
                        var25.addSuppressed(var22);
                     }
                  }

                  throw var25;
               }

               if (var17 != null) {
                  var17.close();
               }
            } catch (Throwable var26) {
               if (var15 != null) {
                  try {
                     var15.close();
                  } catch (Throwable var21) {
                     var26.addSuppressed(var21);
                  }
               }

               throw var26;
            }

            if (var15 != null) {
               var15.close();
            }
         }
      }
   }

   private boolean method_41b_43e__boolean() {
      return this.isEnabled()
         && this.method_41b_422__boolean()
         && MC.player != null
         && MC.level != null
         && MC.gameRenderer != null
         && MC.gameRenderer.mainCamera() != null
         && MC.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE;
   }

   public long method_430__long(long var1) {
      this.б = var1;
      if (this.isEnabled() && !this.worldTimeSetting.isVanilla()) {
         long var3 = Math.floorMod(this.worldTimeSetting.getWorldTime(var1), 24000L);
         return Math.floorDiv(var1, 24000L) * 24000L + var3;
      } else {
         this.worldTimeSetting.resetCycle();
         return var1;
      }
   }

   private TextureTarget Т(int var1, int var2) {
      if (this.field_430__TextureTarget_1m9mgy2 == null
         || this.field_430__TextureTarget_1m9mgy2.width != var1
         || this.field_430__TextureTarget_1m9mgy2.height != var2) {
         this.Лл();
         this.field_430__TextureTarget_1m9mgy2 = new TextureTarget(хЩа, var1, var2, false, GpuFormat.RGBA8_UNORM);
      }

      return this.field_430__TextureTarget_1m9mgy2;
   }

   private void ЛO() {
      if (this.field_429__GpuBuffer_wss5np == null || this.field_429__GpuBuffer_wss5np.isClosed()) {
         this.field_429__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩК, 136, 80L);
      }

      if (this.field_41d__GpuBuffer_wss5np == null || this.field_41d__GpuBuffer_wss5np.isClosed()) {
         this.field_41d__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩ西, 136, 240L);
      }

      if (this.field_430__GpuBuffer_wss5np == null || this.field_430__GpuBuffer_wss5np.isClosed()) {
         this.field_430__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩБ, 136, 128L);
      }
   }

   @Override
   public void loadSettings(JsonObject var1) {
      String var2 = null;
      if (var1 != null && var1.has(сш3)) {
         JsonObject var3 = var1.getAsJsonObject(сш衣);
         if (var3.has(сшХ) && сш1.equals(var3.get(сшн).getAsString())) {
            var3.addProperty(сш_, сш0);
         }

         this.Е(var3);
         if (!var3.has(this.cloudCountSetting.getName()) && var3.has(сшу)) {
            var3.addProperty(this.cloudCountSetting.getName(), Math.clamp(var3.get(сшI).getAsFloat() * 100.0F, 10.0F, 100.0F));
         }

         if (!var3.has(this.skyShaderSetting.getName())) {
            if (var3.has(сцЕ) && var3.get(сцЗ).getAsBoolean()) {
               var2 = сцН;
            } else if (var3.has(сцЩ)) {
               String var4 = var3.get(сца).getAsString();
               if (!var4.equals(сцс)) {
                  var2 = var4;
               }
            }
         }
      }

      super.loadSettings(var1);
      if (var2 != null) {
         this.method_37__void(var2);
      }
   }

   private void Ль() {
      for (int var1 = 0; var1 < this.field_417__GpuBuffer_wss5npArray1.length; var1++) {
         GpuBuffer var2 = this.field_417__GpuBuffer_wss5npArray1[var1];
         if (var2 != null && !var2.isClosed()) {
            var2.close();
         }

         this.field_417__GpuBuffer_wss5npArray1[var1] = null;
         this.field_417__longArray1[var1] = 0L;
         GpuBuffer var3 = this.field_41d__GpuBuffer_wss5npArray1[var1];
         if (var3 != null && !var3.isClosed()) {
            var3.close();
         }

         this.field_41d__GpuBuffer_wss5npArray1[var1] = null;
      }

      if (this.field_43b__GpuBuffer_wss5np != null && !this.field_43b__GpuBuffer_wss5np.isClosed()) {
         this.field_43b__GpuBuffer_wss5np.close();
      }

      this.field_43b__GpuBuffer_wss5np = null;
   }

   private boolean method_41b_415__boolean() {
      return this.weatherSetting.is(сцз) && this.fogSetting.is(сцр);
   }

   public boolean а(Camera var1) {
      return this.isEnabled()
         && !this.method_41b_33__boolean()
         && !DimasikClient.getInstance().getManagers().getModules().getFogBloom().isEnabled()
         && Т(var1)
         && (this.method_439__boolean() || this.method_437__boolean() || var1.getFluidInCamera() == FogType.NONE && this.method_41b_415__boolean());
   }

   private boolean method_41b_37__boolean() {
      return HpHelperModule.isWarningActive()
         ? false
         : this.isEnabled()
            && this.method_41b_42a__boolean()
            && (!this.method_41b_41d__boolean() || this.shaderIntensitySetting.getValue() > 0.0F)
            && MC.player != null
            && MC.level != null
            && MC.gameRenderer != null
            && Т(MC.gameRenderer.mainCamera());
   }

   private static float а(Matrix4f var0) {
      float var1 = Math.abs(var0.m11());
      return var1 < 1.0E-4F ? 70.0F : (float)Math.toDegrees(2.0 * Math.atan(1.0 / (double)var1));
   }

   private void Е(JsonObject var1) {
      if (var1.has(this.skyShaderSetting.getName())) {
         String var2 = var1.get(this.skyShaderSetting.getName()).getAsString();
         var1.addProperty(this.skyShaderSetting.getName(), 弟(var2));
      }

      String var4 = this.skyShaderSetting.getName() + " Binds";
      if (var1.has(var4) && var1.get(var4).isJsonObject()) {
         JsonObject var3 = var1.getAsJsonObject(var4);
         а(var3, хЩх, хЩ必);
         а(var3, хЩП, хЩф);
         а(var3, хЩл, хЩД);
         а(var3, хЩШ, хЩР);
         а(var3, хЩз, хЩр);
      }
   }

   private TextureTarget method_430__TextureTarget_1m9mgy2(int var1, int var2) {
      var1 = Math.max(1, var1);
      var2 = Math.max(1, var2);
      if (this.field_441__TextureTarget_1m9mgy2 == null) {
         this.field_441__TextureTarget_1m9mgy2 = new TextureTarget(хЗТ, var1, var2, true, GpuFormat.RGBA8_UNORM);
      } else if (this.field_441__TextureTarget_1m9mgy2.width != var1 || this.field_441__TextureTarget_1m9mgy2.height != var2) {
         this.field_441__TextureTarget_1m9mgy2.resize(var1, var2);
      }

      return this.field_441__TextureTarget_1m9mgy2;
   }

   public void а(Matrix4f var1, Matrix4f var2, DeltaTracker var3, GpuBufferSlice var4) {
      if (this.method_41b_37__boolean() && var1 != null && var2 != null && var3 != null && var4 != null) {
         RenderTarget var5 = MC.gameRenderer.mainRenderTarget();
         if (var5 != null && var5.getColorTexture() != null && var5.getDepthTexture() != null && !var5.getDepthTexture().isClosed()) {
            if (this.field_41e__long < 0L) {
               this.field_41e__long = System.currentTimeMillis();
            }

            int var6 = this.method_41b_5f1f__boolean() ? this.method_419__int() : (this.method_41b_436__boolean() ? 2 : 1);
            int var7 = Math.max(1, (var5.width + var6 - 1) / var6);
            int var8 = Math.max(1, (var5.height + var6 - 1) / var6);
            this.method_35(var7, var8);
            this.ЛO();
            CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
            var9.clearColorTexture(this.field_429__TextureTarget_1m9mgy2.getColorTexture(), new Vector4f(0.0F));
            this.field_429__Matrix4f_1s5ad83.set(var1).invert();
            this.field_430__Matrix4f_1s5ad83.set(var2).invert();
            MemoryStack var10 = MemoryStack.stackPush();

            try {
               ByteBuffer var11 = Std140Builder.onStack(var10, 128).putMat4f(this.field_429__Matrix4f_1s5ad83).putMat4f(this.field_430__Matrix4f_1s5ad83).get();
               var9.writeToBuffer(this.field_430__GpuBuffer_wss5np.slice(), var11);
            } catch (Throwable var17) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var15) {
                     var17.addSuppressed(var15);
                  }
               }

               throw var17;
            }

            if (var10 != null) {
               var10.close();
            }

            float var18 = а(var1);
            if (this.method_41b_447__boolean()) {
               this.а(var5, var9, var7, var8, var18, this.field_428__RenderPipeline_1e5847u);
            } else if (this.method_41b_35__boolean()) {
               int var19 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.auroraColorSetting.getValue();
               int var12 = this.useThemeColorSetting.getValue()
                  ? ColorUtils.packArgb(
                     Math.round((float)ColorUtils.red(var19) * 0.25F),
                     Math.round((float)ColorUtils.green(var19) * 0.25F),
                     Math.round((float)ColorUtils.blue(var19) * 0.25F),
                     255.0
                  )
                  : this.secondaryAuroraColorSetting.getValue();
               this.auroraRenderer
                  .render(
                     this.field_429__TextureTarget_1m9mgy2,
                     var1,
                     var2,
                     this.field_41e__long,
                     this.auroraStrengthSetting.getValue(),
                     this.auroraSpeedSetting.getValue(),
                     this.auroraScaleSetting.getValue(),
                     this.auroraStarsSetting.getValue(),
                     var19,
                     var12,
                     this.vanillaSkySetting.getValue()
                  );
            } else if (this.method_41b_5f1f__boolean()) {
               int var20 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.primaryRadianceColorSetting.getValue();
               int var22 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : this.secondaryRadianceColorSetting.getValue();
               float var13 = (float)(System.currentTimeMillis() - this.field_41e__long) / 1000.0F * this.radianceSpeedSetting.getValue();
               this.shineSkyRenderer
                  .render(
                     this.field_429__TextureTarget_1m9mgy2,
                     var1,
                     var2,
                     var13,
                     this.radianceStrengthSetting.getValue(),
                     this.radianceSoftnessSetting.getValue(),
                     this.radianceCoverageSetting.getValue(),
                     var20,
                     var22
                  );
            } else {
               this.а(var5, var9, var1, var2, var3, var7, var8, var18);
            }

            RenderPass var21 = var9.createRenderPass(() -> хЩО, var5.getColorTextureView(), Optional.empty());

            try {
               var21.setPipeline(this.field_420__RenderPipeline_1e5847u);
               var21.setUniform(хЕ2, var4);
               var21.setUniform(хЕ6, this.field_430__GpuBuffer_wss5np);
               var21.bindTexture(
                  хЕ8, this.field_429__TextureTarget_1m9mgy2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
               );
               var21.bindTexture(хЕю, var5.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               var21.draw(3, 1, 0, 0);
            } catch (Throwable var16) {
               if (var21 != null) {
                  try {
                     var21.close();
                  } catch (Throwable var14) {
                     var16.addSuppressed(var14);
                  }
               }

               throw var16;
            }

            if (var21 != null) {
               var21.close();
            }
         }
      } else {
         this.ЛЬ();
      }
   }

   private boolean method_41b_436__boolean() {
      return this.skyShaderSetting.is(хЩЛ) || this.skyShaderSetting.is(хЩO) || this.skyShaderSetting.is(хЩТ);
   }

   private void а(RenderTarget var1, RenderTarget var2, int var3, int var4, float var5, float var6) {
      if (var1 != null && var2 != null && var1.getColorTextureView() != null && var2.getColorTextureView() != null && !(Math.max(var5, var6) <= 0.001F)) {
         int var7 = Math.max(1, var1.width / 2);
         int var8 = Math.max(1, var1.height / 2);
         this.弟(var7, var8);
         this.Л_();
         CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
         this.а(var9, var7, var8, var3, var4, var5, var6);
         RenderPass var10 = var9.createRenderPass(() -> хЩе, this.field_445__TextureTarget_1m9mgy2.getColorTextureView(), Optional.empty());

         try {
            var10.setPipeline(this.field_433__RenderPipeline_1e5847u);
            var10.bindTexture(хЗв, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            var10.draw(3, 1, 0, 0);
         } catch (Throwable var16) {
            if (var10 != null) {
               try {
                  var10.close();
               } catch (Throwable var14) {
                  var16.addSuppressed(var14);
               }
            }

            throw var16;
         }

         if (var10 != null) {
            var10.close();
         }

         this.а(var9, this.field_445__TextureTarget_1m9mgy2, this.field_5fc5__TextureTarget_1m9mgy2, this.field_5fc5__GpuBuffer_wss5np);
         this.а(var9, this.field_5fc5__TextureTarget_1m9mgy2, this.field_445__TextureTarget_1m9mgy2, this.field_41f__GpuBuffer_wss5np);
         var10 = var9.createRenderPass(() -> хЩи, var2.getColorTextureView(), Optional.empty());

         try {
            var10.setPipeline(this.field_42d__RenderPipeline_1e5847u);
            var10.bindTexture(
               хЗж, this.field_445__TextureTarget_1m9mgy2.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
            );
            var10.setUniform(хЗщ, this.field_444__GpuBuffer_wss5np);
            var10.draw(3, 1, 0, 0);
         } catch (Throwable var15) {
            if (var10 != null) {
               try {
                  var10.close();
               } catch (Throwable var13) {
                  var15.addSuppressed(var13);
               }
            }

            throw var15;
         }

         if (var10 != null) {
            var10.close();
         }
      }
   }

   private void а(FogRenderEvent var1) {
      if (this.method_41b_42e__boolean() && this.fogSetting.is(сцш)) {
         var1.setColor(this.method_420__int());
      }

      if (this.а(var1.getCamera())) {
         if (this.method_439__boolean()) {
            var1.setDistances(1.0E7F, 1.0E7F);
         } else {
            float var2 = Math.max(16.0F, var1.getOriginalEnd());
            if (this.method_437__boolean()) {
               float var5 = this.method_42d__float() * var2;
               float var6 = Math.max(var5 + 8.0F, this.method_442__float() * var2);
               var1.setDistances(var5, var6);
               var1.setColor(this.fogColorSetting.getValue() | 0xFF000000);
            } else {
               float var3 = Math.clamp(this.weatherIntensitySetting.getValue(), 0.1F, 1.0F);
               float var4 = var2 * Mth.lerp(var3, 0.85F, 0.38F);
               var1.setDistances(var4 * 0.12F, var4);
               var1.setColor(-3418914);
            }
         }
      }
   }

   private boolean method_41b_447__boolean() {
      return false;
   }

   private void а(RenderPass var1) {
      this.а(var1, 1);
   }

   private GpuBuffer method_422__GpuBuffer_wss5np() {
      if (this.field_445__GpuBuffer_wss5np == null || this.field_445__GpuBuffer_wss5np.isClosed()) {
         Matrix4f var1 = new Matrix4f();
         BufferBuilder var2 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION);
         var2.addVertex(var1, -1.0F, -1.0F, 0.0F);
         var2.addVertex(var1, 1.0F, -1.0F, 0.0F);
         var2.addVertex(var1, 1.0F, 1.0F, 0.0F);
         var2.addVertex(var1, -1.0F, 1.0F, 0.0F);
         MeshData var3 = var2.buildOrThrow();

         try {
            this.Еъ = var3.drawState().indexCount();
            this.field_445__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩ4, 32, var3.vertexBuffer());
         } catch (Throwable var7) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var6) {
                  var7.addSuppressed(var6);
               }
            }

            throw var7;
         }

         if (var3 != null) {
            var3.close();
         }
      }

      return this.field_445__GpuBuffer_wss5np;
   }

   private void а(CommandEncoder var1, int var2, int var3, int var4, int var5, float var6, float var7) {
      MemoryStack var8 = MemoryStack.stackPush();

      try {
         ByteBuffer var9 = Std140Builder.onStack(var8, 32)
            .putVec2(1.0F / (float)var2, 1.0F / (float)var3)
            .putVec2(1.0F, 0.0F)
            .putVec2(12.0F, 10.0F)
            .align(16)
            .get();
         var1.writeToBuffer(this.field_5fc5__GpuBuffer_wss5np.slice(), var9);
         ByteBuffer var10 = Std140Builder.onStack(var8, 32)
            .putVec2(1.0F / (float)var2, 1.0F / (float)var3)
            .putVec2(0.0F, 1.0F)
            .putVec2(12.0F, 10.0F)
            .align(16)
            .get();
         var1.writeToBuffer(this.field_41f__GpuBuffer_wss5np.slice(), var10);
         Vector4f var11 = ColorUtils.normalizedArgb(var4 | 0xFF000000);
         Vector4f var12 = ColorUtils.normalizedArgb(var5 | 0xFF000000);
         ByteBuffer var13 = Std140Builder.onStack(var8, 48)
            .putVec4(var6, var7, 0.0F, 0.0F)
            .putVec4(var11.x, var11.y, var11.z, 1.0F)
            .putVec4(var12.x, var12.y, var12.z, 1.0F)
            .get();
         var1.writeToBuffer(this.field_444__GpuBuffer_wss5np.slice(), var13);
      } catch (Throwable var15) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var14) {
               var15.addSuppressed(var14);
            }
         }

         throw var15;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   public void а(SkyRenderState var1) {
      if (this.method_41b_42e__boolean()) {
         var1.skyColor = this.method_420__int();
         var1.sunriseAndSunsetColor = this.О();
         var1.starBrightness = this.у();
      }
   }

   private void Е(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      if (DimasikClient.getInstance().getManagers().getModules().getFogBloom().isEnabled()) {
         this.fogBlurRenderer.close();
      } else if (this.isEnabled()
         && this.fogBlurSetting.getValue()
         && MC.level != null
         && MC.player != null
         && MC.gameRenderer != null
         && var3 != null
         && MC.gameRenderer.mainCamera() != null
         && MC.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE
         && !RainModule.г5()) {
         float var4 = this.fogBlurDistanceSetting.getValue();
         Camera var5 = MC.gameRenderer.mainCamera();
         float var6 = var3.getGameTimeDeltaPartialTick(false);
         int var7 = this.method_41b_42e__boolean() ? this.method_445__int() : (Integer)var5.attributeProbe().getValue(EnvironmentAttributes.FOG_COLOR, var6);
         float var8 = this.method_41b_42e__boolean()
            ? this.method_423__float()
            : (Float)var5.attributeProbe().getValue(EnvironmentAttributes.SKY_LIGHT_FACTOR, var6);
         float var9 = Mth.lerp(Math.clamp(var8, 0.0F, 1.0F), 0.18F, 1.0F);
         boolean var10 = this.method_437__boolean() && this.а(var5);
         if (var10) {
            var7 = this.fogColorSetting.getValue();
            var9 = 1.0F;
         }

         float var11 = (float)MC.level.getSeaLevel() + 8.0F;
         float var12 = Math.clamp(var4 * 0.24F, 12.0F, 64.0F);
         float var13 = Math.max(var4 * 3.0F, (float)MC.options.getEffectiveRenderDistance() * 16.0F);
         this.fogBlurRenderer
            .render(
               MC.gameRenderer.mainRenderTarget(),
               var1,
               var2,
               Math.min(16.0F, var4 * 0.25F),
               var4,
               this.fogBlurStrengthSetting.getValue(),
               var7,
               var9,
               var10 ? 0.0F : (this.method_41b_33__boolean() ? 0.2F : 1.0F),
               (float)var5.position().y - var11,
               var12,
               var13
            );
      } else {
         this.fogBlurRenderer.close();
      }
   }

   private void Т(Matrix4f var1, Matrix4f var2, GpuBufferSlice var3) {
      if (this.method_41b_43e__boolean() && var1 != null && var2 != null && var3 != null) {
         RenderTarget var4 = MC.gameRenderer.mainRenderTarget();
         if (var4 != null && var4.getColorTexture() != null && var4.getDepthTexture() != null && !var4.getDepthTexture().isClosed()) {
            Camera var5 = MC.gameRenderer.mainCamera();
            Vec3 var6 = var5.position();
            Matrix4f var7 = this.field_441__Matrix4f_1s5ad83.set(var1).invert();
            Matrix4f var8 = this.field_445__Matrix4f_1s5ad83.set(var2).invert();
            int var9 = this.weatherSetting.is(хНO) ? 1 : (this.weatherSetting.is(хНТ) ? 2 : 3);
            long var10 = System.nanoTime();
            float var12 = this.field_412__long == 0L ? 0.0F : Math.clamp((float)(var10 - this.field_412__long) / 1.0E9F, 0.0F, 0.05F);
            this.field_412__long = var10;
            float var13 = !MC.isPaused() && !MC.level.tickRateManager().isFrozen() ? var12 : 0.0F;
            this.К += (double)var13;
            float var14 = (float)this.К;
            float var15 = this.windSpeedSetting.getValue();
            float var16 = this.windDirectionSetting.getValue();
            if (var9 == 3) {
               var15 = Math.max(var15, 4.0F) + 3.5F + (float)Math.sin((double)(var14 * 0.7F)) * 2.2F + (float)Math.sin((double)(var14 * 0.23F + 1.7F)) * 3.0F;
               var16 += (float)Math.sin((double)(var14 * 0.11F)) * 14.0F;
            }

            float var17 = (float)Math.toRadians((double)var16);
            float var18 = (float)Math.sin((double)var17) * var15;
            float var19 = (float)Math.cos((double)var17) * var15;
            if (var9 == 1) {
               float var20 = 0.85F + 0.15F * (float)Math.sin((double)(var14 * 0.47F));
               var18 *= var20;
               var19 *= var20;
            }

            float var58 = (var9 == 1 ? -10.0F : -4.5F) * Math.max(this.fallSpeedSetting.getValue(), 0.01F);
            float var21 = var9 == 1 ? 0.5F : 1.0F;
            float var22 = var18 * var21;
            float var23 = var19 * var21;
            float var24 = (float)Math.sqrt((double)(var22 * var22 + var58 * var58 + var23 * var23));
            float var25 = 1.0F / Math.max(var24, 1.0E-4F);
            float var26 = var22 * var25;
            float var27 = var58 * var25;
            float var28 = var23 * var25;
            float var29 = (float)Math.sqrt((double)(var18 * var18 + var19 * var19));
            Vector4f var30 = ColorUtils.normalizedArgb(this.Ю(var9 == 1 ? this.rainColorSetting.getValue() : this.snowColorSetting.getValue()));
            if (var9 == 1) {
               float var31 = (Float)var5.attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, 0.0F) * (float) (Math.PI / 180.0);
               float var32 = Math.clamp(((float)Math.cos((double)var31) + 0.12F) / 0.34F, 0.0F, 1.0F);
               float var33 = 0.24F + 0.68F * var32;
               var30.x *= var33;
               var30.y *= var33;
               var30.z *= var33;
            }

            float var59 = var9 == 1 ? 10.0F : (var9 == 3 ? 4.5F : 1.8F);
            this.field_5f1f__double = this.field_5f1f__double + (double)(var59 * this.fallSpeedSetting.getValue() * var13);
            this.field_41e__double += (double)(var22 * var13);
            this.field_412__double += (double)(var23 * var13);
            this.field_42c__double = this.field_42c__double + (double)(this.fallSpeedSetting.getValue() * var13);
            if (!(var30.w <= 0.001F)) {
               float var60 = this.weatherDistanceSetting.getValue();
               float var61 = Math.clamp(var60 * 1.1F, 20.0F, 48.0F);
               float var34 = var60 * 2.0F / 64.0F;
               float var35 = а(var6.y + (double)(var61 * 0.5F), (double)var61);
               double var36 = Math.floor((var6.x - this.field_41e__double) / (double)var34) - 32.0;
               double var38 = Math.floor((var6.z - this.field_412__double) / (double)var34) - 32.0;
               float var40 = (float)(var36 * (double)var34 + this.field_41e__double - var6.x);
               float var41 = (float)(var38 * (double)var34 + this.field_412__double - var6.z);
               float var42 = а(var36, 4096.0);
               float var43 = а(var38, 4096.0);
               float var44 = var9 == 1 ? Math.max(0.85F, this.groundEffectSizeSetting.getValue() * 2.6F) : 1.25F;
               double var45 = (double)var44 * 4096.0;
               float var47 = а(var6.x, var45);
               float var48 = а(var6.z, var45);
               int var49 = Math.max(1, var4.width);
               int var50 = Math.max(1, var4.height);
               float var51 = 0.12F + 0.88F * Math.clamp(this.weatherIntensitySetting.getValue(), 0.0F, 1.0F);
               int var52 = Math.clamp((long)Math.round(8192.0F * var51), 1, 8192);
               MemoryStack var53 = MemoryStack.stackPush();

               try {
                  ByteBuffer var54 = Std140Builder.onStack(var53, 400)
                     .putMat4f(var1)
                     .putMat4f(var2)
                     .putMat4f(var7)
                     .putMat4f(var8)
                     .putVec4(var47, (float)var6.y, var48, var14)
                     .putVec4((float)var49, (float)var50, (float)var9, this.weatherIntensitySetting.getValue())
                     .putVec4(
                        this.fallSpeedSetting.getValue(),
                        this.weatherParticleSizeSetting.getValue(),
                        this.weatherDistanceSetting.getValue(),
                        this.method_41b_37__boolean() ? 1.0F : 0.0F
                     )
                     .putVec4(var18, var19, this.groundEffectLifetimeSetting.getValue(), this.groundEffectSizeSetting.getValue())
                     .putVec4(var30)
                     .putVec4(
                        а(this.field_5f1f__double, (double)var61),
                        (float)(this.field_41e__double % 4096.0),
                        (float)(this.field_412__double % 4096.0),
                        а(this.field_42c__double, 4096.0)
                     )
                     .putVec4(var40, var41, var42, var43)
                     .putVec4(var26, var27, var28, var29)
                     .putVec4(var61, var34, var35, (0.38F + 0.39999998F * this.weatherIntensitySetting.getValue()) * var30.w)
                     .get();
                  CommandEncoder var55 = RenderSystem.getDevice().createCommandEncoder();
                  if (var9 == 1) {
                     this.rainRoofHeightmap.update(MC.level, var6, var55);
                  } else {
                     this.rainRoofHeightmap.close();
                  }

                  this.field_441__GpuBuffer_wss5np = this.method_430__GpuBuffer_wss5np();
                  var55.writeToBuffer(this.field_441__GpuBuffer_wss5np.slice(), var54);
                  if (this.groundWeatherEffectsSetting.getValue()) {
                     this.а(var4, this.field_441__GpuBuffer_wss5np, var3, var55);
                  }

                  this.а(var4, this.field_441__GpuBuffer_wss5np, var3, var55, var52);
               } catch (Throwable var57) {
                  if (var53 != null) {
                     try {
                        var53.close();
                     } catch (Throwable var56) {
                        var57.addSuppressed(var56);
                     }
                  }

                  throw var57;
               }

               if (var53 != null) {
                  var53.close();
               }
            }
         } else {
            this.field_412__long = 0L;
         }
      } else {
         this.field_412__long = 0L;
         this.rainRoofHeightmap.close();
      }
   }

   private static float Ъ(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private void Лщ() {
      if (!this.method_41b_435__boolean()) {
         this.ЛФ();
      } else {
         RenderTarget var1 = MC.gameRenderer.mainRenderTarget();
         if (var1 != null && var1.getColorTexture() != null && var1.getColorTextureView() != null) {
            this.ЛС();
            CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
            int var3 = this.worldColorSetting.is(хЕъ) ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.worldTintSetting.getValue();
            float var4 = this.worldColorStrengthSetting.getValue();
            if (var3 != this.ЕЮ || Float.compare(var4, this.ЕС) != 0) {
               Vector4f var5 = ColorUtils.normalizedArgb(var3 | 0xFF000000);
               float var6 = Math.max(var5.x * 0.2126F + var5.y * 0.7152F + var5.z * 0.0722F, 0.08F);
               float var7 = Mth.lerp(0.32F, 1.0F, var5.x / var6);
               float var8 = Mth.lerp(0.32F, 1.0F, var5.y / var6);
               float var9 = Mth.lerp(0.32F, 1.0F, var5.z / var6);
               MemoryStack var10 = MemoryStack.stackPush();

               try {
                  ByteBuffer var11 = Std140Builder.onStack(var10, 16)
                     .putVec4(Mth.lerp(var4, 1.0F, var7), Mth.lerp(var4, 1.0F, var8), Mth.lerp(var4, 1.0F, var9), 1.0F)
                     .get();
                  var2.writeToBuffer(this.field_417__GpuBuffer_wss5np.slice(), var11);
               } catch (Throwable var16) {
                  if (var10 != null) {
                     try {
                        var10.close();
                     } catch (Throwable var14) {
                        var16.addSuppressed(var14);
                     }
                  }

                  throw var16;
               }

               if (var10 != null) {
                  var10.close();
               }

               this.ЕЮ = var3;
               this.ЕС = var4;
            }

            RenderPass var17 = var2.createRenderPass(() -> хЩЬ, var1.getColorTextureView(), Optional.empty());

            try {
               var17.setPipeline(this.field_437__RenderPipeline_1e5847u);
               var17.setUniform(хЕl, this.field_417__GpuBuffer_wss5np);
               var17.draw(3, 1, 0, 0);
            } catch (Throwable var15) {
               if (var17 != null) {
                  try {
                     var17.close();
                  } catch (Throwable var13) {
                     var15.addSuppressed(var13);
                  }
               }

               throw var15;
            }

            if (var17 != null) {
               var17.close();
            }
         }
      }
   }

   private GpuBuffer method_430__GpuBuffer_wss5np(int var1, int var2) {
      GpuBuffer var3 = this.field_417__GpuBuffer_wss5npArray1[var1];
      if (var3 != null && !var3.isClosed() && this.field_417__longArray1[var1] >= (long)var2) {
         return var3;
      } else {
         if (var3 != null && !var3.isClosed()) {
            var3.close();
         }

         long var4 = 131072L;

         while (var4 < (long)var2) {
            var4 <<= 1;
         }

         var3 = RenderSystem.getDevice().createBuffer(() -> "Ambience lightning layer vertices " + var1, 40, var4);
         this.field_417__GpuBuffer_wss5npArray1[var1] = var3;
         this.field_417__longArray1[var1] = var4;
         return var3;
      }
   }

   private void Лр() {
      if (this.isEnabled() && MC.level != null && this.worldTimeSetting.is(сцы)) {
         this.worldTimeSetting.tickCycle(this.б);
      } else {
         this.worldTimeSetting.resetCycle();
      }
   }

   private boolean method_41b_41d__boolean() {
      return this.method_41b_42a__boolean() && !this.method_41b_447__boolean() && !this.method_41b_35__boolean() && !this.method_41b_5f1f__boolean();
   }

   private void Е(Vec3 var1) {
      ThreadLocalRandom var2 = ThreadLocalRandom.current();
      double var3 = Math.toRadians((double)(-MC.gameRenderer.mainCamera().yRot()));
      double var5 = var3 + var2.nextDouble(-1.7278759594743864, 1.7278759594743864);
      double var7 = var2.nextDouble(52.0, 96.0);
      double var9 = var1.x + Math.sin(var5) * var7;
      double var11 = var1.z + Math.cos(var5) * var7;
      int var13 = MC.level.getHeight(Types.WORLD_SURFACE, Mth.floor(var9), Mth.floor(var11));
      if (var13 <= MC.level.getMinY() + 2) {
         var13 = Mth.floor(var1.y - 6.0);
      }

      double var14 = Math.max((double)var13 + var2.nextDouble(58.0, 92.0), var1.y + 36.0);
      double var16 = var9 + var2.nextDouble(-8.0, 8.0);
      double var18 = var11 + var2.nextDouble(-8.0, 8.0);
      this.field_441__Vec3_1tpvibv = new Vec3(var16, var14, var18);
      this.field_445__Vec3_1tpvibv = new Vec3(var9, (double)var13 + 0.5, var11);
      byte var20 = 25;
      double[] var21 = new double[var20];
      double[] var22 = new double[var20];
      Random var23 = new Random(var2.nextLong());
      а(var21, 0, var20 - 1, 8.5, var23);
      а(var22, 0, var20 - 1, 8.5, var23);
      ArrayList var24 = new ArrayList(var20);

      for (int var25 = 0; var25 < var20; var25++) {
         double var26 = (double)var25 / (double)(var20 - 1);
         double var28 = Mth.lerp(var26, var16, var9) + var21[var25];
         double var30 = Mth.lerp(var26, var14, (double)var13 + 0.5);
         double var32 = Mth.lerp(var26, var18, var11) + var22[var25];
         var24.add(new Vec3(var28, var30, var32));
         if (var25 > 0) {
            this.field_413__List_1wvunsu.add(new AmbienceModule.FogRange((Vec3)var24.get(var25 - 1), (Vec3)var24.get(var25), 1.0F));
         }
      }

      for (int var35 = 3; var35 < var20 - 3; var35 += var2.nextInt(3, 6)) {
         if (!(var2.nextFloat() > 0.68F)) {
            Vec3 var36 = (Vec3)var24.get(var35);
            double var27 = var2.nextDouble(0.0, Math.PI * 2);
            int var29 = var2.nextInt(3, 7);

            for (int var37 = 0; var37 < var29; var37++) {
               float var31 = 0.7F * (1.0F - (float)var37 / (float)var29);
               double var38 = 1.35 + (double)var37 * 0.34;
               Vec3 var34 = var36.add(
                  Math.sin(var27) * var38 + var2.nextDouble(-0.65, 0.65), -var2.nextDouble(1.7, 3.5), Math.cos(var27) * var38 + var2.nextDouble(-0.65, 0.65)
               );
               this.field_413__List_1wvunsu.add(new AmbienceModule.FogRange(var36, var34, Math.max(0.18F, var31)));
               var36 = var34;
            }
         }
      }
   }

   public void а(Matrix4f var1, Matrix4f var2) {
      this.Е(var1, var2);
   }

   public boolean ЛЛ() {
      return this.isEnabled() && (this.volumetricCloudsSetting.getValue() || this.removeCloudsSetting.getValue());
   }

   private boolean method_41b_35__boolean() {
      return this.skyShaderSetting.is(хЩЧ);
   }

   private static void а(double[] var0, int var1, int var2, double var3, Random var5) {
      if (var2 - var1 > 1) {
         int var6 = var1 + var2 >>> 1;
         var0[var6] = (var0[var1] + var0[var2]) * 0.5 + (var5.nextDouble() * 2.0 - 1.0) * var3;
         а(var0, var1, var6, var3 * 0.57, var5);
         а(var0, var6, var2, var3 * 0.57, var5);
      }
   }

   private boolean method_41b_33__boolean() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         FogAtmosphereModule var1 = DimasikClient.getInstance().getManagers().getModules().getFogAtmosphere();
         return var1 != null && var1.isEnabled();
      } else {
         return false;
      }
   }

   private static float Т(long var0) {
      if (var0 < 1000L) {
         return 0.72F + 0.28F * ((float)var0 / 1000.0F);
      } else if (var0 < 11000L) {
         return 1.0F;
      } else if (var0 < 14000L) {
         return 1.0F - (float)(var0 - 11000L) / 3000.0F;
      } else {
         return var0 < 22000L ? 0.0F : 0.45F + 0.55F * ((float)(var0 - 22000L) / 2000.0F);
      }
   }

   private static void а(JsonObject var0, String var1, String var2) {
      if (var0.has(var1) && !var0.has(var2)) {
         var0.add(var2, var0.get(var1));
         var0.remove(var1);
      }
   }

   private void Е(long var1) {
      double var3 = ThreadLocalRandom.current().nextDouble(0.82, 1.18);
      float var5 = Math.max(0.25F, 2.0F / Math.max(0.25F, this.spawnRateSetting.getValue()));
      this.У = var1 + (long)((double)var5 * var3 * 1.0E9);
   }

   private void а(RenderPass var1, int var2) {
      GpuBuffer var3 = this.method_422__GpuBuffer_wss5np();
      AutoStorageIndexBuffer var4 = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
      GpuBuffer var5 = var4.getBuffer(this.Еъ);
      var1.setVertexBuffer(0, var3.slice());
      var1.setIndexBuffer(var5, var4.type());
      var1.drawIndexed(this.Еъ, var2, 0, 0, 0);
   }

   private void ЛС() {
      if (this.field_417__GpuBuffer_wss5np == null || this.field_417__GpuBuffer_wss5np.isClosed()) {
         this.field_417__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩВ, 136, 16L);
         this.ЕЮ = Integer.MIN_VALUE;
         this.ЕС = Float.NaN;
      }
   }

   public void Л必() {
      this.auroraRenderer.close();
      this.shineSkyRenderer.close();
      this.volumetricCloudRenderer.reset();
      if (this.method_41b_35__boolean() || this.method_41b_5f1f__boolean()) {
         this.field_41e__long = -1L;
      }

      this.ЛЯ();
      this.fogBlurRenderer.close();
      this.rainRoofHeightmap.close();
      this.field_412__long = 0L;
   }

   private void Т(Vec3 var1) {
      if (this.thunderSoundsSetting.getValue()
         && !(this.thunderVolumeSetting.getValue() <= 0.0F)
         && !MC.isPaused()
         && !RainModule.г5()
         && this.field_445__Vec3_1tpvibv != null
         && this.ЕЛ < 0
         && (
            this.field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d == null
               || !MC.getSoundManager().isActive(this.field_417__AmbienceModule_RqDAmd7CRzRSnOHM_n53c9d)
         )) {
         this.field_5fc5__Vec3_1tpvibv = this.field_445__Vec3_1tpvibv;
         this.ЕЛ = Math.clamp((long)((int)Math.ceil(var1.distanceTo(this.field_445__Vec3_1tpvibv) / 343.0 * 20.0)), 2, 12);
      }
   }

   private boolean method_41b_448__boolean() {
      return this.isEnabled()
         && this.lightningSetting.getValue()
         && MC.player != null
         && MC.level != null
         && MC.gameRenderer != null
         && MC.gameRenderer.mainCamera() != null
         && MC.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE;
   }

   private int Е(int var1) {
      return this.а(var1, ThemeColorRole.MAIN);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.ЛЯ();
      this.К = 0.0;
      this.field_412__long = 0L;
      this.field_5f1f__double = 0.0;
      this.field_41e__double = 0.0;
      this.field_412__double = 0.0;
      this.field_42c__double = 0.0;
      this.field_413__List_1wvunsu.clear();
      this.field_42c__long = 0L;
      this.У = 0L;
      this.field_441__Vec3_1tpvibv = null;
      this.field_445__Vec3_1tpvibv = null;
      if (this.field_441__TextureTarget_1m9mgy2 != null) {
         this.field_441__TextureTarget_1m9mgy2.destroyBuffers();
         this.field_441__TextureTarget_1m9mgy2 = null;
      }

      this.Лд();
      this.Ль();
      this.ЛЬ();
      this.ЛФ();
      this.fogBlurRenderer.close();
      this.volumetricCloudRenderer.reset();
      this.rainRoofHeightmap.close();
      this.Лн();
      this.Лл();
      this.Л诶();
   }

   private int method_419__int() {
      if (this.radianceQualitySetting.is(хЩв)) {
         return 2;
      } else if (this.radianceQualitySetting.is(хЩж)) {
         return 4;
      } else {
         return this.radianceQualitySetting.is(хЩщ) ? 8 : 1;
      }
   }

   private Vector4f а(Vec3 var1, Vec3 var2, Matrix4f var3, Matrix4f var4) {
      Vec3 var5 = var1.subtract(var2);
      Vector4f var6 = new Vector4f((float)var5.x, (float)var5.y, (float)var5.z, 1.0F).mul(var4).mul(var3);
      if (var6.w <= 1.0E-4F) {
         return null;
      } else {
         var6.div(var6.w);
         return new Vector4f(var6.x * 0.5F + 0.5F, var6.y * 0.5F + 0.5F, 0.0F, 0.0F);
      }
   }

   private boolean method_41b_435__boolean() {
      return this.isEnabled() && !this.worldColorSetting.is(хЕо) && this.worldColorStrengthSetting.getValue() > 0.0F && MC.level != null;
   }

   private void а(RenderTarget var1, Matrix4f var2, Matrix4f var3, Vec3 var4, float var5, Vector4f var6) {
      if (this.field_441__Vec3_1tpvibv != null && this.field_445__Vec3_1tpvibv != null) {
         Vector4f var7 = this.а(this.field_441__Vec3_1tpvibv, var4, var2, var3);
         Vector4f var8 = this.а(this.field_445__Vec3_1tpvibv, var4, var2, var3);
         if (var7 != null && var8 != null) {
            MemoryStack var9 = MemoryStack.stackPush();

            try {
               ByteBuffer var10 = Std140Builder.onStack(var9, 48)
                  .putVec4(var7.x, var7.y, var8.x, var8.y)
                  .putVec4(var5, (float)var1.width / (float)Math.max(1, var1.height), 0.27F, 0.0F)
                  .putVec4(var6.x, var6.y, var6.z, 1.0F)
                  .get();
               if (this.field_43b__GpuBuffer_wss5np == null || this.field_43b__GpuBuffer_wss5np.isClosed()) {
                  this.field_43b__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> хЩч, 136, 48L);
               }

               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               var11.writeToBuffer(this.field_43b__GpuBuffer_wss5np.slice(), var10);
               RenderPass var12 = var11.createRenderPass(() -> хЩМ, var1.getColorTextureView(), Optional.empty());

               try {
                  var12.setPipeline(this.field_442__RenderPipeline_1e5847u);
                  var12.bindTexture(хЗЭ, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var12.setUniform(хЗЙ, this.field_43b__GpuBuffer_wss5np);
                  var12.draw(3, 1, 0, 0);
               } catch (Throwable var17) {
                  if (var12 != null) {
                     try {
                        var12.close();
                     } catch (Throwable var16) {
                        var17.addSuppressed(var16);
                     }
                  }

                  throw var17;
               }

               if (var12 != null) {
                  var12.close();
               }
            } catch (Throwable var18) {
               if (var9 != null) {
                  try {
                     var9.close();
                  } catch (Throwable var15) {
                     var18.addSuppressed(var15);
                  }
               }

               throw var18;
            }

            if (var9 != null) {
               var9.close();
            }
         }
      }
   }

   private void а(RenderTarget var1, CommandEncoder var2, Matrix4f var3, Matrix4f var4, DeltaTracker var5, int var6, int var7, float var8) {
      float var9 = ((float)(MC.level.getGameTime() % 240000L) + var5.getGameTimeDeltaPartialTick(false)) / 20.0F;
      float var10 = (float)Math.toRadians((double)(-MC.gameRenderer.mainCamera().yRot()));
      float var11 = (float)Math.toRadians((double)MC.gameRenderer.mainCamera().xRot());
      float var12 = var8;
      int var13 = this.skyShaderSetting.is(хЕК)
         ? 3
         : (this.skyShaderSetting.is(хЕ弟) ? 9 : (this.skyShaderSetting.is(хЕО) ? 12 : (this.skyShaderSetting.is(хЕВ) ? 13 : 11)));
      int var14 = ThemeEditor.Я(ThemeColorRole.MAIN) | 0xFF000000;
      int var15 = ThemeEditor.Я(ThemeColorRole.MAIN_TWO) | 0xFF000000;
      Vector4f var16 = ColorUtils.normalizedArgb(var14);
      Vector4f var17 = ColorUtils.normalizedArgb(var15);
      Vector4f var18 = ColorUtils.normalizedArgb(ColorUtils.lerpRgba(var14, var15, 0.5F));
      float var19 = this.method_41b_436__boolean() && this.starsSetting.getValue() ? 1.0F : 0.0F;
      float var20 = this.worldTimeSetting.getDayFraction(MC.level.getOverworldClockTime());
      float var21 = MC.level.getRainLevel(var5.getGameTimeDeltaPartialTick(false));
      float var22 = (float)(System.currentTimeMillis() % 1000000L) / 1000.0F;
      MemoryStack var23 = MemoryStack.stackPush();

      try {
         ByteBuffer var24 = Std140Builder.onStack(var23, 240)
            .putMat4f(this.field_429__Matrix4f_1s5ad83)
            .putMat4f(this.field_430__Matrix4f_1s5ad83)
            .putVec4(var10, var11, var12, var9)
            .putVec4((float)var6, (float)var7, (float)var13, this.shaderIntensitySetting.getValue())
            .putVec4(var16.x, var16.y, var16.z, var16.w)
            .putVec4(this.shaderSpeedSetting.getValue(), 0.999999F, 1.0F, var22)
            .putVec4(var17.x, var17.y, var17.z, var17.w)
            .putVec4(var18.x, var18.y, var18.z, var18.w)
            .putVec4(var19, var20, var21, 0.5222222F)
            .get();
         var2.writeToBuffer(this.field_41d__GpuBuffer_wss5np.slice(), var24);
         RenderPass var25 = var2.createRenderPass(() -> хЩ诶, this.field_429__TextureTarget_1m9mgy2.getColorTextureView(), Optional.empty());

         try {
            var25.setPipeline(this.field_414__RenderPipeline_1e5847u);
            var25.bindTexture(хЕк, var1.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var25.setUniform(хЕ3, this.field_41d__GpuBuffer_wss5np);
            var25.draw(3, 1, 0, 0);
         } catch (Throwable var30) {
            if (var25 != null) {
               try {
                  var25.close();
               } catch (Throwable var29) {
                  var30.addSuppressed(var29);
               }
            }

            throw var30;
         }

         if (var25 != null) {
            var25.close();
         }
      } catch (Throwable var31) {
         if (var23 != null) {
            try {
               var23.close();
            } catch (Throwable var28) {
               var31.addSuppressed(var28);
            }
         }

         throw var31;
      }

      if (var23 != null) {
         var23.close();
      }
   }

   private void method_35(int var1, int var2) {
      if (this.field_429__TextureTarget_1m9mgy2 == null) {
         this.field_429__TextureTarget_1m9mgy2 = new TextureTarget(хЕМ, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.field_429__TextureTarget_1m9mgy2.width != var1 || this.field_429__TextureTarget_1m9mgy2.height != var2) {
         this.field_429__TextureTarget_1m9mgy2.resize(var1, var2);
      }
   }

   public float method_442__float() {
      return this.fogEndSetting.getValue();
   }

   private void Е(Matrix4f var1, Matrix4f var2) {
      if (this.method_41b_448__boolean() && var1 != null && var2 != null) {
         long var3 = System.nanoTime();
         if (this.У == 0L) {
            this.Е(var3);
         }

         if (this.field_42c__long == 0L && var3 >= this.У) {
            this.а(MC.gameRenderer.mainCamera().position(), var3);
         }

         if (this.field_42c__long != 0L && !this.field_413__List_1wvunsu.isEmpty()) {
            float var5 = (float)(var3 - this.field_42c__long) / 2.0E9F;
            if (var5 >= 0.52F) {
               this.field_413__List_1wvunsu.clear();
               this.field_42c__long = 0L;
               this.field_441__Vec3_1tpvibv = null;
               this.field_445__Vec3_1tpvibv = null;
               this.Е(var3);
            } else {
               float var6 = е(var5);
               if (!(var6 <= 0.001F)) {
                  RenderTarget var7 = MC.gameRenderer.mainRenderTarget();
                  if (var7 != null && var7.getColorTexture() != null && var7.getDepthTexture() != null && !var7.getDepthTexture().isClosed()) {
                     Vec3 var8 = MC.gameRenderer.mainCamera().position();
                     int var9 = ThemeEditor.Я(ThemeColorRole.MAIN) | 0xFF000000;
                     int var10 = ColorUtils.lerpRgba(var9, ColorUtils.opaqueRgb(255, 255, 255), 0.28F);
                     int var11 = ColorUtils.lerpRgba(var9, ColorUtils.opaqueRgb(255, 255, 255), 0.72F);
                     Vector4f var12 = ColorUtils.normalizedArgb(var9);
                     Vector4f var13 = ColorUtils.normalizedArgb(var10);
                     Vector4f var14 = ColorUtils.normalizedArgb(var11);
                     this.а(var7, var1, var2, var8, var6, var12);
                     TextureTarget var15 = this.method_430__TextureTarget_1m9mgy2(var7.width, var7.height);
                     CommandEncoder var16 = RenderSystem.getDevice().createCommandEncoder();
                     float var17 = Ъ(var6);
                     var16.clearColorTexture(var15.getColorTexture(), new Vector4f(0.0F));
                     var15.copyDepthFrom(var7);
                     this.а(var15, var1, var2, var8, 0.34F, new Vector4f(var12.x, var12.y, var12.z, 1.0F), 0);
                     this.а(var15, var7, var9, var10, 3.8F * var17, 4.6F * var17);
                     this.а(var7, var1, var2, var8, 0.105F, new Vector4f(var13.x, var13.y, var13.z, var6), 1);
                     this.а(var7, var1, var2, var8, 0.034F, new Vector4f(var14.x, var14.y, var14.z, var6), 2);
                  }
               }
            }
         }
      } else {
         this.field_413__List_1wvunsu.clear();
         this.field_42c__long = 0L;
         this.У = 0L;
         this.field_441__Vec3_1tpvibv = null;
         this.field_445__Vec3_1tpvibv = null;
      }
   }

   private static float а(double var0, double var2) {
      return (float)(var0 - Math.floor(var0 / var2) * var2);
   }

   private void ЛЬ() {
      this.auroraRenderer.close();
      this.shineSkyRenderer.close();
      this.field_41e__long = -1L;
      if (this.field_429__TextureTarget_1m9mgy2 != null) {
         this.field_429__TextureTarget_1m9mgy2.destroyBuffers();
         this.field_429__TextureTarget_1m9mgy2 = null;
      }

      if (this.field_429__GpuBuffer_wss5np != null) {
         this.field_429__GpuBuffer_wss5np.close();
         this.field_429__GpuBuffer_wss5np = null;
      }

      if (this.field_41d__GpuBuffer_wss5np != null) {
         this.field_41d__GpuBuffer_wss5np.close();
         this.field_41d__GpuBuffer_wss5np = null;
      }

      if (this.field_430__GpuBuffer_wss5np != null) {
         this.field_430__GpuBuffer_wss5np.close();
         this.field_430__GpuBuffer_wss5np = null;
      }
   }

   public void а(Matrix4f var1, Matrix4f var2, DeltaTracker var3) {
      if (this.isEnabled()
         && this.volumetricCloudsSetting.getValue()
         && MC.level != null
         && MC.player != null
         && MC.gameRenderer != null
         && var3 != null
         && !RainModule.г5()
         && MC.level.dimensionType().hasSkyLight()) {
         Camera var4 = MC.gameRenderer.mainCamera();
         if (var4 != null && var4.getFluidInCamera() == FogType.NONE) {
            float var5 = var3.getGameTimeDeltaPartialTick(false);
            float var6 = (Float)var4.attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, var5) * (float) (Math.PI / 180.0);
            float var7 = this.weatherSetting.is(хЕл)
               ? 0.0F
               : (this.method_41b_422__boolean() ? this.weatherIntensitySetting.getValue() : MC.level.getRainLevel(var5));
            int var8 = this.cloudQualitySetting.is(хЕД) ? 2 : (this.cloudQualitySetting.is(хЕШ) ? 1 : 0);
            this.volumetricCloudRenderer
               .render(
                  MC.gameRenderer.mainRenderTarget(),
                  var1,
                  var2,
                  var4.position(),
                  this.cloudCountSetting.getValue() / 100.0F,
                  this.cloudSpeedSetting.getValue(),
                  var8,
                  var6,
                  var7,
                  MC.isPaused()
               );
         } else {
            this.volumetricCloudRenderer.close();
         }
      } else {
         this.volumetricCloudRenderer.close();
      }
   }

   public boolean method_41b_42e__boolean() {
      return this.isEnabled() && !this.worldTimeSetting.isVanilla();
   }

   private void Лл() {
      if (this.field_430__TextureTarget_1m9mgy2 != null) {
         this.field_430__TextureTarget_1m9mgy2.destroyBuffers();
         this.field_430__TextureTarget_1m9mgy2 = null;
      }
   }

   private void а(RenderTarget var1, Matrix4f var2, Matrix4f var3, Vec3 var4, float var5, Vector4f var6, int var7) {
      BufferBuilder var8 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
      Matrix4f var9 = new Matrix4f();

      for (AmbienceModule.FogRange var11 : this.field_413__List_1wvunsu) {
         Vec3 var12 = var11.start.subtract(var4);
         Vec3 var13 = var11.end.subtract(var4);
         Vec3 var14 = var13.subtract(var12);
         if (!(var14.lengthSqr() < 1.0E-8)) {
            Vec3 var15 = var12.add(var13).scale(0.5);
            Vec3 var16 = var15.lengthSqr() > 1.0E-8 ? var15.normalize() : new Vec3(0.0, 0.0, 1.0);
            Vec3 var17 = var14.normalize().cross(var16);
            var17 = var17.lengthSqr() < 1.0E-8 ? new Vec3(1.0, 0.0, 0.0) : var17.normalize();
            float var18 = (float)(2.0 * Math.max(1.0, var15.length()) / Math.max(1.0, (double)(Math.abs(var2.m11()) * (float)var1.height)));
            float var19 = var5 <= 0.1F ? 1.35F : 1.5F;
            float var20 = Math.max(var5 * var11.strength, var18 * var19);
            Vec3 var21 = var17.scale((double)var20);
            Vec3 var22 = var12.subtract(var21);
            Vec3 var23 = var12.add(var21);
            Vec3 var24 = var13.add(var21);
            Vec3 var25 = var13.subtract(var21);
            var8.addVertex(var9, (float)var22.x, (float)var22.y, (float)var22.z).setUv(-1.0F, 0.0F);
            var8.addVertex(var9, (float)var23.x, (float)var23.y, (float)var23.z).setUv(1.0F, 0.0F);
            var8.addVertex(var9, (float)var24.x, (float)var24.y, (float)var24.z).setUv(1.0F, 1.0F);
            var8.addVertex(var9, (float)var25.x, (float)var25.y, (float)var25.z).setUv(-1.0F, 1.0F);
         }
      }

      MeshData var32 = var8.buildOrThrow();

      try {
         MemoryStack var33 = MemoryStack.stackPush();

         try {
            DrawState var34 = var32.drawState();
            AutoStorageIndexBuffer var35 = RenderSystem.getSequentialBuffer(var34.primitiveTopology());
            GpuBuffer var36 = var35.getBuffer(var34.indexCount());
            ByteBuffer var37 = Std140Builder.onStack(var33, 144).putMat4f(var2).putMat4f(var3).putVec4(var6).get();
            ByteBuffer var38 = var32.vertexBuffer();
            int var40 = var38.remaining();
            GpuBuffer var41 = this.method_430__GpuBuffer_wss5np(var7, var40);
            GpuBuffer var42 = this.method_430__GpuBuffer_wss5np(var7);
            CommandEncoder var43 = RenderSystem.getDevice().createCommandEncoder();
            var43.writeToBuffer(var41.slice(0L, (long)var40), var38);
            var43.writeToBuffer(var42.slice(), var37);
            RenderPass var44 = var43.createRenderPass(
               () -> хЩ6, var1.getColorTextureView(), Optional.empty(), var1.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               var44.setPipeline(var7 == 2 ? this.field_413__RenderPipeline_1e5847u : this.field_440__RenderPipeline_1e5847u);
               var44.setUniform(хЗ诶, var42);
               var44.setVertexBuffer(0, var41.slice());
               var44.setIndexBuffer(var36, var35.type());
               var44.drawIndexed(var34.indexCount(), 1, 0, 0, 0);
            } catch (Throwable var29) {
               if (var44 != null) {
                  try {
                     var44.close();
                  } catch (Throwable var28) {
                     var29.addSuppressed(var28);
                  }
               }

               throw var29;
            }

            if (var44 != null) {
               var44.close();
            }
         } catch (Throwable var30) {
            if (var33 != null) {
               try {
                  var33.close();
               } catch (Throwable var27) {
                  var30.addSuppressed(var27);
               }
            }

            throw var30;
         }

         if (var33 != null) {
            var33.close();
         }
      } catch (Throwable var31) {
         if (var32 != null) {
            try {
               var32.close();
            } catch (Throwable var26) {
               var31.addSuppressed(var26);
            }
         }

         throw var31;
      }

      if (var32 != null) {
         var32.close();
      }
   }

   private void method_37__void(String var1) {
      var1 = 弟(var1);

      for (SettingOption var3 : this.skyShaderSetting.getValue()) {
         if (var3.getName().equals(var1)) {
            this.skyShaderSetting.select(var3);
            return;
         }
      }
   }

   public float method_423__float() {
      if (!this.method_41b_42e__boolean()) {
         return 1.0F;
      } else {
         String var1 = this.worldTimeSetting.getSelectedOption().getName();

         return switch (var1) {
            case "День" -> 1.0F;
            case "Вечер" -> 0.82F;
            case "Утро" -> 0.74F;
            case "Закат" -> 0.46F;
            case "Ночь" -> 0.0F;
            default -> Т(Math.floorMod(this.worldTimeSetting.getWorldTime(this.б), 24000L));
         };
      }
   }

   private static float е(float var0) {
      if (var0 < 0.045F) {
         return Ъ(var0 / 0.045F);
      } else if (var0 < 0.095F) {
         return 1.0F;
      } else if (var0 < 0.165F) {
         float var2 = Ъ((var0 - 0.095F) / 0.07F);
         return Mth.lerp(var2, 1.0F, 0.58F);
      } else if (var0 < 0.52F) {
         float var1 = Ъ((var0 - 0.165F) / 0.355F);
         return 0.58F * (1.0F - var1);
      } else {
         return 0.0F;
      }
   }

   public boolean method_439__boolean() {
      return this.isEnabled() && this.fogSetting.is(сцх);
   }

   private boolean method_41b_42a__boolean() {
      return !this.skyShaderSetting.is(хЩс);
   }

   private static boolean Т(Camera var0) {
      if (var0 == null) {
         return false;
      } else {
         FogType var1 = var0.getFluidInCamera();
         return var1 == FogType.NONE || var1 == FogType.WATER;
      }
   }

   public float method_42d__float() {
      return this.fogStartSetting.getValue();
   }

   private int Ю(int var1) {
      int var2 = this.Е(var1);
      return this.method_41b_37__boolean() && this.useThemeColorSetting.getValue() ? ColorUtils.lerpRgba(var1, var2, 0.4F) : var2;
   }

   public boolean method_444__boolean() {
      return this.isEnabled() && this.weatherSetting.is(сцф);
   }

   private final class AmbientLoop extends AbstractTickableSoundInstance {
      private final ClientLevel Г;
      private static final float З7у = 0.85F;
      private static final float З7I = 0.2F;

      private void finish() {
         this.stop();
      }

      private AmbientLoop(Vec3 var2) {
         Objects.requireNonNull(AmbienceModule.this);
         super(SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.MASTER, RandomSource.create());
         this.Г = MinecraftAccess.MC.level;
         this.x = var2.x;
         this.y = var2.y;
         this.z = var2.z;
         this.volume = AmbienceModule.this.thunderVolumeSetting.getValue();
         this.pitch = 0.85F + this.random.nextFloat() * 0.2F;
         this.attenuation = Attenuation.NONE;
      }

      public void tick() {
         if (MinecraftAccess.MC.level == this.Г && AmbienceModule.this.method_41b_448__boolean() && AmbienceModule.this.thunderSoundsSetting.getValue()) {
            this.volume = AmbienceModule.this.thunderVolumeSetting.getValue();
         } else {
            this.stop();
         }
      }
   }

   private static record FogRange(Vec3 start, Vec3 end, float strength) {
   }
}
