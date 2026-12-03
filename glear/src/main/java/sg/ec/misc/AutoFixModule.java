package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;

public final class AutoFixModule extends Module {
   private final BooleanSetting sendHealCommandSetting;
   private final BooleanSetting sendFeedCommandSetting;
   private long lastCommandMillis;
   private final EventListener<PacketReceiveEvent> packetReceiveListener;
   private static final String MODULE_NAME = new String("AutoFix");
   private static final String MODULE_DESCRIPTION = new String("Чинит предметы после окончания PVP режима");
   private static final String HEAL_LABEL = new String("Писать /heal");
   private static final String FEED_LABEL = new String("Писать /feed");
   private static final String ANTI_RELOG_MARKER = new String("антирелог");
   private static final String PVP_ENDED_LATIN_MARKER = new String("pvp режим закончился");
   private static final String PVP_ENDED_CYRILLIC_MARKER = new String("пвп режим закончился");
   private static final long COMMAND_COOLDOWN_MILLIS = 1000L;
   private static final String FIX_COMMAND = new String("/fix all");
   private static final String HEAL_COMMAND = new String("/heal");
   private static final String FEED_COMMAND = new String("/feed");

   public AutoFixModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.sendHealCommandSetting = new BooleanSetting(HEAL_LABEL, false) {
         {
            Objects.requireNonNull(AutoFixModule.this);
         }

         public void setValue(Boolean var1) {
            super.setValue(var1);
            if (Boolean.TRUE.equals(var1) && AutoFixModule.this.sendFeedCommandSetting != null) {
               AutoFixModule.this.sendFeedCommandSetting.setValue(Boolean.valueOf(false));
            }
         }
      };
      this.sendFeedCommandSetting = new BooleanSetting(FEED_LABEL, false) {
         {
            Objects.requireNonNull(AutoFixModule.this);
         }

         public void setValue(Boolean var1) {
            super.setValue(var1);
            if (Boolean.TRUE.equals(var1)) {
               AutoFixModule.this.sendHealCommandSetting.setValue(Boolean.valueOf(false));
            }
         }
      };
      this.packetReceiveListener = event -> {
         if (!event.isCancelled() && MC.player != null && MC.level != null && event.getPacket() instanceof ClientboundSystemChatPacket packet) {
            String message = ClientTextFormatting.plainComponent(packet.content()).toLowerCase(Locale.ROOT);
            if (message.contains(ANTI_RELOG_MARKER) && (message.contains(PVP_ENDED_LATIN_MARKER) || message.contains(PVP_ENDED_CYRILLIC_MARKER))) {
               ClientPacketListener connection = MC.getConnection();
               MC.execute(() -> {
                  if (this.isEnabled() && MC.player != null && MC.getConnection() == connection) {
                     long nowMillis = System.currentTimeMillis();
                     if (nowMillis - this.lastCommandMillis >= 1000L) {
                        this.lastCommandMillis = nowMillis;
                        ChatMessages.sendText(FIX_COMMAND);
                        if (this.sendHealCommandSetting.getValue()) {
                           ChatMessages.sendText(HEAL_COMMAND);
                        } else if (this.sendFeedCommandSetting.getValue()) {
                           ChatMessages.sendText(FEED_COMMAND);
                        }
                     }
                  }
               });
            }
         }
      };
      this.addSettings(new Setting[]{this.sendHealCommandSetting, this.sendFeedCommandSetting});
   }

   @Override
   public void onEnable() {
      this.lastCommandMillis = 0L;
   }
}
