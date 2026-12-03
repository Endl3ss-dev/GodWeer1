package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.BotBaritone;
import sg.ec.BotWorldContexts;

@Pseudo
@Mixin(
   targets = {"baritone.utils.player.BaritonePlayerContext"},
   remap = false
)
public abstract class BaritonePlayerContextBackgroundMixin {
   @Inject(
      method = {"player"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$player(CallbackInfoReturnable<LocalPlayer> result) {
      BotBaritone context = BotBaritone.findByPlayerContext(this);
      result.setReturnValue(context != null ? context.getPlayer() : (BotBaritone.isReleasedContext(this) ? null : BotWorldContexts.getPrimaryPlayer()));
   }

   @Inject(
      method = {"world"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$level(CallbackInfoReturnable<Level> result) {
      BotBaritone context = BotBaritone.findByPlayerContext(this);
      result.setReturnValue(context != null ? context.getLevel() : (BotBaritone.isReleasedContext(this) ? null : BotWorldContexts.getPrimaryLevel()));
   }

   @Inject(
      method = {"playerController"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$controller(CallbackInfoReturnable<Object> result) {
      BotBaritone context = BotBaritone.findByPlayerContext(this);
      if (context != null) {
         result.setReturnValue(context.getController());
      } else if (BotBaritone.isReleasedContext(this)) {
         result.setReturnValue(null);
      }
   }

   @Inject(
      method = {"viewerPos"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$viewer(CallbackInfoReturnable<Object> result) {
      BotBaritone context = BotBaritone.findByPlayerContext(this);
      if (context != null && context.getPlayer() != null) {
         result.setReturnValue(context.getPlayerFeet());
      }
   }
}
