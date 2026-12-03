package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class TriggerBotModule extends Module {
   private final BooleanSetting criticalHitsOnlySetting;
   private final BooleanSetting autoBreakShieldSetting;
   private final BooleanSetting onlyWhileSpaceHeldSetting;
   private final BooleanSetting syncWithTpsSetting;
   private final BooleanSetting skipWhileUsingItemSetting;
   private final BooleanSetting weaponOnlySetting;
   private final BooleanSetting resetSprintSetting;
   private final ElapsedTimer elapsedTimer;
   private boolean Щ弟;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PlayerTickEvent.Post> postListener;
   private static final String MODULE_NAME = new String("TriggerBot");
   private static final String MODULE_DESCRIPTION = new String("Автоматически атакует существ в радиусе");
   private static final String х西Х = new String("Бить только критами");
   private static final String х西1 = new String("Автоматически ломать щит");
   private static final String х西н = new String("Только при зажатом пробеле");
   private static final String х西_ = new String("Синхронизация с ТПС");
   private static final String х西0 = new String("Не бить при использовании");
   private static final String х西у = new String("Только с оружием");
   private static final String х西I = new String("Сбрасывать спринт");
   private static final float х西ы = 0.5F;
   private static final long х西ш = 450L;
   private static final float х西ц = 0.9F;
   private static final double хКЕ = 0.1F;
   private static final double хКЗ = 0.08;
   private static final double хКН = 2.5;
   private static final double хКЩ = 1.5;
   private static final double хКа = 0.05;
   private static final double хКс = 0.2;
   private static final double хКх = 0.3;
   private static final double хК必 = 0.3;
   private static final double хКП = 0.3;
   private static final double хКф = 0.3;

   private void Да() {
      if (MC.player == null || MC.level == null) {
         this.Щ弟 = true;
      } else if (MC.player.fallDistance > 0.1F && this.Фт()) {
         this.Щ弟 = false;
      } else {
         this.Щ弟 = true;
      }
   }

   private boolean я(Entity var1) {
      if (!this.autoBreakShieldSetting.getValue()) {
         return false;
      } else if (var1 instanceof LivingEntity var2) {
         int var3 = InventoryActions.findAxeSlot();
         if (var2.getUseItem().getItem() == Items.SHIELD && var3 != -1) {
            if (var3 < 9) {
               MC.getConnection().send(new ServerboundSetCarriedItemPacket(var3));
               MC.gameMode.attack(MC.player, var2);
               MC.player.swing(InteractionHand.MAIN_HAND);
               MC.getConnection().send(new ServerboundSetCarriedItemPacket(MC.player.getInventory().selected));
            } else {
               MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, var3, MC.player.getInventory().selected, ContainerInput.SWAP, MC.player);
               MC.gameMode.attack(MC.player, var2);
               MC.player.swing(InteractionHand.MAIN_HAND);
               MC.gameMode.handleContainerInput(MC.player.inventoryMenu.containerId, var3, MC.player.getInventory().selected, ContainerInput.SWAP, MC.player);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void lы(PlayerTickEvent var1) {
      if (DimasikClient.getInstance().getManagers().getModules().getAirStuck().isEnabled()) {
         this.Щ弟 = true;
      } else {
         this.Да();
      }

      if (!DimasikClient.getInstance().getManagers().getModules().getCriticals().isEnabled()) {
         this.ДЫ();
      }
   }

   public TriggerBotModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.criticalHitsOnlySetting = new BooleanSetting(х西Х, true);
      this.autoBreakShieldSetting = new BooleanSetting(х西1, true);
      this.onlyWhileSpaceHeldSetting = new BooleanSetting(х西н, false).visibleWhen(this.criticalHitsOnlySetting::getValue);
      this.syncWithTpsSetting = new BooleanSetting(х西_, false);
      this.skipWhileUsingItemSetting = new BooleanSetting(х西0, false);
      this.weaponOnlySetting = new BooleanSetting(х西у, false);
      this.resetSprintSetting = new BooleanSetting(х西I, true);
      this.elapsedTimer = new ElapsedTimer();
      this.Щ弟 = true;
      this.playerTickEventListener = this::lы;
      this.postListener = this::Ц;
      this.addSettings(
         new Setting[]{
            this.weaponOnlySetting,
            this.resetSprintSetting,
            this.criticalHitsOnlySetting,
            this.onlyWhileSpaceHeldSetting,
            this.syncWithTpsSetting,
            this.skipWhileUsingItemSetting,
            this.autoBreakShieldSetting
         }
      );
   }

   private boolean Фг() {
      return !MC.player.isInWater()
         && !MC.player.isInLava()
         && !MC.player.onClimbable()
         && !MC.player.getAbilities().flying
         && !MC.player.isPassenger()
         && !MC.player.hasEffect(MobEffects.BLINDNESS)
         && !MC.player.hasEffect(MobEffects.SLOW_FALLING)
         && !MC.player.hasEffect(MobEffects.LEVITATION)
         && !MC.player.isFallFlying();
   }

   private boolean ФВ() {
      return MC.player.fallDistance > 0.0 && !MC.player.onGround();
   }

   private boolean ФЭ() {
      if (MC.player.isInWater() || MC.player.onClimbable() || MC.player.getAbilities().flying) {
         return false;
      } else if (!MC.player.onGround()) {
         return false;
      } else {
         boolean var1 = this.Ц(MC.player.onGround() ? 2.5 : 1.5);
         boolean var2 = !this.ФШ();
         return var1 && var2;
      }
   }

   private void Ц(PlayerTickEvent.Post var1) {
      if (DimasikClient.getInstance().getManagers().getModules().getCriticals().isEnabled()) {
         this.ДЫ();
      }
   }

   private boolean Ц(double var1) {
      double var3 = MC.player.getX();
      double var5 = MC.player.getY();
      double var7 = MC.player.getZ();
      AABB var9 = new AABB(var3 - 0.3, var5 + (double)MC.player.getBbHeight(), var7 - 0.3, var3 + 0.3, var5 + var1, var7 + 0.3);
      return MC.level.getBlockCollisions(MC.player, var9).iterator().hasNext();
   }

   @Override
   public void onDisable() {
      this.Щ弟 = false;
      super.onDisable();
   }

   public boolean Фе() {
      if (MC.player == null) {
         return false;
      } else if (MC.player.isUsingItem() && this.skipWhileUsingItemSetting.getValue()) {
         return false;
      } else {
         ItemStack var1 = MC.player.getMainHandItem();
         boolean var2 = var1.is(ItemTags.SWORDS) || var1.is(ItemTags.AXES);
         if (!var2 && this.weaponOnlySetting.getValue()) {
            return false;
         } else {
            float var3 = this.syncWithTpsSetting.getValue() ? 0.0F : 0.5F;
            boolean var4 = this.elapsedTimer.hasElapsed(450L) && MC.player.getAttackStrengthScale(var3) > 0.9F;
            boolean var5 = MC.options.keyJump.isDown() || !MC.player.onGround();
            if (this.ФЭ()) {
               return var4;
            } else {
               boolean var6 = DimasikClient.getInstance().getManagers().getModules().getCriticals().isEnabled();
               boolean var7 = this.Фг();
               boolean var8 = this.ФВ();
               return var6
                  ? var4 && (!this.criticalHitsOnlySetting.getValue() || !var7 || this.onlyWhileSpaceHeldSetting.getValue() && !var5 || var8)
                  : var4 && (!this.criticalHitsOnlySetting.getValue() || !var7 || this.onlyWhileSpaceHeldSetting.getValue() && !var5 || var8 && this.Щ弟);
            }
         }
      }
   }

   private boolean ФШ() {
      boolean var1 = MC.player.getPose() == Pose.CROUCHING && MC.options.keyJump.isDown();
      double var2 = (double)MC.player.getBbHeight() + (var1 ? 0.05 : 0.2);
      return !this.Ц(var2);
   }

   private boolean Фт() {
      AABB var1 = MC.player.getBoundingBox().move(0.0, Math.min(MC.player.getDeltaMovement().y, 0.0) - 0.08, 0.0);
      return MC.level.getBlockCollisions(MC.player, var1).iterator().hasNext();
   }

   private void ДЫ() {
      if (MC.player != null
         && MC.level != null
         && MC.gameMode != null
         && MC.hitResult instanceof EntityHitResult var1
         && var1.getType() == Type.ENTITY
         && this.Фе()) {
         Entity var3 = var1.getEntity();
         MC.gameMode.attack(MC.player, var3);
         MC.player.swing(InteractionHand.MAIN_HAND);
         this.Щ弟 = false;
         this.elapsedTimer.reset();
         this.я(var3);
      }
   }

   public boolean ФД() {
      return this.isEnabled() && this.resetSprintSetting.getValue() && MC.player != null && MC.level != null && MC.hitResult instanceof EntityHitResult;
   }
}
