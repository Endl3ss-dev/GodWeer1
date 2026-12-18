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
// Ported from LiquidBounce ScaffoldStabilizeMovementFeature.kt (79 lines),
// Kotlin -> Java 1:1. MODEL_STATE (−10) maps to glear priority 50 (plan section 3) [!].
// Forward references (I4): ScaffoldModule.currentOptimalLine. Handler gating =
// ToggleableValueGroup.running reproduced by isEnabled() (see F6 header) [!].
// The glear MovementInputEvent carries pressed flags instead of a DirectionalInput —
// read/write per flag, semantics preserved (same mapping as F5) [!].
package sg.ec.movement.scaffold.technique.normal;

import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.DirectionalInput;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.MovementInputEvent;
import sg.ec.Setting;
import sg.ec.math.Line;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;
import sg.ec.movement.scaffold.technique.ScaffoldNormalTechnique;

import static sg.ec.MinecraftAccess.MC;

/**
 * StabilizeMovement feature: keeps the player centred on the optimal movement line.
 */
public final class ScaffoldStabilizeMovementFeature {

   public static final ScaffoldStabilizeMovementFeature INSTANCE = new ScaffoldStabilizeMovementFeature();

   private static final double MAX_CENTER_DEVIATION = 0.2;
   private static final double MAX_CENTER_DEVIATION_IF_MOVING_TOWARDS = 0.075;

   public static final BooleanSetting ENABLED = new BooleanSetting("StabilizeMovement", true);

   /**
    * Priority 50 = LB {@code MODEL_STATE} (−10), plan section 3. Registered from the I2
    * lifecycle [!].
    */
   private final EventListener<MovementInputEvent> moveEvent = new EventListener<>() {

      @Override
      public int getPriority() {
         return 50;
      }

      @Override
      public void onEvent(MovementInputEvent event) {
         if (!isEnabled()) {
            return;
         }

         // Prevents the stabilization from giving the player a boost before jumping that
         // cannot be corrected midair.
         if (event.isJumping() && MC.player.onGround()) {
            return;
         }

         Line optimalLine = ScaffoldModule.currentOptimalLine;

         if (optimalLine == null) {
            return;
         }

         Vec3 playerPos = MC.player.position();
         Vec3 nearestPointOnLine = optimalLine.getNearestPointTo(playerPos);

         Vec3 vecToLine = nearestPointOnLine.subtract(playerPos);
         Vec3 deltaMovement = MC.player.getDeltaMovement();
         Vec3 horizontalVelocity = new Vec3(deltaMovement.x, 0.0, deltaMovement.z);
         boolean isRunningTowardsLine = vecToLine.dot(horizontalVelocity) > 0.0;

         double maxDeviation = isRunningTowardsLine
            ? MAX_CENTER_DEVIATION_IF_MOVING_TOWARDS
            : MAX_CENTER_DEVIATION;

         if (nearestPointOnLine.distanceToSqr(playerPos) < maxDeviation * maxDeviation) {
            return;
         }

         float dgs = ScaffoldMovementMath.getDegreesRelativeToView(
            nearestPointOnLine.subtract(playerPos), MC.player.getYRot());

         DirectionalInput newDirectionalInput =
            ScaffoldMovementMath.getDirectionalInputForDegrees(DirectionalInput.NONE, dgs, 0.0F);

         boolean frontalAxisBlocked = event.isForwardPressed() || event.isBackwardPressed();
         boolean sagittalAxisBlocked = event.isRightPressed() || event.isLeftPressed();

         event.setForwardPressed(
            frontalAxisBlocked ? event.isForwardPressed() : newDirectionalInput.forwards());
         event.setBackwardPressed(
            frontalAxisBlocked ? event.isBackwardPressed() : newDirectionalInput.backwards());
         event.setLeftPressed(
            sagittalAxisBlocked ? event.isLeftPressed() : newDirectionalInput.left());
         event.setRightPressed(
            sagittalAxisBlocked ? event.isRightPressed() : newDirectionalInput.right());
      }
   };

   private ScaffoldStabilizeMovementFeature() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   /**
    * LB gates the handler through {@code ToggleableValueGroup.running} (see F6 header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.isTechniqueSelected(ScaffoldNormalTechnique.INSTANCE);
   }
}
