package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

public final class HudThrottleHooks {
   public static RenderTarget renderTarget(GameRenderer renderer) {
      if (HudFrameThrottle.isCapturing()) {
         RenderTarget target = HudFrameThrottle.getCaptureTarget();
         if (target != null) {
            return target;
         }
      }

      return renderer.mainRenderTarget();
   }

   private HudThrottleHooks() {
   }

   public static void afterRender() {
      HudFrameThrottle.afterRender();
   }

   public static void beforeExtraction(CallbackInfo callback) {
      if (HudFrameThrottle.shouldSkipExtraction()) {
         callback.cancel();
      }
   }

   public static void beforeRender(CallbackInfo callback) {
      if (HudFrameThrottle.shouldSkipRender()) {
         callback.cancel();
      }
   }
}
