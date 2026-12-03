package sg.ec.movement;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.item.Items;

public class SpearBoostModule extends Module {
   private final KeybindSetting keybindSetting;
   private final SliderSetting strengthSetting;
   private final SliderSetting elytraStrengthSetting;
   private final ActionScheduler actionScheduler;
   private boolean 必ъ;
   private boolean 必Л;
   private int Шы;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private static final String MODULE_NAME = new String("SpearBoost");
   private static final String MODULE_DESCRIPTION = new String("Бустит при использовании копья");
   private static final String ЩЭ西 = new String("Бинд");
   private static final String ЩЭК = new String("Сила");
   private static final float ЩЭ弟 = 9.0F;
   private static final float ЩЭО = 40.0F;
   private static final String ЩЭВ = new String("Сила на элитре");
   private static final float ЩЭЬ = 12.0F;
   private static final float ЩЭУ = 40.0F;
   private static final String ЩЭб = new String("spear");

   public void ы(InputKeyEvent var1) {
      if (var1.getKeyCode() == this.keybindSetting.getValue() && var1.getAction() == 1 && MC.gui.screen() == null) {
         this.必ъ = true;
      }
   }

   private void ък() {
      int var1 = InventoryActions.findBestChestplateSlot();
      if (var1 < 0) {
         var1 = TrackedInventoryActions.findItemMenuSlot(Items.AIR);
         if (var1 < 0) {
            return;
         }
      }

      int var2 = var1;
      Runnable var3 = () -> {
         if (TrackedInventoryActions.isHotbarMenuSlot(var2)) {
            this.actionScheduler.Е(TrackedInventoryActions.toInventorySlot(var2), 6);
         } else {
            this.actionScheduler.Е(this.actionScheduler.Яе(), var2);
            this.actionScheduler.Е(this.actionScheduler.Яе(), 6);
            this.actionScheduler.Е(this.actionScheduler.Яе(), var2);
         }

         this.actionScheduler.е1();
         this.Шы = var2;
      };
      Runnable var4 = () -> {
         int var1x = this.Шы;
         if (TrackedInventoryActions.isHotbarMenuSlot(var1x)) {
            this.actionScheduler.Е(TrackedInventoryActions.toInventorySlot(var1x), 6);
         } else {
            this.actionScheduler.Е(this.actionScheduler.Яе(), var1x);
            this.actionScheduler.Е(this.actionScheduler.Яе(), 6);
            this.actionScheduler.Е(this.actionScheduler.Яе(), var1x);
         }

         this.actionScheduler.е1();
         this.必Л = true;
         this.Шы = -1;
      };
      this.actionScheduler.method_36(ЩЭб, 1, var3, var4);
   }

   public void з(MovementInputEvent var1) {
      if (this.必Л && !MC.player.isFallFlying()) {
         for (int var2 = 0; (float)var2 < this.elytraStrengthSetting.getValue(); var2++) {
            SilentPacketSender.sendSilently(new ServerboundPlayerActionPacket(Action.STAB, BlockPos.ZERO, Direction.DOWN));
         }

         var1.setJumping(true);
         this.必Л = false;
      }
   }

   public void у必(PlayerTickEvent var1) {
      if (this.必ъ) {
         if (MC.player.isFallFlying()) {
            this.ък();
         } else {
            for (int var2 = 0; (float)var2 < this.strengthSetting.getValue(); var2++) {
               SilentPacketSender.send(new ServerboundPlayerActionPacket(Action.STAB, BlockPos.ZERO, Direction.DOWN));
            }
         }

         this.必ъ = false;
      }
   }

   public SpearBoostModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.keybindSetting = new KeybindSetting(ЩЭ西);
      this.strengthSetting = new SliderSetting(ЩЭК, 9.0F, 0.0F, 40.0F).withStep(1.0F);
      this.elytraStrengthSetting = new SliderSetting(ЩЭВ, 12.0F, 0.0F, 40.0F).withStep(1.0F);
      this.actionScheduler = new ActionScheduler();
      this.必ъ = false;
      this.必Л = false;
      this.Шы = -1;
      this.playerTickEventListener = this::у必;
      this.movementInputEventListener = this::з;
      this.inputKeyEventListener = this::ы;
      this.addSettings(new Setting[]{this.keybindSetting, this.strengthSetting, this.elytraStrengthSetting});
   }
}
