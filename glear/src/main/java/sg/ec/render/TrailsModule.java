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
import com.mojang.blaze3d.platform.NativeImage;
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
import java.awt.Color;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public class TrailsModule extends Module {
   private static final String MODULE_NAME = new String("Trails");
   private static final String MODULE_DESCRIPTION = new String("Шлейф рывка");
   private static final String ало = new String("Режим");
   private static final String алЪ = new String("Дима");
   private static final int Ан = 160;
   private static final int А_ = 0;
   private static final double хА = 0.0;
   private final ModeSetting modeSetting;
   private final SliderSetting lifetimeSetting;
   private final SliderSetting densitySetting;
   private final SliderSetting scaleSetting;
   private final BooleanSetting themeColorSetting;
   private final ColorSetting colorSetting;
   private final BooleanSetting selfSetting;
   private final BooleanSetting inFirstPersonSetting;
   private final BooleanSetting playersSetting;
   private final BooleanSetting friendsSetting;
   private final ModeSetting colorModeSetting;
   private final ColorSetting selectedColorSetting;
   private final SliderSetting maxDistanceSetting;
   private final BooleanSetting movementSmoothingSetting;
   private final BooleanSetting segmentsSetting;
   private final BooleanSetting pointsSetting;
   private final BooleanSetting lightingSetting;
   private final SliderSetting trailLengthSetting;
   private final ModeSetting renderQualitySetting;
   private final SliderSetting сЩ;
   private final SliderSetting particleSizeSetting;
   private final SliderSetting ghostSpeedSetting;
   private final TrailHistory trailHistory;
   private ClientLevel field_33;
   private static final String алй = new String("Рывок");
   private final RenderPipeline НЗ;
   private final List<TrailsModule.TrailImpulse> Ню;
   private final List<TrailsModule.PlayerTrail> Нм;
   private final Map<Integer, Vec3> Ны;
   private final List<TrailsModule.TextureFrame> Нь;
   private final List<List<TrailsModule.TextureFrame>> Ни;
   private final Random г;
   private boolean лС;
   private final RenderPipeline НН;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private Vec3 Ед;
   private ClientLevel field_8863__ClientLevel_1pssm9g;
   private static final String алЯ = new String("След");
   private static final String алЦ = new String("Призраки");
   private static final String ал4 = new String("Время жизни");
   private static final String ал6 = new String("Плотность");
   private static final String али = new String("Масштаб");
   private static final String алп = new String("Цвет темы");
   private static final String алЫ = new String("Цвет");
   private static final String алБ = new String("Себе");
   private static final float аля = 1.1F;
   private static final float ал5 = 0.35F;
   private static final float алэ = 2.5F;
   private static final float ал2 = 0.05F;
   private static final String ал西 = new String("В первом лице");
   private static final float ал8 = 12.0F;
   private static final float алю = 4.0F;
   private static final float алм = 20.0F;
   private static final float аль = 0.5F;
   private static final String алК = new String("Игроки");
   private static final float але = 0.55F;
   private static final float алМ = 1.8F;
   private static final float алч = 0.05F;
   private static final String ал弟 = new String("Друзья");
   private static final String алО = new String("Режим цвета");
   private static final int ал诶 = -2342913;
   private static final String алВ = new String("Случайная палитра");
   private static final String алЬ = new String("Свой");
   private static final String алУ = new String("Клиент");
   private static final String алб = new String("Радуга");
   private static final String алС = new String("Выбранный цвет");
   private static final String алИ = new String("Максимальная дистанция");
   private static final String ал衣 = new String("Сглаживание движения");
   private static final String алХ = new String("Сегменты");
   private static final String ал1 = new String("Точки");
   private static final String алн = new String("Освещение");
   private static final double алд = 255.0;
   private static final String ал_ = new String("Длина следа");
   private static final float ал9 = 25.0F;
   private static final float алк = 15.0F;
   private static final float ал3 = 100.0F;
   private static final String алш = new String("Качество отрисовки");
   private static final String алц = new String("Производительность");
   private static final String аДЕ = new String("Качество");
   private static final String аДЗ = new String("Максимальное качество");
   private static final String аДН = new String("Длина шлейфа");
   private static final float ал0 = 0.75F;
   private static final float алу = 0.5F;
   private static final float алI = 1.5F;
   private static final float алы = 0.05F;
   private static final String аДх = new String("Размер частиц");
   private static final String аДД = new String("Скорость призраков");
   private static final String аДр = new String("dimasik/trails_ghosts");
   private static final String аДт = new String("dimasik/dima_trails");
   private static final String аДА = new String("dead_chams");
   private static final float аДЩ = 25.0F;
   private static final float аДа = 10.0F;
   private static final float аДс = 50.0F;
   private static final String аДг = new String("dead_chams");
   private static final float аД必 = 0.6F;
   private static final float аДП = 0.3F;
   private static final float аДф = 1.2F;
   private static final float аДл = 0.05F;
   private static final String аДЖ = new String("Sampler0");
   private static final float аДШ = 3.0F;
   private static final float аДР = 10.0F;
   private static final float аДз = 0.5F;
   private static final String аДЭ = new String("dimasik");
   private static final long аДГ = 1234567891L;
   private static final String аДЙ = new String("dimasik");
   private static final String аДФ = new String("Призраки");
   private static final String аДЮ = new String("Рывок");
   private static final String аДЧ = new String("Производительность");
   private static final String аДв = new String("Максимальное качество");
   private static final String аД7 = new String("Производительность");
   private static final String аДl = new String("Максимальное качество");
   private static final String аДЯ = new String("Производительность");
   private static final double аДъ = 0.08;
   private static final double аДЛ = 0.08;
   private static final float аДO = 16.0F;
   private static final float аДТ = 0.05F;
   private static final String аДЦ = new String("Максимальное качество");
   private static final String аДя = new String("Свой");
   private static final float аДж = 0.3333333F;
   private static final float аДщ = 5.0F;
   private static final String аД5 = new String("Случайная палитра");
   private static final String аДэ = new String("Радуга");
   private static final float аДо = 1.1F;
   private static final float аДЪ = 0.333333F;
   private static final float аДй = 0.035F;
   private static final String аДи = new String("Призраки");
   private static final String аДе = new String("Рывок");
   private static final float аД4 = 0.5F;
   private static final String аДМ = new String("След");
   private static final String аШу = new String("Sampler0");
   private static final String аРа = new String("trails");
   private static final float аД2 = 360.0F;
   private static final int аД6 = -16777216;
   private static final long аД8 = 1000L;
   private static final float аДю = 1000.0F;
   private static final float аДм = 0.8F;
   private static final int аДь = -16777216;
   private static final String аРс = new String("trailsVertices");
   private static final String аР必 = new String("Призраки");
   private static final String аРП = new String("Призраки");
   private static final double аДч = 20.0;
   private static final double аДп = 2.0;
   private static final float аДЫ = 0.65F;
   private static final double аД诶 = 40.0;
   private static final float аДБ = 0.6F;
   private static final float аД西 = 1.25F;
   private static final double аДК = 0.8;
   private static final float аД弟 = 220.0F;
   private static final double аДО = 0.015;
   private static final double аДВ = 0.5;
   private static final double аДЬ = 50.0;
   private static final double аДУ = 360.0;
   private static final double аДб = 0.1;
   private static final double аДС = 1.7;
   private static final double аДд = 1.8;
   private static final double аДИ = 1.7;
   private static final float аД9 = 0.08F;
   private static final float аДк = 0.16F;
   private static final float аД3 = 0.3F;
   private static final float аД衣 = 0.56F;
   private static final float аДХ = 12.0F;
   private static final float аД1 = 12.0F;
   private static final float аДн = 12.0F;
   private static final float аД_ = 0.05F;
   private static final double аД0 = 100.0;
   private static final double аДу = 360.0;
   private static final double аДI = 180.0;
   private static final double аДы = 360.0;
   private static final double аДш = 180.0;
   private static final float аДц = 0.25F;
   private static final float аШЕ = 0.05F;
   private static final float аШЗ = 0.033F;
   private static final float аШН = 0.1F;
   private static final float аШЩ = 0.45F;
   private static final float аШа = 0.033F;
   private static final float аШс = 0.1F;
   private static final float аШх = 0.15F;
   private static final float аШ必 = 1.75F;
   private static final float аШП = 1.75F;
   private static final float аШф = 0.21568628F;
   private static final float аШл = 6.0F;
   private static final float аШД = 4.0F;
   private static final float аШШ = 0.43137255F;
   private static final float аШР = 0.8F;
   private static final float аШз = 0.02F;
   private static final float аШр = 255.0F;
   private static final float аШГ = 255.0F;
   private static final float аШт = 1.33333F;
   private static final float аША = 0.5F;
   private static final float аШг = 0.5F;
   private static final int аШЖ = 16777215;
   private static final int аШЭ = 16777215;
   private static final int аШЙ = 1052688;
   private static final float аШФ = 0.6F;
   private static final float аШЮ = 1.25F;
   private static final float аШъ = 0.15625F;
   private static final float аШЛ = 0.4F;
   private static final float аШO = 1.5F;
   private static final float аШТ = 0.75F;
   private static final float аШЧ = 0.05F;
   private static final float аШв = -1.0F;
   private static final float аШж = 0.02F;
   private static final float аШщ = 255.0F;
   private static final float аШ7 = 0.2F;
   private static final float аШl = 1.05F;
   private static final float аШо = 0.12F;
   private static final float аШЪ = 0.28F;
   private static final double аШй = 1.55;
   private static final double аШЯ = 0.2;
   private static final double аШЦ = 1.15;
   private static final float аШ4 = 0.95F;
   private static final float аШя = 0.65F;
   private static final double аШ5 = 0.002;
   private static final double аШэ = 0.004;
   private static final double аШ2 = 0.72;
   private static final double аШ6 = 0.72;
   private static final double аШ8 = 4.0;
   private static final double аШю = 0.12;
   private static final double аШм = -1.0;
   private static final double аШь = 1.0E-4;
   private static final float аШи = 0.15F;
   private static final double аШе = 0.06;
   private static final double аШМ = 0.12;
   private static final double аШч = 12.0;
   private static final double аШп = 4.0;
   private static final double аШЫ = 0.2;
   private static final long аШ诶 = 350L;
   private static final float аШБ = 1000.0F;
   private static final double аШ西 = 8.0;
   private static final double аШК = 0.1;
   private static final double аШ弟 = 0.7;
   private static final double аШО = 0.5;
   private static final double аШВ = 0.22;
   private static final double аШЬ = 0.12;
   private static final double аШУ = 0.14;
   private static final double аШб = 0.12;
   private static final double аШС = 0.5;
   private static final double аШд = 0.3;
   private static final double аШИ = 0.5;
   private static final double аШ9 = 0.14;
   private static final double аШк = 1.0E-4;
   private static final float аШ3 = 0.42F;
   private static final float аШ衣 = 0.14F;
   private static final float аШХ = 0.08F;
   private static final float аШ1 = 0.9F;
   private static final float аШн = 0.1F;
   private static final double аШ_ = 0.5;
   private static final double аШ0 = 12.0;
   private static final String аРф = new String("Призраки");
   private static final double аШI = 0.5;
   private static final double аШы = 0.5;
   private static final float аШш = 0.5F;
   private static final float аШц = -2.0F;
   private static final double аРЕ = 2.0;
   private static final float аРЗ = 360.0F;
   private static final float аРН = 180.0F;
   private static final float аРЩ = 360.0F;
   private static final String аРл = new String("Рывок");
   private static final String аРД = new String("Рывок");
   private static final float аРх = 0.02F;
   private static final String аРШ = new String("Рывок");
   private static final String аРР = new String("Рывок");
   private static final String аРз = new String("Рывок");
   private static final String аРр = new String("Рывок");
   private static final String аРГ = new String("Рывок");
   private static final String аРт = new String("Рывок");
   private static final String аРА = new String("Свой");
   private static final String аРг = new String("Рывок");
   private static final String аРЖ = new String("Рывок");
   private static final String аРЭ = new String("Рывок");
   private static final String аРЙ = new String("Рывок");
   private static final String аРФ = new String("Рывок");
   private static final String аРЮ = new String("Дима");
   private static final String аРъ = new String("Дима");
   private static final String аРЛ = new String("Дима");
   private static final String аРO = new String("Дима");
   private static final String аРТ = new String("Дима");
   private static final String аРЧ = new String("dimasik");
   private static final String аРв = new String("images/particles/bloom.png");
   private static final String аРж = new String("dimasik");
   private static final String аРщ = new String("images/trails/waithporno.png");
   private static final String аР7 = new String("dimasik");
   private static final String аРl = new String("images/dashtrail/dashbloomsample.png");
   private static final String аРо = new String("targetesp/glow");
   private static final Identifier ЕА = Identifier.fromNamespaceAndPath(аРЧ, аРв);
   private static final Identifier Ег = Identifier.fromNamespaceAndPath(аРж, аРщ);
   private static final Identifier ЕЖ = Identifier.fromNamespaceAndPath(аР7, аРl);
   private static final int[] field_5f = new int[]{11, 23, 32, 16, 32};
   private static final Identifier ЕЭ = ResourceIdentifiers.image(аРо);

   private int з(
      BufferBuilder var1,
      Matrix4f var2,
      Vec3 var3,
      Vec3 var4,
      Vec3 var5,
      Vec3 var6,
      double var7,
      double var9,
      double var11,
      int var13,
      int var14,
      int var15,
      int var16
   ) {
      double var17 = var9 * 0.5;
      double sx = var11 * 0.5;
      Vec3 sxx = var3.add(var6.scale(var7));
      Vec3 sxxx = sxx.add(var4.scale(-var17)).add(var5.scale(sx));
      Vec3 sxxxx = sxx.add(var4.scale(var17)).add(var5.scale(sx));
      Vec3 sxxxxx = sxx.add(var4.scale(var17)).add(var5.scale(-sx));
      Vec3 sxxxxxx = sxx.add(var4.scale(-var17)).add(var5.scale(-sx));
      this.Б(var1, var2, sxxx, 0.0F, 0.0F, var13);
      this.Б(var1, var2, sxxxx, 1.0F, 0.0F, var14);
      this.Б(var1, var2, sxxxxx, 1.0F, 1.0F, var15);
      this.Б(var1, var2, sxxxxxx, 0.0F, 1.0F, var16);
      return 4;
   }

   private void В3() {
      this.Вк();
      this.Ню.clear();
      this.Нм.clear();
      this.Ны.clear();
      this.Ед = null;
      this.field_8863__ClientLevel_1pssm9g = null;
      SledTrailRenderer.МЙ();
   }

   private void Й0(WorldRenderEvent var1) {
      if (MC.options.getCameraType().isFirstPerson()) {
         SledTrailRenderer.МЙ();
      } else {
         SledTrailRenderer.TrailParameters var2 = this.method_437__ck6v8zzT20X12HpB_NJGktvENek9Eph6J_12cvzxw();
         SledTrailRenderer.а(MC.player, var1.getDeltaTracker().getGameTimeDeltaPartialTick(true), var2);
         SledTrailRenderer.а(var1, var2);
      }
   }

   private void ВЧ() {
      long var1 = System.currentTimeMillis();
      this.Ню.removeIf(var2 -> var2.method_5fc5__boolean(var1));
   }

   private float о8() {
      String var1 = this.renderQualitySetting.getSelectedOption().getName();

      return switch (var1) {
         case "Производительность" -> 0.3333333F;
         case "Максимальное качество" -> 5.0F;
         default -> 1.0F;
      };
   }

   private float ор() {
      float var1 = 0.035F;
      String var2 = this.renderQualitySetting.getSelectedOption().getName();

      return switch (var2) {
         case "Производительность" -> var1 * 2.0F;
         case "Максимальное качество" -> var1 * 0.5F;
         default -> var1;
      };
   }

   @Override
   public void onEnable() {
      this.В3();
      this.ВЫ();
   }

   private void з(Vec3 var1, Vec3 var2, Vec3 var3, float var4, double var5) {
      while (this.Ню.size() >= 160) {
         this.Ню.removeFirst();
      }

      ThreadLocalRandom var7 = ThreadLocalRandom.current();
      long var8 = Math.max(350L, (long)(this.lifetimeSetting.getValue() * 1000.0F));
      float var10 = this.scaleSetting.getValue();
      float var11 = Mth.clamp((float)(var5 * 8.0), 0.0F, 1.0F);
      int var12 = 2 + var7.nextInt(2);

      for (int var13 = 0; var13 < var12; var13++) {
         if (this.Ню.size() >= 160) {
            this.Ню.removeFirst();
         }

         double var14 = (var7.nextDouble() - 0.1) * (double)var4 * 0.7;
         double var16 = (var7.nextDouble() - 0.5) * (0.22 + (double)var11 * 0.12);
         double var18 = var7.nextDouble() * (0.14 + (double)var11 * 0.12);
         Vec3 var20 = var1.add(0.0, var14, 0.0).add(var3.scale(var16)).add(var2.scale(var18));
         Vec3 var21 = var2.add(var3.scale((var7.nextDouble() - 0.5) * 0.3)).add(0.0, (var7.nextDouble() - 0.5) * 0.14, 0.0);
         var21 = var21.lengthSqr() < 1.0E-4 ? var2 : var21.normalize();
         float var22 = var10 * (0.42F + var7.nextFloat() * 0.14F + var11 * 0.08F);
         float var23 = var22 * (0.9F + var7.nextFloat() * 0.1F);
         float var24 = (float)((var7.nextDouble() - 0.5) * 12.0);
         this.Ню.add(new TrailsModule.TrailImpulse(var20, var21, var22, var23, var24, var8));
      }
   }

   private SledTrailRenderer.TrailParameters method_437__ck6v8zzT20X12HpB_NJGktvENek9Eph6J_12cvzxw() {
      int var1 = ThemeEditor.Я(ThemeColorRole.MAIN);
      int var2 = ThemeEditor.Я(ThemeColorRole.MAIN_TWO);
      if ((var2 & 16777215) == (var1 & 16777215)) {
         var2 = ColorUtils.lerpRgbaVector(var1, 1052688, 0.6F);
      }

      return new SledTrailRenderer.TrailParameters(1.25F, 1000, 20, 0.15625F, 0.4F, 1.5F, 0.75F, 0.0F, 0.05F, true, false, var1, var2);
   }

   private void Н(BufferBuilder var1, Identifier var2, int var3) {
      this.з(var1, var2, var3, this.НН);
   }

   private void ЙВ(WorldRenderEvent var1) {
      if (MC.options.getCameraType().isFirstPerson()) {
         this.Вк();
      } else {
         if (this.field_33 != MC.level) {
            this.Вк();
         }

         this.field_33 = MC.level;
         int var2 = this.сЩ.getValue().intValue() * 30;
         float var3 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         double var4 = ((double)MC.level.getGameTime() + (double)var3) / 20.0;
         Vec3 var6 = new Vec3(
            Mth.lerp((double)var3, MC.player.xo, MC.player.getX()),
            Mth.lerp((double)var3, MC.player.yo, MC.player.getY()),
            Mth.lerp((double)var3, MC.player.zo, MC.player.getZ())
         );
         this.trailHistory.update(var6, var4, var2);
         TrailHistory.Sample var7 = this.trailHistory.sample(var2);
         Camera var8 = MC.gameRenderer.mainCamera();
         Vec3 var9 = з(new Vector3f(1.0F, 0.0F, 0.0F).rotate(var8.rotation()));
         Vec3 var10 = з(new Vector3f(0.0F, 1.0F, 0.0F).rotate(var8.rotation()));
         Matrix4f var11 = var1.getPoseStack().last().pose();
         BufferBuilder var12 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         int var13 = 0;
         double var14 = var4 * 2.0 * (double)this.ghostSpeedSetting.getValue().floatValue();
         float var16 = 0.65F;
         int var17 = var7.points().size();
         float var18 = (float)Math.min(1.0, 40.0 / var7.length());
         float var19 = this.particleSizeSetting.getValue() / 0.6F * 1.25F;

         for (int var20 = 0; var20 < 3; var16 = -var16) {
            for (int var21 = 0; var21 < var17; var21++) {
               TrailHistory.Point var22 = var7.points().get(var21);
               float var23 = (float)Mth.clamp((var4 - var22.time()) / 0.8, 0.0, 1.0);
               float var24 = 1.0F - (float)var21 / (float)var7.length();
               float var25 = 1.0F - var23 * var23;
               int var26 = (int)(220.0F * var24 * var25 * var18);
               if (var26 > 5) {
                  double var27 = var14 - (double)var21 * 0.015;
                  double var29 = (Math.sin(var27) + 1.0) * 0.5;
                  double var31 = Math.toRadians((double)(var20 * 90) + var27 * 50.0 % 360.0);
                  Vec3 var33 = var22.position()
                     .subtract(var8.position())
                     .add(Math.cos(var31) * (double)var16, var20 % 2 == 0 ? 0.1 + 1.7 * var29 : 1.8 - 1.7 * var29, Math.sin(var31) * (double)var16);
                  float var34 = (0.08F + 0.16F * var24) * var25 * var19;
                  float var35 = (0.3F + 0.56F * var24) * var25 * var19;
                  var33 = var33.add((double)(-var34 / 12.0F), (double)(-var34 / 12.0F), 0.0)
                     .add(var9.scale((double)(var34 / 12.0F)))
                     .add(var10.scale((double)(var34 / 2.0F)));
                  int var36 = Math.round((float)var26 * 0.05F);
                  var13 += this.з(
                     var12,
                     var11,
                     var33,
                     var9,
                     var10,
                     Vec3.ZERO,
                     0.0,
                     (double)var35,
                     (double)var35,
                     this.з(var21 * 2, var36, var4),
                     this.з(var21 * 4, var36, var4),
                     this.з(var21 * 8, var36, var4),
                     this.з(var21 * 16, var36, var4)
                  );
                  var13 += this.з(
                     var12,
                     var11,
                     var33,
                     var9,
                     var10,
                     Vec3.ZERO,
                     0.0,
                     (double)var34,
                     (double)var34,
                     this.з(var21 * 2, var26, var4),
                     this.з(var21 * 4, var26, var4),
                     this.з(var21 * 8, var26, var4),
                     this.з(var21 * 16, var26, var4)
                  );
               }
            }

            var20++;
         }

         this.з(var12, ЕЭ, var13, this.НЗ);
      }
   }

   private boolean П(Player var1) {
      boolean var2 = var1 == MC.player;
      if (!var2) {
         double var3 = (double)MC.player.distanceTo(var1);
         if (var3 > (double)this.maxDistanceSetting.getValue().floatValue()) {
            return false;
         } else {
            boolean var5 = DimasikClient.getInstance().getManagers().getFriends().containsName(var1.getGameProfile().name());
            return var5 ? this.friendsSetting.getValue() : this.playersSetting.getValue();
         }
      } else {
         return !this.selfSetting.getValue() ? false : this.inFirstPersonSetting.getValue() || !MC.options.getCameraType().isFirstPerson();
      }
   }

   public TrailsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(ало, new SettingOption(алЪ), new SettingOption(алй), new SettingOption(алЯ), new SettingOption(алЦ));
      this.lifetimeSetting = new SliderSetting(ал4, 1.1F, 0.35F, 2.5F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(аРТ));
      this.densitySetting = new SliderSetting(ал6, 12.0F, 4.0F, 20.0F).withStep(0.5F).visibleWhen(() -> this.modeSetting.is(аРO));
      this.scaleSetting = new SliderSetting(али, 1.0F, 0.55F, 1.8F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(аРЛ));
      this.themeColorSetting = new BooleanSetting(алп, true).visibleWhen(() -> this.modeSetting.is(аРъ));
      this.colorSetting = new ColorSetting(алЫ, false, -2342913).visibleWhen(() -> this.modeSetting.is(аРЮ) && !this.themeColorSetting.getValue());
      this.selfSetting = new BooleanSetting(алБ, true).visibleWhen(() -> this.modeSetting.is(аРФ));
      this.inFirstPersonSetting = new BooleanSetting(ал西, true).visibleWhen(() -> this.modeSetting.is(аРЙ) && this.selfSetting.getValue());
      this.playersSetting = new BooleanSetting(алК, false).visibleWhen(() -> this.modeSetting.is(аРЭ));
      this.friendsSetting = new BooleanSetting(ал弟, true).visibleWhen(() -> this.modeSetting.is(аРЖ));
      this.colorModeSetting = new ModeSetting(алО, 0, new SettingOption(алВ), new SettingOption(алЬ), new SettingOption(алУ), new SettingOption(алб))
         .visibleWhen(() -> this.modeSetting.is(аРг));
      this.selectedColorSetting = new ColorSetting(алС, false, ColorUtils.packArgb(170, 40, 255, 255.0))
         .visibleWhen(() -> this.modeSetting.is(аРт) && this.colorModeSetting.is(аРА));
      this.maxDistanceSetting = new SliderSetting(алИ, 25.0F, 15.0F, 100.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.modeSetting.is(аРГ) && (this.playersSetting.getValue() || this.friendsSetting.getValue()));
      this.movementSmoothingSetting = new BooleanSetting(ал衣, false).visibleWhen(() -> this.modeSetting.is(аРр));
      this.segmentsSetting = new BooleanSetting(алХ, false).visibleWhen(() -> this.modeSetting.is(аРз));
      this.pointsSetting = new BooleanSetting(ал1, true).visibleWhen(() -> this.modeSetting.is(аРР));
      this.lightingSetting = new BooleanSetting(алн, true).visibleWhen(() -> this.modeSetting.is(аРШ));
      this.trailLengthSetting = new SliderSetting(ал_, 0.75F, 0.5F, 1.5F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(аРД));
      this.renderQualitySetting = new ModeSetting(алш, 1, new SettingOption(алц), new SettingOption(аДЕ), new SettingOption(аДЗ))
         .visibleWhen(() -> this.modeSetting.is(аРл));
      this.сЩ = new SliderSetting(аДН, 25.0F, 10.0F, 50.0F).withStep(1.0F).visibleWhen(() -> this.modeSetting.is(аРф));
      this.particleSizeSetting = new SliderSetting(аДх, 0.6F, 0.3F, 1.2F).withStep(0.05F).visibleWhen(() -> this.modeSetting.is(аРП));
      this.ghostSpeedSetting = new SliderSetting(аДД, 3.0F, 1.0F, 10.0F).withStep(0.5F).visibleWhen(() -> this.modeSetting.is(аР必));
      this.trailHistory = new TrailHistory();
      this.НЗ = GlowBillboardGeometry.createPipeline(аДр, CompareOp.ALWAYS_PASS);
      this.Ню = new ArrayList<>();
      this.Нм = new ArrayList<>();
      this.Ны = new HashMap<>();
      this.Нь = new ArrayList<>();
      this.Ни = new ArrayList<>();
      this.г = new Random(1234567891L);
      this.НН = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(аДт)
         .withVertexShader(ResourceIdentifiers.core(аДА))
         .withFragmentShader(ResourceIdentifiers.core(аДг))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(аДЖ)
         .build();
      this.playerTickEventListener = this::з8;
      this.worldRenderEventListener = this::Й2;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.lifetimeSetting,
            this.densitySetting,
            this.scaleSetting,
            this.themeColorSetting,
            this.colorSetting,
            this.selfSetting,
            this.inFirstPersonSetting,
            this.playersSetting,
            this.friendsSetting,
            this.colorModeSetting,
            this.selectedColorSetting,
            this.maxDistanceSetting,
            this.movementSmoothingSetting,
            this.segmentsSetting,
            this.pointsSetting,
            this.lightingSetting,
            this.trailLengthSetting,
            this.renderQualitySetting,
            this.сЩ,
            this.particleSizeSetting,
            this.ghostSpeedSetting
         }
      );
   }

   private int Ol() {
      String var1 = this.colorModeSetting.getSelectedOption().getName();

      return switch (var1) {
         case "Свой" -> this.selectedColorSetting.getValue();
         case "Случайная палитра" -> Color.getHSBColor((float)this.г.nextInt(361) / 360.0F, 1.0F, 1.0F).getRGB() | 0xFF000000;
         case "Радуга" -> Color.getHSBColor((float)(System.currentTimeMillis() % 1000L) / 1000.0F, 0.8F, 1.0F).getRGB() | 0xFF000000;
         default -> ThemeEditor.Я(ThemeColorRole.MAIN);
      };
   }

   private void Йт(WorldRenderEvent var1) {
      this.ВЫ();
      if (!this.Нм.isEmpty()) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Camera var3 = MC.gameRenderer.mainCamera();
         Vec3 var4 = var3.position();
         PoseStack var5 = var1.getPoseStack();
         float var6 = this.оа();
         float var7 = this.lightingSetting.getValue() ? 1.0F : 0.0F;
         boolean var8 = this.pointsSetting.getValue() || this.segmentsSetting.getValue();
         ArrayList<TrailsModule.PlayerTrail> var9 = new ArrayList<>();

         for (TrailsModule.PlayerTrail var11 : this.Нм) {
            var11.гм();
            if (var11.必Э >= 0.05F && var11.З.Л() != null) {
               var9.add(var11);
            }
         }

         if (!var9.isEmpty()) {
            Map<Identifier, List<TrailsModule.PlayerTrail>> var32 = new HashMap<>();

            for (TrailsModule.PlayerTrail var12 : var9) {
               var32.computeIfAbsent(var12.З.Л().id, var0 -> new ArrayList<>()).add(var12);
            }

            for (Entry<Identifier, List<TrailsModule.PlayerTrail>> var36 : var32.entrySet()) {
               BufferBuilder var13 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
               int var14 = 0;

               for (TrailsModule.PlayerTrail var16 : var36.getValue()) {
                  TrailsModule.TextureFrame var17 = var16.З.Л();
                  if (var17 != null) {
                     float var18 = var16.必Э;
                     double var19 = var16.Е(var2) - var4.x;
                     double var21 = var16.э(var2) - var4.y;
                     double var23 = var16.О(var2) - var4.z;
                     float var25 = 0.033F * var18 * var6 * 0.1F;
                     float var26 = (float)var17.w * var25;
                     float var27 = (float)var17.h * var25;
                     int var28 = ColorUtils.lerpRgbaVector(var16.хУ, -1, 0.45F);
                     var28 = ColorUtils.withOpacity(this.П(var28, 1.0F), var18);
                     var14 += this.з(var13, var5, var19, var21, var23, var26, var27, var16.я[0], var16.я[1], var28);
                  }
               }

               this.Н(var13, var36.getKey(), var14);
            }

            BufferBuilder var35 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var37 = 0;

            for (TrailsModule.PlayerTrail var40 : var9) {
               TrailsModule.TextureFrame var43 = var40.З.Л();
               if (var43 != null) {
                  float var45 = var40.必Э;
                  double var47 = var40.Е(var2) - var4.x;
                  double var50 = var40.э(var2) - var4.y;
                  double var51 = var40.О(var2) - var4.z;
                  float var52 = 0.033F * var45 * var6 * 0.1F;
                  float var24 = (float)var43.w * var52;
                  float var54 = (float)var43.h * var52;
                  float var56 = (float)Math.sqrt((double)(var24 * var24 + var54 * var54));
                  float var58 = 1.0F - var40.хХ();
                  int var61 = ColorUtils.lerpRgbaVector(var40.хУ, -1, 0.15F);
                  var37 += this.з(
                     var35,
                     var5,
                     var47,
                     var50,
                     var51,
                     var56 / 1.75F * 2.0F,
                     var56 / 1.75F * 2.0F,
                     var3.yRot(),
                     var3.xRot(),
                     ColorUtils.withOpacity(var61, 0.21568628F * var45)
                  );
                  if (var7 > 0.0F) {
                     float var29 = var45 * var7;
                     float var30 = var56 * (1.0F + 6.0F * var58 * var29);
                     int var31 = ColorUtils.withOpacity(this.П(var61, var29 / 4.0F), Math.min(var29 / 2.0F / var6, 1.0F) * 0.43137255F);
                     var37 += this.з(var35, var5, var47, var50, var51, var30, var30, var3.yRot(), var3.xRot(), var31);
                  }
               }
            }

            this.Н(var35, ЕЖ, var37);
            if (var8) {
               BufferBuilder var39 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
               int var41 = 0;

               for (TrailsModule.PlayerTrail var46 : var9) {
                  if (!var46.Еl.isEmpty()) {
                     float var48 = var46.必Э;
                     double var49 = var46.Е(var2) - var4.x;
                     double var20 = var46.э(var2) - var4.y;
                     double var22 = var46.О(var2) - var4.z;
                     float var53 = this.ор() * (0.8F + var48);

                     for (TrailsModule.TrailNode var57 : var46.Еl) {
                        float var59 = зР((float)(var57.method_448__double() * (double)var48));
                        if (!(var59 < 0.02F)) {
                           int var62 = ColorUtils.lerpRgbaVector(var46.хУ, ColorUtils.withOpacity(-1, (float)ColorUtils.alpha(var46.хУ) / 255.0F), var59);
                           var62 = ColorUtils.withOpacity(var62, (float)ColorUtils.alpha(var62) / 255.0F * var59 / 1.33333F);
                           var41 += this.з(
                              var39, var5, var49 + var57.ц(var2), var20 + var57.и(var2), var22 + var57.Б(var2), var53, var53, var3.yRot(), var3.xRot(), var62
                           );
                           var41 += this.з(
                              var39, var5, var49 - var57.ц(var2), var20 - var57.и(var2), var22 - var57.Б(var2), var53, var53, var3.yRot(), var3.xRot(), var62
                           );
                        }
                     }
                  }
               }

               this.Н(var39, ЕЖ, var41);
            }
         }
      }
   }

   private void з(Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, long var6, int var8, int var9, int var10, boolean var11) {
      BufferBuilder var12 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var13 = 0;

      for (TrailsModule.TrailImpulse var15 : this.Ню) {
         float var16 = var15.method_5fc5__float(var6);
         float var17 = var15.д(var6);
         if (!(var17 <= 0.02F)) {
            int var18 = Mth.clamp((int)(255.0F * var17), 0, 255);
            if (var18 > 4) {
               Vec3 var19 = var15.д.subtract(var2);
               float var20 = (float)var15.И.dot(var3);
               float var21 = (float)var15.И.dot(var4);
               float var22 = (float)Math.toDegrees(Math.atan2((double)var21, (double)var20)) + var15.фъ;
               double var23 = Math.toRadians((double)var22);
               double var25 = Math.cos(var23);
               double var27 = Math.sin(var23);
               Vec3 var29 = var3.scale(var25).add(var4.scale(-var27));
               Vec3 var30 = var3.scale(var27).add(var4.scale(var25));
               float var31 = 1.0F - var16 * 0.2F;
               double var32 = (double)(var15.фФ * var31);
               double var34 = (double)(var15.фЮ * (1.05F - var16 * 0.12F));
               if (var11) {
                  int var36 = ColorUtils.packArgb(var8, var9, var10, (double)Mth.clamp((int)((float)var18 * 0.28F), 0, 255));
                  double var37 = var32 * (1.55 - (double)var16 * 0.2);
                  var13 += this.з(var12, var1, var19, var29, var30, var5, 0.0, var37, var37, var36, var36, var36, var36);
               } else {
                  double var41 = Math.max(var32, var34) * 1.15;
                  int var38 = ColorUtils.packArgb(var8, var9, var10, (double)Mth.clamp((int)((float)var18 * 0.95F), 0, 255));
                  int var39 = ColorUtils.packArgb(255, 255, 255, (double)Mth.clamp((int)((float)var18 * 0.65F), 0, 255));
                  var13 += this.з(var12, var1, var19, var29, var30, var5, 0.002, var41, var41, var38, var38, var38, var38);
                  var13 += this.з(var12, var1, var19, var29, var30, var5, 0.004, var41 * 0.72, var41 * 0.72, var39, var39, var39, var39);
               }
            }
         }
      }

      this.Н(var12, var11 ? ЕА : Ег, var13);
   }

   private float оа() {
      String var1 = this.renderQualitySetting.getSelectedOption().getName();

      return switch (var1) {
         case "Производительность" -> 1.1F;
         case "Максимальное качество" -> 0.333333F;
         default -> 1.0F;
      };
   }

   private void Вк() {
      this.trailHistory.clear();
      this.field_33 = null;
   }

   private TrailsModule.TextureFrame з(Identifier var1) {
      int var2 = 48;
      int var3 = 48;

      try {
         Optional<Resource> var4 = MC.getResourceManager().getResource(var1);
         if (var4.isPresent()) {
            try (InputStream var5 = var4.get().open()) {
               NativeImage var6 = NativeImage.read(var5);

               try {
                  var2 = var6.getWidth();
                  var3 = var6.getHeight();
               } catch (Throwable var11) {
                  if (var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var10) {
                        var11.addSuppressed(var10);
                     }
                  }

                  throw var11;
               }

               if (var6 != null) {
                  var6.close();
               }
            }
         }
      } catch (Exception var13) {
      }

      return new TrailsModule.TextureFrame(var1, var2, var3);
   }

   private void И(Vec3 var1) {
      if (MC.player.isHandsBusy()) {
         this.Ед = var1;
      } else if (this.Ед == null) {
         this.Ед = var1;
      } else if (this.Ед.distanceToSqr(var1) > 4.0) {
         this.Ед = var1;
      } else {
         Vec3 var2 = var1.subtract(this.Ед);
         double var3 = var2.length();
         if (!(var3 < 0.12)) {
            Vec3 var5 = var2.scale(1.0 / var3);
            Vec3 var6 = var5.scale(-1.0);
            Vec3 var7 = new Vec3(-var5.z, 0.0, var5.x);
            var7 = var7.lengthSqr() < 1.0E-4 ? new Vec3(1.0, 0.0, 0.0) : var7.normalize();
            float var8 = MC.player.getBbHeight() - (MC.player.isShiftKeyDown() ? 0.15F : 0.0F);
            double var9 = Math.max(0.06, 0.12 * (12.0 / Math.max(4.0, (double)this.densitySetting.getValue().floatValue())));
            int var11 = Mth.clamp((int)Math.floor(var3 / var9), 1, 12);

            for (int var12 = 1; var12 <= var11; var12++) {
               double var13 = (double)var12 / (double)var11;
               Vec3 var15 = this.Ед.add(var2.scale(var13)).add(0.0, (double)var8 * 0.2, 0.0);
               this.з(var15, var6, var7, var8, var9);
            }

            this.Ед = var1;
         }
      }
   }

   private void Й2(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.field_8863__ClientLevel_1pssm9g != null && this.field_8863__ClientLevel_1pssm9g != MC.level) {
            this.Ню.clear();
            this.Нм.clear();
            this.Ед = null;
            this.Ны.clear();
            SledTrailRenderer.МЙ();
         }

         this.field_8863__ClientLevel_1pssm9g = MC.level;
         if (this.modeSetting.is(аДи)) {
            SledTrailRenderer.МЙ();
            this.Ню.clear();
            this.Нм.clear();
            this.Ед = null;
            this.ЙВ(var1);
         } else if (this.modeSetting.is(аДе)) {
            SledTrailRenderer.МЙ();
            this.Йт(var1);
         } else if (this.modeSetting.is(аДМ)) {
            this.Ню.clear();
            this.Нм.clear();
            this.Ед = null;
            this.Й0(var1);
         } else {
            SledTrailRenderer.МЙ();
            this.Й8(var1);
         }
      } else {
         this.В3();
      }
   }

   private int з(int var1, int var2, double var3) {
      double var5 = (var3 * 100.0 + (double)var1) % 360.0;
      float var7 = (float)((var5 >= 180.0 ? 360.0 - var5 : var5) / 180.0);
      int var8 = ThemeEditor.Я(ThemeColorRole.MAIN);
      int var9 = ColorUtils.lerpRgbaVector(var8, this.П(var8, 0.25F), var7);
      return ColorUtils.packArgb(ColorUtils.red(var9), ColorUtils.green(var9), ColorUtils.blue(var9), (double)var2);
   }

   private void Б(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4, float var5, int var6) {
      Vector4f var7 = ColorUtils.normalizedArgb(var6);
      var1.addVertex(var2, (float)var3.x, (float)var3.y, (float)var3.z).setUv(var4, var5).setColor(var7.x, var7.y, var7.z, var7.w);
   }

   private int П(int var1, float var2) {
      var2 = Mth.clamp(var2, 0.0F, 1.0F);
      return ColorUtils.packArgb(
         (int)((float)ColorUtils.red(var1) * var2),
         (int)((float)ColorUtils.green(var1) * var2),
         (int)((float)ColorUtils.blue(var1) * var2),
         (double)ColorUtils.alpha(var1)
      );
   }

   private void з(BufferBuilder var1, Identifier var2, int var3, RenderPipeline var4) {
      MeshData var5 = var1.build();
      if (var5 != null) {
         if (var3 == 0) {
            var5.close();
         } else {
            GpuBuffer var6 = null;

            try {
               DrawState var7 = var5.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               var6 = RenderSystem.getDevice().createBuffer(() -> аРс, 32, var5.vertexBuffer());
               RenderTarget var12 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var14 = MC.getTextureManager().getTexture(var2);
               RenderPass var15 = var13.createRenderPass(
                  () -> аРа, var12.getColorTextureView(), Optional.empty(), var12.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var15);
                  var15.setPipeline(var4);
                  var15.bindTexture(аШу, var14.getTextureView(), var14.getSampler());
                  var15.setVertexBuffer(0, var6.slice());
                  var15.setIndexBuffer(var10, var11);
                  var15.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var23) {
                  if (var15 != null) {
                     try {
                        var15.close();
                     } catch (Throwable var22) {
                        var23.addSuppressed(var22);
                     }
                  }

                  throw var23;
               }

               if (var15 != null) {
                  var15.close();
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

   private void ВЫ() {
      if (!this.лС) {
         this.лС = true;
         this.Нь.clear();
         this.Ни.clear();

         for (int var1 = 1; var1 <= 21; var1++) {
            this.Нь.add(this.з(Identifier.fromNamespaceAndPath(аДЭ, "images/dashtrail/dashcubics/dashcubic" + var1 + ".png")));
         }

         for (int var5 = 0; var5 < field_5f.length; var5++) {
            ArrayList var2 = new ArrayList();
            int var3 = field_5f[var5];

            for (int var4 = 1; var4 <= var3; var4++) {
               var2.add(this.з(Identifier.fromNamespaceAndPath(аДЙ, "images/dashtrail/group_dashs/group" + (var5 + 1) + "/dashcubic" + var4 + ".png")));
            }

            this.Ни.add(var2);
         }
      }
   }

   private static float зР(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      return var0 < 0.5F ? 2.0F * var0 * var0 : 1.0F - (float)Math.pow((double)(-2.0F * var0 + 2.0F), 2.0) / 2.0F;
   }

   private static float а(float var0, float var1) {
      float var2 = Math.abs(var0 - var1) % 360.0F;
      return var2 > 180.0F ? 360.0F - var2 : var2;
   }

   private int OЦ() {
      return (int)((float)(550 + this.г.nextInt(300)) * this.trailLengthSetting.getValue());
   }

   private void Й8(WorldRenderEvent var1) {
      if (!MC.options.getCameraType().isFirstPerson()) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = new Vec3(
            Mth.lerp((double)var2, MC.player.xo, MC.player.getX()),
            Mth.lerp((double)var2, MC.player.yo, MC.player.getY()),
            Mth.lerp((double)var2, MC.player.zo, MC.player.getZ())
         );
         this.И(var3);
         this.ВЧ();
         if (!this.Ню.isEmpty()) {
            Camera var4 = MC.gameRenderer.mainCamera();
            Vec3 var5 = var4.position();
            Vec3 var6 = з(new Vector3f(0.0F, 1.0F, 0.0F).rotate(var4.rotation())).normalize();
            Vec3 var7 = з(new Vector3f(-1.0F, 0.0F, 0.0F).rotate(var4.rotation())).normalize();
            Vec3 var8 = з(new Vector3f(0.0F, 0.0F, 1.0F).rotate(var4.rotation())).normalize();
            Matrix4f var9 = var1.getPoseStack().last().pose();
            int var10 = this.themeColorSetting.getValue() ? ColorUtils.animatedAccent(0) : this.colorSetting.getValue();
            int var11 = ColorUtils.red(var10);
            int var12 = ColorUtils.green(var10);
            int var13 = ColorUtils.blue(var10);
            long var14 = System.currentTimeMillis();
            this.з(var9, var5, var7, var6, var8, var14, var11, var12, var13, true);
            this.з(var9, var5, var7, var6, var8, var14, var11, var12, var13, false);
         }
      }
   }

   private static Vec3 з(Vector3f var0) {
      return new Vec3((double)var0.x(), (double)var0.y(), (double)var0.z());
   }

   @Override
   public void onDisable() {
      this.В3();
   }

   private int з(BufferBuilder var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, int var13) {
      float var14 = var9 * 0.5F;
      float var15 = var10 * 0.5F;
      var2.pushPose();
      var2.translate(var3, var5, var7);
      var2.mulPose(Axis.YP.rotationDegrees(-var11));
      var2.mulPose(Axis.XP.rotationDegrees(var12));
      Matrix4f var16 = var2.last().pose();
      Vector4f var17 = ColorUtils.normalizedArgb(var13);
      var1.addVertex(var16, -var14, -var15, 0.0F).setUv(0.0F, 0.0F).setColor(var17.x, var17.y, var17.z, var17.w);
      var1.addVertex(var16, -var14, var15, 0.0F).setUv(0.0F, 1.0F).setColor(var17.x, var17.y, var17.z, var17.w);
      var1.addVertex(var16, var14, var15, 0.0F).setUv(1.0F, 1.0F).setColor(var17.x, var17.y, var17.z, var17.w);
      var1.addVertex(var16, var14, -var15, 0.0F).setUv(1.0F, 0.0F).setColor(var17.x, var17.y, var17.z, var17.w);
      var2.popPose();
      return 4;
   }

   private void з8(PlayerTickEvent var1) {
      if (!this.modeSetting.is(аДФ)) {
         this.Вк();
      }

      if (this.modeSetting.is(аДЮ) && MC.player != null && MC.level != null) {
         this.ВЫ();

         for (Player var3 : MC.level.players()) {
            if (this.П(var3)) {
               Vec3 var4 = var3.position();
               Vec3 var5 = this.Ны.get(var3.getId());
               this.Ны.put(var3.getId(), var4);
               if (var5 != null) {
                  double var6 = var4.x - var5.x;
                  double var8 = var4.y - var5.y;
                  double var10 = var4.z - var5.z;
                  double var12 = Math.sqrt(var6 * var6 + var10 * var10);
                  if (!(var12 < 0.08)) {
                     float var14 = this.о8();
                     double var15 = Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
                     int var17 = Mth.clamp((int)(var15 / 0.08 * (double)var14), 1, (int)(16.0F * var14));
                     boolean var18 = this.segmentsSetting.getValue() || this.pointsSetting.getValue();

                     for (int var19 = 0; var19 < var17; var19++) {
                        float var20 = (float)var19 / (float)var17;

                        while (this.Нм.size() >= 220) {
                           this.Нм.removeFirst();
                        }

                        this.Нм.add(new TrailsModule.PlayerTrail(var3, var5, var4, var20, this.OЦ(), var18));
                     }
                  }
               }
            }
         }

         this.Ны.keySet().removeIf(var0 -> MC.level.getEntity(var0) == null);

         for (TrailsModule.PlayerTrail var23 : this.Нм) {
            if (var23.хХ() >= 1.0F && var23.必Й != 0.0F) {
               var23.必Й = 0.0F;
            }
         }

         this.Нм.removeIf(var0 -> var0.хХ() >= 1.0F && var0.必Й == 0.0F && var0.必Э < 0.02F);
         boolean var22 = this.movementSmoothingSetting.getValue();
         TrailsModule.PlayerTrail var24 = null;

         for (TrailsModule.PlayerTrail var26 : this.Нм) {
            if (var26.必Э > 0.05F) {
               if (var24 != null) {
                  var24.х(var22 ? var26 : null);
               }

               var24 = var26;
            }
         }

         if (var24 != null) {
            var24.х(null);
         }
      }
   }

   private final class PlayerTrail {
      private final Player Ш;
      private final int хЬ;
      private final int хУ;
      private final TrailsModule.TrailTextureHistory З;
      private final long НЦ;
      private final int хб;
      private final boolean Щ3;
      private final float[] я;
      private final List<TrailsModule.TrailNode> Еl;
      private double Н4;
      private double Ня;
      private double Н5;
      private double Нэ;
      private double Н2;
      private double Н6;
      private double Н8;
      private double Ню;
      private double Нм;
      private float 必Э;
      private float 必Й;
      private static final double ЕеЩ = -0.0875;
      private static final double Ееа = 0.175;
      private static final double Еес = 3.0;
      private static final double Еех = 4.0;
      private static final double Ее必 = 0.7;
      private static final double ЕеП = -0.0875;
      private static final double Ееф = 0.175;
      private static final double Еел = 0.04;
      private static final double ЕеД = 0.04;
      private static final double ЕеШ = 0.04;
      private static final float ЕеР = 0.035F;
      private static final double Еез = 90.0;
      private static final double Еер = 5.0E-4;
      private static final double ЕеГ = 360.0;
      private static final float Еет = 3.0F;
      private static final float ЕеА = 45.0F;
      private static final float Еег = 15.0F;
      private static final float ЕеЖ = 26.3F;
      private static final float ЕеЭ = 10.0F;
      private static final float ЕеЙ = 160.0F;
      private static final float ЕеФ = -90.0F;
      private static final double ЕеЮ = 1.05;
      private static final double Ееъ = 1.05;
      private static final double ЕеЛ = 1.05;
      private static final double ЕеO = 5.0;
      private static final double ЕеТ = 5.0;
      private static final double ЕеЧ = 3.5;
      private static final double Еев = 5.0;
      private static final float Ееж = 0.3F;

      private PlayerTrail(Player var2, Vec3 var3, Vec3 var4, float var5, int var6, boolean var7) {
         Objects.requireNonNull(TrailsModule.this);
         super();
         this.НЦ = System.currentTimeMillis();
         this.я = new float[2];
         this.Еl = new ArrayList<>();
         this.必Э = 0.0F;
         this.必Й = 1.0F;
         this.Ш = var2;
         this.хЬ = var2.getId();
         this.хУ = TrailsModule.this.Ol();
         this.З = TrailsModule.this.new TrailTextureHistory();
         this.хб = Math.max(200, var6);
         this.Щ3 = var7;
         this.Н4 = var4.x - var3.x;
         this.Ня = var4.y - var3.y;
         this.Н5 = var4.z - var3.z;
         double var8 = (double)var2.getBbHeight();
         this.Нэ = var3.x - this.Н4 * (double)var5 + -0.0875 + 0.175 * Math.random();
         this.Н2 = var3.y - this.Ня * (double)var5 + var8 / 3.0 + var8 / 4.0 * Math.random() * 0.7;
         this.Н6 = var3.z - this.Н5 * (double)var5 + -0.0875 + 0.175 * Math.random();
         this.Н8 = this.Нэ;
         this.Ню = this.Н2;
         this.Нм = this.Н6;
         this.Н4 *= 0.04;
         this.Ня *= 0.04;
         this.Н5 *= 0.04;
         this.гЭ();
      }

      private double Е(float var1) {
         return this.Н8 + (this.Нэ - this.Н8) * (double)var1;
      }

      private double О(float var1) {
         return this.Нм + (this.Н6 - this.Нм) * (double)var1;
      }

      private void гм() {
         float var1 = 0.035F;
         if (this.必Э < this.必Й) {
            this.必Э = Math.min(this.必Й, this.必Э + var1);
         } else if (this.必Э > this.必Й) {
            this.必Э = Math.max(this.必Й, this.必Э - var1);
         }
      }

      private double э(float var1) {
         return this.Ню + (this.Н2 - this.Ню) * (double)var1;
      }

      private void гЭ() {
         Camera var1 = MinecraftAccess.MC.gameRenderer.mainCamera();
         if (Math.sqrt(this.Н4 * this.Н4 + this.Н5 * this.Н5) < 5.0E-4) {
            this.я[0] = (float)(360.0 * Math.random());
            this.я[1] = var1.xRot();
         } else {
            float var2 = (float)this.Иф();
            float var3 = this.Ш == null ? 0.0F : (this.Ш.yRotO - this.Ш.getYRot()) * 3.0F;
            this.я[0] = var2 - 45.0F - 15.0F - var3;
            float var4 = TrailsModule.а(var2 + 26.3F, this.Ш != null ? this.Ш.getYRot() : var2);
            this.я[1] = !(var4 < 10.0F) && !(var4 > 160.0F) ? var1.xRot() : -90.0F;
         }
      }

      private float хХ() {
         return Math.min((float)(System.currentTimeMillis() - this.НЦ) / (float)this.хб, 1.0F);
      }

      private void х(TrailsModule.PlayerTrail var1) {
         if (var1 != null && var1.хЬ != this.хЬ) {
            var1 = null;
         }

         this.Н8 = this.Нэ;
         this.Ню = this.Н2;
         this.Нм = this.Н6;
         this.Н4 = (var1 != null ? var1.Н4 : this.Н4) / 1.05;
         this.Ня = (var1 != null ? var1.Ня : this.Ня) / 1.05;
         this.Н5 = (var1 != null ? var1.Н5 : this.Н5) / 1.05;
         this.Нэ = this.Нэ + 5.0 * this.Н4;
         this.Н2 = this.Н2 + 5.0 * this.Ня / (this.Ня < 0.0 ? 1.0 : 3.5);
         this.Н6 = this.Н6 + 5.0 * this.Н5;
         this.гЭ();
         if (this.Щ3) {
            if (this.хХ() < 0.3F && TrailsModule.this.г.nextInt(12) > 5) {
               int var2 = TrailsModule.this.segmentsSetting.getValue() ? 1 : 2;

               for (int var3 = 0; var3 < var2; var3++) {
                  this.Еl.add(new TrailsModule.TrailNode(TrailsModule.this.оа()));
               }
            }

            this.Еl.forEach(TrailsModule.TrailNode::иГ);
            this.Еl.removeIf(TrailsModule.TrailNode::цц);
         } else {
            this.Еl.clear();
         }
      }

      private int Иф() {
         int var1 = (int)Math.toDegrees(Math.atan2(this.Н5, this.Н4) - 90.0);
         return var1 < 0 ? var1 + 360 : var1;
      }
   }

   private static record TextureFrame(Identifier id, int w, int h) {
   }

   private static final class TrailImpulse {
      private final Vec3 д;
      private final Vec3 И;
      private final float фФ;
      private final float фЮ;
      private final float фъ;
      private final long Щl;
      private final long Що;
      private static final double ЩФЩ = Math.PI;
      private static final double ЩФа = 0.5;
      private static final double ЩФс = 0.85;

      private boolean method_5fc5__boolean(long var1) {
         return var1 - this.Щl >= this.Що;
      }

      private TrailImpulse(Vec3 var1, Vec3 var2, float var3, float var4, float var5, long var6) {
         this.д = var1;
         this.И = var2;
         this.фФ = var3;
         this.фЮ = var4;
         this.фъ = var5;
         this.Щl = System.currentTimeMillis();
         this.Що = var6;
      }

      private float д(long var1) {
         float var3 = this.method_5fc5__float(var1);
         float var4 = 1.0F - var3;
         return Mth.clamp((float)Math.pow(Math.sin((double)var4 * Math.PI * 0.5), 0.85), 0.0F, 1.0F);
      }

      private float method_5fc5__float(long var1) {
         return Mth.clamp((float)(var1 - this.Щl) / (float)this.Що, 0.0F, 1.0F);
      }
   }

   private static final class TrailNode {
      private double ЕД;
      private double ЕШ;
      private double ЕР;
      private double Ез;
      private double Ер;
      private double ЕГ;
      private double Ет;
      private final float З1 = (float)Math.random() * 360.0F;
      private final float Зн = -90.0F + (float)Math.random() * 180.0F;
      private final long ЕЭ = System.currentTimeMillis();
      private static final float Ещ弟 = 360.0F;
      private static final float ЕщО = -90.0F;
      private static final float ЕщВ = 180.0F;
      private static final double ЕщЬ = 50.0;
      private static final double ЕщУ = 1000.0;
      private static final float Ещб = 90.0F;

      private double ц(float var1) {
         return this.Ез + (this.ЕД - this.Ез) * (double)var1;
      }

      private boolean цц() {
         return this.method_445__double() >= 1.0;
      }

      private double method_448__double() {
         return 1.0 - this.method_445__double();
      }

      private double и(float var1) {
         return this.Ер + (this.ЕШ - this.Ер) * (double)var1;
      }

      private void иГ() {
         float var1 = (float)Math.toRadians((double)this.З1);
         this.Ез = this.ЕД;
         this.Ер = this.ЕШ;
         this.ЕГ = this.ЕР;
         this.ЕД = this.ЕД + (double)Mth.sin((double)var1) * this.Ет;
         this.ЕШ = this.ЕШ + (double)Mth.cos((double)((float)Math.toRadians((double)(this.Зн - 90.0F)))) * this.Ет;
         this.ЕР = this.ЕР + (double)Mth.cos((double)var1) * this.Ет;
      }

      private double Б(float var1) {
         return this.ЕГ + (this.ЕР - this.ЕГ) * (double)var1;
      }

      private TrailNode(float var1) {
         this.Ет = Math.random() / 50.0 * (double)var1;
      }

      private double method_445__double() {
         return Mth.clamp((double)(System.currentTimeMillis() - this.ЕЭ) / 1000.0, 0.0, 1.0);
      }
   }

   private final class TrailTextureHistory {
      private final List<TrailsModule.TextureFrame> Зл;
      private final boolean хТ;
      private final long аТ;
      private final long аЧ;

      private TrailTextureHistory() {
         Objects.requireNonNull(TrailsModule.this);
         super();
         this.хТ = !TrailsModule.this.Нь.isEmpty() && TrailsModule.this.г.nextInt(100) > 40 && !TrailsModule.this.Ни.isEmpty();
         this.аТ = System.currentTimeMillis();
         if (this.хТ) {
            this.Зл = TrailsModule.this.Ни.get(TrailsModule.this.г.nextInt(TrailsModule.this.Ни.size()));
            this.аЧ = (long)TrailsModule.this.OЦ();
         } else {
            this.Зл = List.of(TrailsModule.this.Нь.get(TrailsModule.this.г.nextInt(TrailsModule.this.Нь.size())));
            this.аЧ = 1L;
         }
      }

      private TrailsModule.TextureFrame Л() {
         if (this.хТ && !this.Зл.isEmpty()) {
            float var1 = (float)this.Зл.size();
            int var2 = (int)(System.currentTimeMillis() - this.аТ);
            float var3 = (float)(var2 % (int)Math.max(this.аЧ, 1L)) / (float)Math.max(this.аЧ, 1L);
            int var4 = Mth.clamp((int)(var3 * var1), 0, this.Зл.size() - 1);
            return this.Зл.get(var4);
         } else {
            return this.Зл.isEmpty() ? null : this.Зл.getFirst();
         }
      }
   }
}
