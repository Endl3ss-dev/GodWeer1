package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.InputConstants;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundClientTickEndPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.AbstractWindCharge;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import sg.mx.FireworkRocketEntityAccessor;

public class PvPHelperModule extends Module {
   private static final double НУ = 3.0;
   private static final int 必6 = 0;
   private static final float 必西 = 0.0F;
   private final InventoryActionPause Щ = new InventoryActionPause();
   private final Set<Item> ю = Set.of(
      Items.WOODEN_SWORD,
      Items.STONE_SWORD,
      Items.IRON_SWORD,
      Items.GOLDEN_SWORD,
      Items.DIAMOND_SWORD,
      Items.NETHERITE_SWORD,
      Items.WOODEN_AXE,
      Items.STONE_AXE,
      Items.IRON_AXE,
      Items.GOLDEN_AXE,
      Items.DIAMOND_AXE,
      Items.NETHERITE_AXE
   );
   private final Set<Item> м = Set.of(Items.WOODEN_AXE, Items.STONE_AXE, Items.IRON_AXE, Items.GOLDEN_AXE, Items.DIAMOND_AXE, Items.NETHERITE_AXE);
   private final Set<Item> ь = Set.of(
      Items.WOODEN_SPEAR, Items.STONE_SPEAR, Items.COPPER_SPEAR, Items.IRON_SPEAR, Items.GOLDEN_SPEAR, Items.DIAMOND_SPEAR, Items.NETHERITE_SPEAR
   );
   private final BooleanSetting autoMaceSetting;
   private final SliderSetting delaySetting;
   private final BooleanSetting onlyWithAttackAuraSetting;
   private final BooleanSetting forceSetting;
   private final BooleanSetting useChestSetting;
   private final SliderSetting chestplatePreswapSetting;
   private final KeybindSetting spearBoostKeybindSetting;
   private final BooleanSetting spearElytraSetting;
   private final BooleanSetting instantMinecartSetting;
   private final KeybindSetting windPearlKeybindSetting;
   private final KeybindSetting antiMaceKeybindSetting;
   private final SliderSetting antiMaceRangeSetting;
   private final BooleanSetting comboAssistSetting;
   private final BooleanSetting rayTracingSetting;
   private final BooleanSetting selfProtectSetting;
   private final BooleanSetting farStopSetting;
   private final PvPHelperModule.WeaponAttack field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr;
   private final PvPHelperModule.RecoveryState field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l;
   private final PvPHelperModule.WindChargeState field_417__PvPHelperModule_C_3P4xhEFB5ncg9gSj_rpuxs;
   private final PvPHelperModule.WindChargeAim field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f;
   private final PvPHelperModule.ChestplateState field_417__PvPHelperModule_NNykxSz5JAfoeZBm_1mm83zg;
   private final PvPHelperModule.SlotSet field_417__PvPHelperModule_gI0kQbhA2cUj40Af_dfyi0i;
   private final PvPHelperModule.TargetTracker field_417__PvPHelperModule_WcokugRcs2CJweO8_17lz498;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<PlayerAttackEvent> playerAttackEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerTickEvent.Post> Нъ;
   private final EventListener<MovementInputEvent> movementInputEventListener;
   private final EventListener<PlayerSyncEvent.Post> НO;
   private final EventListener<PacketSendObservedEvent> packetSendObservedEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private static final String MODULE_NAME = new String("PvPHelper");
   private static final String MODULE_DESCRIPTION = new String("AutoMace, AntiMace, SpearBoost, InstaCart, WindPearl и ComboAssist");
   private static final String ЧМ = new String("AutoMace");
   private static final String Чч = new String("Задержка");
   private static final float Чп = 20.0F;
   private static final float ЧЫ = 0.5F;
   private static final String Ч诶 = new String("Только с AttackAura");
   private static final String ЧБ = new String("Force");
   private static final String Ч西 = new String("Use Chest");
   private static final String ЧК = new String("Предсвап нагрудника");
   private static final float Ч弟 = 7.0F;
   private static final float ЧО = 5.0F;
   private static final float ЧВ = 10.0F;
   private static final String ЧЬ = new String("SpearBoost");
   private static final String ЧУ = new String("SpearElytra");
   private static final String Чб = new String("InstaCart");
   private static final String ЧС = new String("WindPearl");
   private static final String Чд = new String("AntiMace");
   private static final String ЧИ = new String("AntiMace дальность");
   private static final float Ч9 = 48.0F;
   private static final float Чк = 4.0F;
   private static final float Ч3 = 64.0F;
   private static final String Ч衣 = new String("ComboAssist");
   private static final String ЧХ = new String("RayTracing");
   private static final String Ч1 = new String("SelfProtect");
   private static final String Чн = new String("FarStop");
   private static final String Ч_ = new String("Легитный");
   private static final String Ч0 = new String("Legit");

   private void Ч(int var1) {
      if (TrackedInventoryActions.isHotbarMenuSlot(var1)) {
         TrackedInventoryActions.swapWithHotbar(TrackedInventoryActions.toInventorySlot(var1), 6);
      } else {
         this.т(var1);
      }
   }

   private AttackAuraModule method_423__AttackAuraModule_1jwj91e() {
      return DimasikClient.getInstance().getManagers().getModules().getAttackAura();
   }

   private void Щ(InputKeyEvent var1) {
      if (MC.gui.screen() == null && var1.getAction() == 1) {
         if (this.Х(var1, this.spearBoostKeybindSetting)) {
            this.field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l._т();
         } else if (this.Х(var1, this.windPearlKeybindSetting)) {
            this.field_417__PvPHelperModule_C_3P4xhEFB5ncg9gSj_rpuxs.яЪ();
         } else if (this.Х(var1, this.antiMaceKeybindSetting)) {
            this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f.Сд();
         }
      }
   }

   private int лЛ() {
      return this.Х(this.ь);
   }

   private int С(Item var1) {
      if (MC.player == null) {
         return -1;
      } else {
         for (int var2 = 0; var2 < 9; var2++) {
            if (MC.player.getInventory().getItem(var2).is(var1)) {
               return var2;
            }
         }

         return -1;
      }
   }

   private boolean Х(InputKeyEvent var1, KeybindSetting var2) {
      return var2.getValue() != -1 && var1.getKeyCode() == var2.getValue();
   }

   private boolean 诶Ц() {
      return this.field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l.СН()
         || this.field_417__PvPHelperModule_C_3P4xhEFB5ncg9gSj_rpuxs.бй()
         || this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f.Iо()
         || this.field_417__PvPHelperModule_NNykxSz5JAfoeZBm_1mm83zg.method_35_41e();
   }

   private boolean Э(int var1) {
      if (var1 < 0 || !this.诶Л()) {
         return false;
      } else if (this.诶З()) {
         return this.Х(var1) == InventoryActionPause.ActionResult.SUCCESS;
      } else {
         this.Ч(var1);
         return true;
      }
   }

   private boolean 诶З() {
      ModeSetting var1 = DimasikClient.getInstance().getManagers().getModules().getGuiMove().getSwapModeSetting();
      return var1.is(Ч_) || var1.is(Ч0);
   }

   private void method_37(PlayerAttackEvent var1) {
      this.field_417__PvPHelperModule_NNykxSz5JAfoeZBm_1mm83zg.method_33(var1);
   }

   private boolean 诶Л() {
      return MC.player != null && MC.level != null && MC.gameMode != null;
   }

