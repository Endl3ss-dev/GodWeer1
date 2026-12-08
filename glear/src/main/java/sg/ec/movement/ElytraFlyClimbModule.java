package sg.ec.movement;

import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.EventListener;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;

/**
 * Builds elytra speed with a vanilla dive-and-pull-up cycle.
 *
 * <p>The module only steers pitch and leaves the game's fall-flying velocity calculation
 * untouched. Speed and altitude changes come from ordinary glide physics rather than an added
 * vertical impulse.
 *
 * <p>The speed setting is a phase-change target, not a velocity cap. A dive starts below the target
 * and a pull-up begins once the target is reached. When speed falls below a small hysteresis band,
 * the next dive begins after at least one second of pull-up. Dives stop when the ground is unknown
 * or too close, or after four seconds, so an unreachable target cannot keep the player nose-down.
 *
 * <p>The optional height ceiling is measured from the ground sample taken when the module first
 * observes a glide, and is only active when that sample is close enough to trust.
 */
public final class ElytraFlyClimbModule extends Module {
   private static final String MODULE_NAME = new String("ElytraFlyClimb");
   private static final String MODULE_DESCRIPTION = new String("Набирает скорость на элитре за счёт пикирования и выхода из него");
   private static final String LABEL_TARGET_SPEED = new String("Целевая скорость");
   private static final String LABEL_DIVE_PITCH = new String("Угол пикирования");
   private static final String LABEL_CLIMB_PITCH = new String("Угол выхода");
   private static final String LABEL_CEILING = new String("Высота");
   private static final String LABEL_SMOOTH = new String("Плавный набор");

   /** Speed is measured in blocks per second, matching the module's HUD/test reporting. */
   private static final float DEFAULT_TARGET_SPEED = 40.0F;
   private static final float DEFAULT_DIVE_PITCH = 30.0F;
   private static final float DEFAULT_CLIMB_PITCH = 15.0F;
   private static final float DEFAULT_CEILING = 30.0F;
   private static final double TICKS_PER_SECOND = 20.0;
   private static final double SPEED_HYSTERESIS = 3.0;
   private static final double MAX_TRUSTED_GROUND = 6.0;
   private static final double MIN_GROUND_CLEARANCE = 16.0;
   private static final double GROUND_RECOVERY_MARGIN = 8.0;
   private static final double SMOOTH_FADE = 0.8;
   private static final int MAX_DIVE_TICKS = 20 * 4;
   private static final int MIN_CLIMB_TICKS = 20;
   private static final float MAX_PITCH_STEP = 5.0F;

   private final SliderSetting targetSpeed = new SliderSetting(LABEL_TARGET_SPEED, DEFAULT_TARGET_SPEED, 20.0F, 50.0F)
      .withStep(1.0F);
   private final SliderSetting divePitch = new SliderSetting(LABEL_DIVE_PITCH, DEFAULT_DIVE_PITCH, 5.0F, 30.0F)
      .withStep(1.0F);
   private final SliderSetting climbPitch = new SliderSetting(LABEL_CLIMB_PITCH, DEFAULT_CLIMB_PITCH, 5.0F, 25.0F)
      .withStep(1.0F);
   private final SliderSetting ceiling = new SliderSetting(LABEL_CEILING, DEFAULT_CEILING, 5.0F, 90.0F)
      .withStep(5.0F);
   private final BooleanSetting smooth = new BooleanSetting(LABEL_SMOOTH, true);

   private final EventListener<PlayerTickEvent> playerTickEventListener;

   private int lastTick = Integer.MIN_VALUE;
   private int phaseStartTick = Integer.MIN_VALUE;
   /** Ground height at the first observed glide tick, or {@code NaN} when it could not be trusted. */
   private double groundLevel = Double.NaN;
   private boolean wasGliding;
   private boolean diving = true;

