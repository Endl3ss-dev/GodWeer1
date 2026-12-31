package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.DimasikClient;
import sg.ec.render.FullBrightModule;

@Mixin({LightmapRenderStateExtractor.class})
public class LightmapRenderStateExtractorMixin {
   @Inject(
      method = {"extract"},
      at = {@At("TAIL")}
   )
   private void applyFullBright(LightmapRenderState var1, float var2, CallbackInfo var3) {
      if (var1.needsUpdate
         && DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         FullBrightModule var4 = DimasikClient.getInstance().getManagers().getModules().getFullBright();
         if (var4 != null) {
            var1.ambientColor = new Vector3f(
               var4.adjustBrightness(var1.ambientColor.x()), var4.adjustBrightness(var1.ambientColor.y()), var4.adjustBrightness(var1.ambientColor.z())
            );
         }
      }
   }
}
