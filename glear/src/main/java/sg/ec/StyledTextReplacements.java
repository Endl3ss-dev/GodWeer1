package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.StringDecomposer;

public final class StyledTextReplacements {
   private static final String RANK_GLYPHS = new String("ꔀꔁꔄꔅꔈꔉꔒꔓꔖꔗꔠꔡꔤꔥꔨꔩꔲꔳꔶꔷꕀꕁꕄꕅꕈꕉꕒꕖꕠ");
   private static final String SOURCE_RANK_GLYPHS = new String("ꔀꔁꔄꔅꔈꔉꔒꔓꔖꔗꔠꔡꔤꔥꔨꔩꔲꔳꔶꔷꕀꕁꕄꕅꕈꕉꕒꕖꕠ");

   private StyledTextReplacements() {
   }

   public static StyledTextReplacements.StyledText flatten(Component component) {
      StringBuilder var1 = new StringBuilder();
      ArrayList var2 = new ArrayList();
      component.visit((var2xx, var3) -> {
         StringDecomposer.iterateFormatted(var3, var2xx, (var2xxx, var3x, var4) -> {
            var1.appendCodePoint(var4);

            for (int var5 = 0; var5 < Character.charCount(var4); var5++) {
               var2.add(var3x);
            }

            return true;
         });
         return Optional.empty();
      }, Style.EMPTY);
      return new StyledTextReplacements.StyledText(var1.toString(), List.copyOf(var2));
   }

   private static void appendStyledRange(MutableComponent target, StyledTextReplacements.StyledText source, int start, int end) {
      int var4 = start;

      while (var4 < end) {
         int var5 = var4 + 1;

         while (var5 < end && source.styles.get(var5).equals(source.styles.get(var4))) {
            var5++;
         }

         target.append(Component.literal(source.text.substring(var4, var5)).setStyle(source.styles.get(var4)));
         var4 = var5;
      }
   }

   public static Component apply(Component component, List<TextReplacementRules.Replacement> replacements) {
      StyledTextReplacements.StyledText var2 = flatten(component);
      return apply(var2, replacements);
   }

   public static Component apply(StyledTextReplacements.StyledText source, List<TextReplacementRules.Replacement> replacements) {
      MutableComponent var2 = Component.empty();
      int var3 = 0;

      for (TextReplacementRules.Replacement var5 : TextReplacementRules.selectNonOverlapping(replacements, source.text.length())) {
         appendStyledRange(var2, source, var3, var5.start());
         Style var6 = source.styles.get(var5.start());
         if (var5.value().length() == 1 && RANK_GLYPHS.indexOf(var5.value().charAt(0)) >= 0) {
            for (int var7 = var5.start(); var7 < var5.end(); var7++) {
               if (SOURCE_RANK_GLYPHS.indexOf(source.text.charAt(var7)) >= 0) {
                  var6 = source.styles.get(var7);
                  break;
               }
            }
         }

         var2.append(Component.literal(var5.value()).setStyle(var6));
         var3 = var5.end();
      }

      appendStyledRange(var2, source, var3, source.text.length());
      return var2;
   }

   public static record StyledText(String text, List<Style> styles) {
   }
}
