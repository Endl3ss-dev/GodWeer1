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
// Ported from LiquidBounce ScaffoldMovementPrediction.kt (155 lines), Kotlin -> Java 1:1.
// LB ToggleableValueGroup(ModuleScaffold, "Prediction", true) becomes a BooleanSetting plus
// visibleWhen sub-settings (plan section 2); debugParameter calls are omitted (section 4).
package sg.ec.movement.scaffold;

import java.util.ArrayDeque;

import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.DirectionalInput;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;
import sg.ec.math.Line;
import sg.ec.movement.ScaffoldMovementMath;

import static sg.ec.MinecraftAccess.MC;

/**
 * Predicts where the player will stand when the next block is placed (useful for rotations).
 */
public final class ScaffoldMovementPrediction {

   private ScaffoldMovementPrediction() {
   }

   private static final int MAX_PLACEMENT_OFFSETS = 4;
   private static final ArrayDeque<Vec3> lastPlacementOffsets = new ArrayDeque<>(MAX_PLACEMENT_OFFSETS + 1);

   public static final BooleanSetting ENABLED = new BooleanSetting("Prediction", true);

   /**
    * How far the bootstrap prediction stays behind the detected edge before placement history
    * exists.
    */
   public static final SliderSetting BOOTSTRAP_BACKOFF =
      new SliderSetting("BootstrapBackoff", 0.2F, 0.0F, 0.4F)
         .visibleWhen(() -> ENABLED.getValue());

   /**
    * How close to the edge the player can get before future-position prediction is disabled.
    */
   public static final SliderSetting PREDICTION_CUTOFF_DISTANCE =
      new SliderSetting("PredictionCutoffDistance", 0.05F, 0.0F, 0.3F)
         .visibleWhen(() -> ENABLED.getValue());

   /**
    * How many recorded placements are used to blend from bootstrap prediction into
    * history-based prediction.
    */
   public static final SliderSetting WARMUP_PLACEMENTS =
      new SliderSetting("WarmupPlacements", 2.0F, 0.0F, MAX_PLACEMENT_OFFSETS)
         .withStep(1.0F)
         .withValueType(SliderValueType.INTEGER)
         .visibleWhen(() -> ENABLED.getValue());

   /**
    * Settings of this group; the scaffold module registers them (plan item I5).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, BOOTSTRAP_BACKOFF, PREDICTION_CUTOFF_DISTANCE, WARMUP_PLACEMENTS};
   }

   public static void reset() {
      lastPlacementOffsets.clear();
   }

   /**
    * LB {@code ToggleableValueGroup.onDisabled}: reset on toggle-off. The group's own
    * bookkeeping has no glear equivalent and is skipped [!].
    */
   public static void onDisabled() {
      reset();
   }

   public static void onPlace(Line optimalLine, Vec3 lastFallOffPosition) {
      if (optimalLine == null || !ENABLED.getValue()) {
         return;
      }

      if (lastFallOffPosition == null) {
         return;
      }

      float lineDirAngle = (float) Math.atan2(optimalLine.getDirection().z, optimalLine.getDirection().x);

      Vec3 unrotatedOffset = MC.player.position().subtract(lastFallOffPosition).yRot(lineDirAngle);

      lastPlacementOffsets.addLast(unrotatedOffset);

      if (lastPlacementOffsets.size() > MAX_PLACEMENT_OFFSETS) {
         lastPlacementOffsets.removeFirst();
      }
   }

   public static Vec3 getAvgPlacementPos() {
      if (lastPlacementOffsets.isEmpty()) {
         return null;
      }

      return average(lastPlacementOffsets);
   }

   /**
    * Calculates where the player will stand when he places the block. Useful for rotations.
    *
    * @return the predicted pos or {@code null} if the prediction failed
    */
   public static Vec3 getPredictedPlacementPos(Line optimalLine) {
      if (optimalLine == null || !ENABLED.getValue()) {
         return null;
      }

      // When we are close to the edge, we are able to place right now. Thus, we don't want to
      // use a future position
      if (ScaffoldMovementMath.isCloseToEdge(
         MC.player, new DirectionalInput(MC.player.input), PREDICTION_CUTOFF_DISTANCE.getValue())) {
         return null;
      }

      // If the next placement point is far in the future. Don't predict for now
      Vec3 fallOffPoint = getFallOffPositionOnLine(optimalLine);

      if (fallOffPoint == null) {
         return null;
      }

      Vec3 playerPos = MC.player.position();
      Vec3 fallOffPointToPlayer = fallOffPoint.subtract(playerPos);
      Vec3 bootstrapPos = getBootstrapPlacementPos(fallOffPoint, fallOffPointToPlayer);

      // Keep the current lateral offset before enough history is available.
      Vec3 last = getAvgPlacementPos();

      if (last == null) {
         ScaffoldMovementPlanner.SupportReference supportReference =
            ScaffoldMovementPlanner.getCurrentSupportReference();

         return supportReference == null
            ? bootstrapPos
            : bootstrapPos.add(supportReference.offsetX(), 0.0, supportReference.offsetZ());
      }

      float lineDirAngle = (float) Math.atan2(optimalLine.getDirection().z, optimalLine.getDirection().x);
      Vec3 predictedPos = fallOffPoint.add(last.yRot(-lineDirAngle));

      return bootstrapPos.lerp(predictedPos, getWarmupBlendFactor());
   }

   public static Vec3 getFallOffPositionOnLine(Line optimalLine) {
      // TODO Check if the player is moving away from the line and implement another
      // prediction method for that case

      Vec3 nearestPosToPlayer = optimalLine.getNearestPointTo(MC.player.position());

      Vec3 fromLine = nearestPosToPlayer.add(0.0, -0.1, 0.0);
      Vec3 toLine = fromLine.add(ScaffoldMovementMath.withLength(optimalLine.getDirection(), 3.0));

      Vec3 edgeCollision = ScaffoldMovementMath.findEdgeCollision(fromLine, toLine);

      if (edgeCollision == null) {
         return null;
      }

      return new Vec3(edgeCollision.x, MC.player.getY(), edgeCollision.z);
   }

   private static Vec3 getBootstrapPlacementPos(Vec3 fallOffPoint, Vec3 fallOffPointToPlayer) {
      if (BOOTSTRAP_BACKOFF.getValue() <= 0.0F) {
         return fallOffPoint;
      }

      return fallOffPoint.subtract(
         ScaffoldMovementMath.withLength(fallOffPointToPlayer, BOOTSTRAP_BACKOFF.getValue()));
   }

   private static double getWarmupBlendFactor() {
      double warmupPlacements = WARMUP_PLACEMENTS.getValue();

      if (warmupPlacements <= 0.0) {
         return 1.0;
      }

      return Math.min(1.0, Math.max(0.0, lastPlacementOffsets.size() / warmupPlacements));
   }

   /**
    * LB {@code Iterable<Vec3>.average()} extension.
    */
   private static Vec3 average(Iterable<Vec3> vectors) {
      double x = 0.0;
      double y = 0.0;
      double z = 0.0;
      int i = 0;

      for (Vec3 vec : vectors) {
         x += vec.x;
         y += vec.y;
         z += vec.z;
         i++;
      }

      return new Vec3(x / i, y / i, z / i);
   }
}
