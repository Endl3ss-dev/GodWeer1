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
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult.Success;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

public class AutoTrapModule extends Module {
   private static final double хр = 4.5;
   private final PlacementRotationCoordinator rotationCoordinator = PlacementRotationCoordinator.getInstance();
   private final HotbarSlotLease hotbarLease = new HotbarSlotLease();
   private final Map<BlockPos, Integer> pendingPlacements = new HashMap<>();
   private final Map<BlockPos, Integer> retryAfterTick = new HashMap<>();
   private final Map<BlockPos, Long> placementAnimations = new HashMap<>();
   private ClientLevel lastWorld;
   private Player lastPlayer;
   private Player target;
   private BlockPos placementPosition;
   private BlockPlacementHit placementHit;
   private int validatedSyncTick = -1;
   private int lastTick = -1;
   private final EventListener<PlayerTickEvent> tickListener = new EventListener<PlayerTickEvent>() {
      {
         Objects.requireNonNull(AutoTrapModule.this);
      }

      @Override
      public int getPriority() {
         return 55;
      }

      public void onEvent(PlayerTickEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(PlayerTickEvent event) {
         AutoTrapModule.this.onPlayerTick();
      }
   };
   private final EventListener<PlayerSyncEvent> syncListener = new EventListener<PlayerSyncEvent>() {
      {
         Objects.requireNonNull(AutoTrapModule.this);
      }

      public void onEvent(PlayerSyncEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(PlayerSyncEvent event) {
         AutoTrapModule.this.onPlayerSync(event);
      }

      @Override
      public int getPriority() {
         return -100;
      }
   };
   private final EventListener<PlayerSyncEvent.Post> postSyncListener = this::onPostPlayerSync;
   private final EventListener<WorldRenderEvent> renderListener = this::onWorldRender;
   private static final String MODULE_NAME = new String("AutoTrap");
   private static final String MODULE_DESCRIPTION = new String("Закрывает противника обсидианом и передаёт цель AutoWebTrap и CrystalAura");
   private static final double MAX_TARGET_DISTANCE_SQUARED = 36.0;
   private static final double PLACEMENT_REACH = 4.5;
   private static final double MAX_PLACEMENT_DISTANCE_SQUARED = 20.25;
   private static final double SYNC_PLACEMENT_REACH = 4.5;
   private static final double POST_SYNC_REACH = 4.5;
   private static final long QUEUED_ANIMATION_AGE_NANOS = 80000000L;
   private static final float NANOS_PER_MILLISECOND = 1000000.0F;
   private static final float ANIMATION_EXPAND_MILLIS = 80.0F;
   private static final float ANIMATION_FADE_START_MILLIS = 180.0F;
   private static final float ANIMATION_FADE_MILLIS = 220.0F;
   private static final double ANIMATION_INITIAL_HALF_SIZE = 0.25;
   private static final double ANIMATION_HALF_SIZE_GROWTH = 0.25;
   private static final double CENTER_X_OFFSET = 0.5;
   private static final double CENTER_Y_OFFSET = 0.5;
   private static final double CENTER_Z_OFFSET = 0.5;
   private static final float ANIMATION_FILL_OPACITY = 0.25F;
   private static final long ANIMATION_LIFETIME_NANOS = 400000000L;

   public AutoTrapModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.COMBAT);
   }

   private void onPlayerTick() {
      if (this.lastWorld != MC.level || this.lastPlayer != MC.player || MC.player != null && MC.player.tickCount < this.lastTick) {
         this.reset();
         this.lastWorld = MC.level;
         this.lastPlayer = MC.player;
      }

      this.releasePlacement();
      if (!this.shouldPausePlacement()) {
         this.lastTick = MC.player.tickCount;
         if (!this.isValidTarget(this.target)) {
            this.pendingPlacements.clear();
            this.retryAfterTick.clear();
            this.target = MC.level
               .players()
               .stream()
               .filter(this::isValidTarget)
               .min(Comparator.comparingDouble(player -> MC.player.distanceToSqr(player)))
               .orElse(null);
         }

         if (this.target != null) {
            this.retryAfterTick.values().removeIf(retryTick -> retryTick <= this.lastTick);
            this.pendingPlacements
               .entrySet()
               .removeIf(
                  pending -> {
                     if (BlockInteractionResolver.hasPendingPrediction(pending.getKey())
                        && this.lastTick - pending.getValue() < BlockInteractionResolver.getPredictionTimeoutTicks()) {
                        return false;
                     } else {
                        if (!MC.level.getBlockState(pending.getKey()).is(Blocks.OBSIDIAN)) {
                           this.retryAfterTick.put(pending.getKey(), this.lastTick + 3);
                        }

                        return true;
                     }
                  }
               );
            if (this.findObsidianSlot() >= 0 && this.pendingPlacements.isEmpty()) {
               for (BlockPos position : this.getTrapPositions()) {
                  if (this.canPlaceTrapBlock(position) && !this.retryAfterTick.containsKey(position)) {
                     BlockPlacementHit placement = BlockInteractionResolver.findDefaultPlacement(position, MC.player.getEyePosition(), 4.5, false);
                     if (placement != null) {
                        this.placementPosition = position;
                        this.placementHit = placement;
                        this.rotationCoordinator.request(this, this.placementHit.hitVec(), 35);
                        break;
                     }
                  }
               }
            }
         }
      }
   }

