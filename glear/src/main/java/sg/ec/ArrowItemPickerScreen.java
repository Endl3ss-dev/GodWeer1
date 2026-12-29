package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import sg.ec.compat.KeyEvent;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;

public final class ArrowItemPickerScreen extends InventoryScreen {
   private final ArrowSwapModule module;
   private final int entryIndex;
   private final ArrowWheelScreen parent;
   private final int activationKey;

   @Override
   public boolean keyReleased(int keyCode, int scancode, int modifiers) {
      return this.keyReleasedOriginalCompat(new sg.ec.compat.KeyEvent(keyCode, scancode, 0, modifiers));
   }

   public boolean keyReleasedOriginalCompat(KeyEvent event) {
      if (event.key() == this.activationKey) {
         this.minecraft.setScreen(null);
         return true;
      } else {
         return super.keyReleased(event.key(), event.scancode(), event.modifiers());
      }
   }

   protected void slotClicked(Slot slot, int slotId, int button, ClickType input) {
      if (slot != null
         && slot.container == this.minecraft.player.getInventory()
         && slot.getContainerSlot() >= 0
         && slot.getContainerSlot() < 36
         && slot.hasItem()
         && ArrowSwapModule.isArrow(slot.getItem())) {
         this.module.setEntry(this.entryIndex, slot.getItem());
         this.minecraft.setScreen(this.parent);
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
      this.minecraft.setScreen(this.parent);
   }
}
