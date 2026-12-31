/*
 * Ported from LiquidBounce utils/entity/EntityExtensions.kt (selected extensions) and
 * InputExtensions.kt (anyHorizontal).
 *
 * glear adaptation (seams, see plan §4):
 *  - isCloseToEdge: LiquidBounce SimulatedPlayer.SimulatedPlayerInput.fromClientPlayer +
 *    tick() is replaced with the existing glear sg.ec.SimulatedPlayer (obfuscated public
 *    members: В(InputState) = fromClientPlayer, яФ() = tick, п = pos, 诶 = deltaMovement).
 *    LiquidBounce's PlayerSafeWalkEvent hook inside SimulatedPlayerInput.fromClientPlayer
 *    has no glear equivalent — forceSafeWalk stays false in the simulation;
 *  - airTicks/onGroundTicks (LocalPlayerAddition mixin) are NOT ported — the Telly feature
 *    keeps its own counter (see ScaffoldTellyFeature).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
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
package sg.ec.movement.scaffold.infra

import net.minecraft.client.player.LocalPlayer
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.Pose
import net.minecraft.world.entity.player.Input
import net.minecraft.world.entity.player.Player
import net.minecraft.world.phys.Vec2
import net.minecraft.world.phys.Vec3
import sg.ec.SimulatedPlayer

val LocalPlayer.moving: Boolean
    get() = input.moveVector != Vec2.ZERO

val Entity.rotation: Rotation
    get() = Rotation(this.yRot, this.xRot, true)

inline val Entity.horizontalSpeed: Double
    get() = deltaMovement.horizontalDistance()

inline val Input.anyHorizontal: Boolean
    get() = forward || backward || left || right

fun getMovementDirectionOfInput(
    facingYaw: Float,
    input: DirectionalInput = DirectionalInput(player.input),
): Float {
    var actualYaw = facingYaw
    val forwardMultiplier = when {
        input.backwards && !input.forwards -> {
            actualYaw += 180f
            -0.5f
        }

        input.forwards && !input.backwards -> 0.5f
        else -> 1f
    }

    if (input.left && !input.right) {
        actualYaw -= 90f * forwardMultiplier
    }
    if (input.right && !input.left) {
        actualYaw += 90f * forwardMultiplier
    }

    return actualYaw
}

fun LocalPlayer.getMovementDirectionOfInput(
    input: DirectionalInput = DirectionalInput(this.input),
): Float = getMovementDirectionOfInput(this.yRot, input)

fun Player.wouldBeCloseToFallOff(position: Vec3): Boolean {
    val hitbox =
        this.getDimensions(Pose.STANDING)
            .makeBoundingBox(position)
            .inflate(-0.05, 0.0, -0.05)
            .move(0.0, this.fallDistance - this.maxUpStep(), 0.0)

    return this.level().noCollision(this, hitbox)
}

/**
 * glear seam: LiquidBounce SimulatedPlayer is replaced with the existing glear
 * sg.ec.SimulatedPlayer. Member mapping: В(InputState) = fromClientPlayer,
 * яФ() = tick, п = pos, 诶 = deltaMovement. InputState.fromClientPlayer takes the
 * vanilla Input record built from the given DirectionalInput with jump/sneak forced
 * off (LB: simulatedInput.set(jump = false, sneak = false)).
 */
fun LocalPlayer.isCloseToEdge(
    directionalInput: DirectionalInput = DirectionalInput(this.input),
    distance: Double = 0.1,
    pos: Vec3 = this.position(),
): Boolean {
    val input = Input(
        directionalInput.forwards,
        directionalInput.backwards,
        directionalInput.left,
        directionalInput.right,
        false, // jump
        false, // sneak
        this.isSprinting,
    )

    val simulatedPlayer = SimulatedPlayer.В(SimulatedPlayer.InputState.fromClientPlayer(input))
    simulatedPlayer.п = pos
    simulatedPlayer.яФ()

    val nextVelocity = simulatedPlayer.诶
    val direction = if (nextVelocity.horizontalDistanceSqr() > 0.003 * 0.003) {
        nextVelocity.copy(y = 0.0).normalize()
    } else {
        val movementYaw = getMovementDirectionOfInput(directionalInput)
        Vec3.directionFromRotation(0.0F, movementYaw)
    }

    val from = pos.add(0.0, -0.1, 0.0)
    val to = from.fma(distance, direction)

    if (findEdgeCollision(from, to) != null) {
        return true
    }

    val playerPosInTwoTicks = simulatedPlayer.п.add(nextVelocity.copy(y = 0.0))

    return wouldBeCloseToFallOff(pos) || wouldBeCloseToFallOff(playerPosInTwoTicks)
}
