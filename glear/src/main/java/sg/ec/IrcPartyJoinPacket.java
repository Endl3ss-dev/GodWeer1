package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPartyJoinPacket extends IrcPacket {
   @Override
   public void process() {
   }

   public IrcPartyJoinPacket(String data) {
      super(new IrcPacketType("party_join", IrcPacketDirection.SERVER, data));
   }
}
