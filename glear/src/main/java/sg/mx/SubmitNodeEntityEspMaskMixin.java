package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import sg.ec.EntityEspOutlineTypes;

@Mixin({SubmitNodeCollection.class})
public abstract class SubmitNodeEntityEspMaskMixin {
   @WrapMethod(
      method = {"submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"}
   )
   private void submitEntityEspMask(
      Model model,
      Object renderState,
      PoseStack pose,
      RenderType renderType,
      int light,
      int overlay,
      int tint,
      TextureAtlasSprite sprite,
      int outlineColor,
      CrumblingOverlay crumblingOverlay,
      Operation<Void> original
   ) {
      if (outlineColor == 0 || renderType == null || !EntityEspOutlineTypes.isActive()) {
         original.call(new Object[]{model, renderState, pose, renderType, light, overlay, tint, sprite, outlineColor, crumblingOverlay});
      } else if (EntityEspOutlineTypes.isGlint(renderType)) {
         original.call(new Object[]{model, renderState, pose, renderType, light, overlay, tint, sprite, 0, crumblingOverlay});
      } else {
         RenderType maskType = EntityEspOutlineTypes.getMaskType(renderType);
         if (maskType == null && renderState instanceof AvatarRenderState avatarState && avatarState.skin != null) {
            maskType = EntityEspOutlineTypes.getOutline(avatarState.skin.body().texturePath());
         }

         if (maskType == null) {
            original.call(new Object[]{model, renderState, pose, renderType, light, overlay, tint, sprite, outlineColor, crumblingOverlay});
         } else {
            if (!renderType.isOutline()) {
               original.call(new Object[]{model, renderState, pose, renderType, light, overlay, tint, sprite, 0, crumblingOverlay});
            }

            original.call(new Object[]{model, renderState, pose, maskType, light, overlay, outlineColor, sprite, outlineColor, null});
         }
      }
   }

   @ModifyVariable(
      method = {"submitItem(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/item/ItemDisplayContext;III[ILjava/util/List;Lnet/minecraft/client/renderer/item/ItemStackRenderState$FoilType;)V"},
      at = {@At("HEAD")},
      ordinal = 2,
      argsOnly = true
   )
   private int skipHeldItemMask(
      int outlineColor, PoseStack pose, ItemDisplayContext displayContext, int light, int overlay, int tint, int[] tints, List<?> quads, FoilType foilType
   ) {
      if (outlineColor != 0 && EntityEspOutlineTypes.isActive()) {
         return displayContext != ItemDisplayContext.FIRST_PERSON_LEFT_HAND
               && displayContext != ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
               && displayContext != ItemDisplayContext.THIRD_PERSON_LEFT_HAND
               && displayContext != ItemDisplayContext.THIRD_PERSON_RIGHT_HAND
            ? outlineColor
            : 0;
      } else {
         return outlineColor;
      }
   }
}
