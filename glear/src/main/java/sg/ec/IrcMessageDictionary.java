package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Map.Entry;

public class IrcMessageDictionary {
   private final HashMap<String, String> translations = new HashMap<>();
   private LanguageResource language = new EnglishLanguageResource();

   public IrcMessageDictionary() {
      this.reload();
   }

   private void reload() {
      String text = this.language.readText();
      if (text == null) {
         System.out.println("Error with language!");
      } else {
         JsonObject json = JsonParser.parseString(text).getAsJsonObject();
         this.translations.clear();

         for (Entry entry : json.entrySet()) {
            this.translations.put((String)entry.getKey(), ((JsonElement)entry.getValue()).getAsString());
         }
      }
   }

   public HashMap<String, String> getTranslations() {
      return this.translations;
   }

   public void setLanguage(LanguageResource language) {
      this.language = language;
      this.reload();
   }
}
