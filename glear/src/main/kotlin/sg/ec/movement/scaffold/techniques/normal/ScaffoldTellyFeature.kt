/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold techniques/normal/ScaffoldTellyFeature.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup("Telly", false) + enumChoice/int/intRange children → glear
 *    BooleanSetting/ModeSetting/SliderSetting/MinMaxSetting registered by the module (plan §5.2).
 *  - LB handlers (GameTick/MovementInput/PlayerAfterJump) live on the module (EventBus scans
 *    module fields only, plan §5.3) and delegate to handleWorldTick/handleMoveInput/handleAfterJump.
 *  - LB `RotationManager.currentRotation == null` (isStraight) → hasRotation parameter from
 *    ScaffoldModule.currentTargetRotation (plan §5.5).
 *  - LB `player.airTicks` (LocalPlayerAddition mixin) is not in glear — the module keeps its
 *    own counter and passes it into doNotAim (plan §5.9).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.techniques.normal

import sg.ec.movement.scaffold.ScaffoldModule
import sg.ec.BooleanSetting
import sg.ec.ModeSetting
import sg.ec.MinMaxSetting
import sg.ec.Module
import sg.ec.MovementInputEvent
import sg.ec.SettingOption
import sg.ec.SliderSetting
import sg.ec.movement.scaffold.infra.moving
import sg.ec.movement.scaffold.infra.player
import kotlin.math.round
import sg.ec.movement.scaffold.infra.isMode

object ScaffoldTellyFeature {

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("Telly", false)

    @JvmField
    val aimOnTower: BooleanSetting = BooleanSetting("AimOnTower", true).visibleWhen(enabled::getValue)

    @JvmField
    val resetMode: ModeSetting = ModeSetting(
        "ResetMode", 1,
        SettingOption("Reverse"),
        SettingOption("Reset")
    ).visibleWhen(enabled::getValue)

    @JvmField
    val straight: SliderSetting =
        SliderSetting("Straight", 0f, 0f, 5f).withStep(1f).visibleWhen(enabled::getValue)

    // LB intRange("Jump", 0..0, 0..10)
    @JvmField
    val jumpLow: SliderSetting = SliderSetting("Jump Min", 0f, 0f, 10f).withStep(1f).visibleWhen(enabled::getValue)

    @JvmField
    val jumpHigh: SliderSetting = SliderSetting("Jump Max", 0f, 0f, 10f).withStep(1f)
        .minimumFrom(jumpLow).visibleWhen(enabled::getValue)

    @JvmField
    val jump: MinMaxSetting = MinMaxSetting("Jump", jumpLow, jumpHigh)

    /** LB group parent gate: children show only under Normal + Telly (plan §5.2). */
    fun register(module: ScaffoldModule) {
        enabled.visibleWhen { module.technique.isMode("Normal") }
        val normalTelly = java.util.function.BooleanSupplier {
            module.technique.isMode("Normal") && enabled.getValue()
        }
        aimOnTower.visibleWhen(normalTelly)
        resetMode.visibleWhen(normalTelly)
        straight.visibleWhen(normalTelly)
        jumpLow.visibleWhen(normalTelly)
        jumpHigh.visibleWhen(normalTelly)
        module.addSettings(enabled, resetMode, straight, jump, aimOnTower)
    }

    private var ticksUntilJump = 0

    /** LB `jumpTicks = jumpTicksOpt.random()` — default range 0..0 seeds 0 (plan §5.2). */
    private var jumpTicks = 0

    val isReverse: Boolean
        get() = resetMode.getSelectedOption().name == "Reverse"

    /**
     * LB doNotAim — airTicks/isTowering come from the module (LB reads them off the player
     * and ModuleScaffold directly).
     */
    fun doNotAim(airTicks: Int, isTowering: Boolean): Boolean =
        airTicks <= straight.getValue().toInt() &&
            ticksUntilJump >= jumpTicks &&
            !(isTowering && aimOnTower.getValue())

    /** LB gameHandler: count ground ticks while the feature is enabled. */
    fun handleWorldTick() {
        if (!enabled.getValue()) return

        if (player.onGround()) {
            ticksUntilJump++
        }
    }

    /** LB movementInputHandler. */
    fun handleMoveInput(event: MovementInputEvent, blockCount: Int, hasRotation: Boolean) {
        if (!enabled.getValue()) return

        if (!player.moving || blockCount <= 0 || !player.onGround()) {
            return
        }

        val isStraight = !hasRotation || straight.getValue().toInt() == 0

        when (resetMode.getSelectedOption().name) {
            "Reverse" -> event.setJumping(true)
            "Reset" -> if (isStraight && ticksUntilJump >= jumpTicks) event.setJumping(true)
        }
    }

    /** LB afterJumpHandler — PlayerAfterJumpEvent posted from LivingEntityAnimationHooksMixin. */
    fun handleAfterJump() {
        if (!enabled.getValue()) return

        ticksUntilJump = 0
        jumpTicks = round(jump.sample()).toInt()
    }
}
