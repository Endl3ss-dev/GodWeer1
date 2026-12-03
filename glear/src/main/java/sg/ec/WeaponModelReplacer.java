package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class WeaponModelReplacer {
   private WeaponModelReplacer() {
   }

   public static ItemStack applyModel(ItemStack stack) {
      if (stack == null || stack.isEmpty()) {
         return stack;
      } else if (!UnhookState.诶Б() && CosmeticSettings.areWeaponsEnabled()) {
         WeaponModelVariant variant;
         if (stack.is(Items.MACE)) {
            variant = CosmeticSettings.getMaceVariant();
         } else {
            if (!stack.is(ItemTags.SWORDS)) {
               return stack;
            }

            variant = CosmeticSettings.getSwordVariant();
         }

         ItemStack replacement = stack.copy();
         replacement.set(DataComponents.ITEM_MODEL, variant.getModelId());
         return replacement;
      } else {
         return stack;
      }
   }
}
