package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BindGroupLayout.Builder;
import com.mojang.blaze3d.shaders.UniformType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.MixinModConditions;
import sg.ec.SodiumChunkOffsets;

@MixinModConditions({"sodium"})
@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.client.render.chunk.ShaderChunkRenderer"},
   remap = false
)
public class SodiumShaderChunkLayoutMixin {
   private static final String ЩС5 = new String("DimasikCrystalWalls");

   @WrapOperation(
      method = {"<clinit>"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/pipeline/BindGroupLayout$Builder;build()Lcom/mojang/blaze3d/pipeline/BindGroupLayout;"
      )}
   )
   private static BindGroupLayout dimasik$chunkAnimationLayout(Builder builder, Operation<BindGroupLayout> original) {
      builder.withUniform(SodiumChunkOffsets.getUniformName(), UniformType.UNIFORM_BUFFER);
      builder.withUniform(ЩС5, UniformType.UNIFORM_BUFFER);
      return (BindGroupLayout)original.call(new Object[]{builder});
   }

   @Inject(
      method = {"delete"},
      at = {@At("HEAD")}
   )
   private void dimasik$releaseAnimationBuffers(CallbackInfo callback) {
      if ((Object)this instanceof SodiumChunkOffsets.RendererAccess renderer) {
         renderer.dimasik$closeChunkAnimation();
      }
   }
}