   private void onPostPlayerSync(PlayerSyncEvent.Post event) {
      if (!this.shouldPausePlacement()
         && this.placementPosition != null
         && !event.isCancelled()
         && this.validatedSyncTick == MC.player.tickCount
         && this.rotationCoordinator.isActiveOwner(this)) {
         try {
            int obsidianSlot = this.findObsidianSlot();
            if (obsidianSlot >= 0 && this.canPlaceTrapBlock(this.placementPosition)) {
               BlockHitResult hitResult = BlockInteractionResolver.raycastFromSync(this.placementHit, 4.5, event);
               if (hitResult != null && BlockInteractionResolver.canPlaceAt(this.placementPosition, hitResult, Items.OBSIDIAN.getDefaultInstance())) {
                  if (this.hotbarLease.acquire(obsidianSlot, false)) {
                     if (MC.gameMode.useItemOn(MC.player, InteractionHand.MAIN_HAND, hitResult) instanceof Success success
                        && success.wasItemInteraction()
                        && MC.level.getBlockState(this.placementPosition).is(Blocks.OBSIDIAN)) {
                        this.pendingPlacements.put(this.placementPosition, MC.player.tickCount);
                        this.placementAnimations.put(this.placementPosition, System.nanoTime());
                        MC.player.swing(InteractionHand.MAIN_HAND);
                        return;
                     }

                     this.retryAfterTick.put(this.placementPosition, MC.player.tickCount + 3);
                  }
               }
            }
         } finally {
            this.releasePlacement();
         }
      }
   }

   @Override
   public void onEnable() {
      this.reset();
      this.lastWorld = MC.level;
      this.lastPlayer = MC.player;
   }

   private void releasePlacement() {
      this.placementPosition = null;
      this.placementHit = null;
      this.validatedSyncTick = -1;
      this.hotbarLease.release();
      this.rotationCoordinator.unregister(this);
   }

   private void onWorldRender(WorldRenderEvent event) {
      if (this.lastWorld == MC.level && this.lastPlayer == MC.player && MC.player != null) {
         long nowNanos = System.nanoTime();
         this.placementAnimations.entrySet().removeIf(animation -> nowNanos - animation.getValue() > 400000000L);
         HashMap<BlockPos, Long> animations = new HashMap<>(this.placementAnimations);
         if (this.placementPosition != null) {
            animations.putIfAbsent(this.placementPosition, nowNanos - 80000000L);
         }

         animations.forEach(
            (position, startedNanos) -> {
               float ageMillis = (float)(nowNanos - startedNanos) / 1000000.0F;
               float expansion = Math.min(1.0F, ageMillis / 80.0F);
               float opacity = 1.0F - Math.max(0.0F, (ageMillis - 180.0F) / 220.0F);
               double halfSize = 0.25 + 0.25 * (double)expansion;
               double centerX = (double)position.getX() + 0.5;
               double centerY = (double)position.getY() + 0.5;
               double centerZ = (double)position.getZ() + 0.5;
               WorldGeometryRenderer.drawBox(
                  event.getPoseStack(),
                  event.getBuffers().getBuffer(XrayRenderTypes.QUADS),
                  event.getCameraPosition(),
                  centerX - halfSize,
                  centerY - halfSize,
                  centerZ - halfSize,
                  centerX + halfSize,
                  centerY + halfSize,
                  centerZ + halfSize,
                  ColorUtils.withOpacity(ColorUtils.opaqueRgb(255, 255, 255), 0.25F * expansion * opacity),
                  true
               );
               WorldGeometryRenderer.drawBoxOutlineWithNormals(
                  event.getPoseStack(),
                  event.getBuffers().getBuffer(XrayRenderTypes.LINES),
                  event.getCameraPosition(),
                  centerX - halfSize,
                  centerY - halfSize,
                  centerZ - halfSize,
                  centerX + halfSize,
                  centerY + halfSize,
                  centerZ + halfSize,
                  ColorUtils.withOpacity(ColorUtils.opaqueRgb(255, 255, 255), expansion * opacity)
               );
            }
         );
      }
   }

