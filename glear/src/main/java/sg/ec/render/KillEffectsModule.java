package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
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
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public class KillEffectsModule extends Module {
   private static KillEffectsModule field_41d__KillEffectsModule_mx1hfe;
   private static final String MODULE_NAME = new String("KillEffects");
   private static final String MODULE_DESCRIPTION = new String("Эффекты при убийстве и тотеме");
   private static final String ЗЩЮ = new String("Режим");
   private static final String ЗЩъ = new String("Фраг");
   private static final String ЗЩЛ = new String("Души");
   private static final String ЗЩO = new String("Волна");
   private static final String ЗЩТ = new String("Молния");
   private static final String ЗЩЧ = new String("Без мобов");
   private static final long ЩO = 2500L;
   private final ModeSetting modeSetting = new ModeSetting(ЗЩЮ, new SettingOption(ЗЩъ), new SettingOption(ЗЩЛ), new SettingOption(ЗЩO), new SettingOption(ЗЩТ));
   private final BooleanSetting excludeMobsSetting = new BooleanSetting(ЗЩЧ, true);
   private final BooleanSetting totemEffectSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting colorSetting;
   private final SliderSetting sizeSetting;
   private final SliderSetting durationSetting;
   private final SliderSetting densitySetting;
   private final List<KillEffectsModule.TargetState> ЕВ;
   private final List<KillEffectsModule.SparkParticle> ЕЬ;
   private final List<KillEffectsModule.SoulParticle> ЕУ;
   private final List<KillEffectsModule.FlashParticle> Еб;
   private final List<KillEffectsModule.BurstParticle> ЕС;
   private final Set<Integer> field_411__Set_i9etj6;
   private final Set<Integer> field_897f__Set_i9etj6;
   private float ф必;
   private float фП;
   private float фф;
   private float фл;
   private boolean ау;
   private boolean аI;
   private LivingEntity з;
   private int фр;
   private long ЩТ;
   private final RenderPipeline Е1;
   private final RenderPipeline Ен;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String ЗЩв = new String("Эффект тотема");
   private static final String ЗЩж = new String("Авто цвет под тему");
   private static final String ЗЩщ = new String("Цвет");
   private static final int ЗЩ7 = -8585238;
   private static final String ЗЩl = new String("Размер");
   private static final float ЗЩо = 0.4F;
   private static final float ЗЩЪ = 0.05F;
   private static final String ЗЩй = new String("Длительность");
   private static final float ЗЩЯ = 1.8F;
   private static final float ЗЩЦ = 0.6F;
   private static final float ЗЩ4 = 4.0F;
   private static final float ЗЩя = 0.1F;
   private static final String ЗЩ5 = new String("Плотность");
   private static final float ЗЩэ = 0.4F;
   private static final float ЗЩ2 = 0.1F;
   private static final String ЗЩ6 = new String("dimasik/kill_effects");
   private static final String ЗЩ8 = new String("dead_chams");
   private static final String ЗЩю = new String("dead_chams");
   private static final String ЗЩм = new String("Sampler0");
   private static final String ЗЩь = new String("dimasik/kill_effects_overlay");
   private static final String ЗЩи = new String("dead_chams");
   private static final String ЗЩе = new String("dead_chams");
   private static final String ЗЩМ = new String("Sampler0");
   private static final String ЗЩч = new String("Фраг");
   private static final float ЗЩп = 6.0F;
   private static final float ЗЩЫ = 0.45F;
   private static final double ЗЩ诶 = 100.0;
   private static final long ЗЩБ = 300L;
   private static final float ЗЩ西 = 0.8F;
   private static final String ЗЩК = new String("Фраг");
   private static final float ЗЩ弟 = 0.2F;
   private static final float ЗЩО = 0.2F;
   private static final float ЗЩВ = 0.06F;
   private static final float ЗЩЬ = 0.998F;
   private static final float ЗЩУ = 2400.0F;
   private static final float ЗЩб = 2.4F;
   private static final float ЗЩС = 320.0F;
   private static final float ЗЩд = 3.2F;
   private static final float ЗЩИ = 0.035F;
   private static final float ЗЩ9 = 0.01F;
   private static final float ЗЩк = 0.06F;
   private static final float ЗЩ3 = 0.97F;
   private static final float ЗЩ衣 = 0.04F;
   private static final float ЗЩХ = 0.01F;
   private static final float ЗЩ1 = 0.35F;
   private static final long ЗЩн = 180L;
   private static final String ЗЩ_ = new String("Фраг");
   private static final float ЗЩ0 = 0.5F;
   private static final float ЗЩу = 0.55F;
   private static final float ЗЩI = 0.99F;
   private static final float ЗЩы = 0.12F;
   private static final long ЗЩш = 80L;
   private static final float ЗЩц = 180.0F;
   private static final float ЗаЕ = 1.6F;
   private static final float ЗаЗ = 520.0F;
   private static final float ЗаН = 2.8F;
   private static final String ЗаЩ = new String("Фраг");
   private static final float Заа = 0.1F;
   private static final float Зас = 0.35F;
   private static final float Зах = 0.75F;
   private static final long За必 = 220L;
   private static final float ЗаП = 900.0F;
   private static final float Заф = 2800.0F;
   private static final float Зал = 3.5F;
   private static final float ЗаД = 0.95F;
   private static final float ЗаШ = 0.1F;
   private static final double ЗаР = 0.5;
   private static final double Заз = 180.0 / Math.PI;
   private static final float Зар = 90.0F;
   private static final double ЗаГ = 180.0 / Math.PI;
   private static final float Зат = 7.0F;
   private static final float ЗаА = 20.0F;
   private static final float Заг = 1.5F;
   private static final float ЗаЖ = 0.35F;
   private static final float ЗаЭ = 0.5F;
   private static final float ЗаЙ = 4.0F;
   private static final double ЗаФ = 0.45;
   private static final float ЗаЮ = 0.4F;
   private static final float Заъ = 1.4F;
   private static final float ЗаЛ = 360.0F;
   private static final float ЗаO = 0.3F;
   private static final float ЗаТ = 40.0F;
   private static final float ЗаЧ = 0.8F;
   private static final float Зав = 0.5F;
   private static final String Заж = new String("Души");
   private static final String Защ = new String("Волна");
   private static final String За7 = new String("Молния");
   private static final float Заl = 28.0F;
   private static final double Зао = 0.5;
   private static final double ЗаЪ = 1.4;
   private static final double Зай = 0.5;
   private static final double ЗаЯ = 1.4;
   private static final double ЗаЦ = 0.5;
   private static final double За4 = 0.02;
   private static final double Зая = 0.04;
   private static final double За5 = 0.06;
   private static final double Заэ = 0.5;
   private static final double За2 = 0.02;
   private static final float За6 = 0.35F;
   private static final float За8 = 0.45F;
   private static final float Заю = 0.85F;
   private static final float Зам = 0.4F;
   private static final float Заь = (float) (Math.PI * 2);
   private static final double Заи = 0.05;
   private static final float Зае = 2.4F;
   private static final float ЗаМ = 700.0F;
   private static final double Зач = 0.05;
   private static final float Зап = 1.6F;
   private static final float ЗаЫ = 550.0F;
   private static final long За诶 = 80L;
   private static final float ЗаБ = 40.0F;
   private static final double За西 = (float) (Math.PI * 2);
   private static final double ЗаК = 0.08;
   private static final double За弟 = 0.14;
   private static final double ЗаО = 0.2;
   private static final double ЗаВ = 0.2;
   private static final double ЗаЬ = 0.5;
   private static final double ЗаУ = 0.2;
   private static final double Заб = 0.02;
   private static final double ЗаС = 0.05;
   private static final float Зад = 0.28F;
   private static final float ЗаИ = 0.35F;
   private static final float За9 = 0.75F;
   private static final float Зак = 3.0F;
   private static final double За3 = 0.5;
   private static final double За衣 = 0.5;
   private static final double ЗаХ = 0.4;
   private static final double За1 = 0.4;
   private static final double Зан = 4.5;
   private static final double За_ = 2.5;
   private static final float За0 = 450.0F;
   private static final float Зау = 36.0F;
   private static final double ЗаI = (float) (Math.PI * 2);
   private static final double Заы = 0.05;
   private static final double Заш = 0.12;
   private static final double Зац = 0.5;
   private static final double ЗсЕ = 0.5;
   private static final double ЗсЗ = 0.5;
   private static final double ЗсН = 0.4;
   private static final double ЗсЩ = 0.5;
   private static final double Зса = 0.03;
   private static final double Зсс = 0.08;
   private static final float Зсх = 0.22F;
   private static final float Зс必 = 0.3F;
   private static final float ЗсП = 0.65F;
   private static final float Зсф = 360.0F;
   private static final String Зсл = new String("Фраг");
   private static final float ЗсД = 0.005F;
   private static final float ЗсШ = 0.005F;
   private static final float ЗсР = 0.005F;
   private static final float Зсз = 0.005F;
   private static final float Зср = 0.75F;
   private static final float ЗсГ = 255.0F;
   private static final float Зст = 255.0F;
   private static final float ЗсА = 1.25F;
   private static final float Зсг = 255.0F;
   private static final float ЗсЖ = 1.25F;
   private static final float ЗсЭ = 190.0F;
   private static final String ЗсЙ = new String("killEffectsOverlay");
   private static final float ЗсФ = 3.0F;
   private static final float ЗсЮ = 0.02F;
   private static final int Зсъ = 16777215;
   private static final int ЗсЛ = 16777215;
   private static final float ЗсO = 0.35F;
   private static final float ЗсТ = 18.0F;
   private static final float ЗсЧ = 0.03F;
   private static final float Зсв = 0.05F;
   private static final float Зсж = 0.5F;
   private static final float Зсщ = 0.5F;
   private static final float Зс7 = 0.62F;
   private static final float Зсl = 1.2F;
   private static final float Зсо = 1.2F;
   private static final float ЗсЪ = 360.0F;
   private static final float Зсй = 360.0F;
   private static final String ЗсЯ = new String("killEffectsFragGlow");
   private static final String ЗсЦ = new String("killEffectsFragStar");
   private static final float Зс4 = 1.4F;
   private static final float Зся = 0.85F;
   private static final float Зс5 = 0.001F;
   private static final String Зсэ = new String("killEffectsParticles");
   private static final float Зс2 = 0.15F;
   private static final float Зс6 = 0.15F;
   private static final float Зс8 = 0.85F;
   private static final String Зсю = new String("killEffectsRings");
   private static final float Зсм = 0.2F;
   private static final float Зсь = 0.2F;
   private static final float Зси = 0.2F;
   private static final float Зсе = 0.8F;
   private static final float ЗсМ = 0.12F;
   private static final float Зсч = 0.45F;
   private static final float Зсп = 0.45F;
   private static final String ЗсЫ = new String("killEffectsBolts");
   private static final double Зс诶 = 1.0E-6;
   private static final long ЗсБ = 40L;
   private static final double Зс西 = 0.55;
   private static final double ЗсК = 0.5;
   private static final double Зс弟 = 2.0;
   private static final double ЗсО = 0.5;
   private static final double ЗсВ = 2.0;
   private static final double ЗсЬ = 1.0E-8;
   private static final float ЗсУ = 90.0F;
   private static final float Зсб = 0.5F;
   private static final float ЗсС = 0.5F;
   private static final String Зсд = new String("Sampler0");
   private static final float ЗсИ = 0.5F;
   private static final float Зс9 = -2.0F;
   private static final double Зск = 2.0;
   private static final String Зс3 = new String("Фраг");
   private static final String Зс衣 = new String("Фраг");
   private static final String ЗсХ = new String("Фраг");
   private static final String Зс1 = new String("Фраг");
   private static final String Зсн = new String("Фраг");
   private static final String Зс_ = new String("dimasik");
   private static final String Зс0 = new String("textures/world/glow.png");
   private static final String Зсу = new String("dimasik");
   private static final String ЗсI = new String("textures/world/dashbloom.png");
   private static final String Зсы = new String("dimasik");
   private static final String Зсш = new String("textures/world/star.png");
   private static final String Зсц = new String("dimasik");
   private static final String ЗхЕ = new String("textures/world/lightning.png");
   private static final String ЗхЗ = new String("dimasik");
   private static final String ЗхН = new String("icons/world_render/circle2.png");
   private static final String ЗхЩ = new String("dimasik");
   private static final String Зха = new String("images/killeffects/vignette.png");
   private static final String Зхс = new String("dimasik");
   private static final String Зхх = new String("strikesf_2");
   private static final String Зх必 = new String("dimasik");
   private static final String ЗхП = new String("strikesf_5");
   private static final Identifier п = Identifier.fromNamespaceAndPath(Зс_, Зс0);
   private static final Identifier Ы = Identifier.fromNamespaceAndPath(Зсу, ЗсI);
   private static final Identifier 诶 = Identifier.fromNamespaceAndPath(Зсы, Зсш);
   private static final Identifier field_411__Identifier_1cexznr = Identifier.fromNamespaceAndPath(Зсц, ЗхЕ);
   private static final Identifier field_897f__Identifier_1cexznr = Identifier.fromNamespaceAndPath(ЗхЗ, ЗхН);
   private static final Identifier К = Identifier.fromNamespaceAndPath(ЗхЩ, Зха);
   private static final SoundEvent З = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Зхс, Зхх));
   private static final SoundEvent field_41d__SoundEvent_tvfwi = SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(Зх必, ЗхП));

   private void 衣(Vec3 var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      this.Еб.add(new KillEffectsModule.FlashParticle(var1.x, var1.y + 0.05, var1.z, var4, var5 * 2.4F, (long)(var6 * 700.0F)));
      this.Еб.add(new KillEffectsModule.FlashParticle(var1.x, var1.y + 0.05, var1.z, var4, var5 * 1.6F, (long)(var6 * 550.0F), 80L));
      int var8 = Math.round(40.0F * var7);
      ThreadLocalRandom sx = ThreadLocalRandom.current();

      for (int sxx = 0; sxx < var8; sxx++) {
         double sxxx = sx.nextDouble() * (float) (Math.PI * 2);
         double sxxxx = 0.08 + sx.nextDouble() * 0.14 * (double)var5;
         Vec3 sxxxxx = var1.add(Math.cos(sxxx) * (double)var3 * 0.2, (double)var2 * (0.2 + sx.nextDouble() * 0.5), Math.sin(sxxx) * (double)var3 * 0.2);
         Vec3 sxxxxxx = new Vec3(Math.cos(sxxx) * sxxxx, 0.02 + sx.nextDouble() * 0.05, Math.sin(sxxx) * sxxxx);
         this.ЕУ
            .add(
               new KillEffectsModule.SoulParticle(
                  sxxxxx,
                  sxxxxxx,
                  var4,
                  var5 * (0.28F + sx.nextFloat() * 0.35F),
                  var6 * 0.75F,
                  KillEffectsModule.ParticleKind.BURST,
                  (float)Math.toDegrees(sxxx)
               )
            );
      }
   }

   private boolean method_35(LivingEntity var1) {
      if (var1 == null) {
         return false;
      } else {
         for (KillEffectsModule.TargetState var3 : this.ЕВ) {
            if (var3.к弟() && var3.Ж.getId() == var1.getId()) {
               return true;
            }
         }

         return false;
      }
   }

   private void р(SoundEvent var1, float var2) {
      if (MC.getSoundManager() != null) {
         MC.getSoundManager()
            .play(
               new SimpleSoundInstance(
                  var1.location(),
                  SoundSource.MASTER,
                  var2,
                  0.95F + ThreadLocalRandom.current().nextFloat() * 0.1F,
                  RandomSource.create(),
                  false,
                  0,
                  Attenuation.NONE,
                  0.0,
                  0.0,
                  0.0,
                  true
               )
            );
      }
   }

   private boolean method_36(LivingEntity var1) {
      return var1 != null && var1 != MC.player ? !this.excludeMobsSetting.getValue() || var1 instanceof Player : false;
   }

   private List<Vec3> р(KillEffectsModule.BurstParticle var1, long var2) {
      ArrayList var4 = new ArrayList();
      Random var5 = new Random(var1.сТ ^ var2 / 40L);
      byte var6 = 8;

      for (int var7 = 0; var7 <= var6; var7++) {
         float var8 = (float)var7 / (float)var6;
         double var9 = Mth.lerp((double)var8, var1.аЛ, var1.аЮ);
         double var11 = (1.0 - (double)var8) * 0.55;
         double var13 = var7 == var6 ? var1.аФ : var1.аФ + (var5.nextDouble() - 0.5) * var11 * 2.0;
         double var15 = var7 == var6 ? var1.аъ : var1.аъ + (var5.nextDouble() - 0.5) * var11 * 2.0;
         var4.add(new Vec3(var13, var9, var15));
      }

      return var4;
   }

   private void р(float var1, int var2, int var3) {
      if (!(var1 * 255.0F < 1.0F)) {
         float var4 = (float)var2 / 2.0F * (1.0F - var1) * (1.0F - var1);
         float var5 = (float)var3 / 2.0F * (1.0F - var1) * (1.0F - var1);
         float var6 = -var4;
         float var7 = -var5;
         float var8 = (float)var2 + var4 * 2.0F;
         float var9 = (float)var3 + var5 * 2.0F;
         short var10 = 255;
         int var11 = (int)(255.0F * (1.0F - var1 / 1.25F));
         int var12 = (int)(255.0F * (1.0F - var1 / 1.25F));
         int var13 = (int)(190.0F * var1);
         this.р(var6, var7, var8, var9, ColorUtils.normalizedArgb(var13 << 24 | var10 << 16 | var11 << 8 | var12), К);
      }
   }

   private int р(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, float var5, int var6) {
      Vector4f var7 = ColorUtils.normalizedArgb(var6);
      if (var4.subtract(var3).lengthSqr() < 1.0E-8) {
         return 0;
      } else {
         double var8 = Math.toRadians((double)(MC.gameRenderer.mainCamera().yRot() + 90.0F));
         Vec3 var10 = new Vec3(Math.cos(var8), 0.0, Math.sin(var8)).normalize().scale((double)var5);
         Vec3 var11 = var3.add(var10);
         Vec3 var12 = var3.subtract(var10);
         Vec3 var13 = var4.add(var10);
         Vec3 var14 = var4.subtract(var10);
         this.с(var1, var2, (float)var12.x, (float)var12.y, (float)var12.z, 0.0F, 0.0F, var7);
         this.с(var1, var2, (float)var11.x, (float)var11.y, (float)var11.z, 0.0F, 1.0F, var7);
         this.с(var1, var2, (float)var13.x, (float)var13.y, (float)var13.z, 1.0F, 1.0F, var7);
         this.с(var1, var2, (float)var14.x, (float)var14.y, (float)var14.z, 1.0F, 0.0F, var7);
         return 4;
      }
   }

   private void с(Vec3 var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      int var9 = Math.max(2, Math.round(3.0F * var7));

      for (int var10 = 0; var10 < var9; var10++) {
         double var11 = var1.x + (var8.nextDouble() - 0.5) * (double)var3;
         double var13 = var1.z + (var8.nextDouble() - 0.5) * (double)var3;
         double var15 = var1.y + (double)var2 * (0.4 + var8.nextDouble() * 0.4);
         this.ЕС
            .add(
               new KillEffectsModule.BurstParticle(
                  var11, var15, var13, var15 + 4.5 + var8.nextDouble() * 2.5 * (double)var5, var4, (long)(var6 * 450.0F), var8.nextLong()
               )
            );
      }

      int var18 = Math.round(36.0F * var7);

      for (int var19 = 0; var19 < var18; var19++) {
         double var12 = var8.nextDouble() * (float) (Math.PI * 2);
         double var14 = 0.05 + var8.nextDouble() * 0.12;
         Vec3 var16 = var1.add(
            (var8.nextDouble() - 0.5) * (double)var3, (double)var2 * 0.5 + (var8.nextDouble() - 0.5) * 0.4, (var8.nextDouble() - 0.5) * (double)var3
         );
         Vec3 var17 = new Vec3(Math.cos(var12) * var14, 0.03 + var8.nextDouble() * 0.08, Math.sin(var12) * var14);
         this.ЕУ
            .add(
               new KillEffectsModule.SoulParticle(
                  var16, var17, var4, var5 * (0.22F + var8.nextFloat() * 0.3F), var6 * 0.65F, KillEffectsModule.ParticleKind.SPARK, var8.nextFloat() * 360.0F
               )
            );
      }
   }

   private void method_432__void(LivingEntity var1) {
      if (this.method_36(var1)) {
         this.з = var1;
         if (this.modeSetting.is(ЗЩ_)) {
            if (!this.field_897f__Set_i9etj6.add(var1.getId())) {
               return;
            }

            this.ау = false;
            this.аI = false;
            this.фП = 1.0F;
            this.ф必 = 0.5F;
            this.р(З, 0.55F);
            this.р(var1, 0.99F);
            TickRateScale.setBaseScale(0.12F);
            this.фр = 1;
            this.ЩТ = System.currentTimeMillis() + 80L;
            this.р(var1, 700, 180.0F, 1.6F);
            this.р(var1, 900, 520.0F, 2.8F);
         } else if (this.field_411__Set_i9etj6.add(var1.getId())) {
            this.ч(var1);
         }
      }
   }

   private void р(LivingEntity var1, int var2, float var3, float var4) {
      if (var1 != null) {
         float var5 = 0.35F + this.фф * 0.5F;
         float var6 = var5 / 4.0F;
         float var7 = var6;
         Vec3 var8 = var1.position().add(0.0, (double)var1.getEyeHeight() * 0.45, 0.0);

         for (int var9 = 0; var9 < var2; var9++) {
            float var10 = (float)var9 / (float)var2;
            float var11 = (float)((double)(-var7 / 2.0F) + Math.random() * (double)var7);
            float var12 = var5 * var4 * (0.4F + (float)Math.random() * 1.4F);
            float var13 = (float)((double)var6 * Math.random() * (double)var4);
            this.ЕЬ
               .add(
                  new KillEffectsModule.SparkParticle(
                     var8.add(0.0, (double)var11, 0.0), var10 * 360.0F, var5 * 0.3F, var5 + var12, 40.0F * (float)Math.random(), var13, var3
                  )
               );
         }
      }
   }

   private void с(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private void ъ(LivingEntity var1) {
      KillEffectsModule.TargetState var2 = null;

      for (KillEffectsModule.TargetState var4 : this.ЕВ) {
         if (var4.Ж.getId() == var1.getId()) {
            var2 = var4;
            break;
         }
      }

      if (var2 != null && var2.к弟() && var2.必Э) {
         this.method_432__void(var1);
      }
   }

   private void г(LivingEntity var1, boolean var2) {
      if (this.method_36(var1)) {
         for (KillEffectsModule.TargetState var4 : this.ЕВ) {
            if (var4.Ж.getId() == var1.getId()) {
               var4.诶(var1);
               if (var2) {
                  var4.OЗ();
               }

               return;
            }
         }

         if (var2) {
            this.ЕВ.clear();
            KillEffectsModule.TargetState var5 = new KillEffectsModule.TargetState(var1);
            var5.OЗ();
            this.ЕВ.add(var5);
         }
      }
   }

   private void р(PoseStack var1, Vec3 var2, float var3, float var4) {
      BufferBuilder var5 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var6 = 0;
      long var7 = System.currentTimeMillis();
      Matrix4f var9 = var1.last().pose();

      for (KillEffectsModule.BurstParticle var11 : this.ЕС) {
         if (this.г(var2, new Vec3(var11.аФ, var11.аЮ, var11.аъ))) {
            float var12 = (float)(var7 - var11.сЛ) / (float)var11.сO;
            if (!(var12 > 1.0F)) {
               float var13 = Mth.clamp(var12 < 0.2F ? var12 / 0.2F : 1.0F - (var12 - 0.2F) / 0.8F, 0.0F, 1.0F);
               int var14 = ColorUtils.withOpacity(var11.Д9, var13);
               List var15 = this.р(var11, var7);
               float var16 = 0.12F * this.sizeSetting.getValue();

               for (int var17 = 0; var17 < var15.size() - 1; var17++) {
                  var6 += this.р(var5, var9, ((Vec3)var15.get(var17)).subtract(var2), ((Vec3)var15.get(var17 + 1)).subtract(var2), var16, var14);
               }

               var6 += this.р(
                  var5,
                  var1,
                  new Vec3(var11.аФ, var11.аЮ, var11.аъ).subtract(var2),
                  0.45F * this.sizeSetting.getValue(),
                  0.45F * this.sizeSetting.getValue(),
                  0.0F,
                  var3,
                  var4,
                  var14
               );
            }
         }
      }

      this.р(var5, field_411__Identifier_1cexznr, var6, ЗсЫ, this.Е1, false);
   }

   private void р(PoseStack var1, Vec3 var2) {
      BufferBuilder var3 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int vertexCount = 0;
      long var5 = System.currentTimeMillis();
      Matrix4f var7 = var1.last().pose();

      for (KillEffectsModule.FlashParticle var9 : this.Еб) {
         Vec3 var10 = new Vec3(var9.Нб, var9.НС, var9.Нд);
         if (this.г(var2, var10)) {
            float var11 = (float)(var5 - var9.НО - var9.НЬ) / (float)var9.НВ;
            if (!(var11 < 0.0F) && !(var11 > 1.0F)) {
               float var12 = Зв(var11);
               float var13 = (1.0F - var11) * (var11 < 0.15F ? var11 / 0.15F : 1.0F);
               float var14 = var9.必О * var12;
               int var15 = ColorUtils.withOpacity(var9.必诶, var13 * 0.85F);
               double var16 = var9.Нб - var2.x;
               double var18 = var9.НС - var2.y;
               double var20 = var9.Нд - var2.z;
               Vector4f var22 = ColorUtils.normalizedArgb(var15);
               this.с(var3, var7, (float)(var16 - (double)var14), (float)var18, (float)(var20 - (double)var14), 0.0F, 0.0F, var22);
               this.с(var3, var7, (float)(var16 - (double)var14), (float)var18, (float)(var20 + (double)var14), 0.0F, 1.0F, var22);
               this.с(var3, var7, (float)(var16 + (double)var14), (float)var18, (float)(var20 + (double)var14), 1.0F, 1.0F, var22);
               this.с(var3, var7, (float)(var16 + (double)var14), (float)var18, (float)(var20 - (double)var14), 1.0F, 0.0F, var22);
               vertexCount += 4;
            }
         }
      }

      this.р(var3, field_897f__Identifier_1cexznr, vertexCount, Зсю, this.Е1, false);
   }

   private void ч(LivingEntity var1) {
      if (this.isEnabled() && this.method_36(var1)) {
         Vec3 var2 = var1.position();
         float var3 = Math.max(var1.getBbHeight(), 0.8F);
         float var4 = Math.max(var1.getBbWidth(), 0.5F);
         int var5 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue();
         float var6 = this.sizeSetting.getValue();
         float var7 = this.durationSetting.getValue();
         float var8 = this.densitySetting.getValue();
         String var9 = this.modeSetting.getSelectedOption().getName();
         switch (var9) {
            case "Души":
               this.р(var2, var3, var4, var5, var6, var7, var8);
               break;
            case "Волна":
               this.衣(var2, var3, var4, var5, var6, var7, var8);
               break;
            case "Молния":
               this.с(var2, var3, var4, var5, var6, var7, var8);
         }
      }
   }

   private void Щ(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundEntityEventPacket var2
         && MC.level != null
         && var2.getEntity(MC.level) instanceof LivingEntity var4
         && this.method_36(var4)
         && this.method_35(var4)) {
         if (var2.getEventId() == 35) {
            if (!this.totemEffectSetting.getValue()) {
               return;
            }

            MC.execute(() -> this.О(var4));
         } else if (var2.getEventId() == 3) {
            MC.execute(() -> this.ъ(var4));
         }
      }
   }

   private float 衣Р() {
      return Mth.clamp(this.ф必, 0.0F, 1.0F);
   }

   private void ЗЛ(PlayerTickEvent var1) {
      if (MC.level != null && MC.player != null) {
         try {
            AttackAuraModule var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
            if (var2 != null && var2.isEnabled() && var2.method_420__LivingEntity_2zo57r() != null && var2.method_420__LivingEntity_2zo57r().isAlive()) {
               this.г(var2.method_420__LivingEntity_2zo57r(), false);
            }
         } catch (Throwable var6) {
         }

         Iterator var7 = this.ЕВ.iterator();

         while (var7.hasNext()) {
            KillEffectsModule.TargetState var3 = (KillEffectsModule.TargetState)var7.next();
            if (!var3.к弟()) {
               var7.remove();
            } else {
               LivingEntity var4 = var3.Ж;
               boolean var5 = MC.level.getEntity(var4.getId()) == null;
               if ((var4.getHealth() <= 0.0F || !var4.isAlive() || var5 && MC.player.distanceToSqr(var4) > 100.0) && !var3.必Ж) {
                  this.ъ(var4);
                  var3.必Ж = true;
                  var3.method_44f__void(300L);
               }
            }
         }

         this.ЕВ.removeIf(var0 -> !var0.к弟());
         this.method_34_44e();
         this.method_34_43b();
         this.ЕЬ.removeIf(KillEffectsModule.SparkParticle::гO);
         this.field_897f__Set_i9etj6.removeIf(var0 -> MC.level.getEntity(var0) == null);
         Iterator var8 = this.ЕУ.iterator();

         while (var8.hasNext()) {
            KillEffectsModule.SoulParticle var9 = (KillEffectsModule.SoulParticle)var8.next();
            var9.ЗЗ();
            if (var9.lН()) {
               var8.remove();
            }
         }

         long var10 = System.currentTimeMillis();
         this.Еб.removeIf(var2x -> var10 - var2x.НО > var2x.НВ + var2x.НЬ);
         this.ЕС.removeIf(var2x -> var10 - var2x.сЛ > var2x.сO);
         if (this.з != null && this.фл == 1.0F && this.фф < 0.8F) {
            this.р(this.з, (1.0F - this.фф * this.фф) / 2.0F);
         }
      } else {
         this.method_34_6c();
         TickRateScale.setBaseScale(1.0F);
      }
   }

   private void р(Vec3 var1, float var2, float var3, int var4, float var5, float var6, float var7) {
      int var8 = Math.round(28.0F * var7);
      ThreadLocalRandom var9 = ThreadLocalRandom.current();

      for (int var10 = 0; var10 < var8; var10++) {
         Vec3 var11 = var1.add((var9.nextDouble() - 0.5) * (double)var3 * 1.4, var9.nextDouble() * (double)var2, (var9.nextDouble() - 0.5) * (double)var3 * 1.4);
         Vec3 var12 = new Vec3((var9.nextDouble() - 0.5) * 0.02, 0.04 + var9.nextDouble() * 0.06, (var9.nextDouble() - 0.5) * 0.02);
         this.ЕУ
            .add(
               new KillEffectsModule.SoulParticle(
                  var11,
                  var12,
                  var4,
                  var5 * (0.35F + var9.nextFloat() * 0.45F),
                  var6 * (0.85F + var9.nextFloat() * 0.4F),
                  KillEffectsModule.ParticleKind.SOUL,
                  var9.nextFloat() * (float) (Math.PI * 2)
               )
            );
      }
   }

   private void О(LivingEntity var1) {
      if (this.method_36(var1) && this.totemEffectSetting.getValue() && this.method_35(var1)) {
         this.з = var1;
         if (this.modeSetting.is(ЗаЩ)) {
            this.ау = true;
            this.фл = 1.0F;
            this.фф = 0.1F;
            this.р(field_41d__SoundEvent_tvfwi, 0.35F);
            TickRateScale.setBaseScale(0.75F);
            this.фр = 2;
            this.ЩТ = System.currentTimeMillis() + 220L;
            this.р(var1, 320, 900.0F, 2.0F);
            this.р(var1, 180, 2800.0F, 3.5F);
         } else {
            this.ч(var1);
         }
      }
   }

   private static float ЗО(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 < 0.5F ? 2.0F * var0 * var0 : 1.0F - (float)Math.pow((double)(-2.0F * var0 + 2.0F), 2.0) / 2.0F;
   }

   private void р(Entity var1, float var2) {
      if (MC.player != null && var1 != null) {
         Vec3 var3 = MC.player.getEyePosition();
         Vec3 var4 = var1.position().add(0.0, (double)var1.getBbHeight() * 0.5, 0.0);
         Vec3 var5 = var4.subtract(var3);
         double var6 = Math.sqrt(var5.x * var5.x + var5.z * var5.z);
         float var8 = (float)(Mth.atan2(var5.z, var5.x) * (180.0 / Math.PI)) - 90.0F;
         float var9 = (float)(-(Mth.atan2(var5.y, var6) * (180.0 / Math.PI)));
         float var10 = Mth.wrapDegrees(var8 - MC.player.getYRot());
         float var11 = var9 - MC.player.getXRot();
         if (Math.abs(var10) > 7.0F || Math.abs(var11) > 20.0F) {
            MC.player.setYRot(Mth.lerp(var2, MC.player.getYRot(), MC.player.getYRot() + var10));
            MC.player.setXRot(Mth.lerp(var2, MC.player.getXRot(), var9));
         }
      }
   }

   private int р(BufferBuilder var1, PoseStack var2, Vec3 var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      Vector4f var10 = ColorUtils.normalizedArgb(var9);
      float var11 = var4 * 0.5F;
      float var12 = var5 * 0.5F;
      var2.pushPose();
      var2.translate(var3.x, var3.y, var3.z);
      var2.mulPose(Axis.YP.rotationDegrees(-var7));
      var2.mulPose(Axis.XP.rotationDegrees(var8));
      if (var6 != 0.0F) {
         var2.mulPose(Axis.ZP.rotationDegrees(var6));
      }

      Matrix4f var13 = var2.last().pose();
      this.с(var1, var13, -var11, -var12, 0.0F, 0.0F, 0.0F, var10);
      this.с(var1, var13, -var11, var12, 0.0F, 0.0F, 1.0F, var10);
      this.с(var1, var13, var11, var12, 0.0F, 1.0F, 1.0F, var10);
      this.с(var1, var13, var11, -var12, 0.0F, 1.0F, 0.0F, var10);
      var2.popPose();
      return 4;
   }

   private void method_34_44e() {
      if (!this.modeSetting.is(ЗЩК)) {
         this.ф必 = Mth.lerp(0.2F, this.ф必, 0.0F);
         this.фф = Mth.lerp(0.2F, this.фф, 0.0F);
      } else {
         if (this.фП == 1.0F) {
            this.ф必 = Math.min(1.0F, this.ф必 + 0.06F);
            if (this.ф必 > 0.998F) {
               this.ф必 = 1.0F;
               this.фП = 0.0F;
               if (!this.аI && this.з != null) {
                  this.р(this.з, 280, 2400.0F, 2.4F);
                  this.р(this.з, 520, 320.0F, 3.2F);
                  this.аI = true;
               }
            }
         } else {
            this.ф必 = Math.max(0.0F, this.ф必 - 0.035F);
            if (this.ф必 < 0.01F) {
               this.ф必 = 0.0F;
            }
         }

         if (this.фл == 1.0F) {
            this.фф = Math.min(1.0F, this.фф + 0.06F);
            if (this.фф > 0.97F) {
               this.фф = 1.0F;
               this.фл = 0.0F;
            }
         } else {
            this.фф = Math.max(0.0F, this.фф - 0.04F);
            if (this.фф < 0.01F) {
               this.фф = 0.0F;
            }
         }
      }
   }

   public static float 衣诶() {
      if (field_41d__KillEffectsModule_mx1hfe != null
         && field_41d__KillEffectsModule_mx1hfe.isEnabled()
         && field_41d__KillEffectsModule_mx1hfe.modeSetting.is(ЗЩч)) {
         float var0 = Math.min(field_41d__KillEffectsModule_mx1hfe.衣Р() + ЗО(field_41d__KillEffectsModule_mx1hfe.фф) / 6.0F, 1.0F);
         return 1.0F + var0 * 0.45F;
      } else {
         return 1.0F;
      }
   }

   private void Б(WorldRenderEvent var1) {
      if (!this.ЕЬ.isEmpty()) {
         this.O(var1);
      }

      if (!this.ЕУ.isEmpty() || !this.Еб.isEmpty() || !this.ЕС.isEmpty()) {
         this.Ь(var1);
      }
   }

   private void method_34_6c() {
      this.ЕВ.clear();
      this.ЕЬ.clear();
      this.ЕУ.clear();
      this.Еб.clear();
      this.ЕС.clear();
      this.field_411__Set_i9etj6.clear();
      this.field_897f__Set_i9etj6.clear();
      this.ф必 = this.фП = 0.0F;
      this.фф = this.фл = 0.0F;
      this.ау = false;
      this.аI = false;
      this.з = null;
      this.фр = 0;
   }

   private void method_32(HudRenderEvent var1) {
      if (this.modeSetting.is(Зсл) && var1.getGraphics() != null) {
         float var2 = this.衣Р();
         float var3 = Mth.clamp(this.фф, 0.0F, 1.0F);
         if (!(var2 < 0.005F) || !(var3 < 0.005F)) {
            int var4 = MC.getWindow().getGuiScaledWidth();
            int var5 = MC.getWindow().getGuiScaledHeight();
            if (var2 > 0.005F) {
               this.р(var2, var4, var5);
            } else if (var3 > 0.005F) {
               this.р(var3 * 0.75F, var4, var5);
            }
         }
      }
   }

   private void Ь(WorldRenderEvent var1) {
      float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      Vec3 var3 = MC.gameRenderer.mainCamera().position();
      float var4 = MC.gameRenderer.mainCamera().yRot();
      float var5 = MC.gameRenderer.mainCamera().xRot();
      PoseStack var6 = var1.getPoseStack();
      if (!this.Еб.isEmpty()) {
         this.р(var6, var3);
      }

      if (!this.ЕС.isEmpty()) {
         this.р(var6, var3, var4, var5);
      }

      if (!this.ЕУ.isEmpty()) {
         this.р(var6, var3, var4, var5, var2, KillEffectsModule.ParticleKind.SOUL, Ы, 1.4F);
         this.р(var6, var3, var4, var5, var2, KillEffectsModule.ParticleKind.BURST, 诶, 1.0F);
         this.р(var6, var3, var4, var5, var2, KillEffectsModule.ParticleKind.SPARK, п, 0.85F);
      }
   }

   public KillEffectsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.totemEffectSetting = new BooleanSetting(ЗЩв, true);
      this.useThemeColorSetting = new BooleanSetting(ЗЩж, true).visibleWhen(() -> !this.modeSetting.is(Зсн));
      this.colorSetting = new ColorSetting(ЗЩщ, false, -8585238).visibleWhen(() -> !this.modeSetting.is(Зс1) && !this.useThemeColorSetting.getValue());
      this.sizeSetting = new SliderSetting(ЗЩl, 1.0F, 0.4F, 2.0F).withStep(0.05F).visibleWhen(() -> !this.modeSetting.is(ЗсХ));
      this.durationSetting = new SliderSetting(ЗЩй, 1.8F, 0.6F, 4.0F).withStep(0.1F).visibleWhen(() -> !this.modeSetting.is(Зс衣));
      this.densitySetting = new SliderSetting(ЗЩ5, 1.0F, 0.4F, 2.0F).withStep(0.1F).visibleWhen(() -> !this.modeSetting.is(Зс3));
      this.ЕВ = new ArrayList<>();
      this.ЕЬ = new ArrayList<>();
      this.ЕУ = new ArrayList<>();
      this.Еб = new ArrayList<>();
      this.ЕС = new ArrayList<>();
      this.field_411__Set_i9etj6 = new HashSet<>();
      this.field_897f__Set_i9etj6 = new HashSet<>();
      this.Е1 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗЩ6)
         .withVertexShader(ResourceIdentifiers.core(ЗЩ8))
         .withFragmentShader(ResourceIdentifiers.core(ЗЩю))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЗЩм)
         .build();
      this.Ен = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЗЩь)
         .withVertexShader(ResourceIdentifiers.core(ЗЩи))
         .withFragmentShader(ResourceIdentifiers.core(ЗЩе))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЗЩМ)
         .build();
      this.attackEntityEventListener = this::Й;
      this.packetReceiveEventListener = this::Щ;
      this.playerTickEventListener = this::ЗЛ;
      this.hudRenderEventListener = this::method_32;
      this.worldRenderEventListener = this::Б;
      field_41d__KillEffectsModule_mx1hfe = this;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.excludeMobsSetting,
            this.totemEffectSetting,
            this.useThemeColorSetting,
            this.colorSetting,
            this.sizeSetting,
            this.durationSetting,
            this.densitySetting
         }
      );
   }

   private void р(float var1, float var2, float var3, float var4, Vector4f var5, Identifier var6) {
      int var7 = MC.getWindow().getWidth();
      int var8 = MC.getWindow().getHeight();
      float var9 = (float)MC.getWindow().getGuiScaledWidth();
      float var10 = (float)MC.getWindow().getGuiScaledHeight();
      float var11 = (float)var7 / var9;
      float var12 = (float)var8 / var10;
      float var13 = var1 * var11;
      float var14 = var2 * var12;
      float var15 = (var1 + var3) * var11;
      float var16 = (var2 + var4) * var12;
      float var17 = var13 / (float)var7 * 2.0F - 1.0F;
      float var18 = var15 / (float)var7 * 2.0F - 1.0F;
      float var19 = 1.0F - var14 / (float)var8 * 2.0F;
      float var20 = 1.0F - var16 / (float)var8 * 2.0F;
      BufferBuilder var21 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      Matrix4f var22 = new Matrix4f();
      var21.addVertex(var22, var17, var19, 0.0F).setUv(0.0F, 0.0F).setColor(var5.x, var5.y, var5.z, var5.w);
      var21.addVertex(var22, var17, var20, 0.0F).setUv(0.0F, 1.0F).setColor(var5.x, var5.y, var5.z, var5.w);
      var21.addVertex(var22, var18, var20, 0.0F).setUv(1.0F, 1.0F).setColor(var5.x, var5.y, var5.z, var5.w);
      var21.addVertex(var22, var18, var19, 0.0F).setUv(1.0F, 0.0F).setColor(var5.x, var5.y, var5.z, var5.w);
      this.р(var21, var6, 4, ЗсЙ, this.Ен, true);
   }

   private void Й(AttackEntityEvent var1) {
      if (this.isEnabled()
         && var1.getStage() == AttackEntityEvent.Stage.POST
         && var1.getPlayer() == MC.player
         && var1.getTarget() instanceof LivingEntity var2
         && var2.isAlive()) {
         this.г(var2, true);
      }
   }

   private void method_34_43b() {
      long var1 = System.currentTimeMillis();
      if (this.фр == 0) {
         if (TickRateScale.get() != 1.0F && this.ф必 <= 0.0F && this.фф <= 0.0F) {
            TickRateScale.setBaseScale(1.0F);
         }
      } else if (var1 >= this.ЩТ) {
         if (this.фр == 1) {
            TickRateScale.setBaseScale(0.35F);
            this.фр = 2;
            this.ЩТ = var1 + 180L;
         } else {
            TickRateScale.setBaseScale(1.0F);
            this.фр = 0;
         }
      }
   }

   @Override
   public void onDisable() {
      this.method_34_6c();
      TickRateScale.setBaseScale(1.0F);
   }

   private boolean г(Vec3 var1, Vec3 var2) {
      if (MC.level != null && MC.player != null && !(var1.distanceToSqr(var2) < 1.0E-6)) {
         BlockHitResult var3 = MC.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, MC.player));
         return var3.getType() == Type.MISS;
      } else {
         return true;
      }
   }

   private void р(BufferBuilder var1, Identifier var2, int var3, String var4, RenderPipeline var5, boolean var6) {
      MeshData var7 = var1.build();
      if (var7 != null) {
         if (var3 == 0) {
            var7.close();
         } else {
            GpuBuffer var8 = null;

            try {
               DrawState var9 = var7.drawState();
               int var10 = var9.indexCount();
               AutoStorageIndexBuffer var11 = RenderSystem.getSequentialBuffer(var9.primitiveTopology());
               GpuBuffer var12 = var11.getBuffer(var10);
               IndexType var13 = var11.type();
               var8 = RenderSystem.getDevice().createBuffer(() -> var4, 32, var7.vertexBuffer());
               RenderTarget var14 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var15 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var16 = MC.getTextureManager().getTexture(var2);
               RenderPass var17 = var15.createRenderPass(
                  () -> var4, var14.getColorTextureView(), Optional.empty(), var14.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var17);
                  var17.setPipeline(var5);
                  var17.bindTexture(Зсд, var16.getTextureView(), var16.getSampler());
                  var17.setVertexBuffer(0, var8.slice());
                  var17.setIndexBuffer(var12, var13);
                  var17.drawIndexed(var10, 1, 0, 0, 0);
               } catch (Throwable var25) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var24) {
                        var25.addSuppressed(var24);
                     }
                  }

                  throw var25;
               }

               if (var17 != null) {
                  var17.close();
               }
            } finally {
               if (var8 != null) {
                  var8.close();
               }

               var7.close();
            }
         }
      }
   }

   private void р(PoseStack var1, Vec3 var2, float var3, float var4, float var5, KillEffectsModule.ParticleKind var6, Identifier var7, float var8) {
      BufferBuilder var9 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var10 = 0;

      for (KillEffectsModule.SoulParticle var12 : this.ЕУ) {
         if (var12.З == var6) {
            float var13 = var12.Рд();
            if (!(var13 <= 0.001F)) {
               Vec3 var14 = var12.и(var5);
               if (this.г(var2, var14)) {
                  Vec3 var15 = var14.subtract(var2);
                  var10 += this.р(var9, var1, var15, var12.рЮ * var8, var12.рЮ * var8, var12.ръ, var3, var4, ColorUtils.withOpacity(var12.р弟, var13));
               }
            }
         }
      }

      this.р(var9, var7, var10, Зсэ, this.Е1, false);
   }

   private void O(WorldRenderEvent var1) {
      Camera var2 = MC.gameRenderer.mainCamera();
      Vec3 var3 = var2.position();
      PoseStack var4 = var1.getPoseStack();
      int var5 = ThemeEditor.Я(ThemeColorRole.MAIN);
      short var6 = -25786;
      float var7 = 1.0F;
      BufferBuilder var8 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      BufferBuilder var9 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var10 = 0;
      int var11 = 0;

      for (KillEffectsModule.SparkParticle var13 : this.ЕЬ) {
         float var14 = Mth.clamp(Math.min(var13.ь诶() * 3.0F, 1.0F) * var13.ьь(), 0.0F, 1.0F) * var7;
         if (!(var14 < 0.02F)) {
            int var15 = ColorUtils.withOpacity(-1, var14);
            int var16 = ColorUtils.withOpacity(16777215 | var5 & 16777215, var14);
            int var17 = ColorUtils.lerpRgbaVector(ColorUtils.withOpacity(0, var14), var15, var13.РЕ);
            var17 = ColorUtils.lerpRgbaVector(var17, var16, 0.35F);
            if (this.ау) {
               var17 = ColorUtils.lerpRgbaVector(var17, ColorUtils.withOpacity(var6, var14), Math.min(this.фф * 18.0F, 1.0F));
            }

            Vec3 var18 = var13.Л();
            if (this.г(var3, var18)) {
               Vec3 var19 = var18.subtract(var3);
               float var20 = 0.03F + 0.05F * var13.ь诶() * (0.5F + var13.РЕ * 0.5F);
               if (var13.РЕ > 0.62F) {
                  var11 += this.р(var9, var4, var19, var20 * 1.2F, var20 * 1.2F, var13.РЕ * 360.0F, var2.yRot(), var2.xRot(), var17);
               } else {
                  var10 += this.р(var8, var4, var19, var20, var20, var13.РЕ * 360.0F, var2.yRot(), var2.xRot(), var17);
               }
            }
         }
      }

      this.р(var8, п, var10, ЗсЯ, this.Е1, false);
      this.р(var9, 诶, var11, ЗсЦ, this.Е1, false);
   }

   private static float Зв(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private void р(LivingEntity var1, int var2, float var3) {
      this.р(var1, var2, var3, 1.5F);
   }

   private static final class BurstParticle {
      private final double аФ;
      private final double аЮ;
      private final double аъ;
      private final double аЛ;
      private final int Д9;
      private final long сЛ = System.currentTimeMillis();
      private final long сO;
      private final long сТ;

      private BurstParticle(double var1, double var3, double var5, double var7, int var9, long var10, long var12) {
         this.аФ = var1;
         this.аЮ = var3;
         this.аъ = var5;
         this.аЛ = var7;
         this.Д9 = var9;
         this.сO = var10;
         this.сТ = var12;
      }
   }

   private static final class FlashParticle {
      private final double Нб;
      private final double НС;
      private final double Нд;
      private final int 必诶;
      private final float 必О;
      private final long НО = System.currentTimeMillis();
      private final long НВ;
      private final long НЬ;

      private FlashParticle(double var1, double var3, double var5, int var7, float var8, long var9) {
         this(var1, var3, var5, var7, var8, var9, 0L);
      }

      private FlashParticle(double var1, double var3, double var5, int var7, float var8, long var9, long var11) {
         this.Нб = var1;
         this.НС = var3;
         this.Нд = var5;
         this.必诶 = var7;
         this.必О = var8;
         this.НВ = var9;
         this.НЬ = var11;
      }
   }

   private static enum ParticleKind {
      SOUL,
      BURST,
      SPARK;
   }

   private static final class SoulParticle {
      private double ст;
      private double сА;
      private double сг;
      private double сЖ;
      private double сЭ;
      private double сЙ;
      private double сФ;
      private double сЮ;
      private double съ;
      private final int р弟;
      private final float рЮ;
      private final long хК = System.currentTimeMillis();
      private final long х弟;
      private final KillEffectsModule.ParticleKind З;
      private float ръ;
      private static final float хь0 = 1000.0F;
      private static final float хьу = 1000.0F;
      private static final double хьI = 3.1;
      private static final double хьы = 0.0015;
      private static final double хьш = 2.7;
      private static final double хьц = 0.0015;
      private static final double хиЕ = 0.995;
      private static final double хиЗ = 0.0012;
      private static final double хиН = 0.0045;
      private static final double хиЩ = 0.96;
      private static final double хиа = 0.96;
      private static final double хис = 0.96;
      private static final float хих = 1.2F;
      private static final float хи必 = 4.5F;
      private static final long хиП = 120L;
      private static final float хиф = 120.0F;
      private static final float хил = 280.0F;
      private static final long хиД = 280L;

      private SoulParticle(Vec3 var1, Vec3 var2, int var3, float var4, float var5, KillEffectsModule.ParticleKind var6, float var7) {
         this.ст = this.сЖ = var1.x;
         this.сА = this.сЭ = var1.y;
         this.сг = this.сЙ = var1.z;
         this.сФ = var2.x;
         this.сЮ = var2.y;
         this.съ = var2.z;
         this.р弟 = var3;
         this.рЮ = var4;
         this.х弟 = (long)(var5 * 1000.0F);
         this.З = var6;
         this.ръ = var7;
      }

      private Vec3 и(float var1) {
         return new Vec3(Mth.lerp((double)var1, this.сЖ, this.ст), Mth.lerp((double)var1, this.сЭ, this.сА), Mth.lerp((double)var1, this.сЙ, this.сг));
      }

      private boolean lН() {
         return System.currentTimeMillis() - this.хК > this.х弟 + 280L;
      }

      private void ЗЗ() {
         this.сЖ = this.ст;
         this.сЭ = this.сА;
         this.сЙ = this.сг;
         if (this.З == KillEffectsModule.ParticleKind.SOUL) {
            float var1 = (float)(System.currentTimeMillis() - this.хК) / 1000.0F;
            this.сФ = this.сФ + Math.sin((double)var1 * 3.1 + (double)this.ръ) * 0.0015;
            this.съ = this.съ + Math.cos((double)var1 * 2.7 + (double)this.ръ) * 0.0015;
            this.сЮ *= 0.995;
            this.сЮ += 0.0012;
         } else {
            this.сЮ -= 0.0045;
            this.сФ *= 0.96;
            this.сЮ *= 0.96;
            this.съ *= 0.96;
         }

         this.ст = this.ст + this.сФ;
         this.сА = this.сА + this.сЮ;
         this.сг = this.сг + this.съ;
         this.ръ = this.ръ + (this.З == KillEffectsModule.ParticleKind.SOUL ? 1.2F : 4.5F);
      }

      private float Рд() {
         long var1 = System.currentTimeMillis() - this.хК;
         if (var1 < 120L) {
            return Mth.clamp((float)var1 / 120.0F, 0.0F, 1.0F);
         } else {
            return var1 <= this.х弟 ? 1.0F : 1.0F - Mth.clamp((float)(var1 - this.х弟) / 280.0F, 0.0F, 1.0F);
         }
      }
   }

   private static final class SparkParticle {
      private final Vec3 ЕЮ;
      private final float Ш0;
      private final float Шу;
      private final float ШI;
      private final float Шы;
      private final float Шш;
      private final float Шц;
      private final float РЕ = (float)Math.random();
      private final long хП = System.currentTimeMillis();
      private static final float Щье = 0.5F;

      private SparkParticle(Vec3 var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this.ЕЮ = var1;
         this.Ш0 = var2;
         this.Шу = var2 + var5;
         this.ШI = var3;
         this.Шы = var4;
         this.Шш = var6;
         this.Шц = var7;
      }

      private boolean гO() {
         return this.ьы() >= 1.0F;
      }

      private float ьы() {
         return Mth.clamp((float)(System.currentTimeMillis() - this.хП) / this.Шц, 0.0F, 1.0F);
      }

      private float ьь() {
         return 1.0F - this.ьы();
      }

      private float ь诶() {
         float var1 = this.ьы();
         return (var1 > 0.5F ? 1.0F - var1 : var1) * 2.0F;
      }

      private Vec3 Л() {
         float var1 = this.ьы();
         float var2 = Mth.lerp(var1, this.Ш0, this.Шу);
         float var3 = Mth.lerp(var1, this.ШI, this.Шы);
         float var4 = (float)Math.toRadians((double)var2);
         return this.ЕЮ.add((double)(Mth.sin((double)var4) * var3), (double)(this.Шш * var1), (double)(Mth.cos((double)var4) * var3));
      }
   }

   private static final class TargetState {
      private LivingEntity Ж;
      private long ся;
      private long с5 = 2500L;
      private boolean 必Ж;
      private boolean 必Э;
      private static final long НАТ = 2500L;
      private static final long НАЧ = 2500L;

      private boolean к弟() {
         return this.Ж != null && System.currentTimeMillis() - this.ся < this.с5;
      }

      private void OЗ() {
         this.必Э = true;
         this.ся = System.currentTimeMillis();
      }

      private void 诶(LivingEntity var1) {
         this.Ж = var1;
         this.ся = System.currentTimeMillis();
         this.с5 = 2500L;
         if (var1.getHealth() > 0.0F) {
            this.必Ж = false;
         }
      }

      private TargetState(LivingEntity var1) {
         this.诶(var1);
      }

      private void method_44f__void(long var1) {
         this.с5 = var1;
         this.ся = System.currentTimeMillis();
      }
   }
}
