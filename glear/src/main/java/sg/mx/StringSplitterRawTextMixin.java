package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.StringSplitter;
import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.NameProtectText;

@Mixin({StringSplitter.class})
public abstract class StringSplitterRawTextMixin {
   @Inject(
      method = {"plainIndexAtWidth(Ljava/lang/String;ILnet/minecraft/network/chat/Style;)I", "findLineBreak(Ljava/lang/String;ILnet/minecraft/network/chat/Style;)I"},
      at = {@At("HEAD")}
   )
   private void dimas$beginIndexOperation(String text, int maxWidth, Style style, CallbackInfoReturnable<Integer> result) {
      NameProtectText.beginRawText();
   }

   @Inject(
      method = {"plainIndexAtWidth(Ljava/lang/String;ILnet/minecraft/network/chat/Style;)I", "findLineBreak(Ljava/lang/String;ILnet/minecraft/network/chat/Style;)I"},
      at = {@At("RETURN")}
   )
   private void dimas$endIndexOperation(String text, int maxWidth, Style style, CallbackInfoReturnable<Integer> result) {
      NameProtectText.endRawText();
   }

   @Inject(
      method = {"plainHeadByWidth(Ljava/lang/String;ILnet/minecraft/network/chat/Style;)Ljava/lang/String;", "plainTailByWidth(Ljava/lang/String;ILnet/minecraft/network/chat/Style;)Ljava/lang/String;"},
      at = {@At("HEAD")}
   )
   private void dimas$beginSubstringOperation(String text, int maxWidth, Style style, CallbackInfoReturnable<String> result) {
      NameProtectText.beginRawText();
   }

   @Inject(
      method = {"plainHeadByWidth(Ljava/lang/String;ILnet/minecraft/network/chat/Style;)Ljava/lang/String;", "plainTailByWidth(Ljava/lang/String;ILnet/minecraft/network/chat/Style;)Ljava/lang/String;"},
      at = {@At("RETURN")}
   )
   private void dimas$endSubstringOperation(String text, int maxWidth, Style style, CallbackInfoReturnable<String> result) {
      NameProtectText.endRawText();
   }
}
