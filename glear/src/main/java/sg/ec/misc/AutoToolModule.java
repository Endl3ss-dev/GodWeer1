package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;

public class AutoToolModule extends Module {
   private final ModeSetting modeSetting;
   private int savedSlot;
   private int toolSlot;
   private LocalPlayer slotOwner;
   private boolean hiddenSelection;
   private boolean active;
   private boolean externallyControlled;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<BlockDamageEvent> damageListener;
   private final EventListener<DisplayedItemQueryEvent> displayedItemListener;
   private static final String MODULE_NAME = new String("AutoTool");
   private static final String MODULE_DESCRIPTION = new String("Автоматически берет в руку лучший инструмент для ломания блока");
   private static final String MODE_LABEL = new String("Режим");
   private static final String NORMAL_OPTION = new String("Обычный");
   private static final String HIDDEN_OPTION = new String("Скрытый");
   private static final String HIDDEN_RESTORE_MODE = new String("Скрытый");
   private static final String HIDDEN_SAVE_MODE = new String("Скрытый");

   @Override
   public void onEnable() {
      this.active = true;
   }

   public boolean beginExternalControl() {
      if (this.active && MC.player != null && MC.level != null) {
         this.externallyControlled = true;
         return true;
      } else {
         return false;
      }
   }

   private void restoreSlot() {
      if (this.savedSlot != -1 && MC.player != null && this.slotOwner == MC.player && MC.player.getInventory().getSelectedSlot() == this.toolSlot) {
         MC.player.getInventory().setSelectedSlot(this.savedSlot);
      }

      this.clearSlotState();
   }

   public void endExternalControl() {
      if (this.externallyControlled) {
         this.externallyControlled = false;
         this.restoreSlot();
      }
   }

   private void clearSlotState() {
      this.savedSlot = -1;
      this.toolSlot = -1;
      this.slotOwner = null;
      this.hiddenSelection = false;
   }

   public boolean isExternallyControlled() {
      return this.externallyControlled;
   }

   @Override
   public void onDisable() {
      this.active = false;
      this.externallyControlled = false;
      this.restoreSlot();
   }

   private void onBlockDamage(BlockDamageEvent event) {
      if (event.getPhase() == BlockDamageEvent.Phase.START && !event.isCancelled() && (this.externallyControlled || this.shouldAutoSelect())) {
         this.selectBestTool(event.getBlockState());
      }
   }

   private void selectBestTool(BlockState state) {
      if (this.slotOwner != MC.player || this.toolSlot != -1 && MC.player.getInventory().getSelectedSlot() != this.toolSlot) {
         this.clearSlotState();
      }

      if (this.savedSlot != -1 && this.hiddenSelection != this.modeSetting.is(HIDDEN_RESTORE_MODE)) {
         this.restoreSlot();
      }

      int bestSlot = CrystalCombatMath.findBestToolSlot(state);
      if (bestSlot < 0) {
         this.restoreSlot();
      } else {
         int selectedSlot = MC.player.getInventory().getSelectedSlot();
         if (this.savedSlot == -1) {
            if (bestSlot == selectedSlot) {
               return;
            }

            this.savedSlot = selectedSlot;
            this.slotOwner = MC.player;
            this.hiddenSelection = this.modeSetting.is(HIDDEN_SAVE_MODE);
         }

         MC.player.getInventory().setSelectedSlot(bestSlot);
         this.toolSlot = bestSlot;
      }
   }

   public void selectExternalTool(BlockState state) {
      if (this.externallyControlled && MC.player != null) {
         this.selectBestTool(state);
      }
   }

   public AutoToolModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.modeSetting = new ModeSetting(MODE_LABEL, new SettingOption(NORMAL_OPTION), new SettingOption(HIDDEN_OPTION));
      this.savedSlot = -1;
      this.toolSlot = -1;
      this.tickListener = this::onPlayerTick;
      this.damageListener = this::onBlockDamage;
      this.displayedItemListener = this::onDisplayedItemQuery;
      this.addSettings(new Setting[]{this.modeSetting});
   }

   private boolean shouldAutoSelect() {
      return MC.player != null
         && MC.level != null
         && MC.player.isAlive()
         && MC.gui.screen() == null
         && !MC.player.isUsingItem()
         && MC.options.keyAttack.isDown();
   }

   public void onPlayerTick(PlayerTickEvent event) {
      if (!this.externallyControlled) {
         if (!this.shouldAutoSelect()) {
            this.restoreSlot();
         } else {
            if (MC.hitResult instanceof BlockHitResult blockHit && blockHit.getType() == Type.BLOCK) {
               this.selectBestTool(MC.level.getBlockState(blockHit.getBlockPos()));
               return;
            }

            this.restoreSlot();
         }
      }
   }

   private void onDisplayedItemQuery(DisplayedItemQueryEvent event) {
      if (this.hiddenSelection && this.savedSlot >= 0 && MC.player != null && this.slotOwner == MC.player) {
         switch (event.getQuery()) {
            case SELECTED_SLOT:
               event.setSlot(this.savedSlot);
               break;
            case MAIN_HAND_STACK:
               if (event.getEntity() == MC.player) {
                  event.setStack(MC.player.getInventory().getItem(this.savedSlot));
               }
               break;
            case STACK_IN_ARM:
               if (event.getEntity() == MC.player && event.getArm() == MC.player.getMainArm()) {
                  event.setStack(MC.player.getInventory().getItem(this.savedSlot));
               }
         }
      }
   }
}
