package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.AudioFormat.Encoding;

public final class SoundpadLibrary {
   private static final String ЕбП = new String("README.txt");
   public static final String лю = "kidai_shar";
   public static final String лм = null;
   public static final String ль = null;
   public static final String ли = null;
   private static final int зО = 0;
   private static final int зВ = 0;
   private static final String Ебф = new String(
      "Кастомные звуки SoundPad\n===============================\n\nФормат: WAV (PCM), лучше моно 48kHz 16-bit.\n\nЛюбой .wav в этой папке = новый звук в SoundPad.\nНазвание звука = имя файла без расширения.\n  hello.wav  ->  звук «hello»\n\nВстроенные (если файла нет — берутся из клиента):\n  kidai_shar.wav  ->  «кидай шар отпущу, чмошник ебанный»\n  totem.wav       ->  «Тотем ебливому пидорасу»\n  slabost.wav     ->  «признай свою слабость пидорас»\n  pokupai.wav     ->  «Покупай Димасик клиент сын шлюхи»\n\nПосле добавления файлов вернись во вкладку SoundPad.\nСписок обновится автоматически; также можно нажать «Обновить».\n"
   );
   private static final String ле = null;
   private static final String Ебл = new String("Папка недоступна: ");
   private static final String ЕбД = new String("README.txt");
   private static final String ЕбШ = new String("wav");
   private static final String ЕбР = new String("Пустой файл: ");
   private static final int Ебз = 544501094;
   private static final int Ебр = 65535;
   private static final int ЕбГ = 65535;
   private static final int Ебт = 65535;
   private static final int ЕбА = 1635017060;
   private static final float Ебг = 48000.0F;
   private static final float ЕбЖ = 48000.0F;
   private static final float ЕбЭ = 0.5F;
   private static final String ЕбЙ = new String("Звуки VoiceChat: файлов нет. Кинь .wav в папку и нажми ещё раз.");
   private static final String ЕбФ = new String("Загружено звуков: ");
   private static final String ЕбЮ = new String(", ");
   private static final String Ебъ = new String("Ошибка: ");
   private static final String ЕбЛ = new String("DimasikRoot");
   private static final String ЕбO = new String("dimasik/voicechat");
   private static final String ЕбТ = new String("kidai_shar");
   private static final String ЕбЧ = new String("кидай шар отпущу, чмошник ебанный");
   private static final String Ебв = new String("totem");
   private static final String Ебж = new String("Тотем ебливому пидорасу");
   private static final String Ебщ = new String("slabost");
   private static final String Еб7 = new String("признай свою слабость пидорас");
   private static final String Ебl = new String("pokupai");
   private static final String Ебо = new String("Покупай Димасик клиент сын шлюхи");
   public static final File DIRECTORY = new File(System.getenv(ЕбЛ) + "\\Dimas\\", ЕбO);
   private static final Map<String, String> BUILTIN_LABELS = Map.of(ЕбТ, ЕбЧ, Ебв, Ебж, Ебщ, Еб7, Ебl, Ебо);
   private static final Map<String, SoundpadLibrary.SoundClip> clips = new LinkedHashMap<>();

   private static short[] decodeFile(File file) throws IOException, UnsupportedAudioFileException {
      return decodeBytes(Files.readAllBytes(file.toPath()));
   }

   public static synchronized List<SoundpadLibrary.SoundClip> listAll() {
      return Collections.unmodifiableList(new ArrayList<>(clips.values()));
   }

   public static synchronized List<SoundpadLibrary.SoundClip> listCustom() {
      return clips.values().stream().filter(var0 -> !BUILTIN_LABELS.containsKey(var0.slot())).toList();
   }

   private static short[] decodeStream(AudioInputStream stream) throws IOException {
      AudioFormat format = stream.getFormat();
      if (format.getEncoding() != Encoding.PCM_SIGNED || format.getSampleSizeInBits() != 16 || format.isBigEndian()) {
         AudioFormat pcmFormat = new AudioFormat(
            Encoding.PCM_SIGNED, format.getSampleRate(), 16, format.getChannels(), format.getChannels() * 16 / 8, format.getSampleRate(), false
         );
         stream = AudioSystem.getAudioInputStream(pcmFormat, stream);
         format = stream.getFormat();
      }

      short[] interleaved = readPcm16(stream);
      short[] mono = mixToMono(interleaved, Math.max(1, format.getChannels()));
      return resample(mono, format.getSampleRate(), 48000.0F);
   }

