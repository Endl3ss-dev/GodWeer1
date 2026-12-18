package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.AttackSprintReductionEvent;
import sg.ec.DimasikClient;
import sg.ec.HurtAnimationEvent;
import sg.ec.PlayerSafeWalkEvent;

@Mixin({Player.class})
public abstract class PlayerMixin {
   // LiquidBounce MixinPlayer.hookSafeWalk: preserve vanilla sneak and other mods'
   // decisions, then consult the posted PlayerSafeWalkEvent instead of a hardwired
   // module reference (the old glear$scaffoldSafeWalk mixin with the same target).
   @Inject(method = "isStayingOnGroundSurface()Z", at = @At("RETURN"), cancellable = true, require = 0)
   private void glear$playerSafeWalk(CallbackInfoReturnable<Boolean> result) {
      if ((Object)this != Minecraft.getInstance().player || result.getReturnValue()) return;
      DimasikClient client = DimasikClient.getInstance();
      if (client == null || client.getEventBus() == null) return;
      PlayerSafeWalkEvent event = new PlayerSafeWalkEvent();
      client.getEventBus().post(event);
      if (event.isSafeWalk()) result.setReturnValue(true);
   }

   @Inject(
      method = {"animateHurt"},
      at = {@At("HEAD")}
   )
   private void onAnimateDamage(float var1, CallbackInfo var2) {
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getEventBus() != null) {
         DimasikClient.getInstance().getEventBus().post(new HurtAnimationEvent((LivingEntity)(Object)this, var1));
      }
   }

   @Redirect(
      method = {"causeExtraKnockback"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V"
      )}
   )
   private void onSetVelocity(Player var1, Vec3 var2) {
      AttackSprintReductionEvent.INSTANCE.applyVelocity(var1, var2);
   }

   @Redirect(
      method = {"causeExtraKnockback"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;setSprinting(Z)V"
      )}
   )
   private void onSetSprinting(Player var1, boolean var2) {
      AttackSprintReductionEvent.INSTANCE.applySprinting(var1, var2);
   }
}
