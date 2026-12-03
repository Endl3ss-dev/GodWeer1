package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.properties.numeric.UseDuration;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.HoldMyItemsIntegration;
import sg.ec.ItemScriptRegistry;

@Mixin({UseDuration.class})
public class UseDurationMixin {
   @Inject(
      method = {"get"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void hmiSwapProperty(ItemStack stack, ClientLevel world, ItemOwner owner, int var4, CallbackInfoReturnable<Float> callback) {
      if (HoldMyItemsIntegration.isEnabled()) {
         Minecraft minecraft = Minecraft.getInstance();
         if (minecraft.player != null && minecraft.player.getUseItem() == stack) {
            String itemId = stack.getItem().toString();
            if (ItemScriptRegistry.useDuration.containsKey(itemId)) {
               callback.setReturnValue(Float.parseFloat(ItemScriptRegistry.useDuration.get(itemId).toString()));
            }
         }
      }
   }
}
