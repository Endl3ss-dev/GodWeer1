package sg.ec.compat;

import net.minecraft.client.gui.navigation.ScreenRectangle;

/** Порт 1.21.4: в 1.21.4 GuiEntityRenderState отсутствует. */
public class GuiEntityRenderState implements PictureInPictureRenderState {
   public ScreenRectangle bounds;

   @Override
   public ScreenRectangle bounds() {
      return this.bounds;
   }
}
