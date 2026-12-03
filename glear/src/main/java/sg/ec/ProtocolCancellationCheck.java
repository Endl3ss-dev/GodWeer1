package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
public final class ProtocolCancellationCheck {
   private static final String сдО = new String("com.viaversion.viaversion.exception.CancelEncoderException");

   static boolean isCancelled(Throwable failure) {
      Set seen = Collections.newSetFromMap(new IdentityHashMap());

      for (Throwable cause = failure; cause != null && seen.add(cause); cause = cause.getCause()) {
         for (Class type = cause.getClass(); type != null; type = type.getSuperclass()) {
            if (type.getName().equals(сдО)) {
               return true;
            }
         }
      }

      return false;
   }

   private ProtocolCancellationCheck() {
   }
}
