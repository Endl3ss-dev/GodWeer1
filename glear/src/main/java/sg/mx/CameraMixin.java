package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.math.Axis;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import sg.ec.AspectRatioEvent;
import sg.ec.render.BetterMinecraftModule;
import sg.ec.CameraPositionEvent;
import sg.ec.CameraPositionSmoother;
import sg.ec.CameraRotationEvent;
import sg.ec.CameraTransformAccess;
import sg.ec.render.CarModule;
import sg.ec.render.DeathAnimationModule;
import sg.ec.DeathAnimationState;
import sg.ec.DimasikClient;
import sg.ec.misc.FreeCamModule;
import sg.ec.HoldMyItemsIntegration;
import sg.ec.PearlTeleportCameraSmoother;
import sg.ec.VisualAnimationEvents;
import sg.ec.VisualEffectEvent;

@Mixin({Camera.class})
public abstract class CameraMixin implements CameraTransformAccess {
   @Shadow
   private float eyeHeight;
   @Shadow
   private float eyeHeightOld;
   @Shadow
   private Quaternionf rotation;
   @Shadow
   private float xRot;
   @Shadow
   private float yRot;
   @Shadow
   @Final
   private static Vector3fc FORWARDS;
   @Shadow
   @Final
   private static Vector3fc UP;
   @Shadow
   @Final
   private static Vector3fc LEFT;
   @Shadow
   private Vector3f forwards;
   @Shadow
   private Vector3f up;
   @Shadow
   private Vector3f left;
   @Shadow
   private int matrixPropertiesDirty;
   @Unique
   private int dimasik$rotationCalls;
   @Unique
   private float hmiPitch;
   @Unique
   private float hmiYaw;
   @Unique
   private float hmiRoll;
   @Unique
   private float hmiX;
   @Unique
   private float hmiY;
   @Unique
   private float hmiZ;
   @Unique
   private CameraType perspective;
   @Unique
   private CameraType transitionFrom;
   @Unique
   private CameraType transitionTo;
   @Unique
   private Vec3 frameStartPosition = Vec3.ZERO;
   @Unique
   private Vec3 frameAnchor = Vec3.ZERO;
   @Unique
   private Vec3 transitionStartOffset = Vec3.ZERO;
   @Unique
   private long transitionStartedAt;
   @Unique
   private long transitionDurationNanos;
   @Unique
   private float transitionStartYaw;
   @Unique
   private float transitionStartPitch;
   @Unique
   private boolean pendingOffsetCapture;
   private static final String 西а = new String("do_a_barrel_roll");
   private static final float 西с = (float) Math.PI;
   private static final float 西х = (float) (Math.PI / 180.0);
   private static final float 西必 = (float) (Math.PI / 180.0);
   private static final float 西П = (float) (Math.PI / 180.0);
   private static final String 西ф = new String("do_a_barrel_roll");
   private static final double 西л = 1.0E-4;
   private static final double 西Д = 1.0E-4;
   private static final double 西Ш = 0.15;
   private static final double 西Р = 0.85;
   private static final double 西з = 1.25;
   private static final double 西р = 0.5;
   private static final double 西Г = 0.12;
   private static final double 西т = 3.0;
   private static final float 西А = 180.0F;
   private static final float 西г = 360.0F;

   @Shadow
   protected abstract void setPosition(Vec3 var1);

   @Override
   public void hMI5_0$applyRotation() {
      this.rotation.add(Axis.XP.rotationDegrees(this.hmiPitch));
      this.rotation.add(Axis.YP.rotationDegrees(this.hmiYaw));
      this.rotation.add(Axis.ZP.rotationDegrees(this.hmiRoll));
   }

   @Override
   public void hMI5_0$setRotationValues(float var1, float var2, float var3) {
      this.hmiPitch = var1;
      this.hmiYaw = var2;
      this.hmiRoll = var3;
   }

   @Override
   public void hMI5_0$setPosValues(float var1, float var2, float var3) {
      this.hmiX = var1;
      this.hmiY = var2;
      this.hmiZ = var3;
   }

