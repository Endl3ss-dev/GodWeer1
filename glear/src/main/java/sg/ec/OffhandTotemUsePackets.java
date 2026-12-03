package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;

public final class OffhandTotemUsePackets implements MinecraftAccess {
   public static boolean canCreate() {
      if (MC.player != null && MC.level != null && MC.getConnection() != null && MC.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
         ProtocolVersion targetVersion = ClientProtocolVersion.getTargetVersion();
         return targetVersion == null || targetVersion.newerThanOrEqualTo(ProtocolVersion.v1_21);
      } else {
         return false;
      }
   }

   private OffhandTotemUsePackets() {
   }

   public static Packet<?> create(float yaw, float pitch) {
      if (!canCreate()) {
         return null;
      } else {
         BlockStatePredictionHandler prediction = MC.level.getBlockStatePredictionHandler().startPredicting();

         ServerboundUseItemPacket var3;
         try {
            var3 = new ServerboundUseItemPacket(InteractionHand.OFF_HAND, prediction.currentSequence(), yaw, pitch);
         } catch (Throwable var6) {
            if (prediction != null) {
               try {
                  prediction.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         if (prediction != null) {
            prediction.close();
         }

         return var3;
      }
   }
}
