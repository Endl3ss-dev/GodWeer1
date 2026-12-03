package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotSessionManager;
import sg.ec.BotWorldContexts;
import sg.ec.ScoreboardHud;

@Mixin({Hud.class})
public abstract class HudBackgroundVisibilityMixin {
   @Inject(
      method = {"extractBossOverlay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$boss(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (BotWorldContexts.hasVisibleWorld() && BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions().hideBossbar) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"extractScoreboardSidebar"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$scoreboard(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (BotWorldContexts.hasVisibleWorld() && BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions().hideScoreboard) {
         ScoreboardHud scoreboard = ScoreboardHud.method_425__ScoreboardHud_h6vkhz();
         if (scoreboard != null) {
            scoreboard.method_34_42c();
         }

         callback.cancel();
      }
   }

   @Inject(
      method = {"extractTitle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$title(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (BotWorldContexts.hasVisibleWorld() && BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions().hideTitles) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"extractOverlayMessage"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$actionbar(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (BotWorldContexts.hasVisibleWorld() && BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions().hideActionbar) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"extractTabList"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bot$tab(GuiGraphicsExtractor graphics, DeltaTracker deltaTracker, CallbackInfo callback) {
      if (BotWorldContexts.hasVisibleWorld() && BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().getOptions().hideTab) {
         callback.cancel();
      }
   }
}
