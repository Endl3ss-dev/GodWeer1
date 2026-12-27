package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.LivingEntity;

public class HurtAnimationEvent implements Event {
   private final LivingEntity entity;
   private final float direction;

   public float getDirection() {
      return this.direction;
   }

   public LivingEntity getEntity() {
      return this.entity;
   }

   public HurtAnimationEvent(LivingEntity entity, float direction) {
      this.entity = entity;
      this.direction = direction;
   }
}
