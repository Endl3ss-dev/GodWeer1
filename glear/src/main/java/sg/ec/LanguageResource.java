package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class LanguageResource {
   private final String name;

   public LanguageResource(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }

   public String readText() {
      try {
         String var2;
         try (InputStream stream = this.getClass().getResourceAsStream("/lang/" + this.name)) {
            var2 = stream == null ? null : new String(stream.readAllBytes(), StandardCharsets.UTF_8);
         }

         return var2;
      } catch (Exception var6) {
         System.out.println(var6.getMessage());
         return null;
      }
   }
}
