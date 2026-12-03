package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.resources.Identifier;

public final class ResourceIdentifiers {
   private static final String 必Зм = new String("dimasik");
   private static final String 必Зь = new String("dimasik");
   private static final String 必Зи = new String("dimasik");
   private static final String 必Зе = new String("This is a utility class and cannot be instantiated");

   public static Identifier image(String name) {
      return Identifier.fromNamespaceAndPath(必Зи, "images/" + name + ".png");
   }

   public static Identifier core(String name) {
      return Identifier.fromNamespaceAndPath(必Зм, "core/" + name);
   }

   public static Identifier font(String name) {
      return Identifier.fromNamespaceAndPath(必Зь, "fonts/" + name);
   }

   private ResourceIdentifiers() {
      throw new UnsupportedOperationException(必Зе);
   }
}
