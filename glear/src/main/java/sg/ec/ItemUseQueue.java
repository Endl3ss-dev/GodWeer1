package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;

public class ItemUseQueue {
   private static final List<ItemStack> queued = new ArrayList<>();

   public static ItemStack poll() {
      if (!queued.isEmpty()) {
         ItemStack stack = queued.getFirst();
         queued.remove(stack);
         return stack;
      } else {
         return Items.AIR.getDefaultInstance();
      }
   }

   public static void clear() {
      queued.clear();
   }

   public static void offer(ItemStack stack) {
      if (!stack.isEmpty() && stack.getUseAnimation() != ItemUseAnimation.BLOCK && stack.getUseAnimation() != ItemUseAnimation.TRIDENT) {
         queued.add(stack);
      }
   }
}
