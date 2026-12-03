package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.Base64;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;

public final class AlbumCoverLookup {
   private static final String ЕХк = new String("[^\\p{L}\\p{N}]");
   private static final String ЕХ3 = new String("name");
   private static final String ЕХ衣 = new String("artist");
   private static final String ЕХХ = new String("artist");
   private static Future<AlbumCoverLookup.CoverResult> field_417__Future_151sp2z;
   private static int ЩИ;
   private static int Щ9;
   private static long ЗШ;
   private static long ЗР;
   private static final long ЕХО = 5L;
   private static final long ЕХВ = 15L;
   private static final long ЕХЬ = 30L;
   private static final long ЕХУ = 5L;
   private static final long ЕХб = 15L;
   private static final long ЕХС = 30L;
   private static final long ЕХд = 5L;
   private static final long ЕХИ = 15L;
   private static final long ЕХ9 = 30L;
   private static final String ЕХ1 = new String("name");
   private static final String ЕХн = new String("sort-name");
   private static final String ЕХ_ = new String("aliases");
   private static final String ЕХ0 = new String("aliases");
   private static final String ЕХу = new String("name");
   private static final String ЕХI = new String("recordings");
   private static final String ЕХы = new String("recordings");
   private static final String ЕХш = new String("title");
   private static final String ЕХц = new String("artist-credit");
   private static final String Е1Е = new String("artist-credit");
   private static final String Е1З = new String("releases");
   private static final String Е1Н = new String("releases");
   private static final String Е1Щ = new String("id");
   private static final String Е1а = new String("[a-fA-F0-9]{8}(-[a-fA-F0-9]{4}){3}-[a-fA-F0-9]{12}");
   private static final String Е1х = new String("User-Agent");
   private static final String Е1必 = new String("Dimasik/26.2 (desktop now-playing artwork lookup)");
   private static final String Е1П = new String("Accept");
   private static final String Е1ф = new String("application/json");
   private static final long Е1с = 1100000000L;
   private static final String Е1Ш = new String("Artwork search response too large");
   private static final String Е1з = new String("SHA-256");
   private static final String Е1р = new String("dimasik/media-artwork");
   private static final String Е1Г = new String("data:image/");
   private static final int Е1л = 262145;
   private static final int Е1Д = 262144;
   private static final String Е1т = new String("results");
   private static final int Е1Р = 4194304;
   private static final String Е1А = new String("results");
   private static final String Е1г = new String("results");
   private static final String Е1Ж = new String("trackName");
   private static final String Е1Э = new String("artistName");
   private static final String Е1Й = new String("artworkUrl100");
   private static final String Е1Ф = new String("https");
   private static final String Е1Ю = new String(".mzstatic.com");
   private static final String Е1ъ = new String("/100x100[^/]*$");
   private static final String Е1Л = new String("/2000x2000bb.jpg");
   private static final String Е1O = new String("User-Agent");
   private static final String Е1Т = new String("Dimasik/26.2 (desktop now-playing artwork lookup)");
   private static final String Е1ж = new String("Artwork search response too large");
   private static final String Е1щ = new String("jpeg");
   private static final String Е17 = new String("png");
   private static final String Е1l = new String("\\");
   private static final int Е1Ч = 262145;
   private static final int Е1в = 262144;
   private static final String Е1о = new String("\\\\");
   private static final String Е1Ъ = new String("\"");
   private static final String Е1й = new String("\\\"");
   private static final String Е1Я = new String("dimasik-cover-lookup");
   private static final ThreadPoolExecutor field_417__ThreadPoolExecutor_mesu41 = new ThreadPoolExecutor(
      1, 1, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(1), var0 -> {
         Thread var1 = new Thread(var0, Е1Я);
         var1.setDaemon(true);
         return var1;
      }, (var0, var1) -> {
         Runnable var2 = var1.getQueue().poll();
         if (var2 instanceof Future var3) {
            var3.cancel(false);
         }

         var1.getQueue().offer(var0);
      }
   );
   private static String Щр = "";
   private static String ЩГ = "";
   private static String Щт = "";

