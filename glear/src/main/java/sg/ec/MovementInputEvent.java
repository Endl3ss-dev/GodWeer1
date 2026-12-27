package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class MovementInputEvent extends CancellableEvent implements Event {
   private float forwardImpulse;
   private float leftImpulse;
   private boolean forwardPressed;
   private boolean backwardPressed;
   private boolean leftPressed;
   private boolean rightPressed;
   private boolean jumping;
   private boolean sneaking;
   private boolean sprinting;

   public boolean isSprinting() {
      return this.sprinting;
   }

   public boolean isForwardPressed() {
      return this.forwardPressed;
   }

   public void setSneaking(boolean sneaking) {
      this.sneaking = sneaking;
   }

   public void setForwardPressed(boolean pressed) {
      this.forwardPressed = pressed;
   }

   public void setRightPressed(boolean pressed) {
      this.rightPressed = pressed;
   }

   public boolean isJumping() {
      return this.jumping;
   }

   public void setJumping(boolean jumping) {
      this.jumping = jumping;
   }

   public void setLeftPressed(boolean pressed) {
      this.leftPressed = pressed;
   }

   public void setForwardImpulse(float impulse) {
      this.forwardImpulse = impulse;
   }

   public boolean isSneaking() {
      return this.sneaking;
   }

   public void setBackwardPressed(boolean pressed) {
      this.backwardPressed = pressed;
   }

   public float getLeftImpulse() {
      return this.leftImpulse;
   }

   public void setLeftImpulse(float impulse) {
      this.leftImpulse = impulse;
   }

   public MovementInputEvent(
      float forwardImpulse,
      float leftImpulse,
      boolean forwardPressed,
      boolean backwardPressed,
      boolean leftPressed,
      boolean rightPressed,
      boolean jumping,
      boolean sneaking,
      boolean sprinting
   ) {
      this.forwardImpulse = forwardImpulse;
      this.leftImpulse = leftImpulse;
      this.forwardPressed = forwardPressed;
      this.backwardPressed = backwardPressed;
      this.leftPressed = leftPressed;
      this.rightPressed = rightPressed;
      this.jumping = jumping;
      this.sneaking = sneaking;
      this.sprinting = sprinting;
   }

   public float getForwardImpulse() {
      return this.forwardImpulse;
   }

   public boolean isLeftPressed() {
      return this.leftPressed;
   }

   public boolean isBackwardPressed() {
      return this.backwardPressed;
   }

   public boolean isRightPressed() {
      return this.rightPressed;
   }

   public void setSprinting(boolean sprinting) {
      this.sprinting = sprinting;
   }

   public static class AfterCorrection implements Event {
      private final MovementInputEvent input;

      public AfterCorrection(MovementInputEvent input) {
         this.input = input;
      }

      public MovementInputEvent getInput() {
         return this.input;
      }
   }
}
