package sg.ec.movement;

import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEntityDataPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.ClientProtocolVersion;
import sg.ec.EventListener;
import sg.ec.LocalPlayerMoveEvent;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.ModeSetting;
import sg.ec.PacketReceiveEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.Setting;
import sg.ec.SettingOption;
import sg.ec.SliderSetting;

/**
 * ElytraFlyCreative — the 1.17.1 fall-flying bypass for ViaFabric, ported from the
 * {@code ElytraFly} module in the {@code ctln} client.
 *
 * <p><b>Why a separate module.</b> {@link ElytraFlyClimbModule} edits the velocity vanilla computed
 * for the glide, which only exists while the server actually believes the player is gliding. On a
 * 1.17.1 protocol the elytra step is computed differently and, more importantly, servers of that era
 * accept a glide whose motion is produced by creative flight. The bypass therefore does not touch
 * the glide maths at all: it puts the client into creative flight while the elytra is equipped,
 * leaves the fall-flying state alone, and lets creative flight move the player. The server sees an
 * ordinary glide, so nothing is rejected.
 *
 * <p>Mechanics carried over from {@code ctln} {@code ElytraFlyGlide}:
 *
 * <ul>
 *   <li>creative flight is switched on only while an elytra is in the chest slot, and off whenever it
 *       is not, so walking around normally is unaffected;</li>
 *   <li>{@code START_FALL_FLYING} is re-sent every tick, because the 1.17.1 server drops the flag on
 *       its own and the client must keep re-asserting it;</li>
 *   <li>{@code Flying speed} is the creative flight rate; the value is divided by 15 because that is
 *       how {@code ctln} scaled its "Скорость" slider, whose range is expressed in the same units as
 *       the vanilla default of {@code 0.05};</li>
 *   <li>{@link ModeSetting NCP strict} emits the tiny synthetic vertical velocities that the era's
 *       movement check expects from a glide instead of a perfectly flat one;</li>
 *   <li>vanilla's own elytra data update is swallowed so the client and the server do not fight over
 *       the fall-flying flag.</li>
 * </ul>
 *
 * <p>The module deliberately does nothing above 1.17.1: on a modern protocol creative flight is
 * detected server-side and the trick is what gets you kicked, so the check simply makes the module
 * inert there.
 */
public final class ElytraFlyCreativeModule extends Module {
   private static final String MODULE_NAME = new String("ElytraFlyCreative");
   private static final String MODULE_DESCRIPTION = new String("Байпас элитры через креативный полёт для 1.17.1");
   private static final String LABEL_SPEED = new String("Скорость");
   private static final String LABEL_VERTICAL = new String("Вертикально");
   private static final String LABEL_NCP = new String("NCP strict");
   private static final String LABEL_RESTART = new String("Держать элитру");

   private static final String NCP_OFF = new String("Выкл");
   private static final String NCP_OLD = new String("Old");
   private static final String NCP_NEW = new String("New");
   private static final String NCP_MOTION = new String("Motion");

   /** Vanilla creative flying speed; the slider is expressed relative to this, as in ctln. */
   private static final float VANILLA_FLYING_SPEED = 0.05F;
   /** ctln divided its speed slider by 15 to reach a flying speed. */
   private static final float SPEED_DIVISOR = 15.0F;
   /** Default creative flying speed, i.e. 0.75 / 15. */
   private static final float DEFAULT_SPEED = 0.75F;
   /**
    * Synthetic vertical velocities of the era's movement check, taken verbatim from ctln. They are
    * not zero on purpose: a glide that reports exactly zero vertical motion is what the check flags.
    */
   private static final double NCP_NEW_Y = -1.0000889E-12;
   private static final double NCP_MOTION_Y = -4.0003556E-12;
   private static final double NCP_OLD_Y_BASE = 2.0E-4;
   private static final double NCP_OLD_Y_JITTER = 1.0E-6;
   /** Horizontal wobble ctln used on the strict modes while barely moving. */
   private static final double WOBBLE_RADIUS = 0.12;
   private static final float WOBBLE_STEP_DEGREES = 4.5F;
   private static final int WOBBLE_PERIOD = 80;
   /** ctln stopped applying the wobble below this horizontal speed. */
   private static final double WOBBLE_MAX_SPEED = 0.121;
   /** The 1.17.1 protocol number the bypass is meant for. */
   private static final int LEGACY_PROTOCOL = 755;

   private final SliderSetting speed = new SliderSetting(LABEL_SPEED, DEFAULT_SPEED, 0.1F, 5.0F).withStep(0.05F);
   private final BooleanSetting vertical = new BooleanSetting(LABEL_VERTICAL, false);
   private final ModeSetting ncpStrict = new ModeSetting(LABEL_NCP,
      new SettingOption(NCP_OFF), new SettingOption(NCP_OLD), new SettingOption(NCP_NEW), new SettingOption(NCP_MOTION));
   private final BooleanSetting keepElytra = new BooleanSetting(LABEL_RESTART, true);

   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<LocalPlayerMoveEvent> localPlayerMoveEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;

   private boolean wasActive;
   private int lastMoveTick = Integer.MIN_VALUE;

