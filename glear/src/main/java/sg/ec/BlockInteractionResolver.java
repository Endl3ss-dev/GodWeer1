package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.LinkedHashMap;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.CakeBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import sg.mx.BlockStatePredictionHandlerAccessor;

public final class BlockInteractionResolver implements MinecraftAccess {
   private static final String NULL_WORLD_DIAGNOSTIC = new String("level/player=null");
   private static final String TRACE_HEADER_FORMAT = new String("pos=%s block=%s eye=(%.2f,%.2f,%.2f) reach=%.2f pending=%s");
   private static final String MISS_DIAGNOSTIC = new String("result=MISS");
   private static final double[] FACE_GRID_FRACTIONS = new double[]{0.15, 0.35, 0.5, 0.65, 0.85};
   private static final double сЦУ = Double.MAX_VALUE;
   private static final double сЦб = Double.MAX_VALUE;
   private static final double INSIDE_EYE_OFFSET = 0.001;
   private static final double сЦк = Double.MAX_VALUE;
   private static final double MIN_RAY_LENGTH = 1.0E-8;
   private static final double RAY_END_EXTENSION = 0.001;
   private static final double сЦХ = Double.MAX_VALUE;
   private static final double LINE_OF_SIGHT_REACH = 6.0;
   private static final double сЦн = 0.15;
   private static final double сЦ_ = 0.35;
   private static final double сЦ0 = 0.5;
   private static final double сЦу = 0.65;
   private static final double сЦI = 0.85;

   public static BlockPlacementHit findDefaultPlacement(BlockPos targetPos, Vec3 eye, double reach, boolean useCobweb) {
      return findPlacement(targetPos, eye, reach, (useCobweb ? Items.COBWEB : Items.OBSIDIAN).getDefaultInstance());
   }

   public static BlockPlacementHit findPlacement(BlockPos targetPos, Vec3 eye, double reach, ItemStack item) {
      return findPlacement(targetPos, eye, reach, item, false);
   }

   public static BlockPlacementHit findVisibleBlockHit(BlockPos blockPos, Vec3 eye, double reach, boolean allowPendingPrediction) {
      return findVisibleBlockHit(blockPos, eye, reach, allowPendingPrediction, null);
   }

   public static BlockPlacementHit refreshHit(BlockPlacementHit hit, Vec3 eye, double reach, boolean allowPendingPrediction) {
      return hit != null && MC.level != null && MC.player != null
         ? sampleFace(hit.neighbor(), hit.side(), eye, getEffectiveReach(reach), allowPendingPrediction)
         : null;
   }

   private static BlockPlacementHit sampleFace(BlockPos blockPos, Direction face, Vec3 eye, double reach, boolean allowPendingPrediction) {
      return !allowPendingPrediction && hasPendingPrediction(blockPos)
         ? null
         : VoxelShapeFaceSampler.sampleFace(MC.level.getBlockState(blockPos).getShape(MC.level, blockPos), blockPos, face, eye, reach);
   }

   public static BlockPlacementHit findClosestFace(BlockPos blockPos, Vec3 eye, double reach) {
      return findClosestFace(blockPos, eye, reach, false);
   }

   public static BlockPlacementHit findPlacement(BlockPos targetPos, Vec3 eye, double reach, ItemStack item, boolean allowPendingPrediction) {
      if (MC.level != null && MC.player != null && item != null && !item.isEmpty()) {
         if (!MC.level.getBlockState(targetPos).canBeReplaced()) {
            return null;
         } else {
            BlockPlacementHit var6 = null;
            double var7 = Double.MAX_VALUE;
            boolean var9 = item.is(Items.COBWEB);

            for (Direction var13 : Direction.values()) {
               BlockPos var14 = targetPos.relative(var13.getOpposite());
               BlockState var15 = MC.level.getBlockState(var14);
               if (!var15.canBeReplaced() && !var15.isAir() && (var9 || !var15.is(Blocks.COBWEB)) && !wouldActivateBlock(var14)) {
                  BlockPlacementHit var16 = sampleFace(var14, var13, eye, getEffectiveReach(reach), allowPendingPrediction);
                  if (var16 != null && canPlaceAt(targetPos, var16, item) && eye.distanceToSqr(var16.hitVec()) < var7) {
                     var6 = var16;
                     var7 = eye.distanceToSqr(var16.hitVec());
                  }
               }
            }

            return var6;
         }
      } else {
         return null;
      }
   }

