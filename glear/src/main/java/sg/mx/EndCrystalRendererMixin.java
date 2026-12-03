package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.combat.CrystalAuraModule;
import sg.ec.render.CustomCrystalModule;
import sg.ec.DimasikClient;

@Mixin({EndCrystalRenderer.class})
public class EndCrystalRendererMixin {
   @Unique
   private boolean dimasik$cubeVisible;
   @Unique
   private boolean dimasik$baseVisible;
   @Unique
   private float dimasik$outerGlassPivotY;
   @Unique
   private boolean dimasik$prepared;

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void prepareCustomCrystal(EndCrystalRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      CrystalAuraModule var6 = getCrystalAura();
      if (var6 != null && var6.т(var1.x, var1.y, var1.z)) {
         var5.cancel();
      } else {
         CustomCrystalModule var7 = getModule();
         if (var7 != null) {
            EndCrystalModel var8 = ((EndCrystalRendererAccessor)(Object)this).dimasik$getModel();
            this.dimasik$cubeVisible = var8.cube.visible;
            this.dimasik$baseVisible = var8.base.visible;
            this.dimasik$outerGlassPivotY = var8.outerGlass.y;
            var7.hideModelParts(var8);
            var7.scaleModel(var2);
            this.dimasik$prepared = true;
         }
      }
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("RETURN")}
   )
   private void restoreCustomCrystal(EndCrystalRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (this.dimasik$prepared) {
         CustomCrystalModule var6 = getModule();
         if (var6 == null) {
            this.dimasik$prepared = false;
         } else {
            EndCrystalModel var7 = ((EndCrystalRendererAccessor)(Object)this).dimasik$getModel();
            var6.restoreModelParts(var7, this.dimasik$cubeVisible, this.dimasik$baseVisible, this.dimasik$outerGlassPivotY);
            this.dimasik$prepared = false;
         }
      }
   }

   private static CustomCrystalModule getModule() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         CustomCrystalModule var0 = DimasikClient.getInstance().getManagers().getModules().getCustomCrystal();
         return var0 != null && var0.isEnabled() ? var0 : null;
      } else {
         return null;
      }
   }

   private static CrystalAuraModule getCrystalAura() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         CrystalAuraModule var0 = DimasikClient.getInstance().getManagers().getModules().getCrystalAura();
         return var0 != null && var0.isEnabled() ? var0 : null;
      } else {
         return null;
      }
   }
}
