/*
 * Ported from LiquidBounce utils/client/SilentHotbar.kt.
 *
 * glear adaptation (seams, see plan §5.3/§5.7):
 *  - SelectHotbarSlotSilentlyEvent / WorldChangeEvent do not exist in glear — the cancel
 *    branch and the world-change reset are dropped;
 *  - LiquidBounce split clientside/serverside slots through three mixins
 *    (MixinMultiPlayerGameMode, MixinInventory, MixinItemInHandRenderer) which glear does
 *    not have. Here the slot switch follows the original glear ScaffoldModule pattern:
 *    inventory.setSelectedSlot + ServerboundSetCarriedItemPacket (selectBlock/restoreSlot,
 *    ScaffoldModule.java:652-669/710-728), so both sides see the new slot and the previous
 *    slot is restored after the reset delay;
 *  - tick comes from ClientWorldTickEvent (posted by MinecraftClientLifecycleHooksMixin).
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
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket
import net.minecraft.world.entity.player.Inventory
import sg.ec.ClientWorldTickEvent
import sg.ec.DimasikClient
import sg.ec.EventListener

/**
 * Manages things like [sg.ec.movement.scaffold.ScaffoldModule]'s silent mode.
 * Not thread safe, please only use this on the main-thread of minecraft
 */
object SilentHotbar {

    private var hotbarState: SilentHotbarState? = null
    private var ticksSinceLastUpdate: Int = 0
    private var owner: LocalPlayer? = null

    /**
     * Returns the slot that interactions would take place with.
     * glear seam: both sides track the same slot (no silent-hotbar mixins), so this is
     * the enforced slot while a request is active and the real selected slot otherwise.
     */
    val serversideSlot: Int
        get() = hotbarState?.enforcedHotbarSlot ?: mc.player?.inventory?.selectedSlot ?: 0

    val clientsideSlot: Int
        get() = hotbarState?.clientsideSlot ?: mc.player?.inventory?.selectedSlot ?: 0

    /**
     * Silently selects a main-hand hotbar slot for duration of [ticksUntilReset].
     * Offhand is ignored because it is not selected through held-item changes.
     *
     * @return `true` when the slot is selected or no selection is required, `false` when the request is cancelled
     */
    fun selectSlotSilently(requester: Any?, slot: Int, ticksUntilReset: Int): Boolean {
        require(Inventory.isHotbarSlot(slot)) { "Invalid hotbar slot: $slot" }

        val player = mc.player ?: return true
        val previousSlot = player.inventory.selectedSlot

        hotbarState = SilentHotbarState(slot, requester, ticksUntilReset, previousSlot)
        ticksSinceLastUpdate = 0
        owner = player

        // glear pattern: switch the client slot and tell the server (ScaffoldModule.selectBlock)
        player.inventory.selectedSlot = slot
        player.connection?.send(ServerboundSetCarriedItemPacket(slot))
        return true
    }

    fun resetSlot(requester: Any?) {
        if (hotbarState?.requester === requester) {
            restoreClientSlot()
            hotbarState = null
        }
    }

    fun isSlotModified() = hotbarState != null

    /**
     * Returns if the slot is currently getting modified by a given requester
     */
    fun isSlotModifiedBy(requester: Any?) = hotbarState?.requester === requester

    /** Restores the slot remembered before the silent selection (glear ScaffoldModule.restoreSlot). */
    private fun restoreClientSlot() {
        val state = hotbarState ?: return
        val player = mc.player ?: return

        if (player === owner && player.inventory.selectedSlot == state.enforcedHotbarSlot) {
            player.inventory.selectedSlot = state.clientsideSlot
            player.connection?.send(ServerboundSetCarriedItemPacket(state.clientsideSlot))
        }
    }

    private fun onTick(@Suppress("UNUSED_PARAMETER") event: ClientWorldTickEvent) {
        val hotbarState = hotbarState ?: return

        if (ticksSinceLastUpdate >= hotbarState.ticksUntilReset) {
            restoreClientSlot()
            this.hotbarState = null
            return
        }

        ticksSinceLastUpdate++
    }

    // LiquidBounce used handler<GameTickEvent>(priority = 1001)
    @Suppress("unused")
    private val tickHandler: EventListener<ClientWorldTickEvent> =
        object : EventListener<ClientWorldTickEvent> {
            override fun onEvent(event: ClientWorldTickEvent) = onTick(event)

            override fun getPriority() = 1001
        }

    init {
        DimasikClient.getInstance().eventBus.register(this)
    }
}

private class SilentHotbarState(
    val enforcedHotbarSlot: Int,
    val requester: Any?,
    val ticksUntilReset: Int,
    val clientsideSlot: Int
)
