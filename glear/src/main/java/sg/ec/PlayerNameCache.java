package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.PlayerTeam;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class PlayerNameCache {
   private Component displayName;
   private Component sourceTabName;
   private PlayerTeam team;
   private GameType gameMode;
   private int fontRevision = -1;
   private int teamRevision = -1;

   public void store(PlayerInfo playerInfo, Component displayName) {
      if (NameProtectText.isEnabled()) {
         this.displayName = null;
      } else {
         Component tabName = playerInfo.getTabListDisplayName();
         this.displayName = displayName;
         this.sourceTabName = tabName;
         this.gameMode = playerInfo.getGameMode();
         this.fontRevision = FontCacheRevision.revision;
         this.team = tabName == null ? playerInfo.getTeam() : null;
         this.teamRevision = TeamFormatRevision.revision;
      }
   }

   public void lookup(PlayerInfo playerInfo, CallbackInfoReturnable<Component> result) {
      if (NameProtectText.isEnabled()) {
         this.displayName = null;
      } else if (this.displayName != null) {
         Component tabName = playerInfo.getTabListDisplayName();
         if (this.sourceTabName == tabName
            && this.gameMode == playerInfo.getGameMode()
            && this.fontRevision == FontCacheRevision.revision
            && (tabName != null || this.teamRevision == TeamFormatRevision.revision && this.team == playerInfo.getTeam())) {
            result.setReturnValue(this.displayName);
         }
      }
   }
}
