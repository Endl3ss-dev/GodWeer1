package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.Closeable;
import java.io.IOException;
import java.net.BindException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.function.Consumer;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;

public final class RuDesktopClient implements AutoCloseable {
   public static final String ф9 = "1.rz.rudesktop.ru:443";
   private static final String фк = null;
   private final Consumer<RustDeskClient.ConnectionSnapshot> г;
   private volatile RustDeskConnectionError field_417__Dj1J43SflQnZ8Rcf_7vqohh = RustDeskConnectionError.NONE;
   private volatile String ф3 = RustDeskConnectionError.CUSTOM.Нв();
   private boolean 必П;
   private RuDesktopClient.SessionState field_417__C_7jLEJKyPoLOeg2JD_r95ZxGKHbIFAbeF7_1qtv6tc;
   private static final String ач8 = new String("Dimasik-RuDesktop");
   private static final String ачю = new String("Registration");
   private static final long ачм = 1000L;
   private static final String ачь = new String("1.rz.rudesktop.ru:443");
   private static final String ачи = new String("1.rz.rudesktop.ru");
   private static final long аче = 60000000000L;
   private static final long ачМ = 90000000000L;
   private static final String ачч = new String("RuDesktop registration timeout");
   private static final long ачп = 2L;
   private static final long ачЫ = 3L;
   private static final String ач诶 = new String("Too many RuDesktop ID conflicts");
   private static final String ачБ = new String("[A-Za-z0-9_-]{1,64}");
   private static final String ач西 = new String("Invalid required ID");
   private static final String ачК = new String("Registered with client certificate");
   private static final String ач弟 = new String("Unrequested client certificate");
   private static final String ачО = new String("3.0.1563");
   private static final String ачВ = new String("Dimasik-RuDesktop-direct");
   private static final String ачЬ = new String("3.0.1563");
   private static final String ачУ = new String("Dimasik-RuDesktop-session");
   private static final String ачб = new String("3.0.1563");
   private static final String ачС = new String("Waiting");
   private static final String ачд = new String("3.0.1563");
   private static final String ачИ = new String("Bypass");
   private static final String ач9 = new String("Bypass");
   private static final String ачк = new String("Windows");
   private static final int ач3 = 100000000;
   private static final int ач衣 = 900000000;
   private static final String ачХ = new String(".*(vpn|tun|tap|wireguard|radmin|virtual|hyper-v|vmware|zerotier|tailscale).*");
   private static final String ач1 = new String("No active physical IPv4 adapter; choose the system network mode");

   public void с(RustDeskConnectionError var1) {
      this.field_417__Dj1J43SflQnZ8Rcf_7vqohh = Objects.requireNonNull(var1);
   }

   private static String пг() {
      return Integer.toString(100000000 + new SecureRandom().nextInt(900000000));
   }

   public synchronized void method_30_445() {
      if (this.field_417__C_7jLEJKyPoLOeg2JD_r95ZxGKHbIFAbeF7_1qtv6tc == null) {
         RuDesktopClient.SessionState var1 = new RuDesktopClient.SessionState(this.必П);
         this.field_417__C_7jLEJKyPoLOeg2JD_r95ZxGKHbIFAbeF7_1qtv6tc = var1;
         var1.а = Thread.ofPlatform().daemon().name(ач8).unstarted(() -> this.с(var1));
         var1.а.start();
      }
   }

   private void с(RuDesktopClient.SessionState var1, long var2, String var4, String var5, String var6, String var7) {
      try {
         InetSocketAddress var8 = RustDeskClient.у(var5, 443);
         Socket var9 = var1.Щ(var5, var2);

         try (WebSocketMessageTransport var10 = WebSocketMessageTransport.upgradeTls(
               var9, var8.getHostString(), var8.getPort(), var1.field_417__SSLContext_y99pzl
            )) {
            var10.send(RuDesktopWireCodec.Я(10, new RuDesktopWireCodec.ProtoWriter().弟(2, var4).method_42d__byteArray1()));
            this.с(var1, var2, var10, var6, var7);
         } finally {
            var1.Ъ(var9);
         }
      } catch (Exception var281) {
         if (!var1.ПВ && var1.х2 == var2) {
            this.с(var1, RustDeskClient.ConnectionState.SESSION_ERROR, var6, var7, "Transport: " + var281.getMessage());
         }
      } finally {
         var1.field_417__Semaphore_bhkzkc.release();
         var1.Ег.remove(var4);
         this.method_441__void(var1, var2);
      }
   }

