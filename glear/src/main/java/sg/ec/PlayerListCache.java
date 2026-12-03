package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class PlayerListCache {
   private List<PlayerInfo> players;
   private int tick = -1;
   private int playerCount = -1;

   public void store(int tick, int playerCount, List<PlayerInfo> players) {
      this.players = players;
      this.tick = tick;
      this.playerCount = playerCount;
   }

   public void lookup(int tick, int playerCount, CallbackInfoReturnable<List<PlayerInfo>> result) {
      if (this.players != null && this.tick == tick && this.playerCount == playerCount) {
         result.setReturnValue(this.players);
      }
   }
}
