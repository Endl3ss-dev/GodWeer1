package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.StringSplitter;
import net.minecraft.client.StringSplitter.WidthProvider;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.StyledTextWidthMeasurer;

@Mixin({StringSplitter.class})
public abstract class StringSplitterStyledWidthMixin {
   private static final String сЕА = new String("dimasik.optimization.disableStyledTextWidth");
   @Unique
   private StyledTextWidthMeasurer dimasik$width;
   @Unique
   private static final boolean dimasik$disabled = Boolean.getBoolean(сЕА);

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void dimasik$createScratch(WidthProvider widthProvider, CallbackInfo callback) {
      this.dimasik$width = new StyledTextWidthMeasurer(widthProvider);
   }

   @Inject(
      method = {"stringWidth(Lnet/minecraft/network/chat/FormattedText;)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$measureText(FormattedText text, CallbackInfoReturnable<Float> result) {
      if (!dimasik$disabled) {
         result.setReturnValue(this.dimasik$width.measure(text));
      }
   }

   @Inject(
      method = {"stringWidth(Lnet/minecraft/util/FormattedCharSequence;)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$measureSequence(FormattedCharSequence sequence, CallbackInfoReturnable<Float> result) {
      if (!dimasik$disabled) {
         result.setReturnValue(this.dimasik$width.measure(sequence));
      }
   }
}
