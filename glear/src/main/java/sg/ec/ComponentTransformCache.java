package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;

public final class ComponentTransformCache<T> {
   private static volatile int globalGeneration;
   private final int capacity;
   private final LinkedHashMap<List<ComponentTransformCache.StyledTextFragment>, T> entries = new LinkedHashMap<>(64, 0.75F, true);
   private int generation;
   private static final float LOAD_FACTOR = 0.75F;

   public void clear() {
      this.entries.clear();
   }

   public static void invalidateAll() {
      globalGeneration++;
   }

   public ComponentTransformCache(int capacity) {
      this.generation = globalGeneration;
      this.capacity = Math.max(1, capacity);
   }

   public T getOrCompute(Component component, Function<Component, T> transform) {
      if (this.generation != globalGeneration) {
         this.clear();
         this.generation = globalGeneration;
      }

      List<ComponentTransformCache.StyledTextFragment> fragments = new ArrayList<>();
      component.visit((style, text) -> {
         if (!text.isEmpty()) {
            fragments.add(new ComponentTransformCache.StyledTextFragment(text, style));
         }

         return Optional.empty();
      }, Style.EMPTY);
      if (fragments.size() > 128) {
         return transform.apply(component);
      } else {
         List<ComponentTransformCache.StyledTextFragment> key = List.copyOf(fragments);
         T cached = this.entries.get(key);
         if (cached != null) {
            return cached;
         } else {
            T value = transform.apply(component);
            if (this.entries.size() >= this.capacity) {
               this.entries.remove(this.entries.keySet().iterator().next());
            }

            this.entries.put(key, value);
            return value;
         }
      }
   }

   private static record StyledTextFragment(String text, Style style) {
   }
}
