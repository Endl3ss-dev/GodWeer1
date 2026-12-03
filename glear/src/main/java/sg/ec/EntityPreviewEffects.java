package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.gui.pip.GuiEntityRenderState;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class EntityPreviewEffects {
   private static final float а1Т = -1.0F;
   private static final float а1Ч = 0.001F;
   private static TextureTarget fadeTarget;
   private static final float а1в = 0.5F;
   private static final float а1ж = 0.5F;
   private static final float а1щ = 0.001F;
   private static final String а17 = new String("InSampler");
   private static final String а1l = new String("PreviewFade");
   private static final String а1о = new String("entity-esp1-gui-preview-fade");
   private static final String а1Ъ = new String("entityEsp1GuiPreviewFade");
   private static final String а1й = new String("entityEsp1GuiPreviewFadeUniforms");
   private static final String а1Я = new String("dimasik/entity_esp1_gui_preview_fade");
   private static final String а1Ц = new String("hands_fullscreen");
   private static final String а14 = new String("gui_preview_fade");
   private static final String а1я = new String("PreviewFade");
   private static final String а15 = new String("InSampler");
   private static final Map<EntityRenderState, EntityPreviewEffects.PreviewEntry> previews = new IdentityHashMap<>();
   private static final RenderPipeline fadePipeline = RenderPipelineBuilder.create()
      .withLocation(а1Я)
      .withVertexShader(ResourceIdentifiers.core(а1Ц))
      .withFragmentShader(ResourceIdentifiers.core(а14))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withUniform(а1я, UniformType.UNIFORM_BUFFER)
      .withSampler(а15)
      .build();

   private static GpuTextureView renderFadePass(GpuTextureView input, int width, int height, float alpha, float preserveColor) {
      ensureFadeTarget(width, height);
      GpuBuffer uniformBuffer = null;

      GpuTextureView var23;
      try {
         MemoryStack stack = MemoryStack.stackPush();

         try {
            ByteBuffer uniforms = Std140Builder.onStack(stack, 16).putVec4(alpha, preserveColor, 0.0F, 0.0F).get();
            uniformBuffer = RenderSystem.getDevice().createBuffer(() -> а1й, 128, uniforms);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            RenderPass pass = encoder.createRenderPass(() -> а1Ъ, fadeTarget.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

            try {
               pass.setPipeline(fadePipeline);
               pass.bindTexture(а17, input, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               pass.setUniform(а1l, uniformBuffer);
               pass.draw(3, 1, 0, 0);
            } catch (Throwable var20) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var19) {
                     var20.addSuppressed(var19);
                  }
               }

               throw var20;
            }

            if (pass != null) {
               pass.close();
            }

            var23 = fadeTarget.getColorTextureView();
         } catch (Throwable var21) {
            if (stack != null) {
               try {
                  stack.close();
               } catch (Throwable var18) {
                  var21.addSuppressed(var18);
               }
            }

            throw var21;
         }

         if (stack != null) {
            stack.close();
         }
      } finally {
         if (uniformBuffer != null) {
            uniformBuffer.close();
         }
      }

      return var23;
   }

   private static void ensureFadeTarget(int width, int height) {
      if (fadeTarget == null) {
         fadeTarget = new TextureTarget(а1о, width, height, false, GpuFormat.RGBA8_UNORM);
      } else if (fadeTarget.width != width || fadeTarget.height != height) {
         fadeTarget.resize(width, height);
      }
   }

   public static void register(EntityRenderState state, float alpha, EntityEspEffectsRenderer renderer, EntityEspCategorySettings settings) {
      previews.put(state, new EntityPreviewEffects.PreviewEntry(Math.clamp(alpha, 0.0F, 1.0F), renderer, settings));
   }

   public static float getAlpha(EntityRenderState state) {
      EntityPreviewEffects.PreviewEntry entry = previews.get(state);
      return entry == null ? -1.0F : entry.alpha();
   }

   public static GpuTextureView fade(GpuTexture texture, GpuTextureView input, float alpha) {
      return fade(texture, input, alpha, 0.0F);
   }

   private static GpuTextureView fade(GpuTexture texture, GpuTextureView input, float alpha, float preserveColor) {
      if (texture != null && input != null) {
         int width = texture.getWidth(0);
         int height = texture.getHeight(0);
         return width > 0 && height > 0 ? renderFadePass(input, width, height, alpha, preserveColor) : null;
      } else {
         return null;
      }
   }

   public static boolean isPlainPreview(EntityRenderState state) {
      EntityPreviewEffects.PreviewEntry entry = previews.get(state);
      return entry != null && entry.renderer() == null && entry.settings() == null;
   }

   public static void register(EntityRenderState state, float alpha) {
      previews.put(state, new EntityPreviewEffects.PreviewEntry(Math.clamp(alpha, 0.0F, 1.0F), null, null));
   }

   public static GpuTextureView fadePreservingColor(GpuTexture texture, GpuTextureView input, float alpha) {
      return fade(texture, input, alpha, 1.0F);
   }

   private EntityPreviewEffects() {
   }

   public static GpuTextureView apply(
      GuiEntityRenderState preview, GpuTexture texture, GpuTextureView input, GpuTextureView depth, Matrix4f projection, int guiScale
   ) {
      EntityPreviewEffects.PreviewEntry entry = previews.remove(preview.renderState());
      if (entry != null && texture != null && input != null) {
         int width = texture.getWidth(0);
         int height = texture.getHeight(0);
         if (width > 0 && height > 0) {
            GpuTextureView output = input;
            if (entry.renderer() != null && entry.settings() != null) {
               float scale = Math.max(0.001F, preview.scale() * (float)guiScale);
               Matrix4f modelView = new Matrix4f(RenderSystem.getModelViewStack())
                  .translate((float)width * 0.5F, (float)height * 0.5F, 0.0F)
                  .scale(scale, scale, -scale)
                  .translate(preview.translation())
                  .rotate(preview.rotation());
               Matrix4f inverseTransform = new Matrix4f(projection).mul(modelView).invert();
               GpuTextureView effectOutput = entry.renderer()
                  .renderPreview(input, width, height, entry.settings(), depth, inverseTransform, Math.max(0.001F, preview.renderState().boundingBoxHeight));
               if (effectOutput != null) {
                  output = effectOutput;
               }
            }

            return output;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void discard(EntityRenderState state) {
      previews.remove(state);
   }

   private static record PreviewEntry(float alpha, EntityEspEffectsRenderer renderer, EntityEspCategorySettings settings) {
   }
}
