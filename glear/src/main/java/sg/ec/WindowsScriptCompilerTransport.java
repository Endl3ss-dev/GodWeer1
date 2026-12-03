package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import offline.safety.Disabled;
public final class WindowsScriptCompilerTransport {
   private static final String а必Х = new String("os.name");
   private static final String а必1 = new String("windows");
   private static final String а必н = new String("SystemRoot");
   private static final String а必_ = new String("System32");
   private static final String а必0 = new String("curl.exe");
   private static final String а必у = new String("https");
   private static final String а必I = new String("Сервер компиляции должен использовать HTTPS");
   private static final String а必ы = new String("docs.dimasapi.tech");
   private static final String а必ш = new String("/compiler/compile");
   private static final String а必ц = new String("Системный curl.exe недоступен");
   private static final String аПЕ = new String("dimasik-compiler-");
   private static final String аПЗ = new String("request.json");
   private static final String аПН = new String("response.json");
   private static final String аПЩ = new String("status.txt");
   private static final String аПа = new String("errors.txt");
   private static final String аПс = new String("--disable");
   private static final String аПх = new String("--silent");
   private static final String аП必 = new String("--show-error");
   private static final String аПП = new String("--globoff");
   private static final String аПф = new String("--proto");
   private static final String аПл = new String("=https");
   private static final String аПД = new String("--proto-redir");
   private static final String аПШ = new String("=https");
   private static final String аПР = new String("--max-redirs");
   private static final String аПз = new String("0");
   private static final String аПр = new String("--connect-timeout");
   private static final String аПГ = new String("5");
   private static final String аПт = new String("--max-time");
   private static final String аПА = new String("30");
   private static final String аПг = new String("--max-filesize");
   private static final String аПЖ = new String("--header");
   private static final String аПЭ = new String("Content-Type: application/json; charset=utf-8");
   private static final String аПЙ = new String("--header");
   private static final String аПФ = new String("Accept: application/json");
   private static final String аПЮ = new String("--user-agent");
   private static final String аПъ = new String("Dimasik-ScriptCompiler/1");
   private static final String аПЛ = new String("--data-binary");
   private static final String аПO = new String("@-");
   private static final String аПТ = new String("--output");
   private static final String аПЧ = new String("--write-out");
   private static final String аПв = new String(
      "%{http_code}\ndns=%{time_namelookup}; tcp=%{time_connect}; tls=%{time_appconnect}; first_byte=%{time_starttransfer}; total=%{time_total}"
   );
   private static final String аПж = new String("--url");
   private static final String аПщ = new String("--resolve");
   private static final String аП7 = new String("docs.dimasapi.tech:443:217.60.245.54");
   private static final String аПl = new String("--noproxy");
   private static final String аПо = new String("docs.dimasapi.tech");
   private static final long аПЪ = 35L;
   private static final long аПй = 100L;
   private static final long аПЯ = 1024L;
   private static final long аПЦ = 16384L;
   private static final String аП4 = new String("превышен общий лимит 35 секунд");
   private static final String аПя = new String("\\R");
   private static final String аП5 = new String("нет данных о времени подключения");
   private static final String аПэ = new String("[0-9]{3}");
   private static final String аП2 = new String("Системный HTTPS-транспорт вернул некорректный HTTP-статус");
   private static final String аП6 = new String("Ответ сервера компиляции слишком большой");
   private static final long аП8 = 2L;
   private static final String аПю = new String("Запрос компиляции прерван");
   private static final long аПм = 2L;
   private static final String аПь = new String("Системный HTTPS-транспорт превысил лимит ответа");

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static byte[] method_37(URI var0, byte[] var1, int var2, boolean var3) throws IOException {
      Path var4 = method_44e__Path_cmjjww();
      if (var4 != null && Files.isRegularFile(var4)) {
         Path sx = Files.createTempDirectory(аПЕ);
         Path sxx = sx.resolve(аПЗ);
         Path sxxx = sx.resolve(аПН);
         Path sxxxx = sx.resolve(аПЩ);
         Path sxxxxx = sx.resolve(аПа);
         Process sxxxxxx = null;
         boolean var44 = false /* VF: Semaphore variable */;

         byte[] var20;
         try {
            var44 = true;
            Files.write(sxx, var1);
            ProcessBuilder sxxxxxxx = new ProcessBuilder(
               var4.toString(),
               аПс,
               аПх,
               аП必,
               аПП,
               аПф,
               аПл,
               аПД,
               аПШ,
               аПР,
               аПз,
               аПр,
               аПГ,
               аПт,
               аПА,
               аПг,
               Integer.toString(var2),
               аПЖ,
               аПЭ,
               аПЙ,
               аПФ,
               аПЮ,
               аПъ,
               аПЛ,
               аПO,
               аПТ,
               sxxx.toString(),
               аПЧ,
               аПв,
               аПж,
               var0.toASCIIString()
            );
            if (var3) {
               sxxxxxxx.command().addAll(List.of(аПщ, аП7, аПl, аПо));
            }

            sxxxxxxx.redirectInput(sxx.toFile());
            sxxxxxxx.redirectOutput(sxxxx.toFile());
            sxxxxxxx.redirectError(sxxxxx.toFile());
            Disabled.reject();
            sxxxxxx = sxxxxxxx.start();
            long sxxxxxxxx = System.nanoTime() + TimeUnit.SECONDS.toNanos(35L);

            while (!sxxxxxx.waitFor(100L, TimeUnit.MILLISECONDS)) {
               method_37(sxxx, (long)var2);
               method_37(sxxxx, 1024L);
               method_37(sxxxxx, 16384L);
               if (System.nanoTime() >= sxxxxxxxx) {
                  throw new WindowsScriptCompilerTransport.HttpStatusFailure(28, var3, Localization.translate(аП4));
               }
            }

            method_37(sxxx, (long)var2);

            String sxxxxxxxxx;
            try (InputStream sxxxxxxxxxx = Files.newInputStream(sxxxx)) {
               sxxxxxxxxx = new String(sxxxxxxxxxx.readNBytes(1024), StandardCharsets.US_ASCII).trim();
            }

            String[] sxxxxxxxxxx = sxxxxxxxxx.split(аПя, 2);
            String sxxxxxxxxxxx = sxxxxxxxxxx.length == 2 ? sxxxxxxxxxx[1] : Localization.translate(аП5);
            if (sxxxxxx.exitValue() != 0) {
               throw new WindowsScriptCompilerTransport.HttpStatusFailure(sxxxxxx.exitValue(), var3, sxxxxxxxxxxx);
            }

            String sxxxxxxxxxxxx = sxxxxxxxxxx[0];
            if (!sxxxxxxxxxxxx.matches(аПэ)) {
               throw new IOException(Localization.translate(аП2));
            }

            ScriptCompilerHttpsTransport.method_35(Integer.parseInt(sxxxxxxxxxxxx));

            try (InputStream sxxxxxxxxxxxxx = Files.newInputStream(sxxx)) {
               byte[] sxxxxxxxxxxxxxx = sxxxxxxxxxxxxx.readNBytes(var2 + 1);
               if (sxxxxxxxxxxxxxx.length > var2) {
                  throw new IOException(Localization.translate(аП6));
               }

               var20 = sxxxxxxxxxxxxxx;
            }
         } catch (InterruptedException var55) {
            Thread.currentThread().interrupt();
            InterruptedIOException sxxxxxxxxxxx = new InterruptedIOException(Localization.translate(аПю));
            sxxxxxxxxxxx.initCause(var55);
            throw sxxxxxxxxxxx;
         } finally {
            if (var44) {
               if (sxxxxxx != null && sxxxxxx.isAlive()) {
                  sxxxxxx.destroyForcibly();

                  try {
                     sxxxxxx.waitFor(2L, TimeUnit.SECONDS);
                  } catch (InterruptedException var47) {
                     Thread.currentThread().interrupt();
                  }
               }

               sx.toFile().deleteOnExit();

               for (Path sxxxxxxxx : new Path[]{sxx, sxxx, sxxxx, sxxxxx}) {
                  try {
                     Files.deleteIfExists(sxxxxxxxx);
                  } catch (IOException var46) {
                     sxxxxxxxx.toFile().deleteOnExit();
                  }
               }

               try {
                  Files.deleteIfExists(sx);
               } catch (IOException var45) {
               }
            }
         }

         if (sxxxxxx != null && sxxxxxx.isAlive()) {
            sxxxxxx.destroyForcibly();

            try {
               sxxxxxx.waitFor(2L, TimeUnit.SECONDS);
            } catch (InterruptedException var52) {
               Thread.currentThread().interrupt();
            }
         }

         sx.toFile().deleteOnExit();

         for (Path sxxxxxxxx : new Path[]{sxx, sxxx, sxxxx, sxxxxx}) {
            try {
               Files.deleteIfExists(sxxxxxxxx);
            } catch (IOException var51) {
               sxxxxxxxx.toFile().deleteOnExit();
            }
         }

         try {
            Files.deleteIfExists(sx);
         } catch (IOException var50) {
         }

         return var20;
      } else {
         throw new IOException(Localization.translate(а必ц));
      }
   }

