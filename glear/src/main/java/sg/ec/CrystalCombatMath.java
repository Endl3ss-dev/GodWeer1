package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class CrystalCombatMath implements MinecraftAccess {
   private static final String ЕЙЕ = new String("This is a utility class and cannot be instantiated");
   private static final double НI = 12.0;
   private static final EquipmentSlot[] ARMOR_SLOTS = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private static final Map<CrystalCombatMath.ExposureCacheKey, Float> exposureCache = new HashMap<>();
   private static final Map<BlockState, Float> breakTimeCache = new HashMap<>();
   private static boolean batchCaching;
   private static final double ЕЭ西 = 0.5;
   private static final double ЕЭК = 0.5;
   private static final double ЕЭ弟 = 0.5;
   private static final double ЕЭО = 7.0;
   private static final float ЕЭВ = 1.5F;
   private static final double ЕЭЬ = 12.0;
   private static final double ЕЭУ = 0.5;
   private static final double ЕЭб = 0.5;
   private static final double ЕЭС = 0.5;
   private static final double ЕЭд = 7.0;
   private static final double ЕЭИ = 2.0;
   private static final double ЕЭ9 = 2.0;
   private static final double ЕЭк = 2.0;
   private static final double ЕЭ3 = 0.5;
   private static final double ЕЭ衣 = 0.5;
   private static final double ЕЭХ = 1.0E-8;
   private static final double ЕЭ1 = 1.0E-4;
   private static final double ЕЭн = 1.0E-4;
   private static final float ЕЭ_ = 1.0E-4F;
   private static final float ЕЭ0 = 4.0F;
   private static final float ЕЭу = 0.2F;
   private static final float ЕЭI = 20.0F;
   private static final float ЕЭы = 25.0F;
   private static final float ЕЭш = 25.0F;
   private static final float ЕЭц = 0.2F;

   private static float sampleExposure(Vec3 var0, AABB var1, Entity var2, AABB var3, List<BlockPos> var4) {
      double var5 = 1.0 / ((var1.maxX - var1.minX) * 2.0 + 1.0);
      double sx = 1.0 / ((var1.maxY - var1.minY) * 2.0 + 1.0);
      double sxx = 1.0 / ((var1.maxZ - var1.minZ) * 2.0 + 1.0);
      if (!(var5 < 0.0) && !(sx < 0.0) && !(sxx < 0.0)) {
         double sxxx = (1.0 - Math.floor(1.0 / var5) * var5) * 0.5;
         double sxxxx = (1.0 - Math.floor(1.0 / sxx) * sxx) * 0.5;
         int sxxxxx = 0;
         int sxxxxxx = 0;

         for (double sxxxxxxx = 0.0; sxxxxxxx <= 1.0; sxxxxxxx += var5) {
            for (double sxxxxxxxx = 0.0; sxxxxxxxx <= 1.0; sxxxxxxxx += sx) {
               for (double sxxxxxxxxx = 0.0; sxxxxxxxxx <= 1.0; sxxxxxxxxx += sxx) {
                  Vec3 sxxxxxxxxxx = new Vec3(
                     Mth.lerp(sxxxxxxx, var1.minX, var1.maxX) + sxxx,
                     Mth.lerp(sxxxxxxxx, var1.minY, var1.maxY),
                     Mth.lerp(sxxxxxxxxx, var1.minZ, var1.maxZ) + sxxxx
                  );
                  if (isExposureRayClear(sxxxxxxxxxx, var0, var2, var3, var4)) {
                     sxxxxx++;
                  }

                  sxxxxxx++;
               }
            }
         }

         return sxxxxxx == 0 ? 0.0F : (float)sxxxxx / (float)sxxxxxx;
      } else {
         return 0.0F;
      }
   }

   private static boolean isUnenchantedShears(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.is(Items.SHEARS) && getEfficiencyLevel(var0) == 0;
   }

   private static boolean isBetterMiningTool(ItemStack var0, ItemStack var1, float var2, float var3, BlockState var4) {
      float var5 = 1.0E-4F;
      if (var2 > var3 + var5) {
         return true;
      } else if (var2 + var5 < var3) {
         return false;
      } else {
         boolean var6 = isCorrectMiningTool(var0, var4);
         boolean var7 = isCorrectMiningTool(var1, var4);
         if (var6 != var7) {
            return var6;
         } else {
            int var8 = getEfficiencyLevel(var0);
            int var9 = getEfficiencyLevel(var1);
            if (var8 != var9) {
               return var8 > var9;
            } else {
               boolean var10 = isUnenchantedShears(var0);
               boolean var11 = isUnenchantedShears(var1);
               return var10 != var11 && !var10;
            }
         }
      }
   }

   private static boolean isExposureRayClear(Vec3 var0, Vec3 var1, Entity var2, AABB var3, List<BlockPos> var4) {
      if (var3 != null && var3.clip(var0, var1).isPresent()) {
         return false;
      } else {
         Vec3 var5 = var0;
         int var6 = var4 == null ? 0 : var4.size();
         int var7 = 0;

         while (var7 <= var6) {
            BlockHitResult var8 = MC.level.clip(new ClipContext(var5, var1, Block.COLLIDER, Fluid.NONE, var2));
            if (var8.getType() == Type.MISS) {
               return true;
            }

            if (var4 != null && var4.contains(var8.getBlockPos())) {
               Vec3 var9 = var1.subtract(var0).normalize();
               Vec3 var10 = advancePastBlock(var8.getLocation(), var9, var8.getBlockPos());
               if (var10 != null && !(var1.subtract(var10).dot(var9) <= 0.0)) {
                  var5 = var10;
                  var7++;
                  continue;
               }

               return true;
            }

            return false;
         }

         return false;
      }
   }

   public static float getExplosionDamageWithDifficulty(Vec3 var0, LivingEntity var1, AABB var2, AABB var3, List<BlockPos> var4, double var5, boolean var7) {
      if (var0 != null && var1 != null && var2 != null && MC.level != null && var1.isAlive()) {
         Vec3 var8 = new Vec3((var2.minX + var2.maxX) * 0.5, var2.minY, (var2.minZ + var2.maxZ) * 0.5);
         double var9 = var8.distanceTo(var0);
         if (var9 > var5) {
            return 0.0F;
         } else {
            float var11 = var7 ? getExposure(var0, var2, var1, var3, var4 == null ? List.of() : var4) : 1.0F;
            double var12 = (1.0 - var9 / var5) * (double)var11;
            float var14 = (float)((var12 * var12 + var12) * 0.5 * 7.0 * var5 + 1.0);
            if (var1 instanceof Player) {
               var14 = applyDifficulty(var14);
            }

            var14 = applyArmor(var1, var14);
            var14 = applyProtectionEnchantments(var1, var14);
            var14 = applyResistance(var1, var14);
            return Math.max(0.0F, var14);
         }
      } else {
         return 0.0F;
      }
   }

   private static float getMiningSpeed(ItemStack var0, BlockState var1) {
      if (var0 != null && !var0.isEmpty()) {
         float var2 = var0.getDestroySpeed(var1);
         int var3 = getEfficiencyLevel(var0);
         if (var2 > 1.0F && var3 > 0) {
            var2 += (float)(var3 * var3) + 1.0F;
         }

         return var2;
      } else {
         return 1.0F;
      }
   }

   public static float getExplosionDamage(Vec3 var0, LivingEntity var1, AABB var2, AABB var3, List<BlockPos> var4, double var5) {
      if (var0 == null || var1 == null || var2 == null || MC.level == null) {
         return 0.0F;
      } else if (!var1.isAlive()) {
         return 0.0F;
      } else {
         Vec3 var7 = new Vec3((var2.minX + var2.maxX) * 0.5, var2.minY, (var2.minZ + var2.maxZ) * 0.5);
         double var8 = var7.distanceTo(var0);
         if (var8 > var5) {
            return 0.0F;
         } else {
            float var10 = getExposure(var0, var2, var1, var3, var4 == null ? List.of() : var4);
            double var11 = (1.0 - var8 / var5) * (double)var10;
            float var13 = (float)((var11 * var11 + var11) * 0.5 * 7.0 * var5 + 1.0);
            var13 = applyArmor(var1, var13);
            var13 = applyProtectionEnchantments(var1, var13);
            var13 = applyResistance(var1, var13);
            return Math.max(0.0F, var13);
         }
      }
   }

   private static Vec3 advancePastBlock(Vec3 var0, Vec3 var1, BlockPos var2) {
      AABB var3 = new AABB(var2);
      double var4 = Double.POSITIVE_INFINITY;
      double var6 = 1.0E-8;
      if (var1.x > var6) {
         var4 = Math.min(var4, (var3.maxX - var0.x) / var1.x);
      } else if (var1.x < -var6) {
         var4 = Math.min(var4, (var3.minX - var0.x) / var1.x);
      }

      if (var1.y > var6) {
         var4 = Math.min(var4, (var3.maxY - var0.y) / var1.y);
      } else if (var1.y < -var6) {
         var4 = Math.min(var4, (var3.minY - var0.y) / var1.y);
      }

      if (var1.z > var6) {
         var4 = Math.min(var4, (var3.maxZ - var0.z) / var1.z);
      } else if (var1.z < -var6) {
         var4 = Math.min(var4, (var3.minZ - var0.z) / var1.z);
      }

      return Double.isFinite(var4) && !(var4 < 0.0) ? var0.add(var1.scale(var4 + 1.0E-4)) : var0.add(var1.scale(1.0E-4));
   }

   private static float applyResistance(LivingEntity var0, float var1) {
      MobEffectInstance var2 = var0.getEffect(MobEffects.RESISTANCE);
      if (var2 == null) {
         return var1;
      } else {
         float var3 = Mth.clamp((float)(var2.getAmplifier() + 1) * 0.2F, 0.0F, 1.0F);
         return var1 * (1.0F - var3);
      }
   }

   private static int getEfficiencyLevel(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && MC.level != null) {
         Registry var1 = MC.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
         return EnchantmentHelper.getItemEnchantmentLevel(var1.getOrThrow(Enchantments.EFFICIENCY), var0);
      } else {
         return 0;
      }
   }

   public static int findBestToolSlot(BlockState var0) {
      if (var0 != null && MC.player != null) {
         int var1 = -1;
         ItemStack var2 = ItemStack.EMPTY;
         float var3 = getMiningSpeed(var2, var0);

         for (int var4 = 0; var4 < 9; var4++) {
            ItemStack var5 = MC.player.getInventory().getItem(var4);
            float var6 = getMiningSpeed(var5, var0);
            if (isBetterMiningTool(var5, var2, var6, var3, var0)) {
               var1 = var4;
               var2 = var5;
               var3 = var6;
            }
         }

         return var1;
      } else {
         return -1;
      }
   }

   public static float getExposure(Vec3 var0, AABB var1, Entity var2, AABB var3, List<BlockPos> var4) {
      boolean var5 = var3 != null || var4 != null && !var4.isEmpty();
      if (!var5 && batchCaching) {
         CrystalCombatMath.ExposureCacheKey var6 = new CrystalCombatMath.ExposureCacheKey(var2.getId(), var0, var1);
         Float var7 = exposureCache.get(var6);
         if (var7 != null) {
            return var7;
         } else {
            float var8 = sampleExposure(var0, var1, var2, null, List.of());
            exposureCache.put(var6, var8);
            return var8;
         }
      } else {
         return sampleExposure(var0, var1, var2, var3, var4 == null ? List.of() : var4);
      }
   }

   private CrystalCombatMath() {
      throw new UnsupportedOperationException(ЕЙЕ);
   }

   public static float getExplosionDamage(Vec3 var0, Entity var1) {
      return var1 == null ? 0.0F : getExplosionDamage(var0, var1, var1.getBoundingBox());
   }

   public static float getExplosionDamage(Vec3 var0, LivingEntity var1, AABB var2, AABB var3, List<BlockPos> var4) {
      return getExplosionDamage(var0, var1, var2, var3, var4, 12.0);
   }

   public static void beginCalculationBatch() {
      exposureCache.clear();
      breakTimeCache.clear();
      batchCaching = true;
   }

   private static float applyProtectionEnchantments(LivingEntity var0, float var1) {
      if (MC.level == null) {
         return var1;
      } else {
         Registry var2 = MC.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
         Reference var3 = var2.getOrThrow(Enchantments.PROTECTION);
         Reference var4 = var2.getOrThrow(Enchantments.BLAST_PROTECTION);
         int var5 = 0;

         for (EquipmentSlot var9 : ARMOR_SLOTS) {
            ItemStack var10 = var0.getItemBySlot(var9);
            if (!var10.isEmpty()) {
               var5 += EnchantmentHelper.getItemEnchantmentLevel(var3, var10);
               var5 += EnchantmentHelper.getItemEnchantmentLevel(var4, var10) * 2;
            }
         }

         var5 = Mth.clamp(var5, 0, 20);
         return var1 * (1.0F - (float)var5 / 25.0F);
      }
   }

   public static float getExplosionDamage(Vec3 var0, Entity var1, AABB var2) {
      return var1 instanceof LivingEntity var3 ? getExplosionDamage(var0, var3, var2, null, List.of()) : 0.0F;
   }

   private static float applyDifficulty(float var0) {
      return switch (MC.level.getDifficulty()) {
         case PEACEFUL -> 0.0F;
         case EASY -> Math.min(var0 / 2.0F + 1.0F, var0);
         case HARD -> var0 * 1.5F;
         default -> var0;
      };
   }

   public static void endCalculationBatch() {
      batchCaching = false;
   }

   private static boolean isCorrectMiningTool(ItemStack var0, BlockState var1) {
      return !var1.requiresCorrectToolForDrops() || var0 != null && !var0.isEmpty() && var0.isCorrectToolForDrops(var1);
   }

   private static float applyArmor(LivingEntity var0, float var1) {
      float var2 = (float)var0.getArmorValue();
      if (var2 <= 0.0F) {
         return var1;
      } else {
         float var3 = (float)var0.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
         float var4 = 2.0F + var3 / 4.0F;
         float var5 = Mth.clamp(var2 - var1 / var4, var2 * 0.2F, 20.0F);
         return var1 * (1.0F - var5 / 25.0F);
      }
   }

   public static float estimateBreakTicks(BlockState var0, BlockPos var1) {
      if (var0 != null && var1 != null && MC.player != null && MC.level != null) {
         Float var2 = batchCaching ? breakTimeCache.get(var0) : null;
         if (var2 != null) {
            return var2;
         } else {
            int var3 = findBestToolSlot(var0);
            int var4 = MC.player.getInventory().getSelectedSlot();

            float var5;
            try {
               if (var3 >= 0) {
                  MC.player.getInventory().setSelectedSlot(var3);
               }

               var5 = var0.getDestroyProgress(MC.player, MC.level, var1);
            } finally {
               MC.player.getInventory().setSelectedSlot(var4);
            }

            float var6 = var5 > 0.0F ? (float)Math.ceil((double)(1.0F / var5)) : Float.POSITIVE_INFINITY;
            if (batchCaching) {
               breakTimeCache.put(var0, var6);
            }

            return var6;
         }
      } else {
         return Float.POSITIVE_INFINITY;
      }
   }

   private static record ExposureCacheKey(int entityId, Vec3 explosion, AABB box) {
   }
}
