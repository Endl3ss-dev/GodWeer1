package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPingHandler extends IrcPacketHandler<IrcPingPacket> {
   public void handle(IrcPingPacket packet) {
      IrcPacketSender.send(packet);
   }
}
