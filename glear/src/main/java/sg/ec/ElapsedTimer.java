package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class ElapsedTimer {
   private long startMillis = System.currentTimeMillis();
   private long floatClockThreshold;

   public boolean hasElapsed(double delayMillis) {
      return (double)(System.currentTimeMillis() - this.startMillis) >= delayMillis;
   }

   public boolean hasElapsedStrict(long delayMillis) {
      return System.currentTimeMillis() - this.startMillis > delayMillis;
   }

   public void setStartMillis(long startMillis) {
      this.startMillis = startMillis;
   }

   public long elapsedMillis() {
      return System.currentTimeMillis() - this.startMillis;
   }

   public boolean hasElapsed(long delayMillis) {
      return this.getElapsedMillis() >= delayMillis;
   }

   public boolean isFloatClockOffsetReached(float offsetMillis) {
      return (float)System.currentTimeMillis() - offsetMillis >= (float)this.floatClockThreshold;
   }

   public void reset() {
      this.startMillis = System.currentTimeMillis();
   }

   public long getElapsedMillis() {
      return System.currentTimeMillis() - this.startMillis;
   }

   public boolean hasClockAdvanced() {
      return this.startMillis < System.currentTimeMillis();
   }

   public boolean elapsedAndReset(long delayMillis, boolean reset) {
      boolean elapsed = this.getElapsedMillis() >= delayMillis;
      if (elapsed && reset) {
         this.reset();
      }

      return elapsed;
   }
}
