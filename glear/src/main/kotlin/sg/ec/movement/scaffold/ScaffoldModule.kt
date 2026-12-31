/*
 * Ported for Dimasik (glear) from LiquidBounce ModuleScaffold.kt — core (phases 3+4):
 * tick, movement-input, rotation request flow, block placement, the Normal/Expand techniques
 * and the Down/Eagle/StabilizeMovement/Telly/HeadHitter features working end-to-end.
 *
 * Scope filters (plan §0): Technique = [Normal, Expand], Tower = [None] only,
 * movement correction = Silent only (no setting), Blink/Ceiling/Strafe/JumpStrafe not ported.
 *
 * glear seams:
 *  - phase 6: the old sg.ec.movement.ScaffoldModule is deleted, this class owns the name
 *    "Scaffold" (module name and ModuleRegistry field).
 *  - RotationManager.setRotationTarget/currentRotation/serverRotation → own RotationStrategy
 *    + RotationRequestManager (priority 40, plan §5.5); server look tracked from
 *    PacketSendObservedEvent into ServerRotation (§5.5).
 *  - LB RotationUpdateEvent moves into the world-tick handler; WorldChangeEvent becomes the
 *    world/owner identity check in the tick (plan §5.3).
 *  - waitTicks(delay) → cooldown counter (plan §5.3); Timer → TickRateScale.override(§5.8);
 *    doPlacement → glear interact()/BlockPlaceContext pattern (§5.7); PlacementRenderer →
 *    ScaffoldEffects (§5.8); Clicker → ScaffoldClicker (§5.8).
 *  - ScaffoldMovementPrediction branches (predicted pos / fall-off / onPlace) and
 *    SprintControl are phase 5; Blink/BlockCount hooks are removed (§6).
 *  - AngleSmooth/ResetThreshold/TicksUntilReset are not ported (§5.5): the strategy snaps
 *    through MouseSensitivityMath quantization; rotation request duration uses the glear
 *    default of 5 ticks.
 *
 * LiquidBounce (https://github.com/CCBlueX/LiquidBounce) — original code, GPL-3.0.
 *
 * This file is part of Dimasik (glear).
 */
package sg.ec.movement.scaffold

import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.util.Mth
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket
import net.minecraft.network.protocol.game.ServerboundSwingPacket
import net.minecraft.world.InteractionHand
import net.minecraft.world.entity.Pose
import net.minecraft.world.item.BlockItem
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items
import net.minecraft.world.item.context.BlockPlaceContext
import net.minecraft.world.item.context.UseOnContext
import net.minecraft.world.phys.BlockHitResult
import net.minecraft.world.phys.HitResult
import org.joml.Vector2f
import sg.ec.BooleanSetting
import sg.ec.BotWorldContexts
import sg.ec.ClientWorldTickEvent
import sg.ec.DimasikClient
import sg.ec.EventListener
import sg.ec.FlightMovementHelper
import sg.ec.MinMaxSetting
import sg.ec.ModeSetting
import sg.ec.Module
import sg.ec.ModuleCategory
import sg.ec.MouseSensitivityMath
import sg.ec.MovementInputEvent
import sg.ec.PacketSendObservedEvent
import sg.ec.PlayerAfterJumpEvent
import sg.ec.RotationRequestManager
import sg.ec.RotationStrategy
import sg.ec.SettingOption
import sg.ec.SliderSetting
import sg.ec.TickRateScale
import sg.ec.WorldRenderEvent
import sg.ec.movement.ScaffoldClicker
import sg.ec.movement.ScaffoldSettings
import sg.ec.movement.ScaffoldEffects
import sg.ec.movement.scaffold.features.ScaffoldAccelerationFeature
import sg.ec.movement.scaffold.features.ScaffoldAutoBlockFeature
import sg.ec.movement.scaffold.features.ScaffoldHeadHitterFeature
import sg.ec.movement.scaffold.features.ScaffoldMovementPrediction
import sg.ec.movement.scaffold.features.ScaffoldSpeedLimiterFeature
import sg.ec.movement.scaffold.features.ScaffoldSprintControlFeature
import sg.ec.movement.scaffold.techniques.normal.ScaffoldDownFeature
import sg.ec.movement.scaffold.techniques.normal.ScaffoldEagleFeature
import sg.ec.movement.scaffold.techniques.normal.ScaffoldStabilizeMovementFeature
import sg.ec.movement.scaffold.techniques.normal.ScaffoldTellyFeature
import sg.ec.movement.scaffold.infra.EventPriorityConvention
import sg.ec.movement.scaffold.infra.PreferAverageHardBlocks
import sg.ec.movement.scaffold.infra.PreferFavourableBlocks
import sg.ec.movement.scaffold.infra.PreferFullCubeBlocks
import sg.ec.movement.scaffold.infra.PreferSolidBlocks
import sg.ec.movement.scaffold.infra.PreferStackSize
import sg.ec.movement.scaffold.infra.PreferWalkableBlocks
import sg.ec.movement.scaffold.infra.Rotation
import sg.ec.movement.scaffold.infra.ServerRotation
import sg.ec.movement.scaffold.infra.SilentHotbar
import sg.ec.movement.scaffold.infra.ComparatorChain
import sg.ec.movement.scaffold.infra.DirectionalInput
import sg.ec.movement.scaffold.infra.mc
import sg.ec.movement.scaffold.infra.copy
import sg.ec.movement.scaffold.infra.minus
import sg.ec.movement.scaffold.infra.player
import sg.ec.movement.scaffold.infra.targetfinding.BlockPlacementTarget
import sg.ec.movement.scaffold.infra.moving
import sg.ec.movement.scaffold.infra.rotation
import sg.ec.movement.scaffold.infra.withFixedYaw
import kotlin.math.abs
import sg.ec.movement.scaffold.infra.isMode

