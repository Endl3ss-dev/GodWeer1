package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import sg.ec.compat.GpuFormat;
import sg.ec.compat.PrimitiveTopology;
import sg.ec.compat.GpuBuffer;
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
import java.util.Arrays;
import java.util.Optional;
import org.lwjgl.system.MemoryStack;

public final class ThemeWaveRenderer implements MinecraftAccess {
   private static final String PIPELINE_LOCATION = new String("dimasik/theme_wave");
   private static final String VERTEX_SHADER = new String("theme_wave");
   private static final int MAX_REGIONS = 192;
   private static final String FRAGMENT_SHADER = new String("theme_wave");
   private static final float Дн = 0.0F;
   private final RenderPipeline pipeline;
   private TextureTarget frameCopy;
   private TextureTarget backgroundCopy;
   private int[] previousColors;
   private int[] nextColors;
   private float originX;
   private float originY;
   private long startNanos;
   private boolean captured;
   private boolean collecting;
   private int suspensionDepth;
   private final float[] regions;
   private int regionCount;
   private static final String UNIFORM_NAME = new String("ThemeWave");
   private static final String FRAME_SAMPLER = new String("Sampler0");
   private static final String BASE_SAMPLER = new String("BaseSampler");
   private static final String DRAW_FRAME_SAMPLER = new String("Sampler0");
   private static final String DRAW_BASE_SAMPLER = new String("BaseSampler");
   private static final String DRAW_UNIFORM_NAME = new String("ThemeWave");
   private static final float NANOS_PER_SECOND = 1.0E9F;
   private static final float DURATION_SECONDS = 1.72F;
   private static final float WAVE_WIDTH = 0.095F;
   private static final String FRAME_TARGET_NAME = new String("theme-wave-copy");
   private static final String BACKGROUND_TARGET_NAME = new String("theme-wave-background");
   private static final String RENDER_PASS_NAME = new String("theme wave");
   private static final String UNIFORM_BUFFER_NAME = new String("theme wave uniforms");
   public static final ThemeWaveRenderer INSTANCE = new ThemeWaveRenderer();
   private static final float RED_DIVISOR = 255.0F;
   private static final float GREEN_DIVISOR = 255.0F;
   private static final float BLUE_DIVISOR = 255.0F;
   private static final float ALPHA_DIVISOR = 255.0F;
   private static final int ROLE_COUNT = ThemeColorRole.values().length;
   private static final int UNIFORM_BUFFER_SIZE = (2 + ROLE_COUNT * 2 + 192) * 16;

   private static void writeColor(Std140Builder uniforms, int argb) {
      uniforms.putVec4(
         (float)(argb >> 16 & 0xFF) / 255.0F, (float)(argb >> 8 & 0xFF) / 255.0F, (float)(argb & 0xFF) / 255.0F, (float)(argb >>> 24 & 0xFF) / 255.0F
      );
   }

   public void renderFrame() {
      this.collecting = false;
      if (this.startNanos != 0L && this.previousColors != null && this.nextColors != null && this.captured) {
         float progress = (float)(System.nanoTime() - this.startNanos) / 1.0E9F / 1.72F;
         if (progress >= 1.0F) {
            this.startNanos = 0L;
            this.previousColors = null;
            this.nextColors = null;
            this.captured = false;
         } else {
            RenderTarget target = MC.gameRenderer.mainRenderTarget();
            this.ensureTargets(target.width, target.height);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(target), sg.ec.compat.RenderSystem.getColorTexture(this.frameCopy), 0, 0, 0, 0, 0, target.width, target.height);
            MemoryStack stack = MemoryStack.stackPush();

            try {
               Std140Builder uniforms = Std140Builder.onStack(stack, UNIFORM_BUFFER_SIZE)
                  .putVec4(this.originX, this.originY, progress, 1.0F)
                  .putVec4((float)target.width, (float)target.height, 0.095F, (float)this.regionCount);

               for (int previousColor : this.previousColors) {
                  writeColor(uniforms, previousColor);
               }

               for (int nextColor : this.nextColors) {
                  writeColor(uniforms, nextColor);
               }

               for (int index = 0; index < 192; index++) {
                  if (index < this.regionCount) {
                     int offset = index * 4;
                     uniforms.putVec4(
                        this.regions[offset] / (float)target.width,
                        1.0F - this.regions[offset + 3] / (float)target.height,
                        this.regions[offset + 2] / (float)target.width,
                        1.0F - this.regions[offset + 1] / (float)target.height
                     );
                  } else {
                     uniforms.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                  }
               }

               ByteBuffer data = uniforms.get();
               GpuBuffer buffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_NAME, 128, data);

               try {
                  RenderPass pass = encoder.createRenderPass(() -> RENDER_PASS_NAME, sg.ec.compat.RenderSystem.getColorTextureView(target), Optional.empty());

                  try {
                     RenderSystem.bindDefaultUniforms(pass);
                     pass.setPipeline(this.pipeline);
                     pass.bindTexture(
                        DRAW_FRAME_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.frameCopy), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                     );
                     pass.bindTexture(
                        DRAW_BASE_SAMPLER, sg.ec.compat.RenderSystem.getColorTextureView(this.backgroundCopy), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                     );
                     pass.setUniform(DRAW_UNIFORM_NAME, buffer);
                     pass.draw(3, 1, 0, 0);
                  } catch (Throwable var14) {
                     if (pass != null) {
                        try {
                           pass.close();
                        } catch (Throwable var13) {
                           var14.addSuppressed(var13);
                        }
                     }

                     throw var14;
                  }

                  if (pass != null) {
                     pass.close();
                  }
               } catch (Throwable var15) {
                  if (buffer != null) {
                     try {
                        buffer.close();
                     } catch (Throwable var12) {
                        var15.addSuppressed(var12);
                     }
                  }

                  throw var15;
               }

               if (buffer != null) {
                  buffer.close();
               }
            } catch (Throwable var16) {
               if (stack != null) {
                  try {
                     stack.close();
                  } catch (Throwable var11) {
                     var16.addSuppressed(var11);
                  }
               }

               throw var16;
            }

