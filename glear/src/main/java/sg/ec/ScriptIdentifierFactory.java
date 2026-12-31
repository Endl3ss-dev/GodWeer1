package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.Identifier;

public class ScriptIdentifierFactory {
   @ScriptMemberName("of")
   public Identifier of(String namespace, String path) {
      return Identifier.fromNamespaceAndPath(namespace, path);
   }
}
