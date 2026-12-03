package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
public final class MarketListingText implements MinecraftAccess {
   private static final String LOADING_WORD = "загрузка";
   private static final String LOADING_CHECK_WORD = new String("загрузка");
   private static final String LOADING_LISTING_WORD = new String("загрузка");
   private static final String BUY_PROMPT_COMMA = new String("нажмите, чтобы купить");
   private static final String BUY_PROMPT = new String("нажмите для покупки");
   private static final String LEFT_CLICK_PROMPT = new String("нажмите лкм");
   private static final String BUY_PROMPT_ENGLISH = new String("click to buy");
   private static final String BUY_WORD = new String("купить");
   private static final String CLICK_WORD = new String("нажмите");
   private static final String TOTAL_WORD = new String("итого");
   private static final String SINGLE_ITEM_PRICE_WORDS = new String("товар по");
   private static final String MULTIPLE_ITEM_PRICE_WORDS = new String("товаров по");
   private static final String ALREADY_PURCHASED_WORDS = new String("уже был куплен");
   private static final String ALREADY_BOUGHT_WORDS = new String("уже купили");
   private static final String BOUGHT_BY_OTHER_WORDS = new String("куплен другим");
   private static final String MONEY_WORD = new String("деньги");
   private static final String RETURN_WORD = new String("возвращ");
   private static final String MARKET_WORD = new String("маркет");
   private static final String FORMAT_CODE_REGEX = new String("§[0-9a-fk-or]");

   static boolean isLoading(ItemStack stack) {
      return stack != null && !stack.isEmpty() ? tooltipText(stack).toLowerCase().contains(LOADING_CHECK_WORD) : true;
   }

   static boolean isMarketEntry(ItemStack stack) {
      if (stack != null && !stack.isEmpty() && !isLoading(stack)) {
         String text = tooltipText(stack).toLowerCase();
         return hasBuyPrompt(stack)
            || BotMarketSeller.Х弟(text)
            || text.contains(TOTAL_WORD)
            || text.contains(SINGLE_ITEM_PRICE_WORDS)
            || text.contains(MULTIPLE_ITEM_PRICE_WORDS);
      } else {
         return false;
      }
   }

   static boolean hasBuyPrompt(ItemStack stack) {
      if (stack != null && !stack.isEmpty()) {
         String text = tooltipText(stack).toLowerCase();
         if (text.contains(LOADING_LISTING_WORD)) {
            return false;
         } else {
            return BotMarketSeller.Х弟(text)
               ? false
               : text.contains(BUY_PROMPT_COMMA)
                  || text.contains(BUY_PROMPT)
                  || text.contains(LEFT_CLICK_PROMPT)
                  || text.contains(BUY_PROMPT_ENGLISH)
                  || text.contains(BUY_WORD) && text.contains(CLICK_WORD);
         }
      } else {
         return false;
      }
   }

   static boolean isPurchaseRaceMessage(String text) {
      return text != null && !text.isEmpty()
         ? (text.contains(ALREADY_PURCHASED_WORDS) || text.contains(ALREADY_BOUGHT_WORDS) || text.contains(BOUGHT_BY_OTHER_WORDS))
            && (text.contains(MONEY_WORD) || text.contains(RETURN_WORD) || text.contains(MARKET_WORD))
         : false;
   }

   private MarketListingText() {
   }

   static String tooltipText(ItemStack stack) {
      StringBuilder text = new StringBuilder();

      for (Component line : BotTaskContext.getTooltip(stack)) {
         text.append(stripFormatting(line.getString())).append(' ');
      }

      return text.toString();
   }

   static String stripFormatting(String text) {
      String plain = ChatFormatting.stripFormatting(text);
      return plain == null ? "" : plain.replaceAll(FORMAT_CODE_REGEX, "");
   }
}
