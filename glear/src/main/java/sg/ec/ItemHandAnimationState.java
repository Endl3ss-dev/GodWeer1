package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public interface ItemHandAnimationState {
   int hMI5_0$getSwingSpeed();

   void hMI5_0$setTransform(boolean var1);

   void hMI5_0$setSwingSpeed(int var1);

   void hMI5_0$setRenderAsBlock(boolean var1);

   int hMI5_0$getTransform();

   void hMI5_0$setTransform(int var1);

   int hMI5_0$getRenderAsBlock();
}