class ScaffoldModule : Module("Scaffold", "Строительство мостов и башен", ModuleCategory.MOVEMENT) {

    // --- Delay / MinDist / Timer (LB intRange/int/float → glear MinMaxSetting/SliderSetting) ---

    private val delay = SliderSetting("Delay Min", 0f, 0f, 40f).withStep(1f)
    private val delayMax = SliderSetting("Delay Max", 0f, 0f, 40f).withStep(1f).minimumFrom(delay)
    private val minDist = SliderSetting("MinDist", 0f, 0f, .25f).withStep(.01f)
    private val timer = SliderSetting("Timer", 1f, .01f, 10f).withStep(.01f)

    // --- Technique: scope = [Normal, Expand] only (GodBridge/Breezily excluded) ---

    internal val technique = ModeSetting(
        "Technique", 0,
        SettingOption("Normal"),
        SettingOption("Expand")
    )

    private val sameY = ModeSetting(
        "SameY", 0,
        SettingOption("Off"),
        SettingOption("On"),
        SettingOption("JumpKey"),
        SettingOption("Falling"),
        SettingOption("Hypixel")
    )

    /** Tower: scope = [None] only (Motion/Pulldown/Karhu/Vulcan/Hypixel excluded). */
    val towerMode = ModeSetting("Tower", 0, SettingOption("None"))

    /** None / Safe / OnEdge, default = Safe (LB choices index 1, see plan §5.9). */
    private val safeWalkMode = ModeSetting(
        "SafeWalk", 1,
        SettingOption("None"),
        SettingOption("Safe"),
        SettingOption("OnEdge")
    )

    // --- Rotation group (LB ScaffoldRotationValueGroup) ---

    private val considerInventory = BooleanSetting("ConsiderInventory", false)
    private val rotationTiming = ModeSetting(
        "RotationTiming", 0,
        SettingOption("Normal"),
        SettingOption("OnTick"),
        SettingOption("OnTickSnap")
    )

    private val swing = ModeSetting(
        "Swing", 0,
        SettingOption("DoNotHide"),
        SettingOption("HideForBoth"),
        SettingOption("HideForClient"),
        SettingOption("HideForServer")
    )

    // --- SimulatePlacementAttempts (LB ToggleableValueGroup → BooleanSetting + child) ---

    private val simulate = BooleanSetting("SimulatePlacementAttempts", false)
    private val failedOnly = BooleanSetting("FailedAttemptsOnly", true).visibleWhen(simulate::getValue)

    private val autoSpeed = BooleanSetting("AutoSpeed", false)
    private val ledge = BooleanSetting("Ledge", true)

    // --- Components (declared before init: Kotlin initializes fields in declaration order) ---

    private val clicker = ScaffoldClicker()
    private val effects = ScaffoldEffects()

    init {
        addSettings(MinMaxSetting("Delay", delay, delayMax), minDist, timer)
        addGroup("BlockItemSelection", ScaffoldBlockItemSelection.disallowed, ScaffoldBlockItemSelection.unfavorable)
        addSettings(ScaffoldAutoBlockFeature.enabled, ScaffoldAutoBlockFeature.alwaysHoldBlock,
            ScaffoldAutoBlockFeature.slotResetDelay, ScaffoldAutoBlockFeature.doNotUseBelowCount)
        addSettings(technique, ScaffoldNormalTechnique.aim, ScaffoldNormalTechnique.requiresSight)
        addSettings(sameY)
        addSettings(towerMode)
        addSettings(safeWalkMode)
        addSettings(considerInventory, rotationTiming)
        addSettings(swing)
        addSettings(simulate, failedOnly)
        addSettings(autoSpeed, ledge)
        // Phase 4 features (LB ToggleableValueGroups) — each registers its own settings.
        ScaffoldExpandTechnique.register(this)
        ScaffoldDownFeature.register(this)
        ScaffoldEagleFeature.register(this)
        ScaffoldStabilizeMovementFeature.register(this)
        ScaffoldTellyFeature.register(this)
        ScaffoldHeadHitterFeature.register(this)
        // Phase 5 features (LB ToggleableValueGroups with the module as parent).
        ScaffoldAccelerationFeature.register(this)
        ScaffoldSpeedLimiterFeature.register(this)
        ScaffoldSprintControlFeature.register(this)
        ScaffoldMovementPrediction.register(this)
        effects.register(this)
        clicker.register(this, simulate)
    }

