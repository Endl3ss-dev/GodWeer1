package sg.ec.compat;

/**
 * Порт 1.21.4: пакета нет в протоколе 1.21.4. Заглушка только ради компиляции
 * BotPacketListenerAdapter (handlePacket принимает Packet).
 */
public class ClientboundGameTestHighlightPosPacket implements net.minecraft.network.protocol.Packet<net.minecraft.network.protocol.game.ClientGamePacketListener> {
   @Override
   public net.minecraft.network.protocol.PacketType type() {
      return null;
   }

   @Override
   public void handle(net.minecraft.network.protocol.game.ClientGamePacketListener listener) {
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
