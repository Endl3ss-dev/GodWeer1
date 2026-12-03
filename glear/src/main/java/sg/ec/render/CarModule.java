package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.Map;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.Camera;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import sg.mx.RenderPipelinesAccessor;
import sg.mx.RenderTypeAccessor;

public final class CarModule extends Module {
   private static CarModule field_41d__CarModule_axx9iv;
   private static final String MODULE_NAME = new String("Car");
   private static final int хв = -16184563;
   private static final int хж = 0;
   private static final int хщ = 0;
   private static final int х7 = 0;
   private static final int хl = 0;
   private static final String MODULE_DESCRIPTION = new String("Локальный транспорт перед игроком");
   private static final String Нй8 = new String("Только визуально");
   private static CarModule.MeshData field_417__CarModule_C_59fxdYCZqHUzk17J_1axsrb8;
   private static CarModule.MeshData field_41d__CarModule_C_59fxdYCZqHUzk17J_1axsrb8;
   private static CarModule.MeshData Щ;
   private static CarModule.MeshData а;
   private static CarModule.MeshData с;
   private static CarModule.MeshData х;
   private final BooleanSetting visualOnlySetting = new BooleanSetting(Нй8, true);
   private final BooleanSetting handsOnSteeringWheelSetting;
   private float хб;
   private float хС;
   private float хд;
   private float хИ;
   private float х9;
   private float хк;
   private float х3;
   private boolean ЩЫ;
   private boolean Щ诶;
   private Object O;
   private Vec3 field_36;
   private Vec3 field_38;
   private Vec3 ю;
   private float х衣;
   private float хХ;
   private float х1;
   private float хн;
   private boolean ЩБ;
   private boolean Щ西;
   private boolean ЩК;
   private float х_;
   private float х0;
   private float ху;
   private double Нв;
   private double Нж;
   private int хо;
   private CarStuntAudio stuntAudio;
   private Object Т;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<PacketSendEvent> packetSendEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<PlayerMoveEvent> playerMoveEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static CarModule.MeshData 必;
   private static final float Нйж = -80.0F;
   private static final float Нйщ = 80.0F;
   private static final float Нй7 = -0.85F;
   private static final float Нйl = 0.2F;
   private static final float Нйо = -0.2F;
   private static final float НйЪ = 12.0F;
   private static final float Нйй = -12.0F;
   private static final float НйЯ = 1.18F;
   private static final float НйЦ = -0.28F;
   private static final double Нй4 = 0.75;
   private static final float Нйя = 180.0F;
   private static final float Нй5 = 0.75F;
   private static final float Нйэ = -0.75F;
   private static final String Нйю = new String("3D руки на руле");
   private static final String Ньи = new String("dimasik");
   private static final String Нье = new String("pipeline/car");
   private static final String НьМ = new String("dimasik_car");
   private static final double Нйм = 6.0;
   private static final double Нйь = -0.58;
   private static final double Нйи = -0.05;
   private static final double Нйе = -1.12;
   private static final double НйМ = 0.58;
   private static final double Нйч = 1.38;
   private static final double Нйп = 1.12;
   private static final double НйЫ = 0.85;
   private static final float Нй诶 = 30.0F;
   private static final float НйБ = 0.2F;
   private static final float Нй西 = 0.35F;
   private static final float НйК = 0.55F;
   private static final float Нй弟 = 0.01F;
   private static final double НйО = 0.05;
   private static final double НйВ = 18.0;
   private static final double НйЬ = 13.0;
   private static final double НйУ = 2.0;
   private static final double Нйб = 4.5;
   private static final double НйС = 6.0;
   private static final double Нйд = 1.4;
   private static final double НйИ = 18.0;
   private static final double Нй9 = 13.0;
   private static final double Нйк = 1.8;
   private static final double Нй3 = 0.01;
   private static final double Нй衣 = 20.0;
   private static final double НйХ = 0.35;
   private static final double Нй1 = 1.6;
   private static final double Нйн = -30.0;
   private static final double Нй_ = 20.0;
   private static final double Нй0 = 0.72;
   private static final double Нйу = -0.72;
   private static final double НйI = 1.44;
   private static final double Нйы = 2.5;
   private static final double Нйш = -5.0;
   private static final double Нйц = 5.0;
   private static final float НЯЕ = 0.3F;
   private static final float НЯЗ = 13.0F;
   private static final float НЯН = 14.0F;
   private static final float НЯЩ = 0.25F;
   private static final double НЯа = 0.09;
   private static final double НЯс = 0.012;
   private static final float НЯх = -0.025F;
   private static final float НЯ必 = 0.45F;
   private static final double НЯП = 0.1;
   private static final double НЯф = 0.07;
   private static final float НЯл = 0.004F;
   private static final double НЯД = 0.5;
   private static final double НЯШ = 0.84;
   private static final double НЯР = -0.91;
   private static final double НЯз = 0.035;
   private static final double НЯр = 0.018;
   private static final double НЯГ = 0.035;
   private static final double НЯт = 0.01;
   private static final double НЯА = 1.0E-4;
   private static final double НЯг = 1.1;
   private static final double НЯЖ = -1.5;
   private static final double НЯЭ = -0.13;
   private static final double НЯЙ = 1.0E-6;
   private static final double НЯФ = -0.68;
   private static final double НЯЮ = 0.68;
   private static final double НЯъ = 0.38;
   private static final double НЯЛ = 0.04;
   private static final double НЯO = 0.38;
   private static final double НЯТ = 0.38;
   private static final double НЯЧ = 1.28;
   private static final double НЯв = 0.38;
   private static final double НЯж = 1.18F;
   private static final double НЯщ = -0.28F;
   private static final double НЯ7 = -0.75;
   private static final double НЯl = 6.0;
   private static final double НЯо = 0.04;
   private static final double НЯЪ = 3.0;
   private static final double НЯй = 4096.0;
   private static final float НЯЯ = 0.38F;
   private static final float НЯЦ = -0.72F;
   private static final float НЯ4 = -0.38F;
   private static final float НЯя = 0.72F;
   private static final double НЯ5 = 625.0;
   private static final float НЯэ = 1.21F;
   private static final float НЯ2 = 0.49F;
   private static final float НЯ6 = 28.0F;
   private static final float НЯ8 = -1.21F;
   private static final float НЯю = -0.49F;
   private static final float НЯм = -0.72F;
   private static final float НЯь = 0.72F;
   private static final float НЯи = 0.38F;
   private static final float НЯе = 28.0F;
   private static final float НЯМ = -0.38F;
   private static final float НЯч = 0.94F;
   private static final float НЯп = 0.38F;
   private static final float НЯЫ = 1.21F;
   private static final float НЯ诶 = 0.49F;
   private static final float НЯБ = 0.045F;
   private static final int НЯ西 = -4077620;
   private static final float НЯК = -0.42F;
   private static final float НЯ弟 = 1.24F;
   private static final float НЯО = 0.5F;
   private static final float НЯВ = 0.42F;
   private static final float НЯЬ = 1.24F;
   private static final float НЯУ = 0.5F;
   private static final float НЯб = 0.027F;
   private static final int НЯС = -4077620;
   private static final float НЯд = -0.18F;
   private static final float НЯИ = 1.22F;
   private static final float НЯ9 = 0.5F;
   private static final float НЯк = -0.38F;
   private static final float НЯ3 = 1.18F;
   private static final float НЯ衣 = 0.58F;
   private static final float НЯХ = 0.012F;
   private static final int НЯ1 = -16184563;
   private static final float НЯн = 0.18F;
   private static final float НЯ_ = 1.22F;
   private static final float НЯ0 = 0.5F;
   private static final float НЯу = 0.38F;
   private static final float НЯI = 1.18F;
   private static final float НЯы = 0.58F;
   private static final float НЯш = 0.012F;
   private static final int НЯц = -16184563;
   private static final float НЦЕ = -0.34F;
   private static final float НЦЗ = 1.23F;
   private static final float НЦН = 0.5F;
   private static final float НЦЩ = -0.47F;
   private static final float НЦа = 1.2F;
   private static final float НЦс = 0.58F;
   private static final float НЦх = 0.01F;
   private static final int НЦ必 = -4077620;
   private static final float НЦП = 0.34F;
   private static final float НЦф = 1.23F;
   private static final float НЦл = 0.5F;
   private static final float НЦД = 0.47F;
   private static final float НЦШ = 1.2F;
   private static final float НЦР = 0.58F;
   private static final float НЦз = 0.01F;
   private static final int НЦр = -4077620;
   private static final float НЦГ = -0.43F;
   private static final float НЦт = 1.24F;
   private static final float НЦА = 0.5F;
   private static final float НЦг = 0.13F;
   private static final float НЦЖ = 0.034F;
   private static final int НЦЭ = -16184563;
   private static final float НЦЙ = 0.43F;
   private static final float НЦФ = 1.24F;
   private static final float НЦЮ = 0.5F;
   private static final float НЦъ = 0.13F;
   private static final float НЦЛ = 0.034F;
   private static final int НЦO = -16184563;
   private static final float НЦТ = 1.12F;
   private static final float НЦЧ = 0.57F;
   private static final float НЦв = 0.12F;
   private static final float НЦж = 0.1F;
   private static final float НЦщ = 0.055F;
   private static final int НЦ7 = -1641006;
   private static final float НЦl = 1.15F;
   private static final float НЦо = 0.52F;
   private static final float НЦЪ = 0.35F;
   private static final float НЦй = 0.27F;
   private static final float НЦЯ = 0.055F;
   private static final int НЦЦ = -2337234;
   private static final float НЦ4 = 1.15F;
   private static final float НЦя = 0.555F;
   private static final float НЦ5 = 0.23F;
   private static final float НЦэ = 0.16F;
   private static final float НЦ2 = 0.025F;
   private static final int НЦ6 = -723724;
   private static final float НЦ8 = -0.15F;
   private static final float НЦю = 1.2F;
   private static final float НЦм = 0.48F;
   private static final float НЦь = 0.07F;
   private static final float НЦи = 0.06F;
   private static final float НЦе = 0.1F;
   private static final int НЦМ = -3399648;
   private static final float НЦч = 0.72F;
   private static final float НЦп = -0.72F;
   private static final float НЦЫ = 0.43F;
   private static final float НЦ诶 = -0.62F;
   private static final float НЦБ = 0.68F;
   private static final float НЦ西 = -0.08F;
   private static final float НЦК = 0.045F;
   private static final int НЦ弟 = -8048097;
   private static final float НЦО = 0.68F;
   private static final float НЦВ = -0.08F;
   private static final float НЦЬ = -0.34F;
   private static final float НЦУ = 0.045F;
   private static final int НЦб = -2337234;
   private static final float НЦС = -0.34F;
   private static final float НЦд = 0.95F;
   private static final float НЦИ = 0.34F;
   private static final float НЦ9 = 0.045F;
   private static final int НЦк = -2337234;
   private static final float НЦ3 = 0.95F;
   private static final float НЦ衣 = 0.34F;
   private static final float НЦХ = 0.68F;
   private static final float НЦ1 = -0.08F;
   private static final float НЦн = 0.045F;
   private static final int НЦ_ = -8048097;
   private static final float НЦ0 = -0.13F;
   private static final float НЦу = 0.69F;
   private static final float НЦI = -0.08F;
   private static final float НЦы = -0.13F;
   private static final float НЦш = 0.98F;
   private static final float НЦц = -0.32F;
   private static final float Н4Е = 0.027F;
   private static final int Н4З = -2337234;
   private static final float Н4Н = 0.13F;
   private static final float Н4Щ = 0.69F;
   private static final float Н4а = -0.08F;
   private static final float Н4с = 0.13F;
   private static final float Н4х = 0.98F;
   private static final float Н4必 = -0.32F;
   private static final float Н4П = 0.027F;
   private static final int Н4ф = -2337234;
   private static final float Н4л = -0.1F;
   private static final float Н4Д = 0.1F;
   private static final float Н4Ш = 0.4F;
   private static final float Н4Р = -0.66F;
   private static final float Н4з = 0.72F;
   private static final float Н4р = -0.12F;
   private static final float Н4Г = 0.027F;
   private static final int Н4т = -4077620;
   private static final float Н4А = 0.4F;
   private static final float Н4г = 0.68F;
   private static final float Н4Ж = 1.17F;
   private static final float Н4Э = 0.49F;
   private static final float Н4Й = 0.033F;
   private static final int Н4Ф = -2337234;
   private static final float Н4Ю = 0.68F;
   private static final float Н4ъ = -0.08F;
   private static final float Н4Л = 0.96F;
   private static final float Н4O = 0.34F;
   private static final float Н4Т = 0.025F;
   private static final int Н4Ч = -2337234;
   private static final float Н4в = -0.12F;
   private static final float Н4ж = 0.7F;
   private static final float Н4щ = -0.3F;
   private static final float Н47 = -0.12F;
   private static final float Н4l = -0.18F;
   private static final float Н4о = 0.043F;
   private static final int Н4Ъ = -4077620;
   private static final float Н4й = -0.12F;
   private static final float Н4Я = 0.73F;
   private static final float Н4Ц = 0.042F;
   private static final float Н44 = -0.29F;
   private static final float Н4я = 0.017F;
   private static final float Н45 = 0.066F;
   private static final float Н4э = 0.01F;
   private static final int Н42 = -2337234;
   private static final float Н46 = 0.155F;
   private static final float Н48 = 0.43F;
   private static final float Н4ю = -0.62F;
   private static final float Н4м = 0.56F;
   private static final float Н4ь = -0.08F;
   private static final float Н4и = 0.155F;
   private static final float Н4е = 0.35F;
   private static final float Н4М = -0.62F;
   private static final float Н4ч = 0.48F;
   private static final float Н4п = -0.08F;
   private static final float Н4Ы = 0.145F;
   private static final float Н4诶 = 0.4F;
   private static final float Н4Б = -0.66F;
   private static final float Н4西 = 0.115F;
   private static final int Н4К = -9604233;
   private static final float Н4弟 = 0.148F;
   private static final float Н4О = 0.4F;
   private static final float Н4В = -0.66F;
   private static final float Н4Ь = 0.115F;
   private static final float Н4У = 0.012F;
   private static final int Н4б = -2762276;
   private static final float Н4С = 0.15F;
   private static final float Н4д = 0.54F;
   private static final float Н4И = -0.08F;
   private static final float Н49 = 0.075F;
   private static final int Н4к = -7703232;
   private static final float Н43 = 0.19F;
   private static final float Н4衣 = 0.49F;
   private static final float Н4Х = -0.37F;
   private static final float Н41 = 0.035F;
   private static final float Н4н = 0.13F;
   private static final float Н4_ = 0.58F;
   private static final int Н40 = -14341844;
   private static final float Н4у = 0.61F;
   private static final float Н4I = -0.02F;
   private static final float Н4ы = 0.25F;
   private static final float Н4ш = 0.2F;
   private static final float Н4ц = 0.21F;
   private static final int НяЕ = -15262944;
   private static final float НяЗ = 0.62F;
   private static final float НяН = -0.03F;
   private static final float НяЩ = 0.45F;
   private static final float Няа = 0.16F;
   private static final int Няс = -14341586;
   private static final float Нях = -0.235F;
   private static final float Ня必 = 0.62F;
   private static final float НяП = -0.03F;
   private static final float Няф = 0.035F;
   private static final float Нял = 0.055F;
   private static final int НяД = -4077620;
   private static final float НяШ = 0.79F;
   private static final float НяР = 0.04F;
   private static final float Няз = 0.22F;
   private static final float Няр = 0.145F;
   private static final int НяГ = -13617605;
   private static final float Нят = 0.715F;
   private static final float НяА = 0.035F;
   private static final float Няг = 0.04F;
   private static final float НяЖ = 0.36F;
   private static final float НяЭ = 0.014F;
   private static final float НяЙ = 0.27F;
   private static final int НяФ = -4077620;
   private static final float НяЮ = 0.895F;
   private static final float Няъ = 0.055F;
   private static final float НяЛ = 0.17F;
   private static final float НяO = 0.065F;
   private static final float НяТ = 0.14F;
   private static final int НяЧ = -12959676;
   private static final float Няв = 0.84F;
   private static final float Няж = 0.027F;
   private static final float Нящ = 0.055F;
   private static final float Ня7 = 0.34F;
   private static final float Няl = 0.01F;
   private static final float Няо = 0.285F;
   private static final int НяЪ = -6643548;
   private static final float Няй = -0.08F;
   private static final float НяЯ = 0.965F;
   private static final float НяЦ = 0.06F;
   private static final float Ня4 = 0.075F;
   private static final float Няя = 0.018F;
   private static final int Ня5 = -1973019;
   private static final float Няэ = -0.08F;
   private static final float Ня2 = 0.06F;
   private static final float Ня6 = -0.19F;
   private static final float Ня8 = 1.04F;
   private static final float Няю = -0.01F;
   private static final float Ням = 0.01F;
   private static final int Няь = -16184563;
   private static final float Няи = 0.22F;
   private static final float Няе = 0.57F;
   private static final float НяМ = -0.05F;
   private static final float Няч = 0.25F;
   private static final float Няп = 0.07F;
   private static final int НяЫ = -16184563;
   private static final float Ня诶 = -0.12F;
   private static final float НяБ = 0.8F;
   private static final float Ня西 = 0.12F;
   private static final float НяК = -0.23F;
   private static final float Ня弟 = 0.8F;
   private static final float НяО = 0.15F;
   private static final float НяВ = 0.045F;
   private static final int НяЬ = -11183265;
   private static final float НяУ = -0.27F;
   private static final float Няб = 0.8F;
   private static final float НяС = 0.15F;
   private static final float Няд = 0.18F;
   private static final float НяИ = 0.075F;
   private static final int Ня9 = -9933198;
   private static final float Няк = -0.27F;
   private static final float Ня3 = 0.735F;
   private static final float Ня衣 = 0.15F;
   private static final float НяХ = 0.1F;
   private static final float Ня1 = 0.055F;
   private static final int Нян = -12433332;
   private static final float Ня_ = -0.27F;
   private static final float Ня0 = 0.69F;
   private static final float Няу = 0.15F;
   private static final float НяI = 0.055F;
   private static final float Няы = 0.065F;
   private static final int Няш = -4677540;
   private static final float Няц = -0.27F;
   private static final float Н5Е = 0.86F;
   private static final float Н5З = 0.15F;
   private static final float Н5Н = -0.34F;
   private static final float Н5Щ = 1.16F;
   private static final float Н5а = 0.44F;
   private static final float Н5с = 0.008F;
   private static final int Н5х = -16184563;
   private static final float Н5必 = -0.4F;
   private static final float Н5П = 0.8F;
   private static final float Н5ф = 0.15F;
   private static final float Н5л = 0.1F;
   private static final float Н5Д = 0.058F;
   private static final int Н5Ш = -16184563;
   private static final float Н5Р = -0.51F;
   private static final float Н5з = 0.8F;
   private static final float Н5р = 0.15F;
   private static final float Н5Г = 0.18F;
   private static final float Н5т = 0.105F;
   private static final float Н5А = 0.06F;
   private static final int Н5г = -3722450;
   private static final float Н5Ж = -0.44F;
   private static final float Н5Э = 0.035F;
   private static final float Н5Й = 0.8F;
   private static final float Н5Ф = 0.15F;
   private static final float Н5Ю = 0.01F;
   private static final float Н5ъ = 0.066F;
   private static final float Н5Л = 0.008F;
   private static final int Н5O = -2270640;
   private static final float Н5Т = -0.34F;
   private static final float Н5Ч = 0.48F;
   private static final float Н5в = -0.04F;
   private static final float Н5ж = 0.34F;
   private static final float Н5щ = 0.48F;
   private static final float Н57 = -0.04F;
   private static final float Н5l = 0.035F;
   private static final int Н5о = -4077620;
   private static final float Н5Ъ = 0.26F;
   private static final float Н5й = 0.75F;
   private static final float Н5Я = -0.02F;
   private static final float Н5Ц = 0.39F;
   private static final float Н54 = 0.82F;
   private static final float Н5я = -0.53F;
   private static final float Н55 = 0.035F;
   private static final int Н5э = -4077620;
   private static final float Н52 = 0.39F;
   private static final float Н56 = 0.82F;
   private static final float Н58 = -0.53F;
   private static final float Н5ю = 0.4F;
   private static final float Н5м = 0.84F;
   private static final float Н5ь = -0.73F;
   private static final float Н5и = 0.055F;
   private static final int Н5е = -8025200;
   private static final float Н5М = 0.4F;
   private static final float Н5ч = 0.84F;
   private static final float Н5п = -0.78F;
   private static final float Н5Ы = 0.28F;
   private static final float Н5诶 = 0.075F;
   private static final int Н5Б = -11183522;
   private static final float Н5西 = 0.4F;
   private static final float Н5К = 0.84F;
   private static final float Н5弟 = -0.91F;
   private static final float Н5О = 0.17F;
   private static final float Н5В = 0.072F;
   private static final int Н5Ь = -7959408;
   private static final float Н5У = -0.18F;
   private static final float Н5б = 0.5F;
   private static final float Н5С = -0.12F;
   private static final float Н5д = -0.34F;
   private static final float Н5И = 0.12F;
   private static final float Н59 = -0.26F;
   private static final float Н5к = 0.022F;
   private static final int Н53 = -4077620;
   private static final float Н5衣 = 0.245F;
   private static final float Н5Х = 0.63F;
   private static final float Н51 = -0.02F;
   private static final float Н5н = 0.35F;
   private static final float Н5_ = 0.86F;
   private static final float Н50 = -0.15F;
   private static final float Н5у = 0.02F;
   private static final int Н5I = -4077620;
   private static final float Н5ы = 0.35F;
   private static final float Н5ш = 0.86F;
   private static final float Н5ц = -0.15F;
   private static final float НэЕ = 0.42F;
   private static final float НэЗ = 0.9F;
   private static final float НэН = -0.25F;
   private static final float НэЩ = 0.02F;
   private static final int Нэа = -4077620;
   private static final float Нэс = 0.46F;
   private static final float Нэх = 0.9F;
   private static final float Нэ必 = -0.25F;
   private static final float НэП = 0.14F;
   private static final float Нэф = 0.025F;
   private static final int Нэл = -16184563;
   private static final float НэД = -0.245F;
   private static final float НэШ = 0.56F;
   private static final float НэР = -0.04F;
   private static final float Нэз = -0.31F;
   private static final float Нэр = 0.48F;
   private static final float НэГ = 0.14F;
   private static final float Нэт = 0.015F;
   private static final int НэА = -4077620;
   private static final float Нэг = -0.35F;
   private static final float НэЖ = 0.48F;
   private static final float НэЭ = 0.14F;
   private static final float НэЙ = 0.1F;
   private static final float НэФ = 0.022F;
   private static final int НэЮ = -16184563;
   private static final float Нэъ = -0.37F;
   private static final float НэЛ = 0.37F;
   private static final float НэO = 0.18F;
   private static final float НэТ = 0.47F;
   private static final float НэЧ = -0.08F;
   private static final float Нэв = 0.47F;
   private static final float Нэж = -0.08F;
   private static final float Нэщ = 0.025F;
   private static final int Нэ7 = -4077620;
   private static final float Нэl = 0.23F;
   private static final float Нэо = 0.045F;
   private static final float НэЪ = 0.495F;
   private static final float Нэй = -0.08F;
   private static final float НэЯ = 0.018F;
   private static final float НэЦ = 0.045F;
   private static final float Нэ4 = 0.06F;
   private static final int Нэя = -4077620;
   private static final float Нэ5 = 0.47F;
   private static final float Нээ = 0.36F;
   private static final float Нэ2 = 0.18F;
   private static final float Нэ6 = -0.02F;
   private static final float Нэ8 = -0.12F;
   private static final float Нэю = 0.99F;
   private static final float Нэм = 1.04F;
   private static final float Нэь = 1.055F;
   private static final float Нэи = 1.01F;
   private static final float Нэе = 0.97F;
   private static final float НэМ = 0.13F;
   private static final float Нэч = 0.23F;
   private static final float Нэп = 0.275F;
   private static final float НэЫ = 0.235F;
   private static final float Нэ诶 = 0.16F;
   private static final float НэБ = 0.07F;
   private static final float Нэ西 = 0.12F;
   private static final float НэК = 0.145F;
   private static final float Нэ弟 = 0.12F;
   private static final float НэО = 0.08F;
   private static final int НэВ = -2337234;
   private static final float НэЬ = 0.35F;
   private static final float НэУ = 0.15F;
   private static final float Нэб = -0.08F;
   private static final float НэС = 0.91F;
   private static final float Нэд = 0.9F;
   private static final float НэИ = 0.91F;
   private static final float Нэ9 = 0.19F;
   private static final float Нэк = 0.22F;
   private static final float Нэ3 = 0.14F;
   private static final float Нэ衣 = 0.06F;
   private static final float НэХ = 0.08F;
   private static final float Нэ1 = 0.055F;
   private static final int Нэн = -8048097;
   private static final float Нэ_ = 1.125F;
   private static final float Нэ0 = 0.17F;
   private static final float Нэу = 0.06F;
   private static final float НэI = 0.075F;
   private static final int Нэы = -14276051;
   private static final float Нэш = 1.16F;
   private static final float Нэц = 0.17F;
   private static final float Н2Е = 0.025F;
   private static final float Н2З = 0.058F;
   private static final int Н2Н = -4077620;
   private static final float Н2Щ = -0.19F;
   private static final float Н2а = 0.9F;
   private static final float Н2с = 0.18F;
   private static final float Н2х = -0.27F;
   private static final float Н2必 = 0.82F;
   private static final float Н2П = 0.15F;
   private static final float Н2ф = 0.009F;
   private static final int Н2л = -997832;
   private static final float Н2Д = 0.08F;
   private static final float Н2Ш = -0.08F;
   private static final float Н2Р = -0.34F;
   private static final float Н2з = -0.58F;
   private static final float Н2р = 1.075F;
   private static final float Н2Г = 1.095F;
   private static final float Н2т = 1.11F;
   private static final float Н2А = 1.105F;
   private static final float Н2г = 0.14F;
   private static final float Н2Ж = 0.205F;
   private static final float Н2Э = 0.235F;
   private static final float Н2Й = 0.19F;
   private static final float Н2Ф = 0.045F;
   private static final float Н2Ю = 0.065F;
   private static final float Н2ъ = 0.075F;
   private static final float Н2Л = 0.055F;
   private static final int Н2O = -16184563;
   private static final float Н2Т = -0.02F;
   private static final float Н2Ч = -0.28F;
   private static final float Н2в = -0.52F;
   private static final float Н2ж = 1.14F;
   private static final float Н2щ = 1.175F;
   private static final float Н27 = 1.155F;
   private static final float Н2l = 0.13F;
   private static final float Н2о = 0.2F;
   private static final float Н2Ъ = 0.16F;
   private static final float Н2й = 0.012F;
   private static final float Н2Я = 0.015F;
   private static final float Н2Ц = 0.012F;
   private static final int Н24 = -13617864;
   private static final float Н2я = 1.143F;
   private static final float Н25 = -0.46F;
   private static final float Н2э = 0.09F;
   private static final float Н22 = 0.35F;
   private static final float Н26 = 0.008F;
   private static final float Н28 = 0.012F;
   private static final int Н2ю = -11380902;
   private static final float Н2м = -0.42F;
   private static final float Н2ь = -0.62F;
   private static final float Н2и = -0.82F;
   private static final float Н2е = 0.99F;
   private static final float Н2М = 0.94F;
   private static final float Н2ч = 0.89F;
   private static final float Н2п = 0.21F;
   private static final float Н2Ы = 0.18F;
   private static final float Н2诶 = 0.07F;
   private static final float Н2Б = 0.09F;
   private static final float Н2西 = 0.075F;
   private static final float Н2К = 0.025F;
   private static final int Н2弟 = -8048097;
   private static final float Н2О = 1.04F;
   private static final float Н2В = 0.82F;
   private static final float Н2Ь = 0.76F;
   private static final float Н2У = 0.91F;
   private static final float Н2б = -0.04F;
   private static final float Н2С = -0.42F;
   private static final float Н2д = -0.62F;
   private static final float Н2И = -0.28F;
   private static final float Н29 = 0.13F;
   private static final float Н2к = -0.278F;
   private static final float Н23 = -0.225F;
   private static final int Н2衣 = -2337234;
   private static final float Н2Х = 0.225F;
   private static final float Н21 = 0.278F;
   private static final int Н2н = -2337234;
   private static final float Н2_ = 1.08F;
   private static final float Н20 = 1.02F;
   private static final float Н2у = 0.84F;
   private static final float Н2I = 0.78F;
   private static final float Н2ы = 0.96F;
   private static final float Н2ш = 0.37F;
   private static final float Н2ц = 0.08F;
   private static final float Н6Е = -0.09F;
   private static final float Н6З = 0.18F;
   private static final float Н6Н = 0.48F;
   private static final float Н6Щ = -0.296F;
   private static final float Н6а = -0.258F;
   private static final int Н6с = -921103;
   private static final float Н6х = 0.258F;
   private static final float Н6必 = 0.296F;
   private static final int Н6П = -921103;
   private static final float Н6ф = -0.277F;
   private static final float Н6л = 0.277F;
   private static final float Н6Д = 0.99F;
   private static final float Н6Ш = 0.08F;
   private static final float Н6Р = 0.012F;
   private static final float Н6з = 0.035F;
   private static final float Н6р = 0.24F;
   private static final int Н6Г = -16184563;
   private static final float Н6т = 0.93F;
   private static final float Н6А = 0.08F;
   private static final float Н6г = 0.012F;
   private static final float Н6Ж = 0.028F;
   private static final float Н6Э = 0.19F;
   private static final int Н6Й = -8048097;
   private static final float Н6Ф = 0.34F;
   private static final float Н6Ю = 0.55F;
   private static final float Н6ъ = 0.78F;
   private static final float Н6Л = 0.79F;
   private static final float Н6O = 0.77F;
   private static final float Н6Т = 0.75F;
   private static final float Н6Ч = 0.25F;
   private static final float Н6в = 0.2F;
   private static final float Н6ж = 0.06F;
   private static final float Н6щ = 0.055F;
   private static final float Н67 = 0.045F;
   private static final float Н6l = 0.018F;
   private static final int Н6о = -2337234;
   private static final float Н6Ъ = -0.52F;
   private static final float Н6й = -0.72F;
   private static final float Н6Я = -0.91F;
   private static final float Н6Ц = 0.78F;
   private static final float Н64 = 0.75F;
   private static final float Н6я = 0.7F;
   private static final float Н65 = 0.21F;
   private static final float Н6э = 0.18F;
   private static final float Н62 = 0.045F;
   private static final float Н66 = 0.035F;
   private static final float Н68 = 0.025F;
   private static final float Н6ю = 0.012F;
   private static final int Н6м = -8048097;
   private static final float Н6ь = -0.72F;
   private static final float Н6и = 8.0F;
   private static final int Н6е = -8048097;
   private static final float Н6М = 0.13F;
   private static final float Н6ч = 0.48F;
   private static final float Н6п = 0.67F;
   private static final float Н6Ы = 0.07F;
   private static final float Н6诶 = 0.12F;
   private static final float Н6Б = 0.08F;
   private static final int Н6西 = -2709248;
   private static final float Н6К = 0.405F;
   private static final float Н6弟 = -0.01F;
   private static final float Н6О = 0.43F;
   private static final float Н6В = 0.035F;
   private static final float Н6Ь = 0.38F;
   private static final int Н6У = -9275269;
   private static final float Н6б = 0.235F;
   private static final float Н6С = 0.62F;
   private static final float Н6д = -0.03F;
   private static final float Н6И = 0.035F;
   private static final float Н69 = 0.135F;
   private static final int Н6к = -13354434;
   private static final float Н63 = 0.255F;
   private static final float Н6衣 = 0.68F;
   private static final float Н6Х = 0.02F;
   private static final float Н61 = 0.018F;
   private static final float Н6н = 0.025F;
   private static final int Н6_ = -1852859;
   private static final float Н60 = 0.25F;
   private static final float Н6у = 0.48F;
   private static final float Н6I = 0.02F;
   private static final float Н6ы = 0.36F;
   private static final float Н6ш = 0.47F;
   private static final float Н6ц = 0.22F;
   private static final float Н8Е = 0.013F;
   private static final int Н8З = -4077620;
   private static final float Н8Н = 0.38F;
   private static final float Н8Щ = 0.47F;
   private static final float Н8а = 0.25F;
   private static final float Н8с = 0.09F;
   private static final float Н8х = 0.025F;
   private static final int Н8必 = -16184563;
   private static final float Н8П = -0.1F;
   private static final float Н8ф = 0.1F;
   private static final float Н8л = 0.74F;
   private static final float Н8Д = 0.585F;
   private static final float Н8Ш = 0.14F;
   private static final float Н8Р = 0.044F;
   private static final int Н8з = -16184563;
   private static final float Н8р = 0.38F;
   private static final float Н8Г = 0.72F;
   private static final float Н8т = 0.035F;
   private static final float Н8А = 0.052F;
   private static final int Н8г = -4077620;
   private static final float Н8Ж = -0.13F;
   private static final float Н8Э = 0.4F;
   private static final float Н8Й = -0.62F;
   private static final float Н8Ф = 0.06F;
   private static final float Н8Ю = 0.07F;
   private static final float Н8ъ = 0.12F;
   private static final int Н8Л = -8946304;
   private static final float Н8O = 0.13F;
   private static final float Н8Т = 0.4F;
   private static final float Н8Ч = -0.62F;
   private static final float Н8в = 0.06F;
   private static final float Н8ж = 0.07F;
   private static final float Н8щ = 0.12F;
   private static final int Н87 = -8946304;
   private static final float Н8l = 0.13F;
   private static final float Н8о = 0.48F;
   private static final float Н8Ъ = 0.67F;
   private static final float Н8й = 0.18F;
   private static final float Н8Я = 0.92F;
   private static final float Н8Ц = 0.53F;
   private static final float Н84 = 0.008F;
   private static final int Н8я = -16184563;
   private static final float Н85 = 0.18F;
   private static final float Н8э = 0.92F;
   private static final float Н82 = 0.53F;
   private static final float Н86 = 0.34F;
   private static final float Н88 = 1.23F;
   private static final float Н8ю = 0.5F;
   private static final float Н8м = 0.008F;
   private static final int Н8ь = -16184563;
   private static final float Н8и = -0.32F;
   private static final float Н8е = 1.22F;
   private static final float Н8М = 0.5F;
   private static final float Н8ч = -0.18F;
   private static final float Н8п = 0.84F;
   private static final float Н8Ы = 0.18F;
   private static final float Н8诶 = 0.007F;
   private static final int Н8Б = -16184563;
   private static final float Н8西 = -0.27F;
   private static final float Н8К = 0.27F;
   private static final float Н8弟 = 0.96F;
   private static final float Н8О = 0.18F;
   private static final float Н8В = 0.018F;
   private static final float Н8Ь = 0.024F;
   private static final int Н8У = -4077620;
   private static final float Н8б = 0.89F;
   private static final float Н8С = -0.42F;
   private static final float Н8д = 0.018F;
   private static final float Н8И = 0.024F;
   private static final int Н89 = -4077620;
   private static final float Н8к = 0.365F;
   private static final float Н83 = 0.34F;
   private static final float Н8衣 = 0.278F;
   private static final float Н8Х = 0.255F;
   private static final float Н81 = 0.073F;
   private static final float Н8н = 0.078F;
   private static final float Н8_ = 0.38F;
   private static final int Н80 = -16184563;
   private static final float Н8у = -0.05F;
   private static final float Н8I = 0.38F;
   private static final float Н8ы = 0.01F;
   private static final float Н8ш = 0.018F;
   private static final int Н8ц = -14407895;
   private static final float НюЕ = 0.05F;
   private static final float НюЗ = 0.38F;
   private static final float НюН = 0.01F;
   private static final float НюЩ = 0.018F;
   private static final int Нюа = -14407895;
   private static final float Нюс = -0.035F;
   private static final float Нюх = 0.38F;
   private static final float Ню必 = 0.014F;
   private static final int НюП = -2762017;
   private static final float Нюф = 0.035F;
   private static final float Нюл = 0.38F;
   private static final float НюД = 0.014F;
   private static final int НюШ = -5392965;
   private static final float НюР = 0.38F;
   private static final float Нюз = 0.018F;
   private static final float Нюр = 0.01F;
   private static final int НюГ = -9208959;
   private static final float Нют = 0.38F;
   private static final float НюА = 0.2F;
   private static final float Нюг = 0.043F;
   private static final int НюЖ = -9472132;
   private static final float НюЭ = -0.07F;
   private static final float НюЙ = 0.38F;
   private static final float НюФ = 0.025F;
   private static final float НюЮ = 0.075F;
   private static final int Нюъ = -15262944;
   private static final float НюЛ = 0.07F;
   private static final float НюO = 0.38F;
   private static final float НюТ = 0.025F;
   private static final float НюЧ = 0.075F;
   private static final int Нюв = -15262944;
   private static final float Нюж = 0.38F;
   private static final float Нющ = 0.255F;
   private static final float Ню7 = 0.018F;
   private static final int Нюl = -4077620;
   private static final float Нюо = -0.128F;
   private static final float НюЪ = 0.38F;
   private static final float Нюй = 0.025F;
   private static final float НюЯ = 0.037F;
   private static final int НюЦ = -3551535;
   private static final float Ню4 = 0.128F;
   private static final float Нюя = 0.38F;
   private static final float Ню5 = 0.025F;
   private static final float Нюэ = 0.037F;
   private static final int Ню2 = -3551535;
   private static final double Ню6 = Math.PI * 2;
   private static final double Ню8 = 0.19;
   private static final double Нюю = -0.19;
   private static final float Нюм = 0.38F;
   private static final float Нюь = 0.067F;
   private static final float Нюи = 0.067F;
   private static final float Нюе = 0.38F;
   private static final float НюМ = 0.012F;
   private static final float Нюч = 0.012F;
   private static final float Нюп = -0.065F;
   private static final float НюЫ = 0.065F;
   private static final float Ню诶 = 0.55F;
   private static final float НюБ = 0.006F;
   private static final float Ню西 = 0.008F;
   private static final int НюК = -3222312;
   private static final float Ню弟 = 0.103F;
   private static final float НюО = -0.103F;
   private static final float НюВ = 0.185F;
   private static final float НюЬ = 0.15F;
   private static final float НюУ = 0.38F;
   private static final float Нюб = 0.014F;
   private static final int НюС = -4077620;
   private static final float Нюд = 0.38F;
   private static final float НюИ = 0.045F;
   private static final float Ню9 = 0.01F;
   private static final int Нюк = -8024686;
   private static final double Ню3 = Math.PI * 2;
   private static final double Ню衣 = 6.0;
   private static final float НюХ = 0.38F;
   private static final float Ню1 = 0.055F;
   private static final float Нюн = 0.055F;
   private static final float Ню_ = 0.38F;
   private static final float Ню0 = 0.02F;
   private static final float Нюу = 0.02F;
   private static final float НюI = 0.008F;
   private static final int Нюы = -6511447;
   private static final float Нюш = 0.38F;
   private static final float Нюц = 0.065F;
   private static final float НмЕ = 0.065F;
   private static final float НмЗ = 0.012F;
   private static final float НмН = 0.012F;
   private static final int НмЩ = -13354692;
   private static final float Нма = 0.035F;
   private static final float Нмс = -0.035F;
   private static final float Нмх = 0.49F;
   private static final float Нм必 = 0.1F;
   private static final float НмП = 0.075F;
   private static final float Нмф = 0.12F;
   private static final float Нмл = 0.075F;
   private static final int НмД = -3696109;
   private static final float НмШ = 18.0F;
   private static final float НмР = 0.04F;
   private static final float Нмз = 0.38F;
   private static final float Нмр = 0.04F;
   private static final float НмГ = 0.38F;
   private static final float Нмт = 0.055F;
   private static final float НмА = 0.006F;
   private static final float Нмг = 0.008F;
   private static final int НмЖ = -16184563;
   private static final float НмЭ = 0.022F;
   private static final float НмЙ = 0.027F;
   private static final float НмФ = 0.045F;
   private static final int НмЮ = -3955628;
   private static final int Нмъ = -8952523;
   private static final int НмЛ = -15592426;
   private static final float НмO = 0.572F;
   private static final float НмТ = -0.065F;
   private static final float НмЧ = 1.15F;
   private static final float Нмв = 0.018F;
   private static final float Нмж = 0.105F;
   private static final float Нмщ = 0.012F;
   private static final float Нм7 = -0.005F;
   private static final float Нмl = 1.15F;
   private static final float Нмо = 0.018F;
   private static final float НмЪ = 0.105F;
   private static final float Нмй = 0.012F;
   private static final float НмЯ = -0.035F;
   private static final float НмЦ = 1.202F;
   private static final float Нм4 = 0.075F;
   private static final float Нмя = 0.016F;
   private static final float Нм5 = 0.012F;
   private static final float Нмэ = -0.035F;
   private static final float Нм2 = 1.098F;
   private static final float Нм6 = 0.075F;
   private static final float Нм8 = 0.016F;
   private static final float Нмю = 0.012F;
   private static final float Нмм = 0.065F;
   private static final float Нмь = 1.15F;
   private static final float Нми = 0.018F;
   private static final float Нме = 0.12F;
   private static final float НмМ = 0.012F;
   private static final float Нмч = 0.045F;
   private static final float Нмп = 1.197F;
   private static final float НмЫ = 0.045F;
   private static final float Нм诶 = 0.016F;
   private static final float НмБ = 0.012F;
   private static final float Нм西 = 0.065F;
   private static final float НмК = 1.092F;
   private static final float Нм弟 = 0.065F;
   private static final float НмО = 0.016F;
   private static final float НмВ = 0.012F;
   private static final double НмЬ = 90.0;
   private static final double НмУ = 0.38F;
   private static final double Нмб = 0.45F;
   private static final double НмС = 0.45F;
   private static final float Нмд = 0.44F;
   private static final float НмИ = 0.035F;
   private static final float Нм9 = 0.15F;
   private static final float Нмк = 0.058F;
   private static final double Нм3 = 0.38F;
   private static final float Нм衣 = 0.076F;
   private static final float НмХ = 0.076F;
   private static final float Нм1 = 0.065F;
   private static final float Нмн = 0.052F;
   private static final float Нм_ = 0.04F;
   private static final float Нм0 = 0.115F;
   private static final float Нму = 0.09F;
   private static final int НмI = -15395047;
   private static final int Нмы = -15724012;
   private static final float Нмш = 1.0E-4F;
   private static final float Нмц = 0.5F;
   private static final float НьЕ = 0.5F;
   private static final float НьЗ = 0.5F;
   private static final float НьН = 90.0F;
   private static final float НьЩ = 90.0F;
   private static final float Ньа = 90.0F;
   private static final double Ньс = Math.PI * 2;
   private static final double Ньх = Math.PI * 2;
   private static final float Нь必 = 0.7F;
   private static final float НьП = 0.3F;
   private static final double Ньф = 0.5;
   private static final float Ньл = 0.65F;
   private static final double НьД = Math.PI * 2;
   private static final double НьШ = Math.PI * 2;
   private static final float НьР = 0.72F;
   private static final float Ньз = 0.28F;
   private static final double Ньр = 0.5;
   private static final float НьГ = 0.68F;
   private static final double Ньт = -Math.PI / 2;
   private static final double НьА = Math.PI;
   private static final double Ньг = -Math.PI / 2;
   private static final double НьЖ = Math.PI;
   private static final double НьЭ = Math.PI * 2;
   private static final double НьЙ = Math.PI * 2;
   private static final float НьФ = 0.72F;
   private static final float НьЮ = 0.28F;
   private static final double Ньъ = 0.5;
   private static final double НьЛ = Math.PI * 2;
   private static final double НьO = Math.PI * 2;
   private static final double НьТ = Math.PI * 2;
   private static final double НьЧ = Math.PI * 2;
   private static final float Ньв = 0.78F;
   private static final float Ньж = 0.22F;
   private static final double Ньщ = Math.PI * 2;
   private static final double Нь7 = 20.0;
   private static final double Ньl = Math.PI * 2;
   private static final double Ньо = 20.0;
   private static final float НьЪ = 0.72F;
   private static final float Ньй = 0.86F;
   private static final float НьЯ = 0.78F;
   private static final float НьЦ = 0.92F;
   private static final float Нь4 = 0.62F;
   private static final float Нья = 0.76F;
   private static final float Нь5 = 0.9F;
   private static final float Ньэ = 0.68F;
   private static final float Нь2 = 0.82F;
   private static final float Нь6 = 0.72F;
   private static final float Нь8 = 0.78F;
   private static final float Нью = 0.7F;
   private static final float Ньм = 0.04F;
   private static final int Ньь = -16777216;
   private static final Map<AvatarRenderState, Float> Ея = new WeakHashMap<>();
   private static final RenderPipeline Ею = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelinesAccessor.getPositionColorSnippet())
         .withLocation(Identifier.fromNamespaceAndPath(Ньи, Нье))
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(true)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.TRIANGLES)
         .build()
   );
   private static final RenderType field_41d__RenderType_h4mr4j = RenderTypeAccessor.create(НьМ, RenderSetup.builder(Ею).createRenderSetup());

   private void stopStuntAudio() {
      CarStuntAudio audio = this.stuntAudio;
      this.stuntAudio = null;
      if (audio != null) {
         audio.stop();
      }
   }

   public static void Е(PlayerModel var0, AvatarRenderState var1) {
      if (Ея.containsKey(var1) && field_41d__CarModule_axx9iv != null && field_41d__CarModule_axx9iv.isEnabled() && field_41d__CarModule_axx9iv.ЩБ) {
         float var2 = Mth.lerp(Ея.get(var1), field_41d__CarModule_axx9iv.хн, field_41d__CarModule_axx9iv.х1);
         applyArmPose(var0.rightArm, CarPoseGeometry.calculateArmPose(-1, var2));
         applyArmPose(var0.leftArm, CarPoseGeometry.calculateArmPose(1, var2));
         var0.rightLeg.xRot = var0.leftLeg.xRot = -0.85F;
         var0.rightLeg.yRot = 0.2F;
         var0.leftLeg.yRot = -0.2F;
         var0.rightLeg.zRot = var0.leftLeg.zRot = 0.0F;
         var0.body.xRot = CarPoseGeometry.BODY_PITCH_RADIANS;
         var0.body.y = 12.0F * (1.0F - (float)Math.cos((double)CarPoseGeometry.BODY_PITCH_RADIANS));
         var0.body.z = -12.0F * (float)Math.sin((double)CarPoseGeometry.BODY_PITCH_RADIANS);
         var0.head.y = var0.body.y;
         var0.head.z = var0.body.z;
         Е(var0.rightArm, var0.rightSleeve);
         Е(var0.leftArm, var0.leftSleeve);
         Е(var0.body, var0.jacket);
         Е(var0.head, var0.hat);
         Е(var0.rightLeg, var0.rightPants);
         Е(var0.leftLeg, var0.leftPants);
      }
   }

   private void ЬЪ() {
      this.stopStuntAudio();
      if (MC.player != null && this.Т == MC.player && this.O == MC.level && this.field_36 != null) {
         Vec3 var1 = this.ЩЫ && this.ю != null ? this.ю : this.field_36;
         if (!this.ЩЫ) {
            Vec3 var2 = this.Е(0.85, 0.0, 0.0);
            if (MC.level.noCollision(MC.player, MC.player.getBoundingBox().move(var2.subtract(MC.player.position())))) {
               var1 = var2;
            }
         }

         MC.player.setPos(var1.x, var1.y, var1.z);
         MC.player.setDeltaMovement(Vec3.ZERO);
         MC.player.setPose(Pose.STANDING);
      }

      this.ЩБ = false;
      this.ЩК = false;
      this.х_ = 0.0F;
      this.Нв = 0.0;
      this.Нж = 0.0;
      this.х1 = 0.0F;
      this.ю = null;
   }

   public static Vec3 п(float var0) {
      CarModule var1 = field_41d__CarModule_axx9iv;
      return var1 != null && var1.isEnabled() && var1.ЩБ && var1.Т == MC.player && var1.O == MC.level && !BotWorldContexts.isBackgroundContext()
         ? var1.localToWorld(CarPoseGeometry.getEyePosition(), var0)
         : null;
   }

   private boolean method_36_35() {
      return !this.Щ(this.field_36.add(0.0, -0.13, 0.0));
   }

   private Vec3 localToWorld(Vector3f localPosition, float partialTick) {
      float pitch = Mth.lerp(partialTick, this.хС, this.хб) - Mth.lerp(partialTick, this.х3, this.х_);
      Vector3f rotated = CarPoseGeometry.transformLocalPosition(
         localPosition, pitch, Mth.lerp(partialTick, this.хИ, this.хд), Mth.lerp(partialTick, this.хк, this.х9)
      );
      rotated.rotateY((float)Math.toRadians((double)(-Mth.rotLerp(partialTick, this.хХ, this.х衣))));
      Vec3 worldOrigin = this.field_38 == null ? this.field_36 : this.field_38.lerp(this.field_36, (double)partialTick);
      return worldOrigin.add((double)rotated.x, (double)rotated.y, (double)rotated.z);
   }

   private Vec3 п(Vec3 var1) {
      Vec3 var2 = var1.subtract(this.field_36);
      double var3 = Math.toRadians((double)this.х衣);
      double var5 = Math.cos(var3);
      double var7 = Math.sin(var3);
      return new Vec3(var5 * var2.x + var7 * var2.z, var2.y, -var7 * var2.x + var5 * var2.z);
   }

   public static boolean Е(float var0, PoseStack var1, SubmitNodeCollector var2, LocalPlayer var3, int var4) {
      CarModule var5 = field_41d__CarModule_axx9iv;
      if (var5 != null
         && var5.isEnabled()
         && var5.ЩБ
         && var5.handsOnSteeringWheelSetting.getValue()
         && !BotWorldContexts.isBackgroundContext()
         && var3 == var5.Т
         && !var3.isInvisible()) {
         AvatarRenderer var6 = MC.getEntityRenderDispatcher().getPlayerRenderer(var3);
         if (var6 == null) {
            return false;
         } else {
            float var7 = Mth.lerp(var0, var5.хн, var5.х1);
            Camera var8 = MC.gameRenderer.mainCamera();
            Quaternionf var9 = new Quaternionf(var8.rotation()).conjugate();
            PlayerModel var10 = (PlayerModel)var6.getModel();

            for (int var14 : new int[]{-1, 1}) {
               Vec3 var15 = var5.localToWorld(CarPoseGeometry.getWheelGripPosition(var14, var7), var0);
               Vec3 var16 = var5.localToWorld(CarPoseGeometry.getShoulderPosition(var14), var0);
               Vector3f var17 = new Vector3f((float)(var15.x - var8.position().x), (float)(var15.y - var8.position().y), (float)(var15.z - var8.position().z))
                  .rotate(var9);
               Vector3f var18 = new Vector3f((float)(var16.x - var8.position().x), (float)(var16.y - var8.position().y), (float)(var16.z - var8.position().z))
                  .rotate(var9);
               ModelPart var19 = var14 < 0 ? var10.rightArm : var10.leftArm;
               ModelPart var20 = var14 < 0 ? var10.rightSleeve : var10.leftSleeve;
               boolean var21 = var3.isModelPartShown(var14 < 0 ? PlayerModelPart.RIGHT_SLEEVE : PlayerModelPart.LEFT_SLEEVE);
               var1.pushPose();

               try {
                  var1.mulPose(CarPoseGeometry.createArmMatrix(var18, var17, var14));
                  Identifier var22 = var3.getSkin().body().texturePath();
                  RenderType var23 = RenderTypes.entityTranslucent(var22);
                  var2.submitCustomGeometry(var1, var23, (var4xx, var5x) -> Е(var19, var20, var21, var4xx, var5x, var4));
               } finally {
                  var1.popPose();
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private static void О(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      var0.pushPose();

      try {
         var0.translate(var2, var3, var4);
         var0.mulPose(Axis.ZP.rotationDegrees(90.0F));
         Е(var0, var1, var5, var6, var7, var8);
      } finally {
         var0.popPose();
      }
   }

   private static void Е(VertexConsumer var0, Matrix4f var1, Vector3f var2, Vector3f var3, Vector3f var4, int var5) {
      Е(var0, var1, var2, var5);
      Е(var0, var1, var3, var5);
      Е(var0, var1, var4, var5);
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      Matrix4f var10 = var0.last().pose();

      for (int var11 = 0; var11 < var8; var11++) {
         double var12 = (Math.PI * 2) * (double)var11 / (double)var8;
         double var14 = (Math.PI * 2) * (double)(var11 + 1) / (double)var8;

         for (int var16 = 0; var16 < var9; var16++) {
            double var17 = (Math.PI * 2) * (double)var16 / (double)var9;
            double var19 = (Math.PI * 2) * (double)(var16 + 1) / (double)var9;
            Vector3f var21 = Е(var2, var3, var4, var5, var6, var12, var17);
            Vector3f var22 = Е(var2, var3, var4, var5, var6, var14, var17);
            Vector3f var23 = Е(var2, var3, var4, var5, var6, var14, var19);
            Vector3f var24 = Е(var2, var3, var4, var5, var6, var12, var19);
            Е(var1, var10, var21, var22, var23, var24, method_32(var7, 0.78F + 0.22F * (float)Math.cos(var17)));
         }
      }
   }

   private static void Е(PoseStack var0, VertexConsumer var1, Vector3f var2, Vector3f var3, float var4, int var5) {
      Vector3f var6 = new Vector3f(var3).sub(var2);
      float var7 = var6.length();
      if (!(var7 < 1.0E-4F)) {
         var0.pushPose();

         try {
            var0.translate((var2.x + var3.x) * 0.5F, (var2.y + var3.y) * 0.5F, (var2.z + var3.z) * 0.5F);
            var0.mulPose(new Quaternionf().rotationTo(new Vector3f(0.0F, 1.0F, 0.0F), var6.normalize()));
            method_36(var0, var1, 0.0F, 0.0F, 0.0F, var7, var4, var5);
         } finally {
            var0.popPose();
         }
      }
   }

   private static void method_35(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      Е(var0, var1, var2, var3, var4, var5, var6, var7, 32, 8);
   }

   private static Vector3f Е(float var0, float var1, float var2, float var3, float var4, float var5, double var6, double var8) {
      float var10 = (float)Math.cos(var6);
      return Е(var0 + var3 * var10 * (float)Math.cos(var8), var1 + var4 * (float)Math.sin(var6), var2 + var5 * var10 * (float)Math.sin(var8));
   }

   private static void Е(PoseStack var0, VertexConsumer var1, boolean var2) {
      Е(var0, var1, Е(0.0F, 0.43F, -0.62F), Е(0.0F, 0.68F, -0.08F), 0.045F, -8048097);
      Е(var0, var1, Е(0.0F, 0.68F, -0.08F), Е(0.0F, 1.0F, -0.34F), 0.045F, -2337234);
      Е(var0, var1, Е(0.0F, 1.0F, -0.34F), Е(0.0F, 0.95F, 0.34F), 0.045F, -2337234);
      Е(var0, var1, Е(0.0F, 0.95F, 0.34F), Е(0.0F, 0.68F, -0.08F), 0.045F, -8048097);
      Е(var0, var1, Е(-0.13F, 0.69F, -0.08F), Е(-0.13F, 0.98F, -0.32F), 0.027F, -2337234);
      Е(var0, var1, Е(0.13F, 0.69F, -0.08F), Е(0.13F, 0.98F, -0.32F), 0.027F, -2337234);

      for (float var6 : new float[]{-0.1F, 0.1F}) {
         Е(var0, var1, Е(var6, 0.4F, -0.66F), Е(var6, 0.72F, -0.12F), 0.027F, -4077620);
         Е(var0, var1, Е(var6, 0.4F, 0.68F), Е(var6, 1.17F, 0.49F), 0.033F, -2337234);
         Е(var0, var1, Е(var6, 0.68F, -0.08F), Е(var6, 0.96F, 0.34F), 0.025F, -2337234);
      }

      Е(var0, var1, Е(-0.12F, 0.7F, -0.3F), Е(-0.12F, 1.0F, -0.18F), 0.043F, -4077620);

      for (int var11 = 0; var11 < 7; var11++) {
         Ф(var0, var1, -0.12F, 0.73F + (float)var11 * 0.042F, -0.29F + (float)var11 * 0.017F, 0.066F, 0.01F, -2337234);
      }

      Е(var0, var1, 0.155F, 0.43F, -0.62F, 0.56F, -0.08F, var2 ? 15 : 7);
      Е(var0, var1, 0.155F, 0.35F, -0.62F, 0.48F, -0.08F, var2 ? 15 : 7);
      Е(var0, var1, 0.145F, 0.4F, -0.66F, 0.115F, -9604233);
      Ф(var0, var1, 0.148F, 0.4F, -0.66F, 0.115F, 0.012F, -2762276);
      Е(var0, var1, 0.15F, 0.54F, -0.08F, 0.075F, -7703232);
      method_36(var0, var1, 0.19F, 0.49F, -0.37F, 0.035F, 0.13F, 0.58F, -14341844);
      п(var0, var1, 0.0F, 0.61F, -0.02F, 0.25F, 0.2F, 0.21F, -15262944);
      О(var0, var1, 0.0F, 0.62F, -0.03F, 0.45F, 0.16F, -14341586);
      О(var0, var1, -0.235F, 0.62F, -0.03F, 0.035F, 0.055F, -4077620);
      method_36(var0, var1, 0.0F, 0.79F, 0.04F, 0.22F, 0.145F, -13617605);

      for (int var12 = 0; var12 < 5; var12++) {
         method_36(var0, var1, 0.0F, 0.715F + (float)var12 * 0.035F, 0.04F, 0.36F, 0.014F, 0.27F, -4077620);
      }

      п(var0, var1, 0.0F, 0.895F, 0.055F, 0.17F, 0.065F, 0.14F, -12959676);

      for (int var13 = 0; var13 < 4; var13++) {
         method_36(var0, var1, 0.0F, 0.84F + (float)var13 * 0.027F, 0.055F, 0.34F, 0.01F, 0.285F, -6643548);
      }

      method_36(var0, var1, -0.08F, 0.965F, 0.06F, 0.075F, 0.018F, -1973019);
      Е(var0, var1, Е(-0.08F, 1.0F, 0.06F), Е(-0.19F, 1.04F, -0.01F), 0.01F, -16184563);
      method_36(var0, var1, 0.22F, 0.57F, -0.05F, 0.25F, 0.07F, -16184563);
      Е(var0, var1, Е(-0.12F, 0.8F, 0.12F), Е(-0.23F, 0.8F, 0.15F), 0.045F, -11183265);
      О(var0, var1, -0.27F, 0.8F, 0.15F, 0.18F, 0.075F, -9933198);
      method_36(var0, var1, -0.27F, 0.735F, 0.15F, 0.1F, 0.055F, -12433332);
      method_36(var0, var1, -0.27F, 0.69F, 0.15F, 0.055F, 0.065F, -4677540);
      Е(var0, var1, Е(-0.27F, 0.86F, 0.15F), Е(-0.34F, 1.16F, 0.44F), 0.008F, -16184563);
      О(var0, var1, -0.4F, 0.8F, 0.15F, 0.1F, 0.058F, -16184563);
      О(var0, var1, -0.51F, 0.8F, 0.15F, 0.18F, 0.105F, 0.06F, -3722450);

      for (int var14 = 0; var14 < 5; var14++) {
         О(var0, var1, -0.44F - (float)var14 * 0.035F, 0.8F, 0.15F, 0.01F, 0.066F + (float)var14 * 0.008F, -2270640);
      }

      Е(var0, var1, Е(-0.34F, 0.48F, -0.04F), Е(0.34F, 0.48F, -0.04F), 0.035F, -4077620);
      Е(var0, var1, Е(0.26F, 0.75F, -0.02F), Е(0.39F, 0.82F, -0.53F), 0.035F, -4077620);
      Е(var0, var1, Е(0.39F, 0.82F, -0.53F), Е(0.4F, 0.84F, -0.73F), 0.055F, -8025200);
      п(var0, var1, 0.4F, 0.84F, -0.78F, 0.28F, 0.075F, -11183522);
      О(var0, var1, 0.4F, 0.84F, -0.91F, 0.17F, 0.072F, -7959408);
      Е(var0, var1, Е(-0.18F, 0.5F, -0.12F), Е(-0.34F, 0.12F, -0.26F), 0.022F, -4077620);
      Е(var0, var1, Е(0.245F, 0.63F, -0.02F), Е(0.35F, 0.86F, -0.15F), 0.02F, -4077620);
      Е(var0, var1, Е(0.35F, 0.86F, -0.15F), Е(0.42F, 0.9F, -0.25F), 0.02F, -4077620);
      О(var0, var1, 0.46F, 0.9F, -0.25F, 0.14F, 0.025F, -16184563);
      Е(var0, var1, Е(-0.245F, 0.56F, -0.04F), Е(-0.31F, 0.48F, 0.14F), 0.015F, -4077620);
      О(var0, var1, -0.35F, 0.48F, 0.14F, 0.1F, 0.022F, -16184563);

      for (float var22 : new float[]{-0.37F, 0.37F}) {
         Е(var0, var1, Е(Math.copySign(0.18F, var22), 0.47F, -0.08F), Е(var22, 0.47F, -0.08F), 0.025F, -4077620);
         if (var2) {
            for (int var7 = 0; var7 < 4; var7++) {
               method_36(var0, var1, Math.copySign(0.23F + (float)var7 * 0.045F, var22), 0.495F, -0.08F, 0.018F, 0.045F, 0.06F, -4077620);
            }
         }
      }

      Е(
         var0,
         var1,
         new float[]{0.47F, 0.36F, 0.18F, -0.02F, -0.12F},
         new float[]{0.99F, 1.04F, 1.055F, 1.01F, 0.97F},
         new float[]{0.13F, 0.23F, 0.275F, 0.235F, 0.16F},
         new float[]{0.07F, 0.12F, 0.145F, 0.12F, 0.08F},
         -2337234
      );
      Е(
         var0,
         var1,
         new float[]{0.35F, 0.15F, -0.08F},
         new float[]{0.91F, 0.9F, 0.91F},
         new float[]{0.19F, 0.22F, 0.14F},
         new float[]{0.06F, 0.08F, 0.055F},
         -8048097
      );
      method_36(var0, var1, 0.0F, 1.125F, 0.17F, 0.06F, 0.075F, -14276051);
      method_36(var0, var1, 0.0F, 1.16F, 0.17F, 0.025F, 0.058F, -4077620);
      Е(var0, var1, Е(-0.19F, 0.9F, 0.18F), Е(-0.27F, 0.82F, 0.15F), 0.009F, -997832);
      Е(
         var0,
         var1,
         new float[]{0.08F, -0.08F, -0.34F, -0.58F},
         new float[]{1.075F, 1.095F, 1.11F, 1.105F},
         new float[]{0.14F, 0.205F, 0.235F, 0.19F},
         new float[]{0.045F, 0.065F, 0.075F, 0.055F},
         -16184563
      );
      Е(
         var0,
         var1,
         new float[]{-0.02F, -0.28F, -0.52F},
         new float[]{1.14F, 1.175F, 1.155F},
         new float[]{0.13F, 0.2F, 0.16F},
         new float[]{0.012F, 0.015F, 0.012F},
         -13617864
      );

      for (int var16 = 0; var16 < 5; var16++) {
         method_36(var0, var1, 0.0F, 1.143F, -0.46F + (float)var16 * 0.09F, 0.35F, 0.008F, 0.012F, -11380902);
      }

      Е(
         var0,
         var1,
         new float[]{-0.42F, -0.62F, -0.82F},
         new float[]{0.99F, 0.94F, 0.89F},
         new float[]{0.21F, 0.18F, 0.07F},
         new float[]{0.09F, 0.075F, 0.025F},
         -8048097
      );
      float[] var17 = new float[]{1.04F, 1.0F, 0.82F, 0.76F, 0.91F};
      float[] var19 = new float[]{-0.04F, -0.42F, -0.62F, -0.28F, 0.13F};
      Е(var0, var1, -0.278F, -0.225F, var17, var19, -2337234);
      Е(var0, var1, 0.225F, 0.278F, var17, var19, -2337234);
      float[] var21 = new float[]{1.08F, 1.02F, 0.84F, 0.78F, 0.96F};
      float[] var23 = new float[]{0.37F, 0.08F, -0.09F, 0.18F, 0.48F};
      Е(var0, var1, -0.296F, -0.258F, var21, var23, -921103);
      Е(var0, var1, 0.258F, 0.296F, var21, var23, -921103);

      for (float var10 : new float[]{-0.277F, 0.277F}) {
         method_36(var0, var1, var10, 0.99F, 0.08F, 0.012F, 0.035F, 0.24F, -16184563);
         method_36(var0, var1, var10, 0.93F, 0.08F, 0.012F, 0.028F, 0.19F, -8048097);
      }

      Е(
         var0,
         var1,
         new float[]{0.34F, 0.55F, 0.78F},
         new float[]{0.79F, 0.77F, 0.75F},
         new float[]{0.25F, 0.2F, 0.06F},
         new float[]{0.055F, 0.045F, 0.018F},
         -2337234
      );
      Е(
         var0,
         var1,
         new float[]{-0.52F, -0.72F, -0.91F},
         new float[]{0.78F, 0.75F, 0.7F},
         new float[]{0.21F, 0.18F, 0.045F},
         new float[]{0.035F, 0.025F, 0.012F},
         -8048097
      );

      for (int var25 = -3; var25 <= 3; var25++) {
         Е(var0, var1, -0.72F, (float)var25 * 8.0F, -8048097);
      }

      method_36(var0, var1, 0.13F, 0.48F, 0.67F, 0.07F, 0.12F, 0.08F, -2709248);
      method_36(var0, var1, 0.0F, 0.405F, -0.01F, 0.43F, 0.035F, 0.38F, -9275269);
      О(var0, var1, 0.235F, 0.62F, -0.03F, 0.035F, 0.135F, -13354434);
      О(var0, var1, 0.255F, 0.68F, 0.02F, 0.018F, 0.025F, -1852859);
      Е(var0, var1, Е(0.25F, 0.48F, 0.02F), Е(0.36F, 0.47F, 0.22F), 0.013F, -4077620);
      п(var0, var1, 0.38F, 0.47F, 0.25F, 0.09F, 0.025F, -16184563);

      for (float var32 : new float[]{-0.1F, 0.1F}) {
         method_36(var0, var1, var32, 0.74F, 0.585F, 0.14F, 0.044F, -16184563);
         О(var0, var1, var32, 0.38F, 0.72F, 0.035F, 0.052F, -4077620);
      }

      method_36(var0, var1, -0.13F, 0.4F, -0.62F, 0.06F, 0.07F, 0.12F, -8946304);
      method_36(var0, var1, 0.13F, 0.4F, -0.62F, 0.06F, 0.07F, 0.12F, -8946304);
      if (var2) {
         Е(var0, var1, Е(0.13F, 0.48F, 0.67F), Е(0.18F, 0.92F, 0.53F), 0.008F, -16184563);
         Е(var0, var1, Е(0.18F, 0.92F, 0.53F), Е(0.34F, 1.23F, 0.5F), 0.008F, -16184563);
         Е(var0, var1, Е(-0.32F, 1.22F, 0.5F), Е(-0.18F, 0.84F, 0.18F), 0.007F, -16184563);

         for (float var33 : new float[]{-0.27F, 0.27F}) {
            О(var0, var1, var33, 0.96F, 0.18F, 0.018F, 0.024F, -4077620);
            О(var0, var1, var33, 0.89F, -0.42F, 0.018F, 0.024F, -4077620);
         }
      }
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float var2, float var3, int var4) {
      double var5 = Math.toRadians((double)var3 + 90.0);
      var0.pushPose();

      try {
         var0.translate(0.0, 0.38F + Math.cos(var5) * 0.45F, (double)var2 + Math.sin(var5) * 0.45F);
         var0.mulPose(Axis.XP.rotationDegrees((float)Math.toDegrees(var5)));
         method_36(var0, var1, 0.0F, 0.0F, 0.0F, 0.44F, 0.035F, 0.15F, var4);
      } finally {
         var0.popPose();
      }
   }

   private static Vector3f Е(float var0, float var1, float var2) {
      return new Vector3f(var0, var1, var2);
   }

   private double О(Vec3 var1) {
      BlockHitResult var2 = MC.level.clip(new ClipContext(var1.add(0.0, 1.1, 0.0), var1.add(0.0, -1.5, 0.0), Block.COLLIDER, Fluid.NONE, MC.player));
      return var2.getType() == Type.BLOCK ? var2.getLocation().y : Double.NaN;
   }

   private static CarModule.MeshData Е(boolean var0) {
      CarModule.MeshData var1 = var0 ? field_417__CarModule_C_59fxdYCZqHUzk17J_1axsrb8 : field_41d__CarModule_C_59fxdYCZqHUzk17J_1axsrb8;
      if (var1 != null) {
         return var1;
      } else {
         CarModule.ColoredVertexCollector var2 = new CarModule.ColoredVertexCollector();
         Е(new PoseStack(), var2, var0);
         var1 = var2.build();
         if (var0) {
            field_417__CarModule_C_59fxdYCZqHUzk17J_1axsrb8 = var1;
         } else {
            field_41d__CarModule_C_59fxdYCZqHUzk17J_1axsrb8 = var1;
         }

         return var1;
      }
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float var2, boolean var3, boolean var4) {
      float var5 = var3 ? 0.365F : 0.34F;
      float var6 = var3 ? 0.278F : 0.255F;
      float var7 = var3 ? 0.073F : 0.078F;
      method_35(var0, var1, 0.0F, 0.38F, var2, var5, var7, -16184563);
      method_35(var0, var1, -0.05F, 0.38F, var2, var5 - 0.01F, 0.018F, -14407895);
      method_35(var0, var1, 0.05F, 0.38F, var2, var5 - 0.01F, 0.018F, -14407895);
      method_35(var0, var1, -0.035F, 0.38F, var2, var6, 0.014F, -2762017);
      method_35(var0, var1, 0.035F, 0.38F, var2, var6, 0.014F, -5392965);
      method_35(var0, var1, 0.0F, 0.38F, var2, var6 - 0.018F, 0.01F, -9208959);
      О(var0, var1, 0.0F, 0.38F, var2, 0.2F, 0.043F, -9472132);
      О(var0, var1, -0.07F, 0.38F, var2, 0.025F, 0.075F, -15262944);
      О(var0, var1, 0.07F, 0.38F, var2, 0.025F, 0.075F, -15262944);
      О(var0, var1, 0.0F, 0.38F, var2, 0.255F, 0.018F, -4077620);
      О(var0, var1, -0.128F, 0.38F, var2, 0.025F, 0.037F, -3551535);
      О(var0, var1, 0.128F, 0.38F, var2, 0.025F, 0.037F, -3551535);
      int var8 = var4 ? 18 : 9;

      for (int var9 = 0; var9 < var8; var9++) {
         double var10 = (Math.PI * 2) * (double)var9 / (double)var8;
         double var12 = var10 + (var9 % 2 == 0 ? 0.19 : -0.19);
         float var14 = 0.38F + (float)Math.cos(var10) * 0.067F;
         float var15 = var2 + (float)Math.sin(var10) * 0.067F;
         float var16 = 0.38F + (float)Math.cos(var12) * (var6 - 0.012F);
         float var17 = var2 + (float)Math.sin(var12) * (var6 - 0.012F);
         float var18 = (var9 & 1) == 0 ? -0.065F : 0.065F;
         Е(var0, var1, Е(var18, var14, var15), Е(-var18 * 0.55F, var16, var17), var4 ? 0.006F : 0.008F, -3222312);
      }

      float var19 = var3 ? 0.103F : -0.103F;
      float var20 = var3 ? 0.185F : 0.15F;
      method_35(var0, var1, var19, 0.38F, var2, var20, 0.014F, -4077620);
      method_35(var0, var1, var19, 0.38F, var2, var20 - 0.045F, 0.01F, -8024686);

      for (int var11 = 0; var11 < 6; var11++) {
         double var22 = (Math.PI * 2) * (double)var11 / 6.0;
         Е(
            var0,
            var1,
            Е(var19, 0.38F + (float)Math.cos(var22) * 0.055F, var2 + (float)Math.sin(var22) * 0.055F),
            Е(var19, 0.38F + (float)Math.cos(var22) * (var20 - 0.02F), var2 + (float)Math.sin(var22) * (var20 - 0.02F)),
            0.008F,
            -6511447
         );
         О(var0, var1, var19, 0.38F + (float)Math.cos(var22) * 0.065F, var2 + (float)Math.sin(var22) * 0.065F, 0.012F, 0.012F, -13354692);
      }

      method_36(var0, var1, var19 + (var3 ? 0.035F : -0.035F), 0.49F, var2 + 0.1F, 0.075F, 0.12F, 0.075F, -3696109);
      if (var4) {
         for (int var21 = 0; var21 < 20; var21++) {
            Е(var0, var1, var2, (float)var21 * 18.0F, var5);
         }

         Е(var0, var1, Е(0.04F, 0.38F + var6, var2), Е(0.04F, 0.38F + var6 + 0.055F, var2 + 0.006F), 0.008F, -16184563);
      }
   }

   @Override
   public void onDisable() {
      if (this.ЩБ) {
         this.ЬЪ();
      }

      this.stopStuntAudio();
      this.field_36 = null;
      super.onDisable();
   }

   private Vec3 Е(double var1, double var3, double var5) {
      double var7 = Math.toRadians((double)this.х衣);
      double var9 = Math.cos(var7);
      double var11 = Math.sin(var7);
      return this.field_36.add(var9 * var1 - var11 * var5, var3, var11 * var1 + var9 * var5);
   }

   private static void Е(PoseStack var0, VertexConsumer var1) {
      Е(var0, var1, Е(0.0F, 0.94F, 0.38F), Е(0.0F, 1.21F, 0.49F), 0.045F, -4077620);
      Е(var0, var1, Е(-0.42F, 1.24F, 0.5F), Е(0.42F, 1.24F, 0.5F), 0.027F, -4077620);
      Е(var0, var1, Е(-0.18F, 1.22F, 0.5F), Е(-0.38F, 1.18F, 0.58F), 0.012F, -16184563);
      Е(var0, var1, Е(0.18F, 1.22F, 0.5F), Е(0.38F, 1.18F, 0.58F), 0.012F, -16184563);
      Е(var0, var1, Е(-0.34F, 1.23F, 0.5F), Е(-0.47F, 1.2F, 0.58F), 0.01F, -4077620);
      Е(var0, var1, Е(0.34F, 1.23F, 0.5F), Е(0.47F, 1.2F, 0.58F), 0.01F, -4077620);
      О(var0, var1, -0.43F, 1.24F, 0.5F, 0.13F, 0.034F, -16184563);
      О(var0, var1, 0.43F, 1.24F, 0.5F, 0.13F, 0.034F, -16184563);
      п(var0, var1, 0.0F, 1.12F, 0.57F, 0.12F, 0.1F, 0.055F, -1641006);
      method_36(var0, var1, 0.0F, 1.15F, 0.52F, 0.35F, 0.27F, 0.055F, -2337234);
      method_36(var0, var1, 0.0F, 1.15F, 0.555F, 0.23F, 0.16F, 0.025F, -723724);
      О(var0, var1);
      method_36(var0, var1, -0.15F, 1.2F, 0.48F, 0.07F, 0.06F, 0.1F, -3399648);
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, int var6) {
      Matrix4f var7 = var0.last().pose();
      Vector3f var8 = new Vector3f(var2, var3, var4);

      for (int var9 = 0; var9 < 20; var9++) {
         double var10 = (Math.PI * 2) * (double)var9 / 20.0;
         double var12 = (Math.PI * 2) * (double)(var9 + 1) / 20.0;
         Е(
            var1,
            var7,
            var8,
            new Vector3f(var2, var3 + (float)Math.cos(var10) * var5, var4 + (float)Math.sin(var10) * var5),
            new Vector3f(var2, var3 + (float)Math.cos(var12) * var5, var4 + (float)Math.sin(var12) * var5),
            var6
         );
      }
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      for (int var8 = 0; var8 <= var7; var8++) {
         float var9 = (float)var8 / (float)var7;
         method_36(var0, var1, var2, var3 + (var5 - var3) * var9, var4 + (var6 - var4) * var9, 0.022F, 0.027F, 0.045F, (var8 & 1) == 0 ? -3955628 : -8952523);
      }
   }

   private boolean Х(Vec3 var1) {
      double var2 = this.field_36.y;
      SteppedCollisionMovement.Position var4 = SteppedCollisionMovement.moveVertical(
         this.method_415__ZjUCJuC6ioEUiMTV_Pqoi4vSf0AOGo8Lt_1hadzcw(), var1.y, this::Е
      );
      this.field_36 = new Vec3(var4.x(), var4.y(), var4.z());
      return Math.abs(this.field_36.y - var2 - var1.y) < 1.0E-6;
   }

   private void Е(PoseStack var1, VertexConsumer var2, float var3, boolean var4, boolean var5, float var6, float var7) {
      var1.pushPose();
      var1.translate(0.0F, 0.38F, var3);
      if (var4) {
         var1.mulPose(Axis.YP.rotationDegrees(-var7 * 28.0F));
      }

      var1.mulPose(Axis.XP.rotationDegrees(var6));
      var1.translate(0.0F, -0.38F, -var3);
      Е(var4, var5).draw(var1.last().pose(), var2);
      var1.popPose();
   }

   private static Vector3f[] Е(float var0, float var1, float var2, float var3) {
      return new Vector3f[]{Е(-var2, var1 - var3, var0), Е(var2, var1 - var3, var0), Е(var2, var1 + var3, var0), Е(-var2, var1 + var3, var0)};
   }

   private static void п(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      Matrix4f var9 = var0.last().pose();
      byte var10 = 8;
      byte var11 = 16;

      for (int var12 = 0; var12 < var10; var12++) {
         double var13 = (-Math.PI / 2) + Math.PI * (double)var12 / (double)var10;
         double var15 = (-Math.PI / 2) + Math.PI * (double)(var12 + 1) / (double)var10;

         for (int var17 = 0; var17 < var11; var17++) {
            double var18 = (Math.PI * 2) * (double)var17 / (double)var11;
            double var20 = (Math.PI * 2) * (double)(var17 + 1) / (double)var11;
            Vector3f var22 = Е(var2, var3, var4, var5, var6, var7, var13, var18);
            Vector3f var23 = Е(var2, var3, var4, var5, var6, var7, var13, var20);
            Vector3f var24 = Е(var2, var3, var4, var5, var6, var7, var15, var20);
            Vector3f var25 = Е(var2, var3, var4, var5, var6, var7, var15, var18);
            float var26 = 0.72F + 0.28F * (float)((Math.cos(var18) + 1.0) * 0.5);
            Е(var1, var9, var22, var23, var24, var25, method_32(var8, var26));
         }
      }
   }

   private static void Е(VertexConsumer var0, Matrix4f var1, Vector3f var2, int var3) {
      var0.addVertex(var1, var2.x, var2.y, var2.z).setColor(var3);
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, int var5) {
      Matrix4f var6 = var0.last().pose();
      byte var7 = 12;
      float var8 = -var2 / 2.0F;
      float var9 = var2 / 2.0F;
      Vector3f var10 = Е(0.0F, var8, 0.0F);
      Vector3f var11 = Е(0.0F, var9, 0.0F);

      for (int var12 = 0; var12 < var7; var12++) {
         double var13 = (Math.PI * 2) * (double)var12 / (double)var7;
         double var15 = (Math.PI * 2) * (double)(var12 + 1) / (double)var7;
         Vector3f var17 = Е((float)Math.cos(var13) * var3, var8, (float)Math.sin(var13) * var3);
         Vector3f var18 = Е((float)Math.cos(var15) * var3, var8, (float)Math.sin(var15) * var3);
         Vector3f var19 = Е((float)Math.cos(var13) * var4, var9, (float)Math.sin(var13) * var4);
         Vector3f var20 = Е((float)Math.cos(var15) * var4, var9, (float)Math.sin(var15) * var4);
         Е(var1, var6, var17, var18, var20, var19, method_32(var5, 0.7F + 0.3F * (float)((Math.cos(var13) + 1.0) * 0.5)));
         Е(var1, var6, var10, var18, var17, method_32(var5, 0.65F));
         Е(var1, var6, var11, var19, var20, var5);
      }
   }

   private static void п(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      var0.pushPose();

      try {
         var0.translate(var2, var3, var4);
         var0.mulPose(Axis.XP.rotationDegrees(90.0F));
         method_36(var0, var1, 0.0F, 0.0F, 0.0F, var5, var6, var7);
      } finally {
         var0.popPose();
      }
   }

   private void ЬР() {
      Vec3 var1 = this.О(0.5, 0.84, -0.91);
      double var2 = Math.toRadians((double)this.х衣);
      MC.level.addParticle(ParticleTypes.LARGE_SMOKE, var1.x, var1.y, var1.z, Math.cos(var2) * 0.035, 0.018, Math.sin(var2) * 0.035);
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4) {
      double var5 = Math.toRadians((double)var3);

      for (int var7 = -1; var7 <= 1; var7++) {
         var0.pushPose();

         try {
            float var8 = var3 + (float)(var7 == 0 ? 0 : (var7 > 0 ? 4 : -4));
            double var9 = Math.toRadians((double)var8);
            var0.translate(
               (double)((float)var7 * 0.058F), 0.38F + Math.cos(var9) * (double)(var4 + 0.076F), (double)var2 + Math.sin(var9) * (double)(var4 + 0.076F)
            );
            var0.mulPose(Axis.XP.rotationDegrees(var8));
            method_36(var0, var1, 0.0F, 0.0F, 0.0F, var7 == 0 ? 0.065F : 0.052F, 0.04F, var7 == 0 ? 0.115F : 0.09F, var7 == 0 ? -15395047 : -15724012);
         } finally {
            var0.popPose();
         }
      }
   }

   public static void Е(AvatarRenderState var0, boolean var1, float var2) {
      Ея.remove(var0);
      if (var1 && field_41d__CarModule_axx9iv != null && field_41d__CarModule_axx9iv.isEnabled() && field_41d__CarModule_axx9iv.ЩБ) {
         var0.isPassenger = true;
         var0.isCrouching = false;
         var0.isFallFlying = false;
         var0.isVisuallySwimming = false;
         var0.walkAnimationSpeed = 0.0F;
         var0.walkAnimationPos = 0.0F;
         var0.bodyRot = Mth.rotLerp(var2, field_41d__CarModule_axx9iv.хХ, field_41d__CarModule_axx9iv.х衣);
         var0.yRot = Mth.clamp(Mth.wrapDegrees(Mth.rotLerp(var2, MC.player.yRotO, MC.player.getYRot()) - var0.bodyRot), -80.0F, 80.0F);
         Ея.put(var0, var2);
      }
   }

   private boolean к(Vec3 var1) {
      Vec3 var2 = this.field_36;
      SteppedCollisionMovement.Position var3 = SteppedCollisionMovement.moveHorizontal(
         this.method_415__ZjUCJuC6ioEUiMTV_Pqoi4vSf0AOGo8Lt_1hadzcw(), var1.x, var1.z, this::Е
      );
      this.field_36 = new Vec3(var3.x(), var3.y(), var3.z());
      if (this.field_36.y > var2.y + 0.01) {
         this.Нв = 0.0;
      }

      return Math.hypot(this.field_36.x - var2.x, this.field_36.z - var2.z) > 1.0E-4;
   }

   private boolean Щ(Vec3 var1) {
      for (double var5 : new double[]{-0.68, 0.0, 0.68}) {
         double var7 = Math.toRadians((double)this.х衣);
         Vec3 var9 = var1.add(-Math.sin(var7) * var5, 0.0, Math.cos(var7) * var5);
         if (!MC.level.noCollision(MC.player, new AABB(var9.x - 0.38, var9.y + 0.04, var9.z - 0.38, var9.x + 0.38, var9.y + 1.28, var9.z + 0.38))) {
            return false;
         }
      }

      return true;
   }

   public static void п(AvatarRenderState var0, PoseStack var1) {
      if (Ея.containsKey(var0) && field_41d__CarModule_axx9iv != null && field_41d__CarModule_axx9iv.isEnabled() && field_41d__CarModule_axx9iv.ЩБ) {
         float var2 = Ея.get(var0);
         float var3 = Mth.rotLerp(var2, field_41d__CarModule_axx9iv.хХ, field_41d__CarModule_axx9iv.х衣);
         float var4 = Mth.lerp(var2, field_41d__CarModule_axx9iv.хС, field_41d__CarModule_axx9iv.хб)
            - Mth.lerp(var2, field_41d__CarModule_axx9iv.х3, field_41d__CarModule_axx9iv.х_);
         float var5 = Mth.lerp(var2, field_41d__CarModule_axx9iv.хИ, field_41d__CarModule_axx9iv.хд);
         Vec3 var6 = field_41d__CarModule_axx9iv.localToWorld(new Vector3f(0.0F, 1.18F, -0.28F), var2);
         Vector3f var7 = new Vector3f((float)(var6.x - var0.x), (float)(var6.y - 0.75 - var0.y), (float)(var6.z - var0.z))
            .rotateY((float)Math.toRadians((double)(var3 - 180.0F)));
         var1.translate(var7.x, var7.y, var7.z);
         var1.translate(0.0F, 0.75F, 0.0F);
         var1.mulPose(Axis.ZP.rotationDegrees(-var5));
         var1.mulPose(Axis.XP.rotationDegrees(-var4));
         var1.translate(0.0F, -0.75F, 0.0F);
      }
   }

   private void Ьэ() {
      if (this.isEnabled()) {
         if (MC.player != null && MC.level != null) {
            if (this.O != MC.level || this.Т != MC.player) {
               this.stopStuntAudio();
               this.ЩК = false;
               this.Т = MC.player;
               this.ЩБ = false;
               this.ю = null;
               this.field_36 = null;
               this.O = MC.level;
               this.Ь诶();
            }

            if (this.Щ诶 && this.ЩБ) {
               this.Щ诶 = false;
               if (this.ЩЫ) {
                  this.ю = MC.player.position();
               } else {
                  this.field_36 = MC.player.position();
                  this.field_38 = this.field_36;
                  this.Нж = 0.0;
                  this.Нв = 0.0;
               }
            }

            if (this.ЩБ && this.ЩЫ != this.visualOnlySetting.getValue()) {
               this.ЬЪ();
            }

            if (this.ЩБ) {
               boolean var1 = MC.options.keyJump.isDown();
               if (var1 && !this.Щ西) {
                  this.ЬЪ();
               }

               this.Щ西 = var1;
            } else {
               this.Щ西 = MC.options.keyJump.isDown();
            }

            if (this.field_36 != null) {
               this.field_38 = this.field_36;
               this.ху = this.х0;
               this.хХ = this.х衣;
               this.хн = this.х1;
               this.хС = this.хб;
               this.хИ = this.хд;
               this.хк = this.х9;
               this.х3 = this.х_;
               this.Ьб();
               if (this.ЩБ) {
                  this.ЬМ();
               }
            }
         } else {
            this.stopStuntAudio();
            this.ЩБ = false;
            this.field_36 = null;
            this.Т = null;
            this.O = null;
         }
      }
   }

   private void Ьб() {
      boolean var1 = this.ЩБ && MC.options.keyShift.isDown();
      if (var1 != this.ЩК) {
         this.ЩК = var1;
         if (this.ЩК) {
            this.stuntAudio = CarStuntAudio.start();
         } else {
            this.stopStuntAudio();
         }
      }

      this.х_ = this.х_ + ((this.ЩК ? 30.0F : 0.0F) - this.х_) * (this.ЩК ? 0.2F : 0.35F);
      float var2 = this.ЩБ ? (MC.options.keyUp.isDown() ? 1.0F : 0.0F) - (MC.options.keyDown.isDown() ? 1.0F : 0.0F) : 0.0F;
      float var3 = this.ЩБ ? (MC.options.keyRight.isDown() ? 1.0F : 0.0F) - (MC.options.keyLeft.isDown() ? 1.0F : 0.0F) : 0.0F;
      this.х1 = this.х1 + (var3 - this.х1) * 0.55F;
      if (Math.abs(this.х1) < 0.01F) {
         this.х1 = 0.0F;
      }

      if (this.х1 != 0.0F && Math.abs(this.Нж) > 0.05) {
         float var4 = this.х衣;
         double var5 = Math.min(Math.abs(this.Нж) / (this.ЩК ? 18.0 : 13.0), 1.0);
         double var7 = Math.min(Math.abs(this.Нж) / 2.0, 1.0);
         double var9 = ((this.ЩК ? 4.5 : 6.0) - var5 * 1.4) * var7;
         this.х衣 = this.х衣 + (float)((double)this.х1 * var9 * Math.signum(this.Нж));
         if (!this.Щ(this.field_36)) {
            this.х衣 = var4;
         }
      }

      double var20 = this.Нж;
      double var6 = (double)var2 * (this.ЩК ? 18.0 : 13.0);
      double var8 = var2 == 0.0F ? 1.8 : 1.0;
      this.Нж = this.Нж + Math.max(-var8, Math.min(var8, var6 - this.Нж));
      if (Math.abs(this.Нж) < 0.01) {
         this.Нж = 0.0;
      }

      if (this.Нж != 0.0) {
         double var10 = this.Нж / 20.0;
         Vec3 var12 = this.field_36;
         boolean var13 = this.к(Vec3.directionFromRotation(0.0F, this.х衣).scale(var10));
         double var14 = this.field_36.subtract(var12).horizontalDistance() * Math.signum(var10);
         if (!var13) {
            this.Нж = 0.0;
         }

         this.х0 = this.х0 - (float)Math.toDegrees(var14 / 0.35);
      }

      double var21 = this.Нв;
      this.Нв = Math.max(this.Нв - 1.6, -30.0);
      if (!this.Х(new Vec3(0.0, this.Нв / 20.0, 0.0))) {
         this.Нв = 0.0;
      }

      boolean var22 = this.method_36_35();
      double var23 = this.О(this.Е(0.0, 0.0, 0.72));
      double var15 = this.О(this.Е(0.0, 0.0, -0.72));
      float var17 = Double.isFinite(var23) && Double.isFinite(var15) ? (float)(-Math.toDegrees(Math.atan2(var23 - var15, 1.44))) : 0.0F;
      float var18 = (float)Mth.clamp((this.Нж - var20) * 2.5, -5.0, 5.0);
      this.хб = this.хб + (var17 - var18 - this.хб) * 0.3F;
      this.хд = this.хд + (-this.х1 * Math.min((float)Math.abs(this.Нж) / 13.0F, 1.0F) * 14.0F - this.хд) * 0.25F;
      float var19 = var22 ? (float)Math.min(0.09, Math.abs(var21) * 0.012) : -0.025F;
      this.х9 = this.х9 + (var19 - this.х9) * 0.45F;
      if (var22 && Math.abs(this.Нж) > 0.1) {
         this.х9 = this.х9 + (float)Math.sin((double)this.х0 * 0.07) * 0.004F;
      }

      if (this.ЩБ && this.хо++ % 2 == 0) {
         this.ЬР();
      }
   }

   private static void Ф(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      Е(var0, var1, var2, var3, var4, var5, var6, var7, 24, 6);
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float var2, float var3, float[] var4, float[] var5, int var6) {
      Matrix4f var7 = var0.last().pose();

      for (int var8 = 1; var8 < var4.length - 1; var8++) {
         Е(var1, var7, Е(var2, var4[0], var5[0]), Е(var2, var4[var8 + 1], var5[var8 + 1]), Е(var2, var4[var8], var5[var8]), method_32(var6, 0.78F));
         Е(var1, var7, Е(var3, var4[0], var5[0]), Е(var3, var4[var8], var5[var8]), Е(var3, var4[var8 + 1], var5[var8 + 1]), var6);
      }

      for (int var10 = 0; var10 < var4.length; var10++) {
         int var9 = (var10 + 1) % var4.length;
         Е(
            var1,
            var7,
            Е(var2, var4[var10], var5[var10]),
            Е(var3, var4[var10], var5[var10]),
            Е(var3, var4[var9], var5[var9]),
            Е(var2, var4[var9], var5[var9]),
            method_32(var6, 0.7F + 0.04F * (float)var10)
         );
      }
   }

   private static void applyArmPose(ModelPart part, CarPoseGeometry.ArmPose pose) {
      part.setPos(pose.x(), pose.y(), pose.z());
      part.setRotation(pose.pitch(), 0.0F, pose.roll());
      part.xScale = part.zScale = 1.0F;
      part.yScale = pose.lengthScale();
   }

   private static void Е(PoseStack var0, VertexConsumer var1, float[] var2, float[] var3, float[] var4, float[] var5, int var6) {
      Matrix4f var7 = var0.last().pose();

      for (int var8 = 0; var8 < var2.length - 1; var8++) {
         Vector3f[] var9 = Е(var2[var8], var3[var8], var4[var8], var5[var8]);
         Vector3f[] var10 = Е(var2[var8 + 1], var3[var8 + 1], var4[var8 + 1], var5[var8 + 1]);
         Е(var1, var7, var9[0], var9[1], var10[1], var10[0], method_32(var6, 0.76F));
         Е(var1, var7, var9[1], var9[2], var10[2], var10[1], var6);
         Е(var1, var7, var9[2], var9[3], var10[3], var10[2], method_32(var6, 0.9F));
         Е(var1, var7, var9[3], var9[0], var10[0], var10[3], method_32(var6, 0.68F));
      }

      Vector3f[] var11 = Е(var2[0], var3[0], var4[0], var5[0]);
      int var12 = var2.length - 1;
      Vector3f[] var13 = Е(var2[var12], var3[var12], var4[var12], var5[var12]);
      Е(var1, var7, var11[3], var11[2], var11[1], var11[0], method_32(var6, 0.82F));
      Е(var1, var7, var13[0], var13[1], var13[2], var13[3], method_32(var6, 0.72F));
   }

   private static CarModule.MeshData method_415__CarModule_C_59fxdYCZqHUzk17J_1axsrb8() {
      if (必 == null) {
         CarModule.ColoredVertexCollector var0 = new CarModule.ColoredVertexCollector();
         Е(new PoseStack(), var0);
         必 = var0.build();
      }

      return 必;
   }

   private boolean method_36_36() {
      if (this.field_36 != null && MC.player != null) {
         Vec3 var1 = MC.player.getEyePosition();
         Vec3 var2 = var1.add(MC.player.getViewVector(1.0F).scale(6.0));
         AABB var3 = new AABB(-0.58, -0.05, -1.12, 0.58, 1.38, 1.12);
         return var3.clip(this.п(var1), this.п(var2)).isPresent();
      } else {
         return false;
      }
   }

   private static void method_36(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      Matrix4f var8 = var0.last().pose();
      byte var9 = 12;
      float var10 = var3 - var5 / 2.0F;
      float var11 = var3 + var5 / 2.0F;
      Vector3f var12 = Е(var2, var10, var4);
      Vector3f var13 = Е(var2, var11, var4);

      for (int var14 = 0; var14 < var9; var14++) {
         double var15 = (Math.PI * 2) * (double)var14 / (double)var9;
         double var17 = (Math.PI * 2) * (double)(var14 + 1) / (double)var9;
         Vector3f var19 = Е(var2 + (float)Math.cos(var15) * var6, var10, var4 + (float)Math.sin(var15) * var6);
         Vector3f var20 = Е(var2 + (float)Math.cos(var17) * var6, var10, var4 + (float)Math.sin(var17) * var6);
         Vector3f var21 = Е(var19.x, var11, var19.z);
         Vector3f var22 = Е(var20.x, var11, var20.z);
         int var23 = method_32(var7, 0.72F + 0.28F * (float)((Math.cos(var15) + 1.0) * 0.5));
         Е(var1, var8, var19, var20, var22, var21, var23);
         Е(var1, var8, var12, var20, var19, method_32(var7, 0.68F));
         Е(var1, var8, var13, var21, var22, var7);
      }
   }

   private void з(WorldRenderEvent var1) {
      if (this.isEnabled() && MC.player != null && this.O == MC.level && this.Т == MC.player) {
         if (this.field_36 == null) {
            this.Ь诶();
         }

         if (this.field_36 != null) {
            float var2 = var1.getPartialTick();
            Vec3 var3 = this.field_38 == null ? this.field_36 : this.field_38.lerp(this.field_36, (double)var2);
            float var4 = this.ху + (this.х0 - this.ху) * var2;
            float var5 = Mth.rotLerp(var2, this.хХ, this.х衣);
            float var6 = this.хн + (this.х1 - this.хн) * var2;
            double var7 = var1.getCameraPosition().distanceToSqr(var3);
            if (!(var7 > 4096.0)) {
               PoseStack var9 = var1.getPoseStack();
               if (var9 != null) {
                  com.mojang.blaze3d.vertex.PoseStack.Pose var10 = var9.last();
                  var9.pushPose();

                  try {
                     Vec3 var11 = var1.getCameraPosition();
                     var9.translate(var3.x - var11.x, var3.y - var11.y, var3.z - var11.z);
                     var9.mulPose(Axis.YP.rotationDegrees(-var5));
                     float var12 = Mth.lerp(var2, this.хИ, this.хд);
                     float var13 = Mth.lerp(var2, this.хС, this.хб) - Mth.lerp(var2, this.х3, this.х_);
                     var9.translate(0.0F, -Mth.lerp(var2, this.хк, this.х9), 0.0F);
                     var9.mulPose(Axis.ZP.rotationDegrees(var12));
                     if (var13 != 0.0F) {
                        var9.translate(0.0F, 0.38F, -0.72F);
                        var9.mulPose(Axis.XP.rotationDegrees(var13));
                        var9.translate(0.0F, -0.38F, 0.72F);
                     }

                     WorldRenderBuffers var14 = var1.getBuffers();
                     VertexConsumer var15 = var14.getBuffer(field_41d__RenderType_h4mr4j);
                     boolean var16 = var7 < 625.0;
                     Е(var16).draw(var9.last().pose(), var15);
                     var9.pushPose();
                     var9.translate(0.0F, 1.21F, 0.49F);
                     var9.mulPose(Axis.YP.rotationDegrees(-var6 * 28.0F));
                     var9.translate(0.0F, -1.21F, -0.49F);
                     method_415__CarModule_C_59fxdYCZqHUzk17J_1axsrb8().draw(var9.last().pose(), var15);
                     var9.popPose();
                     this.Е(var9, var15, -0.72F, false, var16, var4, var6);
                     this.Е(var9, var15, 0.72F, true, var16, var4, var6);
                     if (var14 instanceof WorldRenderBuffers.Buffer var17) {
                        var17.flush(field_41d__RenderType_h4mr4j);
                     }
                  } finally {
                     while (var9.last() != var10) {
                        var9.popPose();
                     }
                  }
               }
            }
         }
      }
   }

   private static Vector3f Е(float var0, float var1, float var2, float var3, float var4, double var5, double var7) {
      float var9 = var3 + var4 * (float)Math.cos(var7);
      return new Vector3f(var0 + var4 * (float)Math.sin(var7), var1 + var9 * (float)Math.cos(var5), var2 + var9 * (float)Math.sin(var5));
   }

   public CarModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.handsOnSteeringWheelSetting = new BooleanSetting(Нйю, true);
      this.inputKeyEventListener = var1 -> {
         if (!BotWorldContexts.isBackgroundContext()
            && MC.player != null
            && MC.level != null
            && MC.gui.screen() == null
            && var1.getKeyCode() == 1
            && var1.getAction() == 1) {
            if (this.ЩБ) {
               this.ЬЪ();
            } else if (this.method_36_36()) {
               this.ю = MC.player.position();
               this.ЩЫ = this.visualOnlySetting.getValue();
               this.ЩБ = true;
            }
         }
      };
      this.packetSendEventListener = var1 -> {
         if (!BotWorldContexts.isBackgroundContext()
            && this.ЩБ
            && this.Т == MC.player
            && this.O == MC.level
            && this.ЩЫ
            && var1.getPacket() instanceof ServerboundMovePlayerPacket var2
            && var2.hasPosition()) {
            var1.setCancelled(true);
         }
      };
      this.packetReceiveEventListener = var1 -> {
         if (!BotWorldContexts.isBackgroundContext()
            && this.ЩБ
            && this.Т == MC.player
            && this.O == MC.level
            && var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.Щ诶 = true;
         }
      };
      this.movementInputEventListener = var1 -> {
         if (this.ЩБ && this.Т == MC.player && !BotWorldContexts.isBackgroundContext()) {
            var1.setForwardImpulse(0.0F);
            var1.setLeftImpulse(0.0F);
            var1.setForwardPressed(false);
            var1.setBackwardPressed(false);
            var1.setLeftPressed(false);
            var1.setRightPressed(false);
            var1.setJumping(false);
            var1.setSneaking(false);
            var1.setSprinting(false);
         }
      };
      this.playerMoveEventListener = var1 -> {
         if (this.ЩБ && this.Т == MC.player && !BotWorldContexts.isBackgroundContext()) {
            var1.setMovement(Vec3.ZERO);
         }
      };
      this.worldRenderEventListener = this::з;
      field_41d__CarModule_axx9iv = this;
      this.addSettings(new Setting[]{this.visualOnlySetting, this.handsOnSteeringWheelSetting});
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.Ьэ());
   }

   private static void method_36(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      Matrix4f var9 = var0.last().pose();
      float var10 = var2 - var5 / 2.0F;
      float var11 = var2 + var5 / 2.0F;
      float var12 = var3 - var6 / 2.0F;
      float var13 = var3 + var6 / 2.0F;
      float var14 = var4 - var7 / 2.0F;
      float var15 = var4 + var7 / 2.0F;
      Vector3f var16 = Е(var10, var12, var14);
      Vector3f var17 = Е(var11, var12, var14);
      Vector3f var18 = Е(var11, var13, var14);
      Vector3f var19 = Е(var10, var13, var14);
      Vector3f var20 = Е(var10, var12, var15);
      Vector3f var21 = Е(var11, var12, var15);
      Vector3f var22 = Е(var11, var13, var15);
      Vector3f var23 = Е(var10, var13, var15);
      Е(var1, var9, var16, var17, var18, var19, method_32(var8, 0.72F));
      Е(var1, var9, var21, var20, var23, var22, method_32(var8, 0.86F));
      Е(var1, var9, var20, var16, var19, var23, method_32(var8, 0.78F));
      Е(var1, var9, var17, var21, var22, var18, method_32(var8, 0.92F));
      Е(var1, var9, var19, var18, var22, var23, var8);
      Е(var1, var9, var20, var21, var17, var16, method_32(var8, 0.62F));
   }

   private SteppedCollisionMovement.Position method_415__ZjUCJuC6ioEUiMTV_Pqoi4vSf0AOGo8Lt_1hadzcw() {
      return new SteppedCollisionMovement.Position(this.field_36.x, this.field_36.y, this.field_36.z);
   }

   private static CarModule.MeshData Е(boolean var0, boolean var1) {
      CarModule.MeshData var2 = var0 ? (var1 ? Щ : а) : (var1 ? с : х);
      if (var2 != null) {
         return var2;
      } else {
         CarModule.ColoredVertexCollector var3 = new CarModule.ColoredVertexCollector();
         Е(new PoseStack(), var3, var0 ? 0.72F : -0.72F, var0, var1);
         var2 = var3.build();
         if (var0) {
            if (var1) {
               Щ = var2;
            } else {
               а = var2;
            }
         } else if (var1) {
            с = var2;
         } else {
            х = var2;
         }

         return var2;
      }
   }

   private static void Е(ModelPart var0, ModelPart var1, boolean var2, com.mojang.blaze3d.vertex.PoseStack.Pose var3, VertexConsumer var4, int var5) {
      PartPose var6 = var0.storePose();
      PartPose var7 = var1.storePose();
      boolean var8 = var0.visible;
      boolean var9 = var1.visible;
      PoseStack var10 = new PoseStack();
      var10.mulPose(var3.pose());

      try {
         var0.resetPose();
         var0.setPos(0.0F, 0.0F, 0.0F);
         var0.setRotation(0.0F, 0.0F, 0.0F);
         var0.xScale = var0.yScale = var0.zScale = 1.0F;
         var0.visible = true;
         int var11 = OverlayTexture.NO_OVERLAY;
         var0.render(var10, var4, var5, var11);
         if (var2) {
            Е(var0, var1);
            var1.visible = true;
            var1.render(var10, var4, var5, var11);
         }
      } finally {
         var0.loadPose(var6);
         var1.loadPose(var7);
         var0.visible = var8;
         var1.visible = var9;
      }
   }

   private void ЬМ() {
      Vec3 var1 = this.ЩЫ ? this.О(0.0, 1.18F, -0.28F).add(0.0, -0.75, 0.0) : this.field_36;
      MC.player.setPos(var1.x, var1.y, var1.z);
      MC.player.setDeltaMovement(Vec3.ZERO);
      MC.player.yBodyRot = this.х衣;
      MC.player.setPose(Pose.SITTING);
      MC.player.setOnGround(this.method_36_35());
      if (!this.ЩЫ) {
         this.ю = var1;
      }
   }

   private boolean Е(SteppedCollisionMovement.Position var1) {
      return this.Щ(new Vec3(var1.x(), var1.y(), var1.z()));
   }

   private Vec3 О(double var1, double var3, double var5) {
      Vector3f var7 = CarPoseGeometry.transformLocalPosition(new Vector3f((float)var1, (float)var3, (float)var5), this.хб - this.х_, this.хд, this.х9);
      return this.Е((double)var7.x, (double)var7.y, (double)var7.z);
   }

   private static void Е(VertexConsumer var0, Matrix4f var1, Vector3f var2, Vector3f var3, Vector3f var4, Vector3f var5, int var6) {
      Е(var0, var1, var2, var3, var4, var6);
      Е(var0, var1, var2, var4, var5, var6);
   }

   private static void Е(ModelPart var0, ModelPart var1) {
      var1.loadPose(var0.storePose());
      var1.xScale = var0.xScale;
      var1.yScale = var0.yScale;
      var1.zScale = var0.zScale;
   }

   @Override
   public void onEnable() {
      this.Т = MC.player;
      this.O = MC.level;
      this.ЩБ = false;
      this.Щ西 = false;
      this.ЩК = false;
      this.х_ = 0.0F;
      this.х0 = 0.0F;
      this.ху = 0.0F;
      this.Нв = 0.0;
      this.Нж = 0.0;
      this.хо = 0;
      this.х1 = 0.0F;
      this.хн = 0.0F;
      this.хб = this.хС = this.хд = this.хИ = 0.0F;
      this.х9 = this.хк = this.х3 = 0.0F;
      this.Щ诶 = false;
      this.Ь诶();
      super.onEnable();
   }

   public boolean method_36_424() {
      return this.ЩБ;
   }

   private static void О(PoseStack var0, VertexConsumer var1) {
      int var2 = -15592426;
      float var3 = 0.572F;
      method_36(var0, var1, -0.065F, 1.15F, var3, 0.018F, 0.105F, 0.012F, var2);
      method_36(var0, var1, -0.005F, 1.15F, var3, 0.018F, 0.105F, 0.012F, var2);
      method_36(var0, var1, -0.035F, 1.202F, var3, 0.075F, 0.016F, 0.012F, var2);
      method_36(var0, var1, -0.035F, 1.098F, var3, 0.075F, 0.016F, 0.012F, var2);
      method_36(var0, var1, 0.065F, 1.15F, var3, 0.018F, 0.12F, 0.012F, var2);
      method_36(var0, var1, 0.045F, 1.197F, var3, 0.045F, 0.016F, 0.012F, var2);
      method_36(var0, var1, 0.065F, 1.092F, var3, 0.065F, 0.016F, 0.012F, var2);
   }

   private static int method_32(int var0, float var1) {
      int var2 = Math.min(255, Math.round((float)(var0 >> 16 & 0xFF) * var1));
      int var3 = Math.min(255, Math.round((float)(var0 >> 8 & 0xFF) * var1));
      int var4 = Math.min(255, Math.round((float)(var0 & 0xFF) * var1));
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   private void Ь诶() {
      if (MC.player != null && MC.level != null) {
         this.х衣 = MC.player.getYRot();
         HitResult var1 = MC.player.pick(6.0, 1.0F, false);
         if (var1.getType() == Type.BLOCK) {
            this.field_36 = var1.getLocation().add(0.0, 0.04, 0.0);
         } else {
            Vec3 var2 = Vec3.directionFromRotation(0.0F, this.х衣);
            this.field_36 = MC.player.position().add(var2.scale(3.0));
         }

         this.field_38 = this.field_36;
         this.хХ = this.х衣;
      }
   }

   private static void О(PoseStack var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      var0.pushPose();

      try {
         var0.translate(var2, var3, var4);
         var0.mulPose(Axis.ZP.rotationDegrees(90.0F));
         method_36(var0, var1, 0.0F, 0.0F, 0.0F, var5, var6, var7);
      } finally {
         var0.popPose();
      }
   }

   private static final class ColoredVertexCollector implements VertexConsumer {
      private float[] field_35 = new float[12288];
      private int[] ж = new int[4096];
      private int Пи;
      private float Пщ;
      private float П7;
      private float Пl;

      public VertexConsumer setUv2(int var1, int var2) {
         return this;
      }

      private void ensureCapacity() {
         if (this.Пи >= this.ж.length) {
            int[] var1 = new int[this.ж.length * 2];
            float[] var2 = new float[this.field_35.length * 2];
            System.arraycopy(this.ж, 0, var1, 0, this.ж.length);
            System.arraycopy(this.field_35, 0, var2, 0, this.field_35.length);
            this.ж = var1;
            this.field_35 = var2;
         }
      }

      public VertexConsumer setLineWidth(float var1) {
         return this;
      }

      public VertexConsumer setNormal(float var1, float var2, float var3) {
         return this;
      }

      public VertexConsumer setUv1(int var1, int var2) {
         return this;
      }

      public VertexConsumer setUv(float var1, float var2) {
         return this;
      }

      public VertexConsumer addVertex(float var1, float var2, float var3) {
         this.Пщ = var1;
         this.П7 = var2;
         this.Пl = var3;
         return this;
      }

      private CarModule.MeshData build() {
         float[] var1 = new float[this.Пи * 3];
         int[] var2 = new int[this.Пи];
         System.arraycopy(this.field_35, 0, var1, 0, var1.length);
         System.arraycopy(this.ж, 0, var2, 0, this.Пи);
         return new CarModule.MeshData(var1, var2);
      }

      public VertexConsumer setColor(int var1) {
         return this.setColor(var1 >> 16 & 0xFF, var1 >> 8 & 0xFF, var1 & 0xFF, var1 >>> 24);
      }

      public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
         this.ensureCapacity();
         int var5 = this.Пи * 3;
         this.field_35[var5] = this.Пщ;
         this.field_35[var5 + 1] = this.П7;
         this.field_35[var5 + 2] = this.Пl;
         this.ж[this.Пи++] = var4 << 24 | var1 << 16 | var2 << 8 | var3;
         return this;
      }
   }

   private static record MeshData(float[] positions, int[] colors) {
      private void draw(Matrix4f var1, VertexConsumer var2) {
         int var3 = 0;

         for (int sx = 0; var3 < this.positions.length; sx++) {
            var2.addVertex(var1, this.positions[var3], this.positions[var3 + 1], this.positions[var3 + 2]).setColor(this.colors[sx]);
            var3 += 3;
         }
      }
   }
}
