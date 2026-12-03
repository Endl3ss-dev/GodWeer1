package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;

public final class ShieldBreakActions implements MinecraftAccess {
   private static final String LEGIT_MODE = new String("Легитный");
   private static final String HOTBAR_ACTION_KEY = new String("breaker");
   private static final String INVENTORY_ACTION_KEY = new String("breaker");
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");
   private static final ActionScheduler scheduler = new ActionScheduler();
   private static int axeMenuSlot = -1;

   private static boolean findAxeForTarget(LivingEntity target) {
      if (isUsingShield(target)) {
         axeMenuSlot = TrackedInventoryActions.findAxeMenuSlot();
      }

      return axeMenuSlot >= 0;
   }

   private ShieldBreakActions() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }

   public static boolean tryBreakShield(LivingEntity target) {
      if (!findAxeForTarget(target)) {
         return false;
      } else {
         if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(LEGIT_MODE)) {
            scheduleAttack(target);
         } else {
            attackImmediately(target);
         }

         return true;
      }
   }

   private static void scheduleAttack(LivingEntity target) {
      int slot = axeMenuSlot;
      if (TrackedInventoryActions.isHotbarMenuSlot(slot)) {
         scheduler.З(HOTBAR_ACTION_KEY, 1, () -> {
            TrackedInventoryActions.sendSelectedSlot(TrackedInventoryActions.toInventorySlot(slot));
            scheduler.е1();
            MC.gameMode.attack(MC.player, target);
            MC.player.swing(InteractionHand.MAIN_HAND);
         }, new Runnable[]{() -> {
            TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
            scheduler.е1();
         }});
      } else {
         scheduler.З(INVENTORY_ACTION_KEY, 1, () -> {
            scheduler.Е(scheduler.Яе(), slot);
            scheduler.е1();
            TrackedInventoryActions.sendSelectedSlot(scheduler.Яе());
            MC.gameMode.attack(MC.player, target);
            MC.player.swing(InteractionHand.MAIN_HAND);
         }, new Runnable[]{() -> {
            scheduler.Е(scheduler.Яе(), slot);
            scheduler.е1();
            TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
         }});
      }

      axeMenuSlot = -1;
   }

   private static void attackImmediately(LivingEntity target) {
      if (TrackedInventoryActions.isHotbarMenuSlot(axeMenuSlot)) {
         TrackedInventoryActions.sendSelectedSlot(TrackedInventoryActions.toInventorySlot(axeMenuSlot));
         MC.gameMode.attack(MC.player, target);
         MC.player.swing(InteractionHand.MAIN_HAND);
         TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
      } else {
         scheduler.Е(scheduler.Яе(), axeMenuSlot);
         scheduler.е1();
         TrackedInventoryActions.sendSelectedSlot(scheduler.Яе());
         MC.gameMode.attack(MC.player, target);
         MC.player.swing(InteractionHand.MAIN_HAND);
         scheduler.Е(scheduler.Яе(), axeMenuSlot);
         scheduler.е1();
         TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
      }

      axeMenuSlot = -1;
   }

   private static boolean isUsingShield(LivingEntity target) {
      return target.getUseItem().getItem() == Items.SHIELD;
   }
}
