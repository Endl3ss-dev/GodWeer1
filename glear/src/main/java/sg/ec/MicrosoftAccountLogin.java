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
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;

public final class MicrosoftAccountLogin {
   private static final String ф_ = "00000000402b5328";
   private static final String ф0 = null;
   private static final String а_х = new String("dimasik-microsoft-login");
   private volatile boolean 必Ш;
   private volatile boolean 必Р;
   private volatile boolean 必з;
   private volatile String фу = "";
   private Thread Н;
   private static final String а_必 = new String("https://login.live.com/oauth20_connect.srf");
   private static final String а_П = new String("client_id");
   private static final String а_ф = new String("00000000402b5328");
   private static final String а_л = new String("scope");
   private static final String а_Д = new String("service::user.auth.xboxlive.com::MBI_SSL");
   private static final String а_Ш = new String("response_type");
   private static final String а_Р = new String("device_code");
   private static final String а_з = new String("user_code");
   private static final String а_р = new String("device_code");
   private static final String а_Г = new String("verification_uri");
   private static final String а_т = new String("verification_url");
   private static final String а_А = new String("generic");
   private static final String а_г = new String("https://www.microsoft.com/link");
   private static final String а_Ж = new String("expires_in");
   private static final String а_Э = new String("interval");
   private static final String а_Й = new String("Token");
   private static final String а_Ф = new String("generic");
   private static final String а_Ю = new String("Token");
   private static final String а_ъ = new String("uhs");
   private static final String а_Л = new String("Token");
   private static final String а_O = new String("generic");
   private static final String а_Т = new String("Token");
   private static final String а_Ч = new String("uhs");
   private static final String а_в = new String("https://api.minecraftservices.com/authentication/login_with_xbox");
   private static final String а_ж = new String("access_token");
   private static final String а_щ = new String("generic");
   private static final String а_7 = new String("GET");
   private static final String а_l = new String("https://api.minecraftservices.com/minecraft/profile");
   private static final String а_о = new String("nogame");
   private static final String а_Ъ = new String("name");
   private static final String а_й = new String("id");
   private static final String а_Я = new String("nogame");
   private static final String а_Ц = new String("cancel");
   private static final String а_4 = new String("cancel");
   private static final String а_я = new String("cancel");
   private static final String а_5 = new String("generic");
   private static final String а_э = new String("cancel");
   private static final String а_2 = new String("generic");
   private static final String а_ю = new String("POST");
   private static final long а_6 = 1000000000L;
   private static final long а_8 = 1000L;
   private static final String а_м = new String("https://login.live.com/oauth20_token.srf");
   private static final String а_ь = new String("client_id");
   private static final String а_и = new String("00000000402b5328");
   private static final String а_е = new String("grant_type");
   private static final String а_М = new String("urn:ietf:params:oauth:grant-type:device_code");
   private static final String а_ч = new String("device_code");
   private static final String а_п = new String("access_token");
   private static final String а_Ы = new String("error");
   private static final String а_诶 = new String("authorization_pending");
   private static final String а_Б = new String("slow_down");
   private static final String а_西 = new String("authorization_declined");
   private static final String а_К = new String("access_denied");
   private static final String а_弟 = new String("cancel");
   private static final String а_О = new String("expired_token");
   private static final String а_В = new String("bad_verification_code");
   private static final String а_Ь = new String("cancel");
   private static final String а_У = new String("generic");
   private static final String а_б = new String("cancel");
   private static final String а_С = new String("AuthMethod");
   private static final String а_д = new String("RPS");
   private static final String а_И = new String("SiteName");
   private static final String а_9 = new String("user.auth.xboxlive.com");
   private static final String а_к = new String("RpsTicket");
   private static final String а_3 = new String("Properties");
   private static final String а_衣 = new String("RelyingParty");
   private static final String а_Х = new String("http://auth.xboxlive.com");
   private static final String а_1 = new String("TokenType");
   private static final String а_н = new String("JWT");
   private static final String а__ = new String("POST");
   private static final String а_0 = new String("https://user.auth.xboxlive.com/user/authenticate");
   private static final String а_у = new String("SandboxId");
   private static final String а_I = new String("RETAIL");
   private static final String а_ы = new String("UserTokens");
   private static final String а_ш = new String("Properties");
   private static final String а_ц = new String("RelyingParty");
   private static final String а0Е = new String("rp://api.minecraftservices.com/");
   private static final String а0З = new String("TokenType");
   private static final String а0Н = new String("JWT");
   private static final String а0Щ = new String("POST");
   private static final String а0а = new String("https://xsts.auth.xboxlive.com/xsts/authorize");
   private static final String а0с = new String("XErr");
   private static final String а0х = new String("XErr");
   private static final String а0П = new String("child");
   private static final long а0必 = 2148916233L;
   private static final String а0л = new String("noxbox");
   private static final long а0ф = 2148916238L;
   private static final String а0Д = new String("generic");
   private static final String а0Ш = new String("generic");
   private static final String а0Р = new String("identityToken");
   private static final String а0з = new String("POST");
   private static final String а0р = new String("generic");
   private static final String а0Г = new String("POST");
   private static final String а0т = new String("generic");
   private static final String а0г = new String("Accept");
   private static final long а0А = 20L;
   private static final String а0Ж = new String("application/json");
   private static final String а0Э = new String("Authorization");
   private static final String а0Й = new String("GET");
   private static final String а0Ф = new String("{");
   private static final String а0Ю = new String("Content-Type");
   private static final String а0ъ = new String("application/json");
   private static final String а0Л = new String("Content-Type");
   private static final String а0O = new String("application/x-www-form-urlencoded");
   private static final String а0Т = new String("DisplayClaims");
   private static final String а0Ч = new String("DisplayClaims");
   private static final String а0в = new String("DisplayClaims");
   private static final String а0ж = new String("xui");
   private static final String а0щ = new String("xui");
   private static final String а07 = new String("xui");
   private static final String а0l = new String("xui");
   private static final String а0о = new String("\\.");
   private static final String а0Ъ = new String("xid");
   private static final String а0й = new String("====");
   private static final String а0Я = new String("-");
   private static final String а0Ц = new String("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})");
   private static final String а04 = new String("$1-$2-$3-$4-$5");
   private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(15L)).followRedirects(Redirect.NORMAL).build();
   private static final long а0я = 15L;

   private static void Ю(Runnable var0) {
      Minecraft.getInstance().execute(var0);
   }

   public void ю(Consumer<User> var1, Consumer<String> var2, BiConsumer<String, String> var3) {
      if (!this.必Ш) {
         this.必Ш = true;
         this.必Р = false;
         this.必з = false;
         this.фу = "";
         this.Н = new Thread(() -> this.А(var1, var2, var3), а_х);
         this.Н.setDaemon(true);
         this.Н.start();
      }
   }

   private static JsonObject А(String var0, String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty(а0Р, "XBL3.0 x=" + var0 + ";" + var1);
      return var2;
   }

   private void у(Runnable var1) {
      Ю(() -> {
         if (!this.必з) {
            this.必з = true;
            this.必Ш = false;
            this.фу = "";
            var1.run();
         }
      });
   }

   private static MicrosoftAccountLogin.LoginHttpResult ю(String var0, String var1, String var2, String var3) throws Exception {
      Builder var4 = HttpRequest.newBuilder(URI.create(var1)).timeout(Duration.ofSeconds(20L)).header(а0г, а0Ж);
      if (!var3.isBlank()) {
         var4.header(а0Э, var3);
      }

      if (а0Й.equals(var0)) {
         var4.GET();
      } else if (var2.startsWith(а0Ф)) {
         var4.header(а0Ю, а0ъ).POST(BodyPublishers.ofString(var2));
      } else {
         var4.header(а0Л, а0O).POST(BodyPublishers.ofString(var2));
      }

      HttpResponse var5 = HTTP.send(var4.build(), BodyHandlers.ofString());
      return new MicrosoftAccountLogin.LoginHttpResult(var5.statusCode(), var5.body() == null ? "" : (String)var5.body());
   }

   private String А(String var1, int var2, int var3) throws Exception {
      long var4 = System.nanoTime() + (long)Math.max(30, var2) * 1000000000L;
      int var6 = Math.max(2, var3);

      while (System.nanoTime() < var4) {
         if (this.必Р) {
            throw new InterruptedException();
         }

         Thread.sleep((long)var6 * 1000L);
         if (this.必Р) {
            throw new InterruptedException();
         }

         MicrosoftAccountLogin.LoginHttpResult var7 = ю(а_ю, а_м, ю(а_ь, а_и, а_е, а_М, а_ч, var1), "");
         JsonObject var8 = О(var7.body);
         String var9 = 西(var8, а_п);
         if (!var9.isBlank()) {
            return var9;
         }

         String var10 = 西(var8, а_Ы);
         if (!var10.equals(а_诶)) {
            if (!var10.equals(а_Б)) {
               if (!var10.equals(а_西) && !var10.equals(а_К)) {
                  if (!var10.equals(а_О) && !var10.equals(а_В)) {
                     throw new IllegalStateException(а_У);
                  }

                  throw new IllegalStateException(а_Ь);
               }

               throw new IllegalStateException(а_弟);
            }

            var6 += 5;
         }
      }

      throw new IllegalStateException(а_б);
   }

   private JsonObject ю(String var1, boolean var2) {
      try {
         JsonObject var3 = new JsonObject();
         var3.addProperty(а_С, а_д);
         var3.addProperty(а_И, а_9);
         var3.addProperty(а_к, var2 ? "d=" + var1 : var1);
         JsonObject var4 = new JsonObject();
         var4.add(а_3, var3);
         var4.addProperty(а_衣, а_Х);
         var4.addProperty(а_1, а_н);
         MicrosoftAccountLogin.LoginHttpResult var5 = ю(а__, а_0, var4.toString(), "");
         return var5.status != 200 ? null : О(var5.body);
      } catch (Exception var61) {
         return null;
      }
   }

   private static String ю(String... var0) {
      StringBuilder var1 = new StringBuilder();

      for (byte var2 = 0; var2 < var0.length; var2 = (byte)(var2 + 2)) {
         if (var2 > 0) {
            var1.append('&');
         }

         var1.append(URLEncoder.encode(var0[var2], StandardCharsets.UTF_8));
         var1.append('=');
         var1.append(URLEncoder.encode(var0[var2 + 1], StandardCharsets.UTF_8));
      }

      return var1.toString();
   }

   private void А(Consumer<User> var1, Consumer<String> var2, BiConsumer<String, String> var3) {
      try {
         JsonObject var4 = О(а_必, ю(а_П, а_ф, а_л, а_Д, а_Ш, а_Р));
         String var5 = 西(var4, а_з);
         String var6 = 西(var4, а_р);
         String var7 = 西(var4, а_Г);
         if (var7.isBlank()) {
            var7 = 西(var4, а_т);
         }

         if (var5.isBlank() || var6.isBlank()) {
            throw new IllegalStateException(а_А);
         }

         this.фу = var5;
         String var8 = var7.isBlank() ? а_г : var7;
         Ю(() -> var3.accept(var5, var8));
         String var9 = this.А(var6, О(var4, а_Ж, 900), О(var4, а_Э, 5));
         JsonObject var10 = this.ю(var9, false);
         if (var10 == null) {
            var10 = this.ю(var9, true);
         }

         if (var10 == null || !var10.has(а_Й)) {
            throw new IllegalStateException(а_Ф);
         }

         String var11 = var10.get(а_Ю).getAsString();
         String var12 = к(var10, а_ъ);
         JsonObject var13 = this.method_410__JsonObject_76xh9f(var11);
         if (!var13.has(а_Л)) {
            throw new IllegalStateException(а_O);
         }

         String var14 = var13.get(а_Т).getAsString();
         String var15 = к(var13, а_Ч);
         if (var15.isBlank()) {
            var15 = var12;
         }

         JsonObject var16 = А(а_в, А(var15, var14), "");
         String var17 = 西(var16, а_ж);
         if (var17.isBlank()) {
            throw new IllegalStateException(а_щ);
         }

         MicrosoftAccountLogin.LoginHttpResult var18 = ю(а_7, а_l, "", "Bearer " + var17);
         if (var18.status == 404) {
            throw new IllegalStateException(а_о);
         }

         JsonObject var19 = О(var18.body);
         String var20 = 西(var19, а_Ъ);
         String var21 = 西(var19, а_й);
         if (var20.isBlank() || var21.isBlank()) {
            throw new IllegalStateException(а_Я);
         }

         String var22 = Цц(var14);
         User var23 = new User(var20, method_410__UUID_1wvzyt7(var21), var17, var22.isBlank() ? Optional.empty() : Optional.of(var22), Optional.empty());
         if (this.必Р) {
            throw new InterruptedException();
         }

         this.у(() -> {
            if (!this.必Р) {
               var1.accept(var23);
            }
         });
      } catch (InterruptedException var24) {
         Thread.currentThread().interrupt();
         this.ю(var2, а_Ц);
      } catch (IllegalStateException var25) {
         this.ю(var2, this.必Р ? а_4 : var25.getMessage());
      } catch (Exception var261) {
         this.ю(var2, this.必Р ? а_я : а_5);
      }
   }

   public boolean кO() {
      return this.必Ш;
   }

   private static JsonObject О(String var0, String var1) throws Exception {
      MicrosoftAccountLogin.LoginHttpResult var2 = ю(а0з, var0, var1, "");
      if (var2.status >= 200 && var2.status < 300) {
         return О(var2.body);
      } else {
         throw new IllegalStateException(а0р);
      }
   }

   private JsonObject method_410__JsonObject_76xh9f(String var1) throws Exception {
      JsonArray var2 = new JsonArray();
      var2.add(var1);
      JsonObject var3 = new JsonObject();
      var3.addProperty(а_у, а_I);
      var3.add(а_ы, var2);
      JsonObject var4 = new JsonObject();
      var4.add(а_ш, var3);
      var4.addProperty(а_ц, а0Е);
      var4.addProperty(а0З, а0Н);
      MicrosoftAccountLogin.LoginHttpResult var5 = ю(а0Щ, а0а, var4.toString(), "");
      if (var5.status == 401) {
         JsonObject var6 = О(var5.body);
         long var7 = var6.has(а0с) ? var6.get(а0х).getAsLong() : 0L;
         if (var7 == 2148916233L) {
            throw new IllegalStateException(а0П);
         } else if (var7 == 2148916238L) {
            throw new IllegalStateException(а0л);
         } else {
            throw new IllegalStateException(а0Д);
         }
      } else if (var5.status != 200) {
         throw new IllegalStateException(а0Ш);
      } else {
         return О(var5.body);
      }
   }

   private static int О(JsonObject var0, String var1, int var2) {
      if (var0 != null && var0.has(var1) && var0.get(var1).isJsonPrimitive()) {
         try {
            return Math.max(1, var0.get(var1).getAsInt());
         } catch (RuntimeException var4) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   public void иЬ() {
      if (this.必Ш && !this.必з) {
         this.必Р = true;
         this.фу = "";
         Thread var1 = this.Н;
         if (var1 != null) {
            var1.interrupt();
         }
      }
   }

   private static String Цй(String var0) {
      int var1 = var0.length() % 4;
      return var1 == 0 ? var0 : var0 + а0й.substring(var1);
   }

   private static String Цц(String var0) {
      try {
         String[] var1 = var0.split(а0о);
         if (var1.length < 2) {
            return "";
         } else {
            byte[] var2 = Base64.getUrlDecoder().decode(Цй(var1[1]));
            JsonObject var3 = О(new String(var2, StandardCharsets.UTF_8));
            JsonElement var4 = var3.get(а0Ъ);
            if (var4 != null && !var4.isJsonNull() && var4.isJsonPrimitive()) {
               return var4.getAsJsonPrimitive().isNumber() ? var4.getAsJsonPrimitive().getAsNumber().toString() : var4.getAsString();
            } else {
               return "";
            }
         }
      } catch (RuntimeException var51) {
         return "";
      }
   }

   private static JsonObject О(String var0) {
      if (var0 != null && !var0.isBlank() && var0.charAt(0) == '{') {
         try {
            JsonElement var1 = JsonParser.parseString(var0);
            return var1.isJsonObject() ? var1.getAsJsonObject() : new JsonObject();
         } catch (RuntimeException var21) {
            return new JsonObject();
         }
      } else {
         return new JsonObject();
      }
   }

   private static UUID method_410__UUID_1wvzyt7(String var0) {
      String var1 = var0.replace(а0Я, "");
      String var2 = var1.replaceFirst(а0Ц, а04);
      return UUID.fromString(var2);
   }

   private static String к(JsonObject var0, String var1) {
      if (var0.has(а0Т) && var0.get(а0Ч).isJsonObject()) {
         JsonObject var2 = var0.getAsJsonObject(а0в);
         if (var2.has(а0ж) && var2.get(а0щ).isJsonArray() && !var2.getAsJsonArray(а07).isEmpty()) {
            JsonElement var3 = var2.getAsJsonArray(а0l).get(0);
            return !var3.isJsonObject() ? "" : 西(var3.getAsJsonObject(), var1);
         } else {
            return "";
         }
      } else {
         return "";
      }
   }

   private static JsonObject А(String var0, JsonObject var1, String var2) throws Exception {
      MicrosoftAccountLogin.LoginHttpResult var3 = ю(а0Г, var0, var1.toString(), var2);
      if (var3.status >= 200 && var3.status < 300) {
         return О(var3.body);
      } else {
         throw new IllegalStateException(а0т);
      }
   }

   private static String 西(JsonObject var0, String var1) {
      if (var0 != null && var0.has(var1) && !var0.get(var1).isJsonNull()) {
         JsonElement var2 = var0.get(var1);
         return var2.isJsonPrimitive() ? var2.getAsString() : "";
      } else {
         return "";
      }
   }

   private void ю(Consumer<String> var1, String var2) {
      String var3 = this.必Р ? а_э : (var2 == null ? а_2 : var2);
      this.у(() -> var1.accept(var3));
   }

   public String ОЬ() {
      return this.фу == null ? "" : this.фу;
   }

   private static record LoginHttpResult(int status, String body) {
   }
}