    // --- State (LB ModuleScaffold fields) ---

    private var placementY = 0
    private var forceSneak = 0
    private var startY = 0
    private var jumps = 0
    private var cooldown = 0
    private var wasTowering = false
    private var moveFixActive = false

    /**
     * glear seam of LB `LocalPlayer.airTicks` (LocalPlayerAddition mixin, plan §5.9): the
     * counter ticks only while this module is enabled — a small semantic gap vs LB, see §11.
     */
    internal var airTicks = 0
    private var moveFixViewYaw = 0f

    private var world: Any? = null
    private var owner: Any? = null

    var currentTarget: BlockPlacementTarget? = null
        private set

    var currentOptimalLine: sg.ec.movement.scaffold.infra.geometry.Line? = null
        private set

    var rawInput = sg.ec.movement.scaffold.infra.DirectionalInput.NONE
        private set

    /**
     * LB BLOCK_COMPARATOR_FOR_HOTBAR — same Prefer chain (plan §5.8).
     */
    private val blockComparatorForHotbar = ComparatorChain(
        PreferFavourableBlocks,
        PreferSolidBlocks,
        PreferFullCubeBlocks,
        PreferWalkableBlocks,
        PreferAverageHardBlocks(neutralRange = true),
        PreferStackSize.PREFER_MORE,
        PreferAverageHardBlocks(neutralRange = false),
    )

    // --- Rotation strategy (glear pattern of the old scaffold, plan §5.5) ---

    private val rotationStrategy = ScaffoldRotationStrategy()

    // --- Handlers (registration is automatic: Module.enable() calls EventBus.register(this)) ---

    private val handleMovementInput: EventListener<MovementInputEvent> = object : EventListener<MovementInputEvent> {
        override fun onEvent(event: MovementInputEvent) {
            currentOptimalLine = null
            val currentInput = directionalInputFrom(event)
            rawInput = currentInput

            if (currentInput == sg.ec.movement.scaffold.infra.DirectionalInput.NONE) {
                return
            }

            currentOptimalLine = ScaffoldMovementPlanner.getOptimalMovementLine(currentInput)
        }

        override fun getPriority(): Int = EventPriorityConvention.MODEL_STATE.toInt()
    }

    private val movementInputHandler: EventListener<MovementInputEvent> = object : EventListener<MovementInputEvent> {
        override fun onEvent(event: MovementInputEvent) {
            if (!isEnabled || !ready()) return

            if (forceSneak > 0) {
                event.setSneaking(true)
                forceSneak--
            }

            // Ledge feature - AutoJump and AutoSneak
            if (ledge.getValue()) {
                val technique = activeTechnique

                val ledgeAction = ledge(
                    this@ScaffoldModule,
                    currentTarget,
                    currentTargetRotation ?: player.rotation,
                    technique as? ScaffoldLedgeExtension
                )

                if (ledgeAction.jump) {
                    event.setJumping(true)
                }

                if (ledgeAction.stopInput) {
                    event.setForwardPressed(false)
                    event.setBackwardPressed(false)
                    event.setLeftPressed(false)
                    event.setRightPressed(false)
                }

                if (ledgeAction.stepBack) {
                    event.setForwardPressed(false)
                    event.setBackwardPressed(true)
                }

                if (ledgeAction.sneakTime > forceSneak) {
                    event.setSneaking(true)
                    forceSneak = ledgeAction.sneakTime
                }
            }

            // MovementCorrection = Silent only, always on while a rotation is managed (plan §5.6).
            if (moveFixActive && isRotationActive()) {
                FlightMovementHelper.method_37(event, referenceYaw())
            }

            // LB ScaffoldSpeedLimiterFeature (SAFETY_FEATURE) + ScaffoldSprintControlFeature
            // INPUT/NETWORK — glear seam: the ScaffoldMotion.input order (limiter, then sprint).
            ScaffoldSpeedLimiterFeature.handleMoveInput(event)
            ScaffoldSprintControlFeature.handleMoveInput(event)
        }

        override fun getPriority(): Int = EventPriorityConvention.SAFETY_FEATURE.toInt()
    }

    // --- Phase-4 feature handlers (LB group handlers, plan §7) ---

    /** LB ScaffoldDownFeature.handleMoveInput (OBJECTION_AGAINST_EVERYTHING, −100). */
    private val downInputHandler: EventListener<MovementInputEvent> = object : EventListener<MovementInputEvent> {
        override fun onEvent(event: MovementInputEvent) {
            if (!ready() || !technique.isMode("Normal")) return

            if (ScaffoldDownFeature.shouldFallOffBlock()) {
                event.setSneaking(false)
            }
        }

        override fun getPriority(): Int = EventPriorityConvention.OBJECTION_AGAINST_EVERYTHING.toInt()
    }

