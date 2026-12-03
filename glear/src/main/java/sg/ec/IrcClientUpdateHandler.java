package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcClientUpdateHandler extends IrcPacketHandler<IrcClientUpdatePacket> {
   public void handle(IrcClientUpdatePacket packet) {
      String[] clients = packet.getType().getData().split(":");
      IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__qlmoHdirG78xlsAM_cmpk9n().getClients().clear();

      for (String name : clients) {
         IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__qlmoHdirG78xlsAM_cmpk9n().getClients().add(new IrcClientEntry(name));
      }
   }
}
