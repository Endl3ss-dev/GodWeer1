/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold techniques/normal/ScaffoldEagleFeature.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup("Eagle", false) + intRange/floatRange asRefreshable children →
 *    glear BooleanSetting/MinMaxSetting registered by the module; `.current` cached randoms
 *    become explicit fields resampled through MinMaxSetting.sample() (plan §5.2).
 *  - the MovementInputEvent handler lives on the module (EventBus scans module fields only,
 *    plan §5.3) and delegates to [handleMoveInput].
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.techniques.normal

import sg.ec.movement.scaffold.ScaffoldModule
import sg.ec.BooleanSetting
import sg.ec.MinMaxSetting
import sg.ec.Module
import sg.ec.SliderSetting
import sg.ec.movement.scaffold.infra.DirectionalInput
import sg.ec.movement.scaffold.infra.isCloseToEdge
import sg.ec.movement.scaffold.infra.player
import kotlin.math.round
import sg.ec.movement.scaffold.infra.isMode

object ScaffoldEagleFeature {

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("Eagle", false)

    @JvmField
    val onlyOnGround: BooleanSetting = BooleanSetting("OnlyOnGround", true).visibleWhen(enabled::getValue)

    // LB intRange("BlocksToEagle", 0..0, 0..10).asRefreshable()
    @JvmField
    val blocksToEagleLow: SliderSetting = SliderSetting("BlocksToEagle Min", 0f, 0f, 10f).withStep(1f)
        .visibleWhen(enabled::getValue)

    @JvmField
    val blocksToEagleHigh: SliderSetting = SliderSetting("BlocksToEagle Max", 0f, 0f, 10f).withStep(1f)
        .minimumFrom(blocksToEagleLow).visibleWhen(enabled::getValue)

    @JvmField
    val blocksToEagle: MinMaxSetting = MinMaxSetting("BlocksToEagle", blocksToEagleLow, blocksToEagleHigh)

    // LB floatRange("EdgeDistance", 0.01f..0.05f, 0.01f..1.3f).asRefreshable()
    @JvmField
    val edgeDistanceLow: SliderSetting = SliderSetting("EdgeDistance Min", 0.01f, 0.01f, 1.3f).withStep(0.01f)
        .visibleWhen(enabled::getValue)

    @JvmField
    val edgeDistanceHigh: SliderSetting = SliderSetting("EdgeDistance Max", 0.05f, 0.01f, 1.3f).withStep(0.01f)
        .minimumFrom(edgeDistanceLow).visibleWhen(enabled::getValue)

    @JvmField
    val edgeDistanceSetting: MinMaxSetting = MinMaxSetting("EdgeDistance", edgeDistanceLow, edgeDistanceHigh)

    // Makes you sneak until first block placed, so with eagle enabled you won't fall off, when enabled
    /** LB group parent gate: children show only under Normal + Eagle (plan §5.2). */
    fun register(module: ScaffoldModule) {
        enabled.visibleWhen { module.technique.isMode("Normal") }
        val normalEagle = java.util.function.BooleanSupplier {
            module.technique.isMode("Normal") && enabled.getValue()
        }
        onlyOnGround.visibleWhen(normalEagle)
        blocksToEagleLow.visibleWhen(normalEagle)
        blocksToEagleHigh.visibleWhen(normalEagle)
        edgeDistanceLow.visibleWhen(normalEagle)
        edgeDistanceHigh.visibleWhen(normalEagle)
        module.addSettings(enabled, blocksToEagle, edgeDistanceSetting, onlyOnGround)
    }

    private var placedBlocks = 0

    /** LB `blocksToEagle.current` (refreshable cache). */
    var blocksToEagleValue: Int = 0
        private set

    /** LB `edgeDistance.current` (refreshable cache). */
    var edgeDistanceValue: Double = 0.0
        private set

    fun resample() {
        blocksToEagleValue = blocksToEagle.sample().roundToIntSample()
        edgeDistanceValue = edgeDistanceSetting.sample().toDouble()
    }

    // LB asRefreshable() seeds its cache from the default range at construction time.
    init {
        resample()
    }

    fun shouldEagle(input: DirectionalInput): Boolean {
        if (ScaffoldDownFeature.shouldFallOffBlock()) {
            return false
        }

        if (!player.onGround() && onlyOnGround.getValue()) {
            return false
        }

        val shouldBeActive = !player.abilities.flying && placedBlocks == 0

        return shouldBeActive && player.isCloseToEdge(input, edgeDistanceValue)
    }

    fun onBlockPlacement() {
        if (!enabled.getValue()) {
            return
        }

        placedBlocks++

        if (placedBlocks > blocksToEagleValue) {
            placedBlocks = 0
            resample()
        }
    }

    /** glear seam: LB intRange.random() rounds to an inclusive integer tick count. */
    private fun Float.roundToIntSample(): Int =
        if (this <= 0f) 0 else round(this).toInt()
}
