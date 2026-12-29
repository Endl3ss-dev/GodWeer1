package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import sg.ec.compat.CharacterEvent;
import sg.ec.compat.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.misc.ClientSoundsModule;
import sg.ec.DimasikClient;
import sg.ec.FirstPersonMeleeRenderer;
import sg.ec.InputKeyEvent;
import sg.ec.ScoreboardValueEditor;
import sg.ec.UnhookState;

@Mixin({KeyboardHandler.class})
public class KeyboardHandlerMixin {
   private static final String аl0 = new String("input:key");

   @Inject(
      method = {"keyPress"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/FramerateLimitTracker;onInputReceived()V"
      )}
   )
   private void onKey(long var1, int var3, int var3b, int var3c, int var3d, CallbackInfo var5) {
      KeyEvent var4 = new KeyEvent(var3, var3b, var3c, var3d);
      if (!DimasikClient.getInstance().getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18().н(var1, var3, var4.input()) && !UnhookState.诶Б()) {
         Object[] var100001 = new Object[]{var4.input(), var3, Minecraft.getInstance().screen != null};
         Object var10000x = null;
         FirstPersonMeleeRenderer.onInput(var4.input(), var3);
         InputKeyEvent var6 = new InputKeyEvent(var4.input(), var3);
         DimasikClient.getInstance().getEventBus().post(var6);
      }
   }

   @Inject(
      method = {"charTyped"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onChar(long var1, int var2, int var2b, CallbackInfo var4) {
      CharacterEvent var3 = new CharacterEvent(var2, var2b);
      if (!UnhookState.诶Б()) {
         if (ScoreboardValueEditor.charTyped(var3.codepointAsString())) {
            var4.cancel();
         } else {
            Screen var5 = Minecraft.getInstance().screen;
            if (var5 != null && var5.getFocused() instanceof EditBox) {
               ClientSoundsModule.playKeyboardSound();
            }
         }
      }
   }
}
