package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Arrays;
import java.util.IdentityHashMap;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
public final class SurfaceOcclusionGrid implements MinecraftAccess {
   static final int WORD_COUNT = 1024;
   private final int[] occupancy = new int[1024];
   private final IdentityHashMap<BlockState, Integer> shapeMasks = new IdentityHashMap<>();
   private final MutableBlockPos blockPos = new MutableBlockPos();
   private final Vector3f transformedPosition = new Vector3f();
   private long cachedTick = Long.MIN_VALUE;
   private int originX;
   private int originY;
   private int originZ;
   private int minX;
   private int minY;
   private int minZ;
   private int maxX;
   private int maxY;
   private int maxZ;
   private static final long НАв = Long.MIN_VALUE;
   private static final double НАж = 0.5;
   private static final double НАщ = 0.5;
   private static final double НА7 = 0.5;
   private static final long НАl = Long.MIN_VALUE;
   private static final double НАо = 0.25;
   private static final double НАЪ = 0.5;
   private static final double НАй = 0.25;
   private static final double НАЯ = 0.5;
   private static final double НАЦ = 0.25;
   private static final double НА4 = 0.5;

   float getRelativeOriginZ(Vec3 camera) {
      return (float)((double)this.originZ - camera.z);
   }

   void update(Matrix4f inverseView, Vector3f[] positions, float[] radii, int count, Vec3 camera) {
      double minWorldX = Double.POSITIVE_INFINITY;
      double minWorldY = minWorldX;
      double minWorldZ = minWorldX;
      double maxWorldX = Double.NEGATIVE_INFINITY;
      double maxWorldY = maxWorldX;
      double maxWorldZ = maxWorldX;

      for (int lightIndex = 0; lightIndex < count; lightIndex++) {
         inverseView.transformPosition(positions[lightIndex], this.transformedPosition);
         double worldX = camera.x + (double)this.transformedPosition.x;
         double worldY = camera.y + (double)this.transformedPosition.y;
         double worldZ = camera.z + (double)this.transformedPosition.z;
         float radius = radii[lightIndex];
         minWorldX = Math.min(minWorldX, worldX - (double)radius);
         maxWorldX = Math.max(maxWorldX, worldX + (double)radius);
         minWorldY = Math.min(minWorldY, worldY - (double)radius);
         maxWorldY = Math.max(maxWorldY, worldY + (double)radius);
         minWorldZ = Math.min(minWorldZ, worldZ - (double)radius);
         maxWorldZ = Math.max(maxWorldZ, worldZ + (double)radius);
      }

      int windowOriginX = (int)Math.floor((minWorldX + maxWorldX) * 0.5) - 8;
      int windowOriginY = (int)Math.floor((minWorldY + maxWorldY) * 0.5) - 8;
      int windowOriginZ = (int)Math.floor((minWorldZ + maxWorldZ) * 0.5) - 8;
      int queryMinX = Math.max(windowOriginX, (int)Math.floor(minWorldX));
      int queryMaxX = Math.min(windowOriginX + 15, (int)Math.floor(maxWorldX));
      int queryMinY = Math.max(windowOriginY, (int)Math.floor(minWorldY));
      int queryMaxY = Math.min(windowOriginY + 15, (int)Math.floor(maxWorldY));
      int queryMinZ = Math.max(windowOriginZ, (int)Math.floor(minWorldZ));
      int queryMaxZ = Math.min(windowOriginZ + 15, (int)Math.floor(maxWorldZ));
      long tick = MC.level.getGameTime();
      if (this.cachedTick != tick
         || this.originX != windowOriginX
         || this.originY != windowOriginY
         || this.originZ != windowOriginZ
         || this.minX != queryMinX
         || this.maxX != queryMaxX
         || this.minY != queryMinY
         || this.maxY != queryMaxY
         || this.minZ != queryMinZ
         || this.maxZ != queryMaxZ) {
         this.originX = windowOriginX;
         this.originY = windowOriginY;
         this.originZ = windowOriginZ;
         this.minX = queryMinX;
         this.maxX = queryMaxX;
         this.minY = queryMinY;
         this.maxY = queryMaxY;
         this.minZ = queryMinZ;
         this.maxZ = queryMaxZ;
         this.cachedTick = tick;
         Arrays.fill(this.occupancy, 0);

         for (int blockZ = queryMinZ; blockZ <= queryMaxZ; blockZ++) {
            for (int blockY = queryMinY; blockY <= queryMaxY; blockY++) {
               for (int blockX = queryMinX; blockX <= queryMaxX; blockX++) {
                  BlockState state = MC.level.getBlockState(this.blockPos.set(blockX, blockY, blockZ));
                  if (state.canOcclude()) {
                     int mask = this.shapeMasks.computeIfAbsent(state, SurfaceOcclusionGrid::computeOctantMask);

                     for (int octant = 0; octant < 8; octant++) {
                        if ((mask & 1 << octant) != 0) {
                           int gridX = (blockX - windowOriginX) * 2 + (octant & 1);
                           int gridY = (blockY - windowOriginY) * 2 + (octant >> 1 & 1);
                           int gridZ = (blockZ - windowOriginZ) * 2 + (octant >> 2 & 1);
                           int bitIndex = gridX + gridY * 32 + gridZ * 1024;
                           this.occupancy[bitIndex >> 5] = this.occupancy[bitIndex >> 5] | 1 << (bitIndex & 31);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   float getRelativeOriginY(Vec3 camera) {
      return (float)((double)this.originY - camera.y);
   }

   void clear() {
      this.cachedTick = Long.MIN_VALUE;
      this.shapeMasks.clear();
      Arrays.fill(this.occupancy, 0);
   }

   int[] getPackedOccupancy() {
      return this.occupancy;
   }

   private static int computeOctantMask(BlockState state) {
      int[] mask = new int[]{0};
      state.getOcclusionShape().forAllBoxes((var1x, var3, var5, var7, var9, var11) -> {
         for (int octant = 0; octant < 8; octant++) {
            double sampleX = 0.25 + (double)(octant & 1) * 0.5;
            double sampleY = 0.25 + (double)(octant >> 1 & 1) * 0.5;
            double sampleZ = 0.25 + (double)(octant >> 2 & 1) * 0.5;
            if (sampleX >= var1x && sampleX < var7 && sampleY >= var3 && sampleY < var9 && sampleZ >= var5 && sampleZ < var11) {
               mask[0] |= 1 << octant;
            }
         }
      });
      return mask[0];
   }

   float getRelativeOriginX(Vec3 camera) {
      return (float)((double)this.originX - camera.x);
   }
}
