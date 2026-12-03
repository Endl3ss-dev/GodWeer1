package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.io.InputStream;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.CodeSourceResourceLoader;
import sg.ec.MixinModConditions;

@MixinModConditions({"replaymod", "viafabricplus"})
@Pseudo
@Mixin(
   targets = {"com.viaversion.viaversion.api.data.MappingDataLoader", "com.replaymod.replaystudio.lib.viaversion.api.data.MappingDataLoader"},
   remap = false
)
public abstract class MappingDataResourceCompatibilityMixin {
   @Shadow(
      remap = false
   )
   @Final
   private Class<?> dataLoaderClass;
   @Shadow(
      remap = false
   )
   @Final
   private String dataPath;

   @Inject(
      method = {"getResource(Ljava/lang/String;)Ljava/io/InputStream;"},
      at = {@At("HEAD")},
      cancellable = true,
      remap = false
   )
   private void dimasik$readOwnedMapping(String resourceName, CallbackInfoReturnable<InputStream> result) {
      result.setReturnValue(CodeSourceResourceLoader.openResource(this.dataLoaderClass, this.dataPath + resourceName));
   }
}
