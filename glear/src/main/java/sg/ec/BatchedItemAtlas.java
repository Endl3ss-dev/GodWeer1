package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector4f;

public final class BatchedItemAtlas implements AutoCloseable, MinecraftAccess {
   private final SubmitNodeStorage submitNodes = new SubmitNodeStorage();
   private static final int ATLAS_SIZE = 1024;
   private static final int Ец = 0;
   private static final int ЗЕ = 0;
   private static final int ЗЗ = 0;
   private static final int ЗН = 0;
   private static final long field_30 = 0L;
   private static int globalGeneration;
   private final Map<Object, BatchedItemAtlas.ModelEntry> modelEntries = new HashMap<>();
   private final Map<Object, BatchedItemAtlas.PendingRender> pendingRenders = new LinkedHashMap<>();
   private final Map<BatchedItemAtlas.ItemKey, BatchedItemAtlas.ItemCacheEntry> itemCache = new LinkedHashMap<>(64, 0.75F, true);
   private final OrthographicProjectionBuffer projection;
   private GpuTexture colorTexture;
   private GpuTextureView colorView;
   private GpuTexture depthTexture;
   private GpuTextureView depthView;
   private int nextSlot;
   private int frame;
   private int generation;
   private Object worldIdentity;
   private boolean closed;
   private static final float акы = 0.75F;
   private static final String акш = new String("dimasik batched item atlas");
   private static final float акц = -1000.0F;
   private static final float а3Е = 1000.0F;
   private static final long а3З = 50000000L;
   private static final long а3Н = 50000000L;
   private static final float а3Щ = 1024.0F;
   private static final float а3а = 1024.0F;
   private static final float а3с = 1024.0F;
   private static final float а3х = 1024.0F;
   private static final float а3必 = 1024.0F;
   private static final float а3П = 1024.0F;
   private static final float а3ф = 16.0F;
   private static final float а3л = 16.0F;
   private static final float а3Д = 32.0F;
   private static final float а3Ш = -32.0F;
   private static final float а3Р = 32.0F;
   private static final int а3з = 15728880;
   private static final String а3р = new String("Dimasik batched item atlas");
   private static final String а3Г = new String("Dimasik batched item atlas depth");

   public BatchedItemAtlas() {
      this.projection = new OrthographicProjectionBuffer(акш, -1000.0F, 1000.0F, true);
      this.generation = globalGeneration;
      this.createTextures();
   }

   public void renderPending() {
      if (!this.closed && !this.pendingRenders.isEmpty()) {
         WorldRenderBuffers.Buffer var1 = WorldRenderBuffers.shared();
         var1.flush();
         GpuTextureView var2 = RenderSystem.outputColorTextureOverride;
         GpuTextureView var3 = RenderSystem.outputDepthTextureOverride;
         RenderSystem.backupProjectionMatrix();

         try {
            RenderSystem.outputColorTextureOverride = this.colorView;
            RenderSystem.outputDepthTextureOverride = this.depthView;
            RenderSystem.setProjectionMatrix(this.projection.getBuffer(1024.0F, 1024.0F), ProjectionType.ORTHOGRAPHIC);
            PoseStack var4 = new PoseStack();

            for (BatchedItemAtlas.PendingRender var6 : this.pendingRenders.values()) {
               this.renderEntry(var6.state(), var6.entry(), var4, var1);
               var6.entry().lastRenderedFrame = this.frame;
            }
         } finally {
            var1.flush();
            RenderSystem.outputColorTextureOverride = var2;
            RenderSystem.outputDepthTextureOverride = var3;
            RenderSystem.restoreProjectionMatrix();
            RenderSystem.disableScissorForRenderTypeDraws();
            this.pendingRenders.clear();
         }
      }
   }

