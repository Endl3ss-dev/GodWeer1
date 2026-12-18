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
// Ported from LiquidBounce FaceTargetPositionFactory.kt (the remaining factories),
// Kotlin -> Java 1:1. LB ModuleDebug debugGeometry/debugParameter calls are omitted —
// glear has no debug infrastructure (plan section 4, no-op).
package sg.ec.blockfind;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import sg.ec.Rotation;
import sg.ec.blockfind.FaceTargetPositionFactory.PositionFactoryConfiguration;
import sg.ec.math.Line;
import sg.ec.math.geometry.AlignedFace;
import sg.ec.math.geometry.LineSegment;
import sg.ec.math.geometry.NormalizedPlane;

import java.util.ArrayList;
import java.util.List;

/**
 * Rotation-based {@link FaceTargetPositionFactory} implementations: nearest-rotation,
 * stabilized, yaw-offset families and edge point.
 */
public final class RotationTargetPositionFactories {

   private RotationTargetPositionFactories() {
   }

   /**
    * Always targets the point with the nearest rotation angle to the current rotation angle.
    */
   public static final class NearestRotationTargetPositionFactory extends FaceTargetPositionFactory {

      private final PositionFactoryConfiguration config;

      public NearestRotationTargetPositionFactory(PositionFactoryConfiguration config) {
         this.config = config;
      }

      @Override
      public Vec3 producePositionOnFace(AlignedFace face, BlockPos targetPos) {
         return this.aimAtNearestPointToRotationLine(targetPos, this.trimFace(face));
      }

      public Vec3 aimAtNearestPointToRotationLine(BlockPos targetPos, AlignedFace face) {
         if (Mth.equal(face.getArea(), 0.0)) {
            return face.getFrom();
         }

         Rotation currentRotation = TargetFinding.serverRotation();

         Line rotationLine = new Line(
            this.config.eyePos().subtract(targetPos.getX(), targetPos.getY(), targetPos.getZ()),
            currentRotation.directionVector()
         );

         // LB PositionFactoryDebug.debugGeometry("targetFace"/"targetPoint"/"daLine") —
         // ModuleDebug no-op (section 4).
         return face.nearestPointTo(rotationLine);
      }
   }

   /**
    * Nearest-rotation point, but constrained to the part of the face that lies close to the
    * optimal movement line (LB: "ask @superblaubeere27 for a picture").
    */
   public static final class StabilizedRotationTargetPositionFactory extends FaceTargetPositionFactory {

      private final PositionFactoryConfiguration config;
      private final Line optimalLine;

      public StabilizedRotationTargetPositionFactory(PositionFactoryConfiguration config, Line optimalLine) {
         this.config = config;
         this.optimalLine = optimalLine;
      }

      @Override
      public Vec3 producePositionOnFace(AlignedFace face, BlockPos targetPos) {
         AlignedFace trimmedFace = this.trimFace(face).offset(targetPos);

         AlignedFace targetFace = getTargetFace(MC().player, trimmedFace);
         if (targetFace == null) {
            targetFace = trimmedFace;
         }

         return new NearestRotationTargetPositionFactory(this.config)
            .aimAtNearestPointToRotationLine(targetPos, targetFace.offset(targetPos.multiply(-1)));
      }

      private AlignedFace getTargetFace(LocalPlayer player, AlignedFace trimmedFace) {
         if (this.optimalLine == null) {
            return null;
         }

         Vec3 nearestPointToOptimalLine = this.optimalLine.getNearestPointTo(player.position());
         Vec3 directionToOptimalLine = player.position().subtract(nearestPointToOptimalLine).normalize();

         Line optimalLineFromPlayer = new Line(this.config.eyePos(), this.optimalLine.getDirection());
         Vec3 collisionWithFacePlane = trimmedFace.toPlane().intersection(optimalLineFromPlayer);

         if (collisionWithFacePlane == null) {
            return null;
         }

         Vec3 b = player.position().add(directionToOptimalLine.scale(2.0));

         AABB cropBox = new AABB(
            collisionWithFacePlane.x,
            player.position().y - 2.0,
            collisionWithFacePlane.z,
            b.x,
            player.position().y + 1.0,
            b.z
         );

         AlignedFace clampedFace = trimmedFace.clamp(cropBox);

         // Not much left of the area? Then don't try to sample a point on the face
         if (clampedFace.getArea() < 0.0001) {
            return null;
         }

         return clampedFace;
      }
   }

   /**
    * Shared base of the yaw-offset factories: aims at the nearest point whose yaw deviates at
    * most {@code yawTolerance} from the yaw offset, falling back to the rotation line.
    */
   public abstract static class BaseYawTargetPositionFactory extends FaceTargetPositionFactory {

