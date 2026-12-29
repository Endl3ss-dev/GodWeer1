package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import sg.mx.ItemCooldownInstanceAccessor;
import sg.mx.ItemCooldownsAccessor;

public final class ItemCooldownSeconds implements MinecraftAccess {
   private static final float TICKS_PER_SECOND = 20.0F;

   public static float getRemaining(ItemStack stack, float partialTick) {
      return MC.player == null ? 0.0F : getRemaining(MC.player.getCooldowns(), stack, partialTick);
   }

   private ItemCooldownSeconds() {
   }

   public static float getRemaining(Item item, float partialTick) {
      return item == null ? 0.0F : getRemaining(new ItemStack(item), partialTick);
   }

   public static float getRemaining(ItemCooldowns cooldowns, ItemStack stack, float partialTick) {
      if (cooldowns != null && stack != null && !stack.isEmpty()) {
         ItemCooldownsAccessor accessor = (ItemCooldownsAccessor)cooldowns;
         ResourceLocation group = accessor.invokeGetCooldownGroup(stack);
         Object entry = accessor.getCooldownEntries().get(group);
         if (entry == null) {
            return 0.0F;
         } else {
            int endTick = ((ItemCooldownInstanceAccessor)entry).getEndTick();
            float remainingTicks = (float)endTick - ((float)accessor.getCooldownTick() + partialTick);
            return Math.max(remainingTicks / 20.0F, 0.0F);
         }
      } else {
         return 0.0F;
      }
   }
}
