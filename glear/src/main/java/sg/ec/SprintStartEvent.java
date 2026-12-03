package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public class SprintStartEvent extends CancellableEvent implements Event {
   public static final SprintStartEvent INSTANCE = new SprintStartEvent();
   private boolean allowed;

   public void dispatch(LivingEntity entity, boolean sprinting, CallbackInfo callback) {
      if (sprinting && entity instanceof LocalPlayer) {
         this.allowed = true;
         DimasikClient.getInstance().getEventBus().post(this);
         if (!this.allowed) {
            callback.cancel();
         }
      }
   }

   public boolean isAllowed() {
      return this.allowed;
   }

   public void setAllowed(boolean allowed) {
      this.allowed = allowed;
   }
}
