package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;

public final class CosmeticCatalog {
   private static final String RESOURCE_NAMESPACE = new String("dimasik");
   private static final String CATALOG_PATH = new String("cosmetics/catalog.json");
   private static boolean loaded;
   private static final String жЯ = new String("name");
   private static final String жЦ = new String("displayName");
   private static final String ж4 = new String("category");
   private static final String жя = new String("dimasik");
   private static final String ж5 = new String("dimasik");
   private static final String жэ = new String("animation");
   private static final String ж2 = new String("animation");
   private static final String ж6 = new String("dimasik");
   private static final String ж8 = new String("defaultAnimation");
   private static final String жю = new String("defaultAnimation");
   private static final String жм = new String("attach");
   private static final String жь = new String("attach");
   private static final String жи = new String("expressionModels");
   private static final String же = new String("expressionModels");
   private static final String жМ = new String("index");
   private static final String жч = new String("file");
   private static final String жп = new String("dimasik");
   private static final String жЫ = new String("scale");
   private static final String ж诶 = new String("x");
   private static final String жБ = new String("y");
   private static final String ж西 = new String("z");
   private static final Map<CosmeticCategory, List<CosmeticDefinition>> byCategory = new EnumMap<>(CosmeticCategory.class);
   private static final Map<String, CosmeticDefinition> byKey = new LinkedHashMap<>();

   private static void loadEntry(JsonObject json) {
      String var1 = json.get(жЯ).getAsString();
      String sx = json.get(жЦ).getAsString();
      CosmeticCategory sxx = CosmeticCategory.parse(json.get(ж4).getAsString());
      String sxxx = "cosmetics/" + sxx.getId() + "/" + var1 + "/";
      ResourceLocation sxxxx = ResourceLocation.fromNamespaceAndPath(жя, sxxx + "model.geo.json");
      ResourceLocation sxxxxx = ResourceLocation.fromNamespaceAndPath(ж5, sxxx + "texture.png");
      Optional<Resource> sxxxxxx = Minecraft.getInstance().getResourceManager().getResource(sxxxx);
      if (!sxxxxxx.isEmpty()) {
         try (InputStream sxxxxxxx = sxxxxxx.get().open()) {
            CosmeticAnimationClip sxxxxxxxx = null;
            Map<String, CosmeticAnimationClip> sxxxxxxxxx = Map.of();
            if (json.has(жэ) && json.get(ж2).getAsBoolean()) {
               Optional<Resource> sxxxxxxxxxx = Minecraft.getInstance()
                  .getResourceManager()
                  .getResource(ResourceLocation.fromNamespaceAndPath(ж6, sxxx + "animation.json"));
               if (sxxxxxxxxxx.isPresent()) {
                  try (InputStream sxxxxxxxxxxx = sxxxxxxxxxx.get().open()) {
                     sxxxxxxxxx = Map.copyOf(CosmeticAnimationClip.loadAll(sxxxxxxxxxxx));
                     if (!sxxxxxxxxx.isEmpty()) {
                        sxxxxxxxx = sxxxxxxxxx.values().iterator().next();
                     }

                     if (json.has(ж8)) {
                        sxxxxxxxx = sxxxxxxxxx.getOrDefault(json.get(жю).getAsString(), sxxxxxxxx);
                     }
                  }
               }
            }

            CosmeticAttachment sxxxxxxxxxx = json.has(жм) ? CosmeticAttachment.parse(json.get(жь).getAsString()) : CosmeticAttachment.fromCategory(sxx);
            Map sxxxxxxxxxxx = new LinkedHashMap();
            if (json.has(жи)) {
               for (JsonElement sxxxxxxxxxxxx : json.getAsJsonArray(же)) {
                  int sxxxxxxxxxxxxx = sxxxxxxxxxxxx.getAsJsonObject().get(жМ).getAsInt();
                  String sxxxxxxxxxxxxxx = sxxxxxxxxxxxx.getAsJsonObject().get(жч).getAsString();
                  Optional<Resource> sxxxxxxxxxxxxxxx = Minecraft.getInstance()
                     .getResourceManager()
                     .getResource(ResourceLocation.fromNamespaceAndPath(жп, sxxx + sxxxxxxxxxxxxxx));
                  if (sxxxxxxxxxxxxxxx.isPresent()) {
                     try (InputStream sxxxxxxxxxxxxxxxx = sxxxxxxxxxxxxxxx.get().open()) {
                        sxxxxxxxxxxx.put(sxxxxxxxxxxxxx, CosmeticModel.loadAbsolute(sxxxxxxxxxxxxxxxx));
                     }
                  }
               }
            }

            CosmeticDefinition sxxxxxxxxxxxxx = new CosmeticDefinition(
               var1,
               sx,
               sxx,
               json.get(жЫ).getAsFloat(),
               json.get(ж诶).getAsFloat(),
               json.get(жБ).getAsFloat(),
               json.get(ж西).getAsFloat(),
               sxxxxx,
               CosmeticModel.loadAbsolute(sxxxxxxx),
               sxxxxxxxx,
               sxxxxxxxxxx,
               sxxxxxxxxx,
               Map.copyOf(sxxxxxxxxxxx)
            );
            byCategory.computeIfAbsent(sxx, var0x -> new ArrayList<>()).add(sxxxxxxxxxxxxx);
            byKey.put(sxx.getId() + "/" + var1, sxxxxxxxxxxxxx);
         } catch (Exception var27) {
         }
      }
   }

   private CosmeticCatalog() {
   }

   public static void clearCache() {
      loaded = false;
      byCategory.clear();
      byKey.clear();
   }

   public static List<CosmeticDefinition> getByCategory(CosmeticCategory category) {
      ensureLoaded();
      return byCategory.getOrDefault(category, List.of());
   }

   private static void ensureLoaded() {
      if (!loaded) {
         loaded = true;
         ResourceLocation var0 = ResourceLocation.fromNamespaceAndPath(RESOURCE_NAMESPACE, CATALOG_PATH);
         Optional<Resource> var1 = Minecraft.getInstance().getResourceManager().getResource(var0);
         if (!var1.isEmpty()) {
            try (InputStream var2 = var1.get().open()) {
               for (JsonElement var5 : JsonParser.parseReader(new InputStreamReader(var2, StandardCharsets.UTF_8)).getAsJsonArray()) {
                  loadEntry(var5.getAsJsonObject());
               }
            } catch (Exception var7) {
            }
         }
      }
   }

   public static String defaultName(CosmeticCategory category) {
      List<CosmeticDefinition> var1 = getByCategory(category);
      return var1.isEmpty() ? "" : var1.getFirst().name();
   }

   public static CosmeticDefinition get(CosmeticCategory category, String name) {
      ensureLoaded();
      return byKey.get(category.getId() + "/" + name);
   }
}
