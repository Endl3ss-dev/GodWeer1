package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundPlayerRotationPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.combat.CrystalAuraModule;
import sg.ec.DimasikClient;

@Mixin({ClientPacketListener.class})
public class ClientPacketForcedRotationMixin {
   @Inject(
      method = {"handleRotatePlayer"},
      at = {@At("HEAD")}
   )
   private void onServerForcedRotation(ClientboundPlayerRotationPacket packet, CallbackInfo callback) {
      Minecraft client = Minecraft.getInstance();
      if (client.player != null) {
         CrystalAuraModule module = DimasikClient.getInstance().getManagers().getModules().getCrystalAura();
         if (module != null && module.isEnabled()) {
            module.Ш必(client.player.tickCount);
         }
      }
   }
}
