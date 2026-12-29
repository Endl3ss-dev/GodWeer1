package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import sg.ec.compat.FilterMode;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ConvolveOp;
import java.awt.image.Kernel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy;
import javax.imageio.ImageIO;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector4f;
public final class MediaArtworkTextures {
   private static final int ра = 4194304;
   private static final String ан4 = new String("iVBORw0KGgo");
   private static final String аня = new String("/9j/");
   private static final String ан5 = new String("UklGR");
   private static Future<MediaArtworkTextures.Images> field_41d__Future_151sp2z;
   private static MediaArtworkTextures.Texture field_417__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d;
   private static MediaArtworkTextures.Texture field_41d__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d;
   private static MediaArtworkTextures.Texture Щ;
   private static BufferedImage field_417__BufferedImage_1jeczfu;
   private static int рс;
   private static int рх;
   private static final String анэ = new String("png");
   private static final String ан6 = new String("dimasik");
   private static final String анм = new String("data:image/");
   private static final String ань = new String(";base64,");
   private static final float ан2 = 0.04F;
   private static final String ане = new String("https://");
   private static final float ан8 = 255.0F;
   private static final int аню = 16777215;
   private static final String анМ = new String("http://");
   private static final String анч = new String("User-Agent");
   private static final int ани = 8388608;
   private static final String анп = new String("Dimasik/26.2 (desktop artwork)");
   private static final String ан诶 = new String("file:");
   private static final String анК = new String("music-artwork");
   private static final String ан弟 = new String("dimasik-media-artwork");
   private static final int анЫ = 4194305;
   private static final Map<String, Long> Нр = new ConcurrentHashMap<>();
   private static final long анБ = 4194304L;
   private static final int ан西 = 4194304;
   private static final ThreadPoolExecutor field_41d__ThreadPoolExecutor_mesu41 = new ThreadPoolExecutor(
      1, 1, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(1), var0 -> {
         Thread var1 = new Thread(var0, ан弟);
         var1.setDaemon(true);
         return var1;
      }, new DiscardOldestPolicy()
   );
   private static String л9 = "";

   private static MediaArtworkTextures.Texture method_41c__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d(byte[] var0) throws Exception {
      if (var0.length == 0) {
         return null;
      } else {
         NativeImage var1 = NativeImage.read(var0);
         ResourceLocation sx = ResourceLocation.fromNamespaceAndPath(ан6, "music/pezda_artwork_" + ++рх);
         MediaArtworkTextures.Texture sxx = new MediaArtworkTextures.Texture(sx, var1.getWidth(), var1.getHeight());
         Minecraft.getInstance().getTextureManager().register(sx, new DynamicTexture(() -> анК, var1));
         return sxx;
      }
   }

   private static boolean I(int var0, int var1) {
      return var0 > 0 && var1 > 0 && var0 <= 8192 && var1 <= 8192;
   }

   private static void МЭ(String var0) {
      var0 = ьЙ(var0);
      if (!var0.equals(л9)) {
         л9 = var0;
         if (field_41d__Future_151sp2z != null) {
            field_41d__Future_151sp2z.cancel(true);
         }

         М(field_417__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d);
         М(field_41d__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d);
         М(Щ);
         Щ = null;
         field_41d__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d = null;
         field_417__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d = null;
         field_417__BufferedImage_1jeczfu = null;
         рс = 0;
         final String finalVar0 = var0;
         field_41d__Future_151sp2z = var0.isEmpty() ? null : field_41d__ThreadPoolExecutor_mesu41.submit(() -> М(finalVar0, Е(finalVar0)));
      }

      if (field_41d__Future_151sp2z != null && field_41d__Future_151sp2z.isDone()) {
         try {
            MediaArtworkTextures.Images var8 = field_41d__Future_151sp2z.get();
            field_417__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d = method_41c__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d(var8.cover());
            field_417__BufferedImage_1jeczfu = var8.original();
            field_41d__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d = method_41c__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d(var8.ambient());
         } catch (Exception var5) {
         } finally {
            field_41d__Future_151sp2z = null;
         }
      }
   }