   @Inject(
      method = {"setRotation"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hmiSetRotation(float var1, float var2, CallbackInfo var3) {
      if (HoldMyItemsIntegration.isEnabled() && !FabricLoader.getInstance().isModLoaded(西а)) {
         this.xRot = var2;
         this.yRot = var1;
         this.rotation
            .rotationYXZ(
               (float) Math.PI - (var1 + this.hmiYaw) * (float) (Math.PI / 180.0),
               (-var2 + this.hmiPitch) * (float) (Math.PI / 180.0),
               this.hmiRoll * (float) (Math.PI / 180.0)
            );
         FORWARDS.rotate(this.rotation, this.forwards);
         UP.rotate(this.rotation, this.up);
         LEFT.rotate(this.rotation, this.left);
         this.matrixPropertiesDirty |= 3;
         var3.cancel();
      }
   }

   @Inject(
      method = {"setPosition(DDD)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hmiSetPos(double var1, double var3, double var5, CallbackInfo var7) {
      if (HoldMyItemsIntegration.isEnabled() && !FabricLoader.getInstance().isModLoaded(西ф)) {
         this.setPosition(new Vec3(var1 + (double)this.hmiX, var3 + (double)this.hmiY, var5 + (double)this.hmiZ));
         var7.cancel();
      }
   }

   @Unique
   private static Vec3 shoulderSlideOffset(Vec3 var0, Vec3 var1, float var2) {
      double var3 = Math.sqrt(var0.x * var0.x + var0.z * var0.z);
      double var5 = Math.sqrt(var1.x * var1.x + var1.z * var1.z);
      if (!(var3 < 1.0E-4) && !(var5 < 1.0E-4)) {
         double var7 = Mth.clamp((var3 + var5) * 0.15, 0.85, 1.25);
         Vec3 var9 = new Vec3(var0.z / var3 * var7, Mth.lerp(0.5, var0.y, var1.y) + 0.12, -var0.x / var3 * var7);
         double var10 = 1.0 - (double)var2;
         double var12 = var10 * var10 * var10;
         double var14 = 3.0 * var10 * (double)var2;
         double var16 = (double)(var2 * var2 * var2);
         return new Vec3(
            var0.x * var12 + var9.x * var14 + var1.x * var16,
            var0.y * var12 + var9.y * var14 + var1.y * var16,
            var0.z * var12 + var9.z * var14 + var1.z * var16
         );
      } else {
         return var0.lerp(var1, (double)var2);
      }
   }

   @Unique
   private static VisualAnimationEvents.Perspective perspectiveAnimation(float var0) {
      VisualAnimationEvents.Perspective var1 = new VisualAnimationEvents.Perspective(var0);
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getEventBus() != null) {
         DimasikClient.getInstance().getEventBus().post(var1);
      }

      return var1;
   }

   @Inject(
      method = {"alignWithEntity"},
      at = {@At("HEAD")}
   )
   private void captureCameraStart(float var1, CallbackInfo var2) {
      this.dimasik$rotationCalls = 0;
      this.frameStartPosition = ((Camera)(Object)this).position();
      BetterMinecraftModule var3 = betterMinecraft();
      if (var3 != null) {
         var3.ы(((Camera)(Object)this).entity());
      }
   }

   @Redirect(
      method = {"alignWithEntity"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setRotation(FF)V"
      )}
   )
   private void hookSetRotation(Camera var1, float var2, float var3, float var4) {
      CameraType var5 = Minecraft.getInstance().options.getCameraType();
      boolean var6 = !var5.isFirstPerson();
      boolean var7 = var5.isMirrored();
      if (this.dimasik$rotationCalls++ <= 0 || !var7) {
         CameraRotationEvent var8 = new CameraRotationEvent(var2, var3);
         DimasikClient.getInstance().getEventBus().post(var8);
         float var9 = var8.getYaw();
         float var10 = var8.getPitch();
         BetterMinecraftModule var11 = betterMinecraft();
         if (var11 != null) {
            Vec2 var12 = var11.Ф(var9, var10);
            var9 = var12.x;
            var10 = var12.y;
         }

         if (var6 && var7) {
            var9 += 180.0F;
            var10 = -var10;
         }

         CameraType var17 = !var6 ? CameraType.FIRST_PERSON : (var7 ? CameraType.THIRD_PERSON_FRONT : CameraType.THIRD_PERSON_BACK);
         this.beginPerspectiveTransition(var17);
         float var13 = this.transitionProgress();
         if (var13 < 1.0F) {
            VisualAnimationEvents.Perspective var14 = perspectiveAnimation(var13);
            float var15 = var14.isEnabled() ? var14.getProgress() : 1.0F;
            float var16 = Mth.wrapDegrees(var9 - this.transitionStartYaw);
            if (this.isThirdPersonFlip() && var16 > 0.0F) {
               var16 -= 360.0F;
            }

            var9 = this.transitionStartYaw + var16 * var15;
            var10 = Mth.lerp(var15, this.transitionStartPitch, var10);
         }

         ((Camera)(Object)this).setRotation(var9, var10);
      }
   }

   @Redirect(
      method = {"alignWithEntity"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setPosition(DDD)V",
         ordinal = 0
      )},
      require = 1
   )
   private void redirectSetPos(Camera var1, double var2, double var4, double var6, float var8) {
      Minecraft var9 = Minecraft.getInstance();
      Entity var10 = var1.entity();
      if (var10 == null) {
         CameraPositionSmoother.reset();
         Vec3 var19 = new Vec3(var2, var4, var6);
         this.frameAnchor = var19;
         var1.setPosition(var19);
      } else {
         Vec3 var11 = CarModule.п(var8);
         if (var10 == var9.player && var11 != null) {
            this.frameAnchor = var11;
            var1.setPosition(var11);
         } else {
            Vec3 var12 = new Vec3(
               Mth.lerp((double)var8, var10.xo, var10.getX()),
               Mth.lerp((double)var8, var10.yo, var10.getY()) + Mth.lerp((double)var8, (double)this.eyeHeightOld, (double)this.eyeHeight),
               Mth.lerp((double)var8, var10.zo, var10.getZ())
            );
            DimasikClient var13 = DimasikClient.getInstance();
            if (var13 != null && var13.getEventBus() != null && var13.getManagers() != null && var13.getManagers().getModules() != null) {
               FreeCamModule var14 = var13.getManagers().getModules().getFreeCam();
               boolean var15 = var9.options.getCameraType().isFirstPerson() && var10 == var9.player && !var14.isEnabled() && this.transitionProgress() >= 1.0F;
               if (var15 && var10 instanceof LocalPlayer var16) {
                  var12 = CameraPositionSmoother.smooth(var16, var12);
               } else {
                  CameraPositionSmoother.reset();
               }

               CameraPositionEvent var20 = new CameraPositionEvent(var12, var8);
               var13.getEventBus().post(var20);
               Vec3 var17 = var20.getPosition();
               BetterMinecraftModule var18 = betterMinecraft();
               if (var18 != null) {
                  var17 = var18.т(var17);
               }

               this.frameAnchor = var17;
               var1.setPosition(var17);
            } else {
               CameraPositionSmoother.reset();
               this.frameAnchor = var12;
               var1.setPosition(var12);
            }
         }
      }
   }

