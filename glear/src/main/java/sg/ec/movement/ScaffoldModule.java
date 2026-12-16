package sg.ec.movement;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import sg.ec.TextSetting;
import sg.ec.MinMaxSetting;
import sg.ec.WorldRenderEvent;
import sg.ec.PacketSendEvent;
import sg.ec.PacketSendObservedEvent;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.world.item.context.BlockPlaceContext;
import sg.ec.InputPredictor;
import sg.ec.PlayerJumpEvent;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import sg.ec.BooleanSetting;
import sg.ec.ClientWorldTickEvent;
import sg.ec.DimasikClient;
import sg.ec.EventListener;
import sg.ec.FlightMovementHelper;
import sg.ec.ModeSetting;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.MouseSensitivityMath;
import sg.ec.MovementInputEvent;
import sg.ec.RotationRequestManager;
import sg.ec.RotationStrategy;
import sg.ec.BotWorldContexts;
import sg.ec.TickRateScale;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;

// Scaffold adapted from LiquidBounce (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
// Uses the existing glear placement, hotbar and rotation adapters.
public final class ScaffoldModule extends Module {
   private static final int ROTATION_PRIORITY = 40;
   private static final double MAX_REACH = 4.5;

   /** Maximum angular step per rotation update (skycore "Smooth" 75 deg, "Linear" 35 deg). */
   private static final float SMOOTH_STEP = 75.0F;
   private static final float LINEAR_STEP = 35.0F;
   /** Tolerance used to decide a managed rotation has arrived (skycore used 2 deg). */
   private static final float ARRIVAL_TOLERANCE = 2.0F;


   private static final String MODULE_NAME = new String("Scaffold");
   private static final String MODULE_DESCRIPTION = "Строительство мостов и башен";
   private static final String ROTATE_NORMAL = "Normal", ROTATE_SMOOTH = "Smooth", ROTATE_LINEAR = "Linear", ROTATE_NONE = "None";
   private static final Direction[] FACES = Direction.values();
   private final ModeSetting technique = choice("Technique", "Normal", "Expand", "GodBridge", "Breezily");
   private final SliderSetting length = new SliderSetting("Length", 4, 1, 10).withStep(1).visibleWhen(() -> technique.is("Expand"));
   private final SliderSetting delay = new SliderSetting("Delay Min", 0, 0, 40).withStep(1);
   private final SliderSetting delayMax = new SliderSetting("Delay Max", 0, 0, 40).withStep(1).minimumFrom(delay);
   private final SliderSetting minDist = new SliderSetting("MinDist", 0, 0, .25f).withStep(.01f);
   private final SliderSetting timer = new SliderSetting("Timer", 1, .01f, 10).withStep(.01f);
   private final ModeSetting sameY = choice("SameY", "Off", "On", "JumpKey", "Falling", "Hypixel");
   private final BooleanSetting autoBlock = new BooleanSetting("AutoBlock", true);
   private final BooleanSetting always = new BooleanSetting("Always", false).visibleWhen(autoBlock::getValue);
   private final SliderSetting resetDelay = new SliderSetting("SlotResetDelay", 5, 0, 40).withStep(1).visibleWhen(autoBlock::getValue);
   private final SliderSetting reserve = new SliderSetting("DoNotUseBelowCount", 1, 0, 64).withStep(1).visibleWhen(autoBlock::getValue);
   private final BooleanSetting considerInventory = new BooleanSetting("ConsiderInventory", false);
   private final BooleanSetting down = new BooleanSetting("Down", false).visibleWhen(this::normal);
   private final BooleanSetting ceiling = new BooleanSetting("Ceiling", false).visibleWhen(this::normal);
   private final BooleanSetting requiresSight = new BooleanSetting("RequiresSight", false).visibleWhen(this::normal);
   private final ModeSetting rotate = choice("Rotations", ROTATE_NORMAL, ROTATE_SMOOTH, ROTATE_LINEAR, ROTATE_NONE);
   private final BooleanSetting clientLock = new BooleanSetting("ClientLock", false).visibleWhen(() -> !rotate.is(ROTATE_NONE));
   private final ModeSetting swing = choice("Swing", "DoNotHide", "HideForBoth", "HideForClient", "HideForServer");
   private final TextSetting disallowed = new TextSetting("Disallowed", "tnt,cobweb,nether_portal");
   private final TextSetting unfavorable = new TextSetting("Unfavorable", "crafting_table,jigsaw,smithing_table,fletching_table,enchanting_table,cauldron,magma_block");
   private final BooleanSetting autoSpeed = new BooleanSetting("AutoSpeed", false);
   private final ModeSetting timing = choice("RotationTiming", "Normal", "OnTick", "OnTickSnap");
   private final ModeSetting aim = choice("RotationMode", "Stabilized", "Center", "Random", "NearestRotation", "ReverseYaw", "DiagonalYaw", "AngleYaw", "EdgePoint").visibleWhen(this::normal);
   private final BooleanSetting simulate = new BooleanSetting("SimulatePlacementAttempts", false);
   private final BooleanSetting failedOnly = new BooleanSetting("FailedAttemptsOnly", true).visibleWhen(simulate::getValue);
   private final ScaffoldClicker clicker = new ScaffoldClicker();
   private boolean ownsSpeed;
   private final ScaffoldEffects effects = new ScaffoldEffects();
   private final EventListener<WorldRenderEvent> renderListener = effects::draw;
   private float serverYaw, serverPitch;
   private boolean serverLookKnown;
   private final EventListener<PacketSendObservedEvent> observedListener = this::observed;
   private final EventListener<PacketSendEvent> packetListener = this::packet;
   private final ScaffoldFaceTarget faceTarget = new ScaffoldFaceTarget();
   private PlacementTarget currentTarget;
   private final EventListener<PlayerJumpEvent> jumpListener = this::onJump;
   private final ScaffoldPlanner planner = new ScaffoldPlanner();
   private final ScaffoldTower tower = new ScaffoldTower();
   private final ScaffoldRotations rotations = new ScaffoldRotations();
   private final ScaffoldMotion motion = new ScaffoldMotion();
   private final ScaffoldBridge bridge = new ScaffoldBridge();
   private final double[] intent = new double[2];
   private Object world, owner;
   private int placementY, startY, jumps, cooldown, previousSlot = -1, selectedSlot = -1, restoreAt;
   private boolean towering, wasTowering;

