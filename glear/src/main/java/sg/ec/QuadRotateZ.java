package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;

public class QuadRotateZ extends QuadPoseTransform implements QuadTransformMarker {
   private float pivotX;
   private float pivotY;
   private float pivotZ;
   private float degrees;

   @Override
   public void apply(PoseStack pose) {
      pose.rotateAround(Axis.ZP.rotationDegrees(this.degrees), this.pivotX, this.pivotY, this.pivotZ);
   }

   public QuadRotateZ(float degrees, float pivotX, float pivotY, float pivotZ) {
      this.degrees = degrees;
      this.pivotX = pivotX;
      this.pivotY = pivotY;
      this.pivotZ = pivotZ;
   }
}
