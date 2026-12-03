package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtAccounter;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NumericTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.state.BlockState;

public final class SchematicRepository {
   private static final String Нгь = new String("README.txt");
   private static final String Нги = new String("json");
   private static final int Нш = 350000;
   private static final int Нц = 0;
   private static final String Нге = new String("schem");
   private static final String НгМ = new String("nbt");
   private static final String Нгч = new String("snbt");
   private static final String Нгп = new String("schematic");
   private static final String НгЫ = new String("litematic");
   private static final String Нг诶 = new String("Формат .schematic не поддерживается. Сконвертируй в .schem");
   private static final String НгБ = new String("Litematica пока не поддерживается. Экспортируй постройку в .schem");
   private static final String Нг西 = new String("В схеме нет блоков");
   private static final String Нг弟 = new String("public/");
   private static final String НгО = new String("name");
   private static final String НгВ = new String("author");
   private static final String НгЬ = new String("description");
   private static final int НгК = 350000;
   private static final String НгУ = new String("json");
   private static final String Нгб = new String("name");
   private static final String НгС = new String("author");
   private static final String Нгд = new String("creator");
   private static final String НгИ = new String("description");
   private static final String Нг9 = new String("public");
   private static final String Нгк = new String("public");
   private static final String Нг3 = new String("public");
   private static final String Нг衣 = new String("Исходный файл схемы не найден");
   private static final String НгХ = new String("name");
   private static final String Нг1 = new String("author");
   private static final String Нгн = new String("description");
   private static final String Нг_ = new String("public");
   private static final String Нг0 = new String("publishedAt");
   private static final String Нгу = new String("blocks");
   private static final String НгI = new String("blocks");
   private static final String Нгы = new String("blocks");
   private static final String Нгш = new String("В JSON нет массива blocks");
   private static final String Нгц = new String("name");
   private static final String НЖЕ = new String("author");
   private static final String НЖЗ = new String("creator");
   private static final String НЖН = new String("description");
   private static final String НЖф = new String("x");
   private static final String НЖл = new String("y");
   private static final String НЖД = new String("z");
   private static final String НЖШ = new String("size");
   private static final int НЖЩ = Integer.MAX_VALUE;
   private static final int НЖа = Integer.MAX_VALUE;
   private static final int НЖс = Integer.MAX_VALUE;
   private static final int НЖх = Integer.MIN_VALUE;
   private static final int НЖ必 = Integer.MIN_VALUE;
   private static final int НЖП = Integer.MIN_VALUE;
   private static final String НЖР = new String("size");
   private static final String НЖз = new String("size");
   private static final String НЖр = new String("x");
   private static final String НЖГ = new String("y");
   private static final String НЖт = new String("z");
   private static final String НЖА = new String("block");
   private static final String НЖг = new String("block");
   private static final String НЖЖ = new String("block");
   private static final String НЖЭ = new String("props");
   private static final String НЖЙ = new String("props");
   private static final String НЖФ = new String("props");
   private static final String НЖЮ = new String("properties");
   private static final String НЖъ = new String("properties");
   private static final String НЖЛ = new String("properties");
   private static final String НЖO = new String("state");
   private static final String НЖТ = new String("state");
   private static final String НЖЧ = new String("Name");
   private static final String НЖв = new String("name");
   private static final String НЖж = new String("minecraft:air");
   private static final String НЖщ = new String("Properties");
   private static final String НЖ7 = new String("Properties");
   private static final String НЖl = new String("Properties");
   private static final String НЖо = new String("palette");
   private static final String НЖЪ = new String("palette");
   private static final String НЖй = new String("Schematic");
   private static final String НЖЯ = new String("Schematic");
   private static final String НЖЦ = new String("Blocks");
   private static final String НЖ4 = new String("Blocks");
   private static final String НЖя = new String("Width");
   private static final String НЖ5 = new String("Height");
   private static final String НЖэ = new String("Length");
   private static final String НЖ2 = new String("В .schem не найдены размеры Width/Height/Length");
   private static final String НЖ6 = new String("Palette");
   private static final String НЖ8 = new String("Palette");
   private static final String НЖю = new String("Palette");
   private static final String НЖм = new String("Data");
   private static final String НЖь = new String("BlockData");
   private static final String НЖи = new String("Data");
   private static final String НЖе = new String("BlockData");
   private static final String НЖМ = new String("В .schem не найдены Palette/Data");
   private static final String НЖч = new String("Палитра .schem пуста");
   private static final String НЖп = new String("Не удалось разобрать BlockData (.schem). Попробуй пересохранить схему в WorldEdit");
   private static final String НЖЫ = new String("Name");
   private static final String НЖ诶 = new String("name");
   private static final String НЖБ = new String("Author");
   private static final String НЖ西 = new String("author");
   private static final String НЖК = new String("Name");
   private static final String НЖ弟 = new String("Name");
   private static final String НЖО = new String("name");
   private static final String НЖВ = new String("minecraft:air");
   private static final String НЖЬ = new String("size");
   private static final String НЖУ = new String("В .nbt не найден размер структуры");
   private static final String НЖб = new String("palette");
   private static final String НЖС = new String("palettes");
   private static final String НЖд = new String("palettes");
   private static final String НЖИ = new String("В .nbt не найдена палитра");
   private static final String НЖ9 = new String("Name");
   private static final String НЖк = new String("minecraft:air");
   private static final String НЖ3 = new String("blocks");
   private static final String НЖ衣 = new String("pos");
   private static final String НЖХ = new String("state");
   private static final String НЖ1 = new String("name");
   private static final String НЖн = new String("author");
   private static final String НЖ_ = new String("Properties");
   private static final String НЖ0 = new String("Properties");
   private static final String НЖу = new String("properties");
   private static final String НЖI = new String("properties");
   private static final String НЭа = new String(".");
   private static final String НЭс = new String(".meta.json");
   private static final String НЭх = new String(".json");
   private static final String НЭ必 = new String(".schem");
   private static final long НЖы = 67108864L;
   private static final int НЖш = Integer.MAX_VALUE;
   private static final int НЖц = Integer.MAX_VALUE;
   private static final int НЭЕ = Integer.MAX_VALUE;
   private static final int НЭЗ = Integer.MIN_VALUE;
   private static final int НЭН = Integer.MIN_VALUE;
   private static final int НЭЩ = Integer.MIN_VALUE;
   private static final String НЭП = new String(".nbt");
   private static final String НЭф = new String(".schematic");
   private static final String НЭл = new String(".litematic");
   private static final String НЭД = new String("[\\\\/:*?\"<>|\\p{Cntrl}]");
   private static final String НЭШ = new String("_");
   private static final String НЭР = new String("build");
   private static final String НЭз = new String(
      "AutoBuild — папка схем\n========================\n\nКидай сюда свои постройки. Поддерживаются:\n  • .json   — формат blocks (см. пример ниже)\n  • .schem  — Sponge Schematic (WorldEdit / FAWE)\n  • .nbt    — vanilla structure\n  • .schematic / .litematic — файл будет виден в списке, но пока не загружается\n\nПапка public\n------------\nЭто публичные постройки. Кнопка «Поделиться» в GUI копирует выбранную\nсхему сюда и создаёт рядом .meta.json с названием, автором и описанием.\nПапку public можно раздавать целиком (архивом, через Git, Discord и т.д.).\n\nФормат JSON\n-----------\n{\n  \"name\": \"Мой дом\",\n  \"author\": \"Nickname\",\n  \"description\": \"Небольшой стартовый дом\",\n  \"blocks\": [\n    {\"x\": 0, \"y\": 0, \"z\": 0, \"block\": \"minecraft:stone\"},\n    {\"x\": 1, \"y\": 0, \"z\": 0, \"block\": \"minecraft:oak_stairs\",\n     \"props\": {\"facing\": \"east\", \"half\": \"bottom\"}}\n  ]\n}\n\nКоординаты могут начинаться с любого числа — схема нормализуется\nавтоматически. Блоки с воздухом игнорируются.\n\nMeta-файл\n---------\nДля .schem / .nbt можно положить рядом файл\n<имя_файла>.meta.json:\n{\"name\": \"Название\", \"author\": \"Автор\", \"description\": \"Описание\"}\n\nПримечание\n----------\nЕсли файл лежит в public, он считается публичным. Импорт из интернета\nспециально не автоматизирован: сначала проверь схему, потом клади её\nв папку. Автоматическая стройка использует Baritone.\n"
   );
   private static final String НЭр = new String("Dimasik");
   private static final String НЭГ = new String("schematics");
   private static final String НЭт = new String("public");
   public static final Path с = FabricLoader.getInstance().getGameDir().resolve(НЭр).resolve(НЭГ);
   public static final Path х = с.resolve(НЭт);
   private static final Gson Н = new GsonBuilder().setPrettyPrinting().create();
   private static final Map<String, SchematicRepository.CachedSchematic> э = new ConcurrentHashMap<>();

