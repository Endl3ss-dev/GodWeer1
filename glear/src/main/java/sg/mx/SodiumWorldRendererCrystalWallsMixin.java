package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.textures.GpuSampler;
import net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.CrystalWallRenderer;
import sg.ec.MixinModConditions;

@MixinModConditions({"sodium"})
@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.client.render.SodiumWorldRenderer"},
   remap = false
)
public class SodiumWorldRendererCrystalWallsMixin {
   @Unique
   private boolean dimasik$opaqueLayer;

   @Inject(
      method = {"drawChunkLayer"},
      at = {@At("HEAD")}
   )
   private void dimasik$selectLayer(
      ChunkSectionLayerGroup layerGroup, @Coerce Object matrices, double cameraX, double cameraY, double cameraZ, GpuSampler sampler, CallbackInfo callback
   ) {
      this.dimasik$opaqueLayer = layerGroup == ChunkSectionLayerGroup.OPAQUE;
   }

   @WrapOperation(
      method = {"renderLayer"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/ChunkRenderer;render(Lnet/caffeinemc/mods/sodium/client/render/chunk/ChunkRenderMatrices;Lnet/caffeinemc/mods/sodium/client/render/chunk/lists/ChunkRenderListIterable;Lnet/caffeinemc/mods/sodium/client/render/chunk/terrain/TerrainRenderPass;Lnet/caffeinemc/mods/sodium/client/render/viewport/CameraTransform;Lnet/caffeinemc/mods/sodium/client/util/FogParameters;ZLcom/mojang/blaze3d/textures/GpuSampler;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/buffers/GpuBuffer;)V"
      )}
   )
   private void dimasik$rememberWalls(
      @Coerce Object chunkRenderer,
      @Coerce Object matrices,
      @Coerce Object renderLists,
      @Coerce Object terrainPass,
      @Coerce Object cameraTransform,
      @Coerce Object fogParameters,
      boolean translucent,
      GpuSampler sampler,
      GpuBufferSlice uniformSlice,
      GpuBuffer uniformBuffer,
      Operation<Void> original
   ) {
      original.call(
         new Object[]{chunkRenderer, matrices, renderLists, terrainPass, cameraTransform, fogParameters, translucent, sampler, uniformSlice, uniformBuffer}
      );
      if (this.dimasik$opaqueLayer) {
         CrystalWallRenderer.я(
            () -> original.call(
                  new Object[]{
                     chunkRenderer, matrices, renderLists, terrainPass, cameraTransform, fogParameters, translucent, sampler, uniformSlice, uniformBuffer
                  }
               )
         );
      }
   }
}
