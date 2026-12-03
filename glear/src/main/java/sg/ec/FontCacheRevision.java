package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class FontCacheRevision {
   public static volatile int revision;

   private FontCacheRevision() {
   }

   public static void invalidate() {
      revision++;
   }
}
