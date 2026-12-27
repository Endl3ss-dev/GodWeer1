package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import net.minecraft.util.Mth;
import org.joml.Vector2f;

public class RequestedRotationService extends ClientService {
   private final Vector2f previousSmoothedRotation = new Vector2f();
   private final Vector2f smoothedRotation = new Vector2f();
   private final Vector2f mouseRotation = new Vector2f();
   private final Vector2f cameraRotation = new Vector2f();
   private final Vector2f appliedRotation = new Vector2f();
   private RotationStrategy cachedStrategy = null;
   private final EventListener<CameraRotationEvent> cameraRotationListener = this::onCameraRotation;
   private final EventListener<MouseTurnEvent> mouseTurnListener = this::onMouseTurn;
   private final EventListener<PlayerTickEvent> playerTickListener = new EventListener<PlayerTickEvent>() {
      {
         Objects.requireNonNull(RequestedRotationService.this);
      }

      public void onEvent(PlayerTickEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(PlayerTickEvent event) {
         RequestedRotationService.this.onPlayerTick(event);
      }

      @Override
      public int getPriority() {
         return -1;
      }
   };
   private final EventListener<Frame60HzEvent> frame60Listener = new EventListener<Frame60HzEvent>() {
      {
         Objects.requireNonNull(RequestedRotationService.this);
      }

      public void onEvent(Frame60HzEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(Frame60HzEvent event) {
         RequestedRotationService.this.onFrame60(event);
      }

      @Override
      public int getPriority() {
         return -1;
      }
   };
   private final EventListener<Frame240HzEvent> frame240Listener = new EventListener<Frame240HzEvent>() {
      {
         Objects.requireNonNull(RequestedRotationService.this);
      }

      public void onEvent(Frame240HzEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(Frame240HzEvent event) {
         RequestedRotationService.this.onFrame240(event);
      }

      @Override
      public int getPriority() {
         return -1;
      }
   };
   private static final float SMOOTH_YAW_FACTOR = 0.5F;
   private static final float SMOOTH_PITCH_FACTOR = 0.5F;
   private static final double RETURN_THRESHOLD = 5.0;
   private static final float MIN_APPLIED_PITCH = -90.0F;
   private static final float MAX_APPLIED_PITCH = 90.0F;
   private static final float CAMERA_MOUSE_YAW_SCALE = 0.15F;
   private static final float CAMERA_MOUSE_PITCH_SCALE = 0.15F;
   private static final float MIN_CAMERA_PITCH = -90.0F;
   private static final float MAX_CAMERA_PITCH = 90.0F;
   private static final float TRACKED_MOUSE_YAW_SCALE = 0.15F;
   private static final float TRACKED_MOUSE_PITCH_SCALE = 0.15F;
   private static final float MIN_TRACKED_PITCH = -90.0F;
   private static final float MAX_TRACKED_PITCH = 90.0F;

   public void cacheStrategy(RotationStrategy strategy) {
      if (MC.player != null) {
         if (this.cachedStrategy == null || this.cachedStrategy.isCameraUnlocked()) {
            this.cameraRotation.set(MC.player.getYRot(), MC.player.getXRot());
         }

         this.cachedStrategy = strategy;
      }
   }

   public void onFrame60(Frame60HzEvent event) {
      this.update(RotationStrategy.UpdateRate.MEDIUM, 6);
   }

   public void releaseStrategy(RotationStrategy strategy) {
      this.releaseStrategy(strategy, true);
   }

   private void update(RotationStrategy.UpdateRate rate, int unusedStepCount) {
      RotationRequestManager requests = DimasikClient.getInstance().getManagers().getRotationRequests();
      if (rate == RotationStrategy.UpdateRate.SLOWNESS) {
         requests.tick();
      }

      RotationStrategy active = requests.getActiveStrategy();
      if (this.getStrategy() == null || this.getStrategy().getUpdateRate() == rate) {
         if (active == null && this.cachedStrategy != null) {
            this.cachedStrategy.setReturningToCamera(true);
            this.appliedRotation.set(this.cachedStrategy.step(this.appliedRotation, this.cameraRotation));
            MC.player.setYRot(this.appliedRotation.x);
            MC.player.setXRot(this.appliedRotation.y);
            if (requests.isCompletedFor(this.cachedStrategy)) {
               this.finishReturn();
            } else if (Math.hypot(
                  (double)Mth.wrapDegrees(this.cameraRotation.x - this.appliedRotation.x), (double)(this.cameraRotation.y - this.appliedRotation.y)
               )
               < 5.0) {
               this.finishReturn();
            }
         } else if (active != null && active.getTargetPosition() != null) {
            if (this.cachedStrategy != active) {
               if (this.cachedStrategy == null && active.shouldCaptureCameraOnActivation()) {
                  this.cameraRotation.set(MC.player.getYRot(), MC.player.getXRot());
               }

               this.cachedStrategy = active;
            }

            this.applyStrategy(active);
         }
      }
   }

   private void onCameraRotation(CameraRotationEvent event) {
      RotationStrategy strategy = this.cachedStrategy != null
         ? this.cachedStrategy
         : DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy();
      if (strategy != null) {
         if (strategy.isCameraUnlocked()) {
            return;
         }

         event.setYaw(this.cameraRotation.x);
         event.setPitch(this.cameraRotation.y);
      }
   }

   public void onPlayerTick(PlayerTickEvent event) {
      this.previousSmoothedRotation.set(this.smoothedRotation);
      this.smoothedRotation.x = this.smoothedRotation.x + (this.mouseRotation.x - this.smoothedRotation.x) * 0.5F;
      this.smoothedRotation.y = this.smoothedRotation.y + (this.mouseRotation.y - this.smoothedRotation.y) * 0.5F;
      this.update(RotationStrategy.UpdateRate.SLOWNESS, 2);
   }

   public void releaseStrategy(RotationStrategy strategy, boolean restorePlayer) {
      if (this.cachedStrategy == strategy) {
         this.cachedStrategy = null;
         this.appliedRotation.set(this.cameraRotation);
         if (restorePlayer && MC.player != null) {
            MC.player.setYRot(this.cameraRotation.x);
            MC.player.setXRot(this.cameraRotation.y);
         }
      }
   }

   private void onMouseTurn(MouseTurnEvent event) {
      RotationStrategy strategy = this.cachedStrategy != null
         ? this.cachedStrategy
         : DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy();
      if (strategy != null) {
         if (strategy.isCameraUnlocked()) {
            return;
         }

         this.cameraRotation.x = this.cameraRotation.x + event.getDeltaX() * 0.15F;
         this.cameraRotation.y = this.cameraRotation.y + event.getDeltaY() * 0.15F;
         this.cameraRotation.y = Math.clamp(this.cameraRotation.y, -90.0F, 90.0F);
         event.setCancelled(true);
      } else {
         this.cameraRotation.set(MC.player.getYRot(), MC.player.getXRot());
         this.appliedRotation.set(MC.player.getYRot(), MC.player.getXRot());
      }

      this.mouseRotation.x = this.mouseRotation.x + event.getDeltaX() * 0.15F;
      this.mouseRotation.y = this.mouseRotation.y + event.getDeltaY() * 0.15F;
      this.mouseRotation.y = Math.clamp(this.cameraRotation.y, -90.0F, 90.0F);
   }

   public void onFrame240(Frame240HzEvent event) {
      this.update(RotationStrategy.UpdateRate.FAST, 24);
   }

   public Vector2f getPreviousSmoothedRotation() {
      return this.previousSmoothedRotation;
   }

   public void applyImmediately(RotationStrategy strategy) {
      if (MC.player != null && DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy() == strategy) {
         this.cacheStrategy(strategy);
         this.applyStrategy(strategy);
      }
   }

   public Vector2f getMouseRotation() {
      return this.mouseRotation;
   }

   public RotationStrategy getStrategy() {
      RotationStrategy active = DimasikClient.getInstance().getManagers().getRotationRequests().getActiveStrategy();
      return active != null ? active : this.cachedStrategy;
   }

   private void applyStrategy(RotationStrategy strategy) {
      Vector2f rotation = strategy.step(this.appliedRotation, strategy.getDesiredRotation());
      this.appliedRotation.set(rotation.x, Math.clamp(rotation.y, -90.0F, 90.0F));
      RotationAppliedEvent event = new RotationAppliedEvent(this.appliedRotation);
      DimasikClient.getInstance().getEventBus().post(event);
      MC.player.setYRot(event.getRotation().x);
      MC.player.setXRot(event.getRotation().y);
   }

   public Vector2f getCameraRotation() {
      return this.cameraRotation;
   }

   public Vector2f getSmoothedRotation() {
      return this.smoothedRotation;
   }

   public Vector2f getAppliedRotation() {
      return this.appliedRotation;
   }

   public void finishReturn() {
      RotationRequestManager requests = DimasikClient.getInstance().getManagers().getRotationRequests();
      boolean requestCompleted = requests.acknowledgeCompletion(this.cachedStrategy);
      this.cachedStrategy.onDeactivate();
      this.cachedStrategy = null;
      if (requestCompleted) {
         MC.player.setYRot(this.cameraRotation.x);
         MC.player.setXRot(this.cameraRotation.y);
      } else {
         if (this.cameraRotation.x != 0.0F) {
            MC.player.setYRot(MC.player.getYRot() + Mth.wrapDegrees(this.cameraRotation.x - MC.player.getYRot()));
         }

         MC.player.setXRot(this.cameraRotation.y);
      }
   }
}
