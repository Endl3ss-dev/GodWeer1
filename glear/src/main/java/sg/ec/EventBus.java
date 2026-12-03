package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class EventBus {
   private final ConcurrentHashMap<Type, CopyOnWriteArrayList<EventListener<?>>> listenersByType = new ConcurrentHashMap<>();
   private final Map<Class<?>, Field[]> listenerFieldsCache = new HashMap<>();
   private final Comparator<EventListener<?>> priorityComparator = Comparator.<EventListener<?>>comparingInt(var0 -> var0.getPriority()).reversed();
   private final BiConsumer<List<EventListener<?>>, Comparator<EventListener<?>>> sortListeners = List::sort;
   private final Consumer<Throwable> errorHandler = Throwable::printStackTrace;

   public void register(Object listenerOwner) {
      this.visitListeners(listenerOwner, (var1x, var2) -> {
         this.listenersByType.computeIfAbsent(var1x, var0 -> new CopyOnWriteArrayList<>()).addIfAbsent(var2);
         this.sortListeners.accept(this.listenersByType.get(var1x), this.priorityComparator);
      });
   }

   private void visitListeners(Object listenerOwner, BiConsumer<Type, EventListener<?>> visitor) {
      Class ownerType = listenerOwner.getClass();

      for (Field field : this.getListenerFields(ownerType)) {
         if (field.getType() == EventListener.class) {
            EventListener listener = this.readListener(listenerOwner, field);
            Type eventType = ((ParameterizedType)field.getGenericType()).getActualTypeArguments()[0];
            visitor.accept(eventType, listener);
         }
      }
   }

   private Field[] getListenerFields(Class<?> ownerType) {
      return this.listenerFieldsCache.computeIfAbsent(ownerType, Class::getDeclaredFields);
   }

   public void unregister(Object listenerOwner) {
      this.visitListeners(listenerOwner, (var1x, var2) -> {
         CopyOnWriteArrayList var3 = this.listenersByType.get(var1x);
         if (var3 != null) {
            var3.remove(var2);
            if (var3.isEmpty()) {
               this.listenersByType.remove(var1x);
            }
         }
      });
   }

   public boolean hasActiveListeners(Class<? extends Event> eventType) {
      CopyOnWriteArrayList<EventListener<?>> listeners = this.listenersByType.get(eventType);
      if (listeners == null) {
         return false;
      } else {
         for (EventListener<?> listener : listeners) {
            if (listener.isActive()) {
               return true;
            }
         }

         return false;
      }
   }

   private EventListener<?> readListener(Object listenerOwner, Field field) {
      boolean wasAccessible = field.canAccess(listenerOwner);
      field.setAccessible(true);
      EventListener listener = null;

      try {
         listener = (EventListener)field.get(listenerOwner);
      } catch (IllegalAccessException var9) {
         var9.printStackTrace();
      } finally {
         field.setAccessible(wasAccessible);
      }

      return listener;
   }

   public <T extends Event> void post(T event) {
      if (!BotWorldContexts.isBackgroundContext()) {
         Class<?> eventType = event.getClass();
         CopyOnWriteArrayList<EventListener<?>> listeners = this.listenersByType.get(eventType);
         if (listeners != null) {
            for (EventListener<?> listener : listeners) {
               try {
                  ((EventListener<T>)listener).onEvent(event);
               } catch (Throwable var7) {
                  this.errorHandler.accept(var7);
               }
            }
         }
      }
   }
}
