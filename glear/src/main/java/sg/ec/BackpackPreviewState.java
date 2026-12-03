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

public record BackpackPreviewState(
   List<BackpackPreviewState.Entry> previews, int x0, int y0, int x1, int y1, @Nullable ScreenRectangle scissorArea, @Nullable ScreenRectangle bounds
) implements PictureInPictureRenderState {
   public BackpackPreviewState(List<BackpackPreviewState.Entry> previews, int x0, int y0, int x1, int y1, @Nullable ScreenRectangle scissorArea) {
      this(previews, x0, y0, x1, y1, scissorArea, PictureInPictureRenderState.getBounds(x0, y0, x1, y1, scissorArea));
   }

   public float scale() {
      return 1.0F;
   }

   public static record Entry(BackpackVariant variant, float alpha, float x, float y, float width, float height) {
   }
}
