package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.IndexType;
import sg.ec.compat.PrimitiveTopology;
import com.mojang.blaze3d.ProjectionType;
import sg.ec.compat.GpuBuffer;
import sg.ec.compat.GpuBufferSlice;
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
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.math.Axis;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import sg.mx.RenderPipelinesAccessor;

public final class TargetHighlightRenderer implements MinecraftAccess {
   private static final String Нп6 = new String("Тип 1");
   private static final String Нп8 = new String("Тип 1");
   private static final String Нпю = new String("Тип 1");
   private static final String Нпм = new String("Тип 1");
   private static final String Нпь = new String("Тип 2");
   private static final String НпБ = new String("InSampler");
   private static final String Нп西 = new String("Призраки");
   private static final String НпК = new String("Кристалики");
   private static final String Нп弟 = new String("Молнии");
   private static final String НпО = new String("Клинки");
   private static final String НпУ = new String("Кольцо");
   private static final String Нпб = new String("Тип 3");
   private static final String НпС = new String("Куб");
   private static final String Нп9 = new String("Молнии");
   private static final String Нпк = new String("Тип 3");
   private static final String Нп3 = new String("Скан");
   private static final String Нп衣 = new String("Клинки");
   private static final String Нп0 = new String("Кристалики");
   private static final String Нпу = new String("Тип 4");
   private static final String НЫН = new String("Клинки");
   private static final String НЫс = new String("Призраки");
   private static final String НЫх = new String("Кристалики");
   private static final String НЫ必 = new String("Молнии");
   private static final String НЫП = new String("Клинки");
   private static final String НЫф = new String("Кольцо");
   private static final String НЫл = new String("Обруч");
   private static final String НЫД = new String("Призраки");
   private static final String НЫШ = new String("Кристалики");
   private static final String НЫР = new String("Ромбики");
   private static final String НЫз = new String("Молнии");
   private static final String НЫр = new String("Куб");
   private static final float аб = 0.82F;
   private static final float аС = 0.0F;
   private static LivingEntity field_41f__LivingEntity_2zo57r;
   private static float ад;
   private static float аИ;
   private static long field_417_41e__long;
   private static final String НЫГ = new String("Квадрат");
   private static final String НЫт = new String("Скан");
   private static final String НЫА = new String("Клинки");
   private static final String НЫг = new String("Треугольник");
   private static final String НЫЖ = new String("Пентограмма");
   private static final String НЫЭ = new String("Тип 3");
   private static float а9;
   private static float ак;
   private static final String НЫЙ = new String("Тип 2");
   private static final String НЫЮ = new String("Тип 2");
   private static final String НЫъ = new String("Тип 3");
   private static final String НЫЛ = new String("Тип 4");
   private static long field_417_412__long;
   private static TextureTarget field_4f__TextureTarget_1m9mgy2;
   private static final String НЫO = new String("Тип 5");
   private static final String НЫТ = new String("Тип 6");
   private static double Зь;
   private static final String НЫЧ = new String("Тип 7");
   private static float а3;
   private static final String НЫв = new String("Тип 8");
   private static long Зб;
   private static final String НЫж = new String("Тип 9");
   private static final String НЫl = new String("Тип 2");
   private static final String НЫо = new String("Тип 3");
   private static final String НЫЪ = new String("Тип 4");
   private static final String НЫй = new String("Тип 3");
   private static final String НЫЯ = new String("Тип 1");
   private static final String НЫЦ = new String("Тип 3");
   private static final int field_430_44b__int = 0;
   private static final int field_430_448__int = 0;
   private static final float аХ = 0.0F;
   private static final double Зи = 0.0;
   private static final double Зе = 0.0;
   private static final float а1 = 0.0F;
   private static final double ЗМ = 0.0;
   private static final double Зч = 0.0;
   private static final float ан = 0.0F;
   private static final double Зп = 0.0;
   private static final float field_430_5f__float = 0.0F;
   private static final float field_430_30__float = 0.0F;
   private static final float field_430_443__float = 0.0F;
   private static final int field_430_446__int = 0;
   private static final double ЗЫ = 0.0;
   private static final String НЫ4 = new String("Never");
   private static float field_430_44b__float;
   private static double З诶;
   private static boolean Н诶;
   private static final String НЫя = new String("Auto");
   private static final String НЫ5 = new String("Клинки");
   private static final String НЫэ = new String("Молнии");
   private static final String НЫ2 = new String("Кристалики");
   private static long ЗС;
   private static float field_430_448__float;
   private static float field_430_446__float;
   private static final String Н西а = new String("target-esp-cube-core");
   private static boolean Н西;
   private static final String НЬЖ = new String("InSampler");
   private static boolean НК;
   private static final String НЬЭ = new String("target-esp-lightning-glow-mask");
   private static final String НЬБ = new String("Тип 2");
   private static final String Н98 = new String("Sampler0");
   private static float field_441_415__float;
   private static long Зд;
   private static final String Н9ю = new String("targetEspMask");
   private static final String Н9м = new String("targetEspMaskVertices");
   private static final String Н9ь = new String("targetEspColor");
   private static final String Н9и = new String("targetEspColorVertices");
   private static long ЗИ;
   private static final String Н9е = new String("targetEsp");
   private static final int field_441_430__int = 0;
   private static final long З9 = 0L;
   private static final int field_441_441__int = 0;
   private static final int field_441_445__int = 0;
   private static final long Зк = 0L;
   private static final String Н9М = new String("targetEspVertices");
   private static long З3;
   private static final int с必 = 0;
   private static final int сП = 0;
   private static final long З衣 = 0L;
   private static final int сф = 0;
   private static final String Н9п = new String("targetEspTriangleLines");
   private static long ЗХ;
   private static final String Н9Ы = new String("targetEspTriangleLines");
   private static float field_441_417__float;
   private static TextureTarget field_422__TextureTarget_1m9mgy2;
   private static boolean НО;
   private static final String Н9诶 = new String("targetEspLightningCore");
   private static boolean НВ;
   private static final String Н9Б = new String("targetEspCubeComposite");
   private static boolean НУ;
   private static final String Н9西 = new String("dimasik");
   private static final String Н9К = new String("icons/world_render/target.png");
   private static float field_441_430__float;
   private static boolean Нб;
   private static boolean НС;
   private static double ЗБ;
   private static double З西;
   private static double ЗК;
   private static double З弟;
   private static double field_417_41e__double;
   private static double field_417_412__double;
   private static boolean Нд;
   private static WorldRenderEvent field_417__WorldRenderEvent_1ps3pym;
   private static LivingEntity ф;
   private static String Щ诶;
   private static int сШ;
   private static int сР;
   private static GpuBufferSlice field_417__GpuBufferSlice_1aasmwd;
   private static ProjectionType field_417__ProjectionType_1ohqmz8;
   private static final String Н9弟 = new String("dimasik");
   private static final String Н9О = new String("icons/world_render/target1.png");
   private static final String Н9В = new String("dimasik");
   private static final String Н9Ь = new String("icons/world_render/firepart2.png");
   private static final String Н9У = new String("dimasik");
   private static final String Н9б = new String("textures/targetesp/zenith_ghost.png");
   private static float field_441_445__float;
   private static long З1;
   private static final String Н9С = new String("dimasik");
   private static int сГ;
   private static final float Нпэ = 0.1F;
   private static final float Нп2 = 5.0F;
   private static final String Н9д = new String("icons/world_render/bloom.png");
   private static final String Н9И = new String("dimasik");
   private static final String Н99 = new String("images/particles/bloom.png");
   private static final String Н9к = new String("dimasik");
   private static final String Н93 = new String("images/particles/bloom.png");
   private static final int Нпи = Integer.MIN_VALUE;
   private static final int Нпе = Integer.MIN_VALUE;
   private static final int НпМ = Integer.MIN_VALUE;
   private static final int Нпч = Integer.MIN_VALUE;
   private static final float Нпп = 0.01F;
   private static final float НпЫ = 0.01F;
   private static final float Нп诶 = 5.5F;
   private static final String Н9衣 = new String("dimasik");
   private static final String Н9Х = new String("images/targetesp/glow.png");
   private static final String Н91 = new String("dimasik");
   private static final String Н9н = new String("images/targetesp/first_ghost.png");
   private static final String Н9_ = new String("dimasik");
   private static final float НпВ = 0.1F;
   private static final float НпЬ = 1000.0F;
   private static final String Н90 = new String("textures/targetesp/lightning_arc.png");
   private static final String Н9у = new String("dimasik/target_esp");
   private static final String Н9I = new String("dead_chams");
   private static final float Нпд = 1.05F;
   private static final float НпИ = 0.3F;
   private static final String Н9ы = new String("dead_chams");
   private static final String Н9ш = new String("Sampler0");
   private static final String Н9ц = new String("dimasik/target_esp_ghost_no_depth");
   private static final String НкЕ = new String("zenith_target_esp");
   private static final int НпХ = Integer.MIN_VALUE;
   private static final int Нп1 = Integer.MIN_VALUE;
   private static final int Нпн = Integer.MIN_VALUE;
   private static final int Нп_ = Integer.MIN_VALUE;
   private static final String НкЗ = new String("zenith_target_esp");
   private static final String НкН = new String("Sampler0");
   private static final float НпI = 1000.0F;
   private static final float Нпы = 0.15F;
   private static final double Нпш = Math.PI;
   private static final double Нпц = 2.0;
   private static final float НЫЕ = 0.001F;
   private static final float НЫЗ = 0.01F;
   private static final String НкЩ = new String("dimasik/target_esp_ghost_depth");
   private static final int НЫЩ = -65536;
   private static final int НЫа = -65536;
   private static final String Нка = new String("zenith_target_esp");
   private static final String Нкс = new String("zenith_target_esp");
   private static final String Нкх = new String("Sampler0");
   private static final String Нк必 = new String("dimasik/target_esp_crystal_color");
   private static final String НкП = new String("target_esp_crystal");
   private static final String Нкф = new String("target_esp_crystal");
   private static final String Нкл = new String("dimasik/target_esp_crystal_color_no_depth");
   private static final String НкД = new String("target_esp_crystal");
   private static final String НкШ = new String("target_esp_crystal");
   private static final String НкР = new String("dimasik/target_esp_crystal_glow_depth");
   private static final String Нкз = new String("dead_chams");
   private static final String Нкр = new String("dead_chams");
   private static final String НкГ = new String("Sampler0");
   private static final String Нкт = new String("dimasik/target_esp_orbit_crystal_depth");
   private static final String НкА = new String("target_esp_crystal");
   private static final String Нкг = new String("target_esp_crystal");
   private static final String НкЖ = new String("dimasik/target_esp_orbit_crystal_no_depth");
   private static final String НкЭ = new String("target_esp_crystal");
   private static final int НЫФ = Integer.MIN_VALUE;
   private static final String НкЙ = new String("target_esp_crystal");
   private static final String НкФ = new String("dimasik/target_esp_orbit_glow_depth");
   private static final String НкЮ = new String("target_esp_orbit_glow");
   private static final String Нкъ = new String("target_esp_orbit_glow");
   private static final String НкЛ = new String("Sampler0");
   private static final String НкO = new String("dimasik/target_esp_orbit_glow_no_depth");
   private static final String НкТ = new String("target_esp_orbit_glow");
   private static final String НкЧ = new String("target_esp_orbit_glow");
   private static final int НЫщ = Integer.MIN_VALUE;
   private static final int НЫ7 = Integer.MIN_VALUE;
   private static final String Нкв = new String("Sampler0");
   private static final String Нкж = new String("dimasik/target_esp_ring");
   private static final String Нкщ = new String("target_esp_ring");
   private static final String Нк7 = new String("target_esp_ring");
   private static final String Нкl = new String("dimasik/target_esp_hoop");
   private static final String Нко = new String("target_esp_ring");
   private static final String НкЪ = new String("target_esp_ring");
   private static final String Нкй = new String("dimasik/target_esp_ring_wave");
   private static final String НкЯ = new String("target_esp_cube");
   private static final String НкЦ = new String("target_esp_cube");
   private static final String Нк4 = new String("dimasik/target_esp_cube");
   private static final long НЫ6 = 360000L;
   private static final float НЫ8 = 11.5F;
   private static final float НЫю = 0.001F;
   private static final float НЫм = 1.18F;
   private static final float НЫь = 0.18F;
   private static final double НЫи = 0.035;
   private static final double НЫе = 1.7;
   private static final double НЫМ = 2.41;
   private static final float НЫч = 0.68F;
   private static final float НЫп = 0.3F;
   private static final float НЫЫ = 0.36F;
   private static final float НЫ诶 = 0.28F;
   private static final float НЫБ = 0.42F;
   private static final double НЫ西 = 0.035;
   private static final double НЫК = 1.7;
   private static final double НЫ弟 = 2.41;
   private static final float НЫО = 1.15F;
   private static final float НЫВ = -0.9F;
   private static final float НЫЬ = 37.7F;
   private static final float НЫУ = 91.345F;
   private static final float НЫб = 12.17F;
   private static final float НЫС = 43758.547F;
   private static final float НЫд = 0.075F;
   private static final float НЫИ = 0.115F;
   private static final float НЫ9 = 0.03F;
   private static final float НЫк = 0.8F;
   private static final float НЫ3 = 1.73F;
   private static final float НЫ衣 = 0.06F;
   private static final float НЫХ = 255.0F;
   private static final float НЫ1 = 155.0F;
   private static final float НЫн = 0.7F;
   private static final float НЫ_ = 1.08F;
   private static final long НЫ0 = 360000L;
   private static final float НЫу = 40.0F;
   private static final long НЫI = 360000L;
   private static final float НЫы = 11.5F;
   private static final float НЫш = 0.001F;
   private static final float НЫц = 1.27F;
   private static final float Н诶Е = 0.08F;
   private static final float Н诶З = 0.85F;
   private static final float Н诶Н = 0.55F;
   private static final float Н诶Щ = 1.18F;
   private static final float Н诶а = 0.18F;
   private static final float Н诶с = 0.18F;
   private static final float Н诶х = 3.6F;
   private static final float Н诶必 = 0.09F;
   private static final float Н诶П = 1.8F;
   private static final float Н诶ф = 0.24F;
   private static final float Н诶л = 0.28F;
   private static final float Н诶Д = 0.34F;
   private static final float Н诶Ш = 255.0F;
   private static final float Н诶Р = 155.0F;
   private static final float Н诶з = 1.08F;
   private static final float Н诶р = 0.82F;
   private static final float Н诶Г = 1.18F;
   private static final float Н诶т = 1.0E-5F;
   private static final float Н诶А = 1.7F;
   private static final float Н诶г = 2.41F;
   private static final float Н诶Ж = 0.035F;
   private static final float Н诶Э = 6.8F;
   private static final float Н诶Й = 0.88F;
   private static final float Н诶Ф = 0.5F;
   private static final float Н诶Ю = 1.15F;
   private static final float Н诶ъ = -0.9F;
   private static final float Н诶Л = 37.7F;
   private static final float Н诶O = 360.0F;
   private static final float Н诶Т = 0.82F;
   private static final float Н诶Ч = 0.42F;
   private static final float Н诶в = 0.18F;
   private static final float Н诶ж = 1.75F;
   private static final float Н诶щ = 0.02F;
   private static final float Н诶7 = 0.08F;
   private static final float Н诶l = 0.82F;
   private static final float Н诶о = 0.82F;
   private static final float Н诶Ъ = 1.35F;
   private static final float Н诶й = 0.45F;
   private static final float Н诶Я = 1.5F;
   private static final float Н诶Ц = 14.0F;
   private static final float Н诶4 = 0.85F;
   private static final float Н诶я = 0.12F;
   private static final float Н诶5 = 18.0F;
   private static final float Н诶э = 0.16F;
   private static final float Н诶2 = 0.42F;
   private static final float Н诶6 = 205.0F;
   private static final float Н诶8 = 0.78F;
   private static final float Н诶ю = 0.95F;
   private static final float Н诶м = 112.0F;
   private static final float Н诶ь = 0.35F;
   private static final float Н诶и = 0.6F;
   private static final float Н诶е = 300.0F;
   private static final float Н诶М = 0.58F;
   private static final float Н诶ч = 0.82F;
   private static final float Н诶п = 55.0F;
   private static final float Н诶Ы = 0.48F;
   private static final float Н诶诶 = 0.35F;
   private static final float Н诶Б = 238.0F;
   private static final float Н诶西 = 0.2F;
   private static final float Н诶К = 1.05F;
   private static final float Н诶弟 = 150.0F;
   private static final float Н诶О = 0.68F;
   private static final float Н诶В = 0.58F;
   private static final float Н诶Ь = 342.0F;
   private static final float Н诶У = 0.88F;
   private static final float Н诶б = 0.9F;
   private static final float Н诶С = 88.0F;
   private static final float Н诶д = 0.55F;
   private static final float Н诶И = 0.48F;
   private static final float Н诶9 = 275.0F;
   private static final float Н诶к = 0.4F;
   private static final float Н诶3 = 1.12F;
   private static final float Н诶衣 = 24.0F;
   private static final float Н诶Х = 0.72F;
   private static final float Н诶1 = 0.68F;
   private static final float Н诶н = 190.0F;
   private static final float Н诶_ = 0.3F;
   private static final float Н诶0 = 0.38F;
   private static final float Н诶у = 128.0F;
   private static final float Н诶I = 0.62F;
   private static final float Н诶ы = 0.94F;
   private static final float Н诶ш = 318.0F;
   private static final float Н诶ц = 0.83F;
   private static final float НБЕ = 0.55F;
   private static final float НБЗ = 63.0F;
   private static final float НБН = 0.12F;
   private static final float НБЩ = 0.76F;
   private static final float НБа = 224.0F;
   private static final float НБс = 0.5F;
   private static final float НБх = 1.08F;
   private static final float НБ必 = 165.0F;
   private static final float НБП = 0.92F;
   private static final float НБф = 0.45F;
   private static final float НБл = 355.0F;
   private static final float НБД = 0.26F;
   private static final float НБШ = 0.87F;
   private static final float НБР = 98.0F;
   private static final float НБз = 0.66F;
   private static final float НБр = 0.62F;
   private static final float НБГ = 260.0F;
   private static final float НБт = 0.44F;
   private static final float НБА = 38.0F;
   private static final float НБг = 0.76F;
   private static final float НБЖ = 0.52F;
   private static final float НБЭ = 208.0F;
   private static final float НБЙ = 0.57F;
   private static final float НБФ = 0.72F;
   private static final float НБЮ = 330.0F;
   private static final float НБъ = 0.14F;
   private static final float НБЛ = 0.58F;
   private static final float НБO = 82.0F;
   private static final float НБТ = 0.32F;
   private static final float НБЧ = 0.5F;
   private static final float НБв = 176.0F;
   private static final float НБж = 0.5F;
   private static final float НБщ = 0.68F;
   private static final float НБ7 = 286.0F;
   private static final float НБl = 0.7F;
   private static final float НБо = 0.56F;
   private static final float НБЪ = 44.0F;
   private static final float НБй = 0.88F;
   private static final float НБЯ = 0.74F;
   private static final float НБЦ = 0.08F;
   private static final float НБ4 = 0.04F;
   private static final double НБя = Math.PI / 2;
   private static final double НБ5 = Math.PI / 2;
   private static final double НБэ = Math.PI / 2;
   private static final double НБ2 = Math.PI / 2;
   private static final float НБ6 = 0.22F;
   private static final float НБ8 = 1.08F;
   private static final double НБю = 0.18;
   private static final double НБм = 0.82;
   private static final double НБь = 0.34;
   private static final double НБи = 0.155;
   private static final double НБе = 0.031;
   private static final double НБМ = 0.2;
   private static final double НБч = 0.8;
   private static final double НБп = 0.58;
   private static final double НБЫ = 0.58;
   private static final int НБ诶 = -65536;
   private static final float НББ = 0.76F;
   private static final float НБ西 = 0.24F;
   private static final float НБК = 0.35F;
   private static final double НБ弟 = 3.0;
   private static final double НБО = 0.19;
   private static final double НБВ = 0.02;
   private static final double НБЬ = 0.014;
   private static final double НБУ = 0.3;
   private static final double НБб = 0.12;
   private static final double НБС = 0.05;
   private static final double НБд = 2.45;
   private static final double НБИ = 0.05;
   private static final double НБ9 = 0.04;
   private static final double НБк = 0.045;
   private static final double НБ3 = 0.018;
   private static final double НБ衣 = 0.96;
   private static final double НБХ = 0.04;
   private static final double НБ1 = 0.065;
   private static final double НБн = 0.018;
   private static final double НБ_ = Math.PI;
   private static final double НБ0 = 2.15;
   private static final double НБу = 0.9;
   private static final double НБI = Math.PI * 2;
   private static final double НБы = Math.PI * 2;
   private static final double НБш = -Math.PI / 2;
   private static final double НБц = Math.PI;
   private static final double Н西Е = -Math.PI / 2;
   private static final double Н西З = Math.PI;
   private static final double Н西Н = Math.PI * 2;
   private static final double Н西Щ = Math.PI * 2;
   private static final String Нкя = new String("target_esp_cube");
   private static final float Н西с = 1.4F;
   private static final long Н西х = 100000L;
   private static final float Н西必 = 1.5F;
   private static final float Н西П = 360.0F;
   private static final float Н西ф = 80.0F;
   private static final float Н西л = 0.08F;
   private static final float Н西Д = 0.002F;
   private static final float Н西Ш = 0.3F;
   private static final float Н西Р = 0.007F;
   private static final float Н西з = 0.5F;
   private static final float Н西р = 1.2F;
   private static final float Н西Г = 0.5F;
   private static final float Н西т = 0.15F;
   private static final float Н西А = -0.15F;
   private static final float Н西г = 5.0F;
   private static final float Н西Ж = 0.62F;
   private static final float Н西Э = 6.0F;
   private static final float Н西Й = 0.05F;
   private static final double Н西Ф = 2.0;
   private static final float Н西Ю = 20.0F;
   private static final float Н西ъ = 0.7F;
   private static final double Н西Л = 0.15;
   private static final double Н西O = 10.0;
   private static final double Н西Т = 25.0;
   private static final double Н西Ч = 0.285;
   private static final double Н西в = -1.0;
   private static final double Н西ж = -1.0;
   private static final double Н西щ = -1.0;
   private static final double Н西7 = -1.0;
   private static final double Н西l = -1.0;
   private static final int Н西о = Integer.MIN_VALUE;
   private static final float Н西Ъ = 0.22F;
   private static final float Н西й = 0.22F;
   private static final float Н西Я = 0.22F;
   private static final float Н西Ц = 0.78F;
   private static final float Н西4 = 0.01F;
   private static final float Н西я = 0.12F;
   private static final double Н西5 = 9.0;
   private static final double Н西э = 0.5;
   private static final float Н西2 = 0.65F;
   private static final float Н西6 = 0.45F;
   private static final double Н西8 = 0.7;
   private static final double Н西ю = 1.15;
   private static final float Н西м = 0.18F;
   private static final float Н西ь = 0.001F;
   private static final float Н西и = 0.8F;
   private static final float Н西е = 0.5F;
   private static final double Н西М = 0.1;
   private static final double Н西ч = 1.7;
   private static final float Н西п = 0.7F;
   private static final float Н西Ы = 0.25F;
   private static final float Н西诶 = 20.0F;
   private static final double Н西Б = 0.0035;
   private static final float Н西西 = 4.0F;
   private static final float Н西К = 0.12F;
   private static final float Н西弟 = 0.21F;
   private static final float Н西О = 0.01F;
   private static final double Н西В = 3.1;
   private static final float Н西Ь = 0.4F;
   private static final float Н西У = 0.12F;
   private static final float Н西б = 0.24F;
   private static final double Н西С = 0.55;
   private static final double Н西д = Math.PI * 2;
   private static final double Н西И = 26.0;
   private static final double Н西9 = 0.15;
   private static final double Н西к = 3.0;
   private static final float Н西3 = 6.0F;
   private static final double Н西衣 = 0.35;
   private static final float Н西Х = 1.5F;
   private static final long Н西1 = 900L;
   private static final float Н西н = 900.0F;
   private static final float Н西_ = 1.25F;
   private static final float Н西0 = 1.05F;
   private static final float Н西у = 0.4F;
   private static final long Н西I = 25L;
   private static final double Н西ы = 0.15;
   private static final double Н西ш = 25.0;
   private static final double Н西ц = -1.0;
   private static final float НКЕ = 0.2F;
   private static final double НКЗ = -1.0;
   private static final double НКН = -1.0;
   private static final float НКЩ = 0.2F;
   private static final double НКа = -1.0;
   private static final double НКс = -1.0;
   private static final float НКх = 0.2F;
   private static final double НК必 = 0.14;
   private static final double НКП = 1.0E-5;
   private static final double НКф = 5.0;
   private static final double НКл = 0.5;
   private static final double НКД = 1.5;
   private static final double НКШ = 0.1;
   private static final double НКР = 0.65;
   private static final double НКз = 0.1;
   private static final double НКр = 0.65;
   private static final double НКГ = 0.1;
   private static final double НКт = 0.65;
   private static final float НКА = 2.1F;
   private static final float НКг = 0.7F;
   private static final float НКЖ = 0.24F;
   private static final float НКЭ = 0.14F;
   private static final float НКЙ = 2.1F;
   private static final float НКФ = 0.48F;
   private static final double НКЮ = 0.7;
   private static final double НКъ = 0.7;
   private static final double НКЛ = -1.0;
   private static final double НКO = -1.0;
   private static final double НКТ = -1.0;
   private static final float НКЧ = 2.70158F;
   private static final float НКв = 1.70158F;
   private static final long НКж = 200L;
   private static final float НКщ = 0.01F;
   private static final float НК7 = 0.6F;
   private static final float НКl = 0.5F;
   private static final float НКо = 0.2F;
   private static final float НКЪ = 0.38F;
   private static final float НКй = 0.45F;
   private static final float НКЯ = 0.85F;
   private static final float НКЦ = 0.02F;
   private static final long НК4 = 90L;
   private static final float НКя = 0.02F;
   private static final float НК5 = 0.38F;
   private static final float НКэ = 0.14F;
   private static final float НК2 = 0.2F;
   private static final float НК6 = 0.22F;
   private static final float НК8 = 0.02F;
   private static final float НКю = 0.14F;
   private static final float НКм = 2.2F;
   private static final float НКь = 0.55F;
   private static final float НКи = 1.35F;
   private static final float НКе = 0.75F;
   private static final float НКМ = 0.02F;
   private static final float НКч = 0.14F;
   private static final float НКп = 0.45F;
   private static final float НКЫ = 0.6F;
   private static final float НК诶 = 0.25F;
   private static final float НКБ = 0.45F;
   private static final float НК西 = 0.12F;
   private static final float НКК = 0.16F;
   private static final float НК弟 = 0.5F;
   private static final float НКО = 0.5F;
   private static final float НКВ = 1.05F;
   private static final float НКЬ = 0.55F;
   private static final float НКУ = 0.82F;
   private static final float НКб = 0.1F;
   private static final float НКС = 0.12F;
   private static final float НКд = 0.55F;
   private static final float НКИ = 0.25F;
   private static final float НК9 = 1.25F;
   private static final float НКк = 0.55F;
   private static final float НК3 = 0.9F;
   private static final float НК衣 = 0.1F;
   private static final float НКХ = 0.25F;
   private static final float НК1 = 0.2F;
   private static final float НКн = 1.25F;
   private static final float НК_ = 0.55F;
   private static final double НК0 = Math.PI;
   private static final double НКу = 2.0;
   private static final float НКI = 1.2F;
   private static final float НКы = 0.35F;
   private static final float НКш = 0.03F;
   private static final float НКц = 100.0F;
   private static final float Н弟Е = 100.0F;
   private static final float Н弟З = 0.12F;
   private static final float Н弟Н = 0.78F;
   private static final float Н弟Щ = 0.22F;
   private static final float Н弟а = 0.92F;
   private static final float Н弟с = 0.08F;
   private static final long Н弟х = 90L;
   private static final float Н弟必 = 19.37F;
   private static final float Н弟П = 0.5F;
   private static final float Н弟ф = 0.35F;
   private static final float Н弟л = 0.5F;
   private static final float Н弟Д = 0.1F;
   private static final float Н弟Ш = 0.5F;
   private static final float Н弟Р = 0.07F;
   private static final double Н弟з = Math.PI;
   private static final double Н弟р = 2.0;
   private static final float Н弟Г = 0.92F;
   private static final float Н弟т = 1.1F;
   private static final double Н弟А = 0.14;
   private static final long Н弟г = 31L;
   private static final long Н弟Ж = 97L;
   private static final double Н弟Э = 1.0E-6;
   private static final double Н弟Й = 0.55;
   private static final float Н弟Ф = 27.0F;
   private static final double Н弟Ю = 0.015;
   private static final double Н弟ъ = 1.0E-8;
   private static final double Н弟Л = 0.85;
   private static final double Н弟O = 1.0E-8;
   private static final double Н弟Т = 0.5;
   private static final double Н弟Ч = 2.0;
   private static final double Н弟в = 0.5;
   private static final double Н弟ж = 2.0;
   private static final double Н弟щ = 0.35;
   private static final double Н弟7 = 0.5;
   private static final double Н弟l = 0.5;
   private static final double Н弟о = 0.5;
   private static final float Н弟Ъ = 1.0E-4F;
   private static final double Н弟й = 1.0E-10;
   private static final double Н弟Я = 0.5;
   private static final double Н弟Ц = 1.0E-8;
   private static final double Н弟4 = 1.0E-8;
   private static final double Н弟я = 1.0E-8;
   private static final double Н弟5 = -1.0;
   private static final double Н弟э = 1.0E-8;
   private static final float Н弟2 = 0.5F;
   private static final float Н弟6 = 0.5F;
   private static final float Н弟8 = 0.5F;
   private static final float Н弟ю = 0.5F;
   private static final float Н弟м = 1.0E-4F;
   private static final float Н弟ь = 0.001F;
   private static final double Н弟и = 1.0E-9;
   private static final double Н弟е = 0.9;
   private static final double Н弟М = 1.0E-9;
   private static final double Н弟ч = -1.0;
   private static final double Н弟п = 1.0E-9;
   private static final float Н弟Ы = 4.0F;
   private static final float Н弟诶 = 0.25F;
   private static final float Н弟Б = 0.001F;
   private static final float Н弟西 = 2.4F;
   private static final float Н弟К = 2.4F;
   private static final double Н弟弟 = Math.PI * 2;
   private static final double Н弟О = 6.0;
   private static final double Н弟В = Math.PI * 2;
   private static final double Н弟Ь = 6.0;
   private static final float Н弟У = 6.0F;
   private static final float Н弟б = 6.0F;
   private static final float Н弟С = 0.72F;
   private static final float Н弟д = 0.28F;
   private static final double Н弟И = Math.PI;
   private static final double Н弟9 = 0.75;
   private static final float Н弟к = 6.0F;
   private static final float Н弟3 = 15.0F;
   private static final float Н弟衣 = 10.0F;
   private static final float Н弟Х = 0.5F;
   private static final float Н弟1 = 0.5F;
   private static final int Н弟н = 374761393;
   private static final int Н弟_ = 668265263;
   private static final int Н弟0 = 1274126177;
   private static final float Н弟у = 0.5F;
   private static final float Н弟I = 2.03F;
   private static final float Н弟ы = 0.5F;
   private static final double Н弟ш = 1.0E-9;
   private static final double Н弟ц = 0.75;
   private static final long НОЕ = 60L;
   private static final float НОЗ = 0.01F;
   private static final float НОН = 0.4F;
   private static final float НОЩ = 0.9F;
   private static final double НОа = Math.PI;
   private static final float НОс = 0.02F;
   private static final double НОх = 1.0E-9;
   private static final float НО必 = 0.3F;
   private static final float НОП = 0.34F;
   private static final float НОф = 0.18F;
   private static final float НОл = 0.18F;
   private static final float НОД = 0.3F;
   private static final float НОШ = 0.09F;
   private static final float НОР = 0.42F;
   private static final float НОз = 0.05F;
   private static final float НОр = 0.6F;
   private static final float НОГ = 0.028F;
   private static final float НОт = 0.85F;
   private static final float НОА = 0.014F;
   private static final float НОг = 0.006F;
   private static final double НОЖ = 0.6;
   private static final double НОЭ = 0.5;
   private static final double НОЙ = 0.2;
   private static final double НОФ = 0.22;
   private static final double НОЮ = 0.18;
   private static final float НОъ = 1.6F;
   private static final float НОЛ = 1.2F;
   private static final float НОO = 0.85F;
   private static final float НОТ = 0.9F;
   private static final float НОЧ = (float) Math.PI;
   private static final float НОв = 0.82F;
   private static final float НОж = 0.1F;
   private static final float НОщ = 0.18F;
   private static final double НО7 = 0.06;
   private static final double НОl = 0.4;
   private static final float НОо = 0.55F;
   private static final float НОЪ = 0.35F;
   private static final float НОй = 100.0F;
   private static final float НОЯ = 0.85F;
   private static final float НОЦ = 0.55F;
   private static final double НО4 = Math.PI;
   private static final double НОя = 2.0;
   private static final double НО5 = 0.5;
   private static final double НОэ = 0.35;
   private static final double НО2 = 0.92;
   private static final double НО6 = 0.16;
   private static final double НО8 = 0.06;
   private static final double НОю = 0.88;
   private static final double НОм = 0.5;
   private static final double НОь = 0.05;
   private static final double НОи = 0.5;
   private static final double НОе = 0.5;
   private static final double НОМ = 2.0;
   private static final double НОч = 0.5;
   private static final double НОп = 0.5;
   private static final double НОЫ = 0.9;
   private static final double НО诶 = Math.PI;
   private static final double НОБ = 2.0;
   private static final long НО西 = 80L;
   private static final float НОК = 0.4F;
   private static final long НО弟 = 30L;
   private static final float НОО = 0.35F;
   private static final float НОВ = 0.85F;
   private static final float НОЬ = 0.2F;
   private static final float НОУ = 0.4F;
   private static final float НОб = 0.6F;
   private static final float НОС = 0.07F;
   private static final float НОд = 0.8F;
   private static final float НОИ = 0.2F;
   private static final double НО9 = 0.05;
   private static final float НОк = 0.015F;
   private static final float НО3 = 0.001F;
   private static final float НО衣 = 0.001F;
   private static final float НОХ = 0.5F;
   private static final float НО1 = 0.5F;
   private static final float НОн = 0.5F;
   private static final float НО_ = 0.5F;
   private static final float НО0 = 0.045F;
   private static final float НОу = 0.6F;
   private static final float НОI = 0.5F;
   private static final float НОы = 0.024F;
   private static final float НОш = 11.0F;
   private static final float НОц = 0.012F;
   private static final float НВЕ = 0.55F;
   private static final float НВЗ = 0.45F;
   private static final float НВН = 23.0F;
   private static final double НВЩ = 0.55;
   private static final double НВа = 0.5;
   private static final double НВс = 0.18;
   private static final double НВх = Math.PI;
   private static final double НВ必 = 2.0;
   private static final double НВП = 0.2;
   private static final double НВф = 0.55;
   private static final double НВл = 0.2;
   private static final double НВД = 0.55;
   private static final double НВШ = 0.5;
   private static final double НВР = 1.25;
   private static final double НВз = 0.9;
   private static final double НВр = 1.6;
   private static final double НВГ = 2.4;
   private static final double НВт = 2.6;
   private static final double НВА = 0.55;
   private static final double НВг = 0.35;
   private static final double НВЖ = 1.0E-6;
   private static final double НВЭ = -1.0;
   private static final double НВЙ = 1.0E-8;
   private static final double НВФ = -1.0;
   private static final double НВЮ = 0.5;
   private static final double НВъ = 0.35;
   private static final double НВЛ = 0.55;
   private static final double НВO = 0.15;
   private static final double НВТ = 0.4;
   private static final float НВЧ = 0.5F;
   private static final float НВв = 0.05F;
   private static final float НВж = 0.5F;
   private static final double НВщ = 0.22;
   private static final double НВ7 = 0.18;
   private static final float НВl = 0.45F;
   private static final float НВо = 0.3F;
   private static final float НВЪ = 0.5F;
   private static final double НВй = Math.PI;
   private static final double НВЯ = 0.4;
   private static final double НВЦ = 0.35;
   private static final double НВ4 = 0.3;
   private static final double НВя = 0.4;
   private static final double НВ5 = 0.16;
   private static final double НВэ = 0.12;
   private static final float НВ2 = 0.35F;
   private static final float НВ6 = 0.3F;
   private static final float НВ8 = 100.0F;
   private static final double НВю = -1.0;
   private static final float НВм = 0.4F;
   private static final float НВь = 0.6F;
   private static final double НВи = 0.5;
   private static final double НВе = 1.0E-8;
   private static final double НВМ = 1.0E-8;
   private static final double НВч = 1.0E-8;
   private static final double НВп = 1.0E-8;
   private static final double НВЫ = 0.5;
   private static final double НВ诶 = 2.0;
   private static final double НВБ = 0.5;
   private static final double НВ西 = 0.55;
   private static final double НВК = 0.52;
   private static final double НВ弟 = 0.52;
   private static final float НВО = 1.0E-4F;
   private static final float НВВ = 0.75F;
   private static final float НВЬ = 0.28F;
   private static final float НВУ = 0.01F;
   private static final double НВб = 1.0E-8;
   private static final double НВС = 0.88;
   private static final double НВд = 1.0E-8;
   private static final double НВИ = 0.45;
   private static final double НВ9 = 0.45;
   private static final float НВк = 0.5F;
   private static final float НВ3 = 1.18F;
   private static final float НВ衣 = 0.52F;
   private static final float НВХ = 1.18F;
   private static final float НВ1 = 0.72F;
   private static final float НВн = 0.12F;
   private static final float НВ_ = 0.88F;
   private static final float НВ0 = 0.12F;
   private static final double НВу = Math.PI * 2;
   private static final double НВI = Math.PI * 2;
   private static final double НВы = 0.5;
   private static final double НВш = 2.0;
   private static final double НВц = 2.0;
   private static final double НЬЕ = 5.0;
   private static final double НЬЗ = 4.0;
   private static final double НЬН = 3.0;
   private static final double НЬЩ = 3.0;
   private static final double НЬа = 0.5;
   private static final double НЬс = 2.0;
   private static final double НЬх = 2.0;
   private static final double НЬ必 = 5.0;
   private static final double НЬП = 4.0;
   private static final double НЬф = 3.0;
   private static final double НЬл = 3.0;
   private static final double НЬД = 0.5;
   private static final double НЬШ = 2.0;
   private static final double НЬР = 2.0;
   private static final double НЬз = 5.0;
   private static final double НЬр = 4.0;
   private static final double НЬГ = 3.0;
   private static final double НЬт = 3.0;
   private static final float НЬА = 4.0F;
   private static final float НЬг = 1.25F;
   private static final String Нк5 = new String("target_esp_cube");
   private static final String Нкэ = new String("dimasik/target_esp_cube_composite");
   private static final double НЬЙ = 12.9898;
   private static final double НЬФ = 78.233;
   private static final float НЬЮ = 43758.547F;
   private static final float НЬъ = 0.001F;
   private static final double НЬЛ = 0.58;
   private static final float НЬO = 0.95F;
   private static final float НЬТ = 0.05F;
   private static final float НЬЧ = 2.6667F;
   private static final float НЬв = 58.0F;
   private static final float НЬж = 58.0F;
   private static final float НЬщ = 16.0F;
   private static final float НЬ7 = 5.5F;
   private static final float НЬl = -4.2F;
   private static final float НЬо = 7.4F;
   private static final float НЬЪ = 130.0F;
   private static final float НЬй = 250.0F;
   private static final float НЬЯ = 0.9F;
   private static final float НЬЦ = 0.35F;
   private static final float НЬ4 = 0.16F;
   private static final float НЬя = 0.4F;
   private static final float НЬ5 = 0.6F;
   private static final float НЬэ = 0.34F;
   private static final float НЬ2 = 6.0F;
   private static final float НЬ6 = 0.1F;
   private static final float НЬ8 = 0.08F;
   private static final float НЬю = 0.82F;
   private static final float НЬм = -7.0F;
   private static final float НЬь = 7.0F;
   private static final float НЬи = 0.095F;
   private static final float НЬе = 0.88F;
   private static final float НЬМ = 0.2F;
   private static final float НЬч = 0.5F;
   private static final float НЬп = 0.32F;
   private static final float НЬЫ = 0.0628F;
   private static final double НЬ诶 = 0.98;
   private static final String Нк2 = new String("hands_fullscreen");
   private static final float НЬ西 = 1.5F;
   private static final float НЬК = 1.2F;
   private static final double НЬ弟 = 1.667;
   private static final float НЬО = 180.0F;
   private static final float НЬВ = 255.0F;
   private static final double НЬЬ = 0.5;
   private static final float НЬУ = 3.0F;
   private static final float НЬб = 0.08F;
   private static final float НЬС = 0.04F;
   private static final float НЬд = 0.42F;
   private static final float НЬИ = 0.32F;
   private static final float НЬ9 = 0.001F;
   private static final double НЬк = 0.85F;
   private static final float НЬ3 = 0.3F;
   private static final float НЬ衣 = 0.1764706F;
   private static final float НЬХ = 2.1F;
   private static final float НЬ1 = -0.95F;
   private static final float НЬн = 0.6F;
   private static final float НЬ_ = 0.95F;
   private static final float НЬ0 = 0.6F;
   private static final float НЬу = -1.05F;
   private static final float НЬI = 5.0F;
   private static final float НЬы = 0.85F;
   private static final float НЬш = 3.0F;
   private static final float НЬц = 3.0F;
   private static final float НУЕ = 0.5F;
   private static final float НУЗ = 0.7F;
   private static final float НУН = 3.0F;
   private static final float НУЩ = 0.08F;
   private static final float НУа = 3.0F;
   private static final float НУс = 3.0F;
   private static final float НУх = 0.9F;
   private static final float НУ必 = 80.0F;
   private static final float НУП = 175.0F;
   private static final float НУф = 255.0F;
   private static final float НУл = 0.95F;
   private static final float НУД = 1.9F;
   private static final float НУШ = 0.002F;
   private static final float НУР = 0.35F;
   private static final float НУз = 2.2F;
   private static final float НУр = 0.45F;
   private static final float НУГ = 1.3F;
   private static final float НУт = 3.0F;
   private static final double НУА = Math.PI * 2;
   private static final double НУг = Math.PI;
   private static final float НУЖ = 0.15F;
   private static final float НУЭ = 0.5F;
   private static final float НУЙ = 0.5F;
   private static final double НУФ = Math.PI;
   private static final double НУЮ = 3.0;
   private static final float НУъ = 0.6F;
   private static final float НУЛ = 1.65F;
   private static final float НУO = 0.55F;
   private static final float НУТ = 0.5F;
   private static final float НУЧ = 0.16F;
   private static final float НУв = 12.9898F;
   private static final float НУж = 43758.547F;
   private static final float НУщ = 0.01F;
   private static final float НУ7 = 0.52F;
   private static final float НУl = 0.18F;
   private static final float НУо = 0.04F;
   private static final double НУЪ = 3.1;
   private static final float НУй = 0.68F;
   private static final float НУЯ = 1.14F;
   private static final float НУЦ = 0.15F;
   private static final double НУ4 = 0.55;
   private static final double НУя = 0.035;
   private static final float НУ5 = 1.32F;
   private static final float НУэ = 0.18F;
   private static final float НУ2 = 0.4F;
   private static final double НУ6 = 1.28;
   private static final double НУ8 = 0.17;
   private static final double НУю = 34.0;
   private static final double НУм = 9.0;
   private static final double НУь = 0.7;
   private static final double НУи = 0.82;
   private static final double НУе = 0.48;
   private static final float НУМ = 0.88F;
   private static final float НУч = 0.12F;
   private static final float НУп = 0.85365856F;
   private static final float НУЫ = 0.55F;
   private static final float НУ诶 = 0.22F;
   private static final float НУБ = 0.42F;
   private static final float НУ西 = 0.16F;
   private static final float НУК = 0.14F;
   private static final float НУ弟 = 0.22F;
   private static final float НУО = 0.78F;
   private static final float НУВ = 0.28F;
   private static final float НУЬ = 0.2F;
   private static final float НУУ = 0.72F;
   private static final float НУб = 0.28F;
   private static final double НУС = 4.2;
   private static final double НУд = 1.256637;
   private static final float НУИ = 0.11F;
   private static final float НУ9 = 0.88F;
   private static final float НУк = 0.9F;
   private static final float НУ3 = 0.2F;
   private static final float НУ衣 = 0.5F;
   private static final float НУХ = 0.32F;
   private static final float НУ1 = 0.42F;
   private static final float НУн = 3.0F;
   private static final float НУ_ = 5.0F;
   private static final float НУ0 = 0.09F;
   private static final float НУу = 0.015F;
   private static final float НУI = 0.92F;
   private static final float НУы = 0.7F;
   private static final float НУш = 0.16F;
   private static final float НУц = 2.1F;
   private static final float НбЕ = 0.55F;
   private static final float НбЗ = 0.28F;
   private static final float НбН = 0.06F;
   private static final double НбЩ = 1.55;
   private static final double Нба = Math.PI;
   private static final double Нбс = 2.0;
   private static final double Нбх = 5.0;
   private static final double Нб必 = 1.04;
   private static final double НбП = 1.04;
   private static final float Нбф = 0.07F;
   private static final float Нбл = 0.7F;
   private static final float НбД = 0.48F;
   private static final float НбШ = 0.82F;
   private static final double НбР = Math.PI / 2;
   private static final double Нбз = Math.PI;
   private static final double Нбр = 2.0;
   private static final double НбГ = 5.0;
   private static final double Нбт = 1.0E-6;
   private static final float НбА = 0.68F;
   private static final float Нбг = 0.72F;
   private static final float НбЖ = 1.15F;
   private static final float НбЭ = 0.16F;
   private static final double НбЙ = 2.0;
   private static final double НбФ = 0.17;
   private static final double НбЮ = 22.0;
   private static final float Нбъ = 0.46F;
   private static final float НбЛ = 2.72F;
   private static final float НбO = 0.22F;
   private static final float НбТ = 2.6667F;
   private static final float НбЧ = 0.48F;
   private static final float Нбв = 0.94F;
   private static final double Нбж = 5.0;
   private static final float Нбщ = 13.0F;
   private static final double Нб7 = 0.075;
   private static final float Нбl = 0.42F;
   private static final float Нбо = 0.07F;
   private static final float НбЪ = 0.105F;
   private static final float Нбй = 0.72F;
   private static final float НбЯ = 0.9F;
   private static final float НбЦ = 0.5F;
   private static final float Нб4 = 0.4F;
   private static final double Нбя = Math.PI * 2;
   private static final float Нб5 = 360.0F;
   private static final float Нбэ = 0.13F;
   private static final float Нб2 = 0.52F;
   private static final float Нб6 = 0.82F;
   private static final float Нб8 = 0.17F;
   private static final float Нбю = 0.115F;
   private static final float Нбм = 0.085F;
   private static final float Нбь = 0.65F;
   private static final float Нби = 0.01F;
   private static final double Нбе = 1550.0;
   private static final double НбМ = Math.PI;
   private static final double Нбч = 2.0;
   private static final float Нбп = 10.0F;
   private static final float НбЫ = 0.25F;
   private static final double Нб诶 = 0.5;
   private static final double НбБ = 0.5;
   private static final double Нб西 = 0.2875;
   private static final float НбК = 0.005F;
   private static final float Нб弟 = 0.008F;
   private static final float НбО = 0.3F;
   private static final float НбВ = 0.75F;
   private static final float НбЬ = 0.65F;
   private static final float НбУ = 0.65F;
   private static final int Нбб = -3329486;
   private static final double НбС = 5.0;
   private static final int Нбд = Integer.MIN_VALUE;
   private static final float НбИ = 0.05F;
   private static final float Нб9 = 0.05F;
   private static final float Нбк = 1.0E9F;
   private static final float Нб3 = 363.63635F;
   private static final float Нб衣 = 25.0F;
   private static final float НбХ = 120.0F;
   private static final float Нб1 = 0.4F;
   private static final float Нбн = 90.0F;
   private static final float Нб_ = 0.15F;
   private static final double Нб0 = 0.2;
   private static final double Нбу = 2.0;
   private static final float НбI = 3.0F;
   private static final double Нбы = 0.08;
   private static final float Нбш = 0.7F;
   private static final float Нбц = 30.0F;
   private static final float НСЕ = 30.0F;
   private static final float НСЗ = 0.35F;
   private static final float НСН = 0.4F;
   private static final float НСЩ = 0.28F;
   private static final float НСа = 0.5F;
   private static final float НСс = 1.2F;
   private static final float НСх = 90.0F;
   private static final float НС必 = 5.0F;
   private static final float НСП = 0.1F;
   private static final float НСф = 0.8F;
   private static final double НСл = 0.5;
   private static final float НСД = 0.3F;
   private static final float НСШ = 0.2F;
   private static final float НСР = 0.2F;
   private static final float НСз = 0.8F;
   private static final float НСр = 50.0F;
   private static final float НСГ = 0.005F;
   private static final float НСт = 1800.0F;
   private static final long НСА = 1500L;
   private static final double НСг = 2.0;
   private static final double НСЖ = 2.0;
   private static final float НСЭ = 0.5F;
   private static final double НСЙ = -2.0;
   private static final double НСФ = 2.0;
   private static final double НСЮ = 2.0;
   private static final double НСъ = 2.0;
   private static final double НСЛ = 2.0;
   private static final float НСO = 0.5F;
   private static final float НСТ = 2000000.0F;
   private static final float НСЧ = 10.0F;
   private static final float НСв = 2.5F;
   private static final float НСж = 0.7F;
   private static final float НСщ = 14.0F;
   private static final float НС7 = 0.5F;
   private static final float НСl = 0.5F;
   private static final float НСо = 0.5F;
   private static final float НСЪ = 0.2F;
   private static final float НСй = 3.5F;
   private static final float НСЯ = 15.0F;
   private static final float НСЦ = 0.5F;
   private static final double НС4 = Math.PI;
   private static final double НСя = 2.0;
   private static final long НС5 = 12345L;
   private static final double НСэ = 0.5;
   private static final double НС2 = 0.5;
   private static final double НС6 = 0.5;
   private static final float НС8 = 10.0F;
   private static final float НСю = 0.15F;
   private static final float НСм = 0.5882353F;
   private static final double НСь = 0.5;
   private static final float НСи = 1.5F;
   private static final float НСе = 1.5F;
   private static final float НСМ = 1.5F;
   private static final double НСч = 4.0;
   private static final float НСп = 8.0F;
   private static final float НСЫ = 0.55F;
   private static final float НС诶 = 0.2F;
   private static final float НСБ = 0.5F;
   private static final double НС西 = 125.0;
   private static final double НСК = 0.2;
   private static final double НС弟 = 10.0;
   private static final double НСО = 15.0;
   private static final double НСВ = 0.45;
   private static final double НСЬ = 0.45;
   private static final float НСУ = 0.045F;
   private static final double НСб = 0.35F;
   private static final float НСС = 0.045F;
   private static final double НСд = 0.35F;
   private static final float НСИ = 0.045F;
   private static final float НС9 = 0.2F;
   private static final float НСк = 0.35F;
   private static final float НС3 = 1.5F;
   private static final float НС衣 = 2.25F;
   private static final float НСХ = 0.2F;
   private static final long НС1 = 16L;
   private static final double НСн = 4.0;
   private static final double НС_ = 360.0;
   private static final float НС0 = 0.6F;
   private static final float НСу = 0.5F;
   private static final float НСI = 0.4F;
   private static final double НСы = 360.0;
   private static final double НСш = 2.0;
   private static final float НСц = 0.4F;
   private static final float НдЕ = 100.0F;
   private static final float НдЗ = 0.01F;
   private static final float НдН = 400.0F;
   private static final float НдЩ = 400.0F;
   private static final float Нда = 800.0F;
   private static final float Ндс = 400.0F;
   private static final float Ндх = 0.01F;
   private static final float Нд必 = 0.01F;
   private static final double НдП = 0.004;
   private static final double Ндф = Math.PI * 2;
   private static final double Ндл = 0.15;
   private static final double НдД = -1.0;
   private static final double НдШ = 0.8;
   private static final double НдР = 0.55;
   private static final double Ндз = 0.5;
   private static final double Ндр = 0.04;
   private static final float НдГ = 0.34F;
   private static final float Ндт = 0.21F;
   private static final double НдА = 1.8;
   private static final float Ндг = 0.2F;
   private static final double НдЖ = Math.PI;
   private static final double НдЭ = 10.0;
   private static final float НдЙ = 0.1F;
   private static final double НдФ = Math.PI;
   private static final double НдЮ = 2.0;
   private static final long Ндъ = 10L;
   private static final long НдЛ = 360L;
   private static final float НдO = 0.75F;
   private static final float НдТ = 0.75F;
   private static final float НдЧ = 0.75F;
   private static final double Ндв = 255.0;
   private static final float Ндж = 180.0F;
   private static final int Ндщ = -39836;
   private static final int Нд7 = 16777215;
   private static final double Ндl = 2000.0;
   private static final float Ндо = 360.0F;
   private static final float НдЪ = 20.0F;
   private static final float Ндй = 0.3F;
   private static final double НдЯ = 1.5;
   private static final double НдЦ = 0.7F;
   private static final double Нд4 = 1.5;
   private static final double Ндя = 0.7F;
   private static final double Нд5 = 10430.378350470453;
   private static final int Ндэ = 65535;
   private static final double Нд2 = Math.PI;
   private static final double Нд6 = 2.0;
   private static final double Нд8 = 65536.0;
   private static final float Ндю = 0.3F;
   private static final float Ндм = 0.35F;
   private static final float Ндь = 255.0F;
   private static final float Нди = 0.06F;
   private static final float Нде = 0.2F;
   private static final float НдМ = 255.0F;
   private static final float Ндч = 0.06F;
   private static final float Ндп = 255.0F;
   private static final long НдЫ = 360000L;
   private static final float Нд诶 = 7.25F;
   private static final float НдБ = 0.001F;
   private static final float Нд西 = 1.5F;
   private static final float НдК = 1.25F;
   private static final float Нд弟 = 0.5F;
   private static final double НдО = 0.05;
   private static final float НдВ = 0.15F;
   private static final float НдЬ = 19.3F;
   private static final float НдУ = 0.9625F;
   private static final float Ндб = 0.2F;
   private static final float НдС = 0.4375F;
   private static final float Ндд = 0.22F;
   private static final double НдИ = 2.0;
   private static final float Нд9 = 1.5F;
   private static final float Ндк = 1.25F;
   private static final float Нд3 = 0.5F;
   private static final long Нд衣 = 360000L;
   private static final float НдХ = 2.5F;
   private static final float Нд1 = 0.3F;
   private static final float Ндн = 0.1F;
   private static final float Нд_ = 0.1F;
   private static final float Нд0 = 0.3F;
   private static final float Нду = 0.1F;
   private static final float НдI = 1.5F;
   private static final float Нды = 0.2F;
   private static final float Ндш = 0.6F;
   private static final float Ндц = 0.2F;
   private static final float НИЕ = 1.5F;
   private static final long НИЗ = 133769420L;
   private static final float НИН = 12.0F;
   private static final float НИЩ = -1.0F;
   private static final float НИа = 360.0F;
   private static final float НИс = Float.MAX_VALUE;
   private static final double НИх = 240.0;
   private static final float НИ必 = 260.0F;
   private static final double НИП = 0.9;
   private static final float НИф = 60.0F;
   private static final float НИл = 0.05F;
   private static final int НИД = -52686;
   private static final float НИШ = 0.5F;
   private static final float НИР = 0.5F;
   private static final float НИз = 0.5F;
   private static final float НИр = 0.5F;
   private static final float НИГ = 1.0E-8F;
   private static final float НИт = -1.0F;
   private static final float НИА = 1.3F;
   private static final float НИг = 1.3F;
   private static final float НИЖ = 1.3F;
   private static final float НИЭ = 0.92F;
   private static final float НИЙ = 1.7F;
   private static final float НИФ = 0.16F;
   private static final float НИЮ = 0.54F;
   private static final float НИъ = 0.76F;
   private static final float НИЛ = 0.92F;
   private static final float НИO = 4.3F;
   private static final float НИТ = 0.16F;
   private static final float НИЧ = 1.12F;
   private static final float НИв = 0.92F;
   private static final float НИж = 8.1F;
   private static final float НИщ = 0.12F;
   private static final float НИ7 = 12.6F;
   private static final float НИl = 0.5F;
   private static final float НИо = 0.07F;
   private static final float НИЪ = 17.2F;
   private static final float НИй = 0.5F;
   private static final float НИЯ = 0.07F;
   private static final float НИЦ = 0.58F;
   private static final float НИ4 = 0.42F;
   private static final float НИя = 0.18F;
   private static final float НИ5 = 0.45F;
   private static final float НИэ = 0.45F;
   private static final float НИ2 = 0.45F;
   private static final float НИ6 = 0.45F;
   private static final float НИ8 = 0.45F;
   private static final float НИю = 0.45F;
   private static final float НИм = 0.45F;
   private static final float НИь = 0.45F;
   private static final float НИи = 0.61F;
   private static final float НИе = 23.0F;
   private static final float НИМ = 1.27F;
   private static final float НИч = 51.0F;
   private static final float НИп = 17.0F;
   private static final float НИЫ = 1.3F;
   private static final float НИ诶 = 1.3F;
   private static final float НИБ = 1.3F;
   private static final float НИ西 = 0.62F;
   private static final float НИК = 0.92F;
   private static final float НИ弟 = 1.7F;
   private static final float НИО = 0.16F;
   private static final float НИВ = 0.76F;
   private static final float НИЬ = 0.92F;
   private static final float НИУ = 4.3F;
   private static final float НИб = 0.16F;
   private static final float НИС = 0.76F;
   private static final float НИд = 0.92F;
   private static final float НИИ = 8.1F;
   private static final float НИ9 = 0.16F;
   private static final float НИк = 12.6F;
   private static final float НИ3 = 0.5F;
   private static final float НИ衣 = 0.08F;
   private static final float НИХ = 17.2F;
   private static final float НИ1 = 0.5F;
   private static final float НИн = 0.08F;
   private static final float НИ_ = 0.58F;
   private static final float НИ0 = 0.6F;
   private static final float НИу = 0.6F;
   private static final float НИI = 0.6F;
   private static final float НИы = 0.6F;
   private static final float НИш = 0.6F;
   private static final float НИц = 0.6F;
   private static final float Н9Е = 0.6F;
   private static final float Н9З = 0.6F;
   private static final float Н9Н = 78.233F;
   private static final float Н9Щ = 43758.547F;
   private static final float Н9а = 0.5F;
   private static final float Н9с = 1.0E-8F;
   private static final float Н9х = -1.0F;
   private static final float Н9必 = 1.34F;
   private static final float Н9П = 1.34F;
   private static final float Н9ф = 0.84F;
   private static final float Н9л = 0.36F;
   private static final float Н9Д = 1.12F;
   private static final float Н9Ш = 0.5F;
   private static final float Н9Р = 0.5F;
   private static final float Н9з = 0.5F;
   private static final float Н9р = 0.5F;
   private static final float Н9Г = 0.5F;
   private static final float Н9т = 0.5F;
   private static final float Н9А = 0.5F;
   private static final float Н9г = 0.5F;
   private static final float Н9Ж = 0.5F;
   private static final float Н9Э = 0.5F;
   private static final float Н9Й = 0.5F;
   private static final float Н9Ф = 0.5F;
   private static final float Н9Ю = 0.5F;
   private static final float Н9ъ = 0.5F;
   private static final float Н9Л = 0.5F;
   private static final float Н9O = 0.5F;
   private static final float Н9Т = 0.5F;
   private static final float Н9Ч = 0.5F;
   private static final float Н9в = 0.5F;
   private static final float Н9ж = 0.5F;
   private static final float Н9щ = 0.5F;
   private static final float Н97 = 0.5F;
   private static final float Н9l = 255.0F;
   private static final float Н9о = 0.5F;
   private static final float Н9Ъ = 255.0F;
   private static final float Н9й = 0.96F;
   private static final float Н9Я = 10.0F;
   private static final float Н9Ц = 360.0F;
   private static final float Н94 = 0.5F;
   private static final long Н9я = 4L;
   private static final long Н95 = 360L;
   private static final float Н9э = 180.0F;
   private static final float Н92 = 0.85F;
   private static final float Н96 = 3.0F;
   private static final String Нк6 = new String("target_esp_cube_composite");
   private static final String Нк8 = new String("InSampler");
   private static final String Нкю = new String("dimasik/target_esp_lightning_arc");
   private static final String Нкм = new String("dead_chams");
   private static final String Нкь = new String("dead_chams");
   private static final String Нки = new String("Sampler0");
   private static final String Нке = new String("dimasik/target_esp_lightning_arc_depth");
   private static final int Н9ч = 16777215;
   private static final String НкМ = new String("dead_chams");
   private static final String Нкч = new String("dead_chams");
   private static final String Нкп = new String("Sampler0");
   private static final String НкЫ = new String("dimasik/target_esp_lightning");
   private static final String Нк诶 = new String("target_esp_lightning");
   private static final String НкБ = new String("target_esp_lightning");
   private static final String Нк西 = new String("dimasik/target_esp_lightning_core");
   private static final String НкК = new String("hands_fullscreen");
   private static final String Нк弟 = new String("target_esp_lightning_core");
   private static final String НкО = new String("InSampler");
   private static final String НкВ = new String("dimasik/target_esp_triangle_lines");
   private static final String НкЬ = new String("dimasik/target_esp_pentagram");
   private static final String НкУ = new String("Globals");
   private static final String Нкб = new String("target_esp_pentagram");
   private static final String НкС = new String("target_esp_pentagram");
   private static final String Нкц = new String("Тип 1");
   private static final String Н3Е = new String("Тип 1");
   private static final String Н3Н = new String("Тип 1");
   private static final String Н3Щ = new String("Тип 1");
   private static final String Н3а = new String("Тип 2");
   private static final String Н3ф = new String("private/glow");
   private static final String Н3л = new String("dimasik/target_esp_private_depth");
   private static final String Н3Д = new String("dimasik/target_esp_private_no_depth");
   private static final ResourceLocation ъ = ResourceLocation.fromNamespaceAndPath(Н9西, Н9К);
   private static final ResourceLocation Л = ResourceLocation.fromNamespaceAndPath(Н9弟, Н9О);
   private static final ResourceLocation field_4f__Identifier_1cexznr = ResourceLocation.fromNamespaceAndPath(Н9В, Н9Ь);
   private static final ResourceLocation field_422__Identifier_1cexznr = ResourceLocation.fromNamespaceAndPath(Н9У, Н9б);
   private static final ResourceLocation Ч = ResourceLocation.fromNamespaceAndPath(Н9С, Н9д);
   private static final ResourceLocation в = ResourceLocation.fromNamespaceAndPath(Н9И, Н99);
   private static final ResourceLocation ж = ResourceLocation.fromNamespaceAndPath(Н9к, Н93);
   private static final ResourceLocation щ = ResourceLocation.fromNamespaceAndPath(Н9衣, Н9Х);
   private static final ResourceLocation field_37 = ResourceLocation.fromNamespaceAndPath(Н91, Н9н);
   private static final ResourceLocation l = ResourceLocation.fromNamespaceAndPath(Н9_, Н90);
   private static final RenderPipeline field_415_429__RenderPipeline_1e5847u = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Н9у)
      .withVertexShader(ResourceIdentifiers.core(Н9I))
      .withFragmentShader(ResourceIdentifiers.core(Н9ы))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(Н9ш)
      .build();
   private static final RenderPipeline field_415_430__RenderPipeline_1e5847u = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Н9ц)
      .withVertexShader(ResourceIdentifiers.core(НкЕ))
      .withFragmentShader(ResourceIdentifiers.core(НкЗ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(true)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(НкН)
      .build();
   private static final RenderPipeline field_415_441__RenderPipeline_1e5847u = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(НкЩ)
      .withVertexShader(ResourceIdentifiers.core(Нка))
      .withFragmentShader(ResourceIdentifiers.core(Нкс))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(true)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(Нкх)
      .build();
   private static final RenderPipeline field_415_445__RenderPipeline_1e5847u = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нк必)
      .withVertexShader(ResourceIdentifiers.core(НкП))
      .withFragmentShader(ResourceIdentifiers.core(Нкф))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(true)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build();
   private static final RenderPipeline field_415_5fc5__RenderPipeline_1e5847u = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нкл)
      .withVertexShader(ResourceIdentifiers.core(НкД))
      .withFragmentShader(ResourceIdentifiers.core(НкШ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(true)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build();
   private static final RenderPipeline ЕП = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(НкР)
      .withVertexShader(ResourceIdentifiers.core(Нкз))
      .withFragmentShader(ResourceIdentifiers.core(Нкр))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(НкГ)
      .build();
   private static final RenderPipeline Еф = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нкт)
      .withVertexShader(ResourceIdentifiers.core(НкА))
      .withFragmentShader(ResourceIdentifiers.core(Нкг))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES)
      .build();
   private static final RenderPipeline Ел = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(НкЖ)
      .withVertexShader(ResourceIdentifiers.core(НкЭ))
      .withFragmentShader(ResourceIdentifiers.core(НкЙ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES)
      .build();
   private static final RenderPipeline ЕД = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(НкФ)
      .withVertexShader(ResourceIdentifiers.core(НкЮ))
      .withFragmentShader(ResourceIdentifiers.core(Нкъ))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(НкЛ)
      .build();
   private static final RenderPipeline ЕШ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(НкO)
      .withVertexShader(ResourceIdentifiers.core(НкТ))
      .withFragmentShader(ResourceIdentifiers.core(НкЧ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(Нкв)
      .build();
   private static final RenderPipeline ЕР = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нкж)
      .withVertexShader(ResourceIdentifiers.core(Нкщ))
      .withFragmentShader(ResourceIdentifiers.core(Нк7))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build();
   private static final RenderPipeline Ез = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нкl)
      .withVertexShader(ResourceIdentifiers.core(Нко))
      .withFragmentShader(ResourceIdentifiers.core(НкЪ))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build();
   private static final RenderPipeline Ер = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нкй)
      .withVertexShader(ResourceIdentifiers.core(НкЯ))
      .withFragmentShader(ResourceIdentifiers.core(НкЦ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.OVERLAY)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build();
   private static final RenderPipeline ЕГ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нк4)
      .withVertexShader(ResourceIdentifiers.core(Нкя))
      .withFragmentShader(ResourceIdentifiers.core(Нк5))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build();
   private static final RenderPipeline Ет = RenderPipelineBuilder.create()
      .withLocation(Нкэ)
      .withVertexShader(ResourceIdentifiers.core(Нк2))
      .withFragmentShader(ResourceIdentifiers.core(Нк6))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(Нк8)
      .build();
   private static final RenderPipeline ЕА = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нкю)
      .withDepthBias(1.0F, 1.0F)
      .withVertexShader(ResourceIdentifiers.core(Нкм))
      .withFragmentShader(ResourceIdentifiers.core(Нкь))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(Нки)
      .build();
   private static final RenderPipeline Ег = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(Нке)
      .withDepthBias(1.0F, 1.0F)
      .withVertexShader(ResourceIdentifiers.core(НкМ))
      .withFragmentShader(ResourceIdentifiers.core(Нкч))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(true)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .withSampler(Нкп)
      .build();
   private static final RenderPipeline ЕЖ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(НкЫ)
      .withVertexShader(ResourceIdentifiers.core(Нк诶))
      .withFragmentShader(ResourceIdentifiers.core(НкБ))
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build();
   private static final RenderPipeline ЕЭ = RenderPipelineBuilder.create()
      .withLocation(Нк西)
      .withVertexShader(ResourceIdentifiers.core(НкК))
      .withFragmentShader(ResourceIdentifiers.core(Нк弟))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(НкО)
      .build();
   private static final RenderPipeline ЕЙ = RenderPipelineBuilder.create(RenderPipelinesAccessor.getPositionColorSnippet())
      .withLocation(НкВ)
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.DEBUG_LINES)
      .build();
   private static final RenderPipeline ЕФ = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
      .withLocation(НкЬ)
      .withUniform(НкУ, UniformType.UNIFORM_BUFFER)
      .withVertexShader(ResourceIdentifiers.core(Нкб))
      .withFragmentShader(ResourceIdentifiers.core(НкС))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.ADDITIVE)
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
      .build();
   private static String Щю = "";
   private static final List<Vector3f> ЕЗ = new ArrayList<>();
   private static final float[][] с = new float[][]{
      {0.0F, 1.5F, 0.0F}, {0.0F, -1.5F, 0.0F}, {1.0F, 0.0F, 0.0F}, {-1.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 1.0F}, {0.0F, 0.0F, -1.0F}
   };
   private static final int[][] Н = new int[][]{{0, 4, 2}, {0, 3, 4}, {0, 5, 3}, {0, 2, 5}, {1, 2, 4}, {1, 4, 3}, {1, 3, 5}, {1, 5, 2}};
   private static final float[] field_43e__floatArray1 = new float[]{1.0F, 0.8F, 0.6F, 0.9F, 0.7F, 0.5F, 0.4F, 0.6F};
   private static int field_430_5f__int = Integer.MIN_VALUE;
   private static final List<Vector3f> ЕН = new ArrayList<>();
   private static int field_430_30__int = Integer.MIN_VALUE;
   private static final Random field_5fc5__Random_6a59f = new Random();
   private static final List<TargetHighlightRenderer.LightningState> field_415_429__List_1wvunsu = new ArrayList<>();
   private static final LinkedList<Vec3>[] field_417__LinkedList_1giojbArray1 = new LinkedList[]{
      new LinkedList(), new LinkedList(), new LinkedList(), new LinkedList(), new LinkedList()
   };
   private static final List<TargetHighlightRenderer.TimedHighlight> field_415_430__List_1wvunsu = new ArrayList<>();
   private static final long ЗЬ = System.currentTimeMillis();
   private static long ЗУ = System.nanoTime();
   private static int field_430_443__int = -1;
   private static int field_430_49__int = -11486721;
   private static float а衣 = 1.2F;
   private static String Щм = Нкц;
   private static String Щь = Н3Е;
   private static final double[] field_5fc5__doubleArray1 = в(true);
   private static final double[] field_41f__doubleArray1 = в(false);
   private static float field_430_49__float = 1.0F;
   private static int field_441_415__int = Integer.MIN_VALUE;
   private static int field_441_417__int = 3;
   private static boolean НБ = true;
   private static String Щи = Н3Н;
   private static String Ще = Н3Щ;
   private static String ЩМ = Н3а;
   private static boolean Н弟 = true;
   private static String Щч = "";
   private static final List<TargetHighlightRenderer.HighlightOrigin> field_415_441__List_1wvunsu = new ArrayList<>();
   private static int field_441_41d__int = Integer.MIN_VALUE;
   private static String Щп = "";
   private static String ЩЫ = "";
   private static final LinkedList<TargetHighlightRenderer.OrbitParticle> field_417__LinkedList_1giojb = new LinkedList<>();
   private static int field_441_429__int = Integer.MIN_VALUE;
   private static final List<TargetHighlightRenderer.AnimatedHighlightState> field_415_445__List_1wvunsu = new ArrayList<>();
   private static final List<TargetHighlightRenderer.PolylineState> field_415_5fc5__List_1wvunsu = new ArrayList<>();
   private static int сл = Integer.MIN_VALUE;
   private static float field_441_41d__float = 12.0F;
   private static boolean НЬ = true;
   private static int сД = -1;
   private static final float Нкд = 1.5F;
   private static final float НкИ = -1.5F;
   private static final float Нк9 = -1.0F;
   private static final float Нкк = -1.0F;
   private static final float Нк3 = 0.8F;
   private static final float Нк衣 = 0.6F;
   private static final float НкХ = 0.9F;
   private static final float Нк1 = 0.7F;
   private static final float Нкн = 0.5F;
   private static final float Нк_ = 0.4F;
   private static final float Нк0 = 0.6F;
   private static final int Нку = Integer.MIN_VALUE;
   private static final int НкI = Integer.MIN_VALUE;
   private static final int Нкы = -11486721;
   private static final float Нкш = 1.2F;
   private static float field_441_429__float = 1.0F;
   private static final ResourceLocation field_43e__Identifier_1cexznr = ResourceIdentifiers.image(Н3ф);
   private static final int Н3З = Integer.MIN_VALUE;
   private static final RenderPipeline ЕЮ = GlowBillboardGeometry.createPipeline(Н3л, CompareOp.GREATER_THAN_OR_EQUAL);
   private static final RenderPipeline Еъ = GlowBillboardGeometry.createPipeline(Н3Д, CompareOp.ALWAYS_PASS);
   private static float field_441_441__float = 0.2F;
   private static final int Н3с = Integer.MIN_VALUE;
   private static final int Н3х = Integer.MIN_VALUE;
   private static final int Н3必 = Integer.MIN_VALUE;
   private static final float Н3П = 12.0F;
   private static int сз = 14;
   private static boolean НИ = true;
   private static int ср = Integer.MIN_VALUE;
   private static final float Н3Ш = 0.2F;
   private static final int Н3Р = Integer.MIN_VALUE;

   public static boolean ЭМ() {
      return НУ;
   }

   private static BufferBuilder method_432__BufferBuilder_3vl8vv() {
      return ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
   }

   private static void в(BufferBuilder var0, BufferBuilder var1, RenderPipeline var2) {
      в(var0, var1, var2, -1);
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, float var5, boolean var6) {
      if (!(var4 <= 0.01F)) {
         if (field_441_415__int != var2.getId()) {
            field_441_415__int = var2.getId();
            field_430_49__float = 1.0F;
            field_430_44b__float = 0.0F;
            Н诶 = false;
         }

         boolean var7 = var6 && var2.hurtTime > 7;
         if (var7 && !Н诶) {
            field_430_49__float = 0.0F;
            Н诶 = true;
         } else if (!var7) {
            Н诶 = false;
         }

         if (field_430_49__float < 1.0F) {
            field_430_49__float = Math.min(1.0F, field_430_49__float + var5 / 1.0F);
         }

         field_430_44b__float = М(field_430_44b__float, Ы(field_430_49__float), var5 / 0.12F);
         float var8 = field_430_44b__float;
         З诶 += (double)(var5 * var8) * 9.0;
         Vec3 var9 = var1.subtract(MC.gameRenderer.mainCamera().position());
         double var10 = var9.x;
         double var12 = var9.y + (double)var2.getBbHeight() * 0.5;
         double var14 = var9.z;
         long var16 = System.currentTimeMillis();
         int var18 = ColorUtils.lerpRgbaVector(var3, -1, var8 * 0.65F);
         int var19 = Х(var18, Math.min(1.0F, var4 * (1.0F + var8)));
         int var20 = Х(var18, var4 * 0.45F);
         double var21 = 0.7 * (1.0 + 1.15 * (double)var8);
         float var23 = 1.0F * (1.0F + 0.18F * var8);
         Matrix4f var24 = var0.getPoseStack().last().pose();
         BufferBuilder var25 = method_432__BufferBuilder_3vl8vv();

         for (int var26 = 0; var26 < 3; var26++) {
            в(var25, var24, var10, var12, var14, var16, var21, var23, var8, var19, var20, var26);
         }

         if (var8 > 0.001F) {
            в(var25, var24, var10, var12, var14, var18, var4 * var8);
            в(var25, var24, var10, var12, var14, 0.8F * var8, Х(var18, var4 * var8 * 0.5F));
         }

         в(var25, щ, true);
      }
   }

   private static Matrix4f в(Matrix4f var0, float var1, float var2, float var3, float var4) {
      Matrix4f var5 = new Matrix4f(var0);
      var5.translate(var1, var2, var4);
      var5.rotate(var3, 0.0F, 1.0F, 0.0F);
      var5.translate(-var1, -var2, 0.0F);
      return var5;
   }

   private static void в(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, int var6) {
      в(var0, var1, (float)var2.x, (float)var2.y, (float)var2.z, 0.0F, 0.0F, var6);
      в(var0, var1, (float)var3.x, (float)var3.y, (float)var3.z, 1.0F, 0.0F, var6);
      в(var0, var1, (float)var4.x, (float)var4.y, (float)var4.z, 1.0F, 1.0F, var6);
      в(var0, var1, (float)var5.x, (float)var5.y, (float)var5.z, 0.0F, 1.0F, var6);
   }

   public static void в(
      float var0, String var1, int var2, boolean var3, String var4, String var5, boolean var6, String var7, boolean var8, boolean var9, String var10
   ) {
      а衣 = Mth.clamp(var0, 0.1F, 5.0F);
      Щм = var1 != null && !var1.isEmpty() ? var1 : Нп6;
      Щь = var10 != null && !var10.isEmpty() ? var10 : Нп8;
      field_441_417__int = Mth.clamp(var2, 2, 4);
      НБ = var3;
      Щи = var4 != null && !var4.isEmpty() ? var4 : Нпю;
      Ще = var5 != null && !var5.isEmpty() ? var5 : Нпм;
      Н西 = var6;
      ЩМ = var7 != null && !var7.isEmpty() ? var7 : Нпь;
      НК = var8;
      Н弟 = var9;
   }

   private static float в(TargetHighlightRenderer.AnimatedHighlightState var0, long var1, float var3) {
      float var4 = (float)(var1 - var0.field_897f__long) / (float)var0.К;
      if (!(var4 < 0.0F) && !(var4 > 1.0F)) {
         float var5 = д(Mth.clamp(var4 / 0.12F, 0.0F, 1.0F));
         float var6 = 1.0F - Т(Mth.clamp((var4 - 0.78F) / 0.22F, 0.0F, 1.0F));
         float var7 = 0.92F + 0.08F * Э((int)((var1 - var0.field_897f__long) / 90L) + 1, var0.Еб);
         return var3 * var5 * var6 * var7;
      } else {
         return 0.0F;
      }
   }

   private static float М(int var0) {
      float var1 = (float)Math.sin((double)((float)var0 * 12.9898F)) * 43758.547F;
      return var1 - (float)Math.floor((double)var1);
   }

   private static void в(
      BufferBuilder var0, PoseStack var1, float var2, float var3, float var4, float var5, int var6, int var7, float var8, int var9, float var10, boolean var11
   ) {
      var1.pushPose();
      var1.translate(var2, var3, var4);
      float var12 = var10 * 0.5F;
      float var13 = -var2;
      float var14 = var12 - var3;
      float var15 = -var4;
      float var16 = var13 * var13 + var14 * var14 + var15 * var15;
      if (var16 > 1.0E-8F) {
         float var17 = 1.0F / (float)Math.sqrt((double)var16);
         float var18 = Mth.clamp(var14 * var17, -1.0F, 1.0F);
         float var19 = (float)Math.toDegrees(Math.atan2((double)var13, (double)var15));
         float var20 = -((float)Math.toDegrees(Math.asin((double)var18)));
         var1.mulPose(Axis.YP.rotationDegrees(var19));
         var1.mulPose(Axis.XP.rotationDegrees(var20));
      }

      var1.mulPose(Axis.ZP.rotationDegrees(var8));
      var1.scale(var5 * 1.3F, var5 * 1.3F, var5 * 1.3F);
      Matrix4f var29 = var1.last().pose();
      float var30 = 0.92F + Я(var9, 1.7F) * 0.16F;
      float var31 = 0.54F * var30;
      float var32 = 0.76F * (0.92F + Я(var9, 4.3F) * 0.16F);
      float var21 = 1.12F * (0.92F + Я(var9, 8.1F) * 0.12F);
      float var22 = (Я(var9, 12.6F) - 0.5F) * 0.07F;
      float var23 = (Я(var9, 17.2F) - 0.5F) * 0.07F;
      int var24 = ColorUtils.alpha(var6);
      int var25 = ColorUtils.packArgb(ColorUtils.red(var7), ColorUtils.green(var7), ColorUtils.blue(var7), (double)var24);
      int var26 = var11 ? method_418__int(var6, 0.58F) : var6;
      int var27 = var11 ? method_418__int(var25, 0.42F) : var25;
      int var28 = var11 ? method_418__int(var6, 0.18F) : var6;
      в(var0, var29, var22, var23, var32, -var31, 0.0F, 0.0F, 0.0F, var31, 0.0F, var26, var28, var28);
      в(var0, var29, var22, var23, var32, 0.0F, var31, 0.0F, var31, 0.0F, 0.0F, var26, var28, var28);
      в(var0, var29, var22, var23, var32, var31, 0.0F, 0.0F, 0.0F, -var31, 0.0F, var26, var28, var28);
      в(var0, var29, var22, var23, var32, 0.0F, -var31, 0.0F, -var31, 0.0F, 0.0F, var26, var28, var28);
      в(var0, var29, -var22 * 0.45F, -var23 * 0.45F, -var21, 0.0F, var31, 0.0F, -var31, 0.0F, 0.0F, var27, var28, var28);
      в(var0, var29, -var22 * 0.45F, -var23 * 0.45F, -var21, var31, 0.0F, 0.0F, 0.0F, var31, 0.0F, var27, var28, var28);
      в(var0, var29, -var22 * 0.45F, -var23 * 0.45F, -var21, 0.0F, -var31, 0.0F, var31, 0.0F, 0.0F, var27, var28, var28);
      в(var0, var29, -var22 * 0.45F, -var23 * 0.45F, -var21, -var31, 0.0F, 0.0F, 0.0F, -var31, 0.0F, var27, var28, var28);
      var1.popPose();
   }

   private static void в(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var0.addVertex(var1, var2, var3, var4).setColor(var8.x, var8.y, var8.z, var8.w);
      var0.addVertex(var1, var5, var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private static int в(int var0, int var1, int var2, boolean var3) {
      int var4 = (int)((System.currentTimeMillis() / 4L + (long)var2) % 360L);
      if (var4 >= 180) {
         var4 = 360 - var4;
      }

      int var5 = ColorUtils.lerpRgbaVector(var0, var1, (float)var4 / 180.0F);
      return var3 ? method_418__int(var5, 0.85F) : var5;
   }

   private static void в(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, double var5, int var7, int var8, int var9) {
      for (int var10 = 0; var10 < var7; var10++) {
         double var11 = (-Math.PI / 2) + Math.PI * (double)var10 / (double)var7;
         double var13 = (-Math.PI / 2) + Math.PI * (double)(var10 + 1) / (double)var7;

         for (int var15 = 0; var15 < var8; var15++) {
            double var16 = (Math.PI * 2) * (double)var15 / (double)var8;
            double var18 = (Math.PI * 2) * (double)(var15 + 1) / (double)var8;
            Vec3 var20 = ч(var4, var5, var11, var16);
            Vec3 var21 = ч(var4, var5, var11, var18);
            Vec3 var22 = ч(var4, var5, var13, var18);
            Vec3 var23 = ч(var4, var5, var13, var16);
            в(var0, var1, Э(var20, var2, var3), Э(var21, var2, var3), Э(var22, var2, var3), Э(var23, var2, var3), var9);
         }
      }
   }

   private static void ч(BufferBuilder var0, ResourceLocation var1) {
      в(var0, var1, false, НЬ ? field_415_430__RenderPipeline_1e5847u : field_415_441__RenderPipeline_1e5847u);
   }

   private static void в(double var0, double var2, double var4, long var6, float var8) {
      long var9 = System.currentTimeMillis();
      if (var9 - ЗИ >= 25L) {
         ЗИ = var9;
         double var11 = 0.15 * (double)var6 / 25.0;
         в(var0, var2, var4, var11, 1.0, 1.0, -1.0, 0.2F, var8);
         в(var0, var2, var4, var11, -1.0, 1.0, -1.0, 0.2F, var8);
         в(var0, var2, var4, var11, -1.0, -1.0, 1.0, 0.2F, var8);
      }
   }

   private static float К(float var0) {
      float var1 = Mth.clamp(var0, 0.0F, 1.0F) - 1.0F;
      return 1.0F + 2.70158F * var1 * var1 * var1 + 1.70158F * var1 * var1;
   }

   private static double[] в(boolean var0) {
      double[] var1 = new double[73];

      for (int var2 = 0; var2 <= 72; var2++) {
         double var3 = Math.toRadians((double)var2 * 5.0);
         var1[var2] = var0 ? Math.cos(var3) : Math.sin(var3);
      }

      return var1;
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, float var6) {
      float var7 = var5 * 0.65F;
      if (!(var7 <= 0.01F)) {
         Vec3 var8 = MC.gameRenderer.mainCamera().position();
         float var9 = var2.getBbHeight();
         long var10 = Math.max(1L, Math.round(1550.0 / (double)а衣));
         double var12 = (double)(System.currentTimeMillis() % var10) / (double)var10 * Math.PI * 2.0;
         float var14 = 0.0F;
         if (НБ && var2.hurtTime > 0) {
            var14 = Mth.clamp(((float)var2.hurtTime - var6) / 10.0F, 0.0F, 1.0F);
         }

         float var15 = var2.getBbWidth() * 0.25F;
         float var16 = var2.getBbWidth() + var15 - var15 * var7;
         float var17 = (float)(var1.x - var8.x);
         float var18 = (float)(var1.y - var8.y);
         float var19 = (float)(var1.z - var8.z);
         float var20 = var18 + var9 * (float)(0.5 + 0.5 * Math.cos(var12));
         float var21 = (float)(Math.sin(var12) * (double)var9 * 0.2875);
         Matrix4f var22 = var0.getPoseStack().last().pose();
         BufferBuilder var23 = method_432__BufferBuilder_3vl8vv();
         byte var24 = 2;
         float var25 = 0.005F;
         float var26 = 0.008F;

         for (int var27 = 0; var27 < var24; var27++) {
            float var28 = var20 + var25 / (float)var24 * (float)var27;
            float var29 = var7 * (1.0F - (float)var27 / (float)var24 * 0.3F);
            int var30 = var27 * 10;

            for (int var31 = 0; var31 < 360; var31 += 5) {
               int var32 = var31 / 5;
               int var33 = в(var3, var4, var31 * 5 + var30, var14, 0.75F);
               Vector4f var34 = ColorUtils.normalizedArgb(Х(var33, var29));
               float var35 = var17 + (float)(field_5fc5__doubleArray1[var32] * (double)var16);
               float var36 = var19 + (float)(field_41f__doubleArray1[var32] * (double)var16);
               float var37 = var17 + (float)(field_5fc5__doubleArray1[var32 + 1] * (double)var16);
               float var38 = var19 + (float)(field_41f__doubleArray1[var32 + 1] * (double)var16);
               float var39 = var37 - var35;
               float var40 = var38 - var36;
               float var41 = Mth.sqrt(var39 * var39 + var40 * var40);
               float var42 = var41 == 0.0F ? var26 : -var40 / var41 * var26;
               float var43 = var41 == 0.0F ? 0.0F : var39 / var41 * var26;
               в(var23, var22, var35 + var42, var28, var36 + var43, 0.0F, 0.0F, var34);
               в(var23, var22, var37 + var42, var28, var38 + var43, 0.0F, 1.0F, var34);
               в(var23, var22, var37 - var42, var28, var38 - var43, 1.0F, 1.0F, var34);
               в(var23, var22, var35 - var42, var28, var36 - var43, 1.0F, 0.0F, var34);
            }
         }

         for (int var44 = 0; var44 < 360; var44 += 5) {
            int var45 = var44 / 5;
            int var46 = в(var3, var4, var44 * 20, var14, 0.65F);
            int var47 = в(var3, var4, (var44 + 5) * 20, var14, 0.65F);
            Vector4f var48 = ColorUtils.normalizedArgb(Х(var46, var7));
            Vector4f var49 = ColorUtils.normalizedArgb(Х(var46, 0.0F));
            Vector4f var50 = ColorUtils.normalizedArgb(Х(var47, var7));
            Vector4f var51 = ColorUtils.normalizedArgb(Х(var47, 0.0F));
            float var52 = var17 + (float)(field_5fc5__doubleArray1[var45] * (double)var16);
            float var53 = var19 + (float)(field_41f__doubleArray1[var45] * (double)var16);
            float var54 = var17 + (float)(field_5fc5__doubleArray1[var45 + 1] * (double)var16);
            float var55 = var19 + (float)(field_41f__doubleArray1[var45 + 1] * (double)var16);
            float var56 = var20 + var21;
            в(var23, var22, var52, var20, var53, 0.0F, 0.0F, var48);
            в(var23, var22, var52, var56, var53, 0.0F, 1.0F, var49);
            в(var23, var22, var54, var56, var55, 1.0F, 1.0F, var51);
            в(var23, var22, var54, var20, var55, 1.0F, 0.0F, var50);
         }

         ч(var23, Ер);
      }
   }

   private static float о(float var0, float var1) {
      float var2 = 0.0F;
      float var3 = 0.5F;
      float var4 = 1.0F;

      for (int var5 = 0; var5 < 4; var5++) {
         var2 += ы(var0 * var4, var1 * var4) * var3;
         var4 *= 2.03F;
         var3 *= 0.5F;
      }

      return Mth.clamp(var2, 0.0F, 1.0F);
   }

   private static TextureTarget Э(int var0, int var1) {
      if (field_4f__TextureTarget_1m9mgy2 == null) {
         field_4f__TextureTarget_1m9mgy2 = new TextureTarget(НЬЭ, var0, var1, true, GpuFormat.RGBA8_UNORM);
      } else if (field_4f__TextureTarget_1m9mgy2.width != var0 || field_4f__TextureTarget_1m9mgy2.height != var1) {
         field_4f__TextureTarget_1m9mgy2.resize(var0, var1);
      }

      return field_4f__TextureTarget_1m9mgy2;
   }

   private static float ы(float var0, float var1) {
      int var2 = (int)Math.floor((double)var0) & 0xFF;
      int var3 = (int)Math.floor((double)var1) & 0xFF;
      float var4 = var0 - (float)Math.floor((double)var0);
      float var5 = var1 - (float)Math.floor((double)var1);
      float var6 = Й(var4);
      float var7 = Й(var5);
      int var8 = з(var2) + var3;
      int var9 = з(var2) + var3 + 1;
      int var10 = з(var2 + 1) + var3;
      int var11 = з(var2 + 1) + var3 + 1;
      float var12 = Mth.lerp(var6, в(з(var8), var4, var5), в(з(var10), var4 - 1.0F, var5));
      float var13 = Mth.lerp(var6, в(з(var9), var4, var5 - 1.0F), в(з(var11), var4 - 1.0F, var5 - 1.0F));
      return Mth.clamp(Mth.lerp(var7, var12, var13) * 0.5F + 0.5F, 0.0F, 1.0F);
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5, boolean var7) {
      field_415_445__List_1wvunsu.removeIf(var2x -> var5 - var2x.field_897f__long > var2x.К);
      field_415_445__List_1wvunsu.removeIf(var0x -> var0x.Е西 < 1.0F);
      if (var7) {
         while (field_415_445__List_1wvunsu.size() < 2) {
            field_415_445__List_1wvunsu.add(в(var5 - (long)field_5fc5__Random_6a59f.nextInt(120)));
         }

         if (var5 - З3 >= 200L && field_415_445__List_1wvunsu.size() < 3) {
            field_415_445__List_1wvunsu.add(в(var5));
            З3 = var5;
         }
      }

      if (!field_415_445__List_1wvunsu.isEmpty() && !(var4 <= 0.01F)) {
         Vec3 var8 = var1.subtract(MC.gameRenderer.mainCamera().position());
         float var9 = Math.max(var2.getBbHeight(), 0.6F);
         float var10 = Math.max(var2.getBbWidth() * 0.5F, 0.2F);
         float var11 = var10 + 0.38F;
         Matrix4f var12 = var0.getPoseStack().last().pose();
         PoseStack var13 = var0.getPoseStack();
         int var14 = method_418__int(var3, 0.45F);
         int var15 = method_418__int(var3, 0.85F);
         ArrayList var16 = new ArrayList(field_415_445__List_1wvunsu.size());
         float[] var17 = new float[field_415_445__List_1wvunsu.size()];

         for (int var18 = 0; var18 < field_415_445__List_1wvunsu.size(); var18++) {
            TargetHighlightRenderer.AnimatedHighlightState var19 = field_415_445__List_1wvunsu.get(var18);
            float var20 = в(var19, var5, var4);
            var17[var18] = var20;
            ArrayList var21 = new ArrayList(28);
            if (var20 > 0.02F) {
               int var22 = (int)((var5 - var19.field_897f__long) / 90L);
               в(var19, var8, var9, var11, var22, var21);
            }

            var16.add(var21);
         }

         BufferBuilder var26 = method_432__BufferBuilder_3vl8vv();

         for (int var27 = 0; var27 < field_415_445__List_1wvunsu.size(); var27++) {
            float var29 = var17[var27];
            List var32 = (List)var16.get(var27);
            if (!(var29 <= 0.02F) && var32.size() >= 2) {
               TargetHighlightRenderer.AnimatedHighlightState var35 = field_415_445__List_1wvunsu.get(var27);

               for (int var23 = 0; var23 < var32.size(); var23++) {
                  Vec3 var24 = (Vec3)var32.get(var23);
                  float var25 = ч(var23, var32.size()) * var35.ЕВ;
                  в(var26, var13, var24.x, var24.y, var24.z, 0.38F * var25, Х(var3, var29 * 0.14F));
                  в(var26, var13, var24.x, var24.y, var24.z, 0.2F * var25, Х(var14, var29 * 0.22F));
               }
            }
         }

         в(var26, Ч, false, ЕА);
         BufferBuilder var28 = method_432__BufferBuilder_3vl8vv();

         for (int var30 = 0; var30 < field_415_445__List_1wvunsu.size(); var30++) {
            float var33 = var17[var30];
            List var36 = (List)var16.get(var30);
            if (!(var33 <= 0.02F) && var36.size() >= 2) {
               float var38 = 0.14F * field_415_445__List_1wvunsu.get(var30).ЕВ;
               в(var28, var12, var36, var38 * 2.2F, Х(var3, var33 * 0.55F));
               в(var28, var12, var36, var38 * 1.35F, Х(var14, var33 * 0.75F));
            }
         }

         в(var28, щ, false, ЕА);
         BufferBuilder var31 = method_432__BufferBuilder_3vl8vv();

         for (int var34 = 0; var34 < field_415_445__List_1wvunsu.size(); var34++) {
            float var37 = var17[var34];
            List var39 = (List)var16.get(var34);
            if (!(var37 <= 0.02F) && var39.size() >= 2) {
               float var40 = 0.14F * field_415_445__List_1wvunsu.get(var34).ЕВ;
               в(var31, var12, var39, var40, Х(var15, var37));
               в(var31, var12, var39, var40 * 0.45F, Х(-1, var37));
            }
         }

         в(var31, щ, false, ЕА);
      }
   }

   private static void в(Vec3[] var0, int var1, int var2, double var3, Random var5) {
      if (var2 - var1 > 1) {
         int var6 = var1 + var2 >>> 1;
         Vec3 var7 = var0[var1];
         Vec3 var8 = var0[var2];
         Vec3 var9 = var7.add(var8).scale(0.5);
         Vec3 var10 = var8.subtract(var7);
         if (var10.lengthSqr() < 1.0E-8) {
            var0[var6] = var9;
         } else {
            Vec3 var11 = var10.cross(new Vec3(0.0, 1.0, 0.0));
            if (var11.lengthSqr() < 1.0E-8) {
               var11 = var10.cross(new Vec3(1.0, 0.0, 0.0));
            }

            if (var11.lengthSqr() < 1.0E-8) {
               var11 = new Vec3(1.0, 0.0, 0.0);
            }

            var11 = var11.normalize();
            Vec3 var12 = var10.cross(var11);
            if (var12.lengthSqr() < 1.0E-8) {
               var12 = new Vec3(0.0, 1.0, 0.0);
            } else {
               var12 = var12.normalize();
            }

            double var13 = (var5.nextDouble() - 0.5) * 2.0 * var3;
            double var15 = (var5.nextDouble() - 0.5) * var3 * 0.55;
            var0[var6] = var9.add(var11.scale(var13)).add(var12.scale(var15));
            в(var0, var1, var6, var3 * 0.52, var5);
            в(var0, var6, var2, var3 * 0.52, var5);
         }
      }
   }

   private static int method_418__int(int var0, float var1) {
      var1 = Mth.clamp(var1, 0.0F, 1.0F);
      return ColorUtils.packArgb(
         Math.round((float)Mth.lerpInt(var1, ColorUtils.red(var0), 255)),
         Math.round((float)Mth.lerpInt(var1, ColorUtils.green(var0), 255)),
         Math.round((float)Mth.lerpInt(var1, ColorUtils.blue(var0), 255)),
         (double)ColorUtils.alpha(var0)
      );
   }

   private static float Ы(float var0) {
      if (!(var0 <= 0.0F) && !(var0 >= 1.0F)) {
         return var0 < 0.22F ? Т(var0 / 0.22F) : Т(1.0F - (var0 - 0.22F) / 0.78F);
      } else {
         return 0.0F;
      }
   }

   private static void в(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, float var5, int var6) {
      ч(var0, var1, var2, var3, var4, var5 * 2.0F / 0.82F, var6);
   }

   public static void в(WorldRenderEvent var0, LivingEntity var1, String var2, int var3, int var4) {
      if (Нд && Н弟 && (var2.equals(Нп西) || var2.equals(НпК) || var2.equals(Нп弟) || var2.equals(НпО)) && (var1 != null && var1.isAlive() || ЭХ())) {
         SurfaceLightingRenderer.captureScene();
      }

      if (Нд && ъ(var2)) {
         field_417__WorldRenderEvent_1ps3pym = var0;
         ф = var1;
         Щ诶 = var2;
         сШ = var3;
         сР = var4;
      } else {
         long var5 = System.currentTimeMillis();
         float var7 = field_417_41e__long == 0L ? 0.0F : Math.min(0.1F, (float)(var5 - field_417_41e__long) / 1000.0F);
         field_417_41e__long = var5;
         boolean var8 = var1 != null && var1.isAlive();
         if (var8) {
            field_430_443__int = var3;
            field_430_49__int = var4;
         }

         boolean var9 = var2.equals(НпУ) && Щм.equals(Нпб);
         float var10 = var9 ? 1.0F : (!var8 && var2.equals(НпС) ? 1.05F : 0.3F);
         ад = М(ад, var8 ? 1.0F : 0.0F, var7 / var10);
         if (var8) {
            field_41f__LivingEntity_2zo57r = var1;
         }

         if (!Щю.equals(var2)) {
            if (Нп9.equals(Щю) && Нпк.equals(ЩЫ)) {
               LightningTargetRenderer.Iс();
            }

            if (Нп3.equals(Щю)) {
               TargetScanRenderer.release();
            }

            if (Нп衣.equals(Щю)) {
               TargetBladeRenderer.ил();
            }

            аИ = 0.0F;
            ЕН.clear();
            field_430_30__int = Integer.MIN_VALUE;
            ЕЗ.clear();
            field_430_5f__int = Integer.MIN_VALUE;
            field_415_429__List_1wvunsu.clear();
            field_417_412__long = 0L;
            field_415_445__List_1wvunsu.clear();
            З3 = 0L;
            field_415_5fc5__List_1wvunsu.clear();
            ЗХ = 0L;
            Х必();
            field_415_430__List_1wvunsu.clear();
            Зь = 0.0;
            сл = Integer.MIN_VALUE;
            НУ = false;
            field_441_430__float = 0.0F;
            Нб = false;
            НС = false;
            ЗБ = 0.0;
            З西 = 0.0;
            ЗК = 0.0;
            З弟 = 0.0;
            field_417_41e__double = 0.0;
            field_417_412__double = 0.0;
            Щч = "";
            Щп = "";
            ЩЫ = "";
            field_417__LinkedList_1giojb.clear();
            ЗИ = 0L;
            field_441_429__int = Integer.MIN_VALUE;
            Хя();
            Х9();
            Щю = var2;
         }

         boolean var11 = var2.equals(Нп0) && Ще.equals(Нпу);
         float var12 = ЗС == 0L ? 0.0F : (float)(var5 - ЗС) / 1000.0F;
         if (var11) {
            field_430_448__float = field_430_448__float
               + ((var8 ? 1.0F : 0.0F) - field_430_448__float) * (float)Math.sin((double)Math.min(var12 / 0.15F, 1.0F) * Math.PI / 2.0);
            ад = field_430_448__float;
            ЗС = var5;
         } else {
            ЗС = 0L;
            field_430_448__float = 0.0F;
            field_430_446__float = 0.0F;
         }

         if (field_41f__LivingEntity_2zo57r != null && !(ад <= (var11 ? 0.001F : 0.01F))) {
            аИ += var7;
            float var13 = var0.getDeltaTracker().getGameTimeDeltaPartialTick(true);
            Vec3 var14 = new Vec3(
               Mth.lerp((double)var13, field_41f__LivingEntity_2zo57r.xo, field_41f__LivingEntity_2zo57r.getX()),
               Mth.lerp((double)var13, field_41f__LivingEntity_2zo57r.yo, field_41f__LivingEntity_2zo57r.getY()),
               Mth.lerp((double)var13, field_41f__LivingEntity_2zo57r.zo, field_41f__LivingEntity_2zo57r.getZ())
            );
            float var15 = field_41f__LivingEntity_2zo57r.hurtDuration <= 0
               ? 0.0F
               : Mth.clamp((float)field_41f__LivingEntity_2zo57r.hurtTime / (float)field_41f__LivingEntity_2zo57r.hurtDuration, 0.0F, 1.0F);
            int var16 = НБ ? ColorUtils.lerpRgbaVector(var3, -65536, var15) : var3;
            int var17 = НБ ? ColorUtils.lerpRgbaVector(var4, -65536, var15) : var4;
            float var18 = var11 ? ад : Т(ад);
            SurfaceLightingRenderer.beginCollection(
               Н弟 && (var2.equals(НЫс) || var2.equals(НЫх) || var2.equals(НЫ必) || var2.equals(НЫП)), var0.getPoseStack().last().pose()
            );

            try {
               byte var22;
               label529:
               switch (var2) {
                  case "Кольцо":
                     if (НЫЭ.equals(Щм)) {
                        float var29 = var8 ? д(ад) : 1.0F - (1.0F - ад) * (1.0F - ад);
                        М(var0, var14, field_41f__LivingEntity_2zo57r, в(field_41f__LivingEntity_2zo57r, var3, var7, var5), var29);
                        return;
                     } else {
                        if (НЫЙ.equals(Щм)) {
                           в(var0, var14, field_41f__LivingEntity_2zo57r, var3, var4, var18, var13);
                        } else {
                           т(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18);
                        }

                        return;
                     }
                  case "Обруч":
                     Я(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18);
                     return;
                  case "Призраки":
                     if (!Щч.equals(Щи)) {
                        Х必();
                        field_415_430__List_1wvunsu.clear();
                        Зь = 0.0;
                        field_417__LinkedList_1giojb.clear();
                        ЗИ = 0L;
                        field_441_429__int = Integer.MIN_VALUE;
                        Хя();
                        Х9();
                        Щч = Щи;
                     }

                     String var28 = Щи;
                     switch (var28) {
                        case "Тип 2":
                           в(var0, var14, field_41f__LivingEntity_2zo57r, var16, var17, var18);
                           return;
                        case "Тип 3":
                           ч(var0, var14, field_41f__LivingEntity_2zo57r, var16, var17, var18);
                           return;
                        case "Тип 4":
                           в(var0, var14, field_41f__LivingEntity_2zo57r, var16, var17, var8);
                           return;
                        case "Тип 5":
                           ч(var0, var14, field_41f__LivingEntity_2zo57r, var16, var17, ад, var13);
                           return;
                        case "Тип 6":
                           в(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18);
                           return;
                        case "Тип 7":
                           ч(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18);
                           return;
                        case "Тип 8":
                           в(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18, var7, var8);
                           return;
                        case "Тип 9":
                           Х(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18);
                           return;
                        default:
                           в(var0, var14, var16, var18);
                           return;
                     }
                  case "Кристалики":
                     if (!Щп.equals(Ще)) {
                        ЕН.clear();
                        field_430_30__int = Integer.MIN_VALUE;
                        ЕЗ.clear();
                        field_430_5f__int = Integer.MIN_VALUE;
                        Щп = Ще;
                     }

                     String var26 = Ще;
                     var22 = -1;
                     switch (var26.hashCode()) {
                        case 1010305147:
                           if (var26.equals("Тип 2")) {
                              var22 = 0;
                           }
                           break label529;
                        case 1010305148:
                           if (var26.equals("Тип 3")) {
                              var22 = 1;
                           }
                           break label529;
                        case 1010305149:
                           if (var26.equals("Тип 4")) {
                              var22 = 2;
                           }
                        default:
                           break label529;
                     }
                  case "Ромбики":
                     ч(var0, var14, field_41f__LivingEntity_2zo57r, var16, var4, var18, var5);
                     return;
                  case "Молнии":
                     try {
                        if (!ЩЫ.equals(ЩМ)) {
                           if (НЫй.equals(ЩЫ)) {
                              LightningTargetRenderer.Iс();
                           }

                           field_415_429__List_1wvunsu.clear();
                           field_415_445__List_1wvunsu.clear();
                           field_415_5fc5__List_1wvunsu.clear();
                           field_417_412__long = 0L;
                           З3 = 0L;
                           ЗХ = 0L;
                           ЩЫ = ЩМ;
                        }

                        if (НЫЯ.equals(ЩМ)) {
                           в(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18, var5, var8, var15);
                           return;
                        } else {
                           if (НЫЦ.equals(ЩМ)) {
                              LightningTargetRenderer.弟(MC.gameRenderer.mainCamera(), var13, field_41f__LivingEntity_2zo57r, var18, var3, НБ, НК ? НЫ4 : НЫя);
                           } else {
                              ч(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18, var5, var8);
                           }

                           return;
                        }
                     } catch (Throwable var261) {
                        var261.printStackTrace();
                        field_415_429__List_1wvunsu.clear();
                        field_415_445__List_1wvunsu.clear();
                        field_415_5fc5__List_1wvunsu.clear();
                        field_417_412__long = 0L;
                        З3 = 0L;
                        ЗХ = 0L;
                        return;
                     }
                  case "Куб":
                     в(var0, var14, field_41f__LivingEntity_2zo57r, var16, ад, var7, var8, var15);
                     return;
                  case "Квадрат":
                     Э(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18);
                     return;
                  case "Скан":
                     TargetScanRenderer.render(var0, field_41f__LivingEntity_2zo57r, var14, var16, var18);
                     return;
                  case "Клинки":
                     TargetBladeRenderer.ч(var0, field_41f__LivingEntity_2zo57r, var14, var16, var17, var18);
                     return;
                  case "Треугольник":
                     в(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18, var5);
                     return;
                  case "Пентограмма":
                     в(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18, var15);
                     return;
                  default:
                     return;
               }

               switch (var22) {
                  case 0:
                     ч(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18, var5);
                     return;
                  case 1:
                     Э(var0, var14, field_41f__LivingEntity_2zo57r, var16, var18, var5);
                     return;
                  case 2:
                     в(var0, var14, field_41f__LivingEntity_2zo57r, var3, var18, var12, var5);
                     return;
                  default:
                     в(var0, var14, field_41f__LivingEntity_2zo57r, var16, var4, var18, var5);
                     return;
               }
            } finally {
               SurfaceLightingRenderer.composite(var0.getProjectionMatrix());
            }
         } else {
            if (!var8 && var2.equals(НЫН)) {
               TargetBladeRenderer.ил();
            }

            if (!var8) {
               field_41f__LivingEntity_2zo57r = null;
            }

            Х必();
            field_415_430__List_1wvunsu.clear();
            field_417__LinkedList_1giojb.clear();
            Х9();
         }
      }
   }

   private static float д(float var0) {
      float var1 = 1.0F - Mth.clamp(var0, 0.0F, 1.0F);
      return 1.0F - var1 * var1 * var1;
   }

   private static TargetHighlightRenderer.LightningState в(LivingEntity var0, Vec3 var1, long var2) {
      double var4 = Math.max((double)var0.getBbHeight(), 0.55);
      double var6 = Math.max((double)var0.getBbWidth() * 0.5, 0.18);
      double var8 = field_5fc5__Random_6a59f.nextDouble() * Math.PI * 2.0;
      double var10 = var6 * (0.2 + field_5fc5__Random_6a59f.nextDouble() * 0.55);
      double var12 = var4 * (0.2 + field_5fc5__Random_6a59f.nextDouble() * 0.55);
      Vec3 var14 = var1.add(Math.cos(var8) * var10, var12, Math.sin(var8) * var10);
      double var15 = var8 + (field_5fc5__Random_6a59f.nextDouble() - 0.5) * 1.25;
      double var17 = var6 + 0.9 + field_5fc5__Random_6a59f.nextDouble() * 1.6;
      double var19 = var4 + 2.4 + field_5fc5__Random_6a59f.nextDouble() * 2.6;
      Vec3 var21 = var1.add(Math.cos(var15) * var17, var19, Math.sin(var15) * var17);
      ArrayList var22 = new ArrayList();
      List<Vec3> var23 = ч(var21, var14, 4, 0.55 + field_5fc5__Random_6a59f.nextDouble() * 0.35);
      var22.add(new TargetHighlightRenderer.LightningBranch(var23, 1.0F, 0.0F));
      int var24 = 1 + field_5fc5__Random_6a59f.nextInt(3);

      for (int var25 = 0; var25 < var24; var25++) {
         int var26 = 3 + field_5fc5__Random_6a59f.nextInt(Math.max(1, var23.size() - 6));
         Vec3 var27 = var23.get(var26);
         Vec3 var28 = var14.subtract(var21);
         if (var28.lengthSqr() < 1.0E-6) {
            var28 = new Vec3(0.0, -1.0, 0.0);
         }

         var28 = var28.normalize();
         Vec3 var29 = var28.cross(new Vec3(0.0, 1.0, 0.0));
         if (var29.lengthSqr() < 1.0E-8) {
            var29 = new Vec3(1.0, 0.0, 0.0);
         }

         var29 = var29.normalize();
         Vec3 var30 = var29.scale(field_5fc5__Random_6a59f.nextBoolean() ? 1.0 : -1.0)
            .add(0.0, field_5fc5__Random_6a59f.nextDouble() * 0.5 - 0.35, 0.0)
            .normalize();
         double var31 = 0.55 + field_5fc5__Random_6a59f.nextDouble() * 1.0;
         Vec3 var33 = var27.add(var30.scale(var31)).add(var28.scale(0.15 + field_5fc5__Random_6a59f.nextDouble() * 0.4));
         float var34 = Mth.clamp((float)var26 / (float)(var23.size() - 1) * 0.5F, 0.05F, 0.5F);
         var22.add(
            new TargetHighlightRenderer.LightningBranch(
               ч(var27, var33, 3, 0.22 + field_5fc5__Random_6a59f.nextDouble() * 0.18), 0.45F + field_5fc5__Random_6a59f.nextFloat() * 0.3F, var34
            )
         );
      }

      if (field_5fc5__Random_6a59f.nextFloat() < 0.5F) {
         double var35 = var8 + Math.PI * (0.4 + field_5fc5__Random_6a59f.nextDouble() * 0.35) * (double)(field_5fc5__Random_6a59f.nextBoolean() ? 1 : -1);
         Vec3 var36 = var1.add(Math.cos(var35) * var6, var4 * (0.3 + field_5fc5__Random_6a59f.nextDouble() * 0.4), Math.sin(var35) * var6);
         var22.add(new TargetHighlightRenderer.LightningBranch(ч(var14, var36, 3, 0.16 + field_5fc5__Random_6a59f.nextDouble() * 0.12), 0.35F, 0.3F));
      }

      return new TargetHighlightRenderer.LightningState(
         var22,
         var14,
         var1,
         var2,
         (long)(560 + field_5fc5__Random_6a59f.nextInt(340)),
         field_5fc5__Random_6a59f.nextFloat() * 100.0F,
         -1,
         0.0,
         -1.0,
         0.4F,
         0.6F
      );
   }

   private static void в(PoseStack var0, BufferBuilder var1, Vec3 var2, float var3, int var4) {
      long var5 = System.currentTimeMillis();
      Iterator<TargetHighlightRenderer.OrbitParticle> var7 = field_417__LinkedList_1giojb.iterator();

      while (var7.hasNext()) {
         TargetHighlightRenderer.OrbitParticle var8 = var7.next();
         long var9 = var5 - var8.Зп;
         if (var9 > 900L) {
            var7.remove();
         } else {
            float var11 = 1.0F - (float)var9 / 900.0F;
            if (var11 <= 0.0F) {
               var7.remove();
            } else {
               float var12 = Mth.clamp(var3 * var8.аЫ * var11 * 1.25F, 0.0F, 1.0F);
               float var13 = var8.ап * (1.05F + 0.4F * var11);
               в(var0, var1, var8.Ц.x - var2.x, var8.Ц.y - var2.y, var8.Ц.z - var2.z, var13, var12, var4);
            }
         }
      }
   }

   private static float[] в(float var0, long var1) {
      float var3 = 1.0F - Mth.clamp((var0 + 0.95F) / 1.9F, 0.0F, 1.0F);
      float var4 = (float)var1 * 0.002F;
      var4 -= (float)Math.floor((double)var4);
      float var5 = 0.35F;
      float var6 = 2.2F;
      float var7 = 0.45F;
      float var8 = 1.3F;
      if (var4 >= var5) {
         return new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      } else {
         float var9 = var4 / var5 * var6;
         float var10 = (var9 - var3) / var7;
         if (var10 > 0.0F && var10 < 1.0F) {
            float var15 = var10 * var10 * (3.0F - 2.0F * var10);
            float var16 = (float)((Math.PI * 2) * (double)var15);
            float var17 = (float)Math.sin(Math.PI * (double)var10);
            return new float[]{var16, var17 * 0.15F, Math.abs((float)Math.sin((double)var16)), 0.0F};
         } else if (var10 >= 1.0F && var10 < 1.0F + var8) {
            float var11 = (var10 - 1.0F) / var8;
            float var12 = 1.0F - var11;
            float var13 = 0.5F + 0.5F * (float)Math.sin((double)var11 * Math.PI * 3.0);
            return new float[]{0.0F, 0.0F, 0.0F, var12 * var13};
         } else {
            return new float[]{0.0F, 0.0F, 0.0F, 0.0F};
         }
      }
   }

   private static void в(
      BufferBuilder var0,
      Matrix4f var1,
      Vec3 var2,
      Vec3 var3,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      float var16,
      int var17
   ) {
      for (byte var18 = -1; var18 <= 1; var18 = (byte)(var18 + 2)) {
         for (byte var19 = -1; var19 <= 1; var19 = (byte)(var19 + 2)) {
            for (byte var20 = -1; var20 <= 1; var20 = (byte)(var20 + 2)) {
               double var21 = 1.0 - Math.pow((double)(1.0F - var16), 3.0);
               Vec3 var23 = в(new Vec3((double)var18 * var8, (double)var19 * var8, (double)var20 * var8), var4, var6, 0.0);
               Vec3 var24 = new Vec3(var23.x, 0.0, var23.z).normalize();
               double var25 = var21 * (0.19 + (var19 > 0 ? 0.02 : 0.0) + (var18 * var20 > 0 ? 0.014 : 0.0));
               double var27 = в(var23.y, var14, var16, var18, var19, var20);
               Vec3 var29 = new Vec3(var23.x + var24.x * var25, var27, var23.z + var24.z * var25);
               double var30 = var21 * (0.3 + (var18 * var19 * var20 > 0 ? 0.12 : 0.05));
               Vec3 var32 = в(new Vec3((double)(-var18), 0.0, 0.0), var4, var6, 0.0);
               Vec3 var33 = в(new Vec3(0.0, (double)(-var19), 0.0), var4, var6, 0.0);
               Vec3 var34 = в(new Vec3(0.0, 0.0, (double)(-var20)), var4, var6, 0.0);
               var32 = в(var32, var30 * (double)var20, var30 * (double)var19, var30 * (double)var18);
               var33 = в(var33, var30 * (double)var20, var30 * (double)var19, var30 * (double)var18);
               var34 = в(var34, var30 * (double)var20, var30 * (double)var19, var30 * (double)var18);
               в(var0, var1, var2, var3, var29, var32, var33, var34, var10, var12, var17);
            }
         }
      }
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, float var5, long var6) {
      float var8 = (float)Math.sin((double)var2.hurtTime * Math.PI / 10.0);
      field_430_446__float = field_430_446__float + (var8 - field_430_446__float) * (float)Math.sin((double)Math.min(var5 / 0.1F, 1.0F) * Math.PI / 2.0);
      int var9 = (int)((var6 / 10L + 1L) % 360L);
      var9 = var9 >= 180 ? 360 - var9 : var9;
      int var10 = ColorUtils.packArgb(
         Math.min(255, Math.round((float)ColorUtils.red(var3) / 0.75F)),
         Math.min(255, Math.round((float)ColorUtils.green(var3) / 0.75F)),
         Math.min(255, Math.round((float)ColorUtils.blue(var3) / 0.75F)),
         255.0
      );
      int var11 = ColorUtils.lerpRgbaVector(var3, var10, (float)var9 / 180.0F);
      if (НБ) {
         var11 = ColorUtils.lerpRgbaVector(var11, -39836, field_430_446__float);
      }

      var11 &= 16777215;
      float var12 = (float)Math.cos((double)var6 / 2000.0) * 360.0F + field_430_446__float * 20.0F;
      float var13 = (1.0F - 0.3F * field_430_446__float) * var4;
      Camera var14 = MC.gameRenderer.mainCamera();
      Vec3 var15 = var14.position();
      PoseStack var16 = var0.getPoseStack();

      for (int var17 = 0; var17 < 3; var17++) {
         BufferBuilder var18 = NightixCubeRenderer.begin(var17 == 2, var17 == 0);

         for (int var19 = 0; var19 < 360; var19 += 12) {
            float var20 = (float)Math.toRadians((double)((float)var19 + var12));
            float var21 = (float)(Math.sin((double)var20) * (double)var2.getBbWidth() * 1.5 * 0.7F);
            float var22 = (float)(Math.cos((double)var20) * (double)var2.getBbWidth() * 1.5 * 0.7F);
            double var23 = (double)var2.getBbHeight()
               * Math.abs(Math.sin((double)((int)((double)var19 * 10430.378350470453) & 65535) * Math.PI * 2.0 / 65536.0));
            var16.pushPose();
            var16.translate(var1.x + (double)var21 - var15.x, var1.y + var23 - var15.y, var1.z + (double)var22 - var15.z);
            if (var17 == 0) {
               var16.mulPose(var14.rotation());
               NightixCubeRenderer.emitTexturedQuad(var18, var16.last().pose(), 0.3F * var13, var11 | (int)(var4 * 0.35F * 255.0F) << 24);
            } else {
               var16.mulPose(new Quaternionf().rotationTo(new Vector3f(0.0F, 1.0F, 0.0F), new Vector3f(-var21, (float)(-var23), -var22).normalize()));
               if (var17 == 1) {
                  NightixCubeRenderer.emitSolidCube(var18, var16.last().pose(), 0.06F * var13, var11 | (int)(var4 * 0.2F * 255.0F) << 24);
               } else {
                  NightixCubeRenderer.emitWireCube(var18, var16.last().pose(), 0.06F * var13, var11 | (int)(var4 * 255.0F) << 24);
               }
            }

            var16.popPose();
         }

         NightixCubeRenderer.draw(var18, var17 == 2, var17 == 0 ? NightixCubeRenderer.FIRST_GLOW_TEXTURE : null, !Н西);
      }
   }

   public static void в(boolean var0, float var1) {
      НО = var0;
      field_441_41d__float = var1;
   }

   private static void т(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      SurfaceLightingRenderer.addLight(var1, 0.0F, 0.0F, 0.0F, var2 * 2.0F, var3);
      Vector4f var4 = ColorUtils.normalizedArgb(var3);
      в(var0, var1, -var2, -var2, 0.0F, 1.0F, 1.0F, var4);
      в(var0, var1, var2, -var2, 0.0F, 0.0F, 1.0F, var4);
      в(var0, var1, var2, var2, 0.0F, 0.0F, 0.0F, var4);
      в(var0, var1, -var2, var2, 0.0F, 1.0F, 0.0F, var4);
   }

   private static void в(BufferBuilder var0, Matrix4f var1, double var2, double var4, double var6, float var8, float var9, float var10, int var11) {
      Vector4f var12 = ColorUtils.normalizedArgb(var11);
      float var13 = var8 * 0.5F;
      float var14 = (float)Math.toRadians((double)var9);
      float var15 = (float)Math.toRadians((double)var10);
      float var16 = (float)Math.cos((double)var14) * var13;
      float var17 = (float)Math.sin((double)var14) * var13;
      float var18 = (float)Math.sin((double)var14) * (float)Math.sin((double)var15) * var13;
      float var19 = (float)Math.cos((double)var15) * var13;
      float var20 = -((float)Math.cos((double)var14)) * (float)Math.sin((double)var15) * var13;
      в(var0, var1, (float)var2 - var16 - var18, (float)var4 - var19, (float)var6 - var17 - var20, 0.0F, 1.0F, var12);
      в(var0, var1, (float)var2 - var16 + var18, (float)var4 + var19, (float)var6 - var17 + var20, 0.0F, 0.0F, var12);
      в(var0, var1, (float)var2 + var16 + var18, (float)var4 + var19, (float)var6 + var17 + var20, 1.0F, 0.0F, var12);
      в(var0, var1, (float)var2 + var16 - var18, (float)var4 - var19, (float)var6 + var17 - var20, 1.0F, 1.0F, var12);
   }

   private static Vec3 Э(Vec3 var0, Vec3 var1, Vec3 var2) {
      return var0.add(var1).subtract(var2);
   }

   private static void в(BufferBuilder var0, BufferBuilder var1, RenderPipeline var2, int var3) {
      RenderTarget var4 = MC.gameRenderer.mainRenderTarget();
      if (var4 != null && sg.ec.compat.RenderSystem.getColorTextureView(var4) != null && sg.ec.compat.RenderSystem.getDepthTextureView(var4) != null) {
         TextureTarget var5 = Э(var4.width, var4.height);
         var5.copyDepthFrom(var4);
         в(var1, var2, var5, true);
         EntityEspGlowRenderer.method_30(var5, var4, var3, 4.0F, 1.25F, 1.0F);
         ч(var0, var2);
         CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
         RenderPass var7 = var6.createRenderPass(() -> Н9诶, sg.ec.compat.RenderSystem.getColorTextureView(var4), Optional.empty());

         try {
            var7.setPipeline(ЕЭ);
            var7.bindTexture(НЬЖ, sg.ec.compat.RenderSystem.getColorTextureView(var5), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
            var7.draw(3, 1, 0, 0);
         } catch (Throwable var11) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var7 != null) {
            var7.close();
         }
      }
   }

   private static int в(int var0, int var1, float var2) {
      float var3 = ((float)System.currentTimeMillis() / 10.0F + var2) % 360.0F;
      float var4 = ((float)Math.sin(Math.toRadians((double)var3)) + 1.0F) * 0.5F;
      return ColorUtils.lerpRgbaVector(var0, var1, var4);
   }

   private static void в(BufferBuilder var0, Matrix4f var1, double var2, double var4, double var6, float var8, int var9) {
      PoseStack var10 = new PoseStack();
      var10.mulPose(var1);
      var10.translate(var2, var4, var6);
      var10.mulPose(MC.gameRenderer.mainCamera().rotation());
      Я(var0, var10.last().pose(), var8, var9);
   }

   private static void ч(BufferBuilder var0, RenderPipeline var1) {
      в(var0, var1, false);
   }

   public static void э(WorldRenderEvent var0) {
      if (field_41f__LivingEntity_2zo57r != null && ад > 0.01F) {
         в(var0, null, Щю, field_430_443__int, field_430_49__int);
      }
   }

   private static TargetHighlightRenderer.AnimatedHighlightState в(long var0) {
      float var2 = field_5fc5__Random_6a59f.nextFloat();
      float var3;
      float var4;
      float var5;
      if (var2 < 0.6F) {
         float var6 = 0.25F + field_5fc5__Random_6a59f.nextFloat() * 0.45F;
         float var7 = 0.12F + field_5fc5__Random_6a59f.nextFloat() * 0.16F;
         var4 = var6 - var7 * 0.5F;
         var3 = var6 + var7 * 0.5F;
         var5 = 1.05F + field_5fc5__Random_6a59f.nextFloat() * 0.55F;
      } else if (var2 < 0.82F) {
         var4 = 0.1F + field_5fc5__Random_6a59f.nextFloat() * 0.12F;
         var3 = 0.55F + field_5fc5__Random_6a59f.nextFloat() * 0.25F;
         var5 = 1.25F + field_5fc5__Random_6a59f.nextFloat() * 0.55F;
      } else {
         var4 = 0.9F - field_5fc5__Random_6a59f.nextFloat() * 0.1F;
         var3 = 0.25F + field_5fc5__Random_6a59f.nextFloat() * 0.2F;
         var5 = 1.25F + field_5fc5__Random_6a59f.nextFloat() * 0.55F;
      }

      return new TargetHighlightRenderer.AnimatedHighlightState(
         field_5fc5__Random_6a59f.nextDouble() * Math.PI * 2.0,
         field_5fc5__Random_6a59f.nextBoolean() ? 1 : -1,
         var5,
         var3,
         var4,
         1.0F,
         1.2F + field_5fc5__Random_6a59f.nextFloat() * 0.35F,
         0.03F,
         field_5fc5__Random_6a59f.nextInt(4),
         field_5fc5__Random_6a59f.nextFloat() * 100.0F,
         var0,
         (long)(1500 + field_5fc5__Random_6a59f.nextInt(500)),
         field_5fc5__Random_6a59f.nextFloat() * 100.0F
      );
   }

   private static int в(LivingEntity var0, int var1, float var2, long var3) {
      if (ср != var0.getId()) {
         ср = var0.getId();
         сГ = var0.hurtTime;
         З1 = 0L;
         field_441_445__float = 0.0F;
      }

      if (var0.hurtTime > сГ) {
         З1 = var3;
      }

      сГ = var0.hurtTime;
      if (!НБ) {
         field_441_445__float = 0.0F;
         return var1;
      } else {
         float var5 = Mth.clamp((float)(var3 - З1) / 260.0F, 0.0F, 1.0F);
         float var6 = 1.0F - д(var5);
         float var7 = 1.0F - (float)Math.pow(0.9, (double)(var2 * 60.0F));
         field_441_445__float = Mth.lerp(var7, field_441_445__float, var6);
         return field_441_445__float < 0.05F ? var1 : ColorUtils.lerpRgbaVector(var1, -52686, field_441_445__float);
      }
   }

   private static void в(BufferBuilder var0, RenderPipeline var1) {
      MeshData var2 = var0.build();
      if (var2 != null) {
         GpuBuffer var3 = null;

         try {
            DrawState var4 = var2.drawState();
            int var5 = var4.indexCount();
            AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(var4.primitiveTopology());
            GpuBuffer var7 = var6.getBuffer(var5);
            IndexType var8 = var6.type();
            var3 = RenderSystem.getDevice().createBuffer(() -> Н9Ы, 32, var2.vertexBuffer());
            RenderTarget var9 = MC.gameRenderer.mainRenderTarget();
            CommandEncoder var10 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var11 = var10.createRenderPass(
               () -> Н9п, sg.ec.compat.RenderSystem.getColorTextureView(var9), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var9), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var11);
               var11.setPipeline(var1);
               var11.setVertexBuffer(0, var3.slice());
               var11.setIndexBuffer(var7, var8);
               var11.drawIndexed(var5, 1, 0, 0, 0);
            } catch (Throwable var19) {
               if (var11 != null) {
                  try {
                     var11.close();
                  } catch (Throwable var18) {
                     var19.addSuppressed(var18);
                  }
               }

               throw var19;
            }

            if (var11 != null) {
               var11.close();
            }
         } finally {
            if (var3 != null) {
               var3.close();
            }

            var2.close();
         }
      }
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, boolean var5) {
      long var6 = System.currentTimeMillis();
      if (var5 && var6 - Зб >= 16L) {
         Зб = var6;
         Зь += 4.0;
         double var8 = Зь % 360.0;
         float var10 = 0.6F + var2.getBbWidth() * 0.5F;
         float var11 = var2.getBbHeight() / 2.0F;

         for (int var12 = 0; var12 < 4; var12++) {
            float var13 = (float)(var12 - 1) * 0.4F;
            double var14 = var8 + (double)var13 * 360.0;
            double var16 = Math.toRadians(-var14);
            double var18 = Math.sin(var16 + 2.0) * (double)var13;
            double var20 = Math.cos(var16) * (double)var10;
            double var22 = Math.sin(var16) * (double)var10;
            int var24 = в(var3, var4, (int)var8 + 90 * var12, false);
            field_415_430__List_1wvunsu.add(
               new TargetHighlightRenderer.TimedHighlight(var1.x + var20, var1.y + (double)var11 + var18, var1.z + var22, var6, var24)
            );
         }
      }

      Vec3 var25 = MC.gameRenderer.mainCamera().position();
      BufferBuilder var9 = method_432__BufferBuilder_3vl8vv();
      PoseStack var26 = var0.getPoseStack();
      float var27 = 0.4F;
      Iterator<TargetHighlightRenderer.TimedHighlight> var28 = field_415_430__List_1wvunsu.iterator();

      while (var28.hasNext()) {
         TargetHighlightRenderer.TimedHighlight var29 = var28.next();
         float var30 = (float)(var6 - var29.ЕВ);
         var29.Г(var6);
         if (var30 > 100.0F && var29.ЩO < 0.01F) {
            var28.remove();
         } else {
            float var15;
            if (var30 < 400.0F) {
               var15 = 1.0F - var30 / 400.0F;
            } else if (var30 < 800.0F) {
               var15 = var30 / 400.0F - 1.0F;
            } else {
               var15 = 1.0F;
            }

            var15 = Mth.clamp(var15, 0.0F, 1.0F);
            if (!(var29.ЩO <= 0.01F)) {
               var26.pushPose();
               var26.translate(var29.ЗП - var25.x, var29.Зф - var25.y, var29.Зл - var25.z);
               var26.mulPose(MC.gameRenderer.mainCamera().rotation());
               т(var9, var26.last().pose(), var27 * var15, ы(Х(var29.Щй, var29.ЩO)));
               var26.popPose();
            }
         }
      }

      ч(var9, field_422__Identifier_1cexznr);
   }

   private static void в(BufferBuilder var0, Matrix4f var1, List<Vec3> var2, float var3, float var4, int var5, float var6, float var7) {
      int var8 = var2.size() - 1;
      if (var8 > 0 && !(var3 <= 0.0F) && !(var4 <= 1.0E-4F)) {
         float var9 = var3 * (float)var8;

         for (int var10 = 0; var10 < var8 && !(var9 <= (float)var10); var10++) {
            float var11 = Mth.clamp(var9 - (float)var10, 0.0F, 1.0F);
            float var12 = Э(var10 + 1, var6);
            float var13 = 1.0F - Т(Mth.clamp((var7 - var12 * 0.75F) / 0.28F, 0.0F, 1.0F));
            if (!(var13 <= 0.01F)) {
               Vec3 var14 = var2.get(var10);
               Vec3 var15 = var2.get(var10 + 1);
               Vec3 var16 = var11 < 1.0F ? var14.lerp(var15, (double)var11) : var15;
               Vec3 var17 = var16.subtract(var14);
               if (!(var17.lengthSqr() < 1.0E-8)) {
                  var17 = var17.normalize();
                  Vec3 var18 = Math.abs(var17.y) < 0.88 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
                  Vec3 var19 = var17.cross(var18);
                  if (var19.lengthSqr() < 1.0E-8) {
                     var19 = new Vec3(0.0, 0.0, 1.0);
                  }

                  var19 = var19.normalize();
                  Vec3 var20 = var17.cross(var19).normalize();
                  if (var10 > 0) {
                     var14 = var14.subtract(var17.scale((double)var4 * 0.45));
                  }

                  if (var11 >= 1.0F && var10 < var8 - 1) {
                     var16 = var16.add(var17.scale((double)var4 * 0.45));
                  }

                  float var21 = ((float)var10 + var11 * 0.5F) / (float)var8;
                  float var22 = Mth.lerp(var21, 1.18F, 0.52F);
                  float var23 = var11 < 1.0F ? 1.18F : 1.0F;
                  float var24 = var4 * var22 * var23;
                  float var25 = var24 * Mth.lerp(var11, 1.0F, 0.72F);
                  float var26 = (1.0F - var21 * 0.12F) * (0.88F + var12 * 0.12F) * var13;
                  int var27 = Х(var5, var26);
                  byte var28 = 6;

                  for (int var29 = 0; var29 < var28; var29++) {
                     double var30 = (Math.PI * 2) * (double)var29 / (double)var28;
                     double var32 = (Math.PI * 2) * (double)(var29 + 1) / (double)var28;
                     Vec3 var34 = var14.add(var19.scale(Math.cos(var30) * (double)var24)).add(var20.scale(Math.sin(var30) * (double)var24));
                     Vec3 var35 = var14.add(var19.scale(Math.cos(var32) * (double)var24)).add(var20.scale(Math.sin(var32) * (double)var24));
                     Vec3 var36 = var16.add(var19.scale(Math.cos(var30) * (double)var25)).add(var20.scale(Math.sin(var30) * (double)var25));
                     Vec3 var37 = var16.add(var19.scale(Math.cos(var32) * (double)var25)).add(var20.scale(Math.sin(var32) * (double)var25));
                     в(var0, var1, (float)var34.x, (float)var34.y, (float)var34.z, 0.0F, (float)var29 / (float)var28, var27);
                     в(var0, var1, (float)var35.x, (float)var35.y, (float)var35.z, 0.0F, ((float)var29 + 1.0F) / (float)var28, var27);
                     в(var0, var1, (float)var37.x, (float)var37.y, (float)var37.z, var11, ((float)var29 + 1.0F) / (float)var28, var27);
                     в(var0, var1, (float)var36.x, (float)var36.y, (float)var36.z, var11, (float)var29 / (float)var28, var27);
                  }
               }
            }
         }
      }
   }

   private static Vec3[] в(Vec3[] var0, double var1) {
      double var3 = Math.cos(var1);
      double var5 = Math.sin(var1);
      Vec3 var7 = var0[0];
      Vec3 var8 = var0[1];
      return new Vec3[]{var7.scale(var3).add(var8.scale(var5)), var7.scale(-var5).add(var8.scale(var3))};
   }

   private static void т(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      float var5 = аИ * а衣;
      float var6 = var2.getBbWidth() * 0.9F;
      float var7 = var2.getBbHeight();
      float var8 = д(var4);
      int var9 = М(var3, 0.5F);
      short var10 = 144;
      byte var11 = 32;
      Matrix4f var12 = var0.getPoseStack().last().pose();
      BufferBuilder var13 = method_432__BufferBuilder_3vl8vv();
      double var14 = Math.abs(Math.sin((double)var5)) * (double)var7;
      double var16 = Math.abs(Math.sin((double)(var5 - 0.4F))) * (double)var7;

      for (int var18 = 0; var18 < var10; var18++) {
         double var19 = (Math.PI * 2) * (double)var18 / (double)var10;
         double var21 = var1.x + Math.cos(var19) * (double)var6;
         double var23 = var1.z + Math.sin(var19) * (double)var6;
         int var25 = в(var3, var9, (float)var18 * (360.0F / (float)var10));
         в(var13, var12, var21, var1.y + var14, var23, 0.13F, Х(var25, var8 * 0.52F));

         for (int var26 = 1; var26 <= var11; var26++) {
            float var27 = (float)var26 / (float)var11;
            double var28 = var14 + (var16 - var14) * (double)var27;
            float var30 = var8 * (1.0F - var27 * 0.82F) * 0.17F;
            float var31 = Mth.lerp(var27, 0.115F, 0.085F);
            в(var13, var12, var21, var1.y + var28, var23, var31, Х(var25, var30));
         }
      }

      в(var13, щ, true);
   }

   public static boolean ЭХ() {
      return field_41f__LivingEntity_2zo57r != null && ад > 0.01F;
   }

   private static void в(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, double var6, int var8, int var9) {
      Vec3 var10 = var5.subtract(var4).normalize();
      Vec3 var11 = Math.abs(var10.y) < 0.9 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var12 = var10.cross(var11).normalize().scale(var6);
      Vec3 var13 = var10.cross(var12).normalize().scale(var6);

      for (int var14 = 0; var14 < var8; var14++) {
         double var15 = (Math.PI * 2) * (double)var14 / (double)var8;
         double var17 = (Math.PI * 2) * (double)(var14 + 1) / (double)var8;
         Vec3 var19 = var12.scale(Math.cos(var15)).add(var13.scale(Math.sin(var15)));
         Vec3 var20 = var12.scale(Math.cos(var17)).add(var13.scale(Math.sin(var17)));
         в(var0, var1, Э(var4.add(var19), var2, var3), Э(var4.add(var20), var2, var3), Э(var5.add(var20), var2, var3), Э(var5.add(var19), var2, var3), var9);
      }
   }

   private static RenderPipeline method_41c__RenderPipeline_1e5847u() {
      return Н西 ? ЕШ : ЕД;
   }

   private static void Ю(LivingEntity var0) {
      float var1 = var0.getBbWidth() * 1.5F;
      float var2 = var0.getBbHeight();
      if (field_430_5f__int != var0.getId() || а9 != var1 || ак != var2) {
         field_430_5f__int = var0.getId();
         а9 = var1;
         ак = var2;
         ЕЗ.clear();
         Random var3 = new Random((long)var0.getId() * 133769420L);
         int var4 = (int)(var1 + var2 * 12.0F);

         for (int var5 = 0; var5 < var4; var5++) {
            Vector3f var6 = null;
            float var7 = -1.0F;

            for (int var8 = 0; var8 < 15; var8++) {
               float var9 = var3.nextFloat() * 360.0F;
               float var10 = var3.nextFloat() * var2;
               float var11 = (float)Math.toRadians((double)var9);
               float var12 = (float)Math.sin((double)var11) * var1;
               float var13 = (float)Math.cos((double)var11) * var1;
               if (ЕЗ.isEmpty()) {
                  var6 = new Vector3f(var12, var10, var13);
                  break;
               }

               float var14 = Float.MAX_VALUE;

               for (Vector3f var16 : ЕЗ) {
                  float var17 = var16.x - var12;
                  float var18 = var16.y - var10;
                  float var19 = var16.z - var13;
                  var14 = Math.min(var14, var17 * var17 + var18 * var18 + var19 * var19);
               }

               if (var14 > var7) {
                  var7 = var14;
                  var6 = new Vector3f(var12, var10, var13);
               }
            }

            if (var6 != null) {
               ЕЗ.add(var6);
            }
         }
      }
   }

   private static int в(float var0, int var1, int var2) {
      float var3 = Mth.clamp((0.6F - var0) / 1.65F, 0.0F, 1.0F);
      int var4 = ColorUtils.lerpRgba(var2, -1, 0.55F);
      int var5 = ColorUtils.lerpRgba(var4, var2, var3);
      float var6 = (М(var1) - 0.5F) * 0.16F;
      return ColorUtils.lerpRgba(var5, var6 >= 0.0F ? -1 : var2, Math.abs(var6));
   }

   public static void Х7() {
      SurfaceLightingRenderer.endFrame();
      Нд = true;
      field_417__WorldRenderEvent_1ps3pym = null;
      ф = null;
      Щ诶 = null;
      field_417__GpuBufferSlice_1aasmwd = RenderSystem.getProjectionMatrixBuffer();
      field_417__ProjectionType_1ohqmz8 = RenderSystem.getProjectionType();
   }

   private static void в(BufferBuilder var0, PoseStack var1, float var2, float var3, float var4, float var5, int var6, float var7, float var8) {
      var1.pushPose();
      var1.translate(var2, var3, var4);
      float var9 = var7 * 0.5F;
      float var10 = -var2;
      float var11 = var9 - var3;
      float var12 = -var4;
      float var13 = var10 * var10 + var11 * var11 + var12 * var12;
      if (var13 > 1.0E-8F) {
         float var14 = 1.0F / (float)Math.sqrt((double)var13);
         float var15 = Mth.clamp(var11 * var14, -1.0F, 1.0F);
         float var16 = (float)Math.toDegrees(Math.atan2((double)var10, (double)var12));
         float var17 = -((float)Math.toDegrees(Math.asin((double)var15)));
         var1.mulPose(Axis.YP.rotationDegrees(var16));
         var1.mulPose(Axis.XP.rotationDegrees(var17));
      }

      var1.mulPose(Axis.ZP.rotationDegrees(var8));
      var1.scale(var5 * 1.34F, var5 * 1.34F, var5 * 0.84F);
      Matrix4f var18 = var1.last().pose();
      float var19 = 0.36F;
      float var20 = 1.12F;
      в(var0, var18, 0.0F, 0.0F, var20, -var19, 0.0F, 0.0F, 0.0F, var19, 0.0F, var6);
      в(var0, var18, 0.0F, 0.0F, var20, 0.0F, var19, 0.0F, var19, 0.0F, 0.0F, var6);
      в(var0, var18, 0.0F, 0.0F, var20, var19, 0.0F, 0.0F, 0.0F, -var19, 0.0F, var6);
      в(var0, var18, 0.0F, 0.0F, var20, 0.0F, -var19, 0.0F, -var19, 0.0F, 0.0F, var6);
      в(var0, var18, 0.0F, 0.0F, -var20, 0.0F, var19, 0.0F, -var19, 0.0F, 0.0F, var6);
      в(var0, var18, 0.0F, 0.0F, -var20, var19, 0.0F, 0.0F, 0.0F, var19, 0.0F, var6);
      в(var0, var18, 0.0F, 0.0F, -var20, 0.0F, -var19, 0.0F, var19, 0.0F, 0.0F, var6);
      в(var0, var18, 0.0F, 0.0F, -var20, -var19, 0.0F, 0.0F, 0.0F, -var19, 0.0F, var6);
      var1.popPose();
   }

   private static void в(double var0, double var2, double var4, double var6, double var8, double var10, double var12, float var14, float var15) {
      Vec3 var16 = в(var6, var8, var10, var12);
      field_417__LinkedList_1giojb.addLast(
         new TargetHighlightRenderer.OrbitParticle(new Vec3(var0 + var16.x, var2 + var16.y, var4 + var16.z), System.currentTimeMillis(), var14, var15)
      );

      while (field_417__LinkedList_1giojb.size() > 130) {
         field_417__LinkedList_1giojb.pollFirst();
      }
   }

   private TargetHighlightRenderer() {
   }

   private static float Я(int var0, float var1) {
      float var2 = (float)Math.sin((double)((float)var0 * 78.233F + var1)) * 43758.547F;
      return var2 - (float)Math.floor((double)var2);
   }

   private static Vec3 в(Vec3 var0, Vec3 var1, Vec3 var2, Vec3 var3, double var4) {
      double var6 = var4 * var4;
      double var8 = var6 * var4;
      return new Vec3(
         0.5
            * (
               2.0 * var1.x
                  + (-var0.x + var2.x) * var4
                  + (2.0 * var0.x - 5.0 * var1.x + 4.0 * var2.x - var3.x) * var6
                  + (-var0.x + 3.0 * var1.x - 3.0 * var2.x + var3.x) * var8
            ),
         0.5
            * (
               2.0 * var1.y
                  + (-var0.y + var2.y) * var4
                  + (2.0 * var0.y - 5.0 * var1.y + 4.0 * var2.y - var3.y) * var6
                  + (-var0.y + 3.0 * var1.y - 3.0 * var2.y + var3.y) * var8
            ),
         0.5
            * (
               2.0 * var1.z
                  + (-var0.z + var2.z) * var4
                  + (2.0 * var0.z - 5.0 * var1.z + 4.0 * var2.z - var3.z) * var6
                  + (-var0.z + 3.0 * var1.z - 3.0 * var2.z + var3.z) * var8
            )
      );
   }

   private static void в(BufferBuilder var0, RenderPipeline var1, boolean var2) {
      MeshData var3 = var0.build();
      if (var3 != null) {
         GpuBuffer var4 = null;

         try {
            DrawState var5 = var3.drawState();
            int var6 = var5.indexCount();
            AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
            GpuBuffer var8 = var7.getBuffer(var6);
            IndexType var9 = var7.type();
            var4 = RenderSystem.getDevice().createBuffer(() -> Н9и, 32, var3.vertexBuffer());
            if (var2 && НО) {
               GlowDistortionRenderer.З.У(var4, var8, var9, var6, field_441_41d__float);
            }

            RenderTarget var10 = MC.gameRenderer.mainRenderTarget();
            CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var12 = var11.createRenderPass(
               () -> Н9ь, sg.ec.compat.RenderSystem.getColorTextureView(var10), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var10), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var12);
               var12.setPipeline(var1);
               var12.setVertexBuffer(0, var4.slice());
               var12.setIndexBuffer(var8, var9);
               var12.drawIndexed(var6, 1, 0, 0, 0);
            } catch (Throwable var20) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (var12 != null) {
               var12.close();
            }
         } finally {
            if (var4 != null) {
               var4.close();
            }

            var3.close();
         }
      }
   }

   private static void в(
      BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, Vec3 var6, Vec3 var7, double var8, double var10, int var12
   ) {
      в(var0, var1, var2, var3, var4, var10, 3, 6, var12);
      Vec3[] var13 = new Vec3[]{var5, var6, var7};

      for (Vec3 var17 : var13) {
         Vec3 var18 = var4.add(var17.scale(var8));
         в(var0, var1, var2, var3, var4, var18, var10, 6, var12);
         в(var0, var1, var2, var3, var18, var10, 3, 6, var12);
      }
   }

   private static Vec3[] Э(Vec3 var0) {
      Vec3 var1 = new Vec3(0.0, 1.0, 0.0).subtract(var0.scale(var0.y));
      if (var1.lengthSqr() < 1.0E-6) {
         return ч(var0);
      } else {
         Vec3 var2 = var1.normalize();
         Vec3 var3 = var2.cross(var0).normalize();
         return new Vec3[]{var3, var2};
      }
   }

   private static void Э(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5) {
      Vec3 var7 = MC.gameRenderer.mainCamera().position();
      Vec3 var8 = var2.position().add(0.0, (double)var2.getBbHeight() / 2.0, 0.0);
      float var9 = var2.getBbWidth() * 1.5F;
      float var10 = var2.getBbHeight();
      float var11 = 1.25F - 0.5F * var4;
      float var12 = (float)(var5 % 360000L) / 2.5F + var4;
      PoseStack var13 = var0.getPoseStack();
      BufferBuilder var14 = ч();

      for (int var15 = 0; var15 < 360; var15 += 20) {
         double var16 = Math.toRadians((double)((float)var15 + var12 * 0.3F));
         float var18 = (float)Math.sin(var16) * var9 * var11;
         float var19 = (float)Math.cos(var16) * var9 * var11;
         float var20 = 0.1F + var10 * Math.abs((float)Math.sin((double)var15));
         Vec3 var21 = var1.add((double)var18, (double)var20, (double)var19);
         var13.pushPose();
         var13.translate(var21.x - var7.x, var21.y - var7.y, var21.z - var7.z);
         Vector3f var22 = new Vector3f((float)(var8.x - var21.x), (float)(var8.y - var21.y), (float)(var8.z - var21.z)).normalize();
         var13.mulPose(new Quaternionf().rotationTo(new Vector3f(0.0F, 1.0F, 0.0F), var22));
         в(var14, var13, 0.1F, Х(var3, var4));
         var13.popPose();
      }

      ч(var14, method_425__RenderPipeline_1e5847u());
      BufferBuilder var23 = method_432__BufferBuilder_3vl8vv();

      for (int var24 = 0; var24 < 360; var24 += 20) {
         double var17 = Math.toRadians((double)((float)var24 + var12 * 0.3F));
         float var25 = (float)Math.sin(var17) * var9 * var11;
         float var26 = (float)Math.cos(var17) * var9 * var11;
         float var27 = 0.1F + var10 * Math.abs((float)Math.sin((double)var24));
         Vec3 var28 = var1.add((double)var25, (double)var27, (double)var26);
         в(var23, var13, var28.x - var7.x, var28.y - var7.y, var28.z - var7.z, 1.5F * var4, Х(var3, var4 * 0.2F));
         в(var23, var13, var28.x - var7.x, var28.y - var7.y, var28.z - var7.z, 0.6F * var4, Х(var3, var4 * 0.2F));
      }

      в(var23, ж, false, method_41c__RenderPipeline_1e5847u());
   }

   private static float ч(int var0, int var1) {
      float var2 = (float)var0 / (float)Math.max(1, var1 - 1);
      return 0.72F + 0.28F * (float)Math.sin(Math.PI * Math.pow((double)var2, 0.75));
   }

   private static void Х必() {
      for (LinkedList var3 : field_417__LinkedList_1giojbArray1) {
         var3.clear();
      }
   }

   private static int ы(int var0) {
      float var1 = (float)ColorUtils.alpha(var0) / 255.0F;
      float var2 = (float)ColorUtils.red(var0) * var1;
      float var3 = (float)ColorUtils.green(var0) * var1;
      float var4 = (float)ColorUtils.blue(var0) * var1;
      float var5 = Math.max(var2, Math.max(var3, var4)) * 0.5F;
      if (var5 <= 0.0F) {
         return 0;
      } else {
         int var6 = Mth.clamp(Math.round(var5), 1, 255);
         float var7 = 255.0F / ((float)var6 * 2.0F);
         return ColorUtils.packArgb(
            Mth.clamp(Math.round(var2 * var7), 0, 255), Mth.clamp(Math.round(var3 * var7), 0, 255), Mth.clamp(Math.round(var4 * var7), 0, 255), (double)var6
         );
      }
   }

   private static Vec3 в(double var0, double var2, double var4, double var6) {
      double var8 = Math.sin(var0) * 0.7;
      double var10 = Math.cos(var0) * 0.7;
      if (var2 == 1.0 && var4 == 1.0 && var6 == -1.0) {
         return new Vec3(var8, var10, -var10);
      } else {
         return var2 == -1.0 && var4 == 1.0 && var6 == -1.0 ? new Vec3(-var8, var8, -var10) : new Vec3(-var8, -var8, var10);
      }
   }

   private static void в(PoseStack var0, int var1, float var2, long var3) {
      byte var5 = 5;
      float[] var6 = new float[]{-0.95F, 0.6F};
      float[] var7 = new float[]{0.95F, 0.6F};
      float[] var8 = new float[]{0.0F, -1.05F};
      float[][][] var9 = new float[6][][];

      for (int var10 = 0; var10 <= 5; var10++) {
         float var11 = (float)var10 / 5.0F;
         float var12 = var6[0] + (var8[0] - var6[0]) * var11;
         float var13 = var6[1] + (var8[1] - var6[1]) * var11;
         float var14 = var7[0] + (var8[0] - var7[0]) * var11;
         float var15 = var7[1] + (var8[1] - var7[1]) * var11;
         int var16 = 5 - var10;
         var9[var10] = new float[var16 + 1][2];

         for (int var17 = 0; var17 <= var16; var17++) {
            float var18 = var16 == 0 ? 0.0F : (float)var17 / (float)var16;
            var9[var10][var17][0] = var12 + (var14 - var12) * var18;
            var9[var10][var17][1] = var13 + (var15 - var13) * var18;
         }
      }

      ArrayList var25 = new ArrayList();

      for (int var26 = 0; var26 < 5; var26++) {
         int var28 = 5 - var26;

         for (int var30 = 0; var30 < var28; var30++) {
            var25.add(new float[][]{var9[var26][var30], var9[var26][var30 + 1], var9[var26 + 1][var30]});
            if (var30 < var28 - 1) {
               var25.add(new float[][]{var9[var26][var30 + 1], var9[var26 + 1][var30 + 1], var9[var26 + 1][var30]});
            }
         }
      }

      Matrix4f var27 = var0.last().pose();
      int var29 = ColorUtils.lerpRgba(var1, -1, 0.85F);
      BufferBuilder var31 = method_432__BufferBuilder_3vl8vv();

      for (int var32 = 0; var32 < var25.size(); var32++) {
         float[][] var34 = (float[][])var25.get(var32);
         float var37 = (var34[0][0] + var34[1][0] + var34[2][0]) / 3.0F;
         float var40 = (var34[0][1] + var34[1][1] + var34[2][1]) / 3.0F;
         float[] var43 = в(var37, var3);
         float var19 = var43[0];
         float var20 = var43[1];
         float var21 = var43[2];
         float var22 = var43[3];
         Matrix4f var23 = в(var27, var37, var40, var19, var20);
         int var24 = в(var40, var32, var1);
         if (var21 > 0.0F) {
            var24 = ColorUtils.lerpRgba(var24, -1, var21 * 0.5F);
         }

         if (var22 > 0.0F) {
            var24 = ColorUtils.lerpRgba(var24, var29, Mth.clamp(var22 * 0.7F, 0.0F, 1.0F));
         }

         в(var31, var23, var34[0][0], var34[0][1], 0.0F, var34[1][0], var34[1][1], 0.0F, var34[2][0], var34[2][1], 0.0F, Х(var24, var2));
      }

      в(var31, ЕГ, true);
      ArrayList<Integer> var33 = new ArrayList<>();

      for (int var35 = 0; var35 < var25.size(); var35++) {
         float[][] var38 = (float[][])var25.get(var35);
         float var41 = (var38[0][0] + var38[1][0] + var38[2][0]) / 3.0F;
         if (в(var41, var3)[2] > 0.08F) {
            var33.add(var35);
         }
      }

      if (!var33.isEmpty()) {
         BufferBuilder var36 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);

         for (int var42 : var33) {
            float[][] var44 = (float[][])var25.get(var42);
            float var45 = (var44[0][0] + var44[1][0] + var44[2][0]) / 3.0F;
            float var46 = (var44[0][1] + var44[1][1] + var44[2][1]) / 3.0F;
            float[] var47 = в(var45, var3);
            Matrix4f var48 = в(var27, var45, var46, var47[0], var47[1]);
            int var49 = Х(ColorUtils.lerpRgba(var1, -1, 0.9F), (80.0F + 175.0F * var47[2]) / 255.0F * var2);
            Vector4f var50 = ColorUtils.normalizedArgb(var49);
            в(var36, var48, var44[0][0], var44[0][1], 0.0F, var44[1][0], var44[1][1], 0.0F, var50);
            в(var36, var48, var44[1][0], var44[1][1], 0.0F, var44[2][0], var44[2][1], 0.0F, var50);
            в(var36, var48, var44[2][0], var44[2][1], 0.0F, var44[0][0], var44[0][1], 0.0F, var50);
         }

         в(var36, ЕЙ);
      }
   }

   private static void ч(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5) {
      if (var5 <= 0.01F) {
         Х必();
      } else {
         var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
         long var6 = System.currentTimeMillis();
         PoseStack var8 = var0.getPoseStack();
         BufferBuilder var9 = method_432__BufferBuilder_3vl8vv();

         for (int var10 = 0; var10 < field_417__LinkedList_1giojbArray1.length; var10++) {
            double var11 = (double)var6 * 0.004;
            double var13 = (double)var10 * ((Math.PI * 2) / (double)field_417__LinkedList_1giojbArray1.length);
            double var15 = (double)var2.getBbWidth() + 0.15;
            double var17 = Math.sin(var11 + var13) * var15;
            double var19 = Math.cos(var11 + var13) * var15;
            double var21 = var10 % 2 == 0 ? 1.0 : -1.0;
            double var23 = Math.sin((var11 + var13) * 0.8) * var21;
            double var25 = var23 * (double)var2.getBbHeight() * 0.55 + (double)var2.getBbHeight() * 0.5;
            LinkedList<Vec3> var27 = field_417__LinkedList_1giojbArray1[var10];
            Vec3 var28 = new Vec3(var17, var25, var19);
            if (!var27.isEmpty()) {
               Vec3 var29 = var27.getFirst();
               double var30 = var29.distanceTo(var28);
               int var32 = Mth.clamp((int)Math.ceil(var30 / 0.04), 1, 6);

               for (int var33 = 1; var33 <= var32; var33++) {
                  double var34 = (double)var33 / (double)var32;
                  var27.addFirst(var29.lerp(var28, var34));
               }
            } else {
               var27.addFirst(var28);
            }

            while (var27.size() > 34) {
               var27.removeLast();
            }

            int var42 = 0;
            int var43 = var27.size();

            for (Vec3 var44 : var27) {
               float var45 = 1.0F - (float)var42 / (float)var43;
               float var46 = (float)(var1.x + var44.x);
               float var35 = (float)(var1.y + var44.y);
               float var36 = (float)(var1.z + var44.z);
               int var37 = ColorUtils.lerpRgbaVector(var3, var4, var45);
               float var38 = var42 == 0 ? 0.34F : 0.21F;
               float var39 = var38 * var45 * var5;
               float var40 = (float)(Math.pow((double)var45, 1.8) * (double)var5);
               в(var9, var8, (double)var46, (double)var35, (double)var36, var39, Х(var37, var40));
               if (var42 == 0) {
                  в(var9, var8, (double)var46, (double)var35, (double)var36, 0.2F * var5, Х(-1, var5));
               }

               var42++;
            }
         }

         в(var9, в, false);
      }
   }

   private static Vec3 в(Vec3 var0, double var1, double var3, double var5) {
      double var7 = Math.sin(var1);
      double var9 = Math.cos(var1);
      double var11 = var0.y * var9 - var0.z * var7;
      double var13 = var0.y * var7 + var0.z * var9;
      var0 = new Vec3(var0.x, var11, var13);
      double var15 = Math.sin(var3);
      double var17 = Math.cos(var3);
      double var19 = var0.x * var17 - var0.z * var15;
      var13 = var0.x * var15 + var0.z * var17;
      var0 = new Vec3(var19, var0.y, var13);
      double var21 = Math.sin(var5);
      double var23 = Math.cos(var5);
      var19 = var0.x * var23 - var0.y * var21;
      var11 = var0.x * var21 + var0.y * var23;
      return new Vec3(var19, var11, var0.z);
   }

   public static void Х衣() {
      if (НУ && field_422__TextureTarget_1m9mgy2 != null) {
         НУ = false;
         RenderTarget var0 = MC.gameRenderer.mainRenderTarget();
         if (var0 != null && sg.ec.compat.RenderSystem.getColorTextureView(var0) != null) {
            EntityEspGlowRenderer.method_30(field_422__TextureTarget_1m9mgy2, var0, сД, 5.5F, field_441_429__float, 1.0F);
            CommandEncoder var1 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var2 = var1.createRenderPass(() -> Н9Б, sg.ec.compat.RenderSystem.getColorTextureView(var0), Optional.empty());

            try {
               var2.setPipeline(Ет);
               var2.bindTexture(НпБ, sg.ec.compat.RenderSystem.getColorTextureView(field_422__TextureTarget_1m9mgy2), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               var2.draw(3, 1, 0, 0);
            } catch (Throwable var6) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var2 != null) {
               var2.close();
            }
         }
      }
   }

   private static int о(int var0) {
      int var1 = ColorUtils.red(var0);
      int var2 = ColorUtils.green(var0);
      int var3 = ColorUtils.blue(var0);
      int var4 = Math.max(var1, Math.max(var2, var3));
      int var5 = Math.min(var1, Math.min(var2, var3));
      if (var4 - var5 < 16) {
         return var0;
      } else {
         float[] var6 = Color.RGBtoHSB(var1, var2, var3, null);
         int var7 = Color.HSBtoRGB(var6[0], 0.96F, var6[2]);
         return ColorUtils.packArgb(var7 >> 16 & 0xFF, var7 >> 8 & 0xFF, var7 & 0xFF, (double)ColorUtils.alpha(var0));
      }
   }

   private static void Х(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      long var5 = System.nanoTime();
      float var7 = Зд == 0L ? 0.05F : Math.min(0.05F, (float)(var5 - Зд) / 1.0E9F);
      Зд = var5;
      if (var2.getId() != field_441_41d__int) {
         field_415_441__List_1wvunsu.clear();
         field_441_415__float = 0.0F;
         field_441_41d__int = var2.getId();
      }

      while (field_415_441__List_1wvunsu.size() < 3) {
         field_415_441__List_1wvunsu.add(new TargetHighlightRenderer.HighlightOrigin());
      }

      field_441_415__float += var7 * 363.63635F;
      float var8 = Math.min(1.0F, 25.0F * var7);
      float var9 = var2.getBbHeight();
      Vec3 var10 = MC.gameRenderer.mainCamera().position();
      BufferBuilder var11 = method_432__BufferBuilder_3vl8vv();
      PoseStack var12 = var0.getPoseStack();
      int var13 = о(var3);

      for (int var14 = 0; var14 < field_415_441__List_1wvunsu.size(); var14++) {
         TargetHighlightRenderer.HighlightOrigin var15 = field_415_441__List_1wvunsu.get(var14);
         float var16 = field_441_415__float + (float)var14 * 120.0F;
         float var17 = (float)Math.toRadians((double)var16);
         float var18 = 0.4F + Mth.sin((double)((float)Math.toRadians((double)(var16 * 2.0F + (float)var14 * 90.0F)))) * 0.15F;
         double var19 = var1.x + (double)(Mth.sin((double)var17) * var18);
         double var21 = var1.z + (double)(Mth.cos((double)var17) * var18);
         double var23 = var1.y
            + 0.2
            + (double)var9 / 2.0 * Math.sin(Math.toRadians((double)(field_441_415__float / ((float)var14 + 1.0F))))
            + Math.sin(Math.toRadians((double)(var16 * 3.0F))) * 0.08;
         if (!var15.ЩА) {
            var15.Нл = var19;
            var15.НД = var23;
            var15.НШ = var21;
            var15.ЩА = true;
         } else {
            var15.Нл = var15.Нл + (var19 - var15.Нл) * (double)var8;
            var15.НД = var15.НД + (var23 - var15.НД) * (double)var8;
            var15.НШ = var15.НШ + (var21 - var15.НШ) * (double)var8;
         }

         var15.ЕШ.add(new TargetHighlightRenderer.HighlightPoint((float)var15.Нл, (float)var15.НД + 0.7F, (float)var15.НШ, 30.0F));
         Iterator<TargetHighlightRenderer.HighlightPoint> var25 = var15.ЕШ.iterator();

         while (var25.hasNext()) {
            TargetHighlightRenderer.HighlightPoint var26 = var25.next();
            if (var26.З衣 <= 0.0F) {
               var25.remove();
            } else {
               float var27 = Mth.clamp(var26.З衣 / 30.0F, 0.0F, 1.0F);
               float var28 = 0.35F * var27;
               int var29 = ы(Х(var13, var4 * (0.4F + 0.28F * var27)));
               var12.pushPose();
               var12.translate((double)var26.З9 - var10.x, (double)var26.Зк - var10.y, (double)var26.З3 - var10.z);
               var12.mulPose(MC.gameRenderer.mainCamera().rotation());
               т(var11, var12.last().pose(), var28 * 0.5F, var29);
               var12.popPose();
               var26.Зк += 1.2F * var7;
               var26.З衣 -= 90.0F * var7;
            }
         }
      }

      ч(var11, field_37);
   }

   private static void в(BufferBuilder var0, RenderPipeline var1, RenderTarget var2, boolean var3) {
      MeshData var4 = var0.build();
      if (var4 != null) {
         GpuBuffer var5 = null;

         try {
            DrawState var6 = var4.drawState();
            int var7 = var6.indexCount();
            AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
            GpuBuffer var9 = var8.getBuffer(var7);
            IndexType var10 = var8.type();
            var5 = RenderSystem.getDevice().createBuffer(() -> Н9м, 32, var4.vertexBuffer());
            CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
            RenderPass var12 = var11.createRenderPass(
               () -> Н9ю,
               sg.ec.compat.RenderSystem.getColorTextureView(var2),
               var3 ? Optional.of(new Vector4f(0.0F)) : Optional.empty(),
               sg.ec.compat.RenderSystem.getDepthTextureView(var2),
               OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var12);
               var12.setPipeline(var1);
               var12.setVertexBuffer(0, var5.slice());
               var12.setIndexBuffer(var9, var10);
               var12.drawIndexed(var7, 1, 0, 0, 0);
            } catch (Throwable var20) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (var12 != null) {
               var12.close();
            }
         } finally {
            if (var5 != null) {
               var5.close();
            }

            var4.close();
         }
      }
   }

   private static void в(BufferBuilder var0, PoseStack var1, float var2, int var3) {
      var1.pushPose();
      var1.scale(var2, var2, var2);
      Matrix4f var4 = var1.last().pose();

      for (int var5 = 0; var5 < Н.length; var5++) {
         int var6 = ColorUtils.packArgb(
            Math.round((float)ColorUtils.red(var3) * field_43e__floatArray1[var5]),
            Math.round((float)ColorUtils.green(var3) * field_43e__floatArray1[var5]),
            Math.round((float)ColorUtils.blue(var3) * field_43e__floatArray1[var5]),
            (double)ColorUtils.alpha(var3)
         );
         float[] var7 = с[Н[var5][0]];
         float[] var8 = с[Н[var5][1]];
         float[] var9 = с[Н[var5][2]];
         Vector4f var10 = ColorUtils.normalizedArgb(var6);
         в(var0, var4, var7[0], var7[1], var7[2], 0.5F, 0.5F, var10);
         в(var0, var4, var8[0], var8[1], var8[2], 0.5F, 0.5F, var10);
         в(var0, var4, var9[0], var9[1], var9[2], 0.5F, 0.5F, var10);
      }

      var1.popPose();
   }

   private static void М(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      BufferBuilder var5 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      Vec3 var6 = var1.subtract(MC.gameRenderer.mainCamera().position());
      PoseStack var7 = new PoseStack();
      var7.mulPose(var0.getPoseStack().last().pose());
      double var8 = (double)аИ * 240.0;
      Quaternionf var10 = MC.gameRenderer.mainCamera().rotation();
      OrbitGlowGeometry.generatePoints(var2.getBbWidth(), var2.getBbHeight(), var8, var4, field_441_441__float, сз, (var5xx, var6xx, var7xx, var8x, var9) -> {
         if (var9 != 0) {
            var7.pushPose();
            var7.translate(var6.x + (double)var5xx, var6.y + (double)var6xx, var6.z + (double)var7xx);
            var7.mulPose(var10);
            GlowBillboardGeometry.writeQuad(var5, var7.last().pose(), var8x, var3 & 16777215 | var9 << 24);
            var7.popPose();
         }
      });
      в(var5, field_43e__Identifier_1cexznr, false, НИ ? Еъ : ЕЮ);
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, int var2, float var3) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      BufferBuilder var4 = method_432__BufferBuilder_3vl8vv();
      PoseStack var5 = var0.getPoseStack();
      float var6 = аИ * 5.0F;
      float var7 = Т(ад);

      for (byte var8 = 0; var8 < 9; var8 = (byte)(var8 + 3)) {
         for (int var9 = 0; var9 < 12; var9++) {
            float var10 = var6 + (float)var9 * 0.1F;
            int var11 = var8 * var8;
            double var12 = var1.x + (double)(0.8F * Mth.sin((double)(var10 + (float)var11)));
            double var14 = var1.y + 0.5 + (double)(0.3F * Mth.sin((double)(var6 + (float)var9 * 0.2F))) + (double)(0.2F * (float)var8);
            double var16 = var1.z + (double)(0.8F * Mth.cos((double)(var10 - (float)var11)));
            float var18 = 50.0F * var7 * (0.005F + (float)var9 / 1800.0F);
            var5.pushPose();
            var5.translate(var12, var14, var16);
            var5.mulPose(MC.gameRenderer.mainCamera().rotation());
            Я(var4, var5.last().pose(), var18, Х(var2, var3));
            var5.popPose();
         }
      }

      в(var4, field_4f__Identifier_1cexznr, true);
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5, boolean var7, float var8) {
      if (var7 && var5 - field_417_412__long >= 80L && field_415_429__List_1wvunsu.size() < 5) {
         field_415_429__List_1wvunsu.add(в(var2, var1, var5));
         if (field_5fc5__Random_6a59f.nextFloat() < 0.4F && field_415_429__List_1wvunsu.size() < 5) {
            field_415_429__List_1wvunsu.add(в(var2, var1, var5 + 30L));
         }

         field_417_412__long = var5;
      }

      Iterator<TargetHighlightRenderer.LightningState> var9 = field_415_429__List_1wvunsu.iterator();

      while (var9.hasNext()) {
         TargetHighlightRenderer.LightningState var10 = var9.next();
         if (var5 - var10.ЕП > var10.Еф) {
            var9.remove();
         }
      }

      if (!field_415_429__List_1wvunsu.isEmpty()) {
         int var34 = method_418__int(var3, 0.35F);
         int var11 = method_418__int(var3, 0.85F);
         BufferBuilder var12 = method_432__BufferBuilder_3vl8vv();
         BufferBuilder var13 = method_432__BufferBuilder_3vl8vv();
         Matrix4f var14 = var0.getPoseStack().last().pose();
         Vec3 var15 = MC.gameRenderer.mainCamera().position();

         for (TargetHighlightRenderer.LightningState var17 : field_415_429__List_1wvunsu) {
            float var18 = (float)(var5 - var17.ЕП) / (float)var17.Еф;
            if (!(var18 < 0.0F)) {
               float var19 = д(Mth.clamp(var18 / 0.2F, 0.0F, 1.0F));
               float var20 = 1.0F - Т(Mth.clamp((var18 - 0.4F) / 0.6F, 0.0F, 1.0F));
               float var21 = 1.0F - Т(Mth.clamp(var18 / 0.07F, 0.0F, 1.0F));
               float var22 = 0.8F + 0.2F * (float)Math.sin((double)var5 * 0.05 + (double)var17.ЗК);
               float var23 = var4 * var20 * var22;
               if (!(var23 <= 0.015F)) {
                  Vec3 var24 = var1.subtract(var17.т);

                  for (TargetHighlightRenderer.LightningBranch var26 : var17.ж) {
                     float var27 = Mth.clamp((var19 - var26.ПO) / Math.max(0.001F, 1.0F - var26.ПO), 0.0F, 1.0F);
                     if (!(var27 <= 0.001F)) {
                        ArrayList var28 = new ArrayList(var26.Еч.size());

                        for (Vec3 var30 : var26.Еч) {
                           var28.add(var30.add(var24).subtract(var15));
                        }

                        float var35 = var23 * (0.5F + var26.ПЛ * 0.5F);

                        for (int var36 = 1; var36 <= 2; var36++) {
                           float var31 = (float)(var28.size() - 1) * var27 * (float)var36 * 0.5F;
                           int var32 = Math.min((int)var31, var28.size() - 1);
                           Vec3 var33 = ((Vec3)var28.get(var32)).lerp((Vec3)var28.get(Math.min(var32 + 1, var28.size() - 1)), (double)(var31 - (float)var32));
                           SurfaceLightingRenderer.addLight((float)var33.x, (float)var33.y, (float)var33.z, 0.5F * var26.ПЛ, Х(var3, var35));
                        }

                        в(var12, var14, var28, var27, var26.ПЛ * 0.045F, Х(var34, var35 * (0.6F + var21 * 0.5F)), var17.ЗК, 0.0F);
                        в(var13, var14, var28, var27, var26.ПЛ * 0.024F, Х(var11, Math.min(1.0F, var35 * (1.0F + var21))), var17.ЗК + 11.0F, 0.0F);
                        в(var12, var14, var28, var27, var26.ПЛ * 0.012F, Х(-1, Math.min(1.0F, var35 * (0.55F + var21 * 0.45F))), var17.ЗК + 23.0F, 0.0F);
                     }
                  }
               }
            }
         }

         в(var12, var13, ЕЖ, var3);
      }
   }

   private static float в(int var0, float var1, float var2) {
      return switch (var0 & 3) {
         case 0 -> var1 + var2;
         case 1 -> -var1 + var2;
         case 2 -> var1 - var2;
         default -> -var1 - var2;
      };
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      float var5 = var2.getBbWidth() * 1.4F;
      float var6 = (float)(System.currentTimeMillis() % 100000L) / 1.5F;
      int var7 = Mth.clamp(field_441_417__int, 2, 4);
      float var8 = 360.0F / (float)var7;
      float var9 = 80.0F;
      float var10 = var8 - var9;
      byte var11 = 0;
      int var12 = 0;
      int var13 = 0;
      Matrix4f var14 = var0.getPoseStack().last().pose();
      BufferBuilder var15 = method_432__BufferBuilder_3vl8vv();

      for (int var16 = 0; var16 < 360; var16 += 2) {
         if (var12 > 0) {
            var12 -= 2;
            if (var12 <= 0) {
               var13++;
            }
         } else {
            float var17 = 0.08F + 0.002F * (float)var11;
            float var18 = 0.3F + 0.007F * (float)var11;
            var11 = (byte)(var11 + 2);
            if ((float)var11 > var9) {
               var12 = (int)var10;
               var11 = 0;
            } else {
               float var19 = Math.max(0.5F, 1.2F - 0.5F * var4);
               float var20 = (float)Math.toRadians((double)((float)var16 + var6));
               float var21 = (float)(var1.x + Math.sin((double)var20) * (double)var5 * (double)var19);
               float var22 = (float)(var1.z + Math.cos((double)var20) * (double)var5 * (double)var19);
               float var23 = (var13 % 2 == 0 ? 0.15F : -0.15F) * var2.getBbHeight();
               float var24 = (float)Math.sin(Math.toRadians((double)((float)var16 / 2.0F + var6 / 5.0F)));
               float var25 = (float)(var1.y + (double)(var2.getBbHeight() * 0.62F) + (double)(var2.getBbHeight() / 6.0F * var24) + (double)var23);
               в(var15, var14, (double)var21, (double)var25, (double)var22, var18, Х(var3, var4 * 0.05F));
               в(var15, var14, (double)var21, (double)var25, (double)var22, var17, Х(var3, var4));
            }
         }
      }

      в(var15, щ, true);
   }

   private static void Э(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      boolean var5 = НЬБ.equals(Щь);
      float var6 = var2.hurtDuration <= 0 ? 0.0F : Mth.clamp((float)var2.hurtTime / (float)var2.hurtDuration, 0.0F, 1.0F);
      float var7 = (float)Mth.lerpInt(ад, 2, 1) * (var5 ? 1.5F : 1.2F);
      float var8 = (float)Math.sin((double)аИ * 1.667) * 180.0F;
      int var9 = var3;
      if (var5) {
         int var10 = Mth.clamp((int)((float)ColorUtils.red(var3) * (1.0F - var6) + 255.0F * var6), 0, 255);
         int var11 = Mth.clamp((int)((float)ColorUtils.green(var3) * (1.0F - var6)), 0, 255);
         int var12 = Mth.clamp((int)((float)ColorUtils.blue(var3) * (1.0F - var6)), 0, 255);
         var9 = ColorUtils.packArgb(var10, var11, var12, (double)ColorUtils.alpha(var3));
      }

      BufferBuilder var14 = method_432__BufferBuilder_3vl8vv();
      PoseStack var15 = var0.getPoseStack();
      var15.pushPose();
      var15.translate(var1.x, var1.y + (double)var2.getBbHeight() * 0.5, var1.z);
      var15.mulPose(MC.gameRenderer.mainCamera().rotation());
      var15.mulPose(Axis.ZP.rotationDegrees(var8));
      Я(var14, var15.last().pose(), var7, Х(var9, var4));
      var15.popPose();
      в(var14, var5 ? Л : ъ, true);
   }

   private static void ч(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      Ю(var2);
      float var7 = (float)(var5 % 360000L) / 7.25F;
      float var8 = (float)var5 * 0.001F;
      float var9 = var2.getBbWidth() * 1.5F;
      float var10 = var2.getBbHeight();
      float var11 = 1.25F - 0.5F * var4;
      float var12 = (float)Math.sin(Math.toRadians((double)var7));
      float var13 = (float)Math.cos(Math.toRadians((double)var7));
      int var14 = Х(var3, var4);
      PoseStack var15 = var0.getPoseStack();
      BufferBuilder var16 = method_432__BufferBuilder_3vl8vv();

      for (int var17 = 0; var17 < ЕЗ.size(); var17++) {
         Vector3f var18 = ЕЗ.get(var17);
         float var19 = var18.x * var13 - var18.z * var12;
         float var20 = var18.x * var12 + var18.z * var13;
         float var21 = var19 * var11;
         float var22 = var20 * var11;
         float var23 = var18.y + (float)(0.05 * Math.sin((double)(var8 * 2.0F + (float)(var17 * 1337))));
         var15.pushPose();
         var15.translate(var1.x, var1.y, var1.z);
         в(var16, var15, var21, var23, var22, 0.15F, var14, var10, var7 + (float)var17 * 19.3F);
         var15.popPose();
         в(var16, var15, var1.x + (double)var21, var1.y + (double)var23, var1.z + (double)var22, 0.9625F, Х(var3, var4 * 0.2F));
         в(var16, var15, var1.x + (double)var21, var1.y + (double)var23, var1.z + (double)var22, 0.4375F, Х(var3, var4 * 0.22F));
      }

      в(var16, Ч, true, method_442__RenderPipeline_1e5847u());
   }

   private static int М(int var0, float var1) {
      return ColorUtils.packArgb(
         Math.min(255, Math.round((float)ColorUtils.red(var0) * var1)),
         Math.min(255, Math.round((float)ColorUtils.green(var0) * var1)),
         Math.min(255, Math.round((float)ColorUtils.blue(var0) * var1)),
         (double)ColorUtils.alpha(var0)
      );
   }

   private static void в(Vec3[] var0, int var1, int var2, double var3, int var5, Random var6) {
      if (var2 - var1 >= 2 && !(var3 < 0.015) && var5 <= 3) {
         int var7 = (var1 + var2) / 2;
         Vec3 var8 = var0[var1];
         Vec3 var9 = var0[var2];
         Vec3 var10 = var9.subtract(var8);
         if (!(var10.lengthSqr() < 1.0E-8)) {
            var10 = var10.normalize();
            Vec3 var11 = var10.cross(Math.abs(var10.y) < 0.85 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0));
            if (var11.lengthSqr() < 1.0E-8) {
               var11 = new Vec3(0.0, 0.0, 1.0);
            }

            var11 = var11.normalize();
            Vec3 var12 = var10.cross(var11).normalize();
            double var13 = (var6.nextDouble() - 0.5) * 2.0 * var3;
            double var15 = (var6.nextDouble() - 0.5) * 2.0 * var3 * 0.35;
            var0[var7] = var8.lerp(var9, 0.5).add(var11.scale(var13)).add(var12.scale(var15));
            в(var0, var1, var7, var3 * 0.5, var5 + 1, var6);
            в(var0, var7, var2, var3 * 0.5, var5 + 1, var6);
         }
      }
   }

   private static RenderPipeline method_42d__RenderPipeline_1e5847u() {
      return Н西 ? field_415_5fc5__RenderPipeline_1e5847u : field_415_445__RenderPipeline_1e5847u;
   }

   private static List<Vec3> в(Vec3 var0, Vec3 var1, int var2, double var3) {
      if (var2 <= 0) {
         ArrayList var13 = new ArrayList(2);
         var13.add(var0);
         var13.add(var1);
         return var13;
      } else {
         Vec3 var5 = var1.subtract(var0);
         Vec3 var6 = var0.add(var5.scale(0.5));
         Vec3 var7 = в(var5);
         double var8 = (field_5fc5__Random_6a59f.nextDouble() - 0.5) * 2.0 * var3;
         Vec3 var10 = var6.add(var7.scale(var8));
         List<Vec3> var11 = в(var0, var10, var2 - 1, var3 * 0.5);
         List<Vec3> var12 = в(var10, var1, var2 - 1, var3 * 0.5);
         var11.remove(var11.size() - 1);
         var11.addAll(var12);
         return var11;
      }
   }

   private static void З(int var0, int var1) {
      if (field_422__TextureTarget_1m9mgy2 == null) {
         field_422__TextureTarget_1m9mgy2 = new TextureTarget(Н西а, var0, var1, false, GpuFormat.RGBA8_UNORM);
      } else if (field_422__TextureTarget_1m9mgy2.width != var0 || field_422__TextureTarget_1m9mgy2.height != var1) {
         field_422__TextureTarget_1m9mgy2.resize(var0, var1);
      }
   }

   private static void в(
      BufferBuilder var0,
      Matrix4f var1,
      double var2,
      double var4,
      double var6,
      long var8,
      double var10,
      float var12,
      float var13,
      int var14,
      int var15,
      int var16
   ) {
      double var17 = 0.1 * (1.0 + 1.7 * (double)var13);
      float var19 = 0.7F + 0.25F * var13;

      for (int var20 = 0; var20 < 20; var20++) {
         float var21 = 1.0F - (float)var20 / 20.0F * var19;
         double var22 = (double)var8 * 0.0035 - (double)var20 * var17 + З诶;
         double var24 = Math.sin(var22) * var10;
         double var26 = Math.cos(var22) * var10;
         double var28;
         double var30;
         double var32;
         switch (var16) {
            case 0:
               var28 = var2 + var24;
               var30 = var4 + var26;
               var32 = var6 - var26;
               break;
            case 1:
               var28 = var2 - var24;
               var30 = var4 + var24;
               var32 = var6 - var26;
               break;
            default:
               var28 = var2 - var24;
               var30 = var4 - var24;
               var32 = var6 + var26;
         }

         float var34 = 4.0F * var21 * var12;
         в(var0, var1, var28, var30, var32, var34 * 0.12F, var14);
         в(var0, var1, var28, var30, var32, var34 * 0.21F, var15);
      }
   }

   private static void в(BufferBuilder var0, BufferBuilder var1) {
      в(var0, var1, ЕЖ, -1);
   }

   private static Vec3[] ч(Vec3 var0) {
      Vec3 var1 = Math.abs(var0.y) > 0.98 ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0);
      Vec3 var2 = var1.cross(var0).normalize();
      Vec3 var3 = var0.cross(var2).normalize();
      return new Vec3[]{var2, var3};
   }

   private static Vec3 ч(Vec3 var0, double var1, double var3, double var5) {
      double var7 = Math.cos(var3) * var1;
      return var0.add(Math.cos(var5) * var7, Math.sin(var3) * var1, Math.sin(var5) * var7);
   }

   private static void Э(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, long var6) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      И(var2);
      float var8 = (float)var6 * 0.001F + field_441_417__float;
      float var9 = var2.getBbHeight();
      Vec3 var10 = var1.add(0.0, (double)var9 * 0.58, 0.0);
      Matrix4f var11 = var0.getPoseStack().last().pose();
      float var12 = var2.getBbWidth() * 0.95F + 0.05F;
      float var13 = var12 * 2.6667F;
      float[] var14 = new float[]{58.0F, 58.0F, 16.0F};
      float[] var15 = new float[]{5.5F, -4.2F, 7.4F};
      float[] var16 = new float[]{0.0F, 130.0F, 250.0F};
      BufferBuilder var17 = method_432__BufferBuilder_3vl8vv();
      BufferBuilder var18 = method_432__BufferBuilder_3vl8vv();
      в(var18, var11, var10.x, var10.y, var10.z, var12 * 0.9F, Х(method_418__int(var3, 0.35F), var5 * 0.16F));
      в(var18, var11, var10.x, var10.y, var10.z, var12 * 0.4F, Х(method_418__int(var3, 0.6F), var5 * 0.34F));

      for (int var19 = 0; var19 < var14.length; var19++) {
         float var20 = var8 * var15[var19] * 6.0F + var16[var19];
         double var21 = Math.toRadians((double)var20);
         double var23 = Math.toRadians((double)var14[var19]);
         Vec3 var25 = new Vec3(Math.sin(var23) * Math.cos(var21), Math.cos(var23), Math.sin(var23) * Math.sin(var21));
         Vec3[] var26 = ч(var25);
         int var27 = var19 == var14.length - 1 ? method_418__int(var4, 0.1F) : method_418__int(var3, 0.08F);
         ч(var17, var11, var10, var26[0], var26[1], var13, Х(var27, var5 * 0.82F));
         double var28 = Math.toRadians((double)(var20 * (var15[var19] < 0.0F ? -7.0F : 7.0F) + var16[var19]));
         Vec3 var30 = var10.add(var26[0].scale(Math.cos(var28) * (double)var12)).add(var26[1].scale(Math.sin(var28) * (double)var12));
         в(var18, var11, var30.x, var30.y, var30.z, 0.095F, Х(method_418__int(var3, 0.88F), var5));
         в(var18, var11, var30.x, var30.y, var30.z, 0.2F, Х(method_418__int(var3, 0.5F), var5 * 0.32F));
      }

      ч(var17, ЕР);
      в(var18, Ч, true);
   }

   private static RenderPipeline method_442__RenderPipeline_1e5847u() {
      return Н西 ? field_415_429__RenderPipeline_1e5847u : ЕП;
   }

   private static void ч(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, float var5, int var6) {
      Vector4f var7 = ColorUtils.normalizedArgb(var6);
      float var8 = var5 * 0.5F;
      Vec3 var9 = var2.subtract(var3.scale((double)var8)).subtract(var4.scale((double)var8));
      Vec3 var10 = var2.subtract(var3.scale((double)var8)).add(var4.scale((double)var8));
      Vec3 var11 = var2.add(var3.scale((double)var8)).add(var4.scale((double)var8));
      Vec3 var12 = var2.add(var3.scale((double)var8)).subtract(var4.scale((double)var8));
      в(var0, var1, (float)var9.x, (float)var9.y, (float)var9.z, 0.0F, 0.0F, var7);
      в(var0, var1, (float)var10.x, (float)var10.y, (float)var10.z, 0.0F, 1.0F, var7);
      в(var0, var1, (float)var11.x, (float)var11.y, (float)var11.z, 1.0F, 1.0F, var7);
      в(var0, var1, (float)var12.x, (float)var12.y, (float)var12.z, 1.0F, 0.0F, var7);
   }

   private static TargetHighlightRenderer.PolylineState в(LivingEntity var0, Vec3 var1, long var2, float var4) {
      double var5 = Math.max((double)var0.getBbHeight(), 0.6);
      double var7 = Math.max((double)var0.getBbWidth() * 0.5, 0.2) + 0.22 + field_5fc5__Random_6a59f.nextDouble() * 0.18;
      int var9 = field_5fc5__Random_6a59f.nextBoolean() ? 1 : -1;
      float var10 = 1.6F + field_5fc5__Random_6a59f.nextFloat() * 1.2F;
      float var11 = var4 * (0.85F + field_5fc5__Random_6a59f.nextFloat() * 0.9F) + field_5fc5__Random_6a59f.nextFloat() * (float) Math.PI * 2.0F;
      float var12 = field_5fc5__Random_6a59f.nextFloat() * 0.82F;
      float var13 = Math.min(1.0F, var12 + 0.1F + field_5fc5__Random_6a59f.nextFloat() * 0.18F);
      Vec3 var14 = в(var1, var5, var7, var11, var10, var9, var12);
      Vec3 var15 = в(var1, var5, var7, var11, var10, var9, var13);
      double var16 = var14.distanceTo(var15);
      List<Vec3> var18 = в(var14, var15, 3, Math.max(0.06, var16 * 0.4));
      ArrayList var19 = new ArrayList(var18.size());

      for (Vec3 var21 : var18) {
         var19.add(var21.subtract(var1));
      }

      float var22 = 0.55F + field_5fc5__Random_6a59f.nextFloat() * 0.35F;
      return new TargetHighlightRenderer.PolylineState(
         var19,
         var2,
         System.nanoTime(),
         (long)(520 + field_5fc5__Random_6a59f.nextInt(260)),
         field_5fc5__Random_6a59f.nextFloat() * 100.0F,
         0.85F + field_5fc5__Random_6a59f.nextFloat() * 0.55F,
         var9,
         var22
      );
   }

   private static void в(
      BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11
   ) {
      Vector4f var12 = ColorUtils.normalizedArgb(var11);
      в(var0, var1, var2, var3, var4, 0.5F, 0.5F, var12);
      в(var0, var1, var5, var6, var7, 0.5F, 0.5F, var12);
      в(var0, var1, var8, var9, var10, 0.5F, 0.5F, var12);
      в(var0, var1, var8, var9, var10, 0.5F, 0.5F, var12);
   }

   private static float М(float var0, float var1, float var2) {
      if (var0 < var1) {
         return Math.min(var0 + var2, var1);
      } else {
         return var0 > var1 ? Math.max(var0 - var2, var1) : var0;
      }
   }

   private static void Я(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      SurfaceLightingRenderer.addLight(var1, 0.0F, 0.0F, 0.0F, var2, var3);
      Vector4f var4 = ColorUtils.normalizedArgb(var3);
      float var5 = var2 * 0.5F;
      в(var0, var1, -var5, -var5, 0.0F, 0.0F, 1.0F, var4);
      в(var0, var1, -var5, var5, 0.0F, 0.0F, 0.0F, var4);
      в(var0, var1, var5, var5, 0.0F, 1.0F, 0.0F, var4);
      в(var0, var1, var5, -var5, 0.0F, 1.0F, 1.0F, var4);
   }

   private static void в(
      BufferBuilder var0,
      PoseStack var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      int var7,
      float var8,
      boolean var9,
      int var10,
      boolean var11
   ) {
      var1.pushPose();
      var1.translate(var2, var3, var4);
      var1.mulPose(Axis.XP.rotationDegrees(var8 * 0.61F + 23.0F));
      var1.mulPose(Axis.YP.rotationDegrees(var8 * 1.27F + 51.0F));
      var1.mulPose(Axis.ZP.rotationDegrees(var8 + 17.0F));
      var1.scale(var5 * 1.3F, var5 * 1.3F, var5 * 1.3F);
      Matrix4f var12 = var1.last().pose();
      float var13 = 0.62F * (0.92F + Я(var10, 1.7F) * 0.16F);
      float var14 = 0.76F * (0.92F + Я(var10, 4.3F) * 0.16F);
      float var15 = 0.76F * (0.92F + Я(var10, 8.1F) * 0.16F);
      float var16 = (Я(var10, 12.6F) - 0.5F) * 0.08F;
      float var17 = (Я(var10, 17.2F) - 0.5F) * 0.08F;
      int var18 = var9 ? method_418__int(var6, 0.58F) : var6;
      int var20 = var9 ? ColorUtils.packArgb(ColorUtils.red(var7), ColorUtils.green(var7), ColorUtils.blue(var7), (double)ColorUtils.alpha(var6)) : var6;
      int var21 = var11 ? var20 : var18;
      int var22 = var11 ? var18 : var20;
      в(var0, var12, var16, var17, var14, -var13, 0.0F, 0.0F, 0.0F, var13, 0.0F, var21, var6, var6);
      в(var0, var12, var16, var17, var14, 0.0F, var13, 0.0F, var13, 0.0F, 0.0F, var21, var6, var6);
      в(var0, var12, var16, var17, var14, var13, 0.0F, 0.0F, 0.0F, -var13, 0.0F, var21, var6, var6);
      в(var0, var12, var16, var17, var14, 0.0F, -var13, 0.0F, -var13, 0.0F, 0.0F, var21, var6, var6);
      в(var0, var12, -var16 * 0.6F, -var17 * 0.6F, -var15, 0.0F, var13, 0.0F, -var13, 0.0F, 0.0F, var22, var6, var6);
      в(var0, var12, -var16 * 0.6F, -var17 * 0.6F, -var15, var13, 0.0F, 0.0F, 0.0F, var13, 0.0F, var22, var6, var6);
      в(var0, var12, -var16 * 0.6F, -var17 * 0.6F, -var15, 0.0F, -var13, 0.0F, var13, 0.0F, 0.0F, var22, var6, var6);
      в(var0, var12, -var16 * 0.6F, -var17 * 0.6F, -var15, -var13, 0.0F, 0.0F, 0.0F, -var13, 0.0F, var22, var6, var6);
      var1.popPose();
   }

   private static List<Vec3> в(List<Vec3> var0, int var1) {
      if (var0.size() >= 3 && var1 > 1) {
         ArrayList var2 = new ArrayList((var0.size() - 1) * var1 + 1);

         for (int var3 = 0; var3 < var0.size() - 1; var3++) {
            Vec3 var4 = var0.get(Math.max(0, var3 - 1));
            Vec3 var5 = var0.get(var3);
            Vec3 var6 = var0.get(var3 + 1);
            Vec3 var7 = var0.get(Math.min(var0.size() - 1, var3 + 2));

            for (int var8 = 0; var8 < var1; var8++) {
               double var9 = (double)var8 / (double)var1;
               var2.add(в(var4, var5, var6, var7, var9));
            }
         }

         var2.add(var0.get(var0.size() - 1));
         return var2;
      } else {
         return new ArrayList<>(var0);
      }
   }

   private static void в(
      PoseStack var0,
      BufferBuilder var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      double var14,
      float var16,
      float var17,
      int var18
   ) {
      Vec3 var19 = в(var8, var10, var12, var14);
      Vec3 var20 = в(var8 + 0.14, var10, var12, var14);
      double var21 = var20.x - var19.x;
      double var23 = var20.y - var19.y;
      double var25 = var20.z - var19.z;
      double var27 = Math.sqrt(var21 * var21 + var23 * var23 + var25 * var25);
      double var29 = var27 > 1.0E-5 ? 1.0 / var27 : 0.0;
      double var31 = var21 * var29;
      double var33 = var23 * var29;
      double var35 = var25 * var29;
      float var37 = (float)Mth.clamp(var27 * 5.0, 0.5, 1.5);
      var0.pushPose();
      var0.translate(
         var2 + var19.x - var31 * (0.1 + (double)var16 * 0.65),
         var4 + var19.y - var33 * (0.1 + (double)var16 * 0.65),
         var6 + var19.z - var35 * (0.1 + (double)var16 * 0.65)
      );
      var0.mulPose(MC.gameRenderer.mainCamera().rotation());
      Matrix4f var38 = var0.last().pose();
      float var39 = var16 * (2.1F + 0.7F * var37);
      Я(var1, var38, var39, Х(var18, var17 * (0.24F + 0.14F * var37)));
      Я(var1, var38, var16, Х(var18, var17));
      var0.popPose();
   }

   private static void в(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      в(var0, var1, var2, var3, var4, var5, var6, ColorUtils.normalizedArgb(var7));
   }

   public static void ХЗ() {
      Нд = false;
      if (field_417__WorldRenderEvent_1ps3pym != null && Щ诶 != null) {
         GpuBufferSlice var0 = RenderSystem.getProjectionMatrixBuffer();
         ProjectionType var1 = RenderSystem.getProjectionType();
         WorldRenderEvent var2 = field_417__WorldRenderEvent_1ps3pym;
         LivingEntity var3 = ф;
         String var4 = Щ诶;
         int var5 = сШ;
         int var6 = сР;
         field_417__WorldRenderEvent_1ps3pym = null;
         ф = null;
         Щ诶 = null;

         try {
            RenderSystem.setProjectionMatrix(field_417__GpuBufferSlice_1aasmwd, field_417__ProjectionType_1ohqmz8);
            в(var2, var3, var4, var5, var6);
            if (НУ) {
               Х衣();
            }
         } finally {
            RenderSystem.setProjectionMatrix(var0, var1);
         }
      }
   }

   private static void в(BufferBuilder var0, Matrix4f var1, List<Vec3> var2, float var3, float var4, int var5, int var6, float var7) {
      int var8 = var2.size() - 1;
      if (var8 > 0 && !(var4 <= 1.0E-4F) && !(var3 <= 0.001F)) {
         float var9 = var3 * (float)var8;
         int var10 = Math.min(var8 - 1, (int)var9);
         Vec3[] var11 = new Vec3[var10 + 2];
         Vec3[] var12 = new Vec3[var10 + 2];
         Vec3[] var13 = new Vec3[var10 + 2];
         Vec3 var14 = null;

         for (int var15 = 0; var15 < var11.length; var15++) {
            Vec3 var16 = var2.get(Math.max(0, var15 - 1));
            Vec3 var17 = var2.get(Math.min(var2.size() - 1, var15 + 1));
            Vec3 var18 = var17.subtract(var16);
            if (var18.lengthSqr() < 1.0E-9) {
               var18 = new Vec3(0.0, 1.0, 0.0);
            }

            var18 = var18.normalize();
            Vec3 var19 = Math.abs(var18.y) < 0.9 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
            Vec3 var20 = var18.cross(var19);
            if (var20.lengthSqr() < 1.0E-9) {
               var20 = new Vec3(1.0, 0.0, 0.0);
            }

            var20 = var20.normalize();
            if (var14 != null && var20.dot(var14) < 0.0) {
               var20 = var20.scale(-1.0);
            }

            if (var14 != null) {
               var20 = var14.add(var20).normalize();
               if (var20.lengthSqr() < 1.0E-9) {
                  var20 = var14;
               }
            }

            Vec3 var21 = var18.cross(var20).normalize();
            var11[var15] = var18;
            var12[var15] = var20;
            var13[var15] = var21;
            var14 = var20;
         }

         float var45 = (float)var6 / 4.0F;
         float var46 = var45 + 0.25F;
         byte var47 = 6;
         float var49 = var4;

         for (int var50 = 0; var50 <= var10; var50++) {
            float var52 = Mth.clamp(var9 - (float)var50, 0.0F, 1.0F);
            if (var52 <= 0.001F) {
               break;
            }

            float var53 = var49 * ч(var50, var2.size());
            float var22 = var49 * ч(var50 + 1, var2.size());
            if (var52 < 1.0F) {
               var22 = Mth.lerp(var52, var53, var22);
            }

            Vec3 var23 = var2.get(var50);
            Vec3 var24 = var2.get(var50 + 1);
            if (var52 < 1.0F) {
               var24 = var23.lerp(var24, (double)var52);
            }

            Vec3 var25 = var12[var50];
            Vec3 var26 = var13[var50];
            Vec3 var27 = var50 + 1 < var12.length ? var12[var50 + 1] : var12[var50];
            Vec3 var28 = var50 + 1 < var13.length ? var13[var50 + 1] : var13[var50];
            if (var52 < 1.0F) {
               var27 = var25.lerp(var27, (double)var52).normalize();
               var28 = var26.lerp(var28, (double)var52).normalize();
            }

            float var29 = (float)var50 / (float)var8 * 2.4F + var7;
            float var30 = ((float)var50 + var52) / (float)var8 * 2.4F + var7;
            int var31 = var52 < 1.0F ? Х(var5, var52) : var5;

            for (int var32 = 0; var32 < 6; var32++) {
               float var33 = (float)((Math.PI * 2) * (double)var32 / 6.0);
               float var34 = (float)((Math.PI * 2) * (double)(var32 + 1) / 6.0);
               float var35 = (float)Math.cos((double)var33);
               float var36 = (float)Math.sin((double)var33);
               float var37 = (float)Math.cos((double)var34);
               float var38 = (float)Math.sin((double)var34);
               Vec3 var39 = var23.add(var25.scale((double)(var35 * var53))).add(var26.scale((double)(var36 * var53)));
               Vec3 var40 = var23.add(var25.scale((double)(var37 * var53))).add(var26.scale((double)(var38 * var53)));
               Vec3 var41 = var24.add(var27.scale((double)(var37 * var22))).add(var28.scale((double)(var38 * var22)));
               Vec3 var42 = var24.add(var27.scale((double)(var35 * var22))).add(var28.scale((double)(var36 * var22)));
               float var43 = Mth.lerp((float)var32 / 6.0F, var45, var46);
               float var44 = Mth.lerp((float)(var32 + 1) / 6.0F, var45, var46);
               в(var0, var1, (float)var39.x, (float)var39.y, (float)var39.z, var29, var43, var5);
               в(var0, var1, (float)var40.x, (float)var40.y, (float)var40.z, var29, var44, var5);
               в(var0, var1, (float)var41.x, (float)var41.y, (float)var41.z, var30, var44, var31);
               в(var0, var1, (float)var42.x, (float)var42.y, (float)var42.z, var30, var43, var31);
            }
         }
      }
   }

   private static void ч(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, float var6) {
      Vec3 var7 = MC.gameRenderer.mainCamera().position();
      float var8 = var2.getBbHeight();
      long var9 = 1500L;
      double var11 = (double)(System.currentTimeMillis() % var9);
      boolean var13 = var11 > (double)var9 / 2.0;
      float var14 = (float)(var11 / ((double)var9 / 2.0));
      if (var13) {
         var14--;
      } else {
         var14 = 1.0F - var14;
      }

      var14 = var14 < 0.5F ? 2.0F * var14 * var14 : (float)(1.0 - Math.pow(-2.0 * (double)var14 + 2.0, 2.0) / 2.0);
      double var15 = (double)var8 / 2.0 * (var14 > 0.5F ? 1.0 - (double)var14 : (double)var14) * (double)(var13 ? -1 : 1);
      long var17 = System.nanoTime();
      float var19 = (float)(var17 - ЗУ) / 2000000.0F;
      ЗУ = var17;
      float var20 = var2.hurtTime <= 0 ? 0.0F : ((float)var2.hurtTime - var6) / 10.0F;
      а3 = а3 + Math.max(0.0F, var20) * var19;
      float var21 = (float)(System.currentTimeMillis() - ЗЬ) / 2.5F + а3;
      BufferBuilder var22 = method_432__BufferBuilder_3vl8vv();
      PoseStack var23 = var0.getPoseStack();
      var23.pushPose();
      var23.translate(var1.x - var7.x, var1.y - var7.y + (double)(var8 * var14) + var15, var1.z - var7.z);
      float var24 = 0.7F;

      for (int var25 = 0; var25 < 4; var25++) {
         for (int var26 = 0; var26 < 15; var26++) {
            var23.pushPose();
            float var27 = (float)var26 / 14.0F;
            float var28 = (0.5F * (1.0F - var27) + 0.5F * var27) * var5 * 0.5F;
            float var29 = 0.2F * (var21 - (float)var26 * 3.5F) / 15.0F;
            boolean var30 = var27 < 0.5F;
            float var31 = var30 ? var27 * 2.0F : (1.0F - var27) * 2.0F;
            double var32 = Math.sin((double)var31 * Math.PI) * 2.0;
            Random var34 = new Random((long)var26 * 12345L);
            double var35 = (var34.nextDouble() - 0.5) * var32;
            double var37 = (var34.nextDouble() - 0.5) * var32;
            double var39 = (var34.nextDouble() - 0.5) * var32;
            var35 = var35 * (double)var5 - var35;
            var37 = var37 * (double)var5 - var37;
            var39 = var39 * (double)var5 - var39;
            switch (var25) {
               case 0:
                  var23.translate(Math.cos((double)var29) * (double)var24 + var35, var37, Math.sin((double)var29) * (double)var24 + var39);
                  break;
               case 1:
                  var23.translate(-Math.sin((double)var29) * (double)var24 + var35, var37, Math.cos((double)var29) * (double)var24 + var39);
                  break;
               case 2:
                  var23.translate(-Math.cos((double)var29) * (double)var24 + var35, var37, -Math.sin((double)var29) * (double)var24 + var39);
                  break;
               default:
                  var23.translate(Math.sin((double)var29) * (double)var24 + var35, var37, -Math.cos((double)var29) * (double)var24 + var39);
            }

            int var41 = method_418__int(в(var3, var4, (float)var26 * 10.0F), 0.15F);
            int var42 = Х(var41, var5 * 0.5882353F);
            var23.mulPose(MC.gameRenderer.mainCamera().rotation());
            т(var22, var23.last().pose(), var28, ы(var42));
            var23.popPose();
         }
      }

      var23.popPose();
      ч(var22, field_422__Identifier_1cexznr);
   }

   public static void в(boolean var0, float var1, int var2) {
      НИ = var0;
      field_441_441__float = var1;
      сз = var2;
   }

   private static List<Vec3> ч(Vec3 var0, Vec3 var1, int var2, double var3) {
      int var5 = (1 << var2) + 1;
      Vec3[] var6 = new Vec3[var5];
      var6[0] = var0;
      var6[var5 - 1] = var1;
      в(var6, 0, var5 - 1, var3, field_5fc5__Random_6a59f);
      ArrayList var7 = new ArrayList(var5);

      for (Vec3 var11 : var6) {
         var7.add(var11);
      }

      return var7;
   }

   private static int Х(int var0, float var1) {
      return ColorUtils.packArgb(
         ColorUtils.red(var0), ColorUtils.green(var0), ColorUtils.blue(var0), (double)((float)ColorUtils.alpha(var0) * Mth.clamp(var1, 0.0F, 1.0F))
      );
   }

   private static void Х9() {
      field_415_441__List_1wvunsu.clear();
      field_441_415__float = 0.0F;
      Зд = 0L;
      field_441_41d__int = Integer.MIN_VALUE;
   }

   private static void в(PoseStack var0, BufferBuilder var1, double var2, double var4, double var6, float var8, float var9, int var10) {
      var0.pushPose();
      var0.translate(var2, var4, var6);
      var0.mulPose(MC.gameRenderer.mainCamera().rotation());
      Matrix4f var11 = var0.last().pose();
      Я(var1, var11, var8 * 2.1F, Х(var10, var9 * 0.48F));
      Я(var1, var11, var8, Х(var10, var9));
      var0.popPose();
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, float var5) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      float var6 = д(var4);
      if (!(var6 <= 0.01F)) {
         float var7 = var2.getBbHeight();
         float var8 = Mth.lerp(var6, 0.52F, 1.0F) * К(ад);
         var8 *= 1.0F + var5 * 0.18F;
         float var9 = 1.0F + 0.04F * (float)Math.sin((double)аИ * 3.1);
         float var10 = Math.max(0.68F, var2.getBbWidth() * 1.14F + 0.15F) * var8 * var9;
         Matrix4f var11 = var0.getPoseStack().last().pose();
         BufferBuilder var12 = method_432__BufferBuilder_3vl8vv();
         Vec3[] var13 = в(Э(new Vec3(0.0, 1.0, 0.0)), (double)(-аИ) * 0.55);
         в(var12, var11, var1.add(0.0, 0.035, 0.0), var13[0], var13[1], var10 * 1.32F, Х(method_418__int(var3, 0.18F), var6 * 0.4F));
         double var14 = (double)аИ * 1.28 + (double)var2.getId() * 0.17;
         double var16 = Math.toRadians(34.0 + 9.0 * Math.sin((double)аИ * 0.7));
         Vec3 var18 = new Vec3(Math.sin(var16) * Math.cos(var14), Math.cos(var16), Math.sin(var16) * Math.sin(var14));
         Vec3[] var19 = в(Э(var18), (double)аИ * 0.82);
         Vec3 var20 = var1.add(0.0, (double)var7 * 0.48, 0.0);
         в(var12, var11, var20, var19[0], var19[1], var10, Х(var3, var6 * (0.88F + var5 * 0.12F)));
         в(var12, ЕФ, true);
         float var21 = var10 * 0.85365856F;
         BufferBuilder var22 = method_432__BufferBuilder_3vl8vv();
         в(var22, var11, var20.x, var20.y, var20.z, var10 * (0.55F + var5 * 0.22F), Х(method_418__int(var3, 0.42F), var6 * (0.16F + var5 * 0.14F)));
         в(var22, var11, var20.x, var20.y, var20.z, var10 * 0.22F, Х(method_418__int(var3, 0.78F), var6 * (0.28F + var5 * 0.2F)));

         for (int var23 = 0; var23 < 5; var23++) {
            Vec3 var24 = в(var20, var19[0], var19[1], var21, var23);
            float var25 = 0.72F + 0.28F * (float)Math.sin((double)аИ * 4.2 + (double)var23 * 1.256637);
            в(var22, var11, var24.x, var24.y, var24.z, 0.11F * var25, Х(method_418__int(var3, 0.88F), var6 * 0.9F));
            в(var22, var11, var24.x, var24.y, var24.z, 0.2F * var25, Х(method_418__int(var3, 0.5F), var6 * 0.32F));
         }

         int[] var35 = new int[]{0, 2, 4, 1, 3};

         for (int var36 = 0; var36 < 3; var36++) {
            float var38 = (аИ * 0.42F + (float)var36 / 3.0F) % 1.0F;
            float var26 = var38 * 5.0F;
            int var27 = Math.min(4, (int)var26);
            float var28 = var26 - (float)var27;
            Vec3 var29 = в(var20, var19[0], var19[1], var21, var35[var27]);
            Vec3 var30 = в(var20, var19[0], var19[1], var21, var35[(var27 + 1) % 5]);
            Vec3 var31 = var29.lerp(var30, (double)var28);
            float var32 = 0.09F - (float)var36 * 0.015F;
            в(var22, var11, var31.x, var31.y, var31.z, var32, Х(method_418__int(var3, 0.92F), var6 * (0.7F - (float)var36 * 0.16F)));
            в(var22, var11, var31.x, var31.y, var31.z, var32 * 2.1F, Х(method_418__int(var3, 0.55F), var6 * (0.28F - (float)var36 * 0.06F)));
         }

         for (int var37 = 0; var37 < 5; var37++) {
            double var39 = (double)аИ * 1.55 + (double)var37 * Math.PI * 2.0 / 5.0;
            Vec3 var40 = var20.add(var19[0].scale(Math.cos(var39) * (double)var10 * 1.04)).add(var19[1].scale(Math.sin(var39) * (double)var10 * 1.04));
            в(var22, var11, var40.x, var40.y, var40.z, 0.07F, Х(method_418__int(var3, 0.7F), var6 * 0.48F));
         }

         в(var22, Ч, true);
      }
   }

   private static void в(BufferBuilder var0, ResourceLocation var1, boolean var2, RenderPipeline var3) {
      MeshData var4 = var0.build();
      if (var4 != null) {
         GpuBuffer var5 = null;

         try {
            DrawState var6 = var4.drawState();
            int var7 = var6.indexCount();
            AutoStorageIndexBuffer var8 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
            GpuBuffer var9 = var8.getBuffer(var7);
            IndexType var10 = var8.type();
            var5 = RenderSystem.getDevice().createBuffer(() -> Н9М, 32, var4.vertexBuffer());
            if (var2 && НО) {
               GlowDistortionRenderer.З.У(var5, var9, var10, var7, field_441_41d__float);
            }

            RenderTarget var11 = MC.gameRenderer.mainRenderTarget();
            CommandEncoder var12 = RenderSystem.getDevice().createCommandEncoder();
            AbstractTexture var13 = MC.getTextureManager().getTexture(var1);
            RenderPass var14 = var12.createRenderPass(
               () -> Н9е, sg.ec.compat.RenderSystem.getColorTextureView(var11), Optional.empty(), sg.ec.compat.RenderSystem.getDepthTextureView(var11), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var14);
               var14.setPipeline(var3);
               var14.bindTexture(Н98, var13.getTextureView(), var13.getSampler());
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

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, long var6) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      М(var2);
      float var8 = (float)(var6 % 360000L) / 11.5F;
      float var9 = (float)var6 * 0.001F;
      float var10 = 1.18F - 0.18F * var5;
      float var11 = (float)Math.sin(Math.toRadians((double)var8));
      float var12 = (float)Math.cos(Math.toRadians((double)var8));
      BufferBuilder var13 = method_432__BufferBuilder_3vl8vv();
      PoseStack var14 = var0.getPoseStack();

      for (int var15 = 0; var15 < ЕН.size(); var15++) {
         Vector3f var16 = ЕН.get(var15);
         float var17 = var16.x * var12 - var16.z * var11;
         float var18 = var16.x * var11 + var16.z * var12;
         float var19 = var17 * var10;
         float var20 = var18 * var10;
         float var21 = var16.y + (float)(0.035 * Math.sin((double)var9 * 1.7 + (double)var15 * 2.41));
         в(var13, var14, var1.x + (double)var19, var1.y + (double)var21, var1.z + (double)var20, 0.68F, Х(var3, var5 * 0.3F));
         в(var13, var14, var1.x + (double)var19, var1.y + (double)var21, var1.z + (double)var20, 0.36F, Х(method_418__int(var3, 0.28F), var5 * 0.42F));
      }

      в(var13, Ч, true, method_442__RenderPipeline_1e5847u());
      BufferBuilder var32 = method_432__BufferBuilder_3vl8vv();

      for (int var33 = 0; var33 < ЕН.size(); var33++) {
         Vector3f var34 = ЕН.get(var33);
         float var35 = var34.x * var12 - var34.z * var11;
         float var36 = var34.x * var11 + var34.z * var12;
         float var37 = var35 * var10;
         float var38 = var36 * var10;
         float var22 = var34.y + (float)(0.035 * Math.sin((double)var9 * 1.7 + (double)var33 * 2.41));
         float var23 = var8 * (var33 % 2 == 0 ? 1.15F : -0.9F) + (float)var33 * 37.7F;
         float var24 = (float)Math.sin((double)((float)var33 * 91.345F + 12.17F)) * 43758.547F;
         var24 -= (float)Math.floor((double)var24);
         float var25 = 0.075F + var24 * 0.115F;
         float var26 = 0.03F + ((float)Math.sin((double)(var9 * 0.8F + (float)var33 * 1.73F)) + 1.0F) * 0.06F;
         int var27 = ColorUtils.packArgb(ColorUtils.red(var3), ColorUtils.green(var3), ColorUtils.blue(var3), (double)Math.round(255.0F * var5));
         int var28 = ColorUtils.packArgb(ColorUtils.red(var3), ColorUtils.green(var3), ColorUtils.blue(var3), (double)Math.round(155.0F * var5));
         int var29 = method_418__int(var27, var26);
         int var30 = ColorUtils.lerpRgbaVector(var29, -1, 0.7F);
         var14.pushPose();
         var14.translate(var1.x, var1.y, var1.z);
         в(var32, var14, var37, var22, var38, var25 * 1.08F, var29, var30, var23, true, var33, true);
         в(var32, var14, var37, var22, var38, var25, var29, var30, var23, true, var33, false);
         var14.popPose();
      }

      ч(var32, method_42d__RenderPipeline_1e5847u());
   }

   private static double в(double var0, double var2, float var4, int var5, int var6, int var7) {
      double var8 = 2.45 + (var5 > 0 ? 0.05 : 0.0) + (var7 > 0 ? 0.04 : 0.0);
      double var10 = 0.045 + (var6 > 0 ? 0.018 : 0.0);
      double var12 = var0 + var10 * (double)var4 - var8 * (double)var4 * (double)var4;
      if (var12 >= var2) {
         return var12;
      } else {
         double var14 = Mth.clamp(Math.sqrt(Math.max(0.0, (var0 - var2) / var8)), 0.0, 0.96);
         double var16 = Mth.clamp(((double)var4 - var14) / Math.max(0.04, 1.0 - var14), 0.0, 1.0);
         double var18 = 0.065 + (var5 * var7 > 0 ? 0.018 : 0.0);
         double var20 = Math.abs(Math.sin(var16 * Math.PI * 2.15)) * var18 * (1.0 - var16) * (1.0 - var16);
         return var2 + var20;
      }
   }

   private static void в(
      BufferBuilder var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      int var13
   ) {
      Vector4f var14 = ColorUtils.normalizedArgb(var11);
      Vector4f var15 = ColorUtils.normalizedArgb(var12);
      Vector4f var16 = ColorUtils.normalizedArgb(var13);
      в(var0, var1, var2, var3, var4, 0.5F, 0.5F, var14);
      в(var0, var1, var8, var9, var10, 0.5F, 0.5F, var16);
      в(var0, var1, var5, var6, var7, 0.5F, 0.5F, var15);
      в(var0, var1, var5, var6, var7, 0.5F, 0.5F, var15);
   }

   private static void ч(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5, long var6) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      М(var2);
      byte var8 = 12;
      byte var9 = 20;
      int var10 = var8 + var9;
      float var11 = (float)(var6 % 360000L) / 40.0F;
      float var12 = (float)(var6 % 360000L) / 11.5F;
      float var13 = (float)var6 * 0.001F;
      float var14 = var2.getBbWidth() * 1.27F;
      float var15 = 0.08F * (0.85F + 0.55F * var5);
      float var16 = var2.getBbHeight();
      float var17 = 1.18F - 0.18F * var5;
      PoseStack var18 = var0.getPoseStack();
      BufferBuilder var19 = method_432__BufferBuilder_3vl8vv();

      for (int var20 = 0; var20 < var10; var20++) {
         TargetHighlightRenderer.CubeParticle var21 = в(var20, var8, var9, var11, var12, var13, var14, var16, var15, var17);
         float var22 = 0.18F + var21.size() * 3.6F;
         float var23 = 0.09F + var21.size() * 1.8F;
         в(var19, var18, var1.x + (double)var21.x(), var1.y + (double)var21.y(), var1.z + (double)var21.z(), var22, Х(var3, var5 * 0.24F));
         в(
            var19,
            var18,
            var1.x + (double)var21.x(),
            var1.y + (double)var21.y(),
            var1.z + (double)var21.z(),
            var23,
            Х(method_418__int(var3, 0.28F), var5 * 0.34F)
         );
      }

      в(var19, Ч, true);
      int var26 = ColorUtils.packArgb(ColorUtils.red(var3), ColorUtils.green(var3), ColorUtils.blue(var3), (double)Math.round(255.0F * var5));
      int var27 = ColorUtils.packArgb(ColorUtils.red(var3), ColorUtils.green(var3), ColorUtils.blue(var3), (double)Math.round(155.0F * var5));
      BufferBuilder var28 = method_432__BufferBuilder_3vl8vv();
      var18.pushPose();
      var18.translate(var1.x, var1.y, var1.z);

      for (int var29 = 0; var29 < var10; var29++) {
         TargetHighlightRenderer.CubeParticle var24 = в(var29, var8, var9, var11, var12, var13, var14, var16, var15, var17);
         в(var28, var18, var24.x(), var24.y(), var24.z(), var24.size() * 1.08F, var27, var4, var24.spin(), var29, var16, true);
         в(var28, var18, var24.x(), var24.y(), var24.z(), var24.size(), var26, var4, var24.spin(), var29, var16, false);
      }

      var18.popPose();
      ч(var28, field_415_445__RenderPipeline_1e5847u);
   }

   private static float Э(int var0, float var1) {
      float var2 = (float)Math.sin((double)var0 * 12.9898 + (double)var1 * 78.233);
      var2 *= 43758.547F;
      return var2 - (float)Math.floor((double)var2);
   }

   private static RenderPipeline method_425__RenderPipeline_1e5847u() {
      return Н西 ? Ел : Еф;
   }

   private static void в(BufferBuilder var0, ResourceLocation var1, boolean var2) {
      в(var0, var1, var2, field_415_429__RenderPipeline_1e5847u);
   }

   private static void Я(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      float var5 = д(var4);
      float var6 = var2.getBbHeight();
      float var7 = Mth.lerp(var5, 0.68F, 1.0F);
      float var8 = Math.max(0.72F, var2.getBbWidth() * 1.15F + 0.16F) * var7;
      double var9 = (double)аИ * 2.0 + (double)var2.getId() * 0.17;
      double var11 = Math.toRadians(22.0);
      Vec3 var13 = new Vec3(Math.sin(var11) * Math.cos(var9), Math.cos(var11), Math.sin(var11) * Math.sin(var9));
      Vec3[] var14 = ч(var13);
      Vec3 var15 = var1.add(0.0, (double)(var6 * 0.46F), 0.0);
      Matrix4f var16 = var0.getPoseStack().last().pose();
      BufferBuilder var17 = method_432__BufferBuilder_3vl8vv();
      ч(var17, var16, var15, var14[0], var14[1], var8 * 2.72F, Х(var3, var5 * 0.22F));
      ч(var17, var16, var15, var14[0], var14[1], var8 * 2.6667F, Х(method_418__int(var3, 0.48F), var5 * 0.94F));
      ч(var17, Ез);
      BufferBuilder var18 = method_432__BufferBuilder_3vl8vv();
      double var19 = (double)аИ * 5.0;

      for (int var21 = 0; var21 < 13; var21++) {
         float var22 = 1.0F - (float)var21 / 13.0F;
         double var23 = var19 - (double)var21 * 0.075;
         Vec3 var25 = var15.add(var14[0].scale(Math.cos(var23) * (double)var8)).add(var14[1].scale(Math.sin(var23) * (double)var8));
         float var26 = var5 * var22 * var22 * 0.42F;
         float var27 = 0.07F + var22 * 0.105F;
         в(var18, var16, var25.x, var25.y, var25.z, var27, Х(method_418__int(var3, 0.72F), var26));
      }

      в(var18, Ч, true);
   }

   public static void в(boolean var0, boolean var1) {
      НВ = var0;
      НЬ = var1;
   }

   private static void Хя() {
      field_430_49__float = 1.0F;
      field_430_44b__float = 0.0F;
      З诶 = 0.0;
      Н诶 = false;
      field_441_415__int = Integer.MIN_VALUE;
   }

   private static Vec3 в(Vec3 var0, double var1, double var3, float var5, float var6, int var7, float var8) {
      double var9 = (double)var5 + (double)((float)var7 * var6) * Math.PI * 2.0 * (double)var8 + (field_5fc5__Random_6a59f.nextDouble() - 0.5) * 0.35;
      double var11 = var3 * (0.92 + field_5fc5__Random_6a59f.nextDouble() * 0.16);
      double var13 = var1 * (0.06 + (double)var8 * 0.88) + (field_5fc5__Random_6a59f.nextDouble() - 0.5) * var1 * 0.05;
      return var0.add(Math.cos(var9) * var11, var13, Math.sin(var9) * var11);
   }

   private static float Й(float var0) {
      return var0 * var0 * var0 * (var0 * (var0 * 6.0F - 15.0F) + 10.0F);
   }

   private static void в(BufferBuilder var0, Matrix4f var1, List<Vec3> var2, float var3, int var4) {
      if (var2.size() >= 2 && !(var3 <= 1.0E-4F)) {
         Vec3 var5 = Vec3.ZERO;
         Vec3[] var6 = new Vec3[var2.size() - 1];

         for (int var7 = 0; var7 < var2.size() - 1; var7++) {
            Vec3 var8 = var2.get(var7);
            Vec3 var9 = var2.get(var7 + 1);
            Vec3 var10 = var9.subtract(var8);
            if (var10.lengthSqr() < 1.0E-10) {
               var6[var7] = var7 > 0 ? var6[var7 - 1] : new Vec3(1.0, 0.0, 0.0);
            } else {
               var10 = var10.normalize();
               Vec3 var11 = var8.add(var9).scale(0.5);
               Vec3 var12 = var5.subtract(var11);
               if (var12.lengthSqr() < 1.0E-8) {
                  var12 = new Vec3(0.0, 0.0, 1.0);
               }

               Vec3 var13 = var10.cross(var12.normalize());
               if (var13.lengthSqr() < 1.0E-8) {
                  var13 = var10.cross(new Vec3(0.0, 1.0, 0.0));
                  if (var13.lengthSqr() < 1.0E-8) {
                     var13 = new Vec3(1.0, 0.0, 0.0);
                  }
               }

               var13 = var13.normalize();
               if (var7 > 0 && var13.dot(var6[var7 - 1]) < 0.0) {
                  var13 = var13.scale(-1.0);
               }

               var6[var7] = var13;
            }
         }

         Vec3[] var15 = new Vec3[var2.size()];

         for (int var16 = 0; var16 < var2.size(); var16++) {
            Vec3 var18;
            if (var16 == 0) {
               var18 = var6[0];
            } else if (var16 == var2.size() - 1) {
               var18 = var6[var6.length - 1];
            } else {
               Vec3 var22 = var6[var16 - 1];
               Vec3 var24 = var6[var16];
               var18 = var22.add(var24);
               if (var18.lengthSqr() < 1.0E-8) {
                  var18 = var22;
               } else {
                  var18 = var18.normalize();
               }
            }

            var15[var16] = var18.scale((double)(var3 * ч(var16, var2.size())));
         }

         for (int var17 = 0; var17 < var2.size() - 1; var17++) {
            Vec3 var20 = var2.get(var17);
            Vec3 var23 = var2.get(var17 + 1);
            Vec3 var25 = var20.subtract(var15[var17]);
            Vec3 var26 = var20.add(var15[var17]);
            Vec3 var28 = var23.subtract(var15[var17 + 1]);
            Vec3 var14 = var23.add(var15[var17 + 1]);
            в(var0, var1, (float)var25.x, (float)var25.y, (float)var25.z, 0.0F, 0.5F, var4);
            в(var0, var1, (float)var26.x, (float)var26.y, (float)var26.z, 1.0F, 0.5F, var4);
            в(var0, var1, (float)var14.x, (float)var14.y, (float)var14.z, 1.0F, 0.5F, var4);
            в(var0, var1, (float)var28.x, (float)var28.y, (float)var28.z, 0.0F, 0.5F, var4);
         }
      }
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, int var4, float var5) {
      Vec3 var6 = MC.gameRenderer.mainCamera().position();
      Vec3 var7 = var1.add(0.0, (double)var2.getBbHeight() * 0.5, 0.0).subtract(var6);
      BufferBuilder var8 = method_432__BufferBuilder_3vl8vv();
      PoseStack var9 = var0.getPoseStack();
      var9.pushPose();
      var9.translate(var7.x, var7.y, var7.z);
      var9.scale(1.5F, 1.5F, 1.5F);
      double var10 = (double)(System.currentTimeMillis() - ЗЬ) / 4.0;

      for (int var12 = 0; var12 < 4; var12++) {
         for (int var13 = 0; var13 < 9; var13++) {
            var9.pushPose();
            float var14 = (float)var13 / 8.0F;
            float var15 = (0.55F * (1.0F - var14) + 0.2F * var14) * 0.5F;
            double var16 = var10 - (double)var12 * 125.0;
            double var18 = 0.2 * (var16 - (double)var13 * 10.0) / 15.0;
            double var20 = 0.0;
            double var22 = -Math.cos(var18) * 0.45;
            double var24 = Math.sin(var18) * 0.45;
            switch (var12) {
               case 0:
                  var20 += (double)((float)var13 * 0.045F);
                  var9.translate(var22, var20 + 0.35F, var24);
                  break;
               case 1:
               case 3:
                  var20 -= (double)((float)var13 * 0.045F);
                  var9.translate(var22, var20 - 0.35F, var24);
                  break;
               case 2:
               default:
                  var20 += (double)((float)var13 * 0.045F);
                  var9.translate(var22, var20, var24);
            }

            int var26 = Х(в(var3, var4, var13 * 25, false), var5);
            var9.mulPose(MC.gameRenderer.mainCamera().rotation());
            Matrix4f var27 = var9.last().pose();
            т(var8, var27, var15, ы(var26));
            if (НВ) {
               int var28 = Х(method_418__int(var26, 0.2F), 0.35F);
               т(var8, var27, var15 * 1.5F, ы(var28));
               т(var8, var27, var15 * 2.25F, ы(Х(var28, 0.2F)));
            }

            var9.popPose();
         }
      }

      var9.popPose();
      ч(var8, field_422__Identifier_1cexznr);
   }

   private static BufferBuilder ч() {
      return ManagedVertexBuffer.shared().begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
   }

   private static void в(BufferBuilder var0, Matrix4f var1, double var2, double var4, double var6, int var8, float var9) {
      if (!(var9 <= 0.01F)) {
         float var10 = Т(field_430_49__float);
         double var11 = 3.1 * (double)var10;
         int var13 = Х(var8, var9);
         int var14 = Х(var8, var9 * 0.4F);
         float var15 = 0.12F + 0.24F * (1.0F - var10);
         double var16 = 0.55 * (double)var10;

         for (int var18 = 0; var18 < 26; var18++) {
            double var19 = (Math.PI * 2) * (double)var18 / 26.0 + З诶 * 0.15;
            double var21 = var2 + Math.cos(var19) * var11;
            double var23 = var6 + Math.sin(var19) * var11;
            double var25 = var4 + Math.sin(var19 * 3.0 + (double)(field_430_49__float * 6.0F)) * var16 * 0.35;
            в(var0, var1, var21, var25, var23, var15, var13);
            в(var0, var1, var21, var25, var23, var15 * 1.5F, var14);
         }
      }
   }

   private static Vec3 в(Vec3 var0) {
      Vec3 var1 = var0.normalize();
      Vec3 var2 = Math.abs(var1.y) < 0.9 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var3 = var1.cross(var2).normalize();
      Vec3 var4 = var1.cross(var3).normalize();
      double var5 = field_5fc5__Random_6a59f.nextDouble() * Math.PI * 2.0;
      return var3.scale(Math.cos(var5)).add(var4.scale(Math.sin(var5)));
   }

   private static void в(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, Vector4f var7) {
      var0.addVertex(var1, var2, var3, var4).setUv(var5, var6).setColor(var7.x, var7.y, var7.z, var7.w);
   }

   private static int в(int var0, int var1, int var2, float var3, float var4) {
      int var5 = ThemeEditor.Ум() ? ColorUtils.animatedAccent(var2) : в(var0, var1, var2, false);
      int var6 = method_418__int(var5, 1.0F - var4);
      if (var3 > 0.0F) {
         int var7 = ColorUtils.animateSaturatedGradient(-3329486, -29556, var2, 4);
         var6 = ColorUtils.lerpRgbaVector(var6, var7, var3);
      }

      return var6;
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5) {
      var1 = var1.subtract(MC.gameRenderer.mainCamera().position());
      float var7 = (float)Math.sin((double)(аИ * 3.0F)) * 0.08F;
      float var8 = 1.0F + 0.04F * (float)Math.sin((double)(аИ * 2.0F));
      float var9 = (0.42F + var2.getBbWidth() * 0.32F) * var4 * К(ад) * var8;
      if (!(var9 <= 0.001F)) {
         double var10 = var1.x;
         double var12 = var1.y + (double)var2.getBbHeight() + 0.85F + (double)var7;
         double var14 = var1.z;
         float var16 = -MC.gameRenderer.mainCamera().yRot();
         PoseStack var17 = var0.getPoseStack();
         BufferBuilder var18 = method_432__BufferBuilder_3vl8vv();
         var17.pushPose();
         var17.translate(var10, var12, var14);
         var17.mulPose(Axis.YP.rotationDegrees(var16));
         int var19 = Х(ColorUtils.lerpRgba(var3, -1, 0.3F), 0.1764706F * var4);
         Я(var18, var17.last().pose(), var9 * 2.1F, var19);
         var17.popPose();
         в(var18, щ, true);
         var17.pushPose();
         var17.translate(var10, var12, var14);
         var17.mulPose(Axis.YP.rotationDegrees(var16));
         var17.scale(var9, var9, var9);
         в(var17, var3, var4, var5);
         var17.popPose();
      }
   }

   private static void в(BufferBuilder var0, PoseStack var1, double var2, double var4, double var6, float var8, int var9) {
      var1.pushPose();
      var1.translate(var2, var4, var6);
      var1.mulPose(MC.gameRenderer.mainCamera().rotation());
      Я(var0, var1.last().pose(), var8, var9);
      var1.popPose();
   }

   private static void ч(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4) {
      if (field_441_429__int != var2.getId()) {
         field_417__LinkedList_1giojb.clear();
         ЗИ = 0L;
         field_441_429__int = var2.getId();
      }

      Vec3 var5 = MC.gameRenderer.mainCamera().position();
      double var6 = var1.x;
      double var8 = var1.y + (double)var2.getBbHeight() / 2.0;
      double var10 = var1.z;
      double var12 = var6 - var5.x;
      double var14 = var8 - var5.y;
      double var16 = var10 - var5.z;
      long var18 = System.currentTimeMillis();
      PoseStack var20 = var0.getPoseStack();
      BufferBuilder var21 = method_432__BufferBuilder_3vl8vv();
      в(var20, var21, var5, var4, var3);

      for (int var22 = 0; var22 < 20; var22++) {
         float var23 = 1.0F - (float)var22 / 20.0F * 0.7F;
         double var24 = 0.15 * ((double)var18 - (double)var22 * 10.0) / 25.0;
         float var26 = (float)(0.285 * (double)var23);
         в(var20, var21, var12, var14, var16, var24, 1.0, 1.0, -1.0, var26, var4, var3);
         в(var20, var21, var12, var14, var16, var24, -1.0, 1.0, -1.0, var26, var4, var3);
         в(var20, var21, var12, var14, var16, var24, -1.0, -1.0, 1.0, var26, var4, var3);
      }

      в(var6, var8, var10, var18, var4);
      в(var21, field_4f__Identifier_1cexznr, true);
   }

   private static void ч(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, long var5, boolean var7) {
      double var8 = (double)System.nanoTime() * 1.0E-9;
      float var10 = (float)(var8 * 0.75);
      if (var7 && var5 - ЗХ >= 60L && field_415_5fc5__List_1wvunsu.size() < 18) {
         for (int var11 = 0; var11 < 2 && field_415_5fc5__List_1wvunsu.size() < 18; var11++) {
            field_415_5fc5__List_1wvunsu.add(в(var2, var1, var5, var10));
         }

         ЗХ = var5;
      }

      field_415_5fc5__List_1wvunsu.removeIf(var2x -> var5 - var2x.ЕЙ > var2x.ЕЮ);
      if (!field_415_5fc5__List_1wvunsu.isEmpty() && !(var4 <= 0.01F)) {
         Vec3 var35 = MC.gameRenderer.mainCamera().position();
         Matrix4f var12 = var0.getPoseStack().last().pose();
         PoseStack var13 = var0.getPoseStack();
         int var14 = method_418__int(var3, 0.4F);
         int var15 = method_418__int(var3, 0.9F);
         BufferBuilder var16 = method_432__BufferBuilder_3vl8vv();
         BufferBuilder var17 = method_432__BufferBuilder_3vl8vv();

         for (TargetHighlightRenderer.PolylineState var19 : field_415_5fc5__List_1wvunsu) {
            float var20 = (float)(var5 - var19.ЕЙ) / (float)var19.ЕЮ;
            if (!(var20 < 0.0F) && !(var20 > 1.0F)) {
               float var21 = (float)Math.sin(Math.PI * (double)Mth.clamp(var20, 0.0F, 1.0F));
               var21 = Т(var21);
               float var22 = var4 * var21;
               if (!(var22 <= 0.02F)) {
                  double var23 = (double)(System.nanoTime() - var19.ЕФ) * 1.0E-9;
                  float var25 = (float)(var23 * (double)var19.Зу * (double)var19.НШ);
                  float var26 = (float)Math.cos((double)var25);
                  float var27 = (float)Math.sin((double)var25);
                  ArrayList var28 = new ArrayList(var19.о.size());

                  for (Vec3 var30 : var19.о) {
                     double var31 = var30.x * (double)var26 - var30.z * (double)var27;
                     double var33 = var30.x * (double)var27 + var30.z * (double)var26;
                     var28.add(var1.add(var31, var30.y, var33).subtract(var35));
                  }

                  if (var28.size() >= 2) {
                     for (int var37 = 0; var37 < var28.size(); var37++) {
                        Vec3 var38 = (Vec3)var28.get(var37);
                        float var39 = 1.0F - (float)var37 / (float)Math.max(1, var28.size() - 1) * 0.3F;
                        в(var16, var13, var38.x, var38.y, var38.z, 0.34F * var39 * var19.З0, Х(var3, var22 * 0.18F));
                        в(var16, var13, var38.x, var38.y, var38.z, 0.18F * var39 * var19.З0, Х(var14, var22 * 0.3F));
                        в(var16, var13, var38.x, var38.y, var38.z, 0.09F * var39 * var19.З0, Х(var15, var22 * 0.42F));
                     }

                     в(var17, var12, var28, 0.05F * var19.З0, Х(var3, var22 * 0.6F));
                     в(var17, var12, var28, 0.028F * var19.З0, Х(var14, var22 * 0.85F));
                     в(var17, var12, var28, 0.014F * var19.З0, Х(var15, var22));
                     в(var17, var12, var28, 0.006F * var19.З0, Х(-1, var22));
                  }
               }
            }
         }

         в(var16, Ч, false, ЕА);
         в(var17, щ, false, ЕА);
      }
   }

   private static TargetHighlightRenderer.CubeParticle в(
      int var0, int var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      if (var0 >= var1) {
         int var25 = var0 - var1;
         int var26 = var25 * ЕН.size() / var2;
         Vector3f var27 = ЕН.get(var26);
         float var28 = (float)Math.toRadians((double)var4);
         float var29 = Mth.sin((double)var28);
         float var30 = Mth.cos((double)var28);
         float var31 = var27.x * var30 - var27.z * var29;
         float var33 = var27.x * var29 + var27.z * var30;
         float var35 = Mth.sqrt(var31 * var31 + var33 * var33);
         float var36 = var6 * 0.82F;
         float var20 = Math.max(var35 * 1.18F, var36);
         if (var35 > 1.0E-5F) {
            float var21 = var20 / var35;
            var31 *= var21;
            var33 *= var21;
         }

         var31 *= var9;
         var33 *= var9;
         float var37 = var27.y + (float)Math.sin((double)(var5 * 1.7F + (float)var25 * 2.41F)) * 0.035F;
         float var22 = Я(var25, 6.8F);
         float var23 = var8 * (0.88F + var22 * 0.5F);
         float var24 = var4 * (var25 % 2 == 0 ? 1.15F : -0.9F) + (float)var25 * 37.7F;
         return new TargetHighlightRenderer.CubeParticle(var31, var37, var33, var23, var24);
      } else {
         float var10 = 360.0F * (float)var0 / (float)var1;
         float var11 = (float)Math.toRadians((double)(var10 + var3));
         float var12 = 0.82F + Math.abs((float)Math.sin((double)(var11 * 2.0F))) * 0.42F;
         float var13 = var6 * var12 * var9;
         float var14 = (float)Math.sin((double)var11) * var13;
         float var15 = (float)Math.cos((double)var11) * var13;
         float var16 = 0.18F + Math.abs((float)Math.sin((double)(var11 * 1.75F + var3 * 0.02F)));
         float var17 = var7 * (0.08F + 0.82F * var16);
         float var18 = var8 * (0.82F + Math.abs((float)Math.sin((double)(var11 * 1.35F))) * 0.45F);
         float var19 = var3 * 1.5F + var10 * 14.0F;
         return new TargetHighlightRenderer.CubeParticle(var14, var17, var15, var18, var19);
      }
   }

   private static boolean ъ(String var0) {
      if (НЫ5.equals(var0)) {
         return TargetBladeRenderer.БЕ();
      } else if (НЫэ.equals(var0)) {
         return НК;
      } else {
         return НЫ2.equals(var0) ? Н西 : true;
      }
   }

   private static Vec3 в(Vec3 var0, Vec3 var1, Vec3 var2, float var3, int var4) {
      double var5 = (Math.PI / 2) + (double)var4 * Math.PI * 2.0 / 5.0;
      return var0.add(var1.scale(Math.cos(var5) * (double)var3)).add(var2.scale(Math.sin(var5) * (double)var3));
   }

   private static float Т(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static void Хи() {
      ЗС = 0L;
      field_430_448__float = 0.0F;
      field_430_446__float = 0.0F;
      field_41f__LivingEntity_2zo57r = null;
      ад = 0.0F;
      аИ = 0.0F;
      field_417_41e__long = 0L;
      Щю = "";
      ЕЗ.clear();
      field_430_5f__int = Integer.MIN_VALUE;
      ЕН.clear();
      field_430_30__int = Integer.MIN_VALUE;
      field_415_429__List_1wvunsu.clear();
      field_417_412__long = 0L;
      if (field_4f__TextureTarget_1m9mgy2 != null) {
         field_4f__TextureTarget_1m9mgy2.destroyBuffers();
         field_4f__TextureTarget_1m9mgy2 = null;
      }

      field_415_445__List_1wvunsu.clear();
      З3 = 0L;
      field_415_5fc5__List_1wvunsu.clear();
      ЗХ = 0L;
      Щч = "";
      Щп = "";
      ЩЫ = "";
      field_417__LinkedList_1giojb.clear();
      ЗИ = 0L;
      field_441_429__int = Integer.MIN_VALUE;
      Хя();
      Х9();
      LightningTargetRenderer.Iс();
      TargetScanRenderer.release();
      TargetBladeRenderer.ил();
      Х必();
      сл = Integer.MIN_VALUE;
      НУ = false;
      field_441_430__float = 0.0F;
      Нб = false;
      НС = false;
      ЗБ = 0.0;
      З西 = 0.0;
      ЗК = 0.0;
      З弟 = 0.0;
      field_417_41e__double = 0.0;
      field_417_412__double = 0.0;
   }

   private static void в(WorldRenderEvent var0, Vec3 var1, LivingEntity var2, int var3, float var4, float var5, boolean var6, float var7) {
      Matrix4f var8 = var0.getPoseStack().last().pose();
      Vec3 var9 = MC.gameRenderer.mainCamera().position();
      boolean var10 = var6 && var2.hurtTime > 7;
      if (var10 && !Нб) {
         ЗК = ЗБ;
         З弟 = З西;
         field_417_41e__double = ЗК;
         field_417_412__double = З弟;
         switch (field_5fc5__Random_6a59f.nextInt(4)) {
            case 0:
               field_417_412__double++;
               break;
            case 1:
               field_417_412__double--;
               break;
            case 2:
               field_417_41e__double++;
               break;
            default:
               field_417_41e__double--;
         }

         field_441_430__float = 0.0F;
         НС = true;
         Нб = true;
      } else if (!var10) {
         Нб = false;
      }

      if (!var6 && НС) {
         float var11 = Т(field_441_430__float);
         ЗБ = Mth.lerp((double)var11, ЗК, field_417_41e__double);
         З西 = Mth.lerp((double)var11, З弟, field_417_412__double);
         НС = false;
      }

      if (НС) {
         field_441_430__float = Math.min(1.0F, field_441_430__float + var5 / 0.22F);
         if (field_441_430__float >= 1.0F) {
            ЗБ = field_417_41e__double;
            З西 = field_417_412__double;
            НС = false;
         }
      }

      float var39 = Т(field_441_430__float);
      float var12 = 0.0F;
      var12 = Т(var12);
      float var13 = var6 ? Mth.clamp(var4, 0.0F, 1.0F) : 1.0F;
      float var14 = var6 ? Math.min(1.08F, К(Т(var13))) : 1.0F;
      float var15 = var6 ? 0.0F : Mth.clamp(1.0F - var4, 0.0F, 1.0F);
      double var16 = 1.0;
      double var18 = 0.18 + (double)var14 * 0.82;
      double var20 = 0.34 * var16 * var18;
      double var22 = 0.155 * var16 * var18;
      double var24 = 0.031 * var16 * (0.2 + (double)var14 * 0.8);
      double var26 = НС ? Mth.lerp((double)var39, ЗК, field_417_41e__double) : ЗБ;
      double var28 = НС ? Mth.lerp((double)var39, З弟, field_417_412__double) : З西;
      Vec3 var30 = var1.add(0.0, (double)var2.getBbHeight() * 0.58, 0.0);
      double var31 = (double)(-var2.getBbHeight()) * 0.58 + var24;
      int var33 = ThemeEditor.Я(ThemeColorRole.MAIN);
      int var34 = НБ ? ColorUtils.lerpRgbaVector(var33, -65536, var7) : var33;
      float var35 = var6 ? 1.0F : 1.0F - Т(Mth.clamp((var15 - 0.76F) / 0.24F, 0.0F, 1.0F));
      int var36 = Х(var34, var35);
      RenderTarget var37 = MC.gameRenderer.mainRenderTarget();
      З(var37.width, var37.height);
      BufferBuilder var38 = method_432__BufferBuilder_3vl8vv();
      в(var38, var8, var30, var9, var26, var28, var20, var22, var24, var31, var15, var36);
      в(var38, ЕГ, field_422__TextureTarget_1m9mgy2, true);
      if (НО) {
         GlowDistortionRenderer.З.У(field_422__TextureTarget_1m9mgy2, field_441_41d__float);
      }

      сД = var34;
      field_441_429__float = 1.0F + var12 * 0.35F;
      НУ = true;
   }

   private static void в(BufferBuilder var0, ResourceLocation var1) {
      в(var0, var1, false);
   }

   private static void М(LivingEntity var0) {
      if (field_430_30__int != var0.getId()) {
         field_430_30__int = var0.getId();
         ЕН.clear();
         float var1 = var0.getBbWidth() * 0.85F + 0.12F;
         float var2 = var0.getBbHeight();
         float[][] var3 = new float[][]{
            {18.0F, 0.16F, 0.42F},
            {205.0F, 0.78F, 0.95F},
            {112.0F, 0.35F, 0.6F},
            {300.0F, 0.58F, 0.82F},
            {55.0F, 0.48F, 0.35F},
            {238.0F, 0.2F, 1.05F},
            {150.0F, 0.68F, 0.58F},
            {342.0F, 0.88F, 0.9F},
            {88.0F, 0.55F, 0.48F},
            {275.0F, 0.4F, 1.12F},
            {24.0F, 0.72F, 0.68F},
            {190.0F, 0.3F, 0.38F},
            {128.0F, 0.62F, 0.94F},
            {318.0F, 0.83F, 0.55F},
            {63.0F, 0.12F, 0.76F},
            {224.0F, 0.5F, 1.08F},
            {165.0F, 0.92F, 0.45F},
            {355.0F, 0.26F, 0.87F},
            {98.0F, 0.66F, 0.62F},
            {260.0F, 0.44F, 1.0F},
            {38.0F, 0.76F, 0.52F},
            {208.0F, 0.57F, 0.72F},
            {330.0F, 0.14F, 0.58F},
            {82.0F, 0.32F, 0.5F},
            {176.0F, 0.5F, 0.68F},
            {286.0F, 0.7F, 0.56F},
            {44.0F, 0.88F, 0.74F}
         };

         for (float[] var7 : var3) {
            float var8 = (float)Math.toRadians((double)var7[0]);
            float var9 = var1 * var7[2];
            ЕН.add(new Vector3f(Mth.cos((double)var8) * var9, Mth.clamp(var7[1] * var2, 0.08F, var2 - 0.04F), Mth.sin((double)var8) * var9));
         }
      }
   }

   private static int з(int var0) {
      int var1 = var0 * 374761393 + 668265263;
      var1 = (var1 ^ var1 >> 13) * 1274126177;
      return var1 & 0xFF;
   }

   private static void в(TargetHighlightRenderer.AnimatedHighlightState var0, Vec3 var1, float var2, float var3, int var4, List<Vec3> var5) {
      var5.clear();
      byte var6 = 12;
      Vec3[] var7 = new Vec3[var6];
      float var8 = var0.ЕУ + (float)var4 * 19.37F;
      float var9 = Math.max(var0.Е西, 1.0F);

      for (int var10 = 0; var10 < var6; var10++) {
         float var11 = (float)var10 / (float)(var6 - 1);
         float var12 = (Э(var10 + 3 + var4 * 11, var8) - 0.5F) * 0.35F;
         float var13 = (Э(var10 + 71 + var4 * 5, var8) - 0.5F) * 0.1F;
         float var14 = (Э(var10 + 19 + var4, var8) - 0.5F) * 0.07F;
         double var15 = var0.field_897f__double + (double)((float)var0.Ел * var9) * Math.PI * 2.0 * (double)var11 + (double)var12;
         double var17 = (double)(var3 * var0.ЕО * (1.0F + var13));
         var17 = (double)Mth.clamp((float)var17, var3 * 0.92F, var3 * 1.1F);
         double var19 = (double)(var2 * Mth.lerp(var11, var0.Е弟, var0.ЕК) + var2 * var14);
         var7[var10] = var1.add(Math.cos(var15) * var17, var19, Math.sin(var15) * var17);
      }

      в(var7, 0, var6 - 1, (double)var3 * 0.14, 0, new Random((long)Float.floatToIntBits(var8) * 31L + (long)var4 * 97L));

      for (int var21 = 0; var21 < var6; var21++) {
         Vec3 var23 = var7[var21].subtract(var1);
         double var25 = Math.sqrt(var23.x * var23.x + var23.z * var23.z);
         if (var25 > 1.0E-6) {
            double var28 = (double)(var3 * var0.ЕО);
            double var16 = var28 / var25;
            double var18 = 0.55;
            var7[var21] = var1.add(var23.x * (1.0 - var18 + var18 * var16), var23.y, var23.z * (1.0 - var18 + var18 * var16));
         }
      }

      for (int var22 = 0; var22 < 28; var22++) {
         float var24 = (float)var22 / 27.0F;
         float var26 = var24 * (float)(var6 - 1);
         int var27 = Math.min(var6 - 2, (int)var26);
         float var29 = var26 - (float)var27;
         var5.add(var7[var27].lerp(var7[var27 + 1], (double)var29));
      }
   }

   private static void И(LivingEntity var0) {
      if (сл != var0.getId()) {
         сл = var0.getId();
         field_441_417__float = (float)(var0.getId() % 1000) * 0.0628F;
      }
   }

   private static final class AnimatedHighlightState {
      private final double field_897f__double;
      private final int Ел;
      private final float Е西;
      private final float ЕК;
      private final float Е弟;
      private final float ЕО;
      private final float ЕВ;
      private final float ЕЬ;
      private final int ЕД;
      private final float ЕУ;
      private final long field_897f__long;
      private final long К;
      private final float Еб;

      private AnimatedHighlightState(
         double var1,
         int var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         int var10,
         float var11,
         long var12,
         long var14,
         float var16
      ) {
         this.field_897f__double = var1;
         this.Ел = var3;
         this.Е西 = var4;
         this.ЕК = var5;
         this.Е弟 = var6;
         this.ЕО = var7;
         this.ЕВ = var8;
         this.ЕЬ = var9;
         this.ЕД = var10;
         this.ЕУ = var11;
         this.field_897f__long = var12;
         this.К = var14;
         this.Еб = var16;
      }
   }

   private static record CubeParticle(float x, float y, float z, float size, float spin) {
   }

   private static final class HighlightOrigin {
      private double Нл;
      private double НД;
      private double НШ;
      private boolean ЩА;
      private final List<TargetHighlightRenderer.HighlightPoint> ЕШ = new ArrayList<>();
   }

   private static final class HighlightPoint {
      private float З9;
      private float Зк;
      private float З3;
      private float З衣;

      private HighlightPoint(float var1, float var2, float var3, float var4) {
         this.З9 = var1;
         this.Зк = var2;
         this.З3 = var3;
         this.З衣 = var4;
      }
   }

   private static final class LightningBranch {
      private final List<Vec3> Еч;
      private final float ПЛ;
      private final float ПO;

      private LightningBranch(List<Vec3> var1, float var2, float var3) {
         this.Еч = var1;
         this.ПЛ = var2;
         this.ПO = var3;
      }
   }

   private static final class LightningState {
      private final List<TargetHighlightRenderer.LightningBranch> ж;
      private final Vec3 Г;
      private final Vec3 т;
      private final long ЕП;
      private final long Еф;
      private final float ЗК;
      private final int З西;
      private final double Ес;
      private final double Ех;
      private final float З弟;
      private final float ЗО;

      private LightningState(
         List<TargetHighlightRenderer.LightningBranch> var1,
         Vec3 var2,
         Vec3 var3,
         long var4,
         long var6,
         float var8,
         int var9,
         double var10,
         double var12,
         float var14,
         float var15
      ) {
         this.ж = var1;
         this.Г = var2;
         this.т = var3;
         this.ЕП = var4;
         this.Еф = var6;
         this.ЗК = var8;
         this.З西 = var9;
         this.Ес = var10;
         this.Ех = var12;
         this.З弟 = var14;
         this.ЗО = var15;
      }
   }

   private static final class OrbitParticle {
      private final Vec3 Ц;
      private final long Зп;
      private final float ап;
      private final float аЫ;

      private OrbitParticle(Vec3 var1, long var2, float var4, float var5) {
         this.Ц = var1;
         this.Зп = var2;
         this.ап = var4;
         this.аЫ = var5;
      }
   }

   private static final class PolylineState {
      private final List<Vec3> о;
      private final long ЕЙ;
      private final long ЕФ;
      private final long ЕЮ;
      private final float З_;
      private final float З0;
      private final int НШ;
      private final float Зу;

      private PolylineState(List<Vec3> var1, long var2, long var4, long var6, float var8, float var9, int var10, float var11) {
         this.о = var1;
         this.ЕЙ = var2;
         this.ЕФ = var4;
         this.ЕЮ = var6;
         this.З_ = var8;
         this.З0 = var9;
         this.НШ = var10;
         this.Зу = var11;
      }
   }

   private static final class TimedHighlight {
      private final double ЗП;
      private final double Зф;
      private final double Зл;
      private final long ЕВ;
      private final int Щй;
      private float ЩO;
      private float ЩТ;
      private float ЩЧ = 1.0F;
      private long ЕЬ;
      private long ЕУ = 100L;
      private static final long 必ЗЯ = 100L;
      private static final long 必ЗЦ = 200L;
      private static final long 必З4 = 50L;

      private TimedHighlight(double var1, double var3, double var5, long var7, int var9) {
         this.ЗП = var1;
         this.Зф = var3;
         this.Зл = var5;
         this.ЕВ = var7;
         this.Щй = var9;
         this.ЕЬ = var7;
      }

      private void Г(long var1) {
         float var3 = Mth.clamp((float)(var1 - this.ЕЬ) / (float)this.ЕУ, 0.0F, 1.0F);
         this.ЩO = Mth.lerp(var3, this.ЩТ, this.ЩЧ);
         this.ЩТ = this.ЩO;
         this.ЩЧ = var1 - this.ЕВ < 200L ? 1.0F : 0.0F;
         this.ЕЬ = var1;
         this.ЕУ = 50L;
      }
   }
}
