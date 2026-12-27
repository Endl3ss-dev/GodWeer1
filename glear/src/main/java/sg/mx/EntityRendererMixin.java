package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.DimasikClient;
import sg.ec.EntityRenderStateEvent;
import sg.ec.render.FullBrightModule;
import sg.ec.NameProtectText;
import sg.ec.misc.OptimizationModule;
import sg.ec.RenderStateEntityId;
import sg.ec.VisualEffectEvent;
import sg.ec.VisualEffectQueries;

@Mixin({EntityRenderer.class})
public class EntityRendererMixin {
   @Inject(
      method = {"extractShadow"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void skipShadow(CallbackInfo var1) {
      if (OptimizationModule.shouldSkipEntityShadows()) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"getPackedLightCoords"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void applyAdaptiveFullBright(Entity var1, float var2, CallbackInfoReturnable<Integer> var3) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         FullBrightModule var4 = DimasikClient.getInstance().getManagers().getModules().getFullBright();
         if (var4 != null) {
            Integer packed = var3.getReturnValue();
            if (var4.needsLightProbe(packed)) {
               var3.setReturnValue(var4.applyDynamicLight(packed, var1.getLightProbePosition(var2)));
            } else {
               // Preserve cancellation and the original boxed value without probing the entity.
               var3.setReturnValue(packed);
            }
         }
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("RETURN")}
   )
   private void updateEntityEspState(Entity var1, EntityRenderState var2, float var3, CallbackInfo var4) {
      ((RenderStateEntityId)var2).dimasik$setEntityId(var1.getId());
      if (var2.nameTag != null) {
         var2.nameTag = NameProtectText.protectComponent(var2.nameTag);
      }

      if (var2 instanceof AvatarRenderState var5 && var5.scoreText != null) {
         var5.scoreText = NameProtectText.protectComponent(var5.scoreText);
      }

      EntityRenderStateEvent var6 = new EntityRenderStateEvent(var1, var2);
      DimasikClient.getInstance().getEventBus().post(var6);
   }

   @Inject(
      method = {"submitNameDisplay(Lnet/minecraft/client/renderer/entity/state/EntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderLabelIfPresent(EntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.HOLOGRAMS)) {
         var5.cancel();
      }
   }
}