   public static synchronized String method_33__String_10kvj7p(String var0, String var1, String var2) {
      var2 = MediaArtworkTextures.ьЙ(var2);
      String var3 = var1 + "\n" + var0;
      if (!var3.equals(Щр)) {
         Щр = var3;
         ЩГ = var2;
         Щт = var2;
         ЩИ = 0;
         Щ9 = 0;
         ЗР = 0L;
         if (field_417__Future_151sp2z != null) {
            field_417__Future_151sp2z.cancel(true);
         }

         field_417__Future_151sp2z = null;
      } else if (!var2.equals(ЩГ)) {
         ЩГ = var2;
         if (ЩИ == 0) {
            Щт = var2;
         }
      }

      if (field_417__Future_151sp2z != null && field_417__Future_151sp2z.isDone()) {
         try {
            AlbumCoverLookup.CoverResult result = field_417__Future_151sp2z.get();
            if (result.quality() > ЩИ && (long)result.quality() * 1L * (long)result.quality() >= MediaArtworkTextures.м(Щт)) {
               Щт = result.image();
               ЩИ = result.quality();
            }
         } catch (Exception var8) {
         } finally {
            field_417__Future_151sp2z = null;
            Щ9 = Math.min(3, Щ9 + 1);
            ЗР = System.nanoTime() + TimeUnit.SECONDS.toNanos(Щ9 == 1 ? 5L : (Щ9 == 2 ? 15L : 30L));
         }
      }

      if (field_417__Future_151sp2z == null && ЩИ < 1200 && System.nanoTime() >= ЗР && !var0.isBlank() && !var1.isBlank()) {
         String fallbackCover = ЩГ;
         field_417__Future_151sp2z = field_417__ThreadPoolExecutor_mesu41.submit(
            () -> method_33__AlbumCoverLookup_CoverResult_1a1tqst(var0, var1, fallbackCover)
         );
      }

      return Щт;
   }

   private static String method_36(byte[] var0) {
      return "data:image/"
         + (var0.length > 2 && (var0[0] & 255) == 255 && (var0[1] & 255) == 216 ? Е1щ : Е17)
         + ";base64,"
         + Base64.getEncoder().encodeToString(var0);
   }

   private static String method_33(JsonObject var0, String var1) {
      return var0.has(var1) && !var0.get(var1).isJsonNull() ? var0.get(var1).getAsString() : "";
   }

   static List<String> method_33(JsonObject var0, String var1, String var2) {
      LinkedHashSet var3 = new LinkedHashSet();
      if (!var0.has(ЕХI)) {
         return List.of();
      } else {
         for (JsonElement var5 : var0.getAsJsonArray(ЕХы)) {
            JsonObject var6 = var5.getAsJsonObject();
            if (method_38(method_33(var6, ЕХш)).equals(method_38(var1))) {
               boolean var7 = false;
               if (var6.has(ЕХц)) {
                  for (JsonElement var9 : var6.getAsJsonArray(Е1Е)) {
                     if (var9.isJsonObject() && Ы(var9.getAsJsonObject(), var2)) {
                        var7 = true;
                     }
                  }
               }

               if (var7 && var6.has(Е1З)) {
                  for (JsonElement var12 : var6.getAsJsonArray(Е1Н)) {
                     String var10 = method_33(var12.getAsJsonObject(), Е1Щ);
                     if (var10.matches(Е1а)) {
                        var3.add(var10);
                     }

                     if (var3.size() == 3) {
                        return List.copyOf(var3);
                     }
                  }
               }
            }
         }

         return List.copyOf(var3);
      }
   }

   private static String с(String var0) {
      return var0.replace(Е1l, Е1о).replace(Е1Ъ, Е1й);
   }

   private static AlbumCoverLookup.CoverResult method_33(String var0, String var1, String var2, int var3) {
      if (var3 >= 768 && var2.startsWith(Е1Г)) {
         try {
            byte[] var4 = MediaArtworkTextures.Е(var2);
            if (var4.length > 0) {
               Path var5 = method_33__Path_cmjjww(var0, var1);
               Files.createDirectories(var5.getParent());
               Files.write(var5, var4);
            }
         } catch (Exception var6) {
         }
      }

      return new AlbumCoverLookup.CoverResult(var2, var3);
   }

