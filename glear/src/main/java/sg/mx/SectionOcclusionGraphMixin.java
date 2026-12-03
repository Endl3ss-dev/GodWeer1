package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.SectionOcclusionGraph;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.state.level.ChunkLoadingRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.DimasikClient;
import sg.ec.SmartCullEvent;

@Mixin({SectionOcclusionGraph.class})
public class SectionOcclusionGraphMixin {
   @Inject(
      method = {"update"},
      at = {@At("HEAD")}
   )
   private void updateSectionOcclusionGraph(CameraRenderState var1, int var2, ChunkLoadingRenderState var3, CallbackInfo var4) {
      SmartCullEvent var5 = new SmartCullEvent();
      DimasikClient.getInstance().getEventBus().post(var5);
      var1.smartCull = !var5.isCancelled() && var1.smartCull;
   }
}
