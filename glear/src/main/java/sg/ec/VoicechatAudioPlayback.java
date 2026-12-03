package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.AudioFormat.Encoding;

public final class VoicechatAudioPlayback {
   public static final int DEFAULT_FRAME_SAMPLES = 960;
   private static final int фт = 0;
   private static final int фА = 0;
   private static final long ЩЧ = 0L;
   private static final long INACTIVITY_TIMEOUT_NANOS = 1500000000L;
   private static short[] samples;
   private static short[] lastFrame;
   private static int sampleOffset;
   private static boolean playing;
   private static long lastReadNanos;
   private static Object ownerToken;
   private static final float SAMPLE_RATE = 48000.0F;
   private static final float OUTPUT_FRAME_RATE = 48000.0F;
   private static final String LOCAL_PLAYBACK_THREAD_NAME = new String("dimasik-voicechat-local");
   private static final Object PLAYBACK_LOCK = new Object();
   private static final AtomicInteger playbackGeneration = new AtomicInteger();
   private static final ExecutorService localPlaybackExecutor = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, LOCAL_PLAYBACK_THREAD_NAME);
      var1.setDaemon(true);
      var1.setPriority(5);
      return var1;
   });

   private static void finishPlayback() {
      playing = false;
      samples = null;
      sampleOffset = 0;
      lastReadNanos = 0L;
      VoicechatPttBridge.restorePlayerState();
   }

   private static void playLocal(short[] monitorSamples, float volume, int generation) {
      AudioFormat format = new AudioFormat(Encoding.PCM_SIGNED, 48000.0F, 16, 1, 2, 48000.0F, false);

      try (SourceDataLine outputLine = AudioSystem.getSourceDataLine(format)) {
         outputLine.open(format);
         outputLine.start();
         byte[] pcmBytes = new byte[4096];
         int offset = 0;

         while (offset < monitorSamples.length && playbackGeneration.get() == generation) {
            int frameSamples = Math.min(pcmBytes.length / 2, monitorSamples.length - offset);

            for (int sampleIndex = 0; sampleIndex < frameSamples; sampleIndex++) {
               int scaledSample = Math.clamp((long)Math.round((float)monitorSamples[offset + sampleIndex] * volume), -32768, 32767);
               pcmBytes[sampleIndex * 2] = (byte)scaledSample;
               pcmBytes[sampleIndex * 2 + 1] = (byte)(scaledSample >> 8);
            }

            outputLine.write(pcmBytes, 0, frameSamples * 2);
            offset += frameSamples;
         }

         if (playbackGeneration.get() == generation) {
            outputLine.drain();
         }

         outputLine.stop();
      } catch (IllegalArgumentException | LineUnavailableException var12) {
      }
   }

   private VoicechatAudioPlayback() {
   }

   public static boolean expireInactivePlayback() {
      synchronized (PLAYBACK_LOCK) {
         if (!playing) {
            return false;
         } else {
            VoicechatPttBridge.refreshPtt();
            if (System.nanoTime() - lastReadNanos <= 1500000000L) {
               return false;
            } else {
               finishPlayback();
               return true;
            }
         }
      }
   }

   public static short[] readFrame(int frameSize) {
      if (frameSize <= 0) {
         frameSize = 960;
      }

      synchronized (PLAYBACK_LOCK) {
         if (playing && samples != null) {
            lastReadNanos = System.nanoTime();
            if (sampleOffset >= samples.length) {
               finishPlayback();
               return null;
            } else {
               short[] frame = new short[frameSize];
               int remaining = samples.length - sampleOffset;
               int copied = Math.min(frameSize, remaining);
               System.arraycopy(samples, sampleOffset, frame, 0, copied);
               sampleOffset += copied;
               lastFrame = frame;
               if (sampleOffset >= samples.length) {
                  finishPlayback();
               }

               return frame;
            }
         } else {
            return null;
         }
      }
   }

   public static void start(short[] pcmSamples, boolean monitorLocally, float volume) {
      start(pcmSamples, monitorLocally, volume, null);
   }

   public static short[] pollLastFrame() {
      synchronized (PLAYBACK_LOCK) {
         short[] frame = lastFrame;
         lastFrame = null;
         return frame;
      }
   }

   public static boolean isPlaying() {
      synchronized (PLAYBACK_LOCK) {
         return playing;
      }
   }

   private static void resetPlayback() {
      finishPlayback();
      lastFrame = null;
      ownerToken = null;
      playbackGeneration.incrementAndGet();
   }

   public static void stop() {
      synchronized (PLAYBACK_LOCK) {
         resetPlayback();
      }
   }

   public static void start(short[] pcmSamples, boolean monitorLocally, float volume, Object playbackOwner) {
      if (pcmSamples != null && pcmSamples.length != 0) {
         synchronized (PLAYBACK_LOCK) {
            resetPlayback();
            samples = Arrays.copyOf(pcmSamples, pcmSamples.length);
            sampleOffset = 0;
            playing = true;
            lastReadNanos = System.nanoTime();
            ownerToken = playbackOwner;
            VoicechatPttBridge.beginPlayback();
         }

         if (monitorLocally && volume > 0.0F) {
            int generation = playbackGeneration.incrementAndGet();
            short[] monitorSamples = Arrays.copyOf(pcmSamples, pcmSamples.length);
            localPlaybackExecutor.execute(() -> playLocal(monitorSamples, volume, generation));
         }
      }
   }

   public static void stopForOwner(Object playbackOwner) {
      synchronized (PLAYBACK_LOCK) {
         if (Objects.equals(ownerToken, playbackOwner)) {
            resetPlayback();
         }
      }
   }
}
