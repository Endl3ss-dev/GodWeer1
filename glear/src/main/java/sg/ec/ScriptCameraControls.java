package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;

public class ScriptCameraControls {
   @ScriptMemberName
   public void I(double pitch, double yaw, double roll) {
      if (Minecraft.getInstance().gameRenderer.mainCamera() instanceof CameraTransformAccess camera) {
         camera.hMI5_0$setRotationValues((float)pitch, (float)yaw, (float)roll);
      }
   }

   @ScriptMemberName
   public void и(double x, double y, double z) {
      if (Minecraft.getInstance().gameRenderer.mainCamera() instanceof CameraTransformAccess camera) {
         camera.hMI5_0$setPosValues((float)x, (float)y, (float)z);
      }
   }
}
