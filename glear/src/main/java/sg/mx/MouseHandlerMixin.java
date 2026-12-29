package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import sg.ec.compat.MouseButtonInfo;
import net.minecraft.client.player.LocalPlayer;
import org.joml.Vector2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.AccumulatedMouseMovementEvent;
import sg.ec.DimasikClient;
import sg.ec.FirstPersonMeleeRenderer;
import sg.ec.HudMouseClickEvent;
import sg.ec.InputKeyEvent;
import sg.ec.MouseTurnEvent;
import sg.ec.ScreenProjection;
import sg.ec.UnhookState;

@Mixin({MouseHandler.class})
public class MouseHandlerMixin {
   @Shadow
   private double accumulatedDX;
   @Shadow
   private double accumulatedDY;
   private static final String сдЯ = new String("input:mouse");

   @Inject(
      method = {"onPress"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onMouseButton(long var1, int var1b, int var4, int var4b, CallbackInfo var5) {
      MouseButtonInfo var3 = new MouseButtonInfo(var1b, var4b);
      if (!UnhookState.诶Б()) {
         FirstPersonMeleeRenderer.onInput(var3.button(), var4);
         Object[] var100001 = new Object[]{var3.button(), var4, Minecraft.getInstance().screen != null};
         Object var10000x = null;
         DimasikClient.getInstance().getEventBus().post(new InputKeyEvent(var3.button(), var4));
         Minecraft var6 = Minecraft.getInstance();
         if (var4 == 1 && var6.screen != null) {
            Vector2f var7 = ScreenProjection.guiToPixels(var6.mouseHandler.xpos(), var6.mouseHandler.ypos());
            HudMouseClickEvent var8 = new HudMouseClickEvent(var7.x, var7.y, var3.button());
            DimasikClient.getInstance().getEventBus().post(var8);
            if (var8.isCancelled()) {
               var5.cancel();
            }
         }
      }
   }

   @Inject(
      method = {"handleAccumulatedMovement"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/MouseHandler;turnPlayer(D)V",
         shift = Shift.AFTER
      )}
   )
   private void accumulateMove(CallbackInfo var1) {
      if (!UnhookState.诶Б()) {
         AccumulatedMouseMovementEvent var2 = new AccumulatedMouseMovementEvent(this.accumulatedDX, this.accumulatedDY);
         DimasikClient.getInstance().getEventBus().post(var2);
      }
   }

   @Redirect(
      method = {"turnPlayer"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"
      )}
   )
   public void changeLookDirection(LocalPlayer var1, double var2, double var4) {
      if (UnhookState.诶Б()) {
         var1.turn(var2, var4);
      } else {
         MouseTurnEvent var6 = new MouseTurnEvent((float)var2, (float)var4);
         DimasikClient.getInstance().getEventBus().post(var6);
         if (!var6.isCancelled()) {
            var1.turn((double)var6.getDeltaX(), (double)var6.getDeltaY());
         }
      }
   }
}
