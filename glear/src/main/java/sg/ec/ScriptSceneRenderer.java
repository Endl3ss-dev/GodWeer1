package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;
public final class ScriptSceneRenderer implements AutoCloseable {
   private static final String ЕС衣 = new String("3D scene is too large");
   private static final String ЕСХ = new String("\n");
   private final ManagedVertexBuffer managedVertexBuffer = new ManagedVertexBuffer(1048576);
   private final Matrix4f 必 = new Matrix4f();
   private final Vector3f field_417__Vector3f_j3d7py = new Vector3f();
   private TextureTarget з;
   private GpuBuffer А;
   private int НЪ;
   private String Е西 = "";
   private BufferBuilder field_417__BufferBuilder_3vl8vv;
   private int Нй = 2;
   private int НЯ = 32;
   private int НЦ;
   private static final int ЕСк = 1048576;
   private static final int ЕС3 = 32768;
   private static final String ЕС1 = new String("Invalid 3D scene");
   private static final String ЕСн = new String(";");
   private static final String ЕС_ = new String("chicken-v1");
   private static final String ЕС0 = new String("Unknown 3D scene format");
   private static final String Едс = new String("Invalid arena map");
   private static final String ЕдП = new String("Script 3D scene");
   private static final float ЕСу = 0.35F;
   private static final float ЕСI = 0.78F;
   private static final float ЕСы = 32.0F;
   private static final float ЕСш = 32.0F;
   private static final float ЕСц = -1000.0F;
   private static final float ЕдЕ = 1000.0F;
   private static final float ЕдЗ = -1.3F;
   private static final float ЕдН = 1.3F;
   private static final float ЕдЩ = 1000000.0F;
   private static final float Еда = 3.0F;
   private static final String Едт = new String(";");
   private static final float Едх = 1920.0F;
   private static final float Ед必 = 1080.0F;
   private static final String ЕдА = new String("Invalid scene entity");
   private static final float Едф = 0.48F;
   private static final float Едл = 0.75F;
   private static final float ЕдД = 0.91F;
   private static final float ЕдШ = 0.47F;
   private static final float ЕдР = 0.72F;
   private static final float Едз = 0.3F;
   private static final float Едр = 0.035F;
   private static final float ЕдГ = 90.0F;
   private static final String ЕдЭ = new String("c");
   private static final String ЕдТ = new String("e");
   private static final float Едг = 32.0F;
   private static final float ЕдЖ = 32.0F;
   private static final String Едl = new String("d");
   private static final float ЕдЙ = -10.0F;
   private static final float ЕдФ = 10.0F;
   private static final float ЕдЮ = 1000000.0F;
   private static final float Едъ = 0.35F;
   private static final float ЕдЛ = (float) (Math.PI / 2);
   private static final float ЕдO = 1.2F;
   private static final String ЕдК = new String("Unknown scene entity");
   private static final float ЕдЧ = 0.72F;
   private static final float Едв = 5.0F;
   private static final float Едж = 0.07F;
   private static final float Едщ = 0.1F;
   private static final float Ед7 = 0.07F;
   private static final String ЕИт = new String("Invalid scene number");
   private static final float Едо = 0.23F;
   private static final float ЕдЪ = 0.18F;
   private static final float Едй = 3.0F;
   private static final float ЕдЯ = 0.045F;
   private static final float ЕдЦ = 0.08F;
   private static final float Ед4 = 0.32F;
   private static final float Едя = 0.25F;
   private static final float Ед5 = 0.23F;
   private static final int Едэ = -659240;
   private static final int Ед2 = -10915003;
   private static final float Ед6 = 0.08F;
   private static final float Ед8 = 0.12F;
   private static final float Едю = 0.2F;
   private static final float Едм = 0.055F;
   private static final float Едь = 0.015F;
   private static final int Еди = -1092278;
   private static final int Еде = -1063835;
   private static final float ЕдМ = 0.08F;
   private static final float Едч = 0.13F;
   private static final float Едп = 0.055F;
   private static final float ЕдЫ = 0.19F;
   private static final float Ед诶 = 0.015F;
   private static final int ЕдБ = -1092278;
   private static final int Ед西 = -1063835;
   private static final String Е9弟 = new String("Empty arena");
   private static final float Ед弟 = 0.85F;
   private static final double ЕдО = Math.PI;
   private static final float ЕдВ = 0.27F;
   private static final float ЕдЬ = 0.21F;
   private static final float ЕдУ = -0.15F;
   private static final float Едб = 0.042F;
   private static final float ЕдС = -0.52F;
   private static final float Едд = 0.055F;
   private static final double ЕдИ = Math.PI;
   private static final float Ед9 = -0.65F;
   private static final float Едк = 0.12F;
   private static final float Ед3 = (float) Math.PI;
   private static final float Ед衣 = 0.2F;
   private static final float ЕдХ = 0.48F;
   private static final float Ед1 = -0.12F;
   private static final float Едн = -0.07F;
   private static final float Ед_ = -0.12F;
   private static final float Ед0 = 0.11F;
   private static final float Еду = 0.095F;
   private static final float ЕдI = 0.2F;
   private static final int Еды = -726312;
   private static final float Едш = 0.11F;
   private static final float Едц = -0.08F;
   private static final float ЕИЕ = 0.15F;
   private static final float ЕИЗ = 0.1F;
   private static final float ЕИН = 0.09F;
   private static final float ЕИЩ = 0.19F;
   private static final int ЕИа = -726312;
   private static final float ЕИс = 0.09F;
   private static final float ЕИх = 0.65F;
   private static final float ЕИ必 = 0.13F;
   private static final float ЕИП = 0.1F;
   private static final float ЕИф = 0.22F;
   private static final float ЕИл = 0.09F;
   private static final float ЕИД = 0.67F;
   private static final float ЕИШ = 0.07F;
   private static final float ЕИР = 0.065F;
   private static final float ЕИз = 0.25F;
   private static final float ЕИр = 0.75F;
   private static final float ЕИГ = 10.0F;
   private static final String ЕХ6 = new String("Scene");
   private static final float ЕИА = 0.5F;
   private static final float ЕИг = -0.075F;
   private static final float ЕИЖ = 0.5F;
   private static final float ЕИЭ = 0.15F;
   private static final int ЕИЙ = -7234659;
   private static final int ЕИФ = -4608878;
   private static final int ЕИЮ = -7166616;
   private static final float ЕИъ = 2.2F;
   private static final float ЕИЛ = 2.7F;
   private static final float ЕИO = 1.8F;
   private static final float ЕИТ = 1.5F;
   private static final float ЕИЧ = 0.5F;
   private static final float ЕИв = 0.5F;
   private static final int ЕИж = -4016740;
   private static final int ЕИщ = -5878208;
   private static final int ЕИ7 = -5283505;
   private static final int ЕИl = -11371891;
   private static final int ЕИо = -2040635;
   private static final int ЕИЪ = -4025512;
   private static final float ЕИй = 0.5F;
   private static final float ЕИЯ = 0.025F;
   private static final float ЕИЦ = 0.5F;
   private static final float ЕИ4 = 1.04F;
   private static final float ЕИя = 0.05F;
   private static final float ЕИ5 = 1.04F;
   private static final int ЕИэ = -9356232;
   private static final int ЕИ2 = -2305617;
   private static final float ЕИ6 = 0.08F;
   private static final float ЕИ8 = 0.17F;
   private static final float ЕИю = 0.015F;
   private static final float ЕИм = 0.035F;
   private static final float ЕИь = 0.025F;
   private static final int ЕИи = -10323838;
   private static final float ЕИе = 0.08F;
   private static final float ЕИМ = 0.17F;
   private static final float ЕИч = 1.015F;
   private static final float ЕИп = 0.035F;
   private static final float ЕИЫ = 0.025F;
   private static final int ЕИ诶 = -10323838;
   private static final float ЕИБ = 0.5F;
   private static final float ЕИ西 = 1.65F;
   private static final float ЕИК = 0.012F;
   private static final float ЕИ弟 = 0.56F;
   private static final float ЕИО = 0.75F;
   private static final float ЕИВ = 0.035F;
   private static final int ЕИЬ = -11769477;
   private static final float ЕИУ = 0.5F;
   private static final float ЕИб = 1.65F;
   private static final float ЕИС = 1.012F;
   private static final float ЕИд = 0.56F;
   private static final float ЕИИ = 0.75F;
   private static final float ЕИ9 = 0.035F;
   private static final int ЕИк = -11769477;
   private static final float ЕИ3 = 0.5F;
   private static final float ЕИ衣 = 1.65F;
   private static final float ЕИХ = 0.04F;
   private static final float ЕИ1 = 0.035F;
   private static final float ЕИн = 0.8F;
   private static final float ЕИ_ = 0.035F;
   private static final int ЕИ0 = -1777713;
   private static final float ЕИу = 0.5F;
   private static final float ЕИI = 1.65F;
   private static final float ЕИы = 1.04F;
   private static final float ЕИш = 0.035F;
   private static final float ЕИц = 0.8F;
   private static final float Е9Е = 0.035F;
   private static final int Е9З = -1777713;
   private static final float Е9Н = 4.0F;
   private static final float Е9Щ = 0.5F;
   private static final float Е9а = 0.004F;
   private static final float Е9с = 0.023F;
   private static final float Е9х = 0.015F;
   private static final int Е9必 = -7636638;
   private static final float Е9П = 0.5F;
   private static final float Е9ф = 1.004F;
   private static final float Е9л = 0.023F;
   private static final float Е9Д = 0.015F;
   private static final int Е9Ш = -7636638;
   private static final float Е9Р = 0.004F;
   private static final float Е9з = 0.5F;
   private static final float Е9р = 0.015F;
   private static final float Е9Г = 0.023F;
   private static final int Е9т = -7636638;
   private static final float Е9А = 1.004F;
   private static final float Е9г = 0.5F;
   private static final float Е9Ж = 0.015F;
   private static final float Е9Э = 0.023F;
   private static final int Е9Й = -7636638;
   private static final float Е9Ф = 0.17F;
   private static final float Е9Ю = 0.018F;
   private static final float Е9ъ = 0.1F;
   private static final float Е9Л = 0.04F;
   private static final int Е9O = -7114169;
   private static final float Е9Т = 0.83F;
   private static final float Е9Ч = 0.018F;
   private static final float Е9в = 0.1F;
   private static final float Е9ж = 0.04F;
   private static final int Е9щ = -7114169;
   private static final float Е97 = 0.17F;
   private static final float Е9l = 1.018F;
   private static final float Е9о = 0.1F;
   private static final float Е9Ъ = 0.04F;
   private static final int Е9й = -7114169;
   private static final float Е9Я = 0.83F;
   private static final float Е9Ц = 1.018F;
   private static final float Е94 = 0.1F;
   private static final float Е9я = 0.04F;
   private static final int Е95 = -7114169;
   private static final float Е9э = (float) Math.PI;
   private static final float Е92 = 14.0F;
   private static final float Е96 = 42.0F;
   private static final float Е98 = -2.0F;
   private static final float Е9ю = 42.0F;
   private static final float Е9м = 9.0F;
   private static final float Е9ь = 9.0F;
   private static final int Е9и = -9266056;
   private static final float Е9е = 0.79F;
   private static final float Е9М = 30.0F;
   private static final float Е9ч = 30.0F;
   private static final float Е9п = 3.3F;
   private static final float Е9Ы = 0.8F;
   private static final float Е9诶 = 1.5F;
   private static final float Е9Б = 9.7F;
   private static final float Е9西 = 1.6F;
   private static final float Е9К = 1.3F;
   private static final String ЕХю = new String("Scope");
   private static final float Е9О = 0.1F;
   private static final int Е9В = -658977;
   private static final int Е9Ь = -12489045;
   private static final int Е9У = -4899530;
   private static final int Е9б = -11505854;
   private static final float Е9С = 0.075F;
   private static final float Е9д = 0.64F;
   private static final float Е9И = 0.35F;
   private static final float Е99 = 0.44F;
   private static final float Е9к = 0.31F;
   private static final float Е93 = -0.32F;
   private static final float Е9衣 = 0.61F;
   private static final float Е9Х = -0.02F;
   private static final float Е91 = 0.105F;
   private static final float Е9н = 0.23F;
   private static final float Е9_ = 0.17F;
   private static final float Е90 = 0.32F;
   private static final float Е9у = 0.61F;
   private static final float Е9I = -0.02F;
   private static final float Е9ы = 0.105F;
   private static final float Е9ш = 0.23F;
   private static final float Е9ц = 0.17F;
   private static final float ЕкЕ = 0.52F;
   private static final float ЕкЗ = -0.29F;
   private static final float ЕкН = 0.14F;
   private static final float ЕкЩ = 0.16F;
   private static final float Ека = 0.17F;
   private static final float Екс = 0.13F;
   private static final float Екх = 0.9F;
   private static final float Ек必 = 0.263F;
   private static final float ЕкП = 0.029F;
   private static final float Екф = 0.032F;
   private static final float Екл = 0.021F;
   private static final int ЕкД = -14668245;
   private static final float ЕкШ = 0.135F;
   private static final float ЕкР = 0.91F;
   private static final float Екз = 0.279F;
   private static final float Екр = 0.007F;
   private static final float ЕкГ = 0.008F;
   private static final float Ект = 0.004F;
   private static final int ЕкА = -3355711;
   private static final float Екг = 0.13F;
   private static final float ЕкЖ = 0.15F;
   private static final float ЕкЭ = 0.043F;
   private static final float ЕкЙ = 0.2F;
   private static final float ЕкФ = 0.043F;
   private static final int ЕкЮ = -2645389;
   private static final float Екъ = 0.13F;
   private static final float ЕкЛ = 0.047F;
   private static final float ЕкO = 0.047F;
   private static final float ЕкТ = 0.08F;
   private static final float ЕкЧ = 0.029F;
   private static final float Екв = 0.032F;
   private static final float Екж = 0.11F;
   private static final int Екщ = -2645389;
   private static final float Ек7 = -0.095F;
   private static final float Екl = 0.81F;
   private static final float Еко = 0.27F;
   private static final float ЕкЪ = 0.095F;
   private static final float Екй = 0.81F;
   private static final float ЕкЯ = 0.27F;
   private static final float ЕкЦ = 0.74F;
   private static final float Ек4 = 0.49F;
   private static final int Екя = -409532;
   private static final float Ек5 = 0.095F;
   private static final float Екэ = 0.81F;
   private static final float Ек2 = 0.27F;
   private static final float Ек6 = 0.69F;
   private static final float Ек8 = 0.3F;
   private static final float Екю = 0.74F;
   private static final float Екм = 0.49F;
   private static final int Екь = -2911448;
   private static final float Еки = 0.69F;
   private static final float Еке = 0.3F;
   private static final float ЕкМ = -0.095F;
   private static final float Екч = 0.81F;
   private static final float Екп = 0.27F;
   private static final float ЕкЫ = 0.74F;
   private static final float Ек诶 = 0.49F;
   private static final int ЕкБ = -2118859;
   private static final float Ек西 = 0.735F;
   private static final float ЕкК = 0.378F;
   private static final float Ек弟 = 0.105F;
   private static final float ЕкО = 0.017F;
   private static final float ЕкВ = 0.05F;
   private static final int ЕкЬ = -11847391;
   private static final float ЕкУ = 0.655F;
   private static final float Екб = 0.299F;
   private static final float ЕкС = 0.048F;
   private static final float Екд = 0.066F;
   private static final float ЕкИ = 0.029F;
   private static final int Ек9 = -4639956;
   private static final float Екк = 1.075F;
   private static final float Ек3 = 0.045F;
   private static final float Ек衣 = -0.075F;
   private static final float ЕкХ = 0.09F;
   private static final float Ек1 = 0.061F;
   private static final float Екн = 0.105F;
   private static final float Ек_ = 0.077F;
   private static final int Ек0 = -4246483;
   private static final float Еку = 1.032F;
   private static final float ЕкI = 0.01F;
   private static final float Екы = 0.29F;
   private static final float Екш = 0.1F;
   private static final float Екц = 0.245F;
   private static final float Е3Е = 1.007F;
   private static final float Е3З = 0.22F;
   private static final float Е3Н = 0.38F;
   private static final float Е3Щ = 0.022F;
   private static final float Е3а = 0.28F;
   private static final float Е3с = 1.08F;
   private static final float Е3х = 0.238F;
   private static final float Е3必 = 0.07F;
   private static final float Е3П = 0.028F;
   private static final float Е3ф = 0.018F;
   private static final int Е3л = -2506628;
   private static final float Е3Д = -0.325F;
   private static final float Е3Ш = 0.65F;
   private static final float Е3Р = 0.11F;
   private static final float Е3з = 0.065F;
   private static final float Е3р = 0.17F;
   private static final float Е3Г = 0.33F;
   private static final float Е3т = 0.55F;
   private static final float Е3А = 0.13F;
   private static final float Е3г = -0.12F;
   private static final float Е3Ж = 0.52F;
   private static final float Е3Э = 0.04F;
   private static final float Е3Й = -0.15F;
   private static final float Е3Ф = 0.16F;
   private static final float Е3Ю = 0.15F;
   private static final float Е3ъ = 0.75F;
   private static final int Е3Л = -11374518;
   private static final float Е3O = 0.11F;
   private static final float Е3Т = 0.48F;
   private static final float Е3Ч = 0.025F;
   private static final float Е3в = 0.65F;
   private static final int Е3ж = -14273478;
   private static final float Е3щ = 0.1F;
   private static final float Е37 = 0.12F;
   private static final float Е3l = 0.12F;
   private static final float Е3о = 0.1F;
   private static final float Е3Ъ = 0.42F;
   private static final int Е3й = -13155510;
   private static final float Е3Я = -0.09F;
   private static final float Е3Ц = 0.04F;
   private static final float Е34 = 0.09F;
   private static final float Е3я = 0.2F;
   private static final float Е35 = 0.14F;
   private static final int Е3э = -14142149;
   private static final float Е32 = -0.07F;
   private static final float Е36 = -0.24F;
   private static final float Е38 = 0.09F;
   private static final float Е3ю = 0.2F;
   private static final float Е3м = 0.12F;
   private static final int Е3ь = -13088203;
   private static final float Е3и = 0.2F;
   private static final float Е3е = 0.04F;
   private static final float Е3М = 0.08F;
   private static final float Е3ч = 0.22F;
   private static final int Е3п = -14273478;
   private static final float Е3Ы = 0.27F;
   private static final float Е3诶 = 0.01F;
   private static final float Е3Б = 0.065F;
   private static final float Е3西 = 0.42F;
   private static final int Е3К = -14273478;
   private static final float Е3弟 = 0.27F;
   private static final float Е3О = -0.22F;
   private static final float Е3В = 0.084F;
   private static final float Е3Ь = 0.055F;
   private static final int Е3У = -13616317;
   private static final float Е3б = 0.27F;
   private static final float Е3С = 0.23F;
   private static final float Е3д = 0.079F;
   private static final float Е3И = 0.055F;
   private static final int Е39 = -13616317;
   private static final float Е3к = 0.07F;
   private static final float Е33 = 0.27F;
   private static final float Е3衣 = 0.01F;
   private static final float Е3Х = 0.055F;
   private static final float Е31 = 0.065F;
   private static final float Е3н = 0.055F;
   private static final int Е3_ = -12102565;
   private static final float Е30 = 0.27F;
   private static final float Е3у = -0.24F;
   private static final float Е3I = 0.06F;
   private static final float Е3ы = 0.054F;
   private static final float Е3ш = 0.012F;
   private static final int Е3ц = -10249056;
   private static final float Е衣Е = 0.09F;
   private static final float Е衣З = 0.14F;
   private static final float Е衣Н = -0.04F;
   private static final float Е衣Щ = 0.15F;
   private static final float Е衣а = 0.026F;
   private static final float Е衣с = 0.035F;
   private static final int Е衣х = -9338745;
   private static final int Е衣必 = -12694446;
   private static final float Е衣П = 0.08F;
   private static final float Е衣ф = 0.08F;
   private static final float Е衣л = 0.18F;
   private static final float Е衣Д = 0.17F;
   private static final float Е衣Ш = 0.52F;
   private static final float Е衣Р = -0.1F;
   private static final float Е衣з = -0.04F;
   private static final float Е衣р = 0.105F;
   private static final float Е衣Г = 0.24F;
   private static final float Е衣т = 0.13F;
   private static final int Е衣А = -7838649;
   private static final float Е衣г = 0.06F;
   private static final float Е衣Ж = -0.32F;
   private static final float Е衣Э = 0.15F;
   private static final float Е衣Й = 0.12F;
   private static final float Е衣Ф = 0.28F;
   private static final int Е衣Ю = -2380718;
   private static final int Е衣ъ = -5606069;
   private static final float Е衣Л = 0.045F;
   private static final float Е衣O = 0.26F;
   private static final float Е衣Т = 0.2F;
   private static final float Е衣Ч = 0.105F;
   private static final float Е衣в = 0.24F;
   private static final int Е衣ж = -10373969;
   private static final int Е衣щ = -5606069;
   private static final float Е衣7 = 0.5F;
   private static final float Е衣l = 0.1F;
   private static final float Е衣о = 0.1F;
   private static final float Е衣Ъ = 0.47F;
   private static final float Е衣й = 0.035F;
   private static final float Е衣Я = 0.43F;
   private static final int Е衣Ц = -14076612;
   private static final float Е衣4 = 0.1F;
   private static final float Е衣я = 0.688F;
   private static final float Е衣5 = 0.022F;
   private static final float Е衣э = 0.008F;
   private static final int Е衣2 = -15722467;
   private static final float Е衣6 = 0.2F;
   private static final float Е衣8 = 0.27F;
   private static final float Е衣ю = 0.025F;
   private static final float Е衣м = 0.06F;
   private static final float Е衣ь = 0.025F;
   private static final float Е衣и = 0.2F;
   private static final float Е衣е = -0.1F;
   private static final float Е衣М = 0.055F;
   private static final float Е衣ч = 0.04F;
   private static final float Е衣п = 0.028F;
   private static final float Е衣Ы = -0.035F;
   private static final float Е衣诶 = 0.068F;
   private static final float Е衣Б = 0.1F;
   private static final float Е衣西 = 0.012F;
   private static final float Е衣К = 0.14F;
   private static final float Е衣弟 = 0.087F;
   private static final float Е衣О = 0.084F;
   private static final float Е衣В = 0.145F;
   private static final int Е衣Ь = -13353665;
   private static final float Е衣У = 0.046F;
   private static final float Е衣б = 0.009F;
   private static final float Е衣С = 0.075F;
   private static final float Е衣д = 0.095F;
   private static final int Е衣И = -10327707;
   private static final float Е衣9 = 0.165F;
   private static final float Е衣к = 0.34F;
   private static final float Е衣3 = 0.022F;
   private static final float Е衣衣 = 0.33F;
   private static final int Е衣Х = -12169134;
   private static final float Е衣1 = 0.21F;
   private static final float Е衣н = 0.41F;
   private static final float Е衣_ = 0.025F;
   private static final float Е衣0 = 0.08F;
   private static final float Е衣у = 0.025F;
   private static final float Е衣I = 0.096F;
   private static final float Е衣ы = 0.08F;
   private static final float Е衣ш = -0.06F;
   private static final float Е衣ц = 0.055F;
   private static final float ЕХЕ = 0.012F;
   private static final float ЕХЗ = 0.046F;
   private static final float ЕХН = 0.021F;
   private static final int ЕХЩ = -14735315;
   private static final float ЕХа = -0.096F;
   private static final float ЕХс = 0.08F;
   private static final float ЕХх = -0.06F;
   private static final float ЕХ必 = 0.055F;
   private static final float ЕХП = 0.012F;
   private static final float ЕХф = 0.046F;
   private static final float ЕХл = 0.021F;
   private static final int ЕХД = -14735315;
   private static final float ЕХШ = (float) Math.PI;
   private static final float ЕХР = 10.0F;
   private static final float ЕХз = (float) Math.PI;
   private static final float ЕХр = 10.0F;
   private static final float ЕХГ = 0.006F;
   private static final float ЕХт = 0.006F;
   private static final float ЕХА = 0.006F;
   private static final int ЕХг = -9075884;
   private static final float ЕХЖ = 0.6F;
   private static final float ЕХЭ = 0.83F;
   private static final float ЕХЙ = 0.93F;
   private static final float ЕХФ = 0.74F;
   private static final float ЕХЮ = 0.88F;
   private static final float ЕХъ = (float) Math.PI;
   private static final float ЕХЛ = 8.0F;
   private static final float ЕХO = (float) Math.PI;
   private static final float ЕХТ = 8.0F;
   private static final float ЕХЧ = 0.78F;
   private static final float ЕХв = 0.18F;
   private static final float ЕХж = 0.65F;
   private static final float ЕХщ = 0.8F;
   private static final float ЕХ7 = (float) (-Math.PI / 2);
   private static final float ЕХl = (float) Math.PI;
   private static final float ЕХо = 9.0F;
   private static final float ЕХЪ = 0.34906587F;
   private static final float ЕХй = (float) Math.PI;
   private static final float ЕХЯ = 8.0F;
   private static final float ЕХЦ = (float) (Math.PI / 8);
   private static final float ЕХ4 = 0.8F;
   private static final float ЕХя = 0.14F;
   private static final float ЕХ5 = 0.06F;
   private static final int ЕХэ = -16777216;
   private static final int ЕХ2 = 16777215;
   private static final String ЕХм = new String("SceneTexture");
   private static final float ЕХ8 = -1.0F;
   private static final String ЕХь = new String("Script scene image");
   private static final String ЕХи = new String("Script 3D");
   private static final String ЕХе = new String("Script arena");
   private static final String ЕХМ = new String("dimasik/script_scene_3d");
   private static final String ЕХч = new String("script_scene");
   private static final String ЕХп = new String("script_scene");
   private static final String ЕХЫ = new String("Scene");
   private static final String ЕХ诶 = new String("dimasik/script_scene_composite");
   private static final String ЕХБ = new String("script_scene_composite");
   private static final String ЕХ西 = new String("script_scene_composite");
   private static final String ЕХК = new String("SceneTexture");
   private static final String ЕХ弟 = new String("Scope");
   private static final RenderPipeline Ы = RenderPipelineBuilder.create()
      .withLocation(ЕХМ)
      .withVertexShader(ResourceIdentifiers.core(ЕХч))
      .withFragmentShader(ResourceIdentifiers.core(ЕХп))
      .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.TRIANGLES)
      .withUniform(ЕХЫ, UniformType.UNIFORM_BUFFER)
      .withDepthTest(CompareOp.LESS_THAN_OR_EQUAL)
      .withDepthWrite(true)
      .withCull(false)
      .withoutBlend()
      .build();
   private static final RenderPipeline 诶 = RenderPipelineBuilder.create()
      .withLocation(ЕХ诶)
      .withVertexShader(ResourceIdentifiers.core(ЕХБ))
      .withFragmentShader(ResourceIdentifiers.core(ЕХ西))
      .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES)
      .withSampler(ЕХК)
      .withUniform(ЕХ弟, UniformType.UNIFORM_BUFFER)
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .build();

   private void Ь(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      for (int var8 = 0; var8 < 9; var8++) {
         for (int sx = 0; sx < 16; sx++) {
            float sxx = (float) (-Math.PI / 2) + (float)var8 * (float) Math.PI / 9.0F;
            float sxxx = sxx + 0.34906587F;
            float sxxxx = (float)sx * (float) Math.PI / 8.0F;
            float sxxxxx = sxxxx + (float) (Math.PI / 8);
            this.弟(var1, var2, var3, var4, var5, var6, sxx, sxxxx, var7);
            this.弟(var1, var2, var3, var4, var5, var6, sxxx, sxxxx, var7);
            this.弟(var1, var2, var3, var4, var5, var6, sxxx, sxxxxx, var7);
            this.弟(var1, var2, var3, var4, var5, var6, sxx, sxxxx, var7);
            this.弟(var1, var2, var3, var4, var5, var6, sxxx, sxxxxx, var7);
            this.弟(var1, var2, var3, var4, var5, var6, sxx, sxxxxx, var7);
         }
      }
   }

   private void method_39(float var1, float var2, float var3, int var4) {
      this.必.transformPosition(var1, var2, var3, this.field_417__Vector3f_j3d7py);
      this.field_417__BufferBuilder_3vl8vv
         .addVertex(this.field_417__Vector3f_j3d7py.x, this.field_417__Vector3f_j3d7py.y, this.field_417__Vector3f_j3d7py.z)
         .setColor(var4 & 16777215 | this.НЦ << 24);
   }

   private void 弟(int var1, float var2, float var3) {
      int var4 = var3 > 0.1F ? -22886 : -658977;
      int var5 = this.Нй == 0 ? -12489045 : (this.Нй == 1 ? -4899530 : -11505854);
      float var6 = (float)Math.sin((double)var2) * 0.075F;
      this.НЦ = 4;
      this.Ь(0.0F, 0.64F, 0.0F, 0.35F, 0.44F, 0.31F, var4);
      this.Ь(-0.32F, 0.61F, -0.02F, 0.105F, 0.23F, 0.17F, var4);
      this.Ь(0.32F, 0.61F, -0.02F, 0.105F, 0.23F, 0.17F, var4);
      this.Ь(0.0F, 0.52F, -0.29F, 0.14F, 0.16F, 0.17F, var4);
      this.НЦ = 0;

      for (byte var7 = -1; var7 <= 1; var7 = (byte)(var7 + 2)) {
         this.Ь((float)var7 * 0.13F, 0.9F, 0.263F, 0.029F, 0.032F, 0.021F, -14668245);
         this.Ь((float)var7 * 0.135F, 0.91F, 0.279F, 0.007F, 0.008F, 0.004F, -3355711);
         this.Щ((float)var7 * 0.13F, 0.15F, var6 * (float)var7, 0.043F, 0.2F, 0.043F, -2645389);

         for (int var8 = -1; var8 <= 1; var8++) {
            this.Ь((float)var7 * 0.13F + (float)var8 * 0.047F, 0.047F, 0.08F + var6 * (float)var7, 0.029F, 0.032F, 0.11F, -2645389);
         }
      }

      this.弟(-0.095F, 0.81F, 0.27F, 0.095F, 0.81F, 0.27F, 0.0F, 0.74F, 0.49F, -409532);
      this.弟(0.095F, 0.81F, 0.27F, 0.0F, 0.69F, 0.3F, 0.0F, 0.74F, 0.49F, -2911448);
      this.弟(0.0F, 0.69F, 0.3F, -0.095F, 0.81F, 0.27F, 0.0F, 0.74F, 0.49F, -2118859);
      this.Щ(0.0F, 0.735F, 0.378F, 0.105F, 0.017F, 0.05F, -11847391);
      this.Ь(0.0F, 0.655F, 0.299F, 0.048F, 0.066F, 0.029F, -4639956);

      for (int var9 = 0; var9 < 3; var9++) {
         this.Ь(0.0F, 1.075F + (var9 == 1 ? 0.045F : 0.0F), -0.075F + (float)var9 * 0.09F, 0.061F, 0.105F, 0.077F, -4246483);
      }

      if (var1 > 0) {
         this.Ь(0.0F, 1.032F, 0.01F, 0.29F, 0.1F, 0.245F, var5);
         this.Щ(0.0F, 1.007F, 0.22F, 0.38F, 0.022F, 0.28F, var5);
         this.Щ(0.0F, 1.08F, 0.238F, 0.07F, 0.028F, 0.018F, -2506628);
      } else {
         this.Ь(-0.325F, 0.65F, 0.0F, 0.11F, 0.065F, 0.17F, var5);
      }

      Matrix4f var10 = new Matrix4f(this.必);
      this.必.translate(0.33F, 0.55F, 0.13F).rotateX(-0.12F).scale(0.52F);
      this.л(var1 == 2 ? 1 : (var1 == 1 ? 2 : 0));
      this.必.set(var10);
      this.НЦ = 0;
   }

   private void н(float var1) {
      for (int var2 = 0; var2 < 20; var2++) {
         float var3 = (float)var2 * (float) Math.PI / 10.0F;
         float var4 = (float)(var2 + 1) * (float) Math.PI / 10.0F;
         this.弟(
            0.0F,
            0.006F,
            0.0F,
            (float)Math.cos((double)var3) * var1,
            0.006F,
            (float)Math.sin((double)var3) * var1,
            (float)Math.cos((double)var4) * var1,
            0.006F,
            (float)Math.sin((double)var4) * var1,
            -9075884
         );
      }
   }

   private void ц(float var1, float var2, float var3, float var4, float var5, int var6) {
      for (int var7 = 0; var7 < 16; var7++) {
         float var8 = (float)var7 * (float) Math.PI / 8.0F;
         float var9 = (float)(var7 + 1) * (float) Math.PI / 8.0F;
         float var10 = var1 + (float)Math.cos((double)var8) * var4;
         float var11 = var2 + (float)Math.sin((double)var8) * var4;
         float var12 = var1 + (float)Math.cos((double)var9) * var4;
         float var13 = var2 + (float)Math.sin((double)var9) * var4;
         int var14 = ц(var6, 0.78F + 0.18F * (float)Math.sin((double)((var8 + var9) / 2.0F)));
         this.弟(var10, var11, var3 - var5 / 2.0F, var12, var13, var3 - var5 / 2.0F, var12, var13, var3 + var5 / 2.0F, var10, var11, var3 + var5 / 2.0F, var14);
         this.弟(var1, var2, var3 - var5 / 2.0F, var12, var13, var3 - var5 / 2.0F, var10, var11, var3 - var5 / 2.0F, ц(var6, 0.65F));
         this.弟(var1, var2, var3 + var5 / 2.0F, var10, var11, var3 + var5 / 2.0F, var12, var13, var3 + var5 / 2.0F, ц(var6, 0.8F));
      }
   }

   private void л(int var1) {
      this.НЦ = 3;
      if (var1 == 3) {
         this.Щ(0.0F, 0.04F, -0.15F, 0.16F, 0.15F, 0.75F, -11374518);
         this.ц(0.0F, 0.11F, 0.48F, 0.025F, 0.65F, -14273478);
         this.Щ(0.0F, 0.1F, 0.12F, 0.12F, 0.1F, 0.42F, -13155510);
         this.Щ(0.0F, -0.09F, 0.04F, 0.09F, 0.2F, 0.14F, -14142149);
         this.Щ(0.0F, -0.07F, -0.24F, 0.09F, 0.2F, 0.12F, -13088203);
         this.Щ(0.0F, 0.2F, 0.0F, 0.04F, 0.08F, 0.22F, -14273478);
         this.ц(0.0F, 0.27F, 0.01F, 0.065F, 0.42F, -14273478);
         this.ц(0.0F, 0.27F, -0.22F, 0.084F, 0.055F, -13616317);
         this.ц(0.0F, 0.27F, 0.23F, 0.079F, 0.055F, -13616317);
         this.Щ(0.07F, 0.27F, 0.01F, 0.055F, 0.065F, 0.055F, -12102565);
         this.Ь(0.0F, 0.27F, -0.24F, 0.06F, 0.054F, 0.012F, -10249056);
         this.Щ(0.09F, 0.14F, -0.04F, 0.15F, 0.026F, 0.035F, -9338745);
      } else {
         int var2 = -12694446;
         this.Щ(0.0F, 0.08F, 0.08F, 0.18F, 0.17F, 0.52F, var2);
         this.Щ(0.0F, -0.1F, -0.04F, 0.105F, 0.24F, 0.13F, -7838649);
         this.НЦ = var1 == 0 ? 3 : 2;
         this.Щ(0.0F, 0.06F, -0.32F, 0.15F, 0.12F, 0.28F, var1 == 0 ? -2380718 : -5606069);
         this.Щ(0.0F, 0.045F, 0.26F, 0.2F, 0.105F, 0.24F, var1 == 0 ? -10373969 : -5606069);
         this.НЦ = 3;
         int var3 = var1 == 1 ? 2 : 1;

         for (int var4 = 0; var4 < var3; var4++) {
            float var5 = var1 == 1 ? ((float)var4 - 0.5F) * 0.1F : 0.0F;
            this.ц(var5, 0.1F, 0.47F, 0.035F, 0.43F, -14076612);
            this.ц(var5, 0.1F, 0.688F, 0.022F, 0.008F, -15722467);
         }

         this.Щ(0.0F, 0.2F, 0.27F, 0.025F, 0.06F, 0.025F, var2);
         this.Щ(0.0F, 0.2F, -0.1F, 0.055F, 0.04F, 0.028F, var2);
         if (var1 == 2) {
            Matrix4f var6 = new Matrix4f(this.必);

            for (int var8 = 0; var8 < 4; var8++) {
               this.必.set(var6).translate(0.0F, -0.035F - (float)var8 * 0.068F, 0.1F + (float)(var8 * var8) * 0.012F).rotateX((float)(-var8) * 0.14F);
               this.Щ(0.0F, 0.0F, 0.0F, 0.087F, 0.084F, 0.145F, -13353665);
               this.Щ(0.046F, 0.0F, 0.0F, 0.009F, 0.075F, 0.095F, -10327707);
            }

            this.必.set(var6);
            this.ц(0.0F, 0.165F, 0.34F, 0.022F, 0.33F, -12169134);
            this.Щ(0.0F, 0.21F, 0.41F, 0.025F, 0.08F, 0.025F, var2);
         }

         for (int var7 = 0; var7 < 5; var7++) {
            this.Щ(0.096F, 0.08F, -0.06F + (float)var7 * 0.055F, 0.012F, 0.046F, 0.021F, -14735315);
            this.Щ(-0.096F, 0.08F, -0.06F + (float)var7 * 0.055F, 0.012F, 0.046F, 0.021F, -14735315);
         }

         this.НЦ = 0;
      }
   }

   private void Щ(float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = var1 - var4 / 2.0F;
      float var9 = var1 + var4 / 2.0F;
      float var10 = var2 - var5 / 2.0F;
      float var11 = var2 + var5 / 2.0F;
      float var12 = var3 - var6 / 2.0F;
      float var13 = var3 + var6 / 2.0F;
      this.弟(var8, var11, var12, var9, var11, var12, var9, var11, var13, var8, var11, var13, ц(var7, 1.0F));
      this.弟(var8, var10, var13, var9, var10, var13, var9, var10, var12, var8, var10, var12, ц(var7, 0.6F));
      this.弟(var8, var10, var12, var9, var10, var12, var9, var11, var12, var8, var11, var12, ц(var7, 0.83F));
      this.弟(var9, var10, var13, var8, var10, var13, var8, var11, var13, var9, var11, var13, ц(var7, 0.93F));
      this.弟(var8, var10, var13, var8, var10, var12, var8, var11, var12, var8, var11, var13, ц(var7, 0.74F));
      this.弟(var9, var10, var12, var9, var10, var13, var9, var11, var13, var9, var11, var12, ц(var7, 0.88F));
   }

   private void 弟(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
      this.method_39(var1, var2, var3, var10);
      this.method_39(var4, var5, var6, var10);
      this.method_39(var7, var8, var9, var10);
   }

   private void 弟(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13
   ) {
      this.弟(var1, var2, var3, var4, var5, var6, var7, var8, var9, var13);
      this.弟(var1, var2, var3, var7, var8, var9, var10, var11, var12, var13);
   }

   @Override
   public void close() {
      if (this.А != null) {
         this.А.close();
         this.А = null;
      }

      if (this.з != null) {
         this.з.destroyBuffers();
         this.з = null;
      }

      this.managedVertexBuffer.close();
   }

   private void 弟(GpuBufferSlice var1, int var2, Matrix4f var3, float var4, float var5, float var6, boolean var7) {
      MemoryStack var9 = MemoryStack.stackPush();

      GpuBufferSlice var8;
      try {
         var8 = GpuStaging.uploadUniforms(Std140Builder.onStack(var9, 80).putMat4f(var3).putVec4(var4, var5, var6, var7 ? 0.0F : 1.0F).get());
      } catch (Throwable var15) {
         if (var9 != null) {
            try {
               var9.close();
            } catch (Throwable var13) {
               var15.addSuppressed(var13);
            }
         }

         throw var15;
      }

      if (var9 != null) {
         var9.close();
      }

      RenderPass var16 = RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(
            () -> ЕХи, this.з.getColorTextureView(), Optional.empty(), this.з.getDepthTextureView(), var7 ? OptionalDouble.of(1.0) : OptionalDouble.empty()
         );

      try {
         var16.setPipeline(Ы);
         var16.setUniform(ЕХ6, var8);
         var16.setVertexBuffer(0, var1);
         var16.draw(var2, 1, 0, 0);
      } catch (Throwable var14) {
         if (var16 != null) {
            try {
               var16.close();
            } catch (Throwable var12) {
               var14.addSuppressed(var12);
            }
         }

         throw var14;
      }

      if (var16 != null) {
         var16.close();
      }
   }

   private void 弟(Matrix4f var1, float var2, float var3, float var4, boolean var5) {
      MeshData var6 = this.field_417__BufferBuilder_3vl8vv.build();

      label40: {
         try {
            if (var6 == null) {
               break label40;
            }

            GpuBufferSlice var7 = GpuStaging.uploadVertices(var6.vertexBuffer(), DefaultVertexFormat.POSITION_COLOR.getVertexSize());
            this.弟(var7, var6.drawState().vertexCount(), var1, var2, var3, var4, var5);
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

         return;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private void 弟(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = (float)Math.cos((double)var7) * (float)Math.cos((double)var8);
      float var11 = (float)Math.sin((double)var7);
      float var12 = (float)Math.cos((double)var7) * (float)Math.sin((double)var8);
      this.method_39(var1 + var4 * var10, var2 + var5 * var11, var3 + var6 * var12, ц(var9, 0.8F + 0.14F * var11 + 0.06F * var10));
   }

   private void method_39(float var1, float var2, float var3, float var4, int var5, float var6) {
      Window var7 = Minecraft.getInstance().getWindow();
      float var8 = -1.0F + var1 * 2.0F / (float)var7.getScreenWidth();
      float var9 = var8 + var3 * 2.0F / (float)var7.getScreenWidth();
      float var10 = 1.0F - var2 * 2.0F / (float)var7.getScreenHeight();
      float var11 = var10 - var4 * 2.0F / (float)var7.getScreenHeight();
      this.field_417__BufferBuilder_3vl8vv = this.managedVertexBuffer.begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
      Matrix4f var12 = GuiRenderContext.getMatrix();
      this.field_417__BufferBuilder_3vl8vv.addVertex(var12, var8, var11, 0.0F).setUv(0.0F, 0.0F).setColor(var5);
      this.field_417__BufferBuilder_3vl8vv.addVertex(var12, var9, var11, 0.0F).setUv(1.0F, 0.0F).setColor(var5);
      this.field_417__BufferBuilder_3vl8vv.addVertex(var12, var9, var10, 0.0F).setUv(1.0F, 1.0F).setColor(var5);
      this.field_417__BufferBuilder_3vl8vv.addVertex(var12, var8, var11, 0.0F).setUv(0.0F, 0.0F).setColor(var5);
      this.field_417__BufferBuilder_3vl8vv.addVertex(var12, var9, var10, 0.0F).setUv(1.0F, 1.0F).setColor(var5);
      this.field_417__BufferBuilder_3vl8vv.addVertex(var12, var8, var10, 0.0F).setUv(0.0F, 1.0F).setColor(var5);
      MeshData var13 = this.field_417__BufferBuilder_3vl8vv.build();

      label83: {
         try {
            if (var13 == null) {
               break label83;
            }

            GpuBufferSlice var14 = GpuStaging.uploadVertices(var13.vertexBuffer(), DefaultVertexFormat.POSITION_TEX_COLOR.getVertexSize());
            RenderTarget var15 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            RenderPass var16 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> ЕХь, var15.getColorTextureView(), Optional.empty());

            try {
               var16.setPipeline(诶);
               var16.setVertexBuffer(0, var14);
               MemoryStack var17 = MemoryStack.stackPush();

               try {
                  var16.setUniform(ЕХю, GpuStaging.uploadUniforms(Std140Builder.onStack(var17, 16).putVec4(var3 / var4, var6, 0.0F, 0.0F).get()));
               } catch (Throwable var23) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var22) {
                        var23.addSuppressed(var22);
                     }
                  }

                  throw var23;
               }

               if (var17 != null) {
                  var17.close();
               }

               var16.bindTexture(ЕХм, this.з.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var16.draw(6, 1, 0, 0);
            } catch (Throwable var24) {
               if (var16 != null) {
                  try {
                     var16.close();
                  } catch (Throwable var21) {
                     var24.addSuppressed(var21);
                  }
               }

               throw var24;
            }

            if (var16 != null) {
               var16.close();
            }
         } catch (Throwable var25) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var20) {
                  var25.addSuppressed(var20);
               }
            }

            throw var25;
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

   private static int ц(int var0, float var1) {
      return var0 & 0xFF000000
         | (int)((float)(var0 >> 16 & 0xFF) * var1) << 16
         | (int)((float)(var0 >> 8 & 0xFF) * var1) << 8
         | (int)((float)(var0 & 0xFF) * var1);
   }

   void 弟(String var1, float var2, float var3, float var4, float var5, int var6) {
      if (var1.length() > 32768) {
         throw new IllegalArgumentException(ЕС衣);
      } else {
         String[] var7 = var1.split(ЕСХ);
         if (var7.length >= 2 && var7.length <= 67) {
            String[] var8 = var7[0].split(ЕСн);
            if ((var8.length == 11 || var8.length == 13) && var8[0].equals(ЕС_)) {
               float var9 = var8.length == 13 ? 弟(var8[11], 0.35F, 2.0F) : 0.78F;
               float var10 = var8.length == 13 ? 弟(var8[12], 0.0F, 1.0F) : 0.0F;
               float var11 = 弟(var8[1], 0.0F, 32.0F);
               float var12 = 弟(var8[2], 0.0F, 32.0F);
               float var13 = 弟(var8[3], -1000.0F, 1000.0F);
               float var14 = 弟(var8[4], -1.3F, 1.3F);
               float var15 = 弟(var8[5], 0.0F, 1000000.0F);
               float var16 = 弟(var8[7], 0.0F, 2.0F);
               int var17 = (int)弟(var8[6], 0.0F, 3.0F);
               float var18 = 弟(var8[8], 0.0F, 1.0F);
               float var19 = 弟(var8[9], 0.0F, 1.0F);
               String var20 = var7[1];
               if ((var20.length() == 400 || var20.length() == 1024) && var20.chars().allMatch(var0 -> var0 >= 48 && var0 <= 53)) {
                  this.НЯ = (int)Math.sqrt((double)var20.length());
                  float var21 = (float)Minecraft.getInstance().getWindow().getGuiScale();
                  float var22 = Math.min(1.0F, Math.min(1920.0F / (var4 * var21), 1080.0F / (var5 * var21)));
                  int var23 = Math.max(2, Math.round(var4 * var21 * var22));
                  int var24 = Math.max(2, Math.round(var5 * var21 * var22));
                  if (this.з == null) {
                     this.з = new TextureTarget(ЕдП, var23, var24, true, GpuFormat.RGBA8_UNORM);
                  } else if (this.з.width != var23 || this.з.height != var24) {
                     this.з.resize(var23, var24);
                  }

                  if (!var20.equals(this.Е西)) {
                     this.method_36(var20);
                  }

                  CommandEncoder var25 = RenderSystem.getDevice().createCommandEncoder();
                  var25.clearColorAndDepthTextures(this.з.getColorTexture(), new Vector4f(0.48F, 0.75F, 0.91F, 1.0F), this.з.getDepthTexture(), 1.0);
                  float var26 = var4 / var5;
                  float var27 = 2.0F * (float)Math.atan((double)(0.47F * (1.0F - var10 * (var17 == 3 ? 0.72F : 0.3F))));
                  Matrix4f var28 = new Matrix4f().perspective(var27, var26, 0.035F, 90.0F, true);
                  float var29 = (float)Math.cos((double)var14);
                  Matrix4f var30 = new Matrix4f()
                     .lookAt(
                        var11,
                        var9,
                        var12,
                        var11 + var29 * (float)Math.cos((double)var13),
                        var9 + (float)Math.sin((double)var14),
                        var12 + var29 * (float)Math.sin((double)var13),
                        0.0F,
                        1.0F,
                        0.0F
                     );
                  Matrix4f var31 = new Matrix4f(var28).mul(var30);
                  this.弟(this.А.slice(), this.НЪ, var31, var11, var9, var12, false);
                  this.field_417__BufferBuilder_3vl8vv = this.managedVertexBuffer.begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);

                  for (int var32 = 2; var32 < var7.length; var32++) {
                     String[] var33 = var7[var32].split(Едт);
                     if (var33.length < 3) {
                        throw new IllegalArgumentException(ЕдА);
                     }

                     float var34 = 弟(var33[1], 0.0F, 32.0F);
                     float var35 = 弟(var33[2], 0.0F, 32.0F);
                     this.必.identity().translate(var34, 0.0F, var35);
                     this.НЦ = 0;
                     if (!var33[0].equals(ЕдЭ) || var33.length != 7 && var33.length != 8) {
                        if (var33[0].equals(ЕдТ) && var33.length == 3) {
                           this.必.translate(0.0F, 0.72F, 0.0F).rotateY(var15 * 5.0F);
                           this.Ь(0.0F, 0.0F, 0.0F, 0.07F, 0.1F, 0.07F, -5180);
                        } else {
                           if (!var33[0].equals(Едl) || var33.length != 4) {
                              throw new IllegalArgumentException(ЕдК);
                           }

                           boolean var41 = 弟(var33[3], 0.0F, 1.0F) == 1.0F;
                           this.н(0.23F);
                           this.必.translate(0.0F, 0.18F + (float)Math.sin((double)(var15 * 3.0F + var34)) * 0.045F, 0.0F).rotateY(var15);
                           this.Щ(0.0F, 0.08F, 0.0F, 0.32F, 0.25F, 0.23F, var41 ? -659240 : -10915003);
                           this.Щ(0.0F, 0.08F, 0.12F, 0.2F, 0.055F, 0.015F, var41 ? -1092278 : -1063835);
                           this.Щ(0.0F, 0.08F, 0.13F, 0.055F, 0.19F, 0.015F, var41 ? -1092278 : -1063835);
                        }
                     } else {
                        this.Нй = var33.length == 8 ? (int)弟(var33[7], 0.0F, 2.0F) : 2;
                        float var36 = 弟(var33[3], -10.0F, 10.0F);
                        float var37 = 弟(var33[5], 0.0F, 1000000.0F);
                        int var38 = (int)弟(var33[4], 0.0F, 2.0F);
                        float var39 = 弟(var33[6], 0.0F, 1.0F);
                        this.н(0.35F);
                        this.必.rotateY((float) (Math.PI / 2) - var36);
                        if (var38 == 2) {
                           this.必.scale(1.2F);
                        }

                        this.弟(var38, var37, var39);
                     }
                  }

                  this.弟(var31, var11, var9, var12, false);
                  if (弟(var8[10], 0.0F, 1.0F) == 1.0F && (var17 != 3 || !(var10 > 0.85F))) {
                     this.field_417__BufferBuilder_3vl8vv = this.managedVertexBuffer.begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
                     float var40 = (float)Math.sin((double)var18 * Math.PI) * 0.27F;
                     this.必
                        .identity()
                        .translate(0.21F * (1.0F - var10), -0.15F + var10 * 0.042F - var40, -0.52F + var16 * 0.055F)
                        .rotateZ((float)Math.sin((double)var18 * Math.PI) * -0.65F)
                        .rotateX(var16 * 0.12F)
                        .rotateY((float) Math.PI + 0.2F * (1.0F - var10))
                        .scale(0.48F);
                     this.л(var17);
                     this.НЦ = 4;
                     this.Ь(-0.12F, -0.07F, -0.12F, 0.11F, 0.095F, 0.2F, -726312);
                     this.Ь(0.11F, -0.08F, 0.15F, 0.1F, 0.09F, 0.19F, -726312);
                     this.НЦ = 0;
                     if (var19 > 0.0F) {
                        this.Ь(0.0F, 0.09F, 0.65F, 0.13F, 0.1F, 0.22F, -16840);
                        this.Ь(0.0F, 0.09F, 0.67F, 0.07F, 0.065F, 0.25F, -2893);
                     }

                     this.弟(var28, 0.0F, 0.0F, 0.0F, true);
                  }

                  this.method_39(var2, var3, var4, var5, var6, var17 == 3 ? Math.clamp((var10 - 0.75F) * 10.0F, 0.0F, 1.0F) : 0.0F);
               } else {
                  throw new IllegalArgumentException(Едс);
               }
            } else {
               throw new IllegalArgumentException(ЕС0);
            }
         } else {
            throw new IllegalArgumentException(ЕС1);
         }
      }
   }

   private void method_36(String var1) {
      this.field_417__BufferBuilder_3vl8vv = this.managedVertexBuffer.begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
      this.必.identity();
      boolean var2 = var1.indexOf(52) >= 0;
      boolean var3 = var1.indexOf(53) >= 0;

      for (int var4 = 0; var4 < this.НЯ; var4++) {
         for (int var5 = 0; var5 < this.НЯ; var5++) {
            this.НЦ = !var2 && !var3 ? 5 : 1;
            this.Щ((float)var5 + 0.5F, -0.075F, (float)var4 + 0.5F, 1.0F, 0.15F, 1.0F, var2 ? -7234659 : (var3 ? -4608878 : -7166616));
            int var6 = var1.charAt(var4 * this.НЯ + var5) - '0';
            if (var6 != 0) {
               boolean var7 = var5 == 0 || var4 == 0 || var5 == this.НЯ - 1 || var4 == this.НЯ - 1;
               float var8 = var7 ? 2.2F : (var6 == 5 ? 2.7F : (var6 == 4 ? 1.8F : 1.5F));
               this.НЦ = var6 != 3 && var6 != 2 ? (var6 == 4 ? 3 : 1) : 2;
               this.Щ(
                  (float)var5 + 0.5F,
                  var8 / 2.0F,
                  (float)var4 + 0.5F,
                  1.0F,
                  var8,
                  1.0F,
                  var6 == 1
                     ? -4016740
                     : (var6 == 2 ? -5878208 : (var6 == 4 ? ((var5 + var4) % 3 == 0 ? -5283505 : -11371891) : (var6 == 5 ? -2040635 : -4025512)))
               );
               this.Щ((float)var5 + 0.5F, var8 + 0.025F, (float)var4 + 0.5F, 1.04F, 0.05F, 1.04F, var6 == 2 ? -9356232 : -2305617);
               if (var6 == 4) {
                  for (int var9 = 0; var9 < 6; var9++) {
                     this.Щ((float)var5 + 0.08F + (float)var9 * 0.17F, var8 / 2.0F, (float)var4 - 0.015F, 0.035F, var8, 0.025F, -10323838);
                     this.Щ((float)var5 + 0.08F + (float)var9 * 0.17F, var8 / 2.0F, (float)var4 + 1.015F, 0.035F, var8, 0.025F, -10323838);
                  }
               }

               if (var6 == 5) {
                  this.НЦ = 3;
                  this.Щ((float)var5 + 0.5F, 1.65F, (float)var4 - 0.012F, 0.56F, 0.75F, 0.035F, -11769477);
                  this.Щ((float)var5 + 0.5F, 1.65F, (float)var4 + 1.012F, 0.56F, 0.75F, 0.035F, -11769477);
                  this.Щ((float)var5 + 0.5F, 1.65F, (float)var4 - 0.04F, 0.035F, 0.8F, 0.035F, -1777713);
                  this.Щ((float)var5 + 0.5F, 1.65F, (float)var4 + 1.04F, 0.035F, 0.8F, 0.035F, -1777713);
                  this.НЦ = 1;
               }

               for (int var21 = 1; var21 <= 3; var21++) {
                  float var10 = var8 * (float)var21 / 4.0F;
                  this.Щ((float)var5 + 0.5F, var10, (float)var4 - 0.004F, 1.0F, 0.023F, 0.015F, -7636638);
                  this.Щ((float)var5 + 0.5F, var10, (float)var4 + 1.004F, 1.0F, 0.023F, 0.015F, -7636638);
                  this.Щ((float)var5 - 0.004F, var10, (float)var4 + 0.5F, 0.015F, 0.023F, 1.0F, -7636638);
                  this.Щ((float)var5 + 1.004F, var10, (float)var4 + 0.5F, 0.015F, 0.023F, 1.0F, -7636638);
               }

               if (var6 == 3) {
                  this.Щ((float)var5 + 0.17F, var8 / 2.0F, (float)var4 - 0.018F, 0.1F, var8, 0.04F, -7114169);
                  this.Щ((float)var5 + 0.83F, var8 / 2.0F, (float)var4 - 0.018F, 0.1F, var8, 0.04F, -7114169);
                  this.Щ((float)var5 + 0.17F, var8 / 2.0F, (float)var4 + 1.018F, 0.1F, var8, 0.04F, -7114169);
                  this.Щ((float)var5 + 0.83F, var8 / 2.0F, (float)var4 + 1.018F, 0.1F, var8, 0.04F, -7114169);
               }
            }
         }
      }

      this.НЦ = 0;

      for (int var13 = 0; var13 < 14; var13++) {
         float var16 = (float)var13 * (float) Math.PI * 2.0F / 14.0F;
         this.Ь(
            (float)this.НЯ / 2.0F + (float)Math.cos((double)var16) * 42.0F,
            -2.0F,
            (float)this.НЯ / 2.0F + (float)Math.sin((double)var16) * 42.0F,
            9.0F,
            (float)(8 + var13 % 3),
            9.0F,
            -9266056
         );
      }

      for (int var14 = 0; var14 < 8; var14++) {
         float var17 = (float)var14 * 0.79F;
         float var19 = (float)this.НЯ / 2.0F + (float)Math.cos((double)var17) * 30.0F;
         float var20 = (float)this.НЯ / 2.0F + (float)Math.sin((double)var17) * 30.0F;
         this.Ь(var19, (float)(9 + var14 % 3), var20, 3.3F, 0.8F, 1.5F, -1816);
         this.Ь(var19 + 1.0F, 9.7F + (float)(var14 % 3), var20, 1.6F, 1.0F, 1.3F, -524);
      }

      MeshData var15 = this.field_417__BufferBuilder_3vl8vv.build();

      try {
         if (var15 == null) {
            throw new IllegalStateException(Е9弟);
         }

         GpuBuffer var18 = RenderSystem.getDevice().createBuffer(() -> ЕХе, 32, var15.vertexBuffer());
         if (this.А != null) {
            this.А.close();
         }

         this.А = var18;
         this.НЪ = var15.drawState().vertexCount();
         this.Е西 = var1;
      } catch (Throwable var12) {
         if (var15 != null) {
            try {
               var15.close();
            } catch (Throwable var11) {
               var12.addSuppressed(var11);
            }
         }

         throw var12;
      }

      if (var15 != null) {
         var15.close();
      }
   }

   private static float 弟(String var0, float var1, float var2) {
      float var3 = Float.parseFloat(var0);
      if (Float.isFinite(var3) && !(var3 < var1) && !(var3 > var2)) {
         return var3;
      } else {
         throw new IllegalArgumentException(ЕИт);
      }
   }
}
