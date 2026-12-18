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
// Adapted from LiquidBounce utils/aiming/RotationManager.kt (setRotationTarget/update),
// RotationsValueGroup.kt, features/processors/anglesmooth/* (Linear, Sigmoid,
// Acceleration) and ModuleScaffold's OnTick PosRot handling, ported Kotlin -> Java 1:1
// on top of the existing glear RotationStrategy/RotationRequestManager.
package sg.ec.movement.scaffold;

import java.util.Random;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.util.Mth;
import org.joml.Vector2f;
import sg.ec.BooleanSetting;
import sg.ec.DimasikClient;
import sg.ec.MinMaxSetting;
import sg.ec.ModeSetting;
import sg.ec.Module;
import sg.ec.OutgoingPlayerStateTracker;
import sg.ec.Rotation;
import sg.ec.RotationDelta;
import sg.ec.RotationStrategy;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;
import sg.ec.TimerRequests;

/**
 * Scaffold's rotation strategy (LB {@code ScaffoldRotationValueGroup} +
 * {@code RotationManager.setRotationTarget(..., priority = IMPORTANT_FOR_PLAYER_LIFE)}).
 *
 * <p>Angle-smooth subset for the non-combat mode list: {@code Linear} (default — turn speed
 * ranges, 180..180 = snap), {@code Sigmoid} (factor curve) and {@code Acceleration}
 * (angular-velocity acceleration with error/deceleration trees). Scaffold never passes an
 * entity target, so LB's crosshair/distance branches of Acceleration are inert exactly as
 * in LB ({@code rotationTarget.entity == null} → distance 0, crosshair false).</p>
 *
 * <p>The glear rotation pipeline calls {@link #step(Vector2f, Vector2f)} from
 * {@code SelectedRotationService.update()} — the same place LB's
 * {@code RotationManager.update()} runs {@code towards(...).normalize()}.</p>
 */
public final class ScaffoldRotationStrategy extends RotationStrategy {

   /** LB {@code Priority.IMPORTANT_FOR_PLAYER_LIFE} — the old glear Scaffold used exactly 40. */
   public static final int ROTATION_PRIORITY = TimerRequests.IMPORTANT_FOR_PLAYER_LIFE;

   private static final Random RNG = new Random();
   /** LB {@code FactorAngleSmooth.calculateTicks} simulation cap. */
   private static final int MAX_TICKS = 80;

   // ---- Options: RotationsValueGroup (LB) --------------------------------

   private final ModeSetting angleSmooth = new ModeSetting("AngleSmooth",
      new SettingOption("Linear"), new SettingOption("Sigmoid"), new SettingOption("Acceleration"));

   // Linear (floatRange HorizontalTurnSpeed/VerticalTurnSpeed 180..180, 0..180)
   private final SliderSetting linearHorizontalMin = new SliderSetting("HorizontalTurnSpeed Min", 180, 0, 180);
   private final SliderSetting linearHorizontalMax = new SliderSetting("HorizontalTurnSpeed Max", 180, 0, 180);
   private final MinMaxSetting horizontalTurnSpeed = new MinMaxSetting("HorizontalTurnSpeed", linearHorizontalMin, linearHorizontalMax);
   private final SliderSetting linearVerticalMin = new SliderSetting("VerticalTurnSpeed Min", 180, 0, 180);
   private final SliderSetting linearVerticalMax = new SliderSetting("VerticalTurnSpeed Max", 180, 0, 180);
   private final MinMaxSetting verticalTurnSpeed = new MinMaxSetting("VerticalTurnSpeed", linearVerticalMin, linearVerticalMax);

   // Sigmoid (own HorizontalTurnSpeed/VerticalTurnSpeed ranges in LB — prefixed here to
   // stay unique in the flat glear config; Steepness 10 0..20, Midpoint 0.3 0..1)
   private final SliderSetting sigmoidHorizontalMin = new SliderSetting("SigmoidHorizontalTurnSpeed Min", 180, 0, 180);
   private final SliderSetting sigmoidHorizontalMax = new SliderSetting("SigmoidHorizontalTurnSpeed Max", 180, 0, 180);
   private final MinMaxSetting sigmoidHorizontalTurnSpeed = new MinMaxSetting("SigmoidHorizontalTurnSpeed", sigmoidHorizontalMin, sigmoidHorizontalMax);
   private final SliderSetting sigmoidVerticalMin = new SliderSetting("SigmoidVerticalTurnSpeed Min", 180, 0, 180);
   private final SliderSetting sigmoidVerticalMax = new SliderSetting("SigmoidVerticalTurnSpeed Max", 180, 0, 180);
   private final MinMaxSetting sigmoidVerticalTurnSpeed = new MinMaxSetting("SigmoidVerticalTurnSpeed", sigmoidVerticalMin, sigmoidVerticalMax);
   private final SliderSetting sigmoidSteepness = new SliderSetting("SigmoidSteepness", 10, 0, 20);
   private final SliderSetting sigmoidMidpoint = new SliderSetting("SigmoidMidpoint", 0.3F, 0, 1);

