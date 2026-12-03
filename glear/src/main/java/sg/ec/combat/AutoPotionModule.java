package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket;
import net.minecraft.network.protocol.game.ClientboundBossEventPacket.Handler;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.BossEvent.BossBarOverlay;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.AABB;

public final class AutoPotionModule extends Module {
   private final BooleanSetting onlyInCombatSetting;
   private final MultiToggleSetting potionTypesSetting;
   private final RateLimitedRotationStrategy rateLimitedRotationStrategy;
   private final ActionScheduler actionScheduler;
   private final AutoPotionModule.TickBridge field_417__AutoPotionModule_ga9CCiKOPGF1Y0ZC_nz2dd2;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private int Г弟;
   private boolean фэ;
   private boolean ф2;
   private UUID O;
   private AutoPotionModule.PotionUseContext field_417__AutoPotionModule_C_072M3IxsPQTEnehv_9phvpc;
   private final ArrayDeque<Integer> г;
   private static final String MODULE_NAME = new String("Auto Potion");
   private static final String MODULE_DESCRIPTION = new String("Автоматически использует зелья, бросая их под себя");
   private static final String Ло = new String("Только при пвп");
   private static final String ЛЪ = new String("Что кидать?");
   private static final String Лй = new String("Силка");
   private static final String ЛЯ = new String("Скорка");
   private static final String ЛЦ = new String("Огнестойка");
   private static final String Л4 = new String("Исцеление");
   private static final String Ля = new String("Легитный");
   private static final float Л5 = 90.0F;
   private static final float Лэ = 90.0F;
   private static final String Л2 = new String("auto-potion-equip");
   private static final String Л6 = new String("auto-potion-restore");
   private static final String Л8 = new String("Скорка");
   private static final String Лю = new String("Силка");
   private static final String Лм = new String("Огнестойка");
   private static final String Ль = new String("Исцеление");
   private static final double Ли = -0.5;
   private static final String Ле = new String("auto-potion-equip");

   private void у(List<Integer> var1, boolean var2, Holder<MobEffect> var3) {
      if (var2 && !MC.player.hasEffect(var3)) {
         this.у(var1, var3);
      }
   }

   private void method_39_44d(PacketReceiveEvent var1) {
      if (var1.getPacket() instanceof ClientboundBossEventPacket var2) {
         var2.dispatch(new Handler() {
            private static final String ЗАГ = new String("pvp");
            private static final String ЗАт = new String("у вас осталось");

            {
               Objects.requireNonNull(AutoPotionModule.this);
            }

            public void add(UUID var1, Component var2x, float var3, BossBarColor var4, BossBarOverlay var5, boolean var6, boolean var7, boolean var8) {
               String var9 = StringUtil.stripColor(var2x.getString()).toLowerCase(Locale.ROOT);
               if (var9.contains(ЗАГ) || var9.contains(ЗАт)) {
                  AutoPotionModule.this.ф2 = true;
                  AutoPotionModule.this.O = var1;
               }
            }

            public void remove(UUID var1) {
               if (AutoPotionModule.this.O != null && AutoPotionModule.this.O.equals(var1)) {
                  AutoPotionModule.this.ф2 = false;
                  AutoPotionModule.this.O = null;
               }
            }
         });
      }
   }

   private void э0() {
      AutoPotionModule.PotionUseContext var1 = this.field_417__AutoPotionModule_C_072M3IxsPQTEnehv_9phvpc;
      if (!var1.method_32_33() || !MC.player.isAlive()) {
         this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
         this.field_417__AutoPotionModule_C_072M3IxsPQTEnehv_9phvpc = null;
         this.г.clear();
         this.эЙ();
      } else if (this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().isEmpty()) {
         if (!var1.лО) {
            this.field_417__AutoPotionModule_C_072M3IxsPQTEnehv_9phvpc = null;
            if (this.isEnabled() && this.Чэ() && (!this.onlyInCombatSetting.getValue() || this.ф2) && !this.Чз()) {
               while (!this.г.isEmpty()) {
                  int var2 = this.г.removeFirst();
                  if (this.method_39_42e().contains(var2)) {
                     this.method_39_445(var2);
                     return;
                  }
               }
            }

            this.г.clear();
         } else {
            if (this.isEnabled()
               && !var1.лВ
               && this.Чэ()
               && (!this.onlyInCombatSetting.getValue() || this.ф2)
               && !this.Чз()
               && MC.player.getInventory().getSelectedSlot() == var1.必8()
               && ItemStack.isSameItemSameComponents(MC.player.getMainHandItem(), var1.о)
               && var1.АХ++ < 20) {
               if (!this.Чы()) {
                  return;
               }

               MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
               this.Г弟 = 0;
            }

            var1.лВ = true;
            this.эЙ();
            if (this.Чэ()) {
               this.actionScheduler
                  .З(
                     Л6,
                     () -> {
                        if (var1.method_32_33() && this.Чэ()) {
                           if (var1.А3 >= 9) {
                              ItemStack var2x = MC.player.getInventory().getItem(var1.必8());
                              if ((var2x.isEmpty() || ItemStack.isSameItemSameComponents(var2x, var1.о))
                                 && ItemStack.matches(MC.player.getInventory().getItem(var1.А3), var1.Ъ)) {
                                 TrackedInventoryActions.swapWithHotbar(var1.А衣, var1.А3);
                              }
                           }

                           if (MC.player.getInventory().getSelectedSlot() == var1.必8()) {
                              this.method_39_41f(var1.А衣);
                           }

                           var1.лО = false;
                        }
                     },
                     () -> {
                        if (var1.method_32_33() && !var1.лО) {
                           this.actionScheduler.е1();
                        }
                     }
                  );
            }
         }
      }
   }