   private void с(RuDesktopClient.SessionState var1) {
      try {
         this.с(var1, RustDeskClient.ConnectionState.STARTING, "", "", ачю);
         var1.field_417__SSLContext_y99pzl = SSLContext.getDefault();
         var1.field_417__InetAddress_1gt9hdt = var1.ПО ? method_441__InetAddress_1gt9hdt() : null;
         int var2 = 2;

         while (!var1.ПВ) {
            try {
               this.衣(var1);
               var2 = 2;
            } catch (Exception var19) {
               if (var1.ПВ) {
                  break;
               }

               var1.ПЬ = false;
               this.с(var1, RustDeskClient.ConnectionState.DISCONNECTED, "", "", var19.toString());
               var1.method_41b_33__void();
               Thread.sleep((long)var2 * 1000L);
               var2 = Math.min(30, var2 * 2);
            }
         }
      } catch (InterruptedException var20) {
         Thread.currentThread().interrupt();
      } catch (Exception var211) {
         this.с(var1, RustDeskClient.ConnectionState.ERROR, "", "", var211.toString());
      } finally {
         var1.method_41b_41f__void();
         synchronized (this) {
            if (this.field_417__C_7jLEJKyPoLOeg2JD_r95ZxGKHbIFAbeF7_1qtv6tc == var1) {
               this.field_417__C_7jLEJKyPoLOeg2JD_r95ZxGKHbIFAbeF7_1qtv6tc = null;
            }
         }
      }
   }

   private void method_441__void(RuDesktopClient.SessionState var1, long var2) {
      if (var1.ПЬ && var1.х2 == var2 && var1.field_417__Semaphore_bhkzkc.availablePermits() == 4) {
         this.с(var1, RustDeskClient.ConnectionState.ONLINE, "", "", ачС);
      }
   }

   public void су(String var1) {
      this.ф3 = RuDesktopWireCodec.Х(var1);
   }

   public RuDesktopClient(Consumer<RustDeskClient.ConnectionSnapshot> var1) {
      this.г = Objects.requireNonNull(var1);
   }

   private static void с(BinaryMessageTransport var0, RuDesktopClient.SessionState var1) throws IOException {
      var0.send(
         RuDesktopWireCodec.Я(
            1, new RuDesktopWireCodec.ProtoWriter().弟(1, var1.лХ).弟(2, var1.л1).弟(3, ачд).弟(4, ачИ).弟(5, ач9).弟(6, ачк).method_42d__byteArray1()
         )
      );
   }

   private void с(RuDesktopClient.SessionState var1, long var2, BinaryMessageTransport var4, String var5, String var6) throws IOException {
      RustDeskClient.у(
         var4,
         var1.лХ,
         () -> this.field_417__Dj1J43SflQnZ8Rcf_7vqohh,
         () -> this.ф3,
         () -> var1.ПВ || var1.х2 != var2,
         (var6xx, var7) -> {
            RuDesktopDirectConnection var8 = var1.Нт.remove(var5 + "|" + var6);
            if (var8 != null) {
               var8.close();
            }

            if (var1.х2 == var2) {
               this.с(
                  var1,
                  var6xx == RustDeskConnectionError.NONE
                     ? RustDeskClient.ConnectionState.APPROVED
                     : (var6xx == RustDeskConnectionError.FREEZE ? RustDeskClient.ConnectionState.CONNECTING : RustDeskClient.ConnectionState.SESSION_ERROR),
                  var5.isBlank() ? var7 : var5,
                  var6,
                  var6xx.Нэ()
               );
            }
         },
         ачб
      );
   }

