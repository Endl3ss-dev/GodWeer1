package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.FallbackResourceManager;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceMetadata;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.HasherUtils;

@Mixin({FallbackResourceManager.class})
public abstract class FallbackResourceManagerMixin {
   private static final String Зь8 = new String("dimasik");
   private static final String Зью = new String(".png");
   private static final String Зьм = new String(".vsh");
   private static final String Зьь = new String(".fsh");
   private static final String Зьи = new String(".glsl");

   @Inject(
      method = {"createResource"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void decryptDimasikResource(
      PackResources var0, ResourceLocation var1, IoSupplier<InputStream> var2, IoSupplier<ResourceMetadata> var3, CallbackInfoReturnable<Resource> var4
   ) {
      if (shouldDecrypt(var1)) {
         Resource var5 = (Resource)var4.getReturnValue();
         Resource var6 = new Resource(var5.source(), () -> decrypt(var5, var1), var5::metadata);
         var4.setReturnValue(var6);
      }
   }

   private static InputStream decrypt(Resource var0, ResourceLocation var1) throws IOException {
      InputStream var6;
      try (InputStream var2 = var0.open()) {
         try {
            var6 = HasherUtils.openResource(var2, var1.toString());
         } catch (GeneralSecurityException var61) {
            throw new IOException("Failed to decrypt resource: " + var1, var61);
         }
      }

      return var6;
   }

   private static boolean shouldDecrypt(ResourceLocation var0) {
      if (!Зь8.equals(var0.getNamespace())) {
         return false;
      } else {
         String var1 = var0.getPath();
         return var1.endsWith(Зью) || var1.endsWith(Зьм) || var1.endsWith(Зьь) || var1.endsWith(Зьи);
      }
   }
}
