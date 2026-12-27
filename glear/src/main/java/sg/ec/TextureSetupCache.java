package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.TextureSetup;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class TextureSetupCache {
   private static final TextureSetup[] lightmapped = new TextureSetup[8];
   private static int lightmappedIndex;
   private static final TextureSetup[] single = new TextureSetup[8];
   private static int singleIndex;

   public static void lookupSingle(GpuTextureView texture, GpuSampler sampler, CallbackInfoReturnable<TextureSetup> callback) {
      for (TextureSetup setup : single) {
         if (setup != null && setup.texure0() == texture && setup.sampler0() == sampler) {
            callback.setReturnValue(setup);
            return;
         }
      }
   }

   public static void storeLightmapped(TextureSetup setup) {
      lightmapped[lightmappedIndex] = setup;
      lightmappedIndex = lightmappedIndex + 1 & 7;
   }

   public static void storeSingle(TextureSetup setup) {
      single[singleIndex] = setup;
      singleIndex = singleIndex + 1 & 7;
   }

   private TextureSetupCache() {
   }

   public static void lookupLightmapped(GpuTextureView texture, GpuSampler sampler, CallbackInfoReturnable<TextureSetup> callback) {
      GpuTextureView lightmap = Minecraft.getInstance().gameRenderer.lightmap();

      for (TextureSetup setup : lightmapped) {
         if (setup != null && setup.texure0() == texture && setup.sampler0() == sampler && setup.texure2() == lightmap) {
            callback.setReturnValue(setup);
            return;
         }
      }
   }
}