   @Inject(
      method = {"alignWithEntity"},
      at = {@At("TAIL")}
   )
   private void animateCamera(float var1, CallbackInfo var2) {
      this.animatePerspective();
      Camera var3 = (Camera)(Object)this;
      Vec3 var4 = var3.position();
      Vec3 var5 = PearlTeleportCameraSmoother.smooth(var3, var4);
      if (var5 != var4) {
         var3.setPosition(var5);
      }

      DeathAnimationModule var6 = DeathAnimationModule.getInstance();
      if (var6 != null && DeathAnimationModule.isAnimationActive()) {
         var3.setRotation(var6.getCameraYaw(), var6.getCameraPitch());
         if (DeathAnimationState.isDetachedCameraActive()) {
            var3.setPosition(var6.getCameraPosition());
         }
      }
   }

   @Unique
   private void animatePerspective() {
      Camera var1 = (Camera)(Object)this;
      float var2 = this.transitionProgress();
      if (!(var2 >= 1.0F)) {
         VisualAnimationEvents.Perspective var3 = perspectiveAnimation(var2);
         if (!var3.isEnabled()) {
            this.transitionStartedAt = 0L;
            this.pendingOffsetCapture = false;
         } else {
            if (this.pendingOffsetCapture) {
               this.transitionStartOffset = this.frameStartPosition.subtract(this.frameAnchor);
               this.pendingOffsetCapture = false;
            }

            Vec3 var4 = var1.position().subtract(this.frameAnchor);
            float var5 = var3.getProgress();
            Vec3 var6;
            if (this.isThirdPersonFlip()) {
               var6 = shoulderSlideOffset(this.transitionStartOffset, var4, var5);
            } else {
               var6 = this.transitionStartOffset.lerp(var4, (double)var5);
            }

            var1.setPosition(this.frameAnchor.add(var6));
         }
      }
   }

