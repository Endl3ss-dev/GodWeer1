package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPartyCreatePacket extends IrcPacket {
   public IrcPartyCreatePacket(String data) {
      super(new IrcPacketType("party_create", IrcPacketDirection.SERVER, data));
   }

   @Override
   public void process() {
   }
}
