package baritone.api;

import baritone.api.behavior.ILookBehavior;
import baritone.api.behavior.IPathingBehavior;
import baritone.api.cache.IWorldProvider;
import baritone.api.command.manager.ICommandManager;
import baritone.api.event.listener.IEventBus;
import baritone.api.pathing.calc.IPathingControlManager;
import baritone.api.process.IBuilderProcess;
import baritone.api.process.ICustomGoalProcess;
import baritone.api.process.IElytraProcess;
import baritone.api.process.IExploreProcess;
import baritone.api.process.IFarmProcess;
import baritone.api.process.IFollowProcess;
import baritone.api.process.IGetToBlockProcess;
import baritone.api.process.IMineProcess;
import baritone.api.selection.ISelectionManager;
import baritone.api.utils.IInputOverrideHandler;
import baritone.api.utils.IPlayerContext;

public interface IBaritone {
   ISelectionManager getSelectionManager();

   IPathingBehavior getPathingBehavior();

   IInputOverrideHandler getInputOverrideHandler();

   IPlayerContext getPlayerContext();

   IPathingControlManager getPathingControlManager();

   IElytraProcess getElytraProcess();

   IMineProcess getMineProcess();

   ILookBehavior getLookBehavior();

   IGetToBlockProcess getGetToBlockProcess();

   void openClick();

   IExploreProcess getExploreProcess();

   IBuilderProcess getBuilderProcess();

   IEventBus getGameEventHandler();

   ICustomGoalProcess getCustomGoalProcess();

   IWorldProvider getWorldProvider();

   IFollowProcess getFollowProcess();

   ICommandManager getCommandManager();

   IFarmProcess getFarmProcess();
}
