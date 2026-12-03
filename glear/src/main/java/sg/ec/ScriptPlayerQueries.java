package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;

public class ScriptPlayerQueries {
   @ScriptMemberName("isClimbing")
   public boolean isClimbing(AbstractClientPlayer player) {
      return player.onClimbable();
   }

   @ScriptMemberName("isTouchingWater")
   public boolean isTouchingWater(AbstractClientPlayer player) {
      return player.isInWater();
   }

   @ScriptMemberName("getMainItem")
   public ItemStack getMainItem(AbstractClientPlayer player) {
      return player.getMainHandItem();
   }

   @ScriptMemberName("getYaw")
   public double getYaw(AbstractClientPlayer player) {
      return (double)player.getYRot();
   }

   @ScriptMemberName("isUsingRiptide")
   public boolean isUsingRiptide(AbstractClientPlayer player) {
      return player.isAutoSpinAttack();
   }

   @ScriptMemberName("getAge")
   public int getAge(AbstractClientPlayer player) {
      return player.tickCount;
   }

   @ScriptMemberName
   public double method_433__double(AbstractClientPlayer player) {
      return player.getX();
   }

   @ScriptMemberName
   public boolean method_43c__boolean(AbstractClientPlayer player) {
      return player.isUnderWater();
   }

   @ScriptMemberName("getPitch")
   public double getPitch(AbstractClientPlayer player) {
      return (double)player.getXRot();
   }

   @ScriptMemberName
   public double method_43b__double(AbstractClientPlayer player) {
      return player.getZ();
   }

   @ScriptMemberName("getSpeed")
   public double getSpeed(AbstractClientPlayer player) {
      return player.getDeltaMovement().length();
   }

   @ScriptMemberName
   public boolean method_414__boolean(AbstractClientPlayer player) {
      return player.isScoping();
   }

   @ScriptMemberName
   public double method_32__double(AbstractClientPlayer player) {
      return player.getDeltaMovement().z();
   }

   @ScriptMemberName
   public String method_42f__String_10kvj7p(AbstractClientPlayer player, int offset) {
      return player.level().getBlockState(player.blockPosition().below().below(offset)).getBlock().builtInRegistryHolder().getRegisteredName();
   }

   @ScriptMemberName
   public double method_42f__double(AbstractClientPlayer player) {
      return (double)player.getHealth();
   }

   @ScriptMemberName("isOnGround")
   public boolean isOnGround(AbstractClientPlayer player) {
      return player.onGround();
   }

   @ScriptMemberName("isSwimming")
   public boolean isSwimming(AbstractClientPlayer player) {
      return player.isSwimming();
   }

   @ScriptMemberName("getOffhandItem")
   public ItemStack getOffhandItem(AbstractClientPlayer player) {
      return player.getOffhandItem();
   }

   @ScriptMemberName("isCrawling")
   public boolean isCrawling(AbstractClientPlayer player) {
      return player.isVisuallyCrawling();
   }

   @ScriptMemberName
   public double method_41d__double(AbstractClientPlayer player) {
      return player.getY();
   }

   @ScriptMemberName
   public double method_41e__double(AbstractClientPlayer player) {
      return player.getDeltaMovement().x();
   }

   @ScriptMemberName("isUsingItem")
   public boolean isUsingItem(AbstractClientPlayer player) {
      return player.isUsingItem();
   }

   @ScriptMemberName
   public String г(AbstractClientPlayer player, int offset) {
      return player.level().getBlockState(player.blockPosition().above().above().above(offset)).getBlock().builtInRegistryHolder().getRegisteredName();
   }

   @ScriptMemberName("isSneaking")
   public boolean isSneaking(AbstractClientPlayer player) {
      return player.isShiftKeyDown();
   }

   @ScriptMemberName
   public String method_42f__String_10kvj7p(AbstractClientPlayer player) {
      return player.level().getBlockState(player.blockPosition().below()).getBlock().builtInRegistryHolder().getRegisteredName();
   }

   @ScriptMemberName("getActiveHand")
   public InteractionHand getActiveHand(AbstractClientPlayer player) {
      return player.getUsedItemHand();
   }

   @ScriptMemberName("getSwingCount")
   public double getSwingCount(AbstractClientPlayer player) {
      return player instanceof LivingHandAnimationState var2 ? (double)var2.hMI5_0$getSwingCount() : 0.0;
   }

   @ScriptMemberName("isItemCoolingDown")
   public boolean isItemCoolingDown(ItemStack stack, AbstractClientPlayer player) {
      return player.getCooldowns().isOnCooldown(stack);
   }

   @ScriptMemberName("getYSpeed")
   public double getYSpeed(AbstractClientPlayer player) {
      return player.getDeltaMovement().y();
   }

   @ScriptMemberName
   public boolean method_42f__boolean(AbstractClientPlayer player, int offset) {
      return player.isPassenger();
   }
}
