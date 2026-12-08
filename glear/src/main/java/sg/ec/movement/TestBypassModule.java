package sg.ec.movement;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import net.minecraft.world.phys.Vec3;
import sg.ec.BooleanSetting;
import sg.ec.ChatMessages;
import sg.ec.ClientTextFormatting;
import sg.ec.EventListener;
import sg.ec.HudRenderEvent;
import sg.ec.Module;
import sg.ec.ModuleCategory;
import sg.ec.ModuleRegistry;
import sg.ec.PacketReceiveEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.ServerTickRateEstimator;
import sg.ec.Setting;
import sg.ec.SliderSetting;
import sg.ec.measure.BypassSessionStore;
import sg.ec.measure.FlagTimeline;

/**
 * TestBypass — a session-based recorder for building an elytra bypass against an anti-cheat.
 *
 * <p><b>The problem it solves.</b> Tuning a bypass by eye produces numbers with no timing and no
 * record of what the server complained about. The anti-cheat prints a verdict per tick with a game
 * tick and a simulation counter; the useful question is always "what was my speed on <em>that</em>
 * tick", and answering it needs both streams on one clock.
 *
 * <p><b>What a session holds.</b> Everything is appended to one {@code session.log} per session, so a
 * series of runs stays in one place:
 *
 * <ul>
 *   <li>an attempt header with its number, start time and duration;</li>
 *   <li>a snapshot of the settings of <em>every enabled movement module</em>, not just this one -
 *       the run is meaningless without knowing the thrust, ceiling and smooth values it ran with;</li>
 *   <li>per-tick samples: offset in {@code mm:ss.cc}, game tick, position, speed, vertical speed and
 *       whether the player was gliding;</li>
 *   <li>every set-back, with its offset, tick and the speed at that moment;</li>
 *   <li>every anti-cheat flag, timed the same way, so it can be placed next to a sample;</li>
 *   <li>a summary with average and peak speed, height gained and the flag count.</li>
 * </ul>
 *
 * <p>Chat, kills, deaths and join/leave messages are never written: {@link FlagTimeline} keeps only
 * lines that look like an anti-cheat verdict.
 */
public final class TestBypassModule extends Module {
   private static final String MODULE_NAME = new String("TestBypass");
   private static final String MODULE_DESCRIPTION = new String("Записывает попытки полёта, флаги и откаты анти-чита в сессию");
   private static final String LABEL_CAPTURE = new String("Писать автоматически");
   private static final String LABEL_DURATION = new String("Длительность, мс");
   private static final String LABEL_HUD = new String("HUD");
   private static final String LABEL_SETTINGS = new String("Снимок настроек");

   private static final long DEFAULT_DURATION_MS = 4000L;
   /** Modules whose settings are snapshotted: everything that can change how a glide moves. */
   private static final String[] SNAPSHOT_MODULES = {
      "ElytraFlyClimb", "ElytraFlyCreative", "ElytraFly", "ElytraBooster",
      "ElytraMotion", "GrimGlide", "Flight", "ElytraSpeedTest"
   };
   private static final float HUD_X = 6.0F;
   private static final float HUD_Y = 150.0F;
   private static final float LINE_HEIGHT = 11.0F;
   /** Point size for the HUD text; drawText takes it as an int, not a float. */
   private static final int HUD_FONT_SIZE = 12;

   private final BooleanSetting autoCapture = new BooleanSetting(LABEL_CAPTURE, true);
   private final SliderSetting duration = new SliderSetting(LABEL_DURATION, DEFAULT_DURATION_MS, 1000.0F, 30000.0F).withStep(500.0F);
   private final BooleanSetting drawHud = new BooleanSetting(LABEL_HUD, true);
   private final BooleanSetting snapshotSettings = new BooleanSetting(LABEL_SETTINGS, true);

   private final FlagTimeline flags = new FlagTimeline();
   private final List<Sample> samples = new ArrayList<>();

   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;

   private String session = "";
   private boolean recording;
   private boolean armed;
   private long startNanos;
   private long startGameTime;
   private int startTick;
   private double startY;
   private double peakY;
   private double lowestY;
   private double peakBps;
   private double currentBps;
   private Vec3 previousPosition;
   private int lastTick = Integer.MIN_VALUE;
   private int attempts;
   private int setbackCount;
   private int flagCount;
   private String lastFlag = "";
   private String label = "";

