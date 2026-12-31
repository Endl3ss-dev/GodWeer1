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

public record WingPreviewState(
   List<WingPreviewState.Entry> wings, int x0, int y0, int x1, int y1, float scale, @Nullable ScreenRectangle scissorArea, @Nullable ScreenRectangle bounds
) implements PictureInPictureRenderState {
   public WingPreviewState(List<WingPreviewState.Entry> wings, int x0, int y0, int x1, int y1, float scale, @Nullable ScreenRectangle scissorArea) {
      this(wings, x0, y0, x1, y1, scale, scissorArea, PictureInPictureRenderState.getBounds(x0, y0, x1, y1, scissorArea));
   }

   public static record Entry(WingType type, WingAnimator animator, float delta, float alpha, float x, float y, float width, float height) {
   }
}
