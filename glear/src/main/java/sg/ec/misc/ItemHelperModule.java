package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import org.lwjgl.glfw.GLFW;

public final class ItemHelperModule extends Module {
   private static final String MODULE_NAME = new String("ItemHelper");
   private final KeybindSetting enchantedGoldenAppleSetting;
   private final KeybindSetting goldenAppleSetting;
   private final KeybindSetting chorusFruitSetting;
   private final KeybindSetting autoDebuffKeybindSetting;
   private final List<ItemHelperModule.BoundItem> С;
   private final ActionScheduler actionScheduler;
   private final ElapsedTimer elapsedTimer;
   private final ItemHelperModule.TickBridge field_417__ItemHelperModule_NmNjOe3KDBcs2YIj_iz7gta;
   private ItemHelperModule.UsePhase field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb;
   private LocalPlayer field_445__LocalPlayer_w4tbgu;
   private ClientLevel л;
   private Item Щ;
   private ItemHelperModule.EffectPotions field_417__ItemHelperModule_QFkTuN2H8ljOfphc_giuu3u;
   private int Щ3;
   private int Щ衣;
   private int ЩХ;
   private int Щ1;
   private int Щн;
   private int Щ_;
   private boolean З_;
   private boolean З0;
   private boolean Зу;
   private boolean ЗI;
   private boolean Зы;
   private boolean Зш;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<StartItemUseEvent> startItemUseEventListener;
   private static final String MODULE_DESCRIPTION = new String("Использует предметы и выпивает баффы по удержанию бинда");
   private static final String field_37_427 = new String("Зачарованное золотое яблоко");
   private static final String field_37_432 = new String("Золотое яблоко");
   private static final String field_37_436 = new String("Хорус");
   private static final String field_37_449 = new String("Авто разбафф");
   private static final String field_37_6c = new String("item-helper-equip");
   private static final double field_37_37 = 250.0;
   private static final String field_37_43e = new String("item-helper-restore");
   private static final String field_37_42a = new String("item-helper-equip");
   private static final List<ItemHelperModule.EffectPotions> б = List.of(
      new ItemHelperModule.EffectPotions(MobEffects.STRENGTH, List.of(Potions.STRONG_STRENGTH)),
      new ItemHelperModule.EffectPotions(MobEffects.SPEED, List.of(Potions.STRONG_SWIFTNESS)),
      new ItemHelperModule.EffectPotions(MobEffects.FIRE_RESISTANCE, List.of(Potions.FIRE_RESISTANCE, Potions.LONG_FIRE_RESISTANCE))
   );

   private boolean П(ItemStack var1) {
      return this.З0 ? х(var1, this.field_417__ItemHelperModule_QFkTuN2H8ljOfphc_giuu3u) : var1.is(this.Щ);
   }

   private void РЩ() {
      if (!this.З_) {
         this.Рр();
      } else {
         if (!this.З0) {
            this.Щ衣 = TrackedInventoryActions.findItemMenuSlot(this.Щ);
         } else {
            for (this.Щ衣 = -1; this.Щ1 < б.size(); this.Щ1++) {
               this.field_417__ItemHelperModule_QFkTuN2H8ljOfphc_giuu3u = б.get(this.Щ1);
               MobEffectInstance var1 = this.field_445__LocalPlayer_w4tbgu.getEffect(this.field_417__ItemHelperModule_QFkTuN2H8ljOfphc_giuu3u.effect());
               if (var1 == null || var1.getDuration() < 20) {
                  this.Щ衣 = this.х(this.field_417__ItemHelperModule_QFkTuN2H8ljOfphc_giuu3u);
               }

               if (this.Щ衣 != -1) {
                  break;
               }
            }

            this.Щ = Items.POTION;
         }

         if (this.Щ衣 == -1) {
            this.Рр();
         } else {
            this.ЩХ = this.field_445__LocalPlayer_w4tbgu.getInventory().getSelectedSlot();
            this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.EQUIP;
         }
      }
   }

