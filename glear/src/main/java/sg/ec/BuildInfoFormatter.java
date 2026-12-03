package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Optional;
import java.util.jar.JarFile;
import java.util.jar.Manifest;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.Minecraft;
import offline.safety.LocalIdentity;

public final class BuildInfoFormatter {
   private static final String ху4 = new String("%02d:%02d:%02d");
   private static final String хуь = new String(" ");
   private static final long ав = 85L;
   private static final long аж = 0L;
   private static final long ащ = 0L;
   private static final long а7 = 0L;
   private static final long аl = 0L;
   private static final String фъ = null;
   private static final String хуи = new String(" ");
   private static final String ху诶 = new String("0123456789#@%&!?+-/\\");
   private static final String хуБ = new String("0123456789#@%&!?+-/\\");
   private static final String ху西 = new String("dimasik");
   private static String фЛ;
   private static long аЦ;
   private static final String хуК = new String("DEV");
   private static String фO;
   private static final long хуй = 16000000L;
   private static final long хуЯ = 1000000L;
   private static final long хуЦ = 1000L;
   private static final String ху弟 = new String(".jar");
   private static final long хуя = 3600L;
   private static final long ху5 = 60L;
   private static final long хуэ = 60L;
   private static final long ху2 = 60L;
   private static final long ху6 = 85L;
   private static final long ху8 = 5000L;
   private static final long хую = 5000L;
   private static final long хум = 50L;
   private static final String хуО = new String("Dimasik-Build-Date");
   private static final String хуВ = new String("DEV");
   private static final long хуе = 65L;
   private static final long хуМ = 1103515245L;
   private static final long хуч = 12345L;
   private static final long хуп = 2654435769L;
   private static final long хуЫ = 2147483647L;
   private static final String фЮ = "cracked by t.me/readysrs";
   private static final RuntimeMXBean З = ManagementFactory.getRuntimeMXBean();
   private static final long ао = (long)фЮ.length() * 85L;
   private static final long аЪ = (long)фЮ.length() * 50L;
   private static final long ай = ао + 5000L + аЪ + 400L;
   private static long аЯ = -1L;
   private static long а4 = -1L;
   private static final long хуЬ = -1L;
   private static final long хуУ = 85L;
   private static final long хуб = 50L;
   private static final long хуС = 5000L;
   private static final long худ = 400L;
   private static final long хуИ = -1L;
   private static final long ху9 = -1L;

   private BuildInfoFormatter() {
   }

   private static String Ф(int var0, int var1, long var2) {
      long var4 = var2 / 65L;
      StringBuilder var6 = new StringBuilder(var1);

      for (int var7 = 0; var7 < var1; var7++) {
         int var8 = var0 + var7;
         if (фЮ.charAt(var8) == ' ') {
            var6.append(' ');
         } else {
            long var9 = var4 * 1103515245L + (long)var8 * 12345L + 2654435769L & 2147483647L;
            var6.append(ху诶.charAt((int)(var9 % (long)хуБ.length())));
         }
      }

      return var6.toString();
   }

   public static String 必ж() {
      return фЮ;
   }

   private static String 必Й() {
      long var0 = З.getUptime() / 1000L;
      if (var0 != а4) {
         фO = String.format(Locale.ROOT, ху4, var0 / 3600L, var0 / 60L % 60L, var0 % 60L);
         а4 = var0;
      }

      return фO;
   }

   public static String ф(long var0) {
      long var2 = Math.max(0L, var0) % ай;
      if (var2 < ао) {
         int var8 = (int)(var2 / 85L);
         int var5 = Math.min(3, фЮ.length() - var8);
         return фЮ.substring(0, var8) + Ф(var8, var5, var2);
      } else {
         var2 -= ао;
         if (var2 < 5000L) {
            return фЮ;
         } else {
            var2 -= 5000L;
            if (var2 < аЪ) {
               int var4 = Math.max(0, фЮ.length() - 1 - (int)(var2 / 50L));
               return var4 == 0 ? хуь : фЮ.substring(0, var4 - 1) + Ф(var4 - 1, 1, var2);
            } else {
               return хуи;
            }
         }
      }
   }

   public static void я诶() {
      аЯ = -1L;
      фЛ = null;
      аЦ = 0L;
   }

   private static String 必А() {
      try {
         Optional var0 = FabricLoader.getInstance().getModContainer(ху西);
         if (var0.isEmpty()) {
            return хуК;
         } else {
            for (Path var2 : ((ModContainer)var0.get()).getOrigin().getPaths()) {
               if (Files.isRegularFile(var2) && var2.toString().endsWith(ху弟)) {
                  try (JarFile var3 = new JarFile(var2.toFile())) {
                     Manifest var4 = var3.getManifest();
                     if (var4 != null) {
                        String var5 = var4.getMainAttributes().getValue(хуО);
                        if (var5 != null && !var5.isBlank()) {
                           return var5.strip();
                        }
                     }
                  }
               }
            }

            return хуВ;
         }
      } catch (Exception var9) {
         return хуВ;
      }
   }

   public static void ъ(Minecraft var0) {
      if (UnhookState.诶Б()) {
         я诶();
      } else if (var0 != null && var0.getWindow() != null) {
         long var1 = System.nanoTime();
         if (var1 >= аЦ) {
            аЦ = var1 + 16000000L;
            if (аЯ < 0L) {
               аЯ = var1;
            }

            String var5 = фЮ;
            if (!var5.equals(фЛ)) {
               var0.getWindow().setTitle(var5);
               фЛ = var5;
            }
         }
      }
   }
}
