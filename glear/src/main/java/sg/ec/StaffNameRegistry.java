package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.CopyOnWriteArrayList;

public class StaffNameRegistry extends CopyOnWriteArrayList<String> {
   public boolean containsIgnoreCase(String name) {
      return name != null && this.stream().anyMatch(name::equalsIgnoreCase);
   }
}
