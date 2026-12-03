package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class MessengerFonts {
   public static SdfFont get(int weight) {
      return switch (weight) {
         case 600 -> MessengerFonts.Holder.SEMIBOLD;
         case 700 -> MessengerFonts.Holder.BOLD;
         case 800 -> MessengerFonts.Holder.EXTRABOLD;
         default -> MessengerFonts.Holder.MEDIUM;
      };
   }

   private MessengerFonts() {
   }

   private static final class Holder {
      private static final String MEDIUM_PATH = new String("messenger/inter_500");
      private static final String SEMIBOLD_PATH = new String("messenger/inter_600");
      private static final String BOLD_PATH = new String("messenger/inter_700");
      private static final String EXTRABOLD_PATH = new String("messenger/inter_800");
      private static final SdfFont MEDIUM = new SdfFont(MEDIUM_PATH);
      private static final SdfFont SEMIBOLD = new SdfFont(SEMIBOLD_PATH);
      private static final SdfFont BOLD = new SdfFont(BOLD_PATH);
      private static final SdfFont EXTRABOLD = new SdfFont(EXTRABOLD_PATH);
   }
}
