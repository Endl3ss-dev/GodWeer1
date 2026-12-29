package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.IndexType;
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
import sg.ec.compat.AutoStorageIndexBuffer;
import sg.ec.compat.FilterMode;
import sg.ec.compat.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import sg.ec.compat.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class JumpCircleModule extends Module {
   private static final String ЗДя = new String("dimasik");
   private static final String MODULE_NAME = new String("JumpCircle");
   private static final int рО = 200;
   private static final String MODULE_DESCRIPTION = new String("Создаёт визуальный эффект при прыжке");
   private static final int рВ = 0;
   private static final int рЬ = 0;
   private static final int рУ = 0;
   private static final int рб = 0;
   private final ModeSetting shapeSetting;
   private final SliderSetting effectDurationSetting;
   private final SliderSetting particleSpeedSetting;
   private final JumpLogoRenderer jumpLogoRenderer;
   private final SliderSetting radiusSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting glowColorSetting;
   private final BooleanSetting distortionSetting;
   private final SliderSetting distortionStrengthSetting;
   private final SliderSetting Щ2;
   private final SliderSetting secondaryCircleRadiusSetting;
   private final BooleanSetting glassSetting;
   private final ModeSetting animationSetting;
   private final SliderSetting Щ8;
   private final SliderSetting rangeSetting;
   private final ModeSetting colorModeSetting;
   private final ColorSetting primaryColorSetting;
   private final ColorSetting 诶;
   private final BooleanSetting deepLightSetting;
   private final SliderSetting timeSetting;
   private final SliderSetting sizeSetting;
   private final ModeSetting animationTypeSetting;
   private final SliderSetting waveStrengthSetting;
   private final SliderSetting waveThicknessSetting;
   private final SliderSetting saturationSetting;
   private final BooleanSetting turbulenceSetting;
   private final SliderSetting turbulenceStrengthSetting;
   private final BooleanSetting waveGlowSetting;
   private final SliderSetting glowHeightSetting;
   private final SliderSetting glowWidthSetting;
   private final SliderSetting glowColorStrengthSetting;
   private final SliderSetting glowOpacitySetting;
   private final SliderSetting colorStrengthSetting;
   private final ModeSetting waveColorModeSetting;
   private final BooleanSetting Н2;
   private final ColorSetting waveColorSetting;
   private final ColorSetting secondaryWaveColorSetting;
   private final List<JumpCircleModule.WaveParticle> ЗI;
   private final List<JumpCircleModule.BurstState> Зы;
   private final List<JumpCircleModule.TimedParticle> Зш;
   private final List<JumpCircleModule.CircleState> Зц;
   private final List<JumpCircleModule.RingState> НЕ;
   private final RenderPipeline ЗМ;
   private final RenderPipeline Зч;
   private final RenderPipeline Зп;
   private final RenderPipeline ЗЫ;
   private final RenderPipeline З诶;
   private final RenderPipeline ЗБ;
   private final RenderPipeline З西;
   private final RenderPipeline ЗК;
   private final RenderPipeline З弟;
   private final RenderPipeline ЗО;
   private boolean фН;
   private boolean фЩ;
   private boolean фа;
   private long хЬ;
   private AbstractTexture field_41d__AbstractTexture_1jlv3d;
   private AbstractTexture Щ;
   private TextureTarget н;
   private TextureTarget field_5f;
   private final Matrix4f field_897f__Matrix4f_1s5ad83;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String ЗД2 = new String("Форма");
   private final int[] 弟;
   private static final String ЗД6 = new String("Круг");
   private static final String ЗД8 = new String("Ромб");
   private static final String ЗДю = new String("Молния");
   private static final String ЗДм = new String("Круг 2");
   private static final String ЗДь = new String("Пиявки");
   private static final String ЗДи = new String("Гибкий");
   private static final String ЗДе = new String("Логотип");
   private static final String ЗДМ = new String("Время эффекта");
   private static final float ЗДч = 2.8F;
   private static final float ЗДп = 1.5F;
   private static final float ЗДЫ = 4.5F;
   private static final float ЗД诶 = 0.1F;
   private static final String ЗДБ = new String("Скорость частиц");
   private static final float ЗД西 = 3.0F;
   private static final float ЗДК = 0.1F;
   private static final String ЗД弟 = new String("Радиус");
   private static final float ЗДО = 1.5F;
   private static final float ЗДВ = 0.1F;
   private static final String ЗДЬ = new String("Авто цвет под тему");
   private static final String ЗДУ = new String("Цвет свечения");
   private static final int ЗДб = -1661312;
   private static final String ЗДС = new String("Искажение");
   private static final String ЗДд = new String("Сила искажения");
   private static final float ЗДИ = 18.0F;
   private static final float ЗД9 = 3.0F;
   private static final float ЗДк = 40.0F;
   private static final String ЗД3 = new String("Время жизни");
   private static final float ЗД衣 = 15.0F;
   private static final float ЗДХ = 15.0F;
   private static final float ЗД1 = 50.0F;
   private static final String ЗДн = new String("Радиус Круг 2");
   private static final float ЗД_ = 1.25F;
   private static final float ЗД0 = 0.5F;
   private static final float ЗДу = 2.5F;
   private static final float ЗДI = 0.1F;
   private static final String ЗДы = new String("Стекло");
   private static final String ЗДш = new String("Анимация");
   private static final String ЗДц = new String("FadeOutRotate");
   private static final String ЗШЕ = new String("FadeInOutRotate");
   private static final String ЗШЗ = new String("FadeInExponent");
   private static final String ЗШН = new String("Время жизни");
   private static final float ЗШЩ = 3500.0F;
   private static final float ЗШа = 500.0F;
   private static final float ЗШс = 5000.0F;
   private static final float ЗШх = 100.0F;
   private static final String ЗШ必 = new String("Дальность");
   private static final float ЗШП = 3.0F;
   private static final float ЗШф = 0.1F;
   private static final String ЗШл = new String("Режим цвета");
   private static final String ЗШД = new String("Радуга");
   private static final String ЗШШ = new String("Клиент");
   private static final String ЗШР = new String("Свой");
   private static final String ЗШз = new String("Свой+Fade");
   private static final String ЗШр = new String("Цвет 1");
   private static final int ЗШГ = -45056;
   private static final String ЗШт = new String("Цвет 2");
   private static final String ЗША = new String("Глубокий свет");
   private static final String ЗШг = new String("Время");
   private static final float ЗШЖ = 1500.0F;
   private static final float ЗШЭ = 500.0F;
   private static final float ЗШЙ = 5000.0F;
   private static final float ЗШФ = 50.0F;
   private static final String ЗШЮ = new String("Размер");
   private static final float ЗШъ = 3.0F;
   private static final float ЗШЛ = 0.5F;
   private static final float ЗШO = 3.0F;
   private static final float ЗШТ = 0.1F;
   private static final String ЗШЧ = new String("Тип анимации");
   private static final String ЗШв = new String("Эластичная");
   private static final String ЗШж = new String("Обычная");
   private static final String ЗШщ = new String("Назад");
   private static final String ЗШ7 = new String("Сила волны");
   private static final float ЗШl = 0.2F;
   private static final float ЗШо = 3.0F;
   private static final float ЗШЪ = 0.1F;
   private static final String ЗШй = new String("Толщина волны");
   private static final float ЗШЯ = 0.5F;
   private static final float ЗШЦ = 0.3F;
   private static final float ЗШ4 = 0.8F;
   private static final float ЗШя = 0.05F;
   private static final String ЗШ5 = new String("Насыщенность");
   private static final float ЗШэ = -1.0F;
   private static final float ЗШ2 = 0.05F;
   private static final String ЗШ6 = new String("Турбулентность");
   private static final String ЗШ8 = new String("Сила турбулентности");
   private static final float ЗШю = 0.5F;
   private static final float ЗШм = 0.1F;
   private static final float ЗШь = 0.1F;
   private static final String ЗШи = new String("Свечение волны");
   private static final String ЗШе = new String("Высота свечения");
   private static final float ЗШМ = 22.0F;
   private static final float ЗШч = 15.0F;
   private static final float ЗШп = 45.0F;
   private static final String ЗШЫ = new String("Ширина свечения");
   private static final float ЗШ诶 = 18.0F;
   private static final float ЗШБ = 10.0F;
   private static final float ЗШ西 = 30.0F;
   private static final String ЗШК = new String("Сила цвета свечения");
   private static final float ЗШ弟 = 70.0F;
   private static final float ЗШО = 30.0F;
   private static final float ЗШВ = 100.0F;
   private static final String ЗШЬ = new String("Прозрачность свечения");
   private static final float ЗШУ = 60.0F;
   private static final float ЗШб = 20.0F;
   private static final float ЗШС = 80.0F;
   private static final String ЗШд = new String("Сила цвета");
   private static final float ЗШИ = 55.0F;
   private static final float ЗШ9 = 100.0F;
   private static final String ЗШк = new String("Режим цвета волны");
   private static final String ЗШ3 = new String("Радуга");
   private static final String ЗШ衣 = new String("Клиент");
   private static final String ЗШХ = new String("Свой");
   private static final String ЗШ1 = new String("Второй цвет");
   private static final String ЗШн = new String("Цвет волны");
   private static final String ЗШ_ = new String("Цвет волны 2");
   private static final int ЗШ0 = -1661312;
   private static final String ЗШу = new String("dimasik/jump_circle");
   private static final String ЗШI = new String("dead_chams");
   private static final String ЗШы = new String("dead_chams");
   private static final String ЗШш = new String("Sampler0");
   private static final String ЗШц = new String("dimasik/jump_circle_zenith");
   private static final String ЗРЕ = new String("dead_chams");
   private static final String ЗРЗ = new String("dead_chams");
   private static final String ЗРН = new String("Sampler0");
   private static final String ЗРЩ = new String("dimasik/jump_circle_zenith_glass");
   private static final String ЗРа = new String("Globals");
   private static final String ЗРс = new String("jump_frost");
   private static final String ЗРх = new String("jump_frost");
   private static final String ЗР必 = new String("Sampler0");
   private static final String ЗРП = new String("dimasik/jump_circle_distortion");
   private static final String ЗРф = new String("jump_circle");
   private static final String ЗРл = new String("jump_circle_distortion");
   private static final String ЗРД = new String("JumpDistortion");
   private static final String ЗРШ = new String("SceneSampler");
   private static final String ЗРР = new String("dimasik/jump_circle_distortion_glow");
   private static final String ЗРз = new String("jump_circle");
   private static final String ЗРр = new String("jump_circle_glow");
   private static final String ЗРГ = new String("dimasik/jump_diamond");
   private static final String ЗРт = new String("jump_circle");
   private static final String ЗРА = new String("jump_diamond");
   private static final String ЗРг = new String("dimasik/jump_logo_fill");
   private static final String ЗРЖ = new String("jump_circle");
   private static final String ЗРЭ = new String("jump_logo_fill");
   private static final String ЗРЙ = new String("Sampler0");
   private static final String ЗРФ = new String("dimasik/jump_magnetic_logo");
   private static final String ЗРЮ = new String("jump_circle");
   private static final String ЗРъ = new String("jump_magnetic_logo");
   private static final String ЗРЛ = new String("dimasik/jump_lightning");
   private static final String ЗРO = new String("jump_circle");
   private static final String ЗРТ = new String("jump_lightning");
   private static final String ЗРЧ = new String("dimasik/jump_flex");
   private static final String ЗРв = new String("hands_fullscreen");
   private static final String ЗРж = new String("jump_flex");
   private static final String ЗРщ = new String("JumpFlex");
   private static final String ЗР7 = new String("SceneSampler");
   private static final String ЗРl = new String("DepthSampler");
   private static final String ЗРо = new String("Логотип");
   private static final String ЗРЪ = new String("Логотип");
   private static final String ЗРй = new String("Логотип");
   private static final String ЗРЯ = new String("Молния");
   private static final String ЗРЦ = new String("Ромб");
   private static final String ЗР4 = new String("Круг 2");
   private static final String ЗРя = new String("Пиявки");
   private static final String ЗР5 = new String("Гибкий");
   private static final String ЗРэ = new String("FadeInOutRotate");
   private static final String ЗР2 = new String("FadeInExponent");
   private static final float ЗР6 = 0.5F;
   private static final float ЗР8 = 0.5F;
   private static final double ЗРю = 90.0;
   private static final float ЗРм = 1.70158F;
   private static final double ЗРь = 3.0;
   private static final double ЗРи = 2.0;
   private static final float ЗРе = 0.5F;
   private static final double ЗРМ = -90.0;
   private static final float ЗРч = 0.003921569F;
   private static final float ЗРп = 0.02F;
   private static final float ЗРЫ = 0.6F;
   private static final float ЗР诶 = 199.5F;
   private static final float ЗРБ = 199.0F;
   private static final float ЗР西 = 0.15F;
   private static final float ЗРК = 40.0F;
   private static final float ЗР弟 = 4.0F;
   private static final float ЗРО = 12.0F;
   private static final float ЗРВ = 255.0F;
   private static final float ЗРЬ = 1.5F;
   private static final float ЗРУ = 0.5F;
   private static final float ЗРб = 0.5F;
   private static final float ЗРС = 0.001F;
   private static final String ЗРд = new String("Sampler0");
   private static final String ЗРИ = new String("Клиент");
   private static final String ЗР9 = new String("Свой");
   private static final String ЗРк = new String("Свой+Fade");
   private static final float ЗР3 = 255.0F;
   private static final float ЗР衣 = 255.0F;
   private static final float ЗРХ = 255.0F;
   private static final float ЗР1 = 0.08F;
   private static final float ЗРн = 300.0F;
   private static final float ЗР_ = 0.5F;
   private static final float ЗР0 = 8.0F;
   private static final float ЗРу = 360.0F;
   private static final float ЗРI = 360.0F;
   private static final float ЗРы = 0.65F;
   private static final int ЗРш = -16777216;
   private static final float ЗРц = 255.0F;
   private static final float ЗзЕ = 0.125F;
   private static final float ЗзЗ = 0.001F;
   private static final float ЗзН = 0.5F;
   private static final float ЗзЩ = 0.5F;
   private static final float Зза = -2.0F;
   private static final double Ззс = 2.0;
   private static final double Ззх = 2.0;
   private static final float Зз必 = (float) (Math.PI * 4.0 / 9.0);
   private static final float ЗзП = 0.5F;
   private static final double Ззф = 2.0;
   private static final float Ззл = 20.0F;
   private static final float ЗзД = 10.0F;
   private static final float ЗзШ = 20.0F;
   private static final double ЗзР = 11.125;
   private static final double Ззз = 2.0;
   private static final double Ззр = 2.0;
   private static final float ЗзГ = -20.0F;
   private static final float Ззт = 10.0F;
   private static final float ЗзА = 20.0F;
   private static final double Ззг = 11.125;
   private static final double ЗзЖ = 2.0;
   private static final float ЗзЭ = 0.5F;
   private static final double ЗзЙ = 2.0;
   private static final float ЗзФ = 20.0F;
   private static final float ЗзЮ = 10.0F;
   private static final double Ззъ = 2.0;
   private static final double ЗзЛ = 2.0;
   private static final double ЗзO = 2.0;
   private static final float ЗзТ = -20.0F;
   private static final float ЗзЧ = 10.0F;
   private static final double Ззв = 2.0;
   private static final float Ззж = (float) (Math.PI * 2.0 / 3.0);
   private static final double Ззщ = 2.0;
   private static final float Зз7 = -10.0F;
   private static final float Ззl = 10.0F;
   private static final double Ззо = 0.75;
   private static final float ЗзЪ = 1.70158F;
   private static final double Ззй = 3.0;
   private static final double ЗзЯ = 2.0;
   private static final float ЗзЦ = 2.5F;
   private static final float Зз4 = 1250.0F;
   private static final float Ззя = 0.34F;
   private static final float Зз5 = 0.66F;
   private static final float Ззэ = 0.34F;
   private static final float Зз2 = 0.4F;
   private static final float Зз6 = (float) Math.PI;
   private static final float Зз8 = 0.035F;
   private static final float Ззю = 0.28F;
   private static final float Ззм = 0.38F;
   private static final float Ззь = (float) Math.PI;
   private static final float Ззи = 0.012F;
   private static final float Ззе = 0.14F;
   private static final float ЗзМ = 0.86F;
   private static final float Ззч = 0.15F;
   private static final float Ззп = 0.55F;
   private static final float ЗзЫ = 1.4F;
   private static final float Зз诶 = 72.0F;
   private static final float ЗзБ = 0.06F;
   private static final long Зз西 = 1000000L;
   private static final float ЗзК = 1000.0F;
   private static final float Зз弟 = 1.5F;
   private static final float ЗзО = 1.5F;
   private static final String ЗзВ = new String("SceneSampler");
   private static final String ЗзЬ = new String("JumpDistortion");
   private static final String ЗзУ = new String("Sampler0");
   private static final String Ззб = new String("jump-circle-distortion-scene");
   private static final float ЗзС = 2.5F;
   private static final float Ззд = 1250.0F;
   private static final float ЗзИ = 0.34F;
   private static final float Зз9 = 0.66F;
   private static final float Ззк = 0.34F;
   private static final float Зз3 = 0.4F;
   private static final float Зз衣 = (float) Math.PI;
   private static final float ЗзХ = 0.035F;
   private static final float Зз1 = 0.28F;
   private static final float Ззн = 0.38F;
   private static final float Зз_ = (float) Math.PI;
   private static final float Зз0 = 0.012F;
   private static final float Ззу = 0.14F;
   private static final float ЗзI = 0.86F;
   private static final float Ззы = 0.15F;
   private static final float Ззш = 0.55F;
   private static final float Ззц = 72.0F;
   private static final float ЗрЕ = 0.06F;
   private static final long ЗрЗ = 100000L;
   private static final float ЗрН = 1000.0F;
   private static final float ЗрЩ = 1550.0F;
   private static final float Зра = 0.4F;
   private static final float Зрс = 0.05F;
   private static final float Зрх = 0.58F;
   private static final float Зр必 = 0.42000002F;
   private static final float ЗрП = 0.85F;
   private static final float Зрф = 0.15F;
   private static final float Зрл = 42.0F;
   private static final float ЗрД = 0.01F;
   private static final float ЗрШ = 0.001F;
   private static final float ЗрР = 0.001F;
   private static final float Зрз = 0.26F;
   private static final float Зрр = 0.03F;
   private static final float ЗрГ = 0.26F;
   private static final float Зрт = 0.03F;
   private static final float ЗрА = 0.5F;
   private static final float Зрг = 0.45F;
   private static final float ЗрЖ = 1.9F;
   private static final float ЗрЭ = 1.6F;
   private static final float ЗрЙ = 1.6F;
   private static final float ЗрФ = 0.001F;
   private static final float ЗрЮ = 0.001F;
   private static final String Зръ = new String("Sampler0");
   private static final double ЗрЛ = 1.0E-4;
   private static final double ЗрO = 0.03;
   private static final double ЗрТ = 0.5;
   private static final double ЗрЧ = 0.5;
   private static final double Зрв = 0.5;
   private static final double Зрж = 0.5;
   private static final double Зрщ = 0.5;
   private static final double Зр7 = 0.5;
   private static final double Зрl = 0.5;
   private static final double Зро = 0.5;
   private static final double ЗрЪ = 0.01;
   private static final long Зрй = 80L;
   private static final double ЗрЯ = 0.001;
   private static final String ЗрЦ = new String("Логотип");
   private static final String Зр4 = new String("Молния");
   private static final String Зря = new String("Пиявки");
   private static final String Зр5 = new String("Круг 2");
   private static final String Зрэ = new String("Гибкий");
   private static final float Зр2 = 0.5F;
   private static final double Зр6 = 2.0;
   private static final double Зр8 = 8.0;
   private static final long Зрю = 100L;
   private static final float Зрм = 3.0F;
   private static final int Зрь = 16777215;
   private static final float Зри = 0.2F;
   private static final double Зре = 0.999;
   private static final double ЗрМ = 0.999;
   private static final double Зрч = 0.3;
   private static final double Зрп = 2.8F;
   private static final double ЗрЫ = 0.6;
   private static final double Зр诶 = 4.0;
   private static final double ЗрБ = 4.0;
   private static final double Зр西 = 0.05;
   private static final double ЗрК = 0.5;
   private static final double Зр弟 = 2.8F;
   private static final double ЗрО = 4.0;
   private static final double ЗрВ = 0.6;
   private static final double ЗрЬ = 0.05;
   private static final double ЗрУ = 0.2;
   private static final double Зрб = 0.5;
   private static final double ЗрС = 0.5;
   private static final double Зрд = 5.8F;
   private static final double ЗрИ = 0.5;
   private static final double Зр9 = 0.5;
   private static final double Зрк = 0.5;
   private static final double Зр3 = 0.5;
   private static final double Зр衣 = 0.02;
   private static final double ЗрХ = 0.02;
   private static final float Зр1 = 0.5F;
   private static final double Зрн = 2.0;
   private static final float Зр_ = -2.55F;
   private static final float Зр0 = 5.8F;
   private static final double Зру = 2.55F;
   private static final double ЗрI = 2.8F;
   private static final float Зры = 0.04F;
   private static final float Зрш = 1.0E-4F;
   private static final float Зрц = 1.0E-4F;
   private static final float ЗГЕ = 1.0E-4F;
   private static final float ЗГЗ = 0.5F;
   private static final float ЗГН = 0.5F;
   private static final float ЗГЩ = 0.5F;
   private static final float ЗГа = 0.5F;
   private static final float ЗГс = 1.05F;
   private static final float ЗГх = 1.9F;
   private static final float ЗГ必 = 0.5F;
   private static final float ЗГП = 0.5F;
   private static final float ЗГф = 0.72F;
   private static final float ЗГл = (float) (Math.PI * 2);
   private static final float ЗГД = 48.0F;
   private static final float ЗГШ = -Float.MAX_VALUE;
   private static final float ЗГР = 0.35F;
   private static final float ЗГз = -Float.MAX_VALUE;
   private static final float ЗГр = 0.35F;
   private static final double ЗГГ = 2.3;
   private static final double ЗГт = 1.7;
   private static final double ЗГА = 1.1;
   private static final float ЗГг = 0.9F;
   private static final double ЗГЖ = 1.3;
   private static final double ЗГЭ = 2.9;
   private static final double ЗГЙ = 2.6;
   private static final float ЗГФ = 1.3F;
   private static final double ЗГЮ = 3.7;
   private static final double ЗГъ = 0.9;
   private static final double ЗГЛ = 1.8;
   private static final float ЗГO = 0.6F;
   private static final float ЗГТ = 3.0F;
   private static final float ЗГЧ = 0.45F;
   private static final float ЗГв = 0.12F;
   private static final float ЗГж = 2.6F;
   private static final float ЗГщ = 1.3F;
   private static final float ЗГ7 = 0.05F;
   private static final float ЗГl = 0.55F;
   private static final float ЗГо = 0.8F;
   private static final float ЗГЪ = 0.3F;
   private static final float ЗГй = 0.85F;
   private static final float ЗГЯ = 1.05F;
   private static final float ЗГЦ = 0.82F;
   private static final float ЗГ4 = 0.18F;
   private static final double ЗГя = 1.9;
   private static final double ЗГ5 = 7.3;
   private static final double ЗГэ = 1.6;
   private static final double ЗГ2 = 2.1;
   private static final double ЗГ6 = 3.1;
   private static final float ЗГ8 = 1.4F;
   private static final float ЗГю = 1.0E-4F;
   private static final float ЗГм = 1.0E-4F;
   private static final float ЗГь = 0.5F;
   private static final float ЗГи = 0.5F;
   private static final float ЗГе = 0.5F;
   private static final float ЗГМ = 0.5F;
   private static final float ЗГч = (float) (Math.PI * 2);
   private static final float ЗГп = 48.0F;
   private static final double ЗГЫ = 1.1;
   private static final float ЗГ诶 = 4.0F;
   private static final float ЗГБ = 4.0F;
   private static final float ЗГ西 = 6.0F;
   private static final float ЗГК = 6.0F;
   private static final float ЗГ弟 = 360.0F;
   private static final float ЗГО = 48.0F;
   private static final double ЗГВ = Math.PI;
   private static final float ЗГЬ = 0.001F;
   private static final float ЗГУ = 0.001F;
   private static final float ЗГб = 1000.0F;
   private static final String ЗГС = new String("Sampler0");
   private static final String ЗГд = new String("Sampler0");
   private static final float ЗГИ = 6.0F;
   private static final float ЗГ9 = 15.0F;
   private static final float ЗГк = 10.0F;
   private static final float ЗГ3 = 0.04F;
   private static final float ЗГ衣 = 0.018F;
   private static final float ЗГХ = 0.1F;
   private static final float ЗГ1 = 0.3F;
   private static final float ЗГн = 0.75F;
   private static final float ЗГ_ = 0.15F;
   private static final float ЗГ0 = 45.0F;
   private static final long ЗГу = 100000L;
   private static final float ЗГI = 1000.0F;
   private static final float ЗГы = 0.01F;
   private static final float ЗГш = 100.0F;
   private static final float ЗГц = 0.6F;
   private static final float ЗтЕ = 100.0F;
   private static final float ЗтЗ = 0.05F;
   private static final float ЗтН = 5.0F;
   private static final float ЗтЩ = 100.0F;
   private static final float Зта = 0.05F;
   private static final float Зтс = 5.0F;
   private static final float Зтх = 100.0F;
   private static final float Зт必 = 100.0F;
   private static final String ЗтП = new String("SceneSampler");
   private static final String Зтф = new String("DepthSampler");
   private static final String Зтл = new String("JumpFlex");
   private static final String ЗтД = new String("Назад");
   private static final String ЗтШ = new String("Обычная");
   private static final String ЗтР = new String("Радуга");
   private static final float Зтз = 8.0F;
   private static final float Зтр = 360.0F;
   private static final float ЗтГ = 360.0F;
   private static final int Зтт = -16777216;
   private static final String ЗтА = new String("Клиент");
   private static final String Зтг = new String("Свой");
   private static final int ЗтЖ = -16777216;
   private static final int ЗтЭ = -16777216;
   private static final long ЗтЙ = 8L;
   private static final long ЗтФ = 360L;
   private static final float ЗтЮ = 180.0F;
   private static final String Зтъ = new String("Свой");
   private static final String ЗтЛ = new String("jump-flex-scene");
   private static final float ЗтO = 255.0F;
   private static final float ЗтТ = 255.0F;
   private static final float ЗтЧ = 255.0F;
   private static final double Зтв = 3.0E7;
   private static final String Зтж = new String("jumpFlexWave");
   private static final String Зтщ = new String("jumpFlexWaveUniforms");
   private static final String Зт7 = new String("jumpCircle2");
   private static final String Зтl = new String("jumpCircleZenithGlass");
   private static final String Зто = new String("jumpCircle2");
   private static final String ЗтЪ = new String("jumpShape");
   private static final String Зтй = new String("jumpShapeVertices");
   private static final String ЗтЯ = new String("jumpCircle");
   private static final String ЗтЦ = new String("jumpCircleDistortionGlow");
   private static final String Зт4 = new String("jumpCircleDistortion");
   private static final String Зтя = new String("jumpCircleDistortionUniforms");
   private static final String Зт5 = new String("jumpCircleVertices");
   private static final String Зтэ = new String("jumpLeeches");
   private static final String Зт2 = new String("jumpLeeches");
   private static final String Зт6 = new String("Гибкий");
   private static final String Зт8 = new String("Свой");
   private static final String Зтю = new String("Гибкий");
   private static final String Зтм = new String("Свой");
   private static final String Зть = new String("Гибкий");
   private static final String Зти = new String("Свой");
   private static final String Зте = new String("Гибкий");
   private static final String ЗтМ = new String("Гибкий");
   private static final String Зтч = new String("Гибкий");
   private static final String Зтп = new String("Гибкий");
   private static final String ЗтЫ = new String("Гибкий");
   private static final String Зт诶 = new String("Гибкий");
   private static final String ЗтБ = new String("Гибкий");
   private static final String Зт西 = new String("Гибкий");
   private static final String ЗтК = new String("Гибкий");
   private static final String Зт弟 = new String("Гибкий");
   private static final String ЗтО = new String("Гибкий");
   private static final String ЗтВ = new String("Гибкий");
   private static final String ЗтЬ = new String("Гибкий");
   private static final String ЗтУ = new String("Гибкий");
   private static final String Зтб = new String("Гибкий");
   private static final String ЗтС = new String("Пиявки");
   private static final String Зтд = new String("Пиявки");
   private static final String ЗтИ = new String("Свой+Fade");
   private static final String Зт9 = new String("Пиявки");
   private static final String Зтк = new String("Свой");
   private static final String Зт3 = new String("Свой+Fade");
   private static final String Зт衣 = new String("Пиявки");
   private static final String ЗтХ = new String("Пиявки");
   private static final String Зт1 = new String("Пиявки");
   private static final String Зтн = new String("Пиявки");
   private static final String Зт_ = new String("Круг 2");
   private static final String Зт0 = new String("Круг 2");
   private static final String Зту = new String("Круг 2");
   private static final String ЗтI = new String("Круг");
   private static final String Зты = new String("Круг");
   private static final String Зтш = new String("Пиявки");
   private static final String Зтц = new String("Гибкий");
   private static final String ЗАЕ = new String("Пиявки");
   private static final String ЗАЗ = new String("Гибкий");
   private static final String ЗАН = new String("Пиявки");
   private static final String ЗАЩ = new String("Круг 2");
   private static final String ЗАа = new String("Гибкий");
   private static final String ЗАс = new String("Логотип");
   private static final String ЗАх = new String("Логотип");
   private static final String ЗА必 = new String("dimasik");
   private static final String ЗАП = new String("icons/world_render/circle2.png");
   private static final String ЗАф = new String("dimasik");
   private static final String ЗАл = new String("textures/jumpcircles/zenith_circle.png");
   private static final ResourceLocation ЕН = ResourceLocation.fromNamespaceAndPath(ЗА必, ЗАП);
   private static final ResourceLocation ЕЩ = ResourceLocation.fromNamespaceAndPath(ЗАф, ЗАл);
   private static final ResourceLocation[] field_41d__Identifier_1cexznrArray1 = method_4f__Identifier_1cexznrArray1();
   private static final Direction[] х = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};

   private static float А(double var0, double var2, double var4, float var6) {
      float var7 = Mth.sin((double)((float)(var0 * 2.3 + var4 * 1.7 + var2 * 1.1) + var6 * 0.9F));
      float sx = Mth.sin((double)((float)(var0 * 1.3 - var4 * 2.9 + var2 * 2.6) - var6 * 1.3F));
      float sxx = Mth.sin((double)((float)(var0 * 3.7 + var4 * 0.9 - var2 * 1.8) + var6 * 0.6F));
      return (var7 + sx + sxx) / 3.0F;
   }

   private void Ч(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private void НА(WorldRenderEvent var1) {
      float var2 = Math.max(1.0F, this.timeSetting.getValue());
      long var3 = System.currentTimeMillis();
      this.НЕ.removeIf(var3xx -> (float)(var3 - var3xx.ЗЫ) / var2 > 1.0F || !Э(var3xx.field_34));
      if (!this.НЕ.isEmpty()) {
         this.б(var1, var2);
      }
   }

   private static float Нд(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      if (var0 != 0.0F && var0 != 1.0F) {
         float var1 = (float) (Math.PI * 4.0 / 9.0);
         return var0 < 0.5F
            ? (float)(-(Math.pow(2.0, (double)(20.0F * var0 - 10.0F)) * Math.sin(((double)(20.0F * var0) - 11.125) * (double)var1)) / 2.0)
            : (float)(Math.pow(2.0, (double)(-20.0F * var0 + 10.0F)) * Math.sin(((double)(20.0F * var0) - 11.125) * (double)var1) / 2.0 + 1.0);
      } else {
         return var0;
      }
   }

   private void рТ() {
      long var1 = System.currentTimeMillis();
      if (var1 - this.хЬ >= 80L) {
         this.хЬ = var1;
         Vec3 var3 = new Vec3(MC.player.getX(), MC.player.getY() + 0.001, MC.player.getZ());
         if (this.shapeSetting.is(ЗрЦ)) {
            this.ЗI.clear();
            this.Зы.clear();
            this.Зш.clear();
            this.Зц.clear();
            this.НЕ.clear();
            this.jumpLogoRenderer
               .spawnJumpEffect(MC, this.radiusSetting.getValue(), this.effectDurationSetting.getValue() / this.particleSpeedSetting.getValue());
         } else if (this.shapeSetting.is(Зр4)) {
            this.ЗI.clear();
            this.Зш.clear();
            this.Зц.clear();
            this.НЕ.clear();
            this.Зы.add(new JumpCircleModule.BurstState(var3, this.radiusSetting.getValue()));
         } else if (this.shapeSetting.is(Зря)) {
            this.Зы.clear();
            this.ЗI.clear();
            this.Зц.clear();
            this.НЕ.clear();
            this.Зш.add(new JumpCircleModule.TimedParticle(var3, this.Зш.size()));

            while (this.Зш.size() > 16) {
               this.Зш.removeFirst();
            }
         } else if (this.shapeSetting.is(Зр5)) {
            this.Зы.clear();
            this.ЗI.clear();
            this.Зш.clear();
            this.НЕ.clear();
            this.Зц
               .add(
                  this.method_4f__JumpCircleModule_HfFMSimisUdBUlPF_6fetpf(
                     MC.player, MC.player.getX(), MC.player.getY(), MC.player.getZ(), this.secondaryCircleRadiusSetting.getValue()
                  )
               );
            this.рВ();
         } else if (this.shapeSetting.is(Зрэ)) {
            this.Зы.clear();
            this.ЗI.clear();
            this.Зш.clear();
            this.Зц.clear();
            this.НЕ.add(new JumpCircleModule.RingState(var3, this.sizeSetting.getValue()));

            while (this.НЕ.size() > 16) {
               this.НЕ.removeFirst();
            }
         } else {
            this.Зы.clear();
            this.Зш.clear();
            this.Зц.clear();
            this.НЕ.clear();
            this.ЗI.add(new JumpCircleModule.WaveParticle(var3, 0L, 1.0F, 0.0F));
         }
      }
   }

   private static boolean Ю(double var0) {
      return Double.isFinite(var0) && Math.abs(var0) <= 3.0E7;
   }

   private void ръ() {
      boolean var1 = MC.player.onGround();
      boolean var2 = MC.options.keyJump.isDown();
      boolean var3 = var2 && !this.фЩ && var1;
      boolean var4 = this.фН && !var1 && MC.player.getDeltaMovement().y > 0.01;
      if (var1 && !this.фН) {
         this.фа = false;
      }

      if ((var3 || var4) && !this.фа) {
         this.рТ();
         this.фа = true;
      }

      this.фН = var1;
      this.фЩ = var2;
   }

   private int O(BufferBuilder var1, Matrix4f var2, JumpCircleModule.CircleState var3, Vec3 var4, float var5, float var6, int var7, int var8) {
      int var9 = var3.Д3;
      int var10 = var7 * var9 + var8;
      int var11 = var7 * var9 + var8 + 1;
      int var12 = (var7 + 1) * var9 + var8 + 1;
      int var13 = (var7 + 1) * var9 + var8;
      boolean var14 = var3.Н[var10];
      boolean var15 = var3.Н[var11];
      boolean var16 = var3.Н[var12];
      boolean var17 = var3.Н[var13];
      if (var14 && var15 && var16 && var17) {
         return 0;
      } else {
         float var18 = var3.б[var10];
         float var19 = var3.б[var11];
         float var20 = var3.б[var12];
         float var21 = var3.б[var13];
         float var22 = var3.С[var10];
         float var23 = var3.С[var11];
         float var24 = var3.С[var12];
         float var25 = var3.С[var13];
         if (var14 || var15 || var16 || var17) {
            float var26 = -Float.MAX_VALUE;
            if (!var14) {
               var26 = Math.max(var26, var18);
            }

            if (!var15) {
               var26 = Math.max(var26, var19);
            }

            if (!var16) {
               var26 = Math.max(var26, var20);
            }

            if (!var17) {
               var26 = Math.max(var26, var21);
            }

            if (var14) {
               var18 = var26;
            }

            if (var15) {
               var19 = var26;
            }

            if (var16) {
               var20 = var26;
            }

            if (var17) {
               var21 = var26;
            }
         }

         float var34 = Math.min(Math.min(var18, var19), Math.min(var20, var21));
         float var27 = Math.max(Math.max(var18, var19), Math.max(var20, var21));
         int var28 = Mth.clamp((int)Math.ceil((double)((var27 - var34) / 0.35F)), 1, 8);
         boolean var29 = Math.abs(var18 - var21) + Math.abs(var19 - var20) >= Math.abs(var18 - var19) + Math.abs(var21 - var20);
         int var30 = 0;

         for (int var31 = 0; var31 < var28; var31++) {
            float var32 = (float)var31 / (float)var28;
            float var33 = (float)(var31 + 1) / (float)var28;
            if (var29) {
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var32, 0.0F, var18, var22);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var32, 1.0F, var21, var25);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var33, 1.0F, var20, var24);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var33, 0.0F, var19, var23);
            } else {
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var32, var18, var22);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var33, var21, var25);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, 1.0F, var33, var20, var24);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, 1.0F, var32, var19, var23);
            }

            var30 += 4;
         }

         return var30;
      }
   }

   private static float НШ(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      return 1.0F + var2 * (float)Math.pow((double)(var0 - 1.0F), 3.0) + var1 * (float)Math.pow((double)(var0 - 1.0F), 2.0);
   }

   private void Ю(BufferBuilder var1, int var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         if (var2 == 0) {
            var3.close();
         } else {
            GpuBuffer var4 = null;

            try {
               DrawState var5 = var3.drawState();
               int var6 = var5.indexCount();
               AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var8 = var7.getBuffer(var6);
               IndexType var9 = var7.type();
               var4 = RenderSystem.getDevice().createBuffer(() -> Зто, 32, var3.vertexBuffer());
               RenderTarget var10 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var12 = this.Щ != null ? this.Щ : MC.getTextureManager().getTexture(ЕЩ);
               if (this.glassSetting.getValue()) {
                  TextureTarget var13 = this.А(var10);
                  var11.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(var10), sg.ec.compat.RenderSystem.getColorTexture(var13), 0, 0, 0, 0, 0, var10.width, var10.height);
                  RenderPass var14 = var11.createRenderPass(
                     () -> Зтl, sg.ec.compat.RenderSystem.getColorTextureView(var10), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var10), OptionalDouble.empty()
                  );

                  try {
                     RenderSystem.bindDefaultUniforms(var14);
                     var14.bindTexture(ЗГС, sg.ec.compat.RenderSystem.getColorTextureView(var13), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var14.setPipeline(this.Зп);
                     var14.setVertexBuffer(0, var4.slice());
                     var14.setIndexBuffer(var8, var9);
                     var14.drawIndexed(1, 0, var6, 0, 0);
                  } catch (Throwable var26) {
                     if (var14 != null) {
                        try {
                           var14.close();
                        } catch (Throwable var24) {
                           var26.addSuppressed(var24);
                        }
                     }

                     throw var26;
                  }

                  if (var14 != null) {
                     var14.close();
                  }
               }

               RenderPass var28 = var11.createRenderPass(
                  () -> Зт7, sg.ec.compat.RenderSystem.getColorTextureView(var10), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var10), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var28);
                  var28.bindTexture(ЗГд, var12.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  var28.setPipeline(this.Зч);
                  var28.setVertexBuffer(0, var4.slice());
                  var28.setIndexBuffer(var8, var9);
                  var28.drawIndexed(var6, 1, 0, 0, 0);
               } catch (Throwable var25) {
                  if (var28 != null) {
                     try {
                        var28.close();
                     } catch (Throwable var23) {
                        var25.addSuppressed(var23);
                     }
                  }

                  throw var25;
               }

               if (var28 != null) {
                  var28.close();
               }
            } finally {
               if (var4 != null) {
                  var4.close();
               }

               var3.close();
            }
         }
      }
   }

   private float НР(float var1) {
      return var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
   }

   private static float Н4(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 > 0.5F ? (1.0F - var0) * 2.0F : var0 * 2.0F;
   }

   private static float Нт(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      if (var0 != 0.0F && var0 != 1.0F) {
         float var1 = (float) (Math.PI * 2.0 / 3.0);
         return (float)(Math.pow(2.0, (double)(-10.0F * var0)) * Math.sin(((double)(var0 * 10.0F) - 0.75) * (double)var1) + 1.0);
      } else {
         return var0;
      }
   }

   private int O(BufferBuilder var1, Matrix4f var2, JumpCircleModule.CircleState var3, Vec3 var4, float var5, float var6, float var7, float[] var8) {
      double var9 = var3.Еф.x;
      double var11 = var3.Еф.z;
      double var13 = Mth.clamp(var9, (double)Math.min(var8[0], var8[2]), (double)Math.max(var8[0], var8[2])) - var9;
      double var15 = Mth.clamp(var11, (double)Math.min(var8[1], var8[3]), (double)Math.max(var8[1], var8[3])) - var11;
      if (var13 * var13 + var15 * var15 >= (double)(var5 * var5) * 1.1) {
         return 0;
      } else {
         int var17 = 0;

         for (int var18 = 0; var18 < 4; var18++) {
            float var19 = (float)var18 / 4.0F;
            float var20 = (float)(var18 + 1) / 4.0F;

            for (int var21 = 0; var21 < 6; var21++) {
               float var22 = (float)var21 / 6.0F;
               float var23 = (float)(var21 + 1) / 6.0F;
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var19, var22);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var20, var22);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var20, var23);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var19, var23);
               var17 += 4;
            }
         }

         return var17;
      }
   }

   private long ч() {
      return (long)Math.round(this.Щ2.getValue()) * 100L;
   }

   private int А(BufferBuilder var1, Matrix4f var2, JumpCircleModule.CircleState var3, Vec3 var4, float var5, float var6, int var7, int var8) {
      int var9 = var3.Д3;
      int var10 = var7 * var9 + var8;
      int var11 = var7 * var9 + var8 + 1;
      int var12 = (var7 + 1) * var9 + var8 + 1;
      int var13 = (var7 + 1) * var9 + var8;
      boolean var14 = var3.Н[var10];
      boolean var15 = var3.Н[var11];
      boolean var16 = var3.Н[var12];
      boolean var17 = var3.Н[var13];
      if (var14 && var15 && var16 && var17) {
         return 0;
      } else {
         float var18 = var3.б[var10];
         float var19 = var3.б[var11];
         float var20 = var3.б[var12];
         float var21 = var3.б[var13];
         float var22 = var3.С[var10];
         float var23 = var3.С[var11];
         float var24 = var3.С[var12];
         float var25 = var3.С[var13];
         if (var14 || var15 || var16 || var17) {
            float var26 = -Float.MAX_VALUE;
            if (!var14) {
               var26 = Math.max(var26, var18);
            }

            if (!var15) {
               var26 = Math.max(var26, var19);
            }

            if (!var16) {
               var26 = Math.max(var26, var20);
            }

            if (!var17) {
               var26 = Math.max(var26, var21);
            }

            if (var14) {
               var18 = var26;
            }

            if (var15) {
               var19 = var26;
            }

            if (var16) {
               var20 = var26;
            }

            if (var17) {
               var21 = var26;
            }
         }

         float var34 = Math.min(Math.min(var18, var19), Math.min(var20, var21));
         float var27 = Math.max(Math.max(var18, var19), Math.max(var20, var21));
         int var28 = Mth.clamp((int)Math.ceil((double)((var27 - var34) / 0.35F)), 1, 8);
         boolean var29 = Math.abs(var18 - var21) + Math.abs(var19 - var20) >= Math.abs(var18 - var19) + Math.abs(var21 - var20);
         int var30 = 0;

         for (int var31 = 0; var31 < var28; var31++) {
            float var32 = (float)var31 / (float)var28;
            float var33 = (float)(var31 + 1) / (float)var28;
            if (var29) {
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var32, 0.0F, var18, var19, var20, var21, var22, var23, var24, var25);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var32, 1.0F, var18, var19, var20, var21, var22, var23, var24, var25);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var33, 1.0F, var18, var19, var20, var21, var22, var23, var24, var25);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, var33, 0.0F, var18, var19, var20, var21, var22, var23, var24, var25);
            } else {
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var32, var18, var19, var20, var21, var22, var23, var24, var25);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, 0.0F, var33, var18, var19, var20, var21, var22, var23, var24, var25);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, 1.0F, var33, var18, var19, var20, var21, var22, var23, var24, var25);
               this.O(var1, var2, var3, var4, var5, var6, var7, var8, 1.0F, var32, var18, var19, var20, var21, var22, var23, var24, var25);
            }

            var30 += 4;
         }

         return var30;
      }
   }

   private float Нг(float var1) {
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   private void г(WorldRenderEvent var1) {
      if (!this.ЗI.isEmpty()) {
         if (this.field_41d__AbstractTexture_1jlv3d == null) {
            this.field_41d__AbstractTexture_1jlv3d = MC.getTextureManager().getTexture(ЕН);
         }

         if (this.field_41d__AbstractTexture_1jlv3d != null) {
            float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            float var3 = ((float)MC.level.getGameTime() + var2) * 2.5F;
            Vec3 var4 = MC.gameRenderer.mainCamera().position();
            Matrix4f var5 = var1.getPoseStack().last().pose();
            boolean var6 = this.distortionSetting.getValue();
            BufferBuilder var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var8 = 0;
            Iterator<JumpCircleModule.WaveParticle> var9 = this.ЗI.iterator();

            while (var9.hasNext()) {
               JumpCircleModule.WaveParticle var10 = var9.next();
               long var11 = System.currentTimeMillis() - var10.Нй - var10.НЯ;
               if (var11 >= 0L) {
                  float var13 = (float)var11 / 1250.0F;
                  if (var13 >= 1.0F) {
                     var9.remove();
                  } else {
                     float var14 = Mth.clamp(var13 / 0.34F, 0.0F, 1.0F);
                     float var15 = Mth.clamp((var13 - 0.66F) / 0.34F, 0.0F, 1.0F);
                     float var16 = this.НР(var14);
                     float var17 = this.НР(var15);
                     float var18 = this.Нг(Mth.clamp(var13 / 0.4F, 0.0F, 1.0F));
                     float var19 = Mth.sin((double)(var14 * (float) Math.PI)) * 0.035F;
                     float var20 = Mth.sin((double)(Mth.clamp((var13 - 0.28F) / 0.38F, 0.0F, 1.0F) * (float) Math.PI)) * 0.012F;
                     float var21 = var16 * (1.0F - var17) * var10.必с;
                     float var22 = 0.14F + var18 * 0.86F + var19 + var20 + var17 * 0.15F + var10.必х;
                     float var23 = this.radiusSetting.getValue() * 0.55F;
                     float var24 = var23 * var22;
                     float var25 = var6 ? var24 * 1.4F : var24;
                     Vector4f var26 = ColorUtils.normalizedArgb(this.А必());
                     Vector4f var27 = new Vector4f(var26.x, var26.y, var26.z, var26.w * var21);
                     float var28 = var6 ? 0.0F : (float)Math.toRadians((double)(var3 + var13 * 72.0F + (float)var10.НЯ * 0.06F));
                     this.O(var7, var5, var10.ч, var4, var25, var25, var28, var27);
                     var8 += 4;
                  }
               }
            }

            MeshData var44 = var7.build();
            if (var44 != null) {
               if (var8 == 0) {
                  var44.close();
               } else {
                  RenderPass var45 = null;
                  GpuBuffer var12 = null;
                  GpuBuffer var46 = null;

                  try {
                     RenderTarget var47 = MC.gameRenderer.mainRenderTarget();
                     CommandEncoder var48 = RenderSystem.getDevice().createCommandEncoder();
                     float var49 = (float)(System.currentTimeMillis() % 1000000L) / 1000.0F;
                     float var50 = Math.max(1.0F, (float)MC.getWindow().getScreenHeight());
                     float var51 = 1.5F * (2.0F * (float)MC.mouseHandler.xpos() - (float)MC.getWindow().getScreenWidth()) / var50;
                     float var52 = 1.5F
                        * (2.0F * ((float)MC.getWindow().getScreenHeight() - (float)MC.mouseHandler.ypos()) - (float)MC.getWindow().getScreenHeight())
                        / var50;
                     DrawState var53 = var44.drawState();
                     int var54 = var53.indexCount();
                     AutoStorageIndexBuffer var55 = RenderSystem.getSequentialBuffer(var53.primitiveTopology());
                     GpuBuffer var56 = var55.getBuffer(var54);
                     IndexType var57 = var55.type();
                     var12 = RenderSystem.getDevice().createBuffer(() -> Зт5, 32, var44.vertexBuffer());
                     if (var6) {
                        TextureTarget var58 = this.А(var47);
                        var48.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(var47), sg.ec.compat.RenderSystem.getColorTexture(var58), 0, 0, 0, 0, 0, var47.width, var47.height);
                        MemoryStack var59 = MemoryStack.stackPush();

                        try {
                           ByteBuffer var62 = Std140Builder.onStack(var59, 32)
                              .putVec2((float)var47.width, (float)var47.height)
                              .putFloat(this.distortionStrengthSetting.getValue())
                              .putFloat(var49)
                              .putVec2(var51, var52)
                              .align(16)
                              .get();
                           var46 = RenderSystem.getDevice().createBuffer(() -> Зтя, 128, var62);
                        } catch (Throwable var42) {
                           if (var59 != null) {
                              try {
                                 var59.close();
                              } catch (Throwable var39) {
                                 var42.addSuppressed(var39);
                              }
                           }

                           throw var42;
                        }

                        if (var59 != null) {
                           var59.close();
                        }

                        RenderPass var60 = var48.createRenderPass(
                           () -> Зт4, sg.ec.compat.RenderSystem.getColorTextureView(var47), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var47), OptionalDouble.empty()
                        );

                        try {
                           RenderSystem.bindDefaultUniforms(var60);
                           var60.bindTexture(ЗзВ, sg.ec.compat.RenderSystem.getColorTextureView(var58), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                           var60.setUniform(ЗзЬ, var46);
                           var60.setPipeline(this.ЗЫ);
                           var60.setVertexBuffer(0, var12.slice());
                           var60.setIndexBuffer(var56, var57);
                           var60.drawIndexed(1, 0, var54, 0, 0);
                        } catch (Throwable var41) {
                           if (var60 != null) {
                              try {
                                 var60.close();
                              } catch (Throwable var38) {
                                 var41.addSuppressed(var38);
                              }
                           }

                           throw var41;
                        }

                        if (var60 != null) {
                           var60.close();
                        }

                        RenderPass var61 = var48.createRenderPass(
                           () -> ЗтЦ, sg.ec.compat.RenderSystem.getColorTextureView(var47), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var47), OptionalDouble.empty()
                        );

                        try {
                           RenderSystem.bindDefaultUniforms(var61);
                           var61.setPipeline(this.З诶);
                           var61.setVertexBuffer(0, var12.slice());
                           var61.setIndexBuffer(var56, var57);
                           var61.drawIndexed(1, 0, var54, 0, 0);
                        } catch (Throwable var40) {
                           if (var61 != null) {
                              try {
                                 var61.close();
                              } catch (Throwable var37) {
                                 var40.addSuppressed(var37);
                              }
                           }

                           throw var40;
                        }

                        if (var61 != null) {
                           var61.close();
                        }
                     }

                     if (!var6) {
                        var45 = var48.createRenderPass(
                           () -> ЗтЯ, sg.ec.compat.RenderSystem.getColorTextureView(var47), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var47), OptionalDouble.empty()
                        );
                        RenderSystem.bindDefaultUniforms(var45);
                        var45.bindTexture(ЗзУ, this.field_41d__AbstractTexture_1jlv3d.getTextureView(), this.field_41d__AbstractTexture_1jlv3d.getSampler());
                        var45.setPipeline(this.ЗМ);
                        var45.setVertexBuffer(0, var12.slice());
                        var45.setIndexBuffer(var56, var57);
                        var45.drawIndexed(var54, 1, 0, 0, 0);
                     }
                  } finally {
                     if (var45 != null) {
                        var45.close();
                     }

                     if (var12 != null) {
                        var12.close();
                     }

                     if (var46 != null) {
                        var46.close();
                     }

                     var44.close();
                  }
               }
            }
         }
      }
   }

   public void method_34(WorldRenderEvent var1) {
      this.jumpLogoRenderer.updateContext(MC.level, this.shapeSetting.is(ЗРЪ));
      if (MC.level != null && MC.player != null) {
         this.ръ();
         if (this.shapeSetting.is(ЗРй)) {
            SdfFontRenderer var2 = SdfFonts.icons().getRenderer();
            Vector4f var3 = var2.getGlyphUv(80);
            if (var3 != null) {
               BufferBuilder var4 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
               int var5 = this.jumpLogoRenderer
                  .emitLogo(var4, var1.getPoseStack().last().pose(), MC.gameRenderer.mainCamera().position(), ColorUtils.normalizedArgb(this.А必()), var3);
               this.O(var4, var5, this.З西, var2.getTexture());
            }

            BufferBuilder var6 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var7 = this.jumpLogoRenderer
               .emitParticles(var6, var1.getPoseStack().last().pose(), MC.gameRenderer.mainCamera().position(), ColorUtils.normalizedArgb(this.А必()));
            this.Ч(var6, var7, this.ЗК);
         } else if (this.shapeSetting.is(ЗРЯ)) {
            this.НН(var1);
         } else if (this.shapeSetting.is(ЗРЦ)) {
            this.method_39(var1);
         } else if (this.shapeSetting.is(ЗР4)) {
            this.НO(var1);
         } else if (this.shapeSetting.is(ЗРя)) {
            this.Ш(var1);
         } else if (this.shapeSetting.is(ЗР5)) {
            this.НА(var1);
         } else {
            this.г(var1);
         }
      } else {
         this.ЗI.clear();
         this.Зы.clear();
         this.Зш.clear();
         this.Зц.clear();
         this.НЕ.clear();
         this.фН = true;
         this.фЩ = false;
         this.фа = false;
      }
   }

   private static void O(float[] var0, float[] var1, boolean[] var2, int var3) {
      float[] var4 = (float[])var0.clone();
      float[] var5 = (float[])var1.clone();

      for (int var6 = 0; var6 < var3; var6++) {
         for (int var7 = 0; var7 < var3; var7++) {
            int var8 = var6 * var3 + var7;
            if (!var2[var8]) {
               float var9 = var4[var8];
               float var10 = var5[var8];

               for (int var11 = -1; var11 <= 1; var11++) {
                  for (int var12 = -1; var12 <= 1; var12++) {
                     if (var11 != 0 || var12 != 0) {
                        int var13 = var6 + var11;
                        int var14 = var7 + var12;
                        if (var13 >= 0 && var14 >= 0 && var13 < var3 && var14 < var3) {
                           int var15 = var13 * var3 + var14;
                           if (!var2[var15] && var4[var15] > var9 + 0.2F) {
                              var9 = var4[var15];
                              var10 = Math.max(var10, var5[var15]);
                           }
                        }
                     }
                  }
               }

               var0[var8] = var9;
               var1[var8] = var10;
            }
         }
      }
   }

   private static ResourceLocation[] method_4f__Identifier_1cexznrArray1() {
      ResourceLocation[] var0 = new ResourceLocation[200];

      for (int var1 = 0; var1 < 200; var1++) {
         var0[var1] = ResourceLocation.fromNamespaceAndPath(ЗДя, "images/jumpcircles/leeches/frames/circleframe_" + (var1 + 1) + ".png");
      }

      return var0;
   }

   private List<float[]> method_4f__List_1wvunsu(Entity var1, double var2, double var4, double var6, float var8) {
      ArrayList var9 = new ArrayList();
      double var10 = (double)var8 + 0.2;
      int var12 = Mth.floor(var2 - var10);
      int var13 = Mth.floor(var2 + var10);
      int var14 = Mth.floor(var6 - var10);
      int var15 = Mth.floor(var6 + var10);
      int var16 = Mth.floor(var4) - 1;
      int var17 = Mth.floor(var4) + 2;
      MutableBlockPos var18 = new MutableBlockPos();

      for (int var19 = var12; var19 <= var13; var19++) {
         for (int var20 = var14; var20 <= var15; var20++) {
            float var21 = this.O(var1, (double)var19 + 0.5, (double)var20 + 0.5, var4);
            if ((double)var21 - var4 <= 5.8F) {
               for (int var22 = var16; var22 <= var17; var22++) {
                  var18.set(var19, var22, var20);
                  VoxelShape var23 = MC.level.getBlockState(var18).getCollisionShape(MC.level, var18);
                  if (O(var23)) {
                     for (Direction var27 : х) {
                        var18.set(var19 + var27.getStepX(), var22, var20 + var27.getStepZ());
                        VoxelShape var28 = MC.level.getBlockState(var18).getCollisionShape(MC.level, var18);
                        boolean var29 = var28.isEmpty() || !O(var28);
                        var18.set(var19, var22, var20);
                        if (var29) {
                           double var30 = (double)var19 + 0.5 + (double)var27.getStepX() * 0.5;
                           double var32 = (double)var20 + 0.5 + (double)var27.getStepZ() * 0.5;
                           if (!((var2 - var30) * (double)var27.getStepX() + (var6 - var32) * (double)var27.getStepZ() <= 0.0)) {
                              float var34;
                              float var35;
                              float var36;
                              float var37;
                              if (var27.getStepZ() != 0) {
                                 var34 = (float)var19;
                                 var36 = (float)(var19 + 1);
                                 var35 = var37 = (float)((double)var20 + (var27 == Direction.SOUTH ? 1.0 : 0.0) + (double)var27.getStepZ() * 0.02);
                              } else {
                                 var35 = (float)var20;
                                 var37 = (float)(var20 + 1);
                                 var34 = var36 = (float)((double)var19 + (var27 == Direction.EAST ? 1.0 : 0.0) + (double)var27.getStepX() * 0.02);
                              }

                              double var38 = Mth.clamp(var2, (double)Math.min(var34, var36), (double)Math.max(var34, var36)) - var2;
                              double var40 = Mth.clamp(var6, (double)Math.min(var35, var37), (double)Math.max(var35, var37)) - var6;
                              if (!(var38 * var38 + var40 * var40 > var10 * var10)) {
                                 var9.add(new float[]{var34, var35, var36, var37, (float)var22});
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var9;
   }

   public void Ня(PlayerTickEvent var1) {
      this.jumpLogoRenderer.updateContext(MC.level, this.shapeSetting.is(ЗРо));
      if (MC.level != null && MC.player != null) {
         if (this.field_41d__AbstractTexture_1jlv3d == null) {
            this.field_41d__AbstractTexture_1jlv3d = MC.getTextureManager().getTexture(ЕН);
         }

         this.ръ();
      } else {
         this.ЗI.clear();
         this.Зы.clear();
         this.Зш.clear();
         this.Зц.clear();
         this.НЕ.clear();
         this.фН = true;
         this.фЩ = false;
         this.фа = false;
      }
   }

   private static int I(float var0) {
      float var1 = var0 + 0.5F;
      return Math.max(24, Math.min(56, (int)Math.ceil(2.0 * (double)var1 * 8.0) + 1));
   }

   private static int Д(int var0, float var1) {
      int var2 = Math.round((float)(var0 >>> 24 & 0xFF) * var1);
      var2 = Mth.clamp(var2, 0, 255);
      return var2 << 24 | var0 & 16777215;
   }

   private void O(
      BufferBuilder var1,
      Matrix4f var2,
      JumpCircleModule.CircleState var3,
      Vec3 var4,
      float var5,
      float var6,
      float var7,
      float[] var8,
      float var9,
      float var10
   ) {
      double var11 = (double)Mth.lerp(var9, var8[0], var8[2]);
      double var13 = (double)Mth.lerp(var9, var8[1], var8[3]);
      double var15 = (double)(var8[4] + var10);
      double var17 = var11 - var3.Еф.x;
      double var19 = var13 - var3.Еф.z;
      float var21 = (float)Math.sqrt(var17 * var17 + var19 * var19);
      float var22 = var21 / var5;
      float var23 = (float)(var15 - var3.Еф.y);
      float var24 = А(var11, var15, var13, var7);
      float var25 = var23 + 0.45F * var24;
      float var26 = var22 + 0.12F * var24;
      float var27 = Math.min(2.6F, Math.max(0.0F, var5 - var21) * 1.3F);
      float var28 = var27 > 0.05F ? 1.0F - ъ(var27 * 0.55F, var27, var25) : 0.0F;
      float var29 = 0.8F * ъ(0.0F, 0.3F, var23) * var28 * (1.0F - ъ(0.85F, 1.05F, var26));
      float var30 = 0.82F + 0.18F * А(var11 * 1.9 + 7.3, var15 * 1.6, var13 * 2.1 - 3.1, var7 * 1.4F);
      float var31 = var6 * var29 * var30;
      float var32 = Math.min(var22, 1.0F);
      float var33 = var21 > 1.0E-4F ? (float)(var17 / (double)var21) : 0.0F;
      float var34 = var21 > 1.0E-4F ? (float)(var19 / (double)var21) : 0.0F;
      float var35 = 0.5F + var33 * var32 * 0.5F;
      float var36 = 0.5F + var34 * var32 * 0.5F;
      float var37 = (float)Math.atan2(var19, var17);
      int var38 = Math.floorMod(Math.round(var37 / (float) (Math.PI * 2) * 48.0F), 48);
      int var39 = this.useThemeColorSetting.getValue() ? this.弟[var38] : this.А必();
      this.Ч(var1, var2, (float)(var11 - var4.x), (float)(var15 - var4.y), (float)(var13 - var4.z), var35, var36, ColorUtils.normalizedArgb(Д(var39, var31)));
   }

   private void НO(WorldRenderEvent var1) {
      if (!this.Зц.isEmpty()) {
         long var2 = System.currentTimeMillis();
         long var4 = this.ч();
         this.Зц.removeIf(var4xx -> var2 - var4xx.сЧ >= var4 || var4xx.ц(var2));
         if (!this.Зц.isEmpty()) {
            if (this.Щ == null) {
               this.Щ = MC.getTextureManager().getTexture(ЕЩ);
            }

            for (int var6 = 0; var6 <= 48; var6++) {
               this.弟[var6] = ColorUtils.animatedAccent((int)((float)var6 * 360.0F / 48.0F));
            }

            Vec3 var35 = MC.gameRenderer.mainCamera().position();
            Matrix4f var7 = var1.getPoseStack().last().pose();
            BufferBuilder var8 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var9 = 0;

            for (JumpCircleModule.CircleState var11 : this.Зц) {
               float var12 = Mth.clamp((float)(var2 - var11.сЧ) / (float)var4, 0.0F, 1.0F);
               float var13 = Н西(var12) * var11.ДI;
               float var14 = (float)Math.sin((double)var12 * Math.PI) * var11.и(var2);
               if (!(var13 <= 0.001F) && !(var14 <= 0.001F)) {
                  double var15 = var11.Еф.x;
                  double var17 = var11.Еф.z;
                  double var19 = (double)(var13 * var13);
                  int var21 = Math.max(0, (int)Math.floor((var15 - (double)var13 - var11.аO) / var11.аЧ));
                  int var22 = Math.max(0, (int)Math.floor((var17 - (double)var13 - var11.аТ) / var11.аЧ));
                  int var23 = Math.min(var11.Д3 - 2, (int)Math.ceil((var15 + (double)var13 - var11.аO) / var11.аЧ));
                  int var24 = Math.min(var11.Д3 - 2, (int)Math.ceil((var17 + (double)var13 - var11.аТ) / var11.аЧ));

                  for (int var25 = var21; var25 <= var23; var25++) {
                     double var26 = var11.аO + (double)var25 * var11.аЧ;

                     for (int var28 = var22; var28 <= var24; var28++) {
                        double var29 = var11.аТ + (double)var28 * var11.аЧ;
                        double var31 = Mth.clamp(var15, var26, var26 + var11.аЧ) - var15;
                        double var33 = Mth.clamp(var17, var29, var29 + var11.аЧ) - var17;
                        if (!(var31 * var31 + var33 * var33 >= var19)) {
                           var9 += this.А(var8, var7, var11, var35, var13, var14, var25, var28);
                        }
                     }
                  }

                  float var36 = (float)(var2 - var11.сЧ) / 1000.0F;

                  for (float[] var27 : var11.ЗЛ) {
                     var9 += this.O(var8, var7, var11, var35, var13, var14, var36, var27);
                  }
               }
            }

            this.Ю(var8, var9);
         }
      }
   }

   private static float Нз(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return (float)Math.sqrt(1.0 - Math.pow((double)(var0 - 1.0F), 2.0));
   }

   private static float Н西(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private void O(
      BufferBuilder var1,
      Matrix4f var2,
      JumpCircleModule.CircleState var3,
      Vec3 var4,
      float var5,
      float var6,
      int var7,
      int var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18
   ) {
      float var19 = Mth.lerp(var9, Mth.lerp(var10, var11, var12), Mth.lerp(var10, var14, var13));
      float var20 = Mth.lerp(var9, Mth.lerp(var10, var11, var12), Mth.lerp(var10, var14, var13));
      float var21 = Mth.lerp(var9, Mth.lerp(var10, var15, var16), Mth.lerp(var10, var18, var17));
      this.O(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var20, var21);
   }

   private int п(int var1, float var2) {
      String var4 = this.colorModeSetting.getSelectedOption().getName();

      int var3 = switch (var4) {
         case "Клиент" -> ColorUtils.withOpacity(ThemeEditor.Я(ThemeColorRole.MAIN), var2);
         case "Свой" -> ColorUtils.withOpacity(
         this.primaryColorSetting.getValue(), (float)ColorUtils.alpha(this.primaryColorSetting.getValue()) / 255.0F * var2
      );
         case "Свой+Fade" -> {
            int var10 = ColorUtils.withOpacity(
               this.primaryColorSetting.getValue(), (float)ColorUtils.alpha(this.primaryColorSetting.getValue()) / 255.0F * var2
            );
            int var8 = ColorUtils.withOpacity(this.诶.getValue(), (float)ColorUtils.alpha(this.诶.getValue()) / 255.0F * var2);
            float var9 = (Mth.sin((double)((float)var1 * 0.08F + (float)System.currentTimeMillis() / 300.0F)) + 1.0F) * 0.5F;
            yield ColorUtils.lerpRgbaVector(var10, var8, var9);
         }
         default -> {
            float var7 = ((float)System.currentTimeMillis() / 8.0F + (float)var1) % 360.0F / 360.0F;
            yield ColorUtils.withOpacity(Color.HSBtoRGB(var7, 0.65F, 1.0F) | 0xFF000000, var2);
         }
      };
      return ColorUtils.lerpRgbaVector(var3, ColorUtils.withOpacity(-1, (float)ColorUtils.alpha(var3) / 255.0F), 0.125F);
   }

   private void Ч(BufferBuilder var1, ResourceLocation var2, int var3) {
      MeshData var4 = var1.build();
      if (var4 != null) {
         if (var3 == 0) {
            var4.close();
         } else {
            GpuBuffer var5 = null;

            try {
               DrawState var6 = var4.drawState();
               int var7 = var6.indexCount();
               AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
               GpuBuffer var9 = var8.getBuffer(var7);
               IndexType var10 = var8.type();
               var5 = RenderSystem.getDevice().createBuffer(() -> Зт2, 32, var4.vertexBuffer());
               RenderTarget var11 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var13 = MC.getTextureManager().getTexture(var2);
               RenderPass var14 = var12.createRenderPass(
                  () -> Зтэ, sg.ec.compat.RenderSystem.getColorTextureView(var11), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var11), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.bindTexture(ЗРд, var13.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                  var14.setPipeline(this.ЗМ);
                  var14.setVertexBuffer(0, var5.slice());
                  var14.setIndexBuffer(var9, var10);
                  var14.drawIndexed(var7, 1, 0, 0, 0);
               } catch (Throwable var22) {
                  if (var14 != null) {
                     try {
                        var14.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var14 != null) {
                  var14.close();
               }
            } finally {
               if (var5 != null) {
                  var5.close();
               }

               var4.close();
            }
         }
      }
   }

   private int O(BufferBuilder var1, Matrix4f var2, Vec3 var3, JumpCircleModule.ColorParticle var4) {
      float var5 = var4.必я * 0.5F;
      float var6 = (float)Math.toRadians((double)var4.必5);
      int var7 = var4.хн;
      float var8 = var4.必э;
      Vector4f var9 = ColorUtils.normalizedArgb(this.п(var7, var8));
      Vector4f var10 = ColorUtils.normalizedArgb(this.п(var7 + 324, var8));
      Vector4f var11 = ColorUtils.normalizedArgb(this.п(var7 + 648, var8));
      Vector4f var12 = ColorUtils.normalizedArgb(this.п(var7 + 972, var8));
      float var13 = Mth.cos((double)var6);
      float var14 = Mth.sin((double)var6);
      float var15 = (float)(var4.К.y - var3.y) + 0.001F;
      this.O(var1, var2, var4.К, var3, -var5, -var5, var15, var13, var14, 0.0F, 0.0F, var9);
      this.O(var1, var2, var4.К, var3, -var5, var5, var15, var13, var14, 0.0F, 1.0F, var10);
      this.O(var1, var2, var4.К, var3, var5, var5, var15, var13, var14, 1.0F, 1.0F, var11);
      this.O(var1, var2, var4.К, var3, var5, -var5, var15, var13, var14, 1.0F, 0.0F, var12);
      return 4;
   }

   private JumpCircleModule.CircleState method_4f__JumpCircleModule_HfFMSimisUdBUlPF_6fetpf(Entity var1, double var2, double var4, double var6, float var8) {
      float var9 = var8 + 0.5F;
      int var10 = I(var8);
      double var11 = var2 - (double)var9;
      double var13 = var6 - (double)var9;
      double var15 = 2.0 * (double)var9 / (double)(var10 - 1);
      float[] var17 = new float[var10 * var10];
      float[] var18 = new float[var10 * var10];
      boolean[] var19 = new boolean[var10 * var10];

      for (int var20 = 0; var20 < var10; var20++) {
         for (int var21 = 0; var21 < var10; var21++) {
            double var22 = var11 + (double)var20 * var15;
            double var24 = var13 + (double)var21 * var15;
            float var26 = this.O(var1, var22, var24, var4);
            float var27 = var26 - (float)var4;
            int var28 = var20 * var10 + var21;
            var18[var28] = var27 >= -2.55F ? 1.0F : 0.0F;
            var19[var28] = var27 > 5.8F;
            var17[var28] = Mth.clamp(var26, (float)(var4 - 2.55F), (float)(var4 + 2.8F));
         }
      }

      O(var17, var18, var19, var10);
      return new JumpCircleModule.CircleState(
         new Vec3(var2, var4, var6), var8, var11, var13, var15, var10, var17, var18, var19, this.method_4f__List_1wvunsu(var1, var2, var4, var6, var8)
      );
   }

   private void Ч(BufferBuilder var1, int var2, RenderPipeline var3) {
      this.O(var1, var2, var3, null);
   }

   private void рВ() {
      int var1 = 0;

      for (JumpCircleModule.CircleState var3 : this.Зц) {
         if (!var3.хХ) {
            var1++;
         }
      }

      for (JumpCircleModule.CircleState var5 : this.Зц) {
         if (var1 < 8) {
            break;
         }

         if (!var5.хХ) {
            var5.ф必();
            var1--;
         }
      }
   }

   private boolean _O() {
      if (!this.waveColorModeSetting.is(Зтъ)) {
         return false;
      } else {
         return !this.Н2.getValue() ? true : this.waveColorSetting.getValue() == this.secondaryWaveColorSetting.getValue();
      }
   }

   private void O(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, float var5, float var6, float var7, float var8, float var9, float var10, Vector4f var11
   ) {
      float var12 = var5 * var7 - var6 * var8;
      float var13 = var5 * var8 + var6 * var7;
      this.Ч(var1, var2, (float)(var3.x - var4.x) + var12, (float)(var3.y - var4.y) + 0.04F, (float)(var3.z - var4.z) + var13, var9, var10, var11);
   }

   private void method_39(WorldRenderEvent var1) {
      if (!this.ЗI.isEmpty()) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         float var3 = ((float)MC.level.getGameTime() + var2) * 2.5F;
         Vec3 var4 = MC.gameRenderer.mainCamera().position();
         Matrix4f var5 = var1.getPoseStack().last().pose();
         BufferBuilder var6 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var7 = 0;
         Iterator<JumpCircleModule.WaveParticle> var8 = this.ЗI.iterator();

         while (var8.hasNext()) {
            JumpCircleModule.WaveParticle var9 = var8.next();
            long var10 = System.currentTimeMillis() - var9.Нй - var9.НЯ;
            if (var10 >= 0L) {
               float var12 = (float)var10 / 1250.0F;
               if (var12 >= 1.0F) {
                  var8.remove();
               } else {
                  float var13 = Mth.clamp(var12 / 0.34F, 0.0F, 1.0F);
                  float var14 = Mth.clamp((var12 - 0.66F) / 0.34F, 0.0F, 1.0F);
                  float var15 = this.НР(var13);
                  float var16 = this.НР(var14);
                  float var17 = this.Нг(Mth.clamp(var12 / 0.4F, 0.0F, 1.0F));
                  float var18 = Mth.sin((double)(var13 * (float) Math.PI)) * 0.035F;
                  float var19 = Mth.sin((double)(Mth.clamp((var12 - 0.28F) / 0.38F, 0.0F, 1.0F) * (float) Math.PI)) * 0.012F;
                  float var20 = var15 * (1.0F - var16) * var9.必с;
                  float var21 = 0.14F + var17 * 0.86F + var18 + var19 + var16 * 0.15F + var9.必х;
                  float var22 = this.radiusSetting.getValue() * 0.55F;
                  float var23 = var22 * var21;
                  Vector4f var24 = ColorUtils.normalizedArgb(this.А必());
                  Vector4f var25 = new Vector4f(var24.x, var24.y, var24.z, var24.w * var20);
                  float var26 = (float)Math.toRadians((double)(var3 + var12 * 72.0F + (float)var9.НЯ * 0.06F));
                  this.O(var6, var5, var9.ч, var4, var23, var23, var26, var25);
                  var7 += 4;
               }
            }
         }

         this.Ч(var6, var7, this.ЗБ);
      }
   }

   private static boolean Э(Vec3 var0) {
      return Ю(var0.x) && Ю(var0.y) && Ю(var0.z);
   }

   private int O(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, Vec3 var6, float var7, float var8, Vector4f var9) {
      double var10 = var6.x - var5.x;
      double var12 = var6.z - var5.z;
      double var14 = Math.sqrt(var10 * var10 + var12 * var12);
      if (var14 < 1.0E-4) {
         return 0;
      } else {
         double var16 = -var12 / var14;
         double var18 = var10 / var14;
         double var20 = var3.x - var4.x;
         double var22 = var3.y - var4.y + 0.03;
         double var24 = var3.z - var4.z;
         float var26 = (float)(var20 + var5.x + var16 * (double)var7 * 0.5);
         float var27 = (float)(var24 + var5.z + var18 * (double)var7 * 0.5);
         float var28 = (float)(var20 + var5.x - var16 * (double)var7 * 0.5);
         float var29 = (float)(var24 + var5.z - var18 * (double)var7 * 0.5);
         float var30 = (float)(var20 + var6.x + var16 * (double)var8 * 0.5);
         float var31 = (float)(var24 + var6.z + var18 * (double)var8 * 0.5);
         float var32 = (float)(var20 + var6.x - var16 * (double)var8 * 0.5);
         float var33 = (float)(var24 + var6.z - var18 * (double)var8 * 0.5);
         float var34 = (float)(var22 + var5.y);
         float var35 = (float)(var22 + var6.y);
         var1.addVertex(var2, var26, var34, var27).setUv(0.0F, 0.0F).setColor(var9.x, var9.y, var9.z, var9.w);
         var1.addVertex(var2, var30, var35, var31).setUv(1.0F, 0.0F).setColor(var9.x, var9.y, var9.z, var9.w);
         var1.addVertex(var2, var32, var35, var33).setUv(1.0F, 1.0F).setColor(var9.x, var9.y, var9.z, var9.w);
         var1.addVertex(var2, var28, var34, var29).setUv(0.0F, 1.0F).setColor(var9.x, var9.y, var9.z, var9.w);
         return 4;
      }
   }

   private static void O(float[] var0, int var1, int var2) {
      var0[var1] = (float)(var2 >> 16 & 0xFF) / 255.0F;
      var0[var1 + 1] = (float)(var2 >> 8 & 0xFF) / 255.0F;
      var0[var1 + 2] = (float)(var2 & 0xFF) / 255.0F;
      var0[var1 + 3] = 1.0F;
   }

   public JumpCircleModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.shapeSetting = new ModeSetting(
         ЗД2,
         new SettingOption(ЗД6),
         new SettingOption(ЗД8),
         new SettingOption(ЗДю),
         new SettingOption(ЗДм),
         new SettingOption(ЗДь),
         new SettingOption(ЗДи),
         new SettingOption(ЗДе)
      );
      this.effectDurationSetting = new SliderSetting(ЗДМ, 2.8F, 1.5F, 4.5F).withStep(0.1F).visibleWhen(() -> this.shapeSetting.is(ЗАх));
      this.particleSpeedSetting = new SliderSetting(ЗДБ, 2.0F, 1.0F, 3.0F).withStep(0.1F).visibleWhen(() -> this.shapeSetting.is(ЗАс));
      this.jumpLogoRenderer = new JumpLogoRenderer();
      this.radiusSetting = new SliderSetting(ЗД弟, 1.5F, 1.0F, 2.0F)
         .withStep(0.1F)
         .visibleWhen(() -> !this.shapeSetting.is(ЗАН) && !this.shapeSetting.is(ЗАЩ) && !this.shapeSetting.is(ЗАа));
      this.useThemeColorSetting = new BooleanSetting(ЗДЬ, true).visibleWhen(() -> !this.shapeSetting.is(ЗАЕ) && !this.shapeSetting.is(ЗАЗ));
      this.glowColorSetting = new ColorSetting(ЗДУ, false, -1661312)
         .visibleWhen(() -> !this.shapeSetting.is(Зтш) && !this.shapeSetting.is(Зтц) && !this.useThemeColorSetting.getValue());
      this.distortionSetting = new BooleanSetting(ЗДС, false).visibleWhen(() -> this.shapeSetting.is(Зты));
      this.distortionStrengthSetting = new SliderSetting(ЗДд, 18.0F, 3.0F, 40.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.shapeSetting.is(ЗтI) && this.distortionSetting.getValue());
      this.Щ2 = new SliderSetting(ЗД3, 15.0F, 15.0F, 50.0F).withStep(1.0F).visibleWhen(() -> this.shapeSetting.is(Зту));
      this.secondaryCircleRadiusSetting = new SliderSetting(ЗДн, 1.25F, 0.5F, 2.5F).withStep(0.1F).visibleWhen(() -> this.shapeSetting.is(Зт0));
      this.glassSetting = new BooleanSetting(ЗДы, false).visibleWhen(() -> this.shapeSetting.is(Зт_));
      this.animationSetting = new ModeSetting(ЗДш, new SettingOption(ЗДц), new SettingOption(ЗШЕ), new SettingOption(ЗШЗ))
         .visibleWhen(() -> this.shapeSetting.is(Зтн));
      this.Щ8 = new SliderSetting(ЗШН, 3500.0F, 500.0F, 5000.0F).withStep(100.0F).visibleWhen(() -> this.shapeSetting.is(Зт1));
      this.rangeSetting = new SliderSetting(ЗШ必, 2.0F, 1.0F, 3.0F).withStep(0.1F).visibleWhen(() -> this.shapeSetting.is(ЗтХ));
      this.colorModeSetting = new ModeSetting(ЗШл, new SettingOption(ЗШД), new SettingOption(ЗШШ), new SettingOption(ЗШР), new SettingOption(ЗШз))
         .visibleWhen(() -> this.shapeSetting.is(Зт衣));
      this.primaryColorSetting = new ColorSetting(ЗШр, false, -45056)
         .visibleWhen(() -> this.shapeSetting.is(Зт9) && (this.colorModeSetting.is(Зтк) || this.colorModeSetting.is(Зт3)));
      this.诶 = new ColorSetting(ЗШт, false, -29184).visibleWhen(() -> this.shapeSetting.is(Зтд) && this.colorModeSetting.is(ЗтИ));
      this.deepLightSetting = new BooleanSetting(ЗША, true).visibleWhen(() -> this.shapeSetting.is(ЗтС));
      this.timeSetting = new SliderSetting(ЗШг, 1500.0F, 500.0F, 5000.0F).withStep(50.0F).visibleWhen(() -> this.shapeSetting.is(Зтб));
      this.sizeSetting = new SliderSetting(ЗШЮ, 3.0F, 0.5F, 3.0F).withStep(0.1F).visibleWhen(() -> this.shapeSetting.is(ЗтУ));
      this.animationTypeSetting = new ModeSetting(ЗШЧ, new SettingOption(ЗШв), new SettingOption(ЗШж), new SettingOption(ЗШщ))
         .visibleWhen(() -> this.shapeSetting.is(ЗтЬ));
      this.waveStrengthSetting = new SliderSetting(ЗШ7, 1.0F, 0.2F, 3.0F).withStep(0.1F).visibleWhen(() -> this.shapeSetting.is(ЗтВ));
      this.waveThicknessSetting = new SliderSetting(ЗШй, 0.5F, 0.3F, 0.8F).withStep(0.05F).visibleWhen(() -> this.shapeSetting.is(ЗтО));
      this.saturationSetting = new SliderSetting(ЗШ5, 0.0F, -1.0F, 1.0F).withStep(0.05F).visibleWhen(() -> this.shapeSetting.is(Зт弟));
      this.turbulenceSetting = new BooleanSetting(ЗШ6, true).visibleWhen(() -> this.shapeSetting.is(ЗтК));
      this.turbulenceStrengthSetting = new SliderSetting(ЗШ8, 0.5F, 0.1F, 2.0F)
         .withStep(0.1F)
         .visibleWhen(() -> this.shapeSetting.is(Зт西) && this.turbulenceSetting.getValue());
      this.waveGlowSetting = new BooleanSetting(ЗШи, true).visibleWhen(() -> this.shapeSetting.is(ЗтБ));
      this.glowHeightSetting = new SliderSetting(ЗШе, 22.0F, 15.0F, 45.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.shapeSetting.is(Зт诶) && this.waveGlowSetting.getValue());
      this.glowWidthSetting = new SliderSetting(ЗШЫ, 18.0F, 10.0F, 30.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.shapeSetting.is(ЗтЫ) && this.waveGlowSetting.getValue());
      this.glowColorStrengthSetting = new SliderSetting(ЗШК, 70.0F, 30.0F, 100.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.shapeSetting.is(Зтп) && this.waveGlowSetting.getValue());
      this.glowOpacitySetting = new SliderSetting(ЗШЬ, 60.0F, 20.0F, 80.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.shapeSetting.is(Зтч) && this.waveGlowSetting.getValue());
      this.colorStrengthSetting = new SliderSetting(ЗШд, 55.0F, 0.0F, 100.0F).withStep(1.0F).visibleWhen(() -> this.shapeSetting.is(ЗтМ));
      this.waveColorModeSetting = new ModeSetting(ЗШк, new SettingOption(ЗШ3), new SettingOption(ЗШ衣), new SettingOption(ЗШХ))
         .visibleWhen(() -> this.shapeSetting.is(Зте));
      this.Н2 = new BooleanSetting(ЗШ1, false).visibleWhen(() -> this.shapeSetting.is(Зть) && this.waveColorModeSetting.is(Зти));
      this.waveColorSetting = new ColorSetting(ЗШн, false, -1).visibleWhen(() -> this.shapeSetting.is(Зтю) && this.waveColorModeSetting.is(Зтм));
      this.secondaryWaveColorSetting = new ColorSetting(ЗШ_, false, -1661312)
         .visibleWhen(() -> this.shapeSetting.is(Зт6) && this.waveColorModeSetting.is(Зт8) && this.Н2.getValue());
      this.ЗI = new ArrayList<>();
      this.Зы = new ArrayList<>();
      this.Зш = new ArrayList<>();
      this.Зц = new ArrayList<>();
      this.НЕ = new ArrayList<>();
      this.ЗМ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗШу)
         .withVertexShader(ResourceIdentifiers.core(ЗШI))
         .withFragmentShader(ResourceIdentifiers.core(ЗШы))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЗШш)
         .withBlend(BlendFunction.ADDITIVE)
         .build();
      this.Зч = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗШц)
         .withVertexShader(ResourceIdentifiers.core(ЗРЕ))
         .withFragmentShader(ResourceIdentifiers.core(ЗРЗ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЗРН)
         .withBlend(BlendFunction.OVERLAY)
         .build();
      this.Зп = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗРЩ)
         .withUniform(ЗРа, UniformType.UNIFORM_BUFFER)
         .withVertexShader(ResourceIdentifiers.core(ЗРс))
         .withFragmentShader(ResourceIdentifiers.core(ЗРх))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЗР必)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
      this.ЗЫ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗРП)
         .withVertexShader(ResourceIdentifiers.core(ЗРф))
         .withFragmentShader(ResourceIdentifiers.core(ЗРл))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(ЗРД, UniformType.UNIFORM_BUFFER)
         .withSampler(ЗРШ)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
      this.З诶 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗРР)
         .withVertexShader(ResourceIdentifiers.core(ЗРз))
         .withFragmentShader(ResourceIdentifiers.core(ЗРр))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withBlend(BlendFunction.ADDITIVE)
         .build();
      this.ЗБ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗРГ)
         .withVertexShader(ResourceIdentifiers.core(ЗРт))
         .withFragmentShader(ResourceIdentifiers.core(ЗРА))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withBlend(BlendFunction.ADDITIVE)
         .build();
      this.З西 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗРг)
         .withVertexShader(ResourceIdentifiers.core(ЗРЖ))
         .withFragmentShader(ResourceIdentifiers.core(ЗРЭ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЗРЙ)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build();
      this.ЗК = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗРФ)
         .withVertexShader(ResourceIdentifiers.core(ЗРЮ))
         .withFragmentShader(ResourceIdentifiers.core(ЗРъ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withBlend(BlendFunction.ADDITIVE)
         .build();
      this.З弟 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗРЛ)
         .withVertexShader(ResourceIdentifiers.core(ЗРO))
         .withFragmentShader(ResourceIdentifiers.core(ЗРТ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withBlend(BlendFunction.ADDITIVE)
         .build();
      this.ЗО = RenderPipelineBuilder.create()
         .withLocation(ЗРЧ)
         .withVertexShader(ResourceIdentifiers.core(ЗРв))
         .withFragmentShader(ResourceIdentifiers.core(ЗРж))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(ЗРщ, UniformType.UNIFORM_BUFFER)
         .withSampler(ЗР7)
         .withSampler(ЗРl)
         .build();
      this.фН = true;
      this.field_897f__Matrix4f_1s5ad83 = new Matrix4f();
      this.playerTickEventListener = this::Ня;
      this.worldRenderEventListener = this::method_34;
      this.弟 = new int[49];
      this.addSettings(
         new Setting[]{
            this.shapeSetting,
            this.radiusSetting,
            this.useThemeColorSetting,
            this.glowColorSetting,
            this.effectDurationSetting,
            this.particleSpeedSetting,
            this.distortionSetting,
            this.distortionStrengthSetting,
            this.Щ2,
            this.secondaryCircleRadiusSetting,
            this.glassSetting,
            this.animationSetting,
            this.Щ8,
            this.rangeSetting,
            this.colorModeSetting,
            this.primaryColorSetting,
            this.诶,
            this.deepLightSetting,
            this.timeSetting,
            this.sizeSetting,
            this.animationTypeSetting,
            this.waveStrengthSetting,
            this.waveThicknessSetting,
            this.saturationSetting,
            this.turbulenceSetting,
            this.turbulenceStrengthSetting,
            this.waveGlowSetting,
            this.glowHeightSetting,
            this.glowWidthSetting,
            this.glowColorStrengthSetting,
            this.glowOpacitySetting,
            this.colorStrengthSetting,
            this.waveColorModeSetting,
            this.Н2,
            this.waveColorSetting,
            this.secondaryWaveColorSetting
         }
      );
   }

   private TextureTarget А(RenderTarget var1) {
      if (this.н == null) {
         this.н = new TextureTarget(Ззб, var1.width, var1.height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.н.width != var1.width || this.н.height != var1.height) {
         this.н.resize(var1.width, var1.height);
      }

      return this.н;
   }

   private void б(WorldRenderEvent var1, float var2) {
      RenderTarget var3 = MC.gameRenderer.mainRenderTarget();
      if (var3 != null
         && sg.ec.compat.RenderSystem.getColorTexture(var3) != null
         && sg.ec.compat.RenderSystem.getDepthTexture(var3) != null
         && !sg.ec.compat.RenderSystem.getDepthTexture(var3).isClosed()
         && var3.width > 0
         && var3.height > 0) {
         Vec3 var4 = var1.getCameraPosition();
         this.field_897f__Matrix4f_1s5ad83.set(var1.getProjectionMatrix()).mul(var1.getViewRotationMatrix()).invert();
         long var5 = System.currentTimeMillis();
         float var7 = 0.018F * this.waveStrengthSetting.getValue();
         float var8 = (float)var3.width / (float)Math.max(1, var3.height);
         boolean var9 = this.waveGlowSetting.getValue();
         boolean var10 = this._O();
         int var11 = var10 ? this.л(0) : 0;
         this.Ш(var3.width, var3.height);
         CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
         var12.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(var3), sg.ec.compat.RenderSystem.getColorTexture(this.field_5f), 0, 0, 0, 0, 0, var3.width, var3.height);
         MemoryStack var13 = MemoryStack.stackPush();

         label175: {
            try {
               Std140Builder var14 = Std140Builder.onStack(var13, 1648);
               int var15 = 0;
               float var16 = 0.0F;
               float[] var17 = new float[128];
               float[] var18 = new float[256];

               for (JumpCircleModule.RingState var20 : this.НЕ) {
                  if (var15 >= 16) {
                     break;
                  }

                  float var21 = (float)(var5 - var20.ЗЫ) / var2;
                  if (!(var21 < 0.0F) && !(var21 >= 1.0F) && Э(var20.field_34)) {
                     float var22 = this.Ня(var21);
                     float var23 = Mth.clamp(var21 / 0.1F, 0.0F, 1.0F);
                     float var24 = Mth.clamp((1.0F - var21) / 0.3F, 0.0F, 1.0F);
                     float var25 = var23 * var24;
                     float var26 = var20.а诶 * 0.75F;
                     float var27 = Math.max(0.15F, var26 * this.waveThicknessSetting.getValue() / 2.0F);
                     int var28 = var15 * 8;
                     var17[var28] = (float)(var20.field_34.x - var4.x);
                     var17[var28 + 1] = (float)(var20.field_34.y - var4.y);
                     var17[var28 + 2] = (float)(var20.field_34.z - var4.z);
                     var17[var28 + 3] = var22 * var26;
                     var17[var28 + 4] = var27;
                     var17[var28 + 5] = var7 * var25;
                     var17[var28 + 6] = var26;
                     var17[var28 + 7] = var25;
                     int var29 = var15 * 16;
                     if (var10) {
                        O(var18, var29, var11);
                        O(var18, var29 + 4, var11);
                        O(var18, var29 + 8, var11);
                        O(var18, var29 + 12, var11);
                     } else {
                        int var30 = (int)var16;
                        O(var18, var29, this.л(var30));
                        O(var18, var29 + 4, this.л(90 + var30));
                        O(var18, var29 + 8, this.л(180 + var30));
                        O(var18, var29 + 12, this.л(270 + var30));
                     }

                     var16 += 45.0F * (1.0F - var21);
                     var15++;
                  }
               }

               if (var15 == 0) {
                  break label175;
               }

               var14.putVec4(
                  (float)var15,
                  var8,
                  (float)(var5 % 100000L) / 1000.0F,
                  this.turbulenceSetting.getValue() ? 0.01F * this.turbulenceStrengthSetting.getValue() : 0.0F
               );
               var14.putVec4(
                  Mth.clamp(this.colorStrengthSetting.getValue() / 100.0F, 0.0F, 1.0F),
                  Mth.clamp(1.0F + this.saturationSetting.getValue(), 0.0F, 2.0F),
                  var9 ? 1.0F : 0.0F,
                  0.6F
               );
               var14.putVec4(
                  Mth.clamp(this.glowHeightSetting.getValue() / 100.0F, 0.05F, 5.0F),
                  Mth.clamp(this.glowWidthSetting.getValue() / 100.0F, 0.05F, 5.0F),
                  Mth.clamp(this.glowColorStrengthSetting.getValue() / 100.0F, 0.0F, 1.0F),
                  Mth.clamp(this.glowOpacitySetting.getValue() / 100.0F, 0.0F, 1.0F)
               );
               var14.putMat4f(this.field_897f__Matrix4f_1s5ad83);

               for (int var37 = 0; var37 < 32; var37++) {
                  int var40 = var37 * 4;
                  var14.putVec4(var17[var40], var17[var40 + 1], var17[var40 + 2], var17[var40 + 3]);
               }

               for (int var38 = 0; var38 < 64; var38++) {
                  int var41 = var38 * 4;
                  var14.putVec4(var18[var41], var18[var41 + 1], var18[var41 + 2], var18[var41 + 3]);
               }

               ByteBuffer var39 = var14.get();
               GpuBuffer var42 = RenderSystem.getDevice().createBuffer(() -> Зтщ, 128, var39);

               try {
                  RenderPass var43 = var12.createRenderPass(() -> Зтж, sg.ec.compat.RenderSystem.getColorTextureView(var3), Optional.empty());

                  try {
                     var43.setPipeline(this.ЗО);
                     var43.bindTexture(ЗтП, sg.ec.compat.RenderSystem.getColorTextureView(this.field_5f), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     var43.bindTexture(Зтф, sg.ec.compat.RenderSystem.getDepthTextureView(var3), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var43.setUniform(Зтл, var42);
                     var43.draw(3, 1, 0, 0);
                  } catch (Throwable var34) {
                     if (var43 != null) {
                        try {
                           var43.close();
                        } catch (Throwable var33) {
                           var34.addSuppressed(var33);
                        }
                     }

                     throw var34;
                  }

                  if (var43 != null) {
                     var43.close();
                  }
               } catch (Throwable var35) {
                  if (var42 != null) {
                     try {
                        var42.close();
                     } catch (Throwable var32) {
                        var35.addSuppressed(var32);
                     }
                  }

                  throw var35;
               }

               if (var42 != null) {
                  var42.close();
               }
            } catch (Throwable var36) {
               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (Throwable var31) {
                     var36.addSuppressed(var31);
                  }
               }

               throw var36;
            }

            if (var13 != null) {
               var13.close();
            }

            return;
         }

         if (var13 != null) {
            var13.close();
         }
      }
   }

   private void O(
      BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, float var5, float var6, float var7, Vector4f var8, Vector4f var9, Vector4f var10, Vector4f var11
   ) {
      float var12 = Mth.cos((double)var7);
      float var13 = Mth.sin((double)var7);
      float var14 = (float)(var3.y - var4.y) + 0.001F + var6;
      this.O(var1, var2, var3, var4, -var5, -var5, var14, var12, var13, 0.0F, 0.0F, var8);
      this.O(var1, var2, var3, var4, -var5, var5, var14, var12, var13, 0.0F, 1.0F, var9);
      this.O(var1, var2, var3, var4, var5, var5, var14, var12, var13, 1.0F, 1.0F, var10);
      this.O(var1, var2, var3, var4, var5, -var5, var14, var12, var13, 1.0F, 0.0F, var11);
   }

   private void O(BufferBuilder var1, int var2, RenderPipeline var3, AbstractTexture var4) {
      MeshData var5 = var1.build();
      if (var5 != null) {
         if (var2 == 0) {
            var5.close();
         } else {
            GpuBuffer var6 = null;

            try {
               DrawState var7 = var5.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               var6 = RenderSystem.getDevice().createBuffer(() -> Зтй, 32, var5.vertexBuffer());
               RenderTarget var12 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var14 = var13.createRenderPass(
                  () -> ЗтЪ, sg.ec.compat.RenderSystem.getColorTextureView(var12), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var12), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setPipeline(var3);
                  if (var4 != null) {
                     var14.bindTexture(Зръ, var4.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                  }

                  var14.setVertexBuffer(0, var6.slice());
                  var14.setIndexBuffer(var10, var11);
                  var14.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var22) {
                  if (var14 != null) {
                     try {
                        var14.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var14 != null) {
                  var14.close();
               }
            } finally {
               if (var6 != null) {
                  var6.close();
               }

               var5.close();
            }
         }
      }
   }

   private int А必() {
      return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.glowColorSetting.getValue();
   }

   private void O(
      BufferBuilder var1,
      Matrix4f var2,
      Vec3 var3,
      Vec3 var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      Vector4f var12
   ) {
      float var13 = var5 * var8 - var6 * var9;
      float var14 = var5 * var9 + var6 * var8;
      this.Ч(var1, var2, (float)(var3.x - var4.x) + var13, var7, (float)(var3.z - var4.z) + var14, var10, var11, var12);
   }

   private void O(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, float var5, float var6, float var7, Vector4f var8) {
      float var9 = Mth.cos((double)var7);
      float var10 = Mth.sin((double)var7);
      this.O(var1, var2, var3, var4, -var5, -var6, var9, var10, 0.0F, 0.0F, var8);
      this.O(var1, var2, var3, var4, var5, -var6, var9, var10, 1.0F, 0.0F, var8);
      this.O(var1, var2, var3, var4, var5, var6, var9, var10, 1.0F, 1.0F, var8);
      this.O(var1, var2, var3, var4, -var5, var6, var9, var10, 0.0F, 1.0F, var8);
   }

   private float O(Entity var1, double var2, double var4, double var6) {
      double var8 = var6 + 2.8F + 0.6;

      for (int var10 = 0; var10 < 4; var10++) {
         BlockHitResult var11 = this.O(var1, var2, var4, var8, var6 - 4.0);
         if (var11.getType() != Type.BLOCK) {
            return (float)var6;
         }

         float var12 = (float)var11.getLocation().y;
         if (var11.isInside()) {
            double var13 = var6 + 1.0;
            BlockHitResult var15 = this.O(var1, var2, var4, var13, var6 - 4.0);
            if (var15.getType() != Type.BLOCK) {
               return (float)var6;
            }

            float var16 = (float)var15.getLocation().y;
            boolean var17 = var15.isInside();
            if (!var17 && (double)var16 > var13 - 0.05) {
               BlockPos var18 = BlockPos.containing(var2, var13 + 0.5, var4);
               var17 = !MC.level.getBlockState(var18).getCollisionShape(MC.level, var18).isEmpty();
            }

            if (var17) {
               return (float)(var6 + 2.8F + 4.0);
            }

            var11 = var15;
            var12 = var16;
         }

         BlockPos var19 = var11.getBlockPos().below();
         boolean var14 = (double)var12 - var6 > 0.6 && MC.level.getBlockState(var19).getCollisionShape(MC.level, var19).isEmpty();
         if (!var14) {
            return this.O(var11.getBlockPos(), var2, var4, var12);
         }

         var8 = (double)var12 - 0.05;
      }

      return (float)var6;
   }

   private void O(
      BufferBuilder var1,
      Matrix4f var2,
      JumpCircleModule.CircleState var3,
      Vec3 var4,
      float var5,
      float var6,
      int var7,
      int var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      double var13 = var3.аO + (double)((float)var7 + var9) * var3.аЧ;
      double var15 = var3.аТ + (double)((float)var8 + var10) * var3.аЧ;
      double var17 = (double)(var11 + 0.04F);
      double var19 = var13 - var3.Еф.x;
      double var21 = var15 - var3.Еф.z;
      float var23 = (float)Math.sqrt(var19 * var19 + var21 * var21);
      float var24 = var23 / Math.max(1.0E-4F, var5);
      float var25 = Math.min(var24, 1.0F);
      float var26 = var23 > 1.0E-4F ? (float)(var19 / (double)var23) : 0.0F;
      float var27 = var23 > 1.0E-4F ? (float)(var21 / (double)var23) : 0.0F;
      float var28 = 0.5F + var26 * var25 * 0.5F;
      float var29 = 0.5F + var27 * var25 * 0.5F;
      float var30 = 1.0F - ъ(1.05F, 1.9F, var11 - (float)var3.Еф.y);
      float var31 = (0.5F + 0.5F * var25) * (1.0F - ъ(0.72F, 1.0F, var24));
      float var32 = var6 * var12 * var30 * var31;
      float var33 = (float)Math.atan2(var21, var19);
      int var34 = Math.floorMod(Math.round(var33 / (float) (Math.PI * 2) * 48.0F), 48);
      int var35 = this.useThemeColorSetting.getValue() ? this.弟[var34] : this.А必();
      this.Ч(var1, var2, (float)(var13 - var4.x), (float)(var17 - var4.y), (float)(var15 - var4.z), var28, var29, ColorUtils.normalizedArgb(Д(var35, var32)));
   }

   @Override
   public void onEnable() {
      this.jumpLogoRenderer.clear();
      this.ЗI.clear();
      this.Зы.clear();
      this.Зш.clear();
      this.Зц.clear();
      this.НЕ.clear();
      this.фН = true;
      this.фЩ = false;
      this.фа = false;
      this.хЬ = 0L;
      this.field_41d__AbstractTexture_1jlv3d = null;
      this.Щ = null;
   }

   private float Ня(float var1) {
      float var2 = Mth.clamp(var1, 0.0F, 1.0F);
      if (this.animationTypeSetting.is(ЗтД)) {
         return НШ(var2);
      } else {
         return this.animationTypeSetting.is(ЗтШ) ? var2 : Нт(var2);
      }
   }

   private static float НЫ(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 < 0.5F ? 2.0F * var0 * var0 : 1.0F - (float)Math.pow((double)(-2.0F * var0 + 2.0F), 2.0) / 2.0F;
   }

   private BlockHitResult O(Entity var1, double var2, double var4, double var6, double var8) {
      Vec3 var10 = new Vec3(var2, var6, var4);
      Vec3 var11 = new Vec3(var2, var8, var4);
      return MC.level.clip(new ClipContext(var10, var11, Block.COLLIDER, Fluid.NONE, var1));
   }

   private static float Ны(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      if (var0 != 0.0F && var0 != 1.0F) {
         return var0 < 0.5F
            ? (float)(Math.pow(2.0, (double)(20.0F * var0 - 10.0F)) / 2.0)
            : (float)((2.0 - Math.pow(2.0, (double)(-20.0F * var0 + 10.0F))) / 2.0);
      } else {
         return var0;
      }
   }

   private static int В(int var0, float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      return ColorUtils.packArgb(
         (int)((float)ColorUtils.red(var0) * var1),
         (int)((float)ColorUtils.green(var0) * var1),
         (int)((float)ColorUtils.blue(var0) * var1),
         (double)ColorUtils.alpha(var0)
      );
   }

   @Override
   public void onDisable() {
      this.jumpLogoRenderer.clear();
      this.ЗI.clear();
      this.Зы.clear();
      this.Зш.clear();
      this.Зц.clear();
      this.НЕ.clear();
      this.фН = true;
      this.фЩ = false;
      this.фа = false;
      this.хЬ = 0L;
      this.field_41d__AbstractTexture_1jlv3d = null;
      this.Щ = null;
      if (this.н != null) {
         this.н.destroyBuffers();
         this.н = null;
      }

      if (this.field_5f != null) {
         this.field_5f.destroyBuffers();
         this.field_5f = null;
      }
   }

   private float O(BlockPos var1, double var2, double var4, float var6) {
      double var7 = Mth.clamp(var2 - (double)var1.getX(), 0.0, 0.999);
      double var9 = Mth.clamp(var4 - (double)var1.getZ(), 0.0, 0.999);

      for (BlockPos var14 : new BlockPos[]{var1, var1.above()}) {
         VoxelShape var15 = MC.level.getBlockState(var14).getShape(MC.level, var14);
         if (!var15.isEmpty()) {
            double var16 = (double)var14.getY() + var15.bounds().maxY;
            if (var16 > (double)var6 && var16 - (double)var6 <= 0.3) {
               var6 = (float)var16;
            }
         }
      }

      return var6;
   }

   private static float ъ(float var0, float var1, float var2) {
      float var3 = Mth.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private void Ш(int var1, int var2) {
      if (this.field_5f == null) {
         this.field_5f = new TextureTarget(ЗтЛ, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.field_5f.width != var1 || this.field_5f.height != var2) {
         this.field_5f.resize(var1, var2);
      }
   }

   private void Ш(WorldRenderEvent var1) {
      if (!this.Зш.isEmpty()) {
         long var2 = System.currentTimeMillis();
         float var4 = this.Щ8.getValue();
         this.Зш.removeIf(var3 -> (float)(var2 - var3.必О) / var4 >= 1.0F);
         if (!this.Зш.isEmpty()) {
            Vec3 var5 = MC.gameRenderer.mainCamera().position();
            Matrix4f var6 = var1.getPoseStack().last().pose();
            float var7 = this.rangeSetting.getValue();
            boolean var8 = this.deepLightSetting.getValue();
            String var9 = this.animationSetting.getSelectedOption().getName();
            HashMap<Integer, List<JumpCircleModule.ColorParticle>> var10 = new HashMap<>();
            ArrayList<JumpCircleModule.ColorParticle> var11 = new ArrayList<>();

            for (JumpCircleModule.TimedParticle var13 : this.Зш) {
               float var14 = (float)(var2 - var13.必О) / var4;
               float var15 = 1.0F - var14;
               float var16 = Н4(1.0F - var15);
               float var17;
               float var18;
               float var19;
               switch (var9) {
                  case "FadeInOutRotate":
                     var17 = Нз(Н4(1.0F - var15));
                     if (var15 < 0.5F) {
                        var17 *= Ны(var17);
                     }

                     var18 = (var15 > 0.5F ? Нт(var16 * var16) : НШ(var16)) * var7;
                     var19 = (float)((double)Нд(var16) * 90.0 / (1.0 + (double)var16));
                     break;
                  case "FadeInExponent":
                     var17 = НЫ(var16);
                     float var22 = 1.70158F;
                     float var23 = var22 + 1.0F;
                     var18 = (float)(1.0 + (double)var23 * Math.pow((double)var15 - 1.0, 3.0) + (double)var22 * Math.pow((double)var15 - 1.0, 2.0)) * var7;
                     var19 = 0.0F;
                     break;
                  default:
                     var17 = var14 < 0.5F ? НЫ(var16) : var16;
                     var18 = (1.0F - НЫ(var14)) * var7;
                     var19 = (float)((double)Нд(var16) * -90.0);
               }

               if (!(var17 < 0.003921569F) && !(var18 < 0.02F)) {
                  float var43 = (var15 + 0.6F) % 1.0F;
                  if (var43 < 0.0F) {
                     var43++;
                  }

                  int var45 = Mth.clamp((int)Math.min(var43 * 199.5F, 199.0F), 0, 199);
                  int var48 = var13.Ав * 30;
                  JumpCircleModule.ColorParticle var50 = new JumpCircleModule.ColorParticle(var13.ЕЫ, var18, var19, var17, var48, var45);
                  var10.computeIfAbsent(var45, var0 -> new ArrayList<>()).add(var50);
                  if (var8) {
                     var11.add(var50);
                  }
               }
            }

            for (Entry<Integer, List<JumpCircleModule.ColorParticle>> var31 : var10.entrySet()) {
               BufferBuilder var33 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
               int var35 = 0;

               for (JumpCircleModule.ColorParticle var39 : var31.getValue()) {
                  var35 += this.O(var33, var6, var5, var39);
               }

               this.Ч(var33, field_41d__Identifier_1cexznrArray1[var31.getKey()], var35);
            }

            if (var8) {
               for (JumpCircleModule.ColorParticle var32 : var11) {
                  float var34 = 0.15F;
                  float var36 = НЫ(var32.必э);
                  float var38 = Math.max(1.0F, 40.0F * var36);
                  float var40 = var32.必я * var36 / 4.0F;
                  float var41 = var32.必я / 12.0F;
                  float var42 = (float)Math.toRadians((double)var32.必5);
                  BufferBuilder var44 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
                  int var46 = 0;
                  int var49 = var32.хн;
                  int[] var51 = new int[]{this.п(var49, 1.0F), this.п(var49 + 324, 1.0F), this.п(var49 + 648, 1.0F), this.п(var49 + 972, 1.0F)};

                  for (int var24 = 1; var24 < (int)var38; var24++) {
                     float var25 = (float)var24 / var38;
                     float var26 = Mth.lerp(var25 * ((var38 - 1.0F) / var38), var36 * var34, 0.0F);
                     if (!(var26 * 255.0F < 1.0F)) {
                        float var27 = var32.必я + Нз(Н4(var25 - 1.5F / var38)) * var41;
                        float var28 = var40 * (float)var24 / var38 - var40 / var38;
                        this.O(
                           var44,
                           var6,
                           var32.К,
                           var5,
                           var27 * 0.5F,
                           var28,
                           var42,
                           ColorUtils.normalizedArgb(В(var51[0], var26)),
                           ColorUtils.normalizedArgb(В(var51[1], var26)),
                           ColorUtils.normalizedArgb(В(var51[2], var26)),
                           ColorUtils.normalizedArgb(В(var51[3], var26))
                        );
                        var46 += 4;
                     }
                  }

                  this.Ч(var44, field_41d__Identifier_1cexznrArray1[var32.х_], var46);
               }
            }
         }
      }
   }

   private int л(int var1) {
      if (this.waveColorModeSetting.is(ЗтР)) {
         float var5 = ((float)System.currentTimeMillis() / 8.0F + (float)var1) % 360.0F / 360.0F;
         if (var5 < 0.0F) {
            var5++;
         }

         return Color.HSBtoRGB(var5, 1.0F, 1.0F) | 0xFF000000;
      } else if (!this.waveColorModeSetting.is(ЗтА) && this.waveColorModeSetting.is(Зтг)) {
         int var2 = this.waveColorSetting.getValue() | 0xFF000000;
         int var3 = this.Н2.getValue() ? this.secondaryWaveColorSetting.getValue() | 0xFF000000 : var2;
         if (var2 == var3) {
            return var2;
         } else {
            int var4 = (int)((System.currentTimeMillis() / 8L + (long)var1) % 360L);
            if (var4 >= 180) {
               var4 = 360 - var4;
            }

            return ColorUtils.lerpRgba(var2, var3, (float)var4 / 180.0F);
         }
      } else {
         return ColorUtils.animateSaturatedGradient(ThemeEditor.Я(ThemeColorRole.MAIN), ThemeEditor.Я(ThemeColorRole.MAIN_TWO), var1, 8);
      }
   }

   private void НН(WorldRenderEvent var1) {
      if (!this.Зы.isEmpty()) {
         Vec3 var2 = MC.gameRenderer.mainCamera().position();
         Matrix4f var3 = var1.getPoseStack().last().pose();
         Vector4f var4 = ColorUtils.normalizedArgb(this.А必());
         BufferBuilder var5 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var6 = 0;
         long var7 = System.currentTimeMillis();
         float var9 = (float)(var7 % 100000L) / 1000.0F;
         Iterator<JumpCircleModule.BurstState> var10 = this.Зы.iterator();

         while (var10.hasNext()) {
            JumpCircleModule.BurstState var11 = var10.next();
            float var12 = (float)(var7 - var11.хэ) / 1550.0F;
            if (var12 >= 1.0F) {
               var10.remove();
            } else {
               float var13 = this.НР(Mth.clamp(var12 / 0.4F, 0.0F, 1.0F));
               float var14 = 1.0F - this.НР(Mth.clamp(var12 / 0.05F, 0.0F, 1.0F));
               float var15 = this.НР(Mth.clamp((var12 - 0.58F) / 0.42000002F, 0.0F, 1.0F));
               float var16 = var13 >= 1.0F ? 0.85F + 0.15F * Mth.sin((double)(var9 * 42.0F + var11.з3)) : 1.0F;
               float var17 = (1.0F - var15) * var16;
               if (!(var17 <= 0.01F) && !(var13 <= 0.001F)) {
                  for (JumpCircleModule.Segment var19 : var11.З_) {
                     Vec3[] var20 = var19.З;
                     int var21 = var20.length - 1;
                     float var22 = Mth.clamp((var13 - var19.лг) / (1.0F - var19.лг), 0.0F, 1.0F);
                     if (!(var22 <= 0.001F)) {
                        float var23 = var22 * (float)var21;

                        for (int var24 = 0; var24 < var21 && !(var23 <= (float)var24); var24++) {
                           float var25 = Mth.clamp(var23 - (float)var24, 0.0F, 1.0F);
                           boolean var26 = var25 < 1.0F;
                           Vec3 var27 = var26 ? var20[var24].lerp(var20[var24 + 1], (double)var25) : var20[var24 + 1];
                           float var28 = (float)var24 / (float)var21;
                           float var29 = var28 + var25 / (float)var21;
                           float var30 = Mth.lerp(var28, 0.26F, 0.03F) * this.radiusSetting.getValue();
                           float var31 = Mth.lerp(var29, 0.26F, 0.03F) * this.radiusSetting.getValue();
                           float var32 = Mth.lerp((var28 + var29) * 0.5F, 1.0F, 0.45F);
                           float var33 = var26 ? 1.9F : 1.0F;
                           float var34 = var17 * var32 * var4.w * (1.0F + var14 * 1.6F) * var33;
                           float var35 = var26 ? 1.0F : Math.min(var28 * 1.6F, 1.0F);
                           Vector4f var36 = new Vector4f(
                              Mth.lerp(var35, 1.0F, var4.x), Mth.lerp(var35, 1.0F, var4.y), Mth.lerp(var35, 1.0F, var4.z), Mth.clamp(var34, 0.0F, 1.0F)
                           );
                           if (var30 > 0.001F && var31 > 0.001F) {
                              var6 += this.O(var5, var3, var11.Ея, var2, var20[var24], var27, var30, var31, var36);
                           }
                        }
                     }
                  }
               }
            }
         }

         this.Ч(var5, var6, this.З弟);
      }
   }

   private static boolean O(VoxelShape var0) {
      return !var0.isEmpty() && net.minecraft.world.level.block.Block.isShapeFullBlock(var0);
   }

   private static final class BurstState {
      private static final float зд = 1550.0F;
      private static final float зИ = 0.0F;
      private static final float з9 = 0.0F;
      private static final float зк = 0.0F;
      private final Vec3 Ея;
      private final long хэ;
      private final float з3;
      private final List<JumpCircleModule.Segment> З_;
      private static final float ЕтР = 1000.0F;
      private static final double Етз = Math.PI * 2;
      private static final double Етр = -0.26;
      private static final double ЕтГ = 0.26;
      private static final double Етт = 0.85;
      private static final double ЕтА = 0.7;
      private static final float Етг = 0.55F;
      private static final double ЕтЖ = 0.55;
      private static final double ЕтЭ = 0.45;
      private static final double ЕтЙ = 0.3;
      private static final double ЕтФ = 0.25;
      private static final float ЕтЮ = 0.75F;
      private static final double Етъ = -0.16;
      private static final double ЕтЛ = 0.16;
      private static final double ЕтO = 0.85;
      private static final double ЕтТ = 0.3;
      private static final double ЕтЧ = -1.4F;
      private static final double Етв = 1.4F;

      private static Vec3[] 必(Vec3 var0, Vec3 var1, double var2, double var4, int var6, ThreadLocalRandom var7) {
         Vec3[] var8 = new Vec3[var6 + 1];
         var8[0] = а(var0, var1);
         double sx = var2;
         double sxx = var4 / (double)var6;
         double sxxx = var1.x;
         double sxxxx = var1.z;

         for (int sxxxxx = 1; sxxxxx <= var6; sxxxxx++) {
            sx += var7.nextDouble(-0.16, 0.16);
            double sxxxxxx = sxx * (0.85 + var7.nextDouble() * 0.3);
            sxxx += Math.cos(sx) * sxxxxxx;
            sxxxx += Math.sin(sx) * sxxxxxx;
            var8[sxxxxx] = а(var0, new Vec3(sxxx, 0.0, sxxxx));
         }

         return var8;
      }

      private static List<JumpCircleModule.Segment> 必(Vec3 var0, float var1) {
         ThreadLocalRandom var2 = ThreadLocalRandom.current();
         int var3 = 7 + var2.nextInt(3);
         ArrayList var4 = new ArrayList(var3 * 2);

         for (int var5 = 0; var5 < var3; var5++) {
            double var6 = (Math.PI * 2) / (double)var3 * (double)var5 + var2.nextDouble(-0.26, 0.26);
            double var8 = (0.85 + var2.nextDouble() * 0.7) * (double)var1;
            byte var10 = 6;
            Vec3[] var11 = 必(var0, Vec3.ZERO, var6, var8, var10, var2);
            var4.add(new JumpCircleModule.Segment(var11, 0.0F));
            if (var11.length > 3 && var2.nextFloat() < 0.55F) {
               int var12 = 2 + var2.nextInt(var11.length - 3);
               double var13 = var6 + (double)(var2.nextBoolean() ? 1 : -1) * (0.55 + var2.nextDouble() * 0.45);
               double var15 = var8 * (0.3 + var2.nextDouble() * 0.25);
               Vec3[] var17 = 必(var0, var11[var12], var13, var15, 3, var2);
               float var18 = Mth.clamp((float)var12 / (float)var10, 0.0F, 0.75F);
               var4.add(new JumpCircleModule.Segment(var17, var18));
            }
         }

         return var4;
      }

      private BurstState(Vec3 var1, float var2) {
         this.Ея = var1;
         this.хэ = System.currentTimeMillis();
         this.з3 = ThreadLocalRandom.current().nextFloat() * 1000.0F;
         this.З_ = 必(var1, var2);
      }

      private static Vec3 а(Vec3 var0, Vec3 var1) {
         if (MinecraftAccess.MC.level == null) {
            return var1;
         } else {
            double var2 = var0.x + var1.x;
            double var4 = var0.z + var1.z;
            int var6 = MinecraftAccess.MC.level.getHeight(Types.MOTION_BLOCKING, Mth.floor(var2), Mth.floor(var4));
            double var7 = Mth.clamp((double)var6 - var0.y, -1.4F, 1.4F);
            return new Vec3(var1.x, var7, var1.z);
         }
      }
   }

   private static final class CircleState {
      private final Vec3 Еф;
      private final float ДI;
      private final double аO;
      private final double аТ;
      private final double аЧ;
      private final int Д3;
      private final float[] б;
      private final float[] С;
      private final boolean[] Н;
      private final List<float[]> ЗЛ;
      private final long сЧ = System.currentTimeMillis();
      private boolean хХ;
      private long св;
      private static final float ц7 = 350.0F;
      private static final long цl = 350L;

      private CircleState(
         Vec3 var1, float var2, double var3, double var5, double var7, int var9, float[] var10, float[] var11, boolean[] var12, List<float[]> var13
      ) {
         this.Еф = var1;
         this.ДI = var2;
         this.аO = var3;
         this.аТ = var5;
         this.аЧ = var7;
         this.Д3 = var9;
         this.б = var10;
         this.С = var11;
         this.Н = var12;
         this.ЗЛ = var13;
      }

      private boolean ц(long var1) {
         return this.хХ && var1 - this.св >= 350L;
      }

      private void ф必() {
         if (!this.хХ) {
            this.хХ = true;
            this.св = System.currentTimeMillis();
         }
      }

      private float и(long var1) {
         if (!this.хХ) {
            return 1.0F;
         } else {
            float var3 = Mth.clamp((float)(var1 - this.св) / 350.0F, 0.0F, 1.0F);
            return 1.0F - var3;
         }
      }
   }

   private static final class ColorParticle {
      private final Vec3 К;
      private final float 必я;
      private final float 必5;
      private final float 必э;
      private final int хн;
      private final int х_;

      private ColorParticle(Vec3 var1, float var2, float var3, float var4, int var5, int var6) {
         this.К = var1;
         this.必я = var2;
         this.必5 = var3;
         this.必э = var4;
         this.хн = var5;
         this.х_ = var6;
      }
   }

   private static final class RingState {
      private final Vec3 field_34;
      private final float а诶;
      private final long ЗЫ = System.currentTimeMillis();

      private RingState(Vec3 var1, float var2) {
         this.field_34 = var1;
         this.а诶 = var2;
      }
   }

   private static final class Segment {
      private final Vec3[] З;
      private final float лг;

      private Segment(Vec3[] var1, float var2) {
         this.З = var1;
         this.лг = var2;
      }
   }

   private static final class TimedParticle {
      private final Vec3 ЕЫ;
      private final long 必О = System.currentTimeMillis();
      private final int Ав;

      private TimedParticle(Vec3 var1, int var2) {
         this.ЕЫ = var1;
         this.Ав = var2;
      }
   }

   private static final class WaveParticle {
      private final Vec3 ч;
      private final long Нй;
      private final long НЯ;
      private final float 必с;
      private final float 必х;

      private WaveParticle(Vec3 var1, long var2, float var4, float var5) {
         this.ч = var1;
         this.Нй = System.currentTimeMillis();
         this.НЯ = var2;
         this.必с = var4;
         this.必х = var5;
      }
   }
}
