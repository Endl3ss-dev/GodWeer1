package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.CorruptedFrameException;
import io.netty.util.ReferenceCountUtil;
import java.nio.charset.StandardCharsets;

public class IrcFrameDecoder extends ChannelInboundHandlerAdapter {
   public static final int MAX_FRAME_BYTES = 1048576;

   private static int length(ByteBuf buffer) {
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

   public static void validate(ByteBuf buffer) {
      if (buffer.readableBytes() > 1048576) {
         throw new CorruptedFrameException("Oversized IRC frame");
      } else {
         ByteBuf frame = buffer.duplicate();
         int nameLength = length(frame);
         String name = frame.readCharSequence(nameLength, StandardCharsets.UTF_8).toString();
         frame.skipBytes(length(frame));
         frame.skipBytes(length(frame));
         if (!name.startsWith("custom_")) {
            ByteBuf fields = frame.readSlice(length(frame));

            while (fields.isReadable()) {
               fields.skipBytes(length(fields));
            }
         }

         if (frame.isReadable()) {
            throw new CorruptedFrameException("Trailing IRC frame data");
         }
      }
   }

   public void channelRead(ChannelHandlerContext context, Object message) throws Exception {
      try {
         if (!(message instanceof ByteBuf frame)) {
            throw new CorruptedFrameException("Expected IRC frame");
         }

         validate(frame);
         Object packet = IrcFrameCodec.decode(frame);
         if (packet != null) {
            context.fireChannelRead(packet);
         }
      } finally {
         ReferenceCountUtil.release(message);
      }
   }

   public void exceptionCaught(ChannelHandlerContext context, Throwable failure) {
      context.fireExceptionCaught(failure);
      context.close();
   }
}
