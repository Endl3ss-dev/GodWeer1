package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.regex.Pattern;

public final class PlayerNamePatterns {
   private static final String ЗЖе = new String("This is a utility class and cannot be instantiated");
   private static final String ЗЖМ = new String("^\\w{3,16}$");
   private static final String ЗЖч = new String(".*(owner|admin|moder|helper|curator|support|staff|куратор|модер|админ|хелпер|поддержка|сотрудник|стаж[её]р).*");
   private static final Pattern USERNAME = Pattern.compile(ЗЖМ);
   private static final Pattern STAFF_ROLE = Pattern.compile(ЗЖч, 66);

   public static Pattern username() {
      return USERNAME;
   }

   public static Pattern staffRole() {
      return STAFF_ROLE;
   }

   private PlayerNamePatterns() {
      throw new UnsupportedOperationException(ЗЖе);
   }
}
