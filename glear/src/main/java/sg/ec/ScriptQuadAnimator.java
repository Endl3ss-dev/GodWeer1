package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import java.util.ArrayList;

public class ScriptQuadAnimator {
   private final ArrayList<QuadPoseTransform> transforms = new ArrayList<>();

   @ScriptMemberName("rotateZ")
   public void rotateZ(int firstQuad, int lastQuad, float degrees, float pivotX, float pivotY, float pivotZ) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadRotateZ(degrees, pivotX, pivotY, pivotZ));
      }
   }

   @ScriptMemberName("scale")
   public void scale(int firstQuad, int lastQuad, float x, float y, float z) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadScale(x, y, z));
      }
   }

   @ScriptMemberName("moveX")
   public void moveX(int firstQuad, int lastQuad, float distance) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadTranslateX(distance));
      }
   }

   @ScriptMemberName("rotateZ")
   public void rotateZ(int firstQuad, int lastQuad, float degrees) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadRotateZ(degrees, 0.0F, 0.0F, 0.0F));
      }
   }

   @ScriptMemberName("rotateY")
   public void rotateY(int firstQuad, int lastQuad, float degrees) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadRotateY(degrees, 0.0F, 0.0F, 0.0F));
      }
   }

   @ScriptMemberName("rotateY")
   public void rotateY(int firstQuad, int lastQuad, float degrees, float pivotX, float pivotY, float pivotZ) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadRotateY(degrees, pivotX, pivotY, pivotZ));
      }
   }

   @ScriptMemberName("moveZ")
   public void moveZ(int firstQuad, int lastQuad, float distance) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadTranslateZ(distance));
      }
   }

   public void applyToQuad(int quad, PoseStack pose) {
      this.transforms.reversed().forEach(transform -> {
         if (transform.quadIndex == quad) {
            transform.apply(pose);
         }
      });
   }

   @ScriptMemberName("rotateX")
   public void rotateX(int firstQuad, int lastQuad, float degrees) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadRotateX(degrees, 0.0F, 0.0F, 0.0F));
      }
   }

   @ScriptMemberName("rotateX")
   public void rotateX(int firstQuad, int lastQuad, float degrees, float pivotX, float pivotY, float pivotZ) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadRotateX(degrees, pivotX, pivotY, pivotZ));
      }
   }

   public void clear() {
      this.transforms.clear();
   }

   private void add(int quad, QuadPoseTransform transform) {
      transform.quadIndex = quad;
      this.transforms.add(transform);
   }

   @ScriptMemberName("moveY")
   public void moveY(int firstQuad, int lastQuad, float distance) {
      for (int quad = firstQuad; quad <= lastQuad; quad++) {
         this.add(quad, new QuadTranslateY(distance));
      }
   }
}
