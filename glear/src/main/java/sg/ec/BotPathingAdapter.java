package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
public final class BotPathingAdapter implements MinecraftAccess {
   boolean isNavigating() {
      return BotContextOperations.isNavigating();
   }

   void stop() {
      BotContextOperations.stopNavigation();
   }

   ClientInput getInput(LocalPlayer player) {
      return player.input;
   }

   void comeWithin(BlockPos position, double radius) {
      BotContextOperations.comeWithin(position, radius);
   }
}
