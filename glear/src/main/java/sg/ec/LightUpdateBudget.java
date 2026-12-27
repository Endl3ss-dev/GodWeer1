package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Deque;
import java.util.function.LongSupplier;

public final class LightUpdateBudget {
   private static final long BUDGET_NANOS = 2000000L;
   private static final int Щм = 0;
   private static final int Щь = 0;
   private static final long MAX_ELAPSED_NANOS = 2000000L;

   public static void drain(Deque<Runnable> queue, LongSupplier clock) {
      int queueSize = queue.size();
      if (queueSize != 0) {
         int workLimit = queueSize >= 1000 ? 512 : Math.max(10, queueSize / 10);
         long startedNanos = clock.getAsLong();

         for (int completed = 0; completed < workLimit && (completed < 10 || clock.getAsLong() - startedNanos < 2000000L); completed++) {
            Runnable task = queue.poll();
            if (task == null) {
               break;
            }

            task.run();
         }
      }
   }

   public static void drain(Deque<Runnable> queue) {
      drain(queue, System::nanoTime);
   }

   private LightUpdateBudget() {
   }
}
