package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.HudThrottleHooks;

@Mixin(
   value = {GuiRenderer.class},
   priority = 900
)
public class GuiRendererThrottleMixin {
   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void throttleBegin(CallbackInfo callback) {
      HudThrottleHooks.beforeRender(callback);
   }

   @Inject(
      method = {"render"},
      at = {@At("TAIL")}
   )
   private void throttleEnd(CallbackInfo callback) {
      HudThrottleHooks.afterRender();
   }

   @Redirect(
      method = {"draw"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;mainRenderTarget()Lcom/mojang/blaze3d/pipeline/RenderTarget;"
      )}
   )
   private RenderTarget redirectTarget(GameRenderer renderer) {
      return HudThrottleHooks.renderTarget(renderer);
   }
}
