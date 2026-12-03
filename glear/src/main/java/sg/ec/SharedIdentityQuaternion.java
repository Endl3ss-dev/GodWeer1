package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.joml.Quaternionf;

public final class SharedIdentityQuaternion {
   private static final Quaternionf VALUE = new Quaternionf();

   public static Quaternionf get() {
      return VALUE.identity();
   }

   private SharedIdentityQuaternion() {
   }
}
