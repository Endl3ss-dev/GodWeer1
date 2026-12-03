package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class RuDesktopWireCodec {
   static final int Б = 1048576;
   private static final String З诶ф = new String("Frame too large");
   private static final int З诶П = 1048576;
   private static final String З诶л = new String("Peer closed connection");
   private static final String З诶Р = new String("Frame exceeds limit");
   private static final long З诶Д = 8000000000L;
   private static final long З诶Ш = 1048576L;
   private static final String З诶з = new String("Frame deadline exceeded");
   private static final String З诶Г = new String("Truncated frame");
   private static final long З诶р = 1000000L;
   private static final String З诶т = new String("Invalid peer address");
   private static final String З诶Ж = new String("1.4.9");
   private static final long З诶А = 4294967295L;
   private static final long З诶г = 512L;
   private static final String З诶Э = new String("Bypass");
   private static final String З诶Й = new String("Bypass");
   private static final String З诶Ф = new String("Windows");
   static final byte[] Щ = new byte[0];

   static byte[] Я(Socket var0, int var1) throws IOException {
      var0.setSoTimeout(var1);

      int var2;
      try {
         var2 = var0.getInputStream().read();
      } catch (SocketTimeoutException var11) {
         return null;
      }

      if (var2 < 0) {
         throw new EOFException(З诶л);
      } else {
         long sx = System.nanoTime() + 8000000000L;
         int sxx = (var2 & 3) + 1;
         long sxxx = (long)var2;
         byte[] sxxxx = Я(var0, sxx - 1, sx);

         for (int sxxxxx = 0; sxxxxx < sxxxx.length; sxxxxx++) {
            sxxx |= (long)(sxxxx[sxxxxx] & 255) << 8 * (sxxxxx + 1);
         }

         long sxxxxx = sxxx >>> 2;
         if (sxxxxx > 1048576L) {
            throw new IOException(З诶Р);
         } else {
            return Я(var0, (int)sxxxxx, sx);
         }
      }
   }

   static byte[] Я(RustDeskConnectionError var0) {
      return Я(var0, RustDeskConnectionError.CUSTOM.Нв());
   }

   static String Х(String var0) {
      if (var0 != null && !var0.isBlank()) {
         int[] var1 = var0.strip().codePoints().limit(512L).toArray();
         return new String(var1, 0, var1.length);
      } else {
         return RustDeskConnectionError.CUSTOM.Нв();
      }
   }

   static byte[] method_42f__byteArray1(byte[] var0) {
      if (var0.length > 1048576) {
         throw new IllegalArgumentException(З诶ф);
      } else {
         int var1 = var0.length <= 63 ? 1 : (var0.length <= 16383 ? 2 : 3);
         int var2 = var0.length << 2 | var1 - 1;
         byte[] var3 = new byte[var1 + var0.length];

         for (int var4 = 0; var4 < var1; var4++) {
            var3[var4] = (byte)(var2 >>> 8 * var4);
         }

         System.arraycopy(var0, 0, var3, var1, var0.length);
         return var3;
      }
   }

   static byte[] Я(int var0, byte[] var1) {
      return new RuDesktopWireCodec.ProtoWriter().弟(var0, var1).method_42d__byteArray1();
   }

   private RuDesktopWireCodec() {
   }

   static byte[] Я(RustDeskConnectionError var0, String var1) {
      return Я(var0, var1, З诶Ж);
   }

   static byte[] Я(RustDeskConnectionError var0, String var1, String var2) {
      if (var0 == RustDeskConnectionError.FREEZE) {
         return null;
      } else if (var0 == RustDeskConnectionError.CUSTOM) {
         return Я(8, new RuDesktopWireCodec.ProtoWriter().弟(1, Х(var1)).method_42d__byteArray1());
      } else if (var0 != RustDeskConnectionError.NONE) {
         return Я(8, new RuDesktopWireCodec.ProtoWriter().弟(1, var0.Нв()).method_42d__byteArray1());
      } else {
         byte[] var3 = new RuDesktopWireCodec.ProtoWriter().弟(1, З诶Э).弟(2, З诶Й).弟(3, З诶Ф).弟(7, var2).method_42d__byteArray1();
         return Я(8, Я(2, var3));
      }
   }

   private static byte[] Я(Socket var0, int var1, long var2) throws IOException {
      byte[] var4 = new byte[var1];
      int var5 = 0;

      while (var5 < var1) {
         long var6 = var2 - System.nanoTime();
         if (var6 <= 0L) {
            throw new SocketTimeoutException(З诶з);
         }

         var0.setSoTimeout((int)Math.max(1L, var6 / 1000000L));
         int var8 = var0.getInputStream().read(var4, var5, var1 - var5);
         if (var8 < 0) {
            throw new EOFException(З诶Г);
         }

         var5 += var8;
      }

      return var4;
   }

   static String method_42f__String_10kvj7p(byte[] var0) throws IOException {
      if (var0.length == 18) {
         return InetAddress.getByAddress(Arrays.copyOf(var0, 16)).getHostAddress();
      } else if (var0.length == 0) {
         return "";
      } else if (var0.length > 16) {
         throw new IOException(З诶т);
      } else {
         byte[] var1 = (byte[])var0.clone();

         for (int var2 = 0; var2 < var1.length / 2; var2++) {
            byte var3 = var1[var2];
            var1[var2] = var1[var1.length - var2 - 1];
            var1[var1.length - var2 - 1] = var3;
         }

         BigInteger var7 = new BigInteger(1, var1);
         long var8 = var7.shiftRight(17).longValue() & 4294967295L;
         long var5 = var7.shiftRight(49).longValue() - var8;
         return InetAddress.getByAddress(new byte[]{(byte)((int)var5), (byte)((int)(var5 >>> 8)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 24))})
            .getHostAddress();
      }
   }

   static record ProtoField(int id, int wire, long number, byte[] bytes) {
   }

   static final class ProtoMessage {
      final List<RuDesktopWireCodec.ProtoField> ЗЗ = new ArrayList<>();
      private static final int Зе4 = 1048576;
      private static final String Зея = new String("Protobuf message too large");
      private static final String Зе5 = new String("Too many protobuf fields");
      private static final long Зеэ = 536870911L;
      private static final String Зе2 = new String("Invalid protobuf field");
      private static final long Зе6 = 8L;
      private static final long Зе8 = 4L;
      private static final String Зею = new String("Unsupported protobuf wire type");
      private static final String Зем = new String("Expected protobuf bytes");
      private static final String Зеь = new String("Expected protobuf number");

      byte[] ч(int var1) throws IOException {
         for (int var2 = this.ЗЗ.size() - 1; var2 >= 0; var2--) {
            RuDesktopWireCodec.ProtoField sx = this.ЗЗ.get(var2);
            if (sx.id == var1) {
               if (sx.wire != 2) {
                  throw new IOException(Зем);
               }

               return sx.bytes;
            }
         }

         return RuDesktopWireCodec.Щ;
      }

      String л(int var1) throws IOException {
         return new String(this.ч(var1), StandardCharsets.UTF_8);
      }

      int 西(int var1) {
         int var2 = 0;

         for (RuDesktopWireCodec.ProtoField var4 : this.ЗЗ) {
            if (var4.id == var1) {
               var2++;
            }
         }

         return var2;
      }

      ProtoMessage(byte[] var1) throws IOException {
         if (var1.length > 1048576) {
            throw new IOException(Зея);
         } else {
            RuDesktopWireCodec.ProtoReader var2 = new RuDesktopWireCodec.ProtoReader(var1);

            while (var2.ан < var1.length) {
               if (this.ЗЗ.size() >= 4096) {
                  throw new IOException(Зе5);
               }

               long var3 = var2.method_436__long();
               long var5 = var3 >>> 3;
               int var7 = (int)var3 & 7;
               if (var5 == 0L || var5 > 536870911L) {
                  throw new IOException(Зе2);
               }

               long var8 = 0L;
               byte[] var10 = RuDesktopWireCodec.Щ;
               switch (var7) {
                  case 0:
                     var8 = var2.method_436__long();
                     break;
                  case 1:
                     var10 = var2.Ф(8L);
                     break;
                  case 2:
                     var10 = var2.Ф(var2.method_436__long());
                     break;
                  case 3:
                  case 4:
                  default:
                     throw new IOException(Зею);
                  case 5:
                     var10 = var2.Ф(4L);
               }

               this.ЗЗ.add(new RuDesktopWireCodec.ProtoField((int)var5, var7, var8, var10));
            }
         }
      }

      RuDesktopWireCodec.ProtoMessage method_434__C_9g8taHLHeHjhvsKc_pkGBNwTJWEuvJnw8_1f93zx0(int var1) throws IOException {
         return new RuDesktopWireCodec.ProtoMessage(this.ч(var1));
      }

      long method_434__long(int var1) throws IOException {
         for (int var2 = this.ЗЗ.size() - 1; var2 >= 0; var2--) {
            RuDesktopWireCodec.ProtoField var3 = this.ЗЗ.get(var2);
            if (var3.id == var1) {
               if (var3.wire != 0) {
                  throw new IOException(Зеь);
               }

               return var3.number;
            }
         }

         return 0L;
      }

      boolean method_31(int var1) {
         return this.ЗЗ.stream().anyMatch(var1xx -> var1xx.id == var1);
      }
   }

   private static final class ProtoReader {
      final byte[] 必;
      int ан;
      private static final String 必аь = new String("Truncated protobuf varint");
      private static final String 必аи = new String("Protobuf varint overflow");
      private static final String 必ае = new String("Protobuf varint overflow");
      private static final String 必аМ = new String("Truncated protobuf field");

      long method_436__long() throws IOException {
         long var1 = 0L;

         for (int sx = 0; sx < 10; sx++) {
            if (this.ан == this.必.length) {
               throw new EOFException(必аь);
            }

            int sxx = this.必[this.ан++] & 255;
            if (sx == 9 && sxx > 1) {
               throw new IOException(必аи);
            }

            var1 |= (long)(sxx & 127) << 7 * sx;
            if (sxx < 128) {
               return var1;
            }
         }

         throw new IOException(必ае);
      }

      ProtoReader(byte[] var1) {
         this.必 = var1;
      }

      byte[] Ф(long var1) throws IOException {
         if (var1 >= 0L && var1 <= (long)(this.必.length - this.ан)) {
            byte[] var3 = Arrays.copyOfRange(this.必, this.ан, this.ан + (int)var1);
            this.ан += (int)var1;
            return var3;
         } else {
            throw new EOFException(必аМ);
         }
      }
   }

   static final class ProtoWriter {
      private final ByteArrayOutputStream Щ = new ByteArrayOutputStream();
      private static final long НШз = 2L;
      private static final long НШр = -128L;

      byte[] method_42d__byteArray1() {
         return this.Щ.toByteArray();
      }

      private void фК(long var1) {
         while ((var1 & -128L) != 0L) {
            this.Щ.write((int)var1 & 127 | 128);
            var1 >>>= 7;
         }

         this.Щ.write((int)var1);
      }

      RuDesktopWireCodec.ProtoWriter 弟(int var1, byte[] var2) {
         this.фК((long)var1 << 3 | 2L);
         this.фК((long)var2.length);
         this.Щ.writeBytes(var2);
         return this;
      }

      RuDesktopWireCodec.ProtoWriter 弟(int var1, long var2) {
         this.фК((long)var1 << 3);
         this.фК(var2);
         return this;
      }

      RuDesktopWireCodec.ProtoWriter 弟(int var1, String var2) {
         return this.弟(var1, var2.getBytes(StandardCharsets.UTF_8));
      }
   }
}
