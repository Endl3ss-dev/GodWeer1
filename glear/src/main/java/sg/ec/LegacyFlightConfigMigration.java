package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Set;
import java.util.Map.Entry;

public final class LegacyFlightConfigMigration {
   private static final String ий = new String("Flight");
   private static final String иЯ = new String("Settings");
   private static final String иЦ = new String("Grim Glide");
   private static final String и4 = new String("Mode");
   private static final String ия = new String("Mode");
   private static final String и5 = new String("Vanilla");
   private static final String иэ = new String("State");
   private static final String и2 = new String("Key");
   private static final String и6 = new String("Grim Glide Mode");
   private static final String и8 = new String("Grim Glide Mode Binds");
   private static final String ию = new String("Mode Binds");
   private static final String им = new String("Grim Glide");
   private static final String иь = new String("State");
   private static final String ии = new String("State");
   private static final String ие = new String("Settings");
   private static final String иМ = new String("Fly");
   private static final String ич = new String("Y-Jitter");
   private static final String ип = new String("Boat ");
   private static final String иЫ = new String("Type");
   private static final String и诶 = new String("Phase");
   private static final String иБ = new String("Limit");
   private static final String и西 = new String("AntiKick");
   private static final String иК = new String("AntiKickOffset");
   private static final String и弟 = new String("Speed");
   private static final String иО = new String("UpSpeed");
   private static final String иВ = new String("Timer");
   private static final String иЬ = new String("IncreaseTicks");
   private static final String иУ = new String("Factor");
   private static final String иб = new String("Offset");
   private static final String иС = new String(" Binds");
   private static final String ид = new String("Mode Binds");
   private static final String иИ = new String("Boat");
   private static final String и9 = new String("Metahvh");
   private static final String ик = new String("MetaHvH");
   private static final String и3 = new String("DragonFly");
   private static final String и衣 = new String("Speed XZ");
   private static final String иХ = new String("Speed XZ");
   private static final String и1 = new String("Speed Y");
   private static final String ин = new String("Speed Y");
   private static final String и_ = new String("BlockFly");
   private static final String и0 = new String("DragonFly");
   private static final String иу = new String("FunTime/Grim");
   private static final String иI = new String("DragonFly");
   private static final String иы = new String("Mode");
   private static final String иш = new String("Vanilla");
   private static final String иц = new String("Vanilla");
   private static final String еЕ = new String("State");
   private static final String еЗ = new String("Mode");
   private static final String еН = new String("Settings");
   private static final String еЩ = new String("GrimGlide");
   private static final String еа = new String("Flight");
   private static final String ес = new String("Settings");
   private static final String ех = new String("Grim Glide");
   private static final String е必 = new String("Mode");
   private static final String еП = new String("Grim Glide Mode");
   private static final String еф = new String("State");
   private static final String ел = new String("Key");
   private static final String еД = new String("Favorite");
   private static final String еШ = new String("Мод");
   private static final String еР = new String("Grim Glide Mode");
   private static final String ез = new String("Old");
   private static final String ер = new String("Grim Glide Mode Binds");
   private static final String еГ = new String("Мод Binds");
   private static final String ет = new String("Settings");
   private static final String еА = new String("Fly");
   private static final String ег = new String("BlockFly");
   private static final String еЖ = new String("Vanilla");
   private static final String еЭ = new String("SvinWorld");
   private static final String еЙ = new String("Mode");
   private static final String еФ = new String("Vanilla");
   private static final String еЮ = new String("RwNew");
   private static final String еъ = new String("FunTime/Grim");
   private static final String еЛ = new String("Мод");
   private static final String еO = new String("RwOld");
   private static final String еТ = new String("Settings");
   private static final String еЧ = new String("Fly");
   private static final String ев = new String("BlockFly");
   private static final String еж = new String("DragonFly");
   private static final String[] Й = new String[]{еЧ, ев, еж};