   // Acceleration (YawAcceleration/PitchAcceleration floatRange 20..25, 1..180)
   private final SliderSetting yawAccelerationMin = new SliderSetting("YawAcceleration Min", 20, 1, 180);
   private final SliderSetting yawAccelerationMax = new SliderSetting("YawAcceleration Max", 25, 1, 180);
   private final MinMaxSetting yawAcceleration = new MinMaxSetting("YawAcceleration", yawAccelerationMin, yawAccelerationMax);
   private final SliderSetting pitchAccelerationMin = new SliderSetting("PitchAcceleration Min", 20, 1, 180);
   private final SliderSetting pitchAccelerationMax = new SliderSetting("PitchAcceleration Max", 25, 1, 180);
   private final MinMaxSetting pitchAcceleration = new MinMaxSetting("PitchAcceleration", pitchAccelerationMin, pitchAccelerationMax);

   // tree(DynamicAccel) — default off; inert for scaffold (no entity), kept for config fidelity
   private final BooleanSetting dynamicAccel = new BooleanSetting("DynamicAccel", false);
   private final SliderSetting coefDistance = new SliderSetting("CoefDistance", -1.393F, -2, 2);
   private final SliderSetting yawCrosshairAccelMin = new SliderSetting("YawCrosshairAccel Min", 17, 1, 180);
   private final SliderSetting yawCrosshairAccelMax = new SliderSetting("YawCrosshairAccel Max", 20, 1, 180);
   private final MinMaxSetting yawCrosshairAccel = new MinMaxSetting("YawCrosshairAccel", yawCrosshairAccelMin, yawCrosshairAccelMax);
   private final SliderSetting pitchCrosshairAccelMin = new SliderSetting("PitchCrosshairAccel Min", 17, 1, 180);
   private final SliderSetting pitchCrosshairAccelMax = new SliderSetting("PitchCrosshairAccel Max", 20, 1, 180);
   private final MinMaxSetting pitchCrosshairAccel = new MinMaxSetting("PitchCrosshairAccel", pitchCrosshairAccelMin, pitchCrosshairAccelMax);

   // tree(AccelerationError) — default on, 0.1 0.01..1
   private final BooleanSetting accelerationError = new BooleanSetting("AccelerationError", true);
   private final SliderSetting yawAccelError = new SliderSetting("YawAccelError", 0.1F, 0.01F, 1);
   private final SliderSetting pitchAccelError = new SliderSetting("PitchAccelError", 0.1F, 0.01F, 1);

   // tree(ConstantError) — default on, 0.1 0.01..1
   private final BooleanSetting constantError = new BooleanSetting("ConstantError", true);
   private final SliderSetting yawConstantError = new SliderSetting("YawConstantError", 0.1F, 0.01F, 1);
   private final SliderSetting pitchConstantError = new SliderSetting("PitchConstantError", 0.1F, 0.01F, 1);

   // tree(SigmoidDeceleration) — default off; Steepness/Midpoint prefixed (config-key collision)
   private final BooleanSetting sigmoidDeceleration = new BooleanSetting("SigmoidDeceleration", false);
   private final SliderSetting decelerationSteepness = new SliderSetting("DecelerationSteepness", 10, 0, 20);
   private final SliderSetting decelerationMidpoint = new SliderSetting("DecelerationMidpoint", 0.3F, 0, 1);

   // Group-level (LB RotationsValueGroup; MovementCorrection default = SILENT, index 2)
   private final ModeSetting movementCorrection = new ModeSetting("MovementCorrection", 2,
      new SettingOption("Off"), new SettingOption("Strict"), new SettingOption("Silent"), new SettingOption("ChangeLook"));
   private final SliderSetting resetThreshold = new SliderSetting("ResetThreshold", 2, 1, 180);
   private final SliderSetting ticksUntilReset = new SliderSetting("TicksUntilReset", 5, 1, 30).withStep(1);