    /** LB ScaffoldEagleFeature.stateUpdateHandler (SAFETY_FEATURE, −50). */
    private val eagleInputHandler: EventListener<MovementInputEvent> = object : EventListener<MovementInputEvent> {
        override fun onEvent(event: MovementInputEvent) {
            if (!ready() || !technique.isMode("Normal")) return

            if (!event.isSneaking && ScaffoldEagleFeature.enabled.getValue() &&
                ScaffoldEagleFeature.shouldEagle(directionalInputFrom(event))
            ) {
                event.setSneaking(true)
            }
        }

        override fun getPriority(): Int = EventPriorityConvention.SAFETY_FEATURE.toInt()
    }

    /**
     * LB ScaffoldStabilizeMovementFeature.moveEvent (MODEL_STATE, −10). Declared after
     * handleMovementInput so the stable EventBus sort keeps LB's order at equal priority.
     */
    private val stabilizeInputHandler: EventListener<MovementInputEvent> = object : EventListener<MovementInputEvent> {
        override fun onEvent(event: MovementInputEvent) {
            if (!ready() || !technique.isMode("Normal")) return

            ScaffoldStabilizeMovementFeature.handleMoveInput(event, currentOptimalLine)
        }

        override fun getPriority(): Int = EventPriorityConvention.MODEL_STATE.toInt()
    }

    /** LB ScaffoldTellyFeature.movementInputHandler (default priority). */
    private val tellyMovementInputHandler: EventListener<MovementInputEvent> = object : EventListener<MovementInputEvent> {
        override fun onEvent(event: MovementInputEvent) {
            if (!ready() || !technique.isMode("Normal")) return

            ScaffoldTellyFeature.handleMoveInput(event, blockCount, currentTargetRotation != null)
        }
    }

    /** LB ScaffoldTellyFeature.afterJumpHandler — PlayerAfterJumpEvent (phase 4 seam). */
    private val tellyAfterJumpListener: EventListener<PlayerAfterJumpEvent> = EventListener { onAfterJump(it) }

    private fun onAfterJump(event: PlayerAfterJumpEvent) {
        if (!ready() || !technique.isMode("Normal")) return

        ScaffoldTellyFeature.handleAfterJump()
    }

    private val timerHandler: EventListener<ClientWorldTickEvent> = EventListener { onTimerTick(it) }

    private fun onTimerTick(event: ClientWorldTickEvent) {
        if (!ready()) return
        if (timer.getValue() != 1f) {
            TickRateScale.override(timer.getValue(), 60L)
        }
    }

    private val tickHandler: EventListener<ClientWorldTickEvent> = EventListener { onTick(it) }

    private val observedListener: EventListener<PacketSendObservedEvent> = EventListener { observed(it) }

    private val renderListener: EventListener<WorldRenderEvent> = EventListener { effects.draw(it) }

    private fun observed(event: PacketSendObservedEvent) {
        val packet = event.packet
        if (packet is ServerboundMovePlayerPacket && packet.hasRotation() &&
            mc.isSameThread && !BotWorldContexts.isBackgroundContext()
        ) {
            ServerRotation.update(packet.getYRot(0f), packet.getXRot(0f))
        }
    }

    // --- Lifecycle (LB onEnabled/onDisabled) ---

    override fun onEnable() {
        placementY = player.blockPosition().y - 1
        startY = player.blockPosition().y
        jumps = 2
        ScaffoldMovementPlanner.reset()
    }

    override fun onDisable() {
        reset()
    }

    private fun reset() {
        effects.reset(world === mc.level && owner === mc.player)
        clicker.reset()
        ServerRotation.reset()
        SilentHotbar.resetSlot(this)
        forceSneak = 0
        currentTarget = null
        releaseManagedRotation()
        cooldown = 0
        wasTowering = false
        ScaffoldMovementPlanner.reset()
        ScaffoldMovementPrediction.reset()
    }

    private fun ready(): Boolean = mc.player != null && mc.level != null && mc.gameMode != null && player.isAlive &&
        !player.isSpectator && (!considerInventory.getValue() || mc.gui.screen() == null)

    /**
     * glear PlayerMixin seam (plan §7 phase 4): LB's PlayerSafeWalkEvent handlers collapse
     * into this module-level check — Down turns safe-walk off so the player can drop to the
     * next block (LB ScaffoldDownFeature.handleSafeWalk).
     */
    fun safeWalk(): Boolean = isEnabled && !BotWorldContexts.isBackgroundContext() && ready() &&
        safeWalkMode.isMode("Safe") &&
        !(technique.isMode("Normal") && ScaffoldDownFeature.shouldFallOffBlock())

    // --- Active mode selection (LB activeTechnique/isTowering) ---

