package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.WingsLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.ChamsModule;
import sg.ec.CosmeticSettings;

@Mixin({WingsLayer.class})
public class WingsLayerMixin {
   @Inject(
      method = {"submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hideVanillaElytra(PoseStack var1, SubmitNodeCollector var2, int var3, HumanoidRenderState var4, float var5, float var6, CallbackInfo var7) {
      ChamsModule var8 = ChamsModule.method_42d__ChamsModule_gg2rer();
      if (var8 != null && var8.method_42d__boolean(var4)) {
         var7.cancel();
      } else if (var4 instanceof AvatarRenderState var9) {
         Minecraft var10 = Minecraft.getInstance();
         if (var10.level != null && var10.level.getEntity(var9.id) instanceof Player var11 && CosmeticSettings.shouldRenderWings(var11, var10)) {
            var7.cancel();
         }
      }
   }
}
