package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;

public class QuadScale extends QuadPoseTransform implements QuadTransformMarker {
   float x;
   float y;
   float z;

   public QuadScale(float x, float y, float z) {
      this.x = x;
      this.y = y;
      this.z = z;
   }

   @Override
   public void apply(PoseStack pose) {
      pose.scale(this.x, this.y, this.z);
   }
}
