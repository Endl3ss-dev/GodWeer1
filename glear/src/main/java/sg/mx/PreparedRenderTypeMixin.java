package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.IndexType;
import sg.ec.compat.GpuBuffer;
import sg.ec.compat.PreparedRenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.EntityEspOutlineTypes;

@Mixin({PreparedRenderType.class})
public class PreparedRenderTypeMixin {
   @Inject(
      method = {"drawFromBuffer(Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/IndexType;III)V"},
      at = {@At("RETURN")}
   )
   private void captureEntityEspSurface(GpuBuffer var1, GpuBuffer var2, IndexType var3, int var4, int var5, int var6, CallbackInfo var7) {
      EntityEspOutlineTypes.captureSurfaces((PreparedRenderType)(Object)this, var1, var2, var3, var4, var5, var6);
   }
}