   public static BlockPlacementHit findClosestFace(BlockPos blockPos, Vec3 eye, double reach, boolean allowPendingPrediction) {
      if (MC.level != null && MC.player != null) {
         BlockPlacementHit var5 = null;
         double var6 = Double.MAX_VALUE;

         for (Direction var11 : Direction.values()) {
            BlockPlacementHit var12 = sampleFace(blockPos, var11, eye, getEffectiveReach(reach), allowPendingPrediction);
            if (var12 != null && eye.distanceToSqr(var12.hitVec()) < var6) {
               var5 = var12;
               var6 = eye.distanceToSqr(var12.hitVec());
            }
         }

         return var5;
      } else {
         return null;
      }
   }

   public static BlockPlacementHit findCrystalPlacement(BlockPos basePos, Vec3 eye, double reach, boolean allowPendingPrediction) {
      if (!CrystalTargetSelector.isCrystalBase(basePos)) {
         return null;
      } else {
         BlockPlacementHit var5 = sampleFace(basePos, Direction.UP, eye, getEffectiveReach(reach), allowPendingPrediction);
         return var5 != null ? var5 : findClosestFace(basePos, eye, reach, allowPendingPrediction);
      }
   }

   public static boolean hasPendingPrediction(BlockPos position) {
      return MC.level != null
         && ((BlockStatePredictionHandlerAccessor)MC.level.getBlockStatePredictionHandler()).dimasik$getPendingBlockStates().containsKey(position.asLong());
   }

   public static boolean canPlaceAt(BlockPos targetPos, BlockHitResult hit, ItemStack item) {
      if (hit != null && MC.player != null && MC.level != null && !item.isEmpty()) {
         BlockPlaceContext var3 = new BlockPlaceContext(MC.player, InteractionHand.MAIN_HAND, item, hit);
         return var3.getClickedPos().equals(targetPos) && var3.canPlace();
      } else {
         return false;
      }
   }

   public static BlockPlacementHit findStateHit(BlockPos position, BlockState state, Vec3 eye, double reach) {
      if (MC.level != null && state != null) {
         double var5 = getEffectiveReach(reach);
         if (var5 <= 0.0) {
            return null;
         } else {
            VoxelShape var7 = state.getShape(MC.level, position);
            return var7.isEmpty() ? null : sampleVisibleFaces(position, var7, eye, var5, var5 * var5, null);
         }
      } else {
         return null;
      }
   }

   public static BlockPlacementHit findVisibleBlockHit(BlockPos blockPos, Vec3 eye, double reach, boolean allowPendingPrediction, StringBuilder diagnostics) {
      if (MC.level == null || MC.player == null) {
         appendDiagnostic(diagnostics, NULL_WORLD_DIAGNOSTIC);
         return null;
      } else if (!allowPendingPrediction && hasPendingPrediction(blockPos)) {
         appendDiagnostic(diagnostics, "pending prediction @ " + blockPos.toShortString());
         return null;
      } else {
         double var6 = getEffectiveReach(reach);
         if (var6 <= 0.0) {
            appendDiagnostic(diagnostics, "reach=0 configured=" + reach);
            return null;
         } else {
            double var8 = var6 * var6;
            BlockState var10 = MC.level.getBlockState(blockPos);
            VoxelShape var11 = var10.getShape(MC.level, blockPos);
            if (var11.isEmpty()) {
               appendDiagnostic(diagnostics, "empty shape block=" + BuiltInRegistries.BLOCK.getKey(var10.getBlock()));
               return null;
            } else {
               BlockInteractionResolver.HitDiagnostics var12 = diagnostics == null ? null : new BlockInteractionResolver.HitDiagnostics();
               BlockPlacementHit var13 = sampleVisibleFaces(blockPos, var11, eye, var6, var8, var12);
               if (var13 == null && var11.bounds().move(blockPos).contains(eye)) {
                  var13 = sampleVisibleFaces(blockPos, var11, eye.add(0.0, 0.001, 0.0), var6, var8, var12);
               }

               if (diagnostics != null && var12 != null) {
                  appendDiagnostic(
                     diagnostics,
                     String.format(
                        TRACE_HEADER_FORMAT,
                        blockPos.toShortString(),
                        BuiltInRegistries.BLOCK.getKey(var10.getBlock()),
                        eye.x,
                        eye.y,
                        eye.z,
                        var6,
                        hasPendingPrediction(blockPos)
                     )
                  );
                  appendDiagnostic(diagnostics, var12.format());
                  appendDiagnostic(diagnostics, var13 == null ? MISS_DIAGNOSTIC : "result=HIT face=" + var13.side());
               }

               return var13;
            }
         }
      }
   }

