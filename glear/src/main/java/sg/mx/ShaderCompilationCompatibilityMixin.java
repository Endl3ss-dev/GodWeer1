package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.shaders.ShaderType;
import net.minecraft.resources.Identifier;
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
   private void prepareDepthConvention(Identifier shaderId, ShaderType shaderType, CallbackInfoReturnable<String> result) {
      result.setReturnValue(
         CrystalWallRenderer.У(
            shaderId,
            shaderType,
            SodiumChunkOffsets.injectOffsetsShader(shaderId, shaderType, ShaderDepthCompatibility.injectDepthMacro(shaderId, (String)result.getReturnValue()))
         )
      );
   }
}
