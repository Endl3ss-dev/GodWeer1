package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
public final class EmoteSessionCache {
   static final long VISIBLE_DURATION_NANOS = 3500000000L;
   private final Map<UUID, EmoteSessionCache.Received> players = new HashMap<>();
   private final Map<UUID, Long> blockedSessions = new HashMap<>();
   private static final long BLOCKED_SESSION_DURATION_NANOS = 30000000000L;
   private static final long MESSAGE_VISIBILITY_NANOS = 3500000000L;
   private static final long RETAIN_DURATION_NANOS = 30000000000L;

   void prune(long nowNanos) {
      this.players.values().removeIf(var2 -> nowNanos - var2.received >= 30000000000L);
      this.blockedSessions.values().removeIf(var2 -> nowNanos >= var2);
   }

   void clear() {
      this.players.clear();
      this.blockedSessions.clear();
   }

   boolean accept(UUID playerId, EmoteSyncMessage message, long nowNanos) {
      if (message.valid() && !this.blockedSessions.containsKey(message.session())) {
         EmoteSessionCache.Received previous = this.players.get(playerId);
         if (previous != null) {
            if (previous.message.session().equals(message.session())) {
               if (message.sequence() <= previous.message.sequence()) {
                  return false;
               }
            } else {
               if (this.blockedSessions.size() >= 512) {
                  return false;
               }

               this.blockedSessions.put(previous.message.session(), nowNanos + 30000000000L);
            }
         } else if (this.players.size() >= 256) {
            return false;
         }

         this.players.put(playerId, new EmoteSessionCache.Received(message, nowNanos));
         return true;
      } else {
         return false;
      }
   }

   EmoteSyncMessage getVisible(UUID playerId, long nowNanos) {
      EmoteSessionCache.Received received = this.players.get(playerId);
      return received != null && nowNanos - received.received < 3500000000L && received.message.state() != EmoteSyncMessage.State.CLEAR
         ? received.message
         : null;
   }

   private static record Received(EmoteSyncMessage message, long received) {
   }
}
