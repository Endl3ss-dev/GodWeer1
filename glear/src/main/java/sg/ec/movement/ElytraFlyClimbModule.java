package sg.ec.movement;

import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.EventListener;
import sg.ec.GlidingVelocityEvent;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;

/**
 * ElytraFlyClimb — sustained altitude gain without fireworks.
 *
 * <p>This is the one part of flight a gravity-based approach cannot give you: cancelling the
 * gravity term of the glide step holds altitude, but it cannot <em>gain</em> height, because a
 * glide only trades height for speed. Sustained climbing needs thrust, fed every tick through the
 * same {@link GlidingVelocityEvent} pass the other flight modules use, so it composes with them.
 *
 * <p><b>Speed envelope.</b> Vanilla glide movement is validated by the server, so raising speed is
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
public final class ElytraFlyClimbModule extends Module {
   private static final String MODULE_NAME = new String("ElytraFlyClimb");
   private static final String MODULE_DESCRIPTION = new String("Набирает высоту на элитре без фейерверков");
   private static final String LABEL_THRUST = new String("Тяга");
   private static final String LABEL_CEILING = new String("Высота");
   private static final String LABEL_SMOOTH = new String("Плавный набор");

   /** Default per-tick upward impulse. */
   private static final float DEFAULT_THRUST = 0.05F;
   /** Default ceiling above the take-off level, in blocks. */
   private static final float DEFAULT_CEILING = 30.0F;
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

   private final SliderSetting thrust = new SliderSetting(LABEL_THRUST, DEFAULT_THRUST, 0.0F, 0.12F).withStep(0.005F);
   private final SliderSetting ceiling = new SliderSetting(LABEL_CEILING, DEFAULT_CEILING, 5.0F, 90.0F).withStep(5.0F);
   private final BooleanSetting smooth = new BooleanSetting(LABEL_SMOOTH, true);

   private final EventListener<GlidingVelocityEvent> glidingVelocityEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;

   private int lastTick = Integer.MIN_VALUE;
   /** Take-off ground height, or {@code NaN} when it could not be trusted. */
   private double groundLevel = Double.NaN;
   private boolean wasGliding;

   public ElytraFlyClimbModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.glidingVelocityEventListener = this::onGlidingVelocity;
      this.playerTickEventListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.thrust, this.ceiling, this.smooth});
   }

   @Override
   public void onDisable() {
      this.lastTick = Integer.MIN_VALUE;
      this.groundLevel = Double.NaN;
      this.wasGliding = false;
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
      }
   }

   private void onGlidingVelocity(GlidingVelocityEvent event) {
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
