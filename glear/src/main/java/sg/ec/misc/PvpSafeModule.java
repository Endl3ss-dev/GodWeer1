package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.network.protocol.game.ServerboundChatCommandSignedPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import sg.mx.BossHealthOverlayAccessor;

public final class PvpSafeModule extends Module {
   private final EventListener<PlayerTickEvent> playerTickEventListener = this::Б;
   private final EventListener<PacketSendEvent> packetSendEventListener = this::method_36;
   private long 诶;
   private static final String MODULE_NAME = new String("Pvp Safe");
   private static final String MODULE_DESCRIPTION = new String("Во время ПВП блокирует выход с сервера и команды выхода (/hub /limbo /an /anarchy)");
   private static final String с8э = new String("/");
   private static final String с82 = new String("\\s+");
   private static final String с86 = new String("hub");
   private static final String с88 = new String("limbo");
   private static final String с8ю = new String("anarchy");
   private static final String с8м = new String("an");
   private static final String с8ь = new String(".*\\b(hub|limbo|anarchy)\\b.*");
   private static final long с8и = 500L;
   private static final String с8е = new String("pvp");
   private static final String с8М = new String("пвп");

   public static boolean l(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase().trim();
         if (var1.startsWith(с8э)) {
            var1 = var1.substring(1).trim();
         }

         String sx = var1.split(с82, 2)[0];
         return !sx.equals(с86) && !sx.equals(с88) && !sx.equals(с8ю) && !sx.startsWith(с8м) ? var1.matches(с8ь) : true;
      } else {
         return false;
      }
   }

   public static boolean method_42b__boolean() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         PvpSafeModule var0 = DimasikClient.getInstance().getManagers().getModules().getPvpSafe();
         return var0 != null && var0.isEnabled() && var0.method_43d__boolean();
      } else {
         return false;
      }
   }

   private void Б(PlayerTickEvent var1) {
      this.西Ш();
   }

   private boolean method_43d__boolean() {
      this.西Ш();
      return System.currentTimeMillis() - this.诶 < 500L;
   }

   private void method_36(PacketSendEvent var1) {
      if (this.method_43d__boolean()) {
         String var2 = null;
         if (var1.getPacket() instanceof ServerboundChatPacket var3) {
            var2 = var3.message();
         } else if (var1.getPacket() instanceof ServerboundChatCommandSignedPacket var4) {
            var2 = var4.command();
         } else if (var1.getPacket() instanceof ServerboundChatCommandPacket var5) {
            var2 = var5.command();
         }

         if (var2 != null && l(var2)) {
            var1.setCancelled(true);
         }
      }
   }

   private void 西Ш() {
      if (MC.gui.hud != null) {
         for (LerpingBossEvent var2 : ((BossHealthOverlayAccessor)MC.gui.hud.getBossOverlay()).getBossBars().values()) {
            String var3 = var2.getName().getString().toLowerCase();
            if (var3.contains(с8е) || var3.contains(с8М)) {
               this.诶 = System.currentTimeMillis();
               return;
            }
         }
      }
   }

   public PvpSafeModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }
}
