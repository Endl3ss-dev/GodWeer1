/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015 - 2026 CCBlueX
 *
 * LiquidBounce is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * LiquidBounce is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with LiquidBounce. If not, see <https://www.gnu.org/licenses/>.
 */
// Adapted from LiquidBounce EntityExtensions.kt + MovementUtils.kt +
// MinecraftVectorExtensions.kt, ported Kotlin -> Java 1:1 for the Scaffold port.
// Sources: net.ccbluex.liquidbounce.utils.entity / utils.movement / utils.math.
package sg.ec.movement;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SupportType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import sg.ec.DimasikClient;
import sg.ec.DirectionalInput;
import sg.ec.PlayerSafeWalkEvent;
import sg.ec.Rotation;
import sg.ec.SimulatedPlayer;

/**
 * Movement/edge math used by Scaffold, ported 1:1 from LiquidBounce utility extensions.
 *
 * <p>All methods are static and allocation-light: they are called from tick/input handlers
 * (hot path). No lambdas/streams inside per-tick loops.</p>
 */
public final class ScaffoldMovementMath {

   private static final double EDGE_VELOCITY_THRESHOLD_SQR = 0.003 * 0.003;
   private static final float DEFAULT_EDGE_DISTANCE = 0.1F;
   private static final float DEFAULT_DROP_DOWN = 0.5F;
   private static final double EDGE_BOX_EXPAND = 0.3;
   private static final double EDGE_BOX_EPSILON = 1.0E-7;
   private static final double EDGE_BOX_DROP_MARGIN = 0.05;
   private static final double EDGE_BOX_VERTICAL_PADDING = 1.0;
   private static final double EDGE_LINE_STRETCH = 1000.0;
   private static final double EDGE_LINE_MIN_LENGTH_SQR = 1.0E-12;
   private static final int DEFAULT_DEAD_ANGLE = 20;

   /** Consecutive ticks spent in the air (LB MixinLocalPlayer.hookGroundAirTimeCounters). */
   private static int airTicks;

   private ScaffoldMovementMath() {
   }

   // ---------------------------------------------------------------------
   // Input direction math
   // ---------------------------------------------------------------------

   /**
    * LB {@code getMovementDirectionOfInput(facingYaw, input)}: yaw of the movement direction
    * the given input produces relative to {@code facingYaw}.
    */
   public static float getMovementDirectionOfInput(float facingYaw, DirectionalInput input) {
      float actualYaw = facingYaw;
      float forwardMultiplier;

      if (input.backwards() && !input.forwards()) {
         actualYaw += 180.0F;
         forwardMultiplier = -0.5F;
      } else if (input.forwards() && !input.backwards()) {
         forwardMultiplier = 0.5F;
      } else {
         forwardMultiplier = 1.0F;
      }

      if (input.left() && !input.right()) {
         actualYaw -= 90.0F * forwardMultiplier;
      }
      if (input.right() && !input.left()) {
         actualYaw += 90.0F * forwardMultiplier;
      }

      return actualYaw;
   }

   /**
    * LB {@code LocalPlayer.getMovementDirectionOfInput(input)} (uses the player's yaw).
    */
   public static float getMovementDirectionOfInput(LocalPlayer player, DirectionalInput input) {
      return getMovementDirectionOfInput(player.getYRot(), input);
   }

   /**
    * LB {@code getDegreesRelativeToView(positionRelativeToPlayer, yaw)}: yaw difference between
    * the relative position and the view.
    */
   public static float getDegreesRelativeToView(Vec3 positionRelativeToPlayer, float yaw) {
      float optimalYaw = vecYaw(positionRelativeToPlayer);
      float currentYaw = Mth.wrapDegrees(yaw);

      return Mth.wrapDegrees(optimalYaw - currentYaw);
   }

   /**
    * Default-yaw overload: LB uses {@code RotationManager.currentRotation?.yaw ?: player.yRot}.
    */
   public static float getDegreesRelativeToView(Vec3 positionRelativeToPlayer) {
      Minecraft mc = Minecraft.getInstance();
      float yaw = mc.player == null ? 0.0F : mc.player.getYRot();

      sg.ec.RotationStrategyRegistry registry = DimasikClient.getInstance().getManagers().getRotationStrategies();
      if (registry != null && registry.getSelectedStrategy() != null) {
         yaw = DimasikClient.getInstance().getServices().getSelectedRotationService().getAppliedRotation().x;
      }

      return getDegreesRelativeToView(positionRelativeToPlayer, yaw);
   }

