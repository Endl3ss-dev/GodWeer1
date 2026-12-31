package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public final class TargetBlockRaycaster implements MinecraftAccess {
   private boolean hasSelectedTarget;
   private BlockPos selectedTarget;
   private static final double MIN_DIRECTION_LENGTH_SQUARED = 1.0E-8;
   private static final double AXIS_DIRECTION_EPSILON = 1.0E-8;
   private static final double FALLBACK_ADVANCE = 1.0E-4;
   private static final double EXIT_ADVANCE = 1.0E-4;
   private static final float YAW_TO_RADIANS = (float) (Math.PI / 180.0);
   private static final float YAW_OFFSET_RADIANS = (float) Math.PI;
   private static final float PITCH_TO_RADIANS = (float) (Math.PI / 180.0);

   private BlockHitResult traceDirection(BlockPos target, double range, Vec3 direction) {
      Vec3 eye = MC.player.getEyePosition();
      Vec3 end = eye.add(direction.scale(range));
      Vec3 start = eye;
      double rangeSquared = range * range;

      for (int steps = 0; steps < 64; steps++) {
         BlockHitResult hit = MC.level.clip(new ClipContext(start, end, Block.OUTLINE, Fluid.NONE, MC.player));
         if (hit.getType() == Type.MISS) {
            return null;
         }

         if (target.equals(hit.getBlockPos())) {
            return hit;
         }

         Vec3 nextStart = this.advancePastBlock(hit.getLocation(), direction, hit.getBlockPos());
         if (nextStart == null || eye.distanceToSqr(nextStart) >= rangeSquared) {
            return null;
         }

         start = nextStart;
      }

      return null;
   }

   public BlockHitResult traceToCenter(BlockPos target, double range) {
      return this.traceToward(target, target == null ? null : Vec3.atCenterOf(target), range);
   }

   private Vec3 directionFromRotation(float yaw, float pitch) {
      float yawRadians = -yaw * (float) (Math.PI / 180.0) - (float) Math.PI;
      float pitchRadians = -pitch * (float) (Math.PI / 180.0);
      float yawCos = Mth.cos((double)yawRadians);
      float yawSin = Mth.sin((double)yawRadians);
      float negativePitchCos = -Mth.cos((double)pitchRadians);
      float pitchSin = Mth.sin((double)pitchRadians);
      return new Vec3((double)(yawSin * negativePitchCos), (double)pitchSin, (double)(yawCos * negativePitchCos));
   }

   public void clearTarget() {
      this.hasSelectedTarget = false;
      this.selectedTarget = null;
   }

   public BlockHitResult traceSelected(double range) {
      return this.hasSelectedTarget ? this.traceView(this.selectedTarget, range) : null;
   }

   public void setTarget(BlockPos target) {
      this.hasSelectedTarget = target != null;
      this.selectedTarget = target == null ? null : target.immutable();
   }

   public BlockHitResult traceToward(BlockPos target, Vec3 aimPoint, double range) {
      if (target != null && aimPoint != null && MC.player != null && MC.level != null && !(range <= 0.0)) {
         Vec3 eye = MC.player.getEyePosition();
         Vec3 direction = aimPoint.subtract(eye);
         return direction.lengthSqr() <= 1.0E-8 ? null : this.traceDirection(target, range, direction.normalize());
      } else {
         return null;
      }
   }

   public BlockHitResult traceView(BlockPos target, double range) {
      return target != null && MC.player != null && MC.level != null && !(range <= 0.0)
         ? this.traceDirection(target, range, this.directionFromRotation(MC.player.getYRot(), MC.player.getXRot()))
         : null;
   }

   private Vec3 advancePastBlock(Vec3 hitPosition, Vec3 direction, BlockPos block) {
      AABB bounds = new AABB(block);
      double exitDistance = Double.POSITIVE_INFINITY;
      double epsilon = 1.0E-8;
      if (direction.x > epsilon) {
         exitDistance = Math.min(exitDistance, (bounds.maxX - hitPosition.x) / direction.x);
      } else if (direction.x < -epsilon) {
         exitDistance = Math.min(exitDistance, (bounds.minX - hitPosition.x) / direction.x);
      }

      if (direction.y > epsilon) {
         exitDistance = Math.min(exitDistance, (bounds.maxY - hitPosition.y) / direction.y);
      } else if (direction.y < -epsilon) {
         exitDistance = Math.min(exitDistance, (bounds.minY - hitPosition.y) / direction.y);
      }

      if (direction.z > epsilon) {
         exitDistance = Math.min(exitDistance, (bounds.maxZ - hitPosition.z) / direction.z);
      } else if (direction.z < -epsilon) {
         exitDistance = Math.min(exitDistance, (bounds.minZ - hitPosition.z) / direction.z);
      }

      return Double.isFinite(exitDistance) && !(exitDistance < 0.0)
         ? hitPosition.add(direction.scale(exitDistance + 1.0E-4))
         : hitPosition.add(direction.scale(1.0E-4));
   }
}
