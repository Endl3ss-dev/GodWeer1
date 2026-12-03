package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.LivingEntity;

public class LivingEntityTravelEvent extends CancellableEvent implements Event {
   private LivingEntity entity;

   public LivingEntity getEntity() {
      return this.entity;
   }

   protected boolean canEqual(Object other) {
      return other instanceof LivingEntityTravelEvent;
   }

   public void setEntity(LivingEntity entity) {
      this.entity = entity;
   }

   @Override
   public boolean equals(Object other) {
      if (other == this) {
         return true;
      } else if (other instanceof LivingEntityTravelEvent var2) {
         if (!var2.canEqual(this)) {
            return false;
         } else {
            LivingEntity var3 = this.getEntity();
            LivingEntity var4 = var2.getEntity();
            return var3 == null ? var4 == null : var3.equals(var4);
         }
      } else {
         return false;
      }
   }

   public LivingEntityTravelEvent(LivingEntity entity) {
      this.entity = entity;
   }

   @Override
   public String toString() {
      return "EventTraveling(entity=" + this.getEntity() + ")";
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      byte var2 = 1;
      LivingEntity var3 = this.getEntity();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }
}