   private boolean ЧЪ() {
      return MC.player.containerMenu == MC.player.inventoryMenu && MC.player.inventoryMenu.getCarried().isEmpty();
   }

   private List<Integer> method_39_42e() {
      ArrayList var1 = new ArrayList();
      this.у(var1, this.potionTypesSetting.isSelected(Л8), MobEffects.SPEED);
      this.у(var1, this.potionTypesSetting.isSelected(Лю), MobEffects.STRENGTH);
      this.у(var1, this.potionTypesSetting.isSelected(Лм), MobEffects.FIRE_RESISTANCE);
      this.Л(var1, this.potionTypesSetting.isSelected(Ль));
      return var1;
   }

   private void Ш(List<Integer> var1) {
      int var2 = MC.player.getInventory().getSelectedSlot();
      boolean var3 = false;

      for (int var5 : var1) {
         if (MC.player.getInventory().getItem(var5).is(Items.SPLASH_POTION)) {
            if (var5 < 9) {
               InventoryActions.sendSelectedSlot(var5);
               MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            } else {
               if (!this.ЧЪ()) {
                  continue;
               }

               MC.gameMode.handleContainerInput(0, var5, var2, ContainerInput.SWAP, MC.player);
               InventoryActions.sendSelectedSlot(var2);
               MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
               MC.gameMode.handleContainerInput(0, var5, var2, ContainerInput.SWAP, MC.player);
            }

            var3 = true;
         }
      }

      InventoryActions.sendSelectedSlot(var2);
      if (var3) {
         this.Г弟 = 0;
      }

      this.эЙ();
   }

   private boolean Чы() {
      this.rateLimitedRotationStrategy.setAngles(MC.player.getYRot(), 90.0F);
      if (!DimasikClient.getInstance().getManagers().getRotationRequests().request(this.rateLimitedRotationStrategy, 10, 1)) {
         return false;
      } else {
         this.фэ = true;
         return Math.abs(90.0F - MC.player.getXRot()) <= 1.0F;
      }
   }

