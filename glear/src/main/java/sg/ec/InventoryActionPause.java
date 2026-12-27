package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;

public class InventoryActionPause implements MinecraftAccess {
   private static Object Ь;
   private final PlayerTickTimer playerTickTimer = new PlayerTickTimer();
   private InventoryActionPause.PauseState З = InventoryActionPause.PauseState.ACTIVE;

   public InventoryActionPause.ActionResult к(Runnable var1, boolean var2) {
      return this.к(var1, DimasikClient.getInstance().getManagers().getModules().getGuiMove().getStopTicksSetting().getValue().intValue());
   }

   public void 必O() {
      this.З = InventoryActionPause.PauseState.ACTIVE;
   }

   public static synchronized boolean Ц(Object var0) {
      if (var0 == null) {
         return false;
      } else {
         if (Ь == null) {
            Ь = var0;
         }

         return Ь == var0;
      }
   }

   private static synchronized boolean Oл() {
      return Ь != null;
   }

   public InventoryActionPause.PauseState method_43a__eYvdMTnTPHFgdfN5_LMMClTTsSU8iSWKn_1p8axv9() {
      return this.З;
   }

   public InventoryActionPause.ActionResult к(Runnable var1, int var2) {
      if (Oл()) {
         return InventoryActionPause.ActionResult.WAIT;
      } else {
         KeyMapping[] var3 = new KeyMapping[]{
            MC.options.keyUp, MC.options.keyDown, MC.options.keyLeft, MC.options.keyRight, MC.options.keyJump, MC.options.keySprint
         };

         for (KeyMapping var7 : var3) {
            var7.setDown(false);
         }

         DimasikClient.getInstance().getManagers().getModules().getGuiMove().з(true);
         if (!FlightMovementHelper.method_37_42d()) {
            if (this.З == InventoryActionPause.PauseState.ACTIVE) {
               var1.run();
               this.playerTickTimer.reset();
               this.З = InventoryActionPause.PauseState.WAIT;
            }

            if (var2 <= 0 || this.playerTickTimer.hasElapsed(var2 - 1)) {
               DimasikClient.getInstance().getManagers().getModules().getGuiMove().з(false);
               if (MC.gui.screen() == null) {
                  MC.player.connection.send(new ServerboundContainerClosePacket(0));

                  for (KeyMapping var12 : var3) {
                     boolean var8 = InputConstants.isKeyDown(MC.getWindow(), var12.key.getValue());
                     var12.setDown(var8);
                  }
               }

               this.З = InventoryActionPause.PauseState.ACTIVE;
               return InventoryActionPause.ActionResult.SUCCESS;
            }
         } else {
            this.playerTickTimer.reset();
         }

         return InventoryActionPause.ActionResult.WAIT;
      }
   }

   public static synchronized void Н(Object var0) {
      if (Ь == var0) {
         Ь = null;
      }
   }

   public static enum ActionResult {
      ERROR,
      SUCCESS,
      WAIT;
   }

   public static enum PauseState {
      WAIT,
      ACTIVE;
   }
}
