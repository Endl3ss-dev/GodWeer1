package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Optional;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
public final class FishingWorldAdapter implements FishingWaterSearch.WorldAccess {
   private static final WeakHashMap<BotClientWorld, FishingWorldAdapter.LandingKey> Н = new WeakHashMap<>();
   private final BotClientWorld botClientWorld;
   private static final double хЛк = 0.01;
   private static final double хЛ3 = 0.3;
   private static final double хЛ衣 = 0.3;
   private static final double хЛХ = 0.3;
   private static final double хЛ1 = 1.8;
   private static final double хЛн = 0.3;
   private static final double хЛ_ = 0.2;
   private static final double хЛ0 = 0.125;
   private static final double хЛу = 0.4;
   private static final double хЛI = 0.3;
   private static final double хЛы = 1.5;
   private static final double хЛш = 1.5;
   private static final double хЛц = 2.25;
   private static final long хOЕ = 10000L;

   @Override
   public FishingWaterSearch.WaterCell ы(Vec3 var1, Vec3 var2) {
      if (this.botClientWorld.level.hasChunkAt(BlockPos.containing(var1)) && this.botClientWorld.level.hasChunkAt(BlockPos.containing(var2))) {
         BlockHitResult var3 = this.botClientWorld.level.clip(new ClipContext(var1, var2, Block.COLLIDER, Fluid.ANY, this.botClientWorld.player));
         Vec3 sx = var3.getType() == Type.MISS ? var2 : var3.getLocation();
         if (!this.botClientWorld.level.noCollision(this.botClientWorld.player, new AABB(var1, sx).inflate(0.125))) {
            return new FishingWaterSearch.WaterCell(var1, null);
         } else {
            double sxx = var3.getType() == Type.MISS ? Double.POSITIVE_INFINITY : var1.distanceToSqr(var3.getLocation());

            for (Entity sxxx : this.botClientWorld
               .level
               .getEntities(
                  this.botClientWorld.player,
                  new AABB(var1, var2).inflate(0.4),
                  var1x -> var1x.isAlive()
                        && (var1x instanceof Player || var1x instanceof FishingHook var2x && var2x.getPlayerOwner() != this.botClientWorld.player)
               )) {
               Optional<Vec3> sxxxx = sxxx.getBoundingBox().inflate(0.3).clip(var1, var2);
               if (sxxxx.isPresent() && var1.distanceToSqr(sxxxx.get()) <= sxx) {
                  return new FishingWaterSearch.WaterCell(sxxxx.get(), null);
               }
            }

            return var3.getType() == Type.MISS
               ? null
               : new FishingWaterSearch.WaterCell(var3.getLocation(), this.Ь(var3.getBlockPos()) ? var3.getBlockPos() : null);
         }
      } else {
         return new FishingWaterSearch.WaterCell(var1, null);
      }
   }

   @Override
   public boolean Ъ(Vec3 var1) {
      AABB var2 = new AABB(var1, var1).inflate(1.5, 1.0, 1.5);
      if (!this.botClientWorld.level.getEntities(this.botClientWorld.player, var2, var1x -> {
         if (var1x instanceof FishingHook var2x && !var2x.isRemoved() && var2x.getPlayerOwner() != this.botClientWorld.player) {
            return true;
         }

         return false;
      }).isEmpty()) {
         return false;
      } else {
         long var3 = System.currentTimeMillis();
         Н.entrySet().removeIf(var2x -> var3 - var2x.getValue().touched > 10000L || var2x.getKey().session.isClosed());

         for (Entry var6 : Н.entrySet()) {
            FishingWorldAdapter.LandingKey var7 = (FishingWorldAdapter.LandingKey)var6.getValue();
            if (var6.getKey() != this.botClientWorld
               && var7.server.equals(this.botClientWorld.session.address())
               && var7.dimension.equals(this.botClientWorld.level.dimension())
               && var7.landing.distanceToSqr(var1) < 2.25) {
               return false;
            }
         }

         return true;
      }
   }

   void п(Vec3 var1) {
      Н.put(
         this.botClientWorld,
         new FishingWorldAdapter.LandingKey(this.botClientWorld.session.address(), this.botClientWorld.level.dimension(), var1, System.currentTimeMillis())
      );
   }

