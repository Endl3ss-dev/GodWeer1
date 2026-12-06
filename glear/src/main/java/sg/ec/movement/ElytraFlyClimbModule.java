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
 * <p>This is the one part of flight the gravity-based approach cannot give you: cancelling the
 * gravity term (what {@link ElytraFlyV2Module} does) holds altitude, but it cannot <em>gain</em>
 * height, because a glide only trades height for speed. Sustained climbing needs thrust.
 *
 * <p>The module feeds a small vertical impulse in one of two ways:
 *
 * <ul>
 *   <li>{@code Тяга} — a flat upward push every tick, capped so the accumulated speed stays inside
 *       what the server accepts for glide movement;</li>
 *   <li>{@code Плавный} — the push tapers off as the target height above the take-off point is
 *       approached, so the player settles at a ceiling instead of oscillating around it.</li>
 * </ul>
 *
 * <p>Height is measured from the ground under the player, so the ceiling follows the terrain when
 * flying over it. The impulse is applied in the same {@link GlidingVelocityEvent} pass as the other
 * flight modules, so it composes with them instead of fighting them.
 */
public final class ElytraFlyClimbModule extends Module {
   private static final String MODULE_NAME = new String("ElytraFlyClimb");
   private static final String MODULE_DESCRIPTION = new String("Набирает высоту на элитре без фейерверков");
   private static final String LABEL_THRUST = new String("Тяга");
   private static final String LABEL_CEILING = new String("Высота");
   private static final String LABEL_SMOOTH = new String("Плавный набор");

   /** Default per-tick upward impulse. */
   private static final float DEFAULT_THRUST = 0.05F;
   /** Default ceiling above the ground, in blocks. */
   private static final float DEFAULT_CEILING = 30.0F;
   /**
    * Hard cap on the upward component. Vanilla glide movement is validated, and pushing beyond
    * roughly one block per tick turns a plausible glide into a rejected position update.
    */
   private static final double MAX_UPWARD_SPEED = 0.95;
   /** Share of the ceiling below which smoothing has already faded the thrust out. */
   private static final double SMOOTH_FADE = 0.8;

   private final SliderSetting thrust = new SliderSetting(LABEL_THRUST, DEFAULT_THRUST, 0.0F, 0.12F).withStep(0.005F);
   private final SliderSetting ceiling = new SliderSetting(LABEL_CEILING, DEFAULT_CEILING, 5.0F, 90.0F).withStep(5.0F);
   private final BooleanSetting smooth = new BooleanSetting(LABEL_SMOOTH, true);

   private final EventListener<GlidingVelocityEvent> glidingVelocityEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;

   private int lastTick = Integer.MIN_VALUE;
   /** Ground height recorded on the tick the current glide started. */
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
         // Sample the ground once per glide; recomputing it every tick would make the ceiling
         // chase whatever the player is currently flying over and cancel the climb.
         this.groundLevel = MC.player.getY() - this.heightAboveGround();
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
      if (nextY > MAX_UPWARD_SPEED) {
         // Keep the already-climbed part of the impulse instead of dropping the whole tick.
         nextY = Math.max(velocity.y, MAX_UPWARD_SPEED);
      }

      event.setVelocity(new Vec3(velocity.x, nextY, velocity.z));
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

   /** Height above the recorded take-off level, or -1 when no glide is active. */
   public double climbedHeight() {
      if (MC.player == null || !MC.player.isFallFlying() || Double.isNaN(this.groundLevel)) {
         return -1.0;
      }
      return MC.player.getY() - this.groundLevel;
   }
}
