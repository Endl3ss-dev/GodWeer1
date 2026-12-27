package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public final class InsectoidWingAnimator implements WingAnimator {
   private float targetSpeed = 0.05F;
   private float speed;
   private float previousPhase;
   private float phase;
   private static final float НТЙ = 0.05F;
   private static final float НТФ = 0.05F;
   private static final float НТЮ = 1.2F;
   private static final double НТъ = 35.0;
   private static final double НТЛ = 42.0;
   private static final float НТO = 0.4F;

   @Override
   public void tick() {
      this.previousPhase = this.phase;
      this.phase = this.phase + this.speed;
      this.speed = this.speed + (this.targetSpeed - this.speed) * 0.4F;
   }

   @Override
   public void flap() {
      this.targetSpeed = 1.2F;
   }

   @Override
   public void fall() {
      this.rest();
   }

   @Override
   public void fastFlap() {
      this.flap();
   }

   @Override
   public void rest() {
      this.targetSpeed = 0.05F;
   }

   @Override
   public void dive() {
      this.flap();
   }

   public Vec3 getRotation(float delta) {
      return new Vec3(0.0, Math.sin((double)WingAnimationMath.lerpClamped(this.previousPhase, this.phase, delta)) * 35.0 - 42.0, 0.0);
   }
}
