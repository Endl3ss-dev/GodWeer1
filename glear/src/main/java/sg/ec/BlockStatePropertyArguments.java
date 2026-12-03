package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.Map.Entry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.Property;

public final class BlockStatePropertyArguments {
   private static final String хрЪ = new String("!");
   private static final String хрй = new String("!");
   private static final String хрЯ = new String(" [");
   private static final String хрЦ = new String(", ");

   public static boolean isNegated(String value) {
      return value != null && value.startsWith(хрй);
   }

   public static List<String> getValues(Block block, String propertyName) {
      Property property = findProperty(block, propertyName);
      return property == null ? List.of() : getValues(property);
   }

   public static List<String> getValues(Property<?> property) {
      ArrayList<String> values = new ArrayList<>();
      appendValues(property, values);
      return values;
   }

   public static String stripNegation(String value) {
      return isNegated(value) ? value.substring(1) : value;
   }

   public static Block resolveBlock(String target) {
      String normalized = EspTargetRegistry.normalizeTarget(target);
      if (normalized == null) {
         return null;
      } else {
         Identifier identifier = Identifier.tryParse(normalized);
         return identifier == null ? null : (Block)BuiltInRegistries.BLOCK.getOptional(identifier).orElse(null);
      }
   }

   public static Property<?> findProperty(Block block, String propertyName) {
      return block != null && propertyName != null && !propertyName.isBlank()
         ? block.getStateDefinition().getProperty(propertyName.trim().toLowerCase(Locale.ROOT))
         : null;
   }

   public static Map<String, String> normalizeProperties(Block block, Map<String, String> properties) {
      if (properties != null && !properties.isEmpty()) {
         if (block == null) {
            return null;
         } else {
            TreeMap normalized = new TreeMap();

            for (Entry entry : properties.entrySet()) {
               Property property = findProperty(block, (String)entry.getKey());
               if (property == null) {
                  return null;
               }

               String value = normalizeValue(property, (String)entry.getValue());
               if (value == null) {
                  return null;
               }

               normalized.put(property.getName(), value);
            }

            return Map.copyOf(normalized);
         }
      } else {
         return Map.of();
      }
   }

   private static <T extends Comparable<T>> List<String> appendValues(Property<T> property, List<String> values) {
      for (T value : property.getPossibleValues()) {
         values.add(property.getName(value));
      }

      return values;
   }

   public static List<String> getPropertyNames(Block block) {
      if (block == null) {
         return List.of();
      } else {
         ArrayList<String> names = new ArrayList<>();

         for (Property property : block.getStateDefinition().getProperties()) {
            names.add(property.getName());
         }

         names.sort(String::compareTo);
         return names;
      }
   }

   public static String normalizeValue(Property<?> property, String value) {
      if (value == null) {
         return null;
      } else {
         String normalized = value.trim();
         boolean negated = normalized.startsWith(хрЪ);
         if (negated) {
            normalized = normalized.substring(1);
         }

         if (normalized.isBlank()) {
            return null;
         } else {
            String parsed = parseValue(property, normalized);
            if (parsed == null) {
               return null;
            } else {
               return negated ? "!" + parsed : parsed;
            }
         }
      }
   }

   private BlockStatePropertyArguments() {
   }

   public static String formatProperties(Map<String, String> properties) {
      if (properties != null && !properties.isEmpty()) {
         StringBuilder text = new StringBuilder(хрЯ);
         boolean first = true;

         for (Entry<String, String> entry : new TreeMap<>(properties).entrySet()) {
            if (!first) {
               text.append(хрЦ);
            }

            text.append(entry.getKey()).append('=').append(entry.getValue());
            first = false;
         }

         return text.append(']').toString();
      } else {
         return "";
      }
   }

   private static <T extends Comparable<T>> String parseValue(Property<T> property, String value) {
      if (value == null) {
         return null;
      } else {
         Optional<T> parsed = property.getValue(value.trim().toLowerCase(Locale.ROOT));
         return parsed.<String>map(property::getName).orElse(null);
      }
   }
}
