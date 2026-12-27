package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.player.Player;

public final class HotbarSlotLease implements MinecraftAccess {
   private static final HotbarSlotLease INSTANCE = new HotbarSlotLease();
   private int initialSlot = -1;
   private int leasedSlot = -1;
   private int slotChangeTick = -1;
   private Player player;
   private Object owner;

   private static void selectAndSynchronize(int slot) {
      if (MC.player.getInventory().getSelectedSlot() != slot) {
         MC.player.getInventory().setSelectedSlot(slot);
      }

      if (DimasikClient.getInstance().getServices().getOutgoingPlayerState().getSelectedSlot() != slot) {
         MC.gameMode.ensureHasSentCarriedItem();
      }
   }

   public boolean transfer(Object currentOwner, Object nextOwner) {
      if (currentOwner != null && nextOwner != null && this.owner == currentOwner && MC.player != null && MC.player == this.player) {
         this.owner = nextOwner;
         return true;
      } else {
         return false;
      }
   }

   public boolean acquire(int slot, boolean waitForNextTick) {
      return this.acquire(this, slot, waitForNextTick);
   }

   public void release(Object owner) {
      if (owner != null && this.owner == owner) {
         if (this.initialSlot != -1
            && MC.player != null
            && MC.player == this.player
            && MC.gameMode != null
            && MC.player.getInventory().getSelectedSlot() == this.leasedSlot
            && this.initialSlot != this.leasedSlot) {
            selectAndSynchronize(this.initialSlot);
         }

         this.clear();
      }
   }

   private void clear() {
      this.initialSlot = this.leasedSlot = this.slotChangeTick = -1;
      this.player = null;
      this.owner = null;
   }

   public boolean isOwnedBy(Object owner) {
      return this.owner == owner && MC.player != null && MC.player == this.player;
   }

   public boolean acquire(Object owner, int slot, boolean waitForNextTick) {
      if (owner != null && MC.player != null && MC.gameMode != null && slot >= 0 && slot <= 8) {
         if (this.player != MC.player) {
            this.clear();
         }

         int selectedSlot = MC.player.getInventory().getSelectedSlot();
         int sentSlot = DimasikClient.getInstance().getServices().getOutgoingPlayerState().getSelectedSlot();
         if (this.owner == null) {
            this.initialSlot = selectedSlot;
         }

         this.owner = owner;
         this.player = MC.player;
         this.leasedSlot = slot;
         boolean slotChanged = selectedSlot != slot || sentSlot != slot;
         if (slotChanged) {
            this.slotChangeTick = MC.player.tickCount;
            selectAndSynchronize(slot);
         }

         return !waitForNextTick || MC.player.tickCount > this.slotChangeTick;
      } else {
         return false;
      }
   }

   public static HotbarSlotLease getInstance() {
      return INSTANCE;
   }

   public void release() {
      this.release(this);
   }
}
