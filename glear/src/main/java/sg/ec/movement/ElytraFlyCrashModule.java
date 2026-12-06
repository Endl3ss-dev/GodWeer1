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
 * ElytraFlyCrash — refuses to let an automated glide fly you into terrain.
 *
 * <p>Every flight helper in this client optimises <em>for</em> speed, so they share one failure
 * mode: they steer you into a wall, a cliff or the ground and the hit is taken at glide speed.
 * This module is purely defensive and stacks on top of any of them, because it edits the same
 * {@link GlidingVelocityEvent} result the others write to.
 *
 * <p>Each tick it casts a probe along the direction of travel — not along the camera, since during
 * a glide the velocity is what actually carries you into the block. On contact the horizontal
 * velocity is flattened by a configurable amount so the glide keeps flying, just not into the
 * obstacle. An optional vertical probe catches the separate case of sinking towards ground that is
 * not straight ahead.
 *
 * <p>It never cancels the glide and never sends a packet: it only redirects the client's own
 * predicted velocity, so the server sees an ordinary legal movement correction.
 */
public final class ElytraFlyCrashModule extends Module {
   private static final String MODULE_NAME = new String("ElytraFlyCrash");
   private static final String MODULE_DESCRIPTION = new String("Не даёт элитре влететь в блок при автополёте");
   private static final String LABEL_LOOKAHEAD = new String("Дистанция");
   private static final String LABEL_BRAKE = new String("Торможение");
   private static final String LABEL_VERTICAL = new String("Защита от земли");

   /** Default reach of the horizontal probe, in blocks ahead of the player. */
   private static final float DEFAULT_LOOKAHEAD = 4.0F;
   /** Default share of horizontal velocity that survives contact. */
   private static final float DEFAULT_BRAKE = 0.35F;
   /** Height above the feet at which the probe is cast, so low ledges still register. */
   private static final double PROBE_HEIGHT = 0.6;
   /** Length of the vertical probe below the player. */
   private static final double GROUND_PROBE = 2.5;
   /** Below this squared speed there is nothing worth saving. */
   private static final double MIN_SPEED_SQR = 1.0E-4;

   private final SliderSetting lookahead = new SliderSetting(LABEL_LOOKAHEAD, DEFAULT_LOOKAHEAD, 1.0F, 10.0F).withStep(0.5F);
   private final SliderSetting brake = new SliderSetting(LABEL_BRAKE, DEFAULT_BRAKE, 0.0F, 1.0F).withStep(0.05F);
   private final BooleanSetting verticalProtection = new BooleanSetting(LABEL_VERTICAL, true);

   private final EventListener<GlidingVelocityEvent> glidingVelocityEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;

   /** True while the previous tick deflected the glide, purely for a HUD indicator. */
   private boolean blocking;
   /** Guard so one tick's glide step is rewritten at most once. */
   private int lastTick = Integer.MIN_VALUE;

   public ElytraFlyCrashModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.glidingVelocityEventListener = this::onGlidingVelocity;
      this.playerTickEventListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.lookahead, this.brake, this.verticalProtection});
   }

   @Override
   public void onDisable() {
      this.blocking = false;
      this.lastTick = Integer.MIN_VALUE;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || !MC.player.isFallFlying()) {
         this.blocking = false;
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

      Vec3 velocity = event.getVelocity();
      double speed = velocity.horizontalDistance();
      if (speed * speed < MIN_SPEED_SQR) {
         this.blocking = false;
         return;
      }

      Vec3 eye = MC.player.position().add(0.0, PROBE_HEIGHT, 0.0);
      Vec3 heading = new Vec3(velocity.x / speed, 0.0, velocity.z / speed);
      boolean wall = this.hits(eye, eye.add(heading.scale(this.lookahead.getValue().floatValue())));

      boolean ground = false;
      if (this.verticalProtection.getValue() && velocity.y < 0.0) {
         ground = this.hits(eye, eye.add(0.0, -GROUND_PROBE, 0.0));
      }

      if (!wall && !ground) {
         this.blocking = false;
         return;
      }
      this.blocking = true;

      if (wall) {
         // Flatten the forward speed but keep the vertical component, so the residual glide can
         // still carry the player up and over the obstacle.
         double keep = this.brake.getValue().floatValue();
         velocity = new Vec3(velocity.x * keep, velocity.y, velocity.z * keep);
      }

      if (ground && velocity.y < 0.0) {
         // Stop sinking instead of bouncing: a bounce reads as a jump and wastes the height.
         velocity = new Vec3(velocity.x, 0.0, velocity.z);
      }

      event.setVelocity(velocity);
   }

   private boolean hits(Vec3 from, Vec3 to) {
      return MC.level.clip(new ClipContext(from, to, Block.COLLIDER, Fluid.NONE, MC.player)).getType() != Type.MISS;
   }

   /** True while the module is actively deflecting the glide. */
   public boolean isBlocking() {
      return this.blocking;
   }
}
