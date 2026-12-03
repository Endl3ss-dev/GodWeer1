package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPingPacket extends IrcPacket {
   public IrcPingPacket() {
      super(new IrcPacketType("ping", IrcPacketDirection.BOTH));
   }

   @Override
   public void process() {
      new IrcPingHandler().handle(this);
   }
}
