package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;

public class IrcFrameEncoder extends ChannelOutboundHandlerAdapter {
   public void write(ChannelHandlerContext context, Object message, ChannelPromise promise) throws Exception {
      ByteBuf frame = IrcFrameCodec.encode(message, context.alloc());
      if (frame == null) {
         System.out.println("Cannot write null data!");
      } else {
         context.write(frame, promise);
      }
   }

   public void flush(ChannelHandlerContext context) throws Exception {
      super.flush(context);
   }
}
