package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer$FogData;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.render.RemovalsModule;

@Mixin({FogRenderer.class})
public class FogRendererLiquidRemovalMixin {
   private static final float ЩЦь = 1000000.0F;
   private static final float ЩЦи = 1000001.0F;
   private static final float ЩЦе = 1000000.0F;
   private static final float ЩЦМ = 1000001.0F;

   @Inject(
      method = {"setupFog"},
      at = {@At("RETURN")}
   )
   private void removeLiquidFog(
      Camera camera, int renderDistance, DeltaTracker deltaTracker, float partialTick, ClientLevel level, CallbackInfoReturnable<FogData> result
   ) {
      if (RemovalsModule.shouldHideFluidFog()) {
         FogType fogType = camera.getFluidInCamera();
         if (fogType == FogType.WATER || fogType == FogType.LAVA) {
            FogData fog = (FogData)result.getReturnValue();
            fog.environmentalStart = 1000000.0F;
            fog.environmentalEnd = 1000001.0F;
            fog.renderDistanceStart = 1000000.0F;
            fog.renderDistanceEnd = 1000001.0F;
         }
      }
   }
}
