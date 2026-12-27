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
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class YouTubeMusicSearch {
   private static final String фш = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";
   private static final String ЩяН = new String("https://music.youtube.com/");
   private static String фц;
   private static final String ЩяЩ = new String("clientName");
   private static final String Щяа = new String("WEB_REMIX");
   private static final String Щяс = new String("clientVersion");
   private static final String Щях = new String("hl");
   private static final String Щя必 = new String("ru");
   private static final String ЩяП = new String("gl");
   private static final String Щяф = new String("US");
   private static final String Щял = new String("client");
   private static final String ЩяД = new String("context");
   private static final String ЩяШ = new String("query");
   private static final String ЩяР = new String("https://music.youtube.com/youtubei/v1/search?prettyPrint=false");
   private static final String Щяз = new String("User-Agent");
   private static final String Щяр = new String(
      "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36"
   );
   private static final String ЩяГ = new String("POST");
   private static final String Щят = new String("Content-Type");
   private static final String ЩяА = new String("application/json; charset=UTF-8");
   private static final String Щяг = new String("Origin");
   private static final String ЩяЖ = new String("https://music.youtube.com");
   private static final String ЩяФ = new String("YouTube Music response too large");
   private static final int ЩяЭ = 2000001;
   private static final int ЩяЙ = 2000000;
   private static final String ЩяЮ = new String("musicCardShelfRenderer");
   private static final String Щяъ = new String("musicCardShelfRenderer");
   private static final String ЩяЛ = new String("title");
   private static final String ЩяO = new String("subtitle");
   private static final String ЩяТ = new String("musicResponsiveListItemRenderer");
   private static final String ЩяЧ = new String("musicResponsiveListItemRenderer");
   private static final String Щяв = new String("flexColumns");
   private static final String Щяж = new String("flexColumns");
   private static final String Щящ = new String("musicResponsiveListItemFlexColumnRenderer");
   private static final String Щя7 = new String("text");
   private static final String Щяl = new String("musicResponsiveListItemFlexColumnRenderer");
   private static final String Щяо = new String("text");
   private static final String ЩяЪ = new String("simpleText");
   private static final String Щяй = new String("simpleText");
   private static final String ЩяЯ = new String("runs");
   private static final String ЩяЦ = new String("runs");
   private static final String Щя4 = new String("text");
   private static final String Щяя = new String("text");
   private static final String Щя5 = new String("runs");
   private static final String Щяэ = new String("runs");
   private static final String Щя2 = new String("text");
   private static final String Щя6 = new String("text");
   private static final String Щя8 = new String("thumbnail");
   private static final String Щяю = new String("musicThumbnailRenderer");
   private static final String Щям = new String("thumbnail");
   private static final String Щяь = new String("thumbnails");
   private static final String Щяи = new String("url");
   private static final String Щяе = new String("https");
   private static final String ЩяМ = new String(".googleusercontent.com");
   private static final String Щяч = new String("=w\\d+-h\\d+[^/?]*$");
   private static final String Щяп = new String("=w2160-h2160-l90-rj");
   private static final String ЩяЫ = new String("\"INNERTUBE_CLIENT_VERSION\"\\s*:\\s*\"([^\"]+)\"");
   private static final Pattern д = Pattern.compile(ЩяЫ);

   static List<String> к(JsonElement var0, String var1, String var2) {
      ArrayList var3 = new ArrayList();
      к(var0, AlbumCoverLookup.method_38(var1), AlbumCoverLookup.method_38(var2), var3, 0);
      return List.copyOf(var3);
   }

   private static String о(String var0, String var1) throws IOException {
      HttpURLConnection var2 = (HttpURLConnection)URI.create(var0).toURL().openConnection();
      var2.setConnectTimeout(4000);
      var2.setReadTimeout(4000);
      var2.setRequestProperty(Щяз, Щяр);

      String var5;
      try {
         if (var1 != null) {
            var2.setRequestMethod(ЩяГ);
            var2.setDoOutput(true);
            var2.setRequestProperty(Щят, ЩяА);
            var2.setRequestProperty(Щяг, ЩяЖ);

            try (OutputStream var3 = var2.getOutputStream()) {
               var3.write(var1.getBytes(StandardCharsets.UTF_8));
            }
         }

         try (InputStream var17 = var2.getInputStream()) {
            byte[] var4 = var17.readNBytes(2000001);
            if (var4.length > 2000000) {
               throw new IOException(ЩяФ);
            }

            var5 = new String(var4, StandardCharsets.UTF_8);
         }
      } finally {
         var2.disconnect();
      }

      return var5;
   }

   private static void к(JsonObject var0, List<String> var1) {
      try {
         JsonArray var2 = var0.getAsJsonObject(Щя8).getAsJsonObject(Щяю).getAsJsonObject(Щям).getAsJsonArray(Щяь);

         for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
            String var4 = var2.get(var3).getAsJsonObject().get(Щяи).getAsString();
            URI var5 = URI.create(var4);
            if (Щяе.equals(var5.getScheme()) && var5.getHost() != null && var5.getHost().endsWith(ЩяМ)) {
               var4 = var4.replaceFirst(Щяч, Щяп);
               if (!var1.contains(var4)) {
                  var1.add(var4);
               }

               return;
            }
         }
      } catch (RuntimeException var6) {
      }
   }

   static List<String> ф(String var0, String var1) throws IOException {
      if (фц == null) {
         Matcher var2 = д.matcher(о(ЩяН, null));
         if (!var2.find()) {
            return List.of();
         }

         фц = var2.group(1);
      }

      JsonObject var6 = new JsonObject();
      var6.addProperty(ЩяЩ, Щяа);
      var6.addProperty(Щяс, фц);
      var6.addProperty(Щях, Щя必);
      var6.addProperty(ЩяП, Щяф);
      JsonObject var3 = new JsonObject();
      var3.add(Щял, var6);
      JsonObject var4 = new JsonObject();
      var4.add(ЩяД, var3);
      var4.addProperty(ЩяШ, var0 + " " + var1);
      String var5 = о(ЩяР, var4.toString());
      return к(JsonParser.parseString(var5), var0, var1);
   }

   private static String к(JsonElement var0) {
      if (var0 != null && var0.isJsonObject()) {
         JsonObject var1 = var0.getAsJsonObject();
         if (var1.has(ЩяЪ)) {
            return var1.get(Щяй).getAsString();
         } else {
            StringBuilder var2 = new StringBuilder();
            if (var1.has(ЩяЯ)) {
               for (JsonElement var4 : var1.getAsJsonArray(ЩяЦ)) {
                  JsonObject var5 = var4.getAsJsonObject();
                  if (var5.has(Щя4)) {
                     var2.append(var5.get(Щяя).getAsString());
                  }
               }
            }

            return var2.toString();
         }
      } else {
         return "";
      }
   }

   private static void к(JsonElement var0, String var1, String var2, List<String> var3, int var4) {
      if (var0 != null && var4 <= 40 && var3.size() < 3) {
         if (var0.isJsonArray()) {
            for (JsonElement var6 : var0.getAsJsonArray()) {
               к(var6, var1, var2, var3, var4 + 1);
            }
         } else if (var0.isJsonObject()) {
            JsonObject var10 = var0.getAsJsonObject();
            if (var10.has(ЩяЮ)) {
               JsonObject var11 = var10.getAsJsonObject(Щяъ);
               if (AlbumCoverLookup.method_38(к(var11.get(ЩяЛ))).equals(var1) && к(var11.get(ЩяO), var2)) {
                  к(var11, var3);
               }
            }

            if (var10.has(ЩяТ)) {
               JsonObject var12 = var10.getAsJsonObject(ЩяЧ);
               if (var12.has(Щяв)) {
                  JsonArray var7 = var12.getAsJsonArray(Щяж);
                  if (var7.size() > 1) {
                     JsonElement var8 = var7.get(0).getAsJsonObject().getAsJsonObject(Щящ).get(Щя7);
                     JsonElement var9 = var7.get(1).getAsJsonObject().getAsJsonObject(Щяl).get(Щяо);
                     if (AlbumCoverLookup.method_38(к(var8)).equals(var1) && к(var9, var2)) {
                        к(var12, var3);
                     }
                  }
               }
            }

            for (Entry var14 : var10.entrySet()) {
               к((JsonElement)var14.getValue(), var1, var2, var3, var4 + 1);
            }
         }
      }
   }

   private static boolean к(JsonElement var0, String var1) {
      if (!var1.isEmpty() && var0 != null && var0.isJsonObject()) {
         JsonObject var2 = var0.getAsJsonObject();
         if (!var2.has(Щя5)) {
            return false;
         } else {
            for (JsonElement var4 : var2.getAsJsonArray(Щяэ)) {
               JsonObject var5 = var4.getAsJsonObject();
               if (var5.has(Щя2) && AlbumCoverLookup.method_38(var5.get(Щя6).getAsString()).equals(var1)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }
}
