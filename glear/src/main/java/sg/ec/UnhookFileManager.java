package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.Minecraft;

public final class UnhookFileManager {
   private static final String ЩЙ = "Sk3dGuardNew";
   private static final String ЩФ = null;
   private static final String ЩЮ = null;
   private static final String Щъ = null;
   private static final String ЩЛ = null;
   private static final String ЩO = null;
   private static final String ЩТ = null;
   private static final String ЩЧ = null;
   private static final String Зщ2 = new String(".");
   private static final String Зщ6 = new String(".");
   private final List<UnhookFileManager.HiddenFile> д = new ArrayList<>();
   private final List<UnhookFileManager.FileFlags> И = new ArrayList<>();
   private final Map<Path, List<String>> field_31 = new LinkedHashMap<>();
   private Path л;
   private Path Д;
   private boolean НЕ;
   private static final String Зщ8 = new String("Dimas");
   private static final String Зщю = new String("mods");
   private static final String Зщм = new String("command_history.txt");
   private static final String Зщь = new String("options.txt");
   private static final String Зщи = new String("dimasik");
   private static final String Зще = new String("ragerik");
   private static final String ЗщМ = new String("dimasclient");
   private static final String Зщч = new String("resourcepacks");
   private static final String Зщп = new String("Dimas");
   private static final String ЗщЫ = new String("APPDATA");
   private static final String Зщ诶 = new String(".minecraft");
   private static final String ЗщБ = new String("Minecraft");
   private static final String Зщ西 = new String("WINEPREFIX");
   private static final String ЗщК = new String("STEAM_COMPAT_DATA_PATH");
   private static final String Зщ弟 = new String("pfx");
   private static final String ЗщО = new String("user.home");
   private static final String ЗщВ = new String(".minecraft");
   private static final String ЗщЬ = new String(".wine");
   private static final String ЗщУ = new String(".minecraft");
   private static final String Зщб = new String(".minecraft");
   private static final String ЗщС = new String("drive_c");
   private static final String Зщд = new String("users");
   private static final String ЗщИ = new String("steamuser");
   private static final String Зщ9 = new String("AppData");
   private static final String Зщк = new String("Roaming");
   private static final String Зщ3 = new String(".minecraft");
   private static final String Зщ衣 = new String("user.name");
   private static final String ЗщХ = new String("AppData");
   private static final String Зщ1 = new String("Roaming");
   private static final String Зщн = new String(".minecraft");
   private static final String Зщ_ = new String("AppData");
   private static final String Зщ0 = new String("Roaming");
   private static final String Зщу = new String(".minecraft");
   private static final String ЗщI = new String("Sk3dGuardNew");
   private static final String Зщы = new String("DimasikRoot");
   private static final String Зщш = new String("WINEPREFIX");
   private static final String Зщц = new String("drive_c");
   private static final String З7Е = new String("STEAM_COMPAT_DATA_PATH");
   private static final String З7З = new String("pfx");
   private static final String З7Н = new String("drive_c");
   private static final String З7Щ = new String("user.home");
   private static final String З7а = new String(".wine");
   private static final String З7с = new String("drive_c");
   private static final String З7х = new String("/");
   private static final String З7必 = new String(".steam/steam/steamapps/compatdata");
   private static final String З7П = new String(".local/share/Steam/steamapps/compatdata");
   private static final String З7ф = new String("pfx");
   private static final String З7л = new String("drive_c");
   private static final String З7Д = new String("resourcepacks");
   private static final String З7Ш = new String("mods");
   private static final String З7Р = new String(".jar");
   private static final String З7з = new String(".zip");
   private static final String З7р = new String("pack.mcmeta");
   private static final String З7Г = new String("fabric.mod.json");
   private static final String З7т = new String("quilt.mod.json");
   private static final String З7А = new String("META-INF");
   private static final String З7г = new String("mods.toml");
   private static final String З7Ж = new String("META-INF");
   private static final String З7Э = new String("neoforge.mods.toml");
   private static final String З7Й = new String("fabric.mod.json");
   private static final String З7Ф = new String("quilt.mod.json");
   private static final String З7Ю = new String("META-INF/mods.toml");
   private static final String З7ъ = new String("META-INF/neoforge.mods.toml");
   private static final String З7Л = new String("pack.mcmeta");
   private static final String З7O = new String(".");
   private static final String З7Т = new String("Unable to write the unhook attribute journal");
   private static final String З7Ч = new String("unhook-attributes-*.journal");
   private static final String З7в = new String("unhook-attributes-");
   private static final String З7ж = new String(".journal");
   private static final String З7щ = new String("dimasik.unhook.journal-dir");
   private static final String З77 = new String("APPDATA");
   private static final String З7l = new String("user.home");
   private static final String З7о = new String(".");
   private static final String З7Ъ = new String(".dimasik");
   private static final String З7й = new String("#");
   private static final String З7Я = new String("\t");
   private static final String З7Ц = new String("1");
   private static final String З74 = new String("1");
   private static final String З7я = new String("# dimasik unhook dos attributes v1");
   private static final String З75 = new String("1");
   private static final String З7э = new String("0");
   private static final String З72 = new String("1");
   private static final String З76 = new String("0");
   private static final String З78 = new String("DOS attributes are unavailable");
   private static final String З7ю = new String("WINEPREFIX");
   private static final String З7м = new String("STEAM_COMPAT_DATA_PATH");
   private static final String З7ь = new String("os.name");
   private static final String З7и = new String("win");
   private static final String З7е = new String("run");
   private static final String З7М = new String("/ideaprojects/");
   private static final String З7ч = new String("/projects/");
   private static final String З7п = new String("/src/");
   private static final String З7Ы = new String("build.gradle");
   private static final String З7诶 = new String("settings.gradle");
   private static final String З7Б = new String("resourcepacks");
   private static final String З7西 = new String("mods");
   private static final String З7К = new String("client.jar");
   private static final String З7弟 = new String("loader.jar");
   private static final String З7О = new String("baritone.jar");
   private static final Logger Н = System.getLogger(UnhookFileManager.class.getName());
   private static final Set<String> ъ = Set.of(З7К, З7弟, З7О);

