package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


/**
 * Posted at the HEAD of {@code LivingEntity.jumpFromGround} for the client player
 * (LB {@code MixinLivingEntity.hookJumpEvent}).
 *
 * <p>{@code motion}/{@code yaw} are the values vanilla is about to use for the jump;
 * listeners may adjust them (the mixin reads them back after posting) and cancelling the
 * event aborts the jump entirely ({@code ci.cancel()}).</p>
 *
 * <p>Adapted from LiquidBounce {@code PlayerEvents.kt}:
 * {@code class PlayerJumpEvent(var motion: Float, var yaw: Float) : CancellableEvent()}.</p>
 */
public final class PlayerJumpEvent extends CancellableEvent {

   private float motion;
   private float yaw;

   public PlayerJumpEvent(float motion, float yaw) {
      this.motion = motion;
      this.yaw = yaw;
   }

   public float getMotion() {
      return motion;
   }

   public void setMotion(float motion) {
      this.motion = motion;
   }

   public float getYaw() {
      return yaw;
   }

   public void setYaw(float yaw) {
      this.yaw = yaw;
   }
}
