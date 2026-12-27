package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import java.util.UUID;

public record EmoteSyncMessage(
   int version,
   UUID session,
   long sequence,
   UUID id,
   UUID player,
   String name,
   String member,
   String server,
   String dimension,
   String party,
   UUID partySession,
   EmoteSyncMessage.Scope scope,
   String emote,
   String variant,
   EmoteSyncMessage.State state,
   long elapsedMillis,
   long stopAgeMillis,
   long sentAtMillis
) {
   private static final Gson GSON = new Gson();

   public long transitMillis(long nowMillis) {
      long var3 = nowMillis - this.sentAtMillis;
      return var3 >= 0L && var3 <= 1000L ? var3 : 0L;
   }

   public static EmoteSyncMessage decode(String json) {
      if (json != null && json.length() <= 4096) {
         try {
            EmoteSyncMessage var1 = (EmoteSyncMessage)GSON.fromJson(json, EmoteSyncMessage.class);
            return var1 != null && var1.valid() ? var1 : null;
         } catch (RuntimeException var21) {
            return null;
         }
      } else {
         return null;
      }
   }

   public boolean valid() {
      return this.version == 1
         && this.session != null
         && this.sequence > 0L
         && this.id != null
         && this.player != null
         && text(this.name, 16)
         && this.name.matches("[A-Za-z0-9_]{1,16}")
         && this.scope != null
         && safe(this.member, 128)
         && (this.scope != EmoteSyncMessage.Scope.PARTY || text(this.member, 128))
         && safe(this.server, 255)
         && text(this.dimension, 128)
         && this.party != null
         && this.party.length() <= 128
         && (this.party.isEmpty() ? this.partySession == null : text(this.party, 128) && this.partySession != null)
         && (this.scope != EmoteSyncMessage.Scope.PARTY || !this.party.isEmpty())
         && text(this.emote, 64)
         && text(this.variant, 64)
         && this.state != null
         && this.elapsedMillis >= 0L
         && this.elapsedMillis <= 86400000L
         && this.stopAgeMillis >= 0L
         && this.stopAgeMillis <= 10000L
         && (this.state != EmoteSyncMessage.State.PLAY || this.stopAgeMillis == 0L)
         && this.sentAtMillis > 0L;
   }

   private static boolean text(String value, int maxLength) {
      return value != null
         && !value.isBlank()
         && value.length() <= maxLength
         && value.codePoints().noneMatch(var0x -> Character.isISOControl(var0x) || var0x == 167);
   }

   public String encode() {
      return GSON.toJson(this);
   }

   public boolean visibleTo(boolean partyOnly, boolean sameParty) {
      return sameParty || this.scope == EmoteSyncMessage.Scope.ALL && !partyOnly;
   }

   private static boolean safe(String value, int maxLength) {
      return value != null && value.length() <= maxLength && value.codePoints().noneMatch(var0x -> Character.isISOControl(var0x) || var0x == 167);
   }

   public static enum Scope {
      ALL,
      PARTY;
   }

   public static enum State {
      PLAY,
      STOP,
      CLEAR;
   }
}
