package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.DimasikClient;
import sg.ec.DisplayedItemQueryEvent;
import sg.ec.render.SpearMaskirovkaModule;
import sg.ec.WeaponModelReplacer;

@Mixin({ArmedEntityRenderState.class})
public abstract class ArmedEntityRenderStateMixin {
   @WrapOperation(
      method = {"extractArmedEntityRenderState"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getItemHeldByArm(Lnet/minecraft/world/entity/HumanoidArm;)Lnet/minecraft/world/item/ItemStack;"
      )}
   )
   private static ItemStack replaceHeldStack(LivingEntity var0, HumanoidArm var1, Operation<ItemStack> var2) {
      ItemStack var3 = (ItemStack)var2.call(new Object[]{var0, var1});
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getEventBus() != null) {
         DisplayedItemQueryEvent var4 = DisplayedItemQueryEvent.INSTANCE.queryArmStack(var0, var1, var3);
         DimasikClient.getInstance().getEventBus().post(var4);
         var3 = var4.getStack();
      }

      Minecraft var5 = Minecraft.getInstance();
      if (var5.player != null && var0 == var5.player) {
         var3 = SpearMaskirovkaModule.ч(WeaponModelReplacer.applyModel(var3));
      }

      return var3;
   }
}