   public static JsonObject а(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = Ц(var0, ий);
         if (var1 != null) {
            JsonObject sx = var1.deepCopy();
            JsonObject sxx = Ц(sx, иЯ);
            if (sxx != null) {
               if (иЦ.equals(Ц(sxx, и4, ""))) {
                  sxx.addProperty(ия, и5);
                  sx.addProperty(иэ, false);
                  sx.addProperty(и2, -1);
               }

               sxx.remove(и6);
               sxx.remove(и8);
               JsonObject sxxx = Ц(sxx, ию);
               if (sxxx != null) {
                  sxxx.remove(им);
               }
            }

            return sx;
         } else {
            String sx = null;

            for (String sxx : Й) {
               JsonObject sxxx = Ц(var0, sxx);
               if (sxxx != null) {
                  if (sx == null) {
                     sx = sxx;
                  }

                  if (sxxx.has(иь) && sxxx.get(ии).getAsBoolean() && П(sxx, Ц(sxxx, ие))) {
                     sx = sxx;
                     break;
                  }
               }
            }

            if (sx == null) {
               return null;
            } else {
               JsonObject sxxx = Ц(var0, sx).deepCopy();
               JsonObject sxxxx = new JsonObject();
               JsonObject sxxxxx = ю(var0, иМ);
               if (sxxxxx != null) {
                  for (Entry<String, JsonElement> sxxxxxx : sxxxxx.entrySet()) {
                     String sxxxxxxx = sxxxxxx.getKey();
                     if (!sxxxxxxx.equals(ич)
                        && !sxxxxxxx.startsWith(ип)
                        && !Set.of(иЫ, и诶, иБ, и西, иК, и弟, иО, иВ, иЬ, иУ, иб).contains(sxxxxxxx.replace(иС, ""))) {
                        sxxxx.add(sxxxxxxx, sxxxxxx.getValue().deepCopy());
                     }
                  }

                  JsonObject sxxxxxxx = Ц(sxxxx, ид);
                  if (sxxxxxxx != null) {
                     sxxxxxxx.remove(иИ);
                     sxxxxxxx.remove(и9);
                     sxxxxxxx.remove(ик);
                  }
               }

               JsonObject var18 = ю(var0, и3);
               е(var18, и衣, sxxxx, иХ);
               е(var18, и1, sxxxx, ин);

               String sxxxxxxx = switch (sx) {
                  case "BlockFly" -> иу;
                  case "DragonFly" -> иI;
                  default -> Ц(sxxxxx, иы, иш);
               };
               if (!П(sx, ю(var0, sx))) {
                  sxxxxxxx = иц;
                  sxxx.addProperty(еЕ, false);
               }

               sxxxx.addProperty(еЗ, sxxxxxxx);
               sxxx.add(еН, sxxxx);
               return sxxx;
            }
         }
      }
   }

   public static JsonObject Р(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         JsonObject var1 = Ц(var0, еЩ);
         if (var1 != null) {
            return var1.deepCopy();
         } else {
            JsonObject var2 = Ц(var0, еа);
            JsonObject var3 = Ц(var2, ес);
            if (var3 == null) {
               return null;
            } else {
               boolean var4 = ех.equals(Ц(var3, е必, ""));
               if (!var4 && !var3.has(еП)) {
                  return null;
               } else {
                  JsonObject var5 = var2.deepCopy();
                  if (!var4) {
                     var5.addProperty(еф, false);
                     var5.addProperty(ел, -1);
                     var5.addProperty(еД, false);
                  }

                  JsonObject var6 = new JsonObject();
                  var6.addProperty(еШ, Ц(var3, еР, ез));
                  е(var3, ер, var6, еГ);
                  var5.add(ет, var6);
                  return var5;
               }
            }
         }
      }
   }

   private static boolean П(String var0, JsonObject var1) {
      return switch (var0) {
         case "Fly" -> Set.of(еЖ, еЭ).contains(Ц(var1, еЙ, еФ));
         case "BlockFly" -> Set.of(еЮ, еъ).contains(Ц(var1, еЛ, еO));
         default -> true;
      };
   }

   private static JsonObject Ц(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : null;
   }

   private static String Ц(JsonObject var0, String var1, String var2) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : var2;
   }

   private static void е(JsonObject var0, String var1, JsonObject var2, String var3) {
      if (var0 != null && var0.has(var1)) {
         var2.add(var3, var0.get(var1).deepCopy());
      }
   }

   private static JsonObject ю(JsonObject var0, String var1) {
      return Ц(Ц(var0, var1), еТ);
   }

   private LegacyFlightConfigMigration() {
   }
}
