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
         BeautifulModule beautiful = DimasikClient.getInstance().getManagers().getModules().getBeautiful();
         if (beautiful != null) {
            beautiful.method_34_414();
         }

         AtmosphereModule atmosphere = DimasikClient.getInstance().getManagers().getModules().getAtmosphere();
         if (atmosphere != null) {
            atmosphere.releaseEffect();
         }

         HeatVeilModule heatVeil = DimasikClient.getInstance().getManagers().getModules().getHeatVeil();
         if (heatVeil != null) {
            heatVeil.releaseResources();
         }

         BowChargeModule bowCharge = DimasikClient.getInstance().getManagers().getModules().getBowCharge();
         if (bowCharge != null) {
            bowCharge.衣ы();
         }

         MotionBlurModule motionBlur = DimasikClient.getInstance().getManagers().getModules().getMotionBlur();
         if (motionBlur != null) {
            motionBlur.releaseResources();
         }

         CubeFieldModule cubeField = DimasikClient.getInstance().getManagers().getModules().getCubeField();
         if (cubeField != null) {
            cubeField.кУ();
         }

         PartyModule party = DimasikClient.getInstance().getManagers().getModules().getParty();
         if (party != null) {
            party.clearMarkers();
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
