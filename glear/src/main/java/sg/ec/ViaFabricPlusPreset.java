package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.io.InputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.LoggerFactory;

public final class ViaFabricPlusPreset {
   private static final String MOD_ID = new String("viafabricplus");
   private static final String LOGGER_NAME = new String("dimasik-via");
   private static final String FAILURE_MESSAGE = new String("Could not apply default ViaFabricPlus settings");
   private static final String SETTINGS_PATH = new String("viafabricplus/settings.json");
   private static final String MARKER_NAME = new String(".dimasik-defaults-26.2-v1.applied");
   private static final String PRESET_RESOURCE = new String("/defaults/viafabricplus/settings.json");
   private static final String MISSING_PRESET_MESSAGE = new String("Missing bundled ViaFabricPlus settings");
   private static final String TEMP_PREFIX = new String(".dimasik-settings-");
   private static final String TEMP_SUFFIX = new String(".tmp");
   private static final String MARKER_TEXT = new String("Dimasik ViaFabricPlus preset 26.2 v1\n");

   static synchronized void install(Path configDirectory) throws IOException {
      Path settings = configDirectory.resolve(SETTINGS_PATH);
      Path marker = settings.resolveSibling(MARKER_NAME);
      if (!Files.exists(marker, LinkOption.NOFOLLOW_LINKS) || !Files.exists(settings, LinkOption.NOFOLLOW_LINKS)) {
         try (InputStream resource = ViaFabricPlusPreset.class.getResourceAsStream(PRESET_RESOURCE)) {
            if (resource == null) {
               throw new IOException(MISSING_PRESET_MESSAGE);
            }

            Files.createDirectories(settings.getParent());
            Path temporary = Files.createTempFile(settings.getParent(), TEMP_PREFIX, TEMP_SUFFIX);

            try {
               Files.copy(resource, temporary, StandardCopyOption.REPLACE_EXISTING);

               try {
                  Files.move(temporary, settings, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
               } catch (AtomicMoveNotSupportedException var14) {
                  Files.move(temporary, settings, StandardCopyOption.REPLACE_EXISTING);
               }
            } finally {
               Files.deleteIfExists(temporary);
            }

            try {
               Files.writeString(marker, MARKER_TEXT, StandardOpenOption.CREATE_NEW);
            } catch (FileAlreadyExistsException var13) {
            }
         }
      }
   }

   private ViaFabricPlusPreset() {
   }

   public static void applyIfLoaded() {
      FabricLoader loader = FabricLoader.getInstance();
      if (loader.isModLoaded(MOD_ID)) {
         try {
            install(loader.getConfigDir());
         } catch (IOException var2) {
            LoggerFactory.getLogger(LOGGER_NAME).warn(FAILURE_MESSAGE, var2);
         }
      }
   }
}
