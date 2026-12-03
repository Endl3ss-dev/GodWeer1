package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuSampler;
import net.minecraft.client.renderer.chunk.ChunkSectionLayerGroup;
import net.minecraft.client.renderer.chunk.ChunkSectionsToRender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import sg.ec.CrystalWallRenderer;

@Mixin({ChunkSectionsToRender.class})
public class ChunkSectionsToRenderMixin {
   @WrapMethod(
      method = {"renderGroup"}
   )
   private void dimasik$captureWalls(ChunkSectionLayerGroup var1, GpuSampler var2, Operation<Void> var3) {
      var3.call(new Object[]{var1, var2});
      if (var1 == ChunkSectionLayerGroup.OPAQUE) {
         CrystalWallRenderer.я(() -> var3.call(new Object[]{var1, var2}));
      }
   }

   @WrapOperation(
      method = {"renderGroup"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"
      )}
   )
   private void dimasik$wallPipeline(RenderPass var1, RenderPipeline var2, Operation<Void> var3) {
      var3.call(new Object[]{var1, CrystalWallRenderer.method_437__RenderPipeline_1e5847u(var2)});
      CrystalWallRenderer.т(var1);
   }
}
