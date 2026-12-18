/*
 * This file is part of LiquidBounce (https://github.com/CCBlueX/LiquidBounce)
 *
 * Copyright (c) 2015-2026 CCBlueX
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
// Adapted from LiquidBounce ModuleScaffold.kt (752 lines), ported Kotlin -> Java 1:1
// with the glear subsystems of plan items A-H (techniques, features, towers, renderer,
// clicker, silent slot, rotation strategy). Plan: glear/docs/scaffold-port-plan.md I1-I7.
//
// [!] Suffix-less glear sliders: unit hints live in names only where LB used a suffix;
// config keys are the LB names.
package sg.ec.movement.scaffold;

import static sg.ec.MinecraftAccess.MC;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import sg.ec.BlockCountChangeEvent;
import sg.ec.BlockPlacement;
import sg.ec.BooleanSetting;
import sg.ec.ComparatorChain;
import sg.ec.DimasikClient;
import sg.ec.DirectionalInput;
import sg.ec.EventListener;
import sg.ec.ItemStackComparators;
import sg.ec.MinMaxSetting;
import sg.ec.ModeSetting;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.MovementInputEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.PlayerSafeWalkEvent;
import sg.ec.Rotation;
import sg.ec.RotationUpdateEvent;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;
import sg.ec.SliderValueType;
import sg.ec.SwingMode;
import sg.ec.TimerRequests;
import sg.ec.blockfind.BlockPlacementTarget;
import sg.ec.math.Line;
import sg.ec.movement.ScaffoldSilentSlot;
import sg.ec.movement.SpeedModule;
import sg.ec.movement.scaffold.feature.LedgeAction;
import sg.ec.movement.scaffold.feature.ScaffoldAccelerationFeature;
import sg.ec.movement.scaffold.feature.ScaffoldAutoBlockFeature;
import sg.ec.movement.scaffold.feature.ScaffoldBlinkFeature;
import sg.ec.movement.scaffold.feature.ScaffoldCeilingFeature;
import sg.ec.movement.scaffold.feature.ScaffoldHeadHitterFeature;
import sg.ec.movement.scaffold.feature.ScaffoldJumpStrafe;
import sg.ec.movement.scaffold.feature.ScaffoldLedgeExtension;
import sg.ec.movement.scaffold.feature.ScaffoldLedgeFeature;
import sg.ec.movement.scaffold.feature.ScaffoldSpeedLimiterFeature;
import sg.ec.movement.scaffold.feature.ScaffoldSprintControlFeature;
import sg.ec.movement.scaffold.feature.ScaffoldStrafeFeature;
import sg.ec.movement.scaffold.technique.ScaffoldBreezilyTechnique;
import sg.ec.movement.scaffold.technique.ScaffoldExpandTechnique;
import sg.ec.movement.scaffold.technique.ScaffoldGodBridgeTechnique;
import sg.ec.movement.scaffold.technique.ScaffoldNormalTechnique;
import sg.ec.movement.scaffold.technique.ScaffoldTechnique;
import sg.ec.movement.scaffold.technique.normal.ScaffoldDownFeature;
import sg.ec.movement.scaffold.technique.normal.ScaffoldEagleFeature;
import sg.ec.movement.scaffold.technique.normal.ScaffoldStabilizeMovementFeature;
import sg.ec.movement.scaffold.technique.normal.ScaffoldTellyFeature;
import sg.ec.movement.scaffold.tower.ScaffoldTower;
import sg.ec.movement.scaffold.tower.ScaffoldTowerHypixel;
import sg.ec.movement.scaffold.tower.ScaffoldTowerKarhu;
import sg.ec.movement.scaffold.tower.ScaffoldTowerMotion;
import sg.ec.movement.scaffold.tower.ScaffoldTowerNone;
import sg.ec.movement.scaffold.tower.ScaffoldTowerPulldown;
import sg.ec.movement.scaffold.tower.ScaffoldTowerVulcan;

/**
 * LB {@code ModuleScaffold} — main scaffold module (plan items I1-I7).
 *
 * <p>Wiring (I2): settings are registered in the constructor (glear idiom — config
 * works while disabled); event listeners are picked up by {@code Module.enable()}
 * through the EventBus declared-field scan; feature/tower/renderer listener
 * registrations happen in {@link #onEnable()} and are released in {@link #onDisable()}.</p>
 */
public final class ScaffoldModule extends Module {

   /** Single instance: the registry constructs it, forward-refs read it (plan K1). */
   public static ScaffoldModule INSTANCE;

   // ---- Shared static state (I1 contracts, read by F/G/H techniques) --------

   /** LB {@code blockCount} — refreshed at the top of the tick/rotation phases. */
   public static int blockCount;
   /** LB {@code isTowering} — jump held while a non-None tower mode is selected. */
   public static boolean isTowering;
   /** LB {@code wasTowering} — sticky until the player stands on ground again. */
   private static boolean wasTowering;
   /** LB {@code rawInput} — the movement input captured this tick (I4). */
   public static DirectionalInput rawInput = DirectionalInput.NONE;
   /** LB {@code currentOptimalLine} — planner line for this tick, null when none. */
   public static Line currentOptimalLine;
   /**
    * LB {@code NoFallBlink.waitUntilGround} — glear NoFall has no Blink mode, so the
    * flag lives here (plan §4); set during the rotation phase, cleared on reset [!].
    */
   public static volatile boolean waitUntilGround;

