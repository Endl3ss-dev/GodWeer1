package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class CubeFieldModule extends Module {
   private final ModeSetting colorModeSetting;
   private final ColorSetting colorSetting;
   private final SliderSetting cubeCountSetting;
   private final SliderSetting sizeSetting;
   private static final int т3 = 16;
   private static final long 必м = 0L;
   private static final double хЩ = 0.0;
   private static final double ха = 0.0;
   private static final double хс = 0.0;
   private static final long 必ь = 0L;
   private static final String MODULE_NAME = new String("CubeField");
   private final Random А;
   private final List<CubeFieldModule.EffectState> Нв;
   private final List<CubeFieldModule.EffectState> Нж;
   private ClientLevel У;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<PlayerJumpEvent> playerJumpEventListener;
   private static final String MODULE_DESCRIPTION = new String("Кубики вокруг игрока — прыгают и крутятся");
   private static final String сУИ = new String("Режим цвета");
   private static final String сУ9 = new String("Тема");
   private static final String сУк = new String("Свой");
   private static final String сУ3 = new String("Цвет");
   private static final String сУХ = new String("Кубиков");
   private static final int сУ衣 = -16711681;
   private static final String сУ_ = new String("Размер");
   private static final float сУ1 = 3.0F;
   private static final float сУн = 10.0F;
   private static final String сбЕ = new String("Тема");
   private static final float сУ0 = 0.18F;
   private static final float сУу = 0.05F;
   private static final float сУI = 0.4F;
   private static final float сУы = 0.01F;
   private static final double сУш = 0.6;
   private static final double сУц = 2.6;
   private static final String сбг = new String("Свой");
   private static final int сбЗ = 16777215;
   private static final float сбН = 0.01F;
   private static final float сбЩ = 90.0F;
   private static final float сба = 0.2F;
   private static final float сбс = 255.0F;
   private static final float сбх = 255.0F;
   private static final float сб必 = 5.5F;
   private static final float сбП = 35.0F;
   private static final float сбф = 1.8F;
   private static final float сбл = 40.0F;
   private static final double сбД = 0.0625;
   private static final double сбШ = 2.0;
   private static final double сбР = 0.6;
   private static final double сбз = 2.6;
   private static final double сбр = 16.0;
   private static final double сбГ = 16.0;
   private static final double сбт = 16.0;
   private static final double сбА = 16.0;
   private static final int[] 衣 = new int[]{0, 90, 180, 270};

   private List<BlockPos> Л(Vec3 var1, double var2, double var4, int var6) {
      List var7 = new ArrayList();
      if (MC.level == null) {
         return var7;
      } else {
         double sx = var1.x;
         double sxx = var1.y + 1.0;
         double sxxx = var1.z;

         for (double sxxxx = sx - var4; sxxxx < sx + var4; sxxxx++) {
            for (double sxxxxx = sxxx - var4; sxxxxx < sxxx + var4; sxxxxx++) {
               for (double sxxxxxx = sxx - (double)var6; sxxxxxx < sxx; sxxxxxx++) {
                  BlockPos sxxxxxxx = BlockPos.containing(sxxxx, sxxxxxx, sxxxxx);
                  if (this.ДЩ(sxxxxxxx) && !var7.contains(sxxxxxxx)) {
                     var7.add(sxxxxxxx);
                  }
               }
            }
         }

         return var7;
      }
   }

   public void кУ() {
      this.Нв.clear();
      this.Нж.clear();
      this.У = null;
   }

   private Vec3 Ы(BlockPos var1, Vec3 var2) {
      double var3 = 0.0625;
      double var5 = var3 / 2.0;

      for (int var7 = 64; var7 > 0; var7--) {
         Vec3 var8 = new Vec3((double)var1.getX() + this.А.nextDouble(), (double)var1.getY() + this.А.nextDouble(), (double)var1.getZ() + this.А.nextDouble());
         double var9 = var8.distanceTo(var2);
         if (var9 >= 0.6 && var9 <= 2.6) {
            double var11 = Math.floor(var8.x * 16.0) / 16.0 + var5;
            double var13 = Math.floor(var8.y) + var5 - var3;
            double var15 = Math.floor(var8.z * 16.0) / 16.0 + var5;
            return new Vec3(var11, var13, var15);
         }
      }

      return null;
   }

   private void ДТ(WorldRenderEvent var1) {
      if (this.У != MC.level) {
         this.кУ();
      } else if (MC.player != null && MC.level != null && !this.Нв.isEmpty()) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Camera var3 = MC.gameRenderer.mainCamera();
         Vec3 var4 = var3.position();
         PoseStack var5 = var1.getPoseStack();
         float var6 = this.sizeSetting.getValue();
         int var7 = (this.colorModeSetting.is(сбЕ) ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue()) & 16777215;
         this.Нж.clear();

         for (CubeFieldModule.EffectState var9 : this.Нв) {
            float var10 = var9.бщ();
            if (!var9.必м() && !(var10 < 0.01F)) {
               double var11 = var9.щ.x - var4.x;
               double var13 = var9.щ.y + var9.method_35(var2) - var4.y;
               double var15 = var9.щ.z - var4.z;
               var5.pushPose();
               var5.translate(var11, var13, var15);
               if (var9.ар > 0) {
                  float var17 = 1.0F - Mth.lerp(var2, (float)var9.аз, (float)var9.аР) / (float)var9.ар;
                  var5.mulPose(Axis.YP.rotationDegrees((float)var9.аГ));
                  var5.mulPose(Axis.XP.rotationDegrees(90.0F * var17));
               }

               var5.scale(var10, var10, var10);
               var9.Ш.set(var5.last().pose());
               var5.popPose();
               var5.pushPose();
               var5.translate(var11, var13, var15);
               var5.mulPose(var3.rotation());
               var5.scale(var10, var10, var10);
               var9.Р.set(var5.last().pose());
               var5.popPose();
               var9.ах = var10;
               this.Нж.add(var9);
            }
         }

         if (!this.Нж.isEmpty()) {
            BufferBuilder var18 = NightixCubeRenderer.begin(false, false);

            for (CubeFieldModule.EffectState var26 : this.Нж) {
               NightixCubeRenderer.emitSolidCube(var18, var26.Ш, var6 / 2.0F, var7 | (int)(var26.ах * 0.2F * 255.0F) << 24);
            }

            NightixCubeRenderer.draw(var18, false, null, false);
            var18 = NightixCubeRenderer.begin(true, false);

            for (CubeFieldModule.EffectState var27 : this.Нж) {
               NightixCubeRenderer.emitWireCube(var18, var27.Ш, var6 / 2.0F, var7 | (int)(var27.ах * 255.0F) << 24);
            }

            NightixCubeRenderer.draw(var18, true, null, false);
            var18 = NightixCubeRenderer.begin(false, true);

            for (CubeFieldModule.EffectState var28 : this.Нж) {
               NightixCubeRenderer.emitTexturedQuad(var18, var28.Р, var6 * 5.5F, var7 | (int)(35.0F * var28.ах) << 24);
            }

            NightixCubeRenderer.draw(var18, false, NightixCubeRenderer.FIRST_GLOW_TEXTURE, false);
            var18 = NightixCubeRenderer.begin(false, true);

            for (CubeFieldModule.EffectState var29 : this.Нж) {
               NightixCubeRenderer.emitTexturedQuad(var18, var29.Р, var6 * 1.8F, var7 | (int)(40.0F * var29.ах) << 24);
            }

            NightixCubeRenderer.draw(var18, false, NightixCubeRenderer.SECOND_GLOW_TEXTURE, false);
         }
      }
   }

   public CubeFieldModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.colorModeSetting = new ModeSetting(сУИ, new SettingOption(сУ9), new SettingOption(сУк));
      this.colorSetting = new ColorSetting(сУ3, false, -16711681).visibleWhen(() -> this.colorModeSetting.is(сбг));
      this.cubeCountSetting = new SliderSetting(сУХ, 3.0F, 1.0F, 10.0F).withStep(1.0F);
      this.sizeSetting = new SliderSetting(сУ_, 0.18F, 0.05F, 0.4F).withStep(0.01F);
      this.А = new Random();
      this.Нв = new ArrayList<>();
      this.Нж = new ArrayList<>();
      this.clientWorldTickEventListener = var1 -> {
         // Сброс ресурсов нужен только при смене мира; без включённого модуля он не нужен вовсе.
         if (this.isEnabled() && this.У != MC.level) {
            this.кУ();
            this.У = MC.level;
         }
      };
      this.playerTickEventListener = this::ЛИ;
      this.worldRenderEventListener = this::ДТ;
      this.playerJumpEventListener = var1 -> this.Нв.forEach(CubeFieldModule.EffectState::эх);
      this.addSettings(new Setting[]{this.colorModeSetting, this.colorSetting, this.cubeCountSetting, this.sizeSetting});
   }

   private boolean ДЩ(BlockPos var1) {
      if (MC.level == null) {
         return false;
      } else if (!MC.level.isEmptyBlock(var1)) {
         return false;
      } else {
         return MC.level.isEmptyBlock(var1.below()) ? false : MC.level.getEntities(null, new AABB(var1)).isEmpty();
      }
   }

   @Override
   public void onDisable() {
      this.кУ();
   }

   private void ЛИ(PlayerTickEvent var1) {
      if (this.У != MC.level) {
         this.кУ();
         this.У = MC.level;
      }

      if (MC.player != null && MC.level != null) {
         Vec3 var2 = MC.player.position();
         List var3 = this.Л(var2, 0.6, 2.6, 3);

         for (int var4 = 0; var4 < this.cubeCountSetting.getValue().intValue() && !var3.isEmpty(); var4++) {
            Vec3 var5 = this.Ы((BlockPos)var3.get(this.А.nextInt(var3.size())), var2);
            if (var5 != null) {
               this.Нв.add(new CubeFieldModule.EffectState(var5));
            }
         }

         this.Нв.forEach(CubeFieldModule.EffectState::эЖ);
         this.Нв.removeIf(CubeFieldModule.EffectState::必м);
      }
   }

   private class EffectState {
      final Vec3 щ;
      final long ЗФ;
      float ах;
      int аР;
      int аз;
      int ар;
      int аГ;
      double Зъ;
      boolean НР;
      long ЗЮ;
      final Matrix4f Ш;
      final Matrix4f Р;
      private static final double ЩФф = 6.0;
      private static final float ЩФл = 14.0F;
      private static final float ЩФД = 0.5F;
      private static final float ЩФШ = 0.5F;
      private static final double ЩФР = 16.0;
      private static final float ЩФз = 2000.0F;
      private static final float ЩФр = 400.0F;
      private static final float ЩФГ = 0.1F;
      private static final float ЩФт = 0.1F;
      private static final float ЩФА = 0.8F;
      private static final float ЩФг = 0.8F;
      private static final float ЩФЖ = 0.2F;
      private static final float ЩФЭ = 0.5F;
      private static final double ЩФЙ = 2.0;
      private static final float ЩФФ = 0.01F;

      EffectState(Vec3 var2) {
         Objects.requireNonNull(CubeFieldModule.this);
         super();
         this.ЗФ = System.currentTimeMillis();
         this.аР = 0;
         this.аз = 0;
         this.ар = 0;
         this.аГ = 0;
         this.Зъ = 0.0;
         this.НР = false;
         this.ЗЮ = 0L;
         this.Ш = new Matrix4f();
         this.Р = new Matrix4f();
         this.щ = var2;
      }

      float бю() {
         return !this.НР ? 1.0F : Mth.clamp(1.0F - (float)(System.currentTimeMillis() - this.ЗЮ) / 400.0F, 0.0F, 1.0F);
      }

      float бщ() {
         float var1 = this.бТ();
         float var2 = var1 < 0.1F ? var1 / 0.1F : (var1 > 0.8F ? 1.0F - (var1 - 0.8F) / 0.2F : 1.0F);
         return Mth.clamp(var2, 0.0F, 1.0F) * this.бю();
      }

      double method_35(float var1) {
         if (this.ар <= 0) {
            return 0.0;
         } else {
            float var2 = Mth.lerp(var1, (float)this.аз, (float)this.аР) / (float)this.ар;
            if (var2 > 0.5F) {
               var2 = 1.0F - var2;
            }

            return (double)var2 * 2.0 * this.Зъ;
         }
      }

      void эх() {
         if (this.аР <= 0) {
            this.ар = this.аР = (int)(14.0F * (0.5F + 0.5F * CubeFieldModule.this.А.nextFloat()));
            this.Зъ = (double)(2 + CubeFieldModule.this.А.nextInt(11)) / 16.0;
            this.аГ = CubeFieldModule.衣[CubeFieldModule.this.А.nextInt(CubeFieldModule.衣.length)];
         }
      }

      float бТ() {
         return Mth.clamp((float)(System.currentTimeMillis() - this.ЗФ) / 2000.0F, 0.0F, 1.0F);
      }

      void эЖ() {
         this.аз = this.аР;
         if (this.аР > 0) {
            this.аР--;
         }

         if (MinecraftAccess.MC.player != null && MinecraftAccess.MC.player.position().distanceTo(this.щ) > 6.0 && !this.НР) {
            this.НР = true;
            this.ЗЮ = System.currentTimeMillis();
         }
      }

      boolean 必м() {
         return this.бТ() >= 1.0F || this.НР && this.бю() <= 0.01F;
      }
   }
}