   static String method_38(String var0) {
      return Normalizer.normalize(var0, Form.NFKC).toLowerCase(Locale.ROOT).replaceAll(ЕХк, "");
   }

   private static Path method_33__Path_cmjjww(String var0, String var1) throws Exception {
      byte[] var2 = MessageDigest.getInstance(Е1з).digest((var1 + "\n" + var0).getBytes(StandardCharsets.UTF_8));
      String var3 = HexFormat.of().formatHex(var2) + ".image";
      return Minecraft.getInstance().gameDirectory.toPath().resolve(Е1р).resolve(var3);
   }

   static List<String> method_36(JsonObject var0, String var1, String var2) {
      if (var0.has(Е1т) && var0.get(Е1А).isJsonArray()) {
         LinkedHashSet var3 = new LinkedHashSet();

         for (JsonElement var5 : var0.getAsJsonArray(Е1г)) {
            if (var5.isJsonObject()) {
               JsonObject var6 = var5.getAsJsonObject();
               if (method_38(method_33(var6, Е1Ж)).equals(method_38(var1)) && method_38(method_33(var6, Е1Э)).equals(method_38(var2))) {
                  String var7 = method_33(var6, Е1Й);

                  try {
                     URI var8 = URI.create(var7);
                     if (!Е1Ф.equalsIgnoreCase(var8.getScheme()) || var8.getHost() == null || !var8.getHost().endsWith(Е1Ю)) {
                        continue;
                     }

                     var3.add(var7.replaceFirst(Е1ъ, Е1Л));
                  } catch (IllegalArgumentException var9) {
                  }

                  if (var3.size() == 3) {
                     break;
                  }
               }
            }
         }

         return List.copyOf(var3);
      } else {
         return List.of();
      }
   }

   private static JsonObject method_33(String var0) throws Exception {
      long var1 = ЗШ - System.nanoTime();
      if (var1 > 0L) {
         TimeUnit.NANOSECONDS.sleep(var1);
      }

      ЗШ = System.nanoTime() + 1100000000L;
      URL var3 = URI.create("https://musicbrainz.org/ws/2/recording/?fmt=json&limit=8&query=" + URLEncoder.encode(var0, StandardCharsets.UTF_8)).toURL();
      URLConnection var4 = var3.openConnection();
      var4.setConnectTimeout(5000);
      var4.setReadTimeout(5000);
      var4.setRequestProperty(Е1х, Е1必);
      var4.setRequestProperty(Е1П, Е1ф);

      JsonObject var7;
      try (InputStream var5 = var4.getInputStream()) {
         byte[] var6 = var5.readNBytes(262145);
         if (var6.length > 262144) {
            throw new IOException(Е1Ш);
         }

         var7 = JsonParser.parseString(new String(var6, StandardCharsets.UTF_8)).getAsJsonObject();
      }

      return var7;
   }

   private static boolean Ы(JsonObject var0, String var1) {
      String var2 = method_38(var1);
      if (method_38(method_33(var0, ЕХ3)).equals(var2)) {
         return true;
      } else if (!var0.has(ЕХ衣)) {
         return false;
      } else {
         JsonObject var3 = var0.getAsJsonObject(ЕХХ);
         if (!method_38(method_33(var3, ЕХ1)).equals(var2) && !method_38(method_33(var3, ЕХн)).equals(var2)) {
            if (var3.has(ЕХ_)) {
               for (JsonElement var5 : var3.getAsJsonArray(ЕХ0)) {
                  if (method_38(method_33(var5.getAsJsonObject(), ЕХу)).equals(var2)) {
                     return true;
                  }
               }
            }

            return false;
         } else {
            return true;
         }
      }
   }

