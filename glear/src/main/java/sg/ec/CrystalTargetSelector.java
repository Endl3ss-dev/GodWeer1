package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

public final class CrystalTargetSelector implements MinecraftAccess {
   private static final int фа = 150;
   private static final int фс = 0;
   private static final float ПЫ = 0.0F;
   private static final float П诶 = 0.0F;
   public static boolean аХ;
   private static final String Щ7н = new String("none");
   public static String debugSummary = "";
   private static final float Щ7Х = 240.0F;
   private static final float Щ71 = -Float.MAX_VALUE;
   private static final double Щ7_ = 1.0E-4;
   private static final double Щ70 = 2.0;
   private static final float Щ7у = 480.0F;
   private static final float Щ7I = -1.0F;
   private static final double Щ7ы = 0.5;
   private static final double Щ7ш = 0.5;

   private static boolean canMineBlock(BlockState var0, BlockPos var1) {
      if (isBreakableBlock(var0) && MC.player != null && !var0.is(Blocks.COBWEB) && !var0.is(Blocks.SWEET_BERRY_BUSH)) {
         float var2 = CrystalCombatMath.estimateBreakTicks(var0, var1);
         boolean sx = var0.is(Blocks.OBSIDIAN) || var0.is(Blocks.CRYING_OBSIDIAN);
         boolean sxx = !MC.player.onGround();
         return var2 <= 240.0F && CrystalMiningRules.allowsMining(sx, sxx, sx && sxx && PlayerMotionPredictor.isInCobweb(MC.player), var2);
      } else {
         return false;
      }
   }

   public static boolean isObsidianPlacementBlocked(BlockPos var0) {
      return MC.player == null
         || MC.level == null
         || MC.player.getBoundingBox().intersects(new AABB(var0))
         || !MC.level.isUnobstructed(Blocks.OBSIDIAN.defaultBlockState(), var0, CollisionContext.empty());
   }

   public static boolean isBreakableBlock(BlockState var0) {
      return var0 != null
         && MC.level != null
         && !var0.isAir()
         && !(var0.getBlock() instanceof LiquidBlock)
         && var0.getDestroySpeed(MC.level, BlockPos.ZERO) >= 0.0F;
   }

   public static CrystalBreakTarget findBreakTarget(List<Player> var0, Vec3 var1, float var2, float var3, float var4, float var5, List<Player> var6) {
      if (MC.level != null && MC.player != null && !var0.isEmpty()) {
         CrystalBreakTarget var7 = null;
         float var8 = -Float.MAX_VALUE;

         for (Entity var10 : MC.level.entitiesForRendering()) {
            if (var10 instanceof EndCrystal) {
               EndCrystal var11 = (EndCrystal)var10;
               if (getCrystalAimPoint(var11, var1, (double)var2) != null) {
                  float var12 = getMaxEnemyDamage(var11.position(), var0);
                  if (!(var12 < var4)) {
                     float var13 = CrystalCombatMath.getExplosionDamage(var11.position(), MC.player);
                     if (!(var13 >= var5) && !(var13 > var3)) {
                        float var14 = getProtectedPlayerDamage(var11.position(), var6, null, List.of(), var3);
                        if (!(var14 < 0.0F)) {
                           float var15 = var12 - var13 * 2.0F - var14 * 2.0F;
                           if (var15 > var8) {
                              var8 = var15;
                              var7 = new CrystalBreakTarget(var11, var12, var13);
                           }
                        }
                     }
                  }
               }
            }
         }

         return var7;
      } else {
         return null;
      }
   }

