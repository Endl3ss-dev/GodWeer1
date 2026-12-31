package sg.ec.combat;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import sg.mx.FireworkRocketEntityAccessor;

public class AutoWebTrapModule extends Module {
   private static final double Зу = 4.5;
   private static final int с4 = 0;
   private static final double ЗI = 0.0;
   private final BooleanSetting matrixModeSetting;
   private final PlacementRotationCoordinator rotationCoordinator;
   private final HotbarSlotLease hotbarLease;
   private final TargetConditionConfirmation targetConfirmation;
   private final PositionMotionPredictor motionPredictor;
   private final Map<BlockPos, Integer> retryAfterTick;
   private final Map<BlockPos, Integer> failureCounts;
   private final List<BlockPos> placementQueue;
   private ClientLevel lastWorld;
   private Player target;
   private BlockPlacementHit placementHit;
   private BlockPos queuedBlock;
   private int queuedSinceTick;
   private int validatedSyncTick;
   private int lastTick;
   private boolean waitingForTrap;
   private double estimatedPlacementDelay;
   private Vec3 lastTargetPosition;
   private final Map<BlockPos, Integer> pendingPlacements;
   private final EventListener<PlayerTickEvent> tickListener;
   private final EventListener<PlayerSyncEvent> syncListener;
   private final EventListener<PlayerSyncEvent.Post> postSyncListener;
   private static final String MODULE_NAME = new String("AutoWebTrap");
   private static final String MODULE_DESCRIPTION = new String("Ловит цель в паутину и передаёт её CrystalAura");
   private static final String MATRIX_MODE_LABEL = new String("Обход Matrix");
   private static final double INITIAL_PLACEMENT_DELAY = 2.0;
   private static final double PLACEMENT_REACH = 4.5;
   private static final double FIREWORK_SEARCH_RADIUS = 4.0;
   private static final double PREDICTED_HORIZONTAL_DRAG = 0.91F;
   private static final double PREDICTED_VERTICAL_DRAG = 0.98F;
   private static final double QUEUE_OVERLAP_WINDOW = 3.0;
   private static final double MIN_QUEUE_OVERLAP = 0.25;
   private static final double CANDIDATE_WINDOW_EXTENSION = 3.0;
   private static final double INITIAL_PATH_SCORE = Double.MAX_VALUE;
   private static final double PATH_OVERLAP_WINDOW = 3.0;
   private static final double MIN_PATH_OVERLAP = 0.25;
   private static final double SUPPORT_BLOCK_COST = 0.75;
   private static final double OVERLAP_REWARD_LIMIT = 2.0;
   private static final double OVERLAP_REWARD_SCALE = 0.5;
   private static final double PLACEMENT_DISTANCE_COST = 0.02;
   private static final double TARGET_POSITION_EPSILON_SQUARED = 1.0E-10;
   private static final double PRE_SYNC_REACH = 4.5;
   private static final double POST_SYNC_REACH = 4.5;
   private static final double DELAY_INCREASE_SMOOTHING = 0.5;
   private static final double DELAY_DECREASE_SMOOTHING = 0.15;
   private static final double PLAYER_CLEARANCE_MARGIN = 0.05;
   private static final double BLOCK_REACH_FIRST_FACTOR = 4.5;
   private static final double BLOCK_REACH_SECOND_FACTOR = 4.5;
   private static final double CODEC_POSITION_DISTANCE_SQUARED = 256.0;
   private static final double INITIAL_TARGET_DISTANCE_SQUARED = Double.MAX_VALUE;
   private static final double MAX_TARGET_DISTANCE_SQUARED = 64.0;
   private static final double RESET_PLACEMENT_DELAY = 2.0;
   private static final double SUPPORT_PLACEMENT_REACH = 4.5;

