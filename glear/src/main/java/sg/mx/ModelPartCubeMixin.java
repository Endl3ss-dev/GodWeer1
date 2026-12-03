package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.model.geom.ModelPart.Cube;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.ModelBendingRenderer;

@Mixin({Cube.class})
public class ModelPartCubeMixin {
   @Inject(
      method = {"compile"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderBentCuboid(Pose var1, VertexConsumer var2, int var3, int var4, int var5, CallbackInfo var6) {
      if (ModelBendingRenderer.renderCube((Cube)(Object)this, var1, var2, var3, var4, var5)) {
         var6.cancel();
      }
   }
}
