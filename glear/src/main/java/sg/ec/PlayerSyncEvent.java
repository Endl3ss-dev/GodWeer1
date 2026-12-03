package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;

public class PlayerSyncEvent extends CancellableEvent implements Event {
   private Vec3 position;
   private float yaw;
   private float pitch;
   private boolean onGround;

   public Vec3 getPosition() {
      return this.position;
   }

   public void setOnGround(boolean onGround) {
      this.onGround = onGround;
   }

   public void setYaw(float yaw) {
      this.yaw = yaw;
   }

   public PlayerSyncEvent(Vec3 position, float yaw, float pitch, boolean onGround) {
      this.position = position;
      this.yaw = yaw;
      this.pitch = pitch;
      this.onGround = onGround;
   }

   public float getPitch() {
      return this.pitch;
   }

   public float getYaw() {
      return this.yaw;
   }

   public void setPitch(float pitch) {
      this.pitch = pitch;
   }

   public void setPosition(Vec3 position) {
      this.position = position;
   }

   public boolean isOnGround() {
      return this.onGround;
   }

   public static class Post extends PlayerSyncEvent {
      private boolean connectionOpen;
      private boolean positionMatched;
      private boolean movementObserved;

      public void setMovementObserved(boolean movementObserved) {
         this.movementObserved = movementObserved;
      }

      public boolean isMovementObserved() {
         return this.movementObserved;
      }

      public Post(Vec3 position, float yaw, float pitch, boolean onGround) {
         super(position, yaw, pitch, onGround);
      }

      public void setConnectionOpen(boolean connectionOpen) {
         this.connectionOpen = connectionOpen;
      }

      public boolean isConnectionOpen() {
         return this.connectionOpen;
      }

      public void setPositionMatched(boolean positionMatched) {
         this.positionMatched = positionMatched;
      }

      public boolean isPositionMatched() {
         return this.positionMatched;
      }
   }
}