   private static Path method_441__Path_cmjjww(Path var0) {
      return var0 == null ? null : var0.toAbsolutePath().normalize();
   }

   private static boolean method_32(Path var0) {
      Path var1 = method_441__Path_cmjjww(var0);
      if (var1 == null) {
         return false;
      } else {
         Path var2 = var1.getFileName();
         if (var2 != null && З7е.equalsIgnoreCase(var2.toString())) {
            String var3 = var1.toString().replace('\\', '/').toLowerCase(Locale.ROOT);
            return var3.contains(З7М)
               || var3.contains(З7ч)
               || var3.contains(З7п)
               || Files.exists(var1.getParent() == null ? var1 : var1.getParent().resolve(З7Ы))
               || Files.exists(var1.getParent() == null ? var1 : var1.getParent().resolve(З7诶));
         } else {
            return false;
         }
      }
   }

   private static void н(Set<Path> var0, Path var1, String var2) {
      for (Path var5 : List.of(var1.resolve(З7必), var1.resolve(З7П))) {
         if (Files.isDirectory(var5)) {
            try (DirectoryStream<Path> var6 = Files.newDirectoryStream(var5)) {
               for (Path var8 : var6) {
                  Path var9 = var8.resolve(З7ф).resolve(З7л).resolve(var2);
                  if (Files.isDirectory(var9)) {
                     var0.add(var9);
                  }
               }
            } catch (IOException var11) {
            }
         }
      }
   }

   private static List<UnhookFileManager.FileFlags> method_43d__List_1wvunsu(Path var0) {
      if (!Files.isRegularFile(var0)) {
         return List.of();
      } else {
         ArrayList var1 = new ArrayList();

         try {
            for (String var3 : Files.readAllLines(var0, StandardCharsets.UTF_8)) {
               if (!var3.isBlank() && !var3.startsWith(З7й)) {
                  String[] var4 = var3.split(З7Я, -1);
                  if (var4.length == 3) {
                     Path var5;
                     try {
                        var5 = Path.of(var4[0]);
                     } catch (RuntimeException var7) {
                        continue;
                     }

                     var1.add(new UnhookFileManager.FileFlags(var5, З7Ц.equals(var4[1]), З74.equals(var4[2])));
                  }
               }
            }

            return var1;
         } catch (RuntimeException | IOException var8) {
            Н.log(Level.WARNING, "Failed to read unhook attribute journal " + var0, var8);
            return List.of();
         }
      }
   }

