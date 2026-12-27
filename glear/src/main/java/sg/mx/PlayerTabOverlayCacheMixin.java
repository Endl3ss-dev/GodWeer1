package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.PlayerListCache;
import sg.ec.PlayerNameCacheAccess;

@Mixin({PlayerTabOverlay.class})
public class PlayerTabOverlayCacheMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   @Final
   private Hud hud;
   @Unique
   private final PlayerListCache cache = new PlayerListCache();

   @Inject(
      method = {"getPlayerInfos"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void tabLookup(CallbackInfoReturnable<List<PlayerInfo>> result) {
      this.cache.lookup(this.hud.getGuiTicks(), this.listedCount(), result);
   }

   @Inject(
      method = {"getPlayerInfos"},
      at = {@At("RETURN")}
   )
   private void tabStore(CallbackInfoReturnable<List<PlayerInfo>> result) {
      this.cache.store(this.hud.getGuiTicks(), this.listedCount(), (List<PlayerInfo>)result.getReturnValue());
   }

   @Inject(
      method = {"getNameForDisplay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nameLookup(PlayerInfo playerInfo, CallbackInfoReturnable<Component> result) {
      ((PlayerNameCacheAccess)playerInfo).nameCache().lookup(playerInfo, result);
   }

   @Inject(
      method = {"getNameForDisplay"},
      at = {@At("RETURN")}
   )
   private void nameStore(PlayerInfo playerInfo, CallbackInfoReturnable<Component> result) {
      ((PlayerNameCacheAccess)playerInfo).nameCache().store(playerInfo, (Component)result.getReturnValue());
   }

   @Unique
   private int listedCount() {
      return this.minecraft.player.connection.getListedOnlinePlayers().size();
   }
}