   private void у诶(PlayerTickEvent var1) {
      this.Г弟++;
      if (this.field_417__AutoPotionModule_C_072M3IxsPQTEnehv_9phvpc != null) {
         this.э0();
      } else if (MC.player != null && MC.level != null && MC.gameMode != null) {
         List<Integer> var2 = this.method_39_42e();
         if (this.onlyInCombatSetting.getValue() && !this.ф2) {
            this.эЙ();
         } else if (this.Г弟 >= 20 && !this.Чз() && !var2.isEmpty()) {
            if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(Ля)) {
               if (this.Чэ()) {
                  var2.stream().distinct().forEach(this.г::addLast);
                  this.method_39_445(this.г.removeFirst());
               }
            } else if (this.Чы()) {
               this.Ш(var2);
            }
         } else {
            this.эЙ();
         }
      }
   }

   private void эЙ() {
      if (this.фэ) {
         DimasikClient.getInstance().getManagers().getRotationRequests().complete(this.rateLimitedRotationStrategy);
         this.фэ = false;
      }
   }

   public AutoPotionModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.onlyInCombatSetting = new BooleanSetting(Ло, true);
      this.potionTypesSetting = new MultiToggleSetting(
         ЛЪ, new SettingOption(Лй, true), new SettingOption(ЛЯ, true), new SettingOption(ЛЦ, true), new SettingOption(Л4, true)
      );
      this.rateLimitedRotationStrategy = new RateLimitedRotationStrategy();
      this.actionScheduler = new ActionScheduler();
      this.field_417__AutoPotionModule_ga9CCiKOPGF1Y0ZC_nz2dd2 = new AutoPotionModule.TickBridge();
      this.playerTickEventListener = this::у诶;
      this.packetReceiveEventListener = this::method_39_44d;
      this.Г弟 = 20;
      this.г = new ArrayDeque<>();
      this.addSettings(new Setting[]{this.onlyInCombatSetting, this.potionTypesSetting});
      DimasikClient.getInstance().getEventBus().register(this.field_417__AutoPotionModule_ga9CCiKOPGF1Y0ZC_nz2dd2);
   }

   private boolean Л(ItemStack var1, Holder<MobEffect> var2) {
      if (var1 != null && !var1.isEmpty() && var1.is(Items.SPLASH_POTION)) {
         PotionContents var3 = (PotionContents)var1.get(DataComponents.POTION_CONTENTS);
         if (var3 == null) {
            return false;
         } else {
            for (MobEffectInstance var5 : var3.getAllEffects()) {
               if (var5.getEffect().equals(var2)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.Г弟 = 20;
      this.фэ = false;
      super.onEnable();
   }

   private boolean Чэ() {
      return MC.player != null && MC.player.isAlive() && !MC.player.isSpectator() && MC.gameMode != null && MC.gui.screen() == null && this.ЧЪ();
   }

   private int у(boolean var1, Holder<MobEffect> var2) {
      int var3 = var1 ? 9 : 36;

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = MC.player.getInventory().getItem(var4);
         if (this.Л(var5, var2)) {
            return var4;
         }
      }

      return -1;
   }

   private void method_39_41f(int var1) {
      MC.player.getInventory().setSelectedSlot(var1);
      TrackedInventoryActions.sendSelectedSlot(var1);
   }

   @Override
   public void onDisable() {
      this.г.clear();
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().removeIf(var0 -> Ле.equals(var0.ОO()));
      this.эЙ();
      this.Г弟 = 20;
      super.onDisable();
   }

   private void method_39_445(int var1) {
      AutoPotionModule.PotionUseContext var2 = new AutoPotionModule.PotionUseContext(this, MC.player, MC.level, var1);
      this.field_417__AutoPotionModule_C_072M3IxsPQTEnehv_9phvpc = var2;
      this.actionScheduler.З(Л2, () -> {
         if (this.isEnabled() && var2.method_32_33() && this.Чэ() && this.method_39_42e().contains(var1)) {
            var2.А衣 = MC.player.getInventory().getSelectedSlot();
            var2.о = MC.player.getInventory().getItem(var1).copy();
            var2.Ъ = MC.player.getInventory().getItem(var2.А衣).copy();
            if (var1 >= 9) {
               TrackedInventoryActions.swapWithHotbar(var2.А衣, var1);
            }

            this.method_39_41f(var2.必8());
            var2.лО = true;
         }
      }, () -> {
         if (var2.method_32_33() && var2.лО) {
            this.actionScheduler.е1();
         }
      });
   }

   private boolean Чз() {
      if (MC.player.getY() < 0.0) {
         return false;
      } else {
         AABB var1 = MC.player.getBoundingBox().move(0.0, -0.5, 0.0);
         return !MC.level.getBlockCollisions(MC.player, var1).iterator().hasNext();
      }
   }

   private void у(List<Integer> var1, Holder<MobEffect> var2) {
      int var3 = this.у(true, var2);
      if (var3 != -1) {
         var1.add(var3);
      } else {
         int var4 = this.у(false, var2);
         if (var4 != -1) {
            var1.add(var4);
         }
      }
   }

   private void Л(List<Integer> var1, boolean var2) {
      if (var2 && !(MC.player.getHealth() >= MC.player.getMaxHealth())) {
         this.у(var1, MobEffects.INSTANT_HEALTH);
      }
   }

   private final class PotionUseContext {
      private final LocalPlayer Ф;
      private final ClientLevel к;
      private final int А3;
      private int А衣;
      private int АХ;
      private ItemStack о;
      private ItemStack Ъ;
      private boolean лО;
      private boolean лВ;

      private PotionUseContext(AutoPotionModule var1, LocalPlayer var2, ClientLevel var3, int var4) {
         Objects.requireNonNull(var1);
         Objects.requireNonNull(AutoPotionModule.this);
         super();
         this.Ф = var2;
         this.к = var3;
         this.А3 = var4;
      }

      private boolean method_32_33() {
         return MinecraftAccess.MC.player == this.Ф && MinecraftAccess.MC.level == this.к && MinecraftAccess.MC.gameMode != null;
      }

      private int 必8() {
         return this.А3 < 9 ? this.А3 : this.А衣;
      }
   }

   private final class TickBridge {
      private final EventListener<PlayerTickEvent> playerTickEventListener;

      private TickBridge() {
         Objects.requireNonNull(AutoPotionModule.this);
         super();
         this.playerTickEventListener = var1x -> {
            if (!AutoPotionModule.this.isEnabled() && AutoPotionModule.this.field_417__AutoPotionModule_C_072M3IxsPQTEnehv_9phvpc != null) {
               AutoPotionModule.this.э0();
            }
         };
      }
   }
}
