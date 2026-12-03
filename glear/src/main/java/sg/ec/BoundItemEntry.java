package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public record BoundItemEntry(ItemStack stack, int key, Identifier icon) {
   public BoundItemEntry(Item item, int key, Identifier icon) {
      this(item.getDefaultInstance(), key, icon);
   }

   public BoundItemEntry(ItemStack stack, int key) {
      this(stack, key, null);
   }

   public BoundItemEntry(Item item, int key) {
      this(item.getDefaultInstance(), key, null);
   }

   public boolean hasCustomIcon() {
      return this.icon != null;
   }

   public Item item() {
      return this.stack.getItem();
   }
}
