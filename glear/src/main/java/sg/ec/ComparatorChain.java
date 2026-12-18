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
// Ported from LiquidBounce sorting/ComparatorChain.kt (57 lines), Kotlin -> Java 1:1.
// The two @Deprecated helpers of the LB file (compareValueByCondition/compareByCondition)
// are not ported — LB itself marks them for replacement and scaffold does not use them [!].
package sg.ec;

import java.util.Comparator;

/**
 * Runs the given comparators in order and returns the first non-zero result.
 */
public final class ComparatorChain<T> implements Comparator<T> {

   private final Comparator<? super T>[] comparisonFunctions;

   @SafeVarargs
   public ComparatorChain(Comparator<? super T>... comparisonFunctions) {
      this.comparisonFunctions = comparisonFunctions.clone();
   }

   @Override
   public int compare(T o1, T o2) {
      for (Comparator<? super T> comparisonFunction : this.comparisonFunctions) {
         int comparisonResult = comparisonFunction.compare(o1, o2);

         if (comparisonResult != 0) {
            return comparisonResult;
         }
      }

      return 0;
   }
}
