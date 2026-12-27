package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;

public class RotationRequestManager extends ArrayList<RotationStrategy> {
   private RotationStrategy activeStrategy = null;
   private RotationStrategy requestedStrategy = null;
   private int priority = 0;
   private int durationTicks = 0;
   private int elapsedTicks = 0;
   private boolean completed = false;

   public boolean isCompleted() {
      return this.completed;
   }

   public RotationStrategy getActiveStrategy() {
      return this.activeStrategy;
   }

   public boolean request(RotationStrategy strategy, int durationTicks, int priority) {
      if (this.priority > priority && !this.completed) {
         return false;
      } else {
         this.activeStrategy = strategy;
         this.requestedStrategy = strategy;
         this.priority = priority;
         this.durationTicks = durationTicks;
         this.elapsedTicks = -1;
         this.completed = false;
         return true;
      }
   }

   public int getDurationTicks() {
      return this.durationTicks;
   }

   public int getPriority() {
      return this.priority;
   }

   public void tick() {
      if (this.requestedStrategy != null && !this.completed && this.activeStrategy == this.requestedStrategy && ++this.elapsedTicks > this.durationTicks) {
         this.activeStrategy = null;
         this.completed = true;
      }
   }

   public int getElapsedTicks() {
      return this.elapsedTicks;
   }

   public boolean setUnprioritizedStrategy(RotationStrategy strategy) {
      if (this.priority > 0) {
         return false;
      } else {
         this.activeStrategy = strategy;
         return true;
      }
   }

   public boolean complete(RotationStrategy strategy) {
      if (this.activeStrategy == strategy && this.requestedStrategy == strategy) {
         this.activeStrategy = null;
         this.completed = true;
         return true;
      } else {
         return false;
      }
   }

   public RotationStrategy getRequestedStrategy() {
      return this.requestedStrategy;
   }

   public boolean isCompletedFor(RotationStrategy strategy) {
      return this.completed && this.requestedStrategy == strategy;
   }

   public boolean acknowledgeCompletion(RotationStrategy strategy) {
      if (!this.isCompletedFor(strategy)) {
         return false;
      } else {
         this.requestedStrategy = null;
         this.priority = 0;
         this.durationTicks = 0;
         this.elapsedTicks = 0;
         this.completed = false;
         return true;
      }
   }

   public boolean cancel(RotationStrategy strategy) {
      if (this.activeStrategy != strategy && this.requestedStrategy != strategy) {
         return false;
      } else {
         this.activeStrategy = null;
         this.requestedStrategy = null;
         this.priority = 0;
         this.durationTicks = 0;
         this.elapsedTicks = 0;
         this.completed = false;
         return true;
      }
   }
}
