package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;

public final class AttackSpeedHeadDetector {
   private static final String POSITIVE_SIGN = new String("+");
   private static final String ATTACK_SPEED_REGEX = new String("([+-])\\s*(\\d+(?:[.,]\\d+)?)\\s*%?\\s*(?:к\\s+)?(?:скорост[ьи]\\s+атаки|attack\\s+speed)");
   private static final Pattern ATTACK_SPEED_PATTERN = Pattern.compile(ATTACK_SPEED_REGEX);

   public static boolean hasAttackSpeedBonus(ItemStack stack) {
      if (stack != null && !stack.isEmpty() && stack.is(Items.PLAYER_HEAD)) {
         ItemAttributeModifiers modifiers = (ItemAttributeModifiers)stack.get(DataComponents.ATTRIBUTE_MODIFIERS);
         if (modifiers != null) {
            for (Entry sx : modifiers.modifiers()) {
               if (sx.attribute().equals(Attributes.ATTACK_SPEED)) {
                  double sxx = ((Attribute)Attributes.ATTACK_SPEED.value()).getDefaultValue();
                  return modifiers.compute(Attributes.ATTACK_SPEED, sxx, EquipmentSlot.OFFHAND) > sxx;
               }
            }
         }

         ItemLore sxx = (ItemLore)stack.get(DataComponents.LORE);
         if (sxx == null) {
            return false;
         } else {
            for (Component sxxx : sxx.lines()) {
               String sxxxx = StringUtil.stripColor(sxxx.getString())
                  .toLowerCase(Locale.ROOT)
                  .replace(' ', ' ')
                  .replace(' ', ' ')
                  .replace('−', '-')
                  .replace('–', '-');
               Matcher sxxxxx = ATTACK_SPEED_PATTERN.matcher(sxxxx);

               while (sxxxxx.find()) {
                  if (sxxxxx.group(1).equals(POSITIVE_SIGN) && Double.parseDouble(sxxxxx.group(2).replace(',', '.')) > 0.0) {
                     return true;
                  }
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private AttackSpeedHeadDetector() {
   }
}