   private static CrystalTargetSelector.PlacementCandidate evaluatePlacementCandidate(
      BlockPos var0,
      BlockPos var1,
      Player var2,
      Vec3 var3,
      float var4,
      float var5,
      boolean var6,
      boolean var7,
      BlockPos var8,
      float var9,
      BlockPos var10,
      Collection<BlockPos> var11,
      boolean var12
   ) {
      BlockPos var13 = var0.above();
      if (distanceToBlockSqr(var3, var0) > (double)(var4 * var4)) {
         return null;
      } else {
         Vec3 var14 = getCrystalPosition(var0);
         AABB var15 = new AABB(var14.x - 1.0, var14.y, var14.z - 1.0, var14.x + 1.0, var14.y + 2.0, var14.z + 1.0);
         if (distanceToBoxSqr(var3, var15) > (double)(var5 * var5)) {
            return null;
         } else {
            BlockState var16 = MC.level.getBlockState(var0);
            BlockState var17 = MC.level.getBlockState(var13);
            ArrayList<BlockPos> var18 = new ArrayList<>(2);
            if (!var17.isAir()) {
               if (!var7 || !canMineBlock(var17, var13)) {
                  return null;
               }

               var18.add(var13);
            }

            boolean var19 = !isCrystalBase(var0);
            if (var19) {
               if (!var6) {
                  return null;
               }

               if (!var16.canBeReplaced()) {
                  if (!var7 || !canMineBlock(var16, var0)) {
                     return null;
                  }

                  var18.add(var0);
               }
            }

            BlockPos var20 = var2.blockPosition();
            if (var7 && (intersectsBlockShape(var2, var20) || intersectsBlockShape(var2, var20.above()))) {
               for (BlockPos var22 : var18) {
                  if (!var22.equals(var20)) {
                     return null;
                  }
               }
            }

            if (!hasBlockingEntity(var13) && (!var19 || !isObsidianPlacementBlocked(var0) && hasSupportingNeighbour(var0, var18))) {
               float var25 = 0.0F;

               for (BlockPos var23 : var18) {
                  if (var11.contains(var23)
                     || var23.getY() > var1.getY() + 1
                     || var23.getY() < var1.getY() - 4
                     || distanceToBlockSqr(var3, var23) > (double)(var4 * var4)) {
                     return null;
                  }

                  float var24 = CrystalCombatMath.estimateBreakTicks(MC.level.getBlockState(var23), var23);
                  if (var23.equals(var8)) {
                     var24 *= 1.0F - Mth.clamp(var9, 0.0F, 1.0F);
                  }

                  var25 += var24;
               }

               if (var25 > 480.0F) {
                  return null;
               } else {
                  if (var18.isEmpty()) {
                     if (var19
                        ? isObsidianPlacementBlocked(var0)
                           || BlockInteractionResolver.findPlacement(var0, var3, (double)var4, Items.OBSIDIAN.getDefaultInstance(), var12) == null
                        : BlockInteractionResolver.findCrystalPlacement(var0, var3, (double)var4, var12) == null) {
                        return null;
                     }
                  } else {
                     if (var8 != null && var18.remove(var8)) {
                        var18.addFirst(var8);
                     }

                     if (BlockInteractionResolver.findClosestFace(var18.getFirst(), var3, (double)var4, var12) == null) {
                        if (var18.size() != 2 || BlockInteractionResolver.findClosestFace(var18.getLast(), var3, (double)var4, var12) == null) {
                           return null;
                        }

                        BlockPos var27 = var18.removeLast();
                        var18.addFirst(var27);
                     }
                  }

                  return new CrystalTargetSelector.PlacementCandidate(
                     var0.immutable(),
                     var19,
                     List.copyOf(var18),
                     new CrystalMiningRules.CandidateCost(var18.size(), var25, var18.contains(var8), var0.equals(var10), -((float)var3.distanceToSqr(var14)))
                  );
               }
            } else {
               return null;
            }
         }
      }
   }

   private static Vec3 getCrystalPosition(BlockPos var0) {
      return new Vec3((double)var0.getX() + 0.5, (double)(var0.getY() + 1), (double)var0.getZ() + 0.5);
   }

