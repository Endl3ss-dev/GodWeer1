package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;
public final class PlaybackClock {
   private String trackKey = "";
   private long basePositionMs;
   private long baseTimeMs;
   private long lastReportedPositionMs = -1L;
   private long durationMs;
   private boolean playing;
   private static final long INITIAL_POSITION_UNKNOWN = -1L;
   private static final long RESET_POSITION_UNKNOWN = -1L;

   synchronized long positionAt(long nowMs) {
      long positionMs = Math.max(0L, this.basePositionMs + (this.playing ? Math.max(0L, nowMs - this.baseTimeMs) : 0L));
      return this.durationMs > 0L ? Math.min(positionMs, this.durationMs) : positionMs;
   }

   synchronized void reset() {
      this.trackKey = "";
      this.basePositionMs = this.baseTimeMs = this.durationMs = 0L;
      this.lastReportedPositionMs = -1L;
      this.playing = false;
   }

   synchronized long durationMs() {
      return this.durationMs;
   }

   synchronized void update(String sampleTrackKey, boolean samplePlaying, long samplePositionMs, long sampleDurationMs, long nowMs) {
      long positionMs = this.positionAt(nowMs);
      if (this.trackKey.equals(sampleTrackKey) && (samplePositionMs < 0L || samplePositionMs == this.lastReportedPositionMs)) {
         if (this.playing != samplePlaying) {
            this.basePositionMs = positionMs;
            this.baseTimeMs = nowMs;
         }
      } else {
         this.basePositionMs = Math.max(0L, samplePositionMs);
         this.baseTimeMs = nowMs;
      }

      this.trackKey = sampleTrackKey;
      this.playing = samplePlaying;
      this.durationMs = Math.max(0L, sampleDurationMs);
      if (samplePositionMs >= 0L) {
         this.lastReportedPositionMs = samplePositionMs;
      }
   }
}
