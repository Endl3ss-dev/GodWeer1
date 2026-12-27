package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public interface WingAnimator {
   void fastFlap();

   void flap();

   void tick();

   void dive();

   void rest();

   void fall();
}
