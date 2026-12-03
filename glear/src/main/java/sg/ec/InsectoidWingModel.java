package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

public final class InsectoidWingModel extends WingModel {
   private final TexturedModelPart Н = createPart(0, 0);
   private final TexturedModelPart Щ = createPart(0, 0);
   private final TexturedModelPart а;
   private static final float ЕвД = -8.0F;
   private static final float ЕвШ = 2.5F;
   private static final float ЕвР = -19.0F;
   private static final float Евз = -8.0F;
   private static final float Евр = 2.5F;

   @Override
   public void render(
      WingAnimator animator, float delta, PoseStack matrices, VertexConsumer vertices, int light, int overlay, float red, float green, float blue, float alpha
   ) {
      InsectoidWingAnimator var11 = (InsectoidWingAnimator)animator;
      applyMirroredRotation(this.Щ, this.а, var11.getRotation(delta));
      this.Н.render(matrices, vertices, light, overlay, red, green, blue, alpha);
   }

   public InsectoidWingModel() {
      this.Щ.addBox(0.0F, -8.0F, 0.0F, 19, 24, 0);
      this.Щ.setPivot(0.0F, 2.0F, 2.5F);
      this.а = createPart(0, 24);
      this.а.addBox(-19.0F, -8.0F, 0.0F, 19, 24, 0);
      this.а.setPivot(0.0F, 2.0F, 2.5F);
      this.Н.addChild(this.Щ);
      this.Н.addChild(this.а);
   }
}
