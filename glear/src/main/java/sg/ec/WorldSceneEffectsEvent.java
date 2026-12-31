package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class WorldSceneEffectsEvent extends WorldRenderEvent {
   public WorldSceneEffectsEvent(WorldRenderEvent source) {
      super(
         source.getDeltaTracker(),
         source.getPoseStack(),
         source.getBuffers(),
         source.getCameraPosition(),
         source.getPartialTick(),
         source.getProjectionMatrix(),
         source.getViewRotationMatrix()
      );
   }
}
