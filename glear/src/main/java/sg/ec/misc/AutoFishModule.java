package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import sg.mx.FishingHookAccessor;

public class AutoFishModule extends Module {
   private final BooleanSetting selectRod;
   private int rodSlot;
   private final FishingCycle cycle;
   private InteractionHand lastHand;
   private final EventListener<PlayerTickEvent> tickListener;
   private static final String MODULE_NAME = new String("AutoFish");
   private static final String MODULE_DESCRIPTION = new String("Автоматизирует процесс рыбалки");
   private static final String SELECT_ROD_LABEL = new String("Автоматически брать удочку");

   @Override
   public void onDisable() {
      this.cycle.reset();
      this.lastHand = null;
      this.rodSlot = -1;
   }

   public AutoFishModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.selectRod = new BooleanSetting(SELECT_ROD_LABEL, true);
      this.rodSlot = -1;
      this.cycle = new FishingCycle();
      this.tickListener = this::onTick;
      this.addSettings(new Setting[]{this.selectRod});
   }

   private void findRod() {
      int bestSlot = -1;
      int bestEnchantmentCount = -1;

      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = MC.player.getInventory().getItem(slot);
         if (stack.is(Items.FISHING_ROD)) {
            int enchantmentCount = EnchantmentHelper.getEnchantmentsForCrafting(stack).entrySet().size();
            if (enchantmentCount > bestEnchantmentCount) {
               bestEnchantmentCount = enchantmentCount;
               bestSlot = slot;
            }
         }
      }

      if (bestSlot != -1) {
         this.rodSlot = bestSlot;
      }
   }

   private void onTick(PlayerTickEvent event) {
      if (MC.player != null && MC.level != null && MC.gameMode != null) {
         if (this.selectRod.getValue() && (this.rodSlot == -1 || !MC.player.getInventory().getItem(this.rodSlot).is(Items.FISHING_ROD))) {
            this.findRod();
         }

         if (this.selectRod.getValue() && this.rodSlot != -1 && MC.player.getInventory().selected != this.rodSlot) {
            MC.player.connection.send(new ServerboundSetCarriedItemPacket(this.rodSlot));
            MC.player.getInventory().selected = this.rodSlot;
         }

         InteractionHand hand = MC.player.getMainHandItem().is(Items.FISHING_ROD)
            ? InteractionHand.MAIN_HAND
            : (MC.player.getOffhandItem().is(Items.FISHING_ROD) ? InteractionHand.OFF_HAND : null);
         if (hand != this.lastHand) {
            this.cycle.reset();
            this.lastHand = hand;
         }

         FishingHook hook = MC.player.fishing;
         if (hook != null && (hook.isRemoved() || hook.getPlayerOwner() != MC.player)) {
            hook = null;
         }

         boolean biting = hook != null && ((FishingHookAccessor)hook).dimasik$isBiting();
         FishingCycle.Action action = this.cycle.update(System.currentTimeMillis(), hook, biting, hand != null);
         if (action != FishingCycle.Action.NONE) {
            MC.gameMode.useItem(MC.player, hand);
         }
      } else {
         this.cycle.reset();
         this.lastHand = null;
      }
   }
}
