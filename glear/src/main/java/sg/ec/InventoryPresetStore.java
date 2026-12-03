package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;

public final class InventoryPresetStore {
   public static final int Ш西 = 32;
   private static final int ШК = 0;
   private static final String лЕ = null;
   private static final String Нсц = new String("Основной");
   private final Map<String, List<InventoryPresetStore.PresetSlot>> Зь = new LinkedHashMap<>();
   private final Map<String, InventoryPresetStore.ServerKind> Зи = new LinkedHashMap<>();
   private final Map<String, Deque<List<InventoryPresetStore.PresetSlot>>> Зе = new LinkedHashMap<>();
   private final Map<String, Deque<List<InventoryPresetStore.PresetSlot>>> ЗМ = new LinkedHashMap<>();
   private String лЗ = Нсц;
   private static final String НхЕ = new String("Оставь хотя бы один пресет");
   private static final String НхЗ = new String("Введи название пресета");
   private static final String НхН = new String("Название: не больше 32 символов");
   private static final String НхЩ = new String("Пресет с таким названием уже есть");
   private static final String Нха = new String("[\\p{Cntrl}§]");
   private static final String Нхс = new String("\\s+");
   private static final String Нхх = new String(" ");
   private static final String Нх必 = new String("version");
   private static final String НхП = new String("activePreset");
   private static final String Нхф = new String("presets");
   private static final String Нхл = new String("presetModes");
   private static final String НхД = new String("presets");
   private static final String НхШ = new String("slots");
   private static final String НхР = new String("slots");
   private static final String Нхз = new String("Missing inventory slots");
   private static final String Нхр = new String("slots");
   private static final String НхГ = new String("presets");
   private static final String Нхт = new String("version");
   private static final String НхА = new String("version");
   private static final String Нхг = new String("Unsupported inventory presets format");
   private static final String НхЖ = new String("presets");
   private static final String НхЭ = new String("presetModes");
   private static final String НхЙ = new String("presetModes");
   private static final String НхФ = new String("presetModes");
   private static final String НхЮ = new String("No valid inventory presets");
   private static final String Нхъ = new String("activePreset");
   private static final String НхЛ = new String("activePreset");
   private static final String НхO = new String("activePreset");
   private static final String НхТ = new String("item");
   private static final String НхЧ = new String("(?:[a-z0-9_.-]+:)?[a-z0-9/._-]+");
   private static final String Нхв = new String("name");
   private static final String Нхж = new String("name");
   private static final String Нхщ = new String("count");
   private static final String Нх7 = new String("count");
   private static final String Нхl = new String("kind");
   private static final String Нхо = new String("kind");
   private static final String НхЪ = new String("NORMAL");
   private static final String Нхй = new String("NORMAL");
   private static final String НхЯ = new String("item");
   private static final String НхЦ = new String("name");
   private static final String Нх4 = new String("count");
   private static final String Нхя = new String("kind");
   private static final String Нх5 = new String("NORMAL");
   private static final String Нхэ = new String("BALL");
   private static final String Нх2 = new String("PUMPKIN");
   private static final String Нх6 = new String("POTION");
   private static final String Нх8 = new String("FUNTIME");
   private static final Set<String> ЕЕ = Set.of(Нх5, Нхэ, Нх2, Нх6, Нх8);

   public List<InventoryPresetStore.PresetSlot> АК() {
      return this.Зь.get(this.лЗ);
   }

   private static String А弟(String var0) {
      return var0 == null ? "" : var0.replaceAll(Нха, "").strip().replaceAll(Нхс, Нхх);
   }

   public void зш(String var1) {
      String var2 = this.у(var1, this.лЗ);
      this.Зи.put(var2, this.Зи.getOrDefault(this.лЗ, InventoryPresetStore.ServerKind.REALLY_WORLD));
      if (!this.лЗ.equals(var2)) {
         this.Зи.remove(this.лЗ);
         if (this.Зе.containsKey(this.лЗ)) {
            this.Зе.put(var2, this.Зе.remove(this.лЗ));
         }

         if (this.ЗМ.containsKey(this.лЗ)) {
            this.ЗМ.put(var2, this.ЗМ.remove(this.лЗ));
         }
      }

      LinkedHashMap var3 = new LinkedHashMap();
      this.Зь.forEach((var3xx, var4) -> var3.put(var3xx.equals(this.лЗ) ? var2 : var3xx, var4));
      this.Зь.clear();
      this.Зь.putAll(var3);
      this.лЗ = var2;
   }

