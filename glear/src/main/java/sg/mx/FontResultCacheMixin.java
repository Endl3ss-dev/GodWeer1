package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.PreparedText;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.FontResultCache;

@Mixin({Font.class})
public class FontResultCacheMixin {
   @Unique
   private final FontResultCache cache = new FontResultCache();

   @Inject(
      method = {"prepareText(Lnet/minecraft/util/FormattedCharSequence;FFIZZI)Lnet/minecraft/client/gui/Font$PreparedText;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void prepLookup(
      FormattedCharSequence sequence,
      float x,
      float y,
      int color,
      boolean shadow,
      boolean inverseDepth,
      int backgroundColor,
      CallbackInfoReturnable<PreparedText> result
   ) {
      this.cache.lookupPrepared(sequence, x, y, color, shadow, inverseDepth, backgroundColor, result);
   }

   @Inject(
      method = {"prepareText(Lnet/minecraft/util/FormattedCharSequence;FFIZZI)Lnet/minecraft/client/gui/Font$PreparedText;"},
      at = {@At("RETURN")}
   )
   private void prepStore(
      FormattedCharSequence sequence,
      float x,
      float y,
      int color,
      boolean shadow,
      boolean inverseDepth,
      int backgroundColor,
      CallbackInfoReturnable<PreparedText> result
   ) {
      this.cache.storePrepared((PreparedText)result.getReturnValue());
   }

   @Inject(
      method = {"split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void splitLookup(FormattedText text, int maxWidth, CallbackInfoReturnable<List<FormattedCharSequence>> result) {
      this.cache.lookupSplit(text, maxWidth, result);
   }

   @Inject(
      method = {"split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;"},
      at = {@At("RETURN")}
   )
   private void splitStore(FormattedText text, int maxWidth, CallbackInfoReturnable<List<FormattedCharSequence>> result) {
      this.cache.storeSplit((List<FormattedCharSequence>)result.getReturnValue());
   }

   @Inject(
      method = {"width(Lnet/minecraft/util/FormattedCharSequence;)I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void sequenceWidthLookup(FormattedCharSequence sequence, CallbackInfoReturnable<Integer> result) {
      this.cache.lookupSequenceWidth(sequence, result);
   }

   @Inject(
      method = {"width(Lnet/minecraft/util/FormattedCharSequence;)I"},
      at = {@At("RETURN")}
   )
   private void sequenceWidthStore(FormattedCharSequence sequence, CallbackInfoReturnable<Integer> result) {
      this.cache.storeSequenceWidth(result.getReturnValueI());
   }

   @Inject(
      method = {"width(Lnet/minecraft/network/chat/FormattedText;)I"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void textWidthLookup(FormattedText text, CallbackInfoReturnable<Integer> result) {
      this.cache.lookupTextWidth(text, result);
   }

   @Inject(
      method = {"width(Lnet/minecraft/network/chat/FormattedText;)I"},
      at = {@At("RETURN")}
   )
   private void textWidthStore(FormattedText text, CallbackInfoReturnable<Integer> result) {
      this.cache.storeTextWidth(result.getReturnValueI());
   }
}
