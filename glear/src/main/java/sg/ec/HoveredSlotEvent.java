package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;

public class HoveredSlotEvent implements Event {
   private final AbstractContainerScreen<?> screen;
   private final Slot slot;
   private final Runnable quickMoveAction;

   public Slot getSlot() {
      return this.slot;
   }

   public AbstractContainerScreen<?> getScreen() {
      return this.screen;
   }

   public HoveredSlotEvent(AbstractContainerScreen<?> screen, Slot slot, Runnable quickMoveAction) {
      this.screen = screen;
      this.slot = slot;
      this.quickMoveAction = quickMoveAction;
   }

   public void quickMove() {
      this.quickMoveAction.run();
   }
}
