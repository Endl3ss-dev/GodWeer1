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

public final class CustomParticleTextures implements MinecraftAccess {
   private static final String с6Э = new String("README.txt");
   private static final String сщ = "Кастомные формы частиц Dimasik\n==============================\n\nФормат файла: PNG или JPG/JPEG\n(можно даже JPG, переименованный в .png — тоже подхватит)\n\nИмя в меню: имя файла без расширения\n  abemish.png  ->  \"abemish\"\n  weslo.jpg    ->  \"weslo\"\n\nРазмер картинки:\n  - лучше квадрат (256x256, 512x512 или 1000x1000)\n  - можно меньше/больше — размер партикла задаётся слайдером в модуле\n  - слишком маленькие (<64) будут мыльными, слишком большие (>2048) зря жрут память\n\nКак рисовать:\n  - прозрачный фон (для PNG)\n  - сама форма — белая или светлая (цвет партикла красится сверху)\n  - чёрный/тёмный почти не видно (аддитивный бленд)\n\nПосле добавления файлов нажми «Загрузить свои» ещё раз, чтобы обновить список.\n";
   private static final String с6Й = new String(
      "Кастомные формы частиц Dimasik\n==============================\n\nФормат файла: PNG или JPG/JPEG\n(можно даже JPG, переименованный в .png — тоже подхватит)\n\nИмя в меню: имя файла без расширения\n  abemish.png  ->  \"abemish\"\n  weslo.jpg    ->  \"weslo\"\n\nРазмер картинки:\n  - лучше квадрат (256x256, 512x512 или 1000x1000)\n  - можно меньше/больше — размер партикла задаётся слайдером в модуле\n  - слишком маленькие (<64) будут мыльными, слишком большие (>2048) зря жрут память\n\nКак рисовать:\n  - прозрачный фон (для PNG)\n  - сама форма — белая или светлая (цвет партикла красится сверху)\n  - чёрный/тёмный почти не видно (аддитивный бленд)\n\nПосле добавления файлов нажми «Загрузить свои» ещё раз, чтобы обновить список.\n"
   );
   private static final String с6Ф = new String("Папка недоступна: ");
   private static final String с6Ю = new String("TextureManager ещё не готов");
   private static final String с6ъ = new String("README.txt");
   private static final String с6Л = new String(" — имя занято встроенной формой");
   private static final String с6O = new String("dimasik");
   private static final String с6Т = new String("В папке нет PNG/JPG. Путь: ");
   private static final String с6Ч = new String("Загружено форм: ");
   private static final String с6в = new String(", ");
   private static final String с6ж = new String("Ошибка: ");
   private static final String с6щ = new String("png");
   private static final String с67 = new String("jpg");
   private static final String с6l = new String("jpeg");
   private static final String с6о = new String("пустой файл");
   private static final String с6Ъ = new String("не удалось прочитать изображение");
   private static final String с6й = new String("png");
   private static final String с6Я = new String("не удалось конвертировать в PNG");
   private static final String с6Ц = new String("dimasik-custom-particle");
   private static final String с64 = new String("DimasikRoot");
   private static final String с6я = new String("dimasik/particles");
   private static final String с65 = new String("корона");
   private static final String с6э = new String("взрыв куба");
   private static final String с62 = new String("доллар");
   private static final String с66 = new String("сердце");
   private static final String с68 = new String("молния");
   private static final String с6ю = new String("линия");
   private static final String с6м = new String("ромб");
   private static final String с6ь = new String("снежинка");
   private static final String с6и = new String("звезда");
   private static final String с6е = new String("звезда 2");
   private static final String с6М = new String("треугольник");
   private static final String с6ч = new String("свечение");
   private static final String с6п = new String("рандом");
   public static final File З = new File(System.getenv(с64) + "\\Dimas\\", с6я);
   private static final Set<String> э = Set.of(с65, с6э, с62, с66, с68, с6ю, с6м, с6ь, с6и, с6е, с6М, с6ч, с6п);
   private static final Map<String, ResourceLocation> ЕЫ = new LinkedHashMap<>();
   private static final List<ResourceLocation> Е4 = new ArrayList<>();
   private static final AtomicInteger Н = new AtomicInteger();

   public static synchronized ResourceLocation method_413__Identifier_1cexznr(String var0) {
      return ЕЫ.get(var0);
   }

   public static synchronized void й(boolean var0, Runnable var1) {
      弟Р();
      if (MC == null) {
         if (var1 != null) {
            var1.run();
         }
      } else {
         MC.execute(() -> {
            CustomParticleTextures.ScanResult var2 = method_439__IyNFvmV239YsJ7ee_QscpbP3EUjhF0FaL_1byk3ih();
            if (var0) {
               й(var2);
            }

            if (var1 != null) {
               var1.run();
            }
         });
      }
   }

