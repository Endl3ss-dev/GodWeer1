package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;

public final class AuctionPriceFormatter {
   private static final String GROUP_SEPARATOR = new String(".");
   private static final String PRICE_REGEX = new String("(?iu)(?:^|\\s)Цена\\s*:\\s*([0-9]{4,})(?![0-9.,])");
   private static final Pattern PRICE_PATTERN = Pattern.compile(PRICE_REGEX);

   public static Component format(Component component) {
      String text = component.getString();
      Matcher matcher = PRICE_PATTERN.matcher(text);
      if (!matcher.find()) {
         return component;
      } else {
         int numberStart = matcher.start(1);
         int numberEnd = matcher.end(1);
         ArrayList styles = new ArrayList(text.length());
         component.visit((var1x, var2x) -> {
            for (int var3x = 0; var3x < var2x.length(); var3x++) {
               styles.add(var1x);
            }

            return Optional.empty();
         }, Style.EMPTY);
         if (styles.size() != text.length()) {
            return component;
         } else {
            MutableComponent formatted = Component.empty();

            for (int index = 0; index < text.length(); index++) {
               Style style = (Style)styles.get(index);
               if (index > numberStart && index < numberEnd && (numberEnd - index) % 3 == 0) {
                  formatted.append(Component.literal(GROUP_SEPARATOR).setStyle(style));
               }

               formatted.append(Component.literal(text.substring(index, index + 1)).setStyle(style));
            }

            return formatted;
         }
      }
   }

   private AuctionPriceFormatter() {
   }
}
