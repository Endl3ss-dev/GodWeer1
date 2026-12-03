package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.event.events.RotationMoveEvent;
import java.util.Optional;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public abstract class LivingEntityBaritoneRotationMixin extends Entity {
   @Unique
   private RotationMoveEvent jumpRotationEvent;
   @Unique
   private RotationMoveEvent elytraRotationEvent;

   private LivingEntityBaritoneRotationMixin(EntityType<?> entityType, Level level) {
      super(entityType, level);
   }

   @Inject(
      method = {"jumpFromGround"},
      at = {@At("HEAD")}
   )
   private void preMoveRelative(CallbackInfo callback) {
      this.getBaritone().ifPresent(var1x -> {
         this.jumpRotationEvent = new RotationMoveEvent(RotationMoveEvent.Type.JUMP, this.getYRot(), this.getXRot());
         var1x.getGameEventHandler().onPlayerRotationMove(this.jumpRotationEvent);
      });
   }

   @Redirect(
      method = {"jumpFromGround"},
      at = {@At(
         value = "INVOKE",
         target = "net/minecraft/world/entity/LivingEntity.getYRot()F"
      )}
   )
   private float overrideYaw(LivingEntity entity) {
      return entity instanceof LocalPlayer && BaritoneAPI.getProvider().getBaritoneForPlayer((LocalPlayer)(Object)this) != null
         ? this.jumpRotationEvent.getYaw()
         : entity.getYRot();
   }

   @Inject(
      method = {"updateFallFlyingMovement"},
      at = {@At(
         value = "INVOKE",
         target = "net/minecraft/world/entity/LivingEntity.getLookAngle()Lnet/minecraft/world/phys/Vec3;"
      )}
   )
   private void onPreElytraMove(Vec3 velocity, CallbackInfoReturnable<Vec3> result) {
      this.getBaritone().ifPresent(var1x -> {
         this.elytraRotationEvent = new RotationMoveEvent(RotationMoveEvent.Type.MOTION_UPDATE, this.getYRot(), this.getXRot());
         var1x.getGameEventHandler().onPlayerRotationMove(this.elytraRotationEvent);
         this.setYRot(this.elytraRotationEvent.getYaw());
         this.setXRot(this.elytraRotationEvent.getPitch());
      });
   }

   @Inject(
      method = {"travelFallFlying"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V",
         shift = Shift.AFTER
      )}
   )
   private void onPostElytraMove(CallbackInfo callback) {
      if (this.elytraRotationEvent != null) {
         this.setYRot(this.elytraRotationEvent.getOriginal().getYaw());
         this.setXRot(this.elytraRotationEvent.getOriginal().getPitch());
         this.elytraRotationEvent = null;
      }
   }

   @Unique
   private Optional<IBaritone> getBaritone() {
      return LocalPlayer.class.isInstance(this) ? Optional.ofNullable(BaritoneAPI.getProvider().getBaritoneForPlayer((LocalPlayer)(Object)this)) : Optional.empty();
   }
}
