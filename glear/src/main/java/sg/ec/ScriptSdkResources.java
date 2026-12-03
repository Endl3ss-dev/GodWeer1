package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public final class ScriptSdkResources {
   private static final String API_DIRECTORY = new String(".api");
   private static final String SDK_FILE = new String("dimasik-script-api.jar");
   private static final String SDK_RESOURCE = new String("/script-template/dimasik-script-api.jar");
   private static final String MISSING_SDK_ERROR = new String("Stable SDK library missing from client resources");
   private static final String README_FILE = new String("README.md");
   private static final String ENGLISH_README_FILE = new String("README.en.md");
   private static final String DEMO_FILE = new String("Demo.java");

   public static Path extract(Path scriptDirectory) throws IOException {
      Path apiDirectory = scriptDirectory.resolve(API_DIRECTORY);
      Files.createDirectories(apiDirectory);
      Path sdk = apiDirectory.resolve(SDK_FILE);

      try (InputStream sdkStream = ScriptSdkResources.class.getResourceAsStream(SDK_RESOURCE)) {
         if (sdkStream == null) {
            throw new IOException(MISSING_SDK_ERROR);
         }

         Files.copy(sdkStream, sdk, StandardCopyOption.REPLACE_EXISTING);
      }

      for (String templateName : new String[]{README_FILE, ENGLISH_README_FILE, DEMO_FILE}) {
         try (InputStream templateStream = ScriptSdkResources.class.getResourceAsStream("/script-template/" + templateName)) {
            if (templateStream != null) {
               Files.copy(templateStream, apiDirectory.resolve(templateName), StandardCopyOption.REPLACE_EXISTING);
            }
         }
      }

      return sdk;
   }
}
