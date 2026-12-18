package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import net.minecraft.util.Mth;
import org.joml.Vector2f;

public class SelectedRotationService extends ClientService {
   private final Vector2f cameraRotation = new Vector2f();
   private final Vector2f appliedRotation = new Vector2f();
   private RotationStrategy cachedStrategy = null;
   private final EventListener<CameraRotationEvent> cameraRotationListener = this::onCameraRotation;
   private final EventListener<MouseTurnEvent> mouseTurnListener = this::onMouseTurn;
   private final EventListener<ClientWorldTickEvent> worldTickListener = new EventListener<ClientWorldTickEvent>() {
      {
         Objects.requireNonNull(SelectedRotationService.this);
      }

      public void onEvent(ClientWorldTickEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(ClientWorldTickEvent event) {
         SelectedRotationService.this.onWorldTick(event);
      }

      @Override
      public int getPriority() {
         return -999;
      }
   };
   private final EventListener<Frame40HzEvent> frame40Listener = new EventListener<Frame40HzEvent>() {
      {
         Objects.requireNonNull(SelectedRotationService.this);
      }

      public void onEvent(Frame40HzEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(Frame40HzEvent event) {
         SelectedRotationService.this.onFrame40(event);
      }

      @Override
      public int getPriority() {
         return -999;
      }
   };
   private final EventListener<Frame60HzEvent> frame60Listener = new EventListener<Frame60HzEvent>() {
      {
         Objects.requireNonNull(SelectedRotationService.this);
      }

      public void onEvent(Frame60HzEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(Frame60HzEvent event) {
         SelectedRotationService.this.onFrame60(event);
      }

      @Override
      public int getPriority() {
         return -999;
      }
   };
   private final EventListener<Frame240HzEvent> frame240Listener = new EventListener<Frame240HzEvent>() {
      {
         Objects.requireNonNull(SelectedRotationService.this);
      }

      @Override
      public int getPriority() {
         return -999;
      }

      public void onEvent(Frame240HzEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(Frame240HzEvent event) {
         SelectedRotationService.this.onFrame240(event);
      }
   };
   private static final float MOUSE_YAW_SCALE = 0.15F;
   private static final float MOUSE_PITCH_SCALE = 0.15F;
   private static final float MIN_CAMERA_PITCH = -90.0F;
   private static final float MAX_CAMERA_PITCH = 90.0F;
   private static final double RETURN_THRESHOLD = 5.0;
   private static final float MIN_APPLIED_PITCH = -90.0F;
   private static final float MAX_APPLIED_PITCH = 90.0F;

   public Vector2f getCameraRotation() {
      return this.cameraRotation;
   }

   public void onCameraRotation(CameraRotationEvent event) {
      if (this.getStrategy() != null) {
         if (this.getStrategy().isCameraUnlocked()) {
            return;
         }

         event.setYaw(this.cameraRotation.x);
         event.setPitch(this.cameraRotation.y);
      }
   }

   public void onFrame240(Frame240HzEvent event) {
      this.update(RotationStrategy.UpdateRate.FAST);
   }

   public void onFrame40(Frame40HzEvent event) {
      this.update(RotationStrategy.UpdateRate.SLOW);
   }

   public Vector2f getAppliedRotation() {
      return this.appliedRotation;
   }

   public void onFrame60(Frame60HzEvent event) {
      this.update(RotationStrategy.UpdateRate.MEDIUM);
   }

   private RotationStrategy getStrategy() {
      RotationStrategyRegistry registry = DimasikClient.getInstance().getManagers().getRotationStrategies();
      return registry.getSelectedStrategy() != null ? registry.getSelectedStrategy() : this.cachedStrategy;
   }

   public void onWorldTick(ClientWorldTickEvent event) {
      // LB RotationManager.gameTickEvent (FIRST_PRIORITY): fire RotationUpdateEvent, then
      // advance the rotation — listeners read the state the update is about to change.
      DimasikClient.getInstance().getEventBus().post(new RotationUpdateEvent());
      this.update(RotationStrategy.UpdateRate.SLOWNESS);
   }

   public void onMouseTurn(MouseTurnEvent event) {
      if (this.getStrategy() != null) {
         if (this.getStrategy().isCameraUnlocked()) {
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
   }

   public void finishReturn() {
      if (this.cachedStrategy != null) {
         this.cachedStrategy.onDeactivate();
         this.cachedStrategy = null;
      }

      MC.player.setYRot(MC.player.getYRot() + Mth.wrapDegrees(this.cameraRotation.x - MC.player.getYRot()));
      MC.player.setXRot(this.cameraRotation.y);
   }

   private void update(RotationStrategy.UpdateRate rate) {
      if ((this.getStrategy() == null || this.getStrategy().getUpdateRate() == rate) && this.getStrategy() != null) {
         RotationStrategyRegistry registry = DimasikClient.getInstance().getManagers().getRotationStrategies();
         RotationStrategy selected = registry.getSelectedStrategy();
         if (selected != null && selected.getTargetPosition() != null && selected.isWithinYawTolerance()) {
            Vector2f updatedRotation = selected.step(this.appliedRotation, selected.getDesiredRotation());
            this.appliedRotation.set(updatedRotation);
         } else if (this.cachedStrategy != null) {
            this.cachedStrategy.setReturningToCamera(true);
            Vector2f returnRotation = this.cachedStrategy.step(this.appliedRotation, this.cameraRotation);
            this.appliedRotation.set(returnRotation);
            if (Math.hypot((double)Mth.wrapDegrees(this.cameraRotation.x - this.appliedRotation.x), (double)(this.cameraRotation.y - this.appliedRotation.y))
               < 5.0) {
               this.finishReturn();
               return;
            }
         }

         if (this.cachedStrategy != selected && selected != null) {
            this.cachedStrategy = selected;
         }

         RotationAppliedEvent event = new RotationAppliedEvent(this.appliedRotation);
         DimasikClient.getInstance().getEventBus().post(event);
         MC.player.setYRot(this.appliedRotation.x);
         MC.player.setXRot(Math.clamp(this.appliedRotation.y, -90.0F, 90.0F));
      }
   }

   public void releaseStrategy(RotationStrategy strategy) {
      if (strategy != null && this.cachedStrategy == strategy) {
         this.cachedStrategy = null;
         if (MC != null && MC.player != null) {
            this.appliedRotation.set(MC.player.getYRot(), MC.player.getXRot());
         }
      }
   }
}