   private void с(RuDesktopClient.SessionState var1, long var2, RuDesktopDirectConnection var4, String var5, String var6, String var7) {
      try {
         RuDesktopDirectConnection var36 = var4;

         try {
            InetSocketAddress var9 = var7.isBlank() ? null : RustDeskClient.у(var7, 0);
            InetSocketAddress var10 = var6.isBlank() ? null : RustDeskClient.у(var6, 0);
            Socket var11 = var4.и(var9, var10, 10000);

            try {
               Socket var12 = var11;

               try {
                  var1.Щ(var11, var2);
                  this.с(var1, var2, new SecretBoxMessageTransport(var11), var5, var6);
               } catch (Throwable var33) {
                  if (var11 != null) {
                     try {
                        var12.close();
                     } catch (Throwable var32) {
                        var33.addSuppressed(var32);
                     }
                  }

                  throw var33;
               }

               if (var11 != null) {
                  var11.close();
               }
            } finally {
               var1.Ъ(var11);
            }
         } catch (Throwable var35) {
            if (var4 != null) {
               try {
                  var36.close();
               } catch (Throwable var31) {
                  var35.addSuppressed(var31);
               }
            }

            throw var35;
         }

         if (var4 != null) {
            var4.close();
         }
      } catch (Exception var361) {
         if (!var1.ПВ && var1.х2 == var2 && var1.Нт.get(var5 + "|" + var6) == var4) {
            this.с(var1, RustDeskClient.ConnectionState.SESSION_ERROR, var5, var6, "Transport: Direct TLS: " + var361.getMessage());
         }
      } finally {
         var1.Нт.remove(var5 + "|" + var6, var4);
         var1.Ъ(var4);
         var1.field_417__Semaphore_bhkzkc.release();
         this.method_441__void(var1, var2);
      }
   }

   private synchronized void с(RuDesktopClient.SessionState var1, RustDeskClient.ConnectionState var2, String var3, String var4, String var5) {
      if (this.field_417__C_7jLEJKyPoLOeg2JD_r95ZxGKHbIFAbeF7_1qtv6tc == var1 && !var1.ПВ) {
         this.г.accept(new RustDeskClient.ConnectionSnapshot(var2, var1.ПЬ ? var1.лХ : "", var3, var4, var5));
      }
   }

