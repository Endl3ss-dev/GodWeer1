package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public interface CameraTransformAccess {
   void hMI5_0$setPosValues(float var1, float var2, float var3);

   void hMI5_0$setRotationValues(float var1, float var2, float var3);

   void hMI5_0$applyRotation();
}
