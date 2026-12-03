package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.CorruptedFrameException;
import java.nio.charset.StandardCharsets;

public abstract class IrcPacket {
   protected final IrcPacketType type;
   private final ByteBuf buffer = Unpooled.buffer(0, 1048576);

   public byte[] readBytes() {
      if (this.buffer.readableBytes() < 4) {
         throw new CorruptedFrameException("Missing IRC packet field");
      } else {
         int length = this.buffer.readInt();
         if (length >= 0 && length <= this.buffer.readableBytes()) {
            byte[] value = new byte[length];
            this.buffer.readBytes(value);
            return value;
         } else {
            throw new CorruptedFrameException("Invalid IRC packet field length");
         }
      }
   }

   public String readUtf8() {
      return new String(this.readBytes(), StandardCharsets.UTF_8);
   }

   public IrcPacket(IrcPacketType type) {
      this.type = type;
   }

   @Override
   public String toString() {
      return "Packet[name=" + this.type.getName() + ", bound=" + this.type.getDirection() + "]";
   }

   public void writeBytes(byte[] value) {
      this.buffer.writeInt(value.length);
      this.buffer.writeBytes(value);
   }

   public IrcPacketType getType() {
      return this.type;
   }

   public abstract void process();

   public ByteBuf getBuffer() {
      return this.buffer;
   }

   public void writeUtf8(String text) {
      this.writeBytes(text.getBytes(StandardCharsets.UTF_8));
   }
}