   private List<BlockPos> getTrapPositions() {
      if (!this.isValidTarget(this.target)) {
         return List.of();
      } else {
         LinkedHashSet positions = new LinkedHashSet();
         BlockPos targetPosition = this.target.blockPosition();
         CrystalAuraModule crystalAura = DimasikClient.getInstance().getManagers().getModules().getCrystalAura();
         int firstLayer = crystalAura != null && crystalAura.isEnabled() ? 1 : 0;

         for (int layer = firstLayer; layer <= 1; layer++) {
            for (Direction side : Plane.HORIZONTAL) {
               positions.add(targetPosition.relative(side).above(layer));
            }
         }

         for (Direction upperSide : Plane.HORIZONTAL) {
            positions.add(targetPosition.relative(upperSide).above(2));
         }

         positions.add(targetPosition.above(2));
         return new ArrayList<>(positions);
      }
   }

   private boolean shouldPausePlacement() {
      return MC.player == null
         || MC.level == null
         || MC.gameMode == null
         || !MC.player.isAlive()
         || MC.player.isSpectator()
         || MC.player.isUsingItem()
         || MC.gui.screen() != null
         || DimasikClient.getInstance().getManagers().getModules().getAimbot().Ив();
   }

   private boolean canPlaceTrapBlock(BlockPos position) {
      if (this.isValidTarget(this.target) && !BlockInteractionResolver.hasPendingPrediction(position) && MC.level.getBlockState(position).canBeReplaced()) {
         CrystalAuraModule crystalAura = DimasikClient.getInstance().getManagers().getModules().getCrystalAura();
         if (crystalAura != null && crystalAura.isEnabled() && position.getY() <= this.target.blockPosition().getY()) {
            return false;
         } else {
            AABB bounds = new AABB(position);
            if (!bounds.intersects(MC.player.getBoundingBox())
               && !bounds.intersects(this.target.getBoundingBox())
               && !bounds.intersects(PlayerMotionPredictor.predictBox(MC.player, 2))) {
               return MC.level.noCollision(MC.player, bounds) && MC.level.getEntities(MC.player, bounds).isEmpty()
                  ? (crystalAura == null || !crystalAura.Ж(this.target, position) && !crystalAura.method_38(position))
                     && CrystalTargetSelector.distanceToBlockSqr(MC.player.getEyePosition(), position) <= 20.25
                  : false;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private boolean isValidTarget(Player player) {
      return MC.player != null
         && MC.level != null
         && player != null
         && player != MC.player
         && MC.level.players().contains(player)
         && player.isAlive()
         && !player.isSpectator()
         && MC.player.distanceToSqr(player) <= 36.0
         && !DimasikClient.getInstance().getManagers().getFriends().containsName(player.getGameProfile().name())
         && !DimasikClient.getInstance().getManagers().getModules().getAntiBot().Е2.contains(player);
   }

   @Override
   public void onDisable() {
      this.reset();
      this.lastWorld = null;
      this.lastPlayer = null;
   }

   private void onPlayerSync(PlayerSyncEvent event) {
      this.validatedSyncTick = -1;
      if (!this.shouldPausePlacement()
         && this.placementPosition != null
         && !event.isCancelled()
         && this.rotationCoordinator.isActiveOwner(this)
         && this.canPlaceTrapBlock(this.placementPosition)) {
         this.placementHit = BlockInteractionResolver.findDefaultPlacement(
            this.placementPosition, event.getPosition().add(0.0, (double)MC.player.getEyeHeight(), 0.0), 4.5, false
         );
         if (this.placementHit != null && this.rotationCoordinator.applyToSync(this, this.placementHit.hitVec(), event)) {
            this.validatedSyncTick = MC.player.tickCount;
         }
      }
   }

   private int findObsidianSlot() {
      for (int slot = 0; slot < 9; slot++) {
         if (MC.player.getInventory().getItem(slot).is(Items.OBSIDIAN)) {
            return slot;
         }
      }

      return -1;
   }

   private void reset() {
      this.releasePlacement();
      this.pendingPlacements.clear();
      this.retryAfterTick.clear();
      this.placementAnimations.clear();
      this.target = null;
      this.lastTick = -1;
   }

   public boolean hasPlacementWork() {
      return this.getTarget() != null && (this.placementPosition != null || !this.pendingPlacements.isEmpty());
   }

   public Player getTarget() {
      return this.isEnabled() && this.isValidTarget(this.target) ? this.target : null;
   }
}
