package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.ShaderType;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.CrystalWallRenderer;
import sg.ec.ShaderDepthCompatibility;
import sg.ec.SodiumChunkOffsets;

@Mixin(
   targets = {"net.minecraft.client.renderer.ShaderManager$CompilationCache"}
)
public class ShaderCompilationCompatibilityMixin {
   @Inject(
      method = {"getShaderSource"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void prepareDepthConvention(ResourceLocation shaderId, ShaderType shaderType, CallbackInfoReturnable<String> result) {
      result.setReturnValue(
         CrystalWallRenderer.У(
            shaderId,
            shaderType,
            SodiumChunkOffsets.injectOffsetsShader(shaderId, shaderType, ShaderDepthCompatibility.injectDepthMacro(shaderId, (String)result.getReturnValue()))
         )
      );
   }
}
