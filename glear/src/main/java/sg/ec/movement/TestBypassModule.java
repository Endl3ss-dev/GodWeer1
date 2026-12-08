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
   /** The log goes to the clipboard as well as the disk: it is the only channel that cannot fail. */
   private final BooleanSetting copyToClipboard = new BooleanSetting(LABEL_CLIPBOARD, true);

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
   private Vec3 startPosition;
   private Vec3 endPosition;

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

      double moved = position.distanceTo(previous);
      this.currentBps = moved / 0.05;
      this.peakBps = Math.max(this.peakBps, this.currentBps);
      this.peakY = Math.max(this.peakY, position.y);
      this.lowestY = Math.min(this.lowestY, position.y);
      this.endPosition = position;
      if (MC.player.isFallFlying()) {
         this.glideTicks++;
      }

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
      this.glideTicks = 0;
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
         lines.add(
            "    " + BypassSessionStore.clock(sample.offsetMs())
               + " GT" + sample.gameTime()
               + String.format(Locale.ROOT, " x%.2f y%.2f z%.2f bps%.2f dy%+.3f", sample.x(), sample.y(), sample.z(), sample.bps(), sample.dy())
         );
      }
      return lines;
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
         }
         if (ticks == 0) {
            continue;
         }
         result.add(
            String.format(
               Locale.ROOT,
               "%d-%dс: %.1f BPS, тиков %d, глайд %d%%, Y %.2f..%.2f",
               second, second + 1, travelled, ticks, glide * 100 / ticks, minY, maxY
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
