package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.StringUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public final class CustomNamedItemDetector {
   private CustomNamedItemDetector() {
   }

   private static boolean hasTextColor(Component component) {
      AtomicBoolean found = new AtomicBoolean(false);
      component.visit((var1x, var2) -> {
         TextColor color = var1x.getColor();
         if (color != null) {
            found.set(true);
         }

         return Optional.empty();
      }, Style.EMPTY);
      return found.get();
   }

   private static boolean hasOverlevelEnchantments(ItemStack stack) {
      ItemEnchantments enchantments = (ItemEnchantments)stack.get(DataComponents.ENCHANTMENTS);
      if (enchantments == null || enchantments.isEmpty()) {
         enchantments = (ItemEnchantments)stack.get(DataComponents.STORED_ENCHANTMENTS);
      }

      if (enchantments != null && !enchantments.isEmpty()) {
         for (Entry entry : enchantments.entrySet()) {
            if (entry.getIntValue() > ((Enchantment)((Holder)entry.getKey()).value()).getMaxLevel()) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static boolean isCustomNamed(ItemStack stack) {
      if (stack != null && !stack.isEmpty()) {
         Component customName = (Component)stack.get(DataComponents.CUSTOM_NAME);
         String displayName = StringUtil.stripColor(stack.getHoverName().getString()).trim();
         String defaultName = StringUtil.stripColor(Component.translatable(stack.getItem().getDescriptionId()).getString()).trim();
         boolean renamed = customName != null || !displayName.isEmpty() && !displayName.equalsIgnoreCase(defaultName);
         if (!renamed) {
            return false;
         } else if (customName != null && hasTextColor(customName)) {
            return true;
         } else if (hasTextColor(stack.getHoverName())) {
            return true;
         } else if (stack.has(DataComponents.CUSTOM_DATA)) {
            return true;
         } else if (stack.has(DataComponents.ATTRIBUTE_MODIFIERS)) {
            return true;
         } else {
            ItemLore lore = (ItemLore)stack.get(DataComponents.LORE);
            if (lore != null && !lore.lines().isEmpty()) {
               return true;
            } else {
               return hasOverlevelEnchantments(stack) ? true : customName != null;
            }
         }
      } else {
         return false;
      }
   }
}
