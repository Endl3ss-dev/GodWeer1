package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ESPModule extends Module {
   private static final int ЩН = 96;
   private static final int ЩЩ = 0;
   private static final int Ща = 0;
   private static final double Еп = 0.0;
   private static final double ЕЫ = 0.0;
   private final MultiToggleSetting displaySetting;
   private final SliderSetting distanceSetting;
   private final BooleanSetting outlineSetting;
   private final ColorSetting friendColorSetting;
   private final int[] р;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("ESP");
   private static final String MODULE_DESCRIPTION = new String("Подцветка игроков");
   private static final String а8Э = new String("Отображать");
   private static final String а8Й = new String("Игроков");
   private static final String а8Ф = new String("Друзей");
   private static final String а8Ю = new String("Себя");
   private static final String а8ъ = new String("Мобов");
   private static final String а8Л = new String("Дистанция");
   private static final float а8O = 72.0F;
   private static final float а8Т = 8.0F;
   private static final float а8Ч = 200.0F;
   private static final String а8в = new String("Обводка");
   private static final String а8ж = new String("Цвет друзей");
   private static final int а8щ = -13303968;
   private static final String а87 = new String("Себя");
   private static final String а8l = new String("Друзей");
   private static final String а8о = new String("Игроков");
   private static final String а8Ъ = new String("Мобов");
   private static final float а8й = 0.09F;
   private static final float а8Я = 0.06F;
   private static final float а8Ц = 1.0869565F;
   private static final float а84 = 0.62F;
   private static final float а8я = 0.8F;
   private static final float а85 = 0.2F;
   private static final float а8э = 255.0F;
   private static final float а82 = 10.0F;
   private static final int а86 = -57312;
   private static final double а88 = 0.001;
   private static final double а8ю = 0.24;
   private static final double а8м = 0.18;
   private static final float а8ь = 0.5F;
   private static final String а8и = new String("Друзей");

   private int Ж(int var1, float var2) {
      return ColorUtils.packArgb(
         Mth.clamp(Math.round((float)ColorUtils.red(var1) * var2), 0, 255),
         Mth.clamp(Math.round((float)ColorUtils.green(var1) * var2), 0, 255),
         Mth.clamp(Math.round((float)ColorUtils.blue(var1) * var2), 0, 255),
         (double)ColorUtils.alpha(var1)
      );
   }

   public ESPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.displaySetting = new MultiToggleSetting(
         а8Э, new SettingOption(а8Й, true), new SettingOption(а8Ф, true), new SettingOption(а8Ю, false), new SettingOption(а8ъ, true)
      );
      this.distanceSetting = new SliderSetting(а8Л, 72.0F, 8.0F, 200.0F).withStep(1.0F);
      this.outlineSetting = new BooleanSetting(а8в, true);
      this.friendColorSetting = new ColorSetting(а8ж, false, -13303968).visibleWhen(() -> this.displaySetting.isSelected(а8и));
      this.р = new int[4];
      this.worldRenderEventListener = this::С;
      this.addSettings(new Setting[]{this.displaySetting, this.distanceSetting, this.outlineSetting, this.friendColorSetting});
   }

   private void С(WorldRenderEvent var1) {
      if (MC.level != null && MC.player != null && this.outlineSetting.getValue()) {
         Pose var2 = var1.getPoseStack().last();
         VertexConsumer var3 = var1.getBuffers().getBuffer(XrayRenderTypes.LINES);
         float var4 = var1.getPartialTick();
         Vec3 var5 = var1.getCameraPosition();
         int var6 = 0;
         float var7 = Math.max(this.distanceSetting.getValue(), 1.0F);
         float var8 = var7 * var7;

         for (Entity var10 : MC.level.entitiesForRendering()) {
            if (var6 >= 96) {
               break;
            }

            if (this.ф(var10) && !(MC.player.distanceToSqr(var10) > (double)var8)) {
               this.З(var2, var3, var10, var5, var4, var7);
               var6++;
            }
         }
      }
   }

   private int Т(int var1, int var2) {
      return ColorUtils.packArgb(ColorUtils.red(var1), ColorUtils.green(var1), ColorUtils.blue(var1), (double)var2);
   }

   private void З(Pose var1, VertexConsumer var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15, int var16) {
      double var17 = var9 - var3;
      double var19 = var11 - var5;
      double var21 = var13 - var7;
      double var23 = Math.sqrt(var17 * var17 + var19 * var19 + var21 * var21);
      if (!(var23 < 0.001)) {
         double var25 = var17 / var23;
         double var27 = var19 / var23;
         double var29 = var21 / var23;
         double var31 = 0.24;

         for (double var33 = 0.0; var33 < var23; var33 += var31) {
            double var35 = Math.min(var33 + 0.18, var23);
            if (!(var35 <= var33)) {
               float var37 = (float)(var33 / var23);
               float var38 = (float)(var35 / var23);
               WorldGeometryRenderer.drawLine(
                  var1,
                  var2,
                  (float)(var3 + var25 * var33),
                  (float)(var5 + var27 * var33),
                  (float)(var7 + var29 * var33),
                  (float)(var3 + var25 * var35),
                  (float)(var5 + var27 * var35),
                  (float)(var7 + var29 * var35),
                  ColorUtils.lerpRgba(var15, var16, (var37 + var38) * 0.5F)
               );
            }
         }
      }
   }

   private boolean Ж(Player var1) {
      return DimasikClient.getInstance().getManagers().getModules().getAntiBot().Е2.contains(var1);
   }

   private int method_417__int(Entity var1, float var2) {
      int var3;
      label25: {
         if (var1 instanceof Player var4 && var4 != MC.player && this.ф(var4)) {
            var3 = this.friendColorSetting.getValue();
            break label25;
         }

         if (var1 instanceof Player) {
            var3 = ColorUtils.animatedAccent(var1.getId() * 17);
         } else {
            var3 = ColorUtils.animatedAccent(var1.getId() * 11);
         }
      }

      if (var1 instanceof LivingEntity var6 && var6.hurtTime > 0) {
         float var5 = Mth.clamp(((float)var6.hurtTime - var2) / 10.0F, 0.0F, 1.0F);
         if (var5 > 0.0F) {
            var3 = ColorUtils.lerpRgbaVector(var3, -57312, var5);
         }
      }

      return var3;
   }

   private boolean ф(Entity var1) {
      if (var1 == null || !var1.isAlive() || var1.isRemoved()) {
         return false;
      } else if (!(var1 instanceof LivingEntity)) {
         return false;
      } else if (var1 == MC.player || var1 == MC.getCameraEntity()) {
         return MC.options.getCameraType().isFirstPerson() ? false : this.displaySetting.isSelected(а87);
      } else if (var1 instanceof Player var2) {
         if (this.Ж(var2)) {
            return false;
         } else {
            return this.ф(var2) ? this.displaySetting.isSelected(а8l) : this.displaySetting.isSelected(а8о);
         }
      } else {
         return this.displaySetting.isSelected(а8Ъ);
      }
   }

   private void З(Pose var1, VertexConsumer var2, AABB var3, int[] var4, int var5) {
      int var6 = this.Т(var4[0], var5);
      int var7 = this.Т(var4[1], var5);
      int var8 = this.Т(var4[2], var5);
      int var9 = this.Т(var4[3], var5);
      double var10 = var3.minX;
      double var12 = var3.minY;
      double var14 = var3.minZ;
      double var16 = var3.maxX;
      double var18 = var3.maxY;
      double var20 = var3.maxZ;
      this.З(var1, var2, var10, var12, var14, var16, var12, var14, var6, var7);
      this.З(var1, var2, var16, var12, var14, var16, var12, var20, var7, var8);
      this.З(var1, var2, var16, var12, var20, var10, var12, var20, var8, var9);
      this.З(var1, var2, var10, var12, var20, var10, var12, var14, var9, var6);
      this.З(var1, var2, var10, var18, var14, var16, var18, var14, var6, var7);
      this.З(var1, var2, var16, var18, var14, var16, var18, var20, var7, var8);
      this.З(var1, var2, var16, var18, var20, var10, var18, var20, var8, var9);
      this.З(var1, var2, var10, var18, var20, var10, var18, var14, var9, var6);
      this.З(var1, var2, var10, var12, var14, var10, var18, var14, var6, var6);
      this.З(var1, var2, var16, var12, var14, var16, var18, var14, var7, var7);
      this.З(var1, var2, var16, var12, var20, var16, var18, var20, var8, var8);
      this.З(var1, var2, var10, var12, var20, var10, var18, var20, var9, var9);
   }

   private void З(Pose var1, VertexConsumer var2, Entity var3, Vec3 var4, float var5, float var6) {
      Vec3 var7 = this.method_417__Vec3_1tpvibv(var3, var5);
      AABB var8 = var3.getBoundingBox().move(var7.x - var3.getX(), var7.y - var3.getY(), var7.z - var3.getZ());
      float var9 = var3 instanceof Player ? 0.09F : 0.06F;
      AABB var10 = var8.inflate((double)var9).move(-var4.x, -var4.y, -var4.z);
      int var11 = this.method_417__int(var3, var5);
      float var12 = 1.0F - Mth.clamp(MC.player.distanceTo(var3) / var6, 0.0F, 1.0F);
      int var13 = this.Ж(var11, 1.0869565F);
      int var14 = this.Ж(var11, 0.62F);
      int var15 = this.Ж(var11, 0.8F);
      this.р[0] = ColorUtils.animateSaturatedGradient(var13, var15, 0, 10);
      this.р[1] = ColorUtils.animateSaturatedGradient(var15, var14, 90, 10);
      this.р[2] = ColorUtils.animateSaturatedGradient(var14, var15, 180, 10);
      this.р[3] = ColorUtils.animateSaturatedGradient(var15, var13, 270, 10);
      int var16 = Math.round(Mth.clamp(var12, 0.2F, 1.0F) * 255.0F);
      this.З(var1, var2, var10, this.р, var16);
   }

   private Vec3 method_417__Vec3_1tpvibv(Entity var1, float var2) {
      return new Vec3(
         Mth.lerp((double)var2, var1.xOld, var1.getX()), Mth.lerp((double)var2, var1.yOld, var1.getY()), Mth.lerp((double)var2, var1.zOld, var1.getZ())
      );
   }

   private boolean ф(Player var1) {
      return var1.getGameProfile() != null && var1.getGameProfile().name() != null
         ? DimasikClient.getInstance().getManagers().getFriends().containsName(var1.getGameProfile().name())
         : false;
   }
}
