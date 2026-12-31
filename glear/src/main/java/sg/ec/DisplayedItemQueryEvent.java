package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public final class DisplayedItemQueryEvent implements Event {
   public static final DisplayedItemQueryEvent INSTANCE = new DisplayedItemQueryEvent();
   private DisplayedItemQueryEvent.Query query;
   private int slot;
   private ItemStack stack = ItemStack.EMPTY;
   private LivingEntity entity;
   private HumanoidArm arm;

   public void setEntity(LivingEntity entity) {
      this.entity = entity;
   }

   public DisplayedItemQueryEvent queryArmStack(LivingEntity entity, HumanoidArm arm, ItemStack stack) {
      this.query = DisplayedItemQueryEvent.Query.STACK_IN_ARM;
      this.slot = -1;
      this.stack = stack;
      this.entity = entity;
      this.arm = arm;
      return this;
   }

   public DisplayedItemQueryEvent.Query getQuery() {
      return this.query;
   }

   public void setArm(HumanoidArm arm) {
      this.arm = arm;
   }

   private DisplayedItemQueryEvent() {
   }

   public void setStack(ItemStack stack) {
      this.stack = stack;
   }

   public DisplayedItemQueryEvent querySelectedSlot(int slot) {
      this.query = DisplayedItemQueryEvent.Query.SELECTED_SLOT;
      this.slot = slot;
      this.stack = ItemStack.EMPTY;
      this.entity = null;
      this.arm = null;
      return this;
   }

   public LivingEntity getEntity() {
      return this.entity;
   }

   public void setSlot(int slot) {
      this.slot = slot;
   }

   public int getSlot() {
      return this.slot;
   }

   public DisplayedItemQueryEvent queryMainHandStack(LivingEntity entity, ItemStack stack) {
      this.query = DisplayedItemQueryEvent.Query.MAIN_HAND_STACK;
      this.slot = -1;
      this.stack = stack;
      this.entity = entity;
      this.arm = null;
      return this;
   }

   public ItemStack getStack() {
      return this.stack;
   }

   public HumanoidArm getArm() {
      return this.arm;
   }

   public void setQuery(DisplayedItemQueryEvent.Query query) {
      this.query = query;
   }

   public static enum Query {
      SELECTED_SLOT,
      MAIN_HAND_STACK,
      STACK_IN_ARM;
   }
}
