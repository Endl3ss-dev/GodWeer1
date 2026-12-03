package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.resources.Identifier;

public final class EspTargetRegistry {
   private final CopyOnWriteArrayList<EspTargetRegistry.TargetRule> rules = new CopyOnWriteArrayList<>();
   private final AtomicInteger revision = new AtomicInteger();
   private static final int аав = 16777215;
   private static final int ааж = 16777215;
   private static final String аащ = new String(":");

   public List<EspTargetRegistry.TargetRule> copyRules() {
      return List.copyOf(this.rules);
   }

   public boolean remove(String target, Map<String, String> properties) {
      String normalizedTarget = normalizeTarget(target);
      if (normalizedTarget == null) {
         return false;
      } else {
         Map normalizedProperties = normalizeProperties(properties);
         boolean removed = this.rules.removeIf(rule -> rule.target().equalsIgnoreCase(normalizedTarget) && rule.properties().equals(normalizedProperties));
         if (removed) {
            this.revision.incrementAndGet();
         }

         return removed;
      }
   }

   public int getRevision() {
      return this.revision.get();
   }

   public boolean put(String target, int color) {
      return this.put(target, color, Map.of());
   }

   public void replaceRules(Collection<EspTargetRegistry.TargetRule> incomingRules) {
      this.rules.clear();
      if (incomingRules != null) {
         for (EspTargetRegistry.TargetRule rule : incomingRules) {
            if (rule != null) {
               String normalizedTarget = normalizeTarget(rule.target());
               if (normalizedTarget != null) {
                  Map normalizedProperties = normalizeProperties(rule.properties());
                  this.rules.removeIf(existing -> existing.target().equalsIgnoreCase(normalizedTarget) && existing.properties().equals(normalizedProperties));
                  this.rules.add(new EspTargetRegistry.TargetRule(normalizedTarget, rule.color() & 16777215, normalizedProperties));
               }
            }
         }
      }

      this.revision.incrementAndGet();
   }

   public static String normalizeTarget(String target) {
      if (target != null && !target.isBlank()) {
         String normalized = target.trim().toLowerCase(Locale.ROOT);
         if (!normalized.contains(аащ)) {
            normalized = "minecraft:" + normalized;
         }

         Identifier identifier = Identifier.tryParse(normalized);
         return identifier == null ? null : identifier.toString();
      } else {
         return null;
      }
   }

   public int clearRules() {
      int count = this.rules.size();
      if (count == 0) {
         return 0;
      } else {
         this.rules.clear();
         this.revision.incrementAndGet();
         return count;
      }
   }

   public int removeAll(String target) {
      String normalizedTarget = normalizeTarget(target);
      if (normalizedTarget == null) {
         return 0;
      } else {
         int previousSize = this.rules.size();
         this.rules.removeIf(rule -> rule.target().equalsIgnoreCase(normalizedTarget));
         int removed = previousSize - this.rules.size();
         if (removed > 0) {
            this.revision.incrementAndGet();
         }

         return removed;
      }
   }

   public static Map<String, String> normalizeProperties(Map<String, String> properties) {
      if (properties != null && !properties.isEmpty()) {
         TreeMap normalized = new TreeMap();

         for (Entry entry : properties.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
               String key = ((String)entry.getKey()).trim().toLowerCase(Locale.ROOT);
               String value = ((String)entry.getValue()).trim().toLowerCase(Locale.ROOT);
               if (!key.isEmpty() && !value.isEmpty()) {
                  normalized.put(key, value);
               }
            }
         }

         return Map.copyOf(normalized);
      } else {
         return Map.of();
      }
   }

   public boolean put(String target, int color, Map<String, String> properties) {
      String normalizedTarget = normalizeTarget(target);
      if (normalizedTarget == null) {
         return false;
      } else {
         Map normalizedProperties = normalizeProperties(properties);
         this.rules.removeIf(rule -> rule.target().equalsIgnoreCase(normalizedTarget) && rule.properties().equals(normalizedProperties));
         this.rules.add(new EspTargetRegistry.TargetRule(normalizedTarget, color & 16777215, normalizedProperties));
         this.revision.incrementAndGet();
         return true;
      }
   }

   public static record TargetRule(String target, int color, Map<String, String> properties) {
      public TargetRule(String target, int color) {
         this(target, color, Map.of());
      }

      public TargetRule(String target, int color, Map<String, String> properties) {
         properties = properties == null ? Map.of() : Map.copyOf(properties);
         this.target = target;
         this.color = color;
         this.properties = properties;
      }

      public boolean hasProperties() {
         return !this.properties.isEmpty();
      }
   }
}
