package sg.ec.measure;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;

/**
 * One bypass-test session on disk.
 *
 * <p>A session is a folder holding a single {@code session.log} that every attempt appends to, so a
 * whole series of runs stays in one place instead of becoming a pile of disconnected notes. The log
 * is line-oriented rather than JSON: it has to stay readable in a text editor while comparing an
 * attempt against the console, and a single corrupted byte should not take the rest with it.
 *
 * <p>Layout under {@code <game dir>/Dimasik/bypac/<session>/}:
 * <ul>
 *   <li>{@code session.log} - attempts, flags, settings and per-tick samples;</li>
 *   <li>{@code meta.json} - session name, creation time and attempt count, so {@code list} does not
 *       have to parse the log.</li>
 * </ul>
 */
public final class BypassSessionStore {
   /** Folder under the game directory, matching the layout the client already uses. */
   private static final String ROOT_DIRECTORY = "Dimasik/bypac";
   private static final String LOG_FILE = "session.log";
   private static final String META_FILE = "meta.json";
   private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

   private BypassSessionStore() {
   }

   /** Root folder that holds every session. */
   public static Path root() {
      return FabricLoader.getInstance().getGameDir().resolve(ROOT_DIRECTORY).toAbsolutePath().normalize();
   }

   /** The game directory the sessions are relative to, for diagnosing a "folder is empty" report. */
   public static Path gameDir() {
      return FabricLoader.getInstance().getGameDir().toAbsolutePath().normalize();
   }

   /**
    * Creates the root and reports what happened, so a "nothing was created" report can be answered
    * without guessing. Returns {@code null} when the folder is writable, otherwise the reason.
    */
   public static String ensureRoot() {
      Path root = root();
      try {
         Files.createDirectories(root);
         if (!Files.isWritable(root)) {
            return "папка не доступна для записи: " + root;
         }
         return null;
      } catch (IOException exception) {
         return exception.getClass().getSimpleName() + ": " + exception.getMessage();
      }
   }

   /** True when the root exists and holds at least one session folder. */
   public static boolean hasAnySession() {
      return !listSessions().isEmpty();
   }

   /** Folder of one named session. */
   public static Path sessionDir(String name) {
      return root().resolve(sanitize(name));
   }

   private static String sanitize(String name) {
      if (name == null || name.isBlank()) {
         return "default";
      }
      return name.trim().replaceAll("[\\\\/:*?\"<>|\\s]+", "_");
   }

   /** Creates the session folder and its files. Returns the log path. */
   public static Path create(String name) throws IOException {
      Path directory = sessionDir(name);
      Files.createDirectories(directory);
      Path log = directory.resolve(LOG_FILE);
      if (!Files.exists(log)) {
         Files.writeString(log, "", StandardCharsets.UTF_8);
      }
      writeMeta(directory, name, 0);
      return log;
   }

   /** Deletes a session folder and everything in it. */
   public static boolean delete(String name) throws IOException {
      Path directory = sessionDir(name);
      if (!Files.exists(directory)) {
         return false;
      }
      try (Stream<Path> walk = Files.walk(directory)) {
         List<Path> paths = walk.sorted(Comparator.reverseOrder()).toList();
         for (Path path : paths) {
            Files.deleteIfExists(path);
         }
      }
      return true;
   }

   /** Names of all sessions, alphabetically. */
   public static List<String> listSessions() {
      Path root = root();
      if (!Files.isDirectory(root)) {
         return List.of();
      }
      try (Stream<Path> stream = Files.list(root)) {
         return stream.filter(Files::isDirectory)
            .map(path -> path.getFileName().toString())
            .sorted(String.CASE_INSENSITIVE_ORDER)
            .toList();
      } catch (IOException exception) {
         return List.of();
      }
   }

