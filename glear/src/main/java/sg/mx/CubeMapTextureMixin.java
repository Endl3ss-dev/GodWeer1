package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.texture.CubeMapTexture;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import sg.ec.CubeMapTextureLoadAdapter;

@Mixin({CubeMapTexture.class})
public abstract class CubeMapTextureMixin {
   @WrapMethod(
      method = {"loadContents"}
   )
   private TextureContents safeLoadCubeMapContents(ResourceManager var1, Operation<TextureContents> var2) {
      return CubeMapTextureLoadAdapter.loadCompatibleContents((ReloadableTexture)(Object)this, var1, var2);
   }
}
