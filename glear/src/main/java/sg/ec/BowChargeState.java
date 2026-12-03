package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class BowChargeState {
   private boolean active;
   private boolean consumed;
   private int entityId = -1;
   private int drawTicks;
   private static final float MIN_RELEASE_POWER = 0.1F;
   private static final float TICKS_PER_SECOND = 20.0F;
   private static final float POWER_DIVISOR = 3.0F;

   public float interpolatedPower(float partialTick) {
      return this.isActive() ? powerForTicks((float)this.drawTicks + Math.clamp(partialTick, 0.0F, 1.0F)) : 0.0F;
   }

   public void update(boolean drawing, int trackedEntityId, int ticks) {
      if (!drawing) {
         this.active = false;
         this.entityId = -1;
         this.drawTicks = 0;
      } else {
         if (!this.active || trackedEntityId != this.entityId || ticks < this.drawTicks) {
            this.consumed = false;
         }

         this.active = true;
         this.entityId = trackedEntityId;
         this.drawTicks = Math.max(0, ticks);
      }
   }

   public float consume(boolean hasAmmo) {
      float power = powerForTicks((float)this.drawTicks);
      if (this.isActive() && hasAmmo && !(power < 0.1F)) {
         this.consumed = true;
         return power;
      } else {
         return 0.0F;
      }
   }

   public void reset() {
      this.active = this.consumed = false;
      this.drawTicks = 0;
      this.entityId = -1;
   }

   public boolean isActive() {
      return this.active && !this.consumed;
   }

   public static float powerForTicks(float ticks) {
      float seconds = Math.max(0.0F, ticks) / 20.0F;
      return Math.min(1.0F, (seconds * seconds + 2.0F * seconds) / 3.0F);
   }
}
