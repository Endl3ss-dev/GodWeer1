package sg.ec.movement;

import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.ClientProtocolVersion;
import sg.ec.EventListener;
import sg.ec.GlidingVelocityEvent;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PacketReceiveEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.mx.LivingEntityAccessor;

/**
 * ElytraFly v2 — a rewrite of {@link ElytraFlyModule} that works on modern protocols (1.21.2+
 * and therefore 26.2) instead of only behind ViaFabric 1.17.1.
 *
 * <p><b>Why v1 breaks above 1.17.1:</b> v1 overwrote the client velocity every tick with
 * hand-rolled constants ({@code 0.08} horizontal, {@code 0.29}/{@code 0.301} vertical alternating
 * by tick parity). Those are the numbers of the old vanilla glide formula. From 1.21.2 on the
 * vanilla glide step changed (gravity term, drag, the look-based lift and the slow-fall handling),
 * and the server validates glide movement itself, so a constant velocity is either clamped back or
 * rejected as a position mismatch. v1 has no protocol check at all — the "only 1.17.1" line is
 * just a chat message.
 *
 * <p><b>How v2 works:</b> it does not invent the physics. It hooks the exact place vanilla computes
 * the glide step ({@code LivingEntity#updateFallFlyingMovement}) via {@link GlidingVelocityEvent}
 * and rewrites the <em>result</em>, so the client still runs the real 26.2 elytra maths and the
 * server receives movement consistent with its own model. That is why the same code works on every
 * protocol without a version branch. On top of that:
 *
 * <ul>
 *   <li>the look direction is clamped to a configurable pitch window, so steep dives cannot turn
 *       the glide into a vertical drop;</li>
 *   <li>{@code Ускорение} adds a forward impulse along the look direction — the modern replacement
 *       for v1's fixed vertical constant;</li>
 *   <li>{@code Гравитация} scales the real effective gravity (potion effects and attributes
 *       included), so slow falling and levitation keep working;</li>
 *   <li>{@code Авто-взлёт} jumps from the ground and re-sends {@code START_FALL_FLYING} until the
 *       server accepts it, instead of sending the packet once;</li>
 *   <li>server teleports and velocity corrections reset the per-tick guard.</li>
 * </ul>
 */
public final class ElytraFlyV2Module extends Module {
   private static final String MODULE_NAME = new String("ElytraFlyv2");
   private static final String MODULE_DESCRIPTION = new String("Полёт на элитрах через ванильную физику (работает на 26.2)");
   private static final String LABEL_AUTO_TAKEOFF = new String("Авто-взлёт");
   private static final String LABEL_PITCH_LIMIT = new String("Предел наклона");
   private static final String LABEL_BOOST = new String("Ускорение");
   private static final String LABEL_GRAVITY = new String("Гравитация");

   /** Default pitch window, matching the value v1 clamped to. */
   private static final float DEFAULT_PITCH_LIMIT = 30.0F;
   /** How strongly the horizontal velocity is pulled towards the look direction (0..1). */
   private static final double STEER_STRENGTH = 0.08;
   /**
    * Default gravity scale. {@code 0.0} cancels the gravity term of the vanilla glide step, which
    * is what makes the player sustain altitude instead of sinking. Cancelling a subtraction is
    * gentler than injecting extra velocity, so it survives a check that validates glide movement.
    */
   private static final float DEFAULT_GRAVITY_SCALE = 0.0F;
   /** Vertical share of the boost impulse; a full look-vector boost would behave like a rocket. */
   private static final double BOOST_VERTICAL_SHARE = 0.35;
   /** Below this squared speed the boost is skipped, avoiding jitter at a standstill. */
   private static final double MIN_BOOST_SPEED_SQR = 1.0E-6;
   /** Takeoff packet retry interval in ticks; a packet sent on the jump tick is often dropped. */
   private static final int TAKEOFF_RETRY_TICKS = 3;

   private final BooleanSetting autoTakeoff = new BooleanSetting(LABEL_AUTO_TAKEOFF, true);
   private final SliderSetting pitchLimit = new SliderSetting(LABEL_PITCH_LIMIT, DEFAULT_PITCH_LIMIT, 0.0F, 90.0F).withStep(5.0F);
   private final SliderSetting boost = new SliderSetting(LABEL_BOOST, 0.0F, 0.0F, 0.12F).withStep(0.005F);
   private final SliderSetting gravity = new SliderSetting(LABEL_GRAVITY, DEFAULT_GRAVITY_SCALE, 0.0F, 2.0F).withStep(0.05F);

   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<GlidingVelocityEvent> glidingVelocityEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;

   /** Tick of the last rewritten glide step, so one step is rewritten at most once per tick. */
   private int lastGlideTick = Integer.MIN_VALUE;
   /** Tick the takeoff packet was last sent on, or -1 while no takeoff is in progress. */
   private int takeoffSentTick = -1;

