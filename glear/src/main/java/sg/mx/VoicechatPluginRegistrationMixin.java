package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import de.maxhenkel.voicechat.api.VoicechatPlugin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.DimasikVoicechatPlugin;

@Pseudo
@Mixin(
   targets = {"de.maxhenkel.voicechat.intercompatibility.FabricCommonCompatibilityManager"},
   remap = false
)
public abstract class VoicechatPluginRegistrationMixin {
   @Inject(
      method = {"loadPlugins"},
      at = {@At("RETURN")},
      cancellable = true,
      remap = false
   )
   private void addDimasikVoicechatPlugin(CallbackInfoReturnable<List<VoicechatPlugin>> result) {
      List plugins = new ArrayList((Collection)result.getReturnValue());
      plugins.add(new DimasikVoicechatPlugin());
      result.setReturnValue(plugins);
   }
}
