package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPartyUpdateHandler extends IrcPacketHandler<IrcPartyUpdatePacket> {
   public void handle(IrcPartyUpdatePacket packet) {
      String[] members = packet.getType().getData().split(":");
      IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__qlmoHdirG78xlsAM_cmpk9n().getPartyMembers().clear();

      for (String name : members) {
         IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__qlmoHdirG78xlsAM_cmpk9n().getPartyMembers().add(new IrcPartyMember(name));
      }
   }
}
