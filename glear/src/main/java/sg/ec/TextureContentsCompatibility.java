package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.slf4j.LoggerFactory;

public final class TextureContentsCompatibility {
   private static final int лО = 6;
   private static final int лВ = 0;
   private static final int лЬ = 0;
   private static final String Зю7 = new String("This is a utility class and cannot be instantiated");
   private static final String Зюl = new String("Dimasik/ResourcePacks");
   private static final String Зюо = new String("Cubemap {} has non-square faces ({}x{}), rescaled to {}x{} for compatibility");
   private static final String ЗюЪ = new String("Dimasik/ResourcePacks");
   private static final String Зюй = new String("Invalid cubemap {} in resource pack, using missing sprite");
   private static final Set<String> С = ConcurrentHashMap.newKeySet();

   public static TextureContents loadContents(ResourceManager resources, ResourceLocation texture) throws IOException {
      try {
         return texture == null ? TextureContents.createMissing() : TextureContents.load(resources, texture);
      } catch (Throwable var3) {
         throw var3;
      }
   }

   private TextureContentsCompatibility() {
      throw new UnsupportedOperationException(Зю7);
   }

   private static TextureContents createMissingCubeMap() {
      NativeImage var0 = new NativeImage(16, 96, false);
      NativeImage var1 = MissingTextureAtlasSprite.generateMissingImage(16, 16);

      for (int var2 = 0; var2 < 6; var2++) {
         var1.copyRect(var0, 0, 0, 0, var2 * 16, 16, 16, false, false);
      }

      var1.close();
      return new TextureContents(var0, null);
   }

   public static TextureContents missingCubeMap(ResourceLocation var0, Exception var1) {
      if (var0 == null || С.add(var0 + "#cubemap")) {
         LoggerFactory.getLogger(ЗюЪ).warn(Зюй, var0, var1);
      }

      return createMissingCubeMap();
   }

   public static TextureContents normalizeCubeMap(ResourceLocation var0, TextureContents var1) {
      NativeImage var2 = var1.image();
      if (var2 == null) {
         return var1;
      } else {
         int var3 = var2.getWidth();
         int var4 = var2.getHeight() / 6;
         if (var4 > 0 && var3 != var4) {
            int var5 = Math.min(Math.min(var3, var4), 2048);
            NativeImage var6 = resizeCubeMapFaces(var2, var3, var4, var5);
            if (var0 == null || С.add(var0 + "#cubemap-square")) {
               LoggerFactory.getLogger(Зюl).warn(Зюо, new Object[]{var0, var3, var4, var5, var5});
            }

            TextureContents var7 = new TextureContents(var6, var1.metadata());
            var1.close();
            return var7;
         } else {
            return var1;
         }
      }
   }

   private static NativeImage resizeCubeMapFaces(NativeImage var0, int var1, int var2, int var3) {
      NativeImage var4 = new NativeImage(var3, var3 * 6, false);
      NativeImage var5 = new NativeImage(var3, var3, false);

      for (int var6 = 0; var6 < 6; var6++) {
         var0.resizeSubRectTo(0, var6 * var2, var1, var2, var5);
         var5.copyRect(var4, 0, 0, 0, var6 * var3, var3, var3, false, false);
      }

      var5.close();
      return var4;
   }
}
