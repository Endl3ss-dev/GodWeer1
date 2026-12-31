package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;

public final class PlacementRotationCoordinator implements MinecraftAccess {
   private static final PlacementRotationCoordinator INSTANCE = new PlacementRotationCoordinator();
   private static final int фф = 1;
   private static final int фл = 0;
   private static final int фД = 0;
   private static final int фШ = 0;
   private final Map<Object, Integer> ownerTicks = new LinkedHashMap<>();
   private final PlacementRotationCoordinator.Strategy strategy = new PlacementRotationCoordinator.Strategy();
   private int lastAcceptedTick = -100;
   private int lastUpdateTick = -100;
   private Object lastAcceptedOwner;
   private Object activeOwner;
   private Player lastPlayer;
   private ClientLevel lastWorld;
   private static final float YAW_AXIS_OFFSET = 90.0F;
   private static final float SYNC_QUANTIZATION_EPSILON = 1.0E-6F;
   private static final float MIN_SYNC_PITCH = -90.0F;
   private static final float MAX_SYNC_PITCH = 90.0F;
   private static final double LOOK_YAW_AXIS_OFFSET = 90.0;
   private static final float MIN_LOOK_PITCH = -90.0F;
   private static final float MAX_LOOK_PITCH = 90.0F;

   public boolean request(Object owner, Vec3 targetPosition, int priority) {
      return owner != null && targetPosition != null && MC.player != null
         ? this.request(owner, this.lookAt(targetPosition), targetPosition, priority, null)
         : false;
   }

   public static PlacementRotationCoordinator getInstance() {
      return INSTANCE;
   }

   public boolean requestImmediate(Object owner, Vec3 targetPosition) {
      return owner != null && targetPosition != null && MC.player != null
         ? this.request(owner, this.lookAt(targetPosition), targetPosition, 40, null, true)
         : false;
   }

   private PlacementRotationCoordinator() {
   }

   public void unregister(Object owner) {
      this.ownerTicks.remove(owner);
      this.cancel(owner);
   }

   public boolean applyToSync(Object owner, Vec3 targetPosition, PlayerSyncEvent event) {
      if (this.isActiveOwner(owner) && !event.isCancelled() && MC.player != null) {
         Vec3 eyePosition = event.getPosition().add(0.0, (double)MC.player.getEyeHeight(), 0.0);
         Vec3 direction = targetPosition.subtract(eyePosition);
         float yaw = (float)Math.toDegrees(Math.atan2(direction.z, direction.x)) - 90.0F;
         float pitch = (float)(-Math.toDegrees(Math.atan2(direction.y, Math.hypot(direction.x, direction.z))));
         float rotationStep = MouseSensitivityMath.getRotationStep();
         if (rotationStep > 1.0E-6F) {
            yaw = event.getYaw() + (float)Math.round(Mth.wrapDegrees(yaw - event.getYaw()) / rotationStep) * rotationStep;
            pitch = event.getPitch() + (float)Math.round((pitch - event.getPitch()) / rotationStep) * rotationStep;
         }

         pitch = Mth.clamp(pitch, -90.0F, 90.0F);
         this.strategy.setTargetPosition(targetPosition);
         this.strategy.setDesiredRotation(yaw, pitch);
         event.setYaw(yaw);
         event.setPitch(pitch);
         if (this.strategy.isCameraUnlocked()) {
            MC.player.setYRot(yaw);
            MC.player.setXRot(pitch);
         }

         DimasikClient.getInstance().getServices().getRequestedRotationService().getAppliedRotation().set(yaw, pitch);
         return true;
      } else {
         return false;
      }
   }

   private Vector2f lookAt(Vec3 targetPosition) {
      Vec3 direction = targetPosition.subtract(MC.player.getEyePosition());
      float yaw = (float)(Math.toDegrees(Math.atan2(direction.z, direction.x)) - 90.0);
      float pitch = (float)(-Math.toDegrees(Math.atan2(direction.y, Math.sqrt(direction.x * direction.x + direction.z * direction.z))));
      return new Vector2f(Mth.wrapDegrees(yaw), Mth.clamp(pitch, -90.0F, 90.0F));
   }

   public boolean isActiveOwner(Object owner) {
      return this.activeOwner == owner && DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy() == this.strategy;
   }

