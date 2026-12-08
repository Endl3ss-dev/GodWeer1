package sg.ec.movement;

import java.util.List;
import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.ChatMessages;
import sg.ec.EventListener;
import sg.ec.GuiDrawing;
import sg.ec.HudRenderEvent;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.PlayerTickEvent;
import sg.ec.SdfFonts;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.ThemeColorRole;
import sg.ec.ThemeEditor;
import sg.ec.measure.ElytraSpeedMeter;

/**
 * ElytraSpeedTest — a repeatable speed measurement rig for the elytra modules.
 *
 * <p>Built for testing a bypass: the anti-cheat prints a line per tick ({@code GT}, dY, dXZ), and the
 * only honest way to judge a module is to line those up against how far the player actually moved in
 * a fixed amount of time. Doing it by hand, as a few remembered numbers, cannot separate a module that
 * accelerates from one that starts slow, and cannot be repeated exactly.
 *
 * <p>This module and {@code .speedtest} command do the bookkeeping:
 *
 * <ul>
 *   <li>{@code start [имя]} opens a window that begins on its own the moment the player is moving, so
 *       switching the module on together with the jump does not record the standstill;</li>
 *   <li>{@code stop} closes it early and still records the attempt;</li>
 *   <li>{@code list} shows every attempt with average, peak, the first and second second separately
 *       and the height gained, plus the mean of all of them;</li>
 *   <li>{@code show} prints the trajectory of the last window, so the shape of the run is visible;</li>
 *   <li>{@code clear} resets the table.</li>
 * </ul>
 *
 * <p>The HUD shows the live figure with the game tick, which is the value the console log is indexed
 * by, and the last few trajectory points. It draws only while the module is enabled, so it costs
 * nothing in normal play.
 */
public final class ElytraSpeedTestModule extends Module {
   private static final String MODULE_NAME = new String("ElytraSpeedTest");
   private static final String MODULE_DESCRIPTION = new String("Замеряет BPS и траекторию полёта для теста байпасов");
   private static final String LABEL_WINDOW = new String("Окно, мс");
   private static final String LABEL_HUD = new String("HUD");
   private static final String LABEL_HUD_LINES = new String("Строк траектории");

   private static final float HUD_X = 6.0F;
   private static final float HUD_Y = 120.0F;
   private static final float LINE_HEIGHT = 11.0F;
   /** Point size for the HUD text; drawText takes it as an int, not a float. */
   private static final int HUD_FONT_SIZE = 12;

   private final ElytraSpeedMeter meter = new ElytraSpeedMeter();
   private final SliderSetting window = new SliderSetting(LABEL_WINDOW, 2000.0F, 500.0F, 10000.0F).withStep(250.0F);
   private final BooleanSetting drawHud = new BooleanSetting(LABEL_HUD, true);
   private final SliderSetting hudLines = new SliderSetting(LABEL_HUD_LINES, 4.0F, 0.0F, 12.0F).withStep(1.0F);

   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;

   /** Position from the previous tick, the basis of every distance measurement. */
   private Vec3 previousPosition;
   private int lastTick = Integer.MIN_VALUE;

   public ElytraSpeedTestModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.playerTickEventListener = this::onPlayerTick;
      this.hudRenderEventListener = this::onHudRender;
      this.addSettings(new Setting[]{this.window, this.drawHud, this.hudLines});
   }

   @Override
   public void onEnable() {
      this.previousPosition = null;
      this.lastTick = Integer.MIN_VALUE;
   }

   @Override
   public void onDisable() {
      // A window left open would keep growing after the test is over; close and keep the attempt.
      this.meter.finish();
      this.meter.disarm();
      this.previousPosition = null;
   }

   private void onPlayerTick(PlayerTickEvent event) {
      if (MC.player == null || MC.level == null) {
         return;
      }
      int tick = MC.player.tickCount;
      if (tick == this.lastTick) {
         return;
      }
      this.lastTick = tick;

      Vec3 position = MC.player.position();
      Vec3 previous = this.previousPosition == null ? position : this.previousPosition;
      this.previousPosition = position;

      this.meter.onTick(
         position.x, position.y, position.z,
         previous.x, previous.y, previous.z,
         MC.player.getDeltaMovement().y,
         MC.player.isFallFlying(),
         MC.player.onGround(),
         MC.level.getGameTime(),
         tick
      );
   }

   private void onHudRender(HudRenderEvent event) {
      if (!this.drawHud.getValue() || MC.player == null) {
         return;
      }
      if (!this.meter.isRunning() && !this.meter.isArmed() && this.meter.attempts().isEmpty()) {
         return;
      }

      int lines = this.hudLines.getValue().intValue();
      List<String> live = lines > 0 ? this.meter.liveTrajectory(lines) : List.of();

      GuiDrawing.beginBatch(SdfFonts.medium());
      try {
         float y = HUD_Y;
         GuiDrawing.drawText(SdfFonts.medium(), "Скорость: " + this.meter.liveSummary(), HUD_X, y, HUD_FONT_SIZE, ThemeEditor.Я(ThemeColorRole.MAIN));
         y += LINE_HEIGHT;
         GuiDrawing.drawText(
            SdfFonts.medium(),
            "GT " + (MC.level == null ? 0L : MC.level.getGameTime()) + "  попыток: " + this.meter.attempts().size(),
            HUD_X,
            y,
            HUD_FONT_SIZE,
            ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT)
         );
         y += LINE_HEIGHT;
         for (String line : live) {
            GuiDrawing.drawText(SdfFonts.medium(), line, HUD_X, y, HUD_FONT_SIZE, ThemeEditor.Я(ThemeColorRole.WINDOW_TEXT));
            y += LINE_HEIGHT;
         }
      } finally {
         GuiDrawing.endBatch(SdfFonts.medium());
      }
   }

   // --- Command-facing API -------------------------------------------------

   public void start(String label) {
      this.previousPosition = null;
      this.meter.arm(label, (long)this.window.getValue().floatValue());
   }

   public ElytraSpeedMeter.Attempt stop() {
      return this.meter.finish();
   }

   public List<String> report() {
      return this.meter.report();
   }

   public List<String> trajectory() {
      return this.meter.trajectory();
   }

   public void clear() {
      this.meter.clearAttempts();
   }

   public ElytraSpeedMeter meter() {
      return this.meter;
   }

   /** Prints the whole table to chat, used by the command and by the HUD toggle. */
   public void printReport() {
      for (String line : this.meter.report()) {
         ChatMessages.show(line);
      }
   }

   public void printTrajectory() {
      for (String line : this.meter.trajectory()) {
         ChatMessages.show(line);
      }
   }
}
