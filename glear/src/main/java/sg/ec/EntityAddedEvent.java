package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.Entity;

public class EntityAddedEvent implements Event {
   private final Entity entity;

   public Entity getEntity() {
      return this.entity;
   }

   public EntityAddedEvent(Entity entity) {
      this.entity = entity;
   }
}
