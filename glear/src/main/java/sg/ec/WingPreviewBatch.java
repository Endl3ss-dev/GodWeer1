package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class WingPreviewBatch {
   private final Map<WingVariant, WingPreviewBatch.AnimationClock> animationClocks = new EnumMap<>(WingVariant.class);
   private final List<WingPreviewBatch.Entry> entries = new ArrayList<>();
   private static final float ЩЬУ = 0.5F;
   private static final float ЩЬб = 0.5F;
   private static final float ЩЬС = 0.5F;
   private static final float ЩЬд = 0.5F;

   public void enqueue(WingVariant variant, float x, float y, float width, float height, float alpha) {
      WingPreviewBatch.AnimationClock var7 = this.animationClocks
         .computeIfAbsent(variant, var0 -> new WingPreviewBatch.AnimationClock(var0.getType().createAnimator()));
      this.entries.add(new WingPreviewBatch.Entry(variant, var7, x + width * 0.5F, y + height * 0.5F, width, height, alpha));
   }

   public void clear() {
      this.entries.clear();
   }

   public void extract(GuiGraphicsExtractor graphics, float clipX, float clipY, float clipWidth, float clipHeight) {
      if (!this.entries.isEmpty()) {
         GuiPreviewViewport var6 = GuiPreviewViewport.of(clipX, clipY, clipWidth, clipHeight);

         for (WingPreviewBatch.Entry var8 : this.entries) {
            GuiPreviewViewport var9 = GuiPreviewViewport.of(var8.x - var8.width * 0.5F, var8.y - var8.height * 0.5F, var8.width, var8.height);
            if (var9.overlaps(var6)) {
               WingPreviewState.Entry var10 = new WingPreviewState.Entry(
                  var8.wing.getType(),
                  var8.preview.animator,
                  var8.preview.advanceAndGetDelta(),
                  var8.alpha,
                  var9.localX(var8.x),
                  var9.localY(var8.y),
                  var8.width * var9.scaleX(),
                  var8.height * var9.scaleY()
               );
               graphics.guiRenderState
                  .addPicturesInPictureState(new WingPreviewState(List.of(var10), var9.x1(), var9.y1(), var9.x2(), var9.y2(), 1.0F, var9.clipWithin(var6)));
            }
         }
      }
   }

   private static final class AnimationClock {
      private final WingAnimator animator;
      private long lastTickNanos = System.nanoTime();
      private static final long анй = 50000000L;
      private static final long анЯ = 5L;
      private static final long анЦ = 4L;

      private AnimationClock(WingAnimator animator) {
         this.animator = animator;
         animator.rest();
      }

      private float advanceAndGetDelta() {
         long var1 = System.nanoTime();
         long var3 = 50000000L;
         if (var1 - this.lastTickNanos > var3 * 5L) {
            this.lastTickNanos = var1 - var3 * 4L;
         }

         while (var1 - this.lastTickNanos >= var3) {
            this.animator.tick();
            this.lastTickNanos += var3;
         }

         return Math.min(1.0F, (float)(var1 - this.lastTickNanos) / (float)var3);
      }
   }

   private static record Entry(WingVariant wing, WingPreviewBatch.AnimationClock preview, float x, float y, float width, float height, float alpha) {
   }
}