   public boolean request(Object owner, Vec3 targetPosition, PlacementRotationCoordinator.Options options) {
      return owner != null && targetPosition != null && MC.player != null
         ? this.request(owner, this.lookAt(targetPosition), targetPosition, 30, options)
         : false;
   }

   public void reset() {
      if (this.activeOwner != null) {
         this.cancel(this.activeOwner);
      }

      this.ownerTicks.clear();
      this.lastAcceptedTick = -100;
      this.lastAcceptedOwner = null;
      this.activeOwner = null;
   }

   private boolean request(Object owner, Vector2f rotation, Vec3 targetPosition, int priority, PlacementRotationCoordinator.Options options) {
      return this.request(owner, rotation, targetPosition, priority, options, false);
   }

   public void cancel(Object owner) {
      if (this.activeOwner == owner) {
         DimasikClient.getInstance().getManagers().getRotationRequests().cancel(this.strategy);
         DimasikClient.getInstance().getServices().getRequestedRotationService().releaseStrategy(this.strategy);
         this.activeOwner = null;
      }
   }

   private boolean request(Object owner, Vector2f rotation, Vec3 targetPosition, int priority, PlacementRotationCoordinator.Options options, boolean immediate) {
      int tick = MC.player.tickCount;
      if (MC.level != this.lastWorld || MC.player != this.lastPlayer || tick < this.lastUpdateTick) {
         this.reset();
      }

      this.lastWorld = MC.level;
      this.lastPlayer = MC.player;
      this.lastUpdateTick = tick;
      this.ownerTicks.entrySet().removeIf(entry -> tick - entry.getValue() < 0 || tick - entry.getValue() > 2);
      this.ownerTicks.put(owner, tick);
      if (!immediate && this.lastAcceptedTick == tick) {
         return false;
      } else {
         ArrayList recentOwners = new ArrayList();
         this.ownerTicks.forEach((recentOwner, seenTick) -> {
            if (tick - seenTick <= 1) {
               recentOwners.add(recentOwner);
            }
         });
         int previousIndex = recentOwners.indexOf(this.lastAcceptedOwner);
         if (!immediate && recentOwners.get((previousIndex + 1) % recentOwners.size()) != owner) {
            return false;
         } else {
            this.strategy.setTargetPosition(targetPosition);
            this.strategy.setDesiredRotation(rotation.x, rotation.y);
            RotationRequestManager requests = DimasikClient.getInstance().getManagers().getRotationRequests();
            if (requests.getActiveStrategy() == this.strategy) {
               priority = Math.max(priority, requests.getPriority());
            }

            boolean accepted = requests.request(this.strategy, 2, priority);
            if (accepted && requests.getActiveStrategy() == this.strategy) {
               DimasikClient.getInstance().getServices().getRequestedRotationService().cacheStrategy(this.strategy);
               this.strategy.setOptions(options);
               this.activeOwner = owner;
               this.lastAcceptedOwner = owner;
               this.lastAcceptedTick = tick;
               Vector2f appliedRotation = this.strategy.step(new Vector2f(MC.player.getYRot(), MC.player.getXRot()), this.strategy.getDesiredRotation());
               DimasikClient.getInstance().getServices().getRequestedRotationService().getAppliedRotation().set(appliedRotation);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public boolean request(Object owner, Vec3 targetPosition) {
      return this.request(owner, targetPosition, 30);
   }

   public boolean request(Object owner, Vector2f rotation) {
      return owner != null && rotation != null && MC.player != null ? this.request(owner, rotation, MC.player.getEyePosition(), 30, null) : false;
   }

   public static record Options(
      float yawSpeed, float pitchSpeed, float smoothing, float jitterYaw, float jitterPitch, int jitterInterval, boolean clientLook, boolean movementCorrection
   ) {
   }

   private static final class Strategy extends RotationStrategy {
      private final Vector2f desiredRotation = new Vector2f();
      private PlacementRotationCoordinator.Options options;
      private float yawJitter;
      private float pitchJitter;
      private int lastJitterTick = Integer.MIN_VALUE;
      private static final int INITIAL_JITTER_TICK = Integer.MIN_VALUE;
      private static final float MIN_DESIRED_PITCH = -90.0F;
      private static final float MAX_DESIRED_PITCH = 90.0F;
      private static final int OPTIONS_RESET_JITTER_TICK = Integer.MIN_VALUE;
      private static final int UNSET_JITTER_TICK = Integer.MIN_VALUE;
      private static final float MIN_TARGET_PITCH = -90.0F;
      private static final float MAX_TARGET_PITCH = 90.0F;
      private static final float DEFAULT_YAW_STEP_SCALE = 180.0F;
      private static final float DEFAULT_PITCH_STEP_SCALE = 180.0F;
      private static final float MAX_SMOOTHING_PERCENT = 95.0F;
      private static final float SMOOTHING_PERCENT_SCALE = 100.0F;
      private static final float QUANTIZATION_EPSILON = 1.0E-6F;
      private static final float MIN_OUTPUT_PITCH = -90.0F;
      private static final float MAX_OUTPUT_PITCH = 90.0F;

      private void setOptions(PlacementRotationCoordinator.Options options) {
         if (!Objects.equals(this.options, options)) {
            this.lastJitterTick = Integer.MIN_VALUE;
         }

         this.options = options;
         this.setCameraUnlocked(options != null && options.clientLook());
         this.setCaptureCameraOnActivation(options == null || options.movementCorrection());
         if (options == null) {
            this.yawJitter = this.pitchJitter = 0.0F;
         } else {
            int tick = MC.player.tickCount;
            if (this.lastJitterTick == Integer.MIN_VALUE || tick < this.lastJitterTick || tick - this.lastJitterTick >= Math.max(1, options.jitterInterval())) {
               this.lastJitterTick = tick;
               this.yawJitter = randomJitter(options.jitterYaw());
               this.pitchJitter = randomJitter(options.jitterPitch());
            }
         }
      }

      private void setDesiredRotation(float yaw, float pitch) {
         this.desiredRotation.set(Mth.wrapDegrees(yaw), Mth.clamp(pitch, -90.0F, 90.0F));
      }

      @Override
      public Vector2f step(Vector2f current, Vector2f target) {
         float yawDelta = Mth.wrapDegrees(target.x + this.yawJitter - current.x);
         float pitchDelta = Mth.clamp(target.y + this.pitchJitter, -90.0F, 90.0F) - current.y;
         float totalDelta = Math.abs(yawDelta) + Math.abs(pitchDelta);
         float yawSpeed = totalDelta == 0.0F ? 0.0F : Math.abs(yawDelta / totalDelta) * 180.0F;
         float pitchSpeed = totalDelta == 0.0F ? 0.0F : Math.abs(pitchDelta / totalDelta) * 180.0F;
         if (this.options != null) {
            yawSpeed = this.options.yawSpeed();
            pitchSpeed = this.options.pitchSpeed();
            float smoothingScale = 1.0F - Mth.clamp(this.options.smoothing(), 0.0F, 95.0F) / 100.0F;
            yawDelta *= smoothingScale;
            pitchDelta *= smoothingScale;
         }

         float rotationStep = MouseSensitivityMath.getRotationStep();
         float yawStep = Mth.clamp(yawDelta, -yawSpeed, yawSpeed);
         float pitchStep = Mth.clamp(pitchDelta, -pitchSpeed, pitchSpeed);
         if (rotationStep > 1.0E-6F) {
            yawStep = (float)Math.round(yawStep / rotationStep) * rotationStep;
            pitchStep = (float)Math.round(pitchStep / rotationStep) * rotationStep;
         }

         float yaw = current.x + yawStep;
         float pitch = Mth.clamp(current.y + pitchStep, -90.0F, 90.0F);
         return new Vector2f(yaw, pitch);
      }

      private Strategy() {
         super(null);
         this.setCameraUnlocked(false);
         this.setCaptureCameraOnActivation(true);
      }

      @Override
      public void onDeactivate() {
         this.setOptions(null);
         this.desiredRotation.zero();
         this.targetPosition = null;
         this.returningToCamera = false;
      }

      @Override
      public Vector2f getDesiredRotation() {
         return new Vector2f(this.desiredRotation);
      }

      private static float randomJitter(float amplitude) {
         return amplitude > 0.0F ? ThreadLocalRandom.current().nextFloat(-amplitude, amplitude) : 0.0F;
      }
   }
}
