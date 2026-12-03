package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Collection;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class ObjectiveScoreCache {
   private int generation;
   private int cachedGeneration = -1;
   private Objective objective;
   private Collection<PlayerScoreEntry> scores;

   public void lookup(Objective objective, CallbackInfoReturnable<Collection<PlayerScoreEntry>> result) {
      if (this.scores != null && this.cachedGeneration == this.generation && this.objective == objective) {
         result.setReturnValue(this.scores);
      }
   }

   public void store(Objective objective, Collection<PlayerScoreEntry> scores) {
      this.objective = objective;
      this.scores = scores;
      this.cachedGeneration = this.generation;
   }

   public void invalidate() {
      this.generation++;
   }
}