   public static int getPredictionTimeoutTicks() {
      if (MC.player != null && MC.getConnection() != null) {
         PlayerInfo var0 = MC.getConnection().getPlayerInfo(MC.player.getUUID());
         int var1 = var0 == null ? 0 : Math.max(0, var0.getLatency());
         return Mth.clamp(12 + (var1 + 49) / 50 * 2, 12, 60);
      } else {
         return 20;
      }
   }

   private static void appendDiagnostic(StringBuilder output, String line) {
      if (output != null) {
         if (!output.isEmpty()) {
            output.append('\n');
         }

         output.append(line);
      }
   }

   public static boolean wouldActivateBlock(BlockPos position) {
      if (MC.player.isSecondaryUseActive()) {
         return false;
      } else {
         BlockState var1 = MC.level.getBlockState(position);
         Block var2 = var1.getBlock();
         NoInteractModule var3 = DimasikClient.getInstance().getManagers().getModules().getNoInteract();
         return var1.getMenuProvider(MC.level, position) != null
            || var2 instanceof DoorBlock
            || var2 instanceof TrapDoorBlock
            || var2 instanceof FenceGateBlock
            || var2 instanceof ButtonBlock
            || var2 instanceof BedBlock
            || var2 instanceof LeverBlock
            || var2 instanceof CakeBlock
            || var2 instanceof NoteBlock
            || var2 instanceof RespawnAnchorBlock
            || var1.is(Blocks.ENDER_CHEST)
            || var1.is(Blocks.JUKEBOX)
            || var3 != null && var3.shouldBlockInteraction(var2);
      }
   }

   public static boolean canPlaceAt(BlockPos targetPos, BlockPlacementHit hit, ItemStack item) {
      return hit != null && canPlaceAt(targetPos, new BlockHitResult(hit.hitVec(), hit.side(), hit.neighbor(), hit.inside()), item);
   }

   private static boolean matchesFace(BlockPlacementHit expected, BlockHitResult actual) {
      return actual != null && actual.getType() == Type.BLOCK && actual.getBlockPos().equals(expected.neighbor()) && actual.getDirection() == expected.side();
   }

   public static BlockPlacementHit findVisiblePlacement(BlockPos targetPos, Vec3 eye, double reach, ItemStack item, boolean allowPendingPrediction) {
      if (MC.level != null && MC.player != null && item != null && !item.isEmpty()) {
         if (!MC.level.getBlockState(targetPos).canBeReplaced()) {
            return null;
         } else {
            BlockPlacementHit var6 = null;
            double var7 = Double.MAX_VALUE;
            boolean var9 = item.is(Items.COBWEB);

            for (Direction var13 : Direction.values()) {
               BlockPos var14 = targetPos.relative(var13.getOpposite());
               BlockState var15 = MC.level.getBlockState(var14);
               if (!var15.canBeReplaced() && !var15.isAir() && (var9 || !var15.is(Blocks.COBWEB)) && !wouldActivateBlock(var14)) {
                  BlockPlacementHit var16 = sampleFace(var14, var13, eye, getEffectiveReach(reach), allowPendingPrediction);
                  if (var16 != null && hasLineOfSight(eye, var14, var16.hitVec()) && canPlaceAt(targetPos, var16, item)) {
                     double var17 = eye.distanceToSqr(var16.hitVec());
                     if (var17 < var7) {
                        var6 = var16;
                        var7 = var17;
                     }
                  }
               }
            }

            return var6;
         }
      } else {
         return null;
      }
   }

