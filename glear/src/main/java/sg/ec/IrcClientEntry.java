package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcClientEntry {
   private final String name;

   public IrcClientEntry(String name) {
      this.name = name;
   }

   public String getName() {
      return this.name;
   }
}
