package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class AutoThrowModule extends Module {
   private static final String 必衣 = "Автоматический";
   private static final String 必Х = null;
   private static final long Н9 = 0L;
   private final ModeSetting modeSetting;
   private final KeybindSetting keybindSetting;
   private final SliderSetting targetHealthSetting;
   private final SliderSetting distanceSetting;
   private final InventoryActionPause а;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private AutoThrowModule.ThrowPhase З;
   private int 必ы;
   private int 必ш;
   private int 必ц;
   private int ПЕ;
   private boolean ай;
   private boolean аЯ;
   private long Нк;
   private static final String MODULE_NAME = new String("Auto Throw");
   private static final String MODULE_DESCRIPTION = new String("Автоматически бросает взрывное зелье исцеления");
   private static final String хрИ = new String("Режим");
   private static final String хр9 = new String("Автоматический");
   private static final String хрк = new String("По бинду");
   private static final String хр3 = new String("Кнопка");
   private static final String хр衣 = new String("Здоровье цели");
   private static final float хрХ = 15.0F;
   private static final float хр1 = 20.0F;
   private static final float хрн = 0.5F;
   private static final String хр_ = new String("Дистанция");
   private static final float хр0 = 3.0F;
   private static final float хру = 6.0F;
   private static final float хрI = 0.1F;
   private static final String хры = new String("По бинду");
   private static final String хрш = new String("Автоматический");
   private static final long хрц = 5000000000L;
   private static final String хГЕ = new String("В инвентаре нет взрывного зелья исцеления.");
   private static final double хГЗ = 0.15;
   private static final String хГН = new String("Автоматический");
   private static final String хГЩ = new String("Автоматический");
   private static final String хГа = new String("По бинду");

   private boolean method_5f(LivingEntity var1) {
      return var1.isUsingItem() && var1.getTicksUsingItem() >= 10 && !var1.getUseItem().is(Items.SPLASH_POTION) && this.о(var1.getUseItem());
   }

   @Override
   public void onDisable() {
      this.Цл(true);
   }

   private void Ца(boolean var1) {
      if (this.ПЫ() && MC.gui.screen() == null && this.З == AutoThrowModule.ThrowPhase.IDLE) {
         int var2 = this.бЬ();
         if (var2 < 0) {
            if (var1) {
               ChatMessages.show(хГЕ);
            }
         } else {
            this.必ы = var2;
            this.必ш = MC.player.getInventory().getSelectedSlot();
            this.ай = var2 < 9;
            this.аЯ = false;
            this.必ц = 0;
            this.ПЕ = 0;
            this.З = AutoThrowModule.ThrowPhase.EQUIP;
         }
      }
   }

   private void ЦЦ(int var1) {
      if (var1 >= 0 && var1 <= 8 && MC.player.getInventory().getSelectedSlot() != var1) {
         MC.player.getInventory().selected = var1;
         MC.player.connection.send(new ServerboundSetCarriedItemPacket(var1));
      }
   }

   private boolean method_37(LivingEntity var1) {
      Vec3 var2 = MC.player.getEyePosition();
      Vec3 var3 = var2.add(MC.player.getViewVector(1.0F).scale((double)(this.distanceSetting.getValue() + 1.0F)));
      AABB var4 = var1.getBoundingBox().inflate(0.15);
      return var4.contains(var2) || var4.clip(var2, var3).isPresent();
   }

   private void щп() {
      if (this.ай) {
         this.ЦЦ(this.必ы);
         this.必ц = 1;
         this.З = AutoThrowModule.ThrowPhase.THROW;
      } else if (this.а.к(() -> {
         MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, this.必ы, 8, ContainerInput.SWAP, MC.player);
         this.аЯ = true;
      }, true) == InventoryActionPause.ActionResult.SUCCESS) {
         this.ЦЦ(8);
         this.必ц = 1;
         this.З = AutoThrowModule.ThrowPhase.THROW;
      }
   }

   private void щ西() {
      if (++this.ПЕ > 60 || MC.player.isDeadOrDying()) {
         this.Цл(true);
      } else if (this.必ц > 0) {
         this.必ц--;
      } else {
         switch (this.З) {
            case EQUIP:
               this.щп();
               break;
            case THROW:
               this.щс();
               break;
            case RESTORE:
               this.щЧ();
         }
      }
   }

   public AutoThrowModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.modeSetting = new ModeSetting(хрИ, new SettingOption(хр9), new SettingOption(хрк));
      this.keybindSetting = new KeybindSetting(хр3, () -> this.modeSetting.is(хГа));
      this.targetHealthSetting = new SliderSetting(хр衣, 15.0F, 1.0F, 20.0F).withStep(0.5F).visibleWhen(() -> this.modeSetting.is(хГЩ));
      this.distanceSetting = new SliderSetting(хр_, 3.0F, 1.0F, 6.0F).withStep(0.1F).visibleWhen(() -> this.modeSetting.is(хГН));
      this.а = new InventoryActionPause();
      this.playerTickEventListener = this::Цл;
      this.inputKeyEventListener = this::method_35;
      this.З = AutoThrowModule.ThrowPhase.IDLE;
      this.必ы = -1;
      this.必ш = -1;
      this.addSettings(new Setting[]{this.modeSetting, this.keybindSetting, this.targetHealthSetting, this.distanceSetting});
   }

   @Override
   public void onEnable() {
      this.Нк = 0L;
      this.Цл(false);
   }

   private void method_35(InputKeyEvent var1) {
      if (this.modeSetting.is(хры)
         && var1.getAction() == 1
         && this.keybindSetting.getValue() >= 0
         && var1.getKeyCode() == this.keybindSetting.getValue()
         && MC.gui.screen() == null) {
         this.Ца(true);
      }
   }

   private void Цл(PlayerTickEvent var1) {
      if (!this.ПЫ()) {
         this.Цл(false);
      } else if (this.З != AutoThrowModule.ThrowPhase.IDLE) {
         this.щ西();
      } else if (this.modeSetting.is(хрш) && MC.gui.screen() == null && System.nanoTime() - this.Нк >= 5000000000L) {
         LivingEntity var2 = DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r();
         if (var2 instanceof Player
            && var2.isAlive()
            && this.method_5f(var2)
            && !(EntityHealthUtils.getHealth(var2) + var2.getAbsorptionAmount() >= this.targetHealthSetting.getValue())
            && !(MC.player.distanceTo(var2) > this.distanceSetting.getValue())
            && this.method_37(var2)) {
            this.Ца(false);
         }
      }
   }

   private boolean Ч(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && var1.is(Items.SPLASH_POTION) && this.о(var1);
   }

   private boolean о(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         PotionContents var2 = (PotionContents)var1.get(DataComponents.POTION_CONTENTS);
         if (var2 == null) {
            return false;
         } else {
            for (MobEffectInstance var4 : var2.getAllEffects()) {
               if (var4.getEffect().equals(MobEffects.INSTANT_HEALTH)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void щЧ() {
      if (!this.аЯ) {
         this.ЦЦ(this.必ш);
         this.Цл(false);
      } else if (this.а.к(() -> MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, this.必ы, 8, ContainerInput.SWAP, MC.player), true)
         == InventoryActionPause.ActionResult.SUCCESS) {
         this.аЯ = false;
         this.ЦЦ(this.必ш);
         this.Цл(false);
      }
   }

   private int бЬ() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (this.Ч(MC.player.getInventory().getItem(var1))) {
            return var1;
         }
      }

      for (int var2 = 9; var2 < 36; var2++) {
         if (this.Ч(MC.player.getInventory().getItem(var2))) {
            return var2;
         }
      }

      return -1;
   }

   private void щс() {
      if (!this.Ч(MC.player.getInventory().getSelectedItem())) {
         this.Цл(true);
      } else {
         MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         this.Нк = System.nanoTime();
         this.必ц = 1;
         this.З = AutoThrowModule.ThrowPhase.RESTORE;
      }
   }

   private boolean ПЫ() {
      return MC.player != null && MC.level != null && MC.gameMode != null && MC.getConnection() != null;
   }

   private void Цл(boolean var1) {
      if (var1 && this.ПЫ()) {
         if (this.аЯ && this.必ы >= 9) {
            MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, this.必ы, 8, ContainerInput.SWAP, MC.player);
         }

         this.ЦЦ(this.必ш);
      }

      this.а.必O();
      this.З = AutoThrowModule.ThrowPhase.IDLE;
      this.必ы = -1;
      this.必ш = -1;
      this.必ц = 0;
      this.ПЕ = 0;
      this.ай = false;
      this.аЯ = false;
   }

   private static enum ThrowPhase {
      IDLE,
      EQUIP,
      THROW,
      RESTORE;
   }
}
