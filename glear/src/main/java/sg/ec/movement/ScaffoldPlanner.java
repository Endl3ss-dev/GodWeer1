// Adapted from LiquidBounce Scaffold, Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import net.minecraft.core.BlockPos;
import sg.ec.BooleanSetting;
import sg.ec.MinecraftAccess;
import sg.ec.MovementInputEvent;
import sg.ec.SliderSetting;

/** Tracks placement offsets in the moving bridge frame, not absolute world coordinates. */
final class ScaffoldPlanner implements MinecraftAccess {
   private final BooleanSetting prediction = new BooleanSetting("Prediction", true);
   private final SliderSetting backoff = new SliderSetting("BootstrapBackoff", .2f, 0, .4f).withStep(.01f).visibleWhen(prediction::getValue);
   private final SliderSetting cutoff = new SliderSetting("PredictionCutoffDistance", .05f, 0, .3f).withStep(.01f).visibleWhen(prediction::getValue);
   private final SliderSetting warmup = new SliderSetting("WarmupPlacements", 2, 0, 4).withStep(1).visibleWhen(prediction::getValue);
   private final BooleanSetting stabilize = new BooleanSetting("StabilizeMovement", true);
   private final double[] longitudinal = new double[4], lateral = new double[4];
   private int size, cursor;
   private double dx, dz, edgeX, edgeZ;
   private boolean tracked;

   void register(ScaffoldModule module) {
      stabilize.visibleWhen(module::normal);
      module.addSettings(stabilize, prediction, backoff, cutoff, warmup);
   }

   void reset() {
      size = cursor = 0;
      tracked = false;
   }

   void placed() {
      if (!tracked) return;
      double x = MC.player.getX() - edgeX, z = MC.player.getZ() - edgeZ;
      longitudinal[cursor] = x * dx + z * dz;
      lateral[cursor] = z * dx - x * dz;
      cursor = (cursor + 1) % 4;
      size = Math.min(4, size + 1);
      tracked = false;
   }

   BlockPos predict(BlockPos pos, double[] direction) {
      if (!prediction.getValue()) {
         reset();
         return pos;
      }
      tracked = false;
      if (direction == null || !MC.player.onGround()) return pos;
      double angle = Math.rint(Math.atan2(direction[1], direction[0]) * 4 / Math.PI) * Math.PI / 4;
      dx = Math.cos(angle);
      dz = Math.sin(angle);
      double x = MC.player.getX(), z = MC.player.getZ();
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
            forward = forward * blend / Math.max(1, size) - (1 - blend) * backoff.getValue();
            side *= blend / Math.max(1, size);
            return BlockPos.containing(edgeX + dx * forward - dz * side, pos.getY(), edgeZ + dz * forward + dx * side);
         }
         double tx = Math.abs(dx) < 1e-6 ? Double.POSITIVE_INFINITY : (support.getX() + (dx > 0 ? 1 : 0) - x) / dx;
         double tz = Math.abs(dz) < 1e-6 ? Double.POSITIVE_INFINITY : (support.getZ() + (dz > 0 ? 1 : 0) - z) / dz;
         distance = Math.min(tx, tz);
      }
      return pos;
   }

   void stabilize(MovementInputEvent event, double[] intent, float yaw) {
      if (!stabilize.getValue() || intent == null || event.isJumping() && MC.player.onGround()) return;
      double angle = Math.rint(Math.atan2(intent[1], intent[0]) * 4 / Math.PI) * Math.PI / 4;
      double nx = -Math.sin(angle), nz = Math.cos(angle);
      double deviation = (MC.player.blockPosition().getX() + .5 - MC.player.getX()) * nx
         + (MC.player.blockPosition().getZ() + .5 - MC.player.getZ()) * nz;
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
