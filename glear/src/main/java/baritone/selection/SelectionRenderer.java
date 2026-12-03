package baritone.selection;

import baritone.api.event.events.RenderEvent;
import baritone.api.event.listener.AbstractGameEventListener;
import baritone.api.selection.ISelection;
import baritone.utils.IRenderer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;

public class SelectionRenderer implements IRenderer, AbstractGameEventListener {
   public static final double SELECTION_BOX_EXPANSION = 0.005;
   private final SelectionManager manager;

   @Override
   public void onRenderPass(RenderEvent var1) {
      IRenderer.beginFrame(Minecraft.getInstance().player, var1.getPartialTicks());
      renderSelections(var1.getModelViewStack(), this.manager.getSelections());
   }

   public static void renderSelections(PoseStack var0, ISelection[] var1) {
      float var2 = settings.selectionOpacity.value;
      boolean sx = settings.renderSelectionIgnoreDepth.value;
      float sxx = settings.selectionLineWidth.value;
      if (settings.renderSelection.value && var1.length != 0) {
         BufferBuilder sxxx = IRenderer.startLines(settings.colorSelection.value, var2);

         for (ISelection sxxxx : var1) {
            IRenderer.emitAABB(sxxx, var0, sxxxx.aabb(), 0.005, sxx);
         }

         if (settings.renderSelectionCorners.value) {
            IRenderer.glColor(settings.colorSelectionPos1.value, var2);

            for (ISelection sxxxx : var1) {
               IRenderer.emitAABB(sxxx, var0, new AABB(sxxxx.pos1()), sxx);
            }

            IRenderer.glColor(settings.colorSelectionPos2.value, var2);

            for (ISelection sxxxx : var1) {
               IRenderer.emitAABB(sxxx, var0, new AABB(sxxxx.pos2()), sxx);
            }
         }

         IRenderer.endLines(sxxx, sx);
      }
   }

   SelectionRenderer(baritone.Baritone var1, SelectionManager var2) {
      this.manager = var2;
      var1.getGameEventHandler().registerEventListener(this);
   }
}
