package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vulkan.VulkanGpuSurface;
import java.nio.IntBuffer;
import org.lwjgl.vulkan.VkDevice;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({VulkanGpuSurface.class})
public abstract class VulkanGpuSurfaceMixin {
   @WrapOperation(
      method = {"acquireNextTexture()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/vulkan/KHRSwapchain;vkAcquireNextImageKHR(Lorg/lwjgl/vulkan/VkDevice;JJJJLjava/nio/IntBuffer;)I"
      )}
   )
   private int dimasik$acquireImage(VkDevice var1, long var2, long var4, long var6, long var8, IntBuffer var10, Operation<Integer> var11) {
      int var12 = (Integer)var11.call(new Object[]{var1, var2, var4, var6, var8, var10});

      for (int var13 = 0; var13 < 2 && var12 == 2; var13++) {
         var12 = (Integer)var11.call(new Object[]{var1, var2, var4, var6, var8, var10});
      }

      return var12;
   }
}
