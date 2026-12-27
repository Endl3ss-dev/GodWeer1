package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public final class ScriptSourcePaths {
   private static final String SCRIPTS_DIRECTORY = new String("Dimasik/scripts");

   public static Path resolve(String sourceName) {
      return ScriptSourceFiles.resolveSourceFile(getDirectory(), sourceName);
   }

   public static Path getDirectory() {
      return FabricLoader.getInstance().getGameDir().resolve(SCRIPTS_DIRECTORY).toAbsolutePath().normalize();
   }
}
