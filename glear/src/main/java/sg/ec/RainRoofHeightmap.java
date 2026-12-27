package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Arrays;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.system.MemoryStack;

public final class RainRoofHeightmap implements AutoCloseable {
   private static final int MAP_SIZE = 128;
   private final int[] cachedWorldX = new int[16384];
   private final int[] cachedWorldZ = new int[16384];
   private final MutableBlockPos samplePosition = new MutableBlockPos();
   private NativeImage heightImage;
   private GpuTexture heightTexture;
   private GpuTextureView heightTextureView;
   private GpuBuffer uniformBuffer;
   private ClientLevel level;
   private int originX;
   private int originZ;
   private int refreshStripe;
   private long nextRefreshNanos;
   private boolean initialized;
   private static final int HEIGHT_ENCODING_OFFSET = 32768;
   private static final int MAX_ENCODED_HEIGHT = 65535;
   private static final int UNLOADED_CHUNK_HEIGHT = 65535;
   private static final int OPAQUE_ALPHA = -16777216;
   private static final long REFRESH_INTERVAL_NANOS = 100000000L;
   private static final double CAMERA_X_WRAP_DIVISOR = 128.0;
   private static final double CAMERA_X_WRAP_PERIOD = 128.0;
   private static final double CAMERA_Z_WRAP_DIVISOR = 128.0;
   private static final double CAMERA_Z_WRAP_PERIOD = 128.0;
   private static final float INVERSE_MAP_SIZE = 0.0078125F;
   private static final String UNIFORM_NAME = new String("RainRoof");
   private static final String HEIGHT_SAMPLER = new String("RoofSampler");
   private static final int UNINITIALIZED_X = Integer.MIN_VALUE;
   private static final int UNINITIALIZED_Z = Integer.MIN_VALUE;
   private static final long UNIFORM_BUFFER_BYTES = 16L;
   private static final String UNIFORM_BUFFER_LABEL = new String("Ambience rain roof uniforms");
   private static final String HEIGHT_TEXTURE_LABEL = new String("Ambience rain heightmap");

   public void bind(RenderPass pass) {
      pass.setUniform(UNIFORM_NAME, this.uniformBuffer);
      pass.bindTexture(HEIGHT_SAMPLER, this.heightTextureView, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
   }

   @Override
   public void close() {
      if (this.heightTextureView != null) {
         this.heightTextureView.close();
      }

      if (this.heightTexture != null) {
         this.heightTexture.close();
      }

      if (this.heightImage != null) {
         this.heightImage.close();
      }

      if (this.uniformBuffer != null && !this.uniformBuffer.isClosed()) {
         this.uniformBuffer.close();
      }

      this.heightTextureView = null;
      this.heightTexture = null;
      this.heightImage = null;
      this.uniformBuffer = null;
      this.level = null;
      this.initialized = false;
      this.nextRefreshNanos = 0L;
      this.refreshStripe = 0;
   }

   public void update(ClientLevel level, Vec3 cameraPosition, CommandEncoder encoder) {
      if (this.level != level) {
         this.close();
         this.level = level;
      }

      this.ensureAllocated();
      int originX = Mth.floor(cameraPosition.x) - 64;
      int originZ = Mth.floor(cameraPosition.z) - 64;
      long nowNanos = System.nanoTime();
      boolean refreshDue = nowNanos >= this.nextRefreshNanos;
      if (!this.initialized || originX != this.originX || originZ != this.originZ || refreshDue) {
         this.originX = originX;
         this.originZ = originZ;

         for (int chunkZ = this.originZ >> 4; chunkZ <= this.originZ + 128 - 1 >> 4; chunkZ++) {
            int minWorldZ = Math.max(this.originZ, chunkZ << 4);
            int maxWorldZ = Math.min(this.originZ + 128, chunkZ + 1 << 4);

            for (int chunkX = this.originX >> 4; chunkX <= this.originX + 128 - 1 >> 4; chunkX++) {
               int minWorldX = Math.max(this.originX, chunkX << 4);
               int maxWorldX = Math.min(this.originX + 128, chunkX + 1 << 4);
               boolean chunkLoaded = level.hasChunkAt(this.samplePosition.set(chunkX << 4, 0, chunkZ << 4));

               for (int worldZ = minWorldZ; worldZ < maxWorldZ; worldZ++) {
                  int pixelZ = worldZ & 127;
                  boolean refreshRow = refreshDue && pixelZ / 32 == this.refreshStripe;

                  for (int worldX = minWorldX; worldX < maxWorldX; worldX++) {
                     int pixelX = worldX & 127;
                     int pixelIndex = pixelZ * 128 + pixelX;
                     if (!this.initialized || refreshRow || this.cachedWorldX[pixelIndex] != worldX || this.cachedWorldZ[pixelIndex] != worldZ) {
                        int encodedHeight = chunkLoaded ? Mth.clamp(level.getHeight(Types.MOTION_BLOCKING, worldX, worldZ) + 32768, 0, 65535) : '\uffff';
                        this.heightImage.setPixel(pixelX, pixelZ, 0xFF000000 | (encodedHeight & 0xFF) << 16 | encodedHeight >> 8 << 8);
                        this.cachedWorldX[pixelIndex] = worldX;
                        this.cachedWorldZ[pixelIndex] = worldZ;
                     }
                  }
               }
            }
         }

         encoder.writeToTexture(this.heightTexture, this.heightImage);
         this.initialized = true;
         if (refreshDue) {
            this.refreshStripe = this.refreshStripe + 1 & 3;
            this.nextRefreshNanos = nowNanos + 100000000L;
         }
      }

      MemoryStack stack = MemoryStack.stackPush();

      try {
         encoder.writeToBuffer(
            this.uniformBuffer.slice(),
            Std140Builder.onStack(stack, 16)
               .putVec4(
                  (float)(cameraPosition.x - Math.floor(cameraPosition.x / 128.0) * 128.0),
                  (float)(cameraPosition.z - Math.floor(cameraPosition.z / 128.0) * 128.0),
                  (float)cameraPosition.y,
                  0.0078125F
               )
               .get()
         );
      } catch (Throwable var24) {
         if (stack != null) {
            try {
               stack.close();
            } catch (Throwable var23) {
               var24.addSuppressed(var23);
            }
         }

         throw var24;
      }

      if (stack != null) {
         stack.close();
      }
   }

   private void ensureAllocated() {
      if (this.heightImage == null) {
         Arrays.fill(this.cachedWorldX, Integer.MIN_VALUE);
         Arrays.fill(this.cachedWorldZ, Integer.MIN_VALUE);
         this.heightImage = new NativeImage(Format.RGBA, 128, 128, false);
         this.heightTexture = RenderSystem.getDevice().createTexture(() -> HEIGHT_TEXTURE_LABEL, 5, GpuFormat.RGBA8_UNORM, 128, 128, 1, 1);
         this.heightTextureView = RenderSystem.getDevice().createTextureView(this.heightTexture);
         this.uniformBuffer = RenderSystem.getDevice().createBuffer(() -> UNIFORM_BUFFER_LABEL, 136, 16L);
      }
   }
}
