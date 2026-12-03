package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.WrapWithCondition;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.StagedVertexBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.GuiIntermediatePass;

@Mixin({GuiRenderer.class})
public class GuiRendererPassCleanupMixin {
   @WrapWithCondition(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/StagedVertexBuffer;endFrame()V"
      )}
   )
   private boolean endBuffersOnFinalPass(StagedVertexBuffer buffer) {
      return !GuiIntermediatePass.isRendering();
   }

   @WrapWithCondition(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/GuiRenderer;clearUnusedOversizedItemRenderers()V"
      )}
   )
   private boolean releaseUnusedOnFinalPass(GuiRenderer renderer) {
      return !GuiIntermediatePass.isRendering();
   }
}
