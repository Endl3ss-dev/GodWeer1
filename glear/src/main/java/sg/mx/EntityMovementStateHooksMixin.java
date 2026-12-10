package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.EntityCollisionEvent;
import sg.ec.combat.HitBoxModule;
import sg.ec.LocalPlayerMoveEvent;
import sg.ec.LocalPlayerMoveRelativeEvent;
import sg.ec.movement.NoPushModule;
import sg.ec.PlayerPoseEvent;
import sg.ec.ResolvedEntityTransform;
import sg.ec.WebSlowdownState;

@Mixin({Entity.class})
public class EntityMovementStateHooksMixin implements ResolvedEntityTransform, WebSlowdownState {
   @Shadow
   protected Vec3 stuckSpeedMultiplier;
   @Unique
   private boolean dimas$stuckInCobweb;
   @Unique
   private Vec3 velocityBeforeFluid;
   @Unique
   private boolean restoreFluidVelocity;
   @Unique
   private float resolvedYaw;
   @Unique
   private float resolvedPitch;
   @Unique
   private Vec3 resolvedPos;
   @Unique
   private boolean dimas$inWeb;
   private static final String PLAYERS_OPTION = new String("Игроки");
   private static final String WATER_OPTION = new String("Вода");

      Entity entity = (Entity)(Object)this;
      Minecraft client = Minecraft.getInstance();
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers().getModules().getFreeCam().ый()
         && entity instanceof LocalPlayer
         && entity == client.player) {
         callback.setReturnValue(Vec3.ZERO);
      }
   @Inject(
      method = {"makeStuckInBlock"},
      at = {@At("TAIL")}
   )
   private void dimas$trackStuckBlock(BlockState state, Vec3 slowdown, CallbackInfo callback) {
      this.dimas$stuckInCobweb = state.is(Blocks.COBWEB);
   }

   @Override
   public void dimas$clearWebSlowdown() {
      if (this.dimas$stuckInCobweb) {
         this.stuckSpeedMultiplier = Vec3.ZERO;
         this.dimas$stuckInCobweb = false;
      }
   }

   @Override
   public boolean dimas$isInWeb() {
      return this.dimas$inWeb;
   }

   @Override
   public void dimas$setInWeb(boolean inWeb) {
      this.dimas$inWeb = inWeb;
   }

   @Override
   public void setResolvedYaw(float yaw) {
      this.resolvedYaw = yaw;
   }

   @Override
   public void setResolvedPitch(float pitch) {
      this.resolvedPitch = pitch;
   }

   @Override
   public float getResolvedYaw() {
      return this.resolvedYaw;
   }

   @Override
   public float getResolvedPitch() {
      return this.resolvedPitch;
   }

   @Override
   public void setResolvedPos(Vec3 position) {
      this.resolvedPos = position;
   }

   @Override
   public Vec3 getResolvedPos() {
      return this.resolvedPos;
   }

   public Vec3 getResolvedRotationVector() {
      return ((Entity)(Object)this).calculateViewVector(this.resolvedPitch, this.resolvedYaw);
   }

   @Override
   public Vec3 getResolvedForward() {
      return ((Entity)(Object)this).calculateViewVector(this.resolvedPitch, this.resolvedYaw);
   }

   @Inject(
      method = {"move"},
      at = {@At("HEAD")}
   )
   private void resetWebState(MoverType type, Vec3 movement, CallbackInfo callback) {
      this.dimas$inWeb = false;
   }

   @ModifyReturnValue(
      method = {"getPose"},
      at = {@At("RETURN")}
   )
   private Pose resolvePlayerPose(Pose pose) {
      if (BotWorldContexts.isBackgroundContext()) {
         return pose;
      } else {
         Entity entity = (Entity)(Object)this;
         if (entity == Minecraft.getInstance().player) {
            PlayerPoseEvent event = new PlayerPoseEvent(pose);
            DimasikClient.getInstance().getEventBus().post(event);
            return event.getPose();
         } else {
            return pose;
         }
      }
   }

   @Inject(
      method = {"push(Lnet/minecraft/world/entity/Entity;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void noPlayerPush(Entity other, CallbackInfo callback) {
      Minecraft client = Minecraft.getInstance();
      if (client.player != null) {
         NoPushModule noPush = DimasikClient.getInstance().getManagers().getModules().getNoPush();
         if (noPush.isEnabled() && noPush.ignoredPushTypes.isSelected(PLAYERS_OPTION) && ((Object)this == client.player || other == client.player)) {
            callback.cancel();
         }
      }
   }

   @Inject(
      method = {"updateFluidInteraction()Z"},
      at = {@At("HEAD")}
   )
   private void beforeFluidPush(CallbackInfoReturnable<Boolean> callback) {
      Minecraft client = Minecraft.getInstance();
      this.restoreFluidVelocity = false;
      if (client.player != null && (Object)this == client.player) {
         NoPushModule noPush = DimasikClient.getInstance().getManagers().getModules().getNoPush();
         if (noPush.isEnabled() && noPush.ignoredPushTypes.isSelected(WATER_OPTION)) {
            Entity entity = (Entity)(Object)this;
            this.velocityBeforeFluid = entity.getDeltaMovement();
            this.restoreFluidVelocity = true;
         }
      }
   }

   @Inject(
      method = {"updateFluidInteraction()Z"},
      at = {@At("RETURN")}
   )
   private void afterFluidPush(CallbackInfoReturnable<Boolean> callback) {
      if (this.restoreFluidVelocity && this.velocityBeforeFluid != null) {
         Entity entity = (Entity)(Object)this;
         entity.setDeltaMovement(this.velocityBeforeFluid);
         this.restoreFluidVelocity = false;
         this.velocityBeforeFluid = null;
      }
   }

   @ModifyVariable(
      method = {"move"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private Vec3 filterLocalPlayerMovement(Vec3 movement) {
      if (BotWorldContexts.isBackgroundContext()) {
         return movement;
      } else {
         Entity entity = (Entity)(Object)this;
         if (entity instanceof LocalPlayer player) {
            LocalPlayerMoveEvent event = new LocalPlayerMoveEvent();
            DimasikClient.getInstance().getEventBus().post(event);
            if (event.isCancelled()) {
               movement = Vec3.ZERO;
            }
         }

         return movement;
      }
   }

   @Inject(
      method = {"moveRelative"},
      at = {@At("TAIL")}
   )
   private void postMoveRelative(float speed, Vec3 input, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && (Object)this == Minecraft.getInstance().player) {
         LocalPlayerMoveRelativeEvent event = new LocalPlayerMoveRelativeEvent();
         DimasikClient.getInstance().getEventBus().post(event);
      }
   }

   @Inject(
      method = {"collide(Lnet/minecraft/world/phys/Vec3;)Lnet/minecraft/world/phys/Vec3;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void adjustMovementForCollisions(Vec3 movement, CallbackInfoReturnable<Vec3> callback) {
      if (!BotWorldContexts.isBackgroundContext()) {
         EntityCollisionEvent event = new EntityCollisionEvent();
         DimasikClient.getInstance().getEventBus().post(event);
         if (event.isCancelled()) {
            callback.setReturnValue(movement);
         }
      }
   }

   @Inject(
      method = {"getBoundingBox"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void dimas$visibleHitBox(CallbackInfoReturnable<AABB> callback) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         HitBoxModule hitBox = DimasikClient.getInstance().getManagers().getModules().getHitBox();
         if (hitBox != null) {
            Entity entity = (Entity)(Object)this;
            callback.setReturnValue(hitBox.getVisibleBounds(entity, (AABB)callback.getReturnValue()));
         }
      }
   }

   @Inject(
      method = {"getDeltaMovement"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void freeCamVelocity(CallbackInfoReturnable<Vec3> callback) {
      Entity entity = (Entity)(Object)this;
      Minecraft client = Minecraft.getInstance();
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers().getModules().getFreeCam().ый()
         && entity instanceof LocalPlayer
         && entity == client.player) {
         callback.setReturnValue(Vec3.ZERO);
      }
   }
}
