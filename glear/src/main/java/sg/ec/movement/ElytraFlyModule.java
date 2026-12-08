package sg.ec.movement;

import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.EventListener;
import sg.ec.GlidingVelocityEvent;
import sg.ec.ModeSetting;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;

/**
 * ElytraFly — sustained altitude gain without fireworks.
 *
 * <p>Flight here comes in two flavours, selectable with {@code Режим}:
 *
 * <ul>
 *   <li>{@code Угол} (default) — pure vanilla physics. The module only steers pitch: it pushes the
 *       nose down while the glide is slower than {@code Разгон} so the dive converts height into
 *       speed, and pulls the nose up once the speed passes {@code Рывок} so the speed converts back
 *       into height. No velocity is ever injected, which is why this mode survives Grim's movement
 *       simulation. The control loop mirrors {@code Pitch40Infinite} from MotherHack's ElytraPlus,
 *       with the high-altitude entry requirement dropped.</li>
 *   <li>{@code Тяга} (legacy) — a per-tick upward impulse added through {@link GlidingVelocityEvent}.
 *       It climbs reliably on servers with a lenient or absent movement check, but Grim rejects the
 *       unaccounted acceleration immediately (every tick logs {@code failed Simulation}). Kept as an
 *       option for those servers, not as the default.</li>
 * </ul>
 *
 * <p><b>Speed envelope (Тяга).</b> Vanilla glide movement is validated by the server, so raising speed is
 * not free: the movement still has to look like a glide. The useful headroom comes from the fact
 * that a glide converts a dive into a climb, so the vertical component is allowed to exceed the
 * horizontal one by a bounded factor ({@link #CLIMB_SPEED_SHARE}) instead of being pinned to a flat
 * speed cap. A flat cap was the reason the climb felt slow to start: it discarded most of every
 * impulse, and because the glide step multiplies the vertical velocity by {@code 0.98} each tick,
 * the real climb rate settled far below the configured thrust.
 *
 * <p><b>Ceiling.</b> {@code Высота} is measured from the ground level recorded when the glide
 * starts. It is only trusted when that ground is close by; taking off high above the terrain would
 * otherwise turn the ceiling into "current height plus the setting" and silently disable it.
 * When the level is unknown the module falls back to a plain additive climb.
 */
public final class ElytraFlyModule extends Module {
   private static final String MODULE_NAME = new String("ElytraFly");
   private static final String MODULE_DESCRIPTION = new String("Набирает высоту на элитре без фейерверков");
   private static final String LABEL_MODE = new String("Режим");
   private static final String LABEL_THRUST = new String("Тяга");
   private static final String LABEL_CEILING = new String("Высота");
   private static final String LABEL_SMOOTH = new String("Плавный набор");
   private static final String LABEL_MIN_SPEED = new String("Разгон, км/ч");
   private static final String LABEL_MAX_SPEED = new String("Рывок, км/ч");
   private static final String MODE_ANGLE = new String("Угол");
   private static final String MODE_THRUST = new String("Тяга");

