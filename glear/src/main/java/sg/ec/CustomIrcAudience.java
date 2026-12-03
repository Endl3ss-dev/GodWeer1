package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public enum CustomIrcAudience {
   ALL_USERS("all_users"),
   PARTY_ONLY("party_only"),
   USER_ONLY("user_only"),
   PARTY_USER_ONLY("party_user");

   private final String wireName;

   public static CustomIrcAudience fromWireName(String wireName) {
      for (CustomIrcAudience audience : values()) {
         if (audience.getWireName().equals(wireName)) {
            return audience;
         }
      }

      return null;
   }

   public String getWireName() {
      return this.wireName;
   }

   private CustomIrcAudience(String wireName) {
      this.wireName = wireName;
   }
}
