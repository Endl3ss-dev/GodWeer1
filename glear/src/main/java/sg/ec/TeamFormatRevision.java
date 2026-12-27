package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class TeamFormatRevision {
   public static volatile int revision;

   private TeamFormatRevision() {
   }

   public static void invalidate() {
      revision++;
   }
}
