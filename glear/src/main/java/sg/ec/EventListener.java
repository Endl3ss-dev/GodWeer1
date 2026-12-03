package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.function.BooleanSupplier;

public interface EventListener<T extends Event> {
   void onEvent(T var1);

   default boolean isActive() {
      return true;
   }

   static <T extends Event> EventListener<T> when(final BooleanSupplier condition, final EventListener<T> listener) {
      return new EventListener<T>() {
         @Override
         public boolean isActive() {
            return condition.getAsBoolean();
         }

         @Override
         public int getPriority() {
            return listener.getPriority();
         }

         @Override
         public void onEvent(T event) {
            if (this.isActive()) {
               listener.onEvent(event);
            }
         }
      };
   }

   default int getPriority() {
      return 0;
   }
}
