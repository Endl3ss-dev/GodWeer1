package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;

public final class LockSlotModule extends Module {
   private final MultiToggleSetting slotsSetting;
   private final EventListener<PacketSendEvent> packetSendListener;
   private static final String MODULE_NAME = new String("LockSlot");
   private static final String MODULE_DESCRIPTION = new String("Блокирует выкидывание предметов из выбранных слотов хотбара");
   private static final String SLOTS_LABEL = new String("Слоты");
   private static final String SLOT_1_LABEL = new String("1");
   private static final String SLOT_2_LABEL = new String("2");
   private static final String SLOT_3_LABEL = new String("3");
   private static final String SLOT_4_LABEL = new String("4");
   private static final String SLOT_5_LABEL = new String("5");
   private static final String SLOT_6_LABEL = new String("6");
   private static final String SLOT_7_LABEL = new String("7");
   private static final String SLOT_8_LABEL = new String("8");
   private static final String SLOT_9_LABEL = new String("9");

   private boolean isSlotLocked(int slot) {
      return slot >= 0 && slot <= 8 ? this.slotsSetting.getValue().get(slot).isSelected() : false;
   }

   public LockSlotModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.slotsSetting = new MultiToggleSetting(
         SLOTS_LABEL,
         new SettingOption(SLOT_1_LABEL),
         new SettingOption(SLOT_2_LABEL),
         new SettingOption(SLOT_3_LABEL),
         new SettingOption(SLOT_4_LABEL),
         new SettingOption(SLOT_5_LABEL),
         new SettingOption(SLOT_6_LABEL),
         new SettingOption(SLOT_7_LABEL),
         new SettingOption(SLOT_8_LABEL),
         new SettingOption(SLOT_9_LABEL)
      );
      this.packetSendListener = this::onPacketSend;
      this.addSettings(new Setting[]{this.slotsSetting});
   }

   private void onPacketSend(PacketSendEvent event) {
      if (this.isEnabled() && MC.player != null && event.getPacket() instanceof ServerboundPlayerActionPacket packet) {
         Action action = packet.getAction();
         if (action == Action.DROP_ITEM || action == Action.DROP_ALL_ITEMS) {
            int selectedSlot = MC.player.getInventory().getSelectedSlot();
            if (this.isSlotLocked(selectedSlot)) {
               event.setCancelled(true);
            }
         }
      }
   }
}
