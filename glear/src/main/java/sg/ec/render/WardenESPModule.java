package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Locale;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector2f;

public final class WardenESPModule extends Module {
   private final WardenChestTracker chestTracker = new WardenChestTracker();
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<WorldRenderEvent> worldRenderListener = this::onWorldRender;
   private final EventListener<HudRenderEvent> hudRenderListener = this::onHudRender;
   private static final String MODULE_NAME = new String("Warden ESP");
   private static final String MODULE_DESCRIPTION = new String("Отображает сундуки в городе варденов с таймером возрождения");
   private static final double BOX_ALPHA = 255.0;
   private static final double LABEL_HEIGHT_OFFSET = 0.6;
   private static final long MILLIS_PER_SECOND = 1000L;
   private static final String TIME_FORMAT = new String("%02d:%02d");
   private static final float LABEL_HORIZONTAL_PADDING = 28.0F;
   private static final float LABEL_HEIGHT = 22.0F;
   private static final float LABEL_X_CENTERING = 0.5F;
   private static final float LABEL_Y_CENTERING = 0.5F;
   private static final float LABEL_CORNER_RADIUS = 6.0F;
   private static final double LABEL_BACKGROUND_ALPHA = 210.0;
   private static final float CHEST_ICON_X_OFFSET = 4.0F;
   private static final float CHEST_ICON_Y_OFFSET = 3.0F;
   private static final float CHEST_ICON_SCALE = 0.9F;
   private static final float TEXT_X_OFFSET = 22.0F;
   private static final float TEXT_Y_CENTERING = 0.5F;
   private static final float TIME_FONT_SIZE = 11.0F;
   private static final double TIME_TEXT_ALPHA = 255.0;

   public WardenChestTracker getChestTracker() {
      return this.chestTracker;
   }

   private void onWorldRender(WorldRenderEvent event) {
      if (MC.level != null && WardenCityRegion.isOverworld(MC.level)) {
         VertexConsumer vertices = event.getBuffers().getBuffer(XrayRenderTypes.LINES);
         Vec3 cameraPosition = event.getCameraPosition();
         int color = ColorUtils.packArgb(255, 100, 100, 255.0);

         for (BlockPos position : this.chestTracker.getChestPositions()) {
            if (this.chestTracker.getCountdown(position) == null) {
               WorldGeometryRenderer.drawBox(
                  event.getPoseStack(),
                  vertices,
                  cameraPosition,
                  (double)position.getX(),
                  (double)position.getY(),
                  (double)position.getZ(),
                  (double)position.getX() + 1.0,
                  (double)position.getY() + 1.0,
                  (double)position.getZ() + 1.0,
                  color,
                  false
               );
            }
         }
      }
   }

   private void onHudRender(HudRenderEvent event) {
      if (event.getGraphics() != null && MC.level != null && WardenCityRegion.isOverworld(MC.level)) {
         GuiRenderContext.setMatrix(new Matrix4f());

         for (BlockPos position : this.chestTracker.getChestPositions()) {
            WardenChestTracker.Countdown countdown = this.chestTracker.getCountdown(position);
            if (countdown != null) {
               Vector2f screenPosition = ScreenProjection.projectToScreen(Vec3.atCenterOf(position).add(0.0, 0.6, 0.0));
               if (screenPosition != null) {
                  int seconds = (int)(countdown.remainingMillis() / 1000L);
                  String timeText = String.format(Locale.US, TIME_FORMAT, seconds / 60, seconds % 60);
                  float textWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), timeText, 11);
                  float width = 28.0F + textWidth;
                  float height = 22.0F;
                  float x = screenPosition.x - width * 0.5F;
                  float y = screenPosition.y - height * 0.5F;
                  GuiRenderContext.drawRoundedRect(x, y, width, height, 6.0F, ColorUtils.packArgb(11, 11, 13, 210.0));
                  GuiRenderContext.drawItem(Items.CHEST.getDefaultInstance(), x + 4.0F, y + 3.0F, 0.9F, false);
                  GuiRenderContext.drawText(
                     SdfFonts.medium(),
                     timeText,
                     x + 22.0F,
                     GuiRenderContext.getCenteredY(SdfFonts.medium(), y + height * 0.5F, 11.0F),
                     11,
                     ColorUtils.packArgb(238, 247, 255, 255.0)
                  );
               }
            }
         }
      }
   }

   private void onPlayerTick(PlayerTickEvent event) {
      this.chestTracker.update();
   }

   public WardenESPModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
   }
}