   /** Rotation strategy handed to the request manager (I3/I5, F10 contract). */
   private static ScaffoldRotationStrategy rotationStrategy;

   // ---- Core settings (I1, LB order) ---------------------------------------

   private static final MinMaxSetting DELAY = new MinMaxSetting("Delay",
      new SliderSetting("Delay Min", 0, 0, 40).withStep(1).withValueType(SliderValueType.INTEGER),
      new SliderSetting("Delay Max", 0, 0, 40).withStep(1).withValueType(SliderValueType.INTEGER));
   private static final SliderSetting MIN_DIST = new SliderSetting("MinDist", 0, 0, 0.25f).withStep(0.01f);
   private static final SliderSetting TIMER = new SliderSetting("Timer", 1, 0.01f, 10).withStep(0.01f);

   private static final ModeSetting TECHNIQUE = new ModeSetting("Technique", 0,
      new SettingOption(ScaffoldNormalTechnique.INSTANCE.getName()),
      new SettingOption(ScaffoldExpandTechnique.INSTANCE.getName()),
      new SettingOption(ScaffoldGodBridgeTechnique.INSTANCE.getName()),
      new SettingOption(ScaffoldBreezilyTechnique.INSTANCE.getName()));

   private static final ModeSetting SAME_Y = new ModeSetting("SameY", 0,
      new SettingOption("Off"), new SettingOption("On"), new SettingOption("JumpKey"),
      new SettingOption("Falling"), new SettingOption("Hypixel"));

   /** Read by {@link ScaffoldTower#isTowerSelected(String)} (H contract). */
   public static final ModeSetting TOWER_MODE = new ModeSetting("Tower", 0,
      new SettingOption("None"), new SettingOption("Motion"), new SettingOption("Pulldown"),
      new SettingOption("Karhu"), new SettingOption("Vulcan"), new SettingOption("Hypixel"));

   /**
    * LB {@code safeWalkMode = choices("SafeWalk", 1, ModuleSafeWalk::safeWalkChoices)} —
    * glear has no SafeWalk module; plan §4 maps it to a boolean plus the A11.4
    * {@code PlayerSafeWalkEvent} hook (wired in K3) [!].
    */
   private final BooleanSetting safeWalk = new BooleanSetting("SafeWalk", false);

   /** LB {@code tree(ScaffoldRotationValueGroup)} toggle (I1). */
   private final BooleanSetting rotationsEnabled = new BooleanSetting("Rotations", true);

   private final ModeSetting swing = new ModeSetting("Swing", 0,
      new SettingOption(SwingMode.DO_NOT_HIDE.getTag()),
      new SettingOption(SwingMode.HIDE_BOTH.getTag()),
      new SettingOption(SwingMode.HIDE_CLIENT.getTag()),
      new SettingOption(SwingMode.HIDE_SERVER.getTag()));

   private final BooleanSetting simulate = new BooleanSetting("SimulatePlacementAttempts", false);
   private final BooleanSetting failedOnly = new BooleanSetting("FailedAttemptsOnly", true)
      .visibleWhen(simulate::getValue);

   private final BooleanSetting autoSpeed = new BooleanSetting("AutoSpeed", false);
   private final BooleanSetting ledge = new BooleanSetting("Ledge", true);

   // ---- Subsystem instances -------------------------------------------------

   private final ScaffoldClicker simulateClicker = new ScaffoldClicker();

   // ---- Runtime state (I1) --------------------------------------------------

   private static int placementY;
   private static int startY;
   private static int jumps;
   private int forceSneak;
   /** waitTicks(currentDelay) state machine (plan §3, I5). */
   private int ticksUntilDelay;
   private net.minecraft.world.level.block.Block nextBlock;
   private BlockPlacementTarget currentTarget;
   private boolean ownsSpeed;
   private Object world;
   private static boolean rendererRegistered;

   // ---- Event listeners (I3-I5/I7; priorities from plan §3) -----------------

   private final EventListener<RotationUpdateEvent> rotationUpdateListener = this::onRotationUpdate;
   private final EventListener<PlayerTickEvent> timerListener = new EventListener<>() {
      @Override
      public void onEvent(PlayerTickEvent event) {
         ScaffoldModule.this.onTimerTick(event);
      }
   };
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<MovementInputEvent> handleMovementInputListener = new EventListener<>() {
      @Override
      public void onEvent(MovementInputEvent event) {
         ScaffoldModule.this.onHandleMovementInput(event);
      }

      @Override
      public int getPriority() {
         return 50; // LB EventPriorityConvention.MODEL_STATE
      }
   };
   private final EventListener<MovementInputEvent> movementInputListener = new EventListener<>() {
      @Override
      public void onEvent(MovementInputEvent event) {
         ScaffoldModule.this.onMovementInput(event);
      }

      @Override
      public int getPriority() {
         return 30; // LB EventPriorityConvention.SAFETY_FEATURE
      }
   };
   /**
    * K3 (plan §4): LB scaffold's SafeWalk mode ({@code event.isSafeWalk = true}) —
    * glear has no SafeWalk module, so the boolean toggle drives the A11.4 event
    * directly while the module runs [!].
    */
   private final EventListener<PlayerSafeWalkEvent> safeWalkListener = event -> {
      if (safeWalk.getValue()) {
         event.setSafeWalk(true);
      }
   };

