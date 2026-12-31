package baritone.pathing.path;

import baritone.api.pathing.calc.IPath;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.movement.IMovement;
import baritone.api.utils.BetterBlockPos;
import baritone.utils.pathing.PathBase;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

public class SplicedPath extends PathBase {
   private final List<BetterBlockPos> path;
   private final List<IMovement> movements;
   private final int numNodes;
   private final Goal goal;

   @Override
   public int getNumNodesConsidered() {
      return this.numNodes;
   }

   public static Optional<SplicedPath> trySplice(IPath var0, IPath var1, boolean var2) {
      if (var1 != null && var0 != null) {
         if (!var0.getDest().equals(var1.getSrc())) {
            return Optional.empty();
         } else {
            HashSet var3 = new HashSet<>(var1.positions());
            int sx = -1;

            for (int sxx = 0; sxx < var0.length() - 1; sxx++) {
               if (var3.contains(var0.positions().get(sxx))) {
                  sx = sxx;
                  break;
               }
            }

            if (sx != -1) {
               if (!var2) {
                  return Optional.empty();
               }
            } else {
               sx = var0.length() - 1;
            }

            int sxxx = var1.positions().indexOf(var0.positions().get(sx));
            if (!var2 && sxxx != 0) {
               throw new IllegalStateException("Paths to be spliced are overlapping incorrectly");
            } else {
               List sxxxx = new ArrayList();
               List sxxxxx = new ArrayList();
               sxxxx.addAll(var0.positions().subList(0, sx + 1));
               sxxxxx.addAll(var0.movements().subList(0, sx));
               sxxxx.addAll(var1.positions().subList(sxxx + 1, var1.length()));
               sxxxxx.addAll(var1.movements().subList(sxxx, var1.length() - 1));
               return Optional.of(new SplicedPath(sxxxx, sxxxxx, var0.getNumNodesConsidered() + var1.getNumNodesConsidered(), var0.getGoal()));
            }
         }
      } else {
         return Optional.empty();
      }
   }

   @Override
   public int length() {
      return this.path.size();
   }

   @Override
   public List<IMovement> movements() {
      return Collections.unmodifiableList(this.movements);
   }

   @Override
   public List<BetterBlockPos> positions() {
      return Collections.unmodifiableList(this.path);
   }

   private SplicedPath(List<BetterBlockPos> var1, List<IMovement> var2, int var3, Goal var4) {
      this.path = var1;
      this.movements = var2;
      this.numNodes = var3;
      this.goal = var4;
      this.sanityCheck();
   }

   @Override
   public Goal getGoal() {
      return this.goal;
   }
}