    private val activeTower: ScaffoldTower
        get() = when (towerMode.getSelectedOption().name) {
            ScaffoldTowerNone.name -> ScaffoldTowerNone
            // Scope: only "None" is ported (plan §0).
            else -> ScaffoldTowerNone
        }

    internal val isTowering: Boolean
        get() = if (activeTower !== ScaffoldTowerNone && mc.options.keyJump.isDown) {
            this.wasTowering = true
            true
        } else {
            false
        }

    private val activeTechnique: ScaffoldTechnique
        get() = if (isTowering) {
            ScaffoldNormalTechnique
        } else if (technique.isMode("Expand")) {
            ScaffoldExpandTechnique
        } else {
            ScaffoldNormalTechnique
        }

    // --- Rotation flow (LB RotationManager seams, plan §5.5) ---

    /** LB `RotationManager.currentRotation` — the managed target while our strategy is active. */
    private val currentTargetRotation: Rotation?
        get() = if (isRotationActive()) {
            rotationStrategy.managedRotation?.let { Rotation(it.x, it.y, true) }
        } else {
            null
        }

    private fun rotationRequests(): RotationRequestManager =
        DimasikClient.getInstance().managers.rotationRequests

    private fun isRotationActive(): Boolean = rotationRequests().activeStrategy === rotationStrategy

    /**
     * LB `RotationManager.setRotationTarget(..., priority = IMPORTANT_FOR_PLAYER_LIFE)` (40).
     * Returns true once the head actually points at the target (glear request pattern, §5.5).
     */
    private fun requestRotation(rotation: Rotation): Boolean {
        rotationStrategy.setTargetRotation(Vector2f(rotation.yaw, rotation.pitch))
        // LB parity: LB's RotationManager writes the player's actual view (visible rotation),
        // and MovementCorrection only fixes the walking direction. The old glear scaffold
        // defaulted to silent via ClientLock=false; the LB transfer must turn the camera
        // the way LB does, so the strategy is camera-unlocked for every request.
        rotationStrategy.setCameraUnlocked(true)

        val requests = rotationRequests()
        if (!requests.request(rotationStrategy, ROTATION_DURATION_TICKS, ROTATION_PRIORITY)) {
            return false
        }

        val yawError = abs(Rotation.angleDifference(rotation.yaw, player.yRot))
        val pitchError = abs(rotation.pitch - player.xRot)
        return yawError <= ARRIVAL_TOLERANCE && pitchError <= ARRIVAL_TOLERANCE
    }

    private fun releaseManagedRotation() {
        stopManagedRotation()
        moveFixActive = false
    }

    private fun stopManagedRotation() {
        val requests = rotationRequests()
        if (requests.activeStrategy !== rotationStrategy) {
            return
        }
        requests.cancel(rotationStrategy)
        DimasikClient.getInstance().services.requestedRotationService.releaseStrategy(rotationStrategy)
    }

    /** Yaw the player steers with while a silent correction is tied to the rotation (glear pattern). */
    private fun referenceYaw(): Float = if (moveFixActive) moveFixViewYaw else player.yRot

    // --- Main tick (LB rotationUpdateHandler + tickHandler, merged per plan §5.3) ---