   // ---- Construction (I1) ---------------------------------------------------

   public ScaffoldModule() {
      super("Scaffold", "Строительство мостов и башен", ModuleCategory.MOVEMENT);
      INSTANCE = this;
      rotationStrategy = new ScaffoldRotationStrategy();

      // LB init { tree(ScaffoldBlockItemSelection); tree(ScaffoldAutoBlockFeature);
      //           tree(ScaffoldMovementPrediction) } plus delay/minDist/timer above.
      addSettings(DELAY, MIN_DIST, TIMER);
      addSettings(ScaffoldBlockItemSelection.settings());
      addSettings(ScaffoldAutoBlockFeature.settings());
      addSettings(ScaffoldMovementPrediction.settings());

      addSettings(TECHNIQUE);
      addSettings(SAME_Y);
      addSettings(TOWER_MODE);
      addSettings(safeWalk);

      // LB tree(ScaffoldRotationValueGroup): toggle + A10 rotation children.
      addSettings(rotationsEnabled);
      rotationStrategy.register(this, rotationsEnabled);

      addSettings(swing);

      // LB tree(SimulatePlacementAttempts) with its inner Clicker.
      addSettings(simulate);
      simulateClicker.register(this, simulate);
      addSettings(failedOnly);

      // LB init tail trees.
      addSettings(ScaffoldSprintControlFeature.settings());
      addSettings(ScaffoldAccelerationFeature.settings());
      addSettings(ScaffoldStrafeFeature.settings());
      addSettings(ScaffoldJumpStrafe.settings());
      addSettings(ScaffoldSpeedLimiterFeature.settings());
      addSettings(ScaffoldBlinkFeature.settings());

      addSettings(autoSpeed, ledge);

      // LB tree(PlacementRenderer("Render", ...)).
      addSettings(ScaffoldRenderer.settings());

      // Techniques + normal-technique children + extra features (F stage arrays).
      addSettings(ScaffoldNormalTechnique.settings());
      addSettings(ScaffoldExpandTechnique.settings());
      addSettings(ScaffoldGodBridgeTechnique.settings());
      addSettings(ScaffoldBreezilyTechnique.settings());
      addSettings(ScaffoldDownFeature.settings());
      addSettings(ScaffoldEagleFeature.settings());
      addSettings(ScaffoldTellyFeature.settings());
      addSettings(ScaffoldStabilizeMovementFeature.settings());
      addSettings(ScaffoldCeilingFeature.settings());
      addSettings(ScaffoldHeadHitterFeature.settings());

      // Tower mode children (H stage arrays).
      addSettings(ScaffoldTowerMotion.settings());
      addSettings(ScaffoldTowerPulldown.settings());
      addSettings(ScaffoldTowerKarhu.settings());
   }

   // ---- Lifecycle (I2) ------------------------------------------------------

   @Override
   public void onEnable() {
      // LB onEnabled: placement Y is the Y coordinate of the block below the player.
      if (MC.player != null) {
         placementY = MC.player.blockPosition().getY() - 1;
         startY = MC.player.blockPosition().getY();
      } else {
         placementY = 0;
         startY = 0;
      }
      jumps = 2;
      ScaffoldMovementPlanner.reset();
      world = MC.level;

      if (!rendererRegistered) {
         // J1 contract: register once, never unregistered; guards inside the renderer
         // keep it inert while the module is off.
         ScaffoldRenderer.INSTANCE.registerListeners();
         rendererRegistered = true;
      }

      // F/G/H subsystem listeners (their own gates check module + settings state).
      ScaffoldNormalTechnique.INSTANCE.registerListeners();
      ScaffoldBreezilyTechnique.INSTANCE.registerListeners();
      ScaffoldDownFeature.INSTANCE.registerListeners();
      ScaffoldEagleFeature.INSTANCE.registerListeners();
      ScaffoldTellyFeature.INSTANCE.registerListeners();
      ScaffoldStabilizeMovementFeature.INSTANCE.registerListeners();
      ScaffoldJumpStrafe.INSTANCE.registerListeners();
      ScaffoldAccelerationFeature.INSTANCE.registerListeners();
      ScaffoldBlinkFeature.INSTANCE.registerListeners();
      ScaffoldHeadHitterFeature.INSTANCE.registerListeners();
      ScaffoldSpeedLimiterFeature.INSTANCE.registerListeners();
      ScaffoldSprintControlFeature.INSTANCE.registerListeners();
      ScaffoldStrafeFeature.INSTANCE.registerListeners();

      ScaffoldTowerMotion.INSTANCE.registerListeners();
      ScaffoldTowerPulldown.INSTANCE.registerListeners();
      ScaffoldTowerKarhu.INSTANCE.registerListeners();
      ScaffoldTowerVulcan.INSTANCE.registerListeners();
      ScaffoldTowerHypixel.INSTANCE.registerListeners();

      ScaffoldStrafeFeature.checkRunningState();
   }

