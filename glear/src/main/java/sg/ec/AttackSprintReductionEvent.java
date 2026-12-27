package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class AttackSprintReductionEvent extends CancellableEvent implements Event {
   public static final AttackSprintReductionEvent INSTANCE = new AttackSprintReductionEvent();

   public void applySprinting(Player player, boolean sprinting) {
      if (!player.level().isClientSide()) {
         player.setSprinting(sprinting);
      } else {
         DimasikClient.getInstance().getEventBus().post(this);
         if (this.isCancelled()) {
            this.setCancelled(false);
         } else {
            player.setSprinting(sprinting);
         }
      }
   }

   public void applyVelocity(Player player, Vec3 velocity) {
      if (!player.level().isClientSide()) {
         player.setDeltaMovement(velocity);
      } else {
         DimasikClient.getInstance().getEventBus().post(this);
         if (this.isCancelled()) {
            this.setCancelled(false);
         } else {
            player.setDeltaMovement(velocity);
         }
      }
   }
}
