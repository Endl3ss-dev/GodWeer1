package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public abstract class CustomIrcPacket {
   private final CustomIrcPacketType type;

   public CustomIrcPacketType getType() {
      return this.type;
   }

   public CustomIrcPacket(CustomIrcPacketType type) {
      this.type = new CustomIrcPacketType("custom_" + type.getName(), type.getAudience(), type.getData());
   }

   public abstract void process();
}
