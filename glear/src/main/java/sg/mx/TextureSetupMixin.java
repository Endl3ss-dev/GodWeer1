package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.gui.render.TextureSetup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.TextureSetupCache;

@Mixin({TextureSetup.class})
public class TextureSetupMixin {
   @Inject(
      method = {"singleTextureWithLightmap"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void cachedLightmap(GpuTextureView var0, GpuSampler var1, CallbackInfoReturnable<TextureSetup> var2) {
      TextureSetupCache.lookupLightmapped(var0, var1, var2);
   }

   @Inject(
      method = {"singleTextureWithLightmap"},
      at = {@At("RETURN")}
   )
   private static void storeLightmap(GpuTextureView var0, GpuSampler var1, CallbackInfoReturnable<TextureSetup> var2) {
      TextureSetupCache.storeLightmapped((TextureSetup)var2.getReturnValue());
   }

   @Inject(
      method = {"singleTexture"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void cachedSingle(GpuTextureView var0, GpuSampler var1, CallbackInfoReturnable<TextureSetup> var2) {
      TextureSetupCache.lookupSingle(var0, var1, var2);
   }

   @Inject(
      method = {"singleTexture"},
      at = {@At("RETURN")}
   )
   private static void storeSingle(GpuTextureView var0, GpuSampler var1, CallbackInfoReturnable<TextureSetup> var2) {
      TextureSetupCache.storeSingle((TextureSetup)var2.getReturnValue());
   }
}