   /**
    * LB {@code getDirectionalInputForDegrees}: turns the input towards a yaw offset
    * ({@code dgs} degrees relative to view), keeping already-pressed axes.
    */
   public static DirectionalInput getDirectionalInputForDegrees(DirectionalInput directionalInput, float dgs, float deadAngle) {
      boolean forwards = directionalInput.forwards();
      boolean backwards = directionalInput.backwards();
      boolean left = directionalInput.left();
      boolean right = directionalInput.right();

      if (dgs > -90.0F + deadAngle && dgs < 90.0F - deadAngle) {
         forwards = true;
      } else if (dgs < -90.0F - deadAngle || dgs > 90.0F + deadAngle) {
         backwards = true;
      }

      if (dgs > 0.0F + deadAngle && dgs < 180.0F - deadAngle) {
         right = true;
      } else if (dgs > -180.0F + deadAngle && dgs < 0.0F - deadAngle) {
         left = true;
      }

      return new DirectionalInput(forwards, backwards, left, right);
   }

   public static DirectionalInput getDirectionalInputForDegrees(DirectionalInput directionalInput, float dgs) {
      return getDirectionalInputForDegrees(directionalInput, dgs, DEFAULT_DEAD_ANGLE);
   }

   /**
    * LB {@code LocalPlayer.moving}: whether any movement input is active.
    *
    * <p>LB reads {@code input.moveVector != Vec2.ZERO}; in 26.2 {@code ClientInput.moveVector} is
    * not publicly accessible, but {@code KeyboardInputMixin} derives it from the same key impulses
    * that {@code keyPresses} carries, and the two are zero in exactly the same cases
    * (W+S and L+R cancel out in both). Derived from {@code keyPresses} instead.</p>
   */
   public static boolean moving(LocalPlayer player) {
      if (player == null || player.input == null || player.input.keyPresses == null) {
         return false;
      }

      return new DirectionalInput(player.input).isMoving();
   }

   // ---------------------------------------------------------------------
   // Strafe / speed
   // ---------------------------------------------------------------------

   /**
    * LB {@code Entity.horizontalSpeed}: horizontal length of the current velocity.
    */
   public static double horizontalSpeed(Entity entity) {
      return entity.getDeltaMovement().horizontalDistance();
   }

   /**
    * LB {@code Vec3.withStrafe(speed, strength, input, yaw)}: replaces the horizontal velocity
    * with a strafe of {@code speed} along {@code yaw}, blending with the previous velocity
    * by {@code strength}.
    */
   public static Vec3 withStrafe(Vec3 velocity, double speed, double strength, DirectionalInput input, float yaw) {
      if (input != null && !input.isMoving()) {
         return new Vec3(0.0, velocity.y, 0.0);
      }

      double oneMinusStrength = 1.0 - strength;
      double prevX = velocity.x * oneMinusStrength;
      double prevZ = velocity.z * oneMinusStrength;
      double usedSpeed = speed * strength;

      double angle = Math.toRadians(yaw);
      double newX = prevX - Math.sin(angle) * usedSpeed;
      double newZ = prevZ + Math.cos(angle) * usedSpeed;

      return new Vec3(newX, velocity.y, newZ);
   }

   /**
    * Default-arguments overload of LB {@code withStrafe}:
    * {@code speed = horizontalDistance(), strength = 1.0,
    * input = DirectionalInput(player.input), yaw = player.getMovementDirectionOfInput(input)}.
    */
   public static Vec3 withStrafe(LocalPlayer player, Vec3 velocity, double speed) {
      DirectionalInput input = new DirectionalInput(player.input);
      float yaw = getMovementDirectionOfInput(player, input);

      return withStrafe(velocity, speed, 1.0, input, yaw);
   }

   // ---------------------------------------------------------------------
   // Air tick counter (LB LocalPlayerAddition.liquid_bounce$getAirTicks)
   // ---------------------------------------------------------------------

