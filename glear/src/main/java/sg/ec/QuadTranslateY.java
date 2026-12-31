package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;

public class QuadTranslateY extends QuadPoseTransform implements QuadTransformMarker {
   float distance;

   @Override
   public void apply(PoseStack pose) {
      pose.translate(0.0F, this.distance, 0.0F);
   }

   public QuadTranslateY(float distance) {
      this.distance = distance;
   }
}
