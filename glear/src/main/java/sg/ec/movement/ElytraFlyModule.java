package sg.ec.movement;

import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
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
 * ElytraFly — sustained flight without fireworks.
 *
 * <p>Two modes, selectable with {@code Режим}:
 *
 * <ul>
 *   <li>{@code Boost} (default) — a direct port of MotherHack ElytraPlus's 2b2t {@code Boost}
 *       (the "Fly" preset: Boost + onlySpace). While fall-flying, every tick adds
 *       {@code Фактор/10} blocks of forward velocity — Grim rubber-bands the movement, which is the
 *       point: client-side velocity keeps accumulating while the server keeps rewinding, so bps
 *       grows very fast. When the module is disabled the injected acceleration stops and the
 *       accumulated velocity carries the glide on at a speed no flags hinder anymore. Rockets are
 *       never used; the elytra is the engine. {@code Авто-рекаст} re-sends START_FALL_FLYING when the
 *       glide state drops mid-air, which is what makes the flight effectively infinite.
 *       <b>This mode is expected to produce {@code failed Simulation} flags on Grim</b> — that is
 *       how the technique works, so keep {@code Фактор} low if you want fewer of them.</li>
 *   <li>{@code Тяга} (legacy) — a per-tick upward impulse added through {@link GlidingVelocityEvent},
 *       capped by {@link #CLIMB_SPEED_SHARE}. Climbs on lenient/absent movement checks; Grim rejects
 *       it immediately. Kept for servers without Grim.</li>
 * </ul>
 *
 * <p><b>Speed envelope (Boost).</b> {@code Макс. скорость} caps the horizontal component after every
 * tick's boost (Scaled like MotherHack's {@code SpeedLimit}); the default 6.0 blocks/tick is
 * exactly the ~120 bps the preset is tuned for. Set {@code Лимит скорости} off to let velocity
 * accumulate without bound — at your own risk: with rubber-banding the movement desyncs hard, and
 * an uncapped velocity carries you extremely far on disable.
 *
 * <p><b>Ceiling (Тяга).</b> {@code Высота} is measured from the ground level recorded when the glide
 * starts. It is only trusted when that ground is close by; taking off high above the terrain would
 * otherwise turn the ceiling into "current height plus the setting" and silently disable it.
 * When the level is unknown the module falls back to a plain additive climb.
 */
public final class ElytraFlyModule extends Module {
   private static final String MODULE_NAME = new String("ElytraFly");
   private static final String MODULE_DESCRIPTION = new String("Набирает высоту на элитре без фейерверков");
   private static final String LABEL_MODE = new String("Режим");
   private static final String LABEL_FACTOR = new String("Фактор");
   private static final String LABEL_ONLY_SPACE = new String("Только пробел");
   private static final String LABEL_LIMIT = new String("Лимит скорости");
   private static final String LABEL_MAX_SPEED = new String("Макс. скорость, б/т");
   private static final String LABEL_AUTO_RECAST = new String("Авто-рекаст");
   private static final String LABEL_THRUST = new String("Тяга");
   private static final String LABEL_CEILING = new String("Высота");
   private static final String LABEL_SMOOTH = new String("Плавный набор");
   private static final String MODE_BOOST = new String("Boost");
   private static final String MODE_THRUST = new String("Тяга");

   /** MotherHack ElytraPlus default factor; 100 points of factor = 10 blocks/tick of boost. */
   private static final float DEFAULT_FACTOR = 5.86F;
   /** Speed cap matching the ~120 bps the preset is tuned for (6.0 blocks/tick × 20 ticks). */
   private static final float DEFAULT_MAX_SPEED = 6.0F;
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