   private void Рф() {
      if (!this.Зу) {
         this.Рр();
      } else {
         this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.RETURN_QUEUED;
         boolean[] var1 = new boolean[]{false};
         this.actionScheduler.З(field_37_43e, () -> {
            if (this.Йх() && this.Й6()) {
               if (this.ЗI) {
                  TrackedInventoryActions.swapWithHotbar(this.ЩХ, this.Щ衣);
               }

               this.у(this.ЩХ);
               var1[0] = true;
            }
         }, () -> {
            if (!this.Йх()) {
               this.Рр();
            } else {
               this.actionScheduler.е1();
               if (!var1[0]) {
                  this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.RESTORE;
               } else {
                  this.Зу = false;
                  this.ЗI = false;
                  if (this.З0 && this.З_ && this.isEnabled()) {
                     this.Щ1++;
                     this.Щн = 5;
                     this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.FIND;
                  } else {
                     this.Рр();
                  }
               }
            }
         });
      }
   }

   public ItemHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.enchantedGoldenAppleSetting = new KeybindSetting(field_37_427);
      this.goldenAppleSetting = new KeybindSetting(field_37_432);
      this.chorusFruitSetting = new KeybindSetting(field_37_436);
      this.autoDebuffKeybindSetting = new KeybindSetting(field_37_449);
      this.С = List.of(
         new ItemHelperModule.BoundItem(this.enchantedGoldenAppleSetting, Items.ENCHANTED_GOLDEN_APPLE),
         new ItemHelperModule.BoundItem(this.goldenAppleSetting, Items.GOLDEN_APPLE),
         new ItemHelperModule.BoundItem(this.chorusFruitSetting, Items.CHORUS_FRUIT)
      );
      this.actionScheduler = new ActionScheduler();
      this.elapsedTimer = new ElapsedTimer();
      this.field_417__ItemHelperModule_NmNjOe3KDBcs2YIj_iz7gta = new ItemHelperModule.TickBridge();
      this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.IDLE;
      this.Щ3 = -1;
      this.Щ衣 = -1;
      this.ЩХ = -1;
      this.inputKeyEventListener = this::а;
      this.playerTickEventListener = var1 -> this.РЛ();
      this.startItemUseEventListener = var1 -> {
         if (this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb != ItemHelperModule.UsePhase.IDLE) {
            var1.setCancelled(true);
         }
      };
      this.addSettings(new Setting[]{this.enchantedGoldenAppleSetting, this.goldenAppleSetting, this.chorusFruitSetting, this.autoDebuffKeybindSetting});
      this.elapsedTimer.setStartMillis(0L);
      DimasikClient.getInstance().getEventBus().register(this.field_417__ItemHelperModule_NmNjOe3KDBcs2YIj_iz7gta);
   }

   private static boolean х(ItemStack var0, ItemHelperModule.EffectPotions var1) {
      if (var1 != null && var0.is(Items.POTION)) {
         PotionContents var2 = (PotionContents)var0.get(DataComponents.POTION_CONTENTS);
         return var2 != null && var1.potions().stream().anyMatch(var2::is);
      } else {
         return false;
      }
   }

   private int х(ItemHelperModule.EffectPotions var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         if (х(this.field_445__LocalPlayer_w4tbgu.getInventory().getItem(var2), var1)) {
            return var2 < 9 ? var2 + 36 : var2;
         }
      }

      return -1;
   }

   private void РЧ() {
      if (this.Зы) {
         if (this.Йх() && this.field_445__LocalPlayer_w4tbgu.isUsingItem() && this.field_445__LocalPlayer_w4tbgu.getUsedItemHand() == InteractionHand.MAIN_HAND
            )
          {
            MC.gameMode.releaseUsingItem(this.field_445__LocalPlayer_w4tbgu);
         }

         MC.options.keyUse.setDown(false);
         this.Зы = false;
      }
   }

   private boolean Йх() {
      return MC.player == this.field_445__LocalPlayer_w4tbgu
         && MC.level == this.л
         && this.field_445__LocalPlayer_w4tbgu != null
         && this.field_445__LocalPlayer_w4tbgu.isAlive()
         && !this.field_445__LocalPlayer_w4tbgu.isRemoved()
         && MC.gameMode != null;
   }

   private void Р0() {
      this.РЧ();
      this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.WAIT_RELEASE;
   }

   private void Рс() {
      if (this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb != ItemHelperModule.UsePhase.IDLE) {
         this.З_ = false;
         this.РЧ();
         this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().removeIf(var0 -> field_37_42a.equals(var0.ОO()));
         if (this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb != ItemHelperModule.UsePhase.RETURN_QUEUED) {
            this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.RESTORE;
         }

         this.Щн = 0;
      }
   }

   private void у(int var1) {
      this.field_445__LocalPlayer_w4tbgu.getInventory().setSelectedSlot(var1);
      TrackedInventoryActions.sendSelectedSlot(var1);
   }

   private void РЗ() {
      this.РЧ();
      this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.RESTORE;
   }

   private void Рр() {
      this.РЧ();
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
      this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.IDLE;
      this.field_445__LocalPlayer_w4tbgu = null;
      this.л = null;
      this.Щ = null;
      this.field_417__ItemHelperModule_QFkTuN2H8ljOfphc_giuu3u = null;
      this.Щ3 = this.Щ衣 = this.ЩХ = -1;
      this.Щн = this.Щ_ = 0;
      this.З_ = this.З0 = this.Зу = this.ЗI = this.Зш = false;
      Key var1 = MC.options.keyUse.key;
      boolean var2 = MC.gui.screen() == null
         && (
            var1.getType() == Type.MOUSE
               ? GLFW.glfwGetMouseButton(MC.getWindow().handle(), var1.getValue()) == 1
               : var1.getValue() >= 0 && InputConstants.isKeyDown(MC.getWindow(), var1.getValue())
         );
      MC.options.keyUse.setDown(var2);
   }

   private void Рэ() {
      if (this.З_ && this.П(this.field_445__LocalPlayer_w4tbgu.getMainHandItem())) {
         if (!this.Зш) {
            MC.gameMode.useItem(this.field_445__LocalPlayer_w4tbgu, InteractionHand.MAIN_HAND);
            if (this.field_445__LocalPlayer_w4tbgu.isUsingItem()) {
               this.Зы = true;
               this.Зш = true;
               MC.options.keyUse.setDown(true);
            } else if (++this.Щ_ > 40) {
               if (this.З0) {
                  this.РЗ();
               } else {
                  this.Р0();
               }
            }
         } else if (!this.field_445__LocalPlayer_w4tbgu.isUsingItem()) {
            if (this.З0) {
               this.РЗ();
            } else {
               this.Р0();
            }
         } else {
            MC.options.keyUse.setDown(true);
         }
      } else if (this.Зш && this.З0 && this.З_) {
         this.РЗ();
      } else if (this.Зш && this.З_) {
         this.Р0();
      } else {
         this.Рс();
      }
   }

   private void Р必() {
      this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.QUEUED;
      this.actionScheduler
         .З(
            field_37_6c,
            () -> {
               if (this.З_ && this.Йх() && this.Й6() && this.П(this.field_445__LocalPlayer_w4tbgu.inventoryMenu.getSlot(this.Щ衣).getItem())) {
                  if (TrackedInventoryActions.isHotbarMenuSlot(this.Щ衣)) {
                     this.у(TrackedInventoryActions.toInventorySlot(this.Щ衣));
                  } else {
                     TrackedInventoryActions.swapWithHotbar(this.ЩХ, this.Щ衣);
                     this.ЗI = true;
                     this.у(this.ЩХ);
                  }

                  this.Зу = true;
               }
            },
            () -> {
               if (!this.Йх()) {
                  this.Рр();
               } else {
                  this.actionScheduler.е1();
                  if (!this.Зу) {
                     this.Рр();
                  } else {
                     this.Щ_ = 0;
                     this.Зш = false;
                     this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = this.З_ && this.isEnabled()
                        ? ItemHelperModule.UsePhase.USE
                        : ItemHelperModule.UsePhase.RESTORE;
                  }
               }
            }
         );
   }

   private void РЛ() {
      if (this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb != ItemHelperModule.UsePhase.IDLE) {
         if (!this.Йх()) {
            this.Рр();
         } else {
            if (!this.isEnabled() || MC.gui.screen() != null) {
               this.Рс();
            }

            if (this.Й6()) {
               if (this.Щн > 0) {
                  this.Щн--;
               } else {
                  switch (this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb) {
                     case FIND:
                        this.РЩ();
                        break;
                     case EQUIP:
                        this.Р必();
                     case QUEUED:
                     case WAIT_RELEASE:
                     default:
                        break;
                     case USE:
                        this.Рэ();
                        break;
                     case RESTORE:
                        this.Рф();
                  }
               }
            }
         }
      }
   }

   private boolean Й6() {
      return MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.player.isAlive()
         && !MC.player.isSpectator()
         && !MC.player.isRemoved()
         && MC.gui.screen() == null
         && MC.player.containerMenu == MC.player.inventoryMenu
         && MC.player.inventoryMenu.getCarried().isEmpty();
   }

   @Override
   public void onDisable() {
      this.Рс();
   }

   private void х(int var1, Item var2, boolean var3) {
      this.field_445__LocalPlayer_w4tbgu = MC.player;
      this.л = MC.level;
      this.Щ3 = var1;
      this.З_ = true;
      this.Щ = var2;
      this.З0 = var3;
      this.Щ1 = 0;
      this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb = ItemHelperModule.UsePhase.FIND;
   }

   private void а(InputKeyEvent var1) {
      if (var1.getAction() == 0 && var1.getKeyCode() == this.Щ3) {
         this.Рс();
      } else if (var1.getAction() == 1
         && var1.getKeyCode() >= 0
         && this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb == ItemHelperModule.UsePhase.IDLE
         && this.Й6()
         && !MC.player.isUsingItem()
         && this.elapsedTimer.hasElapsed(250.0)) {
         if (this.autoDebuffKeybindSetting.getValue() >= 0 && var1.getKeyCode() == this.autoDebuffKeybindSetting.getValue()) {
            this.х(var1.getKeyCode(), null, true);
         } else {
            for (ItemHelperModule.BoundItem var3 : this.С) {
               if (var3.bind().getValue() >= 0 && var1.getKeyCode() == var3.bind().getValue()) {
                  if (TrackedInventoryActions.findItemMenuSlot(var3.item()) != -1) {
                     this.х(var1.getKeyCode(), var3.item(), false);
                  }
                  break;
               }
            }
         }

         if (this.field_417__ItemHelperModule_srS8d5EQZrWt3sJx_15czeeb != ItemHelperModule.UsePhase.IDLE) {
            this.elapsedTimer.reset();
         }
      }
   }

   private static record BoundItem(KeybindSetting bind, Item item) {
   }

   private static record EffectPotions(Holder<MobEffect> effect, List<Holder<Potion>> potions) {
   }

   private final class TickBridge {
      private final EventListener<PlayerTickEvent> playerTickEventListener;

      private TickBridge() {
         Objects.requireNonNull(ItemHelperModule.this);
         super();
         this.playerTickEventListener = var1x -> {
            if (!ItemHelperModule.this.isEnabled()) {
               ItemHelperModule.this.РЛ();
            }
         };
      }
   }

   private static enum UsePhase {
      IDLE,
      FIND,
      EQUIP,
      QUEUED,
      USE,
      WAIT_RELEASE,
      RESTORE,
      RETURN_QUEUED;
   }
}
