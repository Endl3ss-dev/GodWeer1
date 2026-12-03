package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.IDN;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
public final class BotCaptchaProxyBridge implements AutoCloseable {
   private final BotProxySettings botProxySettings;
   private final ServerSocket З;
   private final Set<Socket> Э = ConcurrentHashMap.newKeySet();
   private volatile boolean Зя;
   private static final String Ешъ = new String("127.0.0.1");
   private static final String ЕшЛ = new String("Bot captcha proxy");
   private static final String ЕшO = new String("\r\n");
   private static final String ЕшТ = new String(" ");
   private static final String ЕшЧ = new String("Invalid request");
   private static final String Ешв = new String("CONNECT");
   private static final int Ешж = 65535;
   private static final String Ешщ = new String("Invalid destination");
   private static final String Еш7 = new String("HTTP/1.1 200 Connection Established\r\n\r\n");
   private static final String Ешl = new String("/");
   private static final String Ешо = new String("\r\n");
   private static final String ЕшЪ = new String("\r\n");
   private static final String Ешй = new String("Proxy-");
   private static final String ЕшЯ = new String("Connection:");
   private static final String ЕшЦ = new String("\r\n");
   private static final String Еш4 = new String("Connection: close\r\n\r\n");
   private static final int Ешя = 120000;
   private static final int Еш5 = 120000;
   private static final String Ешэ = new String("HTTP/1.1 502 Bad Gateway\r\nConnection: close\r\nContent-Length: 0\r\n\r\n");
   private static final String Еш2 = new String("Bridge closed");
   private static final String Еш6 = new String(":");
   private static final String Еш8 = new String("[");
   private static final String Ешю = new String("\r\n");
   private static final String Ешм = new String(" ");
   private static final String Ешь = new String("200");
   private static final String Еши = new String("Proxy CONNECT rejected");
   private static final String Еше = new String("SOCKS authentication rejected");
   private static final String ЕшМ = new String("SOCKS credentials too long");
   private static final String Ешч = new String("SOCKS authentication rejected");
   private static final String Ешп = new String(":");
   private static final String ЕшЫ = new String("SOCKS hostname too long");
   private static final String Еш诶 = new String("SOCKS connect rejected");
   private static final String ЕшБ = new String("Invalid SOCKS reply");
   private static final int Еш西 = 32768;
   private static final int ЕшК = 218762506;
   private static final String Еш弟 = new String("HTTP headers too large");

   private static byte[] method_38(InputStream var0, int var1) throws IOException {
      byte[] var2 = var0.readNBytes(var1);
      if (var2.length != var1) {
         throw new EOFException();
      } else {
         return var2;
      }
   }

   private void method_38(Socket var1, String var2, int var3) throws IOException {
      String var4 = (var2.contains(Еш6) && !var2.startsWith(Еш8) ? "[" + var2 + "]" : var2) + ":" + var3;
      String var5 = this.botProxySettings.username().isEmpty()
         ? ""
         : "Proxy-Authorization: Basic "
            + Base64.getEncoder().encodeToString((this.botProxySettings.username() + ":" + this.botProxySettings.password()).getBytes(StandardCharsets.UTF_8))
            + "\r\n";
      var1.getOutputStream().write(("CONNECT " + var4 + " HTTP/1.1\r\nHost: " + var4 + "\r\n" + var5 + "\r\n").getBytes(StandardCharsets.ISO_8859_1));
      String var6 = method_38(var1.getInputStream());
      String[] var7 = var6.substring(0, var6.indexOf(Ешю)).split(Ешм, 3);
      if (var7.length < 2 || !var7[1].equals(Ешь)) {
         throw new IOException(Еши);
      }
   }

   Socket method_38(String var1, int var2) throws IOException {
      Socket var3 = new Socket();
      this.Э.add(var3);

      try {
         if (this.Зя) {
            throw new IOException(Еш2);
         } else {
            var3.connect(new InetSocketAddress(this.botProxySettings.host(), this.botProxySettings.port()), 15000);
            var3.setSoTimeout(15000);
            if (this.botProxySettings.type() == BotProxySettings.Type.HTTP) {
               this.method_38(var3, var1, var2);
            } else {
               this.method_39(var3, var1, var2);
            }

            return var3;
         }
      } catch (RuntimeException | IOException var5) {
         this.Э.remove(var3);
         var3.close();
         throw var5;
      }
   }

   int д1() {
      return this.З.getLocalPort();
   }

   private static void method_38(Socket var0, Socket var1) {
      try {
         var0.getInputStream().transferTo(var1.getOutputStream());
         var1.shutdownOutput();
      } catch (IOException var3) {
      }
   }

   @Override
   public void close() {
      this.Зя = true;

      try {
         this.З.close();
      } catch (IOException var5) {
      }

      for (Socket var2 : this.Э) {
         try {
            var2.close();
         } catch (IOException var4) {
         }
      }

      this.Э.clear();
   }

