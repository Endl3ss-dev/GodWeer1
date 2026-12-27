package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;

public class ItemModelContextQueue {
   private static final List<ItemModelScriptContext> pending = new ArrayList<>();

   public static void enqueue(ItemModelScriptContext context, ItemStack item) {
      if (!item.isEmpty() && item.getUseAnimation() != ItemUseAnimation.BLOCK && item.getUseAnimation() != ItemUseAnimation.TRIDENT) {
         pending.add(context);
      }
   }

   public static ItemModelScriptContext poll() {
      if (!pending.isEmpty()) {
         ItemModelScriptContext context = pending.getFirst();
         pending.remove(context);
         return context;
      } else {
         return new ItemModelScriptContext(
            false,
            0.0F,
            Minecraft.getInstance().player,
            InteractionHand.MAIN_HAND,
            false,
            HoldMyItemsClient.deltaTime,
            0.0F,
            0.0F,
            0.0F,
            false,
            false,
            false,
            false,
            false,
            false,
            Items.AIR.getDefaultInstance()
         );
      }
   }

   public static void clear() {
      pending.clear();
   }
}
