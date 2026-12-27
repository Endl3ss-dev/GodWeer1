package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.TeamFormatRevision;

@Mixin({Scoreboard.class})
public class ScoreboardTeamFormatMixin {
   @Inject(
      method = {"onTeamAdded(Lnet/minecraft/world/scores/PlayerTeam;)V", "onTeamChanged(Lnet/minecraft/world/scores/PlayerTeam;)V", "onTeamRemoved(Lnet/minecraft/world/scores/PlayerTeam;)V"},
      at = {@At("HEAD")}
   )
   private void bumpTeamFormat(PlayerTeam team, CallbackInfo callback) {
      TeamFormatRevision.invalidate();
   }
}
