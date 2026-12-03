package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class PlayerAttackEvent extends CancellableEvent implements Event {
   private final Player player;
   private final Entity target;

   public PlayerAttackEvent(Player player, Entity target) {
      this.player = player;
      this.target = target;
   }

   public Player getPlayer() {
      return this.player;
   }

   public Entity getTarget() {
      return this.target;
   }
}
