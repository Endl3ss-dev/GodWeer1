package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.utils.accessor.IEntityRenderManager;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({EntityRenderDispatcher.class})
public class EntityRenderDispatcherMixin implements IEntityRenderManager {
   @Override
   public double renderPosX() {
      return ((EntityRenderDispatcher)(Object)this).camera.position().x;
   }

   @Override
   public double renderPosY() {
      return ((EntityRenderDispatcher)(Object)this).camera.position().y;
   }

   @Override
   public double renderPosZ() {
      return ((EntityRenderDispatcher)(Object)this).camera.position().z;
   }
}
