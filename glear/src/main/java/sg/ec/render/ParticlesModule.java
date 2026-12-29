package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.IndexType;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBuffer;
import sg.ec.compat.GpuBufferSlice;
import sg.ec.compat.BlendFunction;
import sg.ec.compat.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import sg.ec.compat.CompareOp;
import sg.ec.compat.CommandEncoder;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import offline.safety.Disabled;

public class ParticlesModule extends Module {
   private final Map<ResourceLocation, List<ParticlesModule.Particle>> field_415_442__Map_i9eozg = new LinkedHashMap<>();
   private final List<ResourceLocation> у = new ArrayList<>();
   private final List<AbstractTexture> I = new ArrayList<>();
   private final List<ParticlesModule.Particle> ы = new ArrayList<>();
   private final BillboardParticleBuffer billboardParticleBuffer = new BillboardParticleBuffer();
   private static final int ак = 3600;
   private static final int а3 = 0;
   private static final long З诶 = 0L;
   private static final long ЗБ = 0L;
   private static final float аБ = 0.0F;
   private static final float а西 = 0.0F;
   private static final float аК = 0.0F;
   private static final float а弟 = 0.0F;
   private static final float аО = 0.0F;
   private static final String MODULE_NAME = new String("Particles");
   private final SettingOption[] field_417__SettingOption_143s3xuArray1;
   private final SettingOption settingOption;
   private final Map<String, SettingOption> field_415_410__Map_i9eozg;
   private final ModeSetting modeSetting;
   private final ModeSetting shapeSetting;
   private final ActionSetting loadCustomSetting;
   private final MultiToggleSetting triggersSetting;
   private final SliderSetting countSetting;
   private final SliderSetting walkingCountSetting;
   private final SliderSetting spreadSetting;
   private final SliderSetting speedSetting;
   private final SliderSetting lifetimeSetting;
   private final SliderSetting sizeSetting;
   private final BooleanSetting originalColorSetting;
   private final BooleanSetting randomColorSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting colorSetting;
   private final MultiToggleSetting spawnConditionsSetting;
   private final ModeSetting particleColorSetting;
   private final SliderSetting spawnOnHitSetting;
   private final SliderSetting spawnInWorldSetting;
   private final MultiToggleSetting elementsSetting;
   private final BooleanSetting glowSetting;
   private final BooleanSetting onKillOrTotemSetting;
   private final ModeSetting killColorSetting;
   private final List<ParticlesModule.Particle> ш;
   private final ResourceLocation[] field_417__Identifier_1cexznrArray1;
   private final List<ParticlesModule.EntityEmitter> ц;
   private final List<ParticlesModule.TargetState> ЕЕ;
   private final Map<Integer, Long> field_415_433__Map_i9eozg;
   private final RenderPipeline ЕН;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private float аВ;
   private int а衣;
   private static final String MODULE_DESCRIPTION = new String("Частицы от ударов, тотемов и движения");
   private static final String Е1О = new String("Корона");
   private static final String Е1В = new String("Взрыв куба");
   private static final String Е1Ь = new String("Доллар");
   private static final String Е1У = new String("Сердце");
   private static final String Е1б = new String("Молния");
   private static final String Е1С = new String("Линия");
   private static final String Е1д = new String("Ромб");
   private static final String Е1И = new String("Снежинка");
   private static final String Е19 = new String("Звезда");
   private static final String Е1к = new String("Звезда 2");
   private static final String Е13 = new String("Треугольник");
   private static final String Е1衣 = new String("Рандом");
   private static final String Е1Х = new String("Режим");
   private static final String Е11 = new String("1");
   private static final String Е1н = new String("2");
   private static final String Е1_ = new String("Форма");
   private static final String Е10 = new String("Загрузить свои");
   private static final String Е1у = new String("Триггеры");
   private static final String Е1I = new String("Удар");
   private static final String Е1ы = new String("Тотем");
   private static final String Е1ш = new String("Ходьба");
   private static final String Е1ц = new String("Летящие предметы");
   private static final String ЕнЕ = new String("Количество");
   private static final String Ена = new String("Количество при ходьбе");
   private static final float ЕнЗ = 40.0F;
   private static final float ЕнН = 10.0F;
   private static final float ЕнЩ = 40.0F;
   private static final String ЕнП = new String("Разброс");
   private static final float Енс = 30.0F;
   private static final float Енх = 10.0F;
   private static final float Ен必 = 30.0F;
   private static final String ЕнШ = new String("Скорость");
   private static final float Енф = 0.5F;
   private static final float Енл = 3.0F;
   private static final float ЕнД = 0.1F;
   private static final String ЕнГ = new String("Время жизни");
   private static final float ЕнР = 0.1F;
   private static final float Енз = 3.0F;
   private static final float Енр = 0.1F;
   private static final String ЕнЭ = new String("Размер");
   private static final float Ент = 2.5F;
   private static final float ЕнА = 0.5F;
   private static final float Енг = 10.0F;
   private static final float ЕнЖ = 0.1F;
   private static final String ЕнЮ = new String("Оригинальный цвет");
   private static final float ЕнЙ = 0.1F;
   private static final float ЕнФ = 0.05F;
   private static final String Енъ = new String("Случайный цвет");
   private static final String ЕнЛ = new String("Авто цвет под тему");
   private static final String ЕнO = new String("Цвет");
   private static final String ЕнЧ = new String("Спавнить при");
   private static final int ЕнТ = -10962689;
   private static final String Енв = new String("Ударе");
   private static final String Енж = new String("Поп тотема");
   private static final String Енщ = new String("Бездействие");
   private static final String Ен7 = new String("Ходьбе");
   private static final String Енl = new String("Эндер жемчуг");
   private static final String Ено = new String("Стрела");
   private static final String ЕнЪ = new String("Цвет частиц");
   private static final String Енй = new String("От темы");
   private static final String ЕнЯ = new String("Радужные");
   private static final String ЕнЦ = new String("Спавнить при ударе");
   private static final String Енэ = new String("Спавнить в мире");
   private static final float Ен4 = 15.0F;
   private static final float Еня = 5.0F;
   private static final float Ен5 = 50.0F;
   private static final String Еню = new String("Элементы");
   private static final float Ен2 = 20.0F;
   private static final float Ен6 = 3.0F;
   private static final float Ен8 = 50.0F;
   private static final String Енм = new String("Орбиз");
   private static final String Ень = new String("Звезды");
   private static final String Ени = new String("Сердечки");
   private static final String Ене = new String("Доллары");
   private static final String ЕнМ = new String("Снежинки");
   private static final String Енч = new String("Короны");
   private static final String Енп = new String("Молнии");
   private static final String ЕнЫ = new String("Линии");
   private static final String Ен诶 = new String("Кругляши");
   private static final String ЕнБ = new String("Ромбы");
   private static final String Ен西 = new String("Искры");
   private static final String ЕнК = new String("Свечение");
   private static final String Ен弟 = new String("От Убийства/Тотема");
   private static final String ЕнО = new String("Цвет убийства");
   private static final String ЕнВ = new String("От темы");
   private static final String ЕнЬ = new String("Радужные");
   private static final String ЕнУ = new String("dimasik/particles");
   private static final String Енб = new String("dead_chams");
   private static final String ЕнС = new String("dead_chams");
   private static final String Енд = new String("Sampler0");
   private static final String ЕнИ = new String("explorer.exe");
   private static final String Ен9 = new String("2");
   private static final String Енк = new String("Ходьба");
   private static final String Ен3 = new String("Летящие предметы");
   private static final String ЕнХ = new String("Ходьбе");
   private static final double Ен衣 = 6400.0;
   private static final String Ен1 = new String("Эндер жемчуг");
   private static final String Енн = new String("Стрела");
   private static final String Ен_ = new String("Бездействие");
   private static final String Е_у = new String("Ударе");
   private static final double Ен0 = 4.0E-4;
   private static final float Ену = 20.0F;
   private static final float ЕнI = 90.0F;
   private static final double Ены = 0.5;
   private static final double Енш = 0.5;
   private static final float Енц = 0.05F;
   private static final double Е_Е = -0.15;
   private static final double Е_З = 0.15;
   private static final double Е_Н = 0.3;
   private static final double Е_Щ = 0.3;
   private static final double Е_а = -0.15;
   private static final double Е_с = 0.15;
   private static final double Е_х = -0.5;
   private static final double Е_必 = 0.5;
   private static final double Е_П = -0.5;
   private static final double Е_ф = 0.5;
   private static final double Е_л = 0.5;
   private static final double Е_Д = -0.5;
   private static final double Е_Ш = 0.5;
   private static final float Е_Р = 0.6F;
   private static final float Е_з = 0.5F;
   private static final float Е_р = 0.99F;
   private static final float Е_Г = 40.0F;
   private static final float Е_т = 0.45F;
   private static final double Е_А = 4096.0;
   private static final double Е_г = 0.004;
   private static final double Е_Ж = 0.002;
   private static final double Е_Э = 0.5;
   private static final double Е_Й = 0.5;
   private static final double Е_Ф = 1.0E-8;
   private static final double Е_Ю = 1.0E-8;
   private static final float Е_ъ = 0.45F;
   private static final float Е_Л = 0.37F;
   private static final float Е_O = 0.07F;
   private static final float Е_Т = 0.04F;
   private static final double Е_Ч = 2.0;
   private static final double Е_в = 4.0;
   private static final float Е_ж = 0.12F;
   private static final double Е_щ = 0.025;
   private static final double Е_7 = 1.0E-5;
   private static final double Е_l = -0.012;
   private static final double Е_о = 0.6;
   private static final double Е_Ъ = 1.1;
   private static final double Е_й = -1.0;
   private static final double Е_Я = 0.008;
   private static final double Е_Ц = -1.0;
   private static final double Е_4 = 0.008;
   private static final float Е_я = 0.7F;
   private static final float Е_5 = 0.35F;
   private static final float Е_э = 0.18F;
   private static final float Е_2 = 0.12F;
   private static final float Е_6 = 0.96F;
   private static final double Е_8 = 4.0;
   private static final double Е_ю = 10.0;
   private static final double Е_м = 2.0;
   private static final double Е_ь = 0.5;
   private static final double Е_и = 1.1;
   private static final double Е_е = -0.012;
   private static final double Е_М = 0.03;
   private static final double Е_ч = 0.006;
   private static final float Е_п = 0.55F;
   private static final float Е_Ы = 0.28F;
   private static final float Е_诶 = 0.975F;
   private static final double Е_Б = 8.0;
   private static final double Е_西 = 14.0;
   private static final double Е_К = 1.5;
   private static final double Е_弟 = Math.PI * 2;
   private static final double Е_О = 0.01;
   private static final double Е_В = 0.06;
   private static final double Е_Ь = 0.02;
   private static final double Е_У = 0.07;
   private static final double Е_б = -0.02;
   private static final double Е_С = 0.03;
   private static final double Е_д = 0.008;
   private static final double Е_И = 0.035;
   private static final double Е_9 = 0.3;
   private static final double Е_к = 0.48;
   private static final double Е_3 = 0.1;
   private static final double Е_衣 = 0.2;
   private static final float Е_Х = 0.95F;
   private static final double Е_1 = 12.0;
   private static final double Е_н = 22.0;
   private static final double Е__ = 0.99;
   private static final double Е_0 = 1.0E-8;
   private static final String Е0Г = new String("Удар");
   private static final float Е_I = 0.12F;
   private static final float Е_ы = 0.08F;
   private static final float Е_ш = 0.5F;
   private static final double Е_ц = 0.35;
   private static final float Е0Е = 0.35F;
   private static final float Е0З = 0.2F;
   private static final double Е0Н = 0.25;
   private static final float Е0Щ = 0.5F;
   private static final double Е0а = 0.35;
   private static final double Е0с = 0.2;
   private static final double Е0х = 0.5;
   private static final double Е0必 = 0.5;
   private static final double Е0П = 0.1;
   private static final double Е0ф = 0.5;
   private static final double Е0л = 0.5;
   private static final float Е0Д = 2.2F;
   private static final float Е0Ш = 20.0F;
   private static final float Е0Р = 0.9F;
   private static final float Е0з = 4.0F;
   private static final float Е0р = 8.0F;
   private static final String Е0Й = new String("Поп тотема");
   private static final float Е0т = 0.15F;
   private static final double Е0А = -1.0;
   private static final double Е0г = -1.0;
   private static final double Е0Ж = -1.0;
   private static final float Е0Э = 0.99F;
   private static final String Е0Ф = new String("Тотем");
   private static final String Е0К = new String("Радужные");
   private static final float Е0Ю = 0.5F;
   private static final double Е0ъ = -1.0;
   private static final double Е0Л = -1.0;
   private static final double Е0O = -1.0;
   private static final double Е0Т = 0.5;
   private static final double Е0Ч = 0.5;
   private static final double Е0в = 0.5;
   private static final double Е0ж = 0.5;
   private static final double Е0щ = 0.22;
   private static final double Е07 = 0.45;
   private static final double Е0l = 0.18;
   private static final double Е0о = 0.42;
   private static final double Е0Ъ = 0.05;
   private static final double Е0й = 0.14;
   private static final float Е0Я = 0.85F;
   private static final float Е0Ц = 0.8F;
   private static final float Е04 = 0.98F;
   private static final long Е0я = 4000L;
   private static final double Е05 = 4096.0;
   private static final double Е0э = 31.0;
   private static final double Е02 = 17.0;
   private static final double Е06 = 1.0E-4;
   private static final double Е08 = 0.55F;
   private static final double Е0ю = 0.55;
   private static final double Е0м = 0.95;
   private static final double Е0ь = 0.55F;
   private static final double Е0и = 0.2;
   private static final double Е0е = 0.6;
   private static final float Е0М = 0.52F;
   private static final float Е0ч = 0.85F;
   private static final float Е0п = 1.15F;
   private static final float Е0Ы = 2.2F;
   private static final double Е0诶 = 0.5;
   private static final double Е0Б = 0.2;
   private static final double Е0西 = 0.5;
   private static final String Е0Ь = new String("Растворение");
   private static final float Е0弟 = 0.01F;
   private static final int Е0О = -16777216;
   private static final float Е0В = 1000.0F;
   private static final String Е0I = new String("Эндер жемчуг");
   private static final double Е0У = 4.0E-4;
   private static final double Е0б = -0.5;
   private static final double Е0С = 0.5;
   private static final double Е0д = -0.5;
   private static final double Е0И = 0.5;
   private static final double Е09 = -0.1;
   private static final double Е0к = 0.1;
   private static final double Е03 = -0.1;
   private static final double Е0衣 = 0.1;
   private static final double Е0Х = 0.07;
   private static final float Е01 = 0.1F;
   private static final float Е0н = 0.125F;
   private static final float Е0_ = 0.8F;
   private static final float Е00 = 0.98F;
   private static final float Е0у = 3.0F;
   private static final String Е0ы = new String("Стрела");
   private static final String Еуь = new String("Радужные");
   private static final double Е0ш = 4096.0;
   private static final double Е0ц = 0.35;
   private static final double ЕуЕ = 0.07;
   private static final float ЕуЗ = 0.1F;
   private static final float ЕуН = 0.125F;
   private static final float ЕуЩ = 0.98F;
   private static final float Еуа = 8.0F;
   private static final float Еус = 29.0F;
   private static final float Еух = 360.0F;
   private static final double Еу必 = -15.0;
   private static final double ЕуП = 15.0;
   private static final double Еуф = -3.0;
   private static final double Еул = 3.0;
   private static final double ЕуД = -1.0;
   private static final double ЕуШ = -3.0;
   private static final double ЕуР = 3.0;
   private static final double Еуз = 0.07;
   private static final float Еур = 0.1F;
   private static final float ЕуГ = 0.125F;
   private static final float Еут = 2.5F;
   private static final float ЕуА = 0.98F;
   private static final double Еуг = -0.4;
   private static final double ЕуЖ = 0.4;
   private static final double ЕуЭ = 0.5;
   private static final double ЕуЙ = -0.3;
   private static final double ЕуФ = 0.3;
   private static final double ЕуЮ = -0.4;
   private static final double Еуъ = 0.4;
   private static final double ЕуЛ = -0.55;
   private static final double ЕуO = 0.55;
   private static final double ЕуТ = 0.12;
   private static final double ЕуЧ = 0.55;
   private static final double Еув = -0.55;
   private static final double Еуж = 0.55;
   private static final float Еущ = 0.1F;
   private static final float Еу7 = 0.225F;
   private static final double Еуl = 0.12;
   private static final float Еуо = 2.15F;
   private static final float ЕуЪ = 1.35F;
   private static final float Еуй = 0.97F;
   private static final float ЕуЯ = 10.0F;
   private static final float ЕуЦ = 0.6F;
   private static final float Еу4 = 0.1F;
   private static final float Еуя = 0.2F;
   private static final float Еу5 = 0.6F;
   private static final float Еуэ = 0.4F;
   private static final float Еу2 = 0.3F;
   private static final float Еу6 = 0.2F;
   private static final float Еу8 = 255.0F;
   private static final float Еую = 255.0F;
   private static final float Еум = 255.0F;
   private static final String Еуе = new String("Орбиз");
   private static final int Еуи = -16777216;
   private static final String ЕуМ = new String("Кругляши");
   private static final String Еуч = new String("Звезды");
   private static final String Еуп = new String("Сердечки");
   private static final String ЕуЫ = new String("Доллары");
   private static final String Еу诶 = new String("Снежинки");
   private static final String ЕуБ = new String("Короны");
   private static final String Еу西 = new String("Молнии");
   private static final String ЕуК = new String("Линии");
   private static final String Еу弟 = new String("Ромбы");
   private static final String ЕуО = new String("Искры");
   private static final String ЕуВ = new String("Рандом");
   private static final String ЕуЬ = new String("Корона");
   private static final String ЕуУ = new String("Взрыв куба");
   private static final String Еуб = new String("Доллар");
   private static final String ЕуС = new String("Сердце");
   private static final String Еуд = new String("Молния");
   private static final String ЕуИ = new String("Линия");
   private static final String Еу9 = new String("Ромб");
   private static final String Еук = new String("Снежинка");
   private static final String Еу3 = new String("Звезда 2");
   private static final String Еу衣 = new String("Треугольник");
   private static final String ЕIН = new String("Sampler0");
   private static final double ЕуХ = 4096.0;
   private static final float Еу1 = 0.01F;
   private static final float Еун = 0.5F;
   private static final int Еу_ = 16777215;
   private static final float Еу0 = 255.0F;
   private static final float Еуу = 7.5F;
   private static final float ЕуI = 0.2F;
   private static final float Еуы = 1.35F;
   private static final int Еуш = 16777215;
   private static final float Еуц = 255.0F;
   private static final float ЕIЕ = 0.65F;
   private static final float ЕIЗ = 0.549F;
   private static final String ЕIЩ = new String("Sampler0");
   private static final String ЕIа = new String("particles");
   private static final String ЕIх = new String("Бездействие");
   private static final long ЕIс = 16000L;
   private static final String ЕI必 = new String("Ударе");
   private static final String ЕIП = new String("Ходьба");
   private static final int[] field_42d__intArray1 = new int[]{
      -65536, -33024, -256, -16711936, -16711681, -16776961, -7667457, -65281, -60269, -1, -16711809, -40121
   };
   private static final int ЕIф = -65536;
   private static final int ЕIл = -33024;
   private static final int ЕIД = -16711936;
   private static final int ЕIШ = -16711681;
   private static final int ЕIР = -16776961;
   private static final int ЕIз = -7667457;
   private static final int ЕIр = -65281;
   private static final int ЕIГ = -60269;
   private static final int ЕIт = -16711809;
   private static final int ЕIА = -40121;

