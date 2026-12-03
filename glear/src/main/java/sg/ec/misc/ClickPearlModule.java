package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;

public class ClickPearlModule extends Module {
   private final KeybindSetting throwKeybindSetting;
   private final ActionScheduler actionScheduler;
   private int Аж;
   private boolean л4;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private static final String MODULE_NAME = new String("ClickPearl");
   private static final String MODULE_DESCRIPTION = new String("Кидает пёрл по бинду");
   private static final String ЕжI = new String("Клавиша бросания");
   private static final String Ежы = new String("Легитный");
   private static final String Ежш = new String("pearl");
   private static final String Ежц = new String("pearl");

   private void йд() {
      if (TrackedInventoryActions.isHotbarMenuSlot(this.Аж)) {
         TrackedInventoryActions.sendSelectedSlot(TrackedInventoryActions.toInventorySlot(this.Аж));
         MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
      } else {
         this.actionScheduler.Е(this.actionScheduler.Яе(), this.Аж);
         TrackedInventoryActions.sendSelectedSlot(this.actionScheduler.Яе());
         MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
         this.actionScheduler.Е(this.actionScheduler.Яе(), this.Аж);
      }
   }

   public ClickPearlModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.throwKeybindSetting = new KeybindSetting(ЕжI, -1);
      this.actionScheduler = new ActionScheduler();
      this.Аж = -1;
      this.л4 = false;
      this.playerTickEventListener = this::Бй;
      this.inputKeyEventListener = this::о;
      this.addSettings(new Setting[]{this.throwKeybindSetting});
   }

   public void о(InputKeyEvent var1) {
      if (MC.gui.screen() == null && var1.getAction() == 1 && var1.getKeyCode() == this.throwKeybindSetting.getValue()) {
         this.л4 = true;
      }
   }

   private boolean ПЮ() {
      if (!this.л4) {
         return false;
      } else {
         this.Аж = TrackedInventoryActions.findItemMenuSlot(Items.ENDER_PEARL);
         this.л4 = false;
         return this.Аж >= 0;
      }
   }

   @Override
   public void onDisable() {
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
   }

   public void Бй(PlayerTickEvent var1) {
      if (this.ПЮ()) {
         if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(Ежы)) {
            this.йБ();
         } else {
            this.йд();
         }
      }
   }

   private void йБ() {
      int var1 = this.Аж;
      if (TrackedInventoryActions.isHotbarMenuSlot(var1)) {
         Runnable var2 = () -> {
            TrackedInventoryActions.sendSelectedSlot(TrackedInventoryActions.toInventorySlot(var1));
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         };
         Runnable var3 = () -> TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
         this.actionScheduler.З(Ежш, 1, var2, new Runnable[]{var3});
      } else {
         Runnable var4 = () -> {
            this.actionScheduler.Е(this.actionScheduler.Яе(), var1);
            this.actionScheduler.е1();
            TrackedInventoryActions.sendSelectedSlot(this.actionScheduler.Яе());
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         };
         Runnable var5 = () -> {
            TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
            this.actionScheduler.Е(this.actionScheduler.Яе(), var1);
            this.actionScheduler.е1();
         };
         this.actionScheduler.method_36(Ежц, 1, var4, var5);
      }
   }
}
