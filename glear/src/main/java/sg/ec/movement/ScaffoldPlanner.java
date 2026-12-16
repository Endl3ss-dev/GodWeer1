// Adapted from LiquidBounce Scaffold, Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import net.minecraft.core.BlockPos;
import sg.ec.BooleanSetting;
import sg.ec.MinecraftAccess;
import sg.ec.MovementInputEvent;
import sg.ec.SliderSetting;

/** Tracks placement offsets in the moving bridge frame, not absolute world coordinates. */
final class ScaffoldPlanner implements MinecraftAccess {
   private final ScaffoldMovementPlanner line = new ScaffoldMovementPlanner();
   private final BooleanSetting prediction = new BooleanSetting("Prediction", true);
   private final SliderSetting backoff = new SliderSetting("BootstrapBackoff", .2f, 0, .4f).withStep(.01f).visibleWhen(prediction::getValue);
   private final SliderSetting cutoff = new SliderSetting("PredictionCutoffDistance", .05f, 0, .3f).withStep(.01f).visibleWhen(prediction::getValue);
   private final SliderSetting warmup = new SliderSetting("WarmupPlacements", 2, 0, 4).withStep(1).visibleWhen(prediction::getValue);
   private final BooleanSetting stabilize = new BooleanSetting("StabilizeMovement", true);
   private final double[] longitudinal = new double[4], lateral = new double[4];
   private int size, cursor;
   private double dx, dz, edgeX, edgeZ;
   private boolean tracked, planned;
   double predictedX, predictedZ;

   ScaffoldMovementPlanner currentLine() { return planned ? line : null; }

   double priority(BlockPos target, boolean useLine) {
      double y = target.getY() + .5 - MC.player.getY();
      if (planned && useLine) {
         double lateralDistance = (target.getX()+.5-line.nearestX)*line.dz - (target.getZ()+.5-line.nearestZ)*line.dx;
         return lateralDistance*lateralDistance + y*y;
      }
      double x = target.getX()+.5-predictedX, z = target.getZ()+.5-predictedZ;
      return x*x+y*y+z*z;
   }

   void begin() {
      planned = tracked = false;
      predictedX = MC.player.getX();
      predictedZ = MC.player.getZ();
   }

   private BlockPos predicted(double x, int y, double z) {
      predictedX = x;
      predictedZ = z;
      return BlockPos.containing(x, y, z);
   }

   void register(ScaffoldModule module) {
      stabilize.visibleWhen(module::normal);
      module.addSettings(stabilize, prediction, backoff, cutoff, warmup);
   }

   void reset() {
      planned = false;
      line.reset();
      resetPrediction();
   }

   private void resetPrediction() {
      size = cursor = 0;
      tracked = false;
   }

   void placed(BlockPos pos) {
      line.placed(pos);
      if (!tracked) return;
      double x = MC.player.getX() - edgeX, z = MC.player.getZ() - edgeZ;
      longitudinal[cursor] = x * dx + z * dz;
      lateral[cursor] = z * dx - x * dz;
      cursor = (cursor + 1) % 4;
      size = Math.min(4, size + 1);
      tracked = false;
   }

   BlockPos predict(BlockPos pos, double[] direction) {
      planned = line.plan(direction);
      if (!prediction.getValue()) {
         resetPrediction();
         return pos;
      }
      tracked = false;
      if (!planned) return pos;
      dx = line.dx;
      dz = line.dz;
      double x = line.nearestX, z = line.nearestZ;
      int y = pos.getY() - 1;
      // Trace the support line to the first gap, up to three blocks ahead.
      double distance = 0;
      for (int i = 0; i < 4; i++) {
         double px = x + dx * (distance + .00001), pz = z + dz * (distance + .00001);
         BlockPos support = BlockPos.containing(px, y, pz);
         if (MC.level.getBlockState(support).canBeReplaced()) {
            if (distance == 0 || distance > 3) return pos;
            edgeX = x + dx * distance;
            edgeZ = z + dz * distance;
            tracked = true;
            if (distance <= cutoff.getValue()) return pos;
            double forward = 0, side = 0;
            for (int j = 0; j < size; j++) {
               forward += longitudinal[j];
               side += lateral[j];
            }
            double blend = Math.min(1, size / Math.max(1.0, warmup.getValue()));
            double vx = edgeX - MC.player.getX(), vz = edgeZ - MC.player.getZ();
            double scale = backoff.getValue() / Math.max(1e-9, Math.hypot(vx, vz));
            double bx = edgeX - vx * scale, bz = edgeZ - vz * scale;
            if (size == 0) return predicted(bx + line.offsetX, pos.getY(), bz + line.offsetZ);
            double pxGoal = edgeX + (dx * forward - dz * side) / size;
            double pzGoal = edgeZ + (dz * forward + dx * side) / size;
            return predicted(bx + (pxGoal - bx) * blend, pos.getY(), bz + (pzGoal - bz) * blend);
         }
         double tx = Math.abs(dx) < 1e-6 ? Double.POSITIVE_INFINITY : (support.getX() + (dx > 0 ? 1 : 0) - x) / dx;
         double tz = Math.abs(dz) < 1e-6 ? Double.POSITIVE_INFINITY : (support.getZ() + (dz > 0 ? 1 : 0) - z) / dz;
         distance = Math.min(tx, tz);
      }
      return pos;
   }

   void stabilize(MovementInputEvent event, double[] intent, float yaw) {
      if (!stabilize.getValue() || intent == null || event.isJumping() && MC.player.onGround()) return;
      if (!line.plan(intent)) return;
      double nx = -line.dz, nz = line.dx;
      double deviation = (line.nearestX - MC.player.getX()) * nx + (line.nearestZ - MC.player.getZ()) * nz;
      var velocity = MC.player.getDeltaMovement();
      boolean approaching = (velocity.x * nx + velocity.z * nz) * deviation > 0;
      if (Math.abs(deviation) < (approaching ? .075 : .2)) return;
      double view = Math.toRadians(yaw);
      if (!event.isLeftPressed() && !event.isRightPressed()) {
         boolean left = (Math.cos(view) * nx + Math.sin(view) * nz) * deviation > 0;
         event.setLeftPressed(left);
         event.setRightPressed(!left);
         event.setLeftImpulse(left ? 1 : -1);
      } else if (!event.isForwardPressed() && !event.isBackwardPressed()) {
         boolean forward = (Math.cos(view) * nz - Math.sin(view) * nx) * deviation > 0;
         event.setForwardPressed(forward);
         event.setBackwardPressed(!forward);
         event.setForwardImpulse(forward ? 1 : -1);
      }
   }
}
