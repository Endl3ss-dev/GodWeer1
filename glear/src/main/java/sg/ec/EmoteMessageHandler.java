package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.Consumer;
public final class EmoteMessageHandler extends CustomIrcPacket {
   private final EmoteSyncMessage.Scope scope;
   private final Consumer<EmoteSyncMessage> receiver;
   private static final String НьЫ = new String("dimasik_emote_v1");

   EmoteMessageHandler(String payload, EmoteSyncMessage.Scope scope, Consumer<EmoteSyncMessage> receiver) {
      super(new CustomIrcPacketType(НьЫ, scope == EmoteSyncMessage.Scope.PARTY ? CustomIrcAudience.PARTY_ONLY : CustomIrcAudience.ALL_USERS, payload));
      this.scope = scope;
      this.receiver = receiver;
   }

   EmoteSyncMessage.Scope getScope() {
      return this.scope;
   }

   @Override
   public void process() {
      EmoteSyncMessage var1 = EmoteSyncMessage.decode(this.getType().getData());
      if (var1 != null && var1.scope() == this.scope && this.receiver != null) {
         this.receiver.accept(var1);
      }
   }
}