   public static InventoryPresetStore method_437__YpFAxwQEeLbbtQjm_yf68aq(JsonObject var0) {
      InventoryPresetStore var1 = new InventoryPresetStore();
      if (!var0.has(НхД)) {
         if (var0.has(НхШ) && var0.get(НхР).isJsonObject()) {
            var1.Зь.put(var1.лЗ, method_437__List_1wvunsu(var0.getAsJsonObject(Нхр)));
            return var1;
         } else {
            throw new IllegalArgumentException(Нхз);
         }
      } else if (var0.get(НхГ).isJsonObject() && (!var0.has(Нхт) || var0.get(НхА).getAsInt() <= 3)) {
         var1.Зь.clear();

         for (Entry var3 : var0.getAsJsonObject(НхЖ).entrySet()) {
            if (((JsonElement)var3.getValue()).isJsonObject()) {
               try {
                  String var4 = var1.у((String)var3.getKey(), null);
                  var1.Зь.put(var4, method_437__List_1wvunsu(((JsonElement)var3.getValue()).getAsJsonObject()));
                  if (var0.has(НхЭ) && var0.get(НхЙ).isJsonObject()) {
                     JsonElement var5 = var0.getAsJsonObject(НхФ).get((String)var3.getKey());
                     if (var5 != null && var5.isJsonPrimitive()) {
                        try {
                           var1.Зи.put(var4, InventoryPresetStore.ServerKind.valueOf(var5.getAsString()));
                        } catch (IllegalArgumentException var7) {
                        }
                     }
                  }
               } catch (IllegalArgumentException var8) {
               }
            }
         }

         if (var1.Зь.isEmpty()) {
            throw new IllegalArgumentException(НхЮ);
         } else {
            String var9 = var0.has(Нхъ) && var0.get(НхЛ).isJsonPrimitive() ? var0.get(НхO).getAsString() : "";
            var1.лЗ = var1.Зь.containsKey(var9) ? var9 : var1.Зь.keySet().iterator().next();
            return var1;
         }
      } else {
         throw new IllegalArgumentException(Нхг);
      }
   }

   public InventoryPresetStore() {
      this.Зь.put(this.лЗ, List.of());
   }

   public InventoryPresetStore.ServerKind method_424__YpFAxwQEeLbbtQjm_W10Mz4pc0Yw631MK_1qz02zu() {
      return this.Зи.getOrDefault(this.лЗ, InventoryPresetStore.ServerKind.REALLY_WORLD);
   }

   public JsonObject method_42a__JsonObject_76xh9f() {
      JsonObject var1 = new JsonObject();
      var1.addProperty(Нх必, 3);
      var1.addProperty(НхП, this.лЗ);
      JsonObject var2 = new JsonObject();
      this.Зь.forEach((var1x, var2xx) -> {
         JsonObject var3x = new JsonObject();

         for (InventoryPresetStore.PresetSlot var5 : var2xx) {
            JsonObject var6 = new JsonObject();
            var6.addProperty(НхЯ, var5.item());
            var6.addProperty(НхЦ, var5.name());
            var6.addProperty(Нх4, var5.count());
            var6.addProperty(Нхя, var5.kind());
            var3x.add(String.valueOf(var5.index()), var6);
         }

         var2.add(var1x, var3x);
      });
      var1.add(Нхф, var2);
      JsonObject var3 = new JsonObject();
      this.Зь.keySet().forEach(var2x -> var3.addProperty(var2x, this.Зи.getOrDefault(var2x, InventoryPresetStore.ServerKind.REALLY_WORLD).name()));
      var1.add(Нхл, var3);
      return var1;
   }

   public String method_35_410() {
      return this.лЗ;
   }

   public void зO(String var1) {
      String var2 = this.у(var1, null);
      this.Зь.put(var2, List.copyOf(this.АК()));
      this.Зи.put(var2, this.method_424__YpFAxwQEeLbbtQjm_W10Mz4pc0Yw631MK_1qz02zu());
      this.лЗ = var2;
   }

   public boolean method_38_427() {
      return this.з(this.ЗМ, this.Зе);
   }

   public boolean method_38_5f() {
      return this.ЗМ.containsKey(this.лЗ) && !this.ЗМ.get(this.лЗ).isEmpty();
   }

