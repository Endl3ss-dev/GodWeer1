package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcAuthPacket extends IrcPacket {
   public IrcAuthPacket(String data) {
      super(new IrcPacketType("auth", IrcPacketDirection.BOTH, data));
   }

   @Override
   public void process() {
      new IrcAuthHandler().handle(this);
   }
}