   private static JsonObject method_33__JsonObject_76xh9f(String var0, String var1) throws Exception {
      URI var2 = URI.create(
         "https://itunes.apple.com/search?entity=song&media=music&limit=12&term=" + URLEncoder.encode(var0 + " " + var1, StandardCharsets.UTF_8)
      );
      URLConnection var3 = var2.toURL().openConnection();
      var3.setConnectTimeout(5000);
      var3.setReadTimeout(5000);
      var3.setRequestProperty(Е1O, Е1Т);

      JsonObject var6;
      try (InputStream var4 = var3.getInputStream()) {
         byte[] var5 = var4.readNBytes(262145);
         if (var5.length > 262144) {
            throw new IOException(Е1ж);
         }

         var6 = JsonParser.parseString(new String(var5, StandardCharsets.UTF_8)).getAsJsonObject();
      }

      return var6;
   }

   private AlbumCoverLookup() {
   }

   private static AlbumCoverLookup.CoverResult method_33__AlbumCoverLookup_CoverResult_1a1tqst(String var0, String var1, String var2) {
      int var3 = MediaArtworkTextures.method_41c__int(MediaArtworkTextures.Е(var2));
      String var4 = var2;

      try {
         byte[] var5 = Files.readAllBytes(method_33__Path_cmjjww(var0, var1));
         if (var5.length <= 4194304) {
            int var6 = MediaArtworkTextures.method_41c__int(var5);
            if (var6 > var3) {
               var3 = var6;
               var4 = method_36(var5);
            }
         }
      } catch (Exception var10) {
      }

      try {
         if (var3 < 1200 && !Thread.currentThread().isInterrupted()) {
            for (String var18 : YouTubeMusicSearch.ф(var0, var1)) {
               byte[] var7 = MediaArtworkTextures.Е(var18);
               int var8 = MediaArtworkTextures.method_41c__int(var7);
               if (var8 > var3) {
                  var3 = var8;
                  var4 = method_36(var7);
               }

               if (var3 >= 1200) {
                  return method_33(var0, var1, var4, var3);
               }
            }
         }
      } catch (Exception var14) {
      }

      try {
         if (var3 < 1200 && !Thread.currentThread().isInterrupted()) {
            JsonObject var16 = method_33__JsonObject_76xh9f(var0, var1);

            for (String var21 : method_36(var16, var0, var1)) {
               if (Thread.currentThread().isInterrupted()) {
                  return new AlbumCoverLookup.CoverResult(var2, 0);
               }

               byte[] var23 = MediaArtworkTextures.Е(var21);
               int var9 = MediaArtworkTextures.method_41c__int(var23);
               if (var9 > var3) {
                  var3 = var9;
                  var4 = method_36(var23);
               }

               if (var3 >= 1200) {
                  return method_33(var0, var1, var4, var3);
               }
            }
         }
      } catch (Exception var13) {
      }

      try {
         if (var3 >= 1200 || Thread.currentThread().isInterrupted()) {
            return method_33(var0, var1, var4, var3);
         }

         List<String> var17 = method_33(method_33("recording:\"" + с(var0) + "\" AND artist:\"" + с(var1) + "\""), var0, var1);
         if (var17.isEmpty()) {
            var17 = method_33(method_33("recording:\"" + с(var0) + "\""), var0, var1);
         }

         for (String var22 : var17) {
            if (Thread.currentThread().isInterrupted()) {
               return new AlbumCoverLookup.CoverResult(var2, 0);
            }

            byte[] var24 = MediaArtworkTextures.Е("https://coverartarchive.org/release/" + var22 + "/front");
            if (var24.length == 0) {
               var24 = MediaArtworkTextures.Е("https://coverartarchive.org/release/" + var22 + "/front-1200");
            }

            int var25 = MediaArtworkTextures.method_41c__int(var24);
            if (var25 > var3) {
               var3 = var25;
               var4 = method_36(var24);
            }

            if (var3 >= 1200) {
               break;
            }
         }
      } catch (InterruptedException var111) {
         Thread.currentThread().interrupt();
      } catch (Exception var12) {
      }

      return method_33(var0, var1, var4, var3);
   }

   private static record CoverResult(String image, int quality) {
   }
}
