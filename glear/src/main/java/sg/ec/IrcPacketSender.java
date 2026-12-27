package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class IrcPacketSender {
   private IrcPacketSender() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static void send(Object packet) {
      if (!(packet instanceof IrcPacket) && !(packet instanceof CustomIrcPacket)) {
         System.out.println("Cannot send not packet!");
      } else {
         IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__C_48J1Sm55bqn1XY3x_ups3mb().getChannel().writeAndFlush(packet);
      }
   }
}
