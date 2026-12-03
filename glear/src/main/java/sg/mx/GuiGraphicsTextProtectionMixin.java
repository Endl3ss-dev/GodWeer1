package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.NameProtectText;
import sg.ec.ScoreboardValueEditor;

@Mixin({GuiGraphicsExtractor.class})
public class GuiGraphicsTextProtectionMixin {
   @ModifyVariable(
      method = {"text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;IIIZ)V"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private Component protectCompleteText(Component text) {
      if (!NameProtectText.isManualTransform() && !NameProtectText.isProtectedDraw()) {
         Component protectedText;
         if (NameProtectText.isScoreboard()) {
            protectedText = text;
         } else {
            protectedText = NameProtectText.isTabList() ? NameProtectText.protectComponent(text) : NameProtectText.protectDisplayComponent(text);
         }

         return ScoreboardValueEditor.protectComponent(protectedText);
      } else {
         return text;
      }
   }

   @ModifyVariable(
      method = {"text(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)V"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private String protectCompleteString(String text) {
      if (!NameProtectText.isManualTransform() && !NameProtectText.isProtectedDraw()) {
         String protectedText = NameProtectText.isTabList() ? NameProtectText.protectText(text) : NameProtectText.protectDisplayText(text);
         return ScoreboardValueEditor.protectText(protectedText);
      } else {
         return text;
      }
   }

   @ModifyVariable(
      method = {"text(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;IIIZ)V"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private FormattedCharSequence protectCompleteOrderedText(FormattedCharSequence text) {
      if (!NameProtectText.isManualTransform() && !NameProtectText.isProtectedDraw()) {
         return NameProtectText.isTabList() ? text : NameProtectText.protectOrderedRanks(text);
      } else {
         return text;
      }
   }
}