   public static String method_44e__String_10kvj7p(Path var0) {
      try {
         return с.relativize(var0.toAbsolutePath().normalize()).toString().replace('\\', '/');
      } catch (Throwable var2) {
         return var0.getFileName().toString();
      }
   }

   private static String т(CompoundTag var0, String var1, String var2) {
      if (var0 != null && var0.contains(var1)) {
         Optional<String> var3 = var0.getString(var1);
         return var3.orElse(var2);
      } else {
         return var2;
      }
   }

   private static Tag method_442__Tag_1grlr6f(Object... var0) {
      for (byte var1 = 0; var1 + 1 < var0.length; var1 = (byte)(var1 + 2)) {
         if (var0[var1] instanceof CompoundTag var2 && var0[var1 + 1] instanceof String var3) {
            Tag var7 = var2.get(var3);
            if (var7 != null && (!(var7 instanceof CompoundTag var5) || !var5.isEmpty()) && (!(var7 instanceof ListTag var8) || !var8.isEmpty())) {
               return var7;
            }
         }
      }

      return null;
   }

   public static Path ц(String var0) {
      if (var0 != null && !var0.isBlank()) {
         Path var1 = с.resolve(var0.replace('\\', '/')).normalize();
         return !var1.startsWith(с.normalize()) ? null : var1;
      } else {
         return null;
      }
   }

