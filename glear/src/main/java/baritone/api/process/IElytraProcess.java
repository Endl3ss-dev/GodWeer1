package baritone.api.process;

import baritone.api.pathing.goals.Goal;
import baritone.api.utils.BetterBlockPos;
import java.util.List;
import net.minecraft.core.BlockPos;

public interface IElytraProcess extends IBaritoneProcess {
   void pathTo(Goal var1);

   void repackChunks();

   boolean isSafeToCancel();

   boolean isLoaded();

   void pathTo(BlockPos var1);

   void resetState();

   List<BetterBlockPos> getPath();

   BlockPos currentDestination();
}