   public static CrystalPlacementAction findPlacement(
      List<CrystalPlayerSnapshot> var0,
      Vec3 var1,
      float var2,
      float var3,
      float var4,
      float var5,
      boolean var6,
      boolean var7,
      float var8,
      List<Player> var9,
      BlockPos var10,
      float var11,
      BlockPos var12,
      Collection<BlockPos> var13,
      boolean var14
   ) {
      if (MC.level != null && MC.player != null && !var0.isEmpty()) {
         Collection var15 = (Collection)(var13 == null ? List.of() : var13);
         HashMap var16 = new HashMap();
         CrystalCombatMath.beginCalculationBatch();

         CrystalPlacementAction var331;
         try {
            for (CrystalPlayerSnapshot var18 : var0) {
               BlockPos var19 = BlockPos.containing(var18.center());

               for (int var20 = -3; var20 <= 3; var20++) {
                  for (int var21 = -3; var21 <= 3; var21++) {
                     for (int var22 = -4; var22 <= 1; var22++) {
                        BlockPos var23 = var19.offset(var20, var22, var21);
                        if (!var16.containsKey(var23) && !var15.contains(var23)) {
                           CrystalTargetSelector.PlacementCandidate var24 = evaluatePlacementCandidate(
                              var23, var19, var18.player(), var1, var2, var3, var6, var7, var10, var11, var12, var15, var14
                           );
                           if (var24 != null) {
                              var16.put(var23, var24);
                           }
                        }
                     }
                  }
               }
            }

            ArrayList<CrystalTargetSelector.PlacementCandidate> var28 = new ArrayList<>(var16.values());
            var28.sort(
               Comparator.<CrystalTargetSelector.PlacementCandidate, CrystalMiningRules.CandidateCost>comparing(var0x -> var0x.cost())
                  .thenComparingLong(var0x -> var0x.base().asLong())
            );
            CrystalPlacementAction var29 = null;
            CrystalMiningRules.CandidateCost var30 = null;
            int var31 = 0;

            for (CrystalTargetSelector.PlacementCandidate var33x : var28) {
               if (var31++ >= 150 || var30 != null && var30.blocks() == 0 && !var33x.digs().isEmpty()) {
                  break;
               }

               CrystalTargetSelector.ScoredPlacement var34 = scorePlacement(var33x, var0, var9, var4, var5, var8);
               if (var34 != null) {
                  CrystalMiningRules.CandidateCost var35 = new CrystalMiningRules.CandidateCost(
                     var33x.digs().size(), var33x.cost().ticks(), var33x.cost().current(), var33x.cost().preferred(), var34.score()
                  );
                  if (var30 == null || var35.compareTo(var30) < 0) {
                     var30 = var35;
                     var29 = var34.action();
                  }
               }
            }

            debugSummary = "candidates="
               + var28.size()
               + " checked="
               + Math.min(var31, 150)
               + " best="
               + (var29 == null ? Щ7н : var29.pos().toShortString() + " dig=" + var29.digPos() + " ticks=" + var30.ticks());
            var331 = var29;
         } finally {
            CrystalCombatMath.endCalculationBatch();
         }

         return var331;
      } else {
         return null;
      }
   }

   private static boolean intersectsBlockShape(Player var0, BlockPos var1) {
      return MC.level
         .getBlockState(var1)
         .getCollisionShape(MC.level, var1)
         .toAabbs()
         .stream()
         .anyMatch(var2 -> var2.move(var1).intersects(var0.getBoundingBox()));
   }

   public static boolean canMineBlock(BlockState var0) {
      return canMineBlock(var0, BlockPos.ZERO);
   }

   public static boolean isBreakTargetSafe(EndCrystal var0, List<Player> var1, float var2, float var3, float var4, List<Player> var5) {
      if (var0 != null && var0.isAlive() && MC.player != null && MC.level != null) {
         if (getMaxEnemyDamage(var0.position(), var1) < var3) {
            return false;
         } else {
            float var6 = CrystalCombatMath.getExplosionDamage(var0.position(), MC.player);
            return var6 < var4 && var6 <= var2 && getProtectedPlayerDamage(var0.position(), var5, null, List.of(), var2) >= 0.0F;
         }
      } else {
         return false;
      }
   }

