package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import sg.ec.BotBaritone;

@Pseudo
@Mixin(
   targets = {"baritone.cache.WorldProvider"},
   remap = false
)
public abstract class BaritoneWorldProviderBackgroundMixin {
   @Redirect(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;hasSingleplayerServer()Z"
      )},
      require = 0
   )
   private boolean bot$remoteWorld(Minecraft client) {
      return BotBaritone.findByWorldProvider(this) == null && client.hasSingleplayerServer();
   }

   @Redirect(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;getCurrentServer()Lnet/minecraft/client/multiplayer/ServerData;"
      )},
      require = 0
   )
   private ServerData bot$server(Minecraft client) {
      BotBaritone context = BotBaritone.findByWorldProvider(this);
      return context == null ? client.getCurrentServer() : context.getServerData();
   }
}
