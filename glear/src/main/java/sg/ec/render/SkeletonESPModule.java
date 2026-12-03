package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class SkeletonESPModule extends Module {
   private final ColorSetting colorSetting;
   private final ColorSetting friendColorSetting;
   private final SliderSetting thicknessSetting;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("SkeletonESP");
   private static final String MODULE_DESCRIPTION = new String("Рендерит скелет игроков линиями");
   private static final String аИТ = new String("Цвет");
   private static final String аИЧ = new String("Цвет друзей");
   private static final int аИв = -16711936;
   private static final String аИж = new String("Толщина");
   private static final float аИщ = 1.5F;
   private static final float аИ7 = 0.5F;
   private static final float аИl = 3.0F;
   private static final float аИо = 0.5F;
   private static final float аИЪ = 0.5F;
   private static final float аИй = 1.05F;
   private static final double аИЯ = 1.6;
   private static final double аИЦ = 1.2;
   private static final double аИ4 = 0.6;
   private static final double аИя = 0.33F;
   private static final double аИ5 = 0.8;
   private static final double аИэ = 0.15;
   private static final double аИ2 = 1.5;
   private static final double аИ6 = 1.2;
   private static final double аИ8 = 0.6;
   private static final double аИю = 0.8;
   private static final double аИм = 0.1;
   private static final double аИь = 0.33F;
   private static final double аИи = 0.25;
   private static final double аИе = 1.25;
   private static final double аИМ = 0.95;
   private static final double аИч = 0.45;
   private static final double аИп = 0.55;
   private static final double аИЫ = 0.1;
   private static final double аИ诶 = 1.5;
   private static final double аИБ = 1.2;
   private static final double аИ西 = 0.6;
   private static final double аИК = 0.8;
   private static final double аИ弟 = 0.1;
   private static final double аИО = 0.33F;
   private static final double аИВ = 1.5;
   private static final double аИЬ = 1.2;
   private static final double аИУ = 0.6;
   private static final double аИб = 0.8;
   private static final double аИС = 0.1;
   private static final double аИд = 0.33F;
   private static final float аИИ = -50.0F;
   private static final float аИ9 = 50.0F;
   private static final float аИк = 3.0F;
   private static final float аИ3 = 0.8F;
   private static final float аИ衣 = 0.6662F;
   private static final float аИХ = (float) Math.PI;
   private static final float аИ1 = 0.5F;
   private static final float аИн = 0.6662F;
   private static final float аИ_ = 0.5F;
   private static final float аИ0 = 0.6662F;
   private static final float аИу = 1.4F;
   private static final float аИI = 0.6662F;
   private static final float аИы = (float) Math.PI;
   private static final float аИш = 1.4F;
   private static final float аИц = 90.0F;
   private static final float а9Е = -0.1F;
   private static final float а9З = 4.0F;
   private static final float а9Н = 0.5F;
   private static final float а9Щ = 180.0F / (float)Math.PI;
   private static final float а9а = 180.0F / (float)Math.PI;
   private static final float а9с = 180.0F / (float)Math.PI;
   private static final float а9х = 180.0F / (float)Math.PI;
   private static final float а9必 = 0.0025F;

   public SkeletonESPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.colorSetting = new ColorSetting(аИТ, false, -1);
      this.friendColorSetting = new ColorSetting(аИЧ, false, -16711936);
      this.thicknessSetting = new SliderSetting(аИж, 1.5F, 0.5F, 3.0F).withStep(0.5F);
      this.worldRenderEventListener = this::I;
      this.addSettings(new Setting[]{this.colorSetting, this.friendColorSetting, this.thicknessSetting});
   }

   private void з(PoseStack var1, VertexConsumer var2, Player var3, Vec3 var4, float var5) {
      double var6 = Mth.lerp((double)var5, var3.xo, var3.getX()) - var4.x;
      double var8 = Mth.lerp((double)var5, var3.yo, var3.getY()) - var4.y;
      double var10 = Mth.lerp((double)var5, var3.zo, var3.getZ()) - var4.z;
      float var12 = var3.isBaby() ? 0.5F : 1.05F;
      double var13 = var8 + 1.6 * (double)var12;
      double var15 = var8 + 1.2 * (double)var12;
      double var17 = var8 + 0.6 * (double)var12;
      double var19 = 0.33F;
      double var21 = var8 + 0.8 * (double)var12;
      double var23 = 0.15 * (double)var12;
      double var25 = var8;
      boolean var27 = var3.isVisuallySwimming() || var3.isSwimming();
      boolean var28 = var3.isFallFlying();
      boolean var29 = var3.isVisuallyCrawling() && !var3.isCrouching();
      boolean var30 = var3.isCrouching();
      if (var27) {
         var13 = var8 + 1.5 * (double)var12;
         var15 = var8 + 1.2 * (double)var12;
         var17 = var8 + 0.6 * (double)var12;
         var21 = var8 + 0.8 * (double)var12;
         var25 = var8 + 0.1 * (double)var12;
         var19 = 0.33F;
         var23 = 0.25 * (double)var12;
      } else if (var30) {
         var13 = var8 + 1.25 * (double)var12;
         var15 = var8 + 0.95 * (double)var12;
         var17 = var8 + 0.45 * (double)var12;
         var21 = var8 + 0.55 * (double)var12;
         var25 = var8 - 0.1 * (double)var12;
      } else if (var28) {
         var13 = var8 + 1.5 * (double)var12;
         var15 = var8 + 1.2 * (double)var12;
         var17 = var8 + 0.6 * (double)var12;
         var21 = var8 + 0.8 * (double)var12;
         var25 = var8 + 0.1 * (double)var12;
         var19 = 0.33F;
      } else if (var29) {
         var13 = var8 + 1.5 * (double)var12;
         var15 = var8 + 1.2 * (double)var12;
         var17 = var8 + 0.6 * (double)var12;
         var21 = var8 + 0.8 * (double)var12;
         var25 = var8 + 0.1 * (double)var12;
         var19 = 0.33F;
      }

      int var31 = DimasikClient.getInstance().getManagers().getFriends().containsName(var3.getName().getString())
         ? this.friendColorSetting.getValue()
         : this.colorSetting.getValue();
      float var32 = Mth.rotLerp(var5, var3.yBodyRotO, var3.yBodyRot);
      float var33 = Mth.rotLerp(var5, var3.yHeadRotO, var3.yHeadRot);
      float var34 = Mth.lerp(var5, var3.xRotO, var3.getXRot());
      float var35 = var33 - var32;
      var34 = Mth.clamp(var34, -50.0F, 50.0F);
      float var36 = var3.walkAnimation.position(var5);
      float var37 = var3.walkAnimation.speed(var5);
      if (var3.isBaby()) {
         var36 *= 3.0F;
         var37 *= 0.8F;
      }

      if (var37 > 1.0F) {
         var37 = 1.0F;
      }

      float var38 = 0.0F;
      float var39 = 0.0F;
      float var40 = 0.0F;
      float var41 = 0.0F;
      if (!var27 && !var28 && !var29) {
         var38 = Mth.cos((double)(var36 * 0.6662F + (float) Math.PI)) * 2.0F * var37 * 0.5F;
         var39 = Mth.cos((double)(var36 * 0.6662F)) * 2.0F * var37 * 0.5F;
         var40 = Mth.cos((double)(var36 * 0.6662F)) * 1.4F * var37;
         var41 = Mth.cos((double)(var36 * 0.6662F + (float) Math.PI)) * 1.4F * var37;
      }

      var1.pushPose();
      var1.translate(var6, var8, var10);
      var1.mulPose(Axis.YP.rotationDegrees(-var32));
      if (var27 || var28 || var29) {
         var1.mulPose(Axis.XP.rotationDegrees(var34 + 90.0F));
      } else if (var30) {
         var1.translate(0.0F, -0.1F * var12, 0.0F);
         var1.mulPose(Axis.XP.rotationDegrees(4.0F));
      }

      var1.pushPose();
      var1.translate(0.0F, (float)(var15 - var8), 0.0F);
      var1.mulPose(Axis.YP.rotationDegrees(-var35));
      if (!var27 && !var28 && !var29) {
         var1.mulPose(Axis.XP.rotationDegrees(var34 * 0.5F));
      }

      this.з(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var13 - var15), 0.0F, var31);
      var1.popPose();
      this.з(var1, var2, 0.0F, (float)(var15 - var8), 0.0F, 0.0F, (float)(var17 - var8), 0.0F, var31);
      var1.pushPose();
      var1.translate((float)(-var19), (float)(var15 - var8), 0.0F);
      var1.mulPose(Axis.XP.rotationDegrees(-var39 * (180.0F / (float)Math.PI)));
      this.з(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var21 - var15), 0.0F, var31);
      var1.popPose();
      this.з(var1, var2, 0.0F, (float)(var15 - var8), 0.0F, (float)(-var19), (float)(var15 - var8), 0.0F, var31);
      var1.pushPose();
      var1.translate((float)var19, (float)(var15 - var8), 0.0F);
      var1.mulPose(Axis.XP.rotationDegrees(-var38 * (180.0F / (float)Math.PI)));
      this.з(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var21 - var15), 0.0F, var31);
      var1.popPose();
      this.з(var1, var2, 0.0F, (float)(var15 - var8), 0.0F, (float)var19, (float)(var15 - var8), 0.0F, var31);
      var1.pushPose();
      var1.translate((float)(-var23), (float)(var17 - var8), 0.0F);
      var1.mulPose(Axis.XP.rotationDegrees(-var41 * (180.0F / (float)Math.PI)));
      this.з(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var25 - var17), 0.0F, var31);
      var1.popPose();
      this.з(var1, var2, 0.0F, (float)(var17 - var8), 0.0F, (float)(-var23), (float)(var17 - var8), 0.0F, var31);
      var1.pushPose();
      var1.translate((float)var23, (float)(var17 - var8), 0.0F);
      var1.mulPose(Axis.XP.rotationDegrees(-var40 * (180.0F / (float)Math.PI)));
      this.з(var1, var2, 0.0F, 0.0F, 0.0F, 0.0F, (float)(var25 - var17), 0.0F, var31);
      var1.popPose();
      this.з(var1, var2, 0.0F, (float)(var17 - var8), 0.0F, (float)var23, (float)(var17 - var8), 0.0F, var31);
      var1.popPose();
   }

   private void I(WorldRenderEvent var1) {
      if (MC.level != null && MC.player != null) {
         PoseStack var2 = var1.getPoseStack();
         VertexConsumer var3 = var1.getBuffers().getBuffer(XrayRenderTypes.LINES);
         float var4 = var1.getPartialTick();
         Vec3 var5 = var1.getCameraPosition();

         for (AbstractClientPlayer var7 : MC.level.players()) {
            if (this.Э(var7)) {
               this.з(var2, var3, var7, var5, var4);
            }
         }
      }
   }

   private boolean Э(Player var1) {
      if (!var1.isAlive() || var1.isRemoved()) {
         return false;
      } else if (DimasikClient.getInstance().getManagers().getModules().getAntiBot().Е2.contains(var1)) {
         return false;
      } else {
         return var1 == MC.player ? !MC.options.getCameraType().isFirstPerson() : true;
      }
   }

   private void з(PoseStack var1, VertexConsumer var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      WorldGeometryRenderer.drawLine(var1.last(), var2, var3, var4, var5, var6, var7, var8, var9);
      float var10 = Math.max(0.0F, this.thicknessSetting.getValue() - 1.0F) * 0.0025F;
      if (var10 > 0.0F) {
         WorldGeometryRenderer.drawLine(var1.last(), var2, var3 + var10, var4, var5, var6 + var10, var7, var8, var9);
         WorldGeometryRenderer.drawLine(var1.last(), var2, var3 - var10, var4, var5, var6 - var10, var7, var8, var9);
         WorldGeometryRenderer.drawLine(var1.last(), var2, var3, var4, var5 + var10, var6, var7, var8 + var10, var9);
         WorldGeometryRenderer.drawLine(var1.last(), var2, var3, var4, var5 - var10, var6, var7, var8 - var10, var9);
      }
   }
}
