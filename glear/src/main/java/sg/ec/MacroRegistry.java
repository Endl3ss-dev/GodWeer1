package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MacroRegistry extends CopyOnWriteArrayList<KeybindMacro> {
   public List<String> copyKeyNames() {
      List keyNames = new ArrayList();

      for (KeybindMacro macro : this) {
         keyNames.add(KeyNames.NAMES_BY_CODE.get(macro.getKeyCode()));
      }

      return keyNames;
   }
}
