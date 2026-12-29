package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;

public final class HatRegistry {
   private static final String Щя诶 = new String("dimasik");
   private static final String ЩяБ = new String("dimasik");
   private static boolean loaded;
   private static final String Щя西 = new String("chef");
   private static final String ЩяК = new String("Шеф-повар");
   private static final String Щя弟 = new String("captain");
   private static final String ЩяО = new String("Капитан");
   private static final String ЩяВ = new String("plumber");
   private static final String ЩяЬ = new String("Сантехник");
   private static final String ЩяУ = new String("kings_guard");
   private static final String Щяб = new String("Гвардеец");
   private static final String ЩяС = new String("mage");
   private static final String Щяд = new String("Маг");
   private static final String ЩяИ = new String("gibus");
   private static final String Щя9 = new String("Гибус");
   private static final String Щяк = new String("clown_nose");
   private static final String Щя3 = new String("Нос клоуна");
   private static final String Щя衣 = new String("ai_glasses");
   private static final String ЩяХ = new String("AI-очки");
   private static final String Щя1 = new String("movie_shades");
   private static final String Щян = new String("Очки");
   private static final String Щя_ = new String("eye_patch");
   private static final String Щя0 = new String("Повязка");
   private static final String Щяу = new String("garland");
   private static final String ЩяI = new String("Гирлянда");
   private static final String Щяы = new String("crewmate");
   private static final String Щяш = new String("Амонгус");
   private static final String Щяц = new String("adventurer");
   private static final String Щ5Е = new String("Авантюрист");
   private static final String Щ5З = new String("crying_baby");
   private static final String Щ5Н = new String("Малыш");
   private static final String Щ5Щ = new String("egg_friend");
   private static final String Щ5а = new String("Яйцо-друг");
   private static final String Щ5с = new String("egged");
   private static final String Щ5х = new String("Яйцо");
   private static final String Щ5必 = new String("flag");
   private static final String Щ5П = new String("Флаг");
   private static final String Щ5ф = new String("funguy");
   private static final String Щ5л = new String("Грибок");
   private static final String Щ5Д = new String("hellbreaker");
   private static final String Щ5Ш = new String("Визор");
   private static final String Щ5Р = new String("magistrate");
   private static final String Щ5з = new String("Магистрат");
   private static final String Щ5р = new String("sponge");
   private static final String Щ5Г = new String("Губка");
   private static final String Щ5т = new String("theater");
   private static final String Щ5А = new String("Театр");
   private static final String Щ5г = new String("master_adventurer");
   private static final String Щ5Ж = new String("Мастер-авантюрист");
   private static final String Щ5Э = new String("ai_glasses_on");
   private static final String Щ5Й = new String("AI-очки (вкл)");
   private static final String[][] HAT_ENTRIES = new String[][]{
      {Щя西, ЩяК},
      {Щя弟, ЩяО},
      {ЩяВ, ЩяЬ},
      {ЩяУ, Щяб},
      {ЩяС, Щяд},
      {ЩяИ, Щя9},
      {Щяк, Щя3},
      {Щя衣, ЩяХ},
      {Щя1, Щян},
      {Щя_, Щя0},
      {Щяу, ЩяI},
      {Щяы, Щяш},
      {Щяц, Щ5Е},
      {Щ5З, Щ5Н},
      {Щ5Щ, Щ5а},
      {Щ5с, Щ5х},
      {Щ5必, Щ5П},
      {Щ5ф, Щ5л},
      {Щ5Д, Щ5Ш},
      {Щ5Р, Щ5з},
      {Щ5р, Щ5Г},
      {Щ5т, Щ5А},
      {Щ5г, Щ5Ж},
      {Щ5Э, Щ5Й}
   };
   private static final Map<String, HatDefinition> byKey = new LinkedHashMap<>();

   public static void clearCache() {
      loaded = false;
      byKey.clear();
   }

   private HatRegistry() {
   }

   public static String defaultKey() {
      return HAT_ENTRIES[0][0];
   }

   public static List<HatDefinition> getHats() {
      ensureLoaded();
      return new ArrayList<>(byKey.values());
   }

   private static void ensureLoaded() {
      if (!loaded || byKey.size() != HAT_ENTRIES.length) {
         loaded = true;

         for (String[] var3 : HAT_ENTRIES) {
            if (!byKey.containsKey(var3[0])) {
               HatDefinition var4 = loadHat(var3[0], var3[1]);
               if (var4 != null) {
                  byKey.put(var4.key(), var4);
               }
            }
         }
      }
   }

   private static HatDefinition loadHat(String key, String displayName) {
      ResourceLocation var2 = ResourceLocation.fromNamespaceAndPath(Щя诶, "hats/" + key + "/model.geo.json");
      ResourceLocation var3 = ResourceLocation.fromNamespaceAndPath(ЩяБ, "hats/" + key + "/texture.png");
      Optional var4 = Minecraft.getInstance().getResourceManager().getResource(var2);
      if (var4.isEmpty()) {
         return null;
      } else {
         try {
            HatDefinition var6;
            try (InputStream var5 = ((Resource)var4.get()).open()) {
               var6 = new HatDefinition(key, displayName, var3, CosmeticModel.loadRelative(var5));
            }

            return var6;
         } catch (Exception var101) {
            return null;
         }
      }
   }

   public static HatDefinition getHat(String key) {
      ensureLoaded();
      return byKey.get(key);
   }
}
