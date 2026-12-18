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
// Adapted from LiquidBounce Rotation.kt (net.ccbluex.liquidbounce.utils.aiming.data.Rotation),
// ported Kotlin -> Java 1:1 for Dimasik (glear).
package sg.ec;

import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

/**
 * Yaw/pitch pair, ported 1:1 from LiquidBounce {@code utils/aiming/data/Rotation.kt}.
 *
 * <p>Used by the Scaffold port as the common rotation currency. Not to be confused
 * with {@code baritone.api.utils.Rotation}.</p>
 */
public record Rotation(float yaw, float pitch, boolean isNormalized) {

   public static final Rotation ZERO = new Rotation(0.0F, 0.0F);

   private static final float MOUSE_TURN_SCALE = 0.15F;
   private static final double SENSITIVITY_SCALE = 0.6;
   private static final double SENSITIVITY_OFFSET = 0.2;
   private static final double NORMAL_GAIN_MULTIPLIER = 8.0;

   public Rotation(float yaw, float pitch) {
      this(yaw, pitch, false);
   }

   public static Rotation lookingAt(Vec3 point, Vec3 from) {
      return fromRotationVec(point.subtract(from));
   }

   public static Rotation fromRotationVec(Vec3 lookVec) {
      return fromRotationVec(lookVec.x, lookVec.y, lookVec.z);
   }

   public static Rotation fromRotationVec(double diffX, double diffY, double diffZ) {
      return new Rotation(
         Mth.wrapDegrees((float) Math.toDegrees(Math.atan2(diffZ, diffX)) - 90.0F),
         Mth.wrapDegrees((float) -Math.toDegrees(Math.atan2(diffY, Math.hypot(diffX, diffZ))))
      );
   }

   /**
    * Direction vector this rotation looks at ({@code Vec3.directionFromRotation(pitch, yaw)}).
    */
   public Vec3 directionVector() {
      return Vec3.directionFromRotation(this.pitch, this.yaw);
   }

   public float xRot() {
      return this.pitch;
   }

   public float yRot() {
      return this.yaw;
   }

   /**
    * Fixes GCD and Modulo 360 degrees at yaw, relative to the currently applied rotation.
    *
    * <p>Ported verbatim from LiquidBounce: rounds the delta to mouse-sensitivity GCD steps
    * so the result is reachable by vanilla mouse input.</p>
    *
    * @return rotation with fixed yaw and pitch, pitch clamped to [-90, 90]
    */
   public Rotation normalize() {
      if (this.isNormalized) {
         return this;
      }

      double gcd = mouseTurnGcd();
      Rotation currentRotation = currentRotation();

      RotationDelta diff = currentRotation.rotationDeltaTo(this);

      float g1 = (float) (Math.round((double) diff.deltaYaw() / gcd) * gcd);
      float g2 = (float) (Math.round((double) diff.deltaPitch() / gcd) * gcd);

      float fixedYaw = currentRotation.yaw + g1;
      float fixedPitch = Mth.clamp(currentRotation.pitch + g2, -90.0F, 90.0F);

      return new Rotation(fixedYaw, fixedPitch, true);
   }

   /**
    * GCD of one mouse turn step, exactly as computed by LiquidBounce {@code RotationUtil.gcd}
    * for versions newer than 1.12.2 ({@code (sensitivity * 0.6 + 0.2)^3 * 8 * 0.15}).
    */
   private static double mouseTurnGcd() {
      Minecraft mc = Minecraft.getInstance();
      double sensitivity = (Double) mc.options.sensitivity().get();

      double f = sensitivity * SENSITIVITY_SCALE + SENSITIVITY_OFFSET;
      double sensitivityFactor = f * f * f * NORMAL_GAIN_MULTIPLIER;

      // LB casts to float before applying the 0.15 scale; keep the same rounding.
      return (double) ((float) sensitivityFactor * MOUSE_TURN_SCALE);
   }

