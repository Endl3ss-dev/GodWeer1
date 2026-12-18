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
// Ported from LiquidBounce FaceTargetPositionFactory.kt (base class, configuration,
// Center and Random factories), Kotlin -> Java 1:1. The remaining LB factories of that file
// live in RotationTargetPositionFactories.java (plan item B5).
package sg.ec.blockfind;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import sg.ec.math.geometry.AlignedFace;

/**
 * Given a face, yields a point on the face to target.
 */
public abstract class FaceTargetPositionFactory {

   /**
    * Samples a position (relative to {@code targetPos}).
    *
    * @param face    relative to origin
    * @param targetPos block position the face belongs to
    * @return point relative to the face origin, or {@code null} when none can be produced
    */
   public abstract Vec3 producePositionOnFace(AlignedFace face, BlockPos targetPos);

   /**
    * Trims a face to be only as wide as the config allows it to be (LB: 15% inset per axis,
    * collapsing empty ranges to the face center).
    */
   protected AlignedFace trimFace(AlignedFace face) {
      Vec3 offsets = face.getDimensions().scale(0.15);

      double loX = face.getFrom().x + offsets.x;
      double hiX = face.getTo().x - offsets.x;
      double loY = face.getFrom().y + offsets.y;
      double hiY = face.getTo().y - offsets.y;
      double loZ = face.getFrom().z + offsets.z;
      double hiZ = face.getTo().z - offsets.z;

      if (loX > hiX) {
         loX = hiX = face.getCenter().x;
      }

      if (loY > hiY) {
         loY = hiY = face.getCenter().y;
      }

      if (loZ > hiZ) {
         loZ = hiZ = face.getCenter().z;
      }

      return new AlignedFace(
         new Vec3(
            Mth.clamp(face.getFrom().x, loX, hiX),
            Mth.clamp(face.getFrom().y, loY, hiY),
            Mth.clamp(face.getFrom().z, loZ, hiZ)
         ),
         new Vec3(
            Mth.clamp(face.getTo().x, loX, hiX),
            Mth.clamp(face.getTo().y, loY, hiY),
            Mth.clamp(face.getTo().z, loZ, hiZ)
         )
      );
   }

   /**
    * LB {@code @JvmRecord data class PositionFactoryConfiguration(eyePos, randomNumber)}.
    *
    * @param eyePos       player's eye position used for rotations
    * @param randomNumber random number {@code [[-1;1]]}; can also be constant
    */
   public record PositionFactoryConfiguration(Vec3 eyePos, double randomNumber) {
   }

   /**
    * Always targets the center of the face (LB {@code object CenterTargetPositionFactory}).
    */
   public static final class CenterTargetPositionFactory extends FaceTargetPositionFactory {

      public static final CenterTargetPositionFactory INSTANCE = new CenterTargetPositionFactory();

      private CenterTargetPositionFactory() {
      }

      @Override
      public Vec3 producePositionOnFace(AlignedFace face, BlockPos targetPos) {
         return face.getCenter();
      }
   }

   /**
    * Always targets a random point of the trimmed face (LB {@code object RandomTargetPositionFactory}).
    */
   public static final class RandomTargetPositionFactory extends FaceTargetPositionFactory {

      public static final RandomTargetPositionFactory INSTANCE = new RandomTargetPositionFactory();

      private RandomTargetPositionFactory() {
      }

      @Override
      public Vec3 producePositionOnFace(AlignedFace face, BlockPos targetPos) {
         return this.trimFace(face).randomPointOnFace();
      }
   }
}
