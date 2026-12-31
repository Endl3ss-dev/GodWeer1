package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.jspecify.annotations.Nullable;

public record HatPreviewState(
   List<HatPreviewState.Entry> hats, int x0, int y0, int x1, int y1, float scale, @Nullable ScreenRectangle scissorArea, @Nullable ScreenRectangle bounds
) implements PictureInPictureRenderState {
   public HatPreviewState(List<HatPreviewState.Entry> hats, int x0, int y0, int x1, int y1, float scale, @Nullable ScreenRectangle scissorArea) {
      this(hats, x0, y0, x1, y1, scale, scissorArea, PictureInPictureRenderState.getBounds(x0, y0, x1, y1, scissorArea));
   }

   public static record Entry(
      HatDefinition hat,
      float alpha,
      float x,
      float y,
      float width,
      float height,
      boolean pet,
      boolean legacyYDown,
      @Nullable CosmeticAnimationClip animation,
      float time,
      CosmeticPreviewStyle style
   ) {
      public Entry(HatDefinition hat, float alpha, float x, float y, float width, float height, boolean pet, boolean legacyYDown) {
         this(hat, alpha, x, y, width, height, pet, legacyYDown, null, 0.0F, CosmeticPreviewStyle.DEFAULT);
      }

      public Entry(
         HatDefinition hat,
         float alpha,
         float x,
         float y,
         float width,
         float height,
         boolean pet,
         boolean legacyYDown,
         @Nullable CosmeticAnimationClip animation,
         float time
      ) {
         this(hat, alpha, x, y, width, height, pet, legacyYDown, animation, time, CosmeticPreviewStyle.DEFAULT);
      }
   }
}
