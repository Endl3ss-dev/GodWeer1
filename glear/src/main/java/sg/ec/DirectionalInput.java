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
// Adapted from LiquidBounce DirectionalInput.kt
// (net.ccbluex.liquidbounce.utils.movement.DirectionalInput), ported Kotlin -> Java 1:1.
package sg.ec;

import net.minecraft.client.Options;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;

/**
 * Immutable set of the four horizontal movement keys, ported 1:1 from LiquidBounce.
 *
 * <p>Scaffold passes this around instead of touching {@link net.minecraft.world.entity.player.Input}
 * directly, so handlers can rewrite input (e.g. {@code DirectionalInput.NONE} to stop the player).</p>
 */
public record DirectionalInput(boolean forwards, boolean backwards, boolean left, boolean right) {

   public static final DirectionalInput NONE = new DirectionalInput(false, false, false, false);
   public static final DirectionalInput FORWARDS = new DirectionalInput(true, false, false, false);
   public static final DirectionalInput BACKWARDS = new DirectionalInput(false, true, false, false);
   public static final DirectionalInput LEFT = new DirectionalInput(false, false, true, false);
   public static final DirectionalInput RIGHT = new DirectionalInput(false, false, false, true);
   public static final DirectionalInput FORWARDS_LEFT = new DirectionalInput(true, false, true, false);
   public static final DirectionalInput FORWARDS_RIGHT = new DirectionalInput(true, false, false, true);
   public static final DirectionalInput BACKWARDS_LEFT = new DirectionalInput(false, true, true, false);
   public static final DirectionalInput BACKWARDS_RIGHT = new DirectionalInput(false, true, false, true);

   public DirectionalInput(Options options) {
      this(options.keyUp.isDown(), options.keyDown.isDown(), options.keyLeft.isDown(), options.keyRight.isDown());
   }

   /**
    * LB: {@code constructor(input: ClientInput) = this(input.untransformed)} —
    * in 26.2 the raw (untransformed) key state of {@link ClientInput} is {@code keyPresses}.
    */
   public DirectionalInput(ClientInput input) {
      this(input.keyPresses);
   }

   public DirectionalInput(Input input) {
      this(input.forward(), input.backward(), input.left(), input.right());
   }

   public DirectionalInput(float movementForward, float movementSideways) {
      this(movementForward > 0.0F, movementForward < 0.0F, movementSideways > 0.0F, movementSideways < 0.0F);
   }

   public DirectionalInput invert() {
      return new DirectionalInput(this.backwards, this.forwards, this.right, this.left);
   }

   public DirectionalInput copy(boolean forwards, boolean backwards, boolean left, boolean right) {
      return new DirectionalInput(forwards, backwards, left, right);
   }

   /**
    * Forwards/backwards swapped, strafe kept (LB {@code copy(forwards = false, backwards = true)}
    * call sites pass the remaining fields unchanged).
    */
   public DirectionalInput copyForwardsBackwards(boolean forwards, boolean backwards) {
      return new DirectionalInput(forwards, backwards, this.left, this.right);
   }

   public boolean isMoving() {
      return this.forwards != this.backwards || this.left != this.right;
   }
}
