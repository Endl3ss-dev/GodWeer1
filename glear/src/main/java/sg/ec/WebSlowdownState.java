package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public interface WebSlowdownState {
   boolean dimas$isInWeb();

   void dimas$setInWeb(boolean var1);

   void dimas$clearWebSlowdown();
}
