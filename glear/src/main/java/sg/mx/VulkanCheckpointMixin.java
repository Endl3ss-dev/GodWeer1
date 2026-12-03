package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"com.mojang.blaze3d.vulkan.checkpoints.AbstractCheckpointStorage"}
)
public class VulkanCheckpointMixin {
   @Inject(
      method = {"recordCheckpoint(Lorg/lwjgl/vulkan/VkCommandBuffer;Lcom/mojang/blaze3d/vulkan/checkpoints/CheckpointExtension$CheckpointType;Ljava/util/function/Supplier;)V"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void skipDiagnosticCheckpoint(CallbackInfo callback) {
      callback.cancel();
   }
}
