package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.server.packs.OverlayMetadataSection;
import net.minecraft.server.packs.OverlayMetadataSection.OverlayEntry;
import net.minecraft.server.packs.metadata.pack.PackFormat;
import net.minecraft.util.InclusiveRange;

public final class OverlayMetadataParser {
   private static final int сд = 256;
   private static final String ЩХ = null;
   private static final String Щ1 = null;
   private static final String Щн = null;
   private static final String Щ_ = null;
   private static final String Щ0 = null;
   private static final String Щу = null;
   private static final String ЩI = null;
   private static final String Щы = null;
   private static final int сИ = 0;
   private static final int с9 = 0;
   private static final String Щш = null;
   private static final String Щц = null;
   private static final int Щ4Х = Integer.MAX_VALUE;
   private static final String Щ41 = new String("This is a utility class and cannot be instantiated");
   private static final String Щ4н = new String("min_format");
   private static final String Щ4_ = new String("max_format");
   private static final String Щ40 = new String("formats");
   private static final String Щ4у = new String("min_inclusive");
   private static final String Щ4I = new String("max_inclusive");
   private static final int Щ4ы = Integer.MAX_VALUE;
   private static final String Щ4ш = new String("directory");
   private static final String Щ4ц = new String("overlays");
   private static final String ЩяЕ = new String("entries");
   private static final String ЩяЗ = new String("[-_a-zA-Z0-9.]+");
   private static final Pattern Т = Pattern.compile(ЩяЗ);

   private static OverlayEntry 必(JsonElement var0) {
      if (!var0.isJsonObject()) {
         return null;
      } else {
         JsonObject var1 = var0.getAsJsonObject();
         JsonElement sx = var1.get(Щ4ш);
         if (sx != null && sx.isJsonPrimitive()) {
            String sxx = sx.getAsString();
            if (!Т.matcher(sxx).matches()) {
               return null;
            } else {
               InclusiveRange sxxx = 必(var1);
               return sxxx == null ? null : new OverlayEntry(sxxx, sxx);
            }
         } else {
            return null;
         }
      }
   }

   private static InclusiveRange<PackFormat> 必(int var0, int var1) {
      return var0 <= var1 ? new InclusiveRange(PackFormat.of(var0), PackFormat.of(var1, Integer.MAX_VALUE)) : null;
   }

   private OverlayMetadataParser() {
      throw new UnsupportedOperationException(Щ41);
   }

   private static JsonArray method_5fc5__JsonArray_p8b051(String var0) {
      JsonElement var1;
      try {
         var1 = JsonParser.parseString(var0);
      } catch (Exception var3) {
         return null;
      }

      if (!var1.isJsonObject()) {
         return null;
      } else {
         JsonObject var2 = var1.getAsJsonObject().getAsJsonObject(Щ4ц);
         return var2 == null ? null : var2.getAsJsonArray(ЩяЕ);
      }
   }

   private static InclusiveRange<PackFormat> 必(JsonObject var0) {
      PackFormat var1 = 必(var0.get(Щ4н), false);
      PackFormat var2 = 必(var0.get(Щ4_), true);
      if (var1 != null && var2 != null) {
         return var1.compareTo(var2) <= 0 ? new InclusiveRange(var1, var2) : null;
      } else {
         JsonElement var3 = var0.get(Щ40);
         if (var3 == null) {
            return null;
         } else if (var3.isJsonPrimitive() && var3.getAsJsonPrimitive().isNumber()) {
            return 必(var3.getAsInt(), var3.getAsInt());
         } else if (var3.isJsonArray() && var3.getAsJsonArray().size() == 2) {
            JsonArray var7 = var3.getAsJsonArray();
            return 必(var7.get(0).getAsInt(), var7.get(1).getAsInt());
         } else {
            if (var3.isJsonObject()) {
               JsonObject var4 = var3.getAsJsonObject();
               JsonElement var5 = var4.get(Щ4у);
               JsonElement var6 = var4.get(Щ4I);
               if (var5 != null && var6 != null) {
                  return 必(var5.getAsInt(), var6.getAsInt());
               }
            }

            return null;
         }
      }
   }

   public static OverlayMetadataSection parse(String var0) {
      JsonArray var1 = method_5fc5__JsonArray_p8b051(var0);
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();

         for (JsonElement var4 : var1) {
            if (var2.size() >= 256) {
               break;
            }

            OverlayEntry var5 = 必(var4);
            if (var5 != null) {
               var2.add(var5);
            }
         }

         return var2.isEmpty() ? null : new OverlayMetadataSection(List.copyOf(var2));
      }
   }

   private static PackFormat 必(JsonElement var0, boolean var1) {
      if (var0 == null) {
         return null;
      } else if (var0.isJsonPrimitive() && var0.getAsJsonPrimitive().isNumber()) {
         return var1 ? PackFormat.of(var0.getAsInt(), Integer.MAX_VALUE) : PackFormat.of(var0.getAsInt());
      } else if (var0.isJsonArray() && var0.getAsJsonArray().size() == 2) {
         JsonArray var2 = var0.getAsJsonArray();
         return PackFormat.of(var2.get(0).getAsInt(), var2.get(1).getAsInt());
      } else {
         return null;
      }
   }
}
