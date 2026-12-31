package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import sg.ec.BotWorldContexts;

@Mixin(
   targets = {"net.minecraft.network.PacketProcessor$ListenerAndPacket"}
)
public abstract class PacketProcessorBackgroundContextMixin {
   @Shadow
   @Final
   private PacketListener listener;
   @Shadow
   @Final
   private Packet<?> packet;

   @WrapMethod(
      method = {"handle"}
   )
   private void withOriginalPlayer(Operation<Void> original) {
      BotWorldContexts.processPrimaryPacket(this.listener, this.packet, () -> original.call(new Object[0]));
   }
}