   @Override
   public boolean Ь(BlockPos var1) {
      return this.Б(var1) && this.б(var1.below());
   }

   @Override
   public boolean Б(BlockPos var1) {
      return this.б(var1) && !this.botClientWorld.level.getFluidState(var1.above()).is(FluidTags.WATER);
   }

   @Override
   public boolean р(Vec3 var1) {
      Vec3 var2 = this.А(new Vec3(var1.x, (double)SupportSurfaceGeometry.supportBlock(var1).getY(), var1.z));
      return var2 != null && Math.abs(var2.y - var1.y) < 0.01;
   }

   private boolean б(BlockPos var1) {
      return this.botClientWorld.level.hasChunkAt(var1)
         && this.botClientWorld.level.getFluidState(var1).is(FluidTags.WATER)
         && this.botClientWorld.level.getBlockState(var1).getCollisionShape(this.botClientWorld.level, var1).isEmpty();
   }

   FishingWorldAdapter(BotClientWorld botClientWorld) {
      this.botClientWorld = botClientWorld;
   }

   boolean З(FishingHook var1) {
      BlockPos var2 = var1.blockPosition();
      if (!this.б(var2)) {
         if (!var1.isInWater()) {
            return false;
         }

         var2 = var2.below();
      }

      if (!this.б(var2)) {
         return false;
      } else {
         while (this.б(var2.above()) && var2.getY() < this.botClientWorld.level.getMaxY()) {
            var2 = var2.above();
         }

         return this.Ь(var2) && this.Ъ(var1.position());
      }
   }

   @Override
   public BlockPos А(int var1, int var2) {
      BlockPos var3 = new BlockPos(var1, this.botClientWorld.player.blockPosition().getY(), var2);
      if (!this.botClientWorld.level.hasChunkAt(var3)) {
         return null;
      } else {
         int var4 = this.botClientWorld.level.getHeight(Types.WORLD_SURFACE, var1, var2) - 1;
         BlockPos var5 = new BlockPos(var1, var4, var2);
         if (this.Б(var5)) {
            return var5;
         } else {
            int var6 = this.botClientWorld.player.blockPosition().getY();

            for (int var7 = 0; var7 <= 12; var7++) {
               BlockPos var8 = new BlockPos(var1, var6 - var7, var2);
               if (this.Б(var8)) {
                  return var8;
               }

               if (var7 != 0) {
                  BlockPos var9 = new BlockPos(var1, var6 + var7, var2);
                  if (this.Б(var9)) {
                     return var9;
                  }
               }
            }

            return null;
         }
      }
   }

   void 弟ц() {
      Н.remove(this.botClientWorld);
   }

   @Override
   public Vec3 А(Vec3 var1) {
      BlockPos var2 = BlockPos.containing(var1);
      if (this.botClientWorld.level.hasChunkAt(var2)
         && this.botClientWorld.level.getFluidState(var2).isEmpty()
         && this.botClientWorld.level.getFluidState(var2.above()).isEmpty()) {
         BlockState var3 = this.botClientWorld.level.getBlockState(var2.below());
         if (!var3.getCollisionShape(this.botClientWorld.level, var2.below()).isEmpty()
            && !var3.is(Blocks.MAGMA_BLOCK)
            && !var3.is(Blocks.CAMPFIRE)
            && !var3.is(Blocks.SOUL_CAMPFIRE)
            && !var3.is(Blocks.CACTUS)) {
            Vec3 var4 = SupportSurfaceGeometry.projectOnShape(var1, var3.getCollisionShape(this.botClientWorld.level, var2.below()));
            if (var4 == null) {
               return null;
            } else {
               AABB var5 = new AABB(var4.x - 0.3, var4.y, var4.z - 0.3, var4.x + 0.3, var4.y + 1.8, var4.z + 0.3);
               return this.botClientWorld.level.noCollision(this.botClientWorld.player, var5)
                     && this.botClientWorld
                        .level
                        .getEntities(this.botClientWorld.player, var5.inflate(0.2), var0 -> var0 instanceof Player && var0.isAlive())
                        .isEmpty()
                  ? var4
                  : null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   @Override
   public boolean п(BlockPos var1) {
      return this.А(Vec3.atBottomCenterOf(var1)) != null;
   }

   private static record LandingKey(String server, Object dimension, Vec3 landing, long touched) {
   }
}
