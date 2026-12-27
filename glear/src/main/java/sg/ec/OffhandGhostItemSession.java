package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashSet;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class OffhandGhostItemSession implements MinecraftAccess {
   private static OffhandGhostItemSession З;
   private final Set<Object> ч = new HashSet<>();
   private final ActionScheduler actionScheduler = new ActionScheduler();
   private Object Ц;
   private Object field_34;
   private Object я;
   private int ПУ = -1;
   private ItemStack Г = ItemStack.EMPTY;
   private ItemStack т = ItemStack.EMPTY;
   private static final String З6Ы = new String("Легитный");
   private static final String З6诶 = new String("blockghost-offhand");

   private boolean method_31_411() {
      return MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.getConnection() != null
         && MC.player.isAlive()
         && MC.gui.screen() == null
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.inventoryMenu.getCarried().isEmpty();
   }

   public static void Ю(Object var0, boolean var1) {
      if (З == null) {
         if (!var1) {
            return;
         }

         З = new OffhandGhostItemSession();
      }

      if (var1) {
         З.ч.add(var0);
      } else {
         З.ч.remove(var0);
      }
   }

   private void сз() {
      this.Э(() -> {
         if (this.method_31_411() && this.method_31_36() && this.ч.isEmpty() && this.ПУ >= 0) {
            if (ItemStack.matches(MC.player.inventoryMenu.getSlot(this.ПУ).getItem(), this.Г) && ItemStack.matches(MC.player.getOffhandItem(), this.т)) {
               this.actionScheduler.ь(40, this.ПУ);
            }

            this.ПУ = -1;
            this.Г = this.т = ItemStack.EMPTY;
         }
      });
   }

   private boolean method_31_36() {
      return this.Ц == MC.player && this.field_34 == MC.level && this.я == MC.getConnection();
   }

   private void Э(Runnable var1) {
      if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(З6Ы)) {
         this.actionScheduler.З(З6诶, var1, () -> this.actionScheduler.е1());
      } else {
         var1.run();
         this.actionScheduler.е1();
      }
   }

   private void сВ() {
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
      this.Ц = this.field_34 = this.я = null;
      this.ПУ = -1;
      this.Г = this.т = ItemStack.EMPTY;
   }

   private OffhandGhostItemSession() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.ся());
   }

   private void ся() {
      if (this.Ц != null && (!this.method_31_36() || MC.player == null || !MC.player.isAlive())) {
         this.сВ();
      }

      if (this.method_31_411() && this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().isEmpty()) {
         if (this.ПУ >= 0) {
            if (!ItemStack.matches(MC.player.inventoryMenu.getSlot(this.ПУ).getItem(), this.Г) || !ItemStack.matches(MC.player.getOffhandItem(), this.т)) {
               this.сВ();
            } else if (this.ч.isEmpty()) {
               this.сз();
            }
         } else if (!this.ч.isEmpty() && MC.player.getOffhandItem().is(Items.PLAYER_HEAD)) {
            for (int var1 = 9; var1 <= 44; var1++) {
               if (MC.player.inventoryMenu.getSlot(var1).getItem().is(Items.TOTEM_OF_UNDYING)) {
                  this.Ц = MC.player;
                  this.field_34 = MC.level;
                  this.я = MC.getConnection();
                  int var2 = var1;
                  this.Э(
                     () -> {
                        if (this.method_31_411()
                           && this.method_31_36()
                           && !this.ч.isEmpty()
                           && this.ПУ < 0
                           && MC.player.getOffhandItem().is(Items.PLAYER_HEAD)
                           && MC.player.inventoryMenu.getSlot(var2).getItem().is(Items.TOTEM_OF_UNDYING)) {
                           this.Г = MC.player.getOffhandItem().copy();
                           this.т = MC.player.inventoryMenu.getSlot(var2).getItem().copy();
                           this.ПУ = var2;
                           this.actionScheduler.ь(40, this.ПУ);
                        }
                     }
                  );
                  return;
               }
            }
         }
      }
   }
}
