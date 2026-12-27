/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold features/ScaffoldHeadHitterFeature.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup("HeadHitter", false) + intRange("JumpDelay") → glear BooleanSetting/
 *    MinMaxSetting registered by the module (plan §5.2).
 *  - LB GameTickEvent handler lives on the module (EventBus scans module fields only, plan §5.3)
 *    and delegates to handleWorldTick.
 *  - `player.jumpFromGround()` is the vanilla LivingEntity method the glear client already
 *    calls from several modules.
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.features

import sg.ec.movement.scaffold.ScaffoldModule
import sg.ec.BooleanSetting
import sg.ec.MinMaxSetting
import sg.ec.Module
import sg.ec.SliderSetting
import sg.ec.movement.scaffold.infra.collisionShape
import sg.ec.movement.scaffold.infra.moving
import sg.ec.movement.scaffold.infra.player
import kotlin.math.round
import sg.ec.movement.scaffold.infra.isMode

object ScaffoldHeadHitterFeature {

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("HeadHitter", false)

    // LB intRange("JumpDelay", 0..0, 0..20)
    @JvmField
    val jumpDelayLow: SliderSetting = SliderSetting("JumpDelay Min", 0f, 0f, 20f).withStep(1f)
        .visibleWhen(enabled::getValue)

    @JvmField
    val jumpDelayHigh: SliderSetting = SliderSetting("JumpDelay Max", 0f, 0f, 20f).withStep(1f)
        .minimumFrom(jumpDelayLow).visibleWhen(enabled::getValue)

    @JvmField
    val jumpDelay: MinMaxSetting = MinMaxSetting("JumpDelay", jumpDelayLow, jumpDelayHigh)

    private var jumpCooldown = 0

    /** LB group parent gate (plan §5.2). */
    fun register(module: ScaffoldModule) {
        enabled.visibleWhen { module.technique.isMode("Normal") }
        val normalHead = java.util.function.BooleanSupplier {
            module.technique.isMode("Normal") && enabled.getValue()
        }
        jumpDelayLow.visibleWhen(normalHead)
        jumpDelayHigh.visibleWhen(normalHead)
        module.addSettings(enabled, jumpDelay)
    }

    private fun canHeadHit(): Boolean =
        !player.blockPosition().above(2).collisionShape.isEmpty && player.onGround()

    /** LB gameHandler body: decrement the cooldown, jump at a head block above the player. */
    fun handleWorldTick() {
        if (!enabled.getValue()) return

        if (jumpCooldown > 0) {
            jumpCooldown--
            return
        }

        if (canHeadHit() && player.moving) {
            jumpCooldown = round(jumpDelay.sample()).toInt()
            player.jumpFromGround()
        }
    }
}
