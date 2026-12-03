package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class BlockGhosterModule extends Module {
   private final EventListener<PacketSendEvent> packetSendEventListener = this::А;
   private static final String MODULE_NAME = new String("BlockGhoster");
   private static final String MODULE_DESCRIPTION = new String("Изменяет пакеты установки блоков");

   @Override
   public void onEnable() {
      super.onEnable();
      OffhandGhostItemSession.Ю(this, true);
   }

   private void А(PacketSendEvent var1) {
      OffhandUsePacketRepeater.Х(var1);
   }

   public BlockGhosterModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      OffhandGhostItemSession.Ю(this, false);
   }
}