    private fun onTick(event: ClientWorldTickEvent) {
        if (!ready()) {
            releaseManagedRotation()
            return
        }

        // World/owner change check replaces LB WorldChangeEvent (plan §5.3).
        if (world !== mc.level || owner !== mc.player) {
            releaseManagedRotation()
            reset()
            world = mc.level
            owner = mc.player
            startY = player.blockPosition().y
            placementY = startY - 1
        }

        // --- LB rotationUpdateHandler body (was RotationUpdateEvent) ---
        rotationUpdate()

        // LB ScaffoldTellyFeature gameHandler + ScaffoldHeadHitterFeature gameHandler run on
        // their own GameTickEvent handlers — before the module's cooldown early-return (phase 4).
        if (activeTechnique.isMode("Normal")) {
            ScaffoldTellyFeature.handleWorldTick()
            ScaffoldHeadHitterFeature.handleWorldTick()
        }

        // glear seam of LB LocalPlayer.airTicks (plan §5.9).
        airTicks = if (player.onGround()) 0 else airTicks + 1

        // LB ScaffoldAccelerationFeature gameHandler + ScaffoldSprintControlFeature tick
        // (MOVEMENT_TICK source and the FIRST_PRIORITY wasPlaced reset, phase 5).
        ScaffoldAccelerationFeature.handleWorldTick()
        ScaffoldSprintControlFeature.handleWorldTick()

        // waitTicks(currentDelay) → cooldown counter (plan §5.3).
        if (cooldown > 0) {
            cooldown--
            return
        }

        effects.tick()
        if (simulate.getValue()) clicker.tick()

        if (player.onGround()) {
            placementY = player.blockPosition().y - 1
            jumps++
            wasTowering = false
        }

        if (mc.options.keyJump.isDown) {
            startY = player.blockPosition().y
            jumps = 2
        }

        val target = currentTarget
        val technique = activeTechnique

        val currentRotation = (if ((rotationTiming.isMode("OnTick") || rotationTiming.isMode("OnTickSnap")) && target != null) {
            technique.getRotations(target) ?: (currentTargetRotation ?: player.rotation)
        } else {
            currentTargetRotation ?: player.rotation
        }).normalize()

        val currentCrosshairTarget = technique.getCrosshairTarget(target, currentRotation)
        val currentDelay = ScaffoldSettings.sample(delay, delayMax)

        var hasBlockInMainHand = isValidBlock(player.inventory.getItem(player.inventory.selectedSlot))
        val hasBlockInOffHand = isValidBlock(player.offhandItem)

        if (ScaffoldAutoBlockFeature.alwaysHoldBlock.getValue()) {
            hasBlockInMainHand = handleSilentBlockSelection(hasBlockInMainHand, hasBlockInOffHand)
        }

        // Prioritize by all means the main hand if it has a block (manual loop: hot path, §5.8).
        var suitableHand: InteractionHand? = null
        for (hand in InteractionHand.entries) {
            if (isValidBlock(player.getItemInHand(hand))) {
                suitableHand = hand
                break
            }
        }

        if (simulate.getValue() && simulatePlacementAttempts(currentCrosshairTarget, suitableHand) && player.moving) {
            val attempts = clicker.attempts()
            for (i in 0 until attempts) {
                clicker.clicked()
                val hand = suitableHand
                val crosshair = currentCrosshairTarget
                if (hand != null && crosshair != null && interact(hand, crosshair)) {
                    commonPlaceSucceed(crosshair.blockPos.relative(crosshair.direction))
                }
            }
        }

        if (target == null || currentCrosshairTarget == null) {
            return
        }

        // Does the crosshair target meet the requirements?
        if (!target.doesCrosshairTargetMatchRequirements(currentCrosshairTarget) ||
            !isValidCrosshairTarget(currentCrosshairTarget)
        ) {
            return
        }

        if (!ScaffoldAutoBlockFeature.alwaysHoldBlock.getValue()) {
            hasBlockInMainHand = handleSilentBlockSelection(hasBlockInMainHand, hasBlockInOffHand)
        }

        if (!hasBlockInMainHand && !hasBlockInOffHand) {
            return
        }

        val handToInteractWith = if (hasBlockInMainHand) InteractionHand.MAIN_HAND else InteractionHand.OFF_HAND
        var wasSuccessful = false

        if (rotationTiming.isMode("OnTick") || rotationTiming.isMode("OnTickSnap")) {
            // Check if server rotation matches the current rotation
            if (currentRotation != ServerRotation.rotation) {
                player.connection.send(
                    ServerboundMovePlayerPacket.PosRot(
                        player.x, player.y, player.z,
                        currentRotation.yaw, currentRotation.pitch,
                        player.onGround(),
                        player.horizontalCollision
                    )
                )
            }

            if (rotationTiming.isMode("OnTickSnap")) {
                if (!moveFixActive) {
                    moveFixViewYaw = referenceYaw()
                }
                moveFixActive = true
                requestRotation(currentRotation)
            }
        }

        // LB setRotationTarget in the NORMAL timing happens every tick via rotationUpdate();
        // engage the movement-correction capture here for the instant modes too (glear pattern).
        if (!rotationTiming.isMode("Normal") && !moveFixActive) {
            moveFixViewYaw = referenceYaw()
            moveFixActive = true
        }

        // Take the fall off position before placing the block (LB ModuleScaffold:612).
        val previousFallOffPos = currentOptimalLine?.let { ScaffoldMovementPrediction.getFallOffPositionOnLine(it) }

        // LB doPlacement → glear interact pattern (plan §5.7).
        if (interact(handToInteractWith, currentCrosshairTarget)) {
            commonPlaceSucceed(target.placedBlock)
            currentTarget = null
            wasSuccessful = true
        }

        if (rotationTiming.isMode("OnTick") && ServerRotation.rotation != player.rotation) {
            player.connection.send(
                ServerboundMovePlayerPacket.PosRot(
                    player.x, player.y, player.z, player.withFixedYaw(currentRotation), player.xRot, player.onGround(),
                    player.horizontalCollision
                )
            )
        }

        if (wasSuccessful) {
            ScaffoldMovementPrediction.onPlace(currentOptimalLine, previousFallOffPos)
            cooldown = currentDelay
        }
    }

