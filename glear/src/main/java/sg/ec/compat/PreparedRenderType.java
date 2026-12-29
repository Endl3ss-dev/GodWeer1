package sg.ec.compat;

import com.mojang.blaze3d.pipeline.RenderTarget;
import java.util.Optional;
import net.minecraft.resources.ResourceLocation;

/**
 * Порт 1.21.4: замена отсутствующего в 1.21.4 net.minecraft.client.renderer.rendertype.PreparedRenderType.
 * drawFromBuffer рисует через compat RenderPass в main-таргет или в output-override'ы RenderSystem.
 */
public final class PreparedRenderType {
   private final RenderType renderType;

   PreparedRenderType(RenderType renderType) {
      this.renderType = renderType;
   }

   public RenderType renderType() {
      return this.renderType;
   }

   public RenderPipeline pipeline() {
      return this.renderType.pipeline();
   }

   public void drawFromBuffer(StagedVertexBuffer.ExecuteInfo info) {
      if (info == null || info.vertexBuffer() == null || info.indexCount() <= 0) {
         return;
      }
      GpuTextureView colorView = RenderSystem.outputColorTextureOverride;
      GpuTextureView depthView = RenderSystem.outputDepthTextureOverride;
      if (colorView == null) {
         RenderTarget mainTarget = StagedVertexBuffer.mainTarget();
         colorView = GpuTextureView.ofRenderTargetColor(mainTarget);
         if (depthView == null && mainTarget.getDepthTextureId() != 0) {
            depthView = GpuTextureView.ofRenderTargetDepth(mainTarget);
         }
      }
      CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
      try (RenderPass pass = encoder.createRenderPass(() -> "dimasik-compat-rendertype", colorView, Optional.ofNullable(depthView))) {
         pass.setPipeline(this.renderType.pipeline());
         RenderSystem.bindDefaultUniforms(pass);
         bindSetupTextures(pass);
         pass.setVertexBuffer(0, info.vertexBuffer().slice());
         pass.setIndexBuffer(info.indexBuffer(), info.indexType());
         pass.drawIndexed(info.indexCount(), 1, info.firstIndex(), info.baseVertex(), 0);
      }
   }

   private void bindSetupTextures(RenderPass pass) {
      SamplerCache samplers = RenderSystem.getSamplerCache();
      java.util.Set<String> bound = new java.util.HashSet<>();
      for (RenderSetup.TextureBinding binding : this.renderType.setup().textures().values()) {
         ResourceLocation location = binding.location();
         if (location == null) {
            continue;
         }
         pass.bindTexture(binding.name(), CompatTextures.viewFromLocation(location), samplers.getClampToEdge(FilterMode.LINEAR));
         bound.add(binding.name());
      }
      java.util.List<String> samplerNames = this.renderType.pipeline().samplerNames();
      if (samplerNames.contains("Sampler1") && !bound.contains("Sampler1")) {
         pass.bindTexture("Sampler1", CompatTextures.black(), samplers.getClampToEdge(FilterMode.NEAREST));
      }
      if (samplerNames.contains("Sampler2") && !bound.contains("Sampler2")) {
         pass.bindTexture("Sampler2", CompatTextures.lightmap(), samplers.getClampToEdge(FilterMode.LINEAR));
      }
      if (samplerNames.contains("Sampler0") && !bound.contains("Sampler0")) {
         pass.bindTexture("Sampler0", CompatTextures.white(), samplers.getClampToEdge(FilterMode.LINEAR));
      }
   }
}