   /**
    * Updates the air-tick counter. LB does this inside {@code LocalPlayer.tick()} via mixin;
    * Scaffold calls it from its {@code PlayerTickEvent} handler (same entity-tick phase).
    * Counter resets to 0 while on ground, otherwise increments.
    */
   public static void updateAirTicks(LocalPlayer player) {
      if (player == null) {
         airTicks = 0;
         return;
      }

      if (player.onGround()) {
         airTicks = 0;
      } else {
         airTicks++;
      }
   }

   public static int getAirTicks() {
      return airTicks;
   }

   public static void resetAirTicks() {
      airTicks = 0;
   }

   /**
    * LB {@code BlockPos.canStandOn()}: {@code state.isFaceSturdy(world, pos, UP,
    * SupportType.CENTER)} (null state — e.g. no level — is {@code false}, as in LB).
    * Added for scaffold features F6/F10 [!].
    */
   public static boolean canStandOn(BlockPos pos) {
      Minecraft mc = Minecraft.getInstance();

      if (mc.level == null) {
         return false;
      }

      BlockState state = mc.level.getBlockState(pos);
      return state.isFaceSturdy(mc.level, pos, Direction.UP, SupportType.CENTER);
   }

   /**
    * LB {@code ModuleScaffold.isBlockBelow}: collision box below the player — the
    * bounding box expanded by 0.5 horizontally and moved down by 1.05; true when any
    * collision shape is present ({@code !allEmpty()} in LB). Stateless, so it lives
    * here instead of a forward-ref through ScaffoldModule. Added for tower H3-H6 [!].
    */
   public static boolean isBlockBelow() {
      Minecraft mc = Minecraft.getInstance();

      if (mc.level == null || mc.player == null) {
         return false;
      }

      final AABB box = mc.player.getBoundingBox().inflate(0.5, 0.0, 0.5).move(0.0, -1.05, 0.0);

      for (VoxelShape shape : mc.level.getBlockCollisions(mc.player, box)) {
         if (!shape.isEmpty()) {
            return true;
         }
      }

      return false;
   }

   // ---------------------------------------------------------------------
   // Edge checks
   // ---------------------------------------------------------------------

   /**
    * LB {@code Player.wouldBeCloseToFallOff(position)}: whether the player's hitbox at
    * {@code position} collides with nothing (i.e. the position is already off the ledge).
    */
   public static boolean wouldBeCloseToFallOff(Entity player, Vec3 position) {
      if (player.level() == null) {
         return false;
      }

      AABB hitbox = player.getDimensions(player.getPose())
         .makeBoundingBox(position)
         .inflate(-0.05, 0.0, -0.05)
         .move(0.0, player.fallDistance - player.maxUpStep(), 0.0);

      return player.level().noCollision(player, hitbox);
   }

   /**
    * LB {@code LocalPlayer.isCloseToEdge(directionalInput, distance, pos)}: simulates one tick
    * of movement with the given input (jump/sneak forced off, as in LB) and checks whether the
    * player would step off the support within {@code distance} blocks.
    */
   public static boolean isCloseToEdge(LocalPlayer player, DirectionalInput directionalInput, double distance, Vec3 pos) {
      if (player == null || player.level() == null) {
         return false;
      }

      // LB SimulatedPlayerInput.fromClientPlayer(directionalInput) with jump/sneak set to false:
      // jump = false, sneak = false, sprinting = player.isSprinting (LB defaults).
      Input rawInput = new Input(
         directionalInput.forwards(),
         directionalInput.backwards(),
         directionalInput.left(),
         directionalInput.right(),
         false,
         false,
         player.isSprinting()
      );

      SimulatedPlayer.InputState inputState = SimulatedPlayer.InputState.fromClientPlayer(rawInput);

      // LB fromClientPlayer() also posts PlayerSafeWalkEvent and copies it into forceSafeWalk.
      PlayerSafeWalkEvent safeWalkEvent = new PlayerSafeWalkEvent();
      DimasikClient.getInstance().getEventBus().post(safeWalkEvent);
      inputState.Пш = safeWalkEvent.isSafeWalk();

      // SimulatedPlayer mapping: В(InputState)=fromClientPlayer, яФ()=tick,
      // п=position, 诶=deltaMovement (existing obfuscated names, see SimulatedPlayer.java).
      SimulatedPlayer simulatedPlayer = SimulatedPlayer.В(inputState);
      simulatedPlayer.п = pos;
      simulatedPlayer.яФ();

      Vec3 nextVelocity = simulatedPlayer.诶;

      Vec3 direction;
      if (nextVelocity.horizontalDistanceSqr() > EDGE_VELOCITY_THRESHOLD_SQR) {
         direction = new Vec3(nextVelocity.x, 0.0, nextVelocity.z).normalize();
      } else {
         float movementYaw = getMovementDirectionOfInput(player, directionalInput);
         direction = Vec3.directionFromRotation(0.0F, movementYaw);
      }

      Vec3 from = pos.add(0.0, -0.1, 0.0);
      Vec3 to = fma(from, distance, direction);

      if (findEdgeCollision(from, to) != null) {
         return true;
      }

      Vec3 playerPosInTwoTicks = simulatedPlayer.п.add(new Vec3(nextVelocity.x, 0.0, nextVelocity.z));

      return wouldBeCloseToFallOff(player, pos) || wouldBeCloseToFallOff(player, playerPosInTwoTicks);
   }