    /**
     * LB rotationUpdateHandler body: finds the placement target and, in the Normal timing,
     * asks for the rotation before the block is placed (plan §5.3 — the event itself does
     * not exist in glear).
     */
    private fun rotationUpdate() {
        val technique = activeTechnique

        // LB bestStack: prefer a real hotbar block, fall back to a dummy stack.
        val blockInHotbar = findBestValidHotbarSlotForTarget()
        val bestStack = if (blockInHotbar == null) {
            ItemStack(Items.SANDSTONE, 64)
        } else {
            player.inventory.getItem(blockInHotbar)
        }

        val optimalLine = this.currentOptimalLine

        val predictedPos = ScaffoldMovementPrediction.getPredictedPlacementPos(optimalLine)
            ?: player.position()
        // LB: assume the crouching pose when eagle will be active at the predicted position.
        val predictedPose = if (ScaffoldEagleFeature.enabled.getValue() &&
            ScaffoldEagleFeature.shouldEagle(DirectionalInput(player.input))
        ) {
            Pose.CROUCHING
        } else {
            Pose.STANDING
        }

        val target = technique.findPlacementTarget(predictedPos, predictedPose, optimalLine, bestStack)
            .also { this.currentTarget = it }

        // Do not aim yet in SKIP mode, since we want to aim at the block only when we are about to place it
        if (rotationTiming.isMode("Normal")) {
            val rotation = technique.getRotations(target) ?: return

            requestRotation(rotation)
        }
    }

    // --- Movement input helpers (LB handleMovementInput seams) ---

    private fun directionalInputFrom(event: MovementInputEvent): sg.ec.movement.scaffold.infra.DirectionalInput =
        sg.ec.movement.scaffold.infra.DirectionalInput(
            event.isForwardPressed,
            event.isBackwardPressed,
            event.isLeftPressed,
            event.isRightPressed
        )

    // --- Placement (LB tick body helpers) ---

    private fun commonPlaceSucceed(placed: BlockPos) {
        ScaffoldMovementPlanner.trackPlacedBlock(placed)
        effects.placed(placed)
        ScaffoldEagleFeature.onBlockPlacement()
        ScaffoldSprintControlFeature.onBlockPlacement()
    }

    private fun interact(hand: InteractionHand, hit: BlockHitResult): Boolean {
        val context = BlockPlaceContext(player, hand, player.getItemInHand(hand), hit)
        if (!context.canPlace()) {
            return false
        }

        val result = mc.gameMode!!.useItemOn(player, hand, hit)
        if (result != null && result.consumesAction()) {
            swingHand(hand)
            return true
        }
        return false
    }

    private fun swingHand(hand: InteractionHand) {
        when (swing.getSelectedOption().name) {
            "DoNotHide" -> player.swing(hand)
            "HideForClient" -> player.connection.send(ServerboundSwingPacket(hand))
            "HideForServer" -> player.swing(hand, false)
            // "HideForBoth" — no swing at all.
        }
    }

    /** LB isValidBlock → shared block selection (ported ScaffoldBlockItemSelection). */
    private fun isValidBlock(stack: ItemStack?): Boolean = ScaffoldBlockItemSelection.isValidBlock(stack)

    val blockCount: Int
        get() {
            var total = if (isValidBlock(player.offhandItem)) player.offhandItem.count else 0
            if (ScaffoldAutoBlockFeature.enabled.getValue()) {
                val slots = findPlaceableSlots()
                for (i in slots.indices) {
                    total += slots[i].value.count
                }
            } else {
                val stack = player.inventory.getItem(player.inventory.selectedSlot)
                if (isValidBlock(stack)) total += stack.count
            }
            return total
        }

    private fun findPlaceableSlots(): List<IndexedValue<ItemStack>> {
        // Pre-sized list instead of LB buildList(9) (hot path, plan §5.8).
        val result = ArrayList<IndexedValue<ItemStack>>(9)
        for (i in 0..8) {
            val stack = player.inventory.getItem(i)
            if (isValidBlock(stack)) {
                result.add(IndexedValue(i, stack))
            }
        }
        return result
    }

    private fun findBestValidHotbarSlotForTarget(): Int? {
        val placeableSlots = findPlaceableSlots()
        val doNotUseBelowCount = ScaffoldAutoBlockFeature.doNotUseBelowCount.getValue().toInt()

        var best: IndexedValue<ItemStack>? = null
        var bestAbove: IndexedValue<ItemStack>? = null
        for (entry in placeableSlots) {
            if (entry.value.count > doNotUseBelowCount) {
                if (bestAbove == null || blockComparatorForHotbar.compare(entry.value, bestAbove.value) > 0) {
                    bestAbove = entry
                }
            }
            if (best == null || blockComparatorForHotbar.compare(entry.value, best.value) > 0) {
                best = entry
            }
        }

        return (bestAbove ?: best)?.index
    }

    internal fun isValidCrosshairTarget(rayTraceResult: BlockHitResult): Boolean {
        val diff = rayTraceResult.location - player.eyePosition

        val side = rayTraceResult.direction

        // Apply minDist
        if (side.axis != Direction.Axis.Y) {
            val dist = if (side == Direction.NORTH || side == Direction.SOUTH) diff.z else diff.x

            if (abs(dist) < minDist.getValue()) {
                return false
            }
        }

        return true
    }

