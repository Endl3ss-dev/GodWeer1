package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.util.Util;
import net.minecraft.world.damagesource.DamageTypes;

public class AntiThorsModule extends Module {
   private long сц = 0L;
   private EventListener<PacketReceiveEvent> packetReceiveEventListener = this::Ьф;
   private static final String MODULE_NAME = new String("AntiThors");
   private static final String MODULE_DESCRIPTION = new String("Убирает отбрасывание от шипов при полёте на элитрах");
   private static final long Зо8 = 500L;
   private static final long Зою = -1L;

   public AntiThorsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
   }

   private void Ьф(PacketReceiveEvent var1) {
      if (MC.player != null && MC.level != null) {
         Packet var2 = var1.getPacket();
         long var3 = Util.getMillis();
         if (var2 instanceof ClientboundDamageEventPacket var5 && var5.entityId() == MC.player.getId() && var5.sourceType().is(DamageTypes.THORNS)) {
            this.сц = var3;
            return;
         }

         if (var2 instanceof ClientboundSetEntityMotionPacket var6
            && var6.id() == MC.player.getId()
            && MC.player.isFallFlying()
            && this.сц >= 0L
            && var3 - this.сц <= 500L) {
            var1.setCancelled(true);
            this.сц = -1L;
         }
      }
   }
}
