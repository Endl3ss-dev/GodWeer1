package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vulkan.VulkanCommandEncoder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({VulkanCommandEncoder.class})
public abstract class VulkanCommandEncoderMixin {
   @WrapOperation(
      method = {"submit()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vulkan/VulkanCommandEncoder;awaitSubmitCompletion(JJ)Z"
      )}
   )
   private boolean dimasik$awaitSubmission(VulkanCommandEncoder var1, long var2, long var4, Operation<Boolean> var6) {
      for (int var7 = 0; var7 < 3; var7++) {
         if ((Boolean)var6.call(new Object[]{var1, var2, var4})) {
            return true;
         }
      }

      return false;
   }
}
