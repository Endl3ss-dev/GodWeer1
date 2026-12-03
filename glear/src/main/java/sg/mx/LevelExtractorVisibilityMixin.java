package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Camera;
import net.minecraft.client.renderer.extract.LevelExtractor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import sg.ec.DimasikClient;
import sg.ec.misc.OptimizationModule;

@Mixin({LevelExtractor.class})
public class LevelExtractorVisibilityMixin {
   @ModifyArg(
      method = {"extractVisibleEntities"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;setViewScale(D)V"
      )},
      index = 0,
      require = 0
   )
   private double scaleEntityDistance(double distanceScale) {
      return OptimizationModule.scaleEntityDistance(distanceScale);
   }

   @Redirect(
      method = {"extractVisibleEntities(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;Lnet/minecraft/client/DeltaTracker;Lnet/minecraft/client/renderer/state/level/LevelRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;isDetached()Z",
         ordinal = 0
      )},
      require = 1
   )
   private boolean playerrneder(Camera camera) {
      return camera.isDetached() || DimasikClient.getInstance() != null && DimasikClient.getInstance().getManagers().getModules().getFreeCam().isEnabled();
   }
}
