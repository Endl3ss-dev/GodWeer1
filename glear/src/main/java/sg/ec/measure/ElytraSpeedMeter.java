package sg.ec.measure;

import java.util.ArrayList;
import java.util.List;

/**
 * Measures how fast an elytra module actually moves the player, so a bypass can be built from
 * numbers instead of from feel.
 *
 * <p><b>Why a separate meter.</b> The question under test is not "what does the module think the
 * speed is" but "how many blocks per second did the player cover, starting from the moment the module
 * was switched on". Doing that by eye produces a handful of averages with no timing and no record of
 * what happened between them. This turns it into a repeatable measurement:
 *
 * <ul>
 *   <li>a window starts on its own as soon as the player is actually moving, so switching the module
 *       on together with the jump does not record a standstill first;</li>
 *   <li>it samples per tick, which is the resolution movement is computed at, and derives blocks per
 *       second from real elapsed time rather than a tick count, so a server at 18 TPS does not
 *       inflate the result;</li>
 *   <li>it keeps the whole trajectory, so a run that starts slow and accelerates is distinguishable
 *       from one at constant speed;</li>
 *   <li>every sample carries the game tick and the fall-flying flag, which is what an anti-cheat
 *       console log (GT, dY, dXZ) is indexed by, so the two can be lined up afterwards.</li>
 * </ul>
 *
 * <p>The meter never writes to the player: it only reads positions and appends samples.
 */
public final class ElytraSpeedMeter {
   /** Default window length in milliseconds. */
   public static final long DEFAULT_WINDOW_MS = 2000L;
   /** How many finished attempts are kept for the comparison table. */
   private static final int MAX_ATTEMPTS = 20;
   /** Samples are kept at tick resolution; 1200 ticks is a minute. */
   private static final int MAX_SAMPLES = 1200;
   /** Horizontal speed below which the player is treated as standing still. */
   private static final double MIN_START_SPEED = 0.005;

   private final List<Sample> samples = new ArrayList<>();
   private final List<Attempt> attempts = new ArrayList<>();

   private boolean running;
   private boolean armed;
   private long startNanos;
   private long windowMs = DEFAULT_WINDOW_MS;
   private long startGameTime;
   private int startTickCount;
   private double startY;
   private double peakY;
   private double lowestY;
   private double peakBps;
   private boolean sawGliding;
   private String label = "";

   /** One trajectory point, recorded once per tick. */
   public static record Sample(
      long gameTime,
      int tickCount,
      double x,
      double y,
      double z,
      double bps,
      double dy,
      boolean fallFlying,
      boolean onGround
   ) {
   }

   /** Result of one finished window. */
   public static record Attempt(
      String label,
      long durationMs,
      double averageBps,
      double peakBps,
      double firstSecondBps,
      double secondSecondBps,
      double peakY,
      double lowestY,
      double climbed,
      int ticks,
      boolean sawGliding
   ) {
   }

   /**
    * Arms the meter. The window starts on the next tick where the player is already moving or
    * gliding, so arming during a jump does not capture the standstill before it.
    */
   public void arm(String label, long windowMs) {
      this.label = label == null ? "" : label;
      this.windowMs = windowMs > 0L ? windowMs : DEFAULT_WINDOW_MS;
      this.armed = true;
      this.running = false;
      this.samples.clear();
   }

   public void disarm() {
      this.armed = false;
      this.running = false;
      this.samples.clear();
   }

