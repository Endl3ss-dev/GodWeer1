package sg.ec.compat;

import java.util.Optional;
import net.minecraft.resources.ResourceLocation;

/**
 * Порт 1.21.4: пакета нет в протоколе 1.21.4. Заглушка ради компиляции BotChatClickRouter;
 * BotSession.sendGamePacket принимает Packet, отправка такой заглушки — no-op на уровне кодеков.
 */
public class ServerboundCustomClickActionPacket implements net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ServerGamePacketListener> {
   private final ResourceLocation id;
   private final Optional<byte[]> payload;

   public ServerboundCustomClickActionPacket(ResourceLocation id, Optional<byte[]> payload) {
      this.id = id;
      this.payload = payload;
   }

   public ResourceLocation id() {
      return this.id;
   }

   public Optional<byte[]> payload() {
      return this.payload;
   }

   @Override
   public net.minecraft.network.protocol.PacketType type() {
      return null;
   }

   @Override
   public void handle(net.minecraft.network.protocol.game.ServerGamePacketListener listener) {
   }

   @Override
   public boolean isSkippable() {
      return false;
   }

   @Override
   public boolean isTerminal() {
      return false;
   }
}
