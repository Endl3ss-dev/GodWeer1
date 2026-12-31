package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;
public final class InventoryBlockPlacementController implements MinecraftAccess {
   private final BlockPlacementController З = new BlockPlacementController();
   private boolean Щп;

   public void н8() {
      OffhandGhostItemSession.Ю(this, false);
      this.З.сС();
      this.З.сЖ();
      this.Щп = false;
   }

   public void Е(PacketSendEvent var1) {
      this.З.method_35(var1);
      if (this.Щп) {
         OffhandUsePacketRepeater.Х(var1);
      }
   }

   public boolean Ря() {
      return this.З.НЧ();
   }

   public void Я(MovementInputEvent var1) {
      if (MC.gui.screen() == null && !this.З.Нл() && this.З.必У() >= 0 && !MC.player.isInWater() && !MC.player.isInLava() && !var1.isSneaking()) {
         var1.setJumping(true);
      }
   }

   public void нс() {
      this.З.сЕ();
      OffhandGhostItemSession.Ю(this, true);
   }

   public void нФ() {
      if (MC.gui.screen() != null) {
         this.З.сС();
      } else {
         this.Щп = true;

         try {
            this.З.с诶();
            this.З.со();
         } finally {
            this.Щп = false;
         }
      }
   }
}
