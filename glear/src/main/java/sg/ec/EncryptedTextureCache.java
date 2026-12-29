package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

public final class EncryptedTextureCache {
   private static final String Нъу = new String("dimasik");
   private static final String НъI = new String(".png");
   private static final Set<ResourceLocation> registeredIds = ConcurrentHashMap.newKeySet();

   private static boolean isEncryptedTexture(ResourceLocation id) {
      return Нъу.equals(id.getNamespace()) && id.getPath().endsWith(НъI);
   }

   public static AbstractTexture get(ResourceLocation id) {
      TextureManager var1 = Minecraft.getInstance().getTextureManager();
      if (!isEncryptedTexture(id)) {
         return var1.getTexture(id);
      } else {
         if (registeredIds.add(id)) {
            try {
               var1.registerAndLoad(id, new EncryptedTextureCache.EncryptedTexture(id));
            } catch (RuntimeException var3) {
               registeredIds.remove(id);
               throw var3;
            }
         }

         return var1.getTexture(id);
      }
   }

   private EncryptedTextureCache() {
   }

   private static final class EncryptedTexture extends ReloadableTexture {
      public TextureContents loadContents(ResourceManager resources) throws IOException {
         try {
            TextureContents var4;
            try (
               InputStream var2 = resources.open(this.resourceId());
               InputStream sx = HasherUtils.openResource(var2, this.resourceId().toString());
            ) {
               var4 = new TextureContents(NativeImage.read(sx), null);
            }

            return var4;
         } catch (GeneralSecurityException var101) {
            throw new IOException("Unable to decrypt texture: " + this.resourceId(), var101);
         }
      }

      private EncryptedTexture(ResourceLocation id) {
         super(id);
      }
   }
}
