package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class SdfFonts {
   public static SdfFont icons() {
      return SdfFonts.IconsHolder.INSTANCE;
   }

   public static SdfFont messengerIcons() {
      return SdfFonts.MessengerIconsHolder.INSTANCE;
   }

   public static SdfFont suisseIntl() {
      return SdfFonts.SuisseIntlHolder.INSTANCE;
   }

   private SdfFonts() {
   }

   public static SdfFont regular() {
      return SdfFonts.RegularHolder.INSTANCE;
   }

   public static SdfFont mainMenuIcons() {
      return SdfFonts.MainMenuIconsHolder.INSTANCE;
   }

   public static SdfFont mainMenuInter() {
      return SdfFonts.MainMenuInterHolder.INSTANCE;
   }

   public static SdfFont medium() {
      return SdfFonts.MediumHolder.INSTANCE;
   }

   private static final class IconsHolder {
      private static final String Нп5 = new String("icons");
      private static final SdfFont INSTANCE = new SdfFont(Нп5);
   }

   private static final class MainMenuIconsHolder {
      private static final String х_1 = new String("mainmenu_icons");
      private static final SdfFont INSTANCE = new SdfFont(х_1);
   }

   private static final class MainMenuInterHolder {
      private static final String х_К = new String("mainmenu_inter");
      private static final SdfFont INSTANCE = new SdfFont(х_К);
   }

   private static final class MediumHolder {
      private static final String ЩьМ = new String("medium");
      private static final SdfFont INSTANCE = new SdfFont(ЩьМ);
   }

   private static final class MessengerIconsHolder {
      private static final String ЗЗп = new String("messenger_icons");
      private static final SdfFont INSTANCE = new SdfFont(ЗЗп);
   }

   private static final class RegularHolder {
      private static final String ЩУэ = new String("regular");
      private static final SdfFont INSTANCE = new SdfFont(ЩУэ);
   }

   private static final class SuisseIntlHolder {
      private static final String сЯт = new String("suisseintl");
      private static final SdfFont INSTANCE = new SdfFont(сЯт);
   }
}
