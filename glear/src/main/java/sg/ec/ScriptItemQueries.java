package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.RegistryOps;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.ProjectileItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.ItemAttributeModifiers.Entry;
import net.minecraft.world.item.component.KineticWeapon.Condition;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;

public class ScriptItemQueries {
   @ScriptMemberName("isEmpty")
   public boolean isEmpty(ItemStack stack) {
      return stack.isEmpty();
   }

   @ScriptMemberName("isOf")
   public boolean isOf(ItemStack stack, Item item) {
      return stack.is(item);
   }

   @ScriptMemberName("getUseAction")
   public String getUseAction(ItemStack stack) {
      return stack.getUseAnimation().getSerializedName();
   }

   @ScriptMemberName("isThrowable")
   public boolean isThrowable(ItemStack stack) {
      return stack.getItem() instanceof SplashPotionItem || stack.getItem() instanceof ProjectileItem;
   }

   @ScriptMemberName
   public boolean method_34(ItemStack stack) {
      return stack.isEnchanted();
   }

   @ScriptMemberName("isIn")
   public boolean isIn(ItemStack stack, TagKey<Item> tag) {
      return stack.is(tag);
   }

   @ScriptMemberName
   public static LuaJsonObject method_32__IC0mW3R1YDUl4h4Q_s757kr(ItemStack stack) {
      RegistryOps<JsonElement> var1 = RegistryOps.create(JsonOps.INSTANCE, Minecraft.getInstance().level.registryAccess());
      DataComponentMap var2 = stack.getComponents();
      JsonElement var3 = (JsonElement)DataComponentMap.CODEC.encodeStart(var1, var2).getOrThrow();
      return new LuaJsonObject(var3.getAsJsonObject());
   }

   @ScriptMemberName
   public ItemStack method_32(Item item) {
      return item.getDefaultInstance();
   }

   @ScriptMemberName("shouldTranslateItem")
   public boolean shouldTranslateItem(ItemStack stack) {
      int var2 = ((ItemHandAnimationState)(Object)stack).hMI5_0$getTransform();
      return var2 == 0
         ? false
         : !stack.is(ConventionalItemTags.RODS)
               && !stack.is(ConventionalItemTags.TOOLS)
               && !stack.is(ItemTags.SWORDS)
               && !stack.is(ConventionalItemTags.MACE_TOOLS)
               && stack.getUseAnimation() != ItemUseAnimation.BLOCK
               && !(this.method_32__float(stack) > 0.0F)
            || stack.getUseAnimation() == ItemUseAnimation.EAT
            || stack.getUseAnimation() == ItemUseAnimation.DRINK
            || stack.getUseAnimation() == ItemUseAnimation.SPYGLASS;
   }

   @ScriptMemberName
   public void Я(ItemStack stack) {
      ItemStack var2 = stack.getItem().getDefaultInstance();
      copyComponent(stack, var2, DataComponents.ENCHANTMENTS);
      copyComponent(stack, var2, DataComponents.ITEM_MODEL);
      copyComponent(stack, var2, DataComponents.CUSTOM_MODEL_DATA);
      copyComponent(stack, var2, DataComponents.CUSTOM_DATA);
   }

   @ScriptMemberName
   public void Я(Item item) {
      ItemScriptRegistry.offHandItem = item.getDefaultInstance();
   }

   @ScriptMemberName
   public void method_31(ItemStack stack, boolean enabled) {
      if (Block.byItem(stack.getItem()) != Blocks.AIR) {
         ((ItemHandAnimationState)(Object)stack).hMI5_0$setRenderAsBlock(enabled);
      }
   }

   @ScriptMemberName
   public void method_32(ItemStack stack, boolean enabled) {
      ((ItemHandAnimationState)(Object)stack).hMI5_0$setTransform(enabled);
   }

   @ScriptMemberName
   public boolean Ш(ItemStack stack) {
      if (Block.byItem(stack.getItem()) == Blocks.AIR) {
         return false;
      } else {
         int var2 = ((ItemHandAnimationState)(Object)stack).hMI5_0$getRenderAsBlock();
         return var2 == 1 || var2 == -1;
      }
   }

   @ScriptMemberName("getName")
   public String getName(ItemStack stack) {
      return stack.getItem().toString();
   }

   @ScriptMemberName("isBlock")
   public boolean isBlock(ItemStack stack) {
      return Block.byItem(stack.getItem()) != Blocks.AIR;
   }

   @ScriptMemberName("isCustomTranslate")
   public boolean isCustomTranslate(ItemStack stack) {
      return ItemScriptRegistry.translateItem.getOrDefault(this.getName(stack), false);
   }

   @ScriptMemberName("isLantern")
   public boolean isLantern(ItemStack stack) {
      return Block.byItem(stack.getItem()) instanceof LanternBlock;
   }

   @ScriptMemberName
   public float method_32__float(ItemStack stack) {
      ItemAttributeModifiers var2 = (ItemAttributeModifiers)stack.getComponents().get(DataComponents.ATTRIBUTE_MODIFIERS);
      if (var2 == null) {
         return 0.0F;
      } else {
         float var3 = 0.0F;

         for (Entry var5 : var2.modifiers()) {
            if (var5.attribute().value() == Attributes.ATTACK_DAMAGE.value()) {
               var3 += (float)var5.modifier().amount();
            }
         }

         return var3;
      }
   }

   @ScriptMemberName
   public void method_32(ItemStack stack, double speed) {
      ((ItemHandAnimationState)(Object)stack).hMI5_0$setSwingSpeed((int)speed);
   }

   private static <T> void copyComponent(ItemStack source, ItemStack target, DataComponentType<T> component) {
      if (source.has(component)) {
         target.set(component, source.get(component));
      }
   }

   @ScriptMemberName
   public void method_31(Item item) {
      ItemScriptRegistry.mainHandItem = item.getDefaultInstance();
   }

   @ScriptMemberName("isChargedCrossbow")
   public boolean isChargedCrossbow(ItemStack stack) {
      return CrossbowItem.isCharged(stack);
   }

   @ScriptMemberName
   public String method_37(ItemStack stack) {
      return stack.getCustomName() != null ? stack.getCustomName().getString() : stack.getHoverName().getString();
   }

   @ScriptMemberName("getSpearData")
   public ScriptHitCapabilities getSpearData(ItemStack stack) {
      LocalPlayer var2 = Minecraft.getInstance().player;
      KineticWeapon var3 = (KineticWeapon)stack.get(DataComponents.KINETIC_WEAPON);
      int var4 = stack.getUseDuration(var2) - (var2.getUseItemRemainingTicks() + 1);
      int var5 = var3.delayTicks();
      boolean var6 = var4 < var3.dismountConditions().<Integer>map(Condition::maxDurationTicks).orElse(0) + var5;
      boolean var7 = var4 < var3.knockbackConditions().<Integer>map(Condition::maxDurationTicks).orElse(0) + var5;
      boolean var8 = var4 < var3.damageConditions().<Integer>map(Condition::maxDurationTicks).orElse(0) + var5;
      boolean var9 = var2.getTicksSinceLastKineticHitFeedback(0.0F) == 1.0F;
      return new ScriptHitCapabilities(var8, var7, var6, var9);
   }
}