   private static short[] readPcm16(AudioInputStream stream) throws IOException {
      ByteArrayOutputStream output = new ByteArrayOutputStream();
      byte[] buffer = new byte[8192];

      int read;
      while ((read = stream.read(buffer)) >= 0) {
         if (read > 0) {
            output.write(buffer, 0, read);
         }
      }

      byte[] bytes = output.toByteArray();
      int sampleCount = bytes.length / 2;
      short[] samples = new short[sampleCount];

      for (int sample = 0; sample < sampleCount; sample++) {
         int lowByte = bytes[sample * 2] & 255;
         int highByte = bytes[sample * 2 + 1] << 8;
         samples[sample] = (short)(lowByte | highByte);
      }

      return samples;
   }

   private static short[] loadBuiltin(String var0) throws IOException, UnsupportedAudioFileException {
      String var1 = "/assets/dimasik/sounds/voicechat/" + var0 + ".wav";

      short[] var3;
      try (InputStream var2 = SoundpadLibrary.class.getResourceAsStream(var1)) {
         var3 = var2 == null ? null : decodeBytes(var2.readAllBytes());
      }

      return var3;
   }

   private static void reportReload(SoundpadLibrary.ReloadResult var0) {
      if (var0.loaded.isEmpty() && var0.errors.isEmpty()) {
         ChatMessages.show(Localization.translate(ЕбЙ));
         ChatMessages.show(DIRECTORY.getAbsolutePath());
      } else {
         if (!var0.loaded.isEmpty()) {
            ChatMessages.show(Localization.translate(ЕбФ) + var0.loaded.size() + " (" + String.join(ЕбЮ, var0.loaded) + ")");
         }

         for (String var2 : var0.errors) {
            ChatMessages.show(Localization.translate(Ебъ) + var2);
         }
      }
   }

   public static synchronized short[] getPcm(String var0) {
      SoundpadLibrary.SoundClip var1 = clips.get(var0.toLowerCase(Locale.ROOT));
      return var1 != null ? var1.pcm() : null;
   }

   private static short[] mixToMono(short[] interleaved, int channels) {
      if (channels <= 1) {
         return interleaved;
      } else {
         int frameCount = interleaved.length / channels;
         short[] mono = new short[frameCount];

         for (int frame = 0; frame < frameCount; frame++) {
            int sum = 0;
            int base = frame * channels;

            for (int channel = 0; channel < channels; channel++) {
               sum += interleaved[base + channel];
            }

            mono[frame] = (short)(sum / channels);
         }

         return mono;
      }
   }

   public static void ensureDirectory() {
      if (!DIRECTORY.exists()) {
         DIRECTORY.mkdirs();
      }

      File var0 = new File(DIRECTORY, ЕбП);

      try {
         Files.writeString(var0.toPath(), Ебф, StandardCharsets.UTF_8);
      } catch (Exception var2) {
      }
   }

   private SoundpadLibrary() {
   }

