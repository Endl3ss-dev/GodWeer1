package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class IrcPartyMember {
   private final String name;

   public String getName() {
      return this.name;
   }

   public IrcPartyMember(String name) {
      this.name = name;
   }
}
