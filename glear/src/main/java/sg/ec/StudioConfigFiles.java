package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.minecraft.client.Minecraft;
public final class StudioConfigFiles {
   private static final int MAX_CONFIG_BYTES = 2097152;
   private static final String CONFIG_EXTENSION = new String(".conf");
   private static final String CONFIG_NAME_PATTERN = new String("[A-Za-z0-9][A-Za-z0-9_-]{0,63}\\.conf");
   private static final String INVALID_NAME_MESSAGE = new String("Имя CFG: латинские буквы, цифры, _ или -");
   private static final String ROOT_ENVIRONMENT_VARIABLE = new String("DimasikRoot");
   private static final String CLIENT_ROOT_DIRECTORY = new String("Dimas");
   private static final String CLIENT_DIRECTORY = new String("dimasik");
   private static final String CONFIGS_DIRECTORY = new String("configs");
   private static final String CUSTOM_DIRECTORY = new String("custom");
   private static final String INVALID_DIRECTORY_ERROR = new String("Invalid CFG directory");
   private static final String INVALID_PATH_ERROR = new String("Invalid CFG path");
   private static final String SYMLINK_ERROR = new String("Symbolic links are not accepted");
   private static final int READ_LIMIT_BYTES = 2097153;
   private static final int MAX_READ_BYTES = 2097152;
   private static final String CONFIG_TOO_LARGE_MESSAGE = new String("CFG превышает 2 МиБ");
   private static final long MAX_LISTED_CONFIGS = 128L;
   private static final String DELIVERY_ID_KEY = new String("id");
   private static final String CONFIG_ID_KEY = new String("config");
   private static final String FILENAME_KEY = new String("filename");
   private static final String REVISION_KEY = new String("revision");
   private static final String APPLY_PRESENT_KEY = new String("apply");
   private static final String APPLY_VALUE_KEY = new String("apply");
   private static final String SOURCE_KEY = new String("source");
   private static final String DELIVERY_ID_PATTERN = new String("[a-f0-9]{32}");
   private static final String CONFIG_ID_PATTERN = new String("[a-f0-9]{32}");
   private static final String INVALID_DELIVERY_ERROR = new String("Invalid CFG delivery");
   private static final int MAX_DELIVERY_BYTES = 2097152;
   private static final String DELIVERY_TOO_LARGE_ERROR = new String("CFG exceeds size limit");
   private static final String BACKUP_DIRECTORY = new String(".cloud-backups");
   private static final String INVALID_BACKUP_ERROR = new String("Invalid CFG backup directory");
   private static final String APPLY_EXTENSION = new String(".conf");
   private static final String CONFIG_FILE_DIRECTORY = new String("dimasik/configs/custom");
   private static final String APPLIED_STATE = new String("applied");
   private static final String APPLIED_MESSAGE = new String("CFG установлен и применён.");
   private static final String INSTALLED_MESSAGE = new String("CFG установлен. Примените его командой .cfg load.");
   private static final String INVALID_JSON_ERROR = new String("CFG должен содержать JSON-объект");
   private static final String TEMP_PREFIX = new String(".cloudcfg-");
   private static final String TEMP_SUFFIX = new String(".tmp");
   private static final String INVALID_TARGET_ERROR = new String("Invalid CFG target");
   private static final String LIST_NAME_PATTERN = new String("[A-Za-z0-9][A-Za-z0-9_-]{0,63}\\.conf");

   private static void validateJsonObject(String source) throws IOException {
      try {
         if (!JsonParser.parseString(source).isJsonObject()) {
            throw new IllegalArgumentException();
         }
      } catch (RuntimeException var2) {
         throw new IOException(INVALID_JSON_ERROR, var2);
      }
   }

   static Path getDirectory() {
      String configuredRoot = System.getenv(ROOT_ENVIRONMENT_VARIABLE);
      Path gameDirectory = configuredRoot == null ? Minecraft.getInstance().gameDirectory.toPath() : Path.of(configuredRoot + "\\\\");
      return gameDirectory.resolve(CLIENT_ROOT_DIRECTORY).resolve(CLIENT_DIRECTORY).resolve(CONFIGS_DIRECTORY).resolve(CUSTOM_DIRECTORY).normalize();
   }

   private static Path resolve(String name) throws IOException {
      String filename = normalizeName(name);
      Path directory = getDirectory();
      if (Files.isSymbolicLink(directory)) {
         throw new IOException(INVALID_DIRECTORY_ERROR);
      } else {
         Files.createDirectories(directory);
         Path file = directory.resolve(filename).normalize();
         if (!directory.equals(file.getParent())) {
            throw new IOException(INVALID_PATH_ERROR);
         } else if (Files.isSymbolicLink(file)) {
            throw new IOException(SYMLINK_ERROR);
         } else {
            return file;
         }
      }
   }

