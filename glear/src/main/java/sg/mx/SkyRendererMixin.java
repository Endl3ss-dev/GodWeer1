package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.AmbienceModule;
import sg.ec.DimasikClient;
import sg.ec.misc.HpHelperModule;

@Mixin({SkyRenderer.class})
public abstract class SkyRendererMixin {
   @ModifyExpressionValue(
      method = {"renderSkyDisc", "renderDarkDisc", "renderSun", "renderMoon", "renderStars", "renderSunriseAndSunset", "renderEndSky", "renderEndFlash"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/SkyRenderer;renderTarget:Lcom/mojang/blaze3d/pipeline/RenderTarget;"
      )}
   )
   private RenderTarget dimasik$currentSkyTarget(RenderTarget var1) {
      return Minecraft.getInstance().gameRenderer.mainRenderTarget();
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("RETURN")}
   )
   private void dimasikSkyOverrides(ClientLevel var1, float var2, Camera var3, SkyRenderState var4, CallbackInfo var5) {
      if (HpHelperModule.isWarningActive()) {
         int var7 = HpHelperModule.getHealthTintRgb();
         var4.skyColor = var7;
         var4.sunriseAndSunsetColor = var7;
         var4.starBrightness = 0.0F;
         var4.shouldRenderDarkDisc = false;
      } else {
         AmbienceModule var6 = ambience();
         if (var6 != null) {
            var6.а(var4);
         }

         if (shouldHideVanillaStars()) {
            var4.starBrightness = 0.0F;
         }
      }
   }

   private static boolean shouldHideVanillaStars() {
      AmbienceModule var0 = ambience();
      return var0 != null && var0.method_41b_430__boolean();
   }

   private static AmbienceModule ambience() {
      return DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null
         ? DimasikClient.getInstance().getManagers().getModules().getAmbience()
         : null;
   }
}