   @Unique
   private boolean isThirdPersonFlip() {
      return this.transitionFrom != null
         && !this.transitionFrom.isFirstPerson()
         && this.transitionTo != null
         && !this.transitionTo.isFirstPerson()
         && this.transitionFrom != this.transitionTo;
   }

   @Unique
   private void beginPerspectiveTransition(CameraType var1) {
      if (this.perspective == null) {
         this.perspective = var1;
         this.transitionFrom = var1;
         this.transitionTo = var1;
      } else if (this.perspective != var1) {
         Camera var2 = (Camera)(Object)this;
         this.transitionFrom = this.perspective;
         this.transitionTo = var1;
         this.perspective = var1;
         VisualAnimationEvents.Perspective var3 = perspectiveAnimation(0.0F);
         if (!var3.isEnabled()) {
            this.transitionStartedAt = 0L;
            this.transitionDurationNanos = 0L;
            this.pendingOffsetCapture = false;
         } else {
            this.transitionDurationNanos = Math.max(1L, var3.getDurationMillis());
            this.transitionStartedAt = System.nanoTime();
            this.transitionStartYaw = var2.yRot();
            this.transitionStartPitch = var2.xRot();
            this.pendingOffsetCapture = true;
         }
      }
   }

   @Unique
   private float transitionProgress() {
      return this.transitionStartedAt != 0L && this.transitionDurationNanos > 0L
         ? Mth.clamp((float)(System.nanoTime() - this.transitionStartedAt) / (float)this.transitionDurationNanos, 0.0F, 1.0F)
         : 1.0F;
   }

   @Inject(
      method = {"getMaxZoom"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void clipToSpace(float var1, CallbackInfoReturnable<Float> var2) {
      BetterMinecraftModule var3 = betterMinecraft();
      if (var3 != null && var3.уГ() && var3.cameraThroughWallsSetting.getValue()) {
         var2.setReturnValue(var1);
      } else {
         VisualEffectEvent var4 = new VisualEffectEvent(VisualEffectEvent.Type.CAMERA_CLIP);
         DimasikClient.getInstance().getEventBus().post(var4);
         if (var4.isCancelled()) {
            var2.setReturnValue(var1);
         }
      }
   }

   @Unique
   private static BetterMinecraftModule betterMinecraft() {
      DimasikClient var0 = DimasikClient.getInstance();
      return var0 != null && var0.getManagers() != null && var0.getManagers().getModules() != null
         ? var0.getManagers().getModules().getBetterMinecraft()
         : null;
   }

   @ModifyArg(
      method = {"alignWithEntity"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;getMaxZoom(F)F"
      )},
      index = 0
   )
   private float customCameraZoom(float var1) {
      if (DeathAnimationModule.isAnimationActive()) {
         DeathAnimationModule var2 = DeathAnimationModule.getInstance();
         if (var2 != null) {
            return var2.getCameraDistance();
         }
      }

      BetterMinecraftModule var3 = betterMinecraft();
      return var3 == null ? var1 : var3.м衣(var1);
   }

   @ModifyArg(
      method = {"alignWithEntity"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;move(FFF)V",
         ordinal = 0
      )},
      index = 2
   )
   private float customCameraShoulder(float var1) {
      BetterMinecraftModule var2 = betterMinecraft();
      return var2 != null && var2.уГ() ? var2.cameraOffsetXSetting.getValue() : var1;
   }

   @ModifyArgs(
      method = {"setupPerspective"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/Projection;setupPerspective(FFFFF)V"
      )}
   )
   private void dimasik$aspectRatio(Args var1) {
      float var2 = (Float)var1.get(3);
      float var3 = (Float)var1.get(4);
      AspectRatioEvent var4 = new AspectRatioEvent(var2 / var3);
      if (DimasikClient.getInstance() != null) {
         DimasikClient.getInstance().getEventBus().post(var4);
      }

      var1.set(3, var3 * var4.getAspectRatio());
   }
}