      protected final PositionFactoryConfiguration config;
      private final float yawTolerance;

      protected BaseYawTargetPositionFactory(PositionFactoryConfiguration config) {
         this(config, 5.0F);
      }

      protected BaseYawTargetPositionFactory(PositionFactoryConfiguration config, float yawTolerance) {
         this.config = config;
         this.yawTolerance = yawTolerance;
      }

      @Override
      public Vec3 producePositionOnFace(AlignedFace face, BlockPos targetPos) {
         AlignedFace trimmedFace = this.trimFace(face);

         // If the player is not moving, we can just aim at the nearest point
         if (!anyHorizontal()) {
            return this.aimAtNearestPointToRotationLine(targetPos, trimmedFace);
         }

         Vec3 yawPoint = this.aimAtNearestPointToYaw(targetPos, trimmedFace);
         return yawPoint != null ? yawPoint : this.aimAtNearestPointToRotationLine(targetPos, trimmedFace);
      }

      protected Vec3 aimAtNearestPointToRotationLine(BlockPos targetPos, AlignedFace face) {
         return new NearestRotationTargetPositionFactory(this.config)
            .aimAtNearestPointToRotationLine(targetPos, face);
      }

      protected Vec3 aimAtNearestPointToYaw(BlockPos targetPos, AlignedFace face) {
         if (Mth.equal(face.getArea(), 0.0)) {
            return face.getFrom();
         }

         float yaw = Mth.wrapDegrees(MC().player.getYRot());
         float angle = this.getAngle();
         float highTargetYaw = Mth.wrapDegrees(yaw + angle);
         float lowTargetYaw = Mth.wrapDegrees(yaw - angle);

         Vec3 relativeEye = this.config.eyePos().subtract(targetPos.getX(), targetPos.getY(), targetPos.getZ());

         NormalizedPlane highPlane = NormalizedPlane.fromParams(
            relativeEye,
            Vec3.Z_AXIS.yRot((float) Math.toRadians(highTargetYaw)),
            Vec3.Y_AXIS
         );

         NormalizedPlane lowPlane = NormalizedPlane.fromParams(
            relativeEye,
            Vec3.Z_AXIS.yRot((float) Math.toRadians(lowTargetYaw)),
            Vec3.Y_AXIS
         );

         Line highIntersectLine = face.toPlane().intersection(highPlane);
         Line lowIntersectLine = face.toPlane().intersection(lowPlane);

         LineSegment highLineSegment = coerceQuietly(face, highIntersectLine);
         LineSegment lowLineSegment = coerceQuietly(face, lowIntersectLine);

         if (highLineSegment == null && lowLineSegment == null) {
            return null;
         }

         Vec3 highClosestPoint = highLineSegment != null
            ? this.findClosestPointToYaw(highLineSegment, highTargetYaw) : null;
         Vec3 lowClosestPoint = lowLineSegment != null
            ? this.findClosestPointToYaw(lowLineSegment, lowTargetYaw) : null;

         float highTolerance = highClosestPoint != null
            ? this.calculateYawDifference(highClosestPoint, highTargetYaw) : Float.MAX_VALUE;
         float lowTolerance = lowClosestPoint != null
            ? this.calculateYawDifference(lowClosestPoint, lowTargetYaw) : Float.MAX_VALUE;

         if (highTolerance <= this.yawTolerance && lowTolerance <= this.yawTolerance) {
            return highTolerance < lowTolerance ? highClosestPoint : lowClosestPoint;
         }

         if (highTolerance <= this.yawTolerance) {
            return highClosestPoint;
         }

         if (lowTolerance <= this.yawTolerance) {
            return lowClosestPoint;
         }

         return null;
      }

      /**
       * LB wraps {@code face.coerceInFace(line)} in {@code runCatching} — degenerate segments
       * throw from the {@link LineSegment} constructor.
       */
      private static LineSegment coerceQuietly(AlignedFace face, Line line) {
         if (line == null) {
            return null;
         }

         try {
            return face.coerceInFace(line);
         } catch (RuntimeException ignored) {
            return null;
         }
      }

      private Vec3 findClosestPointToYaw(LineSegment lineSegment, float targetYaw) {
         Vec3 start = lineSegment.getStart();
         Vec3 end = lineSegment.getEnd();
         Vec3 segmentDelta = end.subtract(start);

         float startYaw = this.calculateYaw(start);
         float endYaw = this.calculateYaw(end);
         float yawDiff = Mth.wrapDegrees(endYaw - startYaw);
         float targetYawDiff = Mth.wrapDegrees(targetYaw - startYaw);
         float t = yawDiff != 0.0F ? targetYawDiff / yawDiff : 0.0F;

         return start.add(segmentDelta.scale(Math.max(0.0, Math.min(1.0, t))));
      }

