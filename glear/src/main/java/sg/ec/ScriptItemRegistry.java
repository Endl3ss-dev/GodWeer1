package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class ScriptItemRegistry {
   @ScriptMemberName("get")
   public Item get(String identifier) {
      ResourceLocation var2 = ResourceLocation.parse(identifier);
      return (Item)BuiltInRegistries.ITEM.getValue(var2);
   }

   @ScriptMemberName
   public String н(ItemStack stack) {
      return stack.getCustomName().toString();
   }
}
