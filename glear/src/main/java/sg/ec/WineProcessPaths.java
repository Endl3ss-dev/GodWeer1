package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
public final class WineProcessPaths {
   private static final boolean д = File.separatorChar == '\\';
   private static final Path З = method_435__Path_cmjjww();
   private static final boolean И = д && (З != null || method_38());
   private static final String field_31 = method_424__String_10kvj7p();
   private static final String 西Э = new String("/");
   private static final String 西Й = new String("/proc");
   private static final String 西Ф = new String("Z:\\proc");
   private static final String 西Ю = new String("proc");
   private static final String 西ъ = new String("WINEPREFIX");
   private static final String 西Л = new String("WINELOADER");
   private static final String 西O = new String("STEAM_COMPAT_DATA_PATH");
   private static final String 西Т = new String("SystemRoot");
   private static final String 西Ч = new String("C:\\windows");
   private static final String 西в = new String("System32");
   private static final String 西ж = new String("wineboot.exe");
   private static final String 西щ = new String("self");
   private static final String 西7 = new String("status");
   private static final String 西l = new String("self");
   private static final String 西о = new String("status");
   private static final String 西Ъ = new String("\n");
   private static final String 西й = new String("Pid:");
   private static final String 西Я = new String("Pid:");

   static Path п(String var0) {
      if (method_5f1f__boolean() && З != null) {
         String var1 = var0.startsWith(西Э) ? var0.substring(1) : var0;
         return З.getRoot().resolve(var1);
      } else {
         return Path.of(var0);
      }
   }

   private WineProcessPaths() {
   }

   private static boolean п(Path var0) {
      try {
         return Files.isReadable(var0.resolve(西щ).resolve(西7));
      } catch (RuntimeException var2) {
         return false;
      }
   }

   private static boolean method_38() {
      if (System.getenv(西ъ) == null && System.getenv(西Л) == null && System.getenv(西O) == null) {
         try {
            String var0 = System.getenv(西Т);
            if (var0 == null) {
               var0 = 西Ч;
            }

            return Files.exists(Path.of(var0, 西в, 西ж));
         } catch (RuntimeException var11) {
            return false;
         }
      } else {
         return true;
      }
   }

   static Path method_39__Path_cmjjww() {
      return З;
   }

   static boolean method_415__boolean() {
      return З != null;
   }

   static String п(Path var0, int var1) {
      try {
         String var3;
         try (InputStream var2 = Files.newInputStream(var0)) {
            var3 = new String(var2.readNBytes(var1), StandardCharsets.UTF_8);
         }

         return var3;
      } catch (RuntimeException | IOException var71) {
         return "";
      }
   }

   static String method_34__String_10kvj7p() {
      return field_31;
   }

   private static String method_424__String_10kvj7p() {
      String var0 = Long.toString(ProcessHandle.current().pid());
      if (З == null) {
         return var0;
      } else {
         try {
            String var1 = п(З.resolve(西l).resolve(西о), 8192);

            for (String var5 : var1.split(西Ъ)) {
               if (var5.startsWith(西й)) {
                  String var6 = var5.substring(西Я.length()).trim();
                  if (!var6.isEmpty()) {
                     return var6;
                  }
               }
            }
         } catch (RuntimeException var7) {
         }

         return var0;
      }
   }

   static boolean Л(String var0) {
      return !method_5f1f__boolean() ? Files.isExecutable(Path.of(var0)) : З != null && Files.isRegularFile(п(var0));
   }

   static boolean method_5f1f__boolean() {
      return И;
   }

   private static Path method_435__Path_cmjjww() {
      if (!д) {
         Path var0 = Path.of(西Й);
         if (п(var0)) {
            return var0;
         }
      } else {
         Path var6 = Path.of(西Ф);
         if (п(var6)) {
            return var6;
         }
      }

      try {
         for (File var3 : File.listRoots()) {
            Path var4 = var3.toPath().resolve(西Ю);
            if (п(var4)) {
               return var4;
            }
         }
      } catch (RuntimeException var5) {
      }

      return null;
   }
}
