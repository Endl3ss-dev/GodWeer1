package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.server.packs.resources.ResourceManager;

public final class CubeMapTextureLoadAdapter {
   private CubeMapTextureLoadAdapter() {
   }

   public static TextureContents loadCompatibleContents(ReloadableTexture var0, ResourceManager var1, Operation<TextureContents> var2) {
      return TextureContentsCompatibility.normalizeCubeMap(var0.resourceId(), (TextureContents)var2.call(new Object[]{var1}));
   }
}
