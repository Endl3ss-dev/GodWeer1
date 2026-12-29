package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import sg.ec.compat.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import sg.ec.compat.FeatureFrameContext;
import sg.ec.compat.ItemFeatureRenderer;
import sg.ec.compat.ItemFeatureRenderer$Submit;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.HoldMyItemsIntegration;
import sg.ec.ItemLuaPrograms;
import sg.ec.ItemModelContextQueue;
import sg.ec.ItemModelLuaScript;
import sg.ec.ItemModelScriptContext;
import sg.ec.ItemScriptRegistry;
import sg.ec.ItemUseQueue;

@Mixin({ItemFeatureRenderer.class})
// Порт 1.21.4: ItemFeatureRenderer отсутствует; миксин неактивен (методы putBakedQuad/prepare*Submit в 1.21.4 нет).
// @Mixin отключён масштабом: класс-заглушка sg.ec.compat.ItemFeatureRenderer не является vanilla-целью.
public class ItemFeatureRendererMixin {
   @Unique
   private final Map<Submit, Map<BakedQuad, Pose>> dimasik$poses = new IdentityHashMap<>();

   @WrapOperation(
      method = {"prepareMainSubmit", "prepareOutlineSubmit", "prepareFoilSubmit"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/VertexConsumer;putBulkData(Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lnet/minecraft/client/resources/model/geometry/BakedQuad;FFFF)V"
      )}
   )
   private void dimasik$animateQuad(VertexConsumer vertices, Pose pose, BakedQuad quad, QuadInstance quadInstance, Operation<Void> original, Submit submit) {
      if (!HoldMyItemsIntegration.isEnabled()) {
         original.call(new Object[]{vertices, pose, quad, quadInstance});
      } else {
         Map poses = this.dimasik$poses.computeIfAbsent(submit, this::dimasik$preparePoses);
         original.call(new Object[]{vertices, poses.getOrDefault(quad, pose), quad, quadInstance});
      }
   }

   @Unique
   private Map<BakedQuad, Pose> dimasik$preparePoses(Submit submit) {
      Minecraft minecraft = Minecraft.getInstance();
      ItemDisplayContext displayContext = submit.displayContext();
      if (minecraft.player != null
         && minecraft.options.getCameraType().isFirstPerson()
         && (displayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND || displayContext == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND)) {
         ItemModelScriptContext context = ItemModelContextQueue.poll();
         ItemStack stack = ItemUseQueue.poll();
         ItemLuaPrograms.itemModel.execute(context, stack, minecraft.player, ItemScriptRegistry.animator);

         for (ItemModelLuaScript addon : ItemLuaPrograms.itemModelAddons) {
            addon.execute(context, stack, minecraft.player, ItemScriptRegistry.animator);
         }
      }

      Map poses = new IdentityHashMap();
      PoseStack poseStack = new PoseStack();
      poseStack.last().set(submit.pose());

      for (int quadIndex = 0; quadIndex < submit.quads().size(); quadIndex++) {
         poseStack.pushPose();
         ItemScriptRegistry.animator.applyToQuad(quadIndex, poseStack);
         poses.put(submit.quads().get(quadIndex), poseStack.last().copy());
         poseStack.popPose();
      }

      return poses;
   }

   @Inject(
      method = {"buildGroup"},
      at = {@At("TAIL")}
   )
   private void dimasik$finishAnimations(FeatureFrameContext frameContext, List<Submit> submits, CallbackInfo callback) {
      this.dimasik$poses.clear();
      ItemScriptRegistry.animator.clear();
   }
}
