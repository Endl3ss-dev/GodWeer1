package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.phys.BlockHitResult;

public final class GuiFixRWModule extends Module {
   private static GuiFixRWModule field_41d__GuiFixRWModule_gd1mmx;
   private BlockHitResult field_417__BlockHitResult_vdbjlb;
   private BlockHitResult field_41d__BlockHitResult_vdbjlb;
   private InteractionHand с = InteractionHand.MAIN_HAND;
   private InteractionHand х;
   private AbstractContainerMenu field_417__AbstractContainerMenu_11i7wgq;
   private AbstractContainerMenu field_41d__AbstractContainerMenu_11i7wgq;
   private Object field_37;
   private Object l;
   private int 必б;
   private int 必С = -1000;
   private int 必д;
   private int 必И;
   private int 必9 = -1;
   private int 必к = -1;
   private boolean аЛ;
   private boolean аO;
   private final EventListener<PacketSendEvent> packetSendEventListener = var1 -> {
      if (!var1.isCancelled() && this.必И == 0 && var1.getPacket() instanceof ServerboundUseItemOnPacket var2) {
         this.field_417__BlockHitResult_vdbjlb = var2.getHitResult();
         this.с = var2.getHand();
         this.必С = this.必б;
      }
   };
   private final EventListener<PlayerTickEvent> playerTickEventListener = var1 -> {
      this.必б++;
      if (MC.player != null && MC.level != null && MC.gameMode != null && (this.field_37 == null || this.field_37 == MC.level)) {
         AbstractContainerMenu var2 = MC.player.containerMenu;
         if (this.必И == 1) {
            if (var2 != MC.player.inventoryMenu || MC.gui.screen() != null) {
               this.method_37_435();
            } else if (this.必б >= this.必д) {
               this.必И = 2;
               this.必д = this.必б + 40;
               MC.gameMode.useItemOn(MC.player, this.х, this.field_41d__BlockHitResult_vdbjlb);
            }
         } else if (this.必И == 2) {
            if (var2 != MC.player.inventoryMenu) {
               if (var2.getType() != this.l) {
                  this.method_37_435();
                  return;
               }

               this.field_41d__AbstractContainerMenu_11i7wgq = this.field_417__AbstractContainerMenu_11i7wgq = var2;
               this.必И = 3;
               this.必д = this.必б + 2;
            } else if (this.必б >= this.必д) {
               this.method_37_435();
            }
         } else if (this.必И == 3) {
            if (var2 != this.field_41d__AbstractContainerMenu_11i7wgq) {
               this.method_37_435();
            } else if (this.必б >= this.必д) {
               this.аЛ = true;

               try {
                  if (this.аO) {
                     for (int sx = 0; sx < var2.slots.size(); sx++) {
                        Slot sxx = var2.getSlot(sx);
                        if (sxx.container == MC.player.getInventory() && sxx.getContainerSlot() == this.必к && sxx.hasItem()) {
                           this.method_430__void(var2.containerId, sx, 0, ContainerInput.PICKUP);
                           break;
                        }
                     }
                  } else if (this.必9 >= 0
                     && this.必9 < var2.slots.size()
                     && (var2.getSlot(this.必9).hasItem() || !MC.player.getInventory().getItem(this.必к).isEmpty())) {
                     this.method_430__void(var2.containerId, this.必9, this.必к, ContainerInput.SWAP);
                  }
               } finally {
                  this.аЛ = false;
                  this.必И = 0;
                  this.必9 = this.必к = -1;
                  this.аO = false;
               }
            }
         } else if (var2 != this.field_417__AbstractContainerMenu_11i7wgq) {
            this.field_417__AbstractContainerMenu_11i7wgq = var2;
            this.field_41d__AbstractContainerMenu_11i7wgq = null;
            this.field_41d__BlockHitResult_vdbjlb = null;
            if (var2 != MC.player.inventoryMenu
               && this.field_417__BlockHitResult_vdbjlb != null
               && this.必б - this.必С <= 40
               && MC.level
                     .getBlockState(this.field_417__BlockHitResult_vdbjlb.getBlockPos())
                     .getMenuProvider(MC.level, this.field_417__BlockHitResult_vdbjlb.getBlockPos())
                  != null) {
               this.field_41d__AbstractContainerMenu_11i7wgq = var2;
               this.field_41d__BlockHitResult_vdbjlb = this.field_417__BlockHitResult_vdbjlb;
               this.х = this.с;
               this.field_37 = MC.level;
               this.l = var2.getType();
            }
         }
      } else {
         this.method_37_435();
      }
   };
   private static final String MODULE_NAME = new String("GuiFixRW");
   private static final String MODULE_DESCRIPTION = new String("Исправляет выброс предметов из открытых контейнеров");

