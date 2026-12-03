package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.util.Optional;
import net.minecraft.client.renderer.texture.MipmapStrategy;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.client.resources.metadata.texture.TextureMetadataSection;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;

public final class AssetTexture extends ReloadableTexture {
   private static final TextureMetadataSection BUNDLED_METADATA = new TextureMetadataSection(true, true, MipmapStrategy.AUTO, 0.0F);
   private final boolean forceClasspath;

   public AssetTexture(Identifier id, boolean forceClasspath) {
      super(id);
      this.forceClasspath = forceClasspath;
   }

   public AssetTexture(Identifier id) {
      this(id, false);
   }

   public TextureContents loadContents(ResourceManager resources) throws IOException {
      if (!this.forceClasspath) {
         Optional var2 = resources.getResource(this.resourceId());
         if (var2.isPresent()) {
            Resource var6 = (Resource)var2.get();
            TextureMetadataSection var4 = (TextureMetadataSection)var6.metadata().getSection(TextureMetadataSection.TYPE).orElse(null);
            return this.load(var6.open(), var4);
         }
      }

      String var5 = "/assets/" + this.resourceId().getNamespace() + "/" + this.resourceId().getPath();
      InputStream var3 = AssetTexture.class.getResourceAsStream(var5);
      if (var3 == null) {
         throw new FileNotFoundException(var5);
      } else {
         return this.load(var3, BUNDLED_METADATA);
      }
   }

   private TextureContents load(InputStream input, TextureMetadataSection metadata) throws IOException {
      try {
         InputStream var3 = input;

         TextureContents var5;
         try (InputStream var4 = HasherUtils.openResource(input, this.resourceId().toString())) {
            var5 = new TextureContents(NativeImage.read(var4), metadata);
         } catch (Throwable var10) {
            if (input != null) {
               try {
                  var3.close();
               } catch (Throwable var7) {
                  var10.addSuppressed(var7);
               }
            }

            throw var10;
         }

         if (input != null) {
            input.close();
         }

         return var5;
      } catch (GeneralSecurityException var111) {
         throw new IOException("Failed to decrypt texture: " + this.resourceId(), var111);
      }
   }
}