   static ModeSetting choice(String name, String... labels) {
      SettingOption[] options = new SettingOption[labels.length];
      for (int i = 0; i < labels.length; i++) options[i] = new SettingOption(labels[i]);
      return new ModeSetting(name, options);
   }

   boolean normal() { return technique.is("Normal"); }
   boolean breezily() { return technique.is("Breezily"); }
   boolean godBridge() { return technique.is("GodBridge"); }

   private final RotationStrategy rotationStrategy;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;

   private boolean moveFixActive;
   private float moveFixViewYaw;

   public ScaffoldModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.rotationStrategy = new ScaffoldRotationStrategy();
      this.clientWorldTickEventListener = this::onWorldTick;
      this.movementInputEventListener = this::onMovementInput;
      this.rotationStrategy.setCaptureCameraOnActivation(true);
      addSettings(new MinMaxSetting("Delay", delay, delayMax), minDist, timer);
      addGroup("BlockItemSelection", disallowed, unfavorable);
      addSettings(autoBlock, always, resetDelay, reserve);
      planner.register(this);
      addSettings(technique, aim, requiresSight);
      bridge.register(this, down, planner.stabilize, ceiling);
      addSettings(sameY);
      tower.register(this);
      bridge.registerSafeWalk(this);
      addSettings(swing);
      rotations.register(this, rotate, clientLock, considerInventory, timing);
      motion.registerSprint(this);
      addSettings(simulate);
      clicker.register(this, simulate);
      addSettings(failedOnly);
      motion.register(this);
      effects.registerBlink(this);
      addSettings(autoSpeed, bridge.ledge);
      effects.register(this);
   }

   /** True while the glear FreeCam steers the camera instead of the player body. */
   private boolean isFreeCameraActive() {
      return DimasikClient.getInstance().getManagers().getModules().getFreeCam().ый();
   }

   @Override
   public void onEnable() {
      reset();
   }

   private void observed(PacketSendObservedEvent event) {
      if (event.packet() instanceof ServerboundMovePlayerPacket movement && movement.hasRotation()
         && MC.isSameThread() && !BotWorldContexts.isBackgroundContext()) {
         serverYaw = movement.getYRot(0);
         serverPitch = movement.getXRot(0);
         serverLookKnown = true;
      }
   }

   private void packet(PacketSendEvent event) {
      if (event.isCancelled() || MC.player == null || !MC.isSameThread() || BotWorldContexts.isBackgroundContext()) return;
      var outgoing = event.getPacket();
      if (towering && tower.mode.is("Vulcan") && MC.player.tickCount % 2 == 0 && movementIntent() == null
         && outgoing instanceof ServerboundMovePlayerPacket move && move.hasPosition()) {
         double x = move.getX(0)+.1, y = move.getY(0), z = move.getZ(0)+.1;
         outgoing = move.hasRotation() ? new PosRot(x,y,z,move.getYRot(0),move.getXRot(0),move.isOnGround(),move.horizontalCollision())
            : new ServerboundMovePlayerPacket.Pos(x,y,z,move.isOnGround(),move.horizontalCollision());
      }
      effects.packet(event, outgoing, towering);
      if (outgoing != event.getPacket() && !event.isCancelled()) {
         event.setCancelled(true);
         sg.ec.SilentPacketSender.sendSilently(outgoing);
      }
   }

   private void syncSpeed(boolean enabled) {
      SpeedModule speed = DimasikClient.getInstance().getManagers().getModules().getSpeed();
      if (enabled && !speed.isEnabled()) {
         speed.enable();
         ownsSpeed = true;
      } else if (!enabled && ownsSpeed) {
         if (speed.isEnabled()) speed.disable();
         ownsSpeed = false;
      }
   }

   private void reset() {
      effects.reset(world == MC.level && owner == MC.player);
      clicker.reset();
      serverLookKnown = false;
      if (ownsSpeed) syncSpeed(false);
      restoreSlot();
      world = owner = null;
      cooldown = jumps = 0;
      towering = wasTowering = moveFixActive = false;
      rotations.reset();
      motion.reset();
      tower.reset();
      bridge.reset();
      planner.reset();
      currentTarget = null;
   }

   @Override
   public void onDisable() {
      if (owner == MC.player && MC.player != null) motion.disable(MC.player);
      releaseManagedRotation();
      reset();
   }

   private boolean ready() {
      return MC.player != null && MC.level != null && MC.gameMode != null && MC.player.isAlive()
         && !MC.player.isSpectator() && (!considerInventory.getValue() || MC.gui.screen() == null);
   }

   private void onWorldTick(ClientWorldTickEvent event) {
      if (BotWorldContexts.isBackgroundContext()) return;
      if (!ready()) {
         releaseManagedRotation();
         reset();
         return;
      }
      if (world != MC.level || owner != MC.player) {
         releaseManagedRotation();
         reset();
         world = MC.level;
         owner = MC.player;
         startY = MC.player.blockPosition().getY();
         placementY = startY - 1;
      }
      effects.tick();
      if (simulate.getValue()) clicker.tick();
      syncSpeed(autoSpeed.getValue());
      if (previousSlot >= 0 && (!autoBlock.getValue() || MC.player.getInventory().getSelectedSlot() != selectedSlot
         || !always.getValue() && MC.player.tickCount >= restoreAt)) restoreSlot();
      if (timer.getValue() != 1f) TickRateScale.override(timer.getValue(), 60);
      if (MC.player.onGround()) {
         placementY = MC.player.blockPosition().getY() - 1;
         jumps++;
         wasTowering = false;
      }
      if (MC.options.keyJump.isDown()) {
         startY = MC.player.blockPosition().getY();
         jumps = 2;
      }
      int count = blockCount();
      towering = count > 0 && !tower.mode.is("None") && MC.options.keyJump.isDown();
      wasTowering |= towering;
      double[] direction = movementIntent();
      motion.tick(MC.player, direction);
      bridge.tick(MC.player);
      if (towering) {
         BlockPos below = MC.player.blockPosition().below();
         tower.tick(MC.player, validSupport(below) || validSupport(below.below()), direction != null);
      } else tower.reset();
      if (autoBlock.getValue() && always.getValue()) selectBlock();
      if (cooldown > 0 || count == 0 || MC.player.isUsingItem()) {
         if (cooldown > 0) cooldown--;
         currentTarget = null;
         releaseManagedRotation();
         return;
      }
      PlacementTarget target = findPlacementTarget();
      currentTarget = target;
      if (simulate.getValue() && direction != null) simulateAttempt();
      if ((normal() || towering) && bridge.pauseAim(towering)) {
         if (bridge.reverse() && !rotate.is(ROTATE_NONE)) {
            requestRotation(new Vector2f((float)Math.rint(referenceYaw()/45)*45, Math.max(45f, MC.player.getXRot())));
         } else releaseManagedRotation();
         return;
      }
      if (target == null) {
         releaseManagedRotation();
         return;
      }

      boolean instant = !timing.is("Normal") && !rotate.is(ROTATE_NONE);
      if (this.rotate.is(ROTATE_NONE) || instant && timing.is("OnTick")) {
         this.releaseManagedRotation();
      } else if (!instant) {
         if (!this.moveFixActive) {
            this.moveFixViewYaw = this.referenceYaw();
         }
         this.moveFixActive = true;
         if (!requestRotation(target.rotation())) {
            return;
         }
      }

      BlockHitResult crosshair = trace(MC.player.getEyePosition(), target.rotation());
      if (matches(target, crosshair)) {
         target = new PlacementTarget(crosshair, target.rotation(), target.placed(), target.minimumY());
      } else if (!descending() && (towering || !technique.is("Expand"))) return;
      if (!validDistance(target.hit(), MC.player.getEyePosition())) return;
      if (instant) {
         sendLook(target.rotation().x, target.rotation().y);
         if (timing.is("OnTickSnap")) requestRotation(target.rotation());
      }
      boolean placed;
      try {
         placed = placeBlock(target);
      } finally {
         if (instant && timing.is("OnTick")) {
            float fixedYaw = target.rotation().x + Mth.wrapDegrees(MC.player.getYRot()-target.rotation().x);
            sendLook(fixedYaw, MC.player.getXRot());
         }
      }
      if (placed) {
         placementSucceeded(target.placed());
         currentTarget = null;
         cooldown = ScaffoldBridge.sample(delay, delayMax);
      }
   }

   private void onJump(PlayerJumpEvent event) {
      if (!ready() || BotWorldContexts.isBackgroundContext()) return;
      bridge.jumped();
      tower.jumped(MC.player);
   }

   boolean hasRotation() { return rotationRequests().getActiveStrategy() != null; }

   private void placementSucceeded(BlockPos pos) {
      effects.placed(pos);
      motion.placed = true;
      bridge.placed();
      planner.placed(pos);
   }

   private void simulateAttempt() {
      int attempts = clicker.attempts();
      if (attempts == 0 || currentTarget == null) return;
      BlockHitResult hit = timing.is("Normal") && MC.hitResult instanceof BlockHitResult actual
         ? actual : trace(MC.player.getEyePosition(), currentTarget.rotation());
      if (hit.getType() != HitResult.Type.BLOCK) return;
      InteractionHand hand = isBuildingStack(MC.player.getMainHandItem()) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
      ItemStack stack = MC.player.getItemInHand(hand);
      if (!isBuildingStack(stack)) return;
      BlockPlaceContext context = new BlockPlaceContext(MC.player, hand, stack, hit);
      boolean possible = context.canPlace() && ((BlockItem)stack.getItem()).getBlock().getStateForPlacement(context) != null;
      int y = hit.getBlockPos().getY(), below = MC.player.blockPosition().getY()-1;
      boolean top = hit.getDirection() == Direction.UP;
      if (failedOnly.getValue()) {
         if (possible) return;
      } else if (!sameY.is("Off") && (!sameY.is("JumpKey") || MC.options.keyJump.isDown())) {
         if (y != placementY || top && possible) return;
      } else if (y > below || y == below && possible && top) return;
      for (int i=0; i<attempts && !stack.isEmpty(); i++) {
         clicker.clicked();
         if (MC.gameMode.useItemOn(MC.player, hand, hit).consumesAction()) {
            swingHand(hand);
            if (possible) placementSucceeded(context.getClickedPos());
         }
      }
   }

   private BlockHitResult trace(Vec3 eye, Vector2f rotation) {
      Vec3 end = eye.add(Vec3.directionFromRotation(rotation.y, rotation.x).scale(MC.player.blockInteractionRange()));
      return MC.level.clip(new ClipContext(eye, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, MC.player));
   }

   private static boolean matches(PlacementTarget target, BlockHitResult hit) {
      return hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(target.hit().getBlockPos())
         && hit.getDirection() == target.hit().getDirection() && hit.getLocation().y >= target.minimumY();
   }

   private boolean validDistance(BlockHitResult hit, Vec3 eye) {
      return switch (hit.getDirection()) {
         case NORTH, SOUTH -> Math.abs(eye.z-hit.getLocation().z) >= minDist.getValue();
         case EAST, WEST -> Math.abs(eye.x-hit.getLocation().x) >= minDist.getValue();
         default -> true;
      };
   }

   boolean needsLedgeAction() {
      if (currentTarget == null) return false;
      Vec3 eye = InputPredictor.simulateLocalPlayer(1).pos.add(0, MC.player.getEyePosition().y-MC.player.getY(), 0);
      BlockHitResult hit = trace(eye, currentTarget.rotation());
      return !matches(currentTarget, hit) || !validDistance(hit, eye);
   }

   private void sendLook(float yaw, float pitch) {
      if (serverLookKnown && Mth.wrapDegrees(serverYaw-yaw) == 0 && serverPitch == pitch) return;
      MC.player.connection.send(new PosRot(MC.player.getX(), MC.player.getY(), MC.player.getZ(), yaw, pitch,
         MC.player.onGround(), MC.player.horizontalCollision));
   }

   public boolean safeWalk() {
      return isEnabled() && bridge.safeWalk() && !BotWorldContexts.isBackgroundContext() && ready()
         && !(descending() && validSupport(MC.player.blockPosition().below().below()));
   }

   private boolean descending() {
      return normal() && down.getValue() && MC.options.keyShift.isDown() && !towering;
   }

   private void onMovementInput(MovementInputEvent event) {
      if (!isEnabled() || BotWorldContexts.isBackgroundContext() || !ready()) return;
      if (!towering && !descending()) bridge.input(this, event, blockCount(), movementIntent());
      if (!towering && normal() && !descending()) planner.stabilize(event, movementIntent(), referenceYaw());
      if (descending() && validSupport(MC.player.blockPosition().below().below())) event.setSneaking(false);
      if (moveFixActive && isRotationActive()) {
         if (rotations.correction.is("Silent")) FlightMovementHelper.method_37(event, referenceYaw());
         else if (rotations.correction.is("Off")) {
            double angle = Math.toRadians(referenceYaw()-MC.player.getYRot());
            float forward = event.getForwardImpulse(), left = event.getLeftImpulse();
            event.setForwardImpulse((float)(forward*Math.cos(angle)+left*Math.sin(angle)));
            event.setLeftImpulse((float)(left*Math.cos(angle)-forward*Math.sin(angle)));
         }
      }
      motion.input(MC.player, event);
   }

   /** Stops the managed rotation and the movement correction tied to it. */
   private void releaseManagedRotation() {
      this.stopManagedRotation();
      rotations.reset();
      this.moveFixActive = false;
   }

   /**
    * Yaw the player actually steers with: the free-camera yaw while a silent rotation is active,
    * the yaw captured when the rotation engaged while it is visible, and the plain player yaw
    * otherwise.
    */
   private float referenceYaw() {
      if (!this.clientLock.getValue() && this.isFreeCameraActive()) {
         return sg.ec.misc.FreeCamModule.гЙ();
      }

      return this.moveFixActive ? this.moveFixViewYaw : MC.player.getYRot();
   }

   /** World-space horizontal direction the player wants to move in, or null. */
   private double[] movementIntent() {
      Input input = MC.player.input != null ? MC.player.input.keyPresses : null;
      if (input != null && (input.forward() || input.backward() || input.left() || input.right())) {
         double forward = (input.forward() ? 1.0 : 0.0) - (input.backward() ? 1.0 : 0.0);
         double strafe = (input.left() ? 1.0 : 0.0) - (input.right() ? 1.0 : 0.0);
         double radians = Math.toRadians(this.referenceYaw());
         double facingX = -Math.sin(radians);
         double facingZ = Math.cos(radians);
         // Left of the facing direction: facing south (+Z) the left hand is east (+X).
         double leftX = facingZ;
         double leftZ = -facingX;
         intent[0] = forward * facingX + strafe * leftX;
         intent[1] = forward * facingZ + strafe * leftZ;
         return intent;
      }

      return null;
   }

   private int targetY(BlockPos pos) {
      int y = pos.getY() - 1;
      if (towering || wasTowering) return y;
      if (descending()) return y - 1;
      if (normal() && ceiling.getValue() && !MC.level.getBlockState(pos.below()).isAir()) return y + 4;
      if (MC.options.keyJump.isDown() && (movementIntent() == null || MC.player.horizontalCollision)) return y;
      if (sameY.is("On") || sameY.is("JumpKey") && !MC.options.keyJump.isDown()
         || sameY.is("Falling") && MC.player.getDeltaMovement().y < .2) return placementY;
      if (sameY.is("Hypixel")) {
         if (MC.player.getDeltaMovement().y == -.15233518685055708 && jumps >= 2) {
            jumps = 0;
            return startY;
         }
         return startY - 1;
      }
      return y;
   }

   private PlacementTarget findPlacementTarget() {
      BlockPos pos = MC.player.blockPosition();
      planner.begin();
      if (!towering && !descending()) pos = planner.predict(pos, movementIntent());
      int y = targetY(pos);
      int steps = !towering && technique.is("Expand") ? length.getValue().intValue() : 0;
      double yaw = Math.toRadians(referenceYaw());
      for (int i = 0; i <= steps; i++) {
         BlockPos target = new BlockPos(pos.getX() - (int)(Math.sin(yaw) * i), y, pos.getZ() + (int)(Math.cos(yaw) * i));
         PlacementTarget candidate = steps == 0 ? searchOffsets(target) : findSupport(target);
         if (candidate != null) return candidate;
      }
      return null;
   }

   private static final BlockPos[] NORMAL_OFFSETS = offsets(1), DOWN_OFFSETS = offsets(2);

   private static BlockPos[] offsets(int range) {
      int width = 2*range+1;
      BlockPos[] result = new BlockPos[2*width*width];
      int n = 0;
      for (int length=0; length<=2*range*range+1; length++) {
         for (int y=-1; y<=0; y++) for (int x=-range; x<=range; x++) for (int z=-range; z<=range; z++) {
            if (x*x+y*y+z*z == length) result[n++] = new BlockPos(x,y,z);
         }
      }
      return result;
   }

   private PlacementTarget searchOffsets(BlockPos origin) {
      if (!MC.level.getBlockState(origin).canBeReplaced()) return null;
      PlacementTarget best = null;
      double score = Double.POSITIVE_INFINITY;
      for (BlockPos offset : descending() ? DOWN_OFFSETS : NORMAL_OFFSETS) {
         BlockPos pos = origin.offset(offset.getX(), offset.getY(), offset.getZ());
         double distance = planner.priority(pos, normal() || towering);
         if (distance >= score) continue;
         PlacementTarget candidate = findSupport(pos);
         if (candidate != null) {
            best = candidate;
            score = distance;
         }
      }
      return best;
   }

   private PlacementTarget findSupport(BlockPos targetPos) {
      BlockState state = MC.level.getBlockState(targetPos);
      if (!state.canBeReplaced()) return null;
      if (rotate.is(ROTATE_NONE)) return findManualPlacementTarget(targetPos);
      boolean replace = !state.isAir() && state.getFluidState().isEmpty();
      Vec3 eye = new Vec3(planner.predictedX, MC.player.getEyePosition().y, planner.predictedZ);
      double reach = Math.min(MAX_REACH, MC.player.blockInteractionRange());
      boolean expand = !towering && technique.is("Expand");
      Direction bestFace = null;
      BlockPos support = null;
      double bestAngle = Double.POSITIVE_INFINITY;
      for (Direction face : FACES) {
         BlockPos pos = replace ? targetPos : targetPos.relative(face.getOpposite());
         if (!replace && MC.level.getBlockState(pos).canBeReplaced()) continue;
         Vec3 center = faceCentre(pos, face);
         if (!expand && !descending()) {
            double cosine = (eye.x-center.x)*face.getStepX() + (eye.y-center.y)*face.getStepY() + (eye.z-center.z)*face.getStepZ();
            if (cosine < 0) continue;
         }
         Vector2f look = lookAt(center, eye);
         double angle = Math.hypot(Mth.wrapDegrees(look.x-(serverLookKnown ? serverYaw : MC.player.getYRot())),
            look.y-(serverLookKnown ? serverPitch : MC.player.getXRot()));
         if (angle < bestAngle) {
            bestAngle = angle;
            bestFace = face;
            support = pos;
         }
      }
      if (support == null) return null;
      Vec3 point = faceTarget.select(support, bestFace, eye, normal() || towering ? aim : null,
         movementIntent() != null, planner.currentLine(), serverLookKnown ? serverYaw : MC.player.getYRot(),
         serverLookKnown ? serverPitch : MC.player.getXRot());
      if (point == null || eye.distanceToSqr(point) > reach*reach) return null;
      Vector2f rotation = lookAt(point, eye);
      if (normal() && requiresSight.getValue()) {
         BlockHitResult visible = trace(MC.player.getEyePosition(), rotation);
         if (visible.getType() != HitResult.Type.BLOCK || !visible.getBlockPos().equals(support)) return null;
      }
      if (!towering && (godBridge() || breezily())) bridge.rotate(rotation, movementIntent(), godBridge());
      if (expand) rotation = lookAt(new Vec3(targetPos.getX()+.5, targetPos.getY()+.5, targetPos.getZ()+.5), MC.player.getEyePosition());
      return new PlacementTarget(new BlockHitResult(point, bestFace, support, false), rotation, targetPos, faceTarget.minPlacementY);
   }

   /** Rotation "None": place against whatever block the player is already looking at. */
   private PlacementTarget findManualPlacementTarget(BlockPos targetPos) {
      if (!(MC.hitResult instanceof BlockHitResult hit)
         || hit.getType() != HitResult.Type.BLOCK
         || hit.isInside()) {
         return null;
      }

      BlockPos supportPos = hit.getBlockPos();
      Direction face = hit.getDirection();
      if (!targetPos.equals(supportPos.relative(face)) || !this.validSupport(supportPos)) {
         return null;
      }

      return new PlacementTarget(
         new BlockHitResult(hit.getLocation(), face, supportPos, false),
         lookAt(hit.getLocation(), MC.player.getEyePosition()), targetPos, supportPos.getY());
   }

   private boolean validSupport(BlockPos supportPos) {
      BlockState state = MC.level.getBlockState(supportPos);
      return !state.isAir()
         && !state.canBeReplaced()
         && state.getFluidState().isEmpty()
         && !state.getCollisionShape(MC.level, supportPos).isEmpty();
   }

   private static Vec3 faceCentre(BlockPos supportPos, Direction face) {
      double x = supportPos.getX() + 0.5;
      double y = supportPos.getY() + 0.5;
      double z = supportPos.getZ() + 0.5;
      return switch (face) {
         case DOWN -> new Vec3(x, supportPos.getY(), z);
         case UP -> new Vec3(x, supportPos.getY() + 1.0, z);
         case NORTH -> new Vec3(x, y, supportPos.getZ());
         case SOUTH -> new Vec3(x, y, supportPos.getZ() + 1.0);
         case WEST -> new Vec3(supportPos.getX(), y, z);
         case EAST -> new Vec3(supportPos.getX() + 1.0, y, z);
      };
   }

   /** Yaw/pitch looking from {@code eye} at {@code target} (skycore Rotation.lookingAt). */
   private static Vector2f lookAt(Vec3 target, Vec3 eye) {
      Vec3 delta = target.subtract(eye);
      double horizontal = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
      float yaw = (float)Math.toDegrees(Math.atan2(-delta.x, delta.z));
      float pitch = (float)Math.toDegrees(Math.atan2(-delta.y, horizontal));
      return new Vector2f(yaw, Mth.clamp(pitch, -90.0F, 90.0F));
   }

   /**
    * Hands the desired rotation to the glear rotation request manager and returns true once the
    * head actually points at the target, mirroring the skycore behaviour of refusing to place
    * before the rotation has arrived. "Smooth" and "Linear" differ only in the per-update angular
    * step, applied by the strategy through {@link MouseSensitivityMath} so the swing is a real
    * mouse path; "Normal" snaps on the next update.
    */
   private boolean requestRotation(Vector2f rotation) {
      ScaffoldRotationStrategy strategy = (ScaffoldRotationStrategy)this.rotationStrategy;
      strategy.setStepLimits(
         this.rotate.is(ROTATE_SMOOTH) ? SMOOTH_STEP : this.rotate.is(ROTATE_LINEAR) ? LINEAR_STEP : 0.0F);
      strategy.setTargetRotation(rotation);
      // ClientLock on = the rotation is drawn on the player's screen, off = silent rotation.
      strategy.setCameraUnlocked(this.clientLock.getValue() || rotations.correction.is("ChangeLook"));

      RotationRequestManager requests = this.rotationRequests();
      if (!requests.request(strategy, rotations.ticks.getValue().intValue(), ROTATION_PRIORITY)) {
         return false;
      }

      float yawError = Math.abs(Mth.wrapDegrees(rotation.x - MC.player.getYRot()));
      float pitchError = Math.abs(rotation.y - MC.player.getXRot());
      return yawError <= ARRIVAL_TOLERANCE && pitchError <= ARRIVAL_TOLERANCE;
   }

   private boolean placeBlock(PlacementTarget target) {
      if (isBuildingStack(MC.player.getMainHandItem())) {
         if (previousSlot >= 0) restoreAt = MC.player.tickCount + resetDelay.getValue().intValue();
         return interact(InteractionHand.MAIN_HAND, target.hit());
      }
      if (isBuildingStack(MC.player.getOffhandItem())) return interact(InteractionHand.OFF_HAND, target.hit());
      if (!autoBlock.getValue() || !selectBlock()) return false;
      try {
         return interact(InteractionHand.MAIN_HAND, target.hit());
      } finally {
         if (!always.getValue() && resetDelay.getValue() == 0) restoreSlot();
      }
   }

   private void restoreSlot() {
      if (previousSlot >= 0 && MC.player != null && MC.player == owner && MC.player.getInventory().getSelectedSlot() == selectedSlot) {
         MC.player.getInventory().setSelectedSlot(previousSlot);
         sendCarriedSlot(previousSlot);
      }
      previousSlot = selectedSlot = -1;
   }

   private boolean unfavorable(BlockItem item) {
      var block = item.getBlock();
      return block.getFriction() > .6f || block.getSpeedFactor() < 1 || block.getJumpFactor() < 1
         || block instanceof BaseEntityBlock || !block.defaultBlockState().isCollisionShapeFullBlock(MC.level, BlockPos.ZERO)
         || listed(unfavorable, BuiltInRegistries.BLOCK.getKey(block).getPath());
   }

   private static double hardnessDistance(BlockState state, boolean neutral) {
      double hardness = state.getDestroySpeed(MC.level, BlockPos.ZERO);
      return neutral && hardness >= .8 && hardness <= 2 ? 0 : Math.abs(1.7-hardness);
   }

   // Match BLOCK_COMPARATOR_FOR_HOTBAR, including the reversed stack comparator used with maxWithOrNull.
   private int compareStacks(ItemStack a, ItemStack b) {
      int cmp = Boolean.compare(a.getCount() > reserve.getValue(), b.getCount() > reserve.getValue());
      if (cmp != 0) return cmp;
      BlockItem first = (BlockItem)a.getItem(), second = (BlockItem)b.getItem();
      cmp = Boolean.compare(unfavorable(second), unfavorable(first));
      if (cmp != 0) return cmp;
      var left = first.getBlock();
      var right = second.getBlock();
      BlockState x = left.defaultBlockState(), y = right.defaultBlockState();
      cmp = Boolean.compare(x.isRedstoneConductor(MC.level, BlockPos.ZERO), y.isRedstoneConductor(MC.level, BlockPos.ZERO));
      if (cmp != 0) return cmp;
      cmp = Boolean.compare(x.isCollisionShapeFullBlock(MC.level, BlockPos.ZERO), y.isCollisionShapeFullBlock(MC.level, BlockPos.ZERO));
      if (cmp != 0) return cmp;
      cmp = Float.compare(left.getFriction(), right.getFriction());
      if (cmp != 0) return cmp;
      cmp = Double.compare(Math.abs(left.getJumpFactor()-1.0), Math.abs(right.getJumpFactor()-1.0));
      if (cmp != 0) return cmp;
      cmp = Double.compare(Math.abs(left.getSpeedFactor()-1.0), Math.abs(right.getSpeedFactor()-1.0));
      if (cmp != 0) return cmp;
      cmp = Double.compare(hardnessDistance(y,true), hardnessDistance(x,true));
      if (cmp != 0) return cmp;
      cmp = Integer.compare(b.getCount(), a.getCount());
      return cmp != 0 ? cmp : Double.compare(hardnessDistance(y,false), hardnessDistance(x,false));
   }

   private boolean selectBlock() {
      if (isBuildingStack(MC.player.getMainHandItem()) || isBuildingStack(MC.player.getOffhandItem())) return true;
      int best = -1;
      ItemStack preferred = ItemStack.EMPTY;
      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = MC.player.getInventory().getItem(slot);
         if (!isBuildingStack(stack)) continue;
         if (best < 0 || compareStacks(stack, preferred) > 0) {
            best = slot;
            preferred = stack;
         }
      }
      if (best < 0) return false;
      if (previousSlot < 0) previousSlot = MC.player.getInventory().getSelectedSlot();
      selectedSlot = best;
      restoreAt = MC.player.tickCount + resetDelay.getValue().intValue();
      MC.player.getInventory().setSelectedSlot(best);
      sendCarriedSlot(best);
      return true;
   }

   private boolean interact(InteractionHand hand, BlockHitResult hit) {
      BlockPlaceContext context = new BlockPlaceContext(MC.player, hand, MC.player.getItemInHand(hand), hit);
      if (!context.canPlace()) {
         return false;
      }
      var result = MC.gameMode.useItemOn(MC.player, hand, hit);
      if (result != null && result.consumesAction()) {
         swingHand(hand);
         return true;
      }
      return false;
   }

   private void swingHand(InteractionHand hand) {
      if (swing.is("DoNotHide")) MC.player.swing(hand);
      else if (swing.is("HideForClient")) MC.player.connection.send(new ServerboundSwingPacket(hand));
      else if (swing.is("HideForServer")) MC.player.swing(hand, false);
   }

   private void sendCarriedSlot(int slot) {
      if (MC.player.connection != null) {
         MC.player.connection.send(new ServerboundSetCarriedItemPacket(slot));
      }
   }

   private int blockCount() {
      ItemStack off = MC.player.getOffhandItem();
      int total = isBuildingStack(off) ? off.getCount() : 0;
      if (!autoBlock.getValue()) {
         ItemStack main = MC.player.getMainHandItem();
         return total + (isBuildingStack(main) ? main.getCount() : 0);
      }
      for (int slot = 0; slot < 9; slot++) {
         ItemStack stack = MC.player.getInventory().getItem(slot);
         if (isBuildingStack(stack)) total += stack.getCount();
      }
      return total;
   }

   private boolean isBuildingStack(ItemStack stack) {
      return !stack.isEmpty()
         && stack.getItem() instanceof BlockItem blockItem
         && !(blockItem.getBlock() instanceof FallingBlock)
         && !blockItem.getBlock().defaultBlockState().canBeReplaced()
         && blockItem.getBlock().defaultBlockState().isFaceSturdy(MC.level, BlockPos.ZERO, Direction.UP)
         && !listed(disallowed, BuiltInRegistries.BLOCK.getKey(blockItem.getBlock()).getPath());
   }

   private static boolean listed(TextSetting setting, String name) {
      String list = setting.getValue();
      for (int i = 0; i < list.length();) {
         int comma = list.indexOf(',', i);
         int end = comma < 0 ? list.length() : comma;
         while (i < end && Character.isWhitespace(list.charAt(i))) i++;
         while (end > i && Character.isWhitespace(list.charAt(end - 1))) end--;
         if (list.startsWith("minecraft:", i)) i += 10;
         if (end - i == name.length() && list.regionMatches(true, i, name, 0, name.length())) return true;
         if (comma < 0) break;
         i = comma + 1;
      }
      return false;
   }

   private RotationRequestManager rotationRequests() {
      return DimasikClient.getInstance().getManagers().getRotationRequests();
   }

   private void stopManagedRotation() {
      RotationRequestManager requests = this.rotationRequests();
      if (requests.getActiveStrategy() != this.rotationStrategy) {
         return;
      }
      requests.cancel(this.rotationStrategy);
      DimasikClient.getInstance().getServices().getRequestedRotationService().releaseStrategy(this.rotationStrategy);
   }

   private boolean isRotationActive() {
      return this.rotationRequests().getActiveStrategy() == this.rotationStrategy;
   }

   /**
    * Strategy for the request manager. The manager compares {@code getTargetPosition()} against
    * null to decide whether a strategy is placeable, so the aimed block centre is reported there,
    * while {@link #getDesiredRotation()} returns the exact angle the module computed (the bridge
    * yaw snap is lost by a position-derived angle, so it must not be recomputed).
    */
   private final class ScaffoldRotationStrategy extends RotationStrategy {
      private Vector2f managedRotation;
      private float stepLimit;

      private ScaffoldRotationStrategy() {
         super(null);
      }

      void setTargetRotation(Vector2f rotation) {
         this.managedRotation = rotation;
         this.targetPosition = MC.player != null ? MC.player.getEyePosition().add(0.0, 0.0, 1.0E-4) : null;
      }

      void setStepLimits(float limit) {
         this.stepLimit = limit;
      }

      @Override
      public Vector2f getDesiredRotation() {
         return this.managedRotation != null ? this.managedRotation : super.getDesiredRotation();
      }

      @Override
      public Vector2f step(Vector2f current, Vector2f target) {
         // skycore RotationManager.update: the speed value is the maximum angular amount applied
         // per update (Math.min(Math.abs(delta), speed)); 0 means no limit, i.e. snap.
         float yawDelta = Mth.wrapDegrees(target.x - current.x);
         float pitchDelta = target.y - current.y;
         if (isReturningToCamera() && Math.hypot(yawDelta, pitchDelta) <= rotations.threshold.getValue()) return target;
         rotations.process(yawDelta, pitchDelta, currentTarget == null ? null : currentTarget.hit());
         yawDelta = rotations.yaw;
         pitchDelta = rotations.pitch;
         float limit = this.stepLimit;
         if (limit > 0.0F) {
            yawDelta = Math.copySign(Math.min(Math.abs(yawDelta), limit), yawDelta);
            pitchDelta = Math.copySign(Math.min(Math.abs(pitchDelta), limit), pitchDelta);
         }
         // Quantise through the mouse gain so the swing looks like a real mouse movement
         // (skycore MouseSensitivity.getSens + GCD).
         float yaw = current.x + MouseSensitivityMath.quantizeCurrent(yawDelta);
         float pitch = Mth.clamp(current.y + MouseSensitivityMath.quantizeCurrent(pitchDelta), -90.0F, 90.0F);
         return new Vector2f(yaw, pitch);
      }
   }

   private record PlacementTarget(BlockHitResult hit, Vector2f rotation, BlockPos placed, double minimumY) {
   }
}
