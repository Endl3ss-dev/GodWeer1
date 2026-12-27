package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class PacketDebugModule extends Module {
   private final EventListener<PacketSendEvent> sendListener = this::onPacketSend;
   private final EventListener<PacketReceiveEvent> receiveListener = this::onPacketReceive;
   private static final String MODULE_NAME = new String("PacketDebug");
   private static final String MODULE_DESCRIPTION = new String("Выводит получаемые пакеты в консоль");

   public PacketDebugModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   public void onPacketSend(PacketSendEvent event) {
   }

   public void onPacketReceive(PacketReceiveEvent event) {
   }
}
