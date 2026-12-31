package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public class StandaloneItemRenderer implements GuiRenderSupport, MinecraftAccess {
   private final SubmitNodeStorage submitNodes = new SubmitNodeStorage();
   private static final int CACHE_CAPACITY = 256;
   private static final int ф必 = 0;
   private final RenderPipeline pipeline;
   private final CommandEncoder encoder;
   private final OrthographicProjectionBuffer projection;
   private final Map<StandaloneItemRenderer.CacheKey, StandaloneItemRenderer.CachedItem> cache;
   private int frame;
   private static final String а0б = new String("dimasik/item_stack");
   private static final String а0С = new String("texture");
   private static final String а0д = new String("texture");
   private static final String а0И = new String("Forms");
   private static final String а09 = new String("Colors");
   private static final String а0к = new String("Scissors");
   private static final String а03 = new String("Sampler0");
   private static final String а0衣 = new String("dimasik item projection");
   private static final float а0Х = -1000.0F;
   private static final float а01 = 1000.0F;
   private static final float а0н = 0.004F;
   private static final float а0_ = 0.004F;
   private static final float а00 = 10.0F;
   private static final float а0у = 10.0F;
   private static final float а0I = 10.0F;
   private static final float а0ы = 0.004F;
   private static final float а0ш = 1.0E-4F;
   private static final float а0ц = 16.0F;
   private static final float ауЕ = 1.0E-4F;
   private static final float ауЗ = 16.0F;
   private static final float ауН = 8.0F;
   private static final float ауЩ = 8.0F;
   private static final float ауа = 8.0F;
   private static final float аус = 8.0F;
   private static final float аух = 0.5F;
   private static final float ау必 = 0.5F;
   private static final float ауП = -8.0F;
   private static final float ауф = -8.0F;
   private static final double аул = 16.0;
   private static final double ауД = 16.0;
   private static final double ауШ = 16.0;
   private static final double ауР = 16.0;
   private static final double ауз = 16.0;
   private static final double аур = 16.0;
   private static final double ауГ = 16.0;
   private static final double аут = 16.0;
   private static final float ауА = 8.0F;
   private static final float ауг = 8.0F;
   private static final float ауЖ = 16.0F;
   private static final float ауЭ = 10.0F;
   private static final float ауЙ = 10.0F;
   private static final float ауФ = 10.0F;
   private static final int ауЮ = 15728880;
   private static final float ауъ = -1.0F;
   private static final float ауЛ = 0.001F;
   private static final String ауO = new String("Sampler0");
   private static final float ауТ = 255.0F;
   private static final String ауЧ = new String("Forms");
   private static final String аув = new String("Colors");
   private static final String ауж = new String("Scissors");
   private static final int аущ = Integer.MAX_VALUE;
   private static final String ау7 = new String("itemStackPass");
   private static final String ауl = new String("dimasik item depth");
   private static final String ауо = new String("dimasik item");

   private void drawCached(StandaloneItemRenderer.CachedItem cached, float x, float y, float width, float height, float scale, int textureScale) {
      if (!this.isClipped(x, y, width, height)) {
         ManagedVertexBuffer vertexBuffer = ManagedVertexBuffer.shared();
         BufferBuilder vertices = vertexBuffer.begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX);
         float clipWidth = 2.0F / (float)MC.getWindow().getScreenWidth() * width;
         float clipHeight = 2.0F / (float)MC.getWindow().getScreenHeight() * height;
         float clipLeft = -1.0F + x * 2.0F / (float)MC.getWindow().getScreenWidth();
         float clipBottom = 1.0F - y * 2.0F / (float)MC.getWindow().getScreenHeight() - clipHeight;
         vertices.addVertex(GuiRenderContext.getMatrix(), clipLeft, clipBottom, 0.0F).setUv(0.0F, 0.0F);
         vertices.addVertex(GuiRenderContext.getMatrix(), clipLeft + clipWidth, clipBottom, 0.0F).setUv(1.0F, 0.0F);
         vertices.addVertex(GuiRenderContext.getMatrix(), clipLeft + clipWidth, clipBottom + clipHeight, 0.0F).setUv(1.0F, 1.0F);
         vertices.addVertex(GuiRenderContext.getMatrix(), clipLeft, clipBottom + clipHeight, 0.0F).setUv(0.0F, 1.0F);
         RenderPass pass = this.encoder.createRenderPass(() -> ау7, MC.gameRenderer.mainRenderTarget().getColorTextureView(), Optional.empty());
         RenderSystem.bindDefaultUniforms(pass);
         boolean pixelAligned = Math.abs(scale - (float)textureScale) < 0.001F;
         pass.bindTexture(ауO, cached.colorView, RenderSystem.getSamplerCache().getClampToEdge(pixelAligned ? FilterMode.NEAREST : FilterMode.LINEAR));
         MemoryStack memory = MemoryStack.stackPush();

         try {
            ByteBuffer formData = Std140Builder.onStack(memory, 32).putVec4(new Vector4f(0.0F)).putVec2(height, width).putFloat(0.0F).get();
            float opacity = GuiRenderContext.getOpacity() / 255.0F;
            Vector4f tint = new Vector4f(opacity, opacity, opacity, opacity);
            ByteBuffer colorData = Std140Builder.onStack(memory, 64).putVec4(tint).putVec4(tint).putVec4(tint).putVec4(tint).get();
            GpuBufferSlice scissorUniform = this.uploadScissor(new Vector4f(x, y, width, height), memory);
            GpuBufferSlice formUniform = GpuStaging.uploadUniforms(formData);
            GpuBufferSlice colorUniform = GpuStaging.uploadUniforms(colorData);
            pass.setUniform(ауЧ, formUniform);
            pass.setUniform(аув, colorUniform);
            pass.setUniform(ауж, scissorUniform);
         } catch (Throwable var25) {
            if (memory != null) {
               try {
                  memory.close();
               } catch (Throwable var24) {
                  var25.addSuppressed(var24);
               }
            }

            throw var25;
         }

         if (memory != null) {
            memory.close();
         }

         this.drawMesh(vertices, pass, this.pipeline);
      }
   }

   private StandaloneItemRenderer.CachedItem getOrRender(
      TrackingItemStackRenderState state, int textureScale, ItemDisplayContext context, int pitch, int yaw, int roll, boolean fitted
   ) {
      StandaloneItemRenderer.CacheKey key = new StandaloneItemRenderer.CacheKey(state.getModelIdentity(), textureScale, context, pitch, yaw, roll, fitted);
      StandaloneItemRenderer.CachedItem cached = this.cache.get(key);
      if (cached == null || cached.animated && cached.renderedFrame != this.frame) {
         cached = this.renderToTexture(state, cached, key, textureScale);
      }

      if (cached == null) {
         return null;
      } else {
         cached.lastUsedFrame = this.frame;
         return cached;
      }
   }

   public void draw(ItemStack stack, float x, float y, float scale) {
      if (!stack.isEmpty() && !(scale <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.004F)) {
         int textureScale = Math.clamp((long)Mth.ceil(scale), 1, 8);
         StandaloneItemRenderer.CachedItem cached = this.getOrRender(stack, textureScale);
         if (cached != null
            && !this.isClipped(x + cached.offsetX * scale, y + cached.offsetY * scale, (float)cached.width * scale, (float)cached.height * scale)) {
            this.drawCached(
               cached, x + cached.offsetX * scale, y + cached.offsetY * scale, (float)cached.width * scale, (float)cached.height * scale, scale, textureScale
            );
         }
      }
   }

   private StandaloneItemRenderer.CachedItem getOrRender(ItemStack stack, int textureScale) {
      return this.getOrRender(stack, textureScale, ItemDisplayContext.GUI, 0, 0, 0);
   }

   private StandaloneItemRenderer.CachedItem renderToTexture(
      TrackingItemStackRenderState state, StandaloneItemRenderer.CachedItem previous, StandaloneItemRenderer.CacheKey key, int textureScale
   ) {
      float offsetX = 0.0F;
      float offsetY = 0.0F;
      int width = 16;
      int height = 16;
      if (key.context() == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND) {
         offsetX = -8.0F;
         offsetY = -8.0F;
         width = 32;
         height = 32;
      }

      AABB bounds = state.getModelBoundingBox();
      int boundsWidth = Mth.ceil(bounds.getXsize() * 16.0);
      int boundsHeight = Mth.ceil(bounds.getYsize() * 16.0);
      if (key.fitted()) {
         int fittedMinX = Mth.floor((float)(bounds.minX * 16.0));
         int fittedMaxY = Mth.ceil((float)(bounds.maxY * 16.0));
         offsetX = (float)(fittedMinX + 8);
         offsetY = (float)(8 - fittedMaxY);
         width = Math.max(1, Mth.ceil((float)(bounds.maxX * 16.0)) - fittedMinX);
         height = Math.max(1, fittedMaxY - Mth.floor((float)(bounds.minY * 16.0)));
      } else if (key.context() == ItemDisplayContext.GUI && (boundsWidth > 16 || boundsHeight > 16)) {
         int oversizedMinX = Mth.floor((float)(bounds.minX * 16.0));
         int oversizedMaxY = Mth.floor((float)(bounds.maxY * 16.0));
         offsetX = (float)(oversizedMinX + 8);
         offsetY = (float)(8 - oversizedMaxY);
         width = boundsWidth;
         height = boundsHeight;
      }

      int textureWidth = width * textureScale;
      int textureHeight = height * textureScale;
      if (previous != null && (previous.textureWidth != textureWidth || previous.textureHeight != textureHeight)) {
         this.cache.remove(key);
         this.release(previous);
         previous = null;
      }

      StandaloneItemRenderer.CachedItem cached = previous != null ? previous : new StandaloneItemRenderer.CachedItem();
      if (cached.colorTexture == null) {
         GpuDevice device = RenderSystem.getDevice();
         cached.colorTexture = device.createTexture(() -> ауо, 13, GpuFormat.RGBA8_UNORM, textureWidth, textureHeight, 1, 1);
         cached.colorView = device.createTextureView(cached.colorTexture);
         cached.depthTexture = device.createTexture(() -> ауl, 9, GpuFormat.D32_FLOAT, textureWidth, textureHeight, 1, 1);
         cached.depthView = device.createTextureView(cached.depthTexture);
      }

      cached.textureWidth = textureWidth;
      cached.textureHeight = textureHeight;
      cached.offsetX = offsetX;
      cached.offsetY = offsetY;
      cached.width = width;
      cached.height = height;
      cached.animated = state.isAnimated();
      cached.renderedFrame = this.frame;
      this.encoder.clearColorAndDepthTextures(cached.colorTexture, new Vector4f(0.0F), cached.depthTexture, 0.0);
      WorldRenderBuffers.Buffer worldBuffers = WorldRenderBuffers.shared();
      worldBuffers.flush();
      GpuTextureView previousColorView = RenderSystem.outputColorTextureOverride;
      GpuTextureView previousDepthView = RenderSystem.outputDepthTextureOverride;
      RenderSystem.outputColorTextureOverride = cached.colorView;
      RenderSystem.outputDepthTextureOverride = cached.depthView;
      RenderSystem.backupProjectionMatrix();

      try {
         RenderSystem.setProjectionMatrix(this.projection.getBuffer((float)textureWidth, (float)textureHeight), ProjectionType.ORTHOGRAPHIC);
         MC.gameRenderer.lighting().setupFor(state.usesBlockLight() ? Entry.ITEMS_3D : Entry.ITEMS_FLAT);
         PoseStack poses = new PoseStack();
         poses.translate((8.0F - offsetX) * (float)textureScale, (8.0F - offsetY) * (float)textureScale, 0.0F);
         float modelScale = 16.0F * (float)textureScale;
         poses.scale(modelScale, -modelScale, modelScale);
         poses.mulPose(Axis.YP.rotationDegrees((float)key.yaw() / 10.0F));
         poses.mulPose(Axis.ZP.rotationDegrees((float)key.roll() / 10.0F));
         poses.mulPose(Axis.XP.rotationDegrees((float)key.pitch() / 10.0F));
         state.submit(poses, this.submitNodes, 15728880, OverlayTexture.NO_OVERLAY, 0);
         MC.gameRenderer.featureRenderDispatcher().renderAllFeatures(this.submitNodes);
         worldBuffers.flush();
      } finally {
         RenderSystem.outputColorTextureOverride = previousColorView;
         RenderSystem.outputDepthTextureOverride = previousDepthView;
         RenderSystem.restoreProjectionMatrix();
      }

      if (previous == null) {
         if (this.cache.size() >= 256) {
            this.evictLeastRecentlyUsed();
         }

         this.cache.put(key, cached);
      }

      return cached;
   }

   private void evictLeastRecentlyUsed() {
      StandaloneItemRenderer.CacheKey oldestKey = null;
      int oldestFrame = Integer.MAX_VALUE;

      for (java.util.Map.Entry entry : this.cache.entrySet()) {
         if (((StandaloneItemRenderer.CachedItem)entry.getValue()).lastUsedFrame < oldestFrame) {
            oldestFrame = ((StandaloneItemRenderer.CachedItem)entry.getValue()).lastUsedFrame;
            oldestKey = (StandaloneItemRenderer.CacheKey)entry.getKey();
         }
      }

      if (oldestKey != null) {
         this.release(this.cache.remove(oldestKey));
      }
   }

   private StandaloneItemRenderer.CachedItem getOrRender(ItemStack stack, int textureScale, ItemDisplayContext context, int pitch, int yaw, int roll) {
      TrackingItemStackRenderState state = new TrackingItemStackRenderState();
      MC.getItemModelResolver().updateForTopItem(state, stack, context, MC.level, MC.player, 0);
      return state.isEmpty() ? null : this.getOrRender(state, textureScale, context, pitch, yaw, roll, false);
   }

   public StandaloneItemRenderer() {
      this.pipeline = RenderPipelineBuilder.create()
         .withLocation(а0б)
         .withVertexShader(ResourceIdentifiers.core(а0С))
         .withFragmentShader(ResourceIdentifiers.core(а0д))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX, PrimitiveTopology.QUADS)
         .withUniform(а0И, UniformType.UNIFORM_BUFFER)
         .withUniform(а09, UniformType.UNIFORM_BUFFER)
         .withUniform(а0к, UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withSampler(а03)
         .build();
      this.encoder = RenderSystem.getDevice().createCommandEncoder();
      this.projection = new OrthographicProjectionBuffer(а0衣, -1000.0F, 1000.0F, true);
      this.cache = new HashMap<>();
   }

   private void release(StandaloneItemRenderer.CachedItem cached) {
      if (cached != null) {
         if (cached.colorView != null) {
            cached.colorView.close();
         }

         if (cached.colorTexture != null) {
            cached.colorTexture.close();
         }

         if (cached.depthView != null) {
            cached.depthView.close();
         }

         if (cached.depthTexture != null) {
            cached.depthTexture.close();
         }

         cached.colorTexture = null;
         cached.colorView = null;
         cached.depthTexture = null;
         cached.depthView = null;
      }
   }

   public GpuTextureView getTexture(ItemStack stack, float scale) {
      if (!stack.isEmpty() && !(scale <= 0.0F)) {
         StandaloneItemRenderer.CachedItem var3 = this.getOrRender(stack, Math.clamp((long)Mth.ceil(scale), 1, 8));
         return var3 == null ? null : var3.colorView;
      } else {
         return null;
      }
   }

   public void drawFitted(ItemStack stack, float x, float y, float width, float height) {
      if (!stack.isEmpty() && !(width <= 0.0F) && !(height <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.004F) && !this.isClipped(x, y, width, height)) {
         TrackingItemStackRenderState state = new TrackingItemStackRenderState();
         MC.getItemModelResolver().updateForTopItem(state, stack, ItemDisplayContext.GUI, MC.level, MC.player, 0);
         if (!state.isEmpty()) {
            AABB bounds = state.getModelBoundingBox();
            float modelWidth = Math.max(1.0E-4F, (float)bounds.getXsize() * 16.0F);
            float modelHeight = Math.max(1.0E-4F, (float)bounds.getYsize() * 16.0F);
            float scale = Math.min(width / modelWidth, height / modelHeight);
            if (Float.isFinite(scale)) {
               int textureScale = Math.clamp((long)Mth.ceil(scale), 1, 8);
               StandaloneItemRenderer.CachedItem cached = this.getOrRender(state, textureScale, ItemDisplayContext.GUI, 0, 0, 0, true);
               if (cached != null) {
                  float centerX = 8.0F + (float)(bounds.minX + bounds.maxX) * 8.0F;
                  float centerY = 8.0F - (float)(bounds.minY + bounds.maxY) * 8.0F;
                  this.drawCached(
                     cached,
                     x + width * 0.5F + (cached.offsetX - centerX) * scale,
                     y + height * 0.5F + (cached.offsetY - centerY) * scale,
                     (float)cached.width * scale,
                     (float)cached.height * scale,
                     scale,
                     textureScale
                  );
               }
            }
         }
      }
   }

   public void drawRotated(ItemStack stack, float x, float y, float scale, float pitch, float yaw, float roll) {
      if (!stack.isEmpty() && !(scale <= 0.0F) && !(GuiRenderContext.getOpacity() <= 0.004F)) {
         int textureScale = Math.clamp((long)Mth.ceil(scale), 1, 8);
         StandaloneItemRenderer.CachedItem cached = this.getOrRender(
            stack, textureScale, ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, Math.round(pitch * 10.0F), Math.round(yaw * 10.0F), Math.round(roll * 10.0F)
         );
         if (cached != null) {
            this.drawCached(
               cached, x + cached.offsetX * scale, y + cached.offsetY * scale, (float)cached.width * scale, (float)cached.height * scale, scale, textureScale
            );
         }
      }
   }

   public void clearCache() {
      for (StandaloneItemRenderer.CachedItem cached : this.cache.values()) {
         this.release(cached);
      }

      this.cache.clear();
   }

   public void tick() {
      this.frame++;
      if (this.frame % 120 == 0) {
         Iterator entries = this.cache.entrySet().iterator();

         while (entries.hasNext()) {
            StandaloneItemRenderer.CachedItem cached = (StandaloneItemRenderer.CachedItem)((java.util.Map.Entry)entries.next()).getValue();
            if (this.frame - cached.lastUsedFrame > 600) {
               this.release(cached);
               entries.remove();
            }
         }
      }
   }

   private static record CacheKey(Object modelKey, int texScale, ItemDisplayContext context, int pitch, int yaw, int roll, boolean fitted) {
   }

   private static final class CachedItem {
      GpuTexture colorTexture;
      GpuTextureView colorView;
      GpuTexture depthTexture;
      GpuTextureView depthView;
      int textureWidth;
      int textureHeight;
      float offsetX;
      float offsetY;
      int width;
      int height;
      boolean animated;
      int renderedFrame;
      int lastUsedFrame;
   }
}
