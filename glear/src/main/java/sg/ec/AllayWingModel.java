package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class AllayWingModel extends WingModel {
   private final TexturedModelPart с = createPart(0, 0);
   private final TexturedModelPart х = ExtrudedSpriteModelPart.create(0.0F, -8.0F, 0.0F, 16, 16, 0, 0, 64, 64);
   private final TexturedModelPart 必;
   private static final float ЕГр = -8.0F;
   private static final float ЕГГ = 0.5F;
   private static final float ЕГт = -16.0F;
   private static final float ЕГА = -8.0F;
   private static final float ЕГг = -0.5F;

   public AllayWingModel() {
      this.х.setPivot(0.5F, 1.0F, 2.0F);
      this.必 = ExtrudedSpriteModelPart.create(-16.0F, -8.0F, 0.0F, 16, 16, 16, 0, 64, 64);
      this.必.setPivot(-0.5F, 1.0F, 2.0F);
      this.с.addChild(this.х);
      this.с.addChild(this.必);
   }

   @Override
   public void render(
      WingAnimator animator, float delta, PoseStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha
   ) {
      AvianWingAnimator var11 = (AvianWingAnimator)animator;
      applyMirroredRotation(this.х, this.必, var11.getBoneRotation(0, delta));
      this.с.render(matrices, vertices, light, overlay, red, green, blue, alpha);
   }
}
