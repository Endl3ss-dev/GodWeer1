package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public final class DiscordStreamControl implements AutoCloseable {
   private final Path directory;
   private ScheduledExecutorService executor;
   private long generation;
   private volatile DiscordStreamControl.Settings settings = new DiscordStreamControl.Settings(50, 10);
   private volatile String lastError;
   private static final String APPDATA_ENVIRONMENT = new String("APPDATA");
   private static final String HOME_PROPERTY = new String("user.home");
   private static final String CONFIG_DIRECTORY = new String(".config");
   private static final String CLIENT_DIRECTORY = new String("dimasik");
   private static final long SETTINGS_TTL_MILLIS = 4000L;
   private static final String TEMP_FILE_PREFIX = new String("discord-stream-");
   private static final String TEMP_FILE_SUFFIX = new String(".tmp");
   private static final String CONTROL_FILE = new String("discord-stream-control.json");
   private static final String THREAD_NAME = new String("Discord stream controls");

   public String getLastError() {
      return this.lastError;
   }

   private static Path defaultDirectory() {
      String appData = System.getenv(APPDATA_ENVIRONMENT);
      return (appData != null && !appData.isBlank() ? Path.of(appData) : Path.of(System.getProperty(HOME_PROPERTY), CONFIG_DIRECTORY))
         .resolve(CLIENT_DIRECTORY);
   }

   @Override
   public synchronized void close() {
      if (this.executor != null) {
         long closingGeneration = this.generation;
         this.executor.execute(() -> this.writeControl(false, closingGeneration));
         this.executor.shutdown();
         this.executor = null;
      }
   }

   DiscordStreamControl(Path directory) {
      this.directory = directory;
   }

   public synchronized void start(int quality, int fps) {
      this.setSettings(quality, fps);
      if (this.executor == null) {
         long currentGeneration = ++this.generation;
         this.executor = Executors.newSingleThreadScheduledExecutor(task -> {
            Thread thread = new Thread(task, THREAD_NAME);
            thread.setDaemon(true);
            return thread;
         });
         this.executor.scheduleWithFixedDelay(() -> this.writeControl(true, currentGeneration), 0L, 1L, TimeUnit.SECONDS);
      }
   }

   private synchronized void writeControl(boolean enabled, long expectedGeneration) {
      if (expectedGeneration == this.generation) {
         DiscordStreamControl.Settings settings = this.settings;
         String json = "{\"version\":1,\"enabled\":"
            + enabled
            + ",\"quality\":"
            + settings.quality
            + ",\"fps\":"
            + settings.fps
            + ",\"expiresAt\":"
            + (enabled ? System.currentTimeMillis() + 4000L : 0L)
            + "}";

         try {
            Files.createDirectories(this.directory);
            Path temporaryFile = Files.createTempFile(this.directory, TEMP_FILE_PREFIX, TEMP_FILE_SUFFIX);

            try {
               Files.writeString(temporaryFile, json, StandardCharsets.UTF_8);
               Path destination = this.directory.resolve(CONTROL_FILE);

               try {
                  Files.move(temporaryFile, destination, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
               } catch (AtomicMoveNotSupportedException var13) {
                  Files.move(temporaryFile, destination, StandardCopyOption.REPLACE_EXISTING);
               }

               this.lastError = null;
            } finally {
               Files.deleteIfExists(temporaryFile);
            }
         } catch (SecurityException | IOException var15) {
            this.lastError = "Не удалось передать настройки Discord: " + var15.getMessage();
         }
      }
   }

   public void setSettings(int quality, int fps) {
      this.settings = new DiscordStreamControl.Settings(Math.clamp((long)quality, 1, 100), Math.clamp((long)fps, 1, 60));
   }

   public DiscordStreamControl() {
      this(defaultDirectory());
   }

   private static record Settings(int quality, int fps) {
   }
}
