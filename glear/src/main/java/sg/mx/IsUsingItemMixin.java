package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.conditional.IsUsingItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.HoldMyItemsIntegration;
import sg.ec.ItemScriptRegistry;

@Mixin({IsUsingItem.class})
public class IsUsingItemMixin {
   @Inject(
      method = {"get"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void hmiSwapProperty(
      ItemStack stack, ClientLevel world, LivingEntity entity, int var4, ItemDisplayContext displayContext, CallbackInfoReturnable<Boolean> callback
   ) {
      if (HoldMyItemsIntegration.isEnabled() && entity != null && entity.getUseItem() == stack) {
         String itemId = stack.getItem().toString();
         if (ItemScriptRegistry.usingItem.containsKey(itemId)) {
            callback.setReturnValue(ItemScriptRegistry.usingItem.get(itemId));
         }
      }
   }
}
