package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

public class IrcInboundHandler extends SimpleChannelInboundHandler<IrcPacket> {
   protected void channelRead0(ChannelHandlerContext context, IrcPacket packet) throws Exception {
      if (packet.getType().getDirection().equals(IrcPacketDirection.BOTH) || packet.getType().getDirection().equals(IrcPacketDirection.CLIENT)) {
         packet.process();
         if (packet instanceof IrcCallbackPacket response) {
            for (IrcCallbackPacket pending : IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__qlmoHdirG78xlsAM_cmpk9n().getPendingRequests()) {
               if (response.getType().equals(pending.getType())) {
                  pending.getCallback().accept(response.getType().getData());
                  IrcConnection.method_34__C_6xA1ET4pUwJEn90p_1dy01uj().method_34__qlmoHdirG78xlsAM_cmpk9n().getPendingRequests().remove(pending);
               }
            }
         }
      }
   }
}