   private void н(Path var1, BooleanSupplier var2, List<UnhookFileManager.FileFlags> var3) {
      if (!var2.getAsBoolean() && Files.isDirectory(var1)) {
         try (Stream<Path> var4 = Files.walk(var1)) {
            Iterator<Path> var5 = var4.iterator();

            while (!var2.getAsBoolean() && var5.hasNext()) {
               UnhookFileManager.FileFlags var6 = method_43d__M6SP9k0g4t7HFY2Q_WieJBtPwCNrflevv_1dfa2sk(var5.next());
               if (var6 != null) {
                  var3.add(var6);
               }
            }
         } catch (IOException var9) {
         }
      }
   }

   private static Path ж(String var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1 != null && var1.gameDirectory != null) {
         for (Path var2 = method_441__Path_cmjjww(var1.gameDirectory.toPath()); var2 != null; var2 = var2.getParent()) {
            Path var3 = var2.getFileName();
            if (var3 != null && var0.equalsIgnoreCase(var3.toString())) {
               return var2;
            }
         }
      }

      LinkedHashSet<Path> var10 = new LinkedHashSet<>();
      String var11 = System.getenv(Зщы);
      if (var11 != null && !var11.isBlank()) {
         var10.add(Path.of(var11 + "\\" + var0));
      }

      if (УБ()) {
         var10.add(Path.of("C:\\" + var0));
      }

      String var4 = System.getenv(Зщш);
      if (var4 != null && !var4.isBlank()) {
         var10.add(Path.of(var4).resolve(Зщц).resolve(var0));
      }

      String var5 = System.getenv(З7Е);
      if (var5 != null && !var5.isBlank()) {
         var10.add(Path.of(var5).resolve(З7З).resolve(З7Н).resolve(var0));
      }

      String var6 = System.getProperty(З7Щ);
      if (var6 != null && !var6.isBlank()) {
         Path var7 = Path.of(var6);
         var10.add(var7.resolve(var0));
         var10.add(var7.resolve(З7а).resolve(З7с).resolve(var0));
         н(var10, var7, var0);
      }

      var10.add(Path.of(З7х).resolve(var0));

      for (Path var8 : var10) {
         Path var9 = method_441__Path_cmjjww(var8);
         if (var9 != null && Files.isDirectory(var9)) {
            return var9;
         }
      }

