package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.math.Axis;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class HitEffectModule extends Module {
   private static final String MODULE_NAME = new String("HitEffect");
   private static final String MODULE_DESCRIPTION = new String("Пузырь / сфера / маркер / Шейдер при ударе");
   private static final String с40 = new String("Визуал");
   private static final long 必г = 1600L;
   private static final int ГО = 0;
   private static final int ГВ = 0;
   private static final int ГЬ = 0;
   private static final String с4у = new String("Режим");
   private static final int ГУ = 0;
   private static final String с4I = new String("Пузырь");
   private static int Гб;
   private static final float Гй = 0.0F;
   private static final double с6 = 0.0;
   private static final double с8 = 0.0;
   private static final String с4ы = new String("Сфера");
   private static final String с4ш = new String("Маркер");
   private static boolean ф6;
   private final BooleanSetting visualsSetting = new BooleanSetting(с40, true);
   private final ModeSetting modeSetting;
   private final ModeSetting fadingSetting;
   private final SliderSetting speedSetting;
   private final SliderSetting durationMillisSetting;
   private final SliderSetting sizeSetting;
   private final SliderSetting markerSizeSetting;
   private final SliderSetting appearDurationSetting;
   private final SliderSetting displayDurationSetting;
   private final SliderSetting disappearDurationSetting;
   private final BooleanSetting scaleAnimationSetting;
   private final BooleanSetting glowSetting;
   private final ModeSetting shaderTypeSetting;
   private final BooleanSetting shaderGlowSetting;
   private final SliderSetting shaderDurationMillisSetting;
   private final SliderSetting shaderRadiusSetting;
   private final SliderSetting waveStrengthSetting;
   private final BooleanSetting criticalHitsOnlySetting;
   private final ModeSetting shaderColorSetting;
   private final ColorSetting customShaderColorSetting;
   private final BooleanSetting moreEffectsSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting colorSetting;
   private final ColorSetting secondaryColorSetting;
   private final BooleanSetting soundSetting;
   private final ModeSetting hitSoundSetting;
   private final SliderSetting slashSizeSetting;
   private final SliderSetting slashDurationMillisSetting;
   private final List<HitEffectModule.HitAnimation> НД;
   private ClientLevel 西;
   private int ГС;
   private final RenderPipeline Зб;
   private final SliderSetting volumeSetting;
   private final List<HitEffectModule.BillboardParticle> НШ;
   private final List<HitEffectModule.TrailParticle> НР;
   private final List<HitEffectModule.ImpactTimeline> Нз;
   private final HitGlassEffects field_417__lGKLkqFQyqEcKX9y_195jw9y;
   private ClientLevel К;
   private final RenderPipeline ЗС;
   private final RenderPipeline Зд;
   private final RenderPipeline ЗИ;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<WorldSceneEffectsEvent> worldSceneEffectsEventListener;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private static final String с4ц = new String("Шейдер");
   private static final String сяЕ = new String("Полумесяц");
   private static final String сяЗ = new String("Когти");
   private static final String сяН = new String("Пропадание");
   private static final String сяЩ = new String("Альфа");
   private static final String сяа = new String("Разлом");
   private static final String сяс = new String("Сжатие");
   private static final String сях = new String("Спираль");
   private static final String ся必 = new String("Скорость");
   private static final float сяП = 0.25F;
   private static final float сяф = 3.0F;
   private static final float сял = 0.05F;
   private static final String сяД = new String("Длительность (мс)");
   private static final float сяШ = 450.0F;
   private static final float сяР = 100.0F;
   private static final float сяз = 2000.0F;
   private static final float сяр = 10.0F;
   private static final String сяГ = new String("Размер");
   private static final float сят = 1.25F;
   private static final float сяА = 0.3F;
   private static final float сяг = 3.0F;
   private static final float сяЖ = 0.05F;
   private static final String сяЭ = new String("Размер маркера");
   private static final float сяЙ = 0.5F;
   private static final float сяФ = 0.1F;
   private static final float сяЮ = 0.05F;
   private static final String сяъ = new String("Время появления");
   private static final float сяЛ = 100.0F;
   private static final float сяO = 50.0F;
   private static final float сяТ = 500.0F;
   private static final float сяЧ = 10.0F;
   private static final String сяв = new String("Время показа");
   private static final float сяж = 300.0F;
   private static final float сящ = 100.0F;
   private static final float ся7 = 1000.0F;
   private static final float сяl = 50.0F;
   private static final String сяо = new String("Время исчезновения");
   private static final float сяЪ = 200.0F;
   private static final float сяй = 50.0F;
   private static final float сяЯ = 500.0F;
   private static final float сяЦ = 10.0F;
   private static final String ся4 = new String("Масштаб-анимация");
   private static final String сяя = new String("Свечение");
   private static final String ся5 = new String("Вид шейдера");
   private static final String сяэ = new String("Стеклянный разлом");
   private static final String ся2 = new String("Жидкое стекло");
   private static final String ся6 = new String("Ударная линза");
   private static final String ся8 = new String("Свечение шейдера");
   private static final String сяю = new String("Время шейдера (мс)");
   private static final float сям = 520.0F;
   private static final float сяь = 100.0F;
   private static final float сяи = 2000.0F;
   private static final float сяе = 10.0F;
   private static final String сяМ = new String("Радиус шейдера");
   private static final float сяч = 0.85F;
   private static final float сяп = 0.1F;
   private static final float сяЫ = 3.0F;
   private static final float ся诶 = 0.05F;
   private static final String сяБ = new String("Сила волны");
   private static final float ся西 = 0.75F;
   private static final float сяК = 0.05F;
   private static final String ся弟 = new String("Только криты");
   private static final String сяО = new String("Цвет шейдера");
   private static final String сяВ = new String("Тема");
   private static final String сяЬ = new String("Свой");
   private static final String сяУ = new String("Враг");
   private static final String сяб = new String("Свой цвет шейдера");
   private static final int сяС = -12877066;
   private static final String сяд = new String("Больше эффектов");
   private static final String сяИ = new String("Авто цвет под тему");
   private static final String ся9 = new String("Цвет");
   private static final int сяк = -10962689;
   private static final String ся3 = new String("Цвет 2");
   private static final int ся衣 = -12829441;
   private static final String сяХ = new String("Звук");
   private static final String ся1 = new String("Звук удара");
   private static final String сян = new String("Удар 1");
   private static final String ся_ = new String("Удар 2");
   private static final String ся0 = new String("Удар 3");
   private static final String сяу = new String("Размер разреза");
   private static final float сяI = 1.25F;
   private static final float сяы = 0.3F;
   private static final float сяш = 3.0F;
   private static final float сяц = 0.05F;
   private static final String с5Е = new String("Время разреза (мс)");
   private static final float с5З = 420.0F;
   private static final float с5Н = 150.0F;
   private static final float с5Щ = 1200.0F;
   private static final float с5а = 10.0F;
   private static final String с5с = new String("dimasik/hit_slash");
   private static final String с5х = new String("dead_chams");
   private static final String с5必 = new String("hit_slash");
   private static final String с5П = new String("HitSlash");
   private static final String с5ф = new String("Громкость");
   private static final float с5л = 0.4F;
   private static final float с5Д = 0.1F;
   private static final float с5Ш = 0.05F;
   private static final String с5Р = new String("dimasik/hit_effect");
   private static final String с5з = new String("dead_chams");
   private static final String с5р = new String("dead_chams");
   private static final String с5Г = new String("Sampler0");
   private static final String с5т = new String("dimasik/hit_marker");
   private static final String с5А = new String("dead_chams");
   private static final String с5г = new String("dead_chams");
   private static final String с5Ж = new String("Sampler0");
   private static final String с5Э = new String("dimasik/hit_sphere");
   private static final String с5Й = new String("hit_sphere");
   private static final String с5Ф = new String("hit_sphere");
   private static final String с5Ю = new String("HitSphere");
   private static final String с5ъ = new String("Settings");
   private static final String с5Л = new String("Settings");
   private static final String с5O = new String("Свечение кольца");
   private static final String с5Т = new String("Свечение шейдера");
   private static final String с5Ч = new String("Время кольца (мс)");
   private static final String с5в = new String("Время шейдера (мс)");
   private static final String с5ж = new String("Радиус кольца");
   private static final String с5щ = new String("Радиус шейдера");
   private static final String с57 = new String("Цвет кольца");
   private static final String с5l = new String("Цвет шейдера");
   private static final String с5о = new String("Свой цвет кольца");
   private static final String с5Ъ = new String("Свой цвет шейдера");
   private static final String с5й = new String("Режим");
   private static final String с5Я = new String("shader");
   private static final String с5Ц = new String("Режим");
   private static final String с54 = new String("Режим");
   private static final String с5я = new String("Шейдер");
   private static final String с55 = new String("Режим Binds");
   private static final String с5э = new String("Режим Binds");
   private static final String с52 = new String("shader");
   private static final String с56 = new String("Шейдер");
   private static final String с58 = new String("Шейдер");
   private static final String с5ю = new String("shader");
   private static final String с5м = new String(" Bind");
   private static final String с5ь = new String(" Binds");
   private static final String с5и = new String("Шейдер");
   private static final double с5е = 1.0E-6;
   private static final double с5М = 0.045;
   private static final String с5ч = new String("Когти");
   private static final String с5п = new String("Сфера");
   private static final double с5Ы = 1.55;
   private static final double с5诶 = 2.25;
   private static final String с5Б = new String("Маркер");
   private static final double с5西 = 360.0;
   private static final float с5К = 1.1F;
   private static final double с5弟 = 0.2F;
   private static final double с5О = 0.12F;
   private static final String с5В = new String("Удар 2");
   private static final String с5Ь = new String("Удар 3");
   private static final String с5У = new String("minecraft");
   private static final String с5б = new String("entity.player.attack");
   private static final float с5С = 0.8F;
   private static final float с5д = 1100.0F;
   private static final float с5И = 750.0F;
   private static final float с59 = 450.0F;
   private static final float с5к = 0.05F;
   private static final float с53 = 80.0F;
   private static final double с5衣 = 1.0E-4;
   private static final double с5Х = 1.0E-4;
   private static final String с51 = new String("Шейдер");
   private static final String с5н = new String("Сфера");
   private static final String с5_ = new String("Маркер");
   private static final String с50 = new String("Полумесяц");
   private static final String с5у = new String("Когти");
   private static final float с5I = 1000000.0F;
   private static final float с5ы = 0.86F;
   private static final float с5ш = 0.2F;
   private static final float с5ц = 4.0F;
   private static final double сэЕ = 0.57;
   private static final double сэЗ = 1.0E-6;
   private static final double сэН = 1.0E-6;
   private static final float сэЩ = 0.6F;
   private static final double сэа = 0.65;
   private static final double сэс = 0.1;
   private static final double сэх = 0.2;
   private static final double сэ必 = 0.4;
   private static final double сэП = 0.825;
   private static final int сэф = -16777216;
   private static final int сэл = -16777216;
   private static final String сэД = new String("HitSlash");
   private static final float сэШ = 0.72F;
   private static final double сэР = 12.0;
   private static final double сэз = 90.0;
   private static final double сэр = Math.PI;
   private static final float сэГ = 0.8F;
   private static final double сэт = 18.0;
   private static final double сэА = 162.0;
   private static final double сэг = 0.6;
   private static final double сэЖ = 0.16;
   private static final double сэЭ = 0.55;
   private static final double сэЙ = 0.08;
   private static final int сэФ = -16777216;
   private static final float сэЮ = 48.0F;
   private static final float сэъ = 48.0F;
   private static final double сэЛ = 0.17;
   private static final double сэO = Math.PI;
   private static final double сэТ = 0.65;
   private static final double сэЧ = 0.008;
   private static final double сэв = 0.17;
   private static final double сэж = Math.PI;
   private static final double сэщ = 0.65;
   private static final double сэ7 = 0.008;
   private static final float сэl = 0.045F;
   private static final float сэо = 0.55F;
   private static final float сэЪ = 0.72F;
   private static final double сэй = 0.45;
   private static final double сэЯ = 0.2;
   private static final double сэЦ = 0.2;
   private static final double сэ4 = 0.65;
   private static final double сэя = 0.018;
   private static final double сэ5 = 0.55;
   private static final int сээ = -16777216;
   private static final double сэ2 = 0.55;
   private static final double сэ6 = 2.0;
   private static final float сэ8 = 3.0F;
   private static final float сэю = 3.0F;
   private static final float сэм = 25.0F;
   private static final float сэь = 130.0F;
   private static final float сэи = 155.0F;
   private static final float сэе = 130.0F;
   private static final String сэМ = new String("Стеклянный разлом");
   private static final String сэч = new String("Жидкое стекло");
   private static final String сэп = new String("Свой");
   private static final String сэЫ = new String("Custom");
   private static final String сэ诶 = new String("Враг");
   private static final String сэБ = new String("Enemy");
   private static final String сэ西 = new String("Theme");
   private static final String сэК = new String("Шейдер");
   private static final double сэ弟 = 2.0;
   private static final double сэО = 6.0;
   private static final float сэВ = 0.01F;
   private static final float сэЬ = 1600.0F;
   private static final float сэУ = 0.22F;
   private static final float сэб = 0.225F;
   private static final float сэС = 0.4F;
   private static final float сэд = 3.0F;
   private static final float сэИ = 0.02F;
   private static final float сэ9 = 1.55F;
   private static final float сэк = 1.5F;
   private static final float сэ3 = -210.0F;
   private static final float сэ衣 = 0.5F;
   private static final float сэХ = 0.5F;
   private static final String сэ1 = new String("Альфа");
   private static final long сэн = 100000L;
   private static final float сэ_ = 1000.0F;
   private static final float сэ0 = 0.15F;
   private static final float сэу = 0.15F;
   private static final float сэI = 0.15F;
   private static final float сэы = 0.85F;
   private static final float сэш = 0.01F;
   private static final float сэц = 0.15F;
   private static final float с2Е = 0.15F;
   private static final float с2З = 0.85F;
   private static final double с2Н = 0.4;
   private static final double с2Щ = 1.2;
   private static final double с2а = 0.5;
   private static final String с2с = new String("Разлом");
   private static final float с2х = 0.15F;
   private static final float с2必 = 0.65F;
   private static final float с2П = 0.65F;
   private static final float с2ф = 0.35F;
   private static final String с2л = new String("Сжатие");
   private static final String с2Д = new String("Спираль");
   private static final double с2Ш = 0.85;
   private static final double с2Р = 720.0;
   private static final double с2з = 2.0;
   private static final double с2р = 0.32;
   private static final double с2Г = 1.8;
   private static final float с2т = 0.5F;
   private static final float с2А = 0.5F;
   private static final double с2г = 0.18;
   private static final double с2Ж = 0.6;
   private static final double с2Э = 0.5;
   private static final float с2Й = 0.35F;
   private static final float с2Ф = 0.8F;
   private static final long с2Ю = 3600L;
   private static final float с2ъ = 3600.0F;
   private static final float с2Л = 360.0F;
   private static final double с2O = 1.35;
   private static final double с2Т = 0.22;
   private static final double с2Ч = 60.0;
   private static final double с2в = 37.0;
   private static final String с2ж = new String("Разлом");
   private static final String с2щ = new String("Сжатие");
   private static final String с27 = new String("Спираль");
   private static final float с2l = 3.0F;
   private static final double с2о = 1.15;
   private static final String с2Ъ = new String("Пузырь");
   private static final String с2й = new String("Сфера");
   private static final float с2Я = 300.0F;
   private static final float с2Ц = 0.05F;
   private static final float с24 = 0.5F;
   private static final float с2я = 0.5F;
   private static final float с25 = 0.5F;
   private static final String с2э = new String("HitSphere");
   private static final String с22 = new String("Sampler0");
   private static final float с26 = 1.70158F;
   private static final double с28 = 3.0;
   private static final double с2ю = 2.0;
   private static final long с2м = 48879L;
   private static final float с2ь = 0.5F;
   private static final float с2и = 0.65F;
   private static final float с2е = 0.5F;
   private static final float с2М = 0.65F;
   private static final float с2ч = 4.0F;
   private static final float с2п = 4.0F;
   private static final float с2Ы = 0.5F;
   private static final String с2诶 = new String("hitEffect");
   private static final String с2Б = new String("hitSpheres");
   private static final float с2西 = 1600.0F;
   private static final String с2К = new String("Hit slash");
   private static final float с2弟 = 1000000.0F;
   private static final String с2О = new String("Шейдер");
   private static final String с2В = new String("Пузырь");
   private static final String с2Ь = new String("Сфера");
   private static final String с2У = new String("Шейдер");
   private static final String с2б = new String("Шейдер");
   private static final String с2С = new String("Сфера");
   private static final String с2д = new String("Шейдер");
   private static final String с2И = new String("Свой");
   private static final String с29 = new String("Шейдер");
   private static final String с2к = new String("Шейдер");
   private static final String с23 = new String("Шейдер");
   private static final String с2衣 = new String("Шейдер");
   private static final String с2Х = new String("Шейдер");
   private static final String с21 = new String("Шейдер");
   private static final String с2н = new String("Шейдер");
   private static final String с2_ = new String("Маркер");
   private static final String с20 = new String("Маркер");
   private static final String с2у = new String("Маркер");
   private static final String с2I = new String("Маркер");
   private static final String с2ы = new String("Маркер");
   private static final String с2ш = new String("Маркер");
   private static final String с2ц = new String("Сфера");
   private static final String с6Е = new String("Сфера");
   private static final String с6З = new String("Сфера");
   private static final String с6Н = new String("Сфера");
   private static final String с6Щ = new String("dimasik");
   private static final String с6а = new String("images/hiteffect/bubble.png");
   private static final String с6с = new String("dimasik");
   private static final String с6х = new String("images/particles/bloom.png");
   private static final String с6必 = new String("dimasik");
   private static final String с6П = new String("images/hiteffect/marker.png");
   private static final float с6ф = 75.0F;
   private static final float с6л = -75.0F;
   private static final float с6Д = 45.0F;
   private static final float с6Ш = -45.0F;
   private static final float с6Р = 10.0F;
   private static final float с6з = -10.0F;
   private static final float с6р = 60.0F;
   private static final float с6Г = -60.0F;
   private static final String с6т = new String("dimasik");
   private static final String с6А = new String("hit_effect.hit_2");
   private static final String с6г = new String("dimasik");
   private static final String с6Ж = new String("hit_effect.hit_3");
   private static final Identifier Еа = Identifier.fromNamespaceAndPath(с6Щ, с6а);
   private static final Identifier Ес = Identifier.fromNamespaceAndPath(с6с, с6х);
   private static final Identifier Ех = Identifier.fromNamespaceAndPath(с6必, с6П);
   private static final float[] Ер = new float[]{75.0F, -75.0F, 45.0F, -45.0F, 10.0F, -10.0F, 60.0F, -60.0F};
   private static final HitEffectModule.SpriteTransform[] field_417__HitEffectModule_tuQVGS06nAYsJY1L_we1lqjArray1 = method_431__HitEffectModule_tuQVGS06nAYsJY1L_we1lqjArray1();
   private static final SoundEvent Р = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(с6т, с6А));
   private static final SoundEvent з = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(с6г, с6Ж));

   private static float бб(float var0) {
      return var0 * var0 * var0;
   }

   private int О(
      BufferBuilder var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, float var13, int var14
   ) {
      return this.б(var1, var2, var3, var5, var7, var9, var10, var11, var12, var13, var14, var14, var14, var14);
   }

   private void мБ(WorldRenderEvent var1) {
      if (!this.НР.isEmpty()) {
         Camera var2 = MC.gameRenderer.mainCamera();
         Vec3 var3 = var2.position();
         Quaternionf var4 = var2.rotation();
         Vector3f var5 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var4);
         Vector3f var6 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var4);
         Vec3 var7 = new Vec3((double)var5.x, (double)var5.y, (double)var5.z);
         Vec3 var8 = new Vec3((double)var6.x, (double)var6.y, (double)var6.z);
         Matrix4f var9 = var1.getPoseStack().last().pose();
         long var10 = System.currentTimeMillis();
         String var12 = this.fadingSetting.getSelectedOption() == null ? сэ1 : this.fadingSetting.getSelectedOption().getName();
         float var13 = ч(var12);
         float var14 = (float)(var10 % 100000L) / 1000.0F;
         BufferBuilder var15 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         ArrayList var16 = new ArrayList(this.НР.size());
         ArrayList<HitEffectModule.CubeInstance> var17 = new ArrayList<>(this.НР.size());
         int var18 = 0;
         Iterator<HitEffectModule.TrailParticle> var19 = this.НР.iterator();

         while (var19.hasNext()) {
            HitEffectModule.TrailParticle var20 = var19.next();
            float var21 = Math.min(1.0F, (float)(var10 - var20.НП) / var20.сЯ);
            if (var21 >= 1.0F) {
               var19.remove();
            } else {
               float var22 = var21 < 0.15F ? var21 / 0.15F : 1.0F - (var21 - 0.15F) / 0.85F;
               var22 = Mth.clamp(var22, 0.0F, 1.0F);
               var22 *= var22;
               if (!(var22 <= 0.01F)) {
                  float var23 = var21 > 0.15F ? (var21 - 0.15F) / 0.85F : 0.0F;
                  double var24 = (0.4 + (double)var21 * 1.2) * (double)this.sizeSetting.getValue().floatValue();
                  double var26 = var24 * 0.5;
                  float var28 = var22;
                  double var29 = var26;
                  boolean var31 = false;
                  float var32 = 0.0F;
                  Vec3 var33 = var7;
                  Vec3 var34 = var8;
                  if (var12.equals(с2с)) {
                     float var35 = Math.min(1.0F, var21 / 0.15F);
                     if (var21 < 0.65F) {
                        var28 = var35;
                     } else {
                        var32 = (var21 - 0.65F) / 0.35F;
                        var28 = (1.0F - var32) * (1.0F - var32);
                        var31 = true;
                     }
                  } else if (var23 > 0.0F) {
                     if (var12.equals(с2л)) {
                        var29 = var26 * (1.0 - (double)var23);
                     } else if (var12.equals(с2Д)) {
                        var29 = var26 * (1.0 - (double)var23 * 0.85);
                        double var70 = (double)(var23 * var23) * Math.toRadians(720.0);
                        double var37 = Math.cos(var70);
                        double var39 = Math.sin(var70);
                        var33 = var7.scale(var37).add(var8.scale(var39));
                        var34 = var7.scale(-var39).add(var8.scale(var37));
                     }
                  }

                  Vec3 var71 = var20.field_32.subtract(var3);
                  int var36 = this.я(var20.ск * 40);
                  int var72 = 0;
                  if (var31) {
                     double var38 = 2.0 * var29;
                     double var40 = var29 * 0.32;
                     double var42 = (double)(var32 * var32) * 1.8;
                     Vec3 var44 = new Vec3(0.0, -var42, 0.0);

                     for (HitEffectModule.SpriteTransform var48 : field_417__HitEffectModule_tuQVGS06nAYsJY1L_we1lqjArray1) {
                        double var49 = (double)(var48.cv - 0.5F);
                        double var51 = (double)(var48.cu - 0.5F);
                        double var53 = (double)var48.spin * 0.18 * (double)var32;
                        Vec3 var55 = var71.add(var7.scale(var49 * var38 + var53)).add(var8.scale(var51 * var38)).add(var44);
                        double var56 = var40 * (0.6 + 0.5 * (double)Math.abs(var48.spin));
                        float var58 = var28 * (1.0F - var32 * 0.35F);
                        var72 += this.б(var15, var9, var55, var33, var34, var56, ColorUtils.withOpacity(var36, var58));
                     }
                  } else {
                     var72 += this.б(var15, var9, var71, var33, var34, var29, ColorUtils.withOpacity(var36, var28));
                  }

                  int var73 = var72 / 4 * 6;
                  Vector4f var74 = ColorUtils.normalizedArgb(var36);
                  MemoryStack var75 = MemoryStack.stackPush();

                  try {
                     ByteBuffer var41 = Std140Builder.onStack(var75, 32)
                        .putVec4(var21, var28, var13, var14 + (float)var20.ск)
                        .putVec4(var74.x, var74.y, var74.z, var32)
                        .get();
                     var16.add(new HitEffectModule.DrawRange(var18, var73, GpuStaging.uploadUniforms(var41)));
                  } catch (Throwable var60) {
                     if (var75 != null) {
                        try {
                           var75.close();
                        } catch (Throwable var59) {
                           var60.addSuppressed(var59);
                        }
                     }

                     throw var60;
                  }

                  if (var75 != null) {
                     var75.close();
                  }

                  var18 += var73;
                  if (this.moreEffectsSetting.getValue() && !var31) {
                     var17.add(new HitEffectModule.CubeInstance(var71, var29, ColorUtils.withOpacity(var36, var28 * 0.8F), var20.ск));
                  }
               }
            }
         }

         this.б(var15, var16);
         if (!var17.isEmpty()) {
            BufferBuilder var61 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var62 = 0;
            float var65 = (float)(var10 % 3600L) / 3600.0F * 360.0F;

            for (HitEffectModule.CubeInstance var67 : var17) {
               double var25 = var67.halfSize * 1.35;
               double var27 = var67.halfSize * 0.22;

               for (int var68 = 0; var68 < 6; var68++) {
                  double var30 = Math.toRadians((double)var65 + (double)var68 * 60.0 + (double)var67.seed * 37.0);
                  Vec3 var69 = var67.center.add(var7.scale(Math.cos(var30) * var25)).add(var8.scale(Math.sin(var30) * var25));
                  var62 += this.О(var61, var9, var69, var7, var8, var27, var67.color);
               }
            }

            this.Ш(var61, Ес, var62);
         }
      }
   }

   private void гй() {
      if (this.isEnabled() && this.visualsSetting.getValue() && this.modeSetting.is(сэК)) {
         this.гь();
         this.г5();
         this.field_417__lGKLkqFQyqEcKX9y_195jw9y.Я(MC);
      }
   }

   private static boolean method_37(Identifier var0) {
      if (var0 != null && с5У.equals(var0.getNamespace()) && var0.getPath().startsWith(с5б)) {
         try {
            HitEffectModule var1 = DimasikClient.getInstance().getManagers().getModules().getHitEffect();
            return var1 != null && var1.isEnabled() && var1.soundSetting.getValue();
         } catch (Throwable var21) {
            return false;
         }
      } else {
         return false;
      }
   }

   private void ы(AttackEntityEvent var1) {
      if (this.isEnabled() && MC.player != null && MC.level != null && var1.getStage() == AttackEntityEvent.Stage.POST && var1.getPlayer() == MC.player) {
         Entity var2 = var1.getTarget();
         if (this.modeSetting.is(с5и)) {
            if (var2 instanceof LivingEntity var9 && var9.isAlive()) {
               this.гъ();
            }

            if (this.visualsSetting.getValue()) {
               this.гь();
               this.г5();
               if (var2 != null) {
                  this.field_417__lGKLkqFQyqEcKX9y_195jw9y.ф(MC, this.б(MC.player, var2), this.л2());
               }
            }
         } else if (var2 instanceof LivingEntity var3 && var3.isAlive()) {
            this.гъ();
            if (this.visualsSetting.getValue()) {
               if (this.лс()) {
                  if (this.西 != MC.level) {
                     this.НД.clear();
                  }

                  this.西 = MC.level;
                  Vec3 var12 = this.б(var1.getPlayer(), var3);
                  if (OptimizationModule.isWithinParticleRange(var12.x, var12.y, var12.z)) {
                     Vec3 var15 = MC.gameRenderer.mainCamera().position().subtract(var12);
                     if (var15.lengthSqr() > 1.0E-6) {
                        var12 = var12.add(var15.normalize().scale(0.045));
                     }

                     int var16 = this.ГС++ & 1023;
                     int var17 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue();
                     int var8 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : this.secondaryColorSetting.getValue();
                     this.НД
                        .add(
                           new HitEffectModule.HitAnimation(
                              System.nanoTime(),
                              this.slashDurationMillisSetting.getValue(),
                              this.slashSizeSetting.getValue(),
                              this.modeSetting.is(с5ч) ? 1 : 0,
                              var16,
                              Ер[var16 % Ер.length],
                              var17,
                              var8,
                              var3
                           )
                        );

                     while (this.НД.size() > Math.max(1, OptimizationModule.limitEffectCount(24))) {
                        this.НД.removeFirst();
                     }
                  }
               } else if (this.modeSetting.is(с5п)) {
                  float var11 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
                  Vec3 var14 = О(var3, var11).add(0.0, (double)var3.getBbHeight() / 1.55 / (var3.isBaby() ? 2.25 : 1.0), 0.0);
                  if (OptimizationModule.isWithinParticleRange(var14.x, var14.y, var14.z)) {
                     this.НР.add(new HitEffectModule.TrailParticle(var14, this.Я0()));

                     while (this.НР.size() > OptimizationModule.limitEffectCount(32)) {
                        this.НР.removeFirst();
                     }
                  }
               } else if (this.modeSetting.is(с5Б)) {
                  Vec3 var10 = this.б(var1.getPlayer(), var3);
                  if (OptimizationModule.isWithinParticleRange(var10.x, var10.y, var10.z)) {
                     this.Нз
                        .add(
                           new HitEffectModule.ImpactTimeline(
                              var10,
                              System.currentTimeMillis(),
                              this.appearDurationSetting.getValue().longValue(),
                              this.displayDurationSetting.getValue().longValue(),
                              this.disappearDurationSetting.getValue().longValue()
                           )
                        );

                     while (this.Нз.size() > OptimizationModule.limitEffectCount(32)) {
                        this.Нз.removeFirst();
                     }
                  }
               } else {
                  Vec3 var4 = new Vec3(var1.getPlayer().getX(), var1.getPlayer().getY(), var1.getPlayer().getZ());
                  Vec3 var5 = this.б(var3, var4);
                  Vec3 var6 = this.б(var1.getPlayer(), var3);
                  if (OptimizationModule.isWithinParticleRange(var6.x, var6.y, var6.z)) {
                     float var7 = (float)Math.toDegrees(Math.atan2(var5.x, var5.z));
                     this.НШ.add(new HitEffectModule.BillboardParticle(var6, System.currentTimeMillis(), (float)(Math.random() * 360.0), var7));

                     while (this.НШ.size() > OptimizationModule.limitEffectCount(32)) {
                        this.НШ.removeFirst();
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void loadSettings(JsonObject var1) {
      if (var1 != null && var1.has(с5ъ)) {
         var1 = var1.deepCopy();
         JsonObject var2 = var1.getAsJsonObject(с5Л);
         必(var2, с5O, с5Т);
         必(var2, с5Ч, с5в);
         必(var2, с5ж, с5щ);
         必(var2, с57, с5l);
         必(var2, с5о, с5Ъ);
         if (var2.has(с5й) && с5Я.equals(var2.get(с5Ц).getAsString())) {
            var2.addProperty(с54, с5я);
            if (var2.has(с55)) {
               JsonObject var3 = var2.getAsJsonObject(с5э);
               if (var3.has(с52) && !var3.has(с56)) {
                  var3.add(с58, var3.remove(с5ю));
               }
            }
         }
      }

      super.loadSettings(var1);
   }

   private int б(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, double var6, int var8) {
      double var9 = var6 * 1.15;
      Vec3 var11 = var4.scale(var9);
      Vec3 var12 = var5.scale(var9);
      Vec3 var13 = var3.subtract(var11).subtract(var12);
      Vec3 var14 = var3.add(var11).subtract(var12);
      Vec3 var15 = var3.add(var11).add(var12);
      Vec3 var16 = var3.subtract(var11).add(var12);
      Vector4f var17 = ColorUtils.normalizedArgb(var8);
      this.Ш(var1, var2, (float)var13.x, (float)var13.y, (float)var13.z, 0.0F, 1.0F, var17);
      this.Ш(var1, var2, (float)var14.x, (float)var14.y, (float)var14.z, 1.0F, 1.0F, var17);
      this.Ш(var1, var2, (float)var15.x, (float)var15.y, (float)var15.z, 1.0F, 0.0F, var17);
      this.Ш(var1, var2, (float)var16.x, (float)var16.y, (float)var16.z, 0.0F, 0.0F, var17);
      return 4;
   }

   private static float бО(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F);
      float var2 = 1.70158F;
      float var3 = var2 + 1.0F;
      return 1.0F + var3 * (float)Math.pow((double)(var1 - 1.0F), 3.0) + var2 * (float)Math.pow((double)(var1 - 1.0F), 2.0);
   }

   private void м西(WorldRenderEvent var1) {
      if (!this.НШ.isEmpty()) {
         Camera var2 = MC.gameRenderer.mainCamera();
         Vec3 var3 = var2.position();
         PoseStack var4 = var1.getPoseStack();
         long var5 = System.currentTimeMillis();
         BufferBuilder var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int vertexCount = 0;

         for (HitEffectModule.BillboardParticle var10 : this.НШ) {
            float var11 = (float)(var5 - var10.spawnTime) / 1600.0F;
            if (!(var11 >= 1.0F)) {
               float var12 = Math.max(0.0F, Math.min(1.0F, var11 / 0.22F));
               float var13 = Math.max(0.0F, Math.min(1.0F, (var11 - 0.225F) / 0.4F));
               float var14 = var12 * var12 * (3.0F - 2.0F * var12);
               float var15 = 1.0F - var13 * var13;
               float var16 = 0.02F + 1.55F * var14 * var15;
               float var17 = 1.0F - var13 * var13 * var13;
               float var18 = (float)(var5 - var10.spawnTime) / 1.5F + var10.spinSeed;
               Vec3 var19 = var10.pos.subtract(var3);
               int var20 = ColorUtils.withOpacity(this.я(0), var17);
               var4.pushPose();
               var4.translate(var19.x, var19.y, var19.z);
               var4.mulPose(Axis.YP.rotationDegrees(var10.sideYaw));
               var4.mulPose(Axis.XP.rotationDegrees(-210.0F));
               var4.mulPose(Axis.ZP.rotationDegrees(var18));
               float var21 = -var16 * 0.5F;
               float var22 = -var16 * 0.5F;
               Matrix4f var23 = var4.last().pose();
               Vector4f var24 = ColorUtils.normalizedArgb(var20);
               var7.addVertex(var23, var21, var22, 0.0F).setUv(0.0F, 0.0F).setColor(var24.x, var24.y, var24.z, var24.w);
               var7.addVertex(var23, var21, var22 + var16, 0.0F).setUv(0.0F, 1.0F).setColor(var24.x, var24.y, var24.z, var24.w);
               var7.addVertex(var23, var21 + var16, var22 + var16, 0.0F).setUv(1.0F, 1.0F).setColor(var24.x, var24.y, var24.z, var24.w);
               var7.addVertex(var23, var21 + var16, var22, 0.0F).setUv(1.0F, 0.0F).setColor(var24.x, var24.y, var24.z, var24.w);
               vertexCount += 4;
               var4.popPose();
            }
         }

         this.Ш(var7, Еа, vertexCount);
         this.НШ.removeIf(var2x -> (float)(var5 - var2x.spawnTime) / 1600.0F >= 1.0F);
      }
   }

   private Vec3 б(LivingEntity var1, Vec3 var2) {
      Vec3 var3 = var2.subtract(new Vec3(var1.getX(), var1.getY(), var1.getZ()));
      var3 = new Vec3(var3.x, 0.0, var3.z);
      if (var3.lengthSqr() < 1.0E-4) {
         Vec3 var4 = var1.getLookAngle();
         var3 = new Vec3(var4.x, 0.0, var4.z);
      }

      if (var3.lengthSqr() < 1.0E-4) {
         var3 = new Vec3(0.0, 0.0, 1.0);
      }

      return var3.normalize();
   }

   private static HitEffectModule.SpriteTransform[] method_431__HitEffectModule_tuQVGS06nAYsJY1L_we1lqjArray1() {
      byte var0 = 4;
      float[][][] var1 = new float[var0 + 1][var0 + 1][2];
      Random var2 = new Random(48879L);

      for (int var3 = 0; var3 <= var0; var3++) {
         for (int var4 = 0; var4 <= var0; var4++) {
            float var5 = (float)var3 / (float)var0;
            float var6 = (float)var4 / (float)var0;
            if (var3 > 0 && var3 < var0 && var4 > 0 && var4 < var0) {
               var5 += (var2.nextFloat() - 0.5F) * (0.65F / (float)var0);
               var6 += (var2.nextFloat() - 0.5F) * (0.65F / (float)var0);
            }

            var1[var3][var4][0] = var6;
            var1[var3][var4][1] = var5;
         }
      }

      HitEffectModule.SpriteTransform[] var18 = new HitEffectModule.SpriteTransform[var0 * var0];
      int var19 = 0;

      for (int var20 = 0; var20 < var0; var20++) {
         for (int var21 = 0; var21 < var0; var21++) {
            float var7 = var1[var20][var21][0];
            float var8 = var1[var20][var21][1];
            float var9 = var1[var20 + 1][var21][0];
            float var10 = var1[var20 + 1][var21][1];
            float var11 = var1[var20 + 1][var21 + 1][0];
            float var12 = var1[var20 + 1][var21 + 1][1];
            float var13 = var1[var20][var21 + 1][0];
            float var14 = var1[var20][var21 + 1][1];
            float var15 = (var7 + var9 + var11 + var13) / 4.0F;
            float var16 = (var8 + var10 + var12 + var14) / 4.0F;
            float var17 = (var2.nextFloat() - 0.5F) * 2.0F;
            var18[var19++] = new HitEffectModule.SpriteTransform(var15, var16, var17);
         }
      }

      return var18;
   }

   private void м0(WorldRenderEvent var1) {
      long var2 = System.nanoTime();
      Camera var4 = MC.gameRenderer.mainCamera();
      Vec3 var5 = var4.position();
      double var6 = OptimizationModule.capParticleDistanceSquared(Double.POSITIVE_INFINITY);
      this.НД.removeIf(var5xx -> (float)(var2 - var5xx.start()) / 1000000.0F >= var5xx.duration() || var5xx.target().position().distanceToSqr(var5) > var6);

      for (HitEffectModule.HitAnimation var9 : this.НД) {
         float var10 = Math.clamp((float)(var2 - var9.start()) / 1000000.0F / var9.duration(), 0.0F, 1.0F);
         float var11 = var9.size() * (0.86F + 0.2F * бм(Math.min(1.0F, var10 * 4.0F)));
         Vec3 var12 = О(var9.target(), var1.getPartialTick()).add(0.0, (double)var9.target().getBbHeight() * 0.57, 0.0);
         Vec3 var13 = var5.subtract(var12);
         var13 = var13.lengthSqr() > 1.0E-6 ? var13.normalize() : new Vec3(0.0, 0.0, 1.0);
         Vec3 var14 = new Vec3(var13.z, 0.0, -var13.x);
         if (var14.lengthSqr() < 1.0E-6) {
            double var15 = Math.toRadians((double)var4.yRot());
            var14 = new Vec3(Math.cos(var15), 0.0, Math.sin(var15));
         }

         var14 = var14.normalize();
         Vec3 var36 = var13.cross(var14).normalize();
         BufferBuilder var16 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         if (var9.kind() == 0) {
            this.б(var16, var1.getPoseStack().last().pose(), var9, var12.subtract(var5), var10, var13, var14, var36);
         } else {
            float var17 = бм(Math.min(1.0F, var10 / 0.6F));
            double var18 = Math.toRadians((double)var9.angle());
            Vec3 var20 = var14.scale(Math.cos(var18)).add(var36.scale(Math.sin(var18)));
            Vec3 var21 = var36.scale(Math.cos(var18)).subtract(var14.scale(Math.sin(var18)));
            Vec3 var22 = var12.add(var13.scale((double)var9.target().getBbWidth() * 0.65 + 0.1)).add(var21.scale(0.2 - (double)var17 * 0.4)).subtract(var5);
            this.О(var16, var1.getPoseStack().last().pose(), var22, var20, var21, (double)var11 * 0.825, var9.first() | 0xFF000000);
         }

         MeshData var37 = var16.build();

         try {
            if (var37 != null) {
               DrawState var38 = var37.drawState();
               AutoStorageIndexBuffer var19 = RenderSystem.getSequentialBuffer(var38.primitiveTopology());
               GpuBuffer var39 = var19.getBuffer(var38.indexCount());
               GpuBufferSlice var40 = GpuStaging.uploadVertices(var37.vertexBuffer(), var38.format().getVertexSize());
               MemoryStack var23 = MemoryStack.stackPush();

               GpuBufferSlice var41;
               try {
                  var41 = GpuStaging.uploadUniforms(
                     Std140Builder.onStack(var23, 32)
                        .putVec4(var10, var9.kind() == 0 ? 2.0F : 1.0F, (float)var9.seed(), 1.0F)
                        .putVec4(ColorUtils.normalizedArgb(var9.second() | 0xFF000000))
                        .get()
                  );
               } catch (Throwable var32) {
                  if (var23 != null) {
                     try {
                        var23.close();
                     } catch (Throwable var30) {
                        var32.addSuppressed(var30);
                     }
                  }

                  throw var32;
               }

               if (var23 != null) {
                  var23.close();
               }

               RenderTarget var42 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var24 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var25 = var24.createRenderPass(
                  () -> с2К, var42.getColorTextureView(), Optional.empty(), var42.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var25);
                  var25.setPipeline(this.Зб);
                  var25.setUniform(сэД, var41);
                  var25.setVertexBuffer(0, var40);
                  var25.setIndexBuffer(var39, var19.type());
                  var25.drawIndexed(var38.indexCount(), 1, 0, 0, 0);
               } catch (Throwable var31) {
                  if (var25 != null) {
                     try {
                        var25.close();
                     } catch (Throwable var29) {
                        var31.addSuppressed(var29);
                     }
                  }

                  throw var31;
               }

               if (var25 != null) {
                  var25.close();
               }
            }
         } catch (Throwable var33) {
            if (var37 != null) {
               try {
                  var37.close();
               } catch (Throwable var28) {
                  var33.addSuppressed(var28);
               }
            }

            throw var33;
         }

         if (var37 != null) {
            var37.close();
         }
      }
   }

   private void гь() {
      if (this.К != MC.level || MC.player == null) {
         this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц();
         this.К = MC.level;
      }
   }

   @Override
   public void onEnable() {
      this.НД.clear();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц();
      this.НШ.clear();
      this.НР.clear();
      this.Нз.clear();
   }

   private boolean лс() {
      return this.modeSetting.is(с50) || this.modeSetting.is(с5у);
   }

   private void Ш(BufferBuilder var1, Identifier var2, int var3) {
      this.б(var1, var2, var3, this.ЗС, true);
   }

   private int я(int var1) {
      if (this.useThemeColorSetting.getValue()) {
         return ColorUtils.animatedAccent(var1 / 16);
      } else {
         return !this.modeSetting.is(с2Ъ) && !this.modeSetting.is(с2й)
            ? this.colorSetting.getValue()
            : ColorUtils.lerpRgbaVector(
               this.colorSetting.getValue(),
               this.secondaryColorSetting.getValue(),
               (Mth.sin((double)((float)System.currentTimeMillis() / 300.0F + (float)var1 * 0.05F)) + 1.0F) * 0.5F
            );
      }
   }

   private void гъ() {
      if (this.soundSetting.getValue() && MC.player != null && MC.getSoundManager() != null) {
         boolean var1 = this.л2();
         float var2 = var1 ? 1.1F + (float)(Math.random() * 0.2F) : 1.0F + (float)(Math.random() * 0.12F);
         SoundEvent var3 = var1 ? SoundEvents.PLAYER_ATTACK_CRIT : SoundEvents.PLAYER_ATTACK_STRONG;
         if (this.hitSoundSetting.is(с5В)) {
            var3 = Р;
            var2 = 1.0F;
         } else if (this.hitSoundSetting.is(с5Ь)) {
            var3 = з;
            var2 = 1.0F;
         }

         ф6 = true;

         try {
            MC.getSoundManager()
               .play(
                  new SimpleSoundInstance(
                     var3,
                     SoundSource.PLAYERS,
                     this.volumeSetting.getValue(),
                     var2,
                     MC.player.getRandom(),
                     MC.player.getX(),
                     MC.player.getY(),
                     MC.player.getZ()
                  )
               );
         } finally {
            ф6 = false;
         }
      }
   }

   private static float ч(String var0) {
      return switch (var0) {
         case "Разлом" -> 1.0F;
         case "Сжатие" -> 2.0F;
         case "Спираль" -> 3.0F;
         default -> 0.0F;
      };
   }

   private void мч(WorldRenderEvent var1) {
      if (!this.Нз.isEmpty()) {
         long var2 = System.currentTimeMillis();
         Camera var4 = MC.gameRenderer.mainCamera();
         Vec3 var5 = var4.position();
         PoseStack var6 = var1.getPoseStack();
         BufferBuilder var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var8 = 0;
         Iterator<HitEffectModule.ImpactTimeline> var9 = this.Нз.iterator();

         while (var9.hasNext()) {
            HitEffectModule.ImpactTimeline var10 = var9.next();
            if (var10.method_44e__boolean(var2)) {
               var9.remove();
            } else {
               float var11 = var10.method_44e__float(var2);
               if (!(var11 <= 0.01F)) {
                  float var12 = this.markerSizeSetting.getValue();
                  if (this.scaleAnimationSetting.getValue()) {
                     var12 *= var10.п(var2);
                  }

                  double var13 = var10.ЕР.x - var5.x;
                  double var15 = var10.ЕР.y - var5.y;
                  double var17 = var10.ЕР.z - var5.z;
                  int var19 = ColorUtils.withOpacity(this.я(0), var11);
                  var8 += this.О(var7, var6, var13, var15, var17, var12, var12, var4.yRot(), var4.xRot(), 0.0F, var19);
               }
            }
         }

         this.б(var7, Ех, var8, this.glowSetting.getValue() ? this.ЗС : this.Зд, true);
      }
   }

   private void б(BufferBuilder var1, List<HitEffectModule.DrawRange> var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         MeshData var4 = var3;

         label79: {
            try {
               if (var2.isEmpty()) {
                  break label79;
               }

               DrawState var5 = var3.drawState();
               AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var7 = var6.getBuffer(var5.indexCount());
               GpuBufferSlice var8 = GpuStaging.uploadVertices(var3.vertexBuffer(), var5.format().getVertexSize());
               RenderTarget var9 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var10 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var11 = var10.createRenderPass(
                  () -> с2Б, var9.getColorTextureView(), Optional.empty(), var9.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var11);
                  var11.setPipeline(this.ЗИ);
                  var11.setVertexBuffer(0, var8);
                  var11.setIndexBuffer(var7, var6.type());

                  for (HitEffectModule.DrawRange var13 : var2) {
                     var11.setUniform(с2э, var13.uniforms);
                     var11.drawIndexed(var13.indexCount, 1, var13.firstIndex, 0, 0);
                  }
               } catch (Throwable var16) {
                  if (var11 != null) {
                     try {
                        var11.close();
                     } catch (Throwable var15) {
                        var16.addSuppressed(var15);
                     }
                  }

                  throw var16;
               }

               if (var11 != null) {
                  var11.close();
               }
            } catch (Throwable var17) {
               if (var3 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var14) {
                     var17.addSuppressed(var14);
                  }
               }

               throw var17;
            }

            if (var3 != null) {
               var3.close();
            }

            return;
         }

         if (var3 != null) {
            var3.close();
         }
      }
   }

   private static Vec3 О(Entity var0, float var1) {
      return new Vec3(Mth.lerp((double)var1, var0.xo, var0.getX()), Mth.lerp((double)var1, var0.yo, var0.getY()), Mth.lerp((double)var1, var0.zo, var0.getZ()));
   }

   private void г5() {
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.field_417__lGKLkqFQyqEcKX9y_qkpgKG1NL1RLoDEw_1ut9ea6 = this.shaderTypeSetting.is(сэМ)
         ? HitGlassEffects.Style.FRACTURE
         : (this.shaderTypeSetting.is(сэч) ? HitGlassEffects.Style.LIQUID : HitGlassEffects.Style.LENS);
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.АБ = this.shaderDurationMillisSetting.getValue();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.А西 = this.shaderRadiusSetting.getValue();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.АК = this.waveStrengthSetting.getValue();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.лш = this.shaderGlowSetting.getValue();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.лц = this.criticalHitsOnlySetting.getValue();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.ЛА = this.shaderColorSetting.is(сэп) ? сэЫ : (this.shaderColorSetting.is(сэ诶) ? сэБ : сэ西);
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.гс = this.customShaderColorSetting.getValue();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.гх = ThemeEditor.Я(ThemeColorRole.MAIN);
   }

   private void б(BufferBuilder var1, Matrix4f var2, HitEffectModule.HitAnimation var3, Vec3 var4, float var5, Vec3 var6, Vec3 var7, Vec3 var8) {
      int var9 = var3.seed() % 2 == 0 ? 1 : -1;
      float var10 = бм(Math.min(1.0F, var5 / 0.72F));
      double var11 = б(var10, var9);
      double var13 = Math.toRadians(12.0 + 90.0 * Math.sin(Math.PI * (double)Math.min(1.0F, var5 / 0.8F)));
      double var15 = Math.clamp(var11 - (double)var9 * var13, Math.toRadians(18.0), Math.toRadians(162.0));
      double var17 = ((double)var3.target().getBbWidth() * 0.6 + 0.16) * (double)var3.size();
      double var19 = Math.toRadians((double)var3.angle());
      Vec3 var21 = var7.scale(Math.cos(var19)).add(var8.scale(Math.sin(var19)));
      Vec3 var22 = var8.scale(Math.cos(var19)).subtract(var7.scale(Math.sin(var19)));
      var4 = var4.add(var6.scale((double)var3.target().getBbWidth() * 0.55 + 0.08));
      Vector4f var23 = ColorUtils.normalizedArgb(var3.first() | 0xFF000000);

      for (int var24 = 0; var24 < 48; var24++) {
         float var25 = (float)var24 / 48.0F;
         float var26 = (float)(var24 + 1) / 48.0F;
         double var27 = var15 + (var11 - var15) * (double)var25;
         double var29 = var15 + (var11 - var15) * (double)var26;
         Vec3 var31 = var21.scale(Math.cos(var27)).add(var22.scale(Math.sin(var27)));
         Vec3 var32 = var21.scale(Math.cos(var29)).add(var22.scale(Math.sin(var29)));
         double var33 = (double)var3.size() * 0.17 * Math.pow(Math.sin(Math.PI * (double)var25), 0.65) + 0.008;
         double var35 = (double)var3.size() * 0.17 * Math.pow(Math.sin(Math.PI * (double)var26), 0.65) + 0.008;
         Vec3 var37 = var4.add(var31.scale(var17 - var33));
         Vec3 var38 = var4.add(var31.scale(var17 + var33));
         Vec3 var39 = var4.add(var32.scale(var17 + var35));
         Vec3 var40 = var4.add(var32.scale(var17 - var35));
         this.Ш(var1, var2, (float)var37.x, (float)var37.y, (float)var37.z, var25, 0.0F, var23);
         this.Ш(var1, var2, (float)var38.x, (float)var38.y, (float)var38.z, var25, 1.0F, var23);
         this.Ш(var1, var2, (float)var39.x, (float)var39.y, (float)var39.z, var26, 1.0F, var23);
         this.Ш(var1, var2, (float)var40.x, (float)var40.y, (float)var40.z, var26, 0.0F, var23);
      }

      for (int var42 = 0; var42 < 10; var42++) {
         float var43 = (float)var42 * 0.045F;
         float var44 = var5 - var43;
         if (!(var44 < 0.0F) && !(var44 > 0.55F)) {
            double var45 = б(бм(Math.min(1.0F, var43 / 0.72F)), var9);
            Vec3 var46 = var21.scale(Math.cos(var45)).add(var22.scale(Math.sin(var45)));
            Vec3 var30 = var4.add(var46.scale(var17 + (double)(var44 * var3.size()) * (0.45 + (double)(var42 % 3) * 0.2)))
               .add(0.0, (double)var3.size() * ((double)var44 * 0.2 - (double)(var44 * var44) * 0.65), 0.0);
            double var47 = (double)var3.size() * 0.018 * (1.0 - (double)var44 / 0.55);
            Vec3 var48 = var7.scale(var47);
            Vec3 var34 = var8.scale(var47);
            Vector4f var49 = ColorUtils.normalizedArgb((var42 % 2 == 0 ? var3.first() : var3.second()) | 0xFF000000);
            var49.w = (float)Math.pow(1.0 - (double)var44 / 0.55, 2.0);
            Vec3 var36 = var30.subtract(var48).subtract(var34);
            Vec3 var50 = var30.subtract(var48).add(var34);
            Vec3 var51 = var30.add(var48).add(var34);
            Vec3 var52 = var30.add(var48).subtract(var34);
            this.Ш(var1, var2, (float)var36.x, (float)var36.y, (float)var36.z, 2.0F, 0.0F, var49);
            this.Ш(var1, var2, (float)var50.x, (float)var50.y, (float)var50.z, 2.0F, 1.0F, var49);
            this.Ш(var1, var2, (float)var51.x, (float)var51.y, (float)var51.z, 3.0F, 1.0F, var49);
            this.Ш(var1, var2, (float)var52.x, (float)var52.y, (float)var52.z, 3.0F, 0.0F, var49);
         }
      }
   }

   @Override
   public void onDisable() {
      this.НД.clear();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц();
      this.НШ.clear();
      this.НР.clear();
      this.Нз.clear();
   }

   private float Я0() {
      float var1 = MC.player == null ? 1.0F : MC.player.getAttackStrengthScale(0.0F);
      float var2 = var1 > 0.8F ? 1100.0F : 750.0F;
      return Math.max(var2 * (this.durationMillisSetting.getValue() / 450.0F) / Math.max(this.speedSetting.getValue(), 0.05F), 80.0F);
   }

   private static float бм(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static double б(float var0, int var1) {
      return Math.toRadians(var1 > 0 ? (double)(25.0F + var0 * 130.0F) : (double)(155.0F - var0 * 130.0F));
   }

   private int О(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, double var6, int var8) {
      Vec3 var9 = var4.scale(var6);
      Vec3 var10 = var5.scale(var6);
      Vec3 var11 = var3.subtract(var9).subtract(var10);
      Vec3 var12 = var3.add(var9).subtract(var10);
      Vec3 var13 = var3.add(var9).add(var10);
      Vec3 var14 = var3.subtract(var9).add(var10);
      Vector4f var15 = ColorUtils.normalizedArgb(var8);
      this.Ш(var1, var2, (float)var11.x, (float)var11.y, (float)var11.z, 0.0F, 1.0F, var15);
      this.Ш(var1, var2, (float)var12.x, (float)var12.y, (float)var12.z, 1.0F, 1.0F, var15);
      this.Ш(var1, var2, (float)var13.x, (float)var13.y, (float)var13.z, 1.0F, 0.0F, var15);
      this.Ш(var1, var2, (float)var14.x, (float)var14.y, (float)var14.z, 0.0F, 0.0F, var15);
      return 4;
   }

   private void мШ(WorldRenderEvent var1) {
      if (this.西 != MC.level) {
         this.НД.clear();
         this.西 = MC.level;
      }

      if (MC.player == null || MC.level == null) {
         this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц();
      } else if (!this.visualsSetting.getValue()) {
         this.НД.clear();
         this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц();
         this.НШ.clear();
         this.НР.clear();
         this.Нз.clear();
      } else if (this.лс()) {
         this.НШ.clear();
         this.НР.clear();
         this.Нз.clear();
         this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц();
      } else {
         this.НД.clear();
         if (this.modeSetting.is(с51)) {
            this.НШ.clear();
            this.НР.clear();
            this.Нз.clear();
         } else {
            this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц();
            if (!this.НШ.isEmpty() || !this.НР.isEmpty() || !this.Нз.isEmpty()) {
               Vec3 var2 = MC.gameRenderer.mainCamera().position();
               double var3 = OptimizationModule.capParticleDistanceSquared(Double.POSITIVE_INFINITY);
               if (Double.isFinite(var3)) {
                  this.НШ.removeIf(var3xx -> var3xx.pos.distanceToSqr(var2) > var3);
                  this.НР.removeIf(var3xx -> var3xx.field_32.distanceToSqr(var2) > var3);
                  this.Нз.removeIf(var3xx -> var3xx.ЕР.distanceToSqr(var2) > var3);
               }

               int var5 = OptimizationModule.limitEffectCount(32);
               int var6 = OptimizationModule.limitEffectCount(32);
               int var7 = OptimizationModule.limitEffectCount(32);

               while (this.НШ.size() > var5) {
                  this.НШ.removeFirst();
               }

               while (this.НР.size() > var6) {
                  this.НР.removeFirst();
               }

               while (this.Нз.size() > var7) {
                  this.Нз.removeFirst();
               }

               if (this.modeSetting.is(с5н)) {
                  this.НШ.clear();
                  this.Нз.clear();
                  this.мБ(var1);
               } else if (this.modeSetting.is(с5_)) {
                  this.НШ.clear();
                  this.НР.clear();
                  this.мч(var1);
               } else {
                  this.НР.clear();
                  this.Нз.clear();
                  this.м西(var1);
               }
            }
         }
      }
   }

   public static boolean б(SoundInstance var0) {
      return !ф6 && var0 != null ? method_37(var0.getIdentifier()) : false;
   }

   private static void 必(JsonObject var0, String var1, String var2) {
      for (String var6 : new String[]{"", с5м, с5ь}) {
         if (var0.has(var1 + var6) && !var0.has(var2 + var6)) {
            var0.add(var2 + var6, var0.get(var1 + var6));
         }
      }
   }

   private int б(
      BufferBuilder var1,
      PoseStack var2,
      double var3,
      double var5,
      double var7,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      int var14,
      int var15,
      int var16,
      int var17
   ) {
      float var18 = var9 * 0.5F;
      float var19 = var10 * 0.5F;
      var2.pushPose();
      var2.translate(var3, var5, var7);
      var2.mulPose(Axis.YP.rotationDegrees(-var11));
      var2.mulPose(Axis.XP.rotationDegrees(var12));
      var2.mulPose(Axis.ZP.rotationDegrees(var13));
      Matrix4f var20 = var2.last().pose();
      this.Ш(var1, var20, -var18, -var19, 0.0F, 0.0F, 1.0F, ColorUtils.normalizedArgb(var14));
      this.Ш(var1, var20, -var18, var19, 0.0F, 0.0F, 0.0F, ColorUtils.normalizedArgb(var15));
      this.Ш(var1, var20, var18, var19, 0.0F, 1.0F, 0.0F, ColorUtils.normalizedArgb(var16));
      this.Ш(var1, var20, var18, -var19, 0.0F, 1.0F, 1.0F, ColorUtils.normalizedArgb(var17));
      var2.popPose();
      return 4;
   }

   private void Ш(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   public HitEffectModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(
            с4у, new SettingOption(с4I), new SettingOption(с4ы), new SettingOption(с4ш), new SettingOption(с4ц), new SettingOption(сяЕ), new SettingOption(сяЗ)
         )
         .visibleWhen(this.visualsSetting::getValue);
      this.fadingSetting = new ModeSetting(сяН, new SettingOption(сяЩ), new SettingOption(сяа), new SettingOption(сяс), new SettingOption(сях))
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с6Н));
      this.speedSetting = new SliderSetting(ся必, 1.0F, 0.25F, 3.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с6З));
      this.durationMillisSetting = new SliderSetting(сяД, 450.0F, 100.0F, 2000.0F)
         .withStep(10.0F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с6Е));
      this.sizeSetting = new SliderSetting(сяГ, 1.25F, 0.3F, 3.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2ц));
      this.markerSizeSetting = new SliderSetting(сяЭ, 0.5F, 0.1F, 2.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2ш));
      this.appearDurationSetting = new SliderSetting(сяъ, 100.0F, 50.0F, 500.0F)
         .withStep(10.0F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2ы));
      this.displayDurationSetting = new SliderSetting(сяв, 300.0F, 100.0F, 1000.0F)
         .withStep(50.0F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2I));
      this.disappearDurationSetting = new SliderSetting(сяо, 200.0F, 50.0F, 500.0F)
         .withStep(10.0F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2у));
      this.scaleAnimationSetting = new BooleanSetting(ся4, true).visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с20));
      this.glowSetting = new BooleanSetting(сяя, true).visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2_));
      this.shaderTypeSetting = new ModeSetting(ся5, 2, new SettingOption(сяэ), new SettingOption(ся2), new SettingOption(ся6))
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2н));
      this.shaderGlowSetting = new BooleanSetting(ся8, true).visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с21));
      this.shaderDurationMillisSetting = new SliderSetting(сяю, 520.0F, 100.0F, 2000.0F)
         .withStep(10.0F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2Х));
      this.shaderRadiusSetting = new SliderSetting(сяМ, 0.85F, 0.1F, 3.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2衣));
      this.waveStrengthSetting = new SliderSetting(сяБ, 0.75F, 0.0F, 2.0F)
         .withStep(0.05F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с23));
      this.criticalHitsOnlySetting = new BooleanSetting(ся弟, false).visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2к));
      this.shaderColorSetting = new ModeSetting(сяО, new SettingOption(сяВ), new SettingOption(сяЬ), new SettingOption(сяУ))
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с29));
      this.customShaderColorSetting = new ColorSetting(сяб, false, -12877066)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2д) && this.shaderColorSetting.is(с2И));
      this.moreEffectsSetting = new BooleanSetting(сяд, true).visibleWhen(() -> this.visualsSetting.getValue() && this.modeSetting.is(с2С));
      this.useThemeColorSetting = new BooleanSetting(сяИ, true).visibleWhen(() -> this.visualsSetting.getValue() && !this.modeSetting.is(с2б));
      this.colorSetting = new ColorSetting(ся9, false, -10962689)
         .visibleWhen(() -> this.visualsSetting.getValue() && !this.modeSetting.is(с2У) && !this.useThemeColorSetting.getValue());
      this.secondaryColorSetting = new ColorSetting(ся3, false, -12829441)
         .visibleWhen(
            () -> this.visualsSetting.getValue()
                  && !this.useThemeColorSetting.getValue()
                  && (this.modeSetting.is(с2В) || this.modeSetting.is(с2Ь) || this.лс())
         );
      this.soundSetting = new BooleanSetting(сяХ, true);
      this.hitSoundSetting = new ModeSetting(ся1, new SettingOption(сян), new SettingOption(ся_), new SettingOption(ся0))
         .visibleWhen(this.soundSetting::getValue);
      this.slashSizeSetting = new SliderSetting(сяу, 1.25F, 0.3F, 3.0F).withStep(0.05F).visibleWhen(() -> this.visualsSetting.getValue() && this.лс());
      this.slashDurationMillisSetting = new SliderSetting(с5Е, 420.0F, 150.0F, 1200.0F)
         .withStep(10.0F)
         .visibleWhen(() -> this.visualsSetting.getValue() && this.лс());
      this.НД = new ArrayList<>();
      this.Зб = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(с5с)
         .withVertexShader(ResourceIdentifiers.core(с5х))
         .withFragmentShader(ResourceIdentifiers.core(с5必))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(new BlendFunction(BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ZERO, BlendFactor.ONE))
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(с5П, UniformType.UNIFORM_BUFFER)
         .build();
      this.volumeSetting = new SliderSetting(с5ф, 0.4F, 0.1F, 1.0F).withStep(0.05F).visibleWhen(this.soundSetting::getValue);
      this.НШ = new ArrayList<>();
      this.НР = new ArrayList<>();
      this.Нз = new ArrayList<>();
      this.field_417__lGKLkqFQyqEcKX9y_195jw9y = new HitGlassEffects();
      this.ЗС = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(с5Р)
         .withVertexShader(ResourceIdentifiers.core(с5з))
         .withFragmentShader(ResourceIdentifiers.core(с5р))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(с5Г)
         .build();
      this.Зд = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(с5т)
         .withVertexShader(ResourceIdentifiers.core(с5А))
         .withFragmentShader(ResourceIdentifiers.core(с5г))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(с5Ж)
         .build();
      this.ЗИ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(с5Э)
         .withVertexShader(ResourceIdentifiers.core(с5Й))
         .withFragmentShader(ResourceIdentifiers.core(с5Ф))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(с5Ю, UniformType.UNIFORM_BUFFER)
         .build();
      this.attackEntityEventListener = this::ы;
      this.worldRenderEventListener = this::мШ;
      this.worldSceneEffectsEventListener = var1 -> {
         this.гй();
         if (this.isEnabled() && this.visualsSetting.getValue() && this.лс() && MC.player != null && MC.level != null) {
            this.м0(var1);
         }
      };
      this.clientWorldTickEventListener = var1 -> {
         if (this.西 != MC.level || !this.visualsSetting.getValue() || !this.лс()) {
            this.НД.clear();
            this.西 = MC.level;
         }

         if (this.visualsSetting.getValue() && this.modeSetting.is(с2О)) {
            this.гь();
         } else {
            this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц();
         }
      };
      this.addSettings(
         new Setting[]{
            this.visualsSetting,
            this.modeSetting,
            this.fadingSetting,
            this.speedSetting,
            this.durationMillisSetting,
            this.sizeSetting,
            this.markerSizeSetting,
            this.appearDurationSetting,
            this.displayDurationSetting,
            this.disappearDurationSetting,
            this.scaleAnimationSetting,
            this.glowSetting,
            this.shaderTypeSetting,
            this.shaderGlowSetting,
            this.shaderDurationMillisSetting,
            this.shaderRadiusSetting,
            this.waveStrengthSetting,
            this.criticalHitsOnlySetting,
            this.shaderColorSetting,
            this.customShaderColorSetting,
            this.moreEffectsSetting,
            this.useThemeColorSetting,
            this.colorSetting,
            this.secondaryColorSetting,
            this.slashSizeSetting,
            this.slashDurationMillisSetting,
            this.soundSetting,
            this.hitSoundSetting,
            this.volumeSetting
         }
      );
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1 -> this.field_417__lGKLkqFQyqEcKX9y_195jw9y.lц());
   }

   private Vec3 б(Entity var1, Entity var2) {
      Vec3 var3 = new Vec3(var2.getX(), var2.getY() + (double)var2.getBbHeight() / 2.0, var2.getZ());
      if (var1 == null) {
         return var3;
      } else {
         Vec3 var4 = var1.getEyePosition(1.0F);
         Vec3 var5 = var1.getViewVector(1.0F);
         Vec3 var6 = var2.getBoundingBox().getCenter();
         double var7 = Math.max(var4.distanceTo(var6) + 1.0, 6.0);
         Vec3 var9 = var4.add(var5.scale(var7));
         return var2.getBoundingBox().clip(var4, var9).orElse(var4.add(var5.scale(var4.distanceTo(var6))));
      }
   }

   private void б(BufferBuilder var1, Identifier var2, int var3, RenderPipeline var4, boolean var5) {
      MeshData var6 = var1.build();
      if (var6 != null) {
         if (var3 == 0) {
            var6.close();
         } else {
            try {
               DrawState var7 = var6.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               GpuBufferSlice var12 = GpuStaging.uploadVertices(var6.vertexBuffer(), var7.format().getVertexSize());
               RenderTarget var13 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var14 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var15 = var5 && var2 != null ? MC.getTextureManager().getTexture(var2) : null;
               RenderPass var16 = var14.createRenderPass(
                  () -> с2诶, var13.getColorTextureView(), Optional.empty(), var13.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var16);
                  var16.setPipeline(var4);
                  if (var15 != null) {
                     var16.bindTexture(с22, var15.getTextureView(), var15.getSampler());
                  }

                  var16.setVertexBuffer(0, var12);
                  var16.setIndexBuffer(var10, var11);
                  var16.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var24) {
                  if (var16 != null) {
                     try {
                        var16.close();
                     } catch (Throwable var23) {
                        var24.addSuppressed(var23);
                     }
                  }

                  throw var24;
               }

               if (var16 != null) {
                  var16.close();
               }
            } finally {
               var6.close();
            }
         }
      }
   }

   public static boolean б(SoundEvent var0) {
      return !ф6 && var0 != null ? method_37(var0.location()) : false;
   }

   private boolean л2() {
      return MC.player == null
         ? false
         : MC.player.fallDistance > 0.0
            && !MC.player.onGround()
            && !MC.player.onClimbable()
            && !MC.player.isInWater()
            && !MC.player.hasEffect(MobEffects.BLINDNESS)
            && !MC.player.isPassenger();
   }

   private static record BillboardParticle(Vec3 pos, long spawnTime, float spinSeed, float sideYaw) {
   }

   private static record CubeInstance(Vec3 center, double halfSize, int color, int seed) {
   }

   private static record DrawRange(int firstIndex, int indexCount, GpuBufferSlice uniforms) {
   }

   private static record HitAnimation(long start, float duration, float size, int kind, int seed, float angle, int first, int second, LivingEntity target) {
   }

   private static final class ImpactTimeline {
      private final Vec3 ЕР;
      private final long с8;
      private final long сю;
      private final long см;
      private final long сь;
      private static final float ЗЛЭ = 0.5F;
      private static final float ЗЛЙ = 0.5F;
      private static final float ЗЛФ = 0.3F;

      private ImpactTimeline(Vec3 var1, long var2, long var4, long var6, long var8) {
         this.ЕР = var1;
         this.с8 = var2;
         this.сю = var4;
         this.см = var6;
         this.сь = var8;
      }

      private boolean method_44e__boolean(long var1) {
         return var1 - this.с8 >= this.сю + this.см + this.сь;
      }

      private float method_44e__float(long var1) {
         long var3 = var1 - this.с8;
         if (var3 < this.сю) {
            return HitEffectModule.бм((float)var3 / (float)Math.max(this.сю, 1L));
         } else if (var3 < this.сю + this.см) {
            return 1.0F;
         } else {
            long var5 = var3 - this.сю - this.см;
            float var7 = Math.min(1.0F, (float)var5 / (float)Math.max(this.сь, 1L));
            return 1.0F - HitEffectModule.бб(var7);
         }
      }

      private float п(long var1) {
         long var3 = var1 - this.с8;
         if (var3 < this.сю) {
            return 0.5F + 0.5F * HitEffectModule.бО((float)var3 / (float)Math.max(this.сю, 1L));
         } else if (var3 < this.сю + this.см) {
            return 1.0F;
         } else {
            long var5 = var3 - this.сю - this.см;
            float var7 = Math.min(1.0F, (float)var5 / (float)Math.max(this.сь, 1L));
            return 1.0F - 0.3F * HitEffectModule.бб(var7);
         }
      }
   }

   private static record SpriteTransform(float cu, float cv, float spin) {
   }

   private static final class TrailParticle {
      private final Vec3 field_32;
      private final float сЯ;
      private final int ск;
      private final long НП = System.currentTimeMillis();

      private TrailParticle(Vec3 var1, float var2) {
         this.field_32 = var1;
         this.сЯ = var2;
         this.ск = HitEffectModule.Гб++;
      }
   }
}
