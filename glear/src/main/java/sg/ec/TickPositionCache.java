package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.phys.Vec3;
public final class TickPositionCache {
   private Object fallbackOwner;
   private int fallbackTick;
   private Vec3 fallbackPosition;
   private Object currentOwner;
   private int currentTick;
   private Vec3 currentPosition;

   void storeFallback(Object owner, int tick, Vec3 position) {
      if (owner != null && position != null) {
         this.fallbackOwner = owner;
         this.fallbackTick = tick;
         this.fallbackPosition = position;
      }
   }

   private static boolean isCurrentOrPrevious(int tick, int storedTick) {
      long age = (long)tick - (long)storedTick;
      return age >= 0L && age <= 1L;
   }

   void clear() {
      this.fallbackOwner = null;
      this.fallbackPosition = null;
      this.currentOwner = null;
      this.currentPosition = null;
   }

   Vec3 getPrevious(Object owner, int tick) {
      return owner == this.currentOwner && (long)tick - (long)this.currentTick == 1L ? this.currentPosition : null;
   }

   void storeCurrent(Object owner, int tick, Vec3 position) {
      this.currentOwner = owner;
      this.currentTick = tick;
      this.currentPosition = position;
   }

   Vec3 get(Object owner, int tick) {
      if (owner == this.currentOwner && tick == this.currentTick) {
         return this.currentPosition;
      } else {
         return owner == this.fallbackOwner && isCurrentOrPrevious(tick, this.fallbackTick) ? this.fallbackPosition : null;
      }
   }
}
