package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.feature.RenderTypeFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.EntityEspOutlineTypes;

@Mixin({RenderTypeFeatureRenderer.class})
public class RenderTypeFeatureRendererMixin {
   @ModifyVariable(
      method = {"getVertexBuilder"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private RenderType renderCompleteEntityEspMask(RenderType var1) {
      return EntityEspOutlineTypes.replaceOutline(var1);
   }
}
