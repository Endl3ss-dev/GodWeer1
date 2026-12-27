package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public final class NicknamePool {
   private final List<String> names;
   private final Queue<String> available = new ArrayDeque<>();
   private final Set<Object> owners = new HashSet<>();
   private final Map<Object, String> assigned = new HashMap<>();

   public synchronized void unregister(Object owner) {
      String name = this.assigned.remove(owner);
      if (name != null) {
         this.available.add(name);
      }

      this.owners.remove(owner);
      if (this.owners.isEmpty()) {
         this.available.clear();
      }
   }

   public synchronized void register(Object owner) {
      this.owners.add(owner);
   }

   public synchronized String acquire(Object owner) {
      if (!this.owners.contains(owner)) {
         return null;
      } else if (this.assigned.containsKey(owner)) {
         return this.assigned.get(owner);
      } else {
         if (this.available.isEmpty() && this.assigned.isEmpty()) {
            ArrayList shuffled = new ArrayList<>(this.names);
            Collections.shuffle(shuffled);
            this.available.addAll(shuffled);
         }

         String name = this.available.poll();
         if (name != null) {
            this.assigned.put(owner, name);
         }

         return name;
      }
   }

   public synchronized void discard(Object owner) {
      this.assigned.remove(owner);
   }

   public NicknamePool(Collection<String> names) {
      LinkedHashMap distinct = new LinkedHashMap();

      for (String name : names) {
         distinct.putIfAbsent(name.toLowerCase(Locale.ROOT), name);
      }

      this.names = new ArrayList<>(distinct.values());
   }
}
