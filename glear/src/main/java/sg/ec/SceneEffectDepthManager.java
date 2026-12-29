package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;

public final class SceneEffectDepthManager {
   private static TextureTarget opaqueDepth;
   private static TextureTarget finalDepth;
   private static RenderTarget capturedTarget;
   private static RenderTarget restoreTarget;
   private static final String аЬК = new String("dimasik-effects-opaque-depth");
   private static final String аЬ弟 = new String("dimasik-effects-final-depth");

   public static void clearCaptureTarget() {
      capturedTarget = null;
   }

   public static void release() {
      restoreTarget = null;
      capturedTarget = null;
      if (opaqueDepth != null) {
         opaqueDepth.destroyBuffers();
      }

      if (finalDepth != null) {
         finalDepth.destroyBuffers();
      }

      finalDepth = null;
      opaqueDepth = null;
   }

   private SceneEffectDepthManager() {
   }

   private static boolean hasValidDepth(RenderTarget target) {
      return target != null && sg.ec.compat.RenderSystem.getDepthTexture(target) != null && !sg.ec.compat.RenderSystem.getDepthTexture(target).isClosed();
   }

   public static void restoreFinalDepth() {
      RenderTarget target = restoreTarget;
      restoreTarget = null;
      capturedTarget = null;
      if (hasValidDepth(target) && hasValidDepth(finalDepth)) {
         target.copyDepthFrom(finalDepth);
      }
   }

   public static void useOpaqueDepth(RenderTarget target) {
      if (target == capturedTarget
         && hasValidDepth(target)
         && hasValidDepth(opaqueDepth)
         && opaqueDepth.width == target.width
         && opaqueDepth.height == target.height) {
         finalDepth = ensureTarget(finalDepth, аЬ弟, target);
         finalDepth.copyDepthFrom(target);
         target.copyDepthFrom(opaqueDepth);
         restoreTarget = target;
      }
   }

   private static TextureTarget ensureTarget(TextureTarget existing, String label, RenderTarget source) {
      if (existing == null) {
         return new TextureTarget(label, source.width, source.height, true, GpuFormat.RGBA8_UNORM);
      } else {
         if (existing.width != source.width || existing.height != source.height) {
            existing.resize(source.width, source.height);
         }

         return existing;
      }
   }

   /**
    * Есть ли вообще потребитель глубины в этом кадре.
    *
    * <p>Обе копии полноэкранной глубины (непрозрачная и финальная) нужны только тем эффектам,
    * которые читают depth как текстуру. Если ни один такой эффект не включён, копировать нечего
    * и незачем: одна копия на 1920x1080 — это ~8 МБ трафика видеопамяти, и в кадре таких копий
    * было до четырёх. Поэтому проверка вынесена в отдельный метод и используется всеми хуками.
    */
   public static boolean worldEffectsActive() {
      DimasikClient client = DimasikClient.getInstance();
      if (client == null || UnhookState.诶Б()) {
         return false;
      }

      return client.getEventBus().hasActiveListeners(WorldRenderEvent.class)
         || client.getEventBus().hasActiveListeners(WorldSceneEffectsEvent.class);
   }

   public static void captureOpaqueDepth(RenderTarget target) {
      if (hasValidDepth(target) && capturedTarget == null) {
         if (worldEffectsActive()) {
            opaqueDepth = ensureTarget(opaqueDepth, аЬК, target);
            opaqueDepth.copyDepthFrom(target);
            capturedTarget = target;
         }
      }
   }
}
