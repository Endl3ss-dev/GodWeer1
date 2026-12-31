package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public final class TickVectorSmoother {
   private int lastTick = Integer.MIN_VALUE;
   private Vec3 value = Vec3.ZERO;
   private static final int й8 = Integer.MIN_VALUE;
   private static final int йю = Integer.MIN_VALUE;
   private static final double йм = -150.0;
   private static final double йь = 50.0;
   private static final double йи = 1.0E-10;
   private static final int йе = Integer.MIN_VALUE;

   public Vec3 update(int tick, Vec3 target, double smoothingMillis, Vec3 initial) {
      if (tick == this.lastTick) {
         return this.value;
      } else {
         if (this.lastTick == Integer.MIN_VALUE || tick < this.lastTick) {
            this.value = initial;
         }

         double blend = -Math.expm1(-150.0 / Math.max(50.0, smoothingMillis));
         this.value = this.value.lerp(target, blend);
         if (this.value.distanceToSqr(target) < 1.0E-10) {
            this.value = target;
         }

         this.lastTick = tick;
         return this.value;
      }
   }

   public void reset() {
      this.lastTick = Integer.MIN_VALUE;
      this.value = Vec3.ZERO;
   }
}
