package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBufferSlice;
import sg.ec.compat.Std140Builder;
import sg.ec.compat.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import sg.ec.compat.CompareOp;
import sg.ec.compat.UniformType;
import sg.ec.compat.CommandEncoder;
import sg.ec.compat.RenderPass;
import sg.ec.compat.RenderSystem;
import sg.ec.compat.FilterMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class GuiRevealRenderer implements MinecraftAccess {
   private final RenderPipeline pipeline;
   private TextureTarget backgroundTarget;
   private TextureTarget interfaceTarget;
   private long startNanos;
   private boolean backgroundCaptured;
   private float originU;
   private float originV;
   private static final String PIPELINE_LOCATION = new String("dimasik/gui_reveal");
   private static final String VERTEX_SHADER = new String("gui_reveal");
   private static final String FRAGMENT_SHADER = new String("gui_reveal");
   private static final String UNIFORM_DECLARATION = new String("GuiReveal");
   private static final String UI_SAMPLER_DECLARATION = new String("UiSampler");
   private static final String BASE_SAMPLER_DECLARATION = new String("BaseSampler");
   private static final long DURATION_NANOS = 680000000L;
   private static final String BACKGROUND_TARGET_NAME = new String("gui-reveal-background");
   private static final String INTERFACE_TARGET_NAME = new String("gui-reveal-interface");
   private static final float DURATION_NANOS_FLOAT = 6.8E8F;
   private static final float RED_SCALE = 255.0F;
   private static final float GREEN_SCALE = 255.0F;
   private static final float BLUE_SCALE = 255.0F;
   private static final String UI_SAMPLER_BINDING = new String("UiSampler");
   private static final String BASE_SAMPLER_BINDING = new String("BaseSampler");
   private static final String UNIFORM_BINDING = new String("GuiReveal");
   private static final String PASS_NAME = new String("gui reveal");

   public void start(float mouseX, float mouseY) {
      this.originU = Math.clamp(mouseX / (float)Math.max(1, MC.getWindow().getScreenWidth()), 0.0F, 1.0F);
      this.originV = Math.clamp(1.0F - mouseY / (float)Math.max(1, MC.getWindow().getScreenHeight()), 0.0F, 1.0F);
      this.startNanos = System.nanoTime();
      this.backgroundCaptured = false;
   }

   public void render(float x, float y, float width, float height, int accentColor) {
      if (this.backgroundCaptured && this.isActive()) {
         this.backgroundCaptured = false;
         float progress = Math.clamp((float)(System.nanoTime() - this.startNanos) / 6.8E8F, 0.0F, 1.0F);
         RenderTarget mainTarget = MC.gameRenderer.mainRenderTarget();
         float screenWidth = (float)Math.max(1, MC.getWindow().getScreenWidth());
         float screenHeight = (float)Math.max(1, MC.getWindow().getScreenHeight());
         float minU = x / screenWidth;
         float minV = 1.0F - (y + height) / screenHeight;
         float maxU = (x + width) / screenWidth;
         float maxV = 1.0F - y / screenHeight;
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         encoder.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(mainTarget), sg.ec.compat.RenderSystem.getColorTexture(this.interfaceTarget), 0, 0, 0, 0, 0, mainTarget.width, mainTarget.height);
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer uniformData = Std140Builder.onStack(stack, 64)
               .putVec4(Math.clamp(this.originU, minU, maxU), Math.clamp(this.originV, minV, maxV), progress, 0.0F)
               .putVec4((float)mainTarget.width, (float)mainTarget.height, 0.0F, 0.0F)
               .putVec4(minU, minV, maxU, maxV)
               .putVec4(
                  (float)ColorUtils.red(accentColor) / 255.0F,
                  (float)ColorUtils.green(accentColor) / 255.0F,
                  (float)ColorUtils.blue(accentColor) / 255.0F,
                  1.0F
               )
               .get();
            GpuBufferSlice uniformSlice = GpuStaging.uploadUniforms(uniformData);
            RenderPass pass = encoder.createRenderPass(() -> PASS_NAME, sg.ec.compat.RenderSystem.getColorTextureView(mainTarget), Optional.empty());

            try {
               RenderSystem.bindDefaultUniforms(pass);
               pass.setPipeline(this.pipeline);
               pass.bindTexture(
                  UI_SAMPLER_BINDING, sg.ec.compat.RenderSystem.getColorTextureView(this.interfaceTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
               );
               pass.bindTexture(
                  BASE_SAMPLER_BINDING, sg.ec.compat.RenderSystem.getColorTextureView(this.backgroundTarget), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
               );
               pass.setUniform(UNIFORM_BINDING, uniformSlice);
               pass.draw(3, 1, 0, 0);
            } catch (Throwable var23) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var22) {
                     var23.addSuppressed(var22);
                  }
               }

               throw var23;
            }

            if (pass != null) {
               pass.close();
            }
         } catch (Throwable var24) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var21) {
                  var24.addSuppressed(var21);
               }
            }

            throw var24;
         }

         if (stack != null) {
            stack.close();
         }
      }
   }

   public void captureBackground() {
      this.backgroundCaptured = false;
      if (this.isActive()) {
         RenderTarget mainTarget = MC.gameRenderer.mainRenderTarget();
         if (this.backgroundTarget == null) {
            this.backgroundTarget = new TextureTarget(BACKGROUND_TARGET_NAME, mainTarget.width, mainTarget.height, false, GpuFormat.RGBA8_UNORM);
         } else if (this.backgroundTarget.width != mainTarget.width || this.backgroundTarget.height != mainTarget.height) {
            this.backgroundTarget.resize(mainTarget.width, mainTarget.height);
         }

         if (this.interfaceTarget == null) {
            this.interfaceTarget = new TextureTarget(INTERFACE_TARGET_NAME, mainTarget.width, mainTarget.height, false, GpuFormat.RGBA8_UNORM);
         } else if (this.interfaceTarget.width != mainTarget.width || this.interfaceTarget.height != mainTarget.height) {
            this.interfaceTarget.resize(mainTarget.width, mainTarget.height);
         }

         RenderSystem.getDevice()
            .createCommandEncoder()
            .copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(mainTarget), sg.ec.compat.RenderSystem.getColorTexture(this.backgroundTarget), 0, 0, 0, 0, 0, mainTarget.width, mainTarget.height);
         this.backgroundCaptured = true;
      }
   }

   public boolean isActive() {
      return this.startNanos != 0L && System.nanoTime() - this.startNanos < 680000000L;
   }

   public void release() {
      this.startNanos = 0L;
      this.backgroundCaptured = false;
      if (this.backgroundTarget != null) {
         this.backgroundTarget.destroyBuffers();
      }

      if (this.interfaceTarget != null) {
         this.interfaceTarget.destroyBuffers();
      }

      this.backgroundTarget = null;
      this.interfaceTarget = null;
   }

   public GuiRevealRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(UNIFORM_DECLARATION, UniformType.UNIFORM_BUFFER)
         .withSampler(UI_SAMPLER_DECLARATION)
         .withSampler(BASE_SAMPLER_DECLARATION)
         .build();
   }
}