   public static boolean isCloseToEdge(LocalPlayer player, DirectionalInput directionalInput, double distance) {
      return isCloseToEdge(player, directionalInput, distance, player.position());
   }

   public static boolean isCloseToEdge(LocalPlayer player, DirectionalInput directionalInput) {
      return isCloseToEdge(player, directionalInput, DEFAULT_EDGE_DISTANCE, player.position());
   }

   public static boolean isCloseToEdge(LocalPlayer player) {
      return isCloseToEdge(player, new DirectionalInput(player.input), DEFAULT_EDGE_DISTANCE, player.position());
   }

   /**
    * LB {@code findEdgeCollision(from, to, allowedDropDown = 0.5)}: walks along the segment from
    * {@code from} to {@code to} through the collision boxes of the player's hitbox corridor and
    * returns the point where the support ends (the player would fall off), or {@code null} when
    * the whole segment stays supported.
    *
    * <p>Returned point is where the edge is; {@code null} = no edge crossed.</p>
    */
   public static Vec3 findEdgeCollision(Vec3 from, Vec3 to, float allowedDropDown) {
      Minecraft mc = Minecraft.getInstance();
      if (mc.level == null) {
         return null;
      }

      Vec3 lineVec = to.subtract(from);
      if (lineVec.lengthSqr() <= EDGE_LINE_MIN_LENGTH_SQR) {
         return null;
      }

      List<AABB> boundingBoxes = collectCollisionBoundingBoxes(from, to, allowedDropDown);

      Vec3 currentFrom = from;
      Vec3 extendedFrom = fma(from, -EDGE_LINE_STRETCH, lineVec);
      Vec3 extendedTo = fma(to, EDGE_LINE_STRETCH, lineVec);

      while (true) {
         Set<AABB> boxesContainingFrom = new HashSet<>();
         for (int i = 0; i < boundingBoxes.size(); i++) {
            AABB box = boundingBoxes.get(i);
            if (box.contains(currentFrom)) {
               boxesContainingFrom.add(box);
            }
         }

         // No box contains the current point -> the support ended here: we fall off.
         if (boxesContainingFrom.isEmpty()) {
            return currentFrom;
         }

         // A box contains both current point and the target -> no edge on this segment.
         boolean anyContainsTo = false;
         for (AABB box : boxesContainingFrom) {
            if (box.contains(to)) {
               anyContainsTo = true;
               break;
            }
         }
         if (anyContainsTo) {
            return null;
         }

         // Clip the segment against every containing box and continue from the clip point
         // closest to the target (LB mapToArray { clip }.minBy { distanceToSqr(to) }).
         Vec3 bestPoint = null;
         double bestDistance = Double.POSITIVE_INFINITY;
         for (AABB box : boxesContainingFrom) {
            Optional<Vec3> clipResult = box.clip(extendedTo, extendedFrom);
            if (clipResult.isEmpty()) {
               // LB requireNotNull: this ray-cast should never fail.
               throw new IllegalStateException(
                  "Raycast failed. This should be impossible. AABB=" + box + " from=" + from + " to=" + to);
            }

            Vec3 clipPoint = clipResult.get();
            double distanceToTarget = clipPoint.distanceToSqr(to);
            if (distanceToTarget < bestDistance) {
               bestDistance = distanceToTarget;
               bestPoint = clipPoint;
            }
         }

         currentFrom = bestPoint;
         boundingBoxes.removeAll(boxesContainingFrom);
      }
   }

