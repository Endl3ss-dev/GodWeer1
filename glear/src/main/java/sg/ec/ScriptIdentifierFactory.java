package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.ResourceLocation;

public class ScriptIdentifierFactory {
   @ScriptMemberName("of")
   public ResourceLocation of(String namespace, String path) {
      return ResourceLocation.fromNamespaceAndPath(namespace, path);
   }
}
