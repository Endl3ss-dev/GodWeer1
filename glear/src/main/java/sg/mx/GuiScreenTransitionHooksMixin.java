package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.DeathAnimationModule;
import sg.ec.ChatScreenRemovedEvent;
import sg.ec.DimasikClient;
import sg.ec.GuiIntermediatePass;
import sg.ec.MainMenuScreenSelector;

@Mixin({Gui.class})
public class GuiScreenTransitionHooksMixin {
   private static final String SCREEN_CHANGED_EVENT = new String("client:screen_changed");

   /**
    * [!/?] ChatScreenRemovedEvent никто не постил (мёртвое событие) — HudLayout.й
    * не сбрасывал захват HUD-элемента и попапы при закрытии чата. Постим событие,
    * когда текущий экран — ChatScreen и происходит переход на другой экран.
    */
   @Inject(
      method = {"setScreen"},
      at = {@At("HEAD")}
   )
   private void dimasik$postChatScreenRemoved(Screen screen, CallbackInfo callback) {
      Screen currentScreen = Minecraft.getInstance().gui.screen();
      if (currentScreen instanceof ChatScreen && screen != currentScreen) {
         DimasikClient.getInstance().getEventBus().post(new ChatScreenRemovedEvent());
      }
   }

   @Inject(
      method = {"setScreen"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void interceptDeathScreen(Screen screen, CallbackInfo callback) {
      if (screen instanceof DeathScreen && (DeathAnimationModule.handleDeathScreen(screen) || DeathAnimationModule.shouldSuppressDeathScreen())) {
         callback.cancel();
      }
   }

   @ModifyExpressionValue(
      method = {"setScreen"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isDeadOrDying()Z"
      )},
      require = 0
   )
   private boolean skipDeathScreenFallback(boolean deadOrDying) {
      return deadOrDying && !DeathAnimationModule.shouldSuppressDeathScreen();
   }

   @Inject(
      method = {"setScreen"},
      at = {@At("RETURN")}
   )
   private void scriptScreenChanged(Screen screen, CallbackInfo callback) {
      Screen currentScreen = Minecraft.getInstance().gui.screen();
      Object[] var10000 = new Object[]{currentScreen != null, currentScreen == null ? "" : currentScreen.getTitle().getString()};
      Object scriptResult = null;
   }

   @ModifyVariable(
      method = {"setScreen"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private Screen replaceTitleScreen(Screen screen) {
      return MainMenuScreenSelector.select(screen, Minecraft.getInstance().level != null);
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/Screen;extractRenderStateWithTooltipAndSubtitles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;IIF)V"
      )}
   )
   private void flushHudBeforeScreen(DeltaTracker deltaTracker, boolean renderLevel, boolean renderHud, CallbackInfo callback) {
      GuiIntermediatePass.render();
   }
}