   /**
    * Baseline rotation used by {@link #normalize()} and as default argument of
    * {@code traceFromPlayer}: the rotation currently managed by the client rotation service
    * when a strategy is active, otherwise the player's own rotation.
    * (LiquidBounce: {@code RotationManager.currentRotation ?: player.rotation}.)
    */
   public static Rotation currentRotation() {
      Minecraft mc = Minecraft.getInstance();
      if (mc.player == null) {
         return ZERO;
      }

      RotationStrategyRegistry registry = DimasikClient.getInstance().getManagers().getRotationStrategies();
      if (registry != null && registry.getSelectedStrategy() != null) {
         Vector2f applied = DimasikClient.getInstance().getServices().getSelectedRotationService().getAppliedRotation();
         return new Rotation(applied.x, applied.y);
      }

      return new Rotation(mc.player.getYRot(), mc.player.getXRot());
   }

   /**
    * Great-circle angle between the two view directions in degrees.
    */
   public float directionAngleTo(Rotation other) {
      Vec3 direction = this.directionVector();
      Vec3 otherDirection = other.directionVector();

      return (float) Math.toDegrees(Math.atan2(direction.cross(otherDirection).length(), direction.dot(otherDirection)));
   }

   /**
    * Angles that would need to be added to this rotation to arrive at {@code other}, wrapped 360 degrees.
    */
   public RotationDelta rotationDeltaTo(Rotation other) {
      return new RotationDelta(
         Mth.wrapDegrees(other.yaw - this.yaw),
         Mth.wrapDegrees(other.pitch - this.pitch)
      );
   }

   /**
    * Euclidean length of the wrapped yaw/pitch control delta.
    */
   public float rotationDeltaLengthTo(Rotation other) {
      return this.rotationDeltaTo(other).length();
   }

   /**
    * New rotation closer to {@code other}, limited per axis to {@code horizontalFactor}/{@code verticalFactor}
    * degrees of the total difference.
    */
   public Rotation towardsLinear(Rotation other, float horizontalFactor, float verticalFactor) {
      RotationDelta diff = this.rotationDeltaTo(other);
      float rotationDifference = diff.length();
      float straightLineYaw = Math.abs(diff.deltaYaw() / rotationDifference) * horizontalFactor;
      float straightLinePitch = Math.abs(diff.deltaPitch() / rotationDifference) * verticalFactor;

      return this.add(
         Mth.clamp(diff.deltaPitch(), -straightLinePitch, straightLinePitch),
         Mth.clamp(diff.deltaYaw(), -straightLineYaw, straightLineYaw)
      );
   }

   /**
    * Interpolates this rotation towards {@code other} by {@code factor} in [0, 1].
    */
   public Rotation interpolateTo(Rotation other, float factor) {
      return new Rotation(
         Math.fma(factor, other.yaw - this.yaw, this.yaw),
         Math.fma(factor, other.pitch - this.pitch, this.pitch)
      );
   }

   public boolean isDirectionCloseTo(Rotation other, float tolerance) {
      return this.directionAngleTo(other) <= tolerance;
   }

   public boolean isDirectionCloseTo(Rotation other) {
      return this.isDirectionCloseTo(other, 2.0F);
   }

   public boolean isRotationDeltaCloseTo(Rotation other, float tolerance) {
      return this.rotationDeltaLengthTo(other) <= tolerance;
   }

   public boolean isRotationDeltaCloseTo(Rotation other) {
      return this.isRotationDeltaCloseTo(other, 2.0F);
   }

   /**
    * Adds {@code y} degrees to yaw and {@code x} degrees to pitch.
    */
   public Rotation add(float x, float y) {
      return new Rotation(this.yRot() + y, this.xRot() + x);
   }

   /**
    * LB {@code LocalPlayer.withFixedYaw}: the requested yaw adjusted to stay within a
    * wrapped half-turn of the player's current yaw (for position packets that must carry
    * a rotation close to the client's real yaw).
    */
   public static float withFixedYaw(Entity player, Rotation rotation) {
      return rotation.yaw + Mth.wrapDegrees(player.getYRot() - rotation.yaw);
   }
}
