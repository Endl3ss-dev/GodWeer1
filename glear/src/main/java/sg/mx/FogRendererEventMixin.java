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
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.ColorUtils;
import sg.ec.DimasikClient;
import sg.ec.FogRenderEvent;

@Mixin({FogRenderer.class})
public class FogRendererEventMixin {
   private static final float сЩ9 = 16.0F;
   private static final float сЩк = 1.0E7F;
   private static final float сЩ3 = 1.0E7F;

   @Inject(
      method = {"setupFog"},
      at = {@At("RETURN")}
   )
   private void modifyFog(
      Camera camera, int renderDistance, DeltaTracker deltaTracker, float partialTick, ClientLevel level, CallbackInfoReturnable<FogData> result
   ) {
      if (DimasikClient.getInstance() != null) {
         FogData fog = (FogData)result.getReturnValue();
         FogRenderEvent event = new FogRenderEvent(camera, Math.max(16.0F, fog.renderDistanceEnd));
         DimasikClient.getInstance().getEventBus().post(event);
         if (event.isCancelled()) {
            if (event.hasColorOverride()) {
               fog.color.set(ColorUtils.normalizedArgb(event.getColor()));
               if (fog.color.w == 0.0F) {
                  fog.color.w = 1.0F;
               }
            }

            if (event.hasDistanceOverride()) {
               fog.environmentalStart = 1.0E7F;
               fog.environmentalEnd = 1.0E7F;
               fog.renderDistanceStart = event.getStart();
               fog.renderDistanceEnd = event.getEnd();
               fog.skyEnd = event.getEnd();
               fog.cloudEnd = event.getEnd();
            }
         }
      }
   }
}
