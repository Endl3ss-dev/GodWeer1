package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import javax.crypto.spec.SecretKeySpec;

public class IrcEncryptionHandler extends IrcPacketHandler<IrcEncryptionPacket> {
   public void handle(IrcEncryptionPacket packet) {
      String algorithm = packet.readUtf8();
      byte[] keyBytes = packet.readBytes();
      SecretKeySpec key = new SecretKeySpec(keyBytes, algorithm);
      IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj()
         .method_34__C_48J1Sm55bqn1XY3x_ups3mb()
         .getPipeline()
         .addBefore("inbound", "decrypt", new IrcGcmDecoder(key));
      IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj()
         .method_34__C_48J1Sm55bqn1XY3x_ups3mb()
         .getPipeline()
         .addBefore("outbound", "encrypt", new IrcGcmEncoder(key));
      System.out.println("Encryption enabled!");
   }
}
