package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;

public class DeathCoordinateNotifier extends ClientService {
   private boolean deathReported;
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::onPlayerTick;

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player != null) {
         if (MC.player.getHealth() <= 0.0F) {
            if (!this.deathReported) {
               this.deathReported = true;
               BlockPos position = MC.player.blockPosition();
               ChatMessages.show("Вы умерли на кординатах " + position.getX() + " " + position.getY() + " " + position.getZ());
            }
         } else {
            this.deathReported = false;
         }
      }
   }
}