      return null;
   }

   private static boolean н(Path var0, List<UnhookFileManager.FileFlags> var1) {
      try {
         Path var2 = var0.getParent();
         if (var2 != null) {
            Files.createDirectories(var2);
         }

         ArrayList var3 = new ArrayList(var1.size() + 1);
         var3.add(З7я);

         for (UnhookFileManager.FileFlags var5 : var1) {
            var3.add(var5.path() + "\t" + (var5.hidden() ? З75 : З7э) + "\t" + (var5.system() ? З72 : З76));
         }

         Path var8 = var0.resolveSibling(var0.getFileName() + ".tmp");
         Files.write(var8, var3, StandardCharsets.UTF_8);

         try {
            Files.move(var8, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var61) {
            Files.move(var8, var0, StandardCopyOption.REPLACE_EXISTING);
         }

         return Files.isRegularFile(var0);
      } catch (RuntimeException | IOException var71) {
         Н.log(Level.WARNING, "Failed to write unhook attribute journal " + var0, var71);
         return false;
      }
   }

   private static void method_441__void(Path var0) {
      try {
         Files.deleteIfExists(var0);
      } catch (RuntimeException | IOException var2) {
         Н.log(Level.WARNING, "Failed to delete unhook attribute journal " + var0, var2);
      }
   }

   private static void У(Path var0, Path var1, BooleanSupplier var2) {
      try (DirectoryStream<Path> var3 = Files.newDirectoryStream(var0)) {
         for (Path var5 : var3) {
            if (var2.getAsBoolean()) {
               return;
            }

            method_423__void(var5, var1.resolve(var5.getFileName()));
         }
      } catch (IOException var8) {
      }
   }

   private static void method_43d__void(Set<Path> var0, String var1) {
      if (var1 != null && !var1.isBlank()) {
         Path var2 = Path.of(var1).resolve(ЗщС).resolve(Зщд);
         var0.add(var2.resolve(ЗщИ).resolve(Зщ9).resolve(Зщк).resolve(Зщ3));
         String var3 = System.getProperty(Зщ衣);
         if (var3 != null && !var3.isBlank()) {
            var0.add(var2.resolve(var3).resolve(ЗщХ).resolve(Зщ1).resolve(Зщн));
         }

         if (Files.isDirectory(var2)) {
            try (DirectoryStream<Path> var4 = Files.newDirectoryStream(var2)) {
               for (Path var6 : var4) {
                  if (Files.isDirectory(var6)) {
                     var0.add(var6.resolve(Зщ_).resolve(Зщ0).resolve(Зщу));
                  }
               }
            } catch (IOException var9) {
            }
         }
      }
   }

   private static boolean Б(Path var0) {
      return Files.isRegularFile(var0.resolve(З7р));
   }

   private static boolean ы(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT);
      return var1.contains(Зщи) || var1.contains(Зще) || var1.contains(ЗщМ);
   }

   private static Path method_44a__Path_cmjjww() {
      return method_42a__Path_cmjjww().resolve("unhook-attributes-" + ProcessHandle.current().pid() + ".journal");
   }

   public static Path method_432__Path_cmjjww() {
      return method_436__Path_cmjjww(method_424__Path_cmjjww());
   }

   private static boolean П(Path var0) {
      return н(var0, З7Й, З7Ф, З7Ю, З7ъ);
   }

   private void н(Path var1, Path var2, BooleanSupplier var3) {
      if (!var3.getAsBoolean()) {
         Path var4 = var2.resolve(З7Д);
         Path var5 = var2.resolve(З7Ш);

         try {
            Files.createDirectories(var4);
            Files.createDirectories(var5);
         } catch (IOException var15) {
            return;
         }

         HashSet var6 = new HashSet();

         try (Stream<Path> var7 = Files.walk(var1)) {
            var7.takeWhile(var1x -> !var3.getAsBoolean()).filter(var0 -> Files.isDirectory(var0)).forEach(var5xx -> {
               Path var6x = var5xx.getFileName();
               if (var6x != null && !var5xx.equals(var1)) {
                  String var7x = var6x.toString().toLowerCase(Locale.ROOT);
                  Path var8x;
                  if (З7Б.equals(var7x)) {
                     var8x = var4;
                  } else {
                     if (!З7西.equals(var7x)) {
                        return;
                     }

                     var8x = var5;
                  }

                  var6.add(method_441__Path_cmjjww(var5xx));
                  У(var5xx, var8x, var3);
               }
            });
         } catch (IOException var19) {
         }

         List<Path> var20;
         try (Stream<Path> var8 = Files.walk(var1)) {
            var20 = var8.takeWhile(var1x -> !var3.getAsBoolean())
               .filter(var1xx -> !var1xx.equals(var1))
               .sorted(Comparator.comparingInt(Path::getNameCount))
               .toList();
         } catch (IOException var17) {
            return;
         }

         HashSet var21 = new HashSet();

         for (Path var10 : var20) {
            if (var3.getAsBoolean()) {
               return;
            }

            Path var11 = method_441__Path_cmjjww(var10);
            if (var11 != null && !н(var11, var6) && !н(var11, var21)) {
               if (Files.isDirectory(var10)) {
                  if (Б(var10)) {
                     method_423__void(var10, var4.resolve(var10.getFileName()));
                     var21.add(var11);
                  } else if (б(var10)) {
                     method_423__void(var10, var5.resolve(var10.getFileName()));
                     var21.add(var11);
                  }
               } else if (Files.isRegularFile(var10)) {
                  String var12 = var10.getFileName().toString().toLowerCase(Locale.ROOT);
                  if (var12.endsWith(З7Р) && П(var10)) {
                     method_423__void(var10, var5.resolve(var10.getFileName()));
                  } else if (var12.endsWith(З7з) && ш(var10)) {
                     method_423__void(var10, var4.resolve(var10.getFileName()));
                  }
               }
            }
         }
      }
   }

   private static boolean method_38(Path var0) {
      String var1 = var0.getFileName().toString();
      int var2 = З7в.length();
      int var3 = var1.length() - З7ж.length();
      if (var2 >= var3) {
         return false;
      } else {
         long var4;
         try {
            var4 = Long.parseLong(var1.substring(var2, var3));
         } catch (NumberFormatException var7) {
            return false;
         }

         return var4 == ProcessHandle.current().pid() ? false : ProcessHandle.of(var4).map(ProcessHandle::isAlive).orElse(false);
      }
   }

   public synchronized void ж(BooleanSupplier var1) {
      this.н(var1, Зщ6);
   }

   private static Path method_424__Path_cmjjww() {
      return ж(ЗщI);
   }

   private static UnhookFileManager.FileFlags method_43d__M6SP9k0g4t7HFY2Q_WieJBtPwCNrflevv_1dfa2sk(Path var0) {
      DosFileAttributeView var1 = Files.getFileAttributeView(var0, DosFileAttributeView.class, LinkOption.NOFOLLOW_LINKS);
      if (var1 == null) {
         return null;
      } else {
         try {
            DosFileAttributes var2 = var1.readAttributes();
            return new UnhookFileManager.FileFlags(var0, var2.isHidden(), var2.isSystem());
         } catch (IOException var31) {
            return null;
         }
      }
   }

   public synchronized void ж4() {
      RuntimeException var1 = null;

      try {
         this.сн();
      } catch (RuntimeException var3) {
         var1 = var3;
      }

      try {
         this.сц();
      } catch (RuntimeException var5) {
         if (var1 == null) {
            var1 = var5;
         }
      }

      try {
         this.сУ();
      } catch (RuntimeException var4) {
         if (var1 == null) {
            var1 = var4;
         }
      }

      this.НЕ = false;
      this.л = null;
      this.Д = null;
      if (var1 != null) {
         throw var1;
      }
   }

   private static Path method_42a__Path_cmjjww() {
      String var0 = System.getProperty(З7щ);
      if (var0 != null && !var0.isBlank()) {
         return Path.of(var0);
      } else {
         String var1 = System.getenv(З77);
         Path var2 = var1 != null && !var1.isBlank() ? Path.of(var1) : Path.of(System.getProperty(З7l, З7о));
         return var2.resolve(З7Ъ);
      }
   }

   private static boolean Ь(String var0) {
      String var1 = System.getenv(var0);
      return var1 != null && !var1.isBlank();
   }

   private static boolean н(Path var0, Path var1) {
      Path var2 = method_441__Path_cmjjww(var0);
      Path var3 = method_441__Path_cmjjww(var1);
      return var2 != null && var3 != null && var2.startsWith(var3);
   }

   private void сУ() {
      LinkedHashMap<Path, UnhookFileManager.FileFlags> var1 = new LinkedHashMap<>();

      for (UnhookFileManager.FileFlags var3 : method_33__List_1wvunsu()) {
         var1.put(var3.path(), var3);
      }

      for (UnhookFileManager.FileFlags var10 : this.И) {
         var1.put(var10.path(), var10);
      }

      this.И.clear();
      ArrayList var9 = new ArrayList();
      String var11 = null;

      for (UnhookFileManager.FileFlags var5 : var1.values()) {
         if (Files.exists(var5.path(), LinkOption.NOFOLLOW_LINKS)) {
            try {
               н(var5.path(), var5.hidden(), var5.system());
            } catch (RuntimeException | IOException var7) {
               var9.add(var5);
               if (var11 == null) {
                  var11 = var5.path() + " (" + var7.getMessage() + ")";
               }

               Н.log(Level.WARNING, "Failed to restore attributes of " + var5.path(), var7);
            }
         }
      }

      if (var9.isEmpty()) {
         method_441__void(method_44a__Path_cmjjww());
      } else {
         н(method_44a__Path_cmjjww(), var9);
         throw new UncheckedIOException("Failed to restore attributes of " + var9.size() + " path(s), first: " + var11, new IOException(var11));
      }
   }

   private static String method_41a__String_10kvj7p(String var0) {
      int var1 = var0.indexOf(58);
      return var1 < 0 ? var0 : var0.substring(0, var1);
   }

   private static boolean н(Path var0, Set<Path> var1) {
      for (Path var3 : var1) {
         if (н(var0, var3)) {
            return true;
         }
      }

      return false;
   }

   private void Э(Path var1, BooleanSupplier var2) {
      if (!var2.getAsBoolean()) {
         List<Path> var3;
         try (Stream<Path> var4 = Files.walk(var1)) {
            var3 = var4.takeWhile(var1x -> !var2.getAsBoolean()).sorted(Comparator.comparingInt(Path::getNameCount).reversed()).toList();
         } catch (IOException var121) {
            return;
         }

         for (Path var5 : var3) {
            if (var2.getAsBoolean()) {
               return;
            }

            Path var6 = var5.getFileName();
            if (var6 != null && !var6.toString().startsWith(З7O)) {
               Path var7 = var5.resolveSibling("." + var6);
               if (Files.exists(var7, LinkOption.NOFOLLOW_LINKS)) {
                  var7 = var5.resolveSibling(".unhook-" + UUID.randomUUID().toString().substring(0, 8) + "-" + var6);
               }

               try {
                  Files.move(var5, var7);
                  this.д.add(new UnhookFileManager.HiddenFile(var5, var7));
               } catch (IOException var10) {
               }
            }
         }
      }
   }

   private static boolean УИ() {
      return !УБ() ? true : Ь(З7ю) || Ь(З7м);
   }

   private void сн() {
      for (int var1 = this.д.size() - 1; var1 >= 0; var1--) {
         UnhookFileManager.HiddenFile var2 = this.д.get(var1);
         if (!Files.exists(var2.hidden(), LinkOption.NOFOLLOW_LINKS)) {
            this.д.remove(var1);
         } else {
            try {
               if (Files.exists(var2.original(), LinkOption.NOFOLLOW_LINKS)) {
                  throw new IOException("Original path is occupied: " + var2.original());
               }

               Files.move(var2.hidden(), var2.original());
               this.д.remove(var1);
            } catch (IOException var4) {
               throw new UncheckedIOException("Failed to restore " + var2.original(), var4);
            }
         }
      }
   }

   private static List<UnhookFileManager.FileFlags> method_33__List_1wvunsu() {
      return method_43d__List_1wvunsu(method_44a__Path_cmjjww());
   }

   private static boolean б(Path var0) {
      return Files.isRegularFile(var0.resolve(З7Г))
         || Files.isRegularFile(var0.resolve(З7т))
         || Files.isRegularFile(var0.resolve(З7А).resolve(З7г))
         || Files.isRegularFile(var0.resolve(З7Ж).resolve(З7Э));
   }

   private static void У(Path var0, BooleanSupplier var1, List<UnhookFileManager.FileFlags> var2) {
      if (!var1.getAsBoolean() && Files.isDirectory(var0)) {
         try (DirectoryStream<Path> var3 = Files.newDirectoryStream(var0)) {
            for (Path var5 : var3) {
               if (var1.getAsBoolean()) {
                  return;
               }

               Path var6 = var5.getFileName();
               if (var6 != null && ъ.contains(var6.toString().toLowerCase(Locale.ROOT))) {
                  UnhookFileManager.FileFlags var7 = method_43d__M6SP9k0g4t7HFY2Q_WieJBtPwCNrflevv_1dfa2sk(var5);
                  if (var7 != null) {
                     var2.add(var7);
                  }
               }
            }
         } catch (IOException var10) {
         }
      }
   }

   private static void н(Path var0, boolean var1, boolean var2) throws IOException {
      DosFileAttributeView var3 = Files.getFileAttributeView(var0, DosFileAttributeView.class, LinkOption.NOFOLLOW_LINKS);
      if (var3 == null) {
         throw new IOException(З78);
      } else {
         var3.setHidden(var1);
         var3.setSystem(var2);
      }
   }

   public static Path method_37__Path_cmjjww() {
      Path var0 = method_432__Path_cmjjww();
      if (var0 == null) {
         return null;
      } else {
         Path var1 = var0.resolve(Зщч);

         try {
            Files.createDirectories(var1);
         } catch (IOException var3) {
         }

         return var1;
      }
   }

   private static void method_423__void(Path var0, Path var1) {
      if (!Files.exists(var1, LinkOption.NOFOLLOW_LINKS)) {
         try {
            if (Files.isDirectory(var0, LinkOption.NOFOLLOW_LINKS)) {
               Files.createDirectory(var1);

               try (DirectoryStream<Path> var2 = Files.newDirectoryStream(var0)) {
                  for (Path var4 : var2) {
                     method_423__void(var4, var1.resolve(var4.getFileName()));
                  }
               }
            } else if (Files.isRegularFile(var0, LinkOption.NOFOLLOW_LINKS)) {
               Files.copy(var0, var1);
            }
         } catch (IOException var7) {
         }
      }
   }

   static void сЭ() {
      Path var0 = method_42a__Path_cmjjww();
      if (Files.isDirectory(var0)) {
         ArrayList<Path> var1 = new ArrayList<>();

         try (DirectoryStream<Path> var2 = Files.newDirectoryStream(var0, З7Ч)) {
            for (Path var4 : var2) {
               var1.add(var4);
            }
         } catch (IOException var111) {
            Н.log(Level.WARNING, "Failed to list unhook attribute journals in " + var0, var111);
            return;
         }

         for (Path var13 : var1) {
            if (!method_38(var13)) {
               ArrayList var14 = new ArrayList();

               for (UnhookFileManager.FileFlags var6 : method_43d__List_1wvunsu(var13)) {
                  if (Files.exists(var6.path(), LinkOption.NOFOLLOW_LINKS)) {
                     try {
                        н(var6.path(), var6.hidden(), var6.system());
                     } catch (RuntimeException | IOException var9) {
                        var14.add(var6);
                        Н.log(Level.WARNING, "Failed to restore attributes left by an interrupted unhook: " + var6.path(), var9);
                     }
                  }
               }

               if (var14.isEmpty()) {
                  method_441__void(var13);
               } else {
                  н(var13, var14);
               }
            }
         }
      }
   }

   private static boolean УБ() {
      return System.getProperty(З7ь, "").toLowerCase(Locale.ROOT).contains(З7и);
   }

   public synchronized void н(BooleanSupplier var1, String var2) {
      if (!this.НЕ && !var1.getAsBoolean()) {
         сЭ();
         this.л = method_424__Path_cmjjww();
         this.Д = ж(Зщ8);
         Path var3 = method_436__Path_cmjjww(this.л);
         Path var4 = method_31();
         this.д.clear();
         this.И.clear();
         this.field_31.clear();
         UnhookLogRedactor.э(var4, var1);
         this.с(var4, var2);
         this.method_436__void(var4);
         if (var3 != null && !var3.equals(var4)) {
            UnhookLogRedactor.э(var3, var1);
            this.с(var3, var2);
            this.method_436__void(var3);
         }

         if (this.л != null && Files.isDirectory(this.л) && var3 != null) {
            this.н(this.л, var3, var1);
         }

         if (УИ()) {
            if (this.л != null && Files.isDirectory(this.л)) {
               this.Э(this.л, var1);
            }

            if (this.Д != null && Files.isDirectory(this.Д)) {
               this.Э(this.Д, var1);
            }
         } else {
            ArrayList var5 = new ArrayList();
            if (this.л != null) {
               this.н(this.л, var1, var5);
            }

            if (this.Д != null) {
               this.н(this.Д, var1, var5);
            }

            if (var3 != null) {
               У(var3.resolve(Зщю), var1, var5);
            }

            this.н(var5, var1);
         }

         this.НЕ = !this.д.isEmpty() || !this.И.isEmpty() || !this.field_31.isEmpty();
      }
   }

   private void н(List<UnhookFileManager.FileFlags> var1, BooleanSupplier var2) {
      if (!var1.isEmpty() && !var2.getAsBoolean()) {
         LinkedHashMap var3 = new LinkedHashMap();

         for (UnhookFileManager.FileFlags var5 : method_33__List_1wvunsu()) {
            var3.put(var5.path(), var5);
         }

         for (UnhookFileManager.FileFlags var10 : var1) {
            var3.put(var10.path(), var10);
         }

         if (!н(method_44a__Path_cmjjww(), new ArrayList<>(var3.values()))) {
            throw new UncheckedIOException(new IOException(З7Т));
         }

         for (UnhookFileManager.FileFlags var11 : var1) {
            if (var2.getAsBoolean()) {
               return;
            }

            try {
               н(var11.path(), true, true);
               this.И.add(var11);
            } catch (RuntimeException | IOException var7) {
               Н.log(Level.DEBUG, "Failed to hide " + var11.path(), var7);
            }
         }
      }
   }

   private static boolean н(Path var0, String... var1) {
      try (ZipFile var2 = new ZipFile(var0.toFile())) {
         for (String var6 : var1) {
            ZipEntry var7 = var2.getEntry(var6);
            if (var7 != null) {
               return true;
            }
         }

         return false;
      } catch (IOException var11) {
         return false;
      }
   }

   private void с(Path var1, String var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         Path var3 = var1.resolve(Зщм);
         if (Files.isRegularFile(var3)) {
            try {
               List<String> var4 = Files.readAllLines(var3);
               List<String> var5 = var4.stream().filter(var1x -> !var1x.stripLeading().startsWith(var2)).toList();
               if (var5.size() != var4.size()) {
                  Files.write(var3, var5);
               }
            } catch (IOException var6) {
            }
         }
      }
   }

   private void сц() {
      for (Entry<Path, List<String>> var2 : this.field_31.entrySet()) {
         Path var3 = var2.getKey();

         try {
            ArrayList<String> var4 = Files.isRegularFile(var3) ? new ArrayList<>(Files.readAllLines(var3)) : new ArrayList<>();
            HashSet<String> var5 = new HashSet<>();

            for (String var7 : var2.getValue()) {
               var5.add(method_41a__String_10kvj7p(var7));
            }

            var4.removeIf(var1 -> var5.contains(method_41a__String_10kvj7p(var1)));
            var4.addAll(var2.getValue());
            Files.write(var3, var4);
         } catch (IOException var8) {
         }
      }

      this.field_31.clear();
   }

   public synchronized void жД() {
      this.н(() -> false, Зщ2);
   }

   private void method_436__void(Path var1) {
      if (var1 != null) {
         Path var2 = var1.resolve(Зщь);
         if (Files.isRegularFile(var2) && !this.field_31.containsKey(var2)) {
            try {
               List<String> var3 = Files.readAllLines(var2);
               List<String> var4 = var3.stream().filter(UnhookFileManager::ы).toList();
               if (var4.isEmpty()) {
                  return;
               }

               this.field_31.put(var2, var4);
               Files.write(var2, var3.stream().filter(var0 -> !ы(var0)).toList());
            } catch (IOException var5) {
            }
         }
      }
   }

   private static Path method_31() {
      Minecraft var0 = Minecraft.getInstance();
      return var0 != null && var0.gameDirectory != null ? method_441__Path_cmjjww(var0.gameDirectory.toPath()) : null;
   }

   private static boolean ш(Path var0) {
      return н(var0, З7Л);
   }

   private static Path method_436__Path_cmjjww(Path var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (var1 != null && var1.gameDirectory != null) {
         Path var2 = method_441__Path_cmjjww(var1.gameDirectory.toPath());
         Path var3 = ж(Зщп);
         if (!н(var2, var0) && !н(var2, var3) && !method_32(var2)) {
            return var2;
         }
      }

      LinkedHashSet<Path> var9 = new LinkedHashSet<>();
      String var10 = System.getenv(ЗщЫ);
      if (var10 != null && !var10.isBlank()) {
         var9.add(Path.of(var10).resolve(Зщ诶));
         var9.add(Path.of(var10).resolve(ЗщБ));
      }

      method_43d__void(var9, System.getenv(Зщ西));
      String var4 = System.getenv(ЗщК);
      if (var4 != null && !var4.isBlank()) {
         method_43d__void(var9, Path.of(var4).resolve(Зщ弟).toString());
      }

      String var5 = System.getProperty(ЗщО);
      if (var5 != null && !var5.isBlank()) {
         Path var6 = Path.of(var5);
         var9.add(var6.resolve(ЗщВ));
         method_43d__void(var9, var6.resolve(ЗщЬ).toString());
      }

      for (Path var7 : var9) {
         Path var8 = method_441__Path_cmjjww(var7);
         if (var8 != null && !н(var8, var0) && Files.isDirectory(var8)) {
            return var8;
         }
      }

      if (var10 != null && !var10.isBlank()) {
         Path var12 = method_441__Path_cmjjww(Path.of(var10).resolve(ЗщУ));
         if (!н(var12, var0)) {
            return var12;
         }
      }

      if (var5 != null && !var5.isBlank()) {
         Path var13 = method_441__Path_cmjjww(Path.of(var5).resolve(Зщб));
         if (!н(var13, var0)) {
            return var13;
         }
      }

      return null;
   }

   private static record FileFlags(Path path, boolean hidden, boolean system) {
   }

   private static record HiddenFile(Path original, Path hidden) {
   }
}
