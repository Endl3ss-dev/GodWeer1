// Adapted from LiquidBounce RotationsValueGroup and angle smooth processors.
// Copyright (c) 2015-2026 CCBlueX, GPL-3.0-or-later.
package sg.ec.movement;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.BlockHitResult;
import sg.ec.*;

final class ScaffoldRotations implements MinecraftAccess {
   private final ModeSetting smooth = ScaffoldModule.choice("AngleSmooth", "Linear", "Sigmoid", "Acceleration");
   private final MinMaxSetting horizontal = range("HorizontalTurnSpeed",180,180,0);
   private final MinMaxSetting vertical = range("VerticalTurnSpeed",180,180,0);
   private final MinMaxSetting sigmoidX = range("Sigmoid HorizontalTurnSpeed",180,180,0);
   private final MinMaxSetting sigmoidY = range("Sigmoid VerticalTurnSpeed",180,180,0);
   private final SliderSetting steepness = new SliderSetting("Steepness",10,0,20).withStep(.01f);
   private final SliderSetting midpoint = new SliderSetting("Midpoint",.3f,0,1).withStep(.01f);
   private final MinMaxSetting yawAccel = range("YawAcceleration",20,25,1);
   private final MinMaxSetting pitchAccel = range("PitchAcceleration",20,25,1);
   private final BooleanSetting dynamic = new BooleanSetting("DynamicAccel",false);
   private final SliderSetting coefficient = new SliderSetting("CoefDistance",-1.393f,-2,2).withStep(.001f);
   private final MinMaxSetting crossX = range("YawCrosshairAccel",17,20,1);
   private final MinMaxSetting crossY = range("PitchCrosshairAccel",17,20,1);
   private final BooleanSetting accelError = new BooleanSetting("AccelerationError",true);
   private final SliderSetting accelX = error("YawAccelError"), accelY = error("PitchAccelError");
   private final BooleanSetting constant = new BooleanSetting("ConstantError",true);
   private final SliderSetting constantX = error("YawConstantError"), constantY = error("PitchConstantError");
   private final BooleanSetting slowdown = new BooleanSetting("SigmoidDeceleration",false);
   private final SliderSetting decelSlope = new SliderSetting("Deceleration Steepness",10,0,20).withStep(.01f);
   private final SliderSetting decelMid = new SliderSetting("Deceleration Midpoint",.3f,0,1).withStep(.01f);
   final ModeSetting correction = new ModeSetting("MovementCorrection",2,new SettingOption("Off"),
      new SettingOption("Strict"),new SettingOption("Silent"),new SettingOption("ChangeLook"));
   final SliderSetting threshold = new SliderSetting("ResetThreshold",2,1,180).withStep(.1f);
   final SliderSetting ticks = new SliderSetting("TicksUntilReset",5,1,30).withStep(1);
   float yaw, pitch;

   private static SliderSetting error(String name) { return new SliderSetting(name,.1f,.01f,1).withStep(.01f); }
   private static MinMaxSetting range(String name, float low, float high, float min) {
      return new MinMaxSetting(name, new SliderSetting(name+" Min",low,min,180).withStep(.1f),
         new SliderSetting(name+" Max",high,min,180).withStep(.1f));
   }

   private void children(BooleanSetting parent, Setting<?>... children) {
      parent.setVisibility(() -> smooth.is("Acceleration"));
      for (Setting<?> child : children) child.setVisibility(() -> smooth.is("Acceleration") && parent.getValue());
   }

   void register(ScaffoldModule module, ModeSetting legacy, BooleanSetting lock, BooleanSetting inventory, ModeSetting timing) {
      horizontal.visibleWhen(() -> smooth.is("Linear"));
      vertical.visibleWhen(() -> smooth.is("Linear"));
      sigmoidX.visibleWhen(() -> smooth.is("Sigmoid"));
      sigmoidY.visibleWhen(() -> smooth.is("Sigmoid"));
      steepness.visibleWhen(() -> smooth.is("Sigmoid"));
      midpoint.visibleWhen(() -> smooth.is("Sigmoid"));
      yawAccel.visibleWhen(() -> smooth.is("Acceleration"));
      pitchAccel.visibleWhen(() -> smooth.is("Acceleration"));
      children(dynamic, coefficient, crossX, crossY);
      children(accelError, accelX, accelY);
      children(constant, constantX, constantY);
      children(slowdown, decelSlope, decelMid);
      module.addGroup("Rotations", smooth, horizontal, vertical, sigmoidX, sigmoidY, steepness, midpoint,
         yawAccel, pitchAccel, dynamic, coefficient, crossX, crossY, accelError, accelX, accelY,
         constant, constantX, constantY, slowdown, decelSlope, decelMid, correction, threshold, ticks, inventory, timing);
      module.addGroup("Glear", legacy, lock);
   }

   void reset() { yaw = pitch = 0; }

   private static float sigmoid(double length, float slope, float mid) {
      return (float)(1/(1+Math.exp(-slope*(length/120-mid))));
   }

   void process(float dx, float dy, BlockHitResult target) {
      double length = Math.hypot(dx,dy);
      if (length < 1e-6) { reset(); return; }
      if (!smooth.is("Acceleration")) {
         boolean curved = smooth.is("Sigmoid");
         float factor = curved ? sigmoid(Math.min(180,length),steepness.getValue(),midpoint.getValue()) : 1;
         yaw = dx * (float)Math.min(1,(curved ? sigmoidX : horizontal).sample()*factor/length);
         pitch = dy * (float)Math.min(1,(curved ? sigmoidY : vertical).sample()*factor/length);
         return;
      }
      boolean adaptive = dynamic.getValue() && target != null;
      boolean over = adaptive && MC.hitResult instanceof BlockHitResult hit && hit.getBlockPos().equals(target.getBlockPos());
      float bias = adaptive ? coefficient.getValue()*(float)MC.player.getEyePosition().distanceTo(target.getLocation()) : 0;
      float factor = slowdown.getValue() ? sigmoid(length,decelSlope.getValue(),decelMid.getValue()) : 1;
      yaw = accelerate(dx,yaw,over ? crossX : yawAccel,bias,factor,accelX,constantX);
      pitch = accelerate(dy,pitch,over ? crossY : pitchAccel,bias,factor,accelY,constantY);
   }

   private float accelerate(float target, float previous, MinMaxSetting range, float bias, float factor,
                            SliderSetting proportional, SliderSetting fixed) {
      float delta = Mth.clamp(Mth.wrapDegrees(target-previous),bias-range.sample(),bias+range.sample())*factor;
      var rng = ThreadLocalRandom.current();
      float error = accelError.getValue() ? delta*proportional.getValue()*(2*rng.nextFloat()-1) : 0;
      if (constant.getValue()) error += fixed.getValue()*(2*rng.nextFloat()-1);
      return previous+delta+error;
   }
}
