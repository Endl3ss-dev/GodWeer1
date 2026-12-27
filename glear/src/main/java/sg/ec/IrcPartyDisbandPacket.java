package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPartyDisbandPacket extends IrcPacket {
   public IrcPartyDisbandPacket() {
      super(new IrcPacketType("party_disband", IrcPacketDirection.SERVER));
   }

   @Override
   public void process() {
   }
}
