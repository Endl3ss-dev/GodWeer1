package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.render.SpearMaskirovkaModule;

@Mixin({ItemModelResolver.class})
public class ItemModelResolverMaskMixin {
   @ModifyVariable(
      method = {"appendItemLayers"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private ItemStack mask(ItemStack stack) {
      return SpearMaskirovkaModule.ч(stack);
   }
}
