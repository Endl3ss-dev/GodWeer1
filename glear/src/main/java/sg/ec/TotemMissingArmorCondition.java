package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.item.AirItem;
import net.minecraft.world.item.ItemStack;

public class TotemMissingArmorCondition extends TotemCondition {
   private static final String ARMOR_OPTION = new String("Броня");

   @Override
   public boolean shouldEquipTotem() {
      if (!this.module.getChecksSetting().isSelected(ARMOR_OPTION)) {
         return false;
      } else {
         for (ItemStack armor : ArmorStacks.get(MC.player)) {
            if (armor.getItem() instanceof AirItem) {
               return true;
            }
         }

         return false;
      }
   }
}
