package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public final class ArmorStacks {
   private static final String суг = new String("This is a utility class and cannot be instantiated");

   private ArmorStacks() {
      throw new UnsupportedOperationException(суг);
   }

   public static List<ItemStack> get(LivingEntity entity) {
      ArrayList armor = new ArrayList();
      armor.add(entity.getItemBySlot(EquipmentSlot.HEAD));
      armor.add(entity.getItemBySlot(EquipmentSlot.CHEST));
      armor.add(entity.getItemBySlot(EquipmentSlot.LEGS));
      armor.add(entity.getItemBySlot(EquipmentSlot.FEET));
      return armor;
   }
}