   public BatchedItemAtlas.Region get(ItemStack stack, BatchedItemAtlas.Handle handle) {
      if (!this.closed && stack != null && !stack.isEmpty()) {
         long var3 = System.nanoTime();
         if (handle.atlas != this
            || handle.entry == null
            || !handle.entry.valid
            || (handle.refreshAnimatedEveryFrame || handle.lastStack != stack || var3 >= handle.entry.nextValidationNanos)
               && !ItemStack.matches(stack, handle.entry.key.stack)) {
            BatchedItemAtlas.ItemKey var5 = new BatchedItemAtlas.ItemKey(stack);
            BatchedItemAtlas.ItemCacheEntry var6 = this.itemCache.get(var5);
            if (var6 == null) {
               if (this.itemCache.size() >= 512) {
                  Iterator var7 = this.itemCache.values().iterator();
                  ((BatchedItemAtlas.ItemCacheEntry)var7.next()).valid = false;
                  var7.remove();
               }

               var6 = new BatchedItemAtlas.ItemCacheEntry(var5);
               this.itemCache.put(var5, var6);
            }

            handle.atlas = this;
            handle.entry = var6;
         }

         handle.lastStack = stack;
         BatchedItemAtlas.ItemCacheEntry var10 = handle.entry;
         boolean var11 = handle.refreshAnimatedEveryFrame
            && var10.modelEntry != null
            && var10.modelEntry.animated
            && var10.modelEntry.lastRenderedFrame != this.frame
            && var10.modelEntry.queuedFrame != this.frame;
         if (var3 < var10.nextValidationNanos && (var10.modelEntry == null || var10.modelEntry.valid) && !var11) {
            if (var10.modelEntry != null) {
               var10.modelEntry.lastUsedFrame = this.frame;
            }

            return var10.modelEntry == null ? null : var10.modelEntry.getRegion();
         } else {
            var10.nextValidationNanos = var3 + 50000000L;
            this.itemCache.get(var10.key);
            TrackingItemStackRenderState var12 = new TrackingItemStackRenderState();
            MC.getItemModelResolver().updateForTopItem(var12, var10.key.stack, ItemDisplayContext.GUI, MC.level, MC.player, 0);
            if (var12.isEmpty()) {
               var10.modelEntry = null;
               return null;
            } else {
               Object var8 = var12.getModelIdentity();
               BatchedItemAtlas.ModelEntry var9 = this.modelEntries.get(var8);
               if (var9 == null) {
                  var9 = this.allocateSlot();
                  if (var9 != null) {
                     var9.animated = var12.isAnimated();
                     this.modelEntries.put(var8, var9);
                     this.queueRender(var8, var12, var9);
                  }
               } else if (var9.animated
                  && (handle.refreshAnimatedEveryFrame || var3 - var9.lastQueuedNanos >= 50000000L)
                  && var9.lastRenderedFrame != this.frame
                  && var9.queuedFrame != this.frame) {
                  this.queueRender(var8, var12, var9);
               }

               var10.modelEntry = var9;
               if (var9 != null) {
                  var9.lastUsedFrame = this.frame;
               }

               return var9 == null ? null : var9.getRegion();
            }
         }
      } else {
         return null;
      }
   }

   public GpuTextureView getColorView() {
      return this.colorView;
   }

   public void beginFrame() {
      if (!this.closed) {
         if (this.generation != globalGeneration || this.worldIdentity != MC.level) {
            this.modelEntries.values().forEach(var0 -> var0.valid = false);
            this.itemCache.values().forEach(var0 -> var0.valid = false);
            this.modelEntries.clear();
            this.itemCache.clear();
            this.pendingRenders.clear();
            this.nextSlot = 0;
            this.generation = globalGeneration;
            this.worldIdentity = MC.level;
            RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(this.colorTexture, new Vector4f(0.0F), this.depthTexture, 0.0);
         }

         this.frame++;
      }
   }

