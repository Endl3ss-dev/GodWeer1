package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.BufferedInputStream;
import java.io.InputStream;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
public final class CarStuntAudio {
   private volatile boolean stopRequested;
   private volatile Clip clip;
   private static final String THREAD_NAME = new String("dimasik-car-stunt");
   private static final String AUDIO_RESOURCE = new String("/assets/dimasik/sounds/pitbike_stunt.wav");
   private static final float GAIN_DECIBELS = -6.0F;
   private static final long POLL_INTERVAL_MILLIS = 20L;

   public void stop() {
      this.stopRequested = true;
      Clip currentClip = this.clip;
      if (currentClip != null) {
         currentClip.stop();
         currentClip.close();
      }
   }

   public static CarStuntAudio start() {
      CarStuntAudio audio = new CarStuntAudio();
      Thread worker = new Thread(audio::runPlayback, THREAD_NAME);
      worker.setDaemon(true);
      worker.start();
      return audio;
   }

   private void runPlayback() {
      try (InputStream resource = CarStuntAudio.class.getResourceAsStream(AUDIO_RESOURCE)) {
         if (resource != null && !this.stopRequested) {
            try (
               BufferedInputStream buffered = new BufferedInputStream(resource);
               AudioInputStream audioStream = AudioSystem.getAudioInputStream(buffered);
            ) {
               Clip currentClip = AudioSystem.getClip();
               this.clip = currentClip;
               if (!this.stopRequested) {
                  currentClip.open(audioStream);
                  if (currentClip.isControlSupported(Type.MASTER_GAIN)) {
                     FloatControl gain = (FloatControl)currentClip.getControl(Type.MASTER_GAIN);
                     gain.setValue(Math.clamp(-6.0F, gain.getMinimum(), gain.getMaximum()));
                  }

                  if (!this.stopRequested) {
                     currentClip.loop(-1);
                  }

                  while (!this.stopRequested && currentClip.isOpen()) {
                     Thread.sleep(20L);
                  }
               } else {
                  currentClip.close();
               }
            }
         }
      } catch (InterruptedException var22) {
         Thread.currentThread().interrupt();
      } catch (Exception var23) {
      } finally {
         this.stop();
      }
   }
}
