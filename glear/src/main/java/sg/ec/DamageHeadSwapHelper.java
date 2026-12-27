package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.Item.TooltipContext;

public final class DamageHeadSwapHelper implements MinecraftAccess {
   private final OffhandItemSession swapSession = new OffhandItemSession();
   private long restoreAtNanos;
   private static final long HOLD_NANOS = 165000000L;

   public void restore() {
      this.swapSession.Рй();
   }

   public void update(boolean enabled) {
      if (!enabled || System.nanoTime() >= this.restoreAtNanos) {
         this.swapSession.Рй();
      }
   }

   public void onAttack() {
      if (!BotWorldContexts.isBackgroundContext()
         && MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.gui.screen() == null
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.inventoryMenu.getCarried().isEmpty()
         && !OffhandItemSession.аЧ()) {
         AutoTotemModule autoTotem = DimasikClient.getInstance().getManagers().getModules().getAutoTotem();
         if (!autoTotem.isEnabled() || !autoTotem.method_44f__n72jIvKgwHbQAXtM_1xm4b4g().shouldEquipTotem()) {
            ItemStack offhand = MC.player.getOffhandItem();
            if (!offhand.is(Items.TOTEM_OF_UNDYING) || offhand.isEnchanted()) {
               double maximum = this.damage(offhand);
               ItemStack bestStack = ItemStack.EMPTY;

               for (int slot = 0; slot < 36; slot++) {
                  ItemStack stack = MC.player.getInventory().getItem(slot);
                  if (stack.is(Items.PLAYER_HEAD)) {
                     double damage = this.damage(stack);
                     if (damage > maximum) {
                        maximum = damage;
                        bestStack = stack.copy();
                     }
                  }
               }

               if (!bestStack.isEmpty()) {
                  ItemStack selectedStack = bestStack;
                  if (this.swapSession.Р(var1x -> ItemStack.isSameItemSameComponents(var1x, selectedStack))) {
                     this.restoreAtNanos = System.nanoTime() + 165000000L;
                  }
               }
            }
         }
      }
   }

   private double damage(ItemStack stack) {
      return DamageTooltipParser.maximumDamage(
         stack.getTooltipLines(TooltipContext.of(MC.level), MC.player, TooltipFlag.NORMAL).stream().map(var0 -> var0.getString()).toList()
      );
   }
}