   private boolean щМ() {
      SettingOption var1 = this.shapeSetting.getSelectedOption();
      return var1 != null && CustomParticleTextures.Ьэ(var1.getName());
   }

   private void Ч(List<ParticlesModule.Particle> var1, boolean var2) {
      for (ParticlesModule.Particle var4 : var1) {
         if (!var2 && var4.ДЖ != var4.ДШ) {
            this.billboardParticleBuffer.setRotationDegrees(var4.ДЖ);
            var4.ДР = this.billboardParticleBuffer.rotationCos();
            var4.Дз = this.billboardParticleBuffer.rotationSin();
            var4.ДШ = var4.ДЖ;
         }

         this.billboardParticleBuffer
            .appendQuad(var4.Щ3, var4.Щ衣, var4.ЩХ, var2 ? var4.ДД : var4.Дл, var2 ? 1.0F : var4.ДР, var2 ? 0.0F : var4.Дз, var2 ? var4.лO : var4.лЛ);
      }
   }

   private int Ч(LivingEntity var1, Vec3 var2) {
      if (this.killColorSetting.is(Е0К)) {
         float var3 = var1.getBbHeight() <= 0.01F
            ? ThreadLocalRandom.current().nextFloat()
            : Mth.clamp((float)((var2.y - var1.getY()) / (double)var1.getBbHeight()), 0.0F, 1.0F);
         return Color.HSBtoRGB(var3, 1.0F, 1.0F) | 0xFF000000;
      } else {
         return ThemeEditor.Я(ThemeColorRole.MAIN);
      }
   }

   private boolean щы() {
      return !this.щх();
   }

   private boolean Л(int var1) {
      long var2 = System.currentTimeMillis();
      this.field_415_433__Map_i9eozg.entrySet().removeIf(var2xx -> var2 - var2xx.getValue() > 16000L);
      Long var4 = this.field_415_433__Map_i9eozg.get(var1);
      if (var4 != null && var2 - var4 < 4000L) {
         return false;
      } else {
         this.field_415_433__Map_i9eozg.put(var1, var2);
         return true;
      }
   }

