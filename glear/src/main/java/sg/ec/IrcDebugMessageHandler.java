package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcDebugMessageHandler extends IrcPacketHandler<IrcDebugMessagePacket> {
   public void handle(IrcDebugMessagePacket packet) {
      String[] parts = packet.getType().getData().split(":");
      packet.notifyResponse(
         new String[]{
            parts[0],
            IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj()
               .method_34__qlmoHdirG78xlsAM_cmpk9n()
               .getMessages()
               .getTranslations()
               .getOrDefault(parts[1], parts[1])
         }
      );
   }
}
