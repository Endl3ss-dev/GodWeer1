package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.Hud;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.render.SpearMaskirovkaModule;

@Mixin({Hud.class})
public class HudItemMaskMixin {
   private static final float Е诶ц = 20.0F;

   @WrapOperation(
      method = {"extractSelectedItemName"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/item/ItemStack;getHoverName()Lnet/minecraft/network/chat/Component;"
      )}
   )
   private Component name(ItemStack stack, Operation<Component> original) {
      return (Component)original.call(new Object[]{SpearMaskirovkaModule.ч(stack)});
   }

   @WrapOperation(
      method = {"extractFood"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/food/FoodData;getFoodLevel()I"
      )}
   )
   private int food(FoodData foodData, Operation<Integer> original) {
      return SpearMaskirovkaModule.сЫ() ? 20 : (Integer)original.call(new Object[]{foodData});
   }

   @WrapOperation(
      method = {"extractFood"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/food/FoodData;getSaturationLevel()F"
      )}
   )
   private float saturation(FoodData foodData, Operation<Float> original) {
      return SpearMaskirovkaModule.сЫ() ? 20.0F : (Float)original.call(new Object[]{foodData});
   }
}
