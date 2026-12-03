package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.GpuDevice;
import net.minecraft.client.renderer.ShaderManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.BatchedItemAtlas;
import sg.ec.ComponentTransformCache;
import sg.ec.EntityEspOutlineTypes;
import sg.ec.MaskPreviewRenderer;

@Mixin({ShaderManager.class})
public abstract class ShaderManagerMixin {
   private static final String ЩВХ = new String("Vulkan");

   @WrapOperation(
      method = {"apply(Lnet/minecraft/client/renderer/ShaderManager$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/GpuDevice;clearPipelineCache()V"
      )}
   )
   private void dimasik$submitBeforeShaderReload(GpuDevice device, Operation<Void> original) {
      if (ЩВХ.equals(device.getDeviceInfo().backendName())) {
         device.createCommandEncoder().submit();
      }

      original.call(new Object[]{device});
      BatchedItemAtlas.invalidateAll();
      MaskPreviewRenderer.clearCache();
      EntityEspOutlineTypes.clearCaches();
      ComponentTransformCache.invalidateAll();
   }
}