   private static short[] tryDecodePcmWave(byte[] var0) {
      if (var0.length < 44 || var0[0] != 82 || var0[1] != 73 || var0[2] != 70 || var0[3] != 70) {
         return null;
      } else if (var0[8] == 87 && var0[9] == 65 && var0[10] == 86 && var0[11] == 69) {
         int var1 = 0;
         int var2 = 0;
         int var3 = 0;
         int var4 = 0;
         int var5 = -1;
         int var6 = 0;
         int var7 = 12;

         while (var7 + 8 <= var0.length) {
            int var8 = var0[var7] & 255 | (var0[var7 + 1] & 255) << 8 | (var0[var7 + 2] & 255) << 16 | (var0[var7 + 3] & 255) << 24;
            int var9 = ByteBuffer.wrap(var0, var7 + 4, 4).order(ByteOrder.LITTLE_ENDIAN).getInt();
            int var10 = var7 + 8;
            if (var9 < 0 || var10 + var9 > var0.length) {
               return null;
            }

            if (var8 == 544501094) {
               if (var9 < 16) {
                  return null;
               }

               ByteBuffer var11 = ByteBuffer.wrap(var0, var10, var9).order(ByteOrder.LITTLE_ENDIAN);
               var4 = var11.getShort() & '\uffff';
               var1 = var11.getShort() & '\uffff';
               var2 = var11.getInt();
               var11.getInt();
               var11.getShort();
               var3 = var11.getShort() & '\uffff';
            } else if (var8 == 1635017060) {
               var5 = var10;
               var6 = var9;
               break;
            }

            var7 = var10 + var9 + (var9 & 1);
         }

         if (var5 < 0 || var1 <= 0 || var2 <= 0) {
            return null;
         } else if (var4 == 1 && var3 == 16) {
            int var15 = var1 * (var3 / 8);
            if (var15 <= 0) {
               return null;
            } else {
               var6 = Math.min(var6, var0.length - var5);
               var6 -= var6 % var15;
               int var16 = var6 / var15;
               if (var16 <= 0) {
                  return null;
               } else {
                  short[] var17 = new short[var16 * var1];
                  ByteBuffer var18 = ByteBuffer.wrap(var0, var5, var6).order(ByteOrder.LITTLE_ENDIAN);

                  for (int var12 = 0; var12 < var17.length; var12++) {
                     var17[var12] = var18.getShort();
                  }

                  short[] var19 = mixToMono(var17, var1);
                  return resample(var19, (float)var2, 48000.0F);
               }
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static synchronized boolean contains(String var0) {
      return clips.containsKey(var0.toLowerCase(Locale.ROOT));
   }

   private static short[] resample(short[] input, float sourceRate, float targetRate) {
      if (input.length != 0 && !(Math.abs(sourceRate - targetRate) < 0.5F)) {
         int sampleCount = Math.max(1, Math.round((float)input.length * (targetRate / sourceRate)));
         short[] output = new short[sampleCount];
         double positionScale = (double)(input.length - 1) / (double)Math.max(1, sampleCount - 1);

         for (int sample = 0; sample < sampleCount; sample++) {
            double position = (double)sample * positionScale;
            int left = (int)position;
            int right = Math.min(left + 1, input.length - 1);
            double blend = position - (double)left;
            output[sample] = (short)((int)Math.round((double)input[left] * (1.0 - blend) + (double)input[right] * blend));
         }

         return output;
      } else {
         return input;
      }
   }

   public static synchronized SoundpadLibrary.ReloadResult reload(boolean var0) {
      ensureDirectory();
      clips.clear();
      SoundpadLibrary.ReloadResult var1 = new SoundpadLibrary.ReloadResult();
      File[] var2 = DIRECTORY.listFiles();
      if (var2 == null) {
         var1.errors.add(Localization.translate(Ебл) + DIRECTORY.getAbsolutePath());
      } else {
         Arrays.sort(var2, (var0x, var1x) -> var0x.getName().compareToIgnoreCase(var1x.getName()));

         for (File var6 : var2) {
            if (var6.isFile()) {
               String var7 = var6.getName();
               if (!var7.equalsIgnoreCase(ЕбД)) {
                  int var8 = var7.lastIndexOf(46);
                  if (var8 > 0) {
                     String var9 = var7.substring(var8 + 1).toLowerCase(Locale.ROOT);
                     if (var9.equals(ЕбШ)) {
                        String var10 = var7.substring(0, var8).trim();
                        if (!var10.isEmpty()) {
                           String var11 = var10.toLowerCase(Locale.ROOT);
                           if (!clips.containsKey(var11)) {
                              try {
                                 short[] var12 = decodeFile(var6);
                                 if (var12 != null && var12.length != 0) {
                                    String var21 = BUILTIN_LABELS.getOrDefault(var11, var10);
                                    clips.put(var11, new SoundpadLibrary.SoundClip(var11, var21, var12));
                                    var1.loaded.add(var21);
                                 } else {
                                    var1.errors.add(Localization.translate(ЕбР) + var7);
                                 }
                              } catch (Exception var151) {
                                 String var13 = var151.getMessage() != null ? var151.getMessage() : var151.getClass().getSimpleName();
                                 var1.errors.add(var7 + ": " + var13);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      for (Entry var17 : BUILTIN_LABELS.entrySet()) {
         String var18 = (String)var17.getKey();
         if (!clips.containsKey(var18)) {
            try {
               short[] var19 = loadBuiltin(var18);
               if (var19 != null && var19.length > 0) {
                  clips.put(var18, new SoundpadLibrary.SoundClip(var18, (String)var17.getValue(), var19));
                  var1.loaded.add((String)var17.getValue() + " (builtin)");
               }
            } catch (Exception var141) {
               String var20 = var141.getMessage() != null ? var141.getMessage() : var141.getClass().getSimpleName();
               var1.errors.add(var18 + " builtin: " + var20);
            }
         }
      }

      if (var0) {
         reportReload(var1);
      }

      return var1;
   }

   private static short[] decodeBytes(byte[] waveBytes) throws UnsupportedAudioFileException, IOException {
      short[] directPcm = tryDecodePcmWave(waveBytes);
      if (directPcm != null && directPcm.length > 0) {
         return directPcm;
      } else {
         short[] var3;
         try (AudioInputStream stream = AudioSystem.getAudioInputStream(new ByteArrayInputStream(waveBytes))) {
            var3 = decodeStream(stream);
         }

         return var3;
      }
   }

   public static synchronized List<SoundpadLibrary.SoundClip> listBuiltin() {
      return clips.values().stream().filter(var0 -> BUILTIN_LABELS.containsKey(var0.slot())).toList();
   }

   public static final class ReloadResult {
      public final List<String> loaded = new ArrayList<>();
      public final List<String> Ещ = new ArrayList<>();
      public final List<String> errors = new ArrayList<>();
   }

   public static record SoundClip(String slot, String displayName, short[] pcm) {
   }
}