   // ScaffoldRotationValueGroup extras (module-level)
   private final BooleanSetting considerInventory = new BooleanSetting("ConsiderInventory", false);
   private final ModeSetting rotationTiming = new ModeSetting("RotationTiming",
      new SettingOption("Normal"), new SettingOption("OnTick"), new SettingOption("OnTickSnap"));

   // ---- State -------------------------------------------------------------

   private Vector2f managedRotation;
   /** LB {@code RotationManager.previousRotation} analog: the rotation fed into the previous step. */
   private Rotation previousCurrent;

   public ScaffoldRotationStrategy() {
      super(null);
   }

   /**
    * Registers the whole rotation group, visible only while {@code enabled} holds
    * (LB {@code tree(ScaffoldRotationValueGroup)}); mode sub-settings follow the active
    * {@code AngleSmooth} mode like LB's mode tree does.
    */
   public void register(Module parent, BooleanSetting enabled) {
      parent.addSettings(
         angleSmooth.visibleWhen(enabled::getValue),

         horizontalTurnSpeed.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Linear")),
         verticalTurnSpeed.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Linear")),

         sigmoidHorizontalTurnSpeed.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Sigmoid")),
         sigmoidVerticalTurnSpeed.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Sigmoid")),
         sigmoidSteepness.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Sigmoid")),
         sigmoidMidpoint.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Sigmoid")),

         yawAcceleration.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration")),
         pitchAcceleration.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration")),
         dynamicAccel.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration")),
         coefDistance.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && dynamicAccel.getValue()),
         yawCrosshairAccel.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && dynamicAccel.getValue()),
         pitchCrosshairAccel.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && dynamicAccel.getValue()),
         accelerationError.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration")),
         yawAccelError.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && accelerationError.getValue()),
         pitchAccelError.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && accelerationError.getValue()),
         constantError.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration")),
         yawConstantError.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && constantError.getValue()),
         pitchConstantError.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && constantError.getValue()),
         sigmoidDeceleration.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration")),
         decelerationSteepness.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && sigmoidDeceleration.getValue()),
         decelerationMidpoint.visibleWhen(() -> enabled.getValue() && angleSmooth.is("Acceleration") && sigmoidDeceleration.getValue()),

         movementCorrection.visibleWhen(enabled::getValue),
         resetThreshold.visibleWhen(enabled::getValue),
         ticksUntilReset.visibleWhen(enabled::getValue),
         considerInventory.visibleWhen(enabled::getValue),
         rotationTiming.visibleWhen(enabled::getValue)
      );
   }

   // ---- RotationStrategy --------------------------------------------------

   /**
    * LB {@code RotationManager.setRotationTarget}: hands the desired yaw/pitch to the glear
    * request manager (caller registers with {@link #ROTATION_PRIORITY}) and applies the
    * LB {@code MovementCorrection} mapping — {@code ChangeLook} unlocks the camera,
    * {@code Silent} keeps it locked.
    */
   public void setTargetRotation(Vector2f rotation) {
      this.managedRotation = rotation;
      this.targetPosition = MC.player != null ? MC.player.getEyePosition().add(0.0, 0.0, 1.0E-4) : null;
      setCameraUnlocked(movementCorrection.is("ChangeLook"));
      // LB MovementCorrection != Off: snapshot+hold the camera on activation and let
      // KeyboardInputMixin reorient the movement impulses into that frame via
      // FlightMovementHelper (old glear Scaffold always captured; without it the
      // input stays in the body-yaw frame and "walk backwards" drifts sideways [!]).
      setCaptureCameraOnActivation(!movementCorrection.is("Off"));
   }

   @Override
   public Vector2f getDesiredRotation() {
      return this.managedRotation != null ? this.managedRotation : super.getDesiredRotation();
   }

   /**
    * LB {@code RotationManager.update()} core: {@code towards(...).normalize()} — the active
    * angle-smooth mode produces the next rotation step, then the GCD normalize from
    * {@link Rotation#normalize()} quantises it. While returning to the camera the LB
    * {@code ResetThreshold} snaps the last degrees directly (old glear Scaffold idiom).
    */
   @Override
   public Vector2f step(Vector2f current, Vector2f desired) {
      Rotation currentRot = new Rotation(current.x, current.y);
      Rotation targetRot = new Rotation(desired.x, desired.y);

      if (isReturningToCamera()) {
         RotationDelta delta = currentRot.rotationDeltaTo(targetRot);
         if (Math.hypot(delta.deltaYaw(), delta.deltaPitch()) <= resetThreshold.getValue()) {
            // LB clears previousRotation when the target is released.
            this.previousCurrent = null;
            return desired;
         }
      }

      Rotation previous = this.previousCurrent != null
         ? this.previousCurrent
         : new Rotation(MC.player != null ? MC.player.yRotO : 0.0F, MC.player != null ? MC.player.xRotO : 0.0F);
      this.previousCurrent = currentRot;

      Rotation next = process(previous, currentRot, targetRot).normalize();
      return new Vector2f(next.yaw(), next.pitch());
   }

   // ---- Angle smooth modes (LB features/processors/anglesmooth) ----------

   private Rotation process(Rotation previous, Rotation current, Rotation target) {
      if (angleSmooth.is("Sigmoid")) {
         return sigmoidProcess(current, target);
      }

      if (angleSmooth.is("Acceleration")) {
         return accelerationProcess(previous, current, target);
      }

      // Linear (default)
      return current.towardsLinear(target, horizontalTurnSpeed.sample(), verticalTurnSpeed.sample());
   }

   /**
    * LB {@code SigmoidAngleSmooth.calculateFactors} + {@code towardsLinear}.
    */
   private Rotation sigmoidProcess(Rotation current, Rotation target) {
      float rotationDifference = Math.min(current.rotationDeltaLengthTo(target), 180.0F);

      float horizontalFactor = sigmoidFactor(rotationDifference, sigmoidHorizontalTurnSpeed.sample());
      float verticalFactor = sigmoidFactor(rotationDifference, sigmoidVerticalTurnSpeed.sample());

      return current.towardsLinear(target, horizontalFactor, verticalFactor);
   }

   /**
    * LB {@code SigmoidAngleSmooth.computeFactor}: {@code sigmoid(diff/120) * turnSpeed},
    * clamped to 0..180.
    */
   private float sigmoidFactor(float rotationDifference, float turnSpeed) {
      double scaledDifference = rotationDifference / 120.0F;
      double sigmoid = 1.0 / (1.0 + Math.exp(-sigmoidSteepness.getValue() * (scaledDifference - sigmoidMidpoint.getValue())));

      return Mth.clamp((float) (sigmoid * turnSpeed), 0.0F, 180.0F);
   }

   /**
    * LB {@code AccelerationAngleSmooth.process} with scaffold's arguments
    * ({@code entity == null} → distance 0, crosshair false — the crosshair/distance
    * branches never activate for Scaffold, exactly as in LB).
    */
   private Rotation accelerationProcess(Rotation previous, Rotation current, Rotation target) {
      RotationDelta previousDiff = previous.rotationDeltaTo(current);
      RotationDelta diff = current.rotationDeltaTo(target);

      Vector2f turnSpeed = computeTurnSpeed(previousDiff, diff, false, 0.0);

      return new Rotation(current.yaw() + turnSpeed.x, current.pitch() + turnSpeed.y);
   }

   /**
    * LB {@code AccelerationAngleSmooth.computeTurnSpeed} + {@code calculateAcceleration}:
    * per-axis angular velocity {@code angleDifference(diff, prevDiff)} clamped into the
    * sampled acceleration range, scaled by the optional sigmoid deceleration, plus the
    * error providers.
    */
   private Vector2f computeTurnSpeed(RotationDelta previousDiff, RotationDelta diff,
                                     boolean crosshair, double distance) {
      float decelerationFactor = sigmoidDeceleration.getValue()
         ? Mth.clamp(sigmoidDecelerationFactor(diff.length()), 0.0F, 180.0F)
         : 1.0F;

      boolean crosshairCheck = dynamicAccel.getValue() && crosshair;
      float distanceFactor = (float) (coefDistance.getValue() * distance);

      MinMaxSetting aYaw = crosshairCheck ? yawCrosshairAccel : yawAcceleration;
      MinMaxSetting aPitch = crosshairCheck ? pitchCrosshairAccel : pitchAcceleration;

      // LB samples the range twice — once per bound.
      float yawRangeMin = -aYaw.sample() + distanceFactor;
      float yawRangeMax = aYaw.sample() + distanceFactor;
      float pitchRangeMin = -aPitch.sample() + distanceFactor;
      float pitchRangeMax = aPitch.sample() + distanceFactor;

      float yawAccel = Mth.clamp(angleDifference(diff.deltaYaw(), previousDiff.deltaYaw()), yawRangeMin, yawRangeMax)
         * decelerationFactor;
      float pitchAccel = Mth.clamp(angleDifference(diff.deltaPitch(), previousDiff.deltaPitch()), pitchRangeMin, pitchRangeMax)
         * decelerationFactor;

      float yawError = getError(yawAccel,
         accelerationError.getValue() ? yawAccelError.getValue() : 0.0F,
         constantError.getValue() ? yawConstantError.getValue() : 0.0F);
      float pitchError = getError(pitchAccel,
         accelerationError.getValue() ? pitchAccelError.getValue() : 0.0F,
         constantError.getValue() ? pitchConstantError.getValue() : 0.0F);

      return new Vector2f(
         previousDiff.deltaYaw() + yawAccel + yawError,
         previousDiff.deltaPitch() + pitchAccel + pitchError
      );
   }

   /**
    * LB {@code SigmoidDeceleration.computeDecelerationFactor} with the tree's own
    * steepness/midpoint settings.
    */
   private float sigmoidDecelerationFactor(float rotationDifference) {
      double scaledDifference = rotationDifference / 120.0F;
      double sigmoid = 1.0 / (1.0 + Math.exp(-decelerationSteepness.getValue() * (scaledDifference - decelerationMidpoint.getValue())));

      return (float) sigmoid;
   }

   /**
    * LB {@code ErrorProvider.getError}: {@code accel * random(±accelError) + random(±constantError)}.
    */
   private static float getError(float acceleration, float accelerationErrorRange, float constantErrorRange) {
      return acceleration * randomInRange(-accelerationErrorRange, accelerationErrorRange)
         + randomInRange(-constantErrorRange, constantErrorRange);
   }

   /**
    * LB {@code RotationUtil.angleDifference(a, b)} = {@code wrapDegrees(a - b)}.
    */
   private static float angleDifference(float a, float b) {
      return Mth.wrapDegrees(a - b);
   }

   private static float randomInRange(float min, float max) {
      if (min == max) {
         return min;
      }

      return min + RNG.nextFloat() * (max - min);
   }

   // ---- calculateTicks (LB RotationsValueGroup / ScaffoldLedgeFeature) ----

   /**
    * LB {@code RotationsValueGroup.calculateTicks}: how many ticks the active angle-smooth
    * mode needs to rotate from the server rotation to {@code targetRotation}.
    */
   public int calculateTicks(Rotation targetRotation) {
      OutgoingPlayerStateTracker outgoing = DimasikClient.getInstance().getServices().getOutgoingPlayerState();
      Rotation current = new Rotation(outgoing.getYaw(), outgoing.getPitch());

      if (angleSmooth.is("Acceleration")) {
         return accelerationCalculateTicks(current, targetRotation);
      }

      return factorCalculateTicks(current, targetRotation);
   }

   /**
    * LB {@code FactorAngleSmooth.calculateTicks}: simulate with the slowest turn speed
    * ({@code range.start}) until within the 2° tolerance, capped at 80 ticks.
    */
   private int factorCalculateTicks(Rotation current, Rotation target) {
      Rotation simulated = current;
      int ticks = -1;

      do {
         float horizontal;
         float vertical;

         if (angleSmooth.is("Sigmoid")) {
            float rotationDifference = Math.min(simulated.rotationDeltaLengthTo(target), 180.0F);
            horizontal = sigmoidFactor(rotationDifference, sigmoidHorizontalMin.getValue());
            vertical = sigmoidFactor(rotationDifference, sigmoidVerticalMin.getValue());
         } else {
            // Slowest turn speed, so we can calculate the slowest turn speed.
            horizontal = linearHorizontalMin.getValue();
            vertical = linearVerticalMin.getValue();
         }

         simulated = simulated.towardsLinear(target, horizontal, vertical);
         ticks++;
      } while (!simulated.isRotationDeltaCloseTo(target) && ticks < MAX_TICKS);

      return ticks;
   }

   /**
    * LB {@code AccelerationAngleSmooth.calculateTicks}: analytic estimate from the current
    * angular velocity (entity-null path).
    */
   private int accelerationCalculateTicks(Rotation current, Rotation target) {
      Rotation previous = this.previousCurrent != null
         ? this.previousCurrent
         : new Rotation(MC.player != null ? MC.player.yRotO : 0.0F, MC.player != null ? MC.player.xRotO : 0.0F);

      RotationDelta previousDiff = previous.rotationDeltaTo(current);
      RotationDelta diff = current.rotationDeltaTo(target);

      if (Mth.equal(diff.deltaYaw(), 0.0F) && Mth.equal(diff.deltaPitch(), 0.0F)) {
         return 0;
      }

      Vector2f turnSpeed = computeTurnSpeed(previousDiff, diff, false, 0.0);
      float newYawDiff = turnSpeed.x;
      float newPitchDiff = turnSpeed.y;

      if ((Mth.equal(newYawDiff, 0.0F) && Mth.equal(newPitchDiff, 0.0F))
         || (Math.abs(diff.deltaYaw()) < Math.abs(newYawDiff) && Math.abs(diff.deltaPitch()) < Math.abs(newPitchDiff))) {
         return 0;
      }

      float ticksH = (float) Math.floor(Math.abs(diff.deltaYaw()) / Math.abs(newYawDiff));
      float ticksV = (float) Math.floor(Math.abs(diff.deltaPitch()) / Math.abs(newPitchDiff));

      if (Float.isNaN(ticksH) || Float.isNaN(ticksV)) {
         return 0;
      }

      return (int) Math.max(ticksH, ticksV);
   }

   // ---- OnTick / OnTickSnap packet sends (LB ModuleScaffold.tickHandler) --

   /**
    * LB: {@code if (currentRotation != RotationManager.serverRotation) network.send(PosRot(...))}
    * — for {@code OnTick}/{@code OnTickSnap}, tell the server the placement rotation before
    * the click. The server rotation comes from the glear outgoing-state tracker (the same
    * packets LB's {@code actualServerRotation} observes).
    */
   public void sendPlacementRotation(Rotation rotation) {
      if (MC.player == null) {
         return;
      }

      OutgoingPlayerStateTracker outgoing = DimasikClient.getInstance().getServices().getOutgoingPlayerState();
      if (Mth.wrapDegrees(outgoing.getYaw() - rotation.yaw()) == 0.0F && outgoing.getPitch() == rotation.pitch()) {
         return;
      }

      MC.getConnection().send(new ServerboundMovePlayerPacket.PosRot(
         MC.player.getX(),
         MC.player.getY(),
         MC.player.getZ(),
         rotation.yaw(),
         rotation.pitch(),
         MC.player.onGround(),
         MC.player.horizontalCollision
      ));
   }

   /**
    * LB: {@code if (rotationTiming == ON_TICK && serverRotation != player.rotation)
    * network.send(PosRot(..., player.withFixedYaw(currentRotation), player.xRot, ...))} —
    * after the placement in {@code OnTick}, hand the player's real rotation back to the
    * server ({@link Rotation#withFixedYaw} keeps it in the placement yaw's branch).
    */
   public void sendRestoredRotation(Rotation placementRotation) {
      if (MC.player == null) {
         return;
      }

      OutgoingPlayerStateTracker outgoing = DimasikClient.getInstance().getServices().getOutgoingPlayerState();
      if (Mth.wrapDegrees(outgoing.getYaw() - MC.player.getYRot()) == 0.0F
         && outgoing.getPitch() == MC.player.getXRot()) {
         return;
      }

      MC.getConnection().send(new ServerboundMovePlayerPacket.PosRot(
         MC.player.getX(),
         MC.player.getY(),
         MC.player.getZ(),
         Rotation.withFixedYaw(MC.player, placementRotation),
         MC.player.getXRot(),
         MC.player.onGround(),
         MC.player.horizontalCollision
      ));
   }

   // ---- Getters consumed by ModuleScaffold (I-stage) ----------------------

   public ModeSetting getRotationTiming() {
      return rotationTiming;
   }

   public ModeSetting getMovementCorrection() {
      return movementCorrection;
   }

   public BooleanSetting getConsiderInventory() {
      return considerInventory;
   }

   /**
    * LB {@code setRotationTarget} request duration ({@code RotationManager.kt:194}):
    * {@code if (movementCorrection == CHANGE_LOOK) 1 else plan.ticksUntilReset} — pair the
    * result with {@link #ROTATION_PRIORITY} (old glear Scaffold:
    * {@code requests.request(strategy, rotations.ticks, 40)}).
    */
   public int getRequestDuration() {
      return movementCorrection.is("ChangeLook") ? 1 : ticksUntilReset.getValue().intValue();
   }
}