   public ElytraFlyCreativeModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.playerTickEventListener = this::onPlayerTick;
      this.localPlayerMoveEventListener = this::onLocalPlayerMove;
      this.packetReceiveEventListener = this::onPacketReceive;
      this.addSettings(new Setting[]{this.speed, this.vertical, this.ncpStrict, this.keepElytra});
   }

   @Override
   public void onDisable() {
      this.restoreFlight();
      this.wasActive = false;
      this.lastMoveTick = Integer.MIN_VALUE;
   }

   /**
    * True only on the protocol the bypass is written for. The module stays registered on every
    * version, it simply refuses to act where the trick is detected.
    */
   private boolean applies() {
      var target = ClientProtocolVersion.getTargetVersion();
      return target != null && target.getVersion() <= LEGACY_PROTOCOL;
   }

   private boolean hasElytra() {
      return MC.player != null && MC.player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || !this.applies()) {
         this.restoreFlight();
         this.wasActive = false;
         return;
      }

      if (!this.hasElytra()) {
         // Out of the elytra the trick has nothing to hide behind; creative flight would be obvious.
         this.restoreFlight();
         this.wasActive = false;
         return;
      }

      Abilities abilities = MC.player.getAbilities();
      if (!this.wasActive) {
         this.wasActive = true;
      }

      if (this.keepElytra.getValue()
         && !MC.player.isFallFlying()
         && MC.player.connection != null
         && MC.player.getDeltaMovement().y < 0.0) {
         // ctln re-sent this every tick: a 1.17.1 server drops the flag on its own, so the client
         // has to keep re-asserting it instead of sending it once.
         MC.player.connection.send(new ServerboundPlayerCommandPacket(MC.player, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
      }

      abilities.flying = true;
   }

   /**
    * Creative flight moves the player, so the module only has to steer the vertical component and
    * keep the horizontal speed inside what a glide could plausibly produce. {@link LocalPlayerMoveEvent}
    * cannot carry a replacement vector (it only cancels), so the movement is set directly on the
    * player - the same way the other flight modules in this client do it.
    */
   private void onLocalPlayerMove(LocalPlayerMoveEvent event) {
      if (MC.player == null || !this.applies() || !this.hasElytra()) {
         return;
      }

      int tick = MC.player.tickCount;
      if (tick == this.lastMoveTick) {
         return;
      }
      this.lastMoveTick = tick;

      // The rate comes from the setting, not from the Abilities instance: ctln only ever writes
      // flying speed, so a getter is not something this project can rely on existing.
      float flyingSpeed = this.speed.getValue() / SPEED_DIVISOR;
      Abilities abilities = MC.player.getAbilities();
      abilities.flying = true;
      abilities.setFlyingSpeed(flyingSpeed);
      double y;
      if (this.vertical.getValue()) {
         if (MC.options.keyJump.isDown()) {
            y = flyingSpeed;
         } else if (MC.options.keyShift.isDown()) {
            y = -flyingSpeed;
         } else {
            y = this.strictVertical();
         }
      } else {
         y = this.strictVertical();
      }

      Vec3 velocity = MC.player.getDeltaMovement();
      double x = velocity.x;
      double z = velocity.z;

      // A strict NCP mode expects every second tick to be flat, so horizontal motion is dropped there.
      boolean motionMode = this.ncpStrict.is(NCP_MOTION);
      if (motionMode && tick % 3 == 0) {
         x = 0.0;
         z = 0.0;
      }

      // While barely moving, ctln walked a small circle so the movement never degenerates to zero.
      if ((this.ncpStrict.is(NCP_NEW) || this.ncpStrict.is(NCP_MOTION))
         && Math.abs(x) < WOBBLE_MAX_SPEED
         && Math.abs(z) < WOBBLE_MAX_SPEED) {
         float radians = (float)Math.toRadians(WOBBLE_STEP_DEGREES * (tick % WOBBLE_PERIOD));
         x = Math.sin(radians) * WOBBLE_RADIUS;
         z = Math.cos(radians) * WOBBLE_RADIUS;
      }

      MC.player.setDeltaMovement(x, y, z);
   }

   /** The vertical value each strict mode sends, mirroring ctln's switch. */
   private double strictVertical() {
      if (this.ncpStrict.is(NCP_NEW)) {
         return NCP_NEW_Y;
      }
      if (this.ncpStrict.is(NCP_MOTION)) {
         return NCP_MOTION_Y;
      }
      if (this.ncpStrict.is(NCP_OLD)) {
         return NCP_OLD_Y_BASE - (MC.player.tickCount % 2 == 0 ? 0.0 : NCP_OLD_Y_JITTER) + Math.random() * (NCP_OLD_Y_JITTER * 0.9);
      }
      return 0.0;
   }

   /**
    * ctln swallowed vanilla's own elytra metadata update, so the server's fall-flying flag did not
    * keep flipping the client state back while the bypass was active.
    */
   private void onPacketReceive(PacketReceiveEvent event) {
      if (!this.applies() || MC.player == null || !this.hasElytra()) {
         return;
      }
      Packet<?> packet = event.getPacket();
      if (packet instanceof ClientboundSetEntityDataPacket data
         && data.id() == MC.player.getId()
         && !data.packedItems().isEmpty()) {
         event.setCancelled(true);
      }
   }

   /** Drops creative flight so disabling the module cannot leave the player hovering. */
   private void restoreFlight() {
      if (MC.player == null) {
         return;
      }
      Abilities abilities = MC.player.getAbilities();
      if (this.wasActive) {
         abilities.flying = false;
         abilities.setFlyingSpeed(VANILLA_FLYING_SPEED);
      }
   }

   /** True while the bypass is actually driving the player, for a HUD indicator. */
   public boolean isActive() {
      return this.wasActive && MC.player != null && MC.player.getAbilities().flying;
   }

   /** Whether the current protocol is the one this bypass targets. */
   public boolean isSupported() {
      return this.applies();
   }
}
