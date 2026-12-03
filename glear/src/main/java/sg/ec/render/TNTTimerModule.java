package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class TNTTimerModule extends Module {
   private static final float ПР = 64.0F;
   private static final int Пр = 0;
   private final EventListener<HudRenderEvent> hudRenderListener = this::onHudRender;
   private static final String MODULE_NAME = new String("TNTTimer");
   private static final String MODULE_DESCRIPTION = new String("Время до взрыва динамита");
   private static final double SEARCH_RADIUS = 64.0;
   private static final String TIME_FORMAT = new String("%.1f сек");
   private static final float TICKS_PER_SECOND = 20.0F;
   private static final double LABEL_HEIGHT_OFFSET = 0.5;
   private static final float HORIZONTAL_PADDING = 6.0F;
   private static final float LABEL_FONT_SIZE = 13.0F;
   private static final float VERTICAL_PADDING = 6.0F;
   private static final float HORIZONTAL_CENTER_FACTOR = 0.5F;
   private static final double BACKGROUND_ALPHA = 125.0;
   private static final float TEXT_PADDING_X = 3.0F;
   private static final float VERTICAL_CENTER_FACTOR = 0.5F;
   private static final float CENTERED_FONT_SIZE = 13.0F;
   private static final double TEXT_ALPHA = 255.0;

   public TNTTimerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
   }

   private void onHudRender(HudRenderEvent event) {
      if (event.getGraphics() != null && MC.player != null && MC.level != null) {
         GuiRenderContext.setMatrix(new Matrix4f());
         float partialTick = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);

         for (PrimedTnt tnt : MC.level.getEntitiesOfClass(PrimedTnt.class, MC.player.getBoundingBox().inflate(64.0), entity -> true)) {
            String text = String.format(Locale.ROOT, Localization.translate(TIME_FORMAT), (float)tnt.getFuse() / 20.0F);
            Vec3 labelPosition = MathUtils.lerp(new Vec3(tnt.xo, tnt.yo, tnt.zo), tnt.position(), partialTick).add(0.0, (double)tnt.getBbHeight() + 0.5, 0.0);
            Vector2f screenPosition = ScreenProjection.projectToScreen(labelPosition);
            if (screenPosition != null) {
               float width = GuiRenderContext.getTextWidth(SdfFonts.medium(), text, 13) + 6.0F;
               float height = GuiRenderContext.getCapHeight(SdfFonts.medium(), 13.0F) + 6.0F;
               float x = screenPosition.x - width * 0.5F;
               float y = screenPosition.y;
               GuiRenderContext.drawRoundedRect(x, y, width, height, 0.0F, ColorUtils.packArgb(15, 15, 16, 125.0));
               GuiRenderContext.drawText(
                  SdfFonts.medium(),
                  text,
                  x + 3.0F,
                  GuiRenderContext.getCenteredY(SdfFonts.medium(), y + height * 0.5F, 13.0F),
                  13,
                  ColorUtils.packArgb(255, 55, 55, 255.0)
               );
            }
         }
      }
   }
}
