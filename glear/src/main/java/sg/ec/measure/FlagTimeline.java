package sg.ec.measure;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Turns the anti-cheat's chat output into timed flags, and keeps them on the same clock as the
 * measurement windows.
 *
 * <p><b>What this filters out.</b> The console carries everything the server says: player chat,
 * kills, deaths, join and leave messages. None of that is a complaint about movement, and mixing it
 * into a bypass log makes the file unreadable. A line is kept only if it looks like an anti-cheat
 * verdict - a known plugin name followed by a flag word, or the {@code (xNN)} simulation counter the
 * AC prints next to a failed prediction.
 *
 * <p><b>Why timing matters.</b> A flag on its own says nothing; a flag at 1.16 s into a run whose
 * speed peaked at 2.05 s says the movement was already suspect before the speed arrived. Every flag
 * therefore carries the wall clock offset from the start of the run and the game tick, so it can be
 * placed next to a sample.
 */
public final class FlagTimeline {
   /** Plugin names seen in anti-cheat output; matched case-insensitively. */
   private static final String[] ENGINE_NAMES = {
      "grim", "matrix", "vulcan", "intave", "spartan", "aac", "ncp", "karhu", "verus",
      "polar", "negativity", "themis", "lightanticheat", "eris"
   };
   /** Words that turn a line into a complaint. */
   private static final String[] FLAG_WORDS = {
      "failed", "flag", "vl ", "violation", "setback", "kicked", "simulation", "omni", "no fall",
      "nofall", "reach", "killaura", "speed", "fly", "badpackets", "packet", "invalid"
   };
   /** Lines about players rather than about movement, even when they mention a plugin name. */
   private static final String[] IGNORED = {
      "joined", "left the game", "зашёл", "зашел", "вышел", "убит", "убил", "погиб", "was slain",
      "was killed", "died", "очков", "coins", "crystals"
   };

   private final List<Flag> flags = new ArrayList<>();
   private long startNanos;

   /** One anti-cheat complaint. */
   public static record Flag(long offsetMs, long gameTime, int tickCount, String engine, String text) {
   }

   public void reset(long startNanos) {
      this.flags.clear();
      this.startNanos = startNanos;
   }

   /**
    * Feeds a raw chat line. Returns {@code true} when it was kept as a flag, so the caller can echo
    * it to the HUD or chat without re-parsing.
    */
   public boolean accept(String rawLine, long gameTime, int tickCount) {
      if (rawLine == null || rawLine.isBlank()) {
         return false;
      }
      String line = rawLine.trim();
      String lower = line.toLowerCase(Locale.ROOT);

      for (String ignored : IGNORED) {
         if (lower.contains(ignored)) {
            return false;
         }
      }

      String engine = this.matchEngine(lower);
      boolean looksLikeFlag = engine != null && this.containsFlagWord(lower);
      // The simulation counter is the AC's own signature and appears even when the plugin name is
      // hidden behind a prefix the client renders separately.
      if (!looksLikeFlag && (lower.contains("(x") || lower.contains("simulation"))) {
         looksLikeFlag = true;
         if (engine == null) {
            engine = "AC";
         }
      }
      if (!looksLikeFlag && this.containsFlagWord(lower) && lower.contains(":")) {
         // A flag word in a "Plugin: something" line is still a complaint; bare chat never has this.
         engine = "AC";
         looksLikeFlag = true;
      }
      if (!looksLikeFlag) {
         return false;
      }

      long offset = this.startNanos == 0L ? 0L : (System.nanoTime() - this.startNanos) / 1_000_000L;
      this.flags.add(new Flag(offset, gameTime, tickCount, engine == null ? "AC" : engine, line));
      return true;
   }

   private String matchEngine(String lower) {
      for (String name : ENGINE_NAMES) {
         if (lower.contains(name)) {
            return name.toUpperCase(Locale.ROOT);
         }
      }
      return null;
   }

   private boolean containsFlagWord(String lower) {
      for (String word : FLAG_WORDS) {
         if (lower.contains(word)) {
            return true;
         }
      }
      return false;
   }

   public List<Flag> flags() {
      return this.flags;
   }

   /** Flags that happened within {@code radiusMs} of the given offset, for sample annotations. */
   public List<Flag> near(long offsetMs, long radiusMs) {
      List<Flag> result = new ArrayList<>();
      for (Flag flag : this.flags) {
         if (Math.abs(flag.offsetMs() - offsetMs) <= radiusMs) {
            result.add(flag);
         }
      }
      return result;
   }

   public boolean isEmpty() {
      return this.flags.isEmpty();
   }
}
