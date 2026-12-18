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
// Ported from LiquidBounce ScaffoldCeilingFeature.kt (27 lines), Kotlin -> Java 1:1.
// Technique-scoped group (parent = ScaffoldNormalTechnique, LB line 24) with no handlers:
// only the group toggle + the pure query below.
// LB `BlockPos.stateOrEmpty` (BlockExtensions.kt:141, null -> VOID_AIR) is exactly
// vanilla 26.2 Level.getBlockState (returns VOID_AIR outside valid bounds, Level.java:360),
// so a direct getBlockState call is 1:1 [verified].
// The `running` gate (module + normal technique + group enabled) is checked by the
// caller, like LB ModuleScaffold.kt:681 — not inside the method [!].
package sg.ec.movement.scaffold.feature;

import sg.ec.BooleanSetting;
import sg.ec.Setting;

import static sg.ec.MinecraftAccess.MC;

/**
 * Ceiling feature: whether a ceiling can be constructed above the player
 * (there is a solid block below the player's block position).
 */
public final class ScaffoldCeilingFeature {

   public static final BooleanSetting ENABLED = new BooleanSetting("Ceiling", false);

   private ScaffoldCeilingFeature() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED};
   }

   /**
    * LB {@code fun canConstructCeiling() = !player.blockPosition().below().stateOrEmpty.isAir}.
    */
   public static boolean canConstructCeiling() {
      return !MC.level.getBlockState(MC.player.blockPosition().below()).isAir();
   }
}
