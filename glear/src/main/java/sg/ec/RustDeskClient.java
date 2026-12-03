package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.iwebpp.crypto.TweetNaclFast.Box;
import com.iwebpp.crypto.TweetNaclFast.Signature;
import com.iwebpp.crypto.TweetNaclFast.Box.KeyPair;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class RustDeskClient implements AutoCloseable {
   public static final String лг = "rs-ny.rustdesk.com:21116";
   public static final String лЖ = null;
   private static final String аь6 = new String("rs-ny.rustdesk.com:21116");
   private final Consumer<RustDeskClient.ConnectionSnapshot> Ж;
   private final String лЭ;
   private final String лЙ;
   private volatile RustDeskConnectionError Н = RustDeskConnectionError.NONE;
   private volatile String лФ = RustDeskConnectionError.CUSTOM.Нв();
   private RustDeskClient.SessionState З;
   private static final String аь8 = new String("OeVuKk5nlHiXp+APNn0Y3pC1Iwpwn44JGqrQCsWqmBw=");
   private static final String аью = new String("Dimasik-RustDesk");
   private static final String аьм = new String("Registration");
   private static final String аьь = new String("Server key must be a base64 Ed25519 public key");
   private static final String аьЫ = new String("Registration heartbeat timeout");
   private static final long аьи = 60000000000L;
   private static final long аье = 1000L;
   private static final long аьМ = 60000000000L;
   private static final long аьч = 3L;
   private static final long аьп = 2L;
   private static final String аь西 = new String("ID registration conflicts");
   private static final long аь诶 = 2L;
   private static final long аьБ = 3L;
   private static final String аьО = new String("Registered");
   private static final long аьК = 3600L;
   private static final long аь弟 = 1000000000L;
   private static final String аьВ = new String("Invalid relay session ID");
   private static final String аьЬ = new String("Expected authenticated server key exchange");
   private static final String аьУ = new String("Invalid server key exchange");
   private static final String аьб = new String("Server key signature mismatch");
   private static final String аьС = new String("rdkx-params");
   private static final String аьд = new String("Missing or invalid signed key exchange parameters");
   private static final String аьИ = new String("Key exchange version or public key does not match its signature");
   private static final String аь9 = new String("Dimasik-RustDesk-session");
   private static final String аьк = new String("Expected peer encryption key");
   private static final String аь3 = new String("Peer did not authenticate the session key");
   private static final String аь衣 = new String("1.4.9");
   private static final String аь1 = new String("Wrong target ID in login");
   private static final long аьХ = 120000000000L;
   private static final String аь_ = new String("Invalid RustDesk server address");
   private static final int аьн = 65535;
   private static final String аь0 = new String(":");
   private static final String аьы = new String("1.4.9");
   private static final long аьу = 1000000000L;
   private static final int аьI = 1000000000;
   private static final String аьш = new String("Waiting for connection");
   private static final String аьц = new String("Waiting for connection");
   private static final String аиЕ = new String("Waiting for connection");
   private static final SecureRandom а = new SecureRandom();

   static void у(
      BinaryMessageTransport var0,
      String var1,
      Supplier<RustDeskConnectionError> var2,
      Supplier<String> var3,
      BooleanSupplier var4,
      BiConsumer<RustDeskConnectionError, String> var5,
      String var6
   ) throws IOException {
      RustDeskConnectionError var7 = var2.get();
      boolean sx = var7 != RustDeskConnectionError.NONE;
      if (sx) {
         byte[] sxx = RuDesktopWireCodec.Я(var7, var3.get(), var6);
         if (sxx != null) {
            var0.send(sxx);
         }

         var5.accept(var7, "");
      } else {
         var0.send(
            RuDesktopWireCodec.Я(
               9, new RuDesktopWireCodec.ProtoWriter().弟(1, UUID.randomUUID().toString()).弟(2, UUID.randomUUID().toString()).method_42d__byteArray1()
            )
         );
      }

      long sxx = System.nanoTime() + 120000000000L;

      while (!var4.getAsBoolean() && System.nanoTime() < sxx) {
         byte[] sxxx;
         try {
            sxxx = var0.receive(500);
         } catch (EOFException var15) {
            if (sx) {
               return;
            }

            throw var15;
         }

         if (sxxx != null && sxxx.length != 0) {
            RuDesktopWireCodec.ProtoMessage sxxxx = new RuDesktopWireCodec.ProtoMessage(sxxx);
            if (sxxxx.method_31(7) && !sx) {
               RuDesktopWireCodec.ProtoMessage sxxxxx = sxxxx.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(7);
               if (!sxxxxx.л(1).equals(var1)) {
                  throw new IOException(аь1);
               }

               byte[] sxxxxxx = RuDesktopWireCodec.Я(var7, var3.get(), var6);
               if (sxxxxxx != null) {
                  var0.send(sxxxxxx);
               }

               sx = true;
               var5.accept(var7, sxxxxx.л(4));
            } else if (sxxxx.method_31(5)) {
               var0.send(RuDesktopWireCodec.Я(5, sxxxx.ч(5)));
            } else if (sxxxx.method_31(19) && sxxxx.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(19).method_31(9)) {
               return;
            }
         }
      }
   }

   public void Д(RustDeskConnectionError var1) {
      this.Н = Objects.requireNonNull(var1);
   }

   public void уР(String var1) {
      this.лФ = RuDesktopWireCodec.Х(var1);
   }

   private void у(RustDeskClient.SessionState var1, byte[] var2) throws IOException {
      try (Socket var3 = var1.й(this.лЭ, 21116)) {
         SecretBoxMessageTransport var4 = new SecretBoxMessageTransport(var3);
         у(var4, var2);
         this.у(var1, var4);
         long var5 = System.nanoTime();
         long var7 = 60000000000L;
         int var9 = 0;

         while (!var1.фМ) {
            byte[] var10 = var4.receive(500);
            if (var10 == null) {
               if (System.nanoTime() - var5 > var7 * 3L / 2L) {
                  throw new IOException(аьЫ);
               }
            } else {
               var5 = System.nanoTime();
               if (var10.length == 0) {
                  var4.sendEmptyFrame();
               } else {
                  RuDesktopWireCodec.ProtoMessage var11 = new RuDesktopWireCodec.ProtoMessage(var10);
                  if (var11.method_31(16)) {
                     RuDesktopWireCodec.ProtoMessage var12 = var11.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(16);
                     long var13 = var12.method_434__long(1);
                     if (var13 != 2L && var13 != 3L) {
                        if (var13 != 0L) {
                           throw new IOException("Registration refused, code " + var13);
                        }

                        long var15 = var12.method_434__long(2);
                        if (var15 > 0L && var15 <= 3600L) {
                           var7 = var15 * 1000000000L;
                        }

                        var1.фч = true;
                        this.у(var1, RustDeskClient.ConnectionState.ONLINE, "", "", аьО);
                     } else {
                        if (++var9 > 5) {
                           throw new IOException(аь西);
                        }

                        var1.ът = Мр();
                        this.у(var1, var4);
                     }
                  } else if (var11.method_31(7)) {
                     if (var11.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(7).method_434__long(2) != 0L) {
                        this.у(var1, var4);
                     }
                  } else if (var1.фч && (var11.method_31(9) || var11.method_31(12) || var11.method_31(18))) {
                     int var20 = var11.method_31(18) ? 18 : (var11.method_31(9) ? 9 : 12);
                     RuDesktopWireCodec.ProtoMessage var21 = var11.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(var20);
                     boolean var14 = var20 != 18;
                     byte[] var22 = var21.ч(var14 ? 1 : 3);
                     String var16 = var21.л(var14 ? 2 : 4);
                     if (var16.isBlank()) {
                        var16 = щФ(this.лЭ);
                     }

                     String var17 = var14 ? UUID.randomUUID().toString() : var21.л(2);
                     if (var17.isBlank() || var17.length() > 128) {
                        throw new IOException(аьВ);
                     }

                     this.у(var1, var22, var16, var17, var14);
                  }
               }
            }
         }
      }
   }

   private static byte[] б(int var0) {
      byte[] var1 = new byte[var0];
      а.nextBytes(var1);
      return var1;
   }

   static void у(
      BinaryMessageTransport var0,
      String var1,
      Supplier<RustDeskConnectionError> var2,
      Supplier<String> var3,
      BooleanSupplier var4,
      BiConsumer<RustDeskConnectionError, String> var5
   ) throws IOException {
      у(var0, var1, var2, var3, var4, var5, аь衣);
   }

   private static String Мр() {
      return Long.toString(1000000000L + (long)а.nextInt(1000000000));
   }

   @Override
   public synchronized void close() {
      RustDeskClient.SessionState var1 = this.З;
      this.З = null;
      if (var1 != null) {
         var1.西O();
      }
   }

   static void у(SecretBoxMessageTransport var0, byte[] var1) throws IOException {
      RuDesktopWireCodec.ProtoMessage var2 = new RuDesktopWireCodec.ProtoMessage(var0.receiveHandshake());
      if (!var2.method_31(25)) {
         throw new IOException(аьЬ);
      } else {
         RuDesktopWireCodec.ProtoMessage var3 = var2.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(25);
         if (var3.西(1) != 1) {
            throw new IOException(аьУ);
         } else {
            byte[] var4 = new Signature(var1, null).open(var3.ч(1));
            if (var4 != null && var4.length == 32) {
               int var5 = (int)var3.method_434__long(2);
               byte[] var6 = var3.ч(3);
               if ((var4[31] & 128) != 0 || var6.length != 0) {
                  byte[] var7 = new Signature(var1, null).open(var6);
                  byte[] var8 = аьС.getBytes(StandardCharsets.US_ASCII);
                  if (var7 == null || var7.length <= var8.length || !Arrays.equals(var8, Arrays.copyOf(var7, var8.length))) {
                     throw new IOException(аьд);
                  }

                  RuDesktopWireCodec.ProtoMessage var9 = new RuDesktopWireCodec.ProtoMessage(Arrays.copyOfRange(var7, var8.length, var7.length));
                  byte[] var10 = var9.ч(1);
                  long var11 = var9.method_434__long(2);
                  if (!Arrays.equals(var10, var4) || var11 != Integer.toUnsignedLong(var5)) {
                     throw new IOException(аьИ);
                  }
               }

               int var13 = Math.min(Math.max(var5, 0), 1);
               KeyPair var14 = Box.keyPair();
               byte[] var15 = б(32);
               byte[] var16 = new Box(var4, var14.getSecretKey()).box(var15, new byte[24]);
               RuDesktopWireCodec.ProtoWriter var17 = new RuDesktopWireCodec.ProtoWriter().弟(1, var14.getPublicKey()).弟(1, var16);
               if (var13 != 0) {
                  var17.弟(2, (long)var13);
               }

               var0.send(RuDesktopWireCodec.Я(25, var17.method_42d__byteArray1()));
               var0.initializeEncryption(var15, true, var14.getPublicKey(), var4, var5, var13);
            } else {
               throw new IOException(аьб);
            }
         }
      }
   }

   private void у(RustDeskClient.SessionState var1) {
      try {
         this.у(var1, RustDeskClient.ConnectionState.STARTING, "", "", аьм);
         byte[] var2 = Base64.getDecoder().decode(this.лЙ);
         if (var2.length != 32) {
            throw new IOException(аьь);
         }

         у(this.лЭ, 21116);
         var1.З = Signature.keyPair();

         for (int var3 = 2; !var1.фМ; var3 = Math.min(30, var3 * 2)) {
            long var4 = System.nanoTime();

            try {
               this.у(var1, var2);
            } catch (Exception var30) {
               if (var1.фМ) {
                  break;
               }

               var1.фч = false;
               this.у(var1, RustDeskClient.ConnectionState.DISCONNECTED, "", "", var30.toString());
            } finally {
               var1.西З();
            }

            if (var1.фМ) {
               break;
            }

            if (System.nanoTime() - var4 > 60000000000L) {
               var3 = 2;
            }

            Thread.sleep((long)var3 * 1000L);
         }
      } catch (InterruptedException var32) {
         Thread.currentThread().interrupt();
      } catch (Exception var331) {
         this.у(var1, RustDeskClient.ConnectionState.ERROR, "", "", var331.toString());
      } finally {
         var1.西O();
         synchronized (this) {
            if (this.З == var1) {
               this.З = null;
            }
         }
      }
   }

   static InetSocketAddress у(String var0, int var1) throws IOException {
      try {
         URI var2 = URI.create("tcp://" + var0);
         String var3 = var2.getHost();
         int var4 = var2.getPort() == -1 ? var1 : var2.getPort();
         if (var3 != null
            && !var3.isBlank()
            && var2.getRawUserInfo() == null
            && var2.getRawQuery() == null
            && var2.getRawFragment() == null
            && var2.getPath().isEmpty()
            && var4 >= 1
            && var4 <= 65535) {
            return new InetSocketAddress(var3, var4);
         } else {
            throw new IllegalArgumentException();
         }
      } catch (IllegalArgumentException var51) {
         throw new IOException(аь_, var51);
      }
   }

   private void у(RustDeskClient.SessionState var1, byte[] var2, String var3, String var4, boolean var5) throws IOException {
      String var6 = RuDesktopWireCodec.method_42f__String_10kvj7p(var2);
      long var7 = var1.必ъ;
      String var9 = var5 ? Base64.getEncoder().encodeToString(var2) : var4;
      if (var1.Еъ.add(var9)) {
         if (!var1.Н.tryAcquire()) {
            var1.Еъ.remove(var9);
         } else {
            Thread.ofPlatform()
               .daemon()
               .name(аь9)
               .start(
                  () -> {
                     boolean var25 = false;

                     label343: {
                        try {
                           var25 = true;
                           Socket var10 = var1.М(this.лЭ, 21116, var7);

                           try {
                              Socket twrVar0$ = var10;

                              try {
                                 RuDesktopWireCodec.ProtoWriter var12 = new RuDesktopWireCodec.ProtoWriter().弟(1, var2).弟(7, аьы);
                                 if (var5) {
                                    var12.弟(2, var4).弟(3, var3).弟(4, var1.ът);
                                 }

                                 new SecretBoxMessageTransport(var10).send(RuDesktopWireCodec.Я(19, var12.method_42d__byteArray1()));
                              } catch (Throwable var45) {
                                 if (var10 != null) {
                                    try {
                                       twrVar0$.close();
                                    } catch (Throwable var43) {
                                       var45.addSuppressed(var43);
                                    }
                                 }

                                 throw var45;
                              }

                              if (var10 != null) {
                                 var10.close();
                              }
                           } finally {
                              var1.衣(var10);
                           }

                           Socket var501 = var1.М(var3, 21117, var7);

                           try {
                              Socket twrVar0$ = var501;

                              try {
                                 SecretBoxMessageTransport var13 = new SecretBoxMessageTransport(var501);
                                 var13.send(RuDesktopWireCodec.Я(18, new RuDesktopWireCodec.ProtoWriter().弟(2, var4).弟(6, this.лЙ).method_42d__byteArray1()));
                                 у(var13, var1.ът, var1.З);
                                 у(
                                    var13,
                                    var1.ът,
                                    () -> this.Н,
                                    () -> this.лФ,
                                    () -> var1.фМ || var1.必ъ != var7,
                                    (var5xx, var6xxx) -> {
                                       if (var1.必ъ == var7) {
                                          this.у(
                                             var1,
                                             var5xx == RustDeskConnectionError.FREEZE
                                                ? RustDeskClient.ConnectionState.CONNECTING
                                                : (
                                                   var5xx == RustDeskConnectionError.NONE
                                                      ? RustDeskClient.ConnectionState.APPROVED
                                                      : RustDeskClient.ConnectionState.SESSION_ERROR
                                                ),
                                             var6xxx,
                                             var6,
                                             var5xx.Нэ()
                                          );
                                       }
                                    }
                                 );
                              } catch (Throwable var44) {
                                 if (var501 != null) {
                                    try {
                                       twrVar0$.close();
                                    } catch (Throwable var42) {
                                       var44.addSuppressed(var42);
                                    }
                                 }

                                 throw var44;
                              }

                              if (var501 != null) {
                                 var501.close();
                              }
                           } finally {
                              var1.衣(var501);
                           }

                           var25 = false;
                           break label343;
                        } catch (Exception var481) {
                           if (!var1.фМ) {
                              if (var1.必ъ == var7) {
                                 this.у(var1, RustDeskClient.ConnectionState.SESSION_ERROR, "", var6, "Transport: " + var481.getMessage());
                                 var25 = false;
                              } else {
                                 var25 = false;
                              }
                           } else {
                              var25 = false;
                           }
                        } finally {
                           if (var25) {
                              var1.Н.release();
                              var1.Еъ.remove(var9);
                              if (var1.фч && var1.必ъ == var7 && var1.Н.availablePermits() == 4) {
                                 this.у(var1, RustDeskClient.ConnectionState.ONLINE, "", "", аиЕ);
                              }
                           }
                        }

                        var1.Н.release();
                        var1.Еъ.remove(var9);
                        if (var1.фч && var1.必ъ == var7 && var1.Н.availablePermits() == 4) {
                           this.у(var1, RustDeskClient.ConnectionState.ONLINE, "", "", аьц);
                        }

                        return;
                     }

                     var1.Н.release();
                     var1.Еъ.remove(var9);
                     if (var1.фч && var1.必ъ == var7 && var1.Н.availablePermits() == 4) {
                        this.у(var1, RustDeskClient.ConnectionState.ONLINE, "", "", аьш);
                     }
                  }
               );
         }
      }
   }

   RustDeskClient(String var1, String var2, Consumer<RustDeskClient.ConnectionSnapshot> var3) {
      this.лЭ = Objects.requireNonNull(var1).trim();
      this.лЙ = Objects.requireNonNull(var2).trim();
      this.Ж = Objects.requireNonNull(var3);
   }

   public RustDeskClient(Consumer<RustDeskClient.ConnectionSnapshot> var1) {
      this(аь6, аь8, var1);
   }

   private static String щФ(String var0) throws IOException {
      InetSocketAddress var1 = у(var0, 21116);
      String var2 = var1.getHostString();
      return (var2.contains(аь0) ? "[" + var2 + "]" : var2) + ":" + (var1.getPort() + 1);
   }

   private synchronized void у(RustDeskClient.SessionState var1, RustDeskClient.ConnectionState var2, String var3, String var4, String var5) {
      if (this.З == var1 && !var1.фМ) {
         this.Ж.accept(new RustDeskClient.ConnectionSnapshot(var2, var1.фч ? var1.ът : "", var3, var4, var5));
      }
   }

   private void у(RustDeskClient.SessionState var1, SecretBoxMessageTransport var2) throws IOException {
      var2.send(RuDesktopWireCodec.Я(15, new RuDesktopWireCodec.ProtoWriter().弟(1, var1.ът).弟(2, var1.ъА).弟(3, var1.З.getPublicKey()).method_42d__byteArray1()));
   }

   static void у(SecretBoxMessageTransport var0, String var1, com.iwebpp.crypto.TweetNaclFast.Signature.KeyPair var2) throws IOException {
      KeyPair var3 = Box.keyPair();
      byte[] var4 = new RuDesktopWireCodec.ProtoWriter().弟(1, var1).弟(2, var3.getPublicKey()).method_42d__byteArray1();
      byte[] var5 = new Signature(null, var2.getSecretKey()).sign(var4);
      var0.send(RuDesktopWireCodec.Я(3, RuDesktopWireCodec.Я(1, var5)));
      RuDesktopWireCodec.ProtoMessage var6 = new RuDesktopWireCodec.ProtoMessage(var0.receiveHandshake());
      if (!var6.method_31(4)) {
         throw new IOException(аьк);
      } else {
         RuDesktopWireCodec.ProtoMessage var7 = var6.method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(4);
         byte[] var8 = var7.ч(1);
         if (var8.length != 32) {
            throw new IOException(аь3);
         } else {
            byte[] var9 = new Box(var8, var3.getSecretKey()).open(var7.ч(2), new byte[24]);
            var0.initializeLegacyEncryption(var9);
         }
      }
   }

   public synchronized void method_32_44c() {
      if (this.З == null) {
         RustDeskClient.SessionState var1 = new RustDeskClient.SessionState();
         this.З = var1;
         var1.с = Thread.ofPlatform().daemon().name(аью).unstarted(() -> this.у(var1));
         var1.с.start();
      }
   }

   public static record ConnectionSnapshot(RustDeskClient.ConnectionState state, String clientId, String peerId, String peerIp, String detail) {
   }

   public static enum ConnectionState {
      STARTING,
      ONLINE,
      CONNECTING,
      APPROVED,
      SESSION_ERROR,
      DISCONNECTED,
      ERROR;
   }

   private static final class SessionState {
      volatile boolean фМ;
      volatile boolean фч;
      volatile long 必ъ;
      volatile String ът = RustDeskClient.Мр();
      final String ъА = UUID.randomUUID().toString();
      com.iwebpp.crypto.TweetNaclFast.Signature.KeyPair З;
      Thread с;
      final Set<Socket> ЕЮ = new HashSet<>();
      final Set<String> Еъ = ConcurrentHashMap.newKeySet();
      final Semaphore Н = new Semaphore(4);
      private static final String Щ5Ч = new String("Stopped");

      synchronized void 西O() {
         this.фМ = true;
         this.фч = false;
         this.西I();
         if (this.с != null) {
            this.с.interrupt();
         }
      }

      synchronized void 衣(Socket var1) {
         this.ЕЮ.remove(var1);

         try {
            var1.close();
         } catch (IOException var3) {
         }
      }

      synchronized void 西З() {
         this.必ъ++;
         this.фч = false;
         this.西I();
      }

      synchronized void 西I() {
         for (Socket var2 : this.ЕЮ) {
            try {
               var2.close();
            } catch (IOException var4) {
            }
         }

         this.ЕЮ.clear();
      }

      Socket М(String var1, int var2, long var3) throws IOException {
         Socket var5 = new Socket();
         synchronized (this) {
            if (this.фМ || this.必ъ != var3) {
               var5.close();
               throw new IOException(Щ5Ч);
            }

            this.ЕЮ.add(var5);
         }

         try {
            var5.connect(RustDeskClient.у(var1, var2), 8000);
            var5.setTcpNoDelay(true);
            return var5;
         } catch (IOException var8) {
            this.衣(var5);
            throw var8;
         }
      }

      Socket й(String var1, int var2) throws IOException {
         return this.М(var1, var2, this.必ъ);
      }
   }
}