   @Override
   public void onDisable() {
      reset();

      ScaffoldNormalTechnique.INSTANCE.unregisterListeners();
      ScaffoldBreezilyTechnique.INSTANCE.unregisterListeners();
      ScaffoldDownFeature.INSTANCE.unregisterListeners();
      ScaffoldEagleFeature.INSTANCE.unregisterListeners();
      ScaffoldTellyFeature.INSTANCE.unregisterListeners();
      ScaffoldStabilizeMovementFeature.INSTANCE.unregisterListeners();
      ScaffoldJumpStrafe.INSTANCE.unregisterListeners();
      ScaffoldAccelerationFeature.INSTANCE.unregisterListeners();
      ScaffoldBlinkFeature.INSTANCE.unregisterListeners();
      ScaffoldHeadHitterFeature.INSTANCE.unregisterListeners();
      ScaffoldSpeedLimiterFeature.INSTANCE.unregisterListeners();
      ScaffoldSprintControlFeature.INSTANCE.unregisterListeners();
      ScaffoldStrafeFeature.INSTANCE.unregisterListeners();

      ScaffoldTowerMotion.INSTANCE.unregisterListeners();
      ScaffoldTowerPulldown.INSTANCE.unregisterListeners();
      ScaffoldTowerKarhu.INSTANCE.unregisterListeners();
      ScaffoldTowerVulcan.INSTANCE.unregisterListeners();
      ScaffoldTowerHypixel.INSTANCE.unregisterListeners();

      ScaffoldStrafeFeature.checkRunningState();
      syncSpeed(false);
   }

   /** LB {@code reset()} (onDisabled + WorldChangeEvent). */
   private void reset() {
      waitUntilGround = false;
      ScaffoldMovementPlanner.reset();
      ScaffoldMovementPrediction.reset();
      ScaffoldSilentSlot.getInstance().resetSlot(this);
      nextBlock = null;
      updateRenderCount(null);
      forceSneak = 0;
      currentTarget = null;
      ticksUntilDelay = 0;
      ScaffoldRenderer.INSTANCE.clearSilently();
   }

   private void updateRenderCount(Integer count) {
      DimasikClient.getInstance().getEventBus().post(new BlockCountChangeEvent(nextBlock, count));
   }

   // ---- I3: rotation update phase (LB rotationUpdateHandler) ---------------

   private void onRotationUpdate(RotationUpdateEvent event) {
      waitUntilGround = true;
      refreshTowering();
      blockCount = computeBlockCount();

      final int blockInHotbar = findBestValidHotbarSlotForTarget();

      final ItemStack bestStack;
      if (blockInHotbar < 0) {
         nextBlock = null;
         bestStack = new ItemStack(Items.SANDSTONE, 64);
      } else {
         bestStack = MC.player.getInventory().getItem(blockInHotbar);
         nextBlock = blockOf(bestStack);
      }

      final Line optimalLine = currentOptimalLine;

      Vec3 predictedPos = ScaffoldMovementPrediction.getPredictedPlacementPos(optimalLine);
      if (predictedPos == null) {
         predictedPos = MC.player.position();
      }

      // Check if the player is probably going to sneak at the predicted position.
      final Pose predictedPose = ScaffoldEagleFeature.ENABLED.getValue()
         && ScaffoldEagleFeature.shouldEagle(rawInput)
         ? Pose.CROUCHING
         : Pose.STANDING;

      final ScaffoldTechnique technique = getActiveTechnique();

      currentTarget = technique.findPlacementTarget(predictedPos, predictedPose, optimalLine, bestStack);

      // Do not aim yet in SKIP mode — aim only when about to place (RotationTiming=Normal).
      if (rotationStrategy.getRotationTiming().is("Normal")) {
         final Rotation rotation = technique.getRotations(currentTarget);
         if (rotation == null) {
            return;
         }

         setRotationTarget(rotation);
      }
   }

   // ---- I4: input phase (LB handleMovementInput @ MODEL_STATE) -------------

   private void onHandleMovementInput(MovementInputEvent event) {
      currentOptimalLine = null;
      rawInput = new DirectionalInput(
         event.isForwardPressed(),
         event.isBackwardPressed(),
         event.isLeftPressed(),
         event.isRightPressed());

      if (rawInput.equals(DirectionalInput.NONE)) {
         return;
      }

      currentOptimalLine = ScaffoldMovementPlanner.getOptimalMovementLine(rawInput);
   }

   // ---- I4: input phase (LB movementInputHandler @ SAFETY_FEATURE) ----------

   private void onMovementInput(MovementInputEvent event) {
      if (forceSneak > 0) {
         event.setSneaking(true);
         forceSneak--;
      }

      // Ledge feature — AutoJump and AutoSneak.
      if (ledge.getValue()) {
         final ScaffoldTechnique technique = getActiveTechnique();
         final ScaffoldLedgeExtension extension =
            technique instanceof ScaffoldLedgeExtension ledgeExtension ? ledgeExtension : null;

         final LedgeAction ledgeAction = ScaffoldLedgeFeature.ledge(
            currentTarget,
            currentRotationOrPlayer(),
            extension);

         if (ledgeAction.jump()) {
            event.setJumping(true);
         }

         if (ledgeAction.stopInput()) {
            event.setForwardPressed(false);
            event.setBackwardPressed(false);
            event.setLeftPressed(false);
            event.setRightPressed(false);
         }

         if (ledgeAction.stepBack()) {
            event.setForwardPressed(false);
            event.setBackwardPressed(true);
         }

         if (ledgeAction.sneakTime() > forceSneak) {
            event.setSneaking(true);
            forceSneak = ledgeAction.sneakTime();
         }
      }
   }

   // ---- I7: timer phase (LB timerHandler on GameTickEvent) ------------------

