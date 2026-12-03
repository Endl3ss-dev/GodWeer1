package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.minecraft.UserApiService;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.PlayerBlockListCache;

@Mixin({PlayerSocialManager.class})
public abstract class PlayerSocialManagerMixin {
   @Shadow
   @Final
   private UserApiService service;
   @Shadow
   private boolean onlineMode;
   @Shadow
   private CompletableFuture<?> pendingBlockListRefresh;
   @Unique
   private PlayerBlockListCache dimasik$blockList;

   @Inject(
      method = {"startOnlineMode"},
      at = {@At("RETURN")}
   )
   private void dimasik$captureBlockList(CallbackInfo var1) {
      if (PlayerBlockListCache.isSupported(this.service)) {
         if (this.dimasik$blockList == null) {
            this.dimasik$blockList = new PlayerBlockListCache(this.service);
         }

         this.pendingBlockListRefresh = this.dimasik$blockList.captureOnCompletion(this.pendingBlockListRefresh);
      }
   }

   @Inject(
      method = {"isBlocked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$checkCachedBlockList(UUID var1, CallbackInfoReturnable<Boolean> var2) {
      if (!this.onlineMode) {
         var2.setReturnValue(false);
      } else if (PlayerBlockListCache.isSupported(this.service)) {
         if (this.dimasik$blockList == null) {
            this.dimasik$blockList = new PlayerBlockListCache(this.service);
            this.pendingBlockListRefresh = this.dimasik$blockList.captureOnCompletion(this.pendingBlockListRefresh);
         }

         this.pendingBlockListRefresh = this.dimasik$blockList.refreshIfDue(this.pendingBlockListRefresh);
         var2.setReturnValue(this.dimasik$blockList.isBlocked(var1));
      }
   }
}