   /** Default per-tick upward impulse. */
   private static final float DEFAULT_THRUST = 0.05F;
   /** Default ceiling above the take-off level, in blocks. */
   private static final float DEFAULT_CEILING = 30.0F;
   /** Dive threshold for {@code Угол}, in km/h (MotherHack Pitch40Infinite default: 25). */
   private static final float DEFAULT_MIN_SPEED = 25.0F;
   /** Pull-up threshold for {@code Угол}, in km/h (MotherHack Pitch40Infinite default: 150). */
   private static final float DEFAULT_MAX_SPEED = 150.0F;
   /** Pitch limits for {@code Угол}; positive is nose down. */
   private static final float ANGLE_MIN = -40.0F;
   private static final float ANGLE_MAX = 40.0F;
   /** Pitch change per tick for {@code Угол}, matching Pitch40Infinite. */
   private static final float ANGLE_STEP = 3.0F;
   /** Blocks per tick per km/h; 1 block/tick = 20 blocks/s = 72 km/h. */
   private static final double KMH_PER_BLOCK_PER_TICK = 72.0;
   /**
    * How many times the horizontal speed the upward component may reach. Reachable because a
    * glide legitimately turns dives into climbs; the factor bounds it so movement stays plausible.
    */
   private static final double CLIMB_SPEED_SHARE = 4.0;
   /** Vertical speed that is never exceeded, in blocks per tick. */
   private static final double MAX_UPWARD_SPEED = 1.0;
   /** Horizontal speed assumed when the glide is nearly standing still. */
   private static final double MIN_HORIZONTAL_SPEED = 0.2;
   /** Above this height the recorded ground level would be meaningless for a ceiling. */
   private static final double MAX_TRUSTED_GROUND = 6.0;
   /** Share of the ceiling below which smoothing has already faded the thrust out. */
   private static final double SMOOTH_FADE = 0.8;