   private void updatePendingPlacements() {
      Iterator<Entry<BlockPos, Integer>> iterator = this.pendingPlacements.entrySet().iterator();

      while (iterator.hasNext()) {
         Entry<BlockPos, Integer> pending = iterator.next();
         BlockPos position = pending.getKey();
         if (this.isConfirmedCobweb(position)) {
            double observedDelay = (double)Math.clamp((long)(MC.player.tickCount - pending.getValue()), 1, 8);
            this.estimatedPlacementDelay = this.estimatedPlacementDelay
               + (observedDelay - this.estimatedPlacementDelay) * (observedDelay > this.estimatedPlacementDelay ? 0.5 : 0.15);
            this.failureCounts.remove(position);
            iterator.remove();
         } else {
            int elapsedTicks = MC.player.tickCount - pending.getValue();
            if (elapsedTicks > 20 || elapsedTicks >= 2 && !BlockInteractionResolver.hasPendingPrediction(position)) {
               this.recordPlacementFailure(position);
               iterator.remove();
            }
         }
      }
   }

   private static AABB getTrackedBounds(Player player) {
      return PositionMotionPredictor.translateBounds(player.getBoundingBox(), player.position(), getTrackedPosition(player));
   }

   private boolean isQueueTimely(PositionMotionPredictor.Timeline timeline) {
      int remainingBlocks = this.placementQueue.size();
      double pendingDelay = 0.0;
      Integer sentTick = this.pendingPlacements.get(this.placementQueue.getFirst());
      if (sentTick != null) {
         remainingBlocks--;
         pendingDelay = Math.max(0.0, this.estimatedPlacementDelay - (double)(MC.player.tickCount - sentTick)) + 1.0;
      }

      double readyTick = timeline.readyAt(remainingBlocks) + pendingDelay;
      BlockPathGeometry.OverlapInterval overlap = BlockPathGeometry.findOverlapInterval(
         timeline.boxes(), this.placementQueue.getLast(), readyTick, readyTick + 3.0
      );
      return overlap != null && overlap.exit() - overlap.enter() >= 0.25;
   }

   private boolean isWebbedAtBothHeights(Player player) {
      return BlockPathGeometry.bothHeightLayersMatch(getTrackedBounds(player), this::isConfirmedCobweb);
   }

   private boolean isConfirmedCobweb(BlockPos position) {
      return MC.level != null && MC.level.getBlockState(position).is(Blocks.COBWEB) && !BlockInteractionResolver.hasPendingPrediction(position);
   }

   public Player getTrappedTarget() {
      return this.isEnabled()
            && this.isValidTarget(this.target)
            && this.targetConfirmation.isConfirmed(this.target.getUUID())
            && this.intersectsCobweb(this.target)
         ? this.target
         : null;
   }

