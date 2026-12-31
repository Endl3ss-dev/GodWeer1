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
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;

public final class RemoteScriptCompiler {
   private static final String аЬ = "https://docs.dimasapi.tech/compiler/compile";
   private static final int хе = 0;
   private static final String Я1 = new String("protocol");
   private static final String Ян = new String("api");
   private static final String Я_ = new String("sources");
   private static final int Я0 = 4194304;
   private static final String Яу = new String("Слишком большой исходник скрипта");
   private static final String ЯI = new String("dimasik.compiler.url");
   private static final String Яы = new String("https://docs.dimasapi.tech/compiler/compile");
   private static final String Яш = new String("Некорректный адрес сервера компиляции");
   private static final String Яц = new String("127.0.0.1");
   private static final String ЦЕ = new String("localhost");
   private static final String ЦЗ = new String("[::1]");
   private static final String ЦН = new String("https");
   private static final String ЦЩ = new String("http");
   private static final String Ца = new String("Сервер компиляции должен использовать HTTPS");
   private static final int Цс = 6291456;
   private static final String Цх = new String("api");
   private static final String Ц必 = new String("Сервер компиляции не ответил вовремя. Проверьте соединение и перезагрузите скрипты.");
   private static final String ЦП = new String("Сервер компиляции недоступен. Проверьте соединение и работу сервиса на VDS.");
   private static final String Цф = new String("protocol");
   private static final String Цл = new String("api");
   private static final String ЦД = new String("Несовместимый ответ сервера компиляции");
   private static final String ЦШ = new String("success");
   private static final String ЦР = new String("diagnostics");
   private static final String Цз = new String("Слишком много сообщений от компилятора");
   private static final String Цр = new String("Некорректная диагностика компилятора");
   private static final String ЦГ = new String("classes");
   private static final String Цт = new String("Некорректный набор классов");
   private static final String ЦА = new String(
      "[\\p{javaJavaIdentifierStart}][\\p{javaJavaIdentifierPart}]*(\\.[\\p{javaJavaIdentifierStart}][\\p{javaJavaIdentifierPart}]*)*"
   );
   private static final String Цг = new String("Некорректное имя скомпилированного класса");
   private static final int ЦЖ = 1048576;
   private static final int ЦЭ = 4194304;
   private static final String ЦЙ = new String("Повреждённый байткод от сервера компиляции");
   private static final String ЦФ = new String("Сервер не вернул скомпилированные классы");
   private static final String ЦЮ = new String("Некорректный ответ сервера компиляции");
   private static final String Цъ = new String("SHA-256");

   private static RemoteScriptCompiler.CompileResult parseResponse(byte[] var0, String var1) throws IOException {
      try {
         JsonObject var2 = JsonParser.parseString(new String(var0, StandardCharsets.UTF_8)).getAsJsonObject();
         if (var2.get(Цф).getAsInt() == 1 && var1.equals(var2.get(Цл).getAsString())) {
            boolean sx = var2.get(ЦШ).getAsBoolean();
            List sxx = new ArrayList();
            JsonArray sxxx = var2.getAsJsonArray(ЦР);
            if (sxxx.size() > 100) {
               throw new IOException(Localization.translate(Цз));
            } else {
               for (JsonElement sxxxx : sxxx) {
                  String sxxxxx = sxxxx.getAsString();
                  if (sxxxxx.length() > 4096) {
                     throw new IOException(Localization.translate(Цр));
                  }

                  sxx.add(sxxxxx);
               }

               JsonObject sxxxx = var2.getAsJsonObject(ЦГ);
               if (sxxxx.size() <= 128 && (sx || sxxxx.isEmpty())) {
                  Map<String, byte[]> sxxxxx = new LinkedHashMap<>();
                  int sxxxxxx = 0;

                  for (Entry<String, JsonElement> sxxxxxxx : sxxxx.entrySet()) {
                     String sxxxxxxxx = sxxxxxxx.getKey();
                     if (sxxxxxxxx.length() <= 512 && sxxxxxxxx.matches(ЦА)) {
                        byte[] sxxxxxxxxx = Base64.getDecoder().decode(sxxxxxxx.getValue().getAsString());
                        sxxxxxx += sxxxxxxxxx.length;
                        if (sxxxxxxxxx.length >= 8
                           && sxxxxxxxxx.length <= 1048576
                           && sxxxxxx <= 4194304
                           && sxxxxxxxxx[0] == -54
                           && sxxxxxxxxx[1] == -2
                           && sxxxxxxxxx[2] == -70
                           && sxxxxxxxxx[3] == -66) {
                           sxxxxx.put(sxxxxxxxx, sxxxxxxxxx);
                           continue;
                        }

                        throw new IOException(Localization.translate(ЦЙ));
                     }

                     throw new IOException(Localization.translate(Цг));
                  }

                  if (sx && sxxxxx.isEmpty()) {
                     throw new IOException(Localization.translate(ЦФ));
                  } else {
                     return new RemoteScriptCompiler.CompileResult(sxxxxx, List.copyOf(sxx), sx);
                  }
               } else {
                  throw new IOException(Localization.translate(Цт));
               }
            }
         } else {
            throw new IOException(Localization.translate(ЦД));
         }
      } catch (RuntimeException var131) {
         throw new IOException(Localization.translate(ЦЮ), var131);
      }
   }

   public static RemoteScriptCompiler.CompileResult compile(Map<String, String> var0, String var1) throws IOException {
      JsonObject var2 = new JsonObject();
      var2.addProperty(Я1, 1);
      var2.addProperty(Ян, sha256(Files.readAllBytes(Path.of(var1))));
      JsonObject var3 = new JsonObject();
      var0.forEach(var3::addProperty);
      var2.add(Я_, var3);
      byte[] var4 = var2.toString().getBytes(StandardCharsets.UTF_8);
      if (var4.length > 4194304) {
         throw new IOException(Localization.translate(Яу));
      } else {
         URI var5;
         try {
            var5 = URI.create(System.getProperty(ЯI, Яы));
         } catch (IllegalArgumentException var10) {
            throw new IOException(Localization.translate(Яш), var10);
         }

         boolean var6 = Set.of(Яц, ЦЕ, ЦЗ).contains(Objects.toString(var5.getHost(), ""));
         if ((ЦН.equals(var5.getScheme()) || var6 && ЦЩ.equals(var5.getScheme())) && var5.getUserInfo() == null && var5.getFragment() == null) {
            try {
               byte[] var7 = ScriptCompilerHttpsTransport.Ж(var5, var4, 6291456);
               return parseResponse(var7, var2.get(Цх).getAsString());
            } catch (SocketTimeoutException var8) {
               throw new IOException(Localization.translate(Ц必), var8);
            } catch (UnknownHostException | ConnectException var91) {
               throw new IOException(Localization.translate(ЦП), var91);
            }
         } else {
            throw new IOException(Localization.translate(Ца));
         }
      }
   }

   private static String sha256(byte[] var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance(Цъ).digest(var0));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   public static record CompileResult(Map<String, byte[]> classes, List<String> diagnostics, boolean success) {
   }
}
