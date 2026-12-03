package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;

public class EntityRenderStateEvent implements Event {
   private final Entity entity;
   private final EntityRenderState renderState;

   public EntityRenderState getRenderState() {
      return this.renderState;
   }

   public EntityRenderStateEvent(Entity entity, EntityRenderState renderState) {
      this.entity = entity;
      this.renderState = renderState;
   }

   public Entity getEntity() {
      return this.entity;
   }
}
