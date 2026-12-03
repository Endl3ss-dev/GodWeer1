package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
public final class UnhookLogRedactor {
   private static final String[] Н = new String[]{
      UnhookLogRedactor.хГГ,
      UnhookLogRedactor.хГт,
      UnhookLogRedactor.хГА,
      UnhookLogRedactor.хГг,
      UnhookLogRedactor.хГЖ,
      UnhookLogRedactor.хГЭ,
      UnhookLogRedactor.хГЙ,
      UnhookLogRedactor.хГФ,
      UnhookLogRedactor.хГЮ
   };
   private static final byte[][] З = Arrays.stream(Н).map(var0 -> var0.getBytes(StandardCharsets.US_ASCII)).toArray(byte[][]::new);
   private static final String хГф = new String("logs");
   private static final String хГл = new String(".log");
   private static final String хГД = new String(".log.gz");
   private static final String хГШ = new String("crash-reports");
   private static final String хГР = new String(".unhook-log-");
   private static final String хГз = new String(".gz");
   private static final String хГр = new String("*.txt");
   private static final String хГГ = new String("dimasik");
   private static final String хГт = new String("ragerik");
   private static final String хГА = new String("dimasclient");
   private static final String хГг = new String("dimasapi");
   private static final String хГЖ = new String("sk3dguard");
   private static final String хГЭ = new String("217.60.245.54");
   private static final String хГЙ = new String("client.jar");
   private static final String хГФ = new String("loader.jar");
   private static final String хГЮ = new String("baritone.jar");

   private static boolean method_44d__boolean(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);

      for (String sx : Н) {
         if (var1.contains(sx)) {
            return true;
         }
      }

      return false;
   }

   static void э(Path var0, BooleanSupplier var1) {
      if (var0 != null && !var1.getAsBoolean()) {
         Path var2 = var0.resolve(хГф);
         if (Files.isDirectory(var2)) {
            try (DirectoryStream<Path> var3 = Files.newDirectoryStream(var2)) {
               for (Path var5 : var3) {
                  if (var1.getAsBoolean()) {
                     return;
                  }

                  String var6 = var5.getFileName().toString().toLowerCase(Locale.ROOT);
                  if (var6.endsWith(хГл)) {
                     э(var5);
                  } else if (var6.endsWith(хГД)) {
                     С(var5);
                  }
               }
            } catch (IOException var9) {
            }

            С(var0.resolve(хГШ), var1);
         }
      }
   }

   private static boolean э(byte[] var0, int var1, int var2) {
      for (byte[] var6 : З) {
         int var7 = var2 - var6.length;

         for (int var8 = var1; var8 <= var7; var8++) {
            boolean var9 = true;

            for (int var10 = 0; var10 < var6.length; var10++) {
               byte var11 = var0[var8 + var10];
               if (var11 >= 65 && var11 <= 90) {
                  var11 = (byte)(var11 + 32);
               }

               if (var11 != var6[var10]) {
                  var9 = false;
                  break;
               }
            }

            if (var9) {
               return true;
            }
         }
      }

      return false;
   }

   private static void С(Path var0) {
      Path var1 = null;
      boolean var2 = false;

      try {
         var1 = Files.createTempFile(var0.getParent(), хГР, хГз);
         BufferedReader var3 = new BufferedReader(new InputStreamReader(new GZIPInputStream(Files.newInputStream(var0)), StandardCharsets.UTF_8));

         String var5;
         try (BufferedWriter var4 = new BufferedWriter(new OutputStreamWriter(new GZIPOutputStream(Files.newOutputStream(var1)), StandardCharsets.UTF_8))) {
            while ((var5 = var3.readLine()) != null) {
               if (method_44d__boolean(var5)) {
                  var2 = true;
               } else {
                  var4.write(var5);
                  var4.newLine();
               }
            }
         } catch (Throwable var23) {
            try {
               var3.close();
            } catch (Throwable var20) {
               var23.addSuppressed(var20);
            }

            throw var23;
         }

         var3.close();
         if (var2) {
            Files.move(var1, var0, StandardCopyOption.REPLACE_EXISTING);
            var1 = null;
         }
      } catch (IOException var24) {
      } finally {
         if (var1 != null) {
            try {
               Files.deleteIfExists(var1);
            } catch (IOException var19) {
            }
         }
      }
   }

   private static void э(Path var0) {
      byte[] var1;
      try {
         var1 = Files.readAllBytes(var0);
      } catch (IOException var7) {
         return;
      }

      try (FileChannel var2 = FileChannel.open(var0, StandardOpenOption.WRITE)) {
         int var3 = 0;

         for (int var4 = 0; var4 <= var1.length; var4++) {
            if (var4 >= var1.length || var1[var4] == 10) {
               if (э(var1, var3, var4)) {
                  byte[] var5 = new byte[var4 - var3];
                  Arrays.fill(var5, (byte)32);
                  if (var5.length > 0 && var1[var4 - 1] == 13) {
                     var5[var5.length - 1] = 13;
                  }

                  var2.write(ByteBuffer.wrap(var5), (long)var3);
               }

               var3 = var4 + 1;
            }
         }
      } catch (IOException var9) {
      }
   }

   private UnhookLogRedactor() {
   }

   private static void С(Path var0, BooleanSupplier var1) {
      if (Files.isDirectory(var0) && !var1.getAsBoolean()) {
         try (DirectoryStream<Path> var2 = Files.newDirectoryStream(var0, хГр)) {
            for (Path var4 : var2) {
               if (var1.getAsBoolean()) {
                  return;
               }

               try {
                  List<String> var5 = Files.readAllLines(var4, StandardCharsets.UTF_8);
                  List<String> var6 = var5.stream().filter(var0x -> !method_44d__boolean(var0x)).toList();
                  if (var6.size() != var5.size()) {
                     Files.write(var4, var6, StandardCharsets.UTF_8);
                  }
               } catch (IOException var8) {
               }
            }
         } catch (IOException var10) {
         }
      }
   }
}
