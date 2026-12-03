package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;
import org.joml.Vector2f;

public class SmoothedMouseRotationTracker extends ClientService {
   private final Vector2f accumulatedRotation = new Vector2f();
   private final Vector2f previousRotation = new Vector2f();
   private final Vector2f smoothedRotation = new Vector2f();
   private final Vector2f targetRotation = new Vector2f();
   private final EventListener<MouseTurnEvent> mouseTurnEventListener = this::onMouseTurn;
   private final EventListener<PlayerTickEvent> playerTickEventListener = new EventListener<PlayerTickEvent>() {
      {
         Objects.requireNonNull(SmoothedMouseRotationTracker.this);
      }

      public void onEvent(PlayerTickEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(PlayerTickEvent event) {
         SmoothedMouseRotationTracker.this.onPlayerTick(event);
      }

      @Override
      public int getPriority() {
         return -1;
      }
   };
   private static final float Щты = 0.5F;
   private static final float Щтш = 0.5F;
   private static final float Щтц = 0.15F;
   private static final float ЩАЕ = 0.15F;
   private static final float ЩАЗ = 0.15F;
   private static final float ЩАН = 0.15F;
   private static final float ЩАЩ = -90.0F;
   private static final float ЩАа = 90.0F;

   public Vector2f getTargetRotation() {
      return this.targetRotation;
   }

   public EventListener<MouseTurnEvent> getMouseListener() {
      return this.mouseTurnEventListener;
   }

   public void onMouseTurn(MouseTurnEvent event) {
      this.accumulatedRotation.x = this.accumulatedRotation.x + event.getDeltaX() * 0.15F;
      this.accumulatedRotation.y = this.accumulatedRotation.y + event.getDeltaY() * 0.15F;
      this.targetRotation.x = this.targetRotation.x + event.getDeltaX() * 0.15F;
      this.targetRotation.y = this.targetRotation.y + event.getDeltaY() * 0.15F;
      this.targetRotation.y = Math.clamp(this.targetRotation.y, -90.0F, 90.0F);
   }

   public Vector2f getAccumulatedRotation() {
      return this.accumulatedRotation;
   }

   public void onPlayerTick(PlayerTickEvent event) {
      this.previousRotation.set(this.smoothedRotation);
      this.smoothedRotation.x = this.smoothedRotation.x + (this.targetRotation.x - this.smoothedRotation.x) * 0.5F;
      this.smoothedRotation.y = this.smoothedRotation.y + (this.targetRotation.y - this.smoothedRotation.y) * 0.5F;
   }

   public Vector2f getPreviousRotation() {
      return this.previousRotation;
   }

   public EventListener<PlayerTickEvent> getTickListener() {
      return this.playerTickEventListener;
   }

   public Vector2f getSmoothedRotation() {
      return this.smoothedRotation;
   }
}