   private void onTimerTick(PlayerTickEvent event) {
      if (TIMER.getValue() != 1.0f) {
         TimerRequests.request(TIMER.getValue(), TimerRequests.IMPORTANT_FOR_USAGE_1, this, 1);
      }
   }

   // ---- I5: main pipeline (LB tickHandler) ---------------------------------

   private void onPlayerTick(PlayerTickEvent event) {
      // World change comparison replaces LB WorldChangeEvent (plan §3).
      if (world != MC.level) {
         if (world != null) {
            reset();
         }
         world = MC.level;
      }

      if (MC.player == null || MC.level == null) {
         return;
      }

      // waitTicks(currentDelay) state machine: pause the whole pipeline (plan §3).
      if (ticksUntilDelay > 0) {
         ticksUntilDelay--;
         return;
      }

      refreshTowering();
      blockCount = computeBlockCount();
      updateRenderCount(blockCount);

      if (MC.player.onGround()) {
         // Placement Y is the Y coordinate of the block below the player.
         placementY = MC.player.blockPosition().getY() - 1;
         jumps++;
         wasTowering = false;
      }

      if (MC.options.keyJump.isDown()) {
         startY = MC.player.blockPosition().getY();
         jumps = 2;
      }

      syncSpeed(autoSpeed.getValue());
      ScaffoldSilentSlot.getInstance().tick();
      if (simulate.getValue()) {
         simulateClicker.tick();
      }

      BlockPlacementTarget target = currentTarget;
      final ScaffoldTechnique technique = getActiveTechnique();

      final Rotation rawRotation;
      if ((rotationStrategy.getRotationTiming().is("OnTick")
         || rotationStrategy.getRotationTiming().is("OnTickSnap")) && target != null) {
         final Rotation placementRotation = technique.getRotations(target);
         rawRotation = placementRotation != null ? placementRotation : currentRotationOrPlayer();
      } else {
         rawRotation = currentRotationOrPlayer();
      }
      final Rotation currentRotation = rawRotation.normalize();

      final BlockHitResult currentCrosshairTarget = technique.getCrosshairTarget(target, currentRotation);
      final int currentDelay = (int) DELAY.sample();

      boolean hasBlockInMainHand = isValidBlock(MC.player.getInventory().getItem(
         MC.player.getInventory().getSelectedSlot()));
      final boolean hasBlockInOffHand = isValidBlock(MC.player.getOffhandItem());

      if (ScaffoldAutoBlockFeature.ALWAYS_HOLD_BLOCK.getValue()) {
         hasBlockInMainHand = handleSilentBlockSelection(hasBlockInMainHand, hasBlockInOffHand);
      }

      // Prioritize by all means the main hand if it has a block.
      InteractionHand suitableHand = null;
      for (InteractionHand hand : InteractionHand.values()) {
         if (isValidBlock(MC.player.getItemInHand(hand))) {
            suitableHand = hand;
            break;
         }
      }

      if (currentCrosshairTarget != null && simulatePlacementAttempts(currentCrosshairTarget, suitableHand)
         && isPlayerMoving() && simulateClicker.isClickTick()) {
         final BlockHitResult hit = currentCrosshairTarget;
         final InteractionHand hand = suitableHand;
         final Rotation placementRotation = currentRotation;
         simulateClicker.click(() -> {
            BlockPlacement.doPlacement(hit, placementRotation, hand, () -> {
               commonPlaceSucceed(BlockPlacement.targetBlockPos(hit));
               return true;
            }, () -> true, selectedSwingMode());
            return true;
         });
      }

      if (target == null || currentCrosshairTarget == null) {
         return;
      }

      // Does the crosshair target meet the requirements?
      if (!target.doesCrosshairTargetMatchRequirements(currentCrosshairTarget)
         || !isValidCrosshairTarget(currentCrosshairTarget)) {
         return;
      }

      if (!ScaffoldAutoBlockFeature.ALWAYS_HOLD_BLOCK.getValue()) {
         hasBlockInMainHand = handleSilentBlockSelection(hasBlockInMainHand, hasBlockInOffHand);
      }

      if (!hasBlockInMainHand && !hasBlockInOffHand) {
         return;
      }

      final InteractionHand handToInteractWith =
         hasBlockInMainHand ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
      final boolean[] wasSuccessful = {false};

      if (rotationStrategy.getRotationTiming().is("OnTick")
         || rotationStrategy.getRotationTiming().is("OnTickSnap")) {
         // LB: if (currentRotation != RotationManager.serverRotation) network.send(PosRot(...))
         // — A10 compares against the outgoing-state tracker internally.
         rotationStrategy.sendPlacementRotation(currentRotation);
      }

      if (rotationStrategy.getRotationTiming().is("OnTickSnap")) {
         setRotationTarget(currentRotation);
      }

      // Take the fall off position before placing the block.
      final Line optimalLine = currentOptimalLine;
      final Vec3 previousFallOffPos = optimalLine != null
         ? ScaffoldMovementPrediction.getFallOffPositionOnLine(optimalLine)
         : null;

      final BlockPlacementTarget placementTarget = target;
      BlockPlacement.doPlacement(currentCrosshairTarget, currentRotation, handToInteractWith, () -> {
         commonPlaceSucceed(placementTarget.placedBlock());
         currentTarget = null;
         wasSuccessful[0] = true;
         return true;
      }, () -> true, selectedSwingMode());

      if (rotationStrategy.getRotationTiming().is("OnTick")) {
         // Hand the player's real rotation back to the server after the placement.
         rotationStrategy.sendRestoredRotation(currentRotation);
      }

      if (wasSuccessful[0]) {
         ScaffoldMovementPrediction.onPlace(optimalLine, previousFallOffPos);

         // LB waitTicks(currentDelay) — coroutine suspension as a counter (plan §3).
         ticksUntilDelay = currentDelay;
      }
   }

