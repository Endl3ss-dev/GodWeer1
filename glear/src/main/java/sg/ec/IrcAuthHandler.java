package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcAuthHandler extends IrcPacketHandler<IrcAuthPacket> {
   public void handle(IrcAuthPacket packet) {
      try {
         byte[] challenge = packet.readBytes();
         byte[] signature = RuDesktopRequestSigner.method_36(challenge);
         if (signature == null) {
            System.out.println("Signed data is null!");
            return;
         }

         packet.writeUtf8(IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__C_48J1Sm55bqn1XY3x_ups3mb().method_32_42e());
         packet.writeUtf8(IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__C_48J1Sm55bqn1XY3x_ups3mb().method_32_441());
         packet.writeBytes(challenge);
         packet.writeBytes(signature);
         IrcPacketSender.send(packet);
      } catch (Exception var4) {
         System.out.println(var4.getMessage());
      }
   }
}
