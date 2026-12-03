package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public interface Cancellable {
   void setCancelled(boolean var1);

   boolean isCancelled();
}
