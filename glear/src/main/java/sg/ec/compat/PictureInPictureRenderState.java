package sg.ec.compat;

import net.minecraft.client.gui.navigation.ScreenRectangle;

/** Порт 1.21.4: в 1.21.4 PictureInPictureRenderState отсутствует. */
public interface PictureInPictureRenderState {
   ScreenRectangle bounds();

   static ScreenRectangle getBounds(int x0, int y0, int x1, int y1, ScreenRectangle scissorArea) {
      ScreenRectangle rect = new ScreenRectangle(x0, y0, Math.max(0, x1 - x0), Math.max(0, y1 - y0));
      return scissorArea != null ? rect.intersection(scissorArea) : rect;
   }
}