   public static Vec3 findEdgeCollision(Vec3 from, Vec3 to) {
      return findEdgeCollision(from, to, DEFAULT_DROP_DOWN);
   }

   /**
    * LB {@code collectCollisionBoundingBoxes}: gathers the (padded) collision boxes of all blocks
    * in the corridor swept by the player's hitbox between {@code from} and {@code to}.
    */
   private static List<AABB> collectCollisionBoundingBoxes(Vec3 from, Vec3 to, float allowedDropDown) {
      List<AABB> foundBoxes = new ArrayList<>();

      Minecraft mc = Minecraft.getInstance();
      LocalPlayer player = mc.player;
      Level world = mc.level;
      if (player == null || world == null) {
         return foundBoxes;
      }

      AABB fromBox = player.getDimensions(Pose.STANDING).makeBoundingBox(from);
      AABB toBox = player.getDimensions(Pose.STANDING).makeBoundingBox(to);
      AABB unionBox = fromBox.minmax(toBox);

      BlockPos fromBlockPos = BlockPos.containing(
         unionBox.minX - EDGE_BOX_EXPAND - EDGE_BOX_EPSILON,
         unionBox.minY - allowedDropDown - EDGE_BOX_EPSILON,
         unionBox.minZ - EDGE_BOX_EXPAND - EDGE_BOX_EPSILON
      );
      BlockPos toBlockPos = BlockPos.containing(
         unionBox.maxX + EDGE_BOX_EXPAND + EDGE_BOX_EPSILON,
         unionBox.minY + EDGE_BOX_EPSILON,
         unionBox.maxZ + EDGE_BOX_EXPAND + EDGE_BOX_EPSILON
      );

      Vec3 lineVec = to.subtract(from);
      Vec3 extendedFrom = fma(from, -EDGE_LINE_STRETCH, lineVec);
      Vec3 extendedTo = fma(to, EDGE_LINE_STRETCH, lineVec);

      for (BlockPos pos : BlockPos.betweenClosed(fromBlockPos, toBlockPos)) {
         BlockState state = world.getBlockState(pos);
         VoxelShape collisionShape = state.getCollisionShape(world, pos);

         if (collisionShape.isEmpty()) {
            continue;
         }

         // LB collisionShape.forAllBoxes { ... } — fixed-size loop, no lambdas on hot path.
         collisionShape.forAllBoxes((minX, minY, minZ, maxX, maxY, maxZ) -> {
            AABB adjustedBox = new AABB(
               minX - EDGE_BOX_EXPAND,
               minY - EDGE_BOX_VERTICAL_PADDING,
               minZ - EDGE_BOX_EXPAND,
               maxX + EDGE_BOX_EXPAND,
               maxY + allowedDropDown + EDGE_BOX_DROP_MARGIN,
               maxZ + EDGE_BOX_EXPAND
            ).move(pos);

            if (adjustedBox.clip(extendedFrom, extendedTo).isEmpty()) {
               return;
            }

            foundBoxes.add(adjustedBox);
         });
      }

      return foundBoxes;
   }

   // ---------------------------------------------------------------------
   // Vector/block helpers (LB MinecraftVectorExtensions)
   // ---------------------------------------------------------------------

   /**
    * LB {@code Vec3.yaw}: yaw of the vector direction
    * ({@code atan2(-x, z)} in degrees, same as {@code Vec3.rotation}).
    */
   public static float vecYaw(Vec3 vec) {
      return (float) Math.toDegrees(Math.atan2(-vec.x, vec.z));
   }

   /**
    * LB {@code Vec3.fma(scale, other)} = {@code this + scale * other}
    * (NOT {@code Vec3.fma} from vanilla, which has the operands in a different order).
    */
   public static Vec3 fma(Vec3 base, double scale, Vec3 other) {
      return new Vec3(
         Math.fma(scale, other.x, base.x),
         Math.fma(scale, other.y, base.y),
         Math.fma(scale, other.z, base.z)
      );
   }

   /**
    * LB {@code Vec3.withLength(newLength)}: same direction, new length
    * (zero vector stays zero).
    */
   public static Vec3 withLength(Vec3 vec, double newLength) {
      double lengthSq = vec.lengthSqr();
      if (Mth.equal(lengthSq, 0.0)) {
         return Vec3.ZERO;
      }

      return vec.scale(newLength / Math.sqrt(lengthSq));
   }

