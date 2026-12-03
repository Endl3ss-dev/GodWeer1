package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.ComponentTransformCache;
import sg.ec.NameProtectText;
import sg.ec.ScoreboardValueEditor;

@Mixin({Font.class})
public class FontTextProtectionMixin {
   @Unique
   private final ComponentTransformCache<Integer> dimas$scoreboardWidths = new ComponentTransformCache<>(128);

   @WrapMethod(
      method = {"width(Lnet/minecraft/network/chat/FormattedText;)I"}
   )
   private int dimas$cacheScoreboardWidth(FormattedText text, Operation<Integer> original) {
      if (NameProtectText.isScoreboard() && !NameProtectText.isProtectedDraw() && text instanceof Component component) {
         Component protectedComponent = ScoreboardValueEditor.protectComponent(NameProtectText.protectScoreboardComponent(component));
         return this.dimas$scoreboardWidths.getOrCompute(protectedComponent, var1x -> {
            NameProtectText.beginProtectedDraw();

            Integer var2x;
            try {
               var2x = (Integer)original.call(new Object[]{var1x});
            } finally {
               NameProtectText.endProtectedDraw();
            }

            return var2x;
         });
      } else {
         return (Integer)original.call(new Object[]{text});
      }
   }

   @ModifyVariable(
      method = {"width(Lnet/minecraft/network/chat/FormattedText;)I", "wordWrapHeight(Lnet/minecraft/network/chat/FormattedText;I)I", "split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;", "splitIgnoringLanguage(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private FormattedText protectCompleteText(FormattedText text) {
      if (NameProtectText.isManualTransform() || NameProtectText.isProtectedDraw()) {
         return text;
      } else if (text instanceof Component component) {
         if (NameProtectText.isScoreboard()) {
            return ScoreboardValueEditor.protectComponent(NameProtectText.protectScoreboardComponent(component));
         } else {
            return ScoreboardValueEditor.isCapturing()
               ? ScoreboardValueEditor.protectComponent(NameProtectText.protectDisplayComponent(component))
               : NameProtectText.protectComponent(component);
         }
      } else {
         return text;
      }
   }
}
