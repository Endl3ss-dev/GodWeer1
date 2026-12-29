package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;

public final class CustomPictureRegistry implements MinecraftAccess {
   private static final String НМ_ = new String("README.txt");
   private static final String README_TEXT = "Пользовательские картинки для модуля Picture\n=============================================\n\nПоложите сюда PNG, JPG, JPEG или WebP.\nИмя файла без расширения появится в списке «Картинка».\n\nПосле добавления файлов нажмите «Загрузить свои» в настройках Picture ещё раз.\nЛучше использовать изображения не больше 4096x4096 пикселей.\n";
   private static final String НМ0 = new String(
      "Пользовательские картинки для модуля Picture\n=============================================\n\nПоложите сюда PNG, JPG, JPEG или WebP.\nИмя файла без расширения появится в списке «Картинка».\n\nПосле добавления файлов нажмите «Загрузить свои» в настройках Picture ещё раз.\nЛучше использовать изображения не больше 4096x4096 пикселей.\n"
   );
   private static final String НМу = new String("Папка недоступна: ");
   private static final String НМI = new String("TextureManager ещё не готов");
   private static final String НМы = new String("README.txt");
   private static final String НМш = new String(" — имя занято встроенной картинкой");
   private static final String НМц = new String("dimasik");
   private static final String НчЕ = new String("png");
   private static final String НчЗ = new String("jpg");
   private static final String НчН = new String("jpeg");
   private static final String НчЩ = new String("webp");
   private static final String Нча = new String("не удалось прочитать изображение");
   private static final String Нчс = new String("размер больше 4096x4096");
   private static final String Нчх = new String("png");
   private static final String Нч必 = new String("не удалось конвертировать в PNG");
   private static final String НчП = new String("В папке нет PNG/JPG/WebP. Путь: ");
   private static final String Нчф = new String("Загружено картинок: ");
   private static final String Нчл = new String(", ");
   private static final String НчД = new String("Ошибка: ");
   private static final String НчШ = new String("dimasik-custom-picture");
   private static final String НчР = new String("DimasikRoot");
   private static final String Нчз = new String("dimasik/pictures");
   private static final String Нчр = new String("сюся");
   private static final String НчГ = new String("могучий орёл");
   public static final File DIRECTORY = new File(System.getenv(НчР) + "\\Dimas\\", Нчз);
   private static final Set<String> RESERVED_NAMES = Set.of(Нчр, НчГ);
   private static final Map<String, CustomPictureRegistry.Picture> pictures = new LinkedHashMap<>();
   private static final List<ResourceLocation> registeredTextures = new ArrayList<>();
   private static final AtomicInteger textureSequence = new AtomicInteger();

   private static void releaseTextures() {
      if (MC != null && MC.getTextureManager() != null) {
         for (ResourceLocation var1 : registeredTextures) {
            MC.getTextureManager().release(var1);
         }

         registeredTextures.clear();
      } else {
         registeredTextures.clear();
      }
   }

   private CustomPictureRegistry() {
   }

   private static void showReport(CustomPictureRegistry.LoadReport report) {
      if (MC.player != null) {
         if (report.loadedNames.isEmpty() && report.errors.isEmpty()) {
            ChatMessages.show(Localization.translate(НчП) + DIRECTORY.getAbsolutePath());
         } else {
            if (!report.loadedNames.isEmpty()) {
               ChatMessages.show(Localization.translate(Нчф) + String.join(Нчл, report.loadedNames));
            }

            for (String var2 : report.errors) {
               ChatMessages.show(Localization.translate(НчД) + var2);
            }
         }
      }
   }

   public static synchronized void reload(boolean showMessages, Runnable onComplete) {
      ensureDirectory();
      if (MC == null) {
         if (onComplete != null) {
            onComplete.run();
         }
      } else {
         MC.execute(() -> {
            CustomPictureRegistry.LoadReport var2 = loadDirectory();
            if (showMessages) {
               showReport(var2);
            }

            if (onComplete != null) {
               onComplete.run();
            }
         });
      }
   }