   private void method_38(Socket var1) {
      Socket var2 = null;
      boolean var3 = false;

      try {
         var1.setSoTimeout(30000);
         String var4 = method_38(var1.getInputStream());
         String[] var5 = var4.substring(0, var4.indexOf(ЕшO)).split(ЕшТ, 3);
         if (var5.length != 3) {
            throw new IOException(ЕшЧ);
         }

         boolean var6 = var5[0].equals(Ешв);
         URI var7 = URI.create(var6 ? "https://" + var5[1] : var5[1]);
         String var8 = var7.getHost();
         int var9 = var7.getPort() >= 0 ? var7.getPort() : (var6 ? 443 : 80);
         if (var8 == null || var7.getUserInfo() != null || var9 < 1 || var9 > 65535) {
            throw new IOException(Ешщ);
         }

         var2 = this.method_38(var8, var9);
         if (var6) {
            var1.getOutputStream().write(Еш7.getBytes(StandardCharsets.US_ASCII));
         } else {
            String var10 = var7.getRawPath();
            if (var10 == null || var10.isEmpty()) {
               var10 = Ешl;
            }

            if (var7.getRawQuery() != null) {
               var10 = var10 + "?" + var7.getRawQuery();
            }

            StringBuilder var11 = new StringBuilder(var5[0] + " " + var10 + " " + var5[2] + "\r\n");

            for (String var15 : var4.substring(var4.indexOf(Ешо) + 2).split(ЕшЪ)) {
               if (!var15.isEmpty() && !var15.regionMatches(true, 0, Ешй, 0, 6) && !var15.regionMatches(true, 0, ЕшЯ, 0, 11)) {
                  var11.append(var15).append(ЕшЦ);
               }
            }

            var11.append(Еш4);
            var2.getOutputStream().write(var11.toString().getBytes(StandardCharsets.ISO_8859_1));
         }

         var3 = true;
         var1.setSoTimeout(120000);
         var2.setSoTimeout(120000);
         Socket finalVar2 = var2;
         Thread var33 = Thread.ofVirtual().start(() -> method_38(var1, finalVar2));
         method_38(var2, var1);
         var33.interrupt();
      } catch (Exception var301) {
         if (!var3 && !var1.isClosed()) {
            try {
               var1.getOutputStream().write(Ешэ.getBytes(StandardCharsets.US_ASCII));
            } catch (IOException var29) {
            }
         }
      } finally {
         this.Э.remove(var1);

         try {
            var1.close();
         } catch (IOException var28) {
         }

         if (var2 != null) {
            this.Э.remove(var2);

            try {
               var2.close();
            } catch (IOException var27) {
            }
         }
      }
   }

   static String method_38(InputStream var0) throws IOException {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      int var2 = 0;

      while (var1.size() < 32768) {
         int var3 = var0.read();
         if (var3 < 0) {
            throw new EOFException();
         }

         var1.write(var3);
         var2 = var2 << 8 | var3;
         if (var2 == 218762506) {
            return var1.toString(StandardCharsets.ISO_8859_1);
         }
      }

      throw new IOException(Еш弟);
   }

   BotCaptchaProxyBridge(BotProxySettings botProxySettings, int var2) throws IOException {
      this.botProxySettings = botProxySettings;
      this.З = new ServerSocket();

      try {
         this.З.bind(new InetSocketAddress(Ешъ, var2));
      } catch (IOException var4) {
         this.З.close();
         throw var4;
      }

      Thread.ofVirtual().name(ЕшЛ).start(() -> {
         while (!this.Зя) {
            try {
               Socket var1x = this.З.accept();
               this.Э.add(var1x);
               if (this.Зя) {
                  var1x.close();
                  this.Э.remove(var1x);
                  break;
               }

               Thread.ofVirtual().start(() -> this.method_38(var1x));
            } catch (IOException var2x) {
               break;
            }
         }
      });
   }

   private void method_39(Socket var1, String var2, int var3) throws IOException {
      InputStream var4 = var1.getInputStream();
      OutputStream var5 = var1.getOutputStream();
      boolean var6 = !this.botProxySettings.username().isEmpty();
      var5.write(new byte[]{5, 1, (byte)(var6 ? 2 : 0)});
      byte[] var7 = method_38(var4, 2);
      if (var7[0] == 5 && var7[1] == (var6 ? 2 : 0)) {
         if (var6) {
            byte[] var8 = this.botProxySettings.username().getBytes(StandardCharsets.UTF_8);
            byte[] var9 = this.botProxySettings.password().getBytes(StandardCharsets.UTF_8);
            if (var8.length > 255 || var9.length > 255) {
               throw new IOException(ЕшМ);
            }

            var5.write(1);
            var5.write(var8.length);
            var5.write(var8);
            var5.write(var9.length);
            var5.write(var9);
            byte[] var10 = method_38(var4, 2);
            if (var10[0] != 1 || var10[1] != 0) {
               throw new IOException(Ешч);
            }
         }

         if (var2.contains(Ешп)) {
            byte[] var11 = InetAddress.getByName(var2).getAddress();
            var5.write(new byte[]{5, 1, 0, (byte)(var11.length == 16 ? 4 : 1)});
            var5.write(var11);
         } else {
            byte[] var12 = IDN.toASCII(var2).getBytes(StandardCharsets.US_ASCII);
            if (var12.length > 255) {
               throw new IOException(ЕшЫ);
            }

            var5.write(new byte[]{5, 1, 0, 3, (byte)var12.length});
            var5.write(var12);
         }

         var5.write(var3 >> 8);
         var5.write(var3 & 0xFF);
         byte[] var13 = method_38(var4, 4);
         if (var13[0] == 5 && var13[1] == 0) {
            int var14 = switch (var13[3]) {
               case 1 -> 4;
               default -> throw new IOException(ЕшБ);
               case 3 -> method_38(var4, 1)[0] & 255;
               case 4 -> 16;
            };
            method_38(var4, var14 + 2);
         } else {
            throw new IOException(Еш诶);
         }
      } else {
         throw new IOException(Еше);
      }
   }

   BotCaptchaProxyBridge(BotProxySettings var1) throws IOException {
      this(var1, 0);
   }
}
