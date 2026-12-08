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
   private static final String LABEL_CLIPBOARD = new String("Копировать в буфер");
   private static final String LABEL_DETAIL = new String("Каждый N-й тик");

   private static final long DEFAULT_DURATION_MS = 4000L;
   /** Hard ceiling on samples per attempt, so a long attempt cannot exhaust memory mid-flight. */
   private static final int MAX_SAMPLES = 6000;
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
   /** The log goes to the clipboard as well as the disk: it is the only channel that cannot fail. */
   private final BooleanSetting copyToClipboard = new BooleanSetting(LABEL_CLIPBOARD, true);
   /** Ticks between samples. 1 keeps everything; the flag and set-back ticks are always kept anyway. */
   private final SliderSetting detailEvery = new SliderSetting(LABEL_DETAIL, 2.0F, 1.0F, 10.0F).withStep(1.0F);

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
   private int glideTicks;
   /** Wall time of the previous recorded tick, for a speed figure that survives a dropped frame. */
   private long lastTickNanos;
   private double tickSeconds = 0.05;
   private final List<Long> setbacks = new ArrayList<>();
   private long lastSetbackOffset = Long.MIN_VALUE;
   private Vec3 startPosition;
   private Vec3 endPosition;

   /** One recorded tick. */
   /**
    * One recorded tick.
    *
    * <p>The angles are here because a glide is steered by them: yaw decides the horizontal direction
    * and pitch decides how much of the speed the elytra converts into height. A speed curve without
    * the pitch it was flown at cannot be reproduced, and pitch is exactly what Grim's simulation
    * check watches.
    *
    * <p>{@code dx/dz} are the per-tick horizontal deltas rather than a scrollback speed, so the
    * instantaneous direction of travel can be compared against yaw - they disagree during a set-back,
     * which is the sign that the server rejected the move.
    */
   private static record Sample(
      long offsetMs,
      long gameTime,
      int tick,
      double x,
      double y,
      double z,
      double bps,
      double dy,
      double dx,
      double dz,
      double dt,
      float yaw,
      float pitch,
      boolean gliding,
      boolean sprinting,
      boolean jump,
      boolean sneak,
      double fallDistance,
      int food
   ) {
      /** Pitch rounded into the buckets Grim reports, so a curve can be read at a glance. */
      int pitchBucket() {
         return Math.round(this.pitch / 15.0F) * 15;
      }
   }

   public TestBypassModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.MOVEMENT);
      this.playerTickEventListener = this::onPlayerTick;
      this.packetReceiveEventListener = this::onPacketReceive;
      this.hudRenderEventListener = this::onHudRender;
      this.addSettings(new Setting[]{this.autoCapture, this.duration, this.detailEvery, this.drawHud, this.snapshotSettings, this.copyToClipboard});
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
      // The root is checked separately: a failure to create it is the one case where the folder stays
      // empty for a reason the user cannot see, so the reason is reported verbatim.
      String rootProblem = BypassSessionStore.ensureRoot();
      if (rootProblem != null) {
         ChatMessages.show("Не удалось создать корневую папку сессий: " + rootProblem);
         ChatMessages.show("Игровая папка: " + BypassSessionStore.gameDir());
         return;
      }
      try {
         BypassSessionStore.create(name);
         this.session = name;
         this.attempts = BypassSessionStore.attemptCount(name);
         ChatMessages.show("Сессия \"" + name + "\" создана.");
         ChatMessages.show("Файл: " + BypassSessionStore.sessionDir(name).resolve("session.log"));
      } catch (IOException exception) {
         ChatMessages.show("Не удалось создать сессию: " + exception.getClass().getSimpleName() + ": " + exception.getMessage());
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
      lines.add("  start GT: " + this.startGameTime + ", start tick: " + this.startTick);
      lines.add("  server TPS: " + String.format(Locale.ROOT, "%.1f", ServerTickRateEstimator.getTicksPerSecond())
         + ", ping: " + this.ping() + " ms");
      lines.add("  server: " + this.serverAddress());
      lines.add("  protocol: " + this.protocolLabel());
      lines.add("  start position: " + this.startPosition());
      lines.add("  end position: " + this.endPosition());
      lines.add("  glide ticks: " + this.glideTicks + " из " + this.samples.size()
         + ", откатов: " + this.setbackCount + ", флагов: " + this.flagCount);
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
      // Per-second breakdown: the whole point of the log is to see where a run loses speed, and a
      // single average cannot show whether a bypass starts slow or stays slow.
      lines.add("  per second:");
      for (String second : this.perSecond()) {
         lines.add("    " + second);
      }
      // Flags grouped by name: repeated identical flags mean one systematic problem, not many.
      lines.add("  flag kinds:");
      for (String kind : this.flagKinds()) {
         lines.add("    " + kind);
      }
      // Whether the very first glide tick is already flagged. This decides the kind of problem: a
      // flag that appears on tick 1 cannot be caused by accumulated speed, because there is none yet.
      lines.add("  onset:");
      for (String onset : this.onsetAnalysis()) {
         lines.add("    " + onset);
      }
      // The single most useful number in the file: what the speed was on the ticks that got flagged
      // versus the ticks that did not. If they are the same, the flag is not caused by speed.
      lines.add("  speed vs flags:");
      for (String correlation : this.speedCorrelation()) {
         lines.add("    " + correlation);
      }
      // Angles and course: a glide is steered by pitch, and the speed curve cannot be reproduced
      // without knowing which pitch produced it.
      lines.add("  angles:");
      for (String angle : this.angleAnalysis()) {
         lines.add("    " + angle);
      }
      lines.add("  setbacks:");
      if (this.setbacks.isEmpty()) {
         lines.add("    откатов нет");
      } else {
         StringBuilder offsets = new StringBuilder();
         for (long offset : this.setbacks) {
            if (!offsets.isEmpty()) {
               offsets.append(", ");
            }
            offsets.append(BypassSessionStore.clock(offset));
         }
         lines.add("    " + this.setbacks.size() + " шт: " + offsets);
      }
      lines.add("  samples: (t=mm:ss.cc GT tick x y z | bps dx dy dz | yaw pitch | flags)");
      for (Sample sample : this.samples) {
         lines.add("    " + this.sampleLine(sample));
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

      // The clipboard is written first and independently of the disk: writing a file is the step
      // that keeps failing, and the attempt data is already built by this point, so losing it to a
      // failed Files.writeString would be the worst possible outcome.
      boolean copied = false;
      if (this.copyToClipboard.getValue()) {
         copied = this.copy(lines);
      }

      boolean written = false;
      try {
         BypassSessionStore.append(this.session, lines);
         written = true;
      } catch (IOException exception) {
         ChatMessages.show("Не удалось записать файл: " + exception.getMessage());
      }

      ChatMessages.show(
         "Попытка #" + this.attempts + ": avg " + String.format(Locale.ROOT, "%.1f", average)
            + " BPS, пик " + String.format(Locale.ROOT, "%.1f", this.peakBps)
            + ", откатов " + this.setbackCount + ", флагов " + this.flagCount
      );
      if (copied) {
         ChatMessages.show("Скопировано в буфер — вставь в чат ИИ (Ctrl+V).");
      } else if (written) {
         ChatMessages.show("Записано в файл сессии.");
      }
      if (!written && !copied) {
         ChatMessages.show("Ни файл, ни буфер не вышли — попытка только в чате выше.");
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

      // Speed is distance over the real time since the previous recorded tick, not over a nominal
      // 50 ms: the captured data showed rows 0.02-0.14 s apart, and dividing a doubled distance by a
      // fixed 0.05 s produced spikes of 68 BPS on a run that was doing 35. The nominal tick is kept
      // only as a fallback when there is no previous timestamp yet.
      long nowNanos = System.nanoTime();
      double seconds = this.lastTickNanos == 0L ? 0.05 : (nowNanos - this.lastTickNanos) / 1.0E9;
      this.lastTickNanos = nowNanos;
      if (seconds <= 0.0 || seconds > 0.5) {
         seconds = 0.05;
      }
      double moved = position.distanceTo(previous);
      this.currentBps = moved / seconds;
      this.tickSeconds = seconds;
      this.peakBps = Math.max(this.peakBps, this.currentBps);
      this.peakY = Math.max(this.peakY, position.y);
      this.lowestY = Math.min(this.lowestY, position.y);
      this.endPosition = position;
      if (MC.player.isFallFlying()) {
         this.glideTicks++;
      }

      this.capture(offsetMs, tick, position, previous, this.currentBps);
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
      this.glideTicks = 0;
      this.setbacks.clear();
      this.lastSetbackOffset = Long.MIN_VALUE;
      this.lastTickNanos = 0L;
      this.startPosition = position;
      this.endPosition = position;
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

      // A set-back is the server refusing the predicted position: record the tick it happened on,
      // because that is the moment the bypass has to survive. The sample is taken from the position
      // the client still holds at packet time, and the running speed is whatever the last tick
      // measured - the packet itself carries no speed.
      if (this.recording && event.getPacket() instanceof ClientboundPlayerPositionPacket) {
         this.setbackCount++;
         this.setbacks.add(this.offsetMs());
         this.lastSetbackOffset = this.offsetMs();
         this.capture(this.offsetMs(), MC.player.tickCount, MC.player.position(), this.previousPosition, this.currentBps);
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
      if (this.recording) {
         lines.add(String.format(
            Locale.ROOT, "pitch %+.1f  yaw %.1f", MC.player.getXRot(), MC.player.getYRot()
         ));
      }
      lines.add("откаты " + this.setbackCount + "  флаги " + this.flagCount + "  сэмплов " + this.samples.size());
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

   /**
    * Records one tick with everything needed to reproduce the move.
    *
    * <p>Sampling is thinned by {@code detail} so the clipboard stays pasteable: at one sample per
    * tick a 30 s attempt produced ~700 lines, which is more than is useful to read. The flag and
    * set-back ticks are always recorded in full, because those are the ticks that matter, and the
    * pitch/height values are kept at full precision on those rows.
    */
   private void capture(long offsetMs, int tick, Vec3 position, Vec3 previous, double bps) {
      if (this.samples.size() >= MAX_SAMPLES || MC.player == null || MC.level == null) {
         return;
      }

      // Nothing moves while the player stands still on the ground: those ticks carry no information
      // about the bypass and only pad the file. The previous position is passed in rather than read
      // from the field, because the field has already advanced to the current tick by this point.
      boolean idle = previous != null
         && Math.hypot(position.x - previous.x, position.z - previous.z) < 1.0E-4
         && Math.abs(bps) < 0.01
         && MC.player.onGround()
         && !MC.player.isFallFlying();
      if (idle) {
         return;
      }

      int detail = Math.max(2, (int)this.detailEvery.getValue().floatValue());
      boolean forced = !this.flags.near(offsetMs, 120L).isEmpty() || offsetMs - this.lastSetbackOffset < 120L;
      if (!forced && this.samples.size() % detail != 0) {
         return;
      }

      Vec3 delta = MC.player.getDeltaMovement();
      this.samples.add(
         new Sample(
            offsetMs,
            MC.level.getGameTime(),
            tick,
            position.x,
            position.y,
            position.z,
            bps,
            delta.y,
            delta.x,
            delta.z,
            this.tickSeconds,
            MC.player.getYRot(),
            MC.player.getXRot(),
            MC.player.isFallFlying(),
            MC.player.isSprinting(),
            MC.player.input != null && MC.player.input.keyPresses.jump(),
            MC.player.isShiftKeyDown(),
            MC.player.fallDistance,
            MC.player.getFoodData().getFoodLevel()
         )
      );
   }

   /**
    * Puts the attempt text on the clipboard. This is the reliable channel: it needs no writable
    * folder and no permissions, and the text can be pasted straight into a chat with the assistant.
    * Failures are reported rather than thrown - a missing clipboard must not lose the attempt.
    */
   public boolean copy(List<String> lines) {
      try {
         String text = String.join("\n", lines);
         MC.keyboardHandler.setClipboard(text);
         return true;
      } catch (Throwable throwable) {
         ChatMessages.show("Буфер недоступен: " + throwable.getClass().getSimpleName());
         return false;
      }
   }

   /** Copies everything recorded so far, from memory and from the session file when it exists. */
   public int copyAll() {
      StringBuilder builder = new StringBuilder();
      for (String session : BypassSessionStore.listSessions()) {
         builder.append("# сессия: ").append(session).append('\n');
         try {
            builder.append(BypassSessionStore.readSession(session)).append('\n');
         } catch (IOException exception) {
            builder.append("<не прочитать: ").append(exception.getMessage()).append(">\n");
         }
      }

      if (builder.isEmpty()) {
         // Nothing reached the disk, so the in-memory attempt is all there is.
         if (this.samples.isEmpty()) {
            ChatMessages.show("Нечего копировать: ни файлов, ни записанной попытки.");
            return 0;
         }
         ChatMessages.show("Файлов нет, копирую последнюю попытку из памяти.");
         return this.copy(this.lastAttemptText()) ? 1 : 0;
      }

      return this.copy(List.of(builder.toString().strip())) ? 1 : 0;
   }

   /** Text of the attempt currently finishing, kept so it can be copied without the disk. */
   private List<String> lastAttemptText() {
      List<String> lines = new ArrayList<>();
      lines.add("=== ATTEMPT #" + this.attempts + " ===");
      lines.add("  samples: " + this.samples.size());
      for (Sample sample : this.samples) {
         lines.add("    " + this.sampleLine(sample));
      }
      return lines;
   }

   /**
    * One sample row. Kept on one line and fixed-width, because the whole point is to scan it
    * against the anti-cheat console: the reader is looking for the row where a flag lands, and a
    * wrapped or multi-line row makes that impossible.
    */
   private String sampleLine(Sample sample) {
      StringBuilder line = new StringBuilder();
      line.append(BypassSessionStore.clock(sample.offsetMs()))
         .append(" GT").append(sample.gameTime())
         .append(' ').append(sample.tick())
         .append(String.format(Locale.ROOT, " x%.2f y%.2f z%.2f", sample.x(), sample.y(), sample.z()))
         .append(String.format(Locale.ROOT, " | bps%.2f dt%.3f dx%+.3f dy%+.3f dz%+.3f", sample.bps(), sample.dt(), sample.dx(), sample.dy(), sample.dz()))
         .append(String.format(Locale.ROOT, " | yaw%.1f pitch%+.1f", sample.yaw(), sample.pitch()));

      // Only the state flags that are set are printed: a row of "----" on every line is noise.
      StringBuilder state = new StringBuilder();
      if (sample.gliding()) {
         state.append(" glide");
      }
      if (sample.sprinting()) {
         state.append(" sprint");
      }
      if (sample.jump()) {
         state.append(" jump");
      }
      if (sample.sneak()) {
         state.append(" sneak");
      }
      if (sample.fallDistance > 0.0) {
         state.append(String.format(Locale.ROOT, " fall%.2f", sample.fallDistance));
      }
      if (sample.food() < 20) {
         state.append(" food").append(sample.food());
      }
      if (!state.isEmpty()) {
         line.append(" |").append(state);
      }
      return line.toString();
   }

   /**
    * When the first flag lands relative to the start of gliding.
    *
    * <p>This separates two very different bugs. A first flag on the first glide tick means the server
    * rejected the move from the beginning - the elytra start itself (the {@code START_FALL_FLYING}
    * packet, or the initial velocity the client claims) is what disagrees, and no amount of tuning the
    * thrust later can help. A first flag after a second or two means the motion was accepted at first
    * and the speed curve built up to something the server would not take, which is a speed problem.
    */
   private List<String> onsetAnalysis() {
      if (this.flags.isEmpty()) {
         return List.of("флагов не было");
      }

      long firstFlag = this.flags.flags().get(0).offsetMs();
      Sample firstGlide = null;
      for (Sample sample : this.samples) {
         if (sample.gliding()) {
            firstGlide = sample;
            break;
         }
      }

      List<String> lines = new ArrayList<>();
      lines.add("первый флаг: " + BypassSessionStore.clock(firstFlag));
      if (firstGlide == null) {
         lines.add("глайд в записи не зафиксирован — судить не по чему");
         return lines;
      }
      lines.add("первый тик глайда: " + BypassSessionStore.clock(firstGlide.offsetMs()));
      long delay = firstFlag - firstGlide.offsetMs();
      lines.add(String.format(Locale.ROOT, "флаг через %d мс после начала глайда", delay));
      if (delay < 200L) {
         lines.add("вывод: сервер отвергает движение сразу — смотреть начало глайда, а не тягу");
      } else if (delay < 1500L) {
         lines.add("вывод: разгон ломается почти сразу — проверять первые тики разгона");
      } else {
         lines.add("вывод: движение принимается, флаг приходит на набранной скорости");
      }
      return lines;
   }

   /**
    * Speed on flagged ticks against speed on clean ticks.
    *
    * <p>Grim's simulation check does not mean "too fast" by itself - it means the client's predicted
    * position disagreed with the server's. Separating flagged ticks from clean ones shows which of
    * the two a bypass run is actually hitting: a speed that is only high on flagged ticks is a speed
    * problem, while similar speeds on both mean the movement is being mispredicted for another
    * reason. {@code dy} is included because the vertical component is what a glide conversion error
    * shows up in first.
    */
   private List<String> speedCorrelation() {
      if (this.samples.isEmpty() || this.flags.isEmpty()) {
         return List.of("флагов нет — корреляцию не с чем считать");
      }

      double flaggedBps = 0.0;
      double cleanBps = 0.0;
      double flaggedDy = 0.0;
      double cleanDy = 0.0;
      int flagged = 0;
      int clean = 0;
      for (Sample sample : this.samples) {
         boolean nearFlag = !this.flags.near(sample.offsetMs(), 250L).isEmpty();
         if (nearFlag) {
            flaggedBps += sample.bps();
            flaggedDy += sample.dy();
            flagged++;
         } else {
            cleanBps += sample.bps();
            cleanDy += sample.dy();
            clean++;
         }
      }

      List<String> lines = new ArrayList<>();
      if (flagged == 0) {
         lines.add("ни один сэмпл не попал в окно флага — запись слишком редкая");
         return lines;
      }
      lines.add(String.format(Locale.ROOT, "на тиках с флагом: bps %.2f, dy %+.3f (%d сэмплов)", flaggedBps / flagged, flaggedDy / flagged, flagged));
      if (clean > 0) {
         lines.add(String.format(Locale.ROOT, "на чистых тиках:    bps %.2f, dy %+.3f (%d сэмплов)", cleanBps / clean, cleanDy / clean, clean));
         double difference = flaggedBps / flagged - cleanBps / clean;
         lines.add(String.format(
            Locale.ROOT,
            "разница bps: %+.2f — %s",
            difference,
            Math.abs(difference) < 1.0
               ? "скорость не причина, флаг ловит само движение"
               : "флаг приходит на повышенной скорости"
         ));
      }
      return lines;
   }

   /**
    * Pitch, yaw and course statistics for the attempt.
    *
    * <p>This is the part that makes the run reproducible. Grim's simulation check holds the client's
    * predicted motion against the server's; the client's prediction is fed by pitch (how the elytra
    * converts speed into lift) and by yaw (the horizontal course). A speed curve logged without the
    * pitch that produced it cannot be flown again, so the pitch range, its mean and its
    * distribution are printed here - and the course is printed next to the actual direction of
    * travel, because a yaw that disagrees with the motion is what a simulation flag looks like.
    */
   private List<String> angleAnalysis() {
      if (this.samples.isEmpty()) {
         return List.of("нет данных");
      }

      float minPitch = 90.0F;
      float maxPitch = -90.0F;
      double pitchSum = 0.0;
      float firstPitch = this.samples.get(0).pitch();
      float firstYaw = this.samples.get(0).yaw();
      double courseDrift = 0.0;
      int driftTicks = 0;
      Map<Integer, Integer> buckets = new TreeMap<>();
      int hovering = 0;

      for (Sample sample : this.samples) {
         float pitch = sample.pitch();
         minPitch = Math.min(minPitch, pitch);
         maxPitch = Math.max(maxPitch, pitch);
         pitchSum += pitch;
         buckets.merge(sample.pitchBucket(), 1, Integer::sum);

         // Course versus yaw: only meaningful when the player is actually moving horizontally.
         double horizontal = Math.hypot(sample.dx(), sample.dz());
         if (horizontal > 0.01) {
            double course = Math.toDegrees(Math.atan2(-sample.dx(), sample.dz()));
            double difference = ((course - sample.yaw) % 360.0 + 540.0) % 360.0 - 180.0;
            courseDrift += Math.abs(difference);
            driftTicks++;
         }
         if (Math.abs(pitch) > 80.0F) {
            hovering++;
         }
      }

      List<String> lines = new ArrayList<>();
      lines.add(String.format(
         Locale.ROOT,
         "pitch: %.1f..%.1f, средний %.1f (старт %.1f), почти вертикально %d%% тиков",
         minPitch, maxPitch, pitchSum / this.samples.size(), firstPitch, hovering * 100 / this.samples.size()
      ));
      lines.add(String.format(Locale.ROOT, "yaw: старт %.1f, конец %.1f", firstYaw, this.samples.get(this.samples.size() - 1).yaw()));

      StringBuilder distribution = new StringBuilder("pitch по 15°:");
      for (Map.Entry<Integer, Integer> entry : buckets.entrySet()) {
         distribution.append(' ')
            .append(entry.getKey())
            .append('°')
            .append('=')
            .append(entry.getValue() * 100 / this.samples.size())
            .append('%');
      }
      lines.add(distribution.toString());

      if (driftTicks > 0) {
         lines.add(String.format(
            Locale.ROOT,
            "курс: расхождение yaw и движения в среднем %.1f° (%d тиков с движением)",
            courseDrift / driftTicks, driftTicks
         ));
      } else {
         lines.add("курс: горизонтального движения не было");
      }

      if (!this.flags.isEmpty()) {
         Sample atFirstFlag = this.sampleAt(this.flags.flags().get(0).offsetMs());
         if (atFirstFlag != null) {
            lines.add(String.format(
               Locale.ROOT,
               "на первом флаге: pitch %+.1f, yaw %.1f, bps %.2f, dy %+.3f",
               atFirstFlag.pitch(), atFirstFlag.yaw(), atFirstFlag.bps(), atFirstFlag.dy()
            ));
         }
      }
      return lines;
   }

   /** Nearest recorded sample at or before the given offset, used to read values at a flag. */
   private Sample sampleAt(long offsetMs) {
      Sample best = null;
      for (Sample sample : this.samples) {
         if (sample.offsetMs() <= offsetMs) {
            best = sample;
         } else {
            break;
         }
      }
      return best;
   }

   /** Average speed, glide share and height for each whole second of the attempt. */
   private List<String> perSecond() {
      List<String> result = new ArrayList<>();
      if (this.samples.isEmpty()) {
         return List.of("нет данных");
      }
      long duration = this.samples.get(this.samples.size() - 1).offsetMs();
      for (long second = 0L; second * 1000L < duration; second++) {
         long from = second * 1000L;
         long to = from + 1000L;
         double travelled = 0.0;
         int ticks = 0;
         int glide = 0;
         double minY = Double.MAX_VALUE;
         double maxY = -Double.MAX_VALUE;
         float minPitch = 90.0F;
         float maxPitch = -90.0F;
         Sample previous = null;
         for (Sample sample : this.samples) {
            if (sample.offsetMs() < from) {
               previous = sample;
               continue;
            }
            if (sample.offsetMs() >= to) {
               break;
            }
            if (previous != null && previous.offsetMs() >= from) {
               travelled += Math.sqrt(
                  square(sample.x() - previous.x()) + square(sample.y() - previous.y()) + square(sample.z() - previous.z())
               );
            }
            previous = sample;
            ticks++;
            if (sample.gliding()) {
               glide++;
            }
            minY = Math.min(minY, sample.y());
            maxY = Math.max(maxY, sample.y());
            minPitch = Math.min(minPitch, sample.pitch());
            maxPitch = Math.max(maxPitch, sample.pitch());
         }
         if (ticks == 0) {
            continue;
         }
         result.add(
            String.format(
               Locale.ROOT,
               "%d-%dс: %.1f BPS, тиков %d, глайд %d%%, Y %.2f..%.2f, pitch %+.0f..%+.0f",
               second, second + 1, travelled, ticks, glide * 100 / ticks, minY, maxY, minPitch, maxPitch
            )
         );
      }
      return result;
   }

   /** Flags grouped by their normalized text, with counts and the first offset of each. */
   private List<String> flagKinds() {
      if (this.flags.isEmpty()) {
         return List.of("флагов нет");
      }
      Map<String, int[]> counts = new TreeMap<>();
      for (FlagTimeline.Flag flag : this.flags.flags()) {
         // Numbers vary per repetition (simulation counters, coordinates), so they are stripped to
         // group the same complaint together.
         String key = "[" + flag.engine() + "] " + flag.text().replaceAll("\\d+", "#");
         int[] data = counts.computeIfAbsent(key, ignored -> new int[]{0, (int)flag.offsetMs()});
         data[0]++;
      }
      List<String> result = new ArrayList<>();
      for (Map.Entry<String, int[]> entry : counts.entrySet()) {
         result.add(entry.getValue()[0] + "x, впервые на " + BypassSessionStore.clock(entry.getValue()[1]) + ": " + entry.getKey());
      }
      return result;
   }

   private int ping() {
      if (MC.getConnection() == null || MC.player == null) {
         return -1;
      }
      var info = MC.getConnection().getPlayerInfo(MC.player.getUUID());
      return info == null ? -1 : info.getLatency();
   }

   private String serverAddress() {
      if (MC.getCurrentServer() != null) {
         return MC.getCurrentServer().ip;
      }
      return MC.getConnection() == null || MC.getConnection().getServerData() == null
         ? "одиночная игра"
         : MC.getConnection().getServerData().ip;
   }

   private String protocolLabel() {
      var version = sg.ec.ClientProtocolVersion.getTargetVersion();
      return version == null ? "native" : version.getName();
   }

   private String startPosition() {
      return this.startPosition == null
         ? "?"
         : String.format(Locale.ROOT, "x%.2f y%.2f z%.2f", this.startPosition.x, this.startPosition.y, this.startPosition.z);
   }

   private String endPosition() {
      return this.endPosition == null
         ? "?"
         : String.format(Locale.ROOT, "x%.2f y%.2f z%.2f", this.endPosition.x, this.endPosition.y, this.endPosition.z);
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
