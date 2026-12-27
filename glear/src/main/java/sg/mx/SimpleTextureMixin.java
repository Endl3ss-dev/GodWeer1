package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.server.packs.resources.ResourceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.TextureContentsCompatibility;

@Mixin({SimpleTexture.class})
public abstract class SimpleTextureMixin {
   @Inject(
      method = {"loadContents"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void loadContentsSafe(ResourceManager var1, CallbackInfoReturnable<TextureContents> var2) throws IOException {
      ReloadableTexture var3 = (ReloadableTexture)(Object)this;
      var2.setReturnValue(TextureContentsCompatibility.loadContents(var1, var3.resourceId()));
   }
}
