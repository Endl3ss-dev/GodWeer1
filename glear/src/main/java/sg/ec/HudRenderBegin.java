package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Objects;

public class HudRenderBegin extends HudElement {
   private final EventListener<HudRenderEvent> renderListener = new EventListener<HudRenderEvent>() {
      {
         Objects.requireNonNull(HudRenderBegin.this);
      }

      public void onEvent(HudRenderEvent event) {
         this.handleEvent(event);
      }

      public void handleEvent(HudRenderEvent event) {
         HudRenderBegin.this.onHudRender(event);
      }

      @Override
      public int getPriority() {
         return 200;
      }
   };
   private static final String INTERNAL_HUD_NAME = new String("hud_without_config");

   public void onHudRender(HudRenderEvent event) {
      HudObstacleAvoidance.update();
      GuiDrawing.reset();
      ThemePanels.clearDeferredShine();
      DeferredHudTextures.clear();
      GuiRenderContext.resetOpacity();
      GuiRenderContext.resetTransform();
      GuiDrawing.beginBatch(SdfFonts.medium(), SdfFonts.icons());
   }

   public HudRenderBegin() {
      super(INTERNAL_HUD_NAME, 0.0F, 0.0F, 0.0F, 0.0F);
   }
}
