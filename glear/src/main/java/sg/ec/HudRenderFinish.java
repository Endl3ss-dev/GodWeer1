package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;

public class HudRenderFinish extends HudElement {
   private final EventListener<HudRenderEvent> renderListener = new EventListener<HudRenderEvent>() {
      {
         Objects.requireNonNull(HudRenderFinish.this);
      }

      @Override
      public int getPriority() {
         return -50;
      }

      public void onEvent(HudRenderEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(HudRenderEvent event) {
         HudRenderFinish.this.onHudRender(event);
      }
   };
   private static final String INTERNAL_HUD_NAME = new String("hud_without_config");

   public HudRenderFinish() {
      super(INTERNAL_HUD_NAME, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   public void onHudRender(HudRenderEvent event) {
      GuiDrawing.finish();
      ThemePanels.flushDeferredShine();
      DeferredHudTextures.flush();
      GuiRenderContext.resetOpacity();
      GuiRenderContext.resetTransform();
   }
}
