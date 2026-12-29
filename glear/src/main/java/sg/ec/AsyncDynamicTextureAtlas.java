package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.platform.NativeImage;
import sg.ec.compat.RenderSystem;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

public final class AsyncDynamicTextureAtlas {
   private static final int PADDING = 1;
   private final ResourceLocation identifier;
   private final int size;
   private final DynamicTexture texture;
   private final Map<ResourceLocation, AsyncDynamicTextureAtlas.Region> regions = new HashMap<>();
   private final Set<ResourceLocation> pendingIds = ConcurrentHashMap.newKeySet();
   private final Set<ResourceLocation> failedIds = ConcurrentHashMap.newKeySet();
   private final Queue<AsyncDynamicTextureAtlas.PendingUpload> pendingUploads = new ConcurrentLinkedQueue<>();
   private final ExecutorService loader = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1x = new Thread(var0, алщ);
      var1x.setDaemon(true);
      return var1x;
   });
   private int cursorX = 1;
   private int cursorY = 1;
   private int rowHeight;
   private static final String алж = new String("Atlas full");
   private static final String алщ = new String("Atlas-Loader");

   public AsyncDynamicTextureAtlas.Region getOrRequest(ResourceLocation id) {
      AsyncDynamicTextureAtlas.Region var2 = this.regions.get(id);
      if (var2 != null || this.failedIds.contains(id)) {
         return var2;
      } else if (!this.pendingIds.add(id)) {
         return null;
      } else {
         ResourceManager resources = Minecraft.getInstance().getResourceManager();
         this.loader.execute(() -> {
            try (
               InputStream var3x = resources.open(id);
               InputStream var4 = HasherUtils.openResource(var3x, id.toString());
            ) {
               this.pendingUploads.add(new AsyncDynamicTextureAtlas.PendingUpload(id, NativeImage.read(var4)));
            } catch (Exception var111) {
               this.failedIds.add(id);
               this.pendingIds.remove(id);
            }
         });
         return null;
      }
   }

   private AsyncDynamicTextureAtlas.Allocation allocate(int width, int height) {
      if (this.cursorX + width + 1 > this.size) {
         this.cursorX = 1;
         this.cursorY = this.cursorY + this.rowHeight + 1;
         this.rowHeight = 0;
      }

      if (this.cursorY + height + 1 > this.size) {
         throw new IllegalStateException(алж);
      } else {
         AsyncDynamicTextureAtlas.Allocation var3 = new AsyncDynamicTextureAtlas.Allocation(this.cursorX, this.cursorY);
         this.cursorX += width + 1;
         this.rowHeight = Math.max(this.rowHeight, height);
         return var3;
      }
   }

   public DynamicTexture getTexture() {
      return this.texture;
   }

   public void close() {
      this.loader.shutdownNow();

      AsyncDynamicTextureAtlas.PendingUpload var1;
      while ((var1 = this.pendingUploads.poll()) != null) {
         var1.image().close();
      }

      Minecraft.getInstance().getTextureManager().release(this.identifier);
   }

   public AsyncDynamicTextureAtlas(ResourceLocation identifier, int size) {
      this.identifier = identifier;
      this.size = size;
      this.texture = new DynamicTexture(identifier.toString(), size, size, false);
      NativeImage var3 = this.texture.getPixels();
      if (var3 != null) {
         var3.fillRect(0, 0, size, size, 0);
      }

      this.texture.upload();
      Minecraft.getInstance().getTextureManager().register(identifier, this.texture);
   }

   public void uploadPending(int imageBudget) {
      if (!this.pendingUploads.isEmpty()) {
         for (int var2 = 0; var2 < imageBudget; var2++) {
            AsyncDynamicTextureAtlas.PendingUpload var3 = this.pendingUploads.poll();
            if (var3 == null) {
               return;
            }

            try {
               NativeImage var4 = var3.image();

               try {
                  int var5 = var4.getWidth();
                  int var6 = var4.getHeight();
                  AsyncDynamicTextureAtlas.Allocation var7 = this.allocate(var5, var6);
                  RenderSystem.getDevice().createCommandEncoder().writeToTexture(this.texture.getTexture(), var4, 0, 0, var7.x(), var7.y());
                  this.regions
                     .put(
                        var3.id(),
                        new AsyncDynamicTextureAtlas.Region(
                           (float)var7.x() / (float)this.size,
                           (float)var7.y() / (float)this.size,
                           (float)(var7.x() + var5) / (float)this.size,
                           (float)(var7.y() + var6) / (float)this.size,
                           var5,
                           var6
                        )
                     );
               } catch (Throwable var14) {
                  if (var4 != null) {
                     try {
                        var4.close();
                     } catch (Throwable var13) {
                        var14.addSuppressed(var13);
                     }
                  }

                  throw var14;
               }

               if (var4 != null) {
                  var4.close();
               }
            } catch (Exception var151) {
               this.failedIds.add(var3.id());
            } finally {
               this.pendingIds.remove(var3.id());
            }
         }
      }
   }

   public ResourceLocation getIdentifier() {
      return this.identifier;
   }

   private static record Allocation(int x, int y) {
   }

   private static record PendingUpload(ResourceLocation id, NativeImage image) {
   }

   public static record Region(float u0, float v0, float u1, float v1, int width, int height) {
   }
}
