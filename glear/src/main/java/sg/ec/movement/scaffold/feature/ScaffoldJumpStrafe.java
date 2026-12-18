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
// Ported from LiquidBounce ScaffoldJumpStrafe.kt (61 lines), Kotlin -> Java 1:1.
// - Top-level ToggleableValueGroup (parent = ModuleScaffold): gate as in G1 header.
// - LB floatRange -> MinMaxSetting split (F7/F5 precedent; no explicit step for floats).
// - LB `player.getMovementDirectionOfInput()` (default arg = DirectionalInput(player.input))
//   -> ScaffoldMovementMath.getMovementDirectionOfInput(player, new DirectionalInput(...)) (A4).
// - LB `Vec3.withStrafe(speed = ...)` default-args overload -> A4
//   ScaffoldMovementMath.withStrafe(player, velocity, speed) (identical defaults).
// - LB `speed.random()` -> MinMaxSetting.sample() (F5 precedent).
// - LB `ModuleDebug.debugParameter(...)` is a no-op in glear (plan section 4) — dropped [!].
package sg.ec.movement.scaffold.feature;

import sg.ec.BooleanSetting;
import sg.ec.DirectionalInput;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.MinMaxSetting;
import sg.ec.PlayerAfterJumpEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.movement.ScaffoldMovementMath;
import sg.ec.movement.scaffold.ScaffoldModule;

import static sg.ec.MinecraftAccess.MC;

/**
 * StrafeOnJump feature: reprojects the horizontal velocity into a strafe along the
 * 45°-snapped input direction right after a jump (Hypixel-friendly speed jitter).
 */
public final class ScaffoldJumpStrafe {

   public static final ScaffoldJumpStrafe INSTANCE = new ScaffoldJumpStrafe();

   public static final BooleanSetting ENABLED = new BooleanSetting("StrafeOnJump", false);

   /**
    * LB {@code floatRange("StraightSpeed", 0.48f..0.49f, 0.1f..1f)}.
    */
   private static final SliderSetting STRAIGHT_SPEED_LOW =
      new SliderSetting("StraightSpeed Min", 0.48F, 0.1F, 1.0F);

   private static final SliderSetting STRAIGHT_SPEED_HIGH =
      new SliderSetting("StraightSpeed Max", 0.49F, 0.1F, 1.0F).minimumFrom(STRAIGHT_SPEED_LOW);

   private static final MinMaxSetting STRAIGHT_SPEED =
      new MinMaxSetting("StraightSpeed", STRAIGHT_SPEED_LOW, STRAIGHT_SPEED_HIGH);

   /**
    * LB {@code floatRange("DiagonalSpeed", 0.48f..0.49f, 0.1f..1f)} — slower diagonally
    * so blocks are not placed too fast (Hypixel).
    */
   private static final SliderSetting DIAGONAL_SPEED_LOW =
      new SliderSetting("DiagonalSpeed Min", 0.48F, 0.1F, 1.0F);

   private static final SliderSetting DIAGONAL_SPEED_HIGH =
      new SliderSetting("DiagonalSpeed Max", 0.49F, 0.1F, 1.0F).minimumFrom(DIAGONAL_SPEED_LOW);

   private static final MinMaxSetting DIAGONAL_SPEED =
      new MinMaxSetting("DiagonalSpeed", DIAGONAL_SPEED_LOW, DIAGONAL_SPEED_HIGH);

   /**
    * LB handler on PlayerAfterJumpEvent (default priority); registered from the I2
    * lifecycle [!].
    */
   private final EventListener<PlayerAfterJumpEvent> afterJumpHandler = new EventListener<>() {

      @Override
      public void onEvent(PlayerAfterJumpEvent event) {
         if (!isEnabled()) {
            return;
         }

         // Taken from GodBridge feature
         final float direction = ScaffoldMovementMath.getMovementDirectionOfInput(
            MC.player, new DirectionalInput(MC.player.input)) + 180.0F;

         // Round to 45°-steps (NORTH, NORTH_EAST, etc.)
         final float movingYaw = Math.round(direction / 45.0F) * 45.0F;
         final boolean isMovingStraight = movingYaw % 90.0F == 0.0F;

         final double speed = isMovingStraight ? STRAIGHT_SPEED.sample() : DIAGONAL_SPEED.sample();
         MC.player.setDeltaMovement(
            ScaffoldMovementMath.withStrafe(MC.player, MC.player.getDeltaMovement(), speed));
         // LB ModuleDebug.debugParameter("Telly-Speed", ...) — no-op in glear (section 4) [!].
      }
   };

   private ScaffoldJumpStrafe() {
   }

   /**
    * Settings of this feature; registered by the scaffold module (plan item I1).
    */
   public static Setting<?>[] settings() {
      return new Setting<?>[]{ENABLED, STRAIGHT_SPEED, DIAGONAL_SPEED};
   }

   public void registerListeners() {
      DimasikClient.getInstance().getEventBus().register(this);
   }

   public void unregisterListeners() {
      DimasikClient.getInstance().getEventBus().unregister(this);
   }

   /**
    * LB {@code ToggleableValueGroup.running} for a top-level group (see G1 header).
    */
   private static boolean isEnabled() {
      return ENABLED.getValue()
         && ScaffoldModule.INSTANCE.isEnabled();
   }
}
