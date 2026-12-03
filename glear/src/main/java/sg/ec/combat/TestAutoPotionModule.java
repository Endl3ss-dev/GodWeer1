package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import java.util.Objects;
import net.minecraft.core.Holder;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class TestAutoPotionModule extends Module {
   private final MultiToggleSetting potionsSetting;
   private final List<TestAutoPotionModule.EffectTimer> field_37;
   private final ActionScheduler actionScheduler;
   private int НН;
   private int НЩ;
   private int На;
   private boolean ЕБ;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private static final String MODULE_NAME = new String("TestAutoPotion");
   private static final String Iг = new String("Зелья");
   private static final String IЖ = new String("Сила");
   private static final String IЭ = new String("Скорость");
   private static final String IЙ = new String("Огнестойкость");
   private static final float IФ = -1.0F;
   private static final float IЮ = 90.0F;
   private static final String Iъ = new String("potion");
   private static final String IЛ = new String("back-potion");

   public TestAutoPotionModule() {
      super(MODULE_NAME, "", ModuleCategory.COMBAT);
      this.potionsSetting = new MultiToggleSetting(Iг, new SettingOption(IЖ), new SettingOption(IЭ), new SettingOption(IЙ));
      this.field_37 = List.of(
         new TestAutoPotionModule.EffectTimer(MobEffects.STRENGTH),
         new TestAutoPotionModule.EffectTimer(MobEffects.SPEED),
         new TestAutoPotionModule.EffectTimer(MobEffects.FIRE_RESISTANCE)
      );
      this.actionScheduler = new ActionScheduler();
      this.НН = -1;
      this.НЩ = -1;
      this.На = -1;
      this.ЕБ = false;
      this.playerTickEventListener = this::Д;
      this.clientWorldTickEventListener = new EventListener<ClientWorldTickEvent>() {
         {
            Objects.requireNonNull(TestAutoPotionModule.this);
         }

         @Override
         public int getPriority() {
            return -1;
         }

         public void onEvent(ClientWorldTickEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(ClientWorldTickEvent event) {
            TestAutoPotionModule.this.西(event);
         }
      };
   }

   private boolean шЯ() {
      if (this.НН >= 0) {
         return true;
      } else {
         for (TestAutoPotionModule.EffectTimer var2 : this.field_37) {
            if (var2.аР()) {
               if (this.На == -1) {
                  this.На = this.method_424__int();
               }

               this.НН = var2.щИ();
               var2.Т3();
               break;
            }
         }

         return this.НН >= 0;
      }
   }

   public void Д(PlayerTickEvent var1) {
      this.дП();
   }

   private void дП() {
      if (this.шЯ()) {
         if (TrackedInventoryActions.isHotbarMenuSlot(this.НН)) {
            int var1 = TrackedInventoryActions.toInventorySlot(this.НН);
            TrackedInventoryActions.sendSelectedSlot(var1);
            MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
            this.НН = -1;
            this.ЕБ = true;
         } else {
            int var3 = this.НН;
            int var2 = this.На;
            this.actionScheduler.З(Iъ, () -> {
               this.actionScheduler.Е(var2, var3);
               this.actionScheduler.е1();
               TrackedInventoryActions.sendSelectedSlot(var2);
               MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
               this.ЕБ = true;
               this.НН = -1;
            }, this.actionScheduler::е1);
            if (this.НЩ == -1) {
               this.НЩ = var3;
            }
         }
      } else {
         if (this.ЕБ) {
            TrackedInventoryActions.sendSelectedSlot(MC.player.getInventory().selected);
            this.ЕБ = false;
         }

         if (this.НЩ != -1 && this.На != -1) {
            int var4 = this.НЩ;
            int var5 = this.На;
            this.actionScheduler.З(IЛ, () -> this.actionScheduler.Е(var5, var4), this.actionScheduler::е1);
            this.НЩ = -1;
            this.На = -1;
         }
      }
   }

   public void 西(ClientWorldTickEvent var1) {
      boolean var2 = false;

      for (TestAutoPotionModule.EffectTimer var4 : this.field_37) {
         if (!MC.player.hasEffect(var4.З) && var4.щИ() >= 0) {
            var2 = true;
            break;
         }
      }

      if (var2) {
         DimasikClient.getInstance().getManagers().getRotationStrategies().setSelectedStrategy(new FixedRotationStrategy(-1.0F, 90.0F));
      } else if (DimasikClient.getInstance().getManagers().getRotationStrategies().getSelectedStrategy() instanceof FixedRotationStrategy) {
         DimasikClient.getInstance().getManagers().getRotationStrategies().setSelectedStrategy(null);
      }
   }

   private int method_424__int() {
      for (int var1 = 0; var1 < 9; var1++) {
         if (((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(var1)).getItem().equals(Items.SPLASH_POTION)) {
            return var1;
         }
      }

      for (int var2 = 0; var2 < 9; var2++) {
         if (((ItemStack)MC.player.getInventory().getNonEquipmentItems().get(var2)).getItem().equals(Items.AIR)) {
            return var2;
         }
      }

      return this.actionScheduler.Яе();
   }

   public static class EffectTimer {
      private final Holder<MobEffect> З;
      private final PlayerTickTimer playerTickTimer = new PlayerTickTimer();

      public PlayerTickTimer method_448__YvQ8YAKwP8VnKbHr_56h1e7() {
         return this.playerTickTimer;
      }

      private boolean аР() {
         return !MinecraftAccess.MC.player.hasEffect(this.З) && this.щИ() >= 0 && this.playerTickTimer.hasElapsed(20);
      }

      private void Т3() {
         this.playerTickTimer.reset();
      }

      public EffectTimer(Holder<MobEffect> var1) {
         this.З = var1;
      }

      public Holder<MobEffect> method_8863__Holder_1g4bwmg() {
         return this.З;
      }

      private int щИ() {
         return TrackedInventoryActions.findPotionMenuSlot(this.З);
      }
   }
}
