package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public class RotationStrategy implements MinecraftAccess {
   private RotationStrategy.UpdateRate updateRate = RotationStrategy.UpdateRate.SLOWNESS;
   private float yawTolerance = 360.0F;
   private boolean cameraUnlocked = false;
   private boolean captureCameraOnActivation = false;
   protected boolean returningToCamera = false;
   protected Vec3 targetPosition;
   private static final float DEFAULT_YAW_TOLERANCE = 360.0F;
   private static final float ALTERNATE_DEFAULT_YAW_TOLERANCE = 360.0F;
   private static final float UNRESTRICTED_YAW_TOLERANCE = 360.0F;

   public Vector2f getDesiredRotation() {
      Vec3 eyePosition = MC.player.getEyePosition();
      Vec3 direction = this.targetPosition.subtract(eyePosition).normalize();
      float yaw = (float)Math.toDegrees(Math.atan2(-direction.x, direction.z));
      float invertedPitch = (float)Math.toDegrees(Math.asin(direction.y));
      return new Vector2f(yaw, -invertedPitch);
   }

   public float getYawTolerance() {
      return this.yawTolerance;
   }

   public RotationStrategy(Vec3 position) {
      this.targetPosition = position;
   }

   public void setCameraUnlocked(boolean unlocked) {
      this.cameraUnlocked = unlocked;
   }

   public boolean isReturningToCamera() {
      return this.returningToCamera;
   }

   public boolean isWithinYawTolerance() {
      if (this.yawTolerance >= 360.0F) {
         return true;
      } else {
         Vector2f desired = this.getDesiredRotation();
         Vector2f camera = DimasikClient.getInstance().getServices().getSelectedRotationService().getCameraRotation();
         return Math.abs(Mth.wrapDegrees(desired.x - camera.x)) <= this.yawTolerance;
      }
   }

   public RotationStrategy.UpdateRate getUpdateRate() {
      return this.updateRate;
   }

   public void setYawTolerance(float tolerance) {
      this.yawTolerance = tolerance;
   }

   public void setReturningToCamera(boolean returning) {
      this.returningToCamera = returning;
   }

   public void setUpdateRate(RotationStrategy.UpdateRate rate) {
      this.updateRate = rate;
   }

   public boolean isCameraUnlocked() {
      return this.cameraUnlocked;
   }

   public RotationStrategy(Vec3 position, RotationStrategy.UpdateRate rate) {
      this.targetPosition = position;
      this.updateRate = rate;
   }

   public boolean shouldCaptureCameraOnActivation() {
      return this.captureCameraOnActivation;
   }

   public void setTargetPosition(Vec3 position) {
      this.targetPosition = position;
      this.returningToCamera = false;
   }

   public void onDeactivate() {
   }

   public Vector2f step(Vector2f current, Vector2f desired) {
      return new Vector2f();
   }

   public Vec3 getTargetPosition() {
      return this.targetPosition;
   }

   public void setCaptureCameraOnActivation(boolean capture) {
      this.captureCameraOnActivation = capture;
   }

   public void onAttack() {
   }

   public static enum UpdateRate {
      SLOWNESS,
      SLOW,
      MEDIUM,
      FAST;
   }
}
