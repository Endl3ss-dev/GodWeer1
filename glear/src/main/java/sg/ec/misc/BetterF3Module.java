package sg.ec.misc;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class BetterF3Module extends Module {
   private static final float 必У = 6.0F;
   private static final float 必б = 0.0F;
   private static final float 必С = 0.0F;
   private static final float 必д = 0.0F;
   private static final float 必И = 0.0F;
   private static final float 必9 = 0.0F;
   private static final float 必к = 0.0F;
   private final EventListener<HudRenderEvent> renderListener = this::onHudRender;
   private static final String MODULE_NAME = new String("BetterF3");
   private static final String MODULE_DESCRIPTION = new String("Заменяет стандартный F3 компактной панелью: FPS, пинг, координаты, скорость");
   private static final String FPS_LABEL = new String("FPS");
   private static final String LATENCY_LABEL = new String("Пинг");
   private static final String POSITION_LABEL = new String("XYZ");
   private static final String POSITION_FORMAT = new String("%.1f  %.1f  %.1f");
   private static final String DIRECTION_LABEL = new String("Направление");
   private static final String SPEED_LABEL = new String("Скорость");
   private static final String SPEED_FORMAT = new String("%.2f б/с");
   private static final float PANEL_BASE_HEIGHT = 33.0F;
   private static final float ROW_HEIGHT = 12.0F;
   private static final float PANEL_X = 6.0F;
   private static final float PANEL_Y = 6.0F;
   private static final float PANEL_WIDTH = 150.0F;
   private static final float PANEL_CORNER_RADIUS = 8.0F;
   private static final String PANEL_TITLE = new String("Debug");
   private static final float TITLE_X = 14.0F;
   private static final float TITLE_Y = 13.0F;
   private static final float FIRST_ROW_Y = 31.0F;
   private static final float LABEL_X = 14.0F;
   private static final float VALUE_RIGHT_EDGE = 148.0F;
   private static final float ROW_SPACING = 12.0F;
   private static final String NO_CONNECTION_TEXT = new String("—");
   private static final String NO_PLAYER_INFO_TEXT = new String("—");
   private static final double TICKS_PER_SECOND = 20.0;

   private double getHorizontalSpeed() {
      Vec3 velocity = MC.player.getDeltaMovement();
      return Math.hypot(velocity.x, velocity.z) * 20.0;
   }

   private void onHudRender(HudRenderEvent event) {
      if (this.isEnabled() && MC.player != null && MC.level != null && MC.getDebugOverlay().showDebugScreen()) {
         String[][] rows = new String[][]{
            {FPS_LABEL, String.valueOf(MC.getFps())},
            {LATENCY_LABEL, this.getLatencyText()},
            {POSITION_LABEL, String.format(Locale.US, POSITION_FORMAT, MC.player.getX(), MC.player.getY(), MC.player.getZ())},
            {DIRECTION_LABEL, MC.player.getDirection().getSerializedName()},
            {SPEED_LABEL, String.format(Locale.US, SPEED_FORMAT, this.getHorizontalSpeed())}
         };
         float height = 33.0F + 12.0F * (float)rows.length;
         GuiRenderContext.setMatrix(new Matrix4f());
         GuiDrawing.beginBatch(SdfFonts.medium());

         try {
            GuiDrawing.drawThemedPanel(6.0F, 6.0F, 150.0F, height, 8.0F);
            GuiDrawing.drawText(SdfFonts.medium(), PANEL_TITLE, 14.0F, 13.0F, 11, ThemeEditor.Я(ThemeColorRole.MAIN));
            float y = 31.0F;

            for (String[] row : rows) {
               GuiDrawing.drawText(SdfFonts.medium(), row[0], 14.0F, y, 10, ThemeEditor.Я(ThemeColorRole.WINDOW_SUR_TEXT));
               float valueWidth = GuiRenderContext.getTextWidth(SdfFonts.medium(), row[1], 10);
               GuiDrawing.drawText(SdfFonts.medium(), row[1], 148.0F - valueWidth, y, 10, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
               y += 12.0F;
            }
         } finally {
            GuiDrawing.endBatch(SdfFonts.medium());
         }
      }
   }

   private String getLatencyText() {
      if (MC.getConnection() == null) {
         return NO_CONNECTION_TEXT;
      } else {
         PlayerInfo playerInfo = MC.getConnection().getPlayerInfo(MC.player.getUUID());
         return playerInfo == null ? NO_PLAYER_INFO_TEXT : playerInfo.getLatency() + " ms";
      }
   }

   public BetterF3Module() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MISC);
   }

   public static boolean isReplacementEnabled() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         BetterF3Module module = DimasikClient.getInstance().getManagers().getModules().getBetterF3();
         return module != null && module.isEnabled();
      } else {
         return false;
      }
   }
}
