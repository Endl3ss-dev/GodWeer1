package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class HeadSwapModule extends Module {
   private static final int лС = 5;
   private final KeybindSetting keybindSetting;
   private ItemStack Ю;
   private String фЖ;
   private final InventoryActionPause с;
   private boolean хА;
   private int лд;
   private ItemStack ъ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private static final String MODULE_NAME = new String("HeadSwap");
   private static final String MODULE_DESCRIPTION = new String("Свапает добавленный предмет на голову и обратно");
   private static final String З63 = new String("Бинд");
   private static final String З6衣 = new String("Легитный");

   public void з(Identifier var1, String var2) {
      if (var1 != null && BuiltInRegistries.ITEM.containsKey(var1) && var2 != null && !var2.isBlank()) {
         Item var3 = (Item)BuiltInRegistries.ITEM.getValue(var1);
         this.Ю = new ItemStack(var3);
         this.фЖ = var2;
      } else {
         this.вЬ();
      }
   }

   public ItemStack method_35__ItemStack_1batz4a() {
      return this.Ю;
   }

   private int зД() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (MC.player.getInventory().getItem(var1).isEmpty()) {
            return var1 + 36;
         }
      }

      for (int var2 = 9; var2 < 36; var2++) {
         if (MC.player.getInventory().getItem(var2).isEmpty()) {
            return var2;
         }
      }

      return -1;
   }

   public String дф() {
      return this.фЖ;
   }

   private void в0() {
      if (TrackedInventoryActions.isHotbarMenuSlot(this.лд)) {
         if (this.с.к(() -> TrackedInventoryActions.swapWithHotbar(TrackedInventoryActions.toInventorySlot(this.лд), 5), true)
            == InventoryActionPause.ActionResult.SUCCESS) {
            this.лд = -1;
         }
      } else if (this.с.к(this::в6, true) == InventoryActionPause.ActionResult.SUCCESS) {
         this.лд = -1;
      }
   }

   private void н(InputKeyEvent var1) {
      if (MC.gui.screen() == null && this.keybindSetting.getValue() >= 0 && var1.getAction() == 1 && var1.getKeyCode() == this.keybindSetting.getValue()) {
         this.хА = true;
      }
   }

   public void вЬ() {
      this.Ю = ItemStack.EMPTY;
      this.фЖ = "";
      this.ъ = ItemStack.EMPTY;
   }

   private boolean шl() {
      return this.щ(MC.player.getItemBySlot(EquipmentSlot.HEAD));
   }

   private boolean щ(ItemStack var1) {
      return this.шэ() && var1 != null && !var1.isEmpty()
         ? ItemStack.isSameItemSameComponents(var1, this.Ю) || var1.getHoverName().getString().equalsIgnoreCase(this.фЖ)
         : false;
   }

   public boolean э(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         ItemStack var2 = var1.copy();
         var2.setCount(1);
         this.Ю = var2;
         this.фЖ = var1.getHoverName().getString();
         this.ъ = ItemStack.EMPTY;
         return true;
      } else {
         return false;
      }
   }

   private void в6() {
      TrackedInventoryActions.swapWithHotbar(8, this.лд);
      TrackedInventoryActions.swapWithHotbar(8, 5);
      TrackedInventoryActions.swapWithHotbar(8, this.лд);
   }

   private void вА() {
      if (TrackedInventoryActions.isHotbarMenuSlot(this.лд)) {
         TrackedInventoryActions.swapWithHotbar(TrackedInventoryActions.toInventorySlot(this.лд), 5);
      } else {
         this.в6();
      }

      this.лд = -1;
   }

   private void вЪ() {
      if (this.хА) {
         this.хА = false;
         if (this.шэ()) {
            if (this.шl()) {
               this.лд = this.зх();
            } else {
               this.ъ = MC.player.getItemBySlot(EquipmentSlot.HEAD).copy();
               this.лд = this.зЗ();
            }
         }
      }
   }

   public boolean шэ() {
      return this.Ю != null && !this.Ю.isEmpty() && !this.фЖ.isBlank();
   }

   public HeadSwapModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.keybindSetting = new KeybindSetting(З63, -1);
      this.Ю = ItemStack.EMPTY;
      this.фЖ = "";
      this.с = new InventoryActionPause();
      this.лд = -1;
      this.ъ = ItemStack.EMPTY;
      this.playerTickEventListener = this::чх;
      this.inputKeyEventListener = this::н;
      this.addSettings(new Setting[]{this.keybindSetting});
   }

   private static int ь(int var0) {
      return var0 < 9 ? var0 + 36 : var0;
   }

   public Identifier method_415__Identifier_1cexznr() {
      return !this.шэ() ? null : BuiltInRegistries.ITEM.getKey(this.Ю.getItem());
   }

   private int зх() {
      if (!this.ъ.isEmpty()) {
         int var1 = this.в(this.ъ);
         if (var1 >= 0) {
            this.ъ = ItemStack.EMPTY;
            return var1;
         }
      }

      int var2 = this.зД();
      this.ъ = ItemStack.EMPTY;
      return var2;
   }

   private int зЗ() {
      for (int var1 = 0; var1 < MC.player.getInventory().getNonEquipmentItems().size(); var1++) {
         if (this.щ((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(var1))) {
            return ь(var1);
         }
      }

      return -1;
   }

   private void чх(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.gui.screen() == null) {
         this.вЪ();
         if (this.лд >= 0) {
            if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(З6衣)) {
               this.в0();
            } else {
               this.вА();
            }
         }
      }
   }

   @Override
   public void onDisable() {
      this.хА = false;
      this.лд = -1;
      this.ъ = ItemStack.EMPTY;
   }

   private int в(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         for (int var2 = 0; var2 < MC.player.getInventory().getNonEquipmentItems().size(); var2++) {
            ItemStack var3 = (ItemStack)MC.player.getInventory().getNonEquipmentItems().get(var2);
            if (ItemStack.isSameItemSameComponents(var3, var1)) {
               return ь(var2);
            }
         }

         return -1;
      } else {
         return -1;
      }
   }
}
