package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;

public class QuadTranslateZ extends QuadPoseTransform implements QuadTransformMarker {
   float distance;

   public QuadTranslateZ(float distance) {
      this.distance = distance;
   }

   @Override
   public void apply(PoseStack pose) {
      pose.translate(0.0F, 0.0F, this.distance);
   }
}