    /**
     * LB getTargetedPosition — SameY/Hypixel/jump handling; Down and Ceiling branches are
     * phase 4 / excluded by scope (plan §0/§7).
     */
    fun getTargetedPosition(blockPos: BlockPos): BlockPos = when {
        isTowering || wasTowering -> activeTower.getTargetedPosition(blockPos)
        // LB `ScaffoldDownFeature.running && shouldGoDown` — running = group under Normal.
        technique.isMode("Normal") && ScaffoldDownFeature.shouldGoDown -> blockPos.offset(0, -2, 0)
        player.input.keyPresses.jump && (!player.moving || player.horizontalCollision) ->
            blockPos.offset(0, -1, 0)

        else -> getSameYTargetedBlockPos(blockPos) ?: blockPos.offset(0, -1, 0)
    }

    /** LB SameYMode enum lambdas, inlined as a when over the ModeSetting tags (plan §5.2). */
    private fun getSameYTargetedBlockPos(blockPos: BlockPos): BlockPos? = when (sameY.getSelectedOption().name) {
        "On" -> blockPos.copy(y = placementY)
        "JumpKey" -> if (mc.options.keyJump.isDown) null else blockPos.copy(y = placementY)
        "Falling" -> if (player.deltaMovement.y < 0.2) blockPos.copy(y = placementY) else null
        "Hypixel" -> {
            if (player.deltaMovement.y == -0.15233518685055708 && jumps >= 2) {
                jumps = 0
                blockPos.copy(y = startY)
            } else {
                blockPos.copy(y = startY - 1)
            }
        }
        else -> null
    }

    private fun simulatePlacementAttempts(
        hitResult: BlockHitResult?,
        suitableHand: InteractionHand?,
    ): Boolean {
        val hand = suitableHand ?: return false
        val stack = player.getItemInHand(hand)

        if (hitResult == null || !simulate.getValue()) {
            return false
        }

        if (hitResult.type != HitResult.Type.BLOCK) {
            return false
        }

        val context = UseOnContext(player, hand, hitResult)

        val canPlaceOnFace = (stack.item as BlockItem).getPlacementState(BlockPlaceContext(context)) != null

        return when {
            failedOnly.getValue() -> {
                !canPlaceOnFace
            }

            !sameY.isMode("Off") && (!sameY.isMode("JumpKey") || mc.options.keyJump.isDown) -> {
                context.clickedPos.y == placementY && (hitResult.direction != Direction.UP || !canPlaceOnFace)
            }

            else -> {
                val isTargetUnderPlayer = context.clickedPos.y <= player.blockY - 1
                val isTowering =
                    context.clickedPos.y == player.blockY - 1 &&
                        canPlaceOnFace &&
                        context.clickedFace == Direction.UP

                isTargetUnderPlayer && !isTowering
            }
        }
    }

    private fun handleSilentBlockSelection(hasBlockInMainHand: Boolean, hasBlockInOffHand: Boolean): Boolean {
        // Handle silent block selection
        if (ScaffoldAutoBlockFeature.enabled.getValue() && !hasBlockInMainHand && !hasBlockInOffHand) {
            val bestMainHandSlot = findBestValidHotbarSlotForTarget()

            if (bestMainHandSlot != null) {
                SilentHotbar.selectSlotSilently(
                    this, bestMainHandSlot,
                    ScaffoldAutoBlockFeature.slotResetDelay.getValue().toInt()
                )

                return true
            } else {
                SilentHotbar.resetSlot(this)
            }
        } else {
            SilentHotbar.resetSlot(this)
        }

        return hasBlockInMainHand
    }

    // --- Inner rotation strategy (glear pattern of the old scaffold, plan §5.5) ---

    private inner class ScaffoldRotationStrategy : RotationStrategy(null) {

        var managedRotation: Vector2f? = null

        fun setTargetRotation(rotation: Vector2f) {
            this.managedRotation = rotation
            this.targetPosition = if (mc.player != null) player.eyePosition.add(0.0, 0.0, 1.0E-4) else null
        }

        override fun getDesiredRotation(): Vector2f =
            this.managedRotation ?: super.getDesiredRotation()

        override fun step(current: Vector2f, target: Vector2f): Vector2f {
            // LB angle-smooth is not ported (plan §5.5): quantize the full delta through the
            // mouse gain like the glear scaffold strategy does without its smooth processors.
            val yawDelta = Mth.wrapDegrees(target.x - current.x)
            val pitchDelta = target.y - current.y
            val yaw = current.x + MouseSensitivityMath.quantizeCurrent(yawDelta)
            val pitch = Mth.clamp(
                current.y + MouseSensitivityMath.quantizeCurrent(pitchDelta),
                -90.0f, 90.0f
            )
            return Vector2f(yaw, pitch)
        }
    }

    private companion object {
        /** glear default TicksUntilReset (plan §5.5: the LB setting itself is not ported). */
        const val ROTATION_DURATION_TICKS = 5

        /** LB Priority.IMPORTANT_FOR_PLAYER_LIFE (plan §5.5). */
        const val ROTATION_PRIORITY = 40

        const val ARRIVAL_TOLERANCE = 2.0f
    }
}
