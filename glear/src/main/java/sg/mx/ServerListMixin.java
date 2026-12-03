package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.PinnedServers;

@Mixin({ServerList.class})
public class ServerListMixin {
   @Shadow
   @Final
   private List<ServerData> serverList;

   @Inject(
      method = {"load"},
      at = {@At("RETURN")}
   )
   private void dimasik$addPinnedServers(CallbackInfo callback) {
      if (PinnedServers.ensurePinnedOrder(this.serverList)) {
         ((ServerList)(Object)this).save();
      }
   }

   @Inject(
      method = {"remove"},
      at = {@At("RETURN")}
   )
   private void dimasik$keepPinnedServers(ServerData server, CallbackInfo callback) {
      if (PinnedServers.isPinned(server)) {
         PinnedServers.ensurePinnedOrder(this.serverList);
      }
   }

   @Inject(
      method = {"swap"},
      at = {@At("RETURN")}
   )
   private void dimasik$keepPinnedOrder(int firstIndex, int secondIndex, CallbackInfo callback) {
      PinnedServers.ensurePinnedOrder(this.serverList);
   }
}
