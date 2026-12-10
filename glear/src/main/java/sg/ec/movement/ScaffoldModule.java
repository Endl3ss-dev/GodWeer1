package sg.ec.movement;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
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
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;

/**
 * Eagle Scaffold, ported from sk 26.2
 * (sk 26.2/src/main/java/net/skycore/client/module/movement/ScaffoldModule.java).
 *
 * <p><b>Only the {@code Eagle} mode is ported.</b> The skycore file contains a second mode,
 * {@code Telly} (a port of the CatLean Scaffold module), which is deliberately left out as
 * requested — no Telly settings, state, packet queue, timing enum or helpers exist in this class.
 * Because one mode remains, the skycore "Mode" selector is gone.
 *
 * <p>Eagle holds sneak while the block below the player is air, so the player cannot walk off an
 * edge. {@code AutoPlace} is an independent opt-in feature on top of that: it fills the
 * replaceable block below the player from an adjacent solid support, switching to the selected
 * building block according to {@code AutoSwitch}.
 *
 * <p>While the player moves, placement is locked to the dominant movement axis (X or Z): the
 * support is only searched behind the player along that axis, and the rotation yaw is snapped to
 * the cardinal direction opposite the movement, so the view never swings towards a side face and
 * the bridge stays on one row. Movement input is remapped around the managed rotation, so the
 * walking trajectory does not bend when the head turns to place a block. Sprint input is dropped
 * while AutoPlace rotates, because the rotation faces backwards and sprinting against it would
 * only produce invalid sprint packets.
 *
 * <p>{@code ClientLock} selects whether the managed rotation is drawn on the player's own screen.
 * With it off the rotation stays silent and the camera can be moved freely while the module builds
 * behind the player.
 *
 * <p>Adaptations from skycore, keeping every behavioural constant (reach, priority, timeout,
 * rotation speeds, axis hysteresis) verbatim: the module extends the glear {@link Module} and
 * routes events through {@link EventListener} fields (the glear EventBus only scans declared
 * fields); the tick runs from {@link ClientWorldTickEvent} instead of skycore
 * {@code PlayerTickEndEvent}; the rotation is requested through {@link RotationRequestManager}
 * with a glear {@link RotationStrategy} that reports an explicit target angle, instead of the
 * skycore RotationManager/Rotation pair; movement correction uses
 * {@link FlightMovementHelper#method_37}; and the free-camera yaw comes from the glear FreeCam.
 */
public final class ScaffoldModule extends Module {
   private static final int ROTATION_PRIORITY = 40;
   private static final int ROTATION_TIMEOUT_TICKS = 2;
   private static final double MAX_REACH = 4.5;

   /** Maximum angular step per rotation update (skycore "Smooth" 75 deg, "Linear" 35 deg). */
   private static final float SMOOTH_STEP = 75.0F;
   private static final float LINEAR_STEP = 35.0F;
   /** Tolerance used to decide a managed rotation has arrived (skycore used 2 deg). */
   private static final float ARRIVAL_TOLERANCE = 2.0F;
   /** Squared horizontal velocity above which motion counts as a movement intent. */
   private static final double MOTION_INTENT_SQR = 0.0025;

   private static final String MODULE_NAME = new String("Scaffold");
   private static final String MODULE_DESCRIPTION = new String("Eagle: не даёт упасть с края и ставит блоки под собой");
   private static final String SCAFFOLD_AUTOPLACE = new String("Авто-установка");
   private static final String SCAFFOLD_CPS = new String("CPS");
   private static final String SCAFFOLD_AUTOSWITCH = new String("Авто-смена слота");
   private static final String SCAFFOLD_ROTATE = new String("Ротация");
   private static final String SCAFFOLD_CLIENTLOCK = new String("ClientLock");

