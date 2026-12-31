package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Optional;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.EntityEspOutlineTypes;

@Mixin({RenderType.class})
public class RenderTypeEntityEspMaskMixin {
   @Inject(
      method = {"outline"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void renderCompleteEntityEspMask(CallbackInfoReturnable<Optional<RenderType>> result) {
      RenderType renderType = (RenderType)(Object)this;
      if (!renderType.isOutline()) {
         if (EntityEspOutlineTypes.isActive() && EntityEspOutlineTypes.isGlint(renderType)) {
            result.setReturnValue(Optional.empty());
         } else {
            RenderType maskType = EntityEspOutlineTypes.getMaskType(renderType);
            if (maskType != null) {
               result.setReturnValue(Optional.of(maskType));
            } else {
               Optional<RenderType> outline = (Optional<RenderType>)result.getReturnValue();
               if (outline != null && !outline.isEmpty()) {
                  RenderType replacement = EntityEspOutlineTypes.replaceOutline(outline.get());
                  if (replacement != outline.get()) {
                     result.setReturnValue(Optional.of(replacement));
                  }
               }
            }
         }
      }
   }
}