   private static float getProtectedPlayerDamage(Vec3 var0, List<Player> var1, AABB var2, List<BlockPos> var3, float var4) {
      float var5 = 0.0F;
      if (var1 == null) {
         return var5;
      } else {
         for (Player var7 : var1) {
            if (var7 != MC.player && var7.isAlive()) {
               float var8 = CrystalCombatMath.getExplosionDamage(var0, var7, var7.getBoundingBox(), var2, var3);
               if (var8 > var4 || var8 > 0.0F && var8 >= var7.getHealth() + var7.getAbsorptionAmount() - 1.0F) {
                  return -1.0F;
               }

               var5 = Math.max(var5, var8);
            }
         }

         return var5;
      }
   }

   private static float getMaxEnemyDamage(Vec3 var0, List<Player> var1) {
      float var2 = 0.0F;

      for (Player var4 : var1) {
         if (var4.isAlive()) {
            var2 = Math.max(var2, CrystalCombatMath.getExplosionDamage(var0, var4));
         }
      }

      return var2;
   }

   private static boolean hasBlockingEntity(BlockPos var0) {
      return !MC.level
         .getEntities(
            (Entity)null,
            new AABB(
               (double)var0.getX(), (double)var0.getY(), (double)var0.getZ(), (double)(var0.getX() + 1), (double)(var0.getY() + 2), (double)(var0.getZ() + 1)
            ),
            var0x -> var0x.isAlive() && !var0x.isSpectator()
         )
         .isEmpty();
   }

   public static double distanceToBlockSqr(Vec3 var0, BlockPos var1) {
      return distanceToBoxSqr(var0, new AABB(var1));
   }

   public static boolean canPlaceObsidian(BlockPos var0, Vec3 var1, float var2) {
      return MC.level != null
         && MC.level.getBlockState(var0).canBeReplaced()
         && !isObsidianPlacementBlocked(var0)
         && getObsidianPlacementHit(var0, var1, var2) != null;
   }

   private CrystalTargetSelector() {
   }

   public static BlockPlacementHit getObsidianPlacementHit(BlockPos var0, Vec3 var1, float var2) {
      return BlockInteractionResolver.findDefaultPlacement(var0, var1, (double)var2, false);
   }

   public static CrystalPlacementAction evaluatePlacement(
      BlockPos var0,
      List<CrystalPlayerSnapshot> var1,
      Vec3 var2,
      float var3,
      float var4,
      float var5,
      float var6,
      boolean var7,
      boolean var8,
      float var9,
      List<Player> var10,
      BlockPos var11,
      float var12,
      Collection<BlockPos> var13,
      boolean var14
   ) {
      if (var0 != null && MC.level != null && MC.player != null && !var13.contains(var0)) {
         CrystalCombatMath.beginCalculationBatch();

         try {
            for (CrystalPlayerSnapshot var16 : var1) {
               BlockPos var17 = BlockPos.containing(var16.center());
               if (Math.abs(var0.getX() - var17.getX()) <= 3
                  && Math.abs(var0.getZ() - var17.getZ()) <= 3
                  && var0.getY() >= var17.getY() - 4
                  && var0.getY() <= var17.getY() + 1) {
                  CrystalTargetSelector.PlacementCandidate var18 = evaluatePlacementCandidate(
                     var0, var17, var16.player(), var2, var3, var4, var7, var8, var11, var12, var0, var13, var14
                  );
                  if (var18 != null) {
                     CrystalTargetSelector.ScoredPlacement var19 = scorePlacement(var18, var1, var10, var5, var6, var9);
                     return var19 == null ? null : var19.action();
                  }
               }
            }

            return null;
         } finally {
            CrystalCombatMath.endCalculationBatch();
         }
      } else {
         return null;
      }
   }

