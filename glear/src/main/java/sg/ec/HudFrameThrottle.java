package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public final class HudFrameThrottle {
   private static final boolean ENABLED = false;
   private static final String PIPELINE_NAMESPACE = new String("dimasik");
   private static final String PIPELINE_PATH = new String("pipeline/hud_throttle_blit");
   private static TextureTarget cachedTarget;
   private static RenderPipeline blitPipeline;
   private static boolean сВ;
   private static boolean сЬ;
   private static boolean сУ;
   private static final String VERTEX_SHADER = new String("core/screenquad");
   private static final String SHADER_NAMESPACE = new String("dimasik");
   private static final String FRAGMENT_SHADER = new String("post/hand_copy");
   private static final String PIPELINE_SAMPLER = new String("InSampler");
   private static final String TARGET_LABEL = new String("dimasik hud throttle");
   private static final String INPUT_SAMPLER = new String("InSampler");
   private static final String PASS_NAME = new String("dimasik hud throttle");
   private static final Supplier<String> PASS_LABEL = () -> PASS_NAME;
   private static final RefreshRateLimiter frameLimiter = new RefreshRateLimiter();

   private static void blitCached(RenderTarget target) {
      RenderPass pass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(PASS_LABEL, target.getColorTextureView(), Optional.empty());
      pass.setPipeline(getBlitPipeline());
      RenderSystem.bindDefaultUniforms(pass);
      pass.bindTexture(INPUT_SAMPLER, cachedTarget.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
      pass.draw(3, 1, 0, 0);
      pass.close();
   }

   public static boolean shouldSkipRender() {
      return false;
   }

   private static TextureTarget resizeTarget(TextureTarget target, int width, int height) {
      if (target != null && target.width == width && target.height == height) {
         return target;
      } else {
         if (target != null) {
            target.destroyBuffers();
         }

         return new TextureTarget(TARGET_LABEL, width, height, true, GpuFormat.RGBA8_UNORM);
      }
   }

   private HudFrameThrottle() {
   }

   public static void afterRender() {
   }

   public static boolean isCapturing() {
      return false;
   }

   private static boolean hasOverlay(Minecraft client) {
      return client.gui == null || client.gui.overlay() != null;
   }

   private static RenderPipeline getBlitPipeline() {
      if (blitPipeline == null) {
         blitPipeline = RenderPipeline.builder(new Snippet[0])
            .withLocation(Identifier.fromNamespaceAndPath(PIPELINE_NAMESPACE, PIPELINE_PATH))
            .withVertexShader(VERTEX_SHADER)
            .withFragmentShader(Identifier.fromNamespaceAndPath(SHADER_NAMESPACE, FRAGMENT_SHADER))
            .withBindGroupLayout(BindGroupLayout.builder().withSampler(PIPELINE_SAMPLER).build())
            .withColorTargetState(new ColorTargetState(Optional.of(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA), GpuFormat.RGBA8_UNORM, 7))
            .withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
            .build();
      }

      return blitPipeline;
   }

   public static boolean shouldSkipExtraction() {
      return false;
   }

   public static RenderTarget getCaptureTarget() {
      return null;
   }
}