   static byte[] method_37(URI var0, byte[] var1, int var2) throws IOException {
      if (а必у.equals(var0.getScheme()) && var0.getHost() != null && var0.getUserInfo() == null && var0.getFragment() == null) {
         try {
            return method_37(var0, var1, var2, false);
         } catch (WindowsScriptCompilerTransport.HttpStatusFailure var7) {
            boolean var4 = а必ы.equalsIgnoreCase(var0.getHost())
               && (var0.getPort() == -1 || var0.getPort() == 443)
               && а必ш.equals(var0.getRawPath())
               && var0.getRawQuery() == null;
            if (var4 && var7.аЙ()) {
               try {
                  return method_37(var0, var1, var2, true);
               } catch (IOException var6) {
                  var6.addSuppressed(var7);
                  throw var6;
               }
            } else {
               throw var7;
            }
         }
      } else {
         throw new IOException(Localization.translate(а必I));
      }
   }

   private static void method_37(Path var0, long var1) throws IOException {
      if (Files.exists(var0) && Files.size(var0) > var1) {
         throw new IOException(Localization.translate(аПь));
      }
   }

   static boolean ИИ() {
      Path var0 = method_44e__Path_cmjjww();
      return var0 != null && Files.isRegularFile(var0);
   }

   private static Path method_44e__Path_cmjjww() {
      if (!System.getProperty(а必Х, "").toLowerCase(Locale.ROOT).startsWith(а必1)) {
         return null;
      } else {
         String var0 = System.getenv(а必н);
         return var0 != null && !var0.isBlank() ? Path.of(var0, а必_, а必0) : null;
      }
   }

   private static final class HttpStatusFailure extends IOException {
      private final int ГП;
      private static final String хЫ西 = new String("Системное HTTPS-подключение (");
      private static final String хЫК = new String("напрямую к VDS");
      private static final String хЫ弟 = new String("через DNS");
      private static final String хЫО = new String(") завершилось с кодом curl ");

      boolean аЙ() {
         return switch (this.ГП) {
            case 6, 7, 28, 35, 52, 55, 56 -> true;
            default -> false;
         };
      }

      HttpStatusFailure(int var1, boolean var2, String var3) {
         super(
            Localization.translate(хЫ西) + (var2 ? Localization.translate(хЫК) : Localization.translate(хЫ弟)) + Localization.translate(хЫО) + var1 + "; " + var3
         );
         this.ГП = var1;
      }
   }
}