   private BlockInteractionResolver() {
   }

   public static double getEffectiveReach(double configuredReach) {
      return MC.player == null ? 0.0 : Math.max(0.0, Math.min(configuredReach, MC.player.blockInteractionRange()));
   }

   public static String describeVisibleBlockHit(BlockPos blockPos, Vec3 eye, double reach, boolean allowPendingPrediction) {
      StringBuilder var5 = new StringBuilder(512);
      findVisibleBlockHit(blockPos, eye, reach, allowPendingPrediction, var5);
      return var5.toString();
   }

   private static BlockHitResult raycastToPoint(Vec3 origin, Vec3 target, double reach) {
      Vec3 var4 = target.subtract(origin);
      double var5 = var4.length();
      if (!(var5 < 1.0E-8) && !(var5 > reach)) {
         Vec3 var7 = origin.add(var4.scale((var5 + 0.001) / var5));
         ClipContext var8 = new ClipContext(origin, var7, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.NONE, MC.player);
         return MC.level.clip(var8);
      } else {
         return null;
      }
   }

   public static boolean hasLineOfSight(Vec3 origin, BlockPos blockPos, Vec3 target) {
      if (MC.level != null && MC.player != null) {
         BlockHitResult var3 = raycastToPoint(origin, target, getEffectiveReach(6.0));
         return var3 != null && var3.getType() == Type.BLOCK && var3.getBlockPos().equals(blockPos);
      } else {
         return false;
      }
   }

   private static BlockPlacementHit sampleVisibleFaces(
      BlockPos blockPos, VoxelShape shape, Vec3 eye, double reach, double reachSquared, BlockInteractionResolver.HitDiagnostics diagnostics
   ) {
      BlockPlacementHit var8 = null;
      double var9 = Double.MAX_VALUE;

      for (Direction var14 : Direction.values()) {
         int var15 = 0;
         int var16 = 0;

         for (AABB var18 : shape.toAabbs()) {
            AABB var19 = var18.move(blockPos);

            for (double var23 : FACE_GRID_FRACTIONS) {
               for (double var28 : FACE_GRID_FRACTIONS) {
                  var15++;
                  Vec3 var30 = getFacePoint(var19, var14, var23, var28);
                  if (eye.distanceToSqr(var30) > reachSquared) {
                     if (diagnostics != null) {
                        diagnostics.outOfReachSamples++;
                     }
                  } else {
                     BlockHitResult var31 = raycastToPoint(eye, var30, reach);
                     if (var31 != null && var31.getType() == Type.BLOCK && var31.getBlockPos().equals(blockPos)) {
                        var16++;
                        Vec3 var32 = var31.getLocation();
                        BlockPlacementHit var33 = new BlockPlacementHit(blockPos.immutable(), var31.getDirection(), var32, var31.isInside());
                        double var34 = eye.distanceToSqr(var32);
                        if (var34 < var9) {
                           var8 = var33;
                           var9 = var34;
                        }
                     } else if (diagnostics != null) {
                        diagnostics.blockedSamples++;
                        if (var31 != null && var31.getType() == Type.BLOCK) {
                           diagnostics.recordBlocker(var14, var31.getBlockPos());
                        }
                     }
                  }
               }
            }
         }

         if (diagnostics != null) {
            diagnostics.recordFace(var14, var15, var16);
         }
      }

      return var8;
   }

   public static BlockPlacementHit findCrystalPlacement(BlockPos basePos, Vec3 eye, double reach) {
      return findCrystalPlacement(basePos, eye, reach, false);
   }

   private static BlockPlacementHit sampleFace(BlockPos blockPos, Direction face, Vec3 eye, double reach) {
      return sampleFace(blockPos, face, eye, reach, false);
   }

