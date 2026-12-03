package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
public final class BotNavigationFacade {
   BotNavigationFacade getGoals() {
      return this;
   }

   static BotNavigationFacade create() {
      return new BotNavigationFacade();
   }

   void stop() {
      BotContextOperations.stopNavigation();
   }

   BotNavigationFacade getPathing() {
      return this;
   }

   boolean isNavigating() {
      return BotContextOperations.isNavigating();
   }

   void setGoal(BotNavigationFacade.GoalWithin goal) {
      if (goal == null) {
         BotContextOperations.stopNavigation();
      } else {
         this.comeWithin(goal);
      }
   }

   BotNavigationFacade forPlayer(LocalPlayer player) {
      return this;
   }

   void comeWithin(BotNavigationFacade.GoalWithin goal) {
      BotContextOperations.comeWithin(goal.pos, (double)goal.radius);
   }

   static record GoalWithin(BlockPos pos, int radius) {
   }
}