            if (stack != null) {
               stack.close();
            }

            this.captured = false;
         }
      }
   }

   private static int[] normalizePalette(int[] colors) {
      int[] normalized = new int[ROLE_COUNT];

      for (int index = 0; index < normalized.length; index++) {
         normalized[index] = index < colors.length ? colors[index] : -1;
      }

      return normalized;
   }

   public boolean isActive() {
      return this.startNanos != 0L;
   }

   private void ensureTargets(int width, int height) {
      if (this.frameCopy == null) {
         this.frameCopy = new TextureTarget(FRAME_TARGET_NAME, width, height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.frameCopy.width != width || this.frameCopy.height != height) {
         this.frameCopy.resize(width, height);
      }

      if (this.backgroundCopy == null) {
         this.backgroundCopy = new TextureTarget(BACKGROUND_TARGET_NAME, width, height, false, GpuFormat.RGBA8_UNORM);
      } else if (this.backgroundCopy.width != width || this.backgroundCopy.height != height) {
         this.backgroundCopy.resize(width, height);
      }
   }

   public void start(float x, float y, int[] previousColors, int[] nextColors) {
      if (previousColors != null && nextColors != null && !Arrays.equals(previousColors, nextColors)) {
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         float width = Math.max(1.0F, (float)target.width);
         float height = Math.max(1.0F, (float)target.height);
         this.originX = Math.clamp(x / width, 0.0F, 1.0F);
         this.originY = Math.clamp(1.0F - y / height, 0.0F, 1.0F);
         this.previousColors = normalizePalette(previousColors);
         this.nextColors = normalizePalette(nextColors);
         this.startNanos = System.nanoTime();
         this.captured = false;
         this.regionCount = 0;
      }
   }

   public void resumeRegionCollection() {
      if (this.suspensionDepth > 0) {
         this.suspensionDepth--;
      }
   }

   private ThemeWaveRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(PIPELINE_LOCATION)
         .withVertexShader(ResourceIdentifiers.core(VERTEX_SHADER))
         .withFragmentShader(ResourceIdentifiers.core(FRAGMENT_SHADER))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(UNIFORM_NAME, UniformType.UNIFORM_BUFFER)
         .withSampler(FRAME_SAMPLER)
         .withSampler(BASE_SAMPLER)
         .build();
      this.regions = new float[768];
   }

   public void beginFrame() {
      if (this.startNanos != 0L) {
         this.regionCount = 0;
         this.collecting = true;
         RenderTarget target = MC.gameRenderer.mainRenderTarget();
         this.ensureTargets(target.width, target.height);
         CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
         encoder.copyTextureToTexture(sg.ec.compat.RenderSystem.getColorTexture(target), sg.ec.compat.RenderSystem.getColorTexture(this.backgroundCopy), 0, 0, 0, 0, 0, target.width, target.height);
         this.captured = true;
         this.addRegion(0.0F, 0.0F, (float)target.width, (float)target.height);
      }
   }

   public void addRegion(float x, float y, float width, float height) {
      if (this.collecting && this.suspensionDepth <= 0 && this.startNanos != 0L && !(width <= 0.0F) && !(height <= 0.0F)) {
         float left = x;
         float top = y;
         float right = x + width;
         float bottom = y + height;
         if (GuiRenderContext.isScissorEnabled()) {
            left = Math.max(x, GuiRenderContext.getScissor().x);
            top = Math.max(y, GuiRenderContext.getScissor().y);
            right = Math.min(right, GuiRenderContext.getScissor().x + GuiRenderContext.getScissor().z);
            bottom = Math.min(bottom, GuiRenderContext.getScissor().y + GuiRenderContext.getScissor().w);
         }

         if (!(right <= left) && !(bottom <= top)) {
            for (int index = 0; index < this.regionCount; index++) {
               int offset = index * 4;
               float regionLeft = this.regions[offset];
               float regionTop = this.regions[offset + 1];
               float regionRight = this.regions[offset + 2];
               float regionBottom = this.regions[offset + 3];
               if (right >= regionLeft && left <= regionRight && bottom >= regionTop && top <= regionBottom) {
                  this.regions[offset] = Math.min(left, regionLeft);
                  this.regions[offset + 1] = Math.min(top, regionTop);
                  this.regions[offset + 2] = Math.max(right, regionRight);
                  this.regions[offset + 3] = Math.max(bottom, regionBottom);
                  return;
               }
            }

            if (this.regionCount < 192) {
               int nextOffset = this.regionCount++ * 4;
               this.regions[nextOffset] = left;
               this.regions[nextOffset + 1] = top;
               this.regions[nextOffset + 2] = right;
               this.regions[nextOffset + 3] = bottom;
            }
         }
      }
   }

   public void suspendRegionCollection() {
      this.suspensionDepth++;
   }
}