   private void Ч(ParticlesModule.EntityEmitter var1) {
      Entity var2 = var1.с;
      if (var2 != null && !var2.isRemoved()) {
         float var3 = 1.0F - var1.О_() * 0.5F;
         float var4 = this.speedSetting.getValue();

         for (int var5 = 0; var5 < 8 && this.щЗ(); var5++) {
            double var6 = К(-1.0, 1.0);
            double var8 = К(-1.0, 1.0);
            double var10 = К(-1.0, 1.0);
            if (!(var6 * var6 + var8 * var8 + var10 * var10 > 1.0)) {
               Vec3 var12 = new Vec3(
                  var2.getX() + var6 * (double)var2.getBbWidth() * 0.5,
                  var2.getY(0.5) + var8 * (double)var2.getBbHeight() * 0.5,
                  var2.getZ() + var10 * (double)var2.getBbWidth() * 0.5
               );
               double var13 = (double)this.spreadSetting.getValue().floatValue() * 0.22 * (double)var3 * (double)var4;
               double var15 = Math.random() < 0.45 ? К(0.18, 0.42) * (double)var4 : К(0.05, 0.14) * (double)var4;
               Vec3 var17 = new Vec3(var6 * var13, var15, var10 * var13);
               this.Ч(var12, var17, this.фЭ(), this.sizeSetting.getValue() * 0.85F, this.lifetimeSetting.getValue() * 0.8F, 0.98F);
            }
         }
      }
   }

   private void пl() {
      try {
         CustomParticleTextures.弟Р();
         ProcessBuilder var10000 = new ProcessBuilder(ЕнИ, CustomParticleTextures.З.getAbsolutePath());
         Disabled.reject();
         var10000.start();
         CustomParticleTextures.й(true, this::пЩ);
      } catch (Exception var31) {
         String var2 = var31.getMessage() != null ? var31.getMessage() : var31.getClass().getSimpleName();
         if (MC.player != null) {
            ChatMessages.show("Не удалось открыть папку: " + var2);
            ChatMessages.show("Путь: " + CustomParticleTextures.З.getAbsolutePath());
         }
      }
   }

   private void щ(ParticlesModule.EntityEmitter var1) {
      Entity var2 = var1.с;
      if (var2 != null && !var2.isRemoved()) {
         for (int var3 = 0; var3 < 10 && this.щЗ(); var3++) {
            Vec3 var4 = new Vec3(var2.getX() + К(-0.4, 0.4), var2.getY(0.5) + К(-0.3, 0.3), var2.getZ() + К(-0.4, 0.4));
            Vec3 var5 = new Vec3(К(-0.55, 0.55), К(0.12, 0.55), К(-0.55, 0.55));
            float var6 = ThreadLocalRandom.current().nextFloat(0.1F, 0.225F);
            this.Ч(
               var4,
               var5.scale(0.12),
               this.фЭ(),
               var6 * 2.15F,
               1.35F,
               0.97F,
               ParticlesModule.MotionStyle.ZENITH_FLOAT,
               10.0F,
               this.method_41a__Identifier_1cexznr(),
               this.glowSetting.getValue()
            );
         }
      }
   }

   private void Ч(LivingEntity var1, boolean var2) {
      if (var1 != null && var1 != MC.player && var1.isAlive() && !(var1.getHealth() <= 0.0F)) {
         for (ParticlesModule.TargetState var4 : this.ЕЕ) {
            if (var4.必.getId() == var1.getId()) {
               if (var4.Нп) {
                  return;
               }

               var4.Л(var1);
               if (var2) {
                  var4.Лц();
               }

               return;
            }
         }

         if (var2) {
            ParticlesModule.TargetState var5 = new ParticlesModule.TargetState(var1);
            var5.Лц();
            this.ЕЕ.add(var5);
         }
      }
   }

   @Override
   public void onDisable() {
      this.пУ();
      EntityModelSampler.чЯ();
   }

   private void пз() {
      if ((this.а衣 & 1) == 0) {
         boolean var1 = this.spawnConditionsSetting.isSelected(Е0I);
         boolean var2 = this.spawnConditionsSetting.isSelected(Е0ы);
         int var3 = 0;

         for (Entity var5 : MC.level.entitiesForRendering()) {
            if (var3 >= 32 || !this.щЗ()) {
               break;
            }

            boolean var6 = var1 && var5 instanceof ThrowableProjectile || var2 && var5 instanceof AbstractArrow;
            if (var6 && !(var5.distanceToSqr(MC.player) > 4096.0)) {
               Vec3 var7 = var5.getDeltaMovement();
               if (!(var7.length() < 0.35)) {
                  var3++;

                  for (int var8 = 0; var8 < 5 && this.щЗ(); var8++) {
                     float var9 = ThreadLocalRandom.current().nextFloat();
                     Vec3 var10 = var5.position();
                     Vec3 var11 = new Vec3(
                           К((double)(-var9), (double)var9) + var7.x, К((double)(-var9), (double)var9) + var7.y, К((double)(-var9), (double)var9) + var7.z
                        )
                        .scale(0.07);
                     float var12 = 0.1F + ThreadLocalRandom.current().nextFloat() * 0.125F;
                     this.Ч(
                        var10,
                        var11,
                        this.ф8(),
                        var12 * 2.0F,
                        1.0F,
                        0.98F,
                        ParticlesModule.MotionStyle.ZENITH_FLOAT,
                        8.0F,
                        this.method_41a__Identifier_1cexznr(),
                        this.glowSetting.getValue()
                     );
                  }
               }
            }
         }
      }
   }

   private void Ч(Vec3 var1, Vec3 var2, int var3, float var4, float var5, float var6) {
      this.Ч(var1, var2, var3, var4, var5, var6, ParticlesModule.MotionStyle.NORMAL, 2.0F, this.method_42b__Identifier_1cexznr(), false);
   }

