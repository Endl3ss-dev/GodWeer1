package baritone.utils.pathing;


import baritone.Baritone;
import baritone.api.BaritoneAPI;
import baritone.api.pathing.calc.IPath;
import baritone.api.pathing.goals.Goal;
import baritone.pathing.path.CutoffPath;
import baritone.utils.BlockStateInterface;
import net.minecraft.core.BlockPos;

public abstract class PathBase implements IPath {
   public PathBase cutoffAtLoadedChunks(Object var1) {
      if (!Baritone.settings().cutoffAtLoadBoundary.value) {
         return this;
      } else {
         BlockStateInterface var2 = (BlockStateInterface)var1;

         for (int sx = 0; sx < this.positions().size(); sx++) {
            BlockPos sxx = this.positions().get(sx);
            if (!var2.worldContainsLoadedChunk(sxx.getX(), sxx.getZ())) {
               return new CutoffPath(this, sx);
            }
         }

         return this;
      }
   }

   public PathBase staticCutoff(Goal var1) {
      int var2 = BaritoneAPI.getSettings().pathCutoffMinimumLength.value;
      if (this.length() < var2) {
         return this;
      } else if (var1 != null && !var1.isInGoal(this.getDest())) {
         double sx = BaritoneAPI.getSettings().pathCutoffFactor.value;
         int sxx = (int)((double)(this.length() - var2) * sx) + var2 - 1;
         return new CutoffPath(this, sxx);
      } else {
         return this;
      }
   }
}
