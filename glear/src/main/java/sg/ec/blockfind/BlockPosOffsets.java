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
// Ported from LiquidBounce BlockPosOffsets.kt (60 lines), Kotlin -> Java 1:1.
package sg.ec.blockfind;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;

/**
 * Sets of block offsets (relative to a target position) investigated by the targeting
 * algorithm, ordered by distance from the origin.
 */
public enum BlockPosOffsets {

   NO_OFFSET(List.of(BlockPos.ZERO)),
   NORMAL(generateScaffoldOffsets(0, -1, 1)),
   DOWN(generateScaffoldOffsets(0, -1, 1, -2, 2)),
   FULL(generateScaffoldOffsets(0, -1, 1, -2, 2, -3, 3, -4, 4));

   private final List<BlockPos> offsets;

   BlockPosOffsets(List<BlockPos> offsets) {
      this.offsets = offsets;
   }

   public List<BlockPos> getOffsets() {
      return this.offsets;
   }

   public boolean containsOffset(int x, int y, int z) {
      return this.offsets.contains(new BlockPos(x, y, z));
   }

   private static List<BlockPos> generateScaffoldOffsets(int... xzValues) {
      Set<Long> longs = new LinkedHashSet<>(xzValues.length * xzValues.length * 2);

      for (int x : xzValues) {
         for (int z : xzValues) {
            longs.add(BlockPos.asLong(x, 0, z));
            longs.add(BlockPos.asLong(x, -1, z));
         }
      }

      List<BlockPos> result = new ArrayList<>(longs.size());

      for (long packed : longs) {
         result.add(BlockPos.of(packed));
      }

      // LB file-private COMPARATOR: by squared length, then Y, X, Z. Built locally so it is
      // ready while the enum constants above are still being constructed.
      Comparator<Vec3i> comparator =
         Comparator.comparingLong(BlockPosOffsets::lengthSqr)
            .thenComparingInt(Vec3i::getY)
            .thenComparingInt(Vec3i::getX)
            .thenComparingInt(Vec3i::getZ);

      result.sort(comparator);
      return result;
   }

   /**
    * LB {@code Vec3i.lengthSqr()} extension — long arithmetic.
    */
   private static long lengthSqr(Vec3i vec) {
      long x = vec.getX();
      long y = vec.getY();
      long z = vec.getZ();
      return x * x + y * y + z * z;
   }
}
