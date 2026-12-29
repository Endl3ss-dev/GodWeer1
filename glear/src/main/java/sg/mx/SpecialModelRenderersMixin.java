package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.MeleeSpecialModelRenderer;

@Mixin({SpecialModelRenderers.class})
public final class SpecialModelRenderersMixin {
   private static final String З诶衣 = new String("dimasik");
   private static final String З诶Х = new String("melee");

   @Inject(
      method = {"bootstrap"},
      at = {@At("TAIL")}
   )
   private static void registerMelee(CallbackInfo var0) {
      SpecialModelRenderers.ID_MAPPER.put(ResourceLocation.fromNamespaceAndPath(З诶衣, З诶Х), MeleeSpecialModelRenderer.Unbaked.MAP_CODEC);
   }
}