   public PvPHelperModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.autoMaceSetting = new BooleanSetting(ЧМ, true);
      this.delaySetting = new SliderSetting(Чч, 0.0F, 0.0F, 20.0F).withStep(0.5F).visibleWhen(this.autoMaceSetting::getValue);
      this.onlyWithAttackAuraSetting = new BooleanSetting(Ч诶, true).visibleWhen(this.autoMaceSetting::getValue);
      this.forceSetting = new BooleanSetting(ЧБ, false).visibleWhen(this.autoMaceSetting::getValue);
      this.useChestSetting = new BooleanSetting(Ч西, false).visibleWhen(this.autoMaceSetting::getValue);
      this.chestplatePreswapSetting = new SliderSetting(ЧК, 7.0F, 5.0F, 10.0F)
         .withStep(1.0F)
         .visibleWhen(() -> this.autoMaceSetting.getValue() && this.useChestSetting.getValue());
      this.spearBoostKeybindSetting = new KeybindSetting(ЧЬ);
      this.spearElytraSetting = new BooleanSetting(ЧУ, false).visibleWhen(() -> this.spearBoostKeybindSetting.getValue() != -1);
      this.instantMinecartSetting = new BooleanSetting(Чб, false);
      this.windPearlKeybindSetting = new KeybindSetting(ЧС);
      this.antiMaceKeybindSetting = new KeybindSetting(Чд);
      this.antiMaceRangeSetting = new SliderSetting(ЧИ, 48.0F, 4.0F, 64.0F).withStep(1.0F).visibleWhen(() -> this.antiMaceKeybindSetting.getValue() != -1);
      this.comboAssistSetting = new BooleanSetting(Ч衣, false);
      this.rayTracingSetting = new BooleanSetting(ЧХ, true).visibleWhen(this.comboAssistSetting::getValue);
      this.selfProtectSetting = new BooleanSetting(Ч1, false).visibleWhen(this.comboAssistSetting::getValue);
      this.farStopSetting = new BooleanSetting(Чн, false).visibleWhen(this.comboAssistSetting::getValue);
      this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr = new PvPHelperModule.WeaponAttack();
      this.field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l = new PvPHelperModule.RecoveryState();
      this.field_417__PvPHelperModule_C_3P4xhEFB5ncg9gSj_rpuxs = new PvPHelperModule.WindChargeState();
      this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f = new PvPHelperModule.WindChargeAim();
      this.field_417__PvPHelperModule_NNykxSz5JAfoeZBm_1mm83zg = new PvPHelperModule.ChestplateState();
      this.field_417__PvPHelperModule_gI0kQbhA2cUj40Af_dfyi0i = new PvPHelperModule.SlotSet();
      this.field_417__PvPHelperModule_WcokugRcs2CJweO8_17lz498 = new PvPHelperModule.TargetTracker();
      this.attackEntityEventListener = this::method_38;
      this.playerAttackEventListener = this::method_37;
      this.inputKeyEventListener = this::Щ;
      this.playerTickEventListener = var1 -> this.method_38_8bf6();
      this.Нъ = var1 -> this.field_417__PvPHelperModule_WcokugRcs2CJweO8_17lz498.аэ();
      this.movementInputEventListener = var1 -> this.field_417__PvPHelperModule_WcokugRcs2CJweO8_17lz498.р(var1);
      this.НO = var1 -> this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f.и(var1);
      this.packetSendObservedEventListener = var1 -> this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f.Т(var1);
      this.packetReceiveEventListener = var1 -> {
         if (!var1.isCancelled() && var1.getPacket() instanceof ClientboundPlayerPositionPacket) {
            this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f.хК = true;
         }
      };
      this.addSettings(
         new Setting[]{
            this.autoMaceSetting,
            this.delaySetting,
            this.onlyWithAttackAuraSetting,
            this.forceSetting,
            this.useChestSetting,
            this.chestplatePreswapSetting,
            this.spearBoostKeybindSetting,
            this.spearElytraSetting,
            this.instantMinecartSetting,
            this.windPearlKeybindSetting,
            this.antiMaceKeybindSetting,
            this.antiMaceRangeSetting,
            this.comboAssistSetting,
            this.rayTracingSetting,
            this.selfProtectSetting,
            this.farStopSetting
         }
      );
   }

   private int лЗ() {
      return this.С(Items.MACE);
   }

   private LivingEntity method_432__LivingEntity_2zo57r() {
      if (!this.onlyWithAttackAuraSetting.getValue()) {
         LivingEntity var1 = this.method_31();
         if (var1 != null) {
            return var1;
         }
      }

      AttackAuraModule var4 = this.method_423__AttackAuraModule_1jwj91e();
      if (var4 == null) {
         return null;
      } else {
         LivingEntity var3 = var4.method_420__LivingEntity_2zo57r();
         return var3 instanceof LivingEntity ? var3 : null;
      }
   }

   private int Х(Set<Item> var1) {
      if (MC.player == null) {
         return -1;
      } else {
         for (int var2 = 0; var2 < 9; var2++) {
            if (var1.contains(MC.player.getInventory().getItem(var2).getItem())) {
               return var2;
            }
         }

         return -1;
      }
   }

   private InventoryActionPause.ActionResult Х(int var1) {
      return TrackedInventoryActions.isHotbarMenuSlot(var1)
         ? this.Щ.к(() -> TrackedInventoryActions.swapWithHotbar(TrackedInventoryActions.toInventorySlot(var1), 6), true)
         : this.Щ.к(() -> this.т(var1), true);
   }

   private void 必(int var1) {
      if (this.诶Л() && var1 >= 0 && var1 <= 8) {
         MC.player.getInventory().selected = var1;
         MC.gameMode.ensureHasSentCarriedItem();
      }
   }

   private void method_38_8bf6() {
      this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f.СЛ();
      this.field_417__PvPHelperModule_WcokugRcs2CJweO8_17lz498.аЯ();
      this.field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l._l();
      this.field_417__PvPHelperModule_C_3P4xhEFB5ncg9gSj_rpuxs.яр();
      this.field_417__PvPHelperModule_NNykxSz5JAfoeZBm_1mm83zg.мГ();
      this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.йя();
      this.field_417__PvPHelperModule_gI0kQbhA2cUj40Af_dfyi0i.Тш();
   }

   private void т(int var1) {
      TrackedInventoryActions.swapWithHotbar(8, var1);
      TrackedInventoryActions.swapWithHotbar(8, 6);
      TrackedInventoryActions.swapWithHotbar(8, var1);
   }

   private int ла() {
      return MC.player.getInventory().selected;
   }

   private int лж() {
      return this.Х(this.м);
   }

   private void л4(boolean var1) {
      AttackAuraModule var2 = this.method_423__AttackAuraModule_1jwj91e();
      if (var2 != null) {
         var2.Пе(var1);
      }
   }

   private void method_38(AttackEntityEvent var1) {
      if (!this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.ст() && !this.field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l.С4()) {
         if (var1.getStage() == AttackEntityEvent.Stage.POST) {
            this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.йж();
         } else if (var1.getStage() == AttackEntityEvent.Stage.PRE && this.autoMaceSetting.getValue() && var1.getTarget() instanceof LivingEntity var2) {
            this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.Й(var2);
         }
      }
   }

   private boolean С(LivingEntity var1) {
      return var1 != null && var1.isAlive() && !var1.isRemoved();
   }

   private boolean 诶O() {
      return this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.сЦ()
         || this.field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l.СН()
         || this.field_417__PvPHelperModule_C_3P4xhEFB5ncg9gSj_rpuxs.бй()
         || this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f.Iо()
         || this.field_417__PvPHelperModule_NNykxSz5JAfoeZBm_1mm83zg.method_35_44c();
   }

   private LivingEntity method_31() {
      if (MC.hitResult instanceof EntityHitResult var1 && var1.getEntity() instanceof LivingEntity var2) {
         return var2;
      }

      return null;
   }

   private void method_38_31() {
      if (this.诶Л() && !MC.player.onGround() && MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
         MC.player.startFallFlying();
         ClientPacketListener var1 = MC.getConnection();
         if (var1 != null) {
            var1.send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
         }
      }
   }

   private void method_38_438() {
      if (this.诶Л()) {
         MC.gameMode.useItem(MC.player, InteractionHand.MAIN_HAND);
         MC.player.swing(InteractionHand.MAIN_HAND);
      }
   }

   @Override
   public void onDisable() {
      this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.method_34_8bf6(true);
      this.field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l.Вф(true);
      this.field_417__PvPHelperModule_C_3P4xhEFB5ncg9gSj_rpuxs.IД(true);
      this.field_417__PvPHelperModule_iCF7aHaR1QwBRu20_u9vo9f.method_31_36();
      this.field_417__PvPHelperModule_NNykxSz5JAfoeZBm_1mm83zg.мП();
      this.field_417__PvPHelperModule_gI0kQbhA2cUj40Af_dfyi0i.ТГ();
      this.field_417__PvPHelperModule_WcokugRcs2CJweO8_17lz498.аЫ();
      this.л4(false);
      super.onDisable();
   }

   private boolean 诶ж() {
      if (!this.onlyWithAttackAuraSetting.getValue()) {
         return true;
      } else {
         AttackAuraModule var1 = this.method_423__AttackAuraModule_1jwj91e();
         return var1 != null && var1.method_420__LivingEntity_2zo57r() != null;
      }
   }

   private static enum AttackPhase {
      IDLE,
      PREPARED_AXE,
      PREPARED_MACE,
      ATTACK_ARMED;
   }

   private static enum ChestplatePhase {
      IDLE,
      EQUIP_CHESTPLATE,
      WAIT_CHESTPLATE,
      WAIT_GLIDING_STOP;
   }

   private final class ChestplateState {
      private PvPHelperModule.ChestplatePhase З;
      private LivingEntity Ю;
      private int рП;
      private int рф;
      private int рл;
      private int рД;
      private int рШ;
      private boolean ПМ;
      private boolean Пч;
      private boolean Пп;
      private int рР;
      private Vec3 Ей;
      private Vec3 ЕЯ;
      private Vec3 ЕЦ;
      private Vec3 Е4;
      private float зМ;
      private float зч;
      private float зп;
      private float зЫ;
      private float з诶;
      private float зБ;
      private float з西;
      private float зК;
      private boolean ПЫ;
      private static final float ЗЗЫ = 96.0F;
      private static final double ЗЗ诶 = Double.MAX_VALUE;
      private static final double ЗЗБ = 1.0E-6;
      private static final double ЗЗ西 = 80.0;
      private static final double ЗЗК = 0.01;
      private static final double ЗЗ弟 = 10000.0;
      private static final double ЗЗО = 1.25;
      private static final double ЗЗВ = 0.75;
      private static final double ЗЗЬ = 0.55;
      private static final double ЗЗУ = 0.45;
      private static final double ЗЗб = 0.65;
      private static final double ЗЗС = 0.35;
      private static final float ЗЗд = 0.55F;
      private static final float ЗЗИ = 0.45F;
      private static final float ЗЗ9 = 0.55F;
      private static final float ЗЗк = 0.45F;
      private static final float ЗЗ3 = 0.65F;
      private static final float ЗЗ衣 = 0.35F;
      private static final float ЗЗХ = 0.65F;
      private static final float ЗЗ1 = 0.35F;
      private static final double ЗЗн = 3.0;
      private static final double ЗЗ_ = 0.82;
      private static final float ЗЗ0 = 0.8F;
      private static final float ЗЗу = 0.8F;
      private static final double ЗЗI = -0.08;
      private static final double ЗЗы = 0.91;
      private static final double ЗЗш = 0.98;
      private static final double ЗЗц = 0.91;
      private static final double ЗНЕ = 0.91;
      private static final double ЗНЗ = 0.91;
      private static final double ЗНН = -0.08;
      private static final double ЗНЩ = 0.91;
      private static final double ЗНа = 0.98;
      private static final double ЗНс = 0.91;
      private static final double ЗНх = Math.PI;
      private static final double ЗН必 = 180.0;
      private static final double ЗНП = 0.4;
      private static final double ЗНф = -0.08;
      private static final double ЗНл = 0.06;
      private static final double ЗНД = -0.1;
      private static final double ЗНШ = 0.04;
      private static final double ЗНР = 3.2;
      private static final double ЗНз = 0.1;
      private static final double ЗНр = 0.1;
      private static final double ЗНГ = 0.99;
      private static final double ЗНт = 0.98;
      private static final double ЗНА = 0.99;
      private static final float ЗНг = 360.0F;
      private static final float ЗНЖ = 180.0F;
      private static final float ЗНЭ = 360.0F;
      private static final float ЗНЙ = -180.0F;
      private static final float ЗНФ = 360.0F;
      private static final float ЗНЮ = -90.0F;
      private static final float ЗНъ = 90.0F;

      private ChestplateState() {
         Objects.requireNonNull(PvPHelperModule.this);
         super();
         this.З = PvPHelperModule.ChestplatePhase.IDLE;
         this.рП = -1;
         this.рР = -1;
         this.Ей = Vec3.ZERO;
         this.ЕЯ = Vec3.ZERO;
         this.ЕЦ = Vec3.ZERO;
         this.Е4 = Vec3.ZERO;
      }

      private boolean method_5f(PlayerAttackEvent var1, LivingEntity var2) {
         return PvPHelperModule.this.诶Л() && !var1.isCancelled() && var1.getPlayer() == MinecraftAccess.MC.player && this.Э(var2) && this.Ц(var2);
      }

      private void мц() {
         if (this.рф > 0) {
            this.рф--;
         } else if (!MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.мь();
         } else {
            this.рП = InventoryActions.findBestChestplateSlot();
            this.рД = 20;
            this.З = PvPHelperModule.ChestplatePhase.EQUIP_CHESTPLATE;
         }
      }

      private Vec3 Л(Vec3 var1, double var2) {
         double var4 = var1.lengthSqr();
         double var6 = var2 * var2;
         return !(var4 <= var6) && var4 != 0.0 ? var1.scale(var2 / Math.sqrt(var4)) : var1;
      }

      private boolean method_35_44c() {
         return this.З != PvPHelperModule.ChestplatePhase.IDLE;
      }

      private boolean method_35_443() {
         return PvPHelperModule.this.诶Л()
            && !MinecraftAccess.MC.player.isFallFlying()
            && !MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      }

      private void Л(LivingEntity var1, boolean var2) {
         int var3 = InventoryActions.findBestChestplateSlot();
         if (var3 != -1) {
            if (!var2) {
               PvPHelperModule.this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.Т(var1);
            }

            this.Ю = var1;
            this.рП = var3;
            this.рф = 0;
            this.рл = 0;
            this.рД = 100;
            this.ПМ = false;
            this.Пч = var2;
            this.З = PvPHelperModule.ChestplatePhase.EQUIP_CHESTPLATE;
         }
      }

      private float ю必(float var1) {
         float var2 = var1 % 360.0F;
         if (var2 >= 180.0F) {
            var2 -= 360.0F;
         }

         if (var2 < -180.0F) {
            var2 += 360.0F;
         }

         return var2;
      }

      private boolean Э(LivingEntity var1) {
         return PvPHelperModule.this.autoMaceSetting.getValue()
            && PvPHelperModule.this.useChestSetting.getValue()
            && MinecraftAccess.MC.gui.screen() == null
            && this.рШ == 0
            && !PvPHelperModule.this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.сЦ()
            && !PvPHelperModule.this.field_417__PvPHelperModule_g0fL74xVgg5lMhy6_dj7b6l.СН()
            && !PvPHelperModule.this.field_417__PvPHelperModule_C_3P4xhEFB5ncg9gSj_rpuxs.бй()
            && PvPHelperModule.this.С(var1)
            && PvPHelperModule.this.лЗ() != -1
            && InventoryActions.findBestChestplateSlot() != -1
            && !MinecraftAccess.MC.player.onGround()
            && MinecraftAccess.MC.player.isFallFlying()
            && MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      }

      private int method_5f(LivingEntity var1, int var2) {
         Vec3 var3 = MinecraftAccess.MC.player.position();
         Vec3 var4 = var1.position();
         Vec3 var5 = MinecraftAccess.MC.player.getDeltaMovement();
         Vec3 var6 = var1.getDeltaMovement();
         Vec3 var7 = this.ЕЦ;
         Vec3 var8 = this.Е4;
         float var9 = var1.getYRot();
         float var10 = var1.getXRot();
         float var11 = this.з西;
         float var12 = this.зК;
         double var13 = var3.distanceTo(var4);

         for (int var15 = 1; var15 <= var2; var15++) {
            var9 = this.ю必(var9 + var11);
            var10 = this.юй(var10 + var12);
            if (var15 == 1) {
               float var16 = this.ю必(MinecraftAccess.MC.player.getYRot() + this.з诶);
               float var17 = this.юй(MinecraftAccess.MC.player.getXRot() + this.зБ);
               var5 = this.З(MinecraftAccess.MC.player, var5, var16, var17).add(var7);
            } else {
               var5 = this.Щ(var5);
            }

            var6 = this.method_5f(var1, var6, var9, var10).add(var8);
            var3 = var3.add(var5);
            var4 = var4.add(var6);
            double var18 = var3.distanceTo(var4);
            if (var18 <= 3.0 && var18 < var13) {
               return var15;
            }

            var13 = var18;
            var7 = Vec3.ZERO;
            var8 = var8.scale(0.82);
            var11 *= 0.8F;
            var12 *= 0.8F;
         }

         return -1;
      }

      private void му() {
         this.рР = -1;
         this.Ей = Vec3.ZERO;
         this.ЕЯ = Vec3.ZERO;
         this.ЕЦ = Vec3.ZERO;
         this.Е4 = Vec3.ZERO;
         this.зМ = 0.0F;
         this.зч = 0.0F;
         this.зп = 0.0F;
         this.зЫ = 0.0F;
         this.з诶 = 0.0F;
         this.зБ = 0.0F;
         this.з西 = 0.0F;
         this.зК = 0.0F;
         this.ПЫ = false;
      }

      private void мь() {
         MinecraftAccess.MC.player.stopFallFlying();
         this.рф = 0;
         this.рД = 12;
         this.З = PvPHelperModule.ChestplatePhase.WAIT_GLIDING_STOP;
      }

      private Vec3 Щ(Vec3 var1) {
         return var1.add(0.0, -0.08, 0.0).multiply(0.91, 0.98, 0.91);
      }

      private void method_33(PlayerAttackEvent var1) {
         if (!this.Пп && var1.getTarget() instanceof LivingEntity var2) {
            if (this.method_35_44c()) {
               if (!PvPHelperModule.this.诶Л()
                  || !PvPHelperModule.this.С(this.Ю)
                  || !PvPHelperModule.this.autoMaceSetting.getValue()
                  || !PvPHelperModule.this.useChestSetting.getValue()) {
                  this.мФ();
               } else if (this.Ю == var2) {
                  if (this.method_35_443()) {
                     this.мъ();
                  } else {
                     var1.setCancelled(true);
                  }
               }
            } else if (this.method_5f(var1, var2)) {
               this.Л(var2, true);
               if (this.method_35_44c()) {
                  var1.setCancelled(true);
               }
            }
         }
      }

      private void мП() {
         if (this.ПМ && PvPHelperModule.this.Щ.method_43a__eYvdMTnTPHFgdfN5_LMMClTTsSU8iSWKn_1p8axv9() == InventoryActionPause.PauseState.WAIT) {
            PvPHelperModule.this.Щ.必O();
            DimasikClient.getInstance().getManagers().getModules().getGuiMove().з(false);
            if (PvPHelperModule.this.诶Л() && MinecraftAccess.MC.gui.screen() == null) {
               KeyMapping.setAll();
            }
         }

         PvPHelperModule.this.field_417__PvPHelperModule_burPSrM33yq5oOvQ_1tmcjdr.й0();
         this.З = PvPHelperModule.ChestplatePhase.IDLE;
         this.Ю = null;
         this.рП = -1;
         this.рф = 0;
         this.рл = 0;
         this.рД = 0;
         this.рШ = 0;
         this.ПМ = false;
         this.Пч = false;
         this.Пп = false;
         this.му();
      }

      private boolean method_35_41e() {
         return this.method_35_44c() && !this.Пп;
      }

      private void method_30(LivingEntity var1) {
         Vec3 var2 = MinecraftAccess.MC.player.getDeltaMovement();
         Vec3 var3 = var1.getDeltaMovement();
         if (this.рР != var1.getId()) {
            this.рР = var1.getId();
            this.Ей = var2;
            this.ЕЯ = var3;
            this.зМ = MinecraftAccess.MC.player.getYRot();
            this.зч = MinecraftAccess.MC.player.getXRot();
            this.зп = var1.getYRot();
            this.зЫ = var1.getXRot();
            this.ЕЦ = Vec3.ZERO;
            this.Е4 = Vec3.ZERO;
            this.з诶 = 0.0F;
            this.зБ = 0.0F;
            this.з西 = 0.0F;
            this.зК = 0.0F;
            this.ПЫ = false;
         } else {
            float var4 = MinecraftAccess.MC.player.getYRot();
            float var5 = MinecraftAccess.MC.player.getXRot();
            float var6 = var1.getYRot();
            float var7 = var1.getXRot();
            Vec3 var8 = this.method_5f(MinecraftAccess.MC.player, this.Ей, this.зМ, this.зч);
            Vec3 var9 = this.method_5f(var1, this.ЕЯ, this.зп, this.зЫ);
            Vec3 var10 = this.Л(var2.subtract(var8), 1.25);
            Vec3 var11 = this.Л(var3.subtract(var9), 0.75);
            this.ЕЦ = this.ЕЦ.scale(0.55).add(var10.scale(0.45));
            this.Е4 = this.Е4.scale(0.65).add(var11.scale(0.35));
            this.з诶 = this.з诶 * 0.55F + this.ю必(var4 - this.зМ) * 0.45F;
            this.зБ = this.зБ * 0.55F + (var5 - this.зч) * 0.45F;
            this.з西 = this.з西 * 0.65F + this.ю必(var6 - this.зп) * 0.35F;
            this.зК = this.зК * 0.65F + (var7 - this.зЫ) * 0.35F;
            this.Ей = var2;
            this.ЕЯ = var3;
            this.зМ = var4;
            this.зч = var5;
            this.зп = var6;
            this.зЫ = var7;
            this.ПЫ = true;
         }
      }

      private Vec3 method_5f(LivingEntity var1, Vec3 var2, float var3, float var4) {
         if (var1.isFallFlying()) {
            return this.З(var1, var2, var3, var4);
         } else {
            return var1.onGround() ? new Vec3(var2.x * 0.91, 0.0, var2.z * 0.91) : var2.add(0.0, -0.08, 0.0).multiply(0.91, 0.98, 0.91);
         }
      }

      private void м西() {
         if (MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.рП = InventoryActions.findBestChestplateSlot();
            this.рД = 20;
            this.З = PvPHelperModule.ChestplatePhase.EQUIP_CHESTPLATE;
         } else if (MinecraftAccess.MC.player.isFallFlying()) {
            MinecraftAccess.MC.player.stopFallFlying();
         } else {
            this.мЪ();
         }
      }

      private void мп() {
         if (PvPHelperModule.this.诶Л() && this.рШ <= 0) {
            AttackAuraModule var1 = PvPHelperModule.this.method_423__AttackAuraModule_1jwj91e();
            LivingEntity var2 = var1 == null ? null : this.method_5f(96.0F);
            if (PvPHelperModule.this.С(var2) && this.Э(var2)) {
               this.method_30(var2);
               if (this.ПЫ) {
                  int var3 = this.method_5f(var2, 80);
                  int var4 = PvPHelperModule.this.chestplatePreswapSetting.getValue().intValue();
                  if (var3 >= 1 && var3 <= var4) {
                     this.Л(var2, false);
                  }
               }
            } else if (!MinecraftAccess.MC.player.isFallFlying() || !MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
               this.му();
            }
         } else {
            this.му();
         }
      }

      private void мФ() {
         this.мП();
         this.рШ = 20;
      }

      private void мъ() {
         this.З = PvPHelperModule.ChestplatePhase.IDLE;
         this.Ю = null;
         this.рП = -1;
         this.рф = 0;
         this.рл = 0;
         this.рД = 0;
         this.рШ = 2;
         this.ПМ = false;
         this.Пч = false;
         this.му();
      }

      private float юй(float var1) {
         return Math.max(-90.0F, Math.min(90.0F, var1));
      }

      private void мО() {
         if (!this.ПМ && !MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.мь();
         } else {
            if (this.рП < 0) {
               this.рП = InventoryActions.findBestChestplateSlot();
            }

            if (this.рП != -1 && this.рл < 4) {
               this.ПМ = true;
               if (PvPHelperModule.this.Э(this.рП)) {
                  this.ПМ = false;
                  this.рл++;
                  if (!MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                     this.мь();
                  } else {
                     this.рД = 8;
                     this.рф = 0;
                     this.З = PvPHelperModule.ChestplatePhase.WAIT_CHESTPLATE;
                  }
               }
            } else {
               this.мФ();
            }
         }
      }

      private void мГ() {
         if (this.рШ > 0) {
            this.рШ--;
         }

         if (!this.method_35_44c()) {
            this.мп();
         } else if (PvPHelperModule.this.诶Л()
            && PvPHelperModule.this.С(this.Ю)
            && PvPHelperModule.this.autoMaceSetting.getValue()
            && PvPHelperModule.this.useChestSetting.getValue()) {
            if (--this.рД > 0) {
               switch (this.З) {
                  case IDLE:
                  default:
                     break;
                  case EQUIP_CHESTPLATE:
                     this.мО();
                     break;
                  case WAIT_CHESTPLATE:
                     this.мц();
                     break;
                  case WAIT_GLIDING_STOP:
                     this.м西();
               }
            } else if (!this.ПМ && this.method_35_443()) {
               this.мЪ();
            } else {
               this.мФ();
            }
         } else {
            this.мФ();
         }
      }

      private LivingEntity method_5f(float var1) {
         AttackAuraModule var2 = PvPHelperModule.this.method_423__AttackAuraModule_1jwj91e();
         if (MinecraftAccess.MC.player != null && MinecraftAccess.MC.level != null && !(var1 <= 0.0F) && var2 != null) {
            List<LivingEntity> var3 = EntityTargetQuery.method_33__List_1wvunsu(var2.method_444__cCSVaCuFLEOR5i6a_BRFmICxeoy9fc07f_w5l10u());
            Vec3 var4 = MinecraftAccess.MC.player.position();
            Vec3 var5 = MinecraftAccess.MC.player.getDeltaMovement();
            LivingEntity var6 = null;
            double var7 = Double.MAX_VALUE;

            for (LivingEntity var10 : var3) {
               if (var10 instanceof Player var11 && SelectedPlayerHighlight.isSelected(var11)) {
                  return var10;
               }

               Vec3 var22 = var10.position().subtract(var4);
               Vec3 var12 = var10.getDeltaMovement().subtract(var5);
               double var13 = var12.lengthSqr();
               double var15 = var13 < 1.0E-6 ? 0.0 : -var22.dot(var12) / var13;
               var15 = Mth.clamp(var15, 0.0, 80.0);
               Vec3 var17 = var22.add(var12.scale(var15));
               double var18 = var22.dot(var5);
               double var20 = var17.lengthSqr() + var15 * 0.01 + (var18 <= 0.0 ? 10000.0 : 0.0);
               if (var20 < var7) {
                  var7 = var20;
                  var6 = var10;
               }
            }

            return var6;
         } else {
            return null;
         }
      }

      private void мж() {
         LivingEntity var1 = this.Ю;
         if (PvPHelperModule.this.诶Л() && PvPHelperModule.this.С(var1) && this.method_35_443()) {
            this.Пп = true;

            try {
               MinecraftAccess.MC.gameMode.attack(MinecraftAccess.MC.player, var1);
            } finally {
               this.Пп = false;
               this.мъ();
            }
         } else {
            this.мП();
         }
      }

      private Vec3 З(LivingEntity var1, Vec3 var2, float var3, float var4) {
         Vec3 var5 = var1.calculateViewVector(var4, var3);
         double var6 = Math.hypot(var5.x, var5.z);
         double var8 = Math.hypot(var2.x, var2.z);
         double var10 = var5.length();
         double var12 = (double)var4 * Math.PI / 180.0;
         double var14 = Math.cos(var12);
         var14 = var14 * var14 * Math.min(1.0, var10 / 0.4);
         Vec3 var16 = var2.add(0.0, -0.08 + var14 * 0.06, 0.0);
         if (var16.y < 0.0 && var6 > 0.0) {
            double var17 = var16.y * -0.1 * var14;
            var16 = var16.add(var5.x / var6 * var17, var17, var5.z / var6 * var17);
         }

         if (var12 < 0.0 && var6 > 0.0) {
            double var20 = var8 * -Math.sin(var12) * 0.04;
            var16 = var16.add(-var5.x / var6 * var20, var20 * 3.2, -var5.z / var6 * var20);
         }

         if (var6 > 0.0) {
            var16 = var16.add((var5.x / var6 * var8 - var16.x) * 0.1, 0.0, (var5.z / var6 * var8 - var16.z) * 0.1);
         }

         return var16.multiply(0.99, 0.98, 0.99);
      }

      private void мЪ() {
         if (this.Пч) {
            this.мж();
         } else {
            this.мъ();
         }
      }

      private boolean Ц(LivingEntity var1) {
         if (!PvPHelperModule.this.onlyWithAttackAuraSetting.getValue()) {
            return true;
         } else {
            AttackAuraModule var2 = PvPHelperModule.this.method_423__AttackAuraModule_1jwj91e();
            return var2 != null && var2.method_420__LivingEntity_2zo57r() == var1;
         }
      }
   }

   private static enum RecoveryPhase {
      IDLE,
      EQUIP_CHESTPLATE,
      WAIT_CHESTPLATE,
      EQUIP_ELYTRA,
      CONFIRM_ELYTRA,
      RESUME_FLIGHT,
      WAIT_SLOT_RESTORE;
   }

   private final class RecoveryState {
      private PvPHelperModule.RecoveryPhase З;
      private int зз;
      private int зр;
      private int зГ;
      private int зт;
      private int зА;
      private int зг;
      private boolean ПЗ;
      private boolean ПН;

      private RecoveryState() {
         Objects.requireNonNull(PvPHelperModule.this);
         super();
         this.З = PvPHelperModule.RecoveryPhase.IDLE;
         this.зз = -1;
         this.зр = -1;
         this.зГ = -1;
      }

      private void _Ш() {
         if (!PvPHelperModule.this.诶Л()) {
            this.Вф(false);
         } else {
            if (this.зр < 0 || this.зр > 8 || !PvPHelperModule.this.ь.contains(MinecraftAccess.MC.player.getInventory().getItem(this.зр).getItem())) {
               this.зр = PvPHelperModule.this.лЛ();
            }

            if (this.зр == -1) {
               this._Э();
            } else {
               if (PvPHelperModule.this.ла() != this.зр) {
                  PvPHelperModule.this.必(this.зр);
               }

               this.З = this.ПН ? PvPHelperModule.RecoveryPhase.EQUIP_ELYTRA : PvPHelperModule.RecoveryPhase.WAIT_SLOT_RESTORE;
               this.зт = 1;
               this.ПЗ = true;

               try {
                  MinecraftAccess.MC.startAttack();
               } finally {
                  this.ПЗ = false;
               }

               if (this.ПН) {
                  this._с();
               }
            }
         }
      }

      private boolean СН() {
         return this.З != PvPHelperModule.RecoveryPhase.IDLE;
      }

      private void _Ъ() {
         this.ПН = false;
         this.зА = 0;
         this.зг = 0;
         this.З = PvPHelperModule.RecoveryPhase.WAIT_SLOT_RESTORE;
         this.зт = 1;
      }

      private void _с() {
         if (MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this._Р();
         } else {
            int var1 = TrackedInventoryActions.findItemMenuSlot(Items.ELYTRA);
            if (var1 != -1 && PvPHelperModule.this.Э(var1)) {
               if (MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                  this._Р();
               } else {
                  this.З = PvPHelperModule.RecoveryPhase.CONFIRM_ELYTRA;
               }
            }
         }
      }

      private void _Х() {
         this.З = PvPHelperModule.RecoveryPhase.WAIT_CHESTPLATE;
         this.зт = 1;
      }

      private void _И() {
         if (!MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this._Х();
         } else {
            if (this.зГ < 0) {
               this.зГ = InventoryActions.findBestChestplateSlot();
            }

            if (this.зГ == -1) {
               this.ПН = false;
               this._Ш();
            } else if (PvPHelperModule.this.Э(this.зГ)) {
               this.зГ = -1;
               this._Х();
            }
         }
      }

      private boolean С诶() {
         return PvPHelperModule.this.spearElytraSetting.getValue()
            && MinecraftAccess.MC.player.isFallFlying()
            && MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
      }

      private boolean С4() {
         return this.ПЗ;
      }

      private void Вф(boolean var1) {
         if (var1 && PvPHelperModule.this.诶Л()) {
            if (this.ПН) {
               if (MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                  PvPHelperModule.this.method_38_31();
               } else {
                  int var2 = TrackedInventoryActions.findItemMenuSlot(Items.ELYTRA);
                  if (var2 != -1 && PvPHelperModule.this.Э(var2) && MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
                     PvPHelperModule.this.method_38_31();
                  }
               }
            }

            if (this.зз != -1 && PvPHelperModule.this.ла() != this.зз) {
               PvPHelperModule.this.必(this.зз);
            }
         }

         this.З = PvPHelperModule.RecoveryPhase.IDLE;
         this.зз = -1;
         this.зр = -1;
         this.зГ = -1;
         this.зт = 0;
         this.зА = 0;
         this.зг = 0;
         this.ПЗ = false;
         this.ПН = false;
      }

      private void лВ() {
         if (this.зт <= 0 || --this.зт <= 0) {
            this.лд();
         }
      }

      private void _Э() {
         if (this.ПН) {
            this.З = PvPHelperModule.RecoveryPhase.EQUIP_ELYTRA;
         } else {
            this.З = PvPHelperModule.RecoveryPhase.WAIT_SLOT_RESTORE;
            this.зт = 0;
         }
      }

      private void _н() {
         if (!MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this.зг = 0;
            this.З = PvPHelperModule.RecoveryPhase.EQUIP_ELYTRA;
         } else if (MinecraftAccess.MC.player.onGround()) {
            this._Ъ();
         } else if (this.зт > 0) {
            this.зт--;
         } else {
            if (MinecraftAccess.MC.player.isFallFlying()) {
               this.зг++;
            } else {
               this.зг = 0;
               PvPHelperModule.this.method_38_31();
            }

            if (this.зА > 0) {
               this.зА--;
            }

            if (this.зг >= 2 || this.зА <= 0) {
               this._Ъ();
            }
         }
      }

      private void лд() {
         if (this.зз != -1 && PvPHelperModule.this.诶Л() && PvPHelperModule.this.ла() != this.зз) {
            PvPHelperModule.this.必(this.зз);
         }

         this.Вф(false);
      }

      private void _т() {
         if (PvPHelperModule.this.诶Л() && !PvPHelperModule.this.诶O()) {
            int var1 = PvPHelperModule.this.лЛ();
            if (var1 != -1) {
               this.зз = PvPHelperModule.this.ла();
               this.зр = var1;
               if (this.С诶()) {
                  int var2 = InventoryActions.findBestChestplateSlot();
                  if (var2 != -1) {
                     this.зГ = var2;
                     this.ПН = true;
                     this.З = PvPHelperModule.RecoveryPhase.EQUIP_CHESTPLATE;
                     return;
                  }
               }

               this._Ш();
            }
         }
      }

      private void _l() {
         if (this.СН()) {
            if (!PvPHelperModule.this.诶Л()) {
               this.Вф(false);
            } else {
               switch (this.З) {
                  case IDLE:
                  default:
                     break;
                  case EQUIP_CHESTPLATE:
                     this._И();
                     break;
                  case WAIT_CHESTPLATE:
                     this._Я();
                     break;
                  case EQUIP_ELYTRA:
                     this._с();
                     break;
                  case CONFIRM_ELYTRA:
                     this._к();
                     break;
                  case RESUME_FLIGHT:
                     this._н();
                     break;
                  case WAIT_SLOT_RESTORE:
                     this.лВ();
               }
            }
         }
      }

      private void _к() {
         if (MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
            this._Р();
         } else {
            this.З = PvPHelperModule.RecoveryPhase.EQUIP_ELYTRA;
         }
      }

      private void _Р() {
         this.зГ = -1;
         this.З = PvPHelperModule.RecoveryPhase.RESUME_FLIGHT;
         this.зт = 1;
         this.зА = 8;
         this.зг = 0;
      }

      private void _Я() {
         if (this.зт <= 0 || --this.зт <= 0) {
            if (MinecraftAccess.MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA)) {
               this.зГ = InventoryActions.findBestChestplateSlot();
               this.З = PvPHelperModule.RecoveryPhase.EQUIP_CHESTPLATE;
            } else {
               this._Ш();
            }
         }
      }
   }

   private final class SlotSet {
      private final Set<Integer> ЕЖ;
      private static final double ЕщЕ = 128.0;
      private static final double ЕщЗ = 0.99;
      private static final double ЕщН = -0.05;
      private static final double ЕщЩ = 0.5;
      private static final double Еща = 0.25;

      private SlotSet() {
         Objects.requireNonNull(PvPHelperModule.this);
         super();
         this.ЕЖ = new HashSet<>();
      }

      private void ТГ() {
         this.ЕЖ.clear();
      }

      private BlockPos method_44f__BlockPos_8chxhf(Arrow var1) {
         Vec3 var2 = var1.position();
         Vec3 var3 = var1.getDeltaMovement();

         for (int var4 = 0; var4 < 160; var4++) {
            Vec3 var5 = var2.add(var3);
            BlockHitResult var6 = MinecraftAccess.MC.level.clip(new ClipContext(var2, var5, Block.COLLIDER, Fluid.NONE, var1));
            if (var6.getType() == Type.BLOCK) {
               return this.я(var6);
            }

            var2 = var5;
            var3 = var3.scale(0.99).add(0.0, -0.05, 0.0);
         }

         return null;
      }

      private void method_4f__void(BlockPos var1) {
         BlockPos var2 = var1.below();
         Vec3 var3 = Vec3.atCenterOf(var2).add(0.0, 0.5, 0.0);
         BlockHitResult var4 = new BlockHitResult(var3, Direction.UP, var2, false);
         MinecraftAccess.MC.gameMode.useItemOn(MinecraftAccess.MC.player, InteractionHand.MAIN_HAND, var4);
      }

      private void я(BlockPos var1, int var2, int var3) {
         int var4 = PvPHelperModule.this.ла();

         try {
            PvPHelperModule.this.必(var2);
            this.method_4f__void(var1);
            PvPHelperModule.this.必(var3);
            this.Ы(var1);
         } finally {
            if (PvPHelperModule.this.诶Л() && PvPHelperModule.this.ла() != var4) {
               PvPHelperModule.this.必(var4);
            }
         }
      }

      private boolean ш(BlockPos var1) {
         BlockState var2 = MinecraftAccess.MC.level.getBlockState(var1);
         BlockState var3 = MinecraftAccess.MC.level.getBlockState(var1.below());
         return var2.canBeReplaced() && var3.isFaceSturdy(MinecraftAccess.MC.level, var1.below(), Direction.UP);
      }

      private boolean 必(BlockPos var1) {
         return MinecraftAccess.MC.player.isWithinBlockInteractionRange(var1.below(), 0.0)
            && MinecraftAccess.MC.player.isWithinBlockInteractionRange(var1, 0.0);
      }

      private BlockPos я(BlockHitResult var1) {
         BlockPos var2 = var1.getBlockPos();
         BlockPos var3 = var1.getDirection() == Direction.UP ? var2.above() : var2;

         for (int var4 = 2; var4 >= -4; var4--) {
            BlockPos var5 = var3.offset(0, var4, 0);
            if (this.ш(var5)) {
               return var5;
            }
         }

         return null;
      }

      private void Ы(BlockPos var1) {
         Vec3 var2 = Vec3.atCenterOf(var1).add(0.0, 0.25, 0.0);
         BlockHitResult var3 = new BlockHitResult(var2, Direction.UP, var1, false);
         MinecraftAccess.MC.gameMode.useItemOn(MinecraftAccess.MC.player, InteractionHand.MAIN_HAND, var3);
      }

      private void Тш() {
         if (!PvPHelperModule.this.instantMinecartSetting.getValue() || !PvPHelperModule.this.诶Л()) {
            this.ТГ();
         } else if (!PvPHelperModule.this.诶O()) {
            this.ЕЖ.removeIf(var0 -> MinecraftAccess.MC.level.getEntity(var0) == null);

            for (Arrow var2 : MinecraftAccess.MC
               .level
               .getEntitiesOfClass(Arrow.class, MinecraftAccess.MC.player.getBoundingBox().inflate(128.0), var0 -> var0.getOwner() == MinecraftAccess.MC.player)) {
               if (!this.ЕЖ.contains(var2.getId())) {
                  if (var2.tickCount > 10) {
                     this.ЕЖ.add(var2.getId());
                  } else {
                     BlockPos var3 = this.method_44f__BlockPos_8chxhf(var2);
                     if (var3 != null && this.必(var3)) {
                        int var4 = PvPHelperModule.this.С(Items.RAIL);
                        int var5 = PvPHelperModule.this.С(Items.TNT_MINECART);
                        if (var4 != -1 && var5 != -1) {
                           this.ЕЖ.add(var2.getId());
                           this.я(var3, var4, var5);
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private final class TargetTracker {
      private static final double а2 = 6.0;
      private static final long сХ = 0L;
      private static final long с1 = 0L;
      private static final long сн = 0L;
      private static final double а6 = 0.0;
      private static final float Шб = 0.0F;
      private static final double а8 = 0.0;
      private static final double аю = 0.0;
      private static final double ам = 0.0;
      private static final double аь = 0.0;
      private static final double аи = 0.0;
      private UUID Й;
      private UUID Ф;
      private long с_;
      private long с0;
      private long су;
      private int РФ;
      private float ШС;
      private boolean 必ю;
      private boolean 必м;
      private long сI;
      private Vec3 ЕЖ;
      private Vec3 ЕЭ;
      private static final long ЩЪИ = 50L;
      private static final long ЩЪ9 = 500L;
      private static final long ЩЪк = 200L;
      private static final float ЩЪ3 = (float) (Math.PI / 180.0);
      private static final long ЩЪ衣 = 400L;
      private static final float ЩЪХ = 10.0F;
      private static final double ЩЪ1 = 0.05;
      private static final double ЩЪн = 0.4;
      private static final double ЩЪ_ = 2.5;
      private static final double ЩЪ0 = 2.5;
      private static final double ЩЪу = 2.5;
      private static final double ЩЪI = 2.5;
      private static final double ЩЪы = 2.5;
      private static final double ЩЪш = 0.05;
      private static final double ЩЪц = 0.12;
      private static final double ЩйЕ = 0.12;
      private static final double ЩйЗ = 0.08;
      private static final double ЩйН = 0.5;
      private static final double ЩйЩ = 6.0;
      private static final double Щйа = 1.0E-4;
      private static final double Щйс = 1.0E-6;
      private static final float Щйх = -1.0F;
      private static final int Щй必 = Integer.MIN_VALUE;

      private TargetTracker() {
         Objects.requireNonNull(PvPHelperModule.this);
         super();
      }

      private boolean М(LocalPlayer var1, long var2) {
         if (this.с_ <= var2 && this.су <= var2 && this.Ф != null) {
            return Math.abs(Mth.wrapDegrees(var1.getYRot() - this.ШС)) > 10.0F ? false : this.method_411__boolean(var1);
         } else {
            return false;
         }
      }

      private void I(MovementInputEvent var1) {
         var1.setForwardImpulse(0.0F);
         var1.setLeftImpulse(0.0F);
         var1.setForwardPressed(false);
         var1.setBackwardPressed(false);
         var1.setLeftPressed(false);
         var1.setRightPressed(false);
         var1.setJumping(false);
         var1.setSneaking(false);
         var1.setSprinting(false);
      }

      private void ч(MovementInputEvent var1) {
         var1.setForwardImpulse(-1.0F);
         var1.setLeftImpulse(0.0F);
         var1.setForwardPressed(false);
         var1.setBackwardPressed(true);
         var1.setLeftPressed(false);
         var1.setRightPressed(false);
         var1.setJumping(false);
         var1.setSneaking(false);
         var1.setSprinting(false);
      }

      private boolean method_37(long var1) {
         if (this.с0 <= var1) {
            this.с0 = 0L;
            return false;
         } else {
            return true;
         }
      }

      private void р(MovementInputEvent var1) {
         if (PvPHelperModule.this.comboAssistSetting.getValue() && MinecraftAccess.MC.player != null) {
            long var2 = System.currentTimeMillis();
            if (this.Б(MinecraftAccess.MC.player, var2)) {
               this.ч(var1);
            } else if (this.М(MinecraftAccess.MC.player, var2)) {
               this.method_35(var1);
            } else if (this.method_37(var2) || this.method_415__boolean(MinecraftAccess.MC.player, var2)) {
               this.I(var1);
            }
         }
      }

      private boolean Б(LocalPlayer var1, long var2) {
         if (this.сI <= var2 || var1 == null || this.ЕЖ == null || this.ЕЭ == null) {
            this.а1();
            return false;
         } else if (!var1.horizontalCollision && !var1.isInWater() && !var1.onClimbable() && !var1.isSwimming() && !var1.isPassenger()) {
            Vec3 var4 = var1.position().subtract(this.ЕЖ);
            double var5 = var4.x * this.ЕЭ.x + var4.z * this.ЕЭ.z;
            if (var5 >= 1.0) {
               this.а1();
               return false;
            } else {
               return true;
            }
         } else {
            this.а1();
            return false;
         }
      }

      private Vec3 б(Vec3 var1) {
         return new Vec3(var1.x, 0.0, var1.z);
      }

      private void аЗ() {
         if (this.必м) {
            if (MinecraftAccess.MC.options != null) {
               MinecraftAccess.MC.options.keySprint.setDown(this.Б(MinecraftAccess.MC.options.keySprint));
            }

            this.必м = false;
         }
      }

      private Player method_420__Player_z1vgfo() {
         if (MinecraftAccess.MC.hitResult instanceof EntityHitResult var1) {
            return var1.getEntity() instanceof Player var4 ? var4 : null;
         } else {
            return null;
         }
      }

      private Player Е(double var1) {
         if (MinecraftAccess.MC.level != null && !(var1 <= 0.0)) {
            Vec3 var3 = MinecraftAccess.MC.player.getEyePosition(1.0F);
            Vec3 var4 = MinecraftAccess.MC.player.getViewVector(1.0F);
            Vec3 var5 = var3.add(var4.scale(var1));
            BlockHitResult var6 = MinecraftAccess.MC.level.clip(new ClipContext(var3, var5, Block.COLLIDER, Fluid.NONE, MinecraftAccess.MC.player));
            AABB var7 = MinecraftAccess.MC.player.getBoundingBox().expandTowards(var4.scale(var1)).inflate(1.0, 1.0, 1.0);
            EntityHitResult var8 = ProjectileUtil.getEntityHitResult(MinecraftAccess.MC.player, var3, var5, var7, var1x -> {
               if (var1x instanceof Player var2 && this.М(MinecraftAccess.MC.player, var2)) {
                  return true;
               }

               return false;
            }, var1 * var1);
            if (var8 == null) {
               return null;
            } else {
               if (var6.getType() != Type.MISS) {
                  double var9 = var3.distanceToSqr(var8.getLocation());
                  double var11 = var3.distanceToSqr(var6.getLocation());
                  if (var11 < var9) {
                     return null;
                  }
               }

               return var8.getEntity() instanceof Player var13 ? var13 : null;
            }
         } else {
            return null;
         }
      }

      private boolean Е(Player var1, Player var2, double var3) {
         return this.Б(var1.getEyePosition(), var2.getBoundingBox()) <= var3 + 1.0E-4;
      }

      private double Б(Vec3 var1, AABB var2) {
         double var3 = Mth.clamp(var1.x, var2.minX, var2.maxX);
         double var5 = Mth.clamp(var1.y, var2.minY, var2.maxY);
         double var7 = Mth.clamp(var1.z, var2.minZ, var2.maxZ);
         return var1.distanceTo(new Vec3(var3, var5, var7));
      }

      private void аэ() {
         if (PvPHelperModule.this.comboAssistSetting.getValue() && this.必ю) {
            this.аЗ();
            this.必ю = false;
         }
      }

      private Player method_411__Player_z1vgfo(LocalPlayer var1) {
         Player var2 = this.method_420__Player_z1vgfo();
         if (!this.М(var1, var2)) {
            return null;
         } else {
            double var3 = this.l(var1);
            if (!this.Е(var1, var2, var3)) {
               return null;
            } else if (!PvPHelperModule.this.rayTracingSetting.getValue()) {
               return var2;
            } else {
               Player var5 = this.Е(var3);
               return var5 != null && var5.getUUID().equals(var2.getUUID()) ? var2 : null;
            }
         }
      }

      private boolean method_411__boolean(LocalPlayer var1) {
         if (this.method_37(System.currentTimeMillis())) {
            return false;
         } else if (this.Б(var1, System.currentTimeMillis())) {
            return false;
         } else {
            Player var2 = this.method_415__Player_z1vgfo(var1);
            if (PvPHelperModule.this.farStopSetting.getValue() && this.М(var1, var2) && this.Б(var1, var2)) {
               return false;
            } else if (!this.Б(MinecraftAccess.MC.options.keyUp) || this.Б(MinecraftAccess.MC.options.keyDown)) {
               return false;
            } else if (var1.isShiftKeyDown() || var1.isUsingItem()) {
               return false;
            } else if (!var1.isInWater() && !var1.onClimbable() && !var1.isSwimming()) {
               return !var1.isFallFlying() && !var1.isPassenger() && !var1.horizontalCollision
                  ? var1.isCreative() || var1.getFoodData().getFoodLevel() > 6
                  : false;
            } else {
               return false;
            }
         }
      }

      private void method_35(MovementInputEvent var1) {
         var1.setForwardImpulse(1.0F);
         var1.setLeftImpulse(0.0F);
         var1.setForwardPressed(true);
         var1.setBackwardPressed(false);
         var1.setLeftPressed(false);
         var1.setRightPressed(false);
         var1.setJumping(false);
         var1.setSneaking(false);
         var1.setSprinting(MinecraftAccess.MC.options.keySprint.isDown());
      }

      private double l(Player var1) {
         return var1.entityInteractionRange();
      }

      private void аЙ() {
         this.ан();
         this.аЗ();
      }

      private void б(LocalPlayer var1) {
         if (this.method_411__boolean(var1)) {
            MinecraftAccess.MC.options.keySprint.setDown(true);
            this.必м = true;
         }
      }

      private void ан() {
         this.Ф = null;
         this.РФ = Integer.MIN_VALUE;
         this.ШС = 0.0F;
      }

      private boolean Б(LocalPlayer var1, Player var2) {
         double var3 = this.l(var1);
         double var5 = this.l(var2);
         Vec3 var7 = this.б(var1.getDeltaMovement());
         Vec3 var8 = this.б(var2.getDeltaMovement());
         Vec3 var9 = var1.position().subtract(var2.position());
         double var10 = this.Е(var7, var8, var9);
         double var12 = 0.05 + Math.min(0.4, var10 * 2.5);
         double var14 = this.Б(var1.getEyePosition(), var2.getBoundingBox());
         double var16 = this.Б(var2.getEyePosition(), var1.getBoundingBox());
         Vec3 var18 = var1.getEyePosition().add(var7.scale(2.5));
         AABB var19 = var1.getBoundingBox().move(var7.scale(2.5));
         Vec3 var20 = var2.getEyePosition().add(var8.scale(2.5));
         AABB var21 = var2.getBoundingBox().move(var8.scale(2.5));
         double var22 = this.Б(var18, var21);
         double var24 = this.Б(var20, var19);
         if (var14 > var3) {
            return false;
         } else if (var24 <= var5 + var12) {
            return true;
         } else if (var16 <= var5 + 0.05) {
            return true;
         } else {
            return var22 >= var3 - 0.12 ? true : var14 >= var3 - Math.max(0.12, 0.08 + var12 * 0.5);
         }
      }

      private boolean Рк() {
         ModuleRegistry var1 = DimasikClient.getInstance().getManagers().getModules();
         return var1.getAttackAura().isEnabled() || var1.getTriggerBot().isEnabled();
      }

      private boolean М(LocalPlayer var1, Player var2) {
         if (var2 != null && var2 != var1 && var2.isAlive() && !var2.isRemoved()) {
            AntiBotModule var3 = DimasikClient.getInstance().getManagers().getModules().getAntiBot();
            return var3.isEnabled() && var3.Е2.contains(var2)
               ? false
               : !DimasikClient.getInstance().getManagers().getModules().getNoFriendDamage().isEnabled()
                  || !DimasikClient.getInstance().getManagers().getFriends().containsName(var2.getGameProfile().name());
         } else {
            return false;
         }
      }

      private void аЫ() {
         this.аЗ();
         this.Й = null;
         this.ан();
         this.с_ = 0L;
         this.с0 = 0L;
         this.必ю = false;
         this.су = 0L;
         this.а1();
      }

      private void а1() {
         this.сI = 0L;
         this.ЕЖ = null;
         this.ЕЭ = null;
      }

      private boolean method_39(long var1) {
         if (this.с_ <= var1) {
            this.с_ = 0L;
            this.Й = null;
            if (this.су <= var1) {
               this.су = 0L;
            }
         }

         return this.с_ > var1 || this.су > var1;
      }

      private void method_415__void(LocalPlayer var1, long var2) {
         float var4 = var1.getYRot() * (float) (Math.PI / 180.0);
         this.ЕЭ = new Vec3((double)Mth.sin((double)var4), 0.0, (double)(-Mth.cos((double)var4))).normalize();
         this.ЕЖ = var1.position();
         this.сI = var2 + 400L;
      }

      private void method_415__void(LocalPlayer var1, Player var2) {
         if (this.Ф == null || !this.Ф.equals(var2.getUUID())) {
            this.Ф = var2.getUUID();
            this.РФ = var1.tickCount + 1;
            this.ШС = var1.getYRot();
         }

         this.б(var1);
      }

      private void Е(LocalPlayer var1, Player var2, long var3, boolean var5) {
         this.ан();
         if (var5) {
            this.б(var1);
         } else {
            this.аЗ();
         }

         MinecraftAccess.MC.startAttack();
         this.Й = var2.getUUID();
         this.с_ = var3 + 500L;
         if (PvPHelperModule.this.selfProtectSetting.getValue()) {
            this.method_415__void(var1, var3);
            this.су = 0L;
            this.с0 = 0L;
         } else {
            this.су = var3 + 200L;
            this.с0 = this.су;
         }

         this.必ю = var5;
      }

      private boolean method_415__boolean(LocalPlayer var1) {
         return var1.getAttackStrengthScale(1.0F) >= 1.0F;
      }

      private void аЯ() {
         if (!PvPHelperModule.this.comboAssistSetting.getValue()) {
            this.аЫ();
         } else if (!PvPHelperModule.this.诶Л()) {
            this.аЫ();
         } else if (MinecraftAccess.MC.gui.screen() != null || MinecraftAccess.MC.player.isSpectator() || !MinecraftAccess.MC.player.isAlive()) {
            this.аЫ();
         } else if (!this.Рк() && !PvPHelperModule.this.诶O()) {
            long var1 = System.currentTimeMillis();
            boolean var3 = this.Б(MinecraftAccess.MC.player, var1);
            if (this.method_39(var1)) {
               if (!var3 && this.су > var1) {
                  this.с0 = Math.max(this.су, var1 + 50L);
               }
            } else if (!this.method_37(var1)) {
               if (!MinecraftAccess.MC.player.isUsingItem() && !this.Б(MinecraftAccess.MC.options.keyDown) && !MinecraftAccess.MC.player.isShiftKeyDown()) {
                  Player var4 = this.method_411__Player_z1vgfo(MinecraftAccess.MC.player);
                  if (!this.М(MinecraftAccess.MC.player, var4)) {
                     this.аЙ();
                  } else if (!this.method_415__boolean(MinecraftAccess.MC.player)) {
                     this.аЙ();
                  } else if (!this.method_411__boolean(MinecraftAccess.MC.player)) {
                     this.аЙ();
                     this.Е(MinecraftAccess.MC.player, var4, var1, false);
                  } else if (this.method_415__boolean(MinecraftAccess.MC.player, var4)) {
                     this.Е(MinecraftAccess.MC.player, var4, var1, true);
                  } else {
                     this.method_415__void(MinecraftAccess.MC.player, var4);
                  }
               } else {
                  this.аЙ();
               }
            }
         } else {
            this.аЙ();
         }
      }

      private boolean method_415__boolean(LocalPlayer var1, long var2) {
         if (PvPHelperModule.this.farStopSetting.getValue() && this.с_ <= var2 && this.су <= var2) {
            Player var4 = this.method_415__Player_z1vgfo(var1);
            return this.М(var1, var4) && this.Б(var1, var4);
         } else {
            return false;
         }
      }

      private boolean Б(KeyMapping var1) {
         return InputConstants.isKeyDown(MinecraftAccess.MC.getWindow(), var1.key.getValue());
      }

      private Player method_415__Player_z1vgfo(LocalPlayer var1) {
         Player var2 = this.method_420__Player_z1vgfo();
         return this.М(var1, var2) && this.Е(var1, var2, 6.0) ? var2 : null;
      }

      private double Е(Vec3 var1, Vec3 var2, Vec3 var3) {
         Vec3 var4 = new Vec3(var3.x, 0.0, var3.z);
         double var5 = var4.lengthSqr();
         if (var5 < 1.0E-6) {
            return 0.0;
         } else {
            Vec3 var7 = var4.normalize();
            Vec3 var8 = var2.subtract(var1);
            return Math.max(0.0, var8.dot(var7));
         }
      }

      private boolean method_415__boolean(LocalPlayer var1, Player var2) {
         return this.Ф != null && this.Ф.equals(var2.getUUID()) ? var1.tickCount >= this.РФ : false;
      }
   }

   private final class WeaponAttack {
      private PvPHelperModule.AttackPhase З;
      private LivingEntity Л;
      private int тч;
      private int тп;
      private long 必6;
      private boolean фц;
      private static final float ЕIг = 1000.0F;

      private WeaponAttack() {
         Objects.requireNonNull(PvPHelperModule.this);
         super();
         this.З = PvPHelperModule.AttackPhase.IDLE;
         this.тч = -1;
      }

      private void йж() {
         if (this.З == PvPHelperModule.AttackPhase.ATTACK_ARMED) {
            this.йО();
         }
      }

      private void method_34_8bf6(boolean var1) {
         if (var1 && this.сЦ() && PvPHelperModule.this.诶Л() && this.тч != -1) {
            PvPHelperModule.this.必(this.тч);
         }

         this.З = PvPHelperModule.AttackPhase.IDLE;
         this.Л = null;
         this.тч = -1;
         this.тп = 0;
         this.фц = false;
      }

      private boolean method_43b__boolean(LivingEntity var1) {
         return this.ш(var1) && (PvPHelperModule.this.forceSetting.getValue() || var1.isBlocking() && var1.getUseItem().is(Items.SHIELD));
      }

      private boolean с1() {
         return this.З == PvPHelperModule.AttackPhase.PREPARED_AXE || this.З == PvPHelperModule.AttackPhase.PREPARED_MACE;
      }

      private void йя() {
         if (this.сЦ()) {
            if (!PvPHelperModule.this.诶Л()) {
               this.method_34_8bf6(false);
            } else if (!this.с1()) {
               this.йО();
            } else if (--this.тп <= 0 || !PvPHelperModule.this.С(this.Л) || MinecraftAccess.MC.player.onGround()) {
               this.йО();
            }
         }
      }

      private boolean ст() {
         return this.фц;
      }

      private boolean I(LivingEntity var1, int var2, int var3) {
         try {
            if (PvPHelperModule.this.ла() != var2) {
               PvPHelperModule.this.必(var2);
            }

            this.фц = true;

            try {
               MinecraftAccess.MC.gameMode.attack(MinecraftAccess.MC.player, var1);
               MinecraftAccess.MC.player.swing(InteractionHand.MAIN_HAND);
            } finally {
               this.фц = false;
            }

            if (PvPHelperModule.this.诶Л() && PvPHelperModule.this.С(var1)) {
               if (PvPHelperModule.this.ла() != var3) {
                  PvPHelperModule.this.必(var3);
               }

               this.З = PvPHelperModule.AttackPhase.ATTACK_ARMED;
               return true;
            } else {
               this.йО();
               return false;
            }
         } catch (RuntimeException var8) {
            this.фц = false;
            this.йО();
            throw var8;
         }
      }

      private void й0() {
         if (this.с1()) {
            this.йО();
         }
      }

      private void йО() {
         if (this.тч != -1 && PvPHelperModule.this.诶Л() && PvPHelperModule.this.ла() != this.тч) {
            PvPHelperModule.this.必(this.тч);
         }

         this.method_34_8bf6(false);
      }

      private boolean сЦ() {
         return this.З != PvPHelperModule.AttackPhase.IDLE;
      }

      private void Й(LivingEntity var1) {
         if (PvPHelperModule.this.诶Л() && !PvPHelperModule.this.诶Ц() && PvPHelperModule.this.С(var1)) {
            if (PvPHelperModule.this.onlyWithAttackAuraSetting.getValue()) {
               AttackAuraModule var2 = PvPHelperModule.this.method_423__AttackAuraModule_1jwj91e();
               if (var2 == null || var2.method_420__LivingEntity_2zo57r() != var1) {
                  return;
               }
            }

            if (this.с1() && this.Л != var1) {
               this.йО();
            } else {
               long var8 = System.currentTimeMillis();
               long var4 = (long)(PvPHelperModule.this.delaySetting.getValue() * 1000.0F);
               if (this.с1() || var8 - this.必6 >= var4) {
                  int var6 = PvPHelperModule.this.лЗ();
                  if (var6 != -1) {
                     if (this.method_43b__boolean(var1)) {
                        int var7 = PvPHelperModule.this.лж();
                        if (var7 != -1) {
                           if (this.тч == -1) {
                              this.тч = PvPHelperModule.this.ла();
                           }

                           if (this.I(var1, var7, var6)) {
                              this.Л = null;
                              this.тп = 0;
                              this.必6 = var8;
                           }
                        }
                     } else {
                        if (this.тч == -1) {
                           this.тч = PvPHelperModule.this.ла();
                        }

                        if (PvPHelperModule.this.ла() != var6) {
                           PvPHelperModule.this.必(var6);
                        }

                        this.Л = null;
                        this.тп = 0;
                        this.З = PvPHelperModule.AttackPhase.ATTACK_ARMED;
                        this.必6 = var8;
                     }
                  }
               }
            }
         }
      }

      private void Т(LivingEntity var1) {
         if (PvPHelperModule.this.诶Л()
            && PvPHelperModule.this.autoMaceSetting.getValue()
            && this.З == PvPHelperModule.AttackPhase.IDLE
            && PvPHelperModule.this.С(var1)
            && PvPHelperModule.this.лЗ() != -1) {
            this.тч = PvPHelperModule.this.ла();
            this.Л = var1;
            this.тп = Math.max(20, PvPHelperModule.this.chestplatePreswapSetting.getValue().intValue() + 12);
            this.З = this.method_43b__boolean(var1) && PvPHelperModule.this.лж() != -1
               ? PvPHelperModule.AttackPhase.PREPARED_AXE
               : PvPHelperModule.AttackPhase.PREPARED_MACE;
         }
      }

      private boolean ш(LivingEntity var1) {
         return PvPHelperModule.this.С(var1) && (var1.getMainHandItem().is(Items.SHIELD) || var1.getOffhandItem().is(Items.SHIELD));
      }
   }

   private final class WindChargeAim {
      private final EntityMotionEstimator entityMotionEstimator;
      private final EntityMotionTracker entityMotionTracker;
      private final WindChargeInterceptSolver windChargeInterceptSolver;
      private final RateLimitedRotationStrategy rateLimitedRotationStrategy;
      private Player Г;
      private LocalPlayer р;
      private ClientLevel э;
      private boolean х西;
      private int Д诶;
      private int ДБ;
      private volatile boolean хК;
      private static final double аOю = 256.0;
      private static final double аOм = 50.0;
      private static final double аOь = 6.0;
      private static final double аOи = 4.0;
      private static final double аOе = 0.91F;
      private static final double аOМ = 0.98F;
      private static final double аOч = 0.3;

      private WindChargeAim() {
         Objects.requireNonNull(PvPHelperModule.this);
         super();
         this.entityMotionEstimator = new EntityMotionEstimator();
         this.entityMotionTracker = new EntityMotionTracker();
         this.windChargeInterceptSolver = new WindChargeInterceptSolver();
         this.rateLimitedRotationStrategy = new RateLimitedRotationStrategy();
         this.ДБ = -1;
      }

      private boolean у(Player var1) {
         return var1 != MinecraftAccess.MC.player
            && var1.isAlive()
            && !var1.isRemoved()
            && !var1.isSpectator()
            && var1.level() == MinecraftAccess.MC.level
            && PvPHelperModule.this.field_417__PvPHelperModule_WcokugRcs2CJweO8_17lz498.М(MinecraftAccess.MC.player, var1);
      }

      private InteractionHand method_42e__InteractionHand_mvgtrk() {
         if (MinecraftAccess.MC.player.getOffhandItem().is(Items.WIND_CHARGE)
            && !MinecraftAccess.MC.player.getCooldowns().isOnCooldown(MinecraftAccess.MC.player.getOffhandItem())) {
            return InteractionHand.OFF_HAND;
         } else {
            int var1 = PvPHelperModule.this.С(Items.WIND_CHARGE);
            return var1 != -1 && !MinecraftAccess.MC.player.getCooldowns().isOnCooldown(MinecraftAccess.MC.player.getInventory().getItem(var1))
               ? InteractionHand.MAIN_HAND
               : null;
         }
      }

      private void СЭ() {
         this.СЕ();
         Player var1 = null;
         double var2 = (double)(PvPHelperModule.this.antiMaceRangeSetting.getValue() * PvPHelperModule.this.antiMaceRangeSetting.getValue());

         for (Player var5 : MinecraftAccess.MC.level.players()) {
            if (this.у(var5)) {
               double var6 = MinecraftAccess.MC.player.distanceToSqr(var5);
               if (var6 < var2 || var6 == var2 && (var1 == null || var5.getId() < var1.getId())) {
                  var1 = var5;
                  var2 = var6;
               }
            }
         }

         if (var1 != this.Г) {
            this.entityMotionEstimator.reset();
         }

         this.Г = var1;
         if (this.Г != null) {
            this.method_429__a0Dev2Ug0jIidsi0_ZyHWu6XGrAdutND1_13l5u4l();
         }
      }

      private void Сд() {
         if (PvPHelperModule.this.诶Л()
            && MinecraftAccess.MC.getConnection() != null
            && !PvPHelperModule.this.诶O()
            && !MinecraftAccess.MC.player.isSpectator()
            && !MinecraftAccess.MC.player.isUsingItem()) {
            this.СЭ();
            if (this.Г != null && this.method_42e__InteractionHand_mvgtrk() != null) {
               RotationRequestManager var1 = DimasikClient.getInstance().getManagers().getRotationRequests();
               RequestedRotationService var2 = DimasikClient.getInstance().getServices().getRequestedRotationService();
               if (var2.getStrategy() == null) {
                  var2.getCameraRotation().set(MinecraftAccess.MC.player.getYRot(), MinecraftAccess.MC.player.getXRot());
                  var2.getAppliedRotation().set(MinecraftAccess.MC.player.getYRot(), MinecraftAccess.MC.player.getXRot());
               }

               this.rateLimitedRotationStrategy.setAngles(MinecraftAccess.MC.player.getYRot(), MinecraftAccess.MC.player.getXRot());
               if (var1.request(this.rateLimitedRotationStrategy, 6, 20)) {
                  this.х西 = true;
                  this.Д诶 = MinecraftAccess.MC.player.tickCount;
               }
            }
         }
      }

      private void и(PlayerSyncEvent.Post var1) {
         if (this.х西) {
            if (PvPHelperModule.this.诶Л()
               && this.э == MinecraftAccess.MC.level
               && this.р == MinecraftAccess.MC.player
               && MinecraftAccess.MC.getConnection() != null
               && !this.хК
               && !MinecraftAccess.MC.player.isPassenger()
               && MinecraftAccess.MC.gui.screen() == null
               && !MinecraftAccess.MC.player.isSpectator()
               && !MinecraftAccess.MC.player.isUsingItem()) {
               if (DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy() != this.rateLimitedRotationStrategy) {
                  this.method_31_36();
               } else {
                  this.СЭ();
                  InteractionHand var2 = this.method_42e__InteractionHand_mvgtrk();
                  if (this.Г != null && var2 != null) {
                     EntityMotionEstimator.Snapshot var3 = this.method_429__a0Dev2Ug0jIidsi0_ZyHWu6XGrAdutND1_13l5u4l();
                     double var4 = (double)var3.age() + Math.clamp((double)PlayerLatencyTracker.latencyMillis / 50.0, 0.0, 6.0);
                     MobEffectInstance var6 = this.Г.getEffect(MobEffects.LEVITATION);
                     boolean var7 = this.Г.isFallFlying()
                        && MinecraftAccess.MC
                           .level
                           .getEntitiesOfClass(FireworkRocketEntity.class, this.Г.getBoundingBox().inflate(4.0), Entity::isAlive)
                           .stream()
                           .anyMatch(var1x -> ((FireworkRocketEntityAccessor)var1x).dimasik$getAttachedEntity() == this.Г);
                     MotionProjection.Physics var8 = new MotionProjection.Physics(
                        this.Г.onGround(),
                        this.Г.isFallFlying(),
                        this.Г.getAbilities().flying,
                        this.Г.isInWater() || this.Г.isInLava(),
                        this.Г.onClimbable(),
                        this.Г.hasEffect(MobEffects.SLOW_FALLING),
                        var6 == null ? -1 : var6.getAmplifier(),
                        var7,
                        this.Г.isNoGravity() ? 0.0 : this.Г.getGravity(),
                        0.91F,
                        0.98F,
                        (double)this.Г.maxUpStep(),
                        this.Г.getInterpolation().yRot(),
                        this.Г.getInterpolation().xRot()
                     );
                     AABB var9 = this.Г.getBoundingBox().move(var3.position().subtract(this.Г.position()));
                     List<AABB> var10 = MotionProjection.projectBounds(
                        var9,
                        var3,
                        var8,
                        40 + (int)Math.ceil(var4) + 1,
                        (var1x, var2x) -> Entity.collideBoundingBox(this.Г, var2x, var1x, MinecraftAccess.MC.level, List.of()),
                        PlayerMotionPredictor::intersectsCobweb
                     );
                     EntityMotionTracker.Snapshot var11 = this.entityMotionTracker.snapshot();
                     Vec3 var12 = var11.inherited();
                     Vec3 var13 = var11.position().add(0.0, (double)MinecraftAccess.MC.player.getEyeHeight(), 0.0);
                     WindChargeInterceptSolver.Solution var14 = this.windChargeInterceptSolver.solve(var13, var12, var10, var4, this::Ю);
                     if (var14 == null) {
                        this.method_31_36();
                     } else {
                        int var15 = PvPHelperModule.this.ла();
                        float var16 = MinecraftAccess.MC.player.getYRot();
                        float var17 = MinecraftAccess.MC.player.getXRot();
                        this.rateLimitedRotationStrategy.setAngles(var14.yaw(), var14.pitch());

                        try {
                           if (var2 == InteractionHand.MAIN_HAND) {
                              PvPHelperModule.this.必(PvPHelperModule.this.С(Items.WIND_CHARGE));
                           }

                           MinecraftAccess.MC.player.setYRot(var14.yaw());
                           MinecraftAccess.MC.player.setXRot(var14.pitch());
                           if (MinecraftAccess.MC.gameMode.useItem(MinecraftAccess.MC.player, var2).consumesAction()) {
                              MinecraftAccess.MC.player.swing(var2);
                              return;
                           }
                        } finally {
                           MinecraftAccess.MC.player.setYRot(var16);
                           MinecraftAccess.MC.player.setXRot(var17);
                           PvPHelperModule.this.必(var15);
                           this.х西 = false;
                           this.ДБ = MinecraftAccess.MC.player.tickCount + 2;
                        }
                     }
                  } else {
                     this.method_31_36();
                  }
               }
            } else {
               this.method_31_36();
            }
         }
      }

      private double Ю(Vec3 var1, Vec3 var2) {
         BlockHitResult var3 = MinecraftAccess.MC.level.clipIncludingBorder(new ClipContext(var1, var2, Block.COLLIDER, Fluid.NONE, MinecraftAccess.MC.player));
         double var4 = var3.getType() == Type.MISS ? Double.POSITIVE_INFINITY : var1.distanceTo(var3.getLocation());

         for (Entity var7 : MinecraftAccess.MC
            .level
            .getEntities(
               MinecraftAccess.MC.player,
               new AABB(var1, var2).inflate(1.0),
               var1x -> var1x != this.Г
                     && var1x.isPickable()
                     && !var1x.isSpectator()
                     && !(var1x instanceof AbstractWindCharge)
                     && !var1x.is(EntityTypes.END_CRYSTAL)
            )) {
            AABB var8 = var7.getBoundingBox().inflate(0.3);
            if (var8.contains(var1)) {
               return 0.0;
            }

            Optional<Vec3> var9 = var8.clip(var1, var2);
            if (var9.isPresent()) {
               var4 = Math.min(var4, var1.distanceTo(var9.get()));
            }
         }

         return var4;
      }

      private void method_31_36() {
         DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.rateLimitedRotationStrategy);
         DimasikClient.getInstance().getServices().getRequestedRotationService().releaseStrategy(this.rateLimitedRotationStrategy);
         this.х西 = false;
         this.ДБ = -1;
         this.Г = null;
         this.р = null;
         this.э = null;
         this.entityMotionEstimator.reset();
      }

      private void СЛ() {
         if (PvPHelperModule.this.诶Л() && PvPHelperModule.this.antiMaceKeybindSetting.getValue() != -1) {
            if (!this.х西 || MinecraftAccess.MC.gui.screen() == null && MinecraftAccess.MC.player.tickCount - this.Д诶 <= 4) {
               if (this.ДБ >= 0 && MinecraftAccess.MC.player.tickCount >= this.ДБ) {
                  DimasikClient.getInstance().getManagers().getRotationRequests().complete(this.rateLimitedRotationStrategy);
                  this.ДБ = -1;
               }

               this.СЭ();
            } else {
               this.method_31_36();
            }
         } else {
            this.method_31_36();
         }
      }

      private void СЕ() {
         if (this.хК) {
            this.method_31_36();
            this.хК = false;
         }

         if (this.э != MinecraftAccess.MC.level || this.р != MinecraftAccess.MC.player) {
            this.method_31_36();
            this.э = MinecraftAccess.MC.level;
            this.р = MinecraftAccess.MC.player;
            this.entityMotionTracker.reset(MinecraftAccess.MC.player.position(), MinecraftAccess.MC.player.onGround());
         }
      }

      private void Т(PacketSendObservedEvent var1) {
         if (PvPHelperModule.this.诶Л() && PvPHelperModule.this.antiMaceKeybindSetting.getValue() != -1) {
            this.СЕ();
            if (var1.packet() instanceof ServerboundMovePlayerPacket var2) {
               Vec3 var4 = this.entityMotionTracker.snapshot().position();
               this.entityMotionTracker.update(new Vec3(var2.getX(var4.x), var2.getY(var4.y), var2.getZ(var4.z)), var2.isOnGround());
            } else if (var1.packet() instanceof ServerboundClientTickEndPacket) {
               this.entityMotionTracker.endTick();
            }
         }
      }

      private EntityMotionEstimator.Snapshot method_429__a0Dev2Ug0jIidsi0_ZyHWu6XGrAdutND1_13l5u4l() {
         Vec3 var1 = this.Г.getPositionCodec().getBase();
         if (var1.distanceToSqr(this.Г.position()) > 256.0) {
            var1 = this.Г.position();
         }

         return this.entityMotionEstimator
            .update(
               this.Г.getId(),
               MinecraftAccess.MC.player.tickCount,
               var1,
               this.Г.getKnownMovement(),
               this.Г.getInterpolation().yRot(),
               this.Г.getInterpolation().xRot()
            );
      }

      private boolean Iо() {
         return this.х西 || this.ДБ >= 0;
      }
   }

   private final class WindChargeState {
      private PvPHelperModule.WindPhase З;
      private int фФ;
      private int фЮ;
      private float фЖ;
      private float фЭ;

      private WindChargeState() {
         Objects.requireNonNull(PvPHelperModule.this);
         super();
         this.З = PvPHelperModule.WindPhase.IDLE;
         this.фФ = -1;
      }

      private void яЪ() {
         if (PvPHelperModule.this.诶Л() && !PvPHelperModule.this.诶O()) {
            int var1 = PvPHelperModule.this.С(Items.ENDER_PEARL);
            int sx = PvPHelperModule.this.С(Items.WIND_CHARGE);
            if (var1 != -1 && sx != -1) {
               this.фФ = PvPHelperModule.this.ла();
               this.фЖ = MinecraftAccess.MC.player.getYRot();
               this.фЭ = MinecraftAccess.MC.player.getXRot();
               this.З = PvPHelperModule.WindPhase.WAITING_WIND;
               this.фЮ = 3;
               PvPHelperModule.this.л4(true);
               PvPHelperModule.this.必(var1);
               MinecraftAccess.MC.options.keyJump.setDown(true);

               try {
                  PvPHelperModule.this.method_38_438();
               } finally {
                  MinecraftAccess.MC.options.keyJump.setDown(false);
               }
            }
         }
      }

      private void яы() {
         if (this.фФ != -1 && PvPHelperModule.this.诶Л() && PvPHelperModule.this.ла() != this.фФ) {
            PvPHelperModule.this.必(this.фФ);
         }

         this.IД(false);
      }

      private void яр() {
         if (this.бй()) {
            PvPHelperModule.this.л4(true);
            if (!PvPHelperModule.this.诶Л()) {
               this.IД(false);
            } else if (this.фЮ > 0) {
               this.фЮ--;
            } else {
               int var1 = PvPHelperModule.this.С(Items.WIND_CHARGE);
               if (var1 == -1) {
                  this.яы();
               } else {
                  float var2 = MinecraftAccess.MC.player.getYRot();
                  float var3 = MinecraftAccess.MC.player.getXRot();

                  try {
                     MinecraftAccess.MC.player.setYRot(this.фЖ);
                     MinecraftAccess.MC.player.setXRot(this.фЭ);
                     PvPHelperModule.this.必(var1);
                     PvPHelperModule.this.method_38_438();
                  } finally {
                     MinecraftAccess.MC.player.setYRot(var2);
                     MinecraftAccess.MC.player.setXRot(var3);
                     this.яы();
                  }
               }
            }
         }
      }

      private boolean бй() {
         return this.З != PvPHelperModule.WindPhase.IDLE;
      }

      private void IД(boolean var1) {
         if (var1 && this.бй() && PvPHelperModule.this.诶Л() && this.фФ != -1 && PvPHelperModule.this.ла() != this.фФ) {
            PvPHelperModule.this.必(this.фФ);
         }

         PvPHelperModule.this.л4(false);
         this.З = PvPHelperModule.WindPhase.IDLE;
         this.фФ = -1;
         this.фЮ = 0;
         this.фЖ = 0.0F;
         this.фЭ = 0.0F;
      }
   }

   private static enum WindPhase {
      IDLE,
      WAITING_WIND;
   }
}
