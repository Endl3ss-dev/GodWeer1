package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;

public final class ArrowItemPickerScreen extends InventoryScreen {
   private final ArrowSwapModule module;
   private final int entryIndex;
   private final ArrowWheelScreen parent;
   private final int activationKey;

   public boolean keyReleased(KeyEvent event) {
      if (event.key() == this.activationKey) {
         this.minecraft.gui.setScreen(null);
         return true;
      } else {
         return super.keyReleased(event);
      }
   }

   protected void slotClicked(Slot slot, int slotId, int button, ContainerInput input) {
      if (slot != null
         && slot.container == this.minecraft.player.getInventory()
         && slot.getContainerSlot() >= 0
         && slot.getContainerSlot() < 36
         && slot.hasItem()
         && ArrowSwapModule.isArrow(slot.getItem())) {
         this.module.setEntry(this.entryIndex, slot.getItem());
         this.minecraft.gui.setScreen(this.parent);
      }
   }

   public ArrowItemPickerScreen(ArrowSwapModule module, int entryIndex, ArrowWheelScreen parent, int activationKey) {
      super(Minecraft.getInstance().player);
      this.module = module;
      this.entryIndex = entryIndex;
      this.parent = parent;
      this.activationKey = activationKey;
   }

   public void onClose() {
      this.minecraft.gui.setScreen(this.parent);
   }
}