   private void method_37_435() {
      this.必И = 0;
      this.field_41d__AbstractContainerMenu_11i7wgq = this.field_417__AbstractContainerMenu_11i7wgq = null;
      this.field_417__BlockHitResult_vdbjlb = this.field_41d__BlockHitResult_vdbjlb = null;
      this.field_37 = this.l = null;
      this.必9 = this.必к = -1;
      this.аЛ = this.аO = false;
   }

   public GuiFixRWModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      field_41d__GuiFixRWModule_gd1mmx = this;
   }

   @Override
   public void onDisable() {
      this.method_37_435();
   }

   private boolean method_430__boolean(int var1, int var2, int var3, ContainerInput var4) {
      if (this.аЛ
         || MC.player == null
         || MC.gameMode == null
         || this.field_41d__AbstractContainerMenu_11i7wgq == null
         || MC.player.containerMenu != this.field_41d__AbstractContainerMenu_11i7wgq
         || this.field_41d__BlockHitResult_vdbjlb == null
         || var1 != this.field_41d__AbstractContainerMenu_11i7wgq.containerId) {
         return false;
      } else if (this.必И != 0) {
         return true;
      } else {
         boolean var5;
         if (var4 == ContainerInput.THROW
            && var2 >= 0
            && var2 < this.field_41d__AbstractContainerMenu_11i7wgq.slots.size()
            && this.field_41d__AbstractContainerMenu_11i7wgq.getCarried().isEmpty()) {
            Slot var8 = this.field_41d__AbstractContainerMenu_11i7wgq.getSlot(var2);
            if (!var8.hasItem() || !var8.mayPickup(MC.player)) {
               return false;
            }

            var5 = var3 == 1;
            if (var8.container == MC.player.getInventory()) {
               this.必к = var8.getContainerSlot();
               if (this.必к < 0 || this.必к >= 36) {
                  return false;
               }
            } else {
               this.必к = -1;

               for (int var9 = 0; var9 < 9; var9++) {
                  if (MC.player.getInventory().getItem(var9).isEmpty()) {
                     this.必к = var9;
                     break;
                  }
               }

               if (this.必к < 0) {
                  int var10 = MC.player.getInventory().getSelectedSlot();
                  if (!var8.mayPlace(MC.player.getInventory().getItem(var10))) {
                     return false;
                  }

                  this.必к = var10;
               }

               this.必9 = var2;
               this.method_430__void(var1, var2, this.必к, ContainerInput.SWAP);
               if (MC.player.getInventory().getItem(this.必к).isEmpty()) {
                  return true;
               }
            }
         } else {
            if (var4 != ContainerInput.PICKUP || var2 != -999 || this.field_41d__AbstractContainerMenu_11i7wgq.getCarried().isEmpty()) {
               return false;
            }

            this.必к = -1;

            for (int var6 = 0; var6 < this.field_41d__AbstractContainerMenu_11i7wgq.slots.size(); var6++) {
               Slot var7 = this.field_41d__AbstractContainerMenu_11i7wgq.getSlot(var6);
               if (var7.container == MC.player.getInventory() && !var7.hasItem() && var7.getContainerSlot() < 36) {
                  this.必к = var7.getContainerSlot();
                  this.method_430__void(var1, var6, 0, ContainerInput.PICKUP);
                  break;
               }
            }

            if (this.必к < 0) {
               return false;
            }

            this.аO = true;
            var5 = var3 == 0;
         }

         MC.player.closeContainer();
         this.method_430__void(MC.player.inventoryMenu.containerId, this.必к < 9 ? 36 + this.必к : this.必к, var5 ? 1 : 0, ContainerInput.THROW);
         this.必И = 1;
         this.必д = this.必б + 2;
         return true;
      }
   }

   private void method_430__void(int var1, int var2, int var3, ContainerInput var4) {
      boolean var5 = this.аЛ;
      this.аЛ = true;

      try {
         MC.gameMode.handleContainerInput(var1, var2, var3, var4, MC.player);
      } finally {
         this.аЛ = var5;
      }
   }

   public static boolean ж(int var0, int var1, int var2, ContainerInput var3) {
      return field_41d__GuiFixRWModule_gd1mmx != null
         && field_41d__GuiFixRWModule_gd1mmx.isEnabled()
         && field_41d__GuiFixRWModule_gd1mmx.method_430__boolean(var0, var1, var2, var3);
   }
}
