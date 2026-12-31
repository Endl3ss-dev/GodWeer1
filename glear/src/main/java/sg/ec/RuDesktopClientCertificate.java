package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.Signature;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HexFormat;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.security.auth.x500.X500Principal;
public final class RuDesktopClientCertificate {
   private final KeyPair field_417__KeyPair_1gynqyf;
   final byte[] а;
   private final X500Principal field_417__X500Principal_1szfbrk;
   private static final String х8У = new String("RSA");
   private static final String х8б = new String("SHA256withRSA");
   private static final String х8С = new String("300d06092a864886f70d01010b0500");
   private static final String х8д = new String("X.509");
   private static final String х8И = new String("Issued certificate does not match requested identity");
   private static final String х89 = new String("PKCS12");
   private static final String х8к = new String("rudesktop");
   private static final String х83 = new String("TLS");

   RuDesktopClientCertificate(String var1) throws Exception {
      KeyPairGenerator var2 = KeyPairGenerator.getInstance(х8У);
      var2.initialize(2048);
      this.field_417__KeyPair_1gynqyf = var2.generateKeyPair();
      this.field_417__X500Principal_1szfbrk = new X500Principal("CN=" + var1);
      byte[] sx = Х(
         48, Х(2, new byte[]{0}), this.field_417__X500Principal_1szfbrk.getEncoded(), this.field_417__KeyPair_1gynqyf.getPublic().getEncoded(), Х(160)
      );
      Signature sxx = Signature.getInstance(х8б);
      sxx.initSign(this.field_417__KeyPair_1gynqyf.getPrivate());
      sxx.update(sx);
      this.а = Х(48, sx, HexFormat.of().parseHex(х8С), Х(3, new byte[]{0}, sxx.sign()));
   }

   SSLContext Х(byte[] var1) throws Exception {
      X509Certificate var2 = (X509Certificate)CertificateFactory.getInstance(х8д).generateCertificate(new ByteArrayInputStream(var1));
      var2.checkValidity();
      if (var2.getSubjectX500Principal().equals(this.field_417__X500Principal_1szfbrk)
         && Arrays.equals(var2.getPublicKey().getEncoded(), this.field_417__KeyPair_1gynqyf.getPublic().getEncoded())) {
         KeyStore var3 = KeyStore.getInstance(х89);
         var3.load(null, null);
         var3.setKeyEntry(х8к, this.field_417__KeyPair_1gynqyf.getPrivate(), new char[0], new Certificate[]{var2});
         KeyManagerFactory var4 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
         var4.init(var3, new char[0]);
         SSLContext var5 = SSLContext.getInstance(х83);
         var5.init(var4.getKeyManagers(), null, null);
         return var5;
      } else {
         throw new CertificateException(х8И);
      }
   }

   private static byte[] Х(int var0, byte[]... var1) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      for (byte[] var6 : var1) {
         var2.writeBytes(var6);
      }

      ByteArrayOutputStream var7 = new ByteArrayOutputStream();
      var7.write(var0);
      int var8 = var2.size();
      if (var8 < 128) {
         var7.write(var8);
      } else {
         int var9 = (32 - Integer.numberOfLeadingZeros(var8) + 7) / 8;
         var7.write(128 | var9);

         for (int var10 = var9 - 1; var10 >= 0; var10--) {
            var7.write(var8 >>> 8 * var10);
         }
      }

      var7.writeBytes(var2.toByteArray());
      return var7.toByteArray();
   }
}
