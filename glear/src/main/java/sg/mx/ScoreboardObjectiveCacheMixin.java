package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Collection;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.ObjectiveScoreCache;

@Mixin({Scoreboard.class})
public class ScoreboardObjectiveCacheMixin {
   @Unique
   private final ObjectiveScoreCache cache = new ObjectiveScoreCache();

   @Inject(
      method = {"listPlayerScores(Lnet/minecraft/world/scores/Objective;)Ljava/util/Collection;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void sidebarLookup(Objective objective, CallbackInfoReturnable<Collection<PlayerScoreEntry>> result) {
      this.cache.lookup(objective, result);
   }

   @Inject(
      method = {"listPlayerScores(Lnet/minecraft/world/scores/Objective;)Ljava/util/Collection;"},
      at = {@At("RETURN")}
   )
   private void sidebarStore(Objective objective, CallbackInfoReturnable<Collection<PlayerScoreEntry>> result) {
      this.cache.store(objective, (Collection<PlayerScoreEntry>)result.getReturnValue());
   }

   @Inject(
      method = {"onScoreChanged(Lnet/minecraft/world/scores/ScoreHolder;Lnet/minecraft/world/scores/Objective;Lnet/minecraft/world/scores/Score;)V"},
      at = {@At("HEAD")}
   )
   private void invalidateOnScoreChanged(CallbackInfo callback) {
      this.cache.invalidate();
   }

   @Inject(
      method = {"onScoreLockChanged(Lnet/minecraft/world/scores/ScoreHolder;Lnet/minecraft/world/scores/Objective;)V", "resetSinglePlayerScore(Lnet/minecraft/world/scores/ScoreHolder;Lnet/minecraft/world/scores/Objective;)V", "resetAllPlayerScores(Lnet/minecraft/world/scores/ScoreHolder;)V", "removeObjective(Lnet/minecraft/world/scores/Objective;)V", "onObjectiveRemoved(Lnet/minecraft/world/scores/Objective;)V", "onObjectiveChanged(Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("HEAD")}
   )
   private void invalidateOnMutation(CallbackInfo callback) {
      this.cache.invalidate();
   }
}