   public ElytraFlyClimbModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.playerTickEventListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.targetSpeed, this.divePitch, this.climbPitch, this.ceiling, this.smooth});
   }

   @Override
   public void onDisable() {
      this.resetFlightState();
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || MC.level == null || !MC.player.isFallFlying()) {
         this.resetFlightState();
         return;
      }

      int tick = MC.player.tickCount;
      if (tick == this.lastTick) {
         return;
      }
      this.lastTick = tick;

      if (!this.wasGliding) {
         this.beginGlide(tick);
      }

      Vec3 velocity = MC.player.getDeltaMovement();
      double horizontalSpeed = velocity.horizontalDistance() * TICKS_PER_SECOND;
      double groundClearance = this.heightAboveGround();
      boolean canDive = this.canDive(groundClearance, velocity);
      double aboveTakeoff = this.climbedHeightInternal();
      double heightEstimate = this.estimateClimbedHeight(aboveTakeoff, velocity);
      boolean ceilingReached = this.smooth.getValue()
         && !Double.isNaN(this.groundLevel)
         && heightEstimate >= this.settingValue(this.ceiling);

      this.updatePhase(tick, horizontalSpeed, canDive, ceilingReached);

      float targetPitch = this.targetPitch(heightEstimate);
      float currentPitch = MC.player.getXRot();
      float difference = targetPitch - currentPitch;
      float step = Math.max(-MAX_PITCH_STEP, Math.min(MAX_PITCH_STEP, difference));
      MC.player.setXRot(Math.clamp(currentPitch + step, -90.0F, 90.0F));
   }

   private void beginGlide(int tick) {
      // Sample once when the module first sees this glide; following terrain every tick would move the ceiling.
      double ground = this.heightAboveGround();
      this.groundLevel = Double.isFinite(ground) && ground <= MAX_TRUSTED_GROUND
         ? MC.player.getY() - ground
         : Double.NaN;
      this.wasGliding = true;
      this.diving = true;
      this.phaseStartTick = tick;
   }

   /** Estimates height through the pitch transition so upward momentum does not overshoot the ceiling. */
   private double estimateClimbedHeight(double aboveTakeoff, Vec3 velocity) {
      if (Double.isNaN(this.groundLevel) || velocity.y <= 0.0) {
         return aboveTakeoff;
      }

      double levelingTicks = Math.ceil(Math.abs(MC.player.getXRot()) / MAX_PITCH_STEP) + 2.0;
      return aboveTakeoff + velocity.y * levelingTicks;
   }

   private void updatePhase(int tick, double horizontalSpeed, boolean canDive, boolean ceilingReached) {
      if (!canDive || ceilingReached) {
         this.setDiving(false, tick);
         return;
      }

      double speedTarget = this.settingValue(this.targetSpeed);
      if (this.diving) {
         if (horizontalSpeed >= speedTarget || tick - this.phaseStartTick >= MAX_DIVE_TICKS) {
            this.setDiving(false, tick);
         }
      } else if (tick - this.phaseStartTick >= MIN_CLIMB_TICKS
         && horizontalSpeed <= speedTarget - SPEED_HYSTERESIS) {
         this.setDiving(true, tick);
      }
   }

   private void setDiving(boolean diving, int tick) {
      if (this.diving != diving) {
         this.diving = diving;
         this.phaseStartTick = tick;
      }
   }

   private float targetPitch(double aboveTakeoff) {
      float dive = this.settingValue(this.divePitch);
      float climb = -this.settingValue(this.climbPitch);
      float pitch = this.diving ? dive : climb;

      if (!this.smooth.getValue() || Double.isNaN(this.groundLevel)) {
         return pitch;
      }

      double target = this.settingValue(this.ceiling);
      if (aboveTakeoff >= target) {
         return 0.0F;
      }

      double fadeStart = target * SMOOTH_FADE;
      if (aboveTakeoff <= fadeStart) {
         return pitch;
      }

      double fade = Math.max(0.0, Math.min(1.0, (aboveTakeoff - fadeStart) / (target - fadeStart)));
      // Blend either phase toward a level glide near the configured altitude ceiling.
      return (float)(pitch * (1.0 - fade));
   }

   private boolean canDive(double groundClearance, Vec3 velocity) {
      if (!Double.isFinite(groundClearance)) {
         // No ground in the ray (for example, over a void): do not begin a dive.
         return false;
      }

      float climbTarget = -this.settingValue(this.climbPitch);
      double recoveryTicks = Math.ceil(Math.abs(MC.player.getXRot() - climbTarget) / MAX_PITCH_STEP);
      double downwardSpeed = Math.max(0.0, -velocity.y);
      double requiredClearance = Math.max(
         MIN_GROUND_CLEARANCE,
         downwardSpeed * (recoveryTicks + 2.0) + GROUND_RECOVERY_MARGIN
      );
      return groundClearance > requiredClearance;
   }

   private float settingValue(SliderSetting setting) {
      float value = setting.getValue();
      return Math.max(setting.getMinimum(), Math.min(setting.getMaximum(), value));
   }

   private void resetFlightState() {
      this.lastTick = Integer.MIN_VALUE;
      this.phaseStartTick = Integer.MIN_VALUE;
      this.groundLevel = Double.NaN;
      this.wasGliding = false;
      this.diving = true;
   }

   /** Distance to the first solid block below within 64 blocks, or positive infinity if none is hit. */
   private double heightAboveGround() {
      if (MC.level == null || MC.player == null) {
         return Double.POSITIVE_INFINITY;
      }

      Vec3 feet = MC.player.position();
      Vec3 below = feet.add(0.0, -64.0, 0.0);
      var hit = MC.level.clip(new ClipContext(feet, below, Block.COLLIDER, Fluid.NONE, MC.player));
      if (hit.getType() == Type.MISS) {
         return Double.POSITIVE_INFINITY;
      }
      return feet.y - hit.getLocation().y;
   }

   private double climbedHeightInternal() {
      return Double.isNaN(this.groundLevel) ? -1.0 : MC.player.getY() - this.groundLevel;
   }

   /** Height above the recorded baseline, or -1 when no glide is active or the baseline is unknown. */
   public double climbedHeight() {
      if (MC.player == null || !MC.player.isFallFlying() || Double.isNaN(this.groundLevel)) {
         return -1.0;
      }
      return this.climbedHeightInternal();
   }
}