   private static NativeImage readImage(File file) throws Exception {
      BufferedImage var1 = ImageIO.read(file);
      if (var1 == null) {
         throw new IllegalArgumentException(Localization.translate(Нча));
      } else if (var1.getWidth() <= 4096 && var1.getHeight() <= 4096) {
         BufferedImage var2 = new BufferedImage(var1.getWidth(), var1.getHeight(), 2);
         Graphics var3 = var2.getGraphics();
         var3.drawImage(var1, 0, 0, null);
         var3.dispose();
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         if (!ImageIO.write(var2, Нчх, var4)) {
            throw new IllegalArgumentException(Localization.translate(Нч必));
         } else {
            return NativeImage.read(var4.toByteArray());
         }
      } else {
         throw new IllegalArgumentException(Localization.translate(Нчс));
      }
   }

   private static boolean isSupportedExtension(String extension) {
      String var1 = extension.toLowerCase(Locale.ROOT);
      return var1.equals(НчЕ) || var1.equals(НчЗ) || var1.equals(НчН) || var1.equals(НчЩ);
   }

   public static synchronized CustomPictureRegistry.Picture get(String name) {
      return pictures.get(name);
   }

   private static synchronized CustomPictureRegistry.LoadReport loadDirectory() {
      ensureDirectory();
      releaseTextures();
      pictures.clear();
      CustomPictureRegistry.LoadReport var0 = new CustomPictureRegistry.LoadReport();
      File[] var1 = DIRECTORY.listFiles();
      if (var1 == null) {
         var0.errors.add(Localization.translate(НМу) + DIRECTORY.getAbsolutePath());
         return var0;
      } else if (MC != null && MC.getTextureManager() != null) {
         for (File var5 : var1) {
            if (var5.isFile() && !var5.getName().equalsIgnoreCase(НМы)) {
               String var6 = var5.getName();
               int var7 = var6.lastIndexOf(46);
               if (var7 > 0 && isSupportedExtension(var6.substring(var7 + 1))) {
                  String var8 = var6.substring(0, var7).trim();
                  if (!var8.isEmpty()) {
                     if (RESERVED_NAMES.contains(var8.toLowerCase(Locale.ROOT))) {
                        var0.errors.add(var6 + Localization.translate(НМш));
                     } else if (!pictures.containsKey(var8)) {
                        try {
                           NativeImage var9 = readImage(var5);
                           float var13 = (float)var9.getWidth() / (float)var9.getHeight();
                           ResourceLocation var11 = ResourceLocation.fromNamespaceAndPath(НМц, "custom_picture/" + textureSequence.incrementAndGet());
                           MC.getTextureManager().register(var11, new DynamicTexture(() -> НчШ, var9));
                           registeredTextures.add(var11);
                           pictures.put(var8, new CustomPictureRegistry.Picture(var11, var13));
                           var0.loadedNames.add(var8);
                        } catch (Exception var121) {
                           String var10 = var121.getMessage() != null ? var121.getMessage() : var121.getClass().getSimpleName();
                           var0.errors.add(var6 + " — " + var10);
                        }
                     }
                  }
               }
            }
         }

         return var0;
      } else {
         var0.errors.add(Localization.translate(НМI));
         return var0;
      }
   }

   public static synchronized List<String> getNames() {
      return Collections.unmodifiableList(new ArrayList<>(pictures.keySet()));
   }

   public static void ensureDirectory() {
      if (!DIRECTORY.exists()) {
         DIRECTORY.mkdirs();
      }

      File var0 = new File(DIRECTORY, НМ_);

      try {
         Files.writeString(var0.toPath(), НМ0, StandardCharsets.UTF_8);
      } catch (Exception var2) {
      }
   }

   private static final class LoadReport {
      private final List<String> loadedNames = new ArrayList<>();
      private final List<String> errors = new ArrayList<>();
   }

   public static record Picture(ResourceLocation texture, float aspectRatio) {
   }
}