   // ---- I6: helpers ---------------------------------------------------------

   private void commonPlaceSucceed(BlockPos placed) {
      ScaffoldMovementPlanner.trackPlacedBlock(placed);
      ScaffoldRenderer.INSTANCE.addBlock(placed);
      ScaffoldEagleFeature.onBlockPlacement();
      ScaffoldBlinkFeature.onBlockPlacement();
      ScaffoldSprintControlFeature.onBlockPlacement();
   }

   /**
    * LB {@code getTargetedPosition} — tower/down/ceiling/jump/sameY dispatch
    * (forward-ref contract of the F techniques).
    */
   public static BlockPos getTargetedPosition(BlockPos blockPos) {
      if (isTowering || wasTowering) {
         return getActiveTower().getTargetedPosition(blockPos);
      }

      if (ScaffoldDownFeature.ENABLED.getValue() && ScaffoldDownFeature.shouldGoDown()) {
         return blockPos.offset(0, -2, 0);
      }

      if (ScaffoldCeilingFeature.ENABLED.getValue() && ScaffoldCeilingFeature.canConstructCeiling()) {
         return blockPos.offset(0, 3, 0);
      }

      if (MC.options.keyJump.isDown() && (!isPlayerMoving() || MC.player.horizontalCollision)) {
         return blockPos.offset(0, -1, 0);
      }

      final BlockPos sameYPos = getSameYTargetedBlockPos(blockPos);
      return sameYPos != null ? sameYPos : blockPos.offset(0, -1, 0);
   }

   /** LB SameYMode enum — Java switch equivalent (plan I1). */
   private enum SameYMode {
      OFF, ON, JUMP_KEY, FALLING, HYPIXEL
   }

   private static SameYMode selectedSameYMode() {
      final SettingOption option = SAME_Y.getSelectedOption();
      final String name = option != null ? option.getName() : "Off";
      return switch (name) {
         case "On" -> SameYMode.ON;
         case "JumpKey" -> SameYMode.JUMP_KEY;
         case "Falling" -> SameYMode.FALLING;
         case "Hypixel" -> SameYMode.HYPIXEL;
         default -> SameYMode.OFF;
      };
   }

   /** LB {@code sameYMode.getTargetedBlockPos} — null means "no same-Y preference". */
   private static BlockPos getSameYTargetedBlockPos(BlockPos blockPos) {
      return switch (selectedSameYMode()) {
         case OFF -> null;
         case ON -> sameYPos(blockPos, placementY);
         case JUMP_KEY -> MC.options.keyJump.isDown() ? null : sameYPos(blockPos, placementY);
         case FALLING -> MC.player.getDeltaMovement().y < 0.2
            ? sameYPos(blockPos, placementY)
            : null;
         case HYPIXEL -> {
            if (MC.player.getDeltaMovement().y == -0.15233518685055708 && jumps >= 2) {
               jumps = 0;
               yield sameYPos(blockPos, startY);
            }
            yield sameYPos(blockPos, startY - 1);
         }
      };
   }

   private static BlockPos sameYPos(BlockPos blockPos, int y) {
      return new BlockPos(blockPos.getX(), y, blockPos.getZ());
   }

   /** LB {@code isValidCrosshairTarget} — minDist per horizontal axis. */
   public static boolean isValidCrosshairTarget(BlockHitResult rayTraceResult) {
      final Vec3 diff = rayTraceResult.getLocation().subtract(MC.player.getEyePosition());

      final Direction side = rayTraceResult.getDirection();

      // Apply minDist.
      if (side.getAxis() != Direction.Axis.Y) {
         final double dist = side == Direction.NORTH || side == Direction.SOUTH ? diff.z : diff.x;

         if (Math.abs(dist) < MIN_DIST.getValue()) {
            return false;
         }
      }

      return true;
   }

   /**
    * LB {@code simulatePlacementAttempts} — predicate deciding whether a simulated
    * click should run (LB split: predicate here, clicker.click in the pipeline).
    */
   private boolean simulatePlacementAttempts(BlockHitResult hitResult, InteractionHand suitableHand) {
      if (hitResult == null || !simulate.getValue()) {
         return false;
      }

      if (hitResult.getType() != HitResult.Type.BLOCK) {
         return false;
      }

      final ItemStack stack = suitableHand != null ? MC.player.getItemInHand(suitableHand) : null;
      if (stack == null || !(stack.getItem() instanceof BlockItem blockItem)) {
         return false;
      }

      final BlockPos clickedPos = hitResult.getBlockPos();
      // LB uses BlockItem.getPlacementState (protected in 26.2) — old glear used the
      // public Block.getStateForPlacement with the same context [!].
      final boolean canPlaceOnFace = blockItem.getBlock().getStateForPlacement(
         new BlockPlaceContext(MC.player, suitableHand, stack, hitResult)) != null;

      if (failedOnly.getValue()) {
         return !canPlaceOnFace;
      }

      if (selectedSameYMode() != SameYMode.OFF
         && (selectedSameYMode() != SameYMode.JUMP_KEY || MC.options.keyJump.isDown())) {
         return clickedPos.getY() == placementY
            && (hitResult.getDirection() != Direction.UP || !canPlaceOnFace);
      }

      final boolean isTargetUnderPlayer = clickedPos.getY() <= MC.player.blockPosition().getY() - 1;
      final boolean isToweringPlace = clickedPos.getY() == MC.player.blockPosition().getY() - 1
         && canPlaceOnFace
         && hitResult.getDirection() == Direction.UP;

      return isTargetUnderPlayer && !isToweringPlace;
   }

