package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.renderer.CloudRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.AmbienceModule;
import sg.ec.DimasikClient;
import sg.ec.misc.HpHelperModule;
import sg.ec.render.ShaderMistModule;

@Mixin({CloudRenderer.class})
public abstract class CloudRendererMixin {
   @ModifyVariable(
      method = {"render"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private int ghoulCloudColor(int var1) {
      return HpHelperModule.isWarningActive() ? HpHelperModule.getHealthTintRgb() : var1;
   }

   @Inject(
      method = {"render"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void removeClouds(CallbackInfo var1) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         AmbienceModule var2 = DimasikClient.getInstance().getManagers().getModules().getAmbience();
         if (var2 != null && var2.ЛЛ()) {
            var1.cancel();
         } else {
            ShaderMistModule var3 = DimasikClient.getInstance().getManagers().getModules().getShaderMist();
            if (var3 != null && var3.isMistEnabled()) {
               var1.cancel();
            }
         }
      }
   }
}
