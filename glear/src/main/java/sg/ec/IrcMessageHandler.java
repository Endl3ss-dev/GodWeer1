package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcMessageHandler extends IrcPacketHandler<IrcMessagePacket> {
   public void handle(IrcMessagePacket packet) {
      String sender = packet.readUtf8();
      String message = packet.readUtf8();
      packet.notifyResponse(new String[]{sender, message, packet.getType().getData()});
   }
}
