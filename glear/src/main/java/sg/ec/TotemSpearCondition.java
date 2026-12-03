package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class TotemSpearCondition extends TotemCondition {
   private static final String SPEAR_OPTION = new String("Копье");
   private static final String DEBUG_MESSAGE = new String("123");

   private boolean isSpear(ItemStack stack) {
      return stack.getItem().equals(Items.COPPER_SPEAR)
         || stack.getItem().equals(Items.DIAMOND_SPEAR)
         || stack.getItem().equals(Items.GOLDEN_SPEAR)
         || stack.getItem().equals(Items.IRON_SPEAR)
         || stack.getItem().equals(Items.STONE_SPEAR)
         || stack.getItem().equals(Items.NETHERITE_SPEAR)
         || stack.getItem().equals(Items.WOODEN_SPEAR);
   }

   @Override
   public boolean shouldEquipTotem() {
      if (!this.module.getChecksSetting().isSelected(SPEAR_OPTION)) {
         return false;
      } else {
         for (Player player : MC.level.players()) {
            if (!player.getProfile().name().isPresent()
               && !DimasikClient.getInstance().getManagers().getFriends().containsName((String)player.getProfile().name().get())
               && (this.isSpear(player.getMainHandItem()) || this.isSpear(player.getOffhandItem()))
               && player.getAbilities().flying) {
               System.out.println(DEBUG_MESSAGE);
               return true;
            }
         }

         return false;
      }
   }
}