      private float calculateYaw(Vec3 point) {
         return yawOf(point.subtract(this.config.eyePos()));
      }

      private float calculateYawDifference(Vec3 point, float targetYaw) {
         return Math.abs(Mth.wrapDegrees(this.calculateYaw(point) - targetYaw));
      }

      protected abstract float getAngle();
   }

   public static final class ReverseYawTargetPositionFactory extends BaseYawTargetPositionFactory {

      public ReverseYawTargetPositionFactory(PositionFactoryConfiguration config) {
         super(config);
      }

      @Override
      protected float getAngle() {
         return 180.0F;
      }
   }

   public static final class DiagonalYawTargetPositionFactory extends BaseYawTargetPositionFactory {

      public DiagonalYawTargetPositionFactory(PositionFactoryConfiguration config) {
         super(config);
      }

      @Override
      protected float getAngle() {
         return 75.0F;
      }
   }

   public static final class AngleYawTargetPositionFactory extends BaseYawTargetPositionFactory {

      public AngleYawTargetPositionFactory(PositionFactoryConfiguration config) {
         super(config);
      }

      @Override
      protected float getAngle() {
         return 45.0F;
      }
   }

   /**
    * Aims at the face vertex farthest from the player position (when moving), otherwise at the
    * nearest rotation point.
    */
   public static final class EdgePointTargetPositionFactory extends FaceTargetPositionFactory {

      private final PositionFactoryConfiguration config;

      public EdgePointTargetPositionFactory(PositionFactoryConfiguration config) {
         this.config = config;
      }

      @Override
      public Vec3 producePositionOnFace(AlignedFace face, BlockPos targetPos) {
         AlignedFace trimmedFace = this.trimFace(face);

         // If the player is not moving, we can just aim at the nearest point
         if (!anyHorizontal()) {
            return this.aimAtNearestPointToRotationLine(targetPos, trimmedFace);
         }

         Vec3 furthestPoint = this.aimAtFurthestPointToPlayerPosition(targetPos, trimmedFace);
         return furthestPoint != null ? furthestPoint
            : this.aimAtNearestPointToRotationLine(targetPos, trimmedFace);
      }

      private Vec3 aimAtNearestPointToRotationLine(BlockPos targetPos, AlignedFace face) {
         return new NearestRotationTargetPositionFactory(this.config)
            .aimAtNearestPointToRotationLine(targetPos, face);
      }

      private Vec3 aimAtFurthestPointToPlayerPosition(BlockPos targetPos, AlignedFace face) {
         AABB box = new AABB(face.getFrom(), face.getTo());
         Vec3 playerPositionRelativeToTarget = MC().player.position()
            .subtract(targetPos.getX(), targetPos.getY(), targetPos.getZ());

         Vec3 edge = null;
         double bestDistance = Double.NEGATIVE_INFINITY;

         for (Vec3 vertex : vertices(box)) {
            double distance = vertex.distanceToSqr(playerPositionRelativeToTarget);

            if (edge == null || distance > bestDistance) {
               bestDistance = distance;
               edge = vertex;
            }
         }

         // LB PositionFactoryDebug.debugGeometry("Face"/"Edge") — ModuleDebug no-op (section 4).
         return edge;
      }
   }

   private static Minecraft MC() {
      return Minecraft.getInstance();
   }

   /**
    * LB {@code Vec3.yaw} extension: {@code atan2(-x, z)} in degrees.
    */
   private static float yawOf(Vec3 vec) {
      return (float) Math.toDegrees(Math.atan2(-vec.x, vec.z));
   }

   /**
    * LB {@code Input.anyHorizontal} extension.
    */
   private static boolean anyHorizontal() {
      Input keys = MC().player.input.keyPresses;
      return keys.forward() || keys.backward() || keys.left() || keys.right();
   }

   /**
    * LB {@code AABB.vertices} extension.
    */
   private static List<Vec3> vertices(AABB box) {
      List<Vec3> vertices = new ArrayList<>(8);
      vertices.add(new Vec3(box.minX, box.minY, box.minZ));
      vertices.add(new Vec3(box.minX, box.minY, box.maxZ));
      vertices.add(new Vec3(box.minX, box.maxY, box.minZ));
      vertices.add(new Vec3(box.minX, box.maxY, box.maxZ));
      vertices.add(new Vec3(box.maxX, box.minY, box.minZ));
      vertices.add(new Vec3(box.maxX, box.minY, box.maxZ));
      vertices.add(new Vec3(box.maxX, box.maxY, box.minZ));
      vertices.add(new Vec3(box.maxX, box.maxY, box.maxZ));
      return vertices;
   }
}