   public ElytraFlyV2Module() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.playerTickEventListener = this::onPlayerTick;
      this.glidingVelocityEventListener = this::onGlidingVelocity;
      this.packetReceiveEventListener = this::onPacketReceive;
      this.addSettings(new Setting[]{this.autoTakeoff, this.pitchLimit, this.boost, this.gravity});
   }

   @Override
   public void onEnable() {
      this.lastGlideTick = Integer.MIN_VALUE;
      this.takeoffSentTick = -1;
   }

   @Override
   public void onDisable() {
      this.lastGlideTick = Integer.MIN_VALUE;
      this.takeoffSentTick = -1;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || MC.level == null) {
         return;
      }
      if (!this.hasElytraEquipped()) {
         this.takeoffSentTick = -1;
         return;
      }
      if (MC.player.isFallFlying()) {
         this.takeoffSentTick = -1;
      } else {
         this.tryTakeoff();
      }
   }

   private boolean hasElytraEquipped() {
      return MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
   }

   /**
    * v1 jumped and sent a single {@code START_FALL_FLYING} in the same tick, which servers usually
    * ignore because the client is still grounded when the packet arrives. Here the jump goes out
    * first and the packet is re-sent a few ticks later, while the player is actually rising.
    */
   private void tryTakeoff() {
      if (!this.autoTakeoff.getValue() || MC.gui.screen() != null) {
         return;
      }
      if (MC.player.onGround()) {
         MC.player.jumpFromGround();
         this.takeoffSentTick = MC.player.tickCount;
         return;
      }
      if (MC.player.getDeltaMovement().y > 0.0
         && (this.takeoffSentTick < 0 || MC.player.tickCount - this.takeoffSentTick >= TAKEOFF_RETRY_TICKS)) {
         MC.player.startFallFlying();
         if (MC.player.connection != null) {
            MC.player.connection.send(
               new ServerboundPlayerCommandPacket(MC.player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING)
            );
         }
         this.takeoffSentTick = MC.player.tickCount;
      }
   }

   /**
    * Adjusts the glide step vanilla computed for the active protocol. Returning a velocity derived
    * from that step — rather than an invented constant — is what makes this protocol-independent.
    */
   private void onGlidingVelocity(GlidingVelocityEvent event) {
      if (MC.player == null || MC.level == null || !MC.player.isFallFlying()) {
         return;
      }

      int tick = MC.player.tickCount;
      if (tick == this.lastGlideTick) {
         return;
      }
      this.lastGlideTick = tick;

      // 1) Pitch window. Clamping the movement direction instead of the camera leaves the player's
      //    view untouched while producing the same flight profile v1 enforced.
      float limit = this.pitchLimit.getValue().floatValue();
      float clampedPitch = Mth.clamp(MC.player.getXRot(), -limit, limit);
      Vec3 look = Vec3.directionFromRotation(clampedPitch, MC.player.getYRot());

      Vec3 velocity = event.getVelocity();

      // 2) Gravity scaling. The vanilla glide step adds exactly
      //       g * (-1 + cos^2(pitch) * 0.75)
      //    to the vertical component, so removing a share of *that* term is what cancels the sink.
      //    Scaling g itself would be wrong by a factor of four at level flight.
      double gravityScale = this.gravity.getValue().doubleValue();
      if (gravityScale != 1.0 && !MC.player.hasEffect(MobEffects.LEVITATION)) {
         double effectiveGravity = ((LivingEntityAccessor)MC.player).dimasik$getEffectiveGravity();
         // Vanilla halves the gravity term to 0.01 while descending under slow falling.
         if (velocity.y <= 0.0 && MC.player.hasEffect(MobEffects.SLOW_FALLING)) {
            effectiveGravity = Math.min(effectiveGravity, 0.01);
         }
         float pitchRadians = MC.player.getXRot() * (float)(Math.PI / 180.0);
         double cos = Mth.cos((double)pitchRadians);
         double gravityTerm = effectiveGravity * (-1.0 + cos * cos * 0.75);
         velocity = velocity.add(0.0, gravityTerm * (gravityScale - 1.0), 0.0);
      }

      // 3) Steering. Only the horizontal part is redirected, so the vertical component stays
      //    exactly as the server computed it.
      double speed = velocity.horizontalDistance();
      double lookHorizontal = Math.hypot(look.x, look.z);
      if (speed > 1.0E-4 && lookHorizontal > 1.0E-6) {
         velocity = velocity.add(
            (look.x / lookHorizontal * speed - velocity.x) * STEER_STRENGTH,
            0.0,
            (look.z / lookHorizontal * speed - velocity.z) * STEER_STRENGTH
         );
      }

      // 4) Boost along the clamped look direction.
      double boostValue = this.boost.getValue().doubleValue();
      if (boostValue > 0.0 && velocity.horizontalDistanceSqr() > MIN_BOOST_SPEED_SQR) {
         velocity = velocity.add(look.x * boostValue, look.y * boostValue * BOOST_VERTICAL_SHARE, look.z * boostValue);
      }

      event.setVelocity(velocity);
   }

   /**
    * A server teleport or velocity correction means the client prediction diverged, so clear the
    * per-tick guard and let the next glide step be rewritten.
    */
   private void onPacketReceive(PacketReceiveEvent event) {
      if (event.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.lastGlideTick = Integer.MIN_VALUE;
         this.takeoffSentTick = -1;
         return;
      }
      if (MC.player != null
         && event.getPacket() instanceof ClientboundSetEntityMotionPacket motion
         && motion.id() == MC.player.getId()) {
         this.lastGlideTick = Integer.MIN_VALUE;
      }
   }

   /**
    * Protocol the module currently runs under: {@code "native"} when ViaFabricPlus is absent,
    * otherwise the version it emulates. Informational only — the physics needs no branch.
    */
   public String protocolLabel() {
      var version = ClientProtocolVersion.getTargetVersion();
      return version == null ? "native" : version.getName();
   }

   public boolean isGliding() {
      return MC.player != null && MC.player.isFallFlying();
   }
}