   private static int т(CompoundTag var0, String var1, int var2) {
      return var0.get(var1) instanceof NumericTag var4 ? var4.intValue() : var2;
   }

   private static String я(JsonObject var0, String var1, String var2) {
      if (var0 != null && var0.has(var1)) {
         try {
            return var0.get(var1).getAsString();
         } catch (Throwable var4) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   private static String еД() {
      return НЭз;
   }

   public static BuildSchematic method_442__b28mlmw7vZdNZK8r_518kxh(Path var0) throws IOException {
      цI();
      Path var1 = var0.toAbsolutePath().normalize();
      if (!Files.isRegularFile(var1)) {
         throw new IOException("Файл схемы не найден: " + var1.getFileName());
      } else {
         long var2 = Files.getLastModifiedTime(var1).toMillis();
         long var4 = Files.size(var1);
         String var6 = var1.toString();
         SchematicRepository.CachedSchematic var7 = э.get(var6);
         if (var7 != null && var7.modified == var2 && var7.size == var4) {
            return var7.schematic;
         } else {
            String var8 = method_446__String_10kvj7p(var1);

            SchematicRepository.SchematicData var9 = switch (var8) {
               case "json" -> method_442__sgzcfKsZLiUXDYAE_b25CecWrgmomwpbe_179apcz(var1);
               case "schem" -> method_44e__sgzcfKsZLiUXDYAE_b25CecWrgmomwpbe_179apcz(var1);
               case "nbt", "snbt" -> method_446__sgzcfKsZLiUXDYAE_b25CecWrgmomwpbe_179apcz(var1);
               case "schematic" -> throw new IOException(Нг诶);
               case "litematic" -> throw new IOException(НгБ);
               default -> throw new IOException("Неизвестный формат схемы: ." + var8);
            };
            var9 = т(var9);
            if (var9.blocks.isEmpty()) {
               throw new IOException(Нг西);
            } else if (var9.blocks.size() > 350000) {
               throw new IOException("Схема слишком большая: " + var9.blocks.size() + " блоков (максимум 350000)");
            } else if (var9.width <= 512 && var9.height <= 512 && var9.length <= 512) {
               ScriptFileMetadata var13 = method_442__SCwaLrEVUa2rNy24_a6skv4(var1);
               BuildSchematic var14 = new BuildSchematic(
                  var9.name != null && !var9.name.isBlank() ? var9.name : var13.displayName(),
                  var9.author != null && !var9.author.isBlank() ? var9.author : var13.author(),
                  var9.description != null && !var9.description.isBlank() ? var9.description : var13.description(),
                  var1,
                  var13.shared(),
                  var13.format(),
                  var9.width,
                  var9.height,
                  var9.length,
                  var9.blocks
               );
               э.put(var6, new SchematicRepository.CachedSchematic(var14, var2, var4));
               return var14;
            } else {
               throw new IOException("Схема слишком большая: " + var9.width + "x" + var9.height + "x" + var9.length + " (максимум 512)");
            }
         }
      }
   }

   private static Path method_44e__Path_cmjjww(Path var0) {
      return var0.resolveSibling(var0.getFileName().toString() + ".meta.json");
   }

   private static String Я(String var0) {
      String var1 = var0 == null ? "" : var0.trim().replaceAll(НЭД, НЭШ);
      if (var1.isBlank()) {
         var1 = НЭР;
      }

      if (var1.length() > 64) {
         var1 = var1.substring(0, 64);
      }

      return var1;
   }

   private static SchematicRepository.SchematicData method_44e__sgzcfKsZLiUXDYAE_b25CecWrgmomwpbe_179apcz(Path var0) throws IOException {
      CompoundTag var1 = method_442__CompoundTag_1bw16wc(var0);
      CompoundTag var2 = var1.contains(НЖй) ? var1.getCompoundOrEmpty(НЖЯ) : var1;
      CompoundTag var3 = var2.contains(НЖЦ) ? var2.getCompoundOrEmpty(НЖ4) : var2;
      int var4 = т(var2, НЖя, -1);
      int var5 = т(var2, НЖ5, -1);
      int var6 = т(var2, НЖэ, -1);
      if (var4 > 0 && var5 > 0 && var6 > 0) {
         Tag var7 = method_442__Tag_1grlr6f(var3, НЖ6, var2, НЖ8, var1, НЖю);
         byte[] var8 = method_442__byteArray1(var3, НЖм, var2, НЖь, var2, НЖи, var3, НЖе);
         if (var7 != null && var8 != null) {
            Map<Integer, BlockState> var9 = т(var7);
            if (var9.isEmpty()) {
               throw new IOException(НЖч);
            } else {
               int var10 = var4 * var5 * var6;
               ArrayList var11 = new ArrayList();
               int var12 = 0;
               int var13 = 0;

               for (int var14 = 0; var14 < var10; var14++) {
                  int var15 = 0;
                  byte var16 = 0;
                  boolean var17 = false;

                  while (var12 < var8.length) {
                     int var18 = var8[var12++] & 255;
                     var15 |= (var18 & 127) << var16;
                     if ((var18 & 128) == 0) {
                        var17 = true;
                        break;
                     }

                     var16 = (byte)(var16 + 7);
                     if (var16 > 28) {
                        break;
                     }
                  }

                  if (!var17) {
                     break;
                  }

                  BlockState var24 = var9.get(var15);
                  if (var24 == null) {
                     var13++;
                  } else if (!var24.isAir()) {
                     int var19 = var14 % var4;
                     int var20 = var14 / var4 % var6;
                     int var21 = var14 / (var4 * var6);
                     var11.add(new BuildSchematic.WorldBlock(new BlockPos(var19, var21, var20), var24));
                  }
               }

               if (var11.isEmpty() && var13 > 0) {
                  throw new IOException(НЖп);
               } else {
                  String var22 = т(var1, НЖЫ, т(var1, НЖ诶, method_44f__String_10kvj7p(var0)));
                  String var23 = т(var1, НЖБ, т(var1, НЖ西, ""));
                  return new SchematicRepository.SchematicData(var22, var23, "", var4, var5, var6, var11);
               }
            }
         } else {
            throw new IOException(НЖМ);
         }
      } else {
         throw new IOException(НЖ2);
      }
   }

   public static ScriptFileMetadata т(BuildSchematic var0, String var1) throws IOException {
      цI();
      Path var2 = var0.О();
      if (var2 != null && Files.isRegularFile(var2)) {
         if (!var0.ЬO() && !var2.toAbsolutePath().normalize().startsWith(х.toAbsolutePath().normalize())) {
            String var3 = method_446__String_10kvj7p(var2);
            String var4 = Я(var0.IЙ());
            Path var5 = х.resolve(var4 + "." + var3);

            for (int var6 = 2; Files.exists(var5); var6++) {
               var5 = х.resolve(var4 + "_" + var6 + "." + var3);
            }

            Files.copy(var2, var5);
            JsonObject var7 = new JsonObject();
            var7.addProperty(НгХ, var0.IЙ());
            var7.addProperty(Нг1, var1 != null && !var1.isBlank() ? var1 : var0.IБ());
            var7.addProperty(Нгн, var0.Iи());
            var7.addProperty(Нг_, true);
            var7.addProperty(Нг0, System.currentTimeMillis());
            Files.writeString(method_44e__Path_cmjjww(var5), Н.toJson(var7), StandardCharsets.UTF_8);
            э.remove(var5.toAbsolutePath().normalize().toString());
            return method_442__SCwaLrEVUa2rNy24_a6skv4(var5);
         } else {
            return method_442__SCwaLrEVUa2rNy24_a6skv4(var2);
         }
      } else {
         throw new IOException(Нг衣);
      }
   }

   private static String method_44f__String_10kvj7p(Path var0) {
      String var1 = var0.getFileName().toString();
      int var2 = var1.lastIndexOf(46);
      return var2 < 0 ? var1 : var1.substring(0, var2);
   }

   private static Map<String, String> т(CompoundTag var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      CompoundTag var2 = var0.contains(НЖ_) ? var0.getCompoundOrEmpty(НЖ0) : null;
      if (var2 == null) {
         var2 = var0.contains(НЖу) ? var0.getCompoundOrEmpty(НЖI) : null;
      }

      if (var2 != null) {
         for (String var4 : var2.keySet()) {
            var1.put(var4, var2.getStringOr(var4, ""));
         }
      }

      return var1;
   }

   private static int т(ListTag var0, int var1, int var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.size()) {
         return var0.get(var1) instanceof NumericTag var4 ? var4.intValue() : var2;
      } else {
         return var2;
      }
   }

   private static byte[] method_442__byteArray1(Object... var0) {
      for (byte var1 = 0; var1 + 1 < var0.length; var1 = (byte)(var1 + 2)) {
         Object tagObj = var0[var1];
         if (tagObj instanceof CompoundTag var2) {
            Optional<byte[]> var6;
            if (var0[var1 + 1] instanceof String var3) {
               var6 = var2.getByteArray(var3);
               if (var6.isPresent() && var6.get().length > 0) {
                  return var6.get();
               }
            }
         }
      }

      return null;
   }

   private static BlockState т(JsonObject var0, Map<Integer, BlockState> var1) throws IOException {
      try {
         if (var0.has(НЖА) && var0.get(НЖг).isJsonPrimitive()) {
            String var10 = var0.get(НЖЖ).getAsString();
            LinkedHashMap var11 = new LinkedHashMap();
            JsonObject var12 = var0.has(НЖЭ) && var0.get(НЖЙ).isJsonObject()
               ? var0.getAsJsonObject(НЖФ)
               : (var0.has(НЖЮ) && var0.get(НЖъ).isJsonObject() ? var0.getAsJsonObject(НЖЛ) : null);
            if (var12 != null) {
               for (Entry var14 : var12.entrySet()) {
                  var11.put((String)var14.getKey(), ((JsonElement)var14.getValue()).getAsString());
               }
            }

            return BuildSchematic.И(var10, var11);
         } else {
            if (var0.has(НЖO)) {
               JsonElement var2 = var0.get(НЖТ);
               if (var2.isJsonPrimitive() && var2.getAsJsonPrimitive().isNumber()) {
                  return var1.get(var2.getAsInt());
               }

               if (var2.isJsonPrimitive()) {
                  return BuildSchematic.method_418__BlockState_1ju3kjk(var2.getAsString());
               }

               if (var2.isJsonObject()) {
                  JsonObject var3 = var2.getAsJsonObject();
                  String var4 = я(var3, НЖЧ, я(var3, НЖв, НЖж));
                  LinkedHashMap var5 = new LinkedHashMap();
                  JsonObject var6 = var3.has(НЖщ) && var3.get(НЖ7).isJsonObject() ? var3.getAsJsonObject(НЖl) : null;
                  if (var6 != null) {
                     for (Entry var8 : var6.entrySet()) {
                        var5.put((String)var8.getKey(), ((JsonElement)var8.getValue()).getAsString());
                     }
                  }

                  return BuildSchematic.И(var4, var5);
               }
            }

            return null;
         }
      } catch (Throwable var91) {
         throw new IOException("Ошибка блока в JSON: " + var91.getMessage(), var91);
      }
   }

   private static JsonObject method_442__JsonObject_76xh9f(Path var0) {
      Path var1 = method_44e__Path_cmjjww(var0);
      if (!Files.isRegularFile(var1)) {
         return null;
      } else {
         try {
            JsonElement var2 = JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8));
            return var2.isJsonObject() ? var2.getAsJsonObject() : null;
         } catch (Throwable var31) {
            return null;
         }
      }
   }

   private static boolean method_446__boolean(Path var0) {
      String var1 = var0.getFileName().toString();
      if (var1.startsWith(НЭа)) {
         return false;
      } else {
         String var2 = var1.toLowerCase(Locale.ROOT);
         return var2.endsWith(НЭс) ? false : var2.endsWith(НЭх) || var2.endsWith(НЭ必) || var2.endsWith(НЭП) || var2.endsWith(НЭф) || var2.endsWith(НЭл);
      }
   }

   private static SchematicRepository.SchematicData т(SchematicRepository.SchematicData var0) {
      if (var0.blocks.isEmpty()) {
         return var0;
      } else {
         int var1 = Integer.MAX_VALUE;
         int var2 = Integer.MAX_VALUE;
         int var3 = Integer.MAX_VALUE;
         int var4 = Integer.MIN_VALUE;
         int var5 = Integer.MIN_VALUE;
         int var6 = Integer.MIN_VALUE;

         for (BuildSchematic.WorldBlock var8 : var0.blocks) {
            var1 = Math.min(var1, var8.pos().getX());
            var2 = Math.min(var2, var8.pos().getY());
            var3 = Math.min(var3, var8.pos().getZ());
            var4 = Math.max(var4, var8.pos().getX());
            var5 = Math.max(var5, var8.pos().getY());
            var6 = Math.max(var6, var8.pos().getZ());
         }

         if (var1 == 0 && var2 == 0 && var3 == 0 && var0.width == var4 + 1 && var0.height == var5 + 1 && var0.length == var6 + 1) {
            return var0;
         } else {
            ArrayList var10 = new ArrayList(var0.blocks.size());

            for (BuildSchematic.WorldBlock var9 : var0.blocks) {
               var10.add(new BuildSchematic.WorldBlock(var9.pos().offset(-var1, -var2, -var3), var9.state()));
            }

            return new SchematicRepository.SchematicData(var0.name, var0.author, var0.description, var4 - var1 + 1, var5 - var2 + 1, var6 - var3 + 1, var10);
         }
      }
   }

   public static void цI() {
      try {
         Files.createDirectories(с);
         Files.createDirectories(х);
         Path var0 = с.resolve(Нгь);
         if (!Files.exists(var0)) {
            Files.writeString(var0, еД(), StandardCharsets.UTF_8);
         }
      } catch (IOException var1) {
      }
   }

   private static SchematicRepository.SchematicData method_442__sgzcfKsZLiUXDYAE_b25CecWrgmomwpbe_179apcz(Path var0) throws IOException {
      JsonElement var1;
      try {
         var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8));
      } catch (Throwable var22) {
         throw new IOException("Не удалось прочитать JSON: " + var22.getMessage(), var22);
      }

      JsonObject var2 = var1.isJsonObject() ? var1.getAsJsonObject() : new JsonObject();
      JsonArray var3 = var1.isJsonArray() ? var1.getAsJsonArray() : (var2.has(Нгу) && var2.get(НгI).isJsonArray() ? var2.getAsJsonArray(Нгы) : null);
      if (var3 == null) {
         throw new IOException(Нгш);
      } else {
         String var4 = я(var2, Нгц, method_44f__String_10kvj7p(var0));
         String var5 = я(var2, НЖЕ, я(var2, НЖЗ, ""));
         String var6 = я(var2, НЖН, "");
         Map<Integer, BlockState> var7 = т(var2);
         ArrayList var8 = new ArrayList(var3.size());
         int var9 = Integer.MAX_VALUE;
         int var10 = Integer.MAX_VALUE;
         int var11 = Integer.MAX_VALUE;
         int var12 = Integer.MIN_VALUE;
         int var13 = Integer.MIN_VALUE;
         int var14 = Integer.MIN_VALUE;

         for (JsonElement var16 : var3) {
            if (var16.isJsonObject()) {
               JsonObject var17 = var16.getAsJsonObject();
               int var18 = ю(var17, НЖф, 0);
               int var19 = ю(var17, НЖл, 0);
               int var20 = ю(var17, НЖД, 0);
               BlockState var21 = т(var17, var7);
               if (var21 != null && !var21.isAir()) {
                  var8.add(new BuildSchematic.WorldBlock(new BlockPos(var18, var19, var20), var21));
                  var9 = Math.min(var9, var18);
                  var10 = Math.min(var10, var19);
                  var11 = Math.min(var11, var20);
                  var12 = Math.max(var12, var18);
                  var13 = Math.max(var13, var19);
                  var14 = Math.max(var14, var20);
               }
            }
         }

         int var23 = var8.isEmpty() ? 1 : var12 - var9 + 1;
         int var24 = var8.isEmpty() ? 1 : var13 - var10 + 1;
         int var25 = var8.isEmpty() ? 1 : var14 - var11 + 1;
         if (var2.has(НЖШ) && var2.get(НЖР).isJsonObject()) {
            JsonObject var26 = var2.getAsJsonObject(НЖз);
            var23 = Math.max(var23, ю(var26, НЖр, var23));
            var24 = Math.max(var24, ю(var26, НЖГ, var24));
            var25 = Math.max(var25, ю(var26, НЖт, var25));
         }

         return new SchematicRepository.SchematicData(var4, var5, var6, var23, var24, var25, var8);
      }
   }

   public static ScriptFileMetadata method_442__SCwaLrEVUa2rNy24_a6skv4(Path var0) {
      String var1 = method_44e__String_10kvj7p(var0);
      String var2 = method_446__String_10kvj7p(var0);
      String var3 = method_44f__String_10kvj7p(var0);
      String var4 = var3;
      String var5 = "";
      String var6 = "";
      boolean var7 = var1.toLowerCase(Locale.ROOT).startsWith(Нг弟);
      JsonObject var8 = method_442__JsonObject_76xh9f(var0);
      if (var8 != null) {
         var4 = я(var8, НгО, var3);
         var5 = я(var8, НгВ, var5);
         var6 = я(var8, НгЬ, var6);
      }

      if (НгУ.equals(var2)) {
         try {
            JsonElement var9 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8));
            if (var9.isJsonObject()) {
               JsonObject var10 = var9.getAsJsonObject();
               var4 = я(var10, Нгб, var4);
               var5 = я(var10, НгС, я(var10, Нгд, var5));
               var6 = я(var10, НгИ, var6);
               if (var10.has(Нг9) && var10.get(Нгк).isJsonPrimitive()) {
                  var7 = var7 || var10.get(Нг3).getAsBoolean();
               }
            }
         } catch (Throwable var15) {
         }
      }

      long var16 = 0L;
      long var11 = 0L;

      try {
         var16 = Files.size(var0);
         var11 = Files.getLastModifiedTime(var0).toMillis();
      } catch (IOException var14) {
      }

      return new ScriptFileMetadata(var0, var1, var4, var5, var6, var7, var2.toUpperCase(Locale.ROOT), var16, var11);
   }

   private static SchematicRepository.SchematicData method_446__sgzcfKsZLiUXDYAE_b25CecWrgmomwpbe_179apcz(Path var0) throws IOException {
      CompoundTag var1 = method_442__CompoundTag_1bw16wc(var0);
      ListTag var2 = var1.getListOrEmpty(НЖЬ);
      int var3 = т(var2, 0, -1);
      int var4 = т(var2, 1, -1);
      int var5 = т(var2, 2, -1);
      if (var3 > 0 && var4 > 0 && var5 > 0) {
         ListTag var6 = var1.getListOrEmpty(НЖб);
         if (var6.isEmpty() && var1.contains(НЖС)) {
            ListTag var7 = var1.getListOrEmpty(НЖд);
            if (!var7.isEmpty() && var7.get(0) instanceof ListTag var8) {
               var6 = var8;
            }
         }

         if (var6.isEmpty()) {
            throw new IOException(НЖИ);
         } else {
            ArrayList var18 = new ArrayList(var6.size());

            for (int var19 = 0; var19 < var6.size(); var19++) {
               CompoundTag var21 = var6.getCompoundOrEmpty(var19);
               String var10 = т(var21, НЖ9, НЖк);
               var18.add(BuildSchematic.И(var10, т(var21)));
            }

            ArrayList var20 = new ArrayList();
            ListTag var22 = var1.getListOrEmpty(НЖ3);

            for (int var23 = 0; var23 < var22.size(); var23++) {
               CompoundTag var11 = var22.getCompoundOrEmpty(var23);
               ListTag var12 = var11.getListOrEmpty(НЖ衣);
               if (var12.size() >= 3) {
                  int var13 = т(var12, 0, 0);
                  int var14 = т(var12, 1, 0);
                  int var15 = т(var12, 2, 0);
                  int var16 = т(var11, НЖХ, -1);
                  if (var16 >= 0 && var16 < var18.size()) {
                     BlockState var17 = (BlockState)var18.get(var16);
                     if (var17 != null && !var17.isAir()) {
                        var20.add(new BuildSchematic.WorldBlock(new BlockPos(var13, var14, var15), var17));
                     }
                  }
               }
            }

            String var24 = т(var1, НЖ1, method_44f__String_10kvj7p(var0));
            return new SchematicRepository.SchematicData(var24, т(var1, НЖн, ""), "", var3, var4, var5, var20);
         }
      } else {
         throw new IOException(НЖУ);
      }
   }

   private static String method_446__String_10kvj7p(Path var0) {
      String var1 = var0.getFileName().toString();
      int var2 = var1.lastIndexOf(46);
      return var2 < 0 ? "" : var1.substring(var2 + 1).toLowerCase(Locale.ROOT);
   }

   public static BuildSchematic method_442__b28mlmw7vZdNZK8r_518kxh(ScriptFileMetadata var0) throws IOException {
      return method_442__b28mlmw7vZdNZK8r_518kxh(var0.file());
   }

   public static List<ScriptFileMetadata> method_39__List_1wvunsu() {
      цI();
      ArrayList var0 = new ArrayList();

      try (Stream<Path> var1 = Files.walk(с, 6)) {
         var1.filter(var0x -> Files.isRegularFile(var0x)).filter(SchematicRepository::method_446__boolean).forEach(var1x -> {
            try {
               var0.add(method_442__SCwaLrEVUa2rNy24_a6skv4(var1x));
            } catch (Throwable var3) {
            }
         });
      } catch (IOException var6) {
      }

      var0.sort(
         Comparator.comparing(ScriptFileMetadata::displayName, String.CASE_INSENSITIVE_ORDER)
            .thenComparing(var0x -> var0x.relativePath(), String.CASE_INSENSITIVE_ORDER)
      );
      return var0;
   }

   private static int ю(JsonObject var0, String var1, int var2) {
      if (var0 != null && var0.has(var1)) {
         try {
            return var0.get(var1).getAsInt();
         } catch (Throwable var4) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   private static Map<Integer, BlockState> т(JsonObject var0) {
      HashMap var1 = new HashMap();
      if (!var0.has(НЖо)) {
         return var1;
      } else {
         JsonElement var2 = var0.get(НЖЪ);

         try {
            if (var2.isJsonObject()) {
               for (Entry var4 : var2.getAsJsonObject().entrySet()) {
                  var1.put(((JsonElement)var4.getValue()).getAsInt(), BuildSchematic.method_418__BlockState_1ju3kjk((String)var4.getKey()));
               }
            } else if (var2.isJsonArray()) {
               int var7 = 0;

               for (JsonElement var5 : var2.getAsJsonArray()) {
                  var1.put(var7++, BuildSchematic.method_418__BlockState_1ju3kjk(var5.getAsString()));
               }
            }
         } catch (Throwable var6) {
         }

         return var1;
      }
   }

   private static Map<Integer, BlockState> т(Tag var0) {
      HashMap var1 = new HashMap();
      if (var0 instanceof CompoundTag var2) {
         for (Entry var5 : var2.entrySet()) {
            try {
               int var6 = var5.getValue() instanceof NumericTag var7 ? var7.intValue() : -1;
               if (var6 >= 0) {
                  BlockState var15;
                  if (var5.getValue() instanceof CompoundTag var18) {
                     String var19 = т(var18, НЖК, (String)var5.getKey());
                     var15 = BuildSchematic.И(var19, т(var18));
                  } else {
                     var15 = BuildSchematic.method_418__BlockState_1ju3kjk((String)var5.getKey());
                  }

                  var1.put(var6, var15);
               }
            } catch (Throwable var11) {
            }
         }
      } else if (var0 instanceof ListTag var3) {
         for (int var12 = 0; var12 < var3.size(); var12++) {
            Tag var13 = var3.get(var12);

            try {
               if (var13 instanceof CompoundTag var14) {
                  String var16 = т(var14, НЖ弟, т(var14, НЖО, НЖВ));
                  var1.put(var12, BuildSchematic.И(var16, т(var14)));
               } else {
                  Optional<String> var17 = var13.asString();
                  if (var17.isPresent()) {
                     var1.put(var12, BuildSchematic.method_418__BlockState_1ju3kjk(var17.get()));
                  }
               }
            } catch (Throwable var10) {
            }
         }
      }

      return var1;
   }

   private static CompoundTag method_442__CompoundTag_1bw16wc(Path var0) throws IOException {
      try {
         return NbtIo.readCompressed(var0, NbtAccounter.create(67108864L));
      } catch (Throwable var4) {
         try {
            return NbtIo.read(var0);
         } catch (Throwable var3) {
            throw new IOException("Не удалось прочитать NBT: " + var3.getMessage(), var3);
         }
      }
   }

   private SchematicRepository() {
   }

   private static record CachedSchematic(BuildSchematic schematic, long modified, long size) {
   }

   private static record SchematicData(
      String name, String author, String description, int width, int height, int length, List<BuildSchematic.WorldBlock> blocks
   ) {
   }
}