   private final ModeSetting modeSetting = new ModeSetting(LABEL_MODE, new SettingOption(MODE_BOOST), new SettingOption(MODE_THRUST));
   private final SliderSetting factor = new SliderSetting(LABEL_FACTOR, DEFAULT_FACTOR, 0.1F, 10.0F)
      .withStep(0.01F)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final BooleanSetting onlySpace = new BooleanSetting(LABEL_ONLY_SPACE, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final BooleanSetting limit = new BooleanSetting(LABEL_LIMIT, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final SliderSetting maxSpeed = new SliderSetting(LABEL_MAX_SPEED, DEFAULT_MAX_SPEED, 0.5F, 10.0F)
      .withStep(0.1F)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST) && this.limit.getValue());
   private final BooleanSetting autoRecast = new BooleanSetting(LABEL_AUTO_RECAST, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_BOOST));
   private final SliderSetting thrust = new SliderSetting(LABEL_THRUST, DEFAULT_THRUST, 0.0F, 0.12F)
      .withStep(0.005F)
      .visibleWhen(() -> this.modeSetting.is(MODE_THRUST));
   private final SliderSetting ceiling = new SliderSetting(LABEL_CEILING, DEFAULT_CEILING, 5.0F, 90.0F)
      .withStep(5.0F)
      .visibleWhen(() -> this.modeSetting.is(MODE_THRUST));
   private final BooleanSetting smooth = new BooleanSetting(LABEL_SMOOTH, true)
      .visibleWhen(() -> this.modeSetting.is(MODE_THRUST));

   private final EventListener<GlidingVelocityEvent> glidingVelocityEventListener;
   private final EventListener<PlayerTickEvent> playerTickEventListener;

   private int lastTick = Integer.MIN_VALUE;
   /** Take-off ground height, or {@code NaN} when it could not be trusted. */
   private double groundLevel = Double.NaN;
   private boolean wasGliding;

   public ElytraFlyModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.glidingVelocityEventListener = this::onGlidingVelocity;
      this.playerTickEventListener = this::onPlayerTick;
      this.addSettings(new Setting[]{this.modeSetting, this.factor, this.onlySpace, this.limit, this.maxSpeed,
         this.autoRecast, this.thrust, this.ceiling, this.smooth});
   }

   @Override
   public void onDisable() {
      this.lastTick = Integer.MIN_VALUE;
      this.groundLevel = Double.NaN;
      this.wasGliding = false;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null) {
         return;
      }

      if (this.modeSetting.is(MODE_BOOST)) {
         // Boost keeps the glide alive on its own: the 2b2t flying there never bothers to reland, and
         // a dropped glide state would silently turn the accumulated speed into a fall.
         boolean wantJump = !this.onlySpace.getValue() || MC.options.keyJump.isDown();
         if (this.autoRecast.getValue() && wantJump && !MC.player.isFallFlying() && !MC.player.onGround()
               && MC.player.getDeltaMovement().y < 0.0 && this.hasElytra()) {
            MC.player.startFallFlying();
            MC.player.connection.send(new ServerboundPlayerCommandPacket(MC.player, Action.START_FALL_FLYING));
         }
      }

      if (!MC.player.isFallFlying()) {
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
      if (MC.player == null || !MC.player.isFallFlying()) {
         return;
      }

      if (this.modeSetting.is(MODE_BOOST)) {
         this.applyBoost(event);
         return;
      }

      if (!this.modeSetting.is(MODE_THRUST)) {
         return;
      }
      if (MC.level == null) {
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
    * MotherHack ElytraPlus {@code doBoost}, 2b2t branch, 1:1: add {@code Фактор/10} blocks of forward
    * velocity every tick; no requirement to be moving, only the trigger condition. The server is
    * expected to reject the movement — the client-side velocity keeps growing until a limit or the
    * module being disabled.
    */
   private void applyBoost(GlidingVelocityEvent event) {
      boolean trigger = !this.onlySpace.getValue() || MC.options.keyJump.isDown();
      Vec3 velocity = event.getVelocity();

      if (trigger) {
         double boost = this.factor.getValue().doubleValue() / 10.0;
         double yawRad = Math.toRadians(MC.player.getYRot());
         // 1:1 with forwardWithoutStrafe: { -sin(yaw), cos(yaw) } is the vanilla forward vector.
         velocity = new Vec3(velocity.x - Math.sin(yawRad) * boost, velocity.y, velocity.z + Math.cos(yawRad) * boost);
      }

      if (this.limit.getValue()) {
         double speed = Math.hypot(velocity.x, velocity.z);
         double max = this.maxSpeed.getValue().doubleValue();
         if (speed > max) {
            double scale = max / speed;
            velocity = new Vec3(velocity.x * scale, velocity.y, velocity.z * scale);
         }
      }

      event.setVelocity(velocity);
   }

   private boolean hasElytra() {
      return MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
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
