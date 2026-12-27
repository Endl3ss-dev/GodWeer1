package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;

public class FriendRegistry extends CopyOnWriteArrayList<FriendEntry> {
   private final AtomicInteger revision = new AtomicInteger();

   public boolean addFriend(FriendEntry entry) {
      boolean added = super.add(entry);
      if (added) {
         this.revision.incrementAndGet();
      }

      return added;
   }

   public int getRevision() {
      return this.revision.get();
   }

   public Optional<FriendEntry> findByName(String name) {
      return this.stream().filter(entry -> entry.getName().equalsIgnoreCase(name)).findFirst();
   }

   @Override
   public boolean addAll(Collection<? extends FriendEntry> entries) {
      boolean added = super.addAll(entries);
      if (added) {
         this.revision.incrementAndGet();
      }

      return added;
   }

   public boolean containsName(String name) {
      return this.findByName(name).isPresent();
   }

   public List<String> copyNames() {
      ArrayList names = new ArrayList();

      for (FriendEntry entry : this) {
         names.add(entry.getName());
      }

      return names;
   }

   @Override
   public boolean remove(Object entry) {
      boolean removed = super.remove(entry);
      if (removed) {
         this.revision.incrementAndGet();
      }

      return removed;
   }

   @Override
   public boolean removeIf(Predicate<? super FriendEntry> predicate) {
      boolean removed = super.removeIf(predicate);
      if (removed) {
         this.revision.incrementAndGet();
      }

      return removed;
   }

   public void put(String name, String alias) {
      this.removeIf(entry -> entry.getName().equalsIgnoreCase(name));
      this.addFriend(new FriendEntry(name, alias));
   }

   @Override
   public void clear() {
      if (!this.isEmpty()) {
         super.clear();
         this.revision.incrementAndGet();
      }
   }
}
