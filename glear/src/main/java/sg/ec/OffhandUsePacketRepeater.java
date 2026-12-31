package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;

public final class OffhandUsePacketRepeater implements MinecraftAccess {
   public static void Х(PacketSendEvent var0) {
      if (!var0.isCancelled() && MC.player != null && MC.level != null && var0.getPacket() instanceof ServerboundUseItemOnPacket var1) {
         InteractionHand sx = var1.getHand() == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
         if (MC.player.getItemInHand(sx).isEmpty() || MC.player.getItemInHand(sx).is(Items.TOTEM_OF_UNDYING)) {
            var0.setCancelled(true);
            SilentPacketSender.sendSilently(new ServerboundUseItemOnPacket(sx, var1.getHitResult(), var1.getSequence()));

            for (int sxx = 0; sxx < 8; sxx++) {
               Н(var1, sx);
            }

            Н(var1, var1.getHand());
         }
      }
   }

   private static void Н(ServerboundUseItemOnPacket var0, InteractionHand var1) {
      BlockStatePredictionHandler var2 = MC.level.getBlockStatePredictionHandler().startPredicting();

      try {
         SilentPacketSender.sendSilently(new ServerboundUseItemOnPacket(var1, var0.getHitResult(), var2.currentSequence()));
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }
   }

   private OffhandUsePacketRepeater() {
   }

   public static void С(PacketSendEvent var0) {
      if (!var0.isCancelled() && MC.player != null && MC.level != null && var0.getPacket() instanceof ServerboundUseItemPacket var1) {
         InteractionHand var11 = var1.getHand() == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
         if (MC.player.getItemInHand(var11).isEmpty() || MC.player.getItemInHand(var11).is(Items.TOTEM_OF_UNDYING)) {
            var0.setCancelled(true);
            SilentPacketSender.sendSilently(new ServerboundUseItemPacket(var11, var1.getSequence(), var1.getYRot(), var1.getXRot()));

            for (int var3 = 0; var3 < 8; var3++) {
               BlockStatePredictionHandler var4 = MC.level.getBlockStatePredictionHandler().startPredicting();

               try {
                  SilentPacketSender.sendSilently(new ServerboundUseItemPacket(var11, var4.currentSequence(), var1.getYRot(), var1.getXRot()));
               } catch (Throwable var10) {
                  if (var4 != null) {
                     try {
                        var4.close();
                     } catch (Throwable var8) {
                        var10.addSuppressed(var8);
                     }
                  }

                  throw var10;
               }

               if (var4 != null) {
                  var4.close();
               }
            }

            BlockStatePredictionHandler var12 = MC.level.getBlockStatePredictionHandler().startPredicting();

            try {
               SilentPacketSender.sendSilently(new ServerboundUseItemPacket(var1.getHand(), var12.currentSequence(), var1.getYRot(), var1.getXRot()));
            } catch (Throwable var9) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var7) {
                     var9.addSuppressed(var7);
                  }
               }

               throw var9;
            }

            if (var12 != null) {
               var12.close();
            }
         }
      }
   }
}
