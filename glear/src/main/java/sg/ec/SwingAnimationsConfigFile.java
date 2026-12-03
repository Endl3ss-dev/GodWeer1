package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.JsonParser;
import java.nio.file.Files;

public final class SwingAnimationsConfigFile extends ConfigFile {
   private static final String Е弟Ь = new String("dimasik/client");
   private static final String Е弟У = new String("swing_animations");

   public SwingAnimationsConfigFile() {
      super(Е弟Ь, Е弟У);
   }

   @Override
   protected void readContent() {
      if (!Files.isRegularFile(this.getPath())) {
         this.save();
      } else {
         String var1 = this.readText();
         if (!var1.isBlank()) {
            DimasikClient.getInstance().getManagers().getModules().getSwingAnimations().loadSettings(JsonParser.parseString(var1).getAsJsonObject());
         }
      }
   }

   @Override
   protected void writeContent() {
      this.writeJson(DimasikClient.getInstance().getManagers().getModules().getSwingAnimations().saveSettings());
   }
}
