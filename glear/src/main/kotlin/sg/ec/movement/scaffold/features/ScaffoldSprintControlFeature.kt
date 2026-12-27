/*
 * Ported 1:1 for Dimasik (glear) from LiquidBounce scaffold features/ScaffoldSprintControlFeature.kt.
 *
 * glear seams:
 *  - LB ToggleableValueGroup(ModuleScaffold, "SprintControl", false) + enumChoice children →
 *    glear BooleanSetting/ModeSetting registered by the module (parent is the module itself,
 *    plan §5.2); SprintMode enum → ModeSetting tags in the LB enum order, default DoNotChange.
 *  - LB SprintEvent (INPUT/MOVEMENT_TICK/NETWORK sources) has no glear counterpart; the glear
 *    seam is the original ScaffoldMotion pattern: apply the Server mode to MovementInputEvent
 *    (INPUT+NETWORK) and the Client mode to the local sprint state in the world tick — the
 *    same two places glear's own scaffold used (plan §7: SprintStartEvent/CanStartSprintingEvent
 *    are consumed by other modules, this feature does not need them, §11).
 *  - allowOmnidirectionalSprint stays a public API for ModuleSprint (LB ModuleSprint:69);
 *    glear's ModuleSprint does not read it yet (§11).
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.features

import sg.ec.BooleanSetting
import sg.ec.ModeSetting
import sg.ec.MovementInputEvent
import sg.ec.Module
import sg.ec.SettingOption
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.isMode

object ScaffoldSprintControlFeature {

    @JvmField
    val enabled: BooleanSetting = BooleanSetting("SprintControl", false)

    private fun mode(name: String): ModeSetting = ModeSetting(
        name, 0,
        SettingOption("DoNotChange"),
        SettingOption("ForceSprint"),
        SettingOption("ForceNoSprint"),
        SettingOption("NoSprintOnPlace"),
        SettingOption("NoSprintOnGround")
    )

    @JvmField
    val client: ModeSetting = mode("Client").visibleWhen(enabled::getValue)

    @JvmField
    val server: ModeSetting = mode("Server").visibleWhen(enabled::getValue)

    private var wasPlaced = false

    fun register(module: Module) {
        module.addSettings(enabled, client, server)
    }

    /**
     * We want to sprint omnidirectional because we are walking backwards or sideways to
     * place blocks (LB ModuleSprint consumer — glear ModuleSprint does not read it yet).
     */
    val allowOmnidirectionalSprint: Boolean
        get() = enabled.getValue() && client.isMode("ForceSprint")

    /** LB `SprintMode` selection shared by the client/server passes (glear ScaffoldMotion.sprinting). */
    private fun sprinting(mode: ModeSetting, original: Boolean, moving: Boolean, onGround: Boolean): Boolean {
        if (mode.isMode("ForceSprint") && moving) return true
        if (mode.isMode("ForceNoSprint") || mode.isMode("NoSprintOnPlace") && wasPlaced) return false
        return if (mode.isMode("NoSprintOnGround")) !onGround else original
    }

    /**
     * LB SprintEvent INPUT+NETWORK sources → glear ScaffoldMotion.input: the Server mode is
     * applied on top of the Client mode result on the movement-input event.
     */
    fun handleMoveInput(event: MovementInputEvent) {
        if (!enabled.getValue()) return

        val moving = event.forwardImpulse != 0f || event.leftImpulse != 0f
        val local = sprinting(client, event.isSprinting(), moving, player.onGround())
        event.setSprinting(sprinting(server, local, moving, player.onGround()))
    }

    /**
     * LB SprintEvent MOVEMENT_TICK source + the FIRST_PRIORITY wasPlaced reset → glear
     * ScaffoldMotion.tick: apply the Client mode to the local sprint state and clear the
     * placed flag at the start of every tick (before placement happens later in onTick).
     */
    fun handleWorldTick() {
        if (enabled.getValue() && !client.isMode("DoNotChange")) {
            val keyPresses = player.input?.keyPresses
            val moving = keyPresses != null && (keyPresses.forward() || keyPresses.backward() ||
                keyPresses.left() || keyPresses.right())
            player.setSprinting(sprinting(client, player.isSprinting(), moving, player.onGround()))
        }

        wasPlaced = false
    }

    fun onBlockPlacement() {
        wasPlaced = true
    }
}
