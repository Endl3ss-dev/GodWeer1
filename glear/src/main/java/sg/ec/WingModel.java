package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.world.phys.Vec3;

public abstract class WingModel {
   public abstract void render(
      WingAnimator var1, float var2, PoseStack var3, VertexConsumer var4, int var5, int var6, float var7, float var8, float var9, float var10
   );

   static void applyMirroredRotation(TexturedModelPart part, TexturedModelPart mirroredPart, Vec3 rotationDegrees) {
      mirroredPart.rotationX = part.rotationX = WingAnimationMath.degreesToRadians((float)rotationDegrees.x);
      part.rotationY = WingAnimationMath.degreesToRadians((float)rotationDegrees.y);
      mirroredPart.rotationY = -part.rotationY;
      part.rotationZ = WingAnimationMath.degreesToRadians((float)rotationDegrees.z);
      mirroredPart.rotationZ = -part.rotationZ;
   }

   static TexturedModelPart createPart(int textureU, int textureV) {
      return new TexturedModelPart(64, 64, textureU, textureV);
   }
}
