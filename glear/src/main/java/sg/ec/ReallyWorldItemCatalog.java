package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ReallyWorldItemCatalog {
   private static final String ЩъЛ = new String("id");
   private static final String ЩъO = new String("components");
   private static Provider З;
   private static final String ЩъТ = new String("components");
   private static final String ЩъЧ = new String("minecraft:enchantment_glint_override");
   private static final String Щъв = new String("minecraft:enchantments");
   private static final String Щъж = new String("minecraft:stored_enchantments");
   private static final String Щъщ = new String("Cannot decode preview component {}");
   private static final String Щъ7 = new String("/assets/dimasik/reallyworld_catalog.json");
   private static final String Щъl = new String("/assets/dimasik/reallyworld_builtin_catalog.json");
   private static final String Щъо = new String("Missing ReallyWorld catalog");
   private static final String ЩъЪ = new String("stack");
   private static final String Щъй = new String("preview");
   private static final String ЩъЯ = new String("preview");
   private static final String ЩъЦ = new String("description");
   private static final String Щъ4 = new String("description");
   private static final String Щъя = new String("id");
   private static final String Щъ5 = new String("id");
   private static final String Щъэ = new String("name");
   private static final String Щъ2 = new String("name");
   private static final String Щъ6 = new String("name");
   private static final String Щъ8 = new String("icon_components");
   private static final String Щъю = new String("icon_components");
   private static final String Щъм = new String("Cannot read ReallyWorld catalog");
   private static final String Щъь = new String("id");
   private static final String Щъи = new String("id");
   private static final String Щъе = new String("components");
   private static final String ЩъМ = new String("components");
   private static final String Щъч = new String("minecraft:custom_name");
   private static final String Щъп = new String("minecraft:enchantments");
   private static final String ЩъЫ = new String("minecraft:stored_enchantments");
   private static final String Щъ诶 = new String("minecraft:potion_contents");
   private static final String ЩъБ = new String("minecraft:attribute_modifiers");
   private static final String Щъ西 = new String("minecraft:custom_model_data");
   private static final String ЩъК = new String("minecraft:custom_data");
   private static final String Щъ弟 = new String("minecraft:custom_data");
   private static final String ЩъО = new String("display");
   private static final String ЩъВ = new String("Damage");
   private static final String ЩъЬ = new String("RepairCost");
   private static final String ЩъУ = new String("PublicBukkitValues");
   private static final String Щъб = new String("PublicBukkitValues");
   private static final String ЩъС = new String("reallyworld:owner");
   private static final String Щъд = new String("reallyworld:uuid");
   private static final String ЩъИ = new String("PublicBukkitValues");
   private static final String Щъ9 = new String("minecraft:custom_data");
   private static final String Щък = new String("§.");
   private static final String Щъ3 = new String("\\s+");
   private static final String Щъ衣 = new String(" ");
   private static final String ЩъХ = new String("text");
   private static final String Щъ1 = new String("text");
   private static final String Щън = new String("extra");
   private static final String Щъ_ = new String("extra");
   private static final String Щъ0 = new String("VV|");
   private static final String Щъу = new String("Cannot decode preview component {}: {}");
   private static final String ЩъI = new String("Dimasik/AutoBuyPreview");
   private static final Logger ф = LoggerFactory.getLogger(ЩъI);
   private static final Map<ReallyWorldItemCatalog.CatalogEntry, ItemStack> ЗО = new HashMap<>();

   public static String method_426__String_10kvj7p(Item var0) {
      String var1 = var0.getDescriptionId();
      return И(var1, Component.translatable(var1).getString());
   }

   public static String И(String var0, String var1) {
      return ReallyWorldItemCatalog.ComponentPatch.ф.has(var0) ? ReallyWorldItemCatalog.ComponentPatch.ф.get(var0).getAsString() : var1;
   }

   public static ItemStack ж(JsonObject var0, Provider var1) {
      Item var2 = (Item)BuiltInRegistries.ITEM.getValue(ResourceLocation.parse(var0.get(ЩъЛ).getAsString()));
      ItemStack var3 = new ItemStack(var2 != null && var2 != Items.AIR ? var2 : Items.BARRIER);
      if (!var0.has(ЩъO)) {
         return var3;
      } else {
         RegistryOps var4 = var1.createSerializationContext(JsonOps.INSTANCE);
         JsonObject var5 = var0.getAsJsonObject(ЩъТ);

         for (Entry var7 : var5.entrySet()) {
            DataComponentType var8 = (DataComponentType)BuiltInRegistries.DATA_COMPONENT_TYPE.getValue(ResourceLocation.parse((String)var7.getKey()));
            if (var8 != null && var8.codec() != null) {
               ж(var3, var8, var4, (JsonElement)var7.getValue());
            }
         }

         if (!var5.has(ЩъЧ) && (ю(var5.get(Щъв)) || ю(var5.get(Щъж)))) {
            var3.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
         }

         return var3;
      }
   }

   private static <T> void ж(ItemStack var0, DataComponentType<T> var1, DynamicOps<JsonElement> var2, JsonElement var3) {
      try {
         var1.codec().parse(var2, var3).resultOrPartial(var1xx -> ф.debug(Щъу, var1, var1xx)).ifPresent(var2x -> var0.set(var1, var2x));
      } catch (RuntimeException var5) {
         ф.debug(Щъщ, var1, var5);
      }
   }

   private static String method_30_42c(String var0) {
      return var0.replaceAll(Щък, "").trim().toLowerCase(Locale.ROOT).replace('ё', 'е').replaceAll(Щъ3, Щъ衣);
   }

   public static JsonObject ж(ItemStack var0) {
      ClientLevel var1 = Minecraft.getInstance().level;
      return var1 != null && !var0.isEmpty()
         ? ItemStack.CODEC
            .encodeStart(var1.registryAccess().createSerializationContext(JsonOps.INSTANCE), var0)
            .result()
            .filter(JsonElement::isJsonObject)
            .map(var0x -> ш(var0x.getAsJsonObject()))
            .orElse(null)
         : null;
   }

   public static List<ReallyWorldItemCatalog.CatalogEntry> method_30_34() {
      return Ч(Щъl);
   }

   public static List<ReallyWorldItemCatalog.CatalogEntry> method_30_43b() {
      return Ч(Щъ7);
   }

   private static ItemStack ж(ReallyWorldItemCatalog.CatalogEntry var0, Provider var1) {
      if (З != var1) {
         ЗО.clear();
         З = var1;
      }

      return ЗО.computeIfAbsent(var0, var1xx -> ж(var1xx.previewSample(), var1)).copy();
   }

   public static JsonObject ш(JsonObject var0) {
      JsonObject var1 = new JsonObject();
      var1.add(Щъь, var0.get(Щъи));
      JsonObject var2 = var0.has(Щъе) ? var0.getAsJsonObject(ЩъМ) : new JsonObject();

      for (String var4 : List.of(Щъч, Щъп, ЩъЫ, Щъ诶, ЩъБ, Щъ西)) {
         if (var2.has(var4)) {
            var1.add(var4, var2.get(var4).deepCopy());
         }
      }

      if (var2.has(ЩъК)) {
         JsonObject var5 = var2.getAsJsonObject(Щъ弟).deepCopy();
         var5.remove(ЩъО);
         var5.remove(ЩъВ);
         var5.remove(ЩъЬ);
         var5.keySet().removeIf(var0x -> var0x.startsWith(Щъ0));
         if (var5.has(ЩъУ)) {
            JsonObject var6 = var5.getAsJsonObject(Щъб);
            var6.remove(ЩъС);
            var6.remove(Щъд);
            if (var6.isEmpty()) {
               var5.remove(ЩъИ);
            }
         }

         if (!var5.isEmpty()) {
            var1.add(Щъ9, var5);
         }
      }

      return var1;
   }

   private ReallyWorldItemCatalog() {
   }

   private static boolean ю(JsonElement var0) {
      return var0 != null && var0.isJsonObject() && !var0.getAsJsonObject().isEmpty();
   }

   private static String Ц(JsonElement var0) {
      if (var0 == null || var0.isJsonNull()) {
         return "";
      } else if (var0.isJsonPrimitive()) {
         return var0.getAsString();
      } else if (!var0.isJsonArray()) {
         JsonObject var4 = var0.getAsJsonObject();
         return (var4.has(ЩъХ) ? var4.get(Щъ1).getAsString() : "") + (var4.has(Щън) ? Ц(var4.get(Щъ_)) : "");
      } else {
         StringBuilder var1 = new StringBuilder();

         for (JsonElement var3 : var0.getAsJsonArray()) {
            var1.append(Ц(var3));
         }

         return var1.toString();
      }
   }

   private static List<ReallyWorldItemCatalog.CatalogEntry> Ч(String var0) {
      try {
         List var191;
         try (InputStream var1 = ReallyWorldItemCatalog.class.getResourceAsStream(var0)) {
            if (var1 == null) {
               throw new IllegalStateException(Щъо);
            }

            ArrayList<ReallyWorldItemCatalog.CatalogEntry> var2 = new ArrayList<>();

            for (JsonElement var5 : JsonParser.parseReader(new InputStreamReader(var1, StandardCharsets.UTF_8)).getAsJsonArray()) {
               JsonObject var6 = var5.getAsJsonObject();
               JsonObject var7 = var6.getAsJsonObject(ЩъЪ);
               JsonObject var8 = ш(var7);
               boolean var9 = var6.has(Щъй) && var6.get(ЩъЯ).getAsBoolean();
               ArrayList var10 = new ArrayList();
               if (var6.has(ЩъЦ)) {
                  for (JsonElement var12 : var6.getAsJsonArray(Щъ4)) {
                     var10.add(method_30_42c(var12.getAsString()));
                  }
               }

               if (var9) {
                  var8 = new JsonObject();
                  var8.add(Щъя, var7.get(Щъ5));
                  var8.addProperty(Щъэ, method_30_42c(var6.get(Щъ2).getAsString()));
               }

               JsonObject var21 = var8;
               if (!var2.stream().anyMatch(var1x -> var1x.identity().equals(var21))) {
                  String var22 = var6.get(Щъ6).getAsString();
                  String var13 = var22;
                  long var14 = var2.stream().filter(var1x -> var1x.name().startsWith(var22)).count();
                  if (var14 > 0L) {
                     var13 = var22 + " #" + (var14 + 1L);
                  }

                  JsonObject var16 = var6.has(Щъ8) ? var6.getAsJsonObject(Щъю) : new JsonObject();
                  var2.add(new ReallyWorldItemCatalog.CatalogEntry(var13, var7, var8, var9, List.copyOf(var10), var16));
               }
            }

            var191 = List.copyOf(var2);
         }

         return var191;
      } catch (IOException var18) {
         throw new IllegalStateException(Щъм, var18);
      }
   }

   public static record CatalogEntry(String name, JsonObject sample, JsonObject identity, boolean preview, List<String> description, JsonObject iconComponents) {
      public ItemStack stack() {
         ClientLevel var1 = Minecraft.getInstance().level;
         return var1 == null ? ItemStack.EMPTY : ReallyWorldItemCatalog.ж(this, var1.registryAccess());
      }

      public boolean matches(ItemStack var1) {
         ClientLevel var2 = Minecraft.getInstance().level;
         return var2 != null && !var1.isEmpty()
            ? ItemStack.CODEC
               .encodeStart(var2.registryAccess().createSerializationContext(JsonOps.INSTANCE), var1)
               .result()
               .filter(JsonElement::isJsonObject)
               .map(var1x -> this.matches(var1x.getAsJsonObject()))
               .orElse(false)
            : false;
      }

      public JsonObject previewSample() {
         if (this.iconComponents.isEmpty()) {
            return this.sample;
         } else {
            JsonObject var1 = this.sample.deepCopy();
            if (!var1.has("components")) {
               var1.add("components", new JsonObject());
            }

            JsonObject var2 = var1.getAsJsonObject("components");

            for (Entry var4 : this.iconComponents.entrySet()) {
               var2.add((String)var4.getKey(), ((JsonElement)var4.getValue()).deepCopy());
            }

            return var1;
         }
      }

      public boolean matches(JsonObject var1) {
         if (!this.preview) {
            return this.identity.equals(ReallyWorldItemCatalog.ш(var1));
         } else if (!this.sample.get("id").equals(var1.get("id"))) {
            return false;
         } else {
            JsonObject var2 = var1.has("components") ? var1.getAsJsonObject("components") : new JsonObject();
            JsonObject var3 = this.sample.getAsJsonObject("components");
            String var4 = ReallyWorldItemCatalog.method_30_42c(ReallyWorldItemCatalog.Ц(var3.get("minecraft:custom_name")));
            String var5 = ReallyWorldItemCatalog.method_30_42c(ReallyWorldItemCatalog.Ц(var2.get("minecraft:custom_name")));
            if (!var4.equals(var5)) {
               return false;
            } else if (this.description.isEmpty()) {
               return true;
            } else {
               String var6 = ReallyWorldItemCatalog.method_30_42c(ReallyWorldItemCatalog.Ц(var2.get("minecraft:lore")));
               return this.description.stream().allMatch(var6::contains);
            }
         }
      }
   }

   private static final class ComponentPatch {
      private static final String ЕбИ = new String("/assets/dimasik/lang/vanilla_ru.json");
      private static final String Еб9 = new String("Missing Russian vanilla names");
      private static final String Ебк = new String("Cannot load Russian vanilla names");
      private static final JsonObject ф = О();

      private static JsonObject О() {
         try {
            JsonObject var1;
            try (InputStream var0 = ReallyWorldItemCatalog.class.getResourceAsStream(ЕбИ)) {
               if (var0 == null) {
                  throw new IllegalStateException(Еб9);
               }

               var1 = JsonParser.parseReader(new InputStreamReader(var0, StandardCharsets.UTF_8)).getAsJsonObject();
            }

            return var1;
         } catch (IOException var51) {
            throw new IllegalStateException(Ебк, var51);
         }
      }
   }
}