   private static final String SWITCH_NORMAL = new String("Обычная");
   private static final String SWITCH_SILENT = new String("Тихая");
   private static final String SWITCH_INVENTORY = new String("Инвентарь");
   private static final String SWITCH_NONE = new String("Нет");
   private static final String ROTATE_NORMAL = new String("Резкая");
   private static final String ROTATE_SMOOTH = new String("Плавная");
   private static final String ROTATE_LINEAR = new String("Линейная");
   private static final String ROTATE_NONE = new String("Нет");

   private final BooleanSetting autoPlace = new BooleanSetting(SCAFFOLD_AUTOPLACE, false);
   private final SliderSetting cps = new SliderSetting(SCAFFOLD_CPS, 10.0F, 1.0F, 20.0F).withStep(1.0F);
   private final ModeSetting autoSwitch = new ModeSetting(
      SCAFFOLD_AUTOSWITCH,
      new SettingOption(SWITCH_SILENT), new SettingOption(SWITCH_NORMAL),
      new SettingOption(SWITCH_INVENTORY), new SettingOption(SWITCH_NONE));
   private final ModeSetting rotate = new ModeSetting(
      SCAFFOLD_ROTATE,
      new SettingOption(ROTATE_NORMAL), new SettingOption(ROTATE_SMOOTH),
      new SettingOption(ROTATE_LINEAR), new SettingOption(ROTATE_NONE));
   private final BooleanSetting clientLock = new BooleanSetting(SCAFFOLD_CLIENTLOCK, true);

   private final RotationStrategy rotationStrategy;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<MovementInputEvent> movementInputEventListener;

   private boolean wasSneaking;
   private long nextPlaceNanos;
   /** Locked bridge axis: {@code Boolean.TRUE} = X, {@code Boolean.FALSE} = Z, null = free. */
   private Boolean bridgeXAxis;
   private int bridgeMoveSign = 1;
   private boolean moveFixActive;
   private float moveFixViewYaw;

