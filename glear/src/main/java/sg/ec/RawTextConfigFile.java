package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class RawTextConfigFile extends ConfigFile {
   private final String text;

   @Override
   protected void writeContent() {
      this.writeText(this.text);
   }

   public RawTextConfigFile(String directory, String name, String text) {
      super(directory, name);
      this.text = text;
   }

   @Override
   protected void readContent() {
   }
}
