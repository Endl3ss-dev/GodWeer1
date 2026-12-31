package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;

public class IrcChannelState {
   private Channel channel;
   private ChannelPipeline pipeline;
   private String Е9;
   private String Ек;

   public void setPipeline(ChannelPipeline pipeline) {
      this.pipeline = pipeline;
   }

   public void setChannel(Channel channel) {
      this.channel = channel;
   }

   public void Ц(String var1) {
      this.Ек = var1;
   }

   public ChannelPipeline getPipeline() {
      return this.pipeline;
   }

   public Channel getChannel() {
      return this.channel;
   }

   public void Е(String var1) {
      this.Е9 = var1;
   }

   public String method_32_42e() {
      return this.Е9;
   }

   public String method_32_441() {
      return this.Ек;
   }
}
