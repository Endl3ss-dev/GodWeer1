package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.ChatMessageCopier;

@Mixin(
   targets = {"net.minecraft.client.gui.components.ChatComponent$DrawingFocusedGraphicsAccess"}
)
public abstract class ChatHoveredLineCaptureMixin {
   @Inject(
      method = {"handleMessage"},
      at = {@At("RETURN")}
   )
   private void dimas$captureHoveredLine(int lineIndex, float alpha, FormattedCharSequence sequence, CallbackInfoReturnable<Boolean> result) {
      if (Boolean.TRUE.equals(result.getReturnValue()) && sequence != null) {
         ChatMessageCopier.setHoveredSequence(sequence);
      }
   }
}
