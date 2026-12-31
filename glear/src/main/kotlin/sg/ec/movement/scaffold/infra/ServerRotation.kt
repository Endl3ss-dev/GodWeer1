/*
 * glear adaptation of LiquidBounce RotationManager.serverRotation tracking.
 * Server-side look is observed from outgoing movement packets, same approach as
 * the original glear ScaffoldModule.serverYaw/serverPitch fields.
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original idea.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold.infra

/**
 * Last rotation that was sent to the server.
 *
 * The ScaffoldModule updates it from PacketSendObservedEvent (ServerboundMovePlayerPacket
 * with rotation), mirroring LiquidBounce RotationManager.actualServerRotation.
 * Until the first packet is observed the current player rotation is used.
 */
object ServerRotation {
    var known: Boolean = false
        private set
    var yaw: Float = 0f
        private set
    var pitch: Float = 0f
        private set

    fun update(yaw: Float, pitch: Float) {
        this.yaw = yaw
        this.pitch = pitch
        this.known = true
    }

    fun reset() {
        known = false
        yaw = 0f
        pitch = 0f
    }

    /** The rotation the server believes the player has, see LiquidBounce RotationManager.serverRotation */
    val rotation: Rotation
        get() = if (known) Rotation(yaw, pitch, true) else player.rotation
}