   /** LB {@code handleSilentBlockSelection}. */
   private boolean handleSilentBlockSelection(boolean hasBlockInMainHand, boolean hasBlockInOffHand) {
      // Handle silent block selection.
      if (ScaffoldAutoBlockFeature.ENABLED.getValue() && !hasBlockInMainHand && !hasBlockInOffHand) {
         final int bestMainHandSlot = findBestValidHotbarSlotForTarget();

         if (bestMainHandSlot >= 0) {
            ScaffoldSilentSlot.getInstance().selectSlotSilently(this, bestMainHandSlot,
               ScaffoldAutoBlockFeature.SLOT_RESET_DELAY.getValue().intValue());

            return true;
         }

         ScaffoldSilentSlot.getInstance().resetSlot(this);
      } else {
         ScaffoldSilentSlot.getInstance().resetSlot(this);
      }

      return hasBlockInMainHand;
   }

   /** LB {@code findPlaceableSlots()} — hotbar slots 0..8 with valid blocks. */
   private record PlaceableSlot(int slot, ItemStack stack) {
   }

   private static List<PlaceableSlot> findPlaceableSlots() {
      final List<PlaceableSlot> placeableSlots = new ArrayList<>(9);
      for (int i = 0; i < 9; i++) {
         final ItemStack stack = MC.player.getInventory().getItem(i);

         if (isValidBlock(stack)) {
            placeableSlots.add(new PlaceableSlot(i, stack));
         }
      }

      return placeableSlots;
   }

   /**
    * LB {@code BLOCK_COMPARATOR_FOR_HOTBAR} — value chain preferring solid, full-cube,
    * walkable, average-hard blocks, then larger stacks.
    */
   private static final Comparator<ItemStack> BLOCK_COMPARATOR_FOR_HOTBAR =
      new ComparatorChain<>(
         ItemStackComparators.PreferFavourableBlocks.INSTANCE,
         ItemStackComparators.PreferSolidBlocks.INSTANCE,
         ItemStackComparators.PreferFullCubeBlocks.INSTANCE,
         ItemStackComparators.PreferWalkableBlocks.INSTANCE,
         new ItemStackComparators.PreferAverageHardBlocks(true),
         ItemStackComparators.PreferStackSize.PREFER_MORE,
         new ItemStackComparators.PreferAverageHardBlocks(false));

   /** LB {@code BLOCK_COMPARATOR_FOR_INVENTORY} — same chain, smaller stacks win. */
   public static final Comparator<ItemStack> BLOCK_COMPARATOR_FOR_INVENTORY =
      new ComparatorChain<>(
         ItemStackComparators.PreferFavourableBlocks.INSTANCE,
         ItemStackComparators.PreferSolidBlocks.INSTANCE,
         ItemStackComparators.PreferFullCubeBlocks.INSTANCE,
         ItemStackComparators.PreferWalkableBlocks.INSTANCE,
         new ItemStackComparators.PreferAverageHardBlocks(true),
         ItemStackComparators.PreferStackSize.PREFER_FEWER,
         new ItemStackComparators.PreferAverageHardBlocks(false));

   /** LB {@code findBestValidHotbarSlotForTarget()} — -1 when nothing fits. */
   private static int findBestValidHotbarSlotForTarget() {
      final List<PlaceableSlot> placeableSlots = findPlaceableSlots();
      final float doNotUseBelowCount = ScaffoldAutoBlockFeature.DO_NOT_USE_BELOW_COUNT.getValue();

      PlaceableSlot best = placeableSlots.stream()
         .filter(slot -> slot.stack().getCount() > doNotUseBelowCount)
         .max((o1, o2) -> BLOCK_COMPARATOR_FOR_HOTBAR.compare(o1.stack(), o2.stack()))
         .orElse(null);

      if (best == null) {
         best = placeableSlots.stream()
            .max((o1, o2) -> BLOCK_COMPARATOR_FOR_HOTBAR.compare(o1.stack(), o2.stack()))
            .orElse(null);
      }

      return best != null ? best.slot() : -1;
   }

   /** LB {@code blockCount}: offhand + (autoBlock ? all placeable hotbar : selected). */
   private static int computeBlockCount() {
      final ItemStack offhand = MC.player.getOffhandItem();
      int total = isValidBlock(offhand) ? offhand.getCount() : 0;

      if (ScaffoldAutoBlockFeature.ENABLED.getValue()) {
         for (PlaceableSlot slot : findPlaceableSlots()) {
            total += slot.stack().getCount();
         }
      } else {
         final ItemStack selected = MC.player.getInventory().getItem(
            MC.player.getInventory().getSelectedSlot());
         if (isValidBlock(selected)) {
            total += selected.getCount();
         }
      }

      return total;
   }

