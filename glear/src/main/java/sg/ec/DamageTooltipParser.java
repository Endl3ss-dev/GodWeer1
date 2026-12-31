package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DamageTooltipParser {
   private static final String FORMAT_CODE_REGEX = new String("§[0-9a-fk-orA-FK-OR]");
   private static final String DAMAGE_RUSSIAN = new String("урон");
   private static final double NO_DAMAGE = -1.0;
   private static final String STRENGTH_RUSSIAN = new String("силе");
   private static final String STRENGTH_ENGLISH = new String("strength");
   private static final String DAMAGE_ENGLISH = new String("damage");
   private static final String NUMBER_REGEX = new String("[+-]?\\d+(?:[.,]\\d+)?");
   private static final String ROMAN_REGEX = new String("(?<![A-Z])[IVXLCDM]+(?![A-Z])");
   private static final Pattern NUMBER_PATTERN = Pattern.compile(NUMBER_REGEX);
   private static final Pattern ROMAN_PATTERN = Pattern.compile(ROMAN_REGEX);

   private DamageTooltipParser() {
   }

   public static double maximumDamage(List<String> lines) {
      double maximum = -1.0;

      for (String line : lines) {
         String plain = line.replaceAll(FORMAT_CODE_REGEX, "");
         String lowercase = plain.toLowerCase(Locale.ROOT);
         if (lowercase.contains(DAMAGE_RUSSIAN)
            || lowercase.contains(STRENGTH_RUSSIAN)
            || lowercase.contains(STRENGTH_ENGLISH)
            || lowercase.contains(DAMAGE_ENGLISH)) {
            Matcher numberMatcher = NUMBER_PATTERN.matcher(plain);

            while (numberMatcher.find()) {
               try {
                  maximum = Math.max(maximum, Double.parseDouble(numberMatcher.group().replace(',', '.')));
               } catch (NumberFormatException var14) {
               }
            }

            Matcher romanMatcher = ROMAN_PATTERN.matcher(plain.toUpperCase(Locale.ROOT));

            while (romanMatcher.find()) {
               String roman = romanMatcher.group();
               int total = 0;
               short previousDigit = 0;

               for (int index = roman.length() - 1; index >= 0; index--) {
                  short digit = switch (roman.charAt(index)) {
                     case 'C' -> 100;
                     case 'D' -> 500;
                     case 'I' -> 1;
                     case 'L' -> 50;
                     case 'V' -> 5;
                     case 'X' -> 10;
                     default -> 1000;
                  };
                  total += digit < previousDigit ? -digit : digit;
                  previousDigit = digit;
               }

               maximum = Math.max(maximum, (double)total);
            }
         }
      }

      return maximum;
   }
}
