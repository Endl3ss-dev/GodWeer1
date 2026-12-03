package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;

public class QuadPoseTransform implements QuadTransformMarker {
   public static int 必о = 0;
   public int quadIndex = 0;
   public int 必й = 必о;

   protected QuadPoseTransform() {
   }

   public void apply(PoseStack pose) {
   }

   public void 弟(int value) {
      this.必й = value;
   }

   public int Л() {
      return this.必й;
   }
}
