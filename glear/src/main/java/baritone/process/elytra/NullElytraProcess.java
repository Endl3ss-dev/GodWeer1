package baritone.process.elytra;

import baritone.api.pathing.goals.Goal;
import baritone.api.process.IElytraProcess;
import baritone.api.process.PathingCommand;
import baritone.api.utils.BetterBlockPos;
import baritone.utils.BaritoneProcessHelper;
import java.util.Collections;
import java.util.List;
import net.minecraft.core.BlockPos;

public final class NullElytraProcess extends BaritoneProcessHelper implements IElytraProcess {
   @Override
   public void resetState() {
   }

   public NullElytraProcess(baritone.Baritone var1) {
      super(var1);
   }

   @Override
   public String displayName0() {
      return "NullElytraProcess";
   }

   @Override
   public void onLostControl() {
   }

   @Override
   public boolean isActive() {
      return false;
   }

   @Override
   public PathingCommand onTick(boolean var1, boolean var2) {
      throw new UnsupportedOperationException("Called onTick on NullElytraProcess");
   }

   @Override
   public void pathTo(BlockPos var1) {
      throw new UnsupportedOperationException("Called pathTo() on NullElytraBehavior");
   }

   @Override
   public BlockPos currentDestination() {
      return null;
   }

   @Override
   public boolean isLoaded() {
      return false;
   }

   @Override
   public void pathTo(Goal var1) {
      throw new UnsupportedOperationException("Called pathTo() on NullElytraBehavior");
   }

   @Override
   public void repackChunks() {
      throw new UnsupportedOperationException("Called repackChunks() on NullElytraBehavior");
   }

   @Override
   public boolean isSafeToCancel() {
      return true;
   }

   @Override
   public List<BetterBlockPos> getPath() {
      return Collections.emptyList();
   }
}
