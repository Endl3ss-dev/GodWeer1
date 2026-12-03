package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
public final class AuctionLorePriceParser {
   private static final String NON_DIGITS = new String("[^0-9]");
   private static final String PRICE_REGEX = new String("(?:\\$|цена)[^0-9]*([0-9][0-9 ,.]*)(?:$|[^0-9])");
   private static final long MAX_PRICE_LONG = 2147483647L;
   private static final int MAX_PRICE = Integer.MAX_VALUE;
   private static final Pattern PRICE_PATTERN = Pattern.compile(PRICE_REGEX, 66);

   public static int parse(ItemStack stack) {
      ItemLore lore = (ItemLore)stack.get(DataComponents.LORE);
      if (lore == null) {
         return 0;
      } else {
         for (Component line : lore.lines()) {
            Matcher matcher = PRICE_PATTERN.matcher(line.getString());
            if (matcher.find()) {
               try {
                  long price = Long.parseLong(matcher.group(1).replaceAll(NON_DIGITS, ""));
                  return price > 2147483647L ? Integer.MAX_VALUE : (int)price;
               } catch (NumberFormatException var7) {
                  return 0;
               }
            }
         }

         return 0;
      }
   }

   private AuctionLorePriceParser() {
   }
}