   public boolean method_38_39() {
      return this.Зе.containsKey(this.лЗ) && !this.Зе.get(this.лЗ).isEmpty();
   }

   private static List<InventoryPresetStore.PresetSlot> method_437__List_1wvunsu(JsonObject var0) {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : var0.entrySet()) {
         try {
            int var4 = Integer.parseInt((String)var3.getKey());
            if (var4 >= 0 && var4 < 41 && ((JsonElement)var3.getValue()).isJsonObject()) {
               JsonObject var5 = ((JsonElement)var3.getValue()).getAsJsonObject();
               String var6 = var5.get(НхТ).getAsString();
               if (var6.matches(НхЧ)) {
                  String var7 = var5.has(Нхв) ? var5.get(Нхж).getAsString() : "";
                  int var8 = var5.has(Нхщ) ? Math.max(1, var5.get(Нх7).getAsInt()) : 1;
                  String var9 = var5.has(Нхl) ? var5.get(Нхо).getAsString() : НхЪ;
                  var1.add(new InventoryPresetStore.PresetSlot(var4, var6, var7, var8, ЕЕ.contains(var9) ? var9 : Нхй));
               }
            }
         } catch (RuntimeException var10) {
         }
      }

      return List.copyOf(var1);
   }

   public void ме() {
      if (this.Зь.size() <= 1) {
         throw new IllegalArgumentException(НхЕ);
      } else {
         this.Зь.remove(this.лЗ);
         this.Зи.remove(this.лЗ);
         this.Зе.remove(this.лЗ);
         this.ЗМ.remove(this.лЗ);
         this.лЗ = this.Зь.keySet().iterator().next();
      }
   }

   public void Ф(InventoryPresetStore.ServerKind var1) {
      this.Зи.put(this.лЗ, Objects.requireNonNull(var1));
   }

   private String у(String var1, String var2) {
      String var3 = А弟(var1);
      if (var3.isEmpty()) {
         throw new IllegalArgumentException(НхЗ);
      } else if (var3.codePointCount(0, var3.length()) > 32) {
         throw new IllegalArgumentException(НхН);
      } else {
         for (String var5 : this.Зь.keySet()) {
            if (!var5.equals(var2) && var5.equalsIgnoreCase(var3)) {
               throw new IllegalArgumentException(НхЩ);
            }
         }

         return var3;
      }
   }

   public List<String> АХ() {
      return List.copyOf(this.Зь.keySet());
   }

   public boolean method_38_43b() {
      return this.з(this.Зе, this.ЗМ);
   }

   public boolean Ач(String var1) {
      if (this.Зь.containsKey(var1) && !this.лЗ.equals(var1)) {
         this.лЗ = var1;
         return true;
      } else {
         return false;
      }
   }

   private boolean з(Map<String, Deque<List<InventoryPresetStore.PresetSlot>>> var1, Map<String, Deque<List<InventoryPresetStore.PresetSlot>>> var2) {
      Deque var3 = var1.get(this.лЗ);
      if (var3 != null && !var3.isEmpty()) {
         this.Ф(var2, this.АК());
         this.Зь.put(this.лЗ, (List<InventoryPresetStore.PresetSlot>)var3.removeLast());
         return true;
      } else {
         return false;
      }
   }

   private void Ф(Map<String, Deque<List<InventoryPresetStore.PresetSlot>>> var1, List<InventoryPresetStore.PresetSlot> var2) {
      Deque var3 = var1.computeIfAbsent(this.лЗ, var0 -> new ArrayDeque<>());
      if (var3.size() >= 64) {
         var3.removeFirst();
      }

      var3.addLast(var2);
   }

   public void 诶(List<InventoryPresetStore.PresetSlot> var1) {
      List var2 = List.copyOf(var1);
      if (!var2.equals(this.АК())) {
         this.Ф(this.Зе, this.АК());
         this.ЗМ.remove(this.лЗ);
         this.Зь.put(this.лЗ, var2);
      }
   }

   public static record PresetSlot(int index, String item, String name, int count, String kind) {
   }

   public static enum ServerKind {
      REALLY_WORLD("ReallyWorld"),
      FUNTIME("Funtime");

      private final String фж;

      private ServerKind(String var3) {
         this.фж = var3;
      }

      public String ЦФ() {
         return this.фж;
      }
   }
}