   /**
    * LB {@code Iterable<Vec3>.average()}: component-wise mean.
    */
   public static Vec3 average(Iterable<Vec3> vectors) {
      double x = 0.0;
      double y = 0.0;
      double z = 0.0;
      int count = 0;

      for (Vec3 vec : vectors) {
         x += vec.x;
         y += vec.y;
         z += vec.z;
         count++;
      }

      if (count == 0) {
         return Vec3.ZERO;
      }

      return new Vec3(x / count, y / count, z / count);
   }

   /**
    * LB {@code Vec3.horizontalDistanceToSqr(x, z)}.
    */
   public static double horizontalDistanceToSqr(Vec3 vec, double x, double z) {
      double dx = vec.x - x;
      double dz = vec.z - z;
      return dx * dx + dz * dz;
   }

   /**
    * LB {@code Vec3.toBlockPos(xOffset, yOffset, zOffset)}.
    */
   public static BlockPos toBlockPos(Vec3 vec, double xOffset, double yOffset, double zOffset) {
      return BlockPos.containing(vec.x + xOffset, vec.y + yOffset, vec.z + zOffset);
   }

   public static BlockPos toBlockPos(Vec3 vec) {
      return BlockPos.containing(vec.x, vec.y, vec.z);
   }

   /**
    * LB {@code Vec3i.center} = {@code Vec3.atCenterOf(pos)}.
    */
   public static Vec3 center(BlockPos pos) {
      return new Vec3(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
   }

   /**
    * LB {@code Vec3i.bottomCenter} = {@code Vec3.atBottomCenterOf(pos)}.
    */
   public static Vec3 bottomCenter(BlockPos pos) {
      return new Vec3(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
   }

   /**
    * LB {@code Vec3i.topCenter} = {@code Vec3.upFromBottomCenterOf(pos, 1.0)}.
    */
   public static Vec3 topCenter(BlockPos pos) {
      return new Vec3(pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5);
   }

   // ---------------------------------------------------------------------
   // Ray tracing (LB utils/raytracing/Raytracing.kt)
   // ---------------------------------------------------------------------

   /**
    * LB {@code traceFromPlayer(rotation, range, block, fluid, tickDelta)} with default arguments:
    * OUTLINE blocks, no fluids, range = max(blockInteractionRange, entityInteractionRange),
    * start = eye position at tickDelta 1.0.
    *
    * <p>Returns {@code null} when there is no player or level (LB would throw; glear requires
    * null-guards on hot paths).</p>
    */
   public static BlockHitResult traceFromPlayer(Rotation rotation) {
      Minecraft mc = Minecraft.getInstance();
      LocalPlayer player = mc.player;
      if (player == null || mc.level == null) {
         return null;
      }

      double range = Math.max(player.blockInteractionRange(), player.entityInteractionRange());
      Entity cameraEntity = mc.getCameraEntity() != null ? mc.getCameraEntity() : player;

      return traceFromPoint(
         player.getEyePosition(1.0F),
         rotation.directionVector(),
         range,
         ClipContext.Block.OUTLINE,
         ClipContext.Fluid.NONE,
         cameraEntity
      );
   }

   /**
    * LB {@code traceFromPoint(range, block, fluid, start, direction, entity)}:
    * world clip along {@code direction} from {@code start} for {@code range} blocks.
    */
   public static BlockHitResult traceFromPoint(Vec3 start, Vec3 direction, double range,
                                               ClipContext.Block block, ClipContext.Fluid fluid, Entity entity) {
      Minecraft mc = Minecraft.getInstance();
      if (mc.level == null) {
         return null;
      }

      Vec3 end = start.add(direction.x * range, direction.y * range, direction.z * range);

      return mc.level.clip(new ClipContext(start, end, block, fluid, entity));
   }

   /**
    * LB {@code Iterable<VoxelShape>.allEmpty()} (used by Scaffold's {@code isBlockBelow}):
    * whether the collision query returned only empty shapes.
    */
   public static boolean allEmpty(Iterable<VoxelShape> shapes) {
      for (VoxelShape shape : shapes) {
         if (!shape.isEmpty()) {
            return false;
         }
      }

      return true;
   }
}