   static MediaArtworkTextures.Images М(String var0, byte[] var1) {
      if (var1.length == 0) {
         return MediaArtworkTextures.Images.EMPTY;
      } else {
         try {
            MediaArtworkTextures.Images var10;
            try (ImageInputStream var2 = ImageIO.createImageInputStream(new ByteArrayInputStream(var1))) {
               Iterator var3 = ImageIO.getImageReaders(var2);
               if (!var3.hasNext()) {
                  return MediaArtworkTextures.Images.EMPTY;
               }

               ImageReader var4 = (ImageReader)var3.next();

               try {
                  var4.setInput(var2, true, true);
                  int var5 = var4.getWidth(0);
                  int var6 = var4.getHeight(0);
                  if (!I(var5, var6)) {
                     return MediaArtworkTextures.Images.EMPTY;
                  }

                  ImageReadParam var7 = var4.getDefaultReadParam();
                  int var8 = Math.max(1, (Math.max(var5, var6) + 4095) / 4096);
                  var7.setSourceSubsampling(var8, var8, 0, 0);
                  BufferedImage var9 = var4.read(0, var7);
                  if (Thread.currentThread().isInterrupted()) {
                     return MediaArtworkTextures.Images.EMPTY;
                  }

                  if (Нр.size() > 8) {
                     Нр.clear();
                  }

                  Нр.put(var0, (long)var5 * (long)var6);
                  var10 = new MediaArtworkTextures.Images(М(var9), method_5f(var9), var9);
               } finally {
                  var4.dispose();
               }
            }

            return var10;
         } catch (Exception var191) {
            return MediaArtworkTextures.Images.EMPTY;
         }
      }
   }

   private static byte[] method_5f(BufferedImage var0) throws Exception {
      BufferedImage var1 = new BufferedImage(24, 24, 2);
      Graphics2D var2 = var1.createGraphics();

      try {
         var2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
         var2.drawImage(var0, 0, 0, 24, 24, null);
      } finally {
         var2.dispose();
      }

      float[] var3 = new float[25];
      Arrays.fill(var3, 0.04F);
      ConvolveOp var4 = new ConvolveOp(new Kernel(5, 5, var3), 1, null);

      for (int var5 = 0; var5 < 3; var5++) {
         var1 = var4.filter(var1, null);
      }

      return М(var1);
   }

   static boolean М(String var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      МЭ(var0);
      if (field_417__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d == null) {
         return false;
      } else {
         MediaArtworkTextures.Texture var7 = М(var3, var4);
         float var8 = Math.max(var3 / (float)var7.width(), var4 / (float)var7.height());
         float var9 = var3 / (var8 * (float)var7.width());
         float var10 = var4 / (var8 * (float)var7.height());
         Vector4f var11 = new Vector4f((1.0F - var9) / 2.0F, (1.0F - var10) / 2.0F, var9, var10);
         GuiRenderContext.drawTexture(var1, var2, var3, var4, var5, var11, м(var6), var7.id(), FilterMode.LINEAR);
         return true;
      }
   }

   static boolean М(String var0, float var1, float var2, float var3, float var4, float var5) {
      return М(var0, var1, var2, var3, var3, var4, var5);
   }

   static long м(String var0) {
      return Нр.getOrDefault(var0, 0L);
   }

   static String ьЙ(String var0) {
      if (var0 == null) {
         return "";
      } else {
         var0 = var0.strip();
         if (var0.startsWith(ан4)) {
            return "data:image/png;base64," + var0;
         } else if (var0.startsWith(аня)) {
            return "data:image/jpeg;base64," + var0;
         } else {
            return var0.startsWith(ан5) ? "data:image/webp;base64," + var0 : var0;
         }
      }
   }