   private final ModeSetting modeSetting = new ModeSetting(LABEL_MODE, new SettingOption(MODE_ANGLE), new SettingOption(MODE_THRUST));
   private final SliderSetting thrust = new SliderSetting(LABEL_THRUST, DEFAULT_THRUST, 0.0F, 0.12F)
      .withStep(0.005F)
      .visibleWhen(() -> this.modeSetting.is(MODE_THRUST));
   private final SliderSetting ceiling = new SliderSetting(LABEL_CEILING, DEFAULT_CEILING, 5.0F, 90.0F)
      .withStep(5.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_THRUST));
   private final BooleanSetting smooth = new BooleanSetting(LABEL_SMOOTH, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_THRUST));
   private final SliderSetting minSpeed = new SliderSetting(LABEL_MIN_SPEED, DEFAULT_MIN_SPEED, 10.0F, 70.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_ANGLE));
   private final SliderSetting maxSpeed = new SliderSetting(LABEL_MAX_SPEED, DEFAULT_MAX_SPEED, 50.0F, 170.0F)
      .withStep(1.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_ANGLE));

   private final EventListener<GlidingVelocityEvent> glidingVelocityEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;

   private int lastTick = Integer.MIN_VALUE;
   /** Take-off ground height, or {@code NaN} when it could not be trusted. */
   private double groundLevel = Double.NaN;
   private boolean wasGliding;
   /** Current target pitch for {@code Угол}; reset at the start of every glide. */
   private float infinitePitch;
   /** Direction of the {@code Угол} control loop: false = dive to gain speed, true = climb. */
   private boolean infiniteClimb;

   public ElytraFlyModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.glidingVelocityEventListener = this::onGlidingVelocity;
      this.playerTickEventListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.modeSetting, this.minSpeed, this.maxSpeed, this.thrust, this.ceiling, this.smooth});
   }

   @Override
   public void onDisable() {
      this.lastTick = Integer.MIN_VALUE;
      this.groundLevel = Double.NaN;
      this.wasGliding = false;
      this.infinitePitch = 0.0F;
      this.infiniteClimb = false;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || !MC.player.isFallFlying()) {
         this.wasGliding = false;
         return;
      }
      if (!this.wasGliding) {
         // Sample the ground once per glide. Recomputing it every tick would make the ceiling chase
         // whatever the player flies over and cancel the climb.
         double ground = this.heightAboveGround();
         this.groundLevel = ground <= MAX_TRUSTED_GROUND ? MC.player.getY() - ground : Double.NaN;
         this.wasGliding = true;
         // Fresh glide starts level, whatever the previous one ended on.
         this.infinitePitch = 0.0F;
         this.infiniteClimb = false;
      }

      if (this.modeSetting.is(MODE_ANGLE)) {
         this.updateAngleControl();
      }
   }

   /**
    * Grim-safe control loop: plain pitch input, vanilla glide physics. Dive while slow, pull up
    * once fast, and hold the direction between the thresholds the same way Pitch40Infinite does;
    * the hysteresis makes the glide porpoise instead of oscillating every tick.
    */
   private void updateAngleControl() {
      Vec3 velocity = MC.player.getDeltaMovement();
      double speedKmh = Math.hypot(velocity.x, velocity.z) * KMH_PER_BLOCK_PER_TICK;
      if (speedKmh < this.minSpeed.getValue().doubleValue()) {
         this.infiniteClimb = false;
      } else if (speedKmh > this.maxSpeed.getValue().doubleValue()) {
         this.infiniteClimb = true;
      }

      // Positive pitch is nose down, so climbing subtracts the step; MC clamps sign the same way Pitch40Infinite does.
      this.infinitePitch = Math.max(ANGLE_MIN, Math.min(ANGLE_MAX, this.infinitePitch + (this.infiniteClimb ? -ANGLE_STEP : ANGLE_STEP)));
      MC.player.setXRot(this.infinitePitch);
   }

   private void onGlidingVelocity(GlidingVelocityEvent event) {
      if (!this.modeSetting.is(MODE_THRUST)) {
         return;
      }
      if (MC.player == null || MC.level == null || !MC.player.isFallFlying()) {
         return;
      }

      int tick = MC.player.tickCount;
      if (tick == this.lastTick) {
         return;
      }
      this.lastTick = tick;

      double value = this.thrust.getValue().doubleValue();
      if (value <= 0.0) {
         return;
      }

      // The ceiling goes first on purpose: it has to be able to scale the impulse down, but it must
      // not be checked against the speed cap afterwards, otherwise holding a high cruise altitude
      // would need an impulse the cap has already thrown away.
      if (this.smooth.getValue() && !Double.isNaN(this.groundLevel)) {
         double above = MC.player.getY() - this.groundLevel;
         double target = this.ceiling.getValue().doubleValue();
         double fadeStart = target * SMOOTH_FADE;
         if (above >= target) {
            return;
         }
         if (above > fadeStart) {
            // Linear fade across the last stretch, so the player arrives at the ceiling gently.
            value *= (target - above) / (target - fadeStart);
         }
      }

      Vec3 velocity = event.getVelocity();
      double nextY = velocity.y + value;
      double cap = this.upwardCap(velocity);
      if (nextY > cap) {
         // Keep whatever climb is still allowed instead of dropping the whole tick's impulse.
         nextY = Math.max(velocity.y, cap);
      }

      event.setVelocity(new Vec3(velocity.x, nextY, velocity.z));
   }

   /**
    * Highest upward component allowed this tick. Expressed relative to the current horizontal speed
    * rather than as a flat number: the validation a glide has to pass tolerates a steep climb much
    * more readily than an implausibly fast level glide, so tying the cap to speed keeps the whole
    * movement inside what a real dive could have produced.
    */
   private double upwardCap(Vec3 velocity) {
      double horizontal = Math.max(velocity.horizontalDistance(), MIN_HORIZONTAL_SPEED);
      return Math.min(MAX_UPWARD_SPEED, horizontal * CLIMB_SPEED_SHARE);
   }

   /** Distance from the player's feet to the first solid block below, capped at 64 blocks. */
   private double heightAboveGround() {
      if (MC.level == null || MC.player == null) {
         return 0.0;
      }

      Vec3 eye = MC.player.position();
      Vec3 below = eye.add(0.0, -64.0, 0.0);
      var hit = MC.level.clip(new ClipContext(eye, below, Block.COLLIDER, Fluid.NONE, MC.player));
      if (hit.getType() == Type.MISS) {
         return 64.0;
      }
      return eye.y - hit.getLocation().y;
   }

   /** Height above the recorded take-off level, or -1 when no glide is active or it is unknown. */
   public double climbedHeight() {
      if (MC.player == null || !MC.player.isFallFlying() || Double.isNaN(this.groundLevel)) {
         return -1.0;
      }
      return MC.player.getY() - this.groundLevel;
   }
}