   private static void writeAtomically(Path target, String source) throws IOException {
      Path temporaryFile = Files.createTempFile(target.getParent(), TEMP_PREFIX, TEMP_SUFFIX);

      try {
         Files.writeString(temporaryFile, source, StandardCharsets.UTF_8);
         if (Files.isSymbolicLink(target)) {
            throw new IOException(INVALID_TARGET_ERROR);
         }

         try {
            Files.move(temporaryFile, target, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
         } catch (AtomicMoveNotSupportedException var7) {
            Files.move(temporaryFile, target, StandardCopyOption.REPLACE_EXISTING);
         }
      } finally {
         Files.deleteIfExists(temporaryFile);
      }
   }

   static JsonObject receive(JsonObject delivery) throws Exception {
      String deliveryId = delivery.get(DELIVERY_ID_KEY).getAsString();
      String configId = delivery.get(CONFIG_ID_KEY).getAsString();
      String filename = normalizeName(delivery.get(FILENAME_KEY).getAsString());
      long revision = delivery.get(REVISION_KEY).getAsLong();
      boolean apply = delivery.has(APPLY_PRESENT_KEY) && delivery.get(APPLY_VALUE_KEY).getAsBoolean();
      String source = delivery.get(SOURCE_KEY).getAsString();
      if (deliveryId.matches(DELIVERY_ID_PATTERN) && configId.matches(CONFIG_ID_PATTERN) && revision >= 1L) {
         if (source.getBytes(StandardCharsets.UTF_8).length > 2097152) {
            throw new IOException(DELIVERY_TOO_LARGE_ERROR);
         } else {
            validateJsonObject(source);
            Path file = resolve(filename);
            String previousSource = Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS) ? Files.readString(file, StandardCharsets.UTF_8) : null;
            if (previousSource != null && !previousSource.equals(source)) {
               Path backupDirectory = getDirectory().resolve(BACKUP_DIRECTORY);
               if (Files.isSymbolicLink(backupDirectory)) {
                  throw new IOException(INVALID_BACKUP_ERROR);
               }

               Files.createDirectories(backupDirectory);
               Files.copy(file, backupDirectory.resolve(filename + ".bak"), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);
            }

            if (!source.equals(previousSource)) {
               writeAtomically(file, source);
            }

            if (apply) {
               String configName = filename.substring(0, filename.length() - APPLY_EXTENSION.length());
               new ModuleConfigFile(CONFIG_FILE_DIRECTORY, configName).load();
            }

            return StudioScriptSync.result(
               deliveryId, APPLIED_STATE, apply ? Localization.translate(APPLIED_MESSAGE) : Localization.translate(INSTALLED_MESSAGE)
            );
         }
      } else {
         throw new IOException(INVALID_DELIVERY_ERROR);
      }
   }

   static List<String> list() {
      ArrayList filenames = new ArrayList();
      Path directory = getDirectory();
      if (Files.isDirectory(directory, LinkOption.NOFOLLOW_LINKS) && !Files.isSymbolicLink(directory)) {
         try (Stream<Path> files = Files.list(directory)) {
            files.filter(var0x -> Files.isRegularFile(var0x, LinkOption.NOFOLLOW_LINKS))
               .map(var0x -> var0x.getFileName().toString())
               .filter(var0x -> var0x.matches(LIST_NAME_PATTERN))
               .sorted(String.CASE_INSENSITIVE_ORDER)
               .limit(128L)
               .forEach(filenames::add);
         } catch (IOException var7) {
         }

         return filenames;
      } else {
         return filenames;
      }
   }

   static String read(String name) throws IOException {
      Path file = resolve(name);
      if (!Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)) {
         throw new IOException("CFG не найден: " + file.getFileName());
      } else {
         byte[] bytes;
         try (InputStream input = Files.newInputStream(file, LinkOption.NOFOLLOW_LINKS)) {
            bytes = input.readNBytes(2097153);
         }

         if (bytes.length > 2097152) {
            throw new IOException(CONFIG_TOO_LARGE_MESSAGE);
         } else {
            String source = new String(bytes, StandardCharsets.UTF_8);
            validateJsonObject(source);
            return source;
         }
      }
   }

   private StudioConfigFiles() {
   }

   static String normalizeName(String name) {
      String filename = name == null ? "" : name.trim();
      if (!filename.toLowerCase(Locale.ROOT).endsWith(CONFIG_EXTENSION)) {
         filename = filename + ".conf";
      }

      if (!filename.matches(CONFIG_NAME_PATTERN)) {
         throw new IllegalArgumentException(INVALID_NAME_MESSAGE);
      } else {
         return filename;
      }
   }
}
