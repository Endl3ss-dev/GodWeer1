package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.text.Normalizer;
import java.text.Normalizer.Form;

public final class LyricTextNormalizer {
   private static final int а5а = 65024;
   private static final int а5с = 65039;
   private static final int а5х = 917760;
   private static final int а5必 = 917999;

   public static String normalize(String text) {
      if (text == null) {
         return "";
      } else {
         StringBuilder normalized = new StringBuilder();
         Normalizer.normalize(text, Form.NFC)
            .codePoints()
            .forEach(
               codePoint -> {
                  if (Character.getType(codePoint) != 16
                     && (codePoint < 65024 || codePoint > 65039)
                     && (codePoint < 917760 || codePoint > 917999)
                     && (!Character.isISOControl(codePoint) || Character.isWhitespace(codePoint))) {
                     normalized.appendCodePoint(!Character.isWhitespace(codePoint) && !Character.isSpaceChar(codePoint) ? codePoint : 32);
                  }
               }
            );
         return normalized.toString().strip();
      }
   }

   private LyricTextNormalizer() {
   }
}
