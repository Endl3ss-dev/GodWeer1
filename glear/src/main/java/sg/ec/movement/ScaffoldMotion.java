// Adapted from LiquidBounce Scaffold, Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;
import sg.ec.*;

final class ScaffoldMotion {
   private final BooleanSetting acceleration = new BooleanSetting("Acceleration", false);
   private final SliderSetting multiplier = new SliderSetting("SpeedMultiplier", .6f, .1f, 3).withStep(.01f).visibleWhen(acceleration::getValue);
   private final BooleanSetting ground = new BooleanSetting("Acceleration OnlyOnGround", false).visibleWhen(acceleration::getValue);
   private final BooleanSetting limiter = new BooleanSetting("SpeedLimiter", false);
   private final SliderSetting limit = new SliderSetting("SpeedLimit", .11f, .01f, .4f).withStep(.01f).visibleWhen(limiter::getValue);
   private final BooleanSetting strafe = new BooleanSetting("Strafe", false);
   private final SliderSetting speed = new SliderSetting("Speed", .247f, 0, 5).withStep(.001f).visibleWhen(strafe::getValue);
   private final BooleanSetting hypixel = new BooleanSetting("Hypixel", false).visibleWhen(strafe::getValue);
   private final BooleanSetting strafeGround = new BooleanSetting("Strafe OnlyOnGround", false).visibleWhen(strafe::getValue);
   private final BooleanSetting sprint = new BooleanSetting("SprintControl", false);
   private final ModeSetting client = sprintMode("Client");
   private final ModeSetting server = sprintMode("Server");
   private final BooleanSetting jump = new BooleanSetting("StrafeOnJump", false);
   private final SliderSetting straight = new SliderSetting("StraightSpeed Min", .48f, .1f, 1).withStep(.01f).visibleWhen(jump::getValue);
   private final SliderSetting straightMax = new SliderSetting("StraightSpeed Max", .49f, .1f, 1).withStep(.01f).minimumFrom(straight).visibleWhen(jump::getValue);
   private final SliderSetting diagonal = new SliderSetting("DiagonalSpeed Min", .48f, .1f, 1).withStep(.01f).visibleWhen(jump::getValue);
   private final SliderSetting diagonalMax = new SliderSetting("DiagonalSpeed Max", .49f, .1f, 1).withStep(.01f).minimumFrom(diagonal).visibleWhen(jump::getValue);
   private boolean grounded;
   private int movingTicks;
   boolean placed;

   private ModeSetting sprintMode(String label) {
      return ScaffoldModule.choice(label, "DoNotChange", "ForceSprint", "ForceNoSprint", "NoSprintOnPlace", "NoSprintOnGround")
         .visibleWhen(sprint::getValue);
   }

   void registerSprint(ScaffoldModule module) {
      module.addSettings(sprint, client, server);
   }

   void register(ScaffoldModule module) {
      speed.visibleWhen(() -> strafe.getValue() && !hypixel.getValue());
      module.addSettings(acceleration, multiplier, ground, strafe, speed, hypixel, strafeGround,
         jump, new MinMaxSetting("StraightSpeed", straight, straightMax),
         new MinMaxSetting("DiagonalSpeed", diagonal, diagonalMax), limiter, limit);
   }

   void disable(LocalPlayer player) {
      if (strafe.getValue() && hypixel.getValue()) {
         Vec3 v = player.getDeltaMovement();
         player.setDeltaMovement(v.x*.5, v.y, v.z*.5);
      }
   }

   void reset() {
      movingTicks = 0;
      grounded = false;
      placed = false;
   }

   private boolean sprinting(ModeSetting mode, boolean original, boolean moving, boolean onGround) {
      if (mode.is("ForceSprint") && moving) return true;
      if (mode.is("ForceNoSprint") || mode.is("NoSprintOnPlace") && placed) return false;
      return mode.is("NoSprintOnGround") ? !onGround : original;
   }

   void input(LocalPlayer player, MovementInputEvent event) {
      Vec3 v = player.getDeltaMovement();
      if (limiter.getValue() && Math.hypot(v.x, v.z) > limit.getValue()) {
         event.setForwardImpulse(0);
         event.setLeftImpulse(0);
         event.setForwardPressed(false);
         event.setBackwardPressed(false);
         event.setRightPressed(false);
         event.setLeftPressed(false);
      }
      if (sprint.getValue()) {
         boolean moving = event.getForwardImpulse() != 0 || event.getLeftImpulse() != 0;
         boolean local = sprinting(client, event.isSprinting(), moving, player.onGround());
         event.setSprinting(sprinting(server, local, moving, player.onGround()));
      }
   }

   void tick(LocalPlayer player, double[] direction) {
      boolean moving = direction != null && (direction[0] != 0 || direction[1] != 0);
      movingTicks = moving ? movingTicks + 1 : 0;
      if (sprint.getValue() && !client.is("DoNotChange")) {
         player.setSprinting(sprinting(client, player.isSprinting(), moving, player.onGround()));
      }
      placed = false;
      Vec3 v = player.getDeltaMovement();
      boolean jumping = jump.getValue() && grounded && !player.onGround() && v.y > 0;
      grounded = player.onGround();
      if (jumping && moving) {
         long step = Math.round(Math.atan2(direction[1], direction[0]) * 4 / Math.PI);
         double amount = step % 2 == 0 ? ScaffoldBridge.distance(straight, straightMax) : ScaffoldBridge.distance(diagonal, diagonalMax);
         double scale = amount / Math.hypot(direction[0], direction[1]);
         player.setDeltaMovement(direction[0] * scale, v.y, direction[1] * scale);
      } else if (strafe.getValue() && moving && (!strafeGround.getValue() || player.onGround())) {
         double amount = speed.getValue();
         if (hypixel.getValue()) {
            amount = player.hasEffect(MobEffects.SPEED) ? .295 : .207;
            if (movingTicks <= 7 || player.tickCount % 20 == 0) amount = .09800000190734863;
         }
         double scale = amount / Math.hypot(direction[0], direction[1]);
         player.setDeltaMovement(direction[0] * scale, v.y, direction[1] * scale);
      } else if (acceleration.getValue() && (!ground.getValue() || player.onGround())) {
         player.setDeltaMovement(v.x * multiplier.getValue(), v.y, v.z * multiplier.getValue());
      }
   }
}