   private void 衣(RuDesktopClient.SessionState var1) throws Exception {
      long var2 = var1.х2;
      Socket var4 = var1.Щ(ачь, var2);

      try (WebSocketMessageTransport var5 = WebSocketMessageTransport.upgradeTls(var4, ачи, 443, var1.field_417__SSLContext_y99pzl)) {
         с(var5, var1);
         long var6 = System.nanoTime();
         long var8 = var6;
         boolean var10 = false;

         while (!var1.ПВ) {
            if (System.nanoTime() - var6 >= 60000000000L) {
               с(var5, var1);
               var6 = System.nanoTime();
            }

            if (System.nanoTime() - var8 >= 90000000000L) {
               throw new IOException(ачч);
            }

            byte[] var11 = var5.receive(500);
            if (var11 != null && var11.length != 0) {
               RuDesktopWireCodec.ProtoMessage var12 = new RuDesktopWireCodec.ProtoMessage(var11);
               if (var12.method_31(2)) {
                  var8 = System.nanoTime();
                  RuDesktopWireCodec.ProtoMessage var39 = var12.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(2);
                  long var41 = var39.method_434__long(3);
                  if (var41 == 2L || var41 == 3L) {
                     if (++var1.рв > 5) {
                        throw new IOException(ач诶);
                     }

                     String var44 = var39.л(5);
                     if (!var44.isBlank() && !var44.matches(ачБ)) {
                        throw new IOException(ач西);
                     }

                     var1.лХ = var44.isBlank() ? пг() : var44;
                     var1.field_417__C_0w1LJsyz1UFAU1TE_ib2zym = null;
                     var1.ПУ = false;
                     var1.field_417__SSLContext_y99pzl = SSLContext.getDefault();
                     return;
                  }

                  if (var41 != 0L) {
                     throw new IOException("RuDesktop registration refused, code " + var41);
                  }

                  if (var39.method_434__long(1) == 0L && var1.ПУ) {
                     if (!var1.ПЬ) {
                        var1.ПЬ = true;
                        this.с(var1, RustDeskClient.ConnectionState.ONLINE, "", "", ачК);
                     }
                  } else if (!var10) {
                     var1.field_417__C_0w1LJsyz1UFAU1TE_ib2zym = new RuDesktopClientCertificate(var1.лХ);
                     var5.send(
                        RuDesktopWireCodec.Я(
                           8,
                           new RuDesktopWireCodec.ProtoWriter()
                              .弟(1, var1.лХ)
                              .弟(2, var1.л1)
                              .弟(3, var1.field_417__C_0w1LJsyz1UFAU1TE_ib2zym.а)
                              .method_42d__byteArray1()
                        )
                     );
                     var10 = true;
                  }
               } else {
                  if (var12.method_31(9)) {
                     if (!var10) {
                        throw new IOException(ач弟);
                     }

                     var1.field_417__SSLContext_y99pzl = var1.field_417__C_0w1LJsyz1UFAU1TE_ib2zym
                        .Х(var12.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(9).ч(1));
                     var1.ПУ = true;
                     return;
                  }

                  if (var1.ПЬ && var12.method_31(4)) {
                     RuDesktopWireCodec.ProtoMessage var38 = var12.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(4);
                     if (var1.field_417__Semaphore_bhkzkc.tryAcquire()) {
                        InetSocketAddress var40 = (InetSocketAddress)var4.getLocalSocketAddress();
                        RuDesktopDirectConnection var42 = null;

                        try {
                           SSLContext var43 = var1.field_417__SSLContext_y99pzl;
                           RuDesktopDirectConnection.SocketConnector var45 = var1x -> {
                              SSLSocket var2x = (SSLSocket)var43.getSocketFactory()
                                 .createSocket(var1x, var1x.getInetAddress().getHostAddress(), var1x.getPort(), true);

                              try {
                                 var2x.setUseClientMode(false);
                                 var2x.setSoTimeout(3000);
                                 var2x.startHandshake();
                                 return var2x;
                              } catch (IOException var4x) {
                                 var2x.close();
                                 throw var4x;
                              }
                           };

                           try {
                              var42 = new RuDesktopDirectConnection(var40, var45);
                           } catch (BindException var33) {
                              var42 = new RuDesktopDirectConnection(new InetSocketAddress(var40.getAddress(), 0), var45);
                           }

                           var1.Щ(var42, var2);
                           InetSocketAddress var18 = var42.method_438__InetSocketAddress_1b1wuq6();
                           String var19 = (
                                 var18.getAddress() instanceof Inet6Address
                                    ? "[" + var18.getAddress().getHostAddress() + "]"
                                    : var18.getAddress().getHostAddress()
                              )
                              + ":"
                              + var18.getPort();
                           var5.send(
                              RuDesktopWireCodec.Я(
                                 5, new RuDesktopWireCodec.ProtoWriter().弟(1, var38.л(3)).弟(2, var19).弟(3, var38.л(1)).弟(4, ачО).method_42d__byteArray1()
                              )
                           );
                           var5.close();
                           var1.Ъ(var4);
                           RuDesktopDirectConnection var20 = var42;
                           String var21 = var38.л(4);
                           String var22 = var38.л(1);
                           String var23 = var38.л(2);
                           RuDesktopDirectConnection var24 = var1.Нт.put(var21 + "|" + var22, var20);
                           if (var24 != null) {
                              var24.close();
                           }

                           Thread.ofPlatform().daemon().name(ачВ).start(() -> this.с(var1, var2, var20, var21, var22, var23));
                           return;
                        } catch (Exception var35) {
                           if (var42 != null) {
                              var1.Ъ(var42);
                           }

                           var1.field_417__Semaphore_bhkzkc.release();
                           throw var35;
                        }
                     }
                  } else if (var1.ПЬ && var12.method_31(10)) {
                     RuDesktopWireCodec.ProtoMessage var13 = var12.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(10);
                     String var14 = var13.л(2);
                     String var15 = var13.л(4);
                     String var16 = var13.л(6);
                     String var17 = var13.л(3);
                     if (!var14.isBlank() && var14.length() <= 128 && var1.Ег.add(var14)) {
                        if (!var1.field_417__Semaphore_bhkzkc.tryAcquire()) {
                           var1.Ег.remove(var14);
                        } else {
                           try {
                              var5.send(
                                 RuDesktopWireCodec.Я(
                                    11,
                                    new RuDesktopWireCodec.ProtoWriter().弟(1, var17).弟(2, var14).弟(3, var15).弟(4, var1.лХ).弟(9, ачЬ).method_42d__byteArray1()
                                 )
                              );
                           } catch (IOException var341) {
                              var1.Ег.remove(var14);
                              var1.field_417__Semaphore_bhkzkc.release();
                              throw var341;
                           }

                           Thread.ofPlatform().daemon().name(ачУ).start(() -> this.с(var1, var2, var14, var15, var16, var17));
                        }
                     }
                  }
               }
            }
         }
      } finally {
         var1.Ъ(var4);
      }
   }

