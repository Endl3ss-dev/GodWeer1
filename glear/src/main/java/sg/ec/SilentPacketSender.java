package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.protocol.Packet;

public final class SilentPacketSender implements MinecraftAccess {
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final List<Packet<?>> pendingSilentPackets = new ArrayList<>();

   public static void sendSilently(Packet<?> packet) {
      pendingSilentPackets.add(packet);
      MC.getConnection().send(packet);
   }

   public static List<Packet<?>> getPendingSilentPackets() {
      return pendingSilentPackets;
   }

   public static void send(Packet<?> packet) {
      MC.getConnection().send(packet);
   }

   private SilentPacketSender() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }
}
