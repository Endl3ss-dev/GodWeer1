package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.Map;
import java.util.function.IntPredicate;

public final class EntityExpiryTracker {
   private final Map<Integer, Integer> expiryTicks = new HashMap<>();
   private int lastTick = -1;

   public boolean hasEntries() {
      return !this.expiryTicks.isEmpty();
   }

   public void clear() {
      this.expiryTicks.clear();
      this.lastTick = -1;
   }

   public void tick(int tick, IntPredicate isValid) {
      if (tick < this.lastTick) {
         this.clear();
      }

      this.lastTick = tick;
      this.expiryTicks.entrySet().removeIf(var2x -> tick >= var2x.getValue() || !isValid.test(var2x.getKey()));
   }

   public void registerIfAbsent(int entityId, int tick, int duration) {
      this.expiryTicks.putIfAbsent(entityId, tick + Math.max(1, duration));
   }
}
