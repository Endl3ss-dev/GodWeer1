package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.UUID;

public final class TargetConditionConfirmation {
   private static final int MAX_CONFIRMATION_TICKS = 8;
   private UUID targetId;
   private int conditionSinceTick = -1;
   private int trackingSinceTick = -1;
   private int lastTick = -1;
   private boolean confirmed;

   public void update(UUID targetId, int tick, boolean conditionMet) {
      this.update(targetId, tick, conditionMet, conditionMet);
   }

   public void clear() {
      this.targetId = null;
      this.conditionSinceTick = this.trackingSinceTick = this.lastTick = -1;
      this.confirmed = false;
   }

   public boolean isPending(UUID targetId) {
      return !this.confirmed && this.trackingSinceTick >= 0 && this.targetId != null && this.targetId.equals(targetId);
   }

   public void update(UUID targetId, int tick, boolean conditionMet, boolean tracking) {
      if (targetId == null || !targetId.equals(this.targetId) || tick < this.lastTick) {
         this.clear();
      }

      this.targetId = targetId;
      this.lastTick = tick;
      if (targetId != null && tracking) {
         if (this.trackingSinceTick < 0) {
            this.trackingSinceTick = tick;
         }

         if (!this.confirmed) {
            if (conditionMet) {
               if (this.conditionSinceTick < 0) {
                  this.conditionSinceTick = tick;
               }

               this.confirmed = tick > this.conditionSinceTick;
            } else {
               this.conditionSinceTick = -1;
            }

            this.confirmed = this.confirmed | tick - this.trackingSinceTick >= 8;
         }
      } else {
         this.conditionSinceTick = this.trackingSinceTick = -1;
         this.confirmed = false;
      }
   }

   public boolean isConfirmed(UUID targetId) {
      return this.confirmed && this.targetId != null && this.targetId.equals(targetId);
   }
}
