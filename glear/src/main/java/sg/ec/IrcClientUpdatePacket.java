package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcClientUpdatePacket extends IrcPacket {
   @Override
   public void process() {
      new IrcClientUpdateHandler().handle(this);
   }

   public IrcClientUpdatePacket() {
      super(new IrcPacketType("client_update", IrcPacketDirection.CLIENT));
   }
}
