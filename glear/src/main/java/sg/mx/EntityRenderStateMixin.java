package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import sg.ec.RenderStateEntityId;

@Mixin({EntityRenderState.class})
public abstract class EntityRenderStateMixin implements RenderStateEntityId {
   @Unique
   private int dimasik$entityId = Integer.MIN_VALUE;
   private static final int а1O = Integer.MIN_VALUE;

   @Override
   public int dimasik$getEntityId() {
      return this.dimasik$entityId;
   }

   @Override
   public void dimasik$setEntityId(int var1) {
      this.dimasik$entityId = var1;
   }
}