   public synchronized void 西4(boolean var1) {
      this.必П = var1;
   }

   @Override
   public synchronized void close() {
      RuDesktopClient.SessionState var1 = this.field_417__C_7jLEJKyPoLOeg2JD_r95ZxGKHbIFAbeF7_1qtv6tc;
      this.field_417__C_7jLEJKyPoLOeg2JD_r95ZxGKHbIFAbeF7_1qtv6tc = null;
      if (var1 != null) {
         var1.method_41b_41f__void();
      }
   }

   static InetAddress method_441__InetAddress_1gt9hdt() throws IOException {
      Enumeration var0 = NetworkInterface.getNetworkInterfaces();

      while (var0.hasMoreElements()) {
         NetworkInterface var1 = (NetworkInterface)var0.nextElement();
         String var2 = (var1.getName() + " " + var1.getDisplayName()).toLowerCase(Locale.ROOT);
         if (var1.isUp() && !var1.isLoopback() && !var1.isVirtual() && !var1.isPointToPoint() && !var2.matches(ачХ)) {
            Enumeration var3 = var1.getInetAddresses();

            while (var3.hasMoreElements()) {
               InetAddress var4 = (InetAddress)var3.nextElement();
               if (var4 instanceof Inet4Address && !var4.isLoopbackAddress() && !var4.isLinkLocalAddress()) {
                  return var4;
               }
            }
         }
      }

      throw new IOException(ач1);
   }

   private static final class SessionState {
      final boolean ПО;
      InetAddress field_417__InetAddress_1gt9hdt;
      volatile boolean ПВ;
      volatile boolean ПЬ;
      volatile long х2;
      String лХ = RuDesktopClient.пг();
      final String л1 = UUID.randomUUID().toString();
      SSLContext field_417__SSLContext_y99pzl;
      RuDesktopClientCertificate field_417__C_0w1LJsyz1UFAU1TE_ib2zym;
      boolean ПУ;
      int рв;
      Thread а;
      final Set<Closeable> ЕА = new HashSet<>();
      final Set<String> Ег = ConcurrentHashMap.newKeySet();
      final Map<String, RuDesktopDirectConnection> Нт = new ConcurrentHashMap<>();
      final Semaphore field_417__Semaphore_bhkzkc = new Semaphore(4);
      private static final String ЩМ0 = new String("Stopped");
      private static final String ЩМу = new String("Stopped");

      synchronized void Ъ(Closeable var1) {
         this.ЕА.remove(var1);

         try {
            var1.close();
         } catch (IOException var3) {
         }
      }

      SessionState(boolean var1) {
         this.ПО = var1;
      }

      synchronized void Щ(Closeable var1, long var2) throws IOException {
         if (!this.ПВ && this.х2 == var2) {
            this.ЕА.add(var1);
         } else {
            var1.close();
            throw new IOException(ЩМу);
         }
      }

      synchronized void method_41b_33__void() {
         this.х2++;
         this.ПЬ = false;

         for (Closeable var2 : this.ЕА) {
            try {
               var2.close();
            } catch (IOException var4) {
            }
         }

         this.ЕА.clear();
         this.Нт.clear();
      }

      Socket Щ(String var1, long var2) throws IOException {
         Socket var4 = new Socket();
         synchronized (this) {
            if (this.ПВ || this.х2 != var2) {
               var4.close();
               throw new IOException(ЩМ0);
            }

            var4.setReuseAddress(true);
            this.ЕА.add(var4);
         }

         try {
            if (this.field_417__InetAddress_1gt9hdt != null) {
               var4.bind(new InetSocketAddress(this.field_417__InetAddress_1gt9hdt, 0));
            }

            var4.connect(RustDeskClient.у(var1, 443), 8000);
            return var4;
         } catch (IOException var7) {
            this.Ъ(var4);
            throw var7;
         }
      }

      synchronized void method_41b_41f__void() {
         this.ПВ = true;
         this.method_41b_33__void();
         if (this.а != null) {
            this.а.interrupt();
         }
      }
   }
}
