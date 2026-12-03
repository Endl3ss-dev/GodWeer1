package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import java.util.List;
import java.util.Map;
import net.minecraft.client.gui.font.FontManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.CustomFontModule;
import sg.ec.LocalFontResources;

@Mixin({FontManager.class})
public class FontManagerLocalFontsMixin {
   @ModifyExpressionValue(
      method = {"prepare"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/resources/FileToIdConverter;listMatchingResourceStacks(Lnet/minecraft/server/packs/resources/ResourceManager;)Ljava/util/Map;"
      )}
   )
   private Map<Identifier, List<Resource>> dimasik$localFonts(Map<Identifier, List<Resource>> resources) {
      return LocalFontResources.addFontDefinitions(resources);
   }

   @Inject(
      method = {"apply"},
      at = {@At("TAIL")}
   )
   private void dimasik$refreshFontOptions(CallbackInfo callback) {
      CustomFontModule.refreshOptions();
   }
}