   public static BlockHitResult raycastFromSync(BlockPlacementHit hit, double reach, PlayerSyncEvent syncEvent) {
      return raycastFromSync(hit, reach, syncEvent, false);
   }

   public static BlockPlacementHit refreshHit(BlockPlacementHit hit, Vec3 eye, double reach) {
      return refreshHit(hit, eye, reach, false);
   }

   public static BlockHitResult raycastFromSync(BlockPlacementHit hit, double reach, PlayerSyncEvent syncEvent, boolean allowPendingPrediction) {
      if (hit == null || MC.player == null || MC.level == null) {
         return null;
      } else if (!allowPendingPrediction && hasPendingPrediction(hit.neighbor())) {
         return null;
      } else {
         double var5 = getEffectiveReach(reach);
         if (!(var5 <= 0.0) && !syncEvent.isCancelled()) {
            Vec3 var7 = syncEvent.getPosition().add(0.0, (double)MC.player.getEyeHeight(), 0.0);
            Vec3 var8 = Vec3.directionFromRotation(syncEvent.getPitch(), syncEvent.getYaw());
            BlockPos var9 = hit.neighbor();
            BlockHitResult var10 = MC.level.getBlockState(var9).getShape(MC.level, var9).clip(var7, var7.add(var8.scale(var5)), var9);
            return matchesFace(hit, var10) && var7.distanceToSqr(var10.getLocation()) <= var5 * var5 ? var10 : null;
         } else {
            return null;
         }
      }
   }

   private static Vec3 getFacePoint(AABB box, Direction face, double u, double v) {
      return switch (face) {
         case UP -> new Vec3(Mth.lerp(u, box.minX, box.maxX), box.maxY, Mth.lerp(v, box.minZ, box.maxZ));
         case DOWN -> new Vec3(Mth.lerp(u, box.minX, box.maxX), box.minY, Mth.lerp(v, box.minZ, box.maxZ));
         case EAST -> new Vec3(box.maxX, Mth.lerp(v, box.minY, box.maxY), Mth.lerp(u, box.minZ, box.maxZ));
         case WEST -> new Vec3(box.minX, Mth.lerp(v, box.minY, box.maxY), Mth.lerp(u, box.minZ, box.maxZ));
         case SOUTH -> new Vec3(Mth.lerp(u, box.minX, box.maxX), Mth.lerp(v, box.minY, box.maxY), box.maxZ);
         case NORTH -> new Vec3(Mth.lerp(u, box.minX, box.maxX), Mth.lerp(v, box.minY, box.maxY), box.minZ);
         default -> throw new MatchException(null, null);
      };
   }

   private static final class HitDiagnostics {
      int outOfReachSamples;
      int blockedSamples;
      private final int[] faceSamples = new int[6];
      private final int[] faceHits = new int[6];
      private final LinkedHashMap<BlockPos, Integer> blockers = new LinkedHashMap<>();
      private static final String свД = new String("samples oob=%d losBlocked=%d");
      private static final String свШ = new String(" %s=%d/%d");
      private static final String свР = new String(" blockers:");

      String format() {
         StringBuilder var1 = new StringBuilder();
         var1.append(String.format(свД, this.outOfReachSamples, this.blockedSamples));

         for (Direction sx : Direction.values()) {
            if (this.faceSamples[sx.ordinal()] > 0) {
               var1.append(String.format(свШ, sx.name(), this.faceHits[sx.ordinal()], this.faceSamples[sx.ordinal()]));
            }
         }

         if (!this.blockers.isEmpty()) {
            var1.append(свР);
            this.blockers.forEach((var1xx, var2) -> var1.append(' ').append(var1xx.toShortString()).append('x').append(var2));
         }

         return var1.toString();
      }

      void recordBlocker(Direction face, BlockPos position) {
         this.blockers.merge(position, Integer.valueOf(1), Integer::sum);
      }

      void recordFace(Direction face, int sampleCount, int hitCount) {
         this.faceSamples[face.ordinal()] += sampleCount;
         this.faceHits[face.ordinal()] += hitCount;
      }
   }
}