   private void recordPlacementFailure(BlockPos position) {
      int failures = this.failureCounts.merge(position.immutable(), 1, Integer::sum);
      this.retryAfterTick.put(position.immutable(), MC.player.tickCount + (failures >= 3 ? 40 : 6));
      this.placementQueue.clear();
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   private void onPlayerSync(PlayerSyncEvent event) {
      this.validatedSyncTick = -1;
      if (!DimasikClient.getInstance().getManagers().getModules().getAimbot().Ив()
         && this.placementHit != null
         && !this.placementQueue.isEmpty()
         && this.isValidTarget(this.target)
         && !MC.player.isUsingItem()
         && !event.isCancelled()
         && this.rotationCoordinator.isActiveOwner(this)) {
         if (this.findCobwebSlot() < 0) {
            this.reset();
         } else if ((this.lastTargetPosition == null || getTrackedPosition(this.target).distanceToSqr(this.lastTargetPosition) > 1.0E-10)
            && !this.isQueueTimely(this.predictTargetTimeline())) {
            this.placementQueue.clear();
            this.releasePlacement();
         } else {
            BlockHitResult hitResult = BlockInteractionResolver.raycastFromSync(this.placementHit, 4.5, event);
            if (hitResult != null && BlockInteractionResolver.canPlaceAt(this.placementQueue.getFirst(), hitResult, MC.player.getMainHandItem())) {
               this.validatedSyncTick = MC.player.tickCount;
            }
         }
      }
   }

   public AutoWebTrapModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
      this.matrixModeSetting = new BooleanSetting(MATRIX_MODE_LABEL, false);
      this.rotationCoordinator = PlacementRotationCoordinator.getInstance();
      this.hotbarLease = new HotbarSlotLease();
      this.targetConfirmation = new TargetConditionConfirmation();
      this.motionPredictor = new PositionMotionPredictor();
      this.retryAfterTick = new HashMap<>();
      this.failureCounts = new HashMap<>();
      this.placementQueue = new ArrayList<>();
      this.validatedSyncTick = -1;
      this.lastTick = -1;
      this.estimatedPlacementDelay = 2.0;
      this.pendingPlacements = new HashMap<>();
      this.tickListener = new EventListener<PlayerTickEvent>() {
         {
            Objects.requireNonNull(AutoWebTrapModule.this);
         }

         @Override
         public int getPriority() {
            return 50;
         }

         public void onEvent(PlayerTickEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(PlayerTickEvent event) {
            AutoWebTrapModule.this.onPlayerTick();
         }
      };
      this.syncListener = new EventListener<PlayerSyncEvent>() {
         {
            Objects.requireNonNull(AutoWebTrapModule.this);
         }

         @Override
         public int getPriority() {
            return -100;
         }

         public void onEvent(PlayerSyncEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(PlayerSyncEvent event) {
            AutoWebTrapModule.this.onPlayerSync(event);
         }
      };
      this.postSyncListener = this::onPostPlayerSync;
      this.addSettings(new Setting[]{this.matrixModeSetting});
   }

   private void onPlayerTick() {
      if (this.lastWorld != MC.level || MC.player != null && MC.player.tickCount < this.lastTick) {
         this.reset();
         this.lastWorld = MC.level;
      }

      if (MC.player != null && MC.level != null && MC.gameMode != null && !MC.player.isSpectator()) {
         this.lastTick = MC.player.tickCount;
         if (!DimasikClient.getInstance().getManagers().getModules().getAimbot().Ив()) {
            if (AutoTrapQueries.hasPlacementWork()) {
               this.releasePlacement();
               this.rotationCoordinator.unregister(this);
            } else {
               Player autoTrapTarget = AutoTrapQueries.getTarget();
               if (autoTrapTarget != null && !this.isValidTarget(autoTrapTarget)) {
                  this.reset();
               } else {
                  if (autoTrapTarget != null && autoTrapTarget != this.target) {
                     this.reset();
                     this.lastWorld = MC.level;
                     this.target = autoTrapTarget;
                  }

                  int cobwebSlot = this.findCobwebSlot();
                  if (!this.isValidTarget(this.target)) {
                     this.reset();
                     this.lastWorld = MC.level;
                     if (cobwebSlot >= 0) {
                        this.target = this.findClosestTarget();
                     }
                  }

                  if (this.target != null) {
                     this.retryAfterTick.values().removeIf(retryTick -> retryTick <= MC.player.tickCount);
                     this.updatePendingPlacements();
                     boolean webbed = this.isWebbedAtBothHeights(this.target);
                     this.targetConfirmation.update(this.target.getUUID(), MC.player.tickCount, webbed, this.intersectsCobweb(this.target));
                     this.waitingForTrap = this.getTrappedTarget() == null
                        && (cobwebSlot >= 0 || !this.pendingPlacements.isEmpty() || this.targetConfirmation.isPending(this.target.getUUID()));
                     if (webbed || this.targetConfirmation.isConfirmed(this.target.getUUID()) || cobwebSlot < 0) {
                        this.placementQueue.clear();
                        this.releasePlacement();
                     } else if (this.pendingPlacements.size() >= 6) {
                        this.releasePlacement();
                     } else if (MC.player.isUsingItem()) {
                        this.placementQueue.clear();
                        this.releasePlacement();
                     } else {
                        PositionMotionPredictor.Timeline timeline = this.predictTargetTimeline();

                        while (!this.placementQueue.isEmpty() && this.isConfirmedCobweb(this.placementQueue.getFirst())) {
                           this.placementQueue.removeFirst();
                        }

                        if (this.placementQueue.size() == 1 && this.pendingPlacements.containsKey(this.placementQueue.getFirst())) {
                           this.placementQueue.clear();
                        }

                        if (!this.placementQueue.isEmpty() && !this.isQueueTimely(timeline)) {
                           this.placementQueue.clear();
                        }

                        if (!this.placementQueue.isEmpty() && BlockInteractionResolver.hasPendingPrediction(this.placementQueue.getFirst())) {
                           List<BlockPos> replacementQueue = this.findPlacementPath(timeline, 1);
                           if (replacementQueue.isEmpty()) {
                              this.releasePlacement();
                              return;
                           }

                           this.placementQueue.clear();
                           this.placementQueue.addAll(replacementQueue);
                        }

                        if (this.placementQueue.isEmpty()) {
                           this.placementQueue.addAll(this.findPlacementPath(timeline, 3));
                        }

                        if (!this.placementQueue.isEmpty()) {
                           BlockPos nextBlock = this.placementQueue.getFirst();
                           if (!nextBlock.equals(this.queuedBlock)) {
                              this.queuedBlock = nextBlock;
                              this.queuedSinceTick = MC.player.tickCount;
                           } else if (MC.player.tickCount - this.queuedSinceTick > 20) {
                              this.recordPlacementFailure(nextBlock);
                              this.releasePlacement();
                              return;
                           }

                           if (!this.canQueuePlacement(nextBlock)) {
                              this.placementQueue.clear();
                              this.releasePlacement();
                           } else {
                              this.placementHit = BlockInteractionResolver.findDefaultPlacement(nextBlock, MC.player.getEyePosition(), 4.5, true);
                              if (this.placementHit == null) {
                                 this.placementQueue.clear();
                                 this.releasePlacement();
                              } else if (!this.rotationCoordinator.request(this, this.placementHit.hitVec(), 35)) {
                                 this.releasePlacement();
                              } else {
                                 this.hotbarLease.acquire(cobwebSlot, this.matrixModeSetting.getValue());
                              }
                           }
                        } else {
                           this.waitingForTrap = !this.retryAfterTick.isEmpty()
                              || !this.pendingPlacements.isEmpty()
                              || this.targetConfirmation.isPending(this.target.getUUID());
                           this.releasePlacement();
                        }
                     }
                  }
               }
            }
         }
      } else {
         this.reset();
      }
   }

   private int findCobwebSlot() {
      if (MC.player == null) {
         return -1;
      } else {
         for (int slot = 0; slot < 9; slot++) {
            if (MC.player.getInventory().getItem(slot).is(Items.COBWEB)) {
               return slot;
            }
         }

         return -1;
      }
   }

   private void onPostPlayerSync(PlayerSyncEvent.Post event) {
      if (!DimasikClient.getInstance().getManagers().getModules().getAimbot().Ив()
         && this.placementHit != null
         && !this.placementQueue.isEmpty()
         && this.isValidTarget(this.target)
         && MC.gameMode != null
         && !MC.player.isUsingItem()
         && this.validatedSyncTick == MC.player.tickCount
         && !event.isCancelled()
         && this.rotationCoordinator.isActiveOwner(this)) {
         this.validatedSyncTick = -1;
         BlockPos position = this.placementQueue.getFirst();
         if (this.canQueuePlacement(position)) {
            int cobwebSlot = this.findCobwebSlot();
            if (cobwebSlot < 0) {
               this.reset();
            } else if (this.hotbarLease.acquire(cobwebSlot, this.matrixModeSetting.getValue())) {
               BlockHitResult hitResult = BlockInteractionResolver.raycastFromSync(this.placementHit, 4.5, event);
               if (hitResult != null) {
                  if (!BlockInteractionResolver.canPlaceAt(position, hitResult, MC.player.getMainHandItem())) {
                     this.placementQueue.clear();
                     this.releasePlacement();
                  } else {
                     try {
                        if (MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, hitResult) instanceof Success success
                           && success.wasItemInteraction()
                           && MC.level.getBlockState(position).is(Blocks.COBWEB)) {
                           this.pendingPlacements.putIfAbsent(position.immutable(), MC.player.tickCount);
                           MC.player.swing(InteractionHand.MAIN_HAND);
                           return;
                        }

                        this.recordPlacementFailure(position);
                     } finally {
                        this.releasePlacement();
                     }
                  }
               }
            }
         }
      }
   }

   private boolean isValidTarget(Player player) {
      if (MC.player != null
         && MC.level != null
         && player != null
         && player != MC.player
         && player.level() == MC.level
         && player.isAlive()
         && !player.isRemoved()
         && !player.isSpectator()
         && !player.isCreative()
         && player.tickCount >= 3
         && !(CrystalTargetSelector.distanceToBoxSqr(MC.player.getEyePosition(), player.getBoundingBox()) > 64.0)) {
         ClientManagers managers = DimasikClient.getInstance().getManagers();
         return !managers.getFriends().containsName(player.getGameProfile().name()) && !managers.getModules().getAntiBot().Е2.contains(player);
      } else {
         return false;
      }
   }

   @Override
   public void onEnable() {
      this.reset();
   }

   private static Vec3 getTrackedPosition(Player player) {
      Vec3 codecPosition = player.getPositionCodec().getBase();
      return Double.isFinite(codecPosition.lengthSqr()) && codecPosition.distanceToSqr(player.position()) <= 256.0 ? codecPosition : player.position();
   }

   public boolean hasPlacementWork() {
      return this.isEnabled()
         && this.isValidTarget(this.target)
         && this.getTrappedTarget() == null
         && (this.waitingForTrap || this.placementHit != null || !this.pendingPlacements.isEmpty() || this.targetConfirmation.isPending(this.target.getUUID()));
   }

   private Player findClosestTarget() {
      Player closest = null;
      double closestDistanceSquared = Double.MAX_VALUE;

      for (Player player : MC.level.players()) {
         if (this.isValidTarget(player)) {
            double distanceSquared = MC.player.distanceToSqr(player);
            if (distanceSquared < closestDistanceSquared) {
               closestDistanceSquared = distanceSquared;
               closest = player;
            }
         }
      }

      return closest;
   }

   private void releasePlacement() {
      this.validatedSyncTick = -1;
      this.hotbarLease.release();
      this.placementHit = null;
      this.queuedBlock = null;
      this.rotationCoordinator.cancel(this);
   }

   private boolean intersectsCobweb(Player player) {
      return BlockPathGeometry.anyBlockMatches(getTrackedBounds(player), this::isConfirmedCobweb);
   }

   private void reset() {
      this.releasePlacement();
      this.rotationCoordinator.unregister(this);
      this.target = null;
      this.waitingForTrap = false;
      this.pendingPlacements.clear();
      this.motionPredictor.reset();
      this.lastTargetPosition = null;
      this.estimatedPlacementDelay = 2.0;
      this.targetConfirmation.clear();
      this.placementQueue.clear();
      this.retryAfterTick.clear();
      this.failureCounts.clear();
   }

   private List<BlockPos> findPlacementPath(PositionMotionPredictor.Timeline timeline, int maxPathLength) {
      double firstReadyTick = timeline.readyAt(1);
      double windowEndTick = timeline.readyAt(maxPathLength) + 3.0;
      ArrayList<AutoWebTrapModule.CandidateBlock> candidates = new ArrayList<>();

      for (BlockPos position : BlockPathGeometry.collectSweptBlocks(timeline.boxes(), firstReadyTick, windowEndTick)) {
         if (this.canQueuePlacement(position)) {
            BlockPathGeometry.OverlapInterval overlap = BlockPathGeometry.findOverlapInterval(timeline.boxes(), position, firstReadyTick, windowEndTick);
            if (overlap != null) {
               candidates.add(new AutoWebTrapModule.CandidateBlock(position, overlap.enter()));
            }
         }
      }

      candidates.sort(Comparator.comparingDouble(AutoWebTrapModule.CandidateBlock::arrival));
      HashMap placementCache = new HashMap();
      List bestPath = List.of();
      double bestScore = Double.MAX_VALUE;
      int examinedCandidates = 0;

      for (AutoWebTrapModule.CandidateBlock candidate : candidates) {
         if (examinedCandidates++ >= 24) {
            break;
         }

         List<BlockPos> path = BlockPathGeometry.findReversePath(candidate.position(), maxPathLength, this::canQueuePlacement, supportPosition -> {
            if (!placementCache.containsKey(supportPosition)) {
               placementCache.put(supportPosition, BlockInteractionResolver.findDefaultPlacement(supportPosition, MC.player.getEyePosition(), 4.5, true));
            }

            return placementCache.get(supportPosition) != null;
         });
         if (!path.isEmpty()) {
            double readyTick = timeline.readyAt(path.size());
            BlockPathGeometry.OverlapInterval pathOverlap = BlockPathGeometry.findOverlapInterval(
               timeline.boxes(), candidate.position(), readyTick, readyTick + 3.0
            );
            if (pathOverlap != null && !(pathOverlap.exit() - pathOverlap.enter() < 0.25)) {
               double score = pathOverlap.enter()
                  - firstReadyTick
                  + (double)(path.size() - 1) * 0.75
                  - Math.min(2.0, pathOverlap.exit() - pathOverlap.enter()) * 0.5
                  + MC.player.getEyePosition().distanceToSqr(Vec3.atCenterOf((Vec3i)path.getFirst())) * 0.02;
               if (score < bestScore) {
                  bestScore = score;
                  bestPath = path;
               }
            }
         }
      }

      return bestPath;
   }

   private boolean canQueuePlacement(BlockPos position) {
      return MC.level != null
         && MC.player != null
         && !this.retryAfterTick.containsKey(position)
         && !this.pendingPlacements.containsKey(position)
         && MC.level.getBlockState(position).canBeReplaced()
         && !MC.player.getBoundingBox().inflate(0.05).intersects(new AABB(position))
         && CrystalTargetSelector.distanceToBlockSqr(MC.player.getEyePosition(), position)
            <= BlockInteractionResolver.getEffectiveReach(4.5) * BlockInteractionResolver.getEffectiveReach(4.5);
   }

   private PositionMotionPredictor.Timeline predictTargetTimeline() {
      Vec3 position = getTrackedPosition(this.target);
      EntityMotionEstimator.Snapshot motion = this.motionPredictor.update(this.target.getId(), MC.player.tickCount, position, this.target.getKnownMovement());
      this.lastTargetPosition = position;
      MobEffectInstance levitation = this.target.getEffect(MobEffects.LEVITATION);
      boolean boosted = this.target.isFallFlying()
         && MC.level
            .getEntitiesOfClass(FireworkRocketEntity.class, this.target.getBoundingBox().inflate(4.0), Entity::isAlive)
            .stream()
            .anyMatch(var1x -> ((FireworkRocketEntityAccessor)var1x).dimasik$getAttachedEntity() == this.target);
      MotionProjection.Physics physics = new MotionProjection.Physics(
         this.target.onGround(),
         this.target.isFallFlying(),
         this.target.getAbilities().flying,
         this.target.isInWater() || this.target.isInLava(),
         this.target.onClimbable(),
         this.target.hasEffect(MobEffects.SLOW_FALLING),
         levitation == null ? -1 : levitation.getAmplifier(),
         boosted,
         this.target.isNoGravity() ? 0.0 : this.target.getGravity(),
         0.91F,
         0.98F,
         (double)this.target.maxUpStep(),
         this.target.getInterpolation().yRot(),
         this.target.getInterpolation().xRot()
      );
      return PositionMotionPredictor.predictTimeline(
         getTrackedBounds(this.target),
         motion,
         physics,
         this.estimatedPlacementDelay,
         this.matrixModeSetting.getValue(),
         (var1x, var2x) -> Entity.collideBoundingBox(this.target, var2x, var1x, MC.level, List.of()),
         var1x -> BlockPathGeometry.anyBlockMatches(var1x, this::isConfirmedCobweb)
      );
   }

   private static record CandidateBlock(BlockPos position, double arrival) {
   }
}
