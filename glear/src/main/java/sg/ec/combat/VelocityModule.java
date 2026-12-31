package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;

public class VelocityModule extends Module {
   private final BooleanSetting affectCrystalsSetting;
   private final MultiToggleSetting conditionsSetting;
   private final EventListener<PacketReceiveEvent> packetReceiveListener;
   private static final String MODULE_NAME = new String("Velocity");
   private static final String MODULE_DESCRIPTION = new String("Отключает откидывание");
   private static final String AFFECT_CRYSTALS_LABEL = new String("Работать на крисы");
   private static final String CONDITIONS_LABEL = new String("Работать");
   private static final String ELYTRA_OPTION = new String("Элитра");
   private static final String GROUND_OPTION = new String("Земля");
   private static final String WATER_OPTION = new String("Вода");
   private static final String ELYTRA_SELECTION = new String("Элитра");
   private static final String WATER_SELECTION = new String("Вода");
   private static final String GROUND_SELECTION = new String("Земля");

   public void onPacketReceive(PacketReceiveEvent event) {
      if (MC.player != null
         && !BotWorldContexts.isBackgroundContext()
         && event.getPacket() instanceof ClientboundSetEntityMotionPacket packet
         && this.matchesConditions()
         && packet.id() == MC.player.getId()) {
         event.setCancelled(true);
      }
   }

   public boolean shouldCancelCrystalKnockback() {
      return this.isEnabled() && this.affectCrystalsSetting.getValue() && this.matchesConditions();
   }

   private boolean matchesConditions() {
      if (MC.player != null && MC.level != null && !BotWorldContexts.isBackgroundContext()) {
         boolean elytraSelected = MC.player.isFallFlying() && this.conditionsSetting.isSelected(ELYTRA_SELECTION);
         boolean waterSelected = MC.player.isInWater() && this.conditionsSetting.isSelected(WATER_SELECTION);
         return elytraSelected || waterSelected || this.conditionsSetting.isSelected(GROUND_SELECTION);
      } else {
         return false;
      }
   }

   public VelocityModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.affectCrystalsSetting = new BooleanSetting(AFFECT_CRYSTALS_LABEL, false);
      this.conditionsSetting = new MultiToggleSetting(
         CONDITIONS_LABEL, new SettingOption(ELYTRA_OPTION), new SettingOption(GROUND_OPTION), new SettingOption(WATER_OPTION)
      );
      this.packetReceiveListener = this::onPacketReceive;
      this.addSettings(new Setting[]{this.conditionsSetting, this.affectCrystalsSetting});
   }
}