   /**
    * Feeds one tick. {@code previous} is the position before the tick, which is what the distance
    * metric needs: the delta vector alone is in blocks per tick, not a displacement.
    */
   public void onTick(
      double x, double y, double z,
      double previousX, double previousY, double previousZ,
      double dy,
      boolean fallFlying, boolean onGround,
      long gameTime, int tickCount
   ) {
      double horizontalDelta = Math.hypot(x - previousX, z - previousZ);

      if (!this.running) {
         if (!this.armed) {
            return;
         }
         if (horizontalDelta < MIN_START_SPEED && !fallFlying) {
            return;
         }
         this.begin(x, y, z, gameTime, tickCount);
      }

      long elapsedMs = this.elapsedMs();
      if (elapsedMs >= this.windowMs) {
         this.finish();
         return;
      }

      double moved = Math.sqrt(square(x - previousX) + square(y - previousY) + square(z - previousZ));
      double instantBps = moved / (elapsedMs <= 0L ? 0.05 : Math.max(elapsedMs, 50L) / 1000.0);
      this.samples.add(new Sample(gameTime, tickCount, x, y, z, instantBps, dy, fallFlying, onGround));
      if (this.samples.size() > MAX_SAMPLES) {
         this.samples.remove(0);
      }

      this.peakY = Math.max(this.peakY, y);
      this.lowestY = Math.min(this.lowestY, y);
      this.sawGliding |= fallFlying;
      // Peak over a short window instead of a single tick: one lagging tick would otherwise
      // dominate the maximum and make two builds look different for no reason.
      this.peakBps = Math.max(this.peakBps, this.bpsOver(elapsedMs, 250L));
   }

   private void begin(double x, double y, double z, long gameTime, int tickCount) {
      this.running = true;
      this.armed = false;
      this.startNanos = System.nanoTime();
      this.startGameTime = gameTime;
      this.startTickCount = tickCount;
      this.startY = y;
      this.peakY = y;
      this.lowestY = y;
      this.peakBps = 0.0;
      this.sawGliding = false;
      this.samples.clear();
   }

   /** Closes the current window and stores it. Returns {@code null} when nothing was running. */
   public Attempt finish() {
      if (!this.running) {
         return null;
      }
      long durationMs = this.elapsedMs();
      this.running = false;

      double travelled = this.totalDistance();
      Attempt attempt = new Attempt(
         this.label,
         durationMs,
         durationMs <= 0L ? 0.0 : travelled / (durationMs / 1000.0),
         this.peakBps,
         this.bpsBetween(0L, 1000L),
         this.bpsBetween(1000L, 2000L),
         this.peakY,
         this.lowestY,
         this.peakY - this.startY,
         this.samples.size(),
         this.sawGliding
      );

      this.attempts.add(attempt);
      while (this.attempts.size() > MAX_ATTEMPTS) {
         this.attempts.remove(0);
      }
      return attempt;
   }

   /** Travel distance over the last {@code spanMs} of wall time. */
   private double bpsOver(long elapsedMs, long spanMs) {
      if (this.samples.size() < 2) {
         return 0.0;
      }
      int lastIndex = this.samples.size() - 1;
      Sample last = this.samples.get(lastIndex);
      double travelled = 0.0;
      Sample previous = null;
      for (int i = lastIndex; i >= 0; i--) {
         Sample current = this.samples.get(i);
         if (previous != null) {
            travelled += distance(current, previous);
         }
         previous = current;
         if ((last.gameTime - current.gameTime) * 50L >= spanMs) {
            break;
         }
      }
      return travelled / (Math.min(spanMs, Math.max(elapsedMs, 50L)) / 1000.0);
   }

   /** Average blocks per second between two offsets from the start, in milliseconds. */
   private double bpsBetween(long fromMs, long toMs) {
      if (this.samples.size() < 2) {
         return 0.0;
      }
      double travelled = 0.0;
      Sample previous = null;
      long firstGameTime = -1L;
      long lastGameTime = -1L;
      for (Sample sample : this.samples) {
         long offset = (sample.gameTime - this.startGameTime) * 50L;
         if (offset < fromMs) {
            previous = sample;
            continue;
         }
         if (offset > toMs) {
            break;
         }
         if (firstGameTime < 0L) {
            firstGameTime = sample.gameTime;
            previous = sample;
            continue;
         }
         travelled += distance(sample, previous);
         previous = sample;
         lastGameTime = sample.gameTime;
      }
      if (firstGameTime < 0L || lastGameTime < 0L) {
         return 0.0;
      }
      long span = (lastGameTime - firstGameTime) * 50L;
      return span <= 0L ? 0.0 : travelled / (span / 1000.0);
   }

   private double totalDistance() {
      double travelled = 0.0;
      Sample previous = null;
      for (Sample sample : this.samples) {
         if (previous != null) {
            travelled += distance(sample, previous);
         }
         previous = sample;
      }
      return travelled;
   }

