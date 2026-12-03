package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class PartyTrace {
   private static final long ЗБа = 1000000L;
   private static final long ЗБс = 2000L;
   private static final String ЗБх = new String("[PartyTrace] {} {}");
   private static final String ЗБ必 = new String("null");
   private static final String ЗБП = new String("no-world");
   private static final String ЗБф = new String("Dimasik/Party");
   private static final String ЗБл = new String("dimasik.partyTrace");
   private static final Logger logger = LoggerFactory.getLogger(ЗБф);
   private static final ConcurrentHashMap<String, Long> lastEmissionNanos = new ConcurrentHashMap<>();
   private static final boolean enabled = Boolean.getBoolean(ЗБл);

   public static void log(String event, String detail) {
      if (enabled) {
         logger.info(ЗБх, event, detail == null ? "" : detail);
      }
   }

   private PartyTrace() {
   }

   public static boolean shouldLogMember(String key, PartyPresenceMessage presence) {
      return presence != null && shouldLog(key + ":" + presence.member(), 2000L);
   }

   public static boolean shouldLog(String key, long intervalMillis) {
      if (!enabled) {
         return false;
      } else {
         long var3 = System.nanoTime();
         Long var5 = lastEmissionNanos.get(key);
         if (var5 != null && var3 - var5 < intervalMillis * 1000000L) {
            return false;
         } else {
            if (lastEmissionNanos.size() >= 512) {
               lastEmissionNanos.clear();
            }

            lastEmissionNanos.put(key, var3);
            return true;
         }
      }
   }

   public static String describePresence(PartyPresenceMessage presence) {
      return presence == null
         ? ЗБ必
         : "party="
            + presence.party()
            + " member="
            + presence.member()
            + " session="
            + presence.session()
            + " sequence="
            + presence.sequence()
            + " kind="
            + presence.kind();
   }

   public static boolean isEnabled() {
      return enabled;
   }

   public static String describePosition(PartyPosition position) {
      return position == null
         ? ЗБП
         : "server="
            + position.server()
            + " dimension="
            + position.dimension()
            + " player="
            + position.name()
            + " xyz="
            + position.x()
            + ","
            + position.y()
            + ","
            + position.z();
   }
}
