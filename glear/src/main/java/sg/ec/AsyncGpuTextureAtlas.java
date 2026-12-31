package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import org.joml.Vector2i;
import org.joml.Vector3i;

public class AsyncGpuTextureAtlas implements MinecraftAccess {
   private final HashMap<Identifier, AsyncGpuTextureAtlas.Region> regions = new HashMap<>();
   private final Set<Identifier> pendingIds = ConcurrentHashMap.newKeySet();
   private final Set<Identifier> failedIds = ConcurrentHashMap.newKeySet();
   private final Queue<AsyncGpuTextureAtlas.PendingUpload> pendingUploads = new ConcurrentLinkedQueue<>();
   private static final int PADDING = 0;
   private final GpuTexture texture;
   private final GpuTextureView textureView;
   private final GpuSampler sampler;
   private final ExecutorService loader = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1x = new Thread(var0);
      var1x.setDaemon(true);
      return var1x;
   });
   private final Vector3i packingCursor = new Vector3i();
   private final int size;
   private static final String ЩЭп = new String("Error loading image!");
   private static final String ЩЭЫ = new String("Error loading image!");

   public void uploadPending(int pixelBudget) {
      int var2 = 0;

      AsyncGpuTextureAtlas.PendingUpload var3;
      while (var2 < pixelBudget && (var3 = this.pendingUploads.poll()) != null) {
         try {
            NativeImage var4 = var3.image;

            try {
               AsyncGpuTextureAtlas.Region var5 = this.regions.get(var3.id);
               if (var5 == null) {
                  this.upload(var3.id, var4);
                  if (!this.regions.containsKey(var3.id)) {
                     this.failedIds.add(var3.id);
                  }
               }

               var2 += var4.getWidth() * var4.getHeight();
            } catch (Throwable var13) {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var12) {
                     var13.addSuppressed(var12);
                  }
               }

               throw var13;
            }

            if (var4 != null) {
               var4.close();
            }
         } catch (Exception var141) {
            this.failedIds.add(var3.id);
            System.out.println(ЩЭп);
         } finally {
            this.pendingIds.remove(var3.id);
         }
      }
   }

   public GpuSampler getSampler() {
      return this.sampler;
   }

   private void upload(Identifier id, NativeImage image) {
      int var3 = image.getWidth();
      int var4 = image.getHeight();
      Vector2i var5 = this.allocate(var3, var4);
      if (var5 != null) {
         CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
         var6.writeToTexture(this.texture, image.getPixelBytes(), 0, 0, var5.x, var5.y, var3, var4);
         this.regions.put(id, this.toRegion((float)var5.x, (float)var5.y, (float)var3, (float)var4));
      }
   }

   public GpuTexture getTexture() {
      return this.texture;
   }

   private NativeImage readImage(Identifier id) {
      Resource var2 = (Resource)MC.getResourceManager().getResource(id).orElse(null);
      if (var2 == null) {
         return null;
      } else {
         try {
            NativeImage var4;
            try (InputStream var3 = var2.open()) {
               var4 = NativeImage.read(var3);
            }

            return var4;
         } catch (Exception var81) {
            return null;
         }
      }
   }

   private AsyncGpuTextureAtlas.Region toRegion(float x, float y, float width, float height) {
      float var5 = 1.0F / (float)this.size;
      return new AsyncGpuTextureAtlas.Region(x * var5, y * var5, (x + width) * var5, (y + height) * var5);
   }

   private Vector2i allocate(int width, int height) {
      int var3 = width + 0;
      int var4 = height + 0;
      if (this.packingCursor.x + var3 > this.size) {
         this.packingCursor.x = 0;
         this.packingCursor.y = this.packingCursor.y + this.packingCursor.z;
         this.packingCursor.z = 0;
      }

      if (this.packingCursor.y + var4 > this.size) {
         return null;
      } else {
         Vector2i var5 = new Vector2i(this.packingCursor.x + 0, this.packingCursor.y + 0);
         this.packingCursor.x += var3;
         this.packingCursor.z = Math.max(this.packingCursor.z, var4);
         return var5;
      }
   }

   public AsyncGpuTextureAtlas.Region getOrRequest(Identifier id) {
      if (id == null) {
         return null;
      } else {
         AsyncGpuTextureAtlas.Region var2 = this.regions.get(id);
         if (var2 == null && !this.failedIds.contains(id)) {
            if (this.pendingIds.add(id)) {
               this.loader.execute(() -> {
                  NativeImage image = this.readImage(id);
                  if (image == null) {
                     this.pendingIds.remove(id);
                     this.failedIds.add(id);
                     System.out.println(ЩЭЫ);
                  } else {
                     this.pendingUploads.add(new AsyncGpuTextureAtlas.PendingUpload(id, image));
                  }
               });
            }

            return null;
         } else {
            return var2;
         }
      }
   }

   public AsyncGpuTextureAtlas(String label, int size) {
      GpuDevice var3 = RenderSystem.getDevice();
      this.texture = var3.createTexture(label, 5, GpuFormat.RGBA8_UNORM, size, size, 1, 1);
      this.textureView = var3.createTextureView(this.texture);
      this.sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
      this.size = size;
   }

   public GpuTextureView getTextureView() {
      return this.textureView;
   }

   private static record PendingUpload(Identifier id, NativeImage image) {
   }

   public static record Region(float u0, float v0, float u1, float v1) {
   }
}
