package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPartyUpdatePacket extends IrcPacket {
   @Override
   public void process() {
      new IrcPartyUpdateHandler().handle(this);
   }

   public IrcPartyUpdatePacket() {
      super(new IrcPacketType("party_update", IrcPacketDirection.CLIENT));
   }
}
