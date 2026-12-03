package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

public final class PreviewMannequinRenderer {
   private static final CosmeticModel classicModel = createModel(false);
   private static final CosmeticModel slimModel = createModel(true);
   private static final float хЭl = -4.0F;
   private static final float хЭо = -8.0F;
   private static final float хЭЪ = -4.0F;
   private static final float хЭй = 8.0F;
   private static final float хЭЯ = 8.0F;
   private static final float хЭЦ = 8.0F;
   private static final float хЭ4 = -4.0F;
   private static final float хЭя = -2.0F;
   private static final float хЭ5 = 8.0F;
   private static final float хЭэ = 12.0F;
   private static final float хЭ2 = 4.0F;
   private static final float хЭ6 = 16.0F;
   private static final float хЭ8 = 16.0F;
   private static final float хЭю = -5.0F;
   private static final float хЭм = -2.0F;
   private static final float хЭь = 6.0F;
   private static final float хЭи = -2.0F;
   private static final float хЭе = -3.0F;
   private static final float хЭМ = -2.0F;
   private static final float хЭч = -2.0F;
   private static final float хЭп = 3.0F;
   private static final float хЭЫ = 4.0F;
   private static final float хЭ诶 = 12.0F;
   private static final float хЭБ = 4.0F;
   private static final float хЭ西 = 40.0F;
   private static final float хЭК = 16.0F;
   private static final float хЭ弟 = 5.0F;
   private static final float хЭО = -2.0F;
   private static final float хЭВ = -6.0F;
   private static final float хЭЬ = -1.0F;
   private static final float хЭУ = -2.0F;
   private static final float хЭб = -2.0F;
   private static final float хЭС = 3.0F;
   private static final float хЭд = 4.0F;
   private static final float хЭИ = 12.0F;
   private static final float хЭ9 = 4.0F;
   private static final float хЭк = 32.0F;
   private static final float хЭ3 = 48.0F;
   private static final int хЭ衣 = 15728880;

   public static void render(PoseStack matrices, VertexConsumer vertices, float alpha) {
      renderModel(matrices, vertices, getPlayerSkin().model() == PlayerModelType.SLIM ? slimModel : classicModel, alpha);
   }

   private static CosmeticModel createModel(boolean slim) {
      CosmeticModel var1 = new CosmeticModel();
      CosmeticModel.Bone var2 = new CosmeticModel.Bone();
      addCube(var2, -4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.0F, 0.0F);
      addCube(var2, -4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, 16.0F, 16.0F);
      var1.rootBones.add(var2);
      CosmeticModel.Bone var3 = new CosmeticModel.Bone();
      var3.pivotX = -5.0F;
      var3.pivotY = -2.0F;
      var3.rotationZ = 6.0F;
      addCube(var3, slim ? -2.0F : -3.0F, -2.0F, -2.0F, slim ? 3.0F : 4.0F, 12.0F, 4.0F, 40.0F, 16.0F);
      var1.rootBones.add(var3);
      CosmeticModel.Bone var4 = new CosmeticModel.Bone();
      var4.pivotX = 5.0F;
      var4.pivotY = -2.0F;
      var4.rotationZ = -6.0F;
      addCube(var4, -1.0F, -2.0F, -2.0F, slim ? 3.0F : 4.0F, 12.0F, 4.0F, 32.0F, 48.0F);
      var1.rootBones.add(var4);
      return var1;
   }

   private static void renderModel(PoseStack matrices, VertexConsumer vertices, CosmeticModel model, float alpha) {
      CosmeticModelRenderer.render(matrices, vertices, model, 15728880, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, alpha);
   }

   private static PlayerSkin getPlayerSkin() {
      LocalPlayer var0 = Minecraft.getInstance().player;
      return var0 == null ? DefaultPlayerSkin.getDefaultSkin() : var0.getSkin();
   }

   private static void addCube(CosmeticModel.Bone bone, float x, float y, float z, float width, float height, float depth, float textureU, float textureV) {
      CosmeticModel.Cube var9 = new CosmeticModel.Cube();
      var9.originX = x;
      var9.originY = -y - height;
      var9.originZ = z;
      var9.sizeX = width;
      var9.sizeY = height;
      var9.sizeZ = depth;
      var9.textureU = textureU;
      var9.textureV = textureV;
      bone.cubes.add(var9);
   }

   private PreviewMannequinRenderer() {
   }

   public static void submit(PoseStack matrices, SubmitNodeCollector collector, float alpha) {
      PlayerSkin var3 = getPlayerSkin();
      CosmeticModel var4 = var3.model() == PlayerModelType.SLIM ? slimModel : classicModel;
      collector.submitCustomGeometry(matrices, RenderTypes.entityCutout(var3.body().texturePath()), (var2x, var3x) -> {
         PoseStack poseStack = new PoseStack();
         poseStack.last().set(var2x);
         renderModel(poseStack, var3x, var4, alpha);
      });
   }
}
