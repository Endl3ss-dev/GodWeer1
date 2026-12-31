package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import java.util.UUID;

public record PartyPresenceMessage(
   int version,
   String party,
   String member,
   UUID session,
   long sequence,
   PartyPresenceMessage.Kind kind,
   PartyPosition position,
   PartyMarker marker,
   CosmeticSelection cosmetics
) {
   private static final Gson GSON = new Gson();

   public PartyPresenceMessage(
      int version, String party, String member, UUID session, long sequence, PartyPresenceMessage.Kind kind, PartyPosition position, PartyMarker marker
   ) {
      this(version, party, member, session, sequence, kind, position, marker, null);
   }

   public PartyPresenceMessage(int version, String party, String member, UUID session, long sequence, PartyPresenceMessage.Kind kind, PartyPosition position) {
      this(version, party, member, session, sequence, kind, position, null, null);
   }

   public String encode() {
      return GSON.toJson(this);
   }

   boolean valid() {
      return this.version == 2
         && this.party != null
         && !this.party.isBlank()
         && this.party.length() <= 128
         && this.member != null
         && !this.member.isBlank()
         && this.member.length() <= 128
         && this.session != null
         && this.sequence > 0L
         && this.kind != null
         && (this.position == null || this.position.valid() && this.member.equalsIgnoreCase(this.position.member()))
         && (this.cosmetics == null || this.kind != PartyPresenceMessage.Kind.LEAVE && this.cosmetics.valid())
         && (
            this.marker == null
               || this.kind != PartyPresenceMessage.Kind.LEAVE
                  && this.marker.valid()
                  && this.position != null
                  && this.position.active()
                  && this.marker.server().equals(this.position.server())
                  && this.marker.dimension().equals(this.position.dimension())
         );
   }

   public static PartyPresenceMessage decode(String json) {
      if (json != null && json.length() <= 4096) {
         try {
            PartyPresenceMessage var1 = (PartyPresenceMessage)GSON.fromJson(json, PartyPresenceMessage.class);
            if (var1 != null && var1.valid()) {
               return var1;
            } else {
               if (PartyTrace.shouldLog("decode-invalid", 5000L)) {
                  PartyTrace.log(
                     "DECODE_DROP",
                     "reason=invalid-fields " + (var1 == null ? "presence=null" : "version=" + var1.version() + " " + PartyTrace.describePresence(var1))
                  );
               }

               return null;
            }
         } catch (RuntimeException var21) {
            if (PartyTrace.shouldLog("decode-json", 5000L)) {
               PartyTrace.log(
                  "DECODE_DROP",
                  "reason="
                     + var21.getClass().getSimpleName()
                     + " payloadLength="
                     + json.length()
                     + " startsWithJsonObject="
                     + json.stripLeading().startsWith("{")
               );
            }

            return null;
         }
      } else {
         if (PartyTrace.shouldLog("decode-size", 5000L)) {
            PartyTrace.log("DECODE_DROP", "reason=null-or-oversized-payload");
         }

         return null;
      }
   }

   public static enum Kind {
      HELLO,
      UPDATE,
      LEAVE;
   }
}
