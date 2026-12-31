package baritone.api.pathing.movement;

import baritone.api.utils.BetterBlockPos;
import net.minecraft.core.BlockPos;

public interface IMovement {
   BlockPos getDirection();

   MovementStatus update();

   boolean safeToCancel();

   void reset();

   BetterBlockPos getSrc();

   BetterBlockPos getDest();

   void resetBlockCache();

   double getCost();

   boolean calculatedWhileLoaded();
}
