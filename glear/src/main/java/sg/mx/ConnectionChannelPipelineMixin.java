package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.channel.Channel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.DimasikClient;

@Mixin(
   targets = {"net.minecraft.network.Connection$1"}
)
public class ConnectionChannelPipelineMixin {
   @Inject(
      method = {"initChannel"},
      at = {@At(
         value = "INVOKE",
         target = "Lio/netty/channel/ChannelConfig;setOption(Lio/netty/channel/ChannelOption;Ljava/lang/Object;)Z",
         shift = Shift.AFTER
      )}
   )
   private void initChannel(Channel channel, CallbackInfo callback) {
      DimasikClient.getInstance().getManagers().getProxyConfiguration().configurePipeline(channel.pipeline());
   }
}
