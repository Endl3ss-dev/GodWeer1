package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class AutoTotemModule extends Module {
   private static final String Щ2 = "totem";
   private static final String Щ6 = null;
   private final MultiToggleSetting checksSetting;
   private final SliderSetting healthSetting;
   private final SliderSetting elytraHealthSetting;
   private final SliderSetting crystalDistanceSetting;
   private final SliderSetting anchorDistanceSetting;
   private final SliderSetting fallDistanceSetting;
   private final SliderSetting tntDistanceSetting;
   private final SliderSetting swapDelayTicksSetting;
   private final BooleanSetting preserveOrbSetting;
   private final BooleanSetting preserveEnchantedTotemSetting;
   private final BooleanSetting preserveDragonItemsSetting;
   private final BooleanSetting customOrbHealthSetting;
   private final SliderSetting orbHealthSetting;
   private final SliderSetting crystalSwapDelaySetting;
   private final SliderSetting anchorSwapDelaySetting;
   private final ActionScheduler actionScheduler;
   private final TotemConditions totemConditions;
   private final PlayerTickTimer playerTickTimer;
   private String Щ8;
   private int ад;
   private int аИ;
   private boolean Н2;
   private boolean Н6;
   private boolean Н8;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private static final String MODULE_NAME = new String("AutoTotem");
   private static final String MODULE_DESCRIPTION = new String("Автоматически берет тотем при различных факторах");
   private static final String амС = new String("Проверки");
   private static final String амд = new String("Золотые сердца");
   private static final String амИ = new String("Кристаллы");
   private static final String ам9 = new String("Якорь");
   private static final String амк = new String("Падение");
   private static final String ам3 = new String("Динамит");
   private static final String ам衣 = new String("Броня");
   private static final String амХ = new String("Копье");
   private static final String ам1 = new String("Здоровье");
   private static final float амн = 5.0F;
   private static final float ам_ = 20.0F;
   private static final String ам0 = new String("Здоровье на элитре");
   private static final float аму = 10.0F;
   private static final float амI = 20.0F;
   private static final String амы = new String("Дистанция до кристалла");
   private static final float амш = 5.0F;
   private static final float амц = 10.0F;
   private static final float аьЕ = 0.1F;
   private static final String аьЗ = new String("Дистанция до якоря");
   private static final float аьН = 5.0F;
   private static final float аьЩ = 10.0F;
   private static final float аьа = 0.1F;
   private static final String аьс = new String("Дистанция падения");
   private static final float аьх = 20.0F;
   private static final float аь必 = 50.0F;
   private static final String аьП = new String("Дистанция до динамита");
   private static final float аьф = 5.0F;
   private static final float аьл = 10.0F;
   private static final float аьД = 0.1F;
   private static final String аьШ = new String("Тики задержки свапа");
   private static final float аьР = 4.0F;
   private static final float аьз = 20.0F;
   private static final String аьр = new String("Не свапать шар");
   private static final String аьГ = new String("Сохранять зачарованный тотем");
   private static final String аьт = new String("Не свапать драконитки");
   private static final String аьА = new String("Кастомное здоровье с шаром");
   private static final String аьг = new String("Здоровье с шаром");
   private static final float аьЖ = 5.0F;
   private static final float аьЭ = 20.0F;
   private static final String аьЙ = new String("Задержка свапа на кристал");
   private static final float аьФ = 4.0F;
   private static final float аьЮ = 60.0F;
   private static final String аьъ = new String("Задержка свапа на якорь");
   private static final float аьЛ = 4.0F;
   private static final float аьO = 60.0F;
   private static final String аьТ = new String("Легитный");
   private static final String аьЧ = new String("totem");
   private static final String аьв = new String("back");
   private static final String аьж = new String("totem");
   private static final String аьщ = new String("back");
   private static final String аь7 = new String("totem");
   private static final String аьl = new String("back");
   private static final String аьо = new String("totem");
   private static final String аьЪ = new String("back");
   private static final String аьй = new String("Золотые сердца");
   private static final String аьЯ = new String("back");
   private static final String аьЦ = new String("Якорь");
   private static final String аь4 = new String("Кристаллы");
   private static final String аья = new String("Динамит");
   private static final String аь5 = new String("Падение");
   private static final String аьэ = new String("Якорь");
   private static final String аь2 = new String("Кристаллы");

   public boolean вЬ() {
      return this.Н2;
   }

   public boolean вД() {
      return this.Н6;
   }

   public MultiToggleSetting getChecksSetting() {
      return this.checksSetting;
   }

   private boolean вЮ() {
      return this.totemConditions.shouldEquipTotem();
   }

   public BooleanSetting getPreserveEnchantedTotemSetting() {
      return this.preserveEnchantedTotemSetting;
   }

   private void ЗЭ(String var1) {
      if (аьо.equals(var1)) {
         this.Н6 = false;
      } else if (аьЪ.equals(var1)) {
         this.Н8 = false;
      }
   }

   private void гФ() {
      if (this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().isEmpty()
         && this.playerTickTimer.hasElapsed(this.swapDelayTicksSetting.getValue().intValue())) {
         this.Н6 = false;
         this.Н8 = false;
      }
   }

   private void п(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null && MC.player.isAlive()) {
         this.гФ();
         if (this.во()) {
            if (DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting().is(аьТ)) {
               this.гУ();
            } else {
               this.г衣();
            }
         }
      }
   }

   public PlayerTickTimer method_416__YvQ8YAKwP8VnKbHr_56h1e7() {
      return this.playerTickTimer;
   }

   public SliderSetting getSwapDelayTicksSetting() {
      return this.swapDelayTicksSetting;
   }

   private boolean Г(int var1) {
      return this.I(var1) && MC.player.inventoryMenu.getSlot(var1).getItem().isEmpty();
   }

   public int Зс() {
      return this.аИ;
   }

   public SliderSetting getAnchorDistanceSetting() {
      return this.anchorDistanceSetting;
   }

   private void гУ() {
      int var1 = this.ад;
      String var2 = this.Щ8;
      boolean[] var3 = new boolean[]{false};
      this.actionScheduler.З(var2, () -> {
         if (!this.я(var2, var1)) {
            this.ЗЭ(var2);
         } else {
            this.actionScheduler.ь(40, var1);
            var3[0] = true;
            this.в(var2, var1);
         }
      }, () -> {
         if (var3[0]) {
            this.actionScheduler.е1();
         }
      });
      this.г弟();
   }

   private void г衣() {
      int var1 = this.ад;
      String var2 = this.Щ8;
      if (this.я(var2, var1)) {
         this.actionScheduler.ь(40, var1);
         this.actionScheduler.е1();
         this.в(var2, var1);
      } else {
         this.ЗЭ(var2);
      }

      this.г弟();
   }

   private boolean я(String var1, int var2) {
      if (MC.player == null || MC.level == null || !MC.player.isAlive()) {
         return false;
      } else if (аьж.equals(var1)) {
         return this.вЮ() && !MC.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING) && this.ч(var2);
      } else {
         return !аьщ.equals(var1) ? false : !this.вЮ() && this.вН() && this.вж() && this.I(var2);
      }
   }

   private int Зн() {
      for (int var1 = 0; var1 < MC.player.getInventory().getNonEquipmentItems().size(); var1++) {
         ItemStack var2 = (ItemStack)MC.player.getInventory().getNonEquipmentItems().get(var1);
         if (var2.is(Items.TOTEM_OF_UNDYING) && (!this.preserveEnchantedTotemSetting.getValue() || !var2.hasFoil())) {
            return var1 < 9 ? var1 + 36 : var1;
         }
      }

      return -1;
   }

   private void гI() {
      int var1 = this.ад;
      String var2 = this.Щ8;
      Runnable var3 = () -> {
         if (!this.я(var2, var1)) {
            this.ЗЭ(var2);
         } else {
            int var3x = MC.player.getInventory().selected;
            int var4 = this.actionScheduler.Яе();
            this.actionScheduler.ь(var4, var1);
            this.actionScheduler.е1();
            TrackedInventoryActions.sendSelectedSlot(var4);
            this.actionScheduler.еГ();
            TrackedInventoryActions.sendSelectedSlot(var3x);
            this.actionScheduler.ь(var4, var1);
            this.actionScheduler.е1();
            this.в(var2, var1);
         }
      };
      this.actionScheduler.З(var2, var3);
      this.г弟();
   }

   private boolean I(int var1) {
      return var1 >= 9 && var1 <= 44;
   }

   public boolean вы() {
      return this.Н8;
   }

   private boolean во() {
      if (!this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().isEmpty() || this.Н6 || this.Н8) {
         return false;
      } else if (this.вЮ()) {
         if (MC.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
            return false;
         } else {
            int var1 = this.Зн();
            if (var1 == -1) {
               return false;
            } else {
               this.ад = var1;
               this.Щ8 = аьЧ;
               this.Н6 = true;
               this.Н8 = false;
               return true;
            }
         }
      } else if (this.вН() && this.аИ != -1) {
         if (!this.вж()) {
            this.аИ = -1;
            this.Н2 = false;
            return false;
         } else if (this.Н2 && MC.player.getOffhandItem().isEmpty() && this.Г(this.аИ)) {
            this.аИ = -1;
            this.Н2 = false;
            return false;
         } else {
            this.ад = this.аИ;
            this.Щ8 = аьв;
            this.Н6 = false;
            this.Н8 = true;
            return true;
         }
      } else {
         if (this.аИ == -1) {
            this.Н2 = false;
         }

         return false;
      }
   }

   public int Зэ() {
      return this.ад;
   }

   private boolean вН() {
      float var1 = MC.player.getHealth();
      if (this.checksSetting.isSelected(аьй) && MC.player.hasEffect(MobEffects.ABSORPTION)) {
         var1 += MC.player.getAbsorptionAmount();
      }

      boolean var2 = var1 > this.healthSetting.getValue();
      return this.Н2 ? MC.player.getOffhandItem().isEmpty() : var2;
   }

   private void Ш(PacketReceiveEvent var1) {
      if (MC.level != null
         && var1.getPacket() instanceof ClientboundEntityEventPacket var2
         && var2.getEventId() == 35
         && var2.getEntity(MC.level) instanceof LocalPlayer) {
         this.Н2 = true;
         this.Н6 = false;
         this.Н8 = false;
         this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().removeIf(var0 -> аьЯ.equals(var0.ОO()));
      }
   }

   private void г弟() {
      this.ад = -1;
      this.Щ8 = null;
   }

   public BooleanSetting getPreserveOrbSetting() {
      return this.preserveOrbSetting;
   }

   public BooleanSetting getCustomOrbHealthSetting() {
      return this.customOrbHealthSetting;
   }

   public EventListener<PacketReceiveEvent> method_424__EventListener_1gvw892() {
      return this.packetReceiveEventListener;
   }

   public String яП() {
      return this.Щ8;
   }

   public SliderSetting getTntDistanceSetting() {
      return this.tntDistanceSetting;
   }

   @Override
   public void onDisable() {
      this.actionScheduler.method_417__CopyOnWriteArrayList_giui9w().clear();
      this.ад = -1;
      this.аИ = -1;
      this.Щ8 = null;
      this.Н2 = false;
      this.Н6 = false;
      this.Н8 = false;
   }

   public SliderSetting getCrystalDistanceSetting() {
      return this.crystalDistanceSetting;
   }

   public SliderSetting getAnchorSwapDelaySetting() {
      return this.anchorSwapDelaySetting;
   }

   public EventListener<PlayerTickEvent> method_8863__EventListener_1gvw892() {
      return this.playerTickEventListener;
   }

   public SliderSetting getElytraHealthSetting() {
      return this.elytraHealthSetting;
   }

   public TotemConditions method_44f__n72jIvKgwHbQAXtM_1xm4b4g() {
      return this.totemConditions;
   }

   public SliderSetting getFallDistanceSetting() {
      return this.fallDistanceSetting;
   }

   public SliderSetting getHealthSetting() {
      return this.healthSetting;
   }

   private boolean вж() {
      ItemStack var1 = MC.player.getOffhandItem();
      return var1.is(Items.TOTEM_OF_UNDYING) || this.Н2 && var1.isEmpty();
   }

   private void в(String var1, int var2) {
      if (аь7.equals(var1)) {
         ItemStack var3 = TrackedInventoryActions.getStackFromMenuSlot(var2);
         if (this.аИ == -1 && var3 != null && !var3.is(Items.AIR)) {
            this.аИ = var2;
         }
      } else if (аьl.equals(var1)) {
         this.аИ = -1;
      }

      this.Н2 = false;
      this.playerTickTimer.reset();
   }

   public SliderSetting getOrbHealthSetting() {
      return this.orbHealthSetting;
   }

   public BooleanSetting method_441__BooleanSetting_11mjnlb() {
      return this.preserveDragonItemsSetting;
   }

   private boolean ч(int var1) {
      return this.I(var1) && MC.player.inventoryMenu.getSlot(var1).getItem().is(Items.TOTEM_OF_UNDYING);
   }

   public SliderSetting getCrystalSwapDelaySetting() {
      return this.crystalSwapDelaySetting;
   }

   public ActionScheduler method_44f__ActionScheduler_17t8y9m() {
      return this.actionScheduler;
   }

   public AutoTotemModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.checksSetting = new MultiToggleSetting(
         амС,
         new SettingOption(амд),
         new SettingOption(амИ),
         new SettingOption(ам9),
         new SettingOption(амк),
         new SettingOption(ам3),
         new SettingOption(ам衣),
         new SettingOption(амХ)
      );
      this.healthSetting = new SliderSetting(ам1, 5.0F, 1.0F, 20.0F).withStep(1.0F);
      this.elytraHealthSetting = new SliderSetting(ам0, 10.0F, 1.0F, 20.0F).withStep(1.0F);
      this.crystalDistanceSetting = new SliderSetting(амы, 5.0F, 1.0F, 10.0F).withStep(0.1F).visibleWhen(() -> this.checksSetting.isSelected(аь2));
      this.anchorDistanceSetting = new SliderSetting(аьЗ, 5.0F, 1.0F, 10.0F).withStep(0.1F).visibleWhen(() -> this.checksSetting.isSelected(аьэ));
      this.fallDistanceSetting = new SliderSetting(аьс, 20.0F, 1.0F, 50.0F).withStep(1.0F).visibleWhen(() -> this.checksSetting.isSelected(аь5));
      this.tntDistanceSetting = new SliderSetting(аьП, 5.0F, 1.0F, 10.0F).withStep(0.1F).visibleWhen(() -> this.checksSetting.isSelected(аья));
      this.swapDelayTicksSetting = new SliderSetting(аьШ, 4.0F, 1.0F, 20.0F).withStep(1.0F);
      this.preserveOrbSetting = new BooleanSetting(аьр, true);
      this.preserveEnchantedTotemSetting = new BooleanSetting(аьГ, false);
      this.preserveDragonItemsSetting = new BooleanSetting(аьт, true);
      this.customOrbHealthSetting = new BooleanSetting(аьА, true).visibleWhen(this.preserveOrbSetting::getValue);
      this.orbHealthSetting = new SliderSetting(аьг, 5.0F, 1.0F, 20.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.preserveOrbSetting.getValue() && this.customOrbHealthSetting.getValue());
      this.crystalSwapDelaySetting = new SliderSetting(аьЙ, 4.0F, 0.0F, 60.0F).withStep(1.0F).visibleWhen(() -> this.checksSetting.isSelected(аь4));
      this.anchorSwapDelaySetting = new SliderSetting(аьъ, 4.0F, 0.0F, 60.0F).withStep(1.0F).visibleWhen(() -> this.checksSetting.isSelected(аьЦ));
      this.actionScheduler = new ActionScheduler();
      this.totemConditions = new TotemConditions(this);
      this.playerTickTimer = new PlayerTickTimer();
      this.ад = -1;
      this.аИ = -1;
      this.playerTickEventListener = this::п;
      this.packetReceiveEventListener = this::Ш;
      this.addSettings(
         new Setting[]{
            this.checksSetting,
            this.healthSetting,
            this.elytraHealthSetting,
            this.crystalDistanceSetting,
            this.anchorDistanceSetting,
            this.fallDistanceSetting,
            this.tntDistanceSetting,
            this.swapDelayTicksSetting,
            this.preserveEnchantedTotemSetting,
            this.preserveDragonItemsSetting,
            this.preserveOrbSetting,
            this.customOrbHealthSetting,
            this.orbHealthSetting,
            this.crystalSwapDelaySetting,
            this.anchorSwapDelaySetting
         }
      );
   }
}
