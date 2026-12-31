package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.CorruptedFrameException;
import java.nio.charset.StandardCharsets;

public final class IrcFrameCodec {
   private static void writeUtf8(ByteBuf buffer, String text) {
      byte[] bytes = text.getBytes(StandardCharsets.UTF_8);
      buffer.writeInt(bytes.length);
      buffer.writeBytes(bytes);
   }

   private static String readUtf8(ByteBuf buffer) {
      return buffer.readCharSequence(readLength(buffer), StandardCharsets.UTF_8).toString();
   }

   private IrcFrameCodec() {
   }

   private static int readLength(ByteBuf buffer) {
      if (buffer.readableBytes() < 4) {
         throw new CorruptedFrameException("Missing IRC field length");
      } else {
         int length = buffer.readInt();
         if (length >= 0 && length <= buffer.readableBytes() && length <= 1048576) {
            return length;
         } else {
            throw new CorruptedFrameException("Invalid IRC field length");
         }
      }
   }

   public static Object decode(ByteBuf buffer) {
      String name = readUtf8(buffer);
      String bound = readUtf8(buffer);
      String data = readUtf8(buffer);
      IrcConnection client = IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj();
      if (client == null) {
         return null;
      } else {
         if (IrcTimeoutEvent.matches(data)) {
            data = "{}";
         }

         if (name.startsWith("custom_")) {
            CustomIrcAudience audience = CustomIrcAudience.fromWireName(bound);
            if (audience == null) {
               return null;
            }

            for (CustomIrcPacket custom : client.method_34__qlmoHdirG78xlsAM_cmpk9n().getCustomPackets()) {
               if (custom.getType().getName().equals(name) && custom.getType().getAudience() == audience) {
                  custom.getType().setData(data);
                  return custom;
               }
            }
         } else {
            int fieldBytes = readLength(buffer);

            for (IrcPacket packet : client.method_34__qlmoHdirG78xlsAM_cmpk9n().getPacketTemplates()) {
               if (packet.getType().getName().equals(name) && packet.getType().getDirection().getWireName().equals(bound)) {
                  packet.getType().setData(data);
                  packet.getBuffer().clear().writeBytes(buffer, fieldBytes);
                  return packet;
               }
            }
         }

         return null;
      }
   }

   public static ByteBuf encode(Object packet, ByteBufAllocator allocator) {
      ByteBuf frame = allocator.buffer();

      try {
         if (packet instanceof IrcPacket standard) {
            writeUtf8(frame, standard.getType().getName());
            writeUtf8(frame, standard.getType().getDirection().getWireName());
            writeUtf8(frame, standard.getType().getData());
            ByteBuf fields = standard.getBuffer();
            frame.writeInt(fields.readableBytes());
            frame.writeBytes(fields);
            fields.clear();
         } else {
            if (!(packet instanceof CustomIrcPacket custom)) {
               throw new IllegalArgumentException("Unsupported IRC packet");
            }

            writeUtf8(frame, custom.getType().getName());
            writeUtf8(frame, custom.getType().getAudience().getWireName());
            writeUtf8(frame, custom.getType().getData());
         }

         return frame;
      } catch (Throwable var5) {
         frame.release();
         throw var5;
      }
   }
}