   private long elapsedMs() {
      return this.running ? (System.nanoTime() - this.startNanos) / 1_000_000L : 0L;
   }

   private static double distance(Sample a, Sample b) {
      return Math.sqrt(square(a.x - b.x) + square(a.y - b.y) + square(a.z - b.z));
   }

   private static double square(double value) {
      return value * value;
   }

   public boolean isRunning() {
      return this.running;
   }

   public boolean isArmed() {
      return this.armed;
   }

   public List<Sample> samples() {
      return this.samples;
   }

   public List<Attempt> attempts() {
      return this.attempts;
   }

   public void clearAttempts() {
      this.attempts.clear();
   }

   /** One-line summary of the live window, for the HUD. */
   public String liveSummary() {
      if (this.armed) {
         return "ожидание старта";
      }
      if (!this.running) {
         return "не запущено";
      }
      long elapsed = this.elapsedMs();
      double travelled = this.totalDistance();
      double bps = elapsed <= 0L ? 0.0 : travelled / (elapsed / 1000.0);
      return String.format("%.1f BPS  %.2fс  %+.1fY", bps, elapsed / 1000.0, this.peakY - this.startY);
   }

   /** Table of the finished attempts. */
   public List<String> report() {
      List<String> lines = new ArrayList<>();
      if (this.attempts.isEmpty()) {
         lines.add("Попыток нет — поставь точку замера командой.");
         return lines;
      }
      lines.add(String.format("%-3s %-10s %6s %6s %6s %6s %6s", "#", "метка", "сред", "пик", "1с", "2с", "+Y"));
      double sum = 0.0;
      for (int i = 0; i < this.attempts.size(); i++) {
         Attempt attempt = this.attempts.get(i);
         sum += attempt.averageBps();
         lines.add(
            String.format(
               "%-3d %-10s %6.1f %6.1f %6.1f %6.1f %6.1f",
               i + 1,
               truncate(attempt.label(), 10),
               attempt.averageBps(),
               attempt.peakBps(),
               attempt.firstSecondBps(),
               attempt.secondSecondBps(),
               attempt.climbed()
            )
         );
      }
      lines.add(String.format("Среднее по %d: %.1f BPS", this.attempts.size(), sum / this.attempts.size()));
      return lines;
   }

   /** Trajectory of the last window, one line per tenth of it, for "how did I move". */
   public List<String> trajectory() {
      List<String> lines = new ArrayList<>();
      if (this.samples.isEmpty()) {
         lines.add("Траектория пуста — сначала сделай замер.");
         return lines;
      }
      int step = Math.max(1, this.samples.size() / 10);
      lines.add(String.format("%-7s %-7s %-7s %-7s %-6s %-5s", "GT", "X", "Y", "Z", "BPS", "glide"));
      for (int i = 0; i < this.samples.size(); i += step) {
         Sample sample = this.samples.get(i);
         lines.add(
            String.format(
               "%-7d %-7.2f %-7.2f %-7.2f %-6.1f %-5s",
               sample.gameTime(),
               sample.x(),
               sample.y(),
               sample.z(),
               sample.bps(),
               sample.fallFlying() ? "да" : "нет"
            )
         );
      }
      Sample last = this.samples.get(this.samples.size() - 1);
      lines.add(
         String.format(
            "ИТОГ: GT %d, X %.2f, Y %.2f, Z %.2f",
            last.gameTime(), last.x(), last.y(), last.z()
         )
      );
      return lines;
   }

   /** Live trajectory as compact lines, used by the HUD while a window is open. */
   public List<String> liveTrajectory(int maxLines) {
      List<String> lines = new ArrayList<>();
      int from = Math.max(0, this.samples.size() - Math.max(1, maxLines));
      for (int i = from; i < this.samples.size(); i++) {
         Sample sample = this.samples.get(i);
         lines.add(
            String.format(
               "GT%-6d Y%-7.2f BPS%-5.1f %s",
               sample.gameTime(), sample.y(), sample.bps(), sample.fallFlying() ? "G" : "-"
            )
         );
      }
      return lines;
   }

   private static String truncate(String value, int max) {
      return value.length() <= max ? value : value.substring(0, max);
   }
}