   private static MediaArtworkTextures.Texture М(float var0, float var1) {
      if (field_417__BufferedImage_1jeczfu == null) {
         return field_417__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d;
      } else {
         int var2 = Math.max(field_417__BufferedImage_1jeczfu.getWidth(), field_417__BufferedImage_1jeczfu.getHeight());
         double var3 = (double)Math.max(var0 / (float)field_417__BufferedImage_1jeczfu.getWidth(), var1 / (float)field_417__BufferedImage_1jeczfu.getHeight());
         int var5 = Math.max(1, (int)Math.ceil(var3 * (double)var2));
         if (var2 <= var5) {
            return field_417__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d;
         } else {
            if (рс != var5) {
               М(Щ);
               Щ = null;
               рс = var5;

               try {
                  BufferedImage var6 = field_417__BufferedImage_1jeczfu;
                  double var7 = (double)var5 / (double)Math.max(var6.getWidth(), var6.getHeight());
                  int var9 = Math.max(1, (int)Math.round((double)var6.getWidth() * var7));
                  int var10 = Math.max(1, (int)Math.round((double)var6.getHeight() * var7));

                  while (var6.getWidth() != var9 || var6.getHeight() != var10) {
                     int var11 = Math.max(var9, var6.getWidth() / 2);
                     int var12 = Math.max(var10, var6.getHeight() / 2);
                     BufferedImage var13 = new BufferedImage(var11, var12, 2);
                     Graphics2D var14 = var13.createGraphics();

                     try {
                        var14.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                        var14.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                        var14.drawImage(var6, 0, 0, var11, var12, null);
                     } finally {
                        var14.dispose();
                     }

                     if (var6 != field_417__BufferedImage_1jeczfu) {
                        var6.flush();
                     }

                     var6 = var13;
                  }

                  Щ = method_41c__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d(М(var6));
                  if (var6 != field_417__BufferedImage_1jeczfu) {
                     var6.flush();
                  }
               } catch (Exception var19) {
               }
            }

            return Щ != null ? Щ : field_417__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d;
         }
      }
   }

   private static int м(float var0) {
      return Math.round(255.0F * Math.clamp(var0, 0.0F, 1.0F)) << 24 | 16777215;
   }

   static int method_41c__int(byte[] var0) {
      if (var0.length == 0) {
         return 0;
      } else {
         try {
            int var6;
            try (ImageInputStream var1 = ImageIO.createImageInputStream(new ByteArrayInputStream(var0))) {
               Iterator var2 = ImageIO.getImageReaders(var1);
               if (!var2.hasNext()) {
                  return 0;
               }

               ImageReader var3 = (ImageReader)var2.next();

               try {
                  var3.setInput(var1);
                  int var4 = var3.getWidth(0);
                  int var5 = var3.getHeight(0);
                  var6 = I(var4, var5) ? Math.min(var4, var5) : 0;
               } finally {
                  var3.dispose();
               }
            }

            return var6;
         } catch (Exception var151) {
            return 0;
         }
      }
   }

   static byte[] Е(String var0) {
      try {
         byte[] var1;
         if (var0.startsWith(анм) && var0.contains(ань)) {
            if (var0.length() > 8388608) {
               return new byte[0];
            }

            var1 = Base64.getDecoder().decode(var0.substring(var0.indexOf(44) + 1));
         } else if (!var0.startsWith(ане) && !var0.startsWith(анМ)) {
            Path var9 = var0.startsWith(ан诶) ? Path.of(URI.create(var0)) : Path.of(var0);
            if (Files.size(var9) > 4194304L) {
               return new byte[0];
            }

            var1 = Files.readAllBytes(var9);
         } else {
            URLConnection var2 = URI.create(var0).toURL().openConnection();
            var2.setConnectTimeout(5000);
            var2.setReadTimeout(5000);
            var2.setRequestProperty(анч, анп);

            try (InputStream var3 = var2.getInputStream()) {
               var1 = var3.readNBytes(4194305);
            }
         }

         return var1.length <= 4194304 ? var1 : new byte[0];
      } catch (Exception var81) {
         return new byte[0];
      }
   }

   static void Ю(String var0, float var1, float var2, float var3) {
      МЭ(var0);
      if (field_41d__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d != null) {
         GuiRenderContext.drawTexture(
            0.0F,
            0.0F,
            var1,
            var2,
            0.0F,
            new Vector4f(0.0F, 0.0F, 1.0F, 1.0F),
            м(var3),
            field_41d__yjiBAfkBjVDrQrTA_KubcYrtJnbQ2EkEY_7ulk7d.id(),
            FilterMode.LINEAR
         );
      }
   }

   private static byte[] М(BufferedImage var0) throws Exception {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      ImageIO.write(var0, анэ, var1);
      return var1.toByteArray();
   }

   private MediaArtworkTextures() {
   }

   private static void М(MediaArtworkTextures.Texture var0) {
      if (var0 != null) {
         Minecraft.getInstance().getTextureManager().release(var0.id());
      }
   }

   static record Images(byte[] cover, byte[] ambient, BufferedImage original) {
      private static final MediaArtworkTextures.Images EMPTY = new MediaArtworkTextures.Images(new byte[0], new byte[0], null);
   }

   private static record Texture(ResourceLocation id, int width, int height) {
   }
}
