package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPartyLeavePacket extends IrcPacket {
   public IrcPartyLeavePacket() {
      super(new IrcPacketType("party_leave", IrcPacketDirection.SERVER));
   }

   @Override
   public void process() {
   }
}
