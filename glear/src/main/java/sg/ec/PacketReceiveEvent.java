package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.Packet;

public class PacketReceiveEvent extends CancellableEvent implements Event {
   private final Packet<?> packet;

   public Packet<?> getPacket() {
      return this.packet;
   }

   public PacketReceiveEvent(Packet<?> packet) {
      this.packet = packet;
   }
}