   /** One recorded tick. */
   private static record Sample(long offsetMs, long gameTime, int tick, double x, double y, double z, double bps, double dy, boolean gliding) {
   }

   public TestBypassModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.playerTickEventListener = this::onPlayerTick;
      this.packetReceiveEventListener = this::onPacketReceive;
      this.hudRenderEventListener = this::onHudRender;
      this.addSettings(new Setting[]{this.autoCapture, this.duration, this.drawHud, this.snapshotSettings});
   }

   @Override
   public void onDisable() {
      if (this.recording) {
         this.stopAttempt();
      }
      this.armed = false;
      this.previousPosition = null;
   }

   // --- Session control, driven by the command ---------------------------------

   public void createSession(String name) {
      try {
         BypassSessionStore.create(name);
         this.session = name;
         this.attempts = BypassSessionStore.attemptCount(name);
         ChatMessages.show("Сессия \"" + name + "\" создана: " + BypassSessionStore.sessionDir(name));
      } catch (IOException exception) {
         ChatMessages.show("Не удалось создать сессию: " + exception.getMessage());
      }
   }

   public void deleteSession(String name) {
      try {
         boolean deleted = BypassSessionStore.delete(name);
         if (name.equalsIgnoreCase(this.session)) {
            this.session = "";
         }
         ChatMessages.show(deleted ? "Сессия \"" + name + "\" удалена." : "Сессии \"" + name + "\" нет.");
      } catch (IOException exception) {
         ChatMessages.show("Не удалось удалить сессию: " + exception.getMessage());
      }
   }

   public List<String> sessions() {
      return BypassSessionStore.listSessions();
   }

   public String session() {
      return this.session;
   }

   public void selectSession(String name) {
      this.session = name;
      this.attempts = BypassSessionStore.attemptCount(name);
   }

   public void clearSession() {
      this.session = "";
   }

   public List<String> attemptHeaders() {
      return this.session.isBlank() ? List.of() : BypassSessionStore.attemptHeaders(this.session);
   }

   public List<String> viewAttempt(int number) {
      return this.session.isBlank() ? List.of("Сессия не выбрана.") : BypassSessionStore.readAttempt(this.session, number);
   }

   /** Starts an attempt. The window begins on the first tick where the player is actually moving. */
   public void beginAttempt(String label) {
      if (this.session.isBlank()) {
         ChatMessages.show("Сначала создай сессию: .testbypass create <название>");
         return;
      }
      this.armed = true;
      this.recording = false;
      this.label = label == null ? "" : label;
      this.previousPosition = null;
      this.samples.clear();
      this.startY = 0.0;
      this.peakY = 0.0;
      this.lowestY = 0.0;
      this.peakBps = 0.0;
      this.currentBps = 0.0;
      this.setbackCount = 0;
      this.flagCount = 0;
      this.lastFlag = "";
      ChatMessages.show("Запись вооружена — начнётся с первого движения.");
   }

   /** Closes the attempt, writes it to the session log and reports the summary. */
   public void stopAttempt() {
      if (!this.recording) {
         this.armed = false;
         ChatMessages.show("Запись не идёт.");
         return;
      }
      this.recording = false;
      this.armed = false;

      long durationMs = (System.nanoTime() - this.startNanos) / 1_000_000L;
      double travelled = this.totalDistance();
      double average = durationMs <= 0L ? 0.0 : travelled / (durationMs / 1000.0);
      this.attempts++;

      List<String> lines = new ArrayList<>();
      lines.add("=== ATTEMPT #" + this.attempts + " " + (this.label.isBlank() ? "" : "(" + this.label + ")"));
      lines.add("  started: " + BypassSessionStore.stamp());
      lines.add("  duration: " + BypassSessionStore.clock(durationMs) + " (" + durationMs + " ms)");
      lines.add("  server TPS: " + String.format(Locale.ROOT, "%.1f", ServerTickRateEstimator.getTicksPerSecond()));
      lines.add("  settings:");
      if (this.snapshotSettings.getValue()) {
         lines.addAll(this.settingsLines());
      } else {
         lines.add("  (снимок отключён)");
      }
      lines.add("  summary: avg " + String.format(Locale.ROOT, "%.2f", average)
         + " BPS, peak " + String.format(Locale.ROOT, "%.2f", this.peakBps)
         + ", climbed " + String.format(Locale.ROOT, "%.2f", this.peakY - this.startY)
         + ", lowest " + String.format(Locale.ROOT, "%.2f", this.lowestY)
         + ", setbacks " + this.setbackCount
         + ", flags " + this.flagCount);
      lines.add("  samples:");
      for (Sample sample : this.samples) {
         lines.add(
            "    " + BypassSessionStore.clock(sample.offsetMs())
               + " GT" + sample.gameTime()
               + String.format(Locale.ROOT, " x%.2f y%.2f z%.2f", sample.x(), sample.y(), sample.z())
               + String.format(Locale.ROOT, " bps%.2f dy%+.3f", sample.bps(), sample.dy())
               + (sample.gliding() ? " glide" : " -")
         );
      }
      if (!this.flags.isEmpty()) {
         lines.add("  flags:");
         for (FlagTimeline.Flag flag : this.flags.flags()) {
            lines.add(
               "    " + BypassSessionStore.clock(flag.offsetMs())
                  + " GT" + flag.gameTime()
                  + " [" + flag.engine() + "] " + BypassSessionStore.clean(flag.text())
            );
         }
      }
      lines.add("=== END ATTEMPT #" + this.attempts);
      lines.add("");

      try {
         BypassSessionStore.append(this.session, lines);
         ChatMessages.show(
            "Попытка #" + this.attempts + " записана: avg " + String.format(Locale.ROOT, "%.1f", average)
               + " BPS, пик " + String.format(Locale.ROOT, "%.1f", this.peakBps)
               + ", откатов " + this.setbackCount + ", флагов " + this.flagCount
         );
      } catch (IOException exception) {
         ChatMessages.show("Не удалось записать попытку: " + exception.getMessage());
      }

      this.flags.reset(0L);
      this.samples.clear();
   }

   // --- Tick and packet handling ----------------------------------------------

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
      double horizontalMove = this.previousPosition == null
         ? 0.0
         : Math.hypot(position.x - this.previousPosition.x, position.z - this.previousPosition.z);
      Vec3 previous = this.previousPosition == null ? position : this.previousPosition;
      this.previousPosition = position;

      if (!this.recording) {
         if (!this.armed) {
            return;
         }
         if (horizontalMove < 0.005 && !MC.player.isFallFlying()) {
            return;
         }
         this.startRecording(position, tick);
      }

      long offsetMs = (System.nanoTime() - this.startNanos) / 1_000_000L;
      if (offsetMs >= (long)this.duration.getValue().floatValue()) {
         this.stopAttempt();
         return;
      }

      double moved = position.distanceTo(previous);
      this.currentBps = moved / 0.05;
      this.peakBps = Math.max(this.peakBps, this.currentBps);
      this.peakY = Math.max(this.peakY, position.y);
      this.lowestY = Math.min(this.lowestY, position.y);

      if (this.samples.size() < 4000) {
         this.samples.add(
            new Sample(
               offsetMs,
               MC.level.getGameTime(),
               tick,
               position.x,
               position.y,
               position.z,
               this.currentBps,
               MC.player.getDeltaMovement().y,
               MC.player.isFallFlying()
            )
         );
      }
   }

   private void startRecording(Vec3 position, int tick) {
      this.recording = true;
      this.armed = false;
      this.startNanos = System.nanoTime();
      this.startGameTime = MC.level == null ? 0L : MC.level.getGameTime();
      this.startTick = tick;
      this.startY = position.y;
      this.peakY = position.y;
      this.lowestY = position.y;
      this.flags.reset(this.startNanos);
      this.setbackCount = 0;
      this.flagCount = 0;
   }

   private void onPacketReceive(PacketReceiveEvent event) {
      if (MC.player == null) {
         return;
      }

      if (event.getPacket() instanceof ClientboundSystemChatPacket packet) {
         String text = ClientTextFormatting.plainComponent(packet.content());
         if (this.flags.accept(text, MC.level == null ? 0L : MC.level.getGameTime(), MC.player.tickCount)) {
            this.flagCount++;
            this.lastFlag = BypassSessionStore.clock(this.offsetMs()) + " " + text;
         }
         return;
      }

      // A set-back is the server refusing the predicted position: record the speed at that moment,
      // because that is the number the bypass has to bring down.
      if (this.recording && event.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.setbackCount++;
         this.samples.add(
            new Sample(
               this.offsetMs(),
               MC.level == null ? 0L : MC.level.getGameTime(),
               MC.player.tickCount,
               MC.player.getX(),
               MC.player.getY(),
               MC.player.getZ(),
               this.currentBps,
               MC.player.getDeltaMovement().y,
               MC.player.isFallFlying()
            )
         );
      }
   }

   private long offsetMs() {
      return this.startNanos == 0L ? 0L : (System.nanoTime() - this.startNanos) / 1_000_000L;
   }

   private double totalDistance() {
      double travelled = 0.0;
      Sample previous = null;
      for (Sample sample : this.samples) {
         if (previous != null) {
            travelled += Math.sqrt(
               square(sample.x() - previous.x()) + square(sample.y() - previous.y()) + square(sample.z() - previous.z())
            );
         }
         previous = sample;
      }
      return travelled;
   }

   private static double square(double value) {
      return value * value;
   }

   /** Settings of every enabled movement module, one line each. */
   private List<String> settingsLines() {
      List<String> lines = new ArrayList<>();
      ModuleRegistry registry = sg.ec.DimasikClient.getInstance().getManagers().getModules();
      for (String name : SNAPSHOT_MODULES) {
         Module module = findModule(registry, name);
         if (module == null || !module.isEnabled()) {
            continue;
         }
         lines.add("    [" + module.getName() + "]");
         for (Setting<?> setting : module.getMutableSettings()) {
            lines.add("      " + setting.getName() + " = " + BypassSessionStore.clean(String.valueOf(setting.getValue())));
         }
      }
      return lines;
   }

   private static Module findModule(ModuleRegistry registry, String name) {
      for (Module module : registry) {
         if (module.getName().equalsIgnoreCase(name) && !module.getName().contains("Test")) {
            return module;
         }
      }
      return null;
   }

   // --- HUD -------------------------------------------------------------------

   private void onHudRender(HudRenderEvent event) {
      if (!this.drawHud.getValue() || MC.player == null) {
         return;
      }
      if (!this.recording && !this.armed) {
         return;
      }

      List<String> lines = new ArrayList<>();
      lines.add(
         this.recording
            ? String.format(Locale.ROOT, "%.1f BPS  %s  GT%d", this.currentBps, BypassSessionStore.clock(this.offsetMs()), MC.level == null ? 0L : MC.level.getGameTime())
            : "запись вооружена"
      );
      lines.add("откаты " + this.setbackCount + "  флаги " + this.flagCount);
      if (!this.lastFlag.isBlank()) {
         lines.add(this.lastFlag.length() > 52 ? this.lastFlag.substring(0, 52) : this.lastFlag);
      }

      sg.ec.GuiDrawing.beginBatch(sg.ec.SdfFonts.medium());
      try {
         float y = HUD_Y;
         for (String line : lines) {
            sg.ec.GuiDrawing.drawText(sg.ec.SdfFonts.medium(), line, HUD_X, y, HUD_FONT_SIZE, sg.ec.ThemeEditor.Я(sg.ec.ThemeColorRole.MAIN));
            y += LINE_HEIGHT;
         }
      } finally {
         sg.ec.GuiDrawing.endBatch(sg.ec.SdfFonts.medium());
      }
   }

   public boolean isRecording() {
      return this.recording;
   }

   public int attempts() {
      return this.attempts;
   }

   /** Settings as a map, for the command's {@code settings} read-back. */
   public Map<String, String> settingsMap() {
      Map<String, String> map = new TreeMap<>();
      for (Setting<?> setting : this.getMutableSettings()) {
         map.put(setting.getName(), String.valueOf(setting.getValue()));
      }
      return map;
   }
}
