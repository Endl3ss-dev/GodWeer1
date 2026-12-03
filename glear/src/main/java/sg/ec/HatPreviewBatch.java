package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class HatPreviewBatch {
   private final List<HatPreviewBatch.Entry> entries = new ArrayList<>();
   private static final String сЙ诶 = new String("boar");
   private static final long сЙм = 120000000000L;
   private static final float сЙь = 1.0E9F;
   private static final float сЙи = 15.0F;
   private static final float сЙе = 205.0F;
   private static final float сЙМ = 0.5F;
   private static final float сЙч = 0.5F;
   private static final float сЙп = 0.5F;
   private static final float сЙЫ = 0.5F;
   private static final String сЙБ = new String("apple");
   private static final String сЙ西 = new String("lamb");
   private static final String сЙК = new String("cat_tabby");
   private static final String сЙ弟 = new String("cat_black");
   private static final String сЙО = new String("cat_calico");
   private static final Set<String> LEGACY_Y_DOWN_PETS = Set.of(сЙ诶, сЙБ, сЙ西, сЙК, сЙ弟, сЙО);

   public void enqueue(
      HatDefinition hat,
      float x,
      float y,
      float width,
      float height,
      float alpha,
      boolean pet,
      CosmeticAnimationClip animation,
      float time,
      CosmeticPreviewStyle style
   ) {
      this.entries
         .add(
            new HatPreviewBatch.Entry(
               hat, x + width * 0.5F, y + height * 0.5F, alpha, width, height, pet, pet && LEGACY_Y_DOWN_PETS.contains(hat.key()), animation, time, style
            )
         );
   }

   public void extract(GuiGraphicsExtractor graphics, float clipX, float clipY, float clipWidth, float clipHeight) {
      if (!this.entries.isEmpty()) {
         GuiPreviewViewport var6 = GuiPreviewViewport.of(clipX, clipY, clipWidth, clipHeight);

         for (HatPreviewBatch.Entry var8 : this.entries) {
            GuiPreviewViewport var9 = GuiPreviewViewport.of(var8.x - var8.width * 0.5F, var8.y - var8.height * 0.5F, var8.width, var8.height);
            if (var9.overlaps(var6)) {
               HatPreviewState.Entry var10 = new HatPreviewState.Entry(
                  var8.hat,
                  var8.alpha,
                  var9.localX(var8.x),
                  var9.localY(var8.y),
                  var8.width * var9.scaleX(),
                  var8.height * var9.scaleY(),
                  var8.pet,
                  var8.legacyYDown,
                  var8.animation,
                  var8.time,
                  var8.style
               );
               graphics.guiRenderState
                  .addPicturesInPictureState(new HatPreviewState(List.of(var10), var9.x1(), var9.y1(), var9.x2(), var9.y2(), 1.0F, var9.clipWithin(var6)));
            }
         }
      }
   }

   public void clear() {
      this.entries.clear();
   }

   public void enqueue(HatDefinition hat, float x, float y, float width, float height, float alpha, boolean pet) {
      this.enqueue(hat, x, y, width, height, alpha, pet, null);
   }

   public void enqueue(HatDefinition hat, float x, float y, float width, float height, float alpha, boolean pet, CosmeticAnimationClip animation) {
      float var9 = (float)(System.nanoTime() % 120000000000L) / 1.0E9F;
      this.enqueue(
         hat,
         x,
         y,
         width,
         height,
         alpha,
         pet,
         animation,
         var9,
         new CosmeticPreviewStyle(15.0F, 205.0F, 1.0F, CosmeticRenderOptions.forKey("hats/" + hat.key()).copyAppearance(), !pet, null)
      );
   }

   public void enqueue(HatDefinition hat, float x, float y, float width, float height, float alpha) {
      this.enqueue(hat, x, y, width, height, alpha, false);
   }

   private static record Entry(
      HatDefinition hat,
      float x,
      float y,
      float alpha,
      float width,
      float height,
      boolean pet,
      boolean legacyYDown,
      CosmeticAnimationClip animation,
      float time,
      CosmeticPreviewStyle style
   ) {
   }
}