   /** Appends a block of lines to the session log. */
   public static void append(String name, List<String> lines) throws IOException {
      Path directory = sessionDir(name);
      Files.createDirectories(directory);
      Path log = directory.resolve(LOG_FILE);
      StringBuilder builder = new StringBuilder();
      for (String line : lines) {
         builder.append(line).append('\n');
      }
      Files.writeString(log, builder.toString(), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
   }

   /** Number of attempts recorded so far, read from the log. */
   public static int attemptCount(String name) {
      Path log = sessionDir(name).resolve(LOG_FILE);
      if (!Files.exists(log)) {
         return 0;
      }
      try {
         return (int)Files.readAllLines(log, StandardCharsets.UTF_8)
            .stream()
            .filter(line -> line.startsWith("=== ATTEMPT #"))
            .count();
      } catch (IOException exception) {
         return 0;
      }
   }

   /**
    * Lines of one attempt, by its 1-based number. Returns an empty list when the attempt does not
    * exist, which is what {@code view} reports.
    */
   public static List<String> readAttempt(String name, int number) {
      Path log = sessionDir(name).resolve(LOG_FILE);
      if (!Files.exists(log)) {
         return List.of();
      }
      String header = "=== ATTEMPT #" + number + " ";
      List<String> result = new ArrayList<>();
      boolean collecting = false;
      try {
         for (String line : Files.readAllLines(log, StandardCharsets.UTF_8)) {
            if (line.startsWith("=== ATTEMPT #")) {
               collecting = line.startsWith(header);
            }
            if (collecting) {
               result.add(line);
            }
         }
      } catch (IOException exception) {
         return List.of();
      }
      return result;
   }

   /** Whole session log as text, used when copying everything to the clipboard. */
   public static String readSession(String name) throws IOException {
      Path log = sessionDir(name).resolve(LOG_FILE);
      if (!Files.exists(log)) {
         return "";
      }
      return Files.readString(log, StandardCharsets.UTF_8);
   }

   /** Attempt headers in one session, used by {@code list}. */
   public static List<String> attemptHeaders(String name) {
      Path log = sessionDir(name).resolve(LOG_FILE);
      if (!Files.exists(log)) {
         return List.of();
      }
      try {
         return Files.readAllLines(log, StandardCharsets.UTF_8)
            .stream()
            .filter(line -> line.startsWith("=== ATTEMPT #"))
            .toList();
      } catch (IOException exception) {
         return List.of();
      }
   }

   private static void writeMeta(Path directory, String name, int attempts) throws IOException {
      JsonObject meta = new JsonObject();
      meta.addProperty("name", name);
      meta.addProperty("created", LocalDateTime.now().format(STAMP));
      meta.addProperty("attempts", attempts);
      Files.writeString(directory.resolve(META_FILE), GSON.toJson(meta), StandardCharsets.UTF_8);
   }

   /** Formats a timestamp for log lines, so a run can be matched to the console by wall clock. */
   public static String stamp() {
      return LocalDateTime.now().format(STAMP);
   }

   /** Renders a duration in milliseconds as {@code mm:ss.SS}, the form the console offsets use. */
   public static String clock(long millis) {
      long totalSeconds = Math.max(0L, millis) / 1000L;
      long minutes = totalSeconds / 60L;
      long seconds = totalSeconds % 60L;
      long hundredths = (Math.max(0L, millis) % 1000L) / 10L;
      return String.format(Locale.ROOT, "%02d:%02d.%02d", minutes, seconds, hundredths);
   }

   /** Escapes a settings snapshot entry that would otherwise break the line format. */
   public static String clean(String value) {
      return value == null ? "" : value.replace('\n', ' ').replace('\r', ' ');
   }

   /** Renders a snapshot of settings as indented log lines. */
   public static List<String> settingsSnapshot(List<String> settings) {
      List<String> lines = new ArrayList<>();
      for (String setting : settings) {
         lines.add("  " + clean(setting));
      }
      if (lines.isEmpty()) {
         lines.add("  (настроек нет или модуль не найден)");
      }
      return lines;
   }
}
