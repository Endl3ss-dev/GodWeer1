package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public class FriendEntry {
   private final String name;
   private final String alias;

   public FriendEntry(String name) {
      this(name, null);
   }

   public FriendEntry(String name, String alias) {
      this.name = name;
      this.alias = alias != null && !alias.isBlank() ? alias : null;
   }

   public boolean hasAlias() {
      return this.alias != null;
   }

   public String getName() {
      return this.name;
   }

   public String getAlias() {
      return this.alias;
   }
}
