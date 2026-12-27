package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class BackpackPreviewBatch {
   private final List<BackpackPreviewBatch.Entry> entries = new ArrayList<>();
   private static final float ю0 = 0.5F;
   private static final float юу = 0.5F;
   private static final float юI = 0.5F;
   private static final float юы = 0.5F;

   public void enqueue(BackpackVariant variant, float x, float y, float width, float height, float alpha) {
      this.entries.add(new BackpackPreviewBatch.Entry(variant, x + width * 0.5F, y + height * 0.5F, alpha, width, height));
   }

   public void clear() {
      this.entries.clear();
   }

   public void extract(GuiGraphicsExtractor graphics, float clipX, float clipY, float clipWidth, float clipHeight) {
      if (!this.entries.isEmpty()) {
         GuiPreviewViewport var6 = GuiPreviewViewport.of(clipX, clipY, clipWidth, clipHeight);

         for (BackpackPreviewBatch.Entry var8 : this.entries) {
            GuiPreviewViewport var9 = GuiPreviewViewport.of(var8.x - var8.width * 0.5F, var8.y - var8.height * 0.5F, var8.width, var8.height);
            if (var9.overlaps(var6)) {
               BackpackPreviewState.Entry var10 = new BackpackPreviewState.Entry(
                  var8.variant, var8.alpha, var9.localX(var8.x), var9.localY(var8.y), var8.width * var9.scaleX(), var8.height * var9.scaleY()
               );
               graphics.guiRenderState
                  .addPicturesInPictureState(new BackpackPreviewState(List.of(var10), var9.x1(), var9.y1(), var9.x2(), var9.y2(), var9.clipWithin(var6)));
            }
         }
      }
   }

   private static record Entry(BackpackVariant variant, float x, float y, float alpha, float width, float height) {
   }
}
