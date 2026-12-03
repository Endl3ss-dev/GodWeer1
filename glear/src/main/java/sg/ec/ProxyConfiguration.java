package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.ChannelPipeline;

public class ProxyConfiguration {
   private ProxyEndpoint endpoint = null;

   public ProxyEndpoint getEndpoint() {
      return this.endpoint;
   }

   public void configurePipeline(ChannelPipeline pipeline) {
   }

   public void setEndpoint(ProxyEndpoint endpoint) {
      this.endpoint = endpoint;
   }
}
