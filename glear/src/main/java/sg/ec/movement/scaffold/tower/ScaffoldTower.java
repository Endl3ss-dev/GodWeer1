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
// Ported from LiquidBounce ScaffoldTower.kt (39 lines), Kotlin -> Java 1:1.
// LB `sealed class ScaffoldTower(name) : Mode(name)` with `parent = towerMode`:
// glear has no Mode/ModeValueGroup hierarchy, so this is a plain abstract base with the
// mode name and the `running` gate reproduced by isTowerSelected() (module enabled via
// I1 forward-ref + the tower ModeSetting selection; plan section 2 maps LB
// `choices(...)` to ModeSetting) [!].
package sg.ec.movement.scaffold.tower;

import net.minecraft.core.BlockPos;
import sg.ec.SettingOption;
import sg.ec.movement.scaffold.ScaffoldModule;

/**
 * Base class of the scaffold tower modes.
 */
public abstract class ScaffoldTower {

   private final String name;

   protected ScaffoldTower(String name) {
      this.name = name;
   }

   public String getName() {
      return name;
   }

   /**
    * Overwrites the {@code ModuleScaffold.getTargetedPosition} with a tower-specific one.
    */
   public BlockPos getTargetedPosition(BlockPos blockPos) {
      return blockPos.below();
   }

   /**
    * LB {@code Mode.running} = module running + this mode selected in the tower group.
    */
   protected static boolean isTowerSelected(String modeName) {
      if (!ScaffoldModule.INSTANCE.isEnabled()) {
         return false;
      }

      final SettingOption option = ScaffoldModule.TOWER_MODE.getSelectedOption();
      return option != null && modeName.equals(option.getName());
   }
}