   // ---- I7: autoSpeed -> SpeedModule (LB ModuleSpeed.running semantics) -----

   /**
    * Old-glear {@code syncSpeed}: keeps ModuleSpeed enabled while scaffold+autoSpeed
    * asks for it, releasing only what this module turned on. LB instead folds the
    * condition into {@code ModuleSpeed.running} (the module may stay visually off
    * while still acting) — documented deviation [!].
    */
   private void syncSpeed(boolean enabled) {
      final SpeedModule speed = DimasikClient.getInstance().getManagers().getModules().getSpeed();

      if (enabled && !speed.isEnabled()) {
         speed.enable();
         ownsSpeed = true;
      } else if (!enabled && ownsSpeed) {
         if (speed.isEnabled()) {
            speed.disable();
         }
         ownsSpeed = false;
      }
   }

   // ---- Shared small helpers ------------------------------------------------

   /**
    * LB {@code RotationManager.currentRotation ?: player.rotation} — the glear
    * applied rotation (RequestedRotationService) mirrors the smoothed current one.
    */
   private static Rotation currentRotationOrPlayer() {
      final Vector2f applied = DimasikClient.getInstance().getServices()
         .getRequestedRotationService().getAppliedRotation();
      return new Rotation(applied.x, applied.y);
   }

   /** LB {@code RotationManager.setRotationTarget} via the glear request manager. */
   private static boolean setRotationTarget(Rotation rotation) {
      if (rotation == null || rotationStrategy == null) {
         return false;
      }

      rotationStrategy.setTargetRotation(new Vector2f(rotation.yaw(), rotation.pitch()));
      return DimasikClient.getInstance().getManagers().getRotationRequests()
         .request(rotationStrategy, rotationStrategy.getRequestDuration(),
            ScaffoldRotationStrategy.ROTATION_PRIORITY);
   }

   /** LB {@code activeTechnique}: tower forces Normal, otherwise the chosen mode. */
   private static ScaffoldTechnique getActiveTechnique() {
      if (isTowering) {
         return ScaffoldNormalTechnique.INSTANCE;
      }

      final SettingOption option = TECHNIQUE.getSelectedOption();
      final String name = option != null ? option.getName() : "Normal";
      if (name.equals(ScaffoldExpandTechnique.INSTANCE.getName())) {
         return ScaffoldExpandTechnique.INSTANCE;
      }
      if (name.equals(ScaffoldGodBridgeTechnique.INSTANCE.getName())) {
         return ScaffoldGodBridgeTechnique.INSTANCE;
      }
      if (name.equals(ScaffoldBreezilyTechnique.INSTANCE.getName())) {
         return ScaffoldBreezilyTechnique.INSTANCE;
      }

      return ScaffoldNormalTechnique.INSTANCE;
   }

   /** LB {@code technique.activeMode == X} (F contract). */
   public static boolean isTechniqueSelected(ScaffoldTechnique technique) {
      return technique != null && technique == getActiveTechnique();
   }

   /** The tower instance selected in {@link #TOWER_MODE} (LB towerMode.activeMode). */
   private static ScaffoldTower getActiveTower() {
      final SettingOption option = TOWER_MODE.getSelectedOption();
      final String name = option != null ? option.getName() : "None";
      return switch (name) {
         case "Motion" -> ScaffoldTowerMotion.INSTANCE;
         case "Pulldown" -> ScaffoldTowerPulldown.INSTANCE;
         case "Karhu" -> ScaffoldTowerKarhu.INSTANCE;
         case "Vulcan" -> ScaffoldTowerVulcan.INSTANCE;
         case "Hypixel" -> ScaffoldTowerHypixel.INSTANCE;
         default -> ScaffoldTowerNone.INSTANCE;
      };
   }

   /**
    * LB {@code isTowering} getter with its {@code wasTowering} side effect — the glear
    * forward-refs read the static field, so every phase refreshes it first [!].
    */
   private static void refreshTowering() {
      isTowering = !TOWER_MODE.is("None") && MC.options.keyJump.isDown();
      if (isTowering) {
         wasTowering = true;
      }
   }

   /** LB {@code LocalPlayer.moving} = input.moveVector != Vec2.ZERO. */
   private static boolean isPlayerMoving() {
      return MC.player.input != null
         && !MC.player.input.getMoveVector().equals(Vec2.ZERO);
   }

   private static boolean isValidBlock(ItemStack stack) {
      return ScaffoldBlockItemSelection.isValidBlock(stack);
   }

   private static net.minecraft.world.level.block.Block blockOf(ItemStack stack) {
      return stack.getItem() instanceof BlockItem blockItem ? blockItem.getBlock() : null;
   }

   /** LB {@code swingMode} selection by config tag. */
   private SwingMode selectedSwingMode() {
      final SettingOption option = swing.getSelectedOption();
      final String name = option != null ? option.getName() : SwingMode.DO_NOT_HIDE.getTag();
      for (SwingMode mode : SwingMode.values()) {
         if (mode.getTag().equals(name)) {
            return mode;
         }
      }

      return SwingMode.DO_NOT_HIDE;
   }

   /** F10 contract: {@code ScaffoldModule.getRotationStrategy().calculateTicks(...)}. */
   public static ScaffoldRotationStrategy getRotationStrategy() {
      return rotationStrategy;
   }
}
