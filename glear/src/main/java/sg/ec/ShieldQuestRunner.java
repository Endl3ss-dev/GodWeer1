package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class ShieldQuestRunner implements MinecraftAccess {
   private static final int рт = 32;
   private static final int рА = 0;
   private static final int рг = 0;
   private static final int рЖ = 0;
   private static final int рЭ = 0;
   private static final String ЗКШ = new String("§aКвест выполнен §7— Щиты");
   private static final int рЙ = 0;
   private ShieldQuestRunner.CraftPhase З = ShieldQuestRunner.CraftPhase.IDLE;
   private int рФ;
   private int рЮ;
   private BlockPos field_34;
   private BotNavigationFacade botNavigationFacade;
   private boolean П诶;
   private Runnable Э;
   private Runnable Й;
   private static final String ЗКР = new String("скрафтить");
   private static final String ЗКз = new String("щит");
   private static final String ЗКр = new String("не выполнено");
   private static final String ЗКГ = new String("выполнено");
   private static final String ЗКт = new String("выполнено");
   private static final String ЗКА = new String("не выполнено");
   private static final String ЗКг = new String("§aКвест выполнен §7— Щиты");
   private static final String ЗКЖ = new String("выполнено");
   private static final String ЗКЭ = new String("скрафтить");
   private static final String ЗКЙ = new String("щит");
   private static final String ЗКФ = new String("не выполнено");
   private static final String ЗКЮ = new String("выполнено");
   private static final String ЗКъ = new String("щит");
   private static final String ЗКЛ = new String("/spawn");
   private static final String ЗКщ = new String("Нет дубовых брёвен для досок");
   private static final float ЗКO = 32.0F;
   private static final double ЗКТ = 0.5;
   private static final double ЗКЧ = 0.5;
   private static final double ЗКв = 0.5;
   private static final double ЗКж = 16.0;
   private static final String ЗК7 = new String("Нет досок или железного слитка для щита");
   private static final String ЗКЯ = new String("скрафтить");
   private static final double ЗКl = 2.0;
   private static final double ЗКо = 0.5;
   private static final double ЗКЪ = 0.5;
   private static final double ЗКй = 0.5;
   private static final String ЗКЦ = new String("щит");
   private static final int[] Б = new int[]{1, 3, 4, 6, 8};

   private void фI() {
      if (!BotTaskContext.stop()) {
         BotNavigationFacade var1 = this.method_41d__x9Q0Kd2hVnY8zBNv_10qgqdo();
         if (var1 != null) {
            try {
               var1.getGoals().setGoal(null);
               var1.getPathing().stop();
            } catch (Exception var3) {
            }
         }
      }
   }

   private void method_36_5f(String var1) {
      BotTaskContext.log("§c" + var1);
      this.фI();
      this.З = ShieldQuestRunner.CraftPhase.IDLE;
      if (this.Й != null) {
         this.Й.run();
      }
   }

   public void Г(Runnable var1, Runnable var2) {
      this.ф衣();
      this.Э = var1;
      this.Й = var2;
      this.З = ShieldQuestRunner.CraftPhase.SPAWN;
      this.рФ = 2;
   }

   private BotNavigationFacade method_41d__x9Q0Kd2hVnY8zBNv_10qgqdo() {
      if (this.botNavigationFacade == null && MC.player != null) {
         this.botNavigationFacade = BotNavigationFacade.create().forPlayer(MC.player);
      }

      return this.botNavigationFacade;
   }

   public void ф衣() {
      this.фI();
      CraftingInventoryHelper.resetFillState();
      this.З = ShieldQuestRunner.CraftPhase.IDLE;
      this.рФ = 0;
      this.рЮ = 0;
      this.field_34 = null;
      this.П诶 = false;
   }

   private boolean 诶у() {
      AbstractContainerMenu var1 = MC.player.containerMenu;
      this.фб();
      if (this.ц(Items.IRON_INGOT) == -1) {
         return false;
      } else if (this.ю(Items.OAK_PLANKS) < Б.length) {
         return false;
      } else {
         for (int var5 : Б) {
            int var6 = this.ц(Items.OAK_PLANKS);
            if (var6 == -1) {
               return false;
            }

            this.э(var6, 0);
            this.э(var5, 1);
            CraftingInventoryHelper.returnCarriedItem(var1, Items.OAK_PLANKS, 10, 45);
         }

         int var7 = this.ц(Items.IRON_INGOT);
         if (var7 == -1) {
            return false;
         } else {
            this.э(var7, 0);
            this.э(5, 1);
            CraftingInventoryHelper.returnCarriedItem(var1, Items.IRON_INGOT, 10, 45);
            return !var1.getSlot(0).getItem().isEmpty() || var1.getSlot(5).getItem().getItem() == Items.IRON_INGOT;
         }
      }
   }

   public boolean 诶т() {
      return this.З != ShieldQuestRunner.CraftPhase.IDLE && this.З != ShieldQuestRunner.CraftPhase.DONE;
   }

   private void ф弟() {
      this.фI();
      this.П诶 = false;
      this.З = ShieldQuestRunner.CraftPhase.DONE;
      if (this.Э != null) {
         this.Э.run();
      }

      this.З = ShieldQuestRunner.CraftPhase.IDLE;
   }

   private void э(int var1, int var2) {
      this.Ж(var1, var2, ContainerInput.PICKUP);
   }

   private int ю(Item var1) {
      AbstractContainerMenu var2 = MC.player.containerMenu;
      int var3 = 0;

      for (int var4 = 10; var4 <= 45; var4++) {
         ItemStack var5 = var2.getSlot(var4).getItem();
         if (!var5.isEmpty() && var5.getItem() == var1) {
            var3 += var5.getCount();
         }
      }

      return var3;
   }

   private void Ж(int var1, int var2, ContainerInput var3) {
      if (MC.player != null && MC.player.containerMenu != null) {
         InventoryMenuActions.clickSlot(MC.player.containerMenu, var1, var2, var3);
      }
   }

   public static boolean Кн(String var0) {
      return var0.contains(ЗКЯ) && var0.contains(ЗКЦ);
   }

   private boolean КЙ(String var1) {
      return !var1.contains(ЗКФ) && var1.contains(ЗКЮ) ? var1.contains(ЗКъ) : false;
   }

   public void method_36_42c(String var1) {
      if (this.诶т()) {
         if (this.КЙ(var1)) {
            BotTaskContext.log(ЗКШ);
            this.фР();
         } else if (var1.contains(ЗКР) && var1.contains(ЗКз) && !var1.contains(ЗКр) && !var1.contains(ЗКГ)) {
            this.П诶 = true;
         } else if (this.П诶 && var1.contains(ЗКт) && !var1.contains(ЗКА)) {
            this.П诶 = false;
            BotTaskContext.log(ЗКг);
            this.фР();
         } else if (!var1.contains(ЗКЖ) && (!var1.contains(ЗКЭ) || !var1.contains(ЗКЙ))) {
            this.П诶 = false;
         }
      }
   }

   private void method_44e__void(BlockPos var1) {
      if (!BotTaskContext.comeWithin(var1, 2.0)) {
         BotNavigationFacade var2 = this.method_41d__x9Q0Kd2hVnY8zBNv_10qgqdo();
         if (var2 != null) {
            var2.getGoals().comeWithin(new BotNavigationFacade.GoalWithin(var1, 2));
         }
      }
   }

   private boolean 诶П() {
      AbstractContainerMenu var1 = MC.player.containerMenu;
      this.фб();
      int var2 = this.ц(Items.OAK_LOG);
      if (var2 == -1) {
         return false;
      } else {
         this.э(var2, 0);
         this.э(1, 1);
         CraftingInventoryHelper.returnCarriedItem(var1, Items.OAK_LOG, 10, 45);
         int var3 = this.ц(Items.OAK_LOG);
         if (var3 != -1) {
            this.э(var3, 0);
            this.э(2, 1);
            CraftingInventoryHelper.returnCarriedItem(var1, Items.OAK_LOG, 10, 45);
         }

         if (var1.getSlot(0).getItem().isEmpty()) {
            return false;
         } else {
            for (int var4 = 0; var4 < 8 && !var1.getSlot(0).getItem().isEmpty(); var4++) {
               this.Ж(0, 1, ContainerInput.QUICK_MOVE);
            }

            this.фб();
            return true;
         }
      }
   }

   public void фИ() {
      if (this.诶т() && MC.player != null) {
         if (this.рФ > 0) {
            this.рФ--;
         } else {
            switch (this.З) {
               case SPAWN:
                  BotTaskContext.sendCommand(ЗКЛ);
                  this.З = ShieldQuestRunner.CraftPhase.FIND_TABLE;
                  this.рФ = 40;
                  break;
               case FIND_TABLE:
                  this.field_34 = BotTaskContext.findNearestBlock(32.0F, Blocks.CRAFTING_TABLE);
                  if (this.field_34 == null) {
                     this.рФ = 20;
                     return;
                  }

                  this.З = ShieldQuestRunner.CraftPhase.PATH_TABLE;
                  this.рФ = 2;
                  break;
               case PATH_TABLE:
                  if (this.field_34 == null) {
                     this.З = ShieldQuestRunner.CraftPhase.FIND_TABLE;
                     return;
                  }

                  if (MC.player.distanceToSqr((double)this.field_34.getX() + 0.5, (double)this.field_34.getY() + 0.5, (double)this.field_34.getZ() + 0.5)
                     <= 16.0) {
                     this.фI();
                     this.З = ShieldQuestRunner.CraftPhase.OPEN_TABLE;
                     this.рФ = 5;
                     return;
                  }

                  this.method_44e__void(this.field_34);
                  this.рФ = 10;
                  break;
               case OPEN_TABLE:
                  if (MC.player.containerMenu instanceof CraftingMenu) {
                     this.З = ShieldQuestRunner.CraftPhase.CRAFT_PLANKS;
                     this.рФ = 3;
                     return;
                  }

                  if (this.field_34 == null) {
                     this.З = ShieldQuestRunner.CraftPhase.FIND_TABLE;
                     return;
                  }

                  this.й(this.field_34);
                  this.рФ = 10;
                  break;
               case CRAFT_PLANKS:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = ShieldQuestRunner.CraftPhase.OPEN_TABLE;
                     this.рФ = 5;
                     return;
                  }

                  if (this.ю(Items.OAK_PLANKS) >= 16) {
                     this.З = ShieldQuestRunner.CraftPhase.PLACE_SHIELD;
                     this.рФ = 2;
                     return;
                  }

                  if (!this.诶П()) {
                     if (this.ю(Items.OAK_PLANKS) > 0) {
                        this.З = ShieldQuestRunner.CraftPhase.PLACE_SHIELD;
                        this.рФ = 2;
                        return;
                     }

                     this.method_36_5f(ЗКщ);
                     return;
                  }

                  if (CraftingInventoryHelper.consolidateCraftingInventory()) {
                     this.рФ = 1;
                     return;
                  }

                  this.рФ = 2;
                  break;
               case PLACE_SHIELD:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = ShieldQuestRunner.CraftPhase.OPEN_TABLE;
                     this.рФ = 5;
                     return;
                  }

                  if (!this.诶у()) {
                     if (this.ю(Items.OAK_LOG) > 0) {
                        this.З = ShieldQuestRunner.CraftPhase.CRAFT_PLANKS;
                        this.рФ = 2;
                        return;
                     }

                     this.method_36_5f(ЗК7);
                     return;
                  }

                  CraftingInventoryHelper.resetFillState();
                  this.З = ShieldQuestRunner.CraftPhase.FILL_INV;
                  this.рФ = 2;
                  break;
               case FILL_INV:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = ShieldQuestRunner.CraftPhase.OPEN_TABLE;
                     return;
                  }

                  if (CraftingInventoryHelper.fillFreeSlots(Items.OAK_PLANKS, Items.IRON_INGOT, Items.OAK_LOG, Items.SHIELD)) {
                     this.рФ = 1;
                     return;
                  }

                  this.З = ShieldQuestRunner.CraftPhase.CRAFT_SPAM;
                  this.рФ = 3;
                  break;
               case CRAFT_SPAM:
                  if (!(MC.player.containerMenu instanceof CraftingMenu)) {
                     this.З = ShieldQuestRunner.CraftPhase.OPEN_TABLE;
                     this.рФ = 5;
                     return;
                  }

                  if (!MC.player.containerMenu.getSlot(0).getItem().isEmpty() && !MC.player.containerMenu.getSlot(5).getItem().isEmpty()) {
                     if (!CraftingInventoryHelper.isCraftingInventoryFull()) {
                        CraftingInventoryHelper.resetFillState();
                        this.З = ShieldQuestRunner.CraftPhase.FILL_INV;
                        this.рФ = 1;
                        return;
                     }

                     for (int var1 = 0; var1 < 12; var1++) {
                        this.Ж(0, 1, ContainerInput.QUICK_MOVE);
                     }

                     this.рФ = 1;
                     break;
                  }

                  if (!this.诶у()) {
                     if (this.ю(Items.OAK_PLANKS) < 6 && this.ю(Items.OAK_LOG) > 0) {
                        this.фб();
                        this.З = ShieldQuestRunner.CraftPhase.CRAFT_PLANKS;
                        this.рФ = 2;
                        return;
                     }

                     this.рФ = 20;
                     return;
                  }

                  this.рФ = 2;
                  return;
               case CLEANUP:
                  if (CraftingInventoryHelper.isCraftingMenuOpen()) {
                     if (this.рЮ <= 10) {
                        if (CraftingInventoryHelper.quickMoveCraftingSlot(this.рЮ)) {
                           this.рЮ++;
                           this.рФ = 1;
                           return;
                        }

                        this.рЮ = 11;
                     }

                     if (CraftingInventoryHelper.consolidateCraftingInventory()) {
                        this.рФ = 1;
                        return;
                     }
                  } else if (CraftingInventoryHelper.consolidatePlayerInventory()) {
                     this.рФ = 1;
                     return;
                  }

                  CraftingInventoryHelper.resetClickTracker();
                  this.З = ShieldQuestRunner.CraftPhase.CLEANUP_CLOSE;
                  this.рФ = 1;
                  break;
               case CLEANUP_CLOSE:
                  this.фж();
                  if (MC.player.containerMenu != MC.player.inventoryMenu) {
                     this.рФ = 2;
                     return;
                  }

                  this.ф弟();
            }
         }
      }
   }

   private void й(BlockPos var1) {
      Vec3 var2 = new Vec3((double)var1.getX() + 0.5, (double)var1.getY() + 0.5, (double)var1.getZ() + 0.5);
      BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
      MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, var3);
      MC.player.swing(InteractionHand.MAIN_HAND);
   }

   private void фб() {
      AbstractContainerMenu var1 = MC.player.containerMenu;

      for (int var2 = 1; var2 <= 9; var2++) {
         if (!var1.getSlot(var2).getItem().isEmpty()) {
            this.Ж(var2, 0, ContainerInput.QUICK_MOVE);
         }
      }
   }

   private void фж() {
      if (MC.player != null && MC.player.containerMenu != MC.player.inventoryMenu) {
         MC.player.closeContainer();
      }
   }

   public void фс() {
      this.фI();
      this.З = ShieldQuestRunner.CraftPhase.IDLE;
      this.П诶 = false;
   }

   private void фР() {
      this.П诶 = false;
      this.фI();
      this.рЮ = 0;
      CraftingInventoryHelper.resetClickTracker();
      this.З = ShieldQuestRunner.CraftPhase.CLEANUP;
      this.рФ = 1;
   }

   private int ц(Item var1) {
      AbstractContainerMenu var2 = MC.player.containerMenu;

      for (int var3 = 10; var3 <= 45; var3++) {
         ItemStack var4 = var2.getSlot(var3).getItem();
         if (!var4.isEmpty() && var4.getItem() == var1) {
            return var3;
         }
      }

      return -1;
   }

   public static enum CraftPhase {
      IDLE,
      SPAWN,
      FIND_TABLE,
      PATH_TABLE,
      OPEN_TABLE,
      CRAFT_PLANKS,
      PLACE_SHIELD,
      FILL_INV,
      CRAFT_SPAM,
      CLEANUP,
      CLEANUP_CLOSE,
      DONE;
   }
}
