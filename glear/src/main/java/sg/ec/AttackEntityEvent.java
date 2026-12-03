package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class AttackEntityEvent implements Event {
   private final Player player;
   private final Entity target;
   private final AttackEntityEvent.Stage stage;

   public AttackEntityEvent(Player player, Entity target, AttackEntityEvent.Stage stage) {
      this.player = player;
      this.target = target;
      this.stage = stage;
   }

   public Player getPlayer() {
      return this.player;
   }

   public Entity getTarget() {
      return this.target;
   }

   public AttackEntityEvent.Stage getStage() {
      return this.stage;
   }

   public static enum Stage {
      PRE,
      POST;
   }
}