   private void renderEntry(TrackingItemStackRenderState state, BatchedItemAtlas.ModelEntry entry, PoseStack poses, WorldRenderBuffers.Buffer renderBuffers) {
      if (entry.lastRenderedFrame >= 0) {
         RenderSystem.getDevice()
            .createCommandEncoder()
            .clearColorAndDepthTextures(this.colorTexture, new Vector4f(0.0F), this.depthTexture, 0.0, entry.pixelX, 1024 - entry.pixelY - 32, 32, 32);
      }

      poses.pushPose();

      try {
         poses.translate((float)entry.pixelX + 16.0F, (float)entry.pixelY + 16.0F, 0.0F);
         poses.scale(32.0F, -32.0F, 32.0F);
         MC.gameRenderer.lighting().setupFor(state.usesBlockLight() ? Entry.ITEMS_3D : Entry.ITEMS_FLAT);
         RenderSystem.enableScissorForRenderTypeDraws(entry.pixelX, 1024 - entry.pixelY - 32, 32, 32);
         state.submit(poses, this.submitNodes, 15728880, OverlayTexture.NO_OVERLAY, 0);
         MC.gameRenderer.featureRenderDispatcher().renderAllFeatures(this.submitNodes);
         renderBuffers.flush();
      } finally {
         RenderSystem.disableScissorForRenderTypeDraws();
         poses.popPose();
      }
   }

   @Override
   public void close() {
      if (!this.closed) {
         this.closed = true;
         this.pendingRenders.clear();
         this.modelEntries.clear();
         this.itemCache.values().forEach(var0 -> var0.valid = false);
         this.itemCache.clear();
         if (this.colorView != null) {
            this.colorView.close();
            this.colorView = null;
         }

         if (this.colorTexture != null) {
            this.colorTexture.close();
            this.colorTexture = null;
         }

         if (this.depthView != null) {
            this.depthView.close();
            this.depthView = null;
         }

         if (this.depthTexture != null) {
            this.depthTexture.close();
            this.depthTexture = null;
         }
      }
   }

   public static void invalidateAll() {
      globalGeneration++;
   }

   private void queueRender(Object identity, TrackingItemStackRenderState state, BatchedItemAtlas.ModelEntry entry) {
      entry.queuedFrame = this.frame;
      entry.lastQueuedNanos = System.nanoTime();
      this.pendingRenders.put(identity, new BatchedItemAtlas.PendingRender(state, entry));
   }

   public int getModelCount() {
      return this.modelEntries.size();
   }

   public BatchedItemAtlas.Region get(ItemStack stack) {
      if (!this.closed && stack != null && !stack.isEmpty()) {
         TrackingItemStackRenderState var3 = new TrackingItemStackRenderState();
         MC.getItemModelResolver().updateForTopItem(var3, stack, ItemDisplayContext.GUI, MC.level, MC.player, 0);
         if (var3.isEmpty()) {
            return null;
         } else {
            Object var4 = var3.getModelIdentity();
            BatchedItemAtlas.ModelEntry var5 = this.modelEntries.get(var4);
            if (var5 == null) {
               var5 = this.allocateSlot();
               if (var5 == null) {
                  return null;
               }

               var5.animated = var3.isAnimated();
               this.modelEntries.put(var4, var5);
               this.queueRender(var4, var3, var5);
            } else if (var5.animated && var5.lastRenderedFrame != this.frame && var5.queuedFrame != this.frame) {
               this.queueRender(var4, var3, var5);
            }

            var5.lastUsedFrame = this.frame;
            return var5.getRegion();
         }
      } else {
         return null;
      }
   }