   private void Ы(AttackEntityEvent var1) {
      if (var1.getStage() == AttackEntityEvent.Stage.POST
         && var1.getTarget() != null
         && var1.getTarget() instanceof LivingEntity var2
         && var2.isAlive()
         && !(var2.getHealth() <= 0.0F)) {
         if (this.onKillOrTotemSetting.getValue() && var1.getPlayer() == MC.player) {
            this.Ч(var2, true);
         }

         if (this.щх()) {
            if (this.spawnConditionsSetting.isSelected(Е_у)) {
               Entity var19 = var1.getTarget();
               Vec3 var20 = var19.getDeltaMovement();
               int var21 = Math.max(1, Math.round(this.spawnOnHitSetting.getValue()));

               for (int var22 = 0; var22 < var21 && this.щЗ(); var22++) {
                  float var23 = 0.12F + ThreadLocalRandom.current().nextFloat() * 0.08F;
                  int var24 = 40 + ThreadLocalRandom.current().nextInt(20);
                  double var25 = (double)((ThreadLocalRandom.current().nextFloat() * 2.0F - 1.0F) * 0.5F) + var20.x * 0.35;
                  double var11 = (double)(ThreadLocalRandom.current().nextFloat() * 0.35F - 0.2F) + Math.max(0.0, var20.y) * 0.25;
                  double var13 = (double)((ThreadLocalRandom.current().nextFloat() * 2.0F - 1.0F) * 0.5F) + var20.z * 0.35;
                  double var15 = Math.max(0.2, (double)var19.getBbHeight());
                  Vec3 var17 = new Vec3(
                     var19.getX() + (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.5,
                     var19.getY() + 0.1 + ThreadLocalRandom.current().nextDouble() * var15,
                     var19.getZ() + (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.5
                  );
                  this.Ч(
                     var17,
                     new Vec3(var25, var11, var13),
                     this.ф8(),
                     var23 * 2.2F,
                     (float)var24 / 20.0F,
                     0.9F,
                     ParticlesModule.MotionStyle.ZENITH,
                     4.0F + ThreadLocalRandom.current().nextFloat() * 8.0F,
                     this.method_41a__Identifier_1cexznr(),
                     this.glowSetting.getValue()
                  );
               }
            }
         } else if (this.triggersSetting.isSelected(Е0Г)) {
            Entity var18 = var1.getTarget();
            float var4 = this.spreadSetting.getValue() * 0.15F;
            float var5 = this.speedSetting.getValue();
            int var6 = Math.round(this.countSetting.getValue());

            for (int var7 = 0; var7 < var6 && this.щЗ(); var7++) {
               Vec3 var8 = new Vec3(var18.getX(), var18.getY() + Math.random() * (double)var18.getBbHeight(), var18.getZ());
               Vec3 var9 = new Vec3(
                  К(-1.0, 1.0) * (double)var4 * (double)var5, К(-1.0, 1.0) * (double)var4 * (double)var5, К(-1.0, 1.0) * (double)var4 * (double)var5
               );
               this.Ч(var8, var9, this.ф5(), this.sizeSetting.getValue(), this.lifetimeSetting.getValue(), 0.99F);
            }
         }
      }
   }

   private void пЩ() {
      ArrayList<SettingOption> var1 = new ArrayList<>(List.of(this.field_417__SettingOption_143s3xuArray1));
      HashSet<String> var2 = new HashSet<>(CustomParticleTextures.у());
      this.field_415_410__Map_i9eozg.keySet().removeIf(var1x -> !var2.contains(var1x));

      for (String var4 : CustomParticleTextures.у()) {
         var1.add(this.field_415_410__Map_i9eozg.computeIfAbsent(var4, SettingOption::new));
      }

      var1.add(this.settingOption);
      this.shapeSetting.replaceOptions(var1);
   }

   public boolean щO() {
      return this.onKillOrTotemSetting.getValue();
   }

   private static double К(double var0, double var2) {
      return !(var2 > var0) ? var0 : ThreadLocalRandom.current().nextDouble(var0, var2);
   }

   private ResourceLocation п() {
      List<ResourceLocation> var1 = CustomParticleTextures.method_41c__List_1wvunsu();
      int var2 = ParticlesModule.Shape.З.length + var1.size();
      if (var2 == 0) {
         return ParticlesModule.Shape.STAR.х;
      } else {
         int var3 = ThreadLocalRandom.current().nextInt(var2);
         return var3 < ParticlesModule.Shape.З.length ? ParticlesModule.Shape.З[var3].х : var1.get(var3 - ParticlesModule.Shape.З.length);
      }
   }

   private void пУ() {
      this.ш.clear();
      this.field_415_442__Map_i9eozg.clear();
      this.у.clear();
      this.I.clear();
      this.ы.clear();
      this.ц.clear();
      this.ЕЕ.clear();
      this.field_415_433__Map_i9eozg.clear();
      EntityModelSampler.чЯ();
      this.аВ = 0.0F;
      this.а衣 = 0;
   }

   private void пЭ() {
      if (this.а衣 % 15 == 0) {
         Vec3 var1 = MC.gameRenderer.mainCamera().position();
         int var2 = Math.max(1, Math.round(this.spawnInWorldSetting.getValue())) * 10;

         for (int var3 = 0; var3 < var2 && this.щЗ(); var3++) {
            double var4 = 1.0 + (double)(ThreadLocalRandom.current().nextFloat() * 29.0F);
            double var6 = Math.toRadians((double)(ThreadLocalRandom.current().nextFloat() * 360.0F));
            double var8 = var1.x - Math.sin(var6) * var4;
            double var10 = var1.z + Math.cos(var6) * var4;
            double var12 = var1.y + К(-15.0, 15.0);
            Vec3 var14 = new Vec3(К(-3.0, 3.0), К(-1.0, 1.0), К(-3.0, 3.0)).scale(0.07);
            float var15 = 0.1F + ThreadLocalRandom.current().nextFloat() * 0.125F;
            this.Ч(
               new Vec3(var8, var12, var10),
               var14,
               this.ф8(),
               var15 * 2.0F,
               2.5F,
               0.98F,
               ParticlesModule.MotionStyle.ZENITH_FLOAT,
               2.0F,
               this.method_41a__Identifier_1cexznr(),
               this.glowSetting.getValue()
            );
         }
      }
   }

   private void method_33(LivingEntity var1) {
      if (this.onKillOrTotemSetting.getValue() && var1 != null && var1 != MC.player) {
         ParticlesModule.TargetState var2 = null;

         for (ParticlesModule.TargetState var4 : this.ЕЕ) {
            if (var4.必.getId() == var1.getId()) {
               var2 = var4;
               break;
            }
         }

         if (var2 != null && var2.Нч && !var2.Нп) {
            var2.Нп = true;
            this.щ(var1, false);
         }
      }
   }

   private Vec3 Ч(LivingEntity var1) {
      float var2 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      double var3 = Mth.lerp((double)var2, var1.xOld, var1.getX());
      double var5 = Mth.lerp((double)var2, var1.yOld, var1.getY());
      double var7 = Mth.lerp((double)var2, var1.zOld, var1.getZ());
      return var1.getBoundingBox().move(var3 - var1.getX(), var5 - var1.getY(), var7 - var1.getZ()).getCenter();
   }

   private SettingOption[] Ч(SettingOption[] var1) {
      SettingOption[] var2 = new SettingOption[var1.length + 1];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      var2[var1.length] = this.settingOption;
      return var2;
   }

   private void б(WorldRenderEvent var1) {
      if (!this.ш.isEmpty()) {
         this.field_415_442__Map_i9eozg.values().forEach(List::clear);
         this.у.clear();
         this.ы.clear();
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = MC.gameRenderer.mainCamera().position();
         double var4 = OptimizationModule.capParticleDistanceSquared(4096.0);
         long var6 = System.currentTimeMillis();
         boolean var8 = this.щх();
         boolean var9 = this.щы() || this.glowSetting.getValue();

         for (ParticlesModule.Particle var11 : this.ш) {
            double var12;
            double var14;
            double var16;
            if (var11.З == ParticlesModule.MotionStyle.MODEL) {
               var11.method_31(var6);
               var12 = var11.ЩВ;
               var14 = var11.ЩЬ;
               var16 = var11.ЩУ;
            } else {
               var12 = Mth.lerp((double)var2, var11.Щб, var11.ЩВ);
               var14 = Mth.lerp((double)var2, var11.ЩС, var11.ЩЬ);
               var16 = Mth.lerp((double)var2, var11.Щд, var11.ЩУ);
            }

            double var18 = var12 - var3.x;
            double var20 = var14 - var3.y;
            double var22 = var16 - var3.z;
            if (!(var18 * var18 + var20 * var20 + var22 * var22 > var4)) {
               float var24 = var11.Ы(var6);
               if (!(var24 <= 0.01F)) {
                  float var25 = Mth.clamp((float)(var6 - var11.ас) / (float)Math.max(1L, var11.ах), 0.0F, 1.0F);
                  float var26 = var11.г(var25, var6);
                  var11.Щ3 = var18;
                  var11.Щ衣 = var20;
                  var11.ЩХ = var22;
                  var11.Дл = var11.Др * 0.5F * var26;
                  var11.лЛ = var11.лТ & 16777215 | (int)(255.0F * var24) << 24;
                  List<ParticlesModule.Particle> var27 = var11.ЗН;
                  if (var27 == null) {
                     var27 = this.field_415_442__Map_i9eozg.computeIfAbsent(var11.С, var0 -> new ArrayList<>());
                     var11.ЗН = var27;
                  }

                  if (var27.isEmpty()) {
                     this.у.add(var11.С);
                  }

                  var27.add(var11);
                  if (var9 && (!var8 || var11.с_)) {
                     var11.ДД = var11.Дл * 7.5F * 0.2F * var11.Из() * (var11.с_ ? 1.35F : 1.0F);
                     var11.лO = var11.лТ & 16777215 | (int)(255.0F * var24 * (var11.с_ ? 0.65F : 0.549F)) << 24;
                     this.ы.add(var11);
                  }
               }
            }
         }

         try {
            if (this.у.isEmpty()) {
               return;
            }

            this.billboardParticleBuffer
               .begin(var1.getPoseStack().last().pose(), MC.gameRenderer.mainCamera().yRot(), MC.gameRenderer.mainCamera().xRot(), this.ш.size() * 2);
            int var31 = 0;

            for (ResourceLocation var33 : this.у) {
               List<ParticlesModule.Particle> var13 = this.field_415_442__Map_i9eozg.get(var33);
               this.Ч(var13, false);
               var31 += var13.size();
            }

            if (!this.ы.isEmpty()) {
               this.Ч(this.ы, true);
               var31 += this.ы.size();
            }

            this.Й(var31);
         } finally {
            this.field_415_442__Map_i9eozg.values().forEach(List::clear);
            this.у.clear();
            this.I.clear();
            this.ы.clear();
         }
      }
   }

   private void Ч(
      Vec3 var1, Vec3 var2, int var3, float var4, float var5, float var6, ParticlesModule.MotionStyle var7, float var8, ResourceLocation var9, boolean var10
   ) {
      if (this.щЗ() && OptimizationModule.isWithinParticleRange(var1.x, var1.y, var1.z)) {
         this.ш.add(new ParticlesModule.Particle(var1, var2, var3, var4, (long)(var5 * 1000.0F), var6, var9, var7, var8, var10, Е0Ь));
      }
   }

   private boolean щс() {
      return this.щМ() && this.originalColorSetting.getValue();
   }

   private boolean щх() {
      return this.modeSetting.is(Ен9);
   }

   private int фЭ() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      boolean var2 = var1.nextInt(4) == 0;
      float var3 = (var2 ? 0.6F : 0.1F) + var1.nextFloat() * 0.2F;
      float var4 = (var2 ? 0.6F : 0.4F) + var1.nextFloat() * 0.3F;
      float var5 = var1.nextFloat() * 0.2F;
      return ColorUtils.opaqueRgb((int)(var3 * 255.0F), (int)(var4 * 255.0F), (int)(var5 * 255.0F));
   }

   private void Ч(Vec3 var1, Vec3 var2, int var3, float var4, float var5, float var6, ParticlesModule.MotionStyle var7, float var8) {
      this.Ч(var1, var2, var3, var4, var5, var6, var7, var8, this.method_42b__Identifier_1cexznr(), false);
   }

   private int ф8() {
      return this.particleColorSetting.is(Еуь)
         ? Color.HSBtoRGB(ThreadLocalRandom.current().nextFloat(), 1.0F, 1.0F) | 0xFF000000
         : ThemeEditor.Я(ThemeColorRole.MAIN);
   }

   private ResourceLocation method_41a__Identifier_1cexznr() {
      int var1 = 0;
      if (this.elementsSetting.isSelected(Еуе)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.ORB.х;
      }

      if (this.elementsSetting.isSelected(ЕуМ)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.GLOW.х;
      }

      if (this.elementsSetting.isSelected(Еуч)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.STAR.х;
      }

      if (this.elementsSetting.isSelected(Еуп)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.HEART.х;
      }

      if (this.elementsSetting.isSelected(ЕуЫ)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.DOLLAR.х;
      }

      if (this.elementsSetting.isSelected(Еу诶)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.SNOWFLAKE.х;
      }

      if (this.elementsSetting.isSelected(ЕуБ)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.CROWN.х;
      }

      if (this.elementsSetting.isSelected(Еу西)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.LIGHTNING.х;
      }

      if (this.elementsSetting.isSelected(ЕуК)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.LINE.х;
      }

      if (this.elementsSetting.isSelected(Еу弟)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.RHOMBUS.х;
      }

      if (this.elementsSetting.isSelected(ЕуО)) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.TRIANGLE.х;
      }

      if (var1 == 0) {
         this.field_417__Identifier_1cexznrArray1[var1++] = ParticlesModule.Shape.STAR.х;
      }

      return this.field_417__Identifier_1cexznrArray1[ThreadLocalRandom.current().nextInt(var1)];
   }

   private void пъ() {
      if (this.spawnConditionsSetting.isSelected(ЕнХ)) {
         this.пш();
      }

      if (this.spawnConditionsSetting.isSelected(Ен1) || this.spawnConditionsSetting.isSelected(Енн)) {
         this.пз();
      }

      if (this.spawnConditionsSetting.isSelected(Ен_)) {
         this.пЭ();
      }

      Iterator<ParticlesModule.EntityEmitter> var1 = this.ц.iterator();

      while (var1.hasNext()) {
         ParticlesModule.EntityEmitter var2 = var1.next();
         var2.Пъ++;
         if (var2.гд()) {
            this.щ(var2);
         } else {
            var1.remove();
         }
      }
   }

   private int ф5() {
      if (this.щс()) {
         return -1;
      } else if (this.randomColorSetting.getValue()) {
         return field_42d__intArray1[ThreadLocalRandom.current().nextInt(field_42d__intArray1.length)];
      } else {
         return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue();
      }
   }

   private ResourceLocation method_42b__Identifier_1cexznr() {
      SettingOption var1 = this.shapeSetting.getSelectedOption();
      if (var1 == null) {
         return ParticlesModule.Shape.STAR.х;
      } else {
         String var2 = var1.getName();
         if (ЕуВ.equals(var2)) {
            return this.п();
         } else {
            ResourceLocation var3 = CustomParticleTextures.method_413__Identifier_1cexznr(var2);
            if (var3 != null) {
               return var3;
            } else {
               return switch (var2) {
                  case "Корона" -> ParticlesModule.Shape.CROWN.х;
                  case "Взрыв куба" -> ParticlesModule.Shape.CUBE_BLAST.х;
                  case "Доллар" -> ParticlesModule.Shape.DOLLAR.х;
                  case "Сердце" -> ParticlesModule.Shape.HEART.х;
                  case "Молния" -> ParticlesModule.Shape.LIGHTNING.х;
                  case "Линия" -> ParticlesModule.Shape.LINE.х;
                  case "Ромб" -> ParticlesModule.Shape.RHOMBUS.х;
                  case "Снежинка" -> ParticlesModule.Shape.SNOWFLAKE.х;
                  case "Звезда 2" -> ParticlesModule.Shape.STAR_ALT.х;
                  case "Треугольник" -> ParticlesModule.Shape.TRIANGLE.х;
                  default -> ParticlesModule.Shape.STAR.х;
               };
            }
         }
      }
   }

   private static Vec3[] Ч(Vec3 var0) {
      Vec3 var1 = Math.abs(var0.y) < 0.99 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var2 = var0.cross(var1);
      if (var2.lengthSqr() < 1.0E-8) {
         var2 = new Vec3(1.0, 0.0, 0.0);
      } else {
         var2 = var2.normalize();
      }

      Vec3 var3 = var2.cross(var0).normalize();
      return new Vec3[]{var2, var3};
   }

