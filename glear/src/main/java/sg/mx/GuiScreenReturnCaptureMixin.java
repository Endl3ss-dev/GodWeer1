package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotWorldContexts;
import sg.ec.misc.ScreenReturnModule;

@Mixin({Gui.class})
public class GuiScreenReturnCaptureMixin {
   @Inject(
      method = {"setScreen"},
      at = {@At("HEAD")}
   )
   private void dimasik$rememberScreen(Screen screen, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()) {
         ScreenReturnModule.rememberScreen(Minecraft.getInstance().gui.screen());
      }
   }
}
