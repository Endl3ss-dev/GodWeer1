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
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemLore;

public final class AuctionMenuParser {
   private static final String SORT_CONTROL_NAME = new String("сортировка");
   private static final String CATEGORY_CONTROL_NAME = new String("выбрать категорию");
   private static final String REFRESH_CONTROL_NAME = new String("обновить аукцион");
   private static final String NON_DIGIT_REGEX = new String("[^0-9]");
   private static final String BUY_PROMPT = new String("нажмите, чтобы купить");
   private static final String PRICE_REGEX = new String("^цена\\s*:\\s*([0-9][0-9\\s\\u00a0\\u202f.,]*)\\s*[$¤₽]?\\s*$");
   private static final String SELLER_REGEX = new String("^продавец\\s*:\\s*([^\\s(]+)(?:\\s*\\((?:онлайн|оффлайн)\\))?\\s*$");
   private static final Pattern PRICE_PATTERN = Pattern.compile(PRICE_REGEX);
   private static final Pattern SELLER_PATTERN = Pattern.compile(SELLER_REGEX);

   public static long getPrice(ItemStack stack) {
      ItemLore lore = (ItemLore)stack.get(DataComponents.LORE);
      if (lore == null) {
         return 0L;
      } else {
         for (Component line : lore.lines()) {
            long price = parsePrice(line.getString());
            if (price > 0L) {
               return price;
            }
         }

         return 0L;
      }
   }

   private static boolean matchesControl(AbstractContainerMenu menu, int slot, Item item, String name) {
      if (slot >= menu.slots.size()) {
         return false;
      } else {
         ItemStack stack = menu.getSlot(slot).getItem();
         return stack.is(item) && normalizeText(stack.getHoverName().getString()).equals(name);
      }
   }

   public static String getSeller(ItemStack stack) {
      ItemLore lore = (ItemLore)stack.get(DataComponents.LORE);
      if (lore == null) {
         return null;
      } else {
         for (Component line : lore.lines()) {
            String seller = parseSeller(line.getString());
            if (seller != null) {
               return seller;
            }
         }

         return null;
      }
   }

   public static boolean isListing(ItemStack stack) {
      if (!stack.isEmpty() && getPrice(stack) > 0L && getSeller(stack) != null) {
         ItemLore lore = (ItemLore)stack.get(DataComponents.LORE);
         return lore != null && lore.lines().stream().anyMatch(var0x -> normalizeText(var0x.getString()).equals(BUY_PROMPT));
      } else {
         return false;
      }
   }

   public static long parsePrice(String text) {
      Matcher matcher = PRICE_PATTERN.matcher(normalizeText(text));
      if (!matcher.matches()) {
         return 0L;
      } else {
         try {
            return Long.parseLong(matcher.group(1).replaceAll(NON_DIGIT_REGEX, ""));
         } catch (NumberFormatException var3) {
            return 0L;
         }
      }
   }

   private static String normalizeText(String text) {
      return StringUtil.stripColor(text == null ? "" : text).replace(' ', ' ').replace(' ', ' ').trim().toLowerCase(Locale.ROOT);
   }

   public static boolean isAuctionMenu(AbstractContainerMenu menu) {
      if (menu instanceof ChestMenu chest
         && chest.getRowCount() == 6
         && getRefreshSlot(menu) >= 0
         && matchesControl(menu, 3, Items.HOPPER, SORT_CONTROL_NAME)
         && matchesControl(menu, 5, Items.COMPARATOR, CATEGORY_CONTROL_NAME)) {
         return true;
      }

      return false;
   }

   public static int getRefreshSlot(AbstractContainerMenu menu) {
      return matchesControl(menu, 4, Items.SNOWBALL, REFRESH_CONTROL_NAME) ? 4 : -1;
   }

   private AuctionMenuParser() {
   }

   public static String parseSeller(String text) {
      Matcher matcher = SELLER_PATTERN.matcher(normalizeText(text));
      return matcher.matches() ? matcher.group(1) : null;
   }

   public static int findConfirmationSlot(AbstractContainerMenu menu) {
      if (menu instanceof ChestMenu chest && !isAuctionMenu(menu)) {
         int match = -1;

         for (int slot = 0; slot < chest.getRowCount() * 9; slot++) {
            if (menu.getSlot(slot).getItem().is((Item)Items.STAINED_GLASS_PANE.lime())) {
               if (match != -1) {
                  return -1;
               }

               match = slot;
            }
         }

         return match;
      }

      return -1;
   }
}