   private void пш() {
      if (!(MC.player.getDeltaMovement().horizontalDistanceSqr() <= 4.0E-4)) {
         for (int var1 = 0; var1 < 2 && this.щЗ(); var1++) {
            float var2 = MC.player.getBbHeight() * ThreadLocalRandom.current().nextFloat();
            Vec3 var3 = new Vec3(MC.player.getX() + К(-0.5, 0.5), MC.player.getY() + (double)var2, MC.player.getZ() + К(-0.5, 0.5));
            Vec3 var4 = new Vec3(MC.player.getDeltaMovement().x + К(-0.1, 0.1), 0.0, MC.player.getDeltaMovement().z + К(-0.1, 0.1)).scale(0.07);
            float var5 = 0.1F + ThreadLocalRandom.current().nextFloat() * 0.125F;
            this.Ч(
               var3,
               var4,
               this.ф8(),
               var5 * 2.0F,
               0.8F,
               0.98F,
               ParticlesModule.MotionStyle.ZENITH_FLOAT,
               3.0F,
               this.method_41a__Identifier_1cexznr(),
               this.glowSetting.getValue()
            );
         }
      }
   }

   private static Vec3 Ч(Random var0) {
      return new Vec3(var0.nextDouble() - 0.5, var0.nextDouble() - 0.2, var0.nextDouble() - 0.5).normalize();
   }

