package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class ClawdPetGeometry {
   private static final float рж = (float) Math.PI;
   private static final int рд = 0;
   private static final int рИ = 0;
   private static final int р9 = 0;
   private static final int рк = 0;
   private static final int р3 = 0;
   private static final int р衣 = 0;
   private static final int рХ = 0;
   private static final int р1 = 0;
   private static final int рн = 0;
   private static final int р_ = 0;
   private static final int р0 = 0;
   private static final int ру = 0;
   private static final float рщ = 0.0F;
   private static final float р7 = 0.0F;
   private static final float рl = 0.0F;
   private static final float ро = 0.0F;
   private static final float рЪ = 0.0F;
   private static final float рй = 0.0F;
   private static final float рЯ = 0.0F;
   private static final float рЦ = 0.0F;
   private static final float р4 = 0.0F;
   private static final float ря = 0.0F;
   private static final float р5 = 0.0F;
   private static final float рэ = 0.0F;
   private static final float р2 = 0.0F;
   private static final float р6 = 0.0F;
   private static final float р8 = 0.0F;
   private static final float рю = 0.0F;
   private static final float рм = 0.0F;
   private static final float рь = 0.0F;
   private static final String аЗж = new String("clawd");
   private static final float[] ЕШ = new float[]{-0.113F, 0.113F, -0.261F, 0.261F};
   private static final float Щши = 0.075F;
   private static final float Щше = 0.005F;
   private static final float ЩшМ = 0.02F;
   private static final float Щшч = 0.01F;
   private static final float Щшп = 0.05F;
   private static final float ЩшЫ = 0.012F;
   private static final float Щш诶 = 92.0F;
   private static final float ЩшБ = 0.04F;
   private static final float Щш西 = 0.01F;
   private static final float ЩшК = 0.65F;
   private static final float Щш弟 = 0.1F;
   private static final float ЩшО = (float) Math.PI;
   private static final float ЩшВ = (float) Math.PI;
   private static final float ЩшЬ = 0.018F;
   private static final float ЩшУ = 0.045F;
   private static final float Щшб = 0.035F;
   private static final float ЩшС = 0.05F;
   private static final float Щшд = 0.22F;
   private static final float ЩшИ = 0.22F;
   private static final float Щш9 = 110.0F;
   private static final float Щшк = 0.85F;
   private static final float Щш3 = (float) Math.PI;
   private static final float Щш衣 = (float) Math.PI;
   private static final float ЩшХ = 0.035F;
   private static final float Щш1 = 0.12F;
   private static final float Щшн = 0.06F;
   private static final float Щш_ = 0.18F;
   private static final float Щш0 = -0.55F;
   private static final float Щшу = 0.15F;
   private static final float ЩшI = -0.16F;
   private static final float Щшы = 1.06F;
   private static final float Щшш = 0.97F;
   private static final float Щшц = -0.4F;
   private static final float ЩцЕ = -0.48F;
   private static final float ЩцЗ = 0.36F;
   private static final float ЩцН = 0.28F;
   private static final float ЩцЩ = 1.05F;
   private static final float Щца = -0.25F;
   private static final float Щцс = 1.1F;
   private static final float Щцх = 0.12F;
   private static final float Щц必 = 0.5F;
   private static final float ЩцП = 0.05F;
   private static final float Щцф = 0.7F;
   private static final float Щцл = 1.7F;
   private static final float ЩцД = 0.3F;
   private static final float ЩцШ = 0.95F;
   private static final float ЩцР = 0.8F;
   private static final float Щцз = 0.15F;
   private static final float Щцр = 0.9F;
   private static final float ЩцГ = 0.2F;
   private static final float Щцт = 1.15F;
   private static final float ЩцА = 12.0F;
   private static final float Щцг = 0.84F;
   private static final float ЩцЖ = 0.16F;
   private static final float ЩцЭ = 1.08F;
   private static final float ЩцЙ = 0.08F;
   private static final float ЩцФ = -0.03F;
   private static final float ЩцЮ = 8.0F;
   private static final float Щцъ = 8.0F;
   private static final float ЩцЛ = 0.15F;
   private static final float ЩцO = 1.15F;
   private static final float ЩцТ = 0.55F;
   private static final float ЩцЧ = 0.32F;
   private static final float Щцв = -0.15F;
   private static final float Щцж = 0.04F;
   private static final float Щцщ = 10.0F;
   private static final float Щц7 = 12.0F;
   private static final float Щцl = 0.25F;
   private static final float Щцо = 0.005F;
   private static final float ЩцЪ = 0.08F;
   private static final float Щцй = 0.006F;
   private static final float ЩцЯ = -0.045F;
   private static final float ЩцЦ = 0.06F;
   private static final float Щц4 = 0.055F;
   private static final float Щця = 0.08F;
   private static final float Щц5 = 130.0F;
   private static final float Щцэ = 0.045F;
   private static final float Щц2 = 0.018F;
   private static final float Щц6 = 0.012F;
   private static final float Щц8 = 0.55F;
   private static final float Щцю = 0.3F;
   private static final float Щцм = 0.05F;
   private static final float Щць = -0.35F;
   private static final float Щци = 0.06F;
   private static final float Щце = 0.1F;
   private static final float ЩцМ = 0.5F;
   private static final float Щцч = 0.04F;
   private static final float Щцп = 1.1F;
   private static final float ЩцЫ = 0.45F;
   private static final float Щц诶 = 0.25F;
   private static final float ЩцБ = 0.45F;
   private static final float Щц西 = 0.25F;
   private static final float ЩцК = -0.85F;
   private static final float Щц弟 = 0.55F;
   private static final float ЩцО = 0.1F;
   private static final float ЩцВ = -0.06F;
   private static final float ЩцЬ = 0.06F;
   private static final float ЩцУ = 0.95F;
   private static final float Щцб = -0.01F;
   private static final float ЩцС = 0.32F;
   private static final float Щцд = 0.09F;
   private static final float ЩцИ = -0.08F;
   private static final float Щц9 = 0.16F;
   private static final float Щцк = 0.22F;
   private static final float Щц3 = 1.3F;
   private static final float Щц衣 = 0.35F;
   private static final float ЩцХ = -0.15F;
   private static final float Щц1 = 0.8F;
   private static final float Щцн = 0.05F;
   private static final float Щц_ = 0.012F;
   private static final float Щц0 = 1.06F;
   private static final float Щцу = 0.03F;
   private static final float ЩцI = -0.1F;
   private static final float Щцы = 0.15F;
   private static final float Щцш = 0.08F;
   private static final float Щцц = -0.08F;
   private static final float аЕЕ = 2.6F;
   private static final float аЕЗ = 0.03F;
   private static final float аЕН = 3.1F;
   private static final float аЕЩ = 0.02F;
   private static final float аЕа = 3.4F;
   private static final float аЕс = 0.05F;
   private static final float аЕх = -0.02F;
   private static final float аЕ必 = 0.9F;
   private static final float аЕП = 0.1F;
   private static final float аЕф = -0.2F;
   private static final float аЕл = 0.45F;
   private static final float аЕД = 0.06F;
   private static final float аЕШ = 0.008F;
   private static final float аЕР = 0.05F;
   private static final float аЕз = 0.02F;
   private static final float аЕр = -0.04F;
   private static final float аЕГ = 0.22F;
   private static final float аЕт = 0.08F;
   private static final float аЕА = 120.0F;
   private static final float аЕг = 0.1F;
   private static final float аЕЖ = 0.2F;
   private static final float аЕЭ = 0.006F;
   private static final float аЕЙ = -1.0F;
   private static final float аЕФ = 0.9F;
   private static final float аЕЮ = 0.18F;
   private static final float аЕъ = -1.0F;
   private static final float аЕЛ = 0.9F;
   private static final float аЕO = (float) Math.PI;
   private static final float аЕТ = 0.18F;
   private static final float аЕЧ = 0.2F;
   private static final float аЕв = -0.014F;
   private static final float аЕж = 0.95F;
   private static final float аЕщ = 0.42F;
   private static final float аЕ7 = 0.055F;
   private static final float аЕl = 0.16F;
   private static final float аЕо = 0.21F;
   private static final float аЕЪ = 0.45F;
   private static final float аЕй = 0.05F;
   private static final float аЕЯ = 0.35F;
   private static final float аЕЦ = 1.05F;
   private static final float аЕ4 = 0.35F;
   private static final float аЕя = 1.05F;
   private static final float аЕ5 = -0.3F;
   private static final float аЕэ = (float) Math.PI;
   private static final float аЕ2 = 0.5F;
   private static final float аЕ6 = 0.35F;
   private static final float аЕ8 = (float) Math.PI;
   private static final float аЕю = 0.5F;
   private static final float аЕм = 0.1F;
   private static final float аЕь = 0.06F;
   private static final float аЕи = 0.004F;
   private static final float аЕе = 0.03F;
   private static final float аЕМ = 0.05F;
   private static final float аЕч = 0.95F;
   private static final float аЕп = -0.75F;
   private static final float аЕЫ = 0.85F;
   private static final float аЕ诶 = 0.006F;
   private static final float аЕБ = 0.35F;
   private static final float аЕ西 = 0.5F;
   private static final float аЕК = 0.5F;
   private static final float аЕ弟 = 0.02F;
   private static final float аЕО = 0.01F;
   private static final float аЕВ = 0.3F;
   private static final float аЕЬ = 1.25F;
   private static final float аЕУ = -1.35F;
   private static final float аЕб = 0.1F;
   private static final float аЕС = 0.1F;
   private static final float аЕд = 0.02F;
   private static final float аЕИ = 0.55F;
   private static final float аЕ9 = 0.12F;
   private static final float аЕк = (float) Math.PI;
   private static final float аЕ3 = (float) Math.PI;
   private static final float аЕ衣 = 0.48000002F;
   private static final float аЕХ = -0.48000002F;
   private static final float аЕ1 = 0.24F;
   private static final float аЕн = 0.5F;
   private static final float аЕ_ = -0.24F;
   private static final float аЕ0 = -0.3F;
   private static final float аЕу = 0.24F;
   private static final float аЕI = -0.215F;
   private static final float аЕы = 0.3F;
   private static final float аЕш = 0.72F;
   private static final float аЕц = 0.215F;
   private static final int аЗЕ = -2263205;
   private static final float аЗЗ = -1.0F;
   private static final float аЗН = 0.3F;
   private static final float аЗЩ = 0.515F;
   private static final float аЗа = 0.3F;
   private static final float аЗс = -0.515F;
   private static final float аЗх = 0.3F;
   private static final float аЗ必 = 0.445F;
   private static final float аЗП = 0.3F;
   private static final float аЗф = 0.445F;
   private static final float аЗл = 0.325F;
   private static final float аЗД = -0.085F;
   private static final float аЗШ = 0.515F;
   private static final float аЗР = 0.085F;
   private static final int аЗз = -2263205;
   private static final float аЗр = 0.24F;
   private static final float аЗГ = -0.24F;
   private static final float аЗт = 0.041F;
   private static final float аЗА = 0.05F;
   private static final float аЗг = 0.041F;
   private static final float аЗЖ = 0.24F;
   private static final float аЗЭ = 0.05F;
   private static final int аЗЙ = -2263205;
   private static final float аЗФ = 0.88F;
   private static final double аЗЮ = 0.015;
   private static final float аЗъ = 0.3F;
   private static final float аЗЛ = 0.22F;
   private static final int аЗO = 1711276032;
   private static final float аЗТ = 20.0F;
   private static final float аЗЧ = 0.12F;
   private static final float аЗв = 6.0F;
   private static final float[] ЕР = new float[]{0.12F, 0.12F, -0.12F, -0.12F};
   private static final float аЗщ = 20.0F;
   private static final float аЗ7 = 255.0F;
   private static final float аЗl = 255.0F;
   private static final float аЗо = 255.0F;
   private static final float аЗЪ = 255.0F;
   private static final float аЗй = 0.5F;
   private static final float аЗЯ = 0.5F;
   private static final float аЗЦ = -0.19F;
   private static final float аЗ4 = 0.19F;
   private static final float аЗя = 0.59F;
   private static final float аЗ5 = 0.02F;
   private static final float аЗэ = 0.004F;
   private static final float аЗ2 = 0.21700001F;
   private static final float аЗ6 = 0.027F;
   private static final float аЗ8 = 0.0085F;
   private static final float аЗю = 0.55F;
   private static final int аЗм = -16119286;
   private static final float аЗь = 0.02F;
   private static final float аЗи = 0.004F;
   private static final float аЗе = 0.21700001F;
   private static final float аЗМ = 0.027F;
   private static final float аЗч = 0.0085F;
   private static final float аЗп = -0.55F;
   private static final int аЗЫ = -16119286;
   private static final float аЗ诶 = 0.08F;
   private static final float аЗБ = 0.02F;
   private static final float аЗ西 = 0.21700001F;
   private static final float аЗК = 0.039F;
   private static final float аЗ弟 = 0.008F;
   private static final int аЗО = -16119286;
   private static final float аЗВ = 0.044F;
   private static final float аЗЬ = 1.15F;
   private static final float аЗУ = 0.21700001F;
   private static final float аЗб = 0.039F;
   private static final int аЗС = -16119286;
   private static final float аЗд = -0.24F;
   private static final float аЗИ = 0.72F;
   private static final float аЗ9 = -0.02F;
   private static final float аЗк = 0.24F;
   private static final float аЗ3 = 0.75F;
   private static final float аЗ衣 = 0.02F;
   private static final int аЗХ = -11849862;
   private static final float аЗ1 = -1.0F;
   private static final float аЗн = 0.3F;
   private static final float аЗ_ = 0.05F;
   private static final float аЗ0 = 0.545F;
   private static final float аЗу = -0.05F;
   private static final float аЗI = 0.05F;
   private static final float аЗы = 0.7F;
   private static final float аЗш = 0.05F;
   private static final int аЗц = -9878611;
   private static final float аНЕ = 0.028F;
   private static final float аНЗ = 0.575F;
   private static final float аНН = -0.03F;
   private static final float аНЩ = 0.028F;
   private static final float аНа = 0.67F;
   private static final float аНс = 0.03F;
   private static final int аНх = -11849862;
   private static final float аН必 = 0.435F;
   private static final float аНП = 0.36F;
   private static final float аНф = -0.35F;
   private static final float аНл = 0.25F;
   private static final float аНД = -0.016F;
   private static final float аНШ = -0.11F;
   private static final float аНР = -0.016F;
   private static final float аНз = 0.016F;
   private static final float аНр = 0.11F;
   private static final float аНГ = 0.016F;
   private static final int аНт = -14276564;
   private static final float аНА = -0.062F;
   private static final float аНг = 0.075F;
   private static final float аНЖ = -0.02F;
   private static final float аНЭ = 0.062F;
   private static final float аНЙ = 0.135F;
   private static final float аНФ = 0.02F;
   private static final int аНЮ = -12828859;
   private static final float аНъ = -0.03F;
   private static final float аНЛ = 0.035F;
   private static final float аНO = -0.014F;
   private static final float аНТ = 0.03F;
   private static final float аНЧ = 0.085F;
   private static final float аНв = 0.014F;
   private static final int аНж = -14276564;
   private static final float аНщ = 0.465F;
   private static final float аН7 = 0.4F;
   private static final float аНl = -0.045F;
   private static final float аНо = -0.055F;
   private static final float аНЪ = -0.045F;
   private static final float аНй = 0.045F;
   private static final float аНЯ = 0.055F;
   private static final float аНЦ = 0.045F;
   private static final float аН4 = -0.052F;
   private static final float аНя = 0.02F;
   private static final float аН5 = -0.02F;
   private static final float аНэ = 0.052F;
   private static final float аН2 = 0.062F;
   private static final float аН6 = 0.02F;
   private static final int аН8 = -4636106;
   private static final float аНю = 0.012F;
   private static final float аНм = 0.31F;
   private static final float аНь = 0.08F;
   private static final float аНи = 2.1F;
   private static final float аНе = 0.014F;
   private static final float аНМ = 0.07F;
   private static final float аНч = 0.16F;
   private static final float аНп = 0.008F;
   private static final float аНЫ = -0.008F;
   private static final float аН诶 = 0.008F;
   private static final float аНБ = 0.016F;
   private static final float аН西 = 0.008F;
   private static final int аНК = -1711276033;
   private static final float аН弟 = -0.012F;
   private static final float аНО = 0.72F;
   private static final float аНВ = -0.012F;
   private static final float аНЬ = 0.012F;
   private static final float аНУ = 0.8F;
   private static final float аНб = 0.012F;
   private static final int аНС = -14276564;
   private static final float аНд = -0.03F;
   private static final float аНИ = 0.8F;
   private static final float аН9 = -0.03F;
   private static final float аНк = 0.03F;
   private static final float аН3 = 0.855F;
   private static final float аН衣 = 0.03F;
   private static final int аНХ = -4636106;
   private static final double аН1 = 0.92;
   private static final float аНн = 0.22F;
   private static final float аН_ = 0.9F;
   private static final float аН0 = 0.02F;
   private static final float аНу = 0.075F;
   private static final float аНI = 0.018F;
   private static final float аНы = 0.018F;
   private static final int аНш = -2263205;
   private static final float аНц = 0.1F;
   private static final float аЩЕ = 0.22F;
   private static final float аЩЗ = 0.03F;
   private static final float аЩН = 0.88F;
   private static final float аЩЩ = 0.05F;
   private static final float аЩа = 0.055F;
   private static final int аЩс = -2263205;
   private static final float аЩх = 0.34F;
   private static final float аЩ必 = 0.02F;
   private static final float аЩП = 1.02F;
   private static final float аЩф = 0.04F;
   private static final float аЩл = 0.04F;
   private static final int аЩД = -2263205;
   private static final float аЩШ = 0.9F;
   private static final float аЩР = 0.28F;
   private static final float аЩз = 1.15F;
   private static final float аЩр = 0.28F;
   private static final float аЩГ = 0.75F;
   private static final float аЩт = 0.9F;
   private static final float аЩА = 0.28F;
   private static final double аЩг = 0.92;
   private static final float аЩЖ = 0.35F;
   private static final float аЩЭ = 0.02F;
   private static final float аЩЙ = 0.045F;
   private static final float аЩФ = 0.014F;
   private static final float аЩЮ = 0.055F;
   private static final int аЩъ = -4636106;
   private static final float аЩЛ = -0.045F;
   private static final float аЩO = 0.014F;
   private static final float аЩТ = 0.014F;
   private static final int аЩЧ = -4636106;
   private static final double аЩв = 0.96;
   private static final float аЩж = 0.135F;
   private static final float аЩщ = 0.055F;
   private static final int аЩ7 = -15329770;
   private static final float аЩl = 0.004F;
   private static final float аЩо = 0.12F;
   private static final float аЩЪ = 0.042F;
   private static final float аЩй = 0.7F;
   private static final float аЩЯ = 0.3F;
   private static final float аЩЦ = 0.35F;
   private static final float аЩ4 = 1.3F;
   private static final float аЩя = 0.055F;
   private static final float аЩ5 = -0.002F;
   private static final float аЩэ = 0.008F;
   private static final float аЩ2 = 0.011F;
   private static final float аЩ6 = 0.011F;
   private static final int аЩ8 = -2260127;
   private static final float аЩю = -1.0F;
   private static final float аЩм = 0.95F;
   private static final float аЩь = 0.35F;
   private static final float аЩи = (float) Math.PI;
   private static final float аЩе = 0.04F;
   private static final float аЩМ = 0.38F;
   private static final float аЩч = 0.2F;
   private static final float аЩп = 0.03F;
   private static final float аЩЫ = 0.008F;
   private static final float аЩ诶 = 0.045F;
   private static final int аЩБ = -8608560;
   private static final float аЩ西 = 0.016F;
   private static final float аЩК = 0.038F;
   private static final float аЩ弟 = 0.02F;
   private static final float аЩО = 0.014F;
   private static final float аЩВ = -0.3F;
   private static final int аЩЬ = -8608560;
   private static final float аЩУ = 0.014F;
   private static final float аЩб = 0.04F;
   private static final float аЩС = 0.018F;
   private static final float аЩд = 0.01F;
   private static final float аЩИ = -0.6F;
   private static final int аЩ9 = -8608560;
   private static final int аЩк = -8608560;
   private static final int аЩ3 = -3640430;
   private static final int аЩ衣 = -2260127;
   private static final int аЩХ = -9878611;
   private static final float аЩ1 = 0.03F;
   private static final float аЩн = 0.217F;
   private static final float аЩ_ = 2.399F;
   private static final float аЩ0 = 0.05F;
   private static final float аЩу = 0.3F;
   private static final float аЩI = 0.07F;
   private static final float аЩы = 0.7F;
   private static final float аЩш = 1.15F;
   private static final float аЩц = 0.85F;
   private static final float ааЕ = 0.2F;
   private static final float ааЗ = 0.02F;
   private static final float ааН = 0.15F;
   private static final float ааЩ = -0.014F;
   private static final float ааа = -0.014F;
   private static final float аас = -0.014F;
   private static final float аах = 0.014F;
   private static final float аа必 = 0.014F;
   private static final float ааП = 0.014F;
   private static final float ааф = 0.5F;
   private static final float аал = 4.0F;
   private static final float ааД = 0.5F;
   private static final float ааШ = 0.76F;
   private static final float ааР = 1.12F;
   private static final float ааз = 0.6F;
   private static final float аар = 0.86F;
   private static final float ааГ = 0.86F;
   private static final float аат = 0.25F;
   private static final float ааА = 0.5F;
   private static final float ааг = 0.5F;
   private static final float ааЖ = 1.0E-5F;
   private static final float ааЭ = 1.0E-5F;
   private static final float ааЙ = -0.113F;
   private static final float ааФ = 0.113F;
   private static final float ааЮ = -0.261F;
   private static final float ааъ = 0.261F;
   private static final float ааЛ = 0.12F;
   private static final float ааO = 0.12F;
   private static final float ааТ = -0.12F;
   private static final float ааЧ = -0.12F;

   private static void method_39(List<ClawdPetGeometry.Quad> var0, double var1, double var3, double var5, float var7, float var8) {
      float var9 = var7 * 0.1F % 2.0F;
      method_36(var0, method_36(var1, var3, var5, var8), 0.22F + var9 * 0.03F, 0.88F + var9 * 0.05F, 0.055F, -2263205);
      method_36(var0, method_36(var1, var3, var5, var8), 0.34F + var9 * 0.02F, 1.02F + var9 * 0.04F, 0.04F, -2263205);
   }

   private static int ш(int var0, float var1) {
      int var2 = var0 >>> 24;
      int var3 = Math.min(255, Math.round((float)(var0 >> 16 & 0xFF) * var1));
      int var4 = Math.min(255, Math.round((float)(var0 >> 8 & 0xFF) * var1));
      int var5 = Math.min(255, Math.round((float)(var0 & 0xFF) * var1));
      return var2 << 24 | var3 << 16 | var4 << 8 | var5;
   }

   private static void Ф(List<ClawdPetGeometry.Quad> var0, Matrix4f var1) {
      method_36(var0, var1, -0.012F, 0.72F, -0.012F, 0.012F, 0.8F, 0.012F, -14276564);
      method_36(var0, var1, -0.03F, 0.8F, -0.03F, 0.03F, 0.855F, 0.03F, -4636106);
   }

   static List<ClawdPetGeometry.Quad> method_36(ClawdPetController var0, ClawdPetController.AnimationState var1, float var2, float var3, float var4, float var5) {
      double var6 = 0.0;
      double var8 = 0.0;
      double var10 = 0.0;
      float var12 = (var0.ГЮ + var3) * var4;
      float var13 = ((float)var0.ГЧ + var3) * var4;
      float var14 = var0.Гъ;
      float var15 = (var0.ГЛ + var3 * var0.ГO) * var4;
      float var16 = 0.0F;
      float var17 = 0.0F;
      float var18 = 0.0F;
      float var19 = 0.0F;
      float var20 = 0.0F;
      float var21 = 0.0F;
      float var22 = 0.0F;
      float var23 = 1.0F;
      float var24 = 1.0F;
      float var25 = 1.0F;
      float var26 = 0.0F;
      float var27 = 0.0F;
      float[] var28 = new float[4];
      float[] var29 = new float[4];
      float[] var30 = new float[2];
      float[] var31 = new float[2];
      boolean var32 = false;
      boolean var33 = false;
      boolean var34 = false;
      boolean var35 = false;
      boolean var36 = false;
      boolean var37 = false;
      boolean var38 = false;
      boolean var39 = false;
      boolean var40 = false;
      boolean var41 = false;
      boolean var42 = false;
      boolean var43 = false;
      switch (var1) {
         case IDLE:
            float var60 = Mth.sin((double)(var12 * 0.075F));
            var16 = var60 * 0.005F;
            var23 = 1.0F + var60 * 0.02F;
            var24 = 1.0F - var60 * 0.01F;
            var19 = Mth.sin((double)(var12 * 0.05F)) * 0.012F;
            var25 = К(var12, 92.0F);
            var30[0] = var30[1] = 0.04F + var60 * 0.01F;
            break;
         case WALK:
            float var59 = 0.65F * Math.min(1.0F, var14 / 0.1F);
            var28[0] = Mth.sin((double)var15) * var59;
            var28[1] = Mth.sin((double)(var15 + (float) Math.PI)) * var59;
            var28[2] = Mth.sin((double)(var15 + (float) Math.PI)) * var59;
            var28[3] = Mth.sin((double)var15) * var59;
            var16 = Math.abs(Mth.sin((double)var15)) * 0.018F;
            var19 = 0.045F;
            var20 = Mth.sin((double)var15) * 0.035F;
            var30[0] = var30[1] = 0.05F;
            var31[0] = -Mth.sin((double)var15) * 0.22F * var59;
            var31[1] = Mth.sin((double)var15) * 0.22F * var59;
            var25 = К(var12, 110.0F);
            break;
         case RUN:
            float var58 = 0.85F;
            var28[0] = Mth.sin((double)var15) * var58;
            var28[1] = Mth.sin((double)(var15 + (float) Math.PI)) * var58;
            var28[2] = Mth.sin((double)(var15 + (float) Math.PI)) * var58;
            var28[3] = Mth.sin((double)var15) * var58;
            var16 = Math.abs(Mth.sin((double)var15)) * 0.035F;
            var19 = 0.12F;
            var20 = Mth.sin((double)var15) * 0.06F;
            var30[0] = var30[1] = 0.18F;
            var31[0] = var31[1] = -0.55F + Mth.sin((double)var15) * 0.15F;
            var25 = 1.0F;
            break;
         case JUMP:
            var19 = -0.16F;
            var23 = 1.06F;
            var24 = 0.97F;
            var28[0] = -0.4F;
            var28[1] = -0.48F;
            var28[2] = 0.36F;
            var28[3] = 0.28F;
            var30[0] = var30[1] = 1.05F;
            var31[0] = var31[1] = -0.25F;
            var25 = 1.1F;
            var33 = true;
            break;
         case FALL:
            var19 = 0.12F;
            var20 = Mth.sin((double)(var12 * 0.5F)) * 0.05F;

            for (int var57 = 0; var57 < 4; var57++) {
               var28[var57] = Mth.sin((double)(var12 * 0.7F + (float)var57 * 1.7F)) * 0.3F;
            }

            var30[0] = var30[1] = 0.95F + Mth.sin((double)(var12 * 0.8F)) * 0.15F;
            var31[0] = var31[1] = Mth.sin((double)(var12 * 0.9F)) * 0.2F;
            var25 = 1.15F;
            var33 = true;
            break;
         case GREETING:
            float var56 = Mth.clamp(var13 / 12.0F, 0.0F, 1.0F);
            var23 = 0.84F + 0.16F * var56;
            var24 = 1.08F - 0.08F * var56;
            var19 = -0.03F;
            float var63 = Mth.clamp((var13 - 8.0F) / 8.0F, 0.0F, 1.0F);
            var30[1] = 0.15F + 1.15F * var63 + Mth.sin((double)(var13 * 0.55F)) * 0.32F * var63;
            var31[1] = -0.15F;
            var30[0] = 0.04F;
            var25 = var13 < 10.0F ? 0.0F : 1.0F;
            var32 = var13 > 12.0F;
            var16 = Mth.sin((double)(var13 * 0.25F)) * 0.005F;
            break;
         case THINKING:
            var16 = Mth.sin((double)(var12 * 0.08F)) * 0.006F;
            var19 = -0.045F;
            var20 = 0.06F;
            var21 = Mth.sin((double)(var12 * 0.055F)) * 0.08F;
            var25 = К(var12, 130.0F);
            var26 = Mth.sin((double)(var12 * 0.045F)) * 0.018F;
            var27 = 0.012F;
            var30[0] = 0.55F + Mth.sin((double)(var12 * 0.3F)) * 0.05F;
            var31[0] = -0.35F;
            var30[1] = 0.06F;
            var34 = true;
            break;
         case USING_TOOL:
            var19 = 0.1F;
            var20 = Mth.sin((double)(var12 * 0.5F)) * 0.04F;
            float var55 = Mth.sin((double)(var12 * 1.1F));
            var30[0] = 0.45F + var55 * 0.25F;
            var30[1] = 0.45F - var55 * 0.25F;
            var31[0] = var31[1] = -0.85F + Mth.sin((double)(var12 * 0.55F)) * 0.1F;
            var28[0] = var28[3] = -0.06F;
            var28[1] = var28[2] = 0.06F;
            var25 = 0.95F;
            var27 = -0.01F;
            var38 = true;
            break;
         case DONE:
            var16 = Math.abs(Mth.sin((double)(var13 * 0.32F))) * 0.09F;
            var19 = -0.08F;
            var22 = Mth.sin((double)(var13 * 0.16F)) * 0.22F;
            var30[1] = 1.3F;
            var30[0] = 0.35F;
            var31[0] = var31[1] = -0.15F;
            var25 = 1.0F;
            var32 = true;
            var37 = true;
            break;
         case ASLEEP:
            var23 = 0.8F + Mth.sin((double)(var12 * 0.05F)) * 0.012F;
            var24 = 1.06F;
            var19 = 0.03F;
            var30[0] = var30[1] = -0.1F;
            var31[0] = var31[1] = 0.15F;
            var29[0] = var29[1] = 0.08F;
            var29[2] = var29[3] = -0.08F;
            var25 = 0.0F;
            var35 = true;
            break;
         case ERROR:
            var17 = Mth.sin((double)(var12 * 2.6F)) * 0.03F;
            var18 = Mth.cos((double)(var12 * 3.1F)) * 0.02F;
            var20 = Mth.sin((double)(var12 * 3.4F)) * 0.05F;
            var19 = -0.02F;
            var30[0] = var30[1] = 0.9F + Mth.sin((double)(var12 * 2.0F)) * 0.1F;
            var31[0] = var31[1] = -0.2F;
            var25 = 0.45F;
            var36 = true;
            break;
         case WAITING:
            var16 = Mth.sin((double)(var12 * 0.06F)) * 0.008F;
            var20 = Mth.sin((double)(var12 * 0.05F)) * 0.02F;
            var30[0] = var30[1] = -0.04F;
            var28[1] = Mth.sin((double)(var12 * 0.22F)) * 0.08F;
            var25 = К(var12, 120.0F);
            break;
         case TYPING:
            var19 = 0.1F;
            var16 = Mth.sin((double)(var12 * 0.2F)) * 0.006F;
            var31[0] = -1.0F + Mth.sin((double)(var12 * 0.9F)) * 0.18F;
            var31[1] = -1.0F + Mth.sin((double)(var12 * 0.9F + (float) Math.PI)) * 0.18F;
            var30[0] = var30[1] = 0.2F;
            var27 = -0.014F;
            var25 = 0.95F;
            var39 = true;
            break;
         case DANCE:
            float var54 = var12 * 0.42F;
            var16 = Math.abs(Mth.sin((double)var54)) * 0.055F;
            var20 = Mth.sin((double)var54) * 0.16F;
            var21 = Mth.sin((double)(var12 * 0.21F)) * 0.45F;
            var23 = 1.0F - Math.abs(Mth.sin((double)var54)) * 0.05F;
            var30[0] = 0.35F + Math.max(0.0F, Mth.sin((double)var54)) * 1.05F;
            var30[1] = 0.35F + Math.max(0.0F, -Mth.sin((double)var54)) * 1.05F;
            var31[0] = var31[1] = -0.3F;

            for (int var62 = 0; var62 < 4; var62++) {
               var28[var62] = Mth.sin((double)(var54 + (float)var62 * (float) Math.PI * 0.5F)) * 0.35F;
               var29[var62] = Mth.cos((double)(var54 + (float)var62 * (float) Math.PI * 0.5F)) * 0.1F;
            }

            var25 = 1.0F;
            var32 = true;
            var40 = true;
            var41 = true;
            break;
         case COFFEE:
            var16 = Mth.sin((double)(var12 * 0.06F)) * 0.004F;
            var19 = 0.03F;
            var30[0] = 0.05F;
            var30[1] = 0.95F;
            var31[1] = -0.75F;
            var25 = 0.85F;
            var27 = 0.006F;
            var42 = true;
            break;
         case ROBOT:
            float var44 = var13 * 0.35F;
            float var45 = 0.5F + 0.5F * Mth.sin((double)(var44 * 2.0F));
            var23 = 1.0F + var45 * 0.02F;
            var24 = 1.0F - var45 * 0.01F;
            var21 = Mth.sin((double)var44) * 0.3F;
            var30[0] = var30[1] = 1.25F;
            var31[0] = var31[1] = -1.35F;
            var28[0] = var28[3] = Mth.sin((double)(var44 * 2.0F)) * 0.1F;
            var28[1] = var28[2] = -Mth.sin((double)(var44 * 2.0F)) * 0.1F;
            var25 = 1.0F;
            var33 = true;
            var43 = true;
      }

      boolean var61 = var1 == ClawdPetController.AnimationState.WALK
         || var1 == ClawdPetController.AnimationState.RUN
         || var1 == ClawdPetController.AnimationState.JUMP
         || var1 == ClawdPetController.AnimationState.FALL
         || var1 == ClawdPetController.AnimationState.DANCE
         || var1 == ClawdPetController.AnimationState.ASLEEP
         || var1 == ClawdPetController.AnimationState.COFFEE
         || var1 == ClawdPetController.AnimationState.ROBOT;
      if (!var61 && var0.фЧ && var14 > 0.02F) {
         float var64 = 0.55F * Math.min(1.0F, var14 / 0.12F);
         var28[0] = Mth.sin((double)var15) * var64;
         var28[1] = Mth.sin((double)(var15 + (float) Math.PI)) * var64;
         var28[2] = Mth.sin((double)(var15 + (float) Math.PI)) * var64;
         var28[3] = Mth.sin((double)var15) * var64;
      }

      ArrayList var65 = new ArrayList(64);
      Matrix4f var46 = new Matrix4f()
         .translation((float)(var6 + (double)var17), (float)(var8 + (double)var16), (float)(var10 + (double)var18))
         .rotateY((float)Math.toRadians((double)(-var2)) + var22);
      Matrix4f var47 = new Matrix4f(var46)
         .translate(0.0F, 0.48000002F, 0.0F)
         .rotateX(var19)
         .rotateY(var21)
         .rotateZ(var20)
         .translate(0.0F, -0.48000002F, 0.0F)
         .translate(0.0F, 0.24F, 0.0F)
         .scale(var24, var23, 1.0F + (1.0F - var24) * 0.5F)
         .translate(0.0F, -0.24F, 0.0F);
      method_36(var65, var47, -0.3F, 0.24F, -0.215F, 0.3F, 0.72F, 0.215F, -2263205);
      Matrix4f[] var48 = new Matrix4f[2];

      for (int var49 = 0; var49 < 2; var49++) {
         float var50 = var49 == 0 ? -1.0F : 1.0F;
         Matrix4f var51 = new Matrix4f(var47)
            .translate(var50 * 0.3F, 0.515F, 0.0F)
            .rotateZ(var50 * var30[var49])
            .rotateX(var31[var49])
            .translate(-var50 * 0.3F, -0.515F, 0.0F);
         var48[var49] = var51;
         float var52 = Math.min(var50 * 0.3F, var50 * 0.445F);
         float var53 = Math.max(var50 * 0.3F, var50 * 0.445F);
         method_36(var65, var51, var52, 0.325F, -0.085F, var53, 0.515F, 0.085F, -2263205);
      }

      for (int var66 = 0; var66 < 4; var66++) {
         float var68 = ЕШ[var66];
         float var69 = ЕР[var66];
         Matrix4f var70 = new Matrix4f(var46).translate(var68, 0.24F, var69).rotateX(var28[var66]).rotateZ(var29[var66]).translate(-var68, -0.24F, -var69);
         method_36(var65, var70, var68 - 0.041F, 0.0F, var69 - 0.05F, var68 + 0.041F, 0.24F, var69 + 0.05F, -2263205);
      }

      method_36(var65, var47, var25, var26, var27, var32, var33);
      if (var40) {
         method_36(var65, var47);
      }

      if (var38) {
         method_39(var65, var48[1]);
      }

      if (var42) {
         method_36(var65, var48[1], var12);
      }

      if (var43) {
         Ф(var65, var47);
      }

      if (var0.фЧ) {
         float var67 = var1 == ClawdPetController.AnimationState.ASLEEP ? 0.88F : 1.0F;
         var65.add(
            new ClawdPetGeometry.Quad(
               new Vec3(var6, var8 + 0.015, var10),
               new Vec3(1.0, 0.0, 0.0),
               new Vec3(0.0, 0.0, 1.0),
               (double)(0.3F * var67),
               (double)(0.22F * var67),
               1711276032
            )
         );
      }

      if (var34) {
         method_36(var65, var6, var8, var10, var12, var5);
      }

      if (var35) {
         method_39(var65, var6, var8, var10, var12, var5);
      }

      if (var36) {
         Ф(var65, var6, var8, var10, var12, var5);
      }

      if (var39) {
         е(var65, var6, var8, var10, var12, var5);
      }

      if (var41) {
         Ш(var65, var6, var8, var10, var12, var5);
      }

      if (var37) {
         method_36(var65, var6, var8, var10, var13);
      }

      return var65;
   }

   private ClawdPetGeometry() {
   }

   private static void method_36(
      List<ClawdPetGeometry.Quad> var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8
   ) {
      Vector3f var9 = method_36(var1, var2, var3, var4);
      Vector3f var10 = method_36(var1, var5, var3, var4);
      Vector3f var11 = method_36(var1, var5, var6, var4);
      Vector3f var12 = method_36(var1, var2, var6, var4);
      Vector3f var13 = method_36(var1, var2, var3, var7);
      Vector3f var14 = method_36(var1, var5, var3, var7);
      Vector3f var15 = method_36(var1, var5, var6, var7);
      Vector3f var16 = method_36(var1, var2, var6, var7);
      method_36(var0, var9, var10, var11, var12, ш(var8, 0.76F));
      method_36(var0, var13, var14, var15, var16, ш(var8, 1.0F));
      method_36(var0, var12, var11, var15, var16, ш(var8, 1.12F));
      method_36(var0, var9, var10, var14, var13, ш(var8, 0.6F));
      method_36(var0, var9, var13, var16, var12, ш(var8, 0.86F));
      method_36(var0, var10, var11, var15, var14, ш(var8, 0.86F));
   }

   private static void method_36(List<ClawdPetGeometry.Quad> var0, Vector3f var1, Vector3f var2, Vector3f var3, Vector3f var4, int var5) {
      Vector3f var6 = new Vector3f(var1).add(var2).add(var3).add(var4).mul(0.25F);
      Vector3f var7 = new Vector3f(var2).sub(var1);
      Vector3f var8 = new Vector3f(var4).sub(var1);
      float var9 = var7.length() * 0.5F;
      float var10 = var8.length() * 0.5F;
      if (!(var9 < 1.0E-5F) && !(var10 < 1.0E-5F)) {
         var7.normalize();
         var8.normalize();
         var0.add(
            new ClawdPetGeometry.Quad(
               new Vec3((double)var6.x, (double)var6.y, (double)var6.z),
               new Vec3((double)var7.x, (double)var7.y, (double)var7.z),
               new Vec3((double)var8.x, (double)var8.y, (double)var8.z),
               (double)var9,
               (double)var10,
               var5
            )
         );
      }
   }

   private static void method_36(List<ClawdPetGeometry.Quad> var0, Matrix4f var1, float var2, float var3, float var4, int var5) {
      method_39(var0, var1, var2, var3 + var4 * 0.9F, 0.0F, var4, var4 * 0.28F, 0.0F, var5);
      method_39(var0, var1, var2, var3, 0.0F, var4 * 1.15F, var4 * 0.28F, 0.75F, var5);
      method_39(var0, var1, var2, var3 - var4 * 0.9F, 0.0F, var4, var4 * 0.28F, 0.0F, var5);
   }

   private static void Ш(List<ClawdPetGeometry.Quad> var0, double var1, double var3, double var5, float var7, float var8) {
      for (int var9 = 0; var9 < 2; var9++) {
         float var10 = var9 == 0 ? -1.0F : 1.0F;
         float var11 = 0.95F + Mth.sin((double)(var7 * 0.35F + (float)var9 * (float) Math.PI)) * 0.04F;
         Matrix4f var12 = method_36(var1, var3, var5, var8);
         float var13 = var10 * (0.38F + Mth.sin((double)(var7 * 0.2F + (float)var9)) * 0.03F);
         method_39(var0, var12, var13, var11, 0.0F, 0.008F, 0.045F, 0.0F, -8608560);
         method_39(var0, var12, var13 - 0.016F, var11 - 0.038F, 0.0F, 0.02F, 0.014F, -0.3F, -8608560);
         method_39(var0, var12, var13 + 0.014F, var11 + 0.04F, 0.0F, 0.018F, 0.01F, -0.6F, -8608560);
      }
   }

   private static void method_36(List<ClawdPetGeometry.Quad> var0, Matrix4f var1) {
      method_36(var0, var1, -0.24F, 0.72F, -0.02F, 0.24F, 0.75F, 0.02F, -11849862);

      for (int var2 = 0; var2 < 2; var2++) {
         float var3 = var2 == 0 ? -1.0F : 1.0F;
         float var4 = var3 * 0.3F;
         method_36(var0, var1, Math.min(var4, var4 + var3 * 0.05F), 0.545F, -0.05F, Math.max(var4, var4 + var3 * 0.05F), 0.7F, 0.05F, -9878611);
         method_36(var0, var1, Math.min(var4, var4 + var3 * 0.028F), 0.575F, -0.03F, Math.max(var4, var4 + var3 * 0.028F), 0.67F, 0.03F, -11849862);
      }
   }

   public static void method_36(
      PoseStack var0, VertexConsumer var1, CosmeticAnimationClip var2, float var3, int var4, float var5, float var6, float var7, float var8
   ) {
      ClawdPetController var9 = new ClawdPetController();
      var9.ГЮ = (float)(var9.ГЧ = (int)(var3 * 20.0F));
      var9.Гъ = 0.12F;
      var9.ГЛ = var3 * 6.0F;
      var9.фЧ = true;
      ClawdPetController.AnimationState var10 = ClawdPetController.AnimationState.IDLE;
      CosmeticDefinition var11 = CosmeticCatalog.get(CosmeticCategory.PETS, аЗж);
      if (var11 != null && var2 != null) {
         for (Entry var13 : var11.clips().entrySet()) {
            if (var13.getValue() == var2.getTargetClip()) {
               try {
                  var10 = ClawdPetController.AnimationState.valueOf(((String)var13.getKey()).toUpperCase(Locale.ROOT));
               } catch (IllegalArgumentException var15) {
               }
               break;
            }
         }
      }

      method_36(var0, var1, method_36(var9, var10, 0.0F, var3 * 20.0F % 1.0F, 1.0F, 0.0F), var4, var5, var6, var7, var8);
   }

   private static Matrix4f method_36(double var0, double var2, double var4, float var6) {
      return new Matrix4f().translation((float)var0, (float)var2, (float)var4).rotateY(var6);
   }

   private static void method_39(
      List<ClawdPetGeometry.Quad> var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8
   ) {
      float var9 = Mth.cos((double)var7);
      float var10 = Mth.sin((double)var7);
      Vector3f var11 = new Vector3f(var2, var3, var4);
      Vector3f var12 = new Vector3f(var9, var10, 0.0F).mul(var5);
      Vector3f var13 = new Vector3f(-var10, var9, 0.0F).mul(var6);
      Vector3f var14 = new Vector3f(var11).add(var12).add(var13);
      Vector3f var15 = new Vector3f(var11).sub(var12).add(var13);
      Vector3f var16 = new Vector3f(var11).sub(var12).sub(var13);
      Vector3f var17 = new Vector3f(var11).add(var12).sub(var13);
      method_36(var0, var1.transformPosition(var14), var1.transformPosition(var15), var1.transformPosition(var16), var1.transformPosition(var17), var8);
   }

   private static void е(List<ClawdPetGeometry.Quad> var0, double var1, double var3, double var5, float var7, float var8) {
      Matrix4f var9 = method_36(var1, var3 + 0.96, var5, var8);
      method_39(var0, var9, 0.0F, 0.0F, 0.0F, 0.135F, 0.055F, 0.0F, -15329770);
      method_39(var0, var9, 0.0F, 0.0F, 0.004F, 0.12F, 0.042F, 0.0F, -523);

      for (int var10 = 0; var10 < 3; var10++) {
         float var11 = 0.7F + 0.3F * Mth.sin((double)(var7 * 0.35F + (float)var10 * 1.3F));
         method_39(var0, var9, (float)(var10 - 1) * 0.055F, -0.002F, 0.008F, 0.011F * var11, 0.011F * var11, 0.0F, -2260127);
      }
   }

   private static void method_39(List<ClawdPetGeometry.Quad> var0, Matrix4f var1) {
      Matrix4f var2 = new Matrix4f(var1).translate(0.435F, 0.36F, 0.0F).rotateX(-0.35F).rotateZ(0.25F);
      method_36(var0, var2, -0.016F, -0.11F, -0.016F, 0.016F, 0.11F, 0.016F, -14276564);
      method_36(var0, var2, -0.062F, 0.075F, -0.02F, 0.062F, 0.135F, 0.02F, -12828859);
      method_36(var0, var2, -0.03F, 0.035F, -0.014F, 0.03F, 0.085F, 0.014F, -14276564);
   }

   private static Vector3f method_36(Matrix4f var0, float var1, float var2, float var3) {
      return var0.transformPosition(new Vector3f(var1, var2, var3));
   }

   private static void method_36(List<ClawdPetGeometry.Quad> var0, double var1, double var3, double var5, float var7, float var8) {
      Matrix4f var9 = method_36(var1, var3 + 0.92, var5, var8);

      for (int var10 = 0; var10 < 3; var10++) {
         float var11 = Mth.sin((double)(var7 * 0.22F + (float)var10 * 0.9F)) * 0.02F;
         method_39(var0, var9, (float)(var10 - 1) * 0.075F, var11, 0.0F, 0.018F, 0.018F, 0.0F, -2263205);
      }
   }

   private static float К(float var0, float var1) {
      float var2 = var0 % var1;
      if (var2 < 2.0F) {
         return 1.0F - var2 * 0.5F;
      } else {
         return var2 < 4.0F ? (var2 - 2.0F) * 0.5F : 1.0F;
      }
   }

   static void method_36(PoseStack var0, VertexConsumer var1, List<ClawdPetGeometry.Quad> var2, int var3, float var4, float var5, float var6, float var7) {
      Pose var8 = var0.last();

      for (ClawdPetGeometry.Quad var10 : var2) {
         Vec3 var11 = var10.axis().scale(var10.halfLength());
         Vec3 var12 = var10.normal().scale(var10.halfWidth());
         Vec3[] var13 = new Vec3[]{
            var10.center().add(var11).add(var12),
            var10.center().subtract(var11).add(var12),
            var10.center().subtract(var11).subtract(var12),
            var10.center().add(var11).subtract(var12)
         };
         Vector3f var14 = new Vector3f((float)var10.axis().x, (float)var10.axis().y, (float)var10.axis().z)
            .cross((float)var10.normal().x, (float)var10.normal().y, (float)var10.normal().z)
            .normalize();
         var8.normal().transform(var14);
         int var15 = var10.color();

         for (Vec3 var19 : var13) {
            var1.addVertex(var8.pose(), (float)var19.x, (float)var19.y, (float)var19.z)
               .setColor(
                  (float)(var15 >> 16 & 0xFF) / 255.0F * var4,
                  (float)(var15 >> 8 & 0xFF) / 255.0F * var5,
                  (float)(var15 & 0xFF) / 255.0F * var6,
                  (float)(var15 >>> 24) / 255.0F * var7
               )
               .setUv(0.5F, 0.5F)
               .setOverlay(OverlayTexture.NO_OVERLAY)
               .setLight(var3)
               .setNormal(var14.x, var14.y, var14.z);
         }
      }
   }

   private static void method_36(List<ClawdPetGeometry.Quad> var0, Matrix4f var1, float var2) {
      Matrix4f var3 = new Matrix4f(var1).translate(0.465F, 0.4F, 0.0F);
      method_36(var0, var3, -0.045F, -0.055F, -0.045F, 0.045F, 0.055F, 0.045F, -523);
      method_36(var0, var3, -0.052F, 0.02F, -0.02F, 0.052F, 0.062F, 0.02F, -4636106);

      for (int var4 = 0; var4 < 3; var4++) {
         float var5 = (var2 * 0.012F + (float)var4 * 0.31F) % 1.0F;
         float var6 = Mth.sin((double)(var2 * 0.08F + (float)var4 * 2.1F)) * 0.014F;
         float var7 = 0.07F + var5 * 0.16F;
         method_36(var0, var3, var6 - 0.008F, var7, -0.008F, var6 + 0.008F, var7 + 0.016F, 0.008F, -1711276033);
      }
   }

   private static void method_36(List<ClawdPetGeometry.Quad> var0, double var1, double var3, double var5, float var7) {
      int[] var8 = new int[]{-8608560, -3640430, -2260127, -523, -9878611};

      for (int var9 = 0; var9 < 18; var9++) {
         float var10 = (var7 * 0.03F + (float)var9 * 0.217F) % 1.0F;
         float var11 = (float)var9 * 2.399F + var7 * 0.05F;
         float var12 = 0.3F + (float)(var9 % 4) * 0.07F;
         float var13 = Mth.cos((double)var11) * var12;
         float var14 = Mth.sin((double)var11) * var12 * 0.7F;
         float var15 = 1.15F - var10 * 0.85F + Mth.sin((double)(var7 * 0.2F + (float)var9)) * 0.02F;
         Matrix4f var16 = new Matrix4f()
            .translation((float)(var1 + (double)var13), (float)(var3 + (double)var15), (float)(var5 + (double)var14))
            .rotateY(var11 * 2.0F)
            .rotateX(var7 * 0.15F + (float)var9);
         method_36(var0, var16, -0.014F, -0.014F, -0.014F, 0.014F, 0.014F, 0.014F, var8[var9 % var8.length]);
      }
   }

   private static void method_36(List<ClawdPetGeometry.Quad> var0, Matrix4f var1, float var2, float var3, float var4, boolean var5, boolean var6) {
      for (int var7 = 0; var7 < 2; var7++) {
         float var8 = (var7 == 0 ? -0.19F : 0.19F) + var3;
         float var9 = 0.59F + var4;
         if (var5) {
            method_39(var0, var1, var8 - 0.02F, var9 - 0.004F, 0.21700001F, 0.027F, 0.0085F, 0.55F, -16119286);
            method_39(var0, var1, var8 + 0.02F, var9 - 0.004F, 0.21700001F, 0.027F, 0.0085F, -0.55F, -16119286);
         } else if (var2 <= 0.08F) {
            method_39(var0, var1, var8, var9 - 0.02F, 0.21700001F, 0.039F, 0.008F, 0.0F, -16119286);
         } else {
            float var10 = 0.044F * Math.min(var2, 1.0F) * (var6 ? 1.15F : 1.0F);
            method_39(var0, var1, var8, var9, 0.21700001F, 0.039F, var10, 0.0F, -16119286);
         }
      }
   }

   private static void Ф(List<ClawdPetGeometry.Quad> var0, double var1, double var3, double var5, float var7, float var8) {
      Matrix4f var9 = method_36(var1, var3 + 0.92 + (double)(Math.abs(Mth.sin((double)(var7 * 0.35F))) * 0.02F), var5, var8);
      method_39(var0, var9, 0.0F, 0.045F, 0.0F, 0.014F, 0.055F, 0.0F, -4636106);
      method_39(var0, var9, 0.0F, -0.045F, 0.0F, 0.014F, 0.014F, 0.0F, -4636106);
   }

   static record Quad(Vec3 center, Vec3 axis, Vec3 normal, double halfLength, double halfWidth, int color) {
   }
}