   public static BlockPos findBurrowBlock(Player var0) {
      if (MC.level != null && var0 != null && var0 != MC.player && var0.isAlive()) {
         BlockPos var1 = var0.blockPosition();
         BlockState var2 = MC.level.getBlockState(var1);
         if (!var2.canBeReplaced() && canMineBlock(var2, var1)) {
            return intersectsBlockShape(var0, var1) ? var1.immutable() : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static boolean isClearCrystalBase(BlockPos var0) {
      return isCrystalBase(var0) && MC.level.getBlockState(var0.above()).isAir() && !hasBlockingEntity(var0.above());
   }

   private static CrystalTargetSelector.ScoredPlacement scorePlacement(
      CrystalTargetSelector.PlacementCandidate var0, List<CrystalPlayerSnapshot> var1, List<Player> var2, float var3, float var4, float var5
   ) {
      Vec3 var6 = getCrystalPosition(var0.base());
      AABB var7 = var0.obsidian() ? new AABB(var0.base()).deflate(1.0E-4) : null;
      float var8 = 0.0F;

      for (CrystalPlayerSnapshot var10 : var1) {
         float var11 = CrystalCombatMath.getExplosionDamage(var6, var10.player(), var10.box(), var7, var0.digs());
         if (!var10.box().equals(var10.player().getBoundingBox())) {
            var11 = Math.min(var11, CrystalCombatMath.getExplosionDamage(var6, var10.player(), var10.player().getBoundingBox(), var7, var0.digs()));
         }

         var8 = Math.max(var8, var11);
      }

      if (var8 < var4) {
         return null;
      } else {
         float var12 = CrystalCombatMath.getExplosionDamage(var6, MC.player, MC.player.getBoundingBox(), var7, var0.digs());
         if (!(var12 >= var5) && !(var12 > var3)) {
            float var13 = getProtectedPlayerDamage(var6, var2, var7, var0.digs(), var3);
            if (var13 < 0.0F) {
               return null;
            } else {
               float var14 = var8 - var12 * 2.0F - var13 * 2.0F - (float)(var0.obsidian() ? 3 : 0);
               return new CrystalTargetSelector.ScoredPlacement(
                  new CrystalPlacementAction(
                     var0.base(), var6, var0.obsidian(), var0.digs().isEmpty() ? null : var0.digs().getFirst(), var8, var12, var0.cost().ticks()
                  ),
                  var14
               );
            }
         } else {
            return null;
         }
      }
   }

   public static double distanceToBoxSqr(Vec3 var0, AABB var1) {
      return var0.distanceToSqr(Mth.clamp(var0.x, var1.minX, var1.maxX), Mth.clamp(var0.y, var1.minY, var1.maxY), Mth.clamp(var0.z, var1.minZ, var1.maxZ));
   }

   private static boolean hasSupportingNeighbour(BlockPos var0, List<BlockPos> var1) {
      for (Direction var5 : Direction.values()) {
         BlockPos var6 = var0.relative(var5);
         BlockState var7 = MC.level.getBlockState(var6);
         if (!var1.contains(var6) && !var7.canBeReplaced() && !var7.is(Blocks.COBWEB) && !var7.getShape(MC.level, var6).isEmpty()) {
            return true;
         }
      }

      return false;
   }

   public static Vec3 getCrystalAimPoint(EndCrystal var0, Vec3 var1, double var2) {
      return var0 != null && var0.isAlive() && MC.player != null
         ? AabbAimMath.findAimPoint(var0.getBoundingBox(), var1, MC.player.getYRot(), MC.player.getXRot(), Math.min(var2, MC.player.entityInteractionRange()))
         : null;
   }

   public static boolean isCrystalBase(BlockPos var0) {
      return MC.level != null && (MC.level.getBlockState(var0).is(Blocks.OBSIDIAN) || MC.level.getBlockState(var0).is(Blocks.BEDROCK));
   }

   private static record PlacementCandidate(BlockPos base, boolean obsidian, List<BlockPos> digs, CrystalMiningRules.CandidateCost cost) {
   }

   private static record ScoredPlacement(CrystalPlacementAction action, float score) {
   }
}
