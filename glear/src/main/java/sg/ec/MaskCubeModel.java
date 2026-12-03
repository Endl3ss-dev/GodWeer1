package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class MaskCubeModel {
   private static final float ЗЗЪ = -5.0F;
   private static final float ЗЗй = -1.0F;
   private static final float ЗЗЯ = -5.0F;
   private static final float ЗЗЦ = 10.0F;
   private static final float ЗЗ4 = 10.0F;
   private static final float ЗЗя = 10.0F;
   private static final float ЗЗ5 = -0.4F;
   private static final float ЗЗэ = -0.4F;
   private static final float ЗЗ2 = -0.4F;
   private static final CosmeticModel model = createModel();

   private MaskCubeModel() {
   }

   public static void render(PoseStack poseStack, VertexConsumer vertices, int light, int overlay, float alpha) {
      CosmeticModelRenderer.render(poseStack, vertices, model, light, overlay, 1.0F, 1.0F, 1.0F, alpha);
   }

   public static CosmeticModel getModel() {
      return model;
   }

   private static CosmeticModel createModel() {
      CosmeticModel model = new CosmeticModel();
      CosmeticModel.Bone bone = new CosmeticModel.Bone();
      CosmeticModel.Cube cube = new CosmeticModel.Cube();
      cube.originX = -5.0F;
      cube.originY = -1.0F;
      cube.originZ = -5.0F;
      cube.sizeX = 10.0F;
      cube.sizeY = 10.0F;
      cube.sizeZ = 10.0F;
      cube.inflateX = -0.4F;
      cube.inflateY = -0.4F;
      cube.inflateZ = -0.4F;
      bone.cubes.add(cube);
      model.rootBones.add(bone);
      return model;
   }
}