   private BatchedItemAtlas.ModelEntry allocateSlot() {
      if (this.nextSlot < 1024) {
         int var10 = this.nextSlot++;
         int var11 = var10 % 32;
         int var13 = var10 / 32;
         int var14 = var11 * 32;
         int var15 = var13 * 32;
         float var6 = (float)var14 / 1024.0F;
         float var7 = (float)(var14 + 32) / 1024.0F;
         float var8 = (float)(1024 - var15) / 1024.0F;
         float var9 = (float)(1024 - var15 - 32) / 1024.0F;
         return new BatchedItemAtlas.ModelEntry(var14, var15, var6, var8, var7, var9);
      } else {
         Object var1 = null;
         BatchedItemAtlas.ModelEntry var2 = null;

         for (java.util.Map.Entry var4 : this.modelEntries.entrySet()) {
            BatchedItemAtlas.ModelEntry var5 = (BatchedItemAtlas.ModelEntry)var4.getValue();
            if (var5.lastUsedFrame != this.frame
               && !this.pendingRenders.containsKey(var4.getKey())
               && (var2 == null || var5.lastUsedFrame < var2.lastUsedFrame)) {
               var1 = var4.getKey();
               var2 = var5;
            }
         }

         if (var2 == null) {
            return null;
         } else {
            this.modelEntries.remove(var1);
            var2.valid = false;
            BatchedItemAtlas.ModelEntry var12 = new BatchedItemAtlas.ModelEntry(
               var2.pixelX, var2.pixelY, var2.region.u0(), var2.region.vTop(), var2.region.u1(), var2.region.vBottom()
            );
            var12.lastRenderedFrame = 0;
            return var12;
         }
      }
   }

   public boolean hasPending() {
      return !this.pendingRenders.isEmpty();
   }

   private void createTextures() {
      GpuDevice var1 = RenderSystem.getDevice();
      this.colorTexture = var1.createTexture(а3р, 13, GpuFormat.RGBA8_UNORM, 1024, 1024, 1, 1);
      this.colorView = var1.createTextureView(this.colorTexture);
      this.depthTexture = var1.createTexture(а3Г, 9, GpuFormat.D32_FLOAT, 1024, 1024, 1, 1);
      this.depthView = var1.createTextureView(this.depthTexture);
      var1.createCommandEncoder().clearColorAndDepthTextures(this.colorTexture, new Vector4f(0.0F), this.depthTexture, 0.0);
   }

   public static final class Handle {
      private final boolean refreshAnimatedEveryFrame;
      private BatchedItemAtlas atlas;
      private ItemStack lastStack;
      private BatchedItemAtlas.ItemCacheEntry entry;

      public Handle() {
         this(false);
      }

      public Handle(boolean refreshAnimated) {
         this.refreshAnimatedEveryFrame = refreshAnimated;
      }
   }

   private static final class ItemCacheEntry {
      private final BatchedItemAtlas.ItemKey key;
      private BatchedItemAtlas.ModelEntry modelEntry;
      private long nextValidationNanos;
      private boolean valid = true;

      private ItemCacheEntry(BatchedItemAtlas.ItemKey itemKey) {
         this.key = itemKey;
      }
   }

   private static final class ItemKey {
      private final ItemStack stack;
      private final int hash;

      private ItemKey(ItemStack inputStack) {
         this.stack = inputStack.copy();
         this.hash = 31 * ItemStack.hashItemAndComponents(this.stack) + this.stack.getCount();
      }

      @Override
      public boolean equals(Object other) {
         if (other == this) {
            return true;
         } else {
            if (other instanceof BatchedItemAtlas.ItemKey var2 && ItemStack.matches(this.stack, var2.stack)) {
               return true;
            }

            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.hash;
      }
   }

   private static final class ModelEntry {
      private final int pixelX;
      private final int pixelY;
      private final float u0;
      private final float vTop;
      private final float u1;
      private final float vBottom;
      private final BatchedItemAtlas.Region region;
      private boolean animated;
      private boolean valid = true;
      private int lastUsedFrame;
      private long lastQueuedNanos;
      private int lastRenderedFrame = -1;
      private int queuedFrame = -1;

      private BatchedItemAtlas.Region getRegion() {
         return this.region;
      }

      private ModelEntry(int x, int y, float leftU, float topV, float rightU, float bottomV) {
         this.pixelX = x;
         this.pixelY = y;
         this.u0 = leftU;
         this.vTop = topV;
         this.u1 = rightU;
         this.vBottom = bottomV;
         this.region = new BatchedItemAtlas.Region(leftU, topV, rightU, bottomV);
      }
   }

   private static record PendingRender(TrackingItemStackRenderState state, BatchedItemAtlas.ModelEntry entry) {
   }

   public static record Region(float u0, float vTop, float u1, float vBottom) {
   }
}
