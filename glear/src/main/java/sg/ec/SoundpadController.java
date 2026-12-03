package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.File;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import offline.safety.Disabled;

public final class SoundpadController {
   private static final float Нтъ = 0.8F;
   private static final long х3 = 250L;
   private final Map<String, Integer> bindings = new LinkedHashMap<>();
   private Runnable onChange = () -> {
   };
   private boolean monitorLocally = true;
   private float localVolume = 0.8F;
   private long lastPlayMillis;
   private long fileFingerprint;
   private static final float НтЛ = 0.1F;
   private static final float НтO = 1.5F;
   private static final float НтТ = 0.1F;
   private static final float НтЧ = 1.5F;
   private static final String Нтв = new String("SoundPad: пользовательских .wav файлов нет");
   private static final String Нтж = new String("SoundPad: загружено звуков — ");
   private static final String Нтщ = new String("SoundPad ошибка: ");
   private static final String Нт7 = new String("explorer.exe");
   private static final String Нтl = new String("Не удалось открыть папку SoundPad: ");
   private static final long Нто = 250L;
   private static final String НтЪ = new String("Simple Voice Chat не найден");
   private static final String Нтй = new String("SoundPad: файл не найден — ");
   private static final long НтЯ = 1125899906842597L;
   private static final long НтЦ = 31L;
   private static final long Нт4 = 31L;
   private static final long Нтя = 31L;
   private static final String Нт5 = new String(".wav");
   private static final Object PLAYBACK_OWNER = SoundpadController.class;

   public synchronized boolean isLocalMonitoringEnabled() {
      return this.monitorLocally;
   }

   public void openDirectory() {
      try {
         SoundpadLibrary.ensureDirectory();
         ProcessBuilder var10000 = new ProcessBuilder(Нт7, SoundpadLibrary.DIRECTORY.getAbsolutePath());
         Disabled.reject();
         var10000.start();
      } catch (Exception var31) {
         String var2 = var31.getMessage() != null ? var31.getMessage() : var31.getClass().getSimpleName();
         ChatMessages.show(Localization.translate(Нтl) + var2);
         ChatMessages.show(SoundpadLibrary.DIRECTORY.getAbsolutePath());
      }
   }

   public boolean handleKey(int var1) {
      String var2 = null;
      synchronized (this) {
         for (SoundpadLibrary.SoundClip var5 : SoundpadLibrary.listCustom()) {
            if (this.bindings.getOrDefault(var5.slot(), -1) == var1) {
               var2 = var5.slot();
               break;
            }
         }
      }

      if (var2 == null) {
         return false;
      } else {
         this.play(var2);
         return true;
      }
   }

   public synchronized void setChangeListener(Runnable var1) {
      this.onChange = var1 != null ? var1 : () -> {
      };
   }

   private long computeFileFingerprint() {
      File[] var1 = SoundpadLibrary.DIRECTORY.listFiles((var0, var1x) -> var1x.toLowerCase().endsWith(Нт5));
      if (var1 == null) {
         return 0L;
      } else {
         Arrays.sort(var1, (var0, var1x) -> var0.getName().compareToIgnoreCase(var1x.getName()));
         long var2 = 1125899906842597L;

         for (File var7 : var1) {
            var2 = 31L * var2 + (long)var7.getName().toLowerCase().hashCode();
            var2 = 31L * var2 + var7.length();
            var2 = 31L * var2 + var7.lastModified();
         }

         return var2;
      }
   }

   public synchronized void setLocalVolume(float var1) {
      this.localVolume = Math.clamp(var1, 0.1F, 1.5F);
      this.onChange.run();
   }

   public synchronized int getBinding(String var1) {
      return this.bindings.getOrDefault(var1, -1);
   }

   public synchronized void applyConfig(Map<String, Integer> var1, boolean monitorLocally, float var3) {
      this.bindings.clear();
      if (var1 != null) {
         this.bindings.putAll(var1);
      }

      this.monitorLocally = monitorLocally;
      this.localVolume = Math.clamp(var3, 0.1F, 1.5F);
   }

   public SoundpadController() {
      SoundpadLibrary.ensureDirectory();
      SoundpadLibrary.reload(false);
      this.fileFingerprint = this.computeFileFingerprint();
   }

   public synchronized void reload(boolean var1) {
      SoundpadLibrary.ReloadResult var2 = SoundpadLibrary.reload(false);
      this.fileFingerprint = this.computeFileFingerprint();
      if (var1) {
         int var3 = SoundpadLibrary.listCustom().size();
         if (var3 == 0) {
            ChatMessages.show(Localization.translate(Нтв));
            ChatMessages.show(SoundpadLibrary.DIRECTORY.getAbsolutePath());
         } else {
            ChatMessages.show(Localization.translate(Нтж) + var3);
         }

         for (String var5 : var2.errors) {
            ChatMessages.show(Localization.translate(Нтщ) + var5);
         }
      }
   }

   public synchronized float getLocalVolume() {
      return this.localVolume;
   }

   public void stop() {
      VoicechatAudioPlayback.stopForOwner(PLAYBACK_OWNER);
   }

   public synchronized boolean reloadIfChanged() {
      long var1 = this.computeFileFingerprint();
      if (var1 == this.fileFingerprint) {
         return false;
      } else {
         SoundpadLibrary.reload(false);
         this.fileFingerprint = var1;
         return true;
      }
   }

   public synchronized Map<String, Integer> copyBindings() {
      return new LinkedHashMap<>(this.bindings);
   }

   public synchronized void setLocalMonitoring(boolean monitorLocally) {
      this.monitorLocally = monitorLocally;
      this.onChange.run();
   }

   public void play(String var1) {
      long var2 = System.currentTimeMillis();
      synchronized (this) {
         if (var2 - this.lastPlayMillis < 250L) {
            return;
         }

         this.lastPlayMillis = var2;
      }

      if (!VoicechatPttBridge.isAvailable()) {
         ChatMessages.show(Localization.translate(НтЪ));
      } else {
         short[] var4 = SoundpadLibrary.getPcm(var1);
         if (var4 == null) {
            this.reload(false);
            var4 = SoundpadLibrary.getPcm(var1);
         }

         if (var4 == null) {
            ChatMessages.show(Localization.translate(Нтй) + var1 + ".wav");
         } else {
            boolean var5;
            float var6;
            synchronized (this) {
               var5 = this.monitorLocally;
               var6 = this.localVolume;
            }

            VoicechatAudioPlayback.start(var4, var5, var6, PLAYBACK_OWNER);
         }
      }
   }

   public synchronized void setBinding(String var1, int var2) {
      if (var1 != null && !var1.isBlank()) {
         if (var2 >= 0) {
            this.bindings.replaceAll((var2xx, var3) -> !var2xx.equals(var1) && var3 == var2 ? -1 : var3);
         }

         this.bindings.put(var1, var2);
         this.onChange.run();
      }
   }

   public synchronized List<SoundpadLibrary.SoundClip> getCustomClips() {
      return SoundpadLibrary.listCustom();
   }
}