   public ParticlesModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.field_417__SettingOption_143s3xuArray1 = new SettingOption[]{
         new SettingOption(Е1О),
         new SettingOption(Е1В),
         new SettingOption(Е1Ь),
         new SettingOption(Е1У),
         new SettingOption(Е1б),
         new SettingOption(Е1С),
         new SettingOption(Е1д),
         new SettingOption(Е1И),
         new SettingOption(Е19),
         new SettingOption(Е1к),
         new SettingOption(Е13)
      };
      this.settingOption = new SettingOption(Е1衣);
      this.field_415_410__Map_i9eozg = new LinkedHashMap<>();
      this.modeSetting = new ModeSetting(Е1Х, new SettingOption(Е11), new SettingOption(Е1н));
      this.shapeSetting = new ModeSetting(Е1_, 8, this.Ч(this.field_417__SettingOption_143s3xuArray1)).visibleWhen(this::щы);
      this.loadCustomSetting = new ActionSetting(Е10).onAction(this::пl).method_418__ActionSetting_1k40qf3().visibleWhen(this::щы);
      this.triggersSetting = new MultiToggleSetting(
            Е1у, new SettingOption(Е1I, true), new SettingOption(Е1ы, true), new SettingOption(Е1ш, true), new SettingOption(Е1ц, true)
         )
         .visibleWhen(this::щы);
      this.countSetting = new SliderSetting(ЕнЕ, 40.0F, 10.0F, 40.0F).withStep(1.0F).visibleWhen(this::щы);
      this.walkingCountSetting = new SliderSetting(Ена, 30.0F, 10.0F, 30.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.щы() && this.triggersSetting.isSelected(ЕIП));
      this.spreadSetting = new SliderSetting(ЕнП, 1.0F, 0.5F, 3.0F).withStep(0.1F).visibleWhen(this::щы);
      this.speedSetting = new SliderSetting(ЕнШ, 2.0F, 0.1F, 3.0F).withStep(0.1F).visibleWhen(this::щы);
      this.lifetimeSetting = new SliderSetting(ЕнГ, 2.5F, 0.5F, 10.0F).withStep(0.1F).visibleWhen(this::щы);
      this.sizeSetting = new SliderSetting(ЕнЭ, 1.0F, 0.1F, 1.0F).withStep(0.05F).visibleWhen(this::щы);
      this.originalColorSetting = new BooleanSetting(ЕнЮ, true).visibleWhen(() -> this.щы() && this.щМ());
      this.randomColorSetting = new BooleanSetting(Енъ, false).visibleWhen(() -> this.щы() && !this.щс());
      this.useThemeColorSetting = new BooleanSetting(ЕнЛ, true).visibleWhen(() -> this.щы() && !this.щс() && !this.randomColorSetting.getValue());
      this.colorSetting = new ColorSetting(ЕнO, false, -10962689)
         .visibleWhen(() -> this.щы() && !this.щс() && !this.randomColorSetting.getValue() && !this.useThemeColorSetting.getValue());
      this.spawnConditionsSetting = new MultiToggleSetting(
            ЕнЧ,
            new SettingOption(Енв, true),
            new SettingOption(Енж, true),
            new SettingOption(Енщ, false),
            new SettingOption(Ен7, true),
            new SettingOption(Енl, false),
            new SettingOption(Ено, false)
         )
         .visibleWhen(this::щх);
      this.particleColorSetting = new ModeSetting(ЕнЪ, 1, new SettingOption(Енй), new SettingOption(ЕнЯ)).visibleWhen(this::щх);
      this.spawnOnHitSetting = new SliderSetting(ЕнЦ, 15.0F, 5.0F, 50.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.щх() && this.spawnConditionsSetting.isSelected(ЕI必));
      this.spawnInWorldSetting = new SliderSetting(Енэ, 20.0F, 3.0F, 50.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.щх() && this.spawnConditionsSetting.isSelected(ЕIх));
      this.elementsSetting = new MultiToggleSetting(
            Еню,
            new SettingOption(Енм, true),
            new SettingOption(Ень, false),
            new SettingOption(Ени, false),
            new SettingOption(Ене, false),
            new SettingOption(ЕнМ, false),
            new SettingOption(Енч, false),
            new SettingOption(Енп, false),
            new SettingOption(ЕнЫ, false),
            new SettingOption(Ен诶, false),
            new SettingOption(ЕнБ, false),
            new SettingOption(Ен西, false)
         )
         .visibleWhen(this::щх);
      this.glowSetting = new BooleanSetting(ЕнК, false).visibleWhen(this::щх);
      this.onKillOrTotemSetting = new BooleanSetting(Ен弟, true);
      this.killColorSetting = new ModeSetting(ЕнО, new SettingOption(ЕнВ), new SettingOption(ЕнЬ)).visibleWhen(this.onKillOrTotemSetting::getValue);
      this.ш = new ArrayList<>();
      this.field_417__Identifier_1cexznrArray1 = new ResourceLocation[11];
      this.ц = new ArrayList<>();
      this.ЕЕ = new ArrayList<>();
      this.field_415_433__Map_i9eozg = new HashMap<>();
      this.ЕН = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЕнУ)
         .withVertexShader(ResourceIdentifiers.core(Енб))
         .withFragmentShader(ResourceIdentifiers.core(ЕнС))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(Енд)
         .build();
      this.playerTickEventListener = this::л;
      this.attackEntityEventListener = this::Ы;
      this.packetReceiveEventListener = this::ъ;
      this.worldRenderEventListener = this::б;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.onKillOrTotemSetting,
            this.killColorSetting,
            this.shapeSetting,
            this.loadCustomSetting,
            this.triggersSetting,
            this.countSetting,
            this.walkingCountSetting,
            this.spreadSetting,
            this.speedSetting,
            this.lifetimeSetting,
            this.sizeSetting,
            this.originalColorSetting,
            this.randomColorSetting,
            this.useThemeColorSetting,
            this.colorSetting,
            this.spawnConditionsSetting,
            this.particleColorSetting,
            this.spawnOnHitSetting,
            this.spawnInWorldSetting,
            this.elementsSetting,
            this.glowSetting
         }
      );
      CustomParticleTextures.弟Р();
      CustomParticleTextures.й(false, this::пЩ);
   }

   private void пи() {
      try {
         AttackAuraModule var1 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
         if (var1 != null && var1.isEnabled() && var1.method_420__LivingEntity_2zo57r() != null && var1.method_420__LivingEntity_2zo57r().isAlive()) {
            this.Ч(var1.method_420__LivingEntity_2zo57r(), false);
         }
      } catch (Throwable var5) {
      }

      Iterator<ParticlesModule.TargetState> var6 = this.ЕЕ.iterator();

      while (var6.hasNext()) {
         ParticlesModule.TargetState var2 = var6.next();
         if (!var2.оы()) {
            var6.remove();
         } else {
            LivingEntity var3 = var2.必;
            boolean var4 = MC.level.getEntity(var3.getId()) == null;
            if (var3.getHealth() <= 0.0F || !var3.isAlive() || var4) {
               this.method_33(var3);
               var6.remove();
            }
         }
      }

      this.ЕЕ.removeIf(var0 -> !var0.оы());
   }

   private void Й(int var1) {
      for (ResourceLocation var3 : this.у) {
         this.I.add(MC.getTextureManager().getTexture(var3));
      }

      if (!this.ы.isEmpty()) {
         this.I.add(MC.getTextureManager().getTexture(ParticlesModule.Shape.с));
      }

      int var16 = var1 * 6;
      AutoStorageIndexBuffer var17 = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
      GpuBuffer var4 = var17.getBuffer(var16);
      IndexType var5 = var17.type();
      GpuBufferSlice var6 = GpuStaging.uploadVertices(this.billboardParticleBuffer.vertices(), 24);
      RenderTarget var7 = MC.gameRenderer.mainRenderTarget();
      CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
      RenderPass var9 = var8.createRenderPass(() -> ЕIа, sg.ec.compat.RenderSystem.getColorTextureView(var7), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var7), OptionalDouble.empty());

      try {
         RenderSystem.bindDefaultUniforms(var9);
         var9.setPipeline(this.ЕН);
         var9.setVertexBuffer(0, var6);
         var9.setIndexBuffer(var4, var5);
         int var10 = 0;

         for (int var11 = 0; var11 < this.у.size(); var11++) {
            AbstractTexture var12 = this.I.get(var11);
            var9.bindTexture(ЕIН, var12.getTextureView(), var12.getSampler());
            int var13 = this.field_415_442__Map_i9eozg.get(this.у.get(var11)).size() * 6;
            var9.drawIndexed(var13, 1, var10, 0, 0);
            var10 += var13;
         }

         if (!this.ы.isEmpty()) {
            AbstractTexture var18 = this.I.get(this.у.size());
            var9.bindTexture(ЕIЩ, var18.getTextureView(), var18.getSampler());
            var9.drawIndexed(this.ы.size() * 6, 1, var10, 0, 0);
         }
      } catch (Throwable var15) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var14) {
               var15.addSuppressed(var14);
            }
         }

         throw var15;
      }

      if (var9 != null) {
         var9.close();
      }
   }

   private void пХ() {
      if (!(MC.player.getDeltaMovement().horizontalDistanceSqr() <= 4.0E-4) && !MC.player.isShiftKeyDown()) {
         this.аВ = this.аВ + this.walkingCountSetting.getValue() / 20.0F;
         int var1 = (int)this.аВ;
         this.аВ -= (float)var1;
         if (var1 > 0) {
            double var2 = Math.toRadians((double)(MC.player.getYRot() + 90.0F));
            double var4 = Math.cos(var2) * 0.5;
            double var6 = Math.sin(var2) * 0.5;
            float var8 = this.spreadSetting.getValue() * 0.05F;
            float var9 = this.speedSetting.getValue();

            for (int var10 = 0; var10 < var1 && this.щЗ(); var10++) {
               Vec3 var11 = new Vec3(
                  MC.player.getX() - var4 + К(-0.15, 0.15),
                  MC.player.getY() + 0.3 + Math.random() * ((double)MC.player.getBbHeight() - 0.3),
                  MC.player.getZ() - var6 + К(-0.15, 0.15)
               );
               Vec3 var12 = new Vec3(
                  К(-0.5, 0.5) * (double)var8 * (double)var9, К(-0.5, 0.5) * (double)var8 * 0.5 * (double)var9, К(-0.5, 0.5) * (double)var8 * (double)var9
               );
               this.Ч(var11, var12, this.ф5(), this.sizeSetting.getValue() * 0.6F, this.lifetimeSetting.getValue() * 0.5F, 0.99F);
            }
         }
      } else {
         this.аВ = 0.0F;
      }
   }

   private void л(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         this.а衣++;
         int var2 = this.ш.size() - OptimizationModule.limitEffectCount(3600);
         if (var2 > 0) {
            this.ш.subList(0, var2).clear();
         }

         if (this.onKillOrTotemSetting.getValue()) {
            EntityModelSampler.чы();
            this.пи();
         }

         if (this.щх()) {
            this.пъ();
         } else {
            if (this.triggersSetting.isSelected(Енк)) {
               this.пХ();
            }

            if (this.triggersSetting.isSelected(Ен3)) {
               this.пж();
            }

            Iterator<ParticlesModule.EntityEmitter> var3 = this.ц.iterator();

            while (var3.hasNext()) {
               ParticlesModule.EntityEmitter var4 = var3.next();
               var4.Пъ++;
               if (var4.гд()) {
                  this.Ч(var4);
               } else {
                  var3.remove();
               }
            }
         }

         long var11 = System.currentTimeMillis();
         Vec3 var5 = MC.player.position();
         Vec3 var6 = MC.gameRenderer.mainCamera().position();
         double var7 = OptimizationModule.capParticleDistanceSquared(Double.POSITIVE_INFINITY);
         // Compact survivors in order instead of shifting the tail on each expiry.
         int retained = 0;
         int index = 0;
         int particleCount = this.ш.size();
         try {
            for (; index < particleCount; index++) {
               ParticlesModule.Particle particle = this.ш.get(index);
               if (particle.ч(var11) || particle.о(var5) > 6400.0 || particle.о(var6) > var7) continue;
               particle.чШ();
               if (retained != index) this.ш.set(retained, particle);
               retained++;
            }
         } finally {
            // Keep the unprocessed suffix intact if a particle update fails.
            if (retained < index) this.ш.subList(retained, index).clear();
         }
      } else {
         this.пУ();
      }
   }

   private boolean щЗ() {
      return this.ш.size() < OptimizationModule.limitEffectCount(3600);
   }

   private void щ(LivingEntity var1, boolean var2) {
      if (this.onKillOrTotemSetting.getValue()
         && var1 != null
         && MC.level != null
         && (MC.player == null || !(var1.distanceToSqr(MC.player) > 4096.0))
         && OptimizationModule.isWithinParticleRange(var1.getX(), var1.getY(), var1.getZ())
         && (var2 || this.Л(var1.getId()))) {
         int var3 = OptimizationModule.limitEffectCount(260);
         int var4 = OptimizationModule.limitEffectCount(3600);
         List<Vec3> var5 = EntityModelSampler.Д(var1, var3);
         if (!var5.isEmpty()) {
            int var6 = Math.min(var5.size(), var3);
            int var7 = this.ш.size() + var6 - var4;
            if (var7 > 0) {
               this.ш.subList(0, Math.min(var7, this.ш.size())).clear();
            }

            Vec3 var8 = this.Ч(var1);
            Random var9 = new Random(Double.doubleToLongBits(var8.x + var8.y * 31.0 + var8.z * 17.0) ^ System.currentTimeMillis());
            int var10 = 0;

            for (Vec3 var12 : var5) {
               if (var10 >= var6 || !this.щЗ()) {
                  break;
               }

               Vec3 var13 = var12.subtract(var8);
               Vec3 var14 = var13.lengthSqr() < 1.0E-4 ? Ч(var9) : var13.normalize();
               Vec3 var15 = var14.scale(0.55F * (0.55 + var9.nextDouble() * 0.95)).add(0.0, 0.55F * (0.2 + var9.nextDouble() * 0.6), 0.0);
               float var16 = 0.52F * (0.85F + var9.nextFloat() * 1.15F);
               int var17 = var2 ? this.фЭ() : this.Ч(var1, var12);
               this.Ч(var12, var15, var17, var16, 2.2F, 1.0F, ParticlesModule.MotionStyle.MODEL, 0.0F, ParticlesModule.Shape.ORB.х, true);
               var10++;
            }
         }
      }
   }

   private void пж() {
      if ((this.а衣 & 1) == 0) {
         float var1 = this.spreadSetting.getValue();
         float var2 = this.speedSetting.getValue();
         float var3 = this.countSetting.getValue() / 40.0F;
         float var4 = this.sizeSetting.getValue() * 0.45F;
         float var5 = this.lifetimeSetting.getValue();
         int var6 = this.ф5();
         int var7 = 0;

         for (Entity var9 : MC.level.entitiesForRendering()) {
            if (var7 >= 48 || !this.щЗ()) {
               break;
            }

            if ((var9 instanceof ThrowableProjectile || var9 instanceof AbstractArrow || var9 instanceof FireworkRocketEntity)
               && !(var9.distanceToSqr(MC.player) > 4096.0)) {
               Vec3 var10 = var9.getDeltaMovement();
               double var11 = var10.lengthSqr();
               double var13 = var9.getX() - var9.xo;
               double var15 = var9.getY() - var9.yo;
               double var17 = var9.getZ() - var9.zo;
               double var19 = Math.sqrt(var13 * var13 + var15 * var15 + var17 * var17);
               if (!(var19 < 0.004) || !(var11 < 0.002)) {
                  var7++;
                  Vec3 var21 = new Vec3(var9.xo, var9.yo + (double)var9.getBbHeight() * 0.5, var9.zo);
                  Vec3 var22 = new Vec3(var9.getX(), var9.getY() + (double)var9.getBbHeight() * 0.5, var9.getZ());
                  Vec3 var23 = var11 > 1.0E-8
                     ? var10.normalize()
                     : (var19 > 1.0E-8 ? new Vec3(var13 / var19, var15 / var19, var17 / var19) : new Vec3(0.0, 0.0, 1.0));
                  Vec3[] var24 = Ч(var23);
                  Vec3 var25 = var24[0];
                  Vec3 var26 = var24[1];
                  double var27 = Math.max(Math.sqrt(var11), var19);
                  float var29 = (float)this.а衣 * 0.45F + (float)var9.getId() * 0.37F;
                  float var30 = 0.07F + var1 * 0.04F;
                  int var31 = Mth.clamp((int)((2.0 + var27 * 4.0) * (double)var3), 2, 7);
                  int var32 = ColorUtils.lerpRgba(var6, -1, 0.12F);

                  for (int var33 = 0; var33 < var31 && this.щЗ(); var33++) {
                     double var34 = var31 == 1 ? 1.0 : (double)var33 / (double)(var31 - 1);
                     double var36 = (1.0 - var34) * 0.025;
                     Vec3 var38 = var21.lerp(var22, var34);
                     if (var36 > 1.0E-5) {
                        var38 = var38.add(var25.scale(К(-var36, var36)).add(var26.scale(К(-var36, var36))));
                     }

                     Vec3 var39 = var23.scale(-0.012 * (double)var2 * К(0.6, 1.1))
                        .add(var25.scale(К(-1.0, 1.0) * 0.008 * (double)var1))
                        .add(var26.scale(К(-1.0, 1.0) * 0.008 * (double)var1));
                     this.Ч(
                        var38,
                        var39,
                        var32,
                        var4 * (0.7F + (float)var34 * 0.35F),
                        var5 * (0.18F + (float)var34 * 0.12F),
                        0.96F,
                        ParticlesModule.MotionStyle.COMET,
                        (float)К(4.0, 10.0)
                     );
                  }

                  int var43 = Mth.clamp((int)(2.0 + var27 * (double)var3), 2, 4);

                  for (int var44 = 0; var44 < var43 && this.щЗ(); var44++) {
                     double var35 = var43 == 1 ? 0.5 : (double)var44 / (double)(var43 - 1);
                     double var37 = (double)var29 + var35 * 1.1;
                     Vec3 var49 = var25.scale(Math.cos(var37) * (double)var30).add(var26.scale(Math.sin(var37) * (double)var30));
                     Vec3 var40 = var21.lerp(var22, var35).add(var49);
                     Vec3 var41 = var25.scale(-Math.sin(var37)).add(var26.scale(Math.cos(var37)));
                     Vec3 var42 = var23.scale(-0.012 * (double)var2).add(var41.scale(0.03 * (double)var2)).add(var49.normalize().scale(0.006 * (double)var1));
                     this.Ч(var40, var42, var6, var4 * 0.55F, var5 * 0.28F, 0.975F, ParticlesModule.MotionStyle.SWIRL, (float)К(8.0, 14.0));
                  }

                  int var45 = Mth.clamp((int)((1.0 + var27 * 1.5) * (double)var3), 1, 3);

                  for (int var46 = 0; var46 < var45 && this.щЗ(); var46++) {
                     double var47 = К(0.0, Math.PI * 2);
                     Vec3 var48 = var25.scale(Math.cos(var47)).add(var26.scale(Math.sin(var47)));
                     Vec3 var50 = var22.add(var48.scale(К(0.01, 0.06 * (double)var1)));
                     Vec3 var51 = var48.scale(К(0.02, 0.07) * (double)var1 * (double)var2)
                        .add(var23.scale(К(-0.02, 0.03) * (double)var2))
                        .add(0.0, К(0.008, 0.035) * (double)var2, 0.0);
                     this.Ч(
                        var50,
                        var51,
                        var32,
                        var4 * (float)К(0.3, 0.48),
                        var5 * (float)К(0.1, 0.2),
                        0.95F,
                        ParticlesModule.MotionStyle.SPARK,
                        (float)К(12.0, 22.0)
                     );
                  }
               }
            }
         }
      }
   }

   @Override
   public void onEnable() {
      CustomParticleTextures.й(false, this::пЩ);
   }

   private void ъ(PacketReceiveEvent var1) {
      if (MC.level != null && var1.getPacket() instanceof ClientboundEntityEventPacket var2) {
         Entity var7 = var2.getEntity(MC.level);
         if (var7 != null) {
            if (var2.getEventId() == 35) {
               boolean var5 = this.щх() ? this.spawnConditionsSetting.isSelected(Е0Й) : this.triggersSetting.isSelected(Е0Ф);
               if (this.onKillOrTotemSetting.getValue() && var7 instanceof LivingEntity var6) {
                  MC.execute(() -> this.щ(var6, true));
               } else if (var5) {
                  MC.execute(() -> this.ц.add(new ParticlesModule.EntityEmitter(var7)));
               }
            } else if (var2.getEventId() == 3 && this.onKillOrTotemSetting.getValue() && var7 instanceof LivingEntity var4) {
               MC.execute(() -> this.method_33(var4));
            }
         }
      }
   }

   private static final class EntityEmitter {
      private final Entity с;
      private int Пъ;
      private static final float иЪ = 20.0F;

      private float О_() {
         return (float)this.Пъ / 20.0F;
      }

      private boolean гд() {
         return this.Пъ < 20 && this.с != null && !this.с.isRemoved();
      }

      private EntityEmitter(Entity var1) {
         this.с = var1;
      }
   }

   private static enum MotionStyle {
      NORMAL,
      COMET,
      SWIRL,
      SPARK,
      ZENITH,
      ZENITH_FLOAT,
      MODEL;
   }

   private static final class Particle {
      private double ЩВ;
      private double ЩЬ;
      private double ЩУ;
      private double Щб;
      private double ЩС;
      private double Щд;
      private double ЩИ;
      private double Щ9;
      private double Щк;
      private double Щ3;
      private double Щ衣;
      private double ЩХ;
      private float Дл;
      private float ДД;
      private int лЛ;
      private int лO;
      private List<ParticlesModule.Particle> ЗН;
      private float ДШ = Float.NaN;
      private float ДР = 1.0F;
      private float Дз;
      private final double Щ1;
      private final double Щн;
      private final double Щ_;
      private final int лТ;
      private final float Др;
      private final float ДГ;
      private final long ас = System.currentTimeMillis();
      private final long ах;
      private final float Дт;
      private final ResourceLocation С;
      private final ParticlesModule.MotionStyle З;
      private final float ДА;
      private final boolean с_;
      private final String фШ;
      private final float Дг = ThreadLocalRandom.current().nextFloat() * (float) (Math.PI * 2);
      private float ДЖ = ThreadLocalRandom.current().nextFloat() * 360.0F;
      private double Щ0;
      private float ДЭ = 1.95F;
      private boolean с0;
      private static final float НТТ = (float) (Math.PI * 2);
      private static final float НТЧ = 360.0F;
      private static final float НТв = 1.95F;
      private static final float НТж = 0.9F;
      private static final float НТщ = 0.1F;
      private static final double НТ7 = 0.004;
      private static final double НТl = 0.2;
      private static final double НТо = 0.2;
      private static final double НТЪ = 0.2;
      private static final double НТй = 0.012;
      private static final double НТЯ = 0.28;
      private static final double НТЦ = 0.035;
      private static final double НТ4 = 0.88;
      private static final double НТя = 0.88;
      private static final float НТ5 = 0.012F;
      private static final double НТэ = 1.7;
      private static final double НТ2 = 0.0011;
      private static final double НТ6 = 1.9;
      private static final double НТ8 = 0.0011;
      private static final double НТю = 0.0012;
      private static final double НТм = 0.14;
      private static final double НТь = 0.0018;
      private static final double НТи = 0.02;
      private static final double НТе = 9.0E-4;
      private static final double НТМ = 0.02;
      private static final double НТч = 9.0E-4;
      private static final double НТп = 0.0065;
      private static final double НТЫ = 0.15;
      private static final double НТ诶 = 0.15;
      private static final double НТБ = 0.15;
      private static final double НТ西 = 0.02;
      private static final double НТК = 0.22;
      private static final double НТ弟 = 0.04;
      private static final double НТО = 0.75;
      private static final double НТВ = 0.75;
      private static final double НТЬ = 0.008;
      private static final double НТУ = 0.04;
      private static final double НТб = 0.25;
      private static final double НТС = 0.08;
      private static final double НТд = 0.5;
      private static final double НТИ = 1.0E-7;
      private static final double НТ9 = 1.0E-7;
      private static final double НТк = 1.0E-7;
      private static final double НТ3 = 0.01;
      private static final double НТ衣 = 0.2;
      private static final float НТХ = 0.9F;
      private static final double НТ1 = 0.055;
      private static final double НТн = 0.7;
      private static final double НТ_ = 0.7;
      private static final float НТ0 = 0.9F;
      private static final float НТу = 0.9F;
      private static final float НТI = 0.9F;
      private static final String НТы = new String("Растворение");
      private static final String НТш = new String("Взрыв");
      private static final String НТц = new String("Душа");
      private static final String НЧЕ = new String("Пепел");
      private static final double НЧЗ = 0.9;
      private static final double НЧН = 3.0;
      private static final double НЧЩ = 12.0;
      private static final double НЧа = 0.12;
      private static final double НЧс = 0.25;
      private static final double НЧх = 0.4;
      private static final double НЧ必 = 0.25;
      private static final double НЧП = 0.6;
      private static final double НЧф = 1000.0;
      private static final double НЧл = 2.8;
      private static final double НЧД = 2.8;
      private static final double НЧШ = 1.4;
      private static final double НЧР = 4.9;
      private static final double НЧз = 2.8;
      private static final double НЧр = 6.5;
      private static final double НЧГ = 0.3;
      private static final double НЧт = 0.6;
      private static final double НЧА = 2.4;
      private static final double НЧг = 0.6;
      private static final double НЧЖ = 4.9;
      private static final double НЧЭ = 0.3;
      private static final double НЧЙ = 0.6;
      private static final double НЧФ = 0.3;
      private static final double НЧЮ = 0.18;
      private static final float НЧъ = 450.0F;
      private static final float НЧЛ = 50.0F;
      private static final float НЧO = 3.0F;
      private static final double НЧТ = 0.0014;
      private static final float НЧЧ = 0.85F;
      private static final float НЧв = 0.25F;
      private static final double НЧж = Math.PI;
      private static final float НЧщ = 0.9F;
      private static final float НЧ7 = 0.15F;
      private static final double НЧl = 0.02;
      private static final float НЧо = 1.05F;
      private static final float НЧЪ = 0.45F;
      private static final float НЧй = 0.95F;
      private static final float НЧЯ = 0.25F;
      private static final float НЧЦ = 1.25F;
      private static final float НЧ4 = 1.15F;
      private static final float НЧя = 1.1F;
      private static final float НЧ5 = 55.0F;
      private static final float НЧэ = 150.0F;
      private static final float НЧ2 = 180.0F;
      private static final float НЧ6 = 250.0F;
      private static final float НЧ8 = 0.82F;
      private static final float НЧю = 0.18F;
      private static final double НЧм = 0.05;
      private static final long НЧь = 250L;
      private static final float НЧи = 0.5F;
      private static final float НЧе = -2.0F;
      private static final double НЧМ = 2.0;
      private static final float НЧч = 0.5F;

      private void чЦ() {
         this.Щ9 -= 0.004;
         this.ЩВ = this.ЩВ + this.ЩИ;
         this.ЩЬ = this.ЩЬ + this.Щ9;
         this.ЩУ = this.ЩУ + this.Щк;
         if (this.Щ9 <= 0.0 && this.ъ(this.ЩВ, this.ЩЬ - (double)this.Др * 0.2, this.ЩУ)) {
            double var1 = Math.abs(this.Щ9);
            this.ЩЬ = Math.floor(this.ЩЬ - (double)this.Др * 0.2) + 1.0 + (double)this.Др * 0.2;
            this.Щ9 = var1 > 0.012 ? Math.min(var1 * 0.28, 0.035) : 0.0;
            this.ЩИ *= 0.88;
            this.Щк *= 0.88;
         }

         this.ЩИ = this.ЩИ * (double)this.Дт;
         this.Щ9 = this.Щ9 * (double)this.Дт;
         this.Щк = this.Щк * (double)this.Дт;
         this.ДЖ = this.ДЖ + this.ДА;
      }

      private boolean ч(long var1) {
         return this.З == ParticlesModule.MotionStyle.MODEL ? this.у(var1) >= 1.0F : var1 - this.ас > this.ах + 250L;
      }

      private float Н(long var1) {
         float var3 = Math.min(450.0F, Math.max(0.0F, (float)this.ах - 50.0F));
         float var4 = Math.max(1.0F, (float)this.ах - var3);
         return Mth.clamp(((float)(var1 - this.ас) - var3) / var4, 0.0F, 1.0F);
      }

      private float Ы(long var1) {
         if (this.З == ParticlesModule.MotionStyle.MODEL) {
            return (1.0F - цЛ(this.у(var1))) * this.ДГ;
         } else {
            long var3 = var1 - this.ас;
            float var5 = this.З != ParticlesModule.MotionStyle.COMET && this.З != ParticlesModule.MotionStyle.SPARK ? 150.0F : 55.0F;
            float var6 = this.З == ParticlesModule.MotionStyle.SPARK ? 180.0F : 250.0F;
            float var7 = this.ц5(Mth.clamp((float)var3 / var5, 0.0F, 1.0F));
            float var8 = 1.0F - this.ц5(Mth.clamp((float)(var3 - this.ах) / var6, 0.0F, 1.0F));
            float var9 = this.З == ParticlesModule.MotionStyle.SPARK
               ? 0.82F + 0.18F * (float)Math.sin((double)(var1 - this.ас) * 0.05 + (double)this.Дг)
               : 1.0F;
            return var7 * var8 * var9;
         }
      }

      private void Сг() {
         if (!this.с0 && MinecraftAccess.MC.level != null) {
            this.Щ9 -= 0.008;
            double var1 = Math.max(0.04, (double)this.Др * 0.25);
            double var3 = Math.max(0.08, (double)this.Др * 0.5);
            AABB var5 = new AABB(this.ЩВ - var1, this.ЩЬ, this.ЩУ - var1, this.ЩВ + var1, this.ЩЬ + var3, this.ЩУ + var1);
            Vec3 var6 = new Vec3(this.ЩИ, this.Щ9, this.Щк);
            Vec3 var7 = Entity.collideBoundingBox((Entity)null, var6, var5, MinecraftAccess.MC.level, List.of());
            this.ЩВ = this.ЩВ + var7.x;
            this.ЩЬ = this.ЩЬ + var7.y;
            this.ЩУ = this.ЩУ + var7.z;
            this.Щ0 = Math.max(this.Щ0, this.ЩЬ);
            boolean var8 = Math.abs(var6.y - var7.y) > 1.0E-7;
            boolean var9 = Math.abs(var6.x - var7.x) > 1.0E-7;
            boolean var10 = Math.abs(var6.z - var7.z) > 1.0E-7;
            if (var8) {
               if (var6.y < 0.0) {
                  double var11 = Math.sqrt(Math.max(this.Щ0 - this.ЩЬ, 0.01)) * 0.2 * (double)this.ДЭ;
                  this.ДЭ *= 0.9F;
                  if (!(var11 > 0.055)) {
                     this.ЩИ = 0.0;
                     this.Щ9 = 0.0;
                     this.Щк = 0.0;
                     this.с0 = true;
                     this.ДЖ = this.ДЖ + this.ДА;
                     return;
                  }

                  this.Щ9 = var11;
                  this.ЩИ *= 0.7;
                  this.Щк *= 0.7;
               } else {
                  this.Щ9 = -Math.abs(var6.y) * (double)this.ДЭ;
                  this.ДЭ *= 0.9F;
               }
            }

            if (var9) {
               this.ЩИ = -var6.x * (double)this.ДЭ;
               this.ДЭ *= 0.9F;
            }

            if (var10) {
               this.Щк = -var6.z * (double)this.ДЭ;
               this.ДЭ *= 0.9F;
            }

            this.ЩИ = this.ЩИ * (double)this.Дт;
            this.Щ9 = this.Щ9 * (double)this.Дт;
            this.Щк = this.Щк * (double)this.Дт;
            this.ДЖ = this.ДЖ + this.ДА;
         } else {
            this.ДЖ = this.ДЖ + this.ДА;
         }
      }

      private boolean ъ(double var1, double var3, double var5) {
         if (MinecraftAccess.MC.level == null) {
            return false;
         } else {
            BlockPos var7 = BlockPos.containing(var1, var3, var5);
            return MinecraftAccess.MC.level.getBlockState(var7).isCollisionShapeFullBlock(MinecraftAccess.MC.level, var7);
         }
      }

      private float ц5(float var1) {
         return var1 < 0.5F ? 2.0F * var1 * var1 : 1.0F - (float)Math.pow((double)(-2.0F * var1 + 2.0F), 2.0) * 0.5F;
      }

      private void СЮ() {
         this.Щ9 -= 0.0014;
         this.ЩВ = this.ЩВ + this.ЩИ;
         this.ЩЬ = this.ЩЬ + this.Щ9;
         this.ЩУ = this.ЩУ + this.Щк;
         this.ЩИ = this.ЩИ * (double)this.Дт;
         this.Щ9 = this.Щ9 * (double)this.Дт;
         this.Щк = this.Щк * (double)this.Дт;
         this.ДЖ = this.ДЖ + this.ДА;
      }

      private void чО() {
         float var1 = (float)(System.currentTimeMillis() - this.ас) * 0.012F + this.Дг;
         this.ЩИ = this.ЩИ + Math.sin((double)var1 * 1.7) * 0.0011;
         this.Щк = this.Щк + Math.cos((double)var1 * 1.9) * 0.0011;
         this.Щ9 -= 0.0012;
         this.ЩВ = this.ЩВ + this.ЩИ;
         this.ЩЬ = this.ЩЬ + this.Щ9;
         this.ЩУ = this.ЩУ + this.Щк;
         this.ЩИ = this.ЩИ * (double)this.Дт;
         this.Щ9 = this.Щ9 * (double)this.Дт;
         this.Щк = this.Щк * (double)this.Дт;
         this.ДЖ = this.ДЖ + this.ДА;
      }

      private void Сц() {
         this.Щ9 -= 0.0065;
         this.ЩВ = this.ЩВ + this.ЩИ;
         this.ЩЬ = this.ЩЬ + this.Щ9;
         this.ЩУ = this.ЩУ + this.Щк;
         if (this.Щ9 <= 0.0 && this.ъ(this.ЩВ, this.ЩЬ - (double)this.Др * 0.15, this.ЩУ)) {
            double var1 = Math.abs(this.Щ9);
            this.ЩЬ = Math.floor(this.ЩЬ - (double)this.Др * 0.15) + 1.0 + (double)this.Др * 0.15;
            this.Щ9 = var1 > 0.02 ? Math.min(var1 * 0.22, 0.04) : 0.0;
            this.ЩИ *= 0.75;
            this.Щк *= 0.75;
         }

         this.ЩИ = this.ЩИ * (double)this.Дт;
         this.Щ9 = this.Щ9 * (double)this.Дт;
         this.Щк = this.Щк * (double)this.Дт;
         this.ДЖ = this.ДЖ + this.ДА;
      }

      private float г(float var1, long var2) {
         return switch (this.З) {
            case COMET -> 0.85F + 0.25F * (float)Math.sin((double)var1 * Math.PI);
            case SWIRL -> 0.9F + 0.15F * (float)Math.sin((double)(var2 - this.ас) * 0.02 + (double)this.Дг);
            case SPARK -> 1.05F - 0.45F * var1;
            case ZENITH -> 1.0F;
            case ZENITH_FLOAT -> 1.0F;
            case MODEL -> 0.95F + this.у(var2) * 0.25F;
            default -> 1.0F;
         };
      }

      private void чШ() {
         this.Щб = this.ЩВ;
         this.ЩС = this.ЩЬ;
         this.Щд = this.ЩУ;
         switch (this.З) {
            case COMET:
               this.чО();
               break;
            case SWIRL:
               this.чм();
               break;
            case SPARK:
               this.Сц();
               break;
            case ZENITH:
               this.Сг();
               break;
            case ZENITH_FLOAT:
               this.СЮ();
               break;
            case MODEL:
               this.СИ();
               break;
            default:
               this.чЦ();
         }
      }

      private float у(long var1) {
         return Mth.clamp((float)(var1 - this.ас) / (float)Math.max(1L, this.ах), 0.0F, 1.0F);
      }

      private void чм() {
         double var1 = 0.14 * (double)Math.signum(this.ДА == 0.0F ? 1.0F : this.ДА);
         double var3 = Math.cos(var1);
         double var5 = Math.sin(var1);
         double var7 = this.ЩИ * var3 - this.Щк * var5;
         double var9 = this.ЩИ * var5 + this.Щк * var3;
         this.ЩИ = var7;
         this.Щк = var9;
         this.Щ9 -= 0.0018;
         this.ЩИ = this.ЩИ + Math.cos((double)this.Дг + (double)this.ДЖ * 0.02) * 9.0E-4;
         this.Щк = this.Щк + Math.sin((double)this.Дг + (double)this.ДЖ * 0.02) * 9.0E-4;
         this.ЩВ = this.ЩВ + this.ЩИ;
         this.ЩЬ = this.ЩЬ + this.Щ9;
         this.ЩУ = this.ЩУ + this.Щк;
         this.ЩИ = this.ЩИ * (double)this.Дт;
         this.Щ9 = this.Щ9 * (double)this.Дт;
         this.Щк = this.Щк * (double)this.Дт;
         this.ДЖ = this.ДЖ + this.ДА;
      }

      private Particle(
         Vec3 var1,
         Vec3 var2,
         int var3,
         float var4,
         long var5,
         float var7,
         ResourceLocation var8,
         ParticlesModule.MotionStyle var9,
         float var10,
         boolean var11,
         String var12
      ) {
         this.Щ1 = this.ЩВ = this.Щб = var1.x;
         this.Щн = this.ЩЬ = this.ЩС = var1.y;
         this.Щ_ = this.ЩУ = this.Щд = var1.z;
         this.ЩИ = var2.x;
         this.Щ9 = var2.y;
         this.Щк = var2.z;
         this.лТ = var3;
         this.Др = var4;
         this.ДГ = var9 == ParticlesModule.MotionStyle.MODEL ? 0.9F + ThreadLocalRandom.current().nextFloat() * 0.1F : 1.0F;
         this.ах = var5;
         this.Дт = var7;
         this.С = var8;
         this.З = var9;
         this.ДА = var10;
         this.с_ = var11;
         this.фШ = var12;
         this.Щ0 = this.ЩЬ;
         if (var9 == ParticlesModule.MotionStyle.MODEL) {
            this.ДЖ = 0.0F;
         }
      }

      private void method_31(long var1) {
         float var3 = this.Н(var1);
         float var4 = цЛ(var3);
         String var5 = this.фШ;
         switch (var5) {
            case "Растворение":
               double var13 = (double)(var3 * var3) * 0.9;
               double var14 = Math.sin((double)var3 * 3.0 + (double)this.Дг * 12.0) * 0.12 * (double)var3;
               this.ЩВ = this.Щ1 + this.ЩИ * (double)var4 * 0.25 + var14;
               this.ЩЬ = this.Щн + var13 + (double)var3 * 0.4;
               this.ЩУ = this.Щ_ + this.Щк * (double)var4 * 0.25 + var14 * 0.6;
               break;
            case "Взрыв":
               double var12 = (double)(var3 * (float)this.ах) / 1000.0;
               this.ЩВ = this.Щ1 + this.ЩИ * var12 * 2.8;
               this.ЩЬ = Math.max(this.Щн, this.Щн + (this.Щ9 * 2.8 + 1.4) * var12 - 4.9 * var12 * var12);
               this.ЩУ = this.Щ_ + this.Щк * var12 * 2.8;
               break;
            case "Душа":
               double var11 = (double)var3 * 6.5 + (double)this.Дг;
               double var9 = 0.3 * (1.0 - (double)var3 * 0.6);
               this.ЩВ = this.Щ1 * (1.0 - (double)var4) + Math.cos(var11) * var9 * (double)var4;
               this.ЩЬ = this.Щн + (double)var4 * 2.4;
               this.ЩУ = this.Щ_ * (1.0 - (double)var4) + Math.sin(var11) * var9 * (double)var4;
               break;
            case "Пепел":
               double var7 = Math.min(0.6, 4.9 * (double)var3 * (double)var3);
               this.ЩВ = this.Щ1 + this.ЩИ * (double)var3 * 0.3;
               this.ЩЬ = Math.max(this.Щн - var7, this.Щн - 0.6);
               this.ЩУ = this.Щ_ + this.Щк * (double)var3 * 0.3;
               break;
            default:
               this.ЩВ = this.Щ1 + this.ЩИ * (double)var4;
               this.ЩЬ = this.Щн + this.Щ9 * (double)var4 - 0.18 * (double)var3 * (double)var3;
               this.ЩУ = this.Щ_ + this.Щк * (double)var4;
         }
      }

      private float Из() {
         return switch (this.З) {
            case COMET -> 1.25F;
            case SWIRL -> 1.15F;
            case SPARK -> 1.1F;
            case ZENITH -> 1.0F;
            case ZENITH_FLOAT -> 1.0F;
            case MODEL -> 1.0F;
            default -> 1.0F;
         };
      }

      private double о(Vec3 var1) {
         double var2 = this.ЩВ - var1.x;
         double var4 = this.ЩЬ - var1.y;
         double var6 = this.ЩУ - var1.z;
         return var2 * var2 + var4 * var4 + var6 * var6;
      }

      private void СИ() {
         this.method_31(System.currentTimeMillis());
      }

      private static float цЛ(float var0) {
         return var0 * var0 * (3.0F - 2.0F * var0);
      }
   }

   private static enum Shape {
      CROWN("crown.png"),
      CUBE_BLAST("cubeblast1.png"),
      DOLLAR("dollar.png"),
      HEART("heart.png"),
      LIGHTNING("lightning.png"),
      LINE("line.png"),
      RHOMBUS("rhombus.png"),
      SNOWFLAKE("snowflake.png"),
      STAR("star.png"),
      STAR_ALT("star1.png"),
      TRIANGLE("triangle.png"),
      GLOW("glow.png"),
      ORB("dashbloomsample.png");

      private static final ParticlesModule.Shape[] З = new ParticlesModule.Shape[]{
         CROWN, CUBE_BLAST, DOLLAR, HEART, LIGHTNING, LINE, RHOMBUS, SNOWFLAKE, STAR, STAR_ALT, TRIANGLE
      };
      private static final ResourceLocation с = ResourceLocation.fromNamespaceAndPath("dimasik", "textures/world/dashbloomsample.png");
      private final ResourceLocation х;

      private Shape(String var3) {
         this.х = ResourceLocation.fromNamespaceAndPath("dimasik", "textures/world/" + var3);
      }
   }

   private static final class TargetState {
      private LivingEntity 必;
      private long ЗК = System.currentTimeMillis();
      private long З弟 = 2500L;
      private boolean Нч;
      private boolean Нп;
      private static final long ЕГI = 2500L;
      private static final long ЕГы = 2500L;

      private void Лц() {
         this.Нч = true;
         this.ЗК = System.currentTimeMillis();
      }

      private TargetState(LivingEntity var1) {
         this.必 = var1;
      }

      private boolean оы() {
         return this.必 != null && System.currentTimeMillis() - this.ЗК < this.З弟;
      }

      private void Л(LivingEntity var1) {
         this.必 = var1;
         this.ЗК = System.currentTimeMillis();
         this.З弟 = 2500L;
      }
   }
}
