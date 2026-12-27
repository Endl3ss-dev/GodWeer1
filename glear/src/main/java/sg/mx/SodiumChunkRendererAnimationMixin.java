package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.CrystalWallRenderer;
import sg.ec.MixinModConditions;
import sg.ec.SodiumChunkOffsets;

@MixinModConditions({"sodium"})
@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.client.render.chunk.DefaultChunkRenderer"},
   remap = false
)
public class SodiumChunkRendererAnimationMixin implements SodiumChunkOffsets.RendererAccess {
   @Unique
   private SodiumChunkOffsets dimasik$chunkAnimation;

   @ModifyArg(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"
      )},
      index = 0
   )
   private RenderPipeline dimasik$crystalWallPipeline(RenderPipeline pipeline) {
      return CrystalWallRenderer.method_437__RenderPipeline_1e5847u(pipeline);
   }

   @Inject(
      method = {"render"},
      at = {@At("HEAD")}
   )
   private void dimasik$prepareChunkOffsets(CallbackInfo callback) {
      if (this.dimasik$chunkAnimation == null) {
         this.dimasik$chunkAnimation = new SodiumChunkOffsets();
      }

      this.dimasik$chunkAnimation.beginFrame();
   }

   @WrapOperation(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/lists/ChunkRenderList;getRegion()Lnet/caffeinemc/mods/sodium/client/render/chunk/region/RenderRegion;",
         ordinal = 0
      )}
   )
   @Coerce
   private Object dimasik$prepareRegionOffsets(@Coerce Object renderList, Operation<Object> original) {
      Object region = original.call(new Object[]{renderList});
      this.dimasik$chunkAnimation.getRegionOffsets((SodiumChunkOffsets.RegionAccess)region);
      return region;
   }

   @WrapOperation(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/gpu/device/context/DrawContext;updateData(Lnet/caffeinemc/mods/sodium/client/render/chunk/region/RenderRegion;Lnet/caffeinemc/mods/sodium/client/render/viewport/CameraTransform;)V"
      )}
   )
   private void dimasik$bindChunkOffsets(
      @Coerce Object drawContext, @Coerce Object region, @Coerce Object cameraTransform, Operation<Void> original, @Local RenderPass renderPass
   ) {
      renderPass.setUniform(SodiumChunkOffsets.getUniformName(), this.dimasik$chunkAnimation.getRegionOffsets((SodiumChunkOffsets.RegionAccess)region));
      CrystalWallRenderer.т(renderPass);
      original.call(new Object[]{drawContext, region, cameraTransform});
   }

   @Inject(
      method = {"rotate"},
      at = {@At("HEAD")}
   )
   private void dimasik$nextAnimationFrame(CallbackInfo callback) {
      if (this.dimasik$chunkAnimation != null) {
         this.dimasik$chunkAnimation.endFrame();
      }
   }

   @Override
   public void dimasik$closeChunkAnimation() {
      if (this.dimasik$chunkAnimation != null) {
         this.dimasik$chunkAnimation.close();
         this.dimasik$chunkAnimation = null;
      }
   }
}