   public ScaffoldModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.rotationStrategy = new ScaffoldRotationStrategy();
      this.clientWorldTickEventListener = this::onWorldTick;
      this.movementInputEventListener = this::onMovementInput;
      this.rotationStrategy.setCaptureCameraOnActivation(true);
      this.cps.visibleWhen(this.autoPlace::getValue);
      this.autoSwitch.visibleWhen(this.autoPlace::getValue);
      this.rotate.visibleWhen(this.autoPlace::getValue);
      this.clientLock.visibleWhen(() -> this.autoPlace.getValue() && !this.rotate.is(ROTATE_NONE));
      this.addSettings(new Setting[]{
         this.autoPlace, this.cps, this.autoSwitch, this.rotate, this.clientLock
      });
   }

   /** True while the glear FreeCam steers the camera instead of the player body. */
   private boolean isFreeCameraActive() {
      return DimasikClient.getInstance().getManagers().getModules().getFreeCam().ый();
   }

   @Override
   public void onEnable() {
      this.wasSneaking = false;
      this.nextPlaceNanos = 0L;
      this.bridgeXAxis = null;
      this.moveFixActive = false;
   }

   @Override
   public void onDisable() {
      if (this.wasSneaking && MC.options != null) {
         MC.options.keyShift.setDown(false);
         this.wasSneaking = false;
      }
      this.releaseManagedRotation();
      this.bridgeXAxis = null;
   }

   private void onWorldTick(ClientWorldTickEvent event) {
      if (MC.player == null || MC.level == null || MC.gameMode == null) {
         this.releaseManagedRotation();
         this.bridgeXAxis = null;
         return;
      }

      this.handleEagleMode();
      if (!this.autoPlace.getValue()) {
         this.releaseManagedRotation();
         return;
      }
      if (!this.canAutoPlace()) {
         this.releaseManagedRotation();
         return;
      }

      // Placement happens against the server rotation, so an active sprint is dropped here as
      // well as in the input handler: it must not send sprint packets.
      if (!this.rotate.is(ROTATE_NONE) && MC.player.isSprinting()) {
         MC.player.setSprinting(false);
      }

      PlacementTarget target = this.findPlacementTarget();
      if (target == null) {
         this.releaseManagedRotation();
         return;
      }

      if (this.rotate.is(ROTATE_NONE)) {
         this.releaseManagedRotation();
      } else {
         if (!this.moveFixActive) {
            this.moveFixViewYaw = this.referenceYaw();
         }
         this.moveFixActive = true;
         if (!this.applyRotation(target)) {
            return;
         }
      }

      long now = System.nanoTime();
      if (now < this.nextPlaceNanos) {
         return;
      }
      if (this.placeBlock(target)) {
         this.nextPlaceNanos = now + this.placeIntervalNanos();
      }
   }

   /** Eagle: hold sneak while the block under the player is air. */
   private void handleEagleMode() {
      BlockPos checkPos = BlockPos.containing(MC.player.getX(), MC.player.getY() - 1.0, MC.player.getZ());
      boolean shouldSneak = MC.level.getBlockState(checkPos).isAir();
      MC.options.keyShift.setDown(shouldSneak);
      this.wasSneaking = shouldSneak;
   }

   private boolean canAutoPlace() {
      return MC.gui.screen() == null
         && MC.player.isAlive()
         && !MC.player.isSpectator()
         && !MC.player.isUsingItem();
   }

   private long placeIntervalNanos() {
      int blocksPerSecond = Math.max(1, this.cps.getValue().intValue());
      return 1_000_000_000L / blocksPerSecond;
   }

   private void onMovementInput(MovementInputEvent event) {
      if (!this.isEnabled() || !this.autoPlace.getValue()) {
         return;
      }
      if (MC.player == null || MC.level == null) {
         return;
      }
      if (this.rotate.is(ROTATE_NONE)) {
         return;
      }

      // Keep the world-space walking direction the player asked for, even though the managed
      // rotation turned the head away from it (visible or silent).
      if (this.moveFixActive && this.isRotationActive()) {
         FlightMovementHelper.method_37(event, this.referenceYaw());
      }

      // Sprint is ignored while AutoPlace manages a rotation (see the class javadoc).
      event.setSprinting(false);
   }

   /** Stops the managed rotation and the movement correction tied to it. */
   private void releaseManagedRotation() {
      this.stopManagedRotation();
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

   /**
    * Tracks the dominant movement axis. The intent is read from the movement keys relative to the
    * steering yaw (not from the managed head rotation), so walking straight forward also builds.
    * Hysteresis keeps the axis from flapping while the player moves diagonally.
    */
   private void updateBridgeAxis() {
      double[] intent = this.movementIntent();
      if (intent == null) {
         this.bridgeXAxis = null;
         return;
      }

      double dx = intent[0];
      double dz = intent[1];
      boolean xDominant = Math.abs(dx) >= Math.abs(dz);
      if (this.bridgeXAxis == null || xDominant == this.bridgeXAxis) {
         this.bridgeXAxis = xDominant;
      } else if (Math.max(Math.abs(dx), Math.abs(dz)) >= 1.5 * Math.min(Math.abs(dx), Math.abs(dz))) {
         this.bridgeXAxis = xDominant;
      }

      if (this.bridgeXAxis) {
         if (dx != 0.0) {
            this.bridgeMoveSign = dx > 0.0 ? 1 : -1;
         }
      } else if (dz != 0.0) {
         this.bridgeMoveSign = dz > 0.0 ? 1 : -1;
      }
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
         return new double[]{forward * facingX + strafe * leftX, forward * facingZ + strafe * leftZ};
      }

      Vec3 motion = MC.player.getDeltaMovement();
      if (motion.x * motion.x + motion.z * motion.z > MOTION_INTENT_SQR) {
         return new double[]{motion.x, motion.z};
      }
      return null;
   }

   /** Cardinal yaw looking back against the locked movement direction. */
   private float bridgeYaw() {
      if (this.bridgeXAxis) {
         return this.bridgeMoveSign > 0 ? 90.0F : -90.0F;
      }
      return this.bridgeMoveSign > 0 ? 180.0F : 0.0F;
   }

   private PlacementTarget findPlacementTarget() {
      this.updateBridgeAxis();
      BlockPos targetPos = BlockPos.containing(MC.player.getX(), MC.player.getY() - 1.0, MC.player.getZ());
      if (!MC.level.getBlockState(targetPos).canBeReplaced()) {
         return null;
      }
      if (this.rotate.is(ROTATE_NONE)) {
         return this.findManualPlacementTarget(targetPos);
      }

      // While moving, only the support behind the player along the locked axis (then the support
      // below) may be used, never a side face.
      boolean axisLocked = this.bridgeXAxis != null;
      Direction[] faces;
      if (axisLocked) {
         Direction behind = this.bridgeXAxis
            ? (this.bridgeMoveSign > 0 ? Direction.EAST : Direction.WEST)
            : (this.bridgeMoveSign > 0 ? Direction.SOUTH : Direction.NORTH);
         faces = new Direction[]{behind, Direction.UP};
      } else {
         faces = Direction.values();
      }

      Vec3 eye = MC.player.getEyePosition();
      double reach = Math.min(MAX_REACH, MC.player.blockInteractionRange());
      PlacementTarget best = null;
      double bestScore = Double.POSITIVE_INFINITY;

      for (Direction face : faces) {
         BlockPos supportPos = targetPos.relative(face.getOpposite());
         if (!this.validSupport(supportPos) || new AABB(supportPos).intersects(MC.player.getBoundingBox())) {
            continue;
         }

         Vec3 hitPoint = faceCentre(supportPos, face);
         if (eye.distanceToSqr(hitPoint) > reach * reach) {
            continue;
         }

         BlockHitResult visible = MC.level.clip(new ClipContext(
            eye,
            hitPoint.add(hitPoint.subtract(eye).normalize().scale(0.001)),
            ClipContext.Block.OUTLINE,
            ClipContext.Fluid.NONE,
            MC.player));
         if (visible.getType() != HitResult.Type.BLOCK
            || !visible.getBlockPos().equals(supportPos)
            || visible.getDirection() != face
            || visible.isInside()) {
            continue;
         }

         Vector2f look = lookAt(hitPoint, eye);
         // Snap the yaw to the bridge axis; only the pitch follows the hit point.
         Vector2f rotation = axisLocked ? new Vector2f(this.bridgeYaw(), look.y) : look;
         PlacementTarget candidate = new PlacementTarget(
            new BlockHitResult(hitPoint, face, supportPos, false), rotation);
         if (axisLocked) {
            return candidate;
         }

         double angle = Math.abs(Mth.wrapDegrees(look.x - MC.player.getYRot()))
            + Math.abs(look.y - MC.player.getXRot());
         double score = eye.distanceToSqr(hitPoint) + angle * 0.01;
         if (score < bestScore) {
            bestScore = score;
            best = candidate;
         }
      }

      return best;
   }

   /** Rotation "Нет": place against whatever block the player is already looking at. */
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
         lookAt(hit.getLocation(), MC.player.getEyePosition()));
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
   private boolean applyRotation(PlacementTarget target) {
      ScaffoldRotationStrategy strategy = (ScaffoldRotationStrategy)this.rotationStrategy;
      strategy.setStepLimits(
         this.rotate.is(ROTATE_SMOOTH) ? SMOOTH_STEP : this.rotate.is(ROTATE_LINEAR) ? LINEAR_STEP : 0.0F);
      strategy.setTargetRotation(target.rotation());
      // ClientLock on = the rotation is drawn on the player's screen, off = silent rotation.
      strategy.setCameraUnlocked(this.clientLock.getValue());

      RotationRequestManager requests = this.rotationRequests();
      if (!requests.request(strategy, ROTATION_TIMEOUT_TICKS, ROTATION_PRIORITY)) {
         return false;
      }

      float yawError = Math.abs(Mth.wrapDegrees(target.rotation().x - MC.player.getYRot()));
      float pitchError = Math.abs(target.rotation().y - MC.player.getXRot());
      return yawError <= ARRIVAL_TOLERANCE && pitchError <= ARRIVAL_TOLERANCE;
   }

   private boolean placeBlock(PlacementTarget target) {
      if (this.isBuildingStack(MC.player.getOffhandItem())) {
         return this.interact(InteractionHand.OFF_HAND, target.hit());
      }
      if (this.isBuildingStack(MC.player.getMainHandItem())) {
         return this.interact(InteractionHand.MAIN_HAND, target.hit());
      }

      if (this.autoSwitch.is(SWITCH_NORMAL)) {
         return this.placeWithNormalSwitch(target);
      } else if (this.autoSwitch.is(SWITCH_SILENT)) {
         return this.placeWithSilentSwitch(target);
      } else if (this.autoSwitch.is(SWITCH_INVENTORY)) {
         return this.placeWithInventorySwitch(target);
      }
      return false;
   }

   private boolean placeWithNormalSwitch(PlacementTarget target) {
      int slot = this.findHotbarBlockSlot();
      if (slot < 0) {
         return false;
      }
      MC.player.getInventory().setSelectedSlot(slot);
      return this.interact(InteractionHand.MAIN_HAND, target.hit());
   }

   private boolean placeWithSilentSwitch(PlacementTarget target) {
      int slot = this.findHotbarBlockSlot();
      if (slot < 0) {
         return false;
      }

      int previousSlot = MC.player.getInventory().getSelectedSlot();
      this.sendCarriedSlot(slot);
      MC.player.getInventory().setSelectedSlot(slot);
      try {
         return this.interact(InteractionHand.MAIN_HAND, target.hit());
      } finally {
         this.sendCarriedSlot(previousSlot);
         MC.player.getInventory().setSelectedSlot(previousSlot);
      }
   }

   private boolean placeWithInventorySwitch(PlacementTarget target) {
      int inventorySlot = this.findInventoryBlockSlot();
      if (inventorySlot < 0 || MC.player.containerMenu == null) {
         return this.placeWithNormalSwitch(target);
      }

      int selectedSlot = MC.player.getInventory().getSelectedSlot();
      int menuId = MC.player.containerMenu.containerId;
      MC.gameMode.handleContainerInput(menuId, inventorySlot, selectedSlot, ContainerInput.SWAP, MC.player);
      try {
         return this.interact(InteractionHand.MAIN_HAND, target.hit());
      } finally {
         MC.gameMode.handleContainerInput(menuId, inventorySlot, selectedSlot, ContainerInput.SWAP, MC.player);
      }
   }

   private boolean interact(InteractionHand hand, BlockHitResult hit) {
      if (!MC.level.getBlockState(hit.getBlockPos().relative(hit.getDirection())).canBeReplaced()) {
         return false;
      }
      var result = MC.gameMode.useItemOn(MC.player, hand, hit);
      if (result != null && result.consumesAction()) {
         MC.player.swing(hand);
         return true;
      }
      return false;
   }

   private void sendCarriedSlot(int slot) {
      if (MC.player.connection != null) {
         MC.player.connection.send(new ServerboundSetCarriedItemPacket(slot));
      }
   }

   private int findHotbarBlockSlot() {
      for (int slot = 0; slot < 9; slot++) {
         if (this.isBuildingStack(MC.player.getInventory().getItem(slot))) {
            return slot;
         }
      }
      return -1;
   }

   private int findInventoryBlockSlot() {
      for (int slot = 9; slot < 36; slot++) {
         if (this.isBuildingStack(MC.player.getInventory().getItem(slot))) {
            return slot;
         }
      }
      return -1;
   }

   private boolean isBuildingStack(ItemStack stack) {
      return !stack.isEmpty()
         && stack.getItem() instanceof BlockItem blockItem
         && !blockItem.getBlock().defaultBlockState().canBeReplaced();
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

   private record PlacementTarget(BlockHitResult hit, Vector2f rotation) {
   }
}
