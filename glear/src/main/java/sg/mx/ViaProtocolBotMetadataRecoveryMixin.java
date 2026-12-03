package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.viaversion.viaversion.api.protocol.packet.Direction;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.exception.CancelException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import sg.ec.BotPacketDecodeRepair;
import sg.ec.MixinModConditions;

@MixinModConditions({"viafabricplus"})
@Pseudo
@Mixin(
   targets = {"com.viaversion.viaversion.api.protocol.AbstractProtocol"},
   remap = false
)
public abstract class ViaProtocolBotMetadataRecoveryMixin {
   private static final String UNTYPED_PACKET = new String("untyped");

   @WrapMethod(
      method = {"transform"}
   )
   private void dimasik$recoverOptionalBotMetadata(Direction direction, State state, PacketWrapper packet, Operation<Void> original) throws Exception {
      String packetName = packet.getPacketType() == null ? null : packet.getPacketType().getName();
      String packetType = packet.getPacketType() == null ? UNTYPED_PACKET : packet.getPacketType().getClass().getSimpleName();
      int packetId = packet.getId();

      try {
         original.call(new Object[]{direction, state, packet});
      } catch (Exception var11) {
         if (var11 instanceof CancelException) {
            throw var11;
         } else {
            String failedPacketName = BotPacketDecodeRepair.Ч(var11);
            if (failedPacketName == null) {
               failedPacketName = packetName;
            }

            Exception diagnostic = new Exception(
               "VIA remap="
                  + this.getClass().getSimpleName()
                  + " direction="
                  + direction
                  + " state="
                  + state
                  + " source="
                  + packetType
                  + ":"
                  + packetName
                  + " id="
                  + packetId
                  + " result="
                  + failedPacketName
                  + " id="
                  + packet.getId(),
               var11
            );
            if (direction == Direction.CLIENTBOUND && BotPacketDecodeRepair.а(packet.user().getChannel(), state.name(), failedPacketName, diagnostic)) {
               packet.cancel();
               throw CancelException.generate();
            } else {
               throw var11;
            }
         }
      }
   }
}
