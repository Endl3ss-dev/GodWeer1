package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.utils.accessor.IRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({RenderType.class})
public abstract class RenderTypeBaritoneFactoryMixin implements IRenderType {
   @Shadow
   static RenderType create(String name, RenderSetup setup) {
      return null;
   }

   @Override
   public RenderType createRenderType(String name, RenderSetup setup) {
      return create(name, setup);
   }
}
