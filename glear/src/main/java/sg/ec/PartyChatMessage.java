package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import java.util.UUID;

public record PartyChatMessage(UUID id, String party, String member, UUID session, String role, String text) {
   private static final Gson GSON = new Gson();

   public PartyChatMessage(UUID id, String party, String member, UUID session, String text) {
      this(id, party, member, session, null, text);
   }

   public boolean valid() {
      return this.id != null
         && this.session != null
         && this.party != null
         && !this.party.isBlank()
         && this.party.length() <= 128
         && this.member != null
         && !this.member.isBlank()
         && this.member.length() <= 128
         && ChatRoleFormatter.isValidWireRole(this.role)
         && this.text != null
         && !this.text.isBlank()
         && this.text.length() <= 512
         && this.text.codePoints().noneMatch(var0 -> Character.isISOControl(var0) || var0 == 167)
         && this.member.codePoints().noneMatch(var0 -> Character.isISOControl(var0) || var0 == 167);
   }

   public static PartyChatMessage decode(String json) {
      if (json != null && json.length() <= 4096) {
         try {
            PartyChatMessage var1 = (PartyChatMessage)GSON.fromJson(json, PartyChatMessage.class);
            return var1 != null && var1.valid() ? var1 : null;
         } catch (RuntimeException var21) {
            return null;
         }
      } else {
         return null;
      }
   }

   public String encode() {
      return GSON.toJson(this);
   }
}
