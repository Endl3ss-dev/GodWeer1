package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class AimingItemsModule extends Module {
   private final MultiToggleSetting elementsSetting;
   private final EventListener<PlayerTickEvent> tickListener;
   private static final String MODULE_NAME = new String("AimingItems");
   private static final String MODULE_DESCRIPTION = new String("Автоматически прицеливается на ценные предметы");
   private static final String ELEMENTS_LABEL = new String("Элементы");
   private static final String HEADS_OPTION = new String("Шары");
   private static final String ELYTRA_OPTION = new String("Элитра");
   private static final String ENCHANTED_APPLES_OPTION = new String("Чарки");
   private static final String SHARDS_OPTION = new String("Осколки");
   private static final String AURAS_OPTION = new String("Ауры");
   private static final String HEADS_SELECTION = new String("Шары");
   private static final String SHARDS_SELECTION = new String("Осколки");
   private static final String SHARD_NAME_FRAGMENT = new String("Осколок");
   private static final String ELYTRA_SELECTION = new String("Элитра");
   private static final String ENCHANTED_APPLES_SELECTION = new String("Чарки");
   private static final String AURAS_SELECTION = new String("Ауры");
   private static final String HUNTER_AURA_NAME = new String("Аура Охотника");
   private static final String ARMOR_TOUGHNESS_AURA_NAME = new String("Аура Твёрдости Брони");
   private static final String TELEPORT_AURA_NAME = new String("Аура Телепортации");
   private static final String WEALTH_AURA_NAME = new String("Аура Богача");
   private static final String FALL_PROTECTION_AURA_NAME = new String("Аура Защиты От Падения");
   private static final double ENTITY_HEIGHT_DIVISOR = 2.0;
   private static final double YAW_OFFSET_DEGREES = 90.0;

   private Vec2 getLookAngles(LocalPlayer player, Entity entity) {
      Vec3 eyePosition = player.getEyePosition(1.0F);
      Vec3 itemPosition = entity.getPosition(1.0F);
      double targetX = itemPosition.x;
      double targetY = itemPosition.y + (double)entity.getBbHeight() / 2.0;
      double targetZ = itemPosition.z;
      double deltaX = targetX - eyePosition.x;
      double deltaY = targetY - eyePosition.y;
      double deltaZ = targetZ - eyePosition.z;
      double horizontalDistance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
      float yaw = (float)(Math.toDegrees(Math.atan2(deltaZ, deltaX)) - 90.0);
      float pitch = (float)(-Math.toDegrees(Math.atan2(deltaY, horizontalDistance)));
      return new Vec2(yaw, pitch);
   }

   private boolean canAimAtItems() {
      AttackAuraModule attackAura = DimasikClient.getInstance().getManagers().getModules().getAttackAura();
      return (attackAura == null || attackAura.method_420__LivingEntity_2zo57r() == null)
         && !DimasikClient.getInstance().getManagers().getModules().getFreeCam().isEnabled();
   }

   private boolean isAuraItem(ItemStack stack, String displayName) {
      return stack.is(Items.SUNFLOWER) && displayName.contains(HUNTER_AURA_NAME)
         || stack.is(Items.CLAY_BALL) && displayName.contains(ARMOR_TOUGHNESS_AURA_NAME)
         || stack.is(Items.POPPED_CHORUS_FRUIT) && displayName.contains(TELEPORT_AURA_NAME)
         || stack.is(Items.GOLD_NUGGET) && displayName.contains(WEALTH_AURA_NAME)
         || stack.is((Item)Items.DYE.white()) && displayName.contains(FALL_PROTECTION_AURA_NAME);
   }

   public void onPlayerTick(PlayerTickEvent event) {
      for (Entity entity : MC.level.entitiesForRendering()) {
         if (entity instanceof ItemEntity) {
            ItemEntity itemEntity = (ItemEntity)entity;
            if (!itemEntity.isRemoved()) {
               ItemStack stack = itemEntity.getItem();
               String displayName = stack.getHoverName().getString();
               boolean matchesHead = this.elementsSetting.isSelected(HEADS_SELECTION) && stack.is(Items.PLAYER_HEAD);
               boolean matchesShard = this.elementsSetting.isSelected(SHARDS_SELECTION) && displayName.contains(SHARD_NAME_FRAGMENT);
               boolean matchesElytra = this.elementsSetting.isSelected(ELYTRA_SELECTION) && stack.is(Items.ELYTRA);
               boolean matchesEnchantedApple = this.elementsSetting.isSelected(ENCHANTED_APPLES_SELECTION) && stack.is(Items.ENCHANTED_GOLDEN_APPLE);
               boolean matchesAura = this.elementsSetting.isSelected(AURAS_SELECTION) && this.isAuraItem(stack, displayName);
               if ((matchesHead || matchesShard || matchesElytra || matchesEnchantedApple || matchesAura) && this.canAimAtItems()) {
                  Vec2 angles = this.getLookAngles(MC.player, itemEntity);
                  MC.player.setYRot(angles.x);
                  MC.player.setXRot(angles.y);
               }
            }
         }
      }
   }

   public AimingItemsModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
      this.elementsSetting = new MultiToggleSetting(
         ELEMENTS_LABEL,
         new SettingOption(HEADS_OPTION, true),
         new SettingOption(ELYTRA_OPTION, true),
         new SettingOption(ENCHANTED_APPLES_OPTION, true),
         new SettingOption(SHARDS_OPTION, true),
         new SettingOption(AURAS_OPTION, true)
      );
      this.tickListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.elementsSetting});
   }
}
