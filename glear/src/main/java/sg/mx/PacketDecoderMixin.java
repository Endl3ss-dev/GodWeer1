package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import net.minecraft.network.PacketDecoder;
import net.minecraft.network.ProtocolInfo;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import sg.ec.BotPacketDecodeRepair;

@Mixin({PacketDecoder.class})
public abstract class PacketDecoderMixin {
   @Shadow
   @Final
   private ProtocolInfo<?> protocolInfo;

   @WrapMethod(
      method = {"decode"}
   )
   private void dimasik$recoverOptionalBotPacket(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3, Operation<Void> var4) throws Exception {
      BotPacketDecodeRepair.в(var1.channel(), this.protocolInfo, var2, var3, () -> var4.call(new Object[]{var1, var2, var3}));
   }
}
