package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public final class ItemEnchantmentRequirements {
   private final Map<String, Integer> levels = new LinkedHashMap<>();

   public Map<String, Integer> getLevels() {
      return Collections.unmodifiableMap(this.levels);
   }

   public JsonObject toJson() {
      JsonObject json = new JsonObject();
      this.levels.forEach(json::addProperty);
      return json;
   }

   private static void collectLevels(ItemEnchantments enchantments, Map<String, Integer> result) {
      for (Holder<Enchantment> enchantment : enchantments.keySet()) {
         enchantment.unwrapKey().ifPresent(var3x -> result.merge(var3x.identifier().toString(), enchantments.getLevel(enchantment), Math::max));
      }
   }

   public int getLevel(String id) {
      return this.levels.getOrDefault(id, 0);
   }

   public boolean matchesLevels(Map<String, Integer> available) {
      return this.levels.entrySet().stream().allMatch(var1x -> available.getOrDefault(var1x.getKey(), 0) >= var1x.getValue());
   }

   public boolean matchesStack(ItemStack stack) {
      if (this.levels.isEmpty()) {
         return true;
      } else {
         LinkedHashMap available = new LinkedHashMap();
         collectLevels((ItemEnchantments)stack.getOrDefault(DataComponents.ENCHANTMENTS, ItemEnchantments.EMPTY), available);
         collectLevels((ItemEnchantments)stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY), available);
         return this.matchesLevels(available);
      }
   }

   public void loadJson(JsonObject json) {
      this.levels.clear();
      if (json != null) {
         for (Entry entry : json.entrySet()) {
            try {
               this.setLevel((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsInt());
            } catch (RuntimeException var5) {
            }
         }
      }
   }

   public void setLevel(String id, int level) {
      ResourceLocation identifier = ResourceLocation.tryParse(id);
      if (identifier != null) {
         String key = identifier.toString();
         if (level <= 0) {
            this.levels.remove(key);
         } else {
            this.levels.put(key, Math.min(255, level));
         }
      }
   }
}
