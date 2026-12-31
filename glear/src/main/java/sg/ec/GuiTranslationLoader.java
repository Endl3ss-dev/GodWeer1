package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public final class GuiTranslationLoader {
   private static final String RESOURCE_PATH = new String("assets/dimasik/lang/gui_en.json");
   private static final String MISSING_RESOURCE_MESSAGE = new String("[Lang] gui_en.json not found");

   private GuiTranslationLoader() {
   }

   public static void load() {
      HashMap translations = new HashMap();

      try {
         label61: {
            try (InputStream input = GuiTranslationLoader.class.getClassLoader().getResourceAsStream(RESOURCE_PATH)) {
               if (input != null) {
                  JsonObject json = JsonParser.parseReader(new InputStreamReader(input, StandardCharsets.UTF_8)).getAsJsonObject();
                  Iterator var3 = json.entrySet().iterator();

                  while (true) {
                     if (!var3.hasNext()) {
                        break label61;
                     }

                     Entry entry = (Entry)var3.next();
                     if (((JsonElement)entry.getValue()).isJsonPrimitive()) {
                        translations.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString());
                     }
                  }
               }

               System.err.println(MISSING_RESOURCE_MESSAGE);
               Localization.setTranslations(translations);
            }

            return;
         }
      } catch (Throwable var7) {
         System.err.println("[Lang] Failed to load gui_en.json: " + var7.getMessage());
      }

      Localization.setTranslations(translations);
      System.out.println("[Lang] Loaded " + translations.size() + " EN strings");
   }
}
