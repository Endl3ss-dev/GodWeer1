package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.command.IBaritoneChatControl;
import baritone.api.event.events.ChatEvent;
import baritone.utils.accessor.IGuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.ClickEvent.RunCommand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Screen.class})
public abstract class ScreenBaritoneCommandMixin implements IGuiScreen {
   @Inject(
      method = {"defaultHandleGameClickEvent"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void handleCustomClickEvent(ClickEvent event, Minecraft client, Screen screen, CallbackInfo callback) {
      if (event != null && event instanceof RunCommand var4) {
         RunCommand var10000 = var4;

         String baritone = var4.command();
         if (baritone.startsWith(IBaritoneChatControl.FORCE_COMMAND_PREFIX)) {
            IBaritone baritonex = BaritoneAPI.getProvider().getPrimaryBaritone();
            if (baritonex != null) {
               baritonex.getGameEventHandler().onSendChatMessage(new ChatEvent(baritone));
            }

            callback.cancel();
         }
      }
   }
}
