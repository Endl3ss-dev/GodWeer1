// Adapted from LiquidBounce Scaffold, Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import sg.ec.*;

final class ScaffoldTower {
   final ModeSetting mode = ScaffoldModule.choice("Tower", "None", "Motion", "Pulldown", "Karhu", "Vulcan", "Hypixel");
   private final SliderSetting motion = new SliderSetting("Motion", .42f, 0, 1).withStep(.01f).visibleWhen(() -> mode.is("Motion"));
   private final SliderSetting height = new SliderSetting("TriggerHeight", .78f, .76f, 1).withStep(.01f).visibleWhen(() -> mode.is("Motion"));
   private final SliderSetting slow = new SliderSetting("Slow", 1, 0, 3).withStep(.01f).visibleWhen(() -> mode.is("Motion"));
   private final SliderSetting trigger = new SliderSetting("Trigger", .1f, 0, .2f).withStep(.01f).visibleWhen(() -> mode.is("Pulldown"));
   private final SliderSetting karhuTimer = new SliderSetting("Karhu Timer", 5, .1f, 10).withStep(.1f).visibleWhen(() -> mode.is("Karhu"));
   private final BooleanSetting pull = new BooleanSetting("Pulldown", true).visibleWhen(() -> mode.is("Karhu"));
   private final SliderSetting threshold = new SliderSetting("Karhu Trigger", .06f, 0, .2f).withStep(.01f)
      .visibleWhen(() -> mode.is("Karhu") && pull.getValue());
   private double takeoff = Double.NaN;
   private boolean armed;
   private boolean grounded;

   void register(ScaffoldModule module) {
      module.addSettings(mode, motion, height, slow, trigger, karhuTimer, pull, threshold);
   }

   void reset() {
      takeoff = Double.NaN;
      armed = grounded = false;
   }

   void jumped(LocalPlayer player) {
      takeoff = player.getY();
      grounded = armed = true;
   }

   void tick(LocalPlayer player, boolean supported, boolean moving) {
      Vec3 velocity = player.getDeltaMovement();
      double y = velocity.y;
      if (!player.onGround() && grounded) {
         grounded = false;
         if (mode.is("Karhu")) TickRateScale.override(karhuTimer.getValue(), 50);
      }
      if (mode.is("Hypixel")) {
         if (Math.hypot(velocity.x, velocity.z) > .01) return;
         if (player.onGround()) y = .42;
         else if (y <= 0 && y >= -.09) y = -.38;
      } else if (!supported) {
         return;
      } else if (mode.is("Motion")) {
         if (Double.isNaN(takeoff) || player.getY() <= takeoff + height.getValue()) return;
         takeoff = (int)player.getY();
         player.setPos(player.getX(), takeoff, player.getZ());
         player.setDeltaMovement(velocity.x * slow.getValue(), motion.getValue(), velocity.z * slow.getValue());
         return;
      } else if (mode.is("Vulcan")) {
         y = player.tickCount % 2 == 0 ? .7 : moving ? .42f : .6;
      } else if (armed && !player.onGround()) {
         if (mode.is("Pulldown") && y < trigger.getValue()) y = -1;
         else if (mode.is("Karhu") && pull.getValue() && y < threshold.getValue()) y -= 1;
         else return;
         armed = false;
      }
      if (y != velocity.y) player.setDeltaMovement(velocity.x, y, velocity.z);
   }
}
