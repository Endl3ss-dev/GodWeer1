package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class IrcTimeoutEvent {
   private static final String PREFIX = "{\"event\":\"timeout\"";

   public static boolean matches(String data) {
      return data != null && data.length() >= "{\"event\":\"timeout\"".length() && data.startsWith("{\"event\":\"timeout\"");
   }

   private IrcTimeoutEvent() {
   }
}
