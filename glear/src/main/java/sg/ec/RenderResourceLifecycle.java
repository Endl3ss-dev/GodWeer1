package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


public final class RenderResourceLifecycle {
   public static void endFrame() {
      SurfaceLightingRenderer.endFrame();
      LightningTargetRenderer.Iж();
      WorldRenderBuffers.shared().endFrame();
   }

   public static void reset() {
      SceneEffectDepthManager.release();
      PearlTeleportCameraSmoother.reset();
      SurfaceLightingRenderer.release();
      LightningTargetRenderer.Iс();
      TargetScanRenderer.release();
      TargetBladeRenderer.ил();
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         CubeFieldModule cubeField = DimasikClient.getInstance().getManagers().getModules().getCubeField();
         if (cubeField != null) {
            cubeField.кУ();
         }

         AmbienceModule ambience = DimasikClient.getInstance().getManagers().getModules().getAmbience();
         if (ambience != null) {
            ambience.Л必();
         }
      }
   }

   private RenderResourceLifecycle() {
   }

   public static void close() {
      reset();
      WorldRenderBuffers.shared().close();
   }
}
