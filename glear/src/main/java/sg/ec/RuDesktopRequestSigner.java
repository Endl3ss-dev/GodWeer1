package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.InputStream;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;

public final class RuDesktopRequestSigner {
   private RuDesktopRequestSigner() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static byte[] method_36(byte[] var0) {
      try {
         PrivateKey var1 = Ь();
         if (var1 == null) {
            return null;
         } else {
            Signature var2 = Signature.getInstance("Ed25519");
            var2.initSign(var1);
            var2.update(var0);
            return var2.sign();
         }
      } catch (Exception var31) {
         System.out.println(var31.getMessage());
         return null;
      }
   }

   private static PrivateKey Ь() {
      try {
         PrivateKey var4;
         try (InputStream var0 = RuDesktopRequestSigner.class.getResourceAsStream("/certificate/private.key")) {
            if (var0 == null) {
               return null;
            }

            byte[] var1 = var0.readAllBytes();
            PKCS8EncodedKeySpec var2 = new PKCS8EncodedKeySpec(var1);
            KeyFactory var3 = KeyFactory.getInstance("Ed25519");
            var4 = var3.generatePrivate(var2);
         }

         return var4;
      } catch (Exception var71) {
         System.out.println(var71.getMessage());
         return null;
      }
   }
}
