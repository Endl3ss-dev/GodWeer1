package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.EntityEspOutlineTypes;

@Mixin({RenderTypes.class})
public class RenderTypesMixin {
   @Inject(
      method = {"outline"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void renderCompleteEntityEspMask(Identifier var0, CallbackInfoReturnable<RenderType> var1) {
      if (EntityEspOutlineTypes.isActive()) {
         var1.setReturnValue(EntityEspOutlineTypes.getOutline(var0));
      }
   }
}
