package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Optional;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.MetadataCacheHooks;

@Mixin({SpriteContents.class})
public class SpriteContentsMixin {
   @Unique
   private volatile Object[] metadataCache;

   @Inject(
      method = {"getAdditionalMetadata"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private <T> void cachedMetadata(MetadataSectionType<T> var1, CallbackInfoReturnable<Optional<T>> var2) {
      MetadataCacheHooks.lookup(var1, this.metadataCache, var2);
   }

   @Inject(
      method = {"getAdditionalMetadata"},
      at = {@At("RETURN")}
   )
   private <T> void storeMetadata(MetadataSectionType<T> var1, CallbackInfoReturnable<Optional<T>> var2) {
      this.metadataCache = MetadataCacheHooks.store(var1, this.metadataCache, var2.getReturnValue());
   }
}