   public static void 弟Р() {
      if (!З.exists()) {
         З.mkdirs();
      }

      File var0 = new File(З, с6Э);

      try {
         Files.writeString(var0.toPath(), с6Й, StandardCharsets.UTF_8);
      } catch (Exception var2) {
      }
   }

   public static synchronized boolean Ьэ(String var0) {
      return ЕЫ.containsKey(var0);
   }

   public static synchronized List<ResourceLocation> method_41c__List_1wvunsu() {
      return Collections.unmodifiableList(new ArrayList<>(ЕЫ.values()));
   }

   private static void й(CustomParticleTextures.ScanResult var0) {
      if (MC.player != null) {
         if (var0.и.isEmpty() && var0.е.isEmpty()) {
            ChatMessages.show(Localization.translate(с6Т) + З.getAbsolutePath());
         } else {
            if (!var0.и.isEmpty()) {
               ChatMessages.show(Localization.translate(с6Ч) + String.join(с6в, var0.и));
            }

            for (String var2 : var0.е) {
               ChatMessages.show(Localization.translate(с6ж) + var2);
            }
         }
      }
   }

   private static boolean ЬI(String var0) {
      return var0.equals(с6щ) || var0.equals(с67) || var0.equals(с6l);
   }

   private static boolean method_37(byte[] var0) {
      return var0.length >= 8 && (var0[0] & 255) == 137 && var0[1] == 80 && var0[2] == 78 && var0[3] == 71;
   }

   private CustomParticleTextures() {
   }

   public static synchronized CustomParticleTextures.ScanResult method_439__IyNFvmV239YsJ7ee_QscpbP3EUjhF0FaL_1byk3ih() {
      弟Р();
      弟У();
      ЕЫ.clear();
      CustomParticleTextures.ScanResult var0 = new CustomParticleTextures.ScanResult();
      File[] var1 = З.listFiles();
      if (var1 == null) {
         var0.е.add(Localization.translate(с6Ф) + З.getAbsolutePath());
         return var0;
      } else if (MC != null && MC.getTextureManager() != null) {
         for (File var5 : var1) {
            if (var5.isFile()) {
               String var6 = var5.getName();
               if (!var6.equalsIgnoreCase(с6ъ)) {
                  int var7 = var6.lastIndexOf(46);
                  if (var7 > 0) {
                     String var8 = var6.substring(var7 + 1).toLowerCase(Locale.ROOT);
                     if (ЬI(var8)) {
                        String var9 = var6.substring(0, var7).trim();
                        if (!var9.isEmpty()) {
                           if (э.contains(var9.toLowerCase(Locale.ROOT))) {
                              var0.е.add(var6 + Localization.translate(с6Л));
                           } else if (!ЕЫ.containsKey(var9)) {
                              try {
                                 NativeImage var10 = й(var5);
                                 ResourceLocation var13 = ResourceLocation.fromNamespaceAndPath(с6O, "custom_particle/" + Н.incrementAndGet());
                                 MC.getTextureManager().register(var13, new DynamicTexture(() -> с6Ц, var10));
                                 Е4.add(var13);
                                 ЕЫ.put(var9, var13);
                                 var0.и.add(var9);
                              } catch (Exception var121) {
                                 String var11 = var121.getMessage() != null ? var121.getMessage() : var121.getClass().getSimpleName();
                                 var0.е.add(var6 + " — " + var11);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return var0;
      } else {
         var0.е.add(Localization.translate(с6Ю));
         return var0;
      }
   }

   public static synchronized List<String> у() {
      return Collections.unmodifiableList(new ArrayList<>(ЕЫ.keySet()));
   }

   private static NativeImage й(File var0) throws Exception {
      byte[] var1 = Files.readAllBytes(var0.toPath());
      if (var1.length < 4) {
         throw new IllegalArgumentException(Localization.translate(с6о));
      } else if (method_37(var1)) {
         return NativeImage.read(var1);
      } else {
         BufferedImage var2 = ImageIO.read(var0);
         if (var2 == null) {
            throw new IllegalArgumentException(Localization.translate(с6Ъ));
         } else {
            BufferedImage var3 = new BufferedImage(var2.getWidth(), var2.getHeight(), 2);
            Graphics var4 = var3.getGraphics();
            var4.drawImage(var2, 0, 0, null);
            var4.dispose();
            ByteArrayOutputStream var5 = new ByteArrayOutputStream();
            if (!ImageIO.write(var3, с6й, var5)) {
               throw new IllegalArgumentException(Localization.translate(с6Я));
            } else {
               return NativeImage.read(var5.toByteArray());
            }
         }
      }
   }

   private static void 弟У() {
      if (MC != null && MC.getTextureManager() != null) {
         for (ResourceLocation var1 : Е4) {
            MC.getTextureManager().release(var1);
         }

         Е4.clear();
      } else {
         Е4.clear();
      }
   }

   public static final class ScanResult {
      private final List<String> и = new ArrayList<>();
      private final List<String> е = new ArrayList<>();
   }
}
