package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

public class CustomIrcInboundHandler extends SimpleChannelInboundHandler<CustomIrcPacket> {
   protected void channelRead0(ChannelHandlerContext context, CustomIrcPacket packet) throws Exception {
      packet.process();
   }
}
