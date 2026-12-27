package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.world.phys.Vec3;
public final class FishingWaterSearch {
   private static final double НЙТ = 100.0;
   private static final double НЙЧ = 0.16;
   private static final double НЙв = 0.16;
   private static final long НЙж = 12L;
   private static final float НЙщ = 75.0F;
   private static final float НЙ7 = 65.0F;
   private static final float НЙl = 55.0F;
   private static final float НЙо = 45.0F;
   private static final float НЙЪ = 35.0F;
   private static final float НЙй = 25.0F;
   private static final float НЙЯ = 15.0F;
   private static final float НЙЦ = 5.0F;
   private static final float НЙ4 = -5.0F;
   private static final float НЙя = -15.0F;
   private static final float НЙ5 = -25.0F;
   private static final float НЙэ = -35.0F;
   private static final float НЙ2 = -45.0F;
   private static final float НЙ6 = -55.0F;
   private static final double НЙ8 = 0.0103365;
   private static final double НЙю = Math.PI;
   private static final double НЙм = -5.0;
   private static final double НЙь = 5.0;
   private static final double НЙи = 0.6;
   private static final double НЙе = 0.5;
   private static final double НЙМ = 0.3;
   private static final double НЙч = 0.3;
   private static final double НЙп = -0.03;
   private static final double НЙЫ = 0.92;
   private static final double НЙ诶 = 0.25;
   private static final double НЙБ = 144.0;

   private static Vec3 Н(
      FishingWaterSearch.WorldAccess var0,
      Vec3 var1,
      double var2,
      float var4,
      float var5,
      double var6,
      double var8,
      double var10,
      FishingWaterSearch.WaterArea var12
   ) {
      double var13 = -Math.toRadians((double)var4) - Math.PI;
      double sx = Math.sin(var13);
      double sxx = Math.cos(var13);
      double sxxx = -Math.cos(-Math.toRadians((double)var5));
      Vec3 sxxxx = new Vec3(-sx, Math.clamp(-Math.sin(-Math.toRadians((double)var5)) / sxxx, -5.0, 5.0), -sxx);
      double sxxxxx = 0.6 / sxxxx.length() + 0.5;
      Vec3 sxxxxxx = sxxxx.multiply(sxxxxx + var6, sxxxxx + var8, sxxxxx + var10);
      Vec3 sxxxxxxx = new Vec3(var1.x - sx * 0.3, var1.y + var2, var1.z - sxx * 0.3);

      for (int sxxxxxxxx = 0; sxxxxxxxx < 80; sxxxxxxxx++) {
         sxxxxxx = sxxxxxx.add(0.0, -0.03, 0.0);
         Vec3 sxxxxxxxxx = sxxxxxxx.add(sxxxxxx);
         FishingWaterSearch.WaterCell sxxxxxxxxxx = var0.ы(sxxxxxxx, sxxxxxxxxx);
         if (sxxxxxxxxxx != null) {
            return sxxxxxxxxxx.water != null && var12.cells.contains(sxxxxxxxxxx.water) && var0.Ь(sxxxxxxxxxx.water) && var0.Ъ(sxxxxxxxxxx.position)
               ? sxxxxxxxxxx.position
               : null;
         }

         sxxxxxxx = sxxxxxxxxx;
         sxxxxxx = sxxxxxx.scale(0.92);
      }

      return null;
   }

   static FishingWaterSearch.CastSolution Н(FishingWaterSearch.WorldAccess var0, Vec3 var1, double var2, FishingWaterSearch.WaterArea var4) {
      HashMap var5 = new HashMap();

      for (BlockPos var8 : var4.deep.stream().filter(var1x -> var0.Ь(var1x)).filter(var1xx -> {
         double var2x = Vec3.atCenterOf(var1xx).subtract(var1).horizontalDistanceSqr();
         return var2x >= 0.25 && var2x <= 144.0;
      }).sorted(Comparator.comparingDouble(var1xx -> Vec3.atCenterOf(var1xx).distanceToSqr(var1))).limit(12L).toList()) {
         Vec3 var9 = Vec3.atCenterOf(var8).subtract(var1);
         float var10 = (float)Math.toDegrees(Math.atan2(-var9.x, var9.z));

         for (float var14 : new float[]{75.0F, 65.0F, 55.0F, 45.0F, 35.0F, 25.0F, 15.0F, 5.0F, -5.0F, -15.0F, -25.0F, -35.0F, -45.0F, -55.0F}) {
            Vec3 var15 = Н(var0, var1, var2, var10, var14, 0.0, 0.0, 0.0, var4);
            if (var15 != null && Н(var0, BlockPos.containing(var15), var5)) {
               boolean var16 = true;

               for (int var17 = 0; var17 < 8; var17++) {
                  double var18 = 0.0103365;
                  if (Н(
                        var0,
                        var1,
                        var2,
                        var10,
                        var14,
                        (var17 & 1) == 0 ? -var18 : var18,
                        (var17 & 2) == 0 ? -var18 : var18,
                        (var17 & 4) == 0 ? -var18 : var18,
                        var4
                     )
                     == null) {
                     var16 = false;
                     break;
                  }
               }

               if (var16) {
                  return new FishingWaterSearch.CastSolution(var10, var14, var15);
               }
            }
         }
      }

      return null;
   }

   private static boolean Н(FishingWaterSearch.WorldAccess var0, BlockPos var1, Map<BlockPos, Boolean> var2) {
      if (var2.containsKey(var1)) {
         return var2.get(var1);
      } else if (!var0.Б(var1)) {
         return false;
      } else {
         HashSet<BlockPos> var3 = new HashSet<>();
         ArrayDeque var4 = new ArrayDeque();
         var3.add(var1);
         var4.add(var1);

         while (!var4.isEmpty()) {
            BlockPos var5 = (BlockPos)var4.removeFirst();

            for (Direction var7 : Plane.HORIZONTAL) {
               for (int var8 = -1; var8 <= 1; var8++) {
                  BlockPos var9 = var5.relative(var7).offset(0, var8, 0);
                  if (!var3.contains(var9) && var0.Б(var9) && (var8 == 0 || var8 < 0 && var0.Ь(var5) || var8 > 0 && var0.Ь(var9))) {
                     var3.add(var9);
                     var4.add(var9);
                     if (var3.size() >= 64) {
                        for (BlockPos var11 : var3) {
                           var2.put(var11, true);
                        }

                        return true;
                     }
                  }
               }
            }
         }

         for (BlockPos var13 : var3) {
            var2.put(var13, false);
         }

         return false;
      }
   }

   static Vec3 Н(FishingWaterSearch.WorldAccess var0, FishingWaterSearch.WaterArea var1, BlockPos var2) {
      Vec3 var3 = Vec3.atBottomCenterOf(var2);

      for (Direction var5 : Plane.HORIZONTAL) {
         BlockPos var6 = var2.relative(var5);
         boolean var7 = false;

         for (int var8 = 0; var8 <= 3; var8++) {
            if (var1.cells.contains(var6.below(var8)) && var0.Б(var6.below(var8))) {
               var7 = true;
            }
         }

         if (var7) {
            Vec3 var10 = var3.add((double)var5.getStepX() * 0.16, 0.0, (double)var5.getStepZ() * 0.16);
            Vec3 var9 = var0.А(var10);
            if (var9 != null) {
               return var9;
            }
         }
      }

      return var0.А(var3);
   }

   static boolean Н(Vec3 var0, Vec3 var1) {
      return var0 != null && var0.distanceToSqr(var1) > 100.0;
   }

   static record CastSolution(float yaw, float pitch, Vec3 landing) {
   }

   static final class SearchBudget {
      private long З4;
      private boolean Н7;
      private long Зя;
      private static final long а1ч = 60000L;

      void В(long var1) {
         this.Зя = 0L;
         this.щ(var1, false);
      }

      void Ж诶() {
         this.З4 = 0L;
         this.Н7 = false;
         this.Зя = 0L;
      }

      boolean щ(long var1, boolean var3) {
         if (this.З4 != 0L && this.Н7 && var3) {
            this.Зя = this.Зя + Math.max(0L, var1 - this.З4);
         }

         this.З4 = var1;
         this.Н7 = var3;
         return this.Зя >= 60000L;
      }
   }

   static record WaterArea(Set<BlockPos> cells, List<BlockPos> deep, List<BlockPos> banks, int width, int length) {
   }

   static record WaterCell(Vec3 position, BlockPos water) {
   }

   static final class WaterScanQueue {
      private final FishingWaterSearch.WorldAccess З;
      private final BlockPos М;
      private final int А7;
      private final List<BlockPos> НЦ = new ArrayList<>();
      private final Set<BlockPos> ЕЪ = new HashSet<>();
      private final ArrayDeque<BlockPos> Й = new ArrayDeque<>();
      private final Set<BlockPos> Ей = new HashSet<>();
      private final List<FishingWaterSearch.WaterArea> Н4 = new ArrayList<>();
      private final List<FishingWaterSearch.WaterArea> Ня = new ArrayList<>();
      private int Аl;
      private static final int хнщ = Integer.MAX_VALUE;
      private static final int хн7 = Integer.MAX_VALUE;
      private static final int хнl = Integer.MIN_VALUE;
      private static final int хно = Integer.MIN_VALUE;

      private void КЯ() {
         if (!this.Ей.isEmpty()) {
            List var1 = new ArrayList();
            Set<BlockPos> sx = new HashSet<>();
            int sxx = Integer.MAX_VALUE;
            int sxxx = Integer.MAX_VALUE;
            int sxxxx = Integer.MIN_VALUE;
            int sxxxxx = Integer.MIN_VALUE;

            for (BlockPos sxxxxxx : this.Ей) {
               sxx = Math.min(sxx, sxxxxxx.getX());
               sxxxx = Math.max(sxxxx, sxxxxxx.getX());
               sxxx = Math.min(sxxx, sxxxxxx.getZ());
               sxxxxx = Math.max(sxxxxx, sxxxxxx.getZ());
               if (this.З.Ь(sxxxxxx)) {
                  var1.add(sxxxxxx);
               }

               for (Direction sxxxxxxx : Plane.HORIZONTAL) {
                  BlockPos sxxxxxxxx = sxxxxxx.relative(sxxxxxxx);
                  if (!this.Ей.contains(sxxxxxxxx)) {
                     for (int sxxxxxxxxx = 0; sxxxxxxxxx <= 3; sxxxxxxxxx++) {
                        if (this.З.п(sxxxxxxxx.above(sxxxxxxxxx))) {
                           sx.add(sxxxxxxxx.above(sxxxxxxxxx));
                        }
                     }
                  }
               }
            }

            List<BlockPos> sxxxxxx = sx.stream().sorted(Comparator.comparingDouble(var1x -> var1x.distSqr(this.М))).toList();
            FishingWaterSearch.WaterArea sxxxxxxxx = new FishingWaterSearch.WaterArea(
               Set.copyOf(this.Ей), List.copyOf(var1), sxxxxxx, sxxxx - sxx + 1, sxxxxx - sxxx + 1
            );
            this.Ня.add(sxxxxxxxx);
            if (this.Ей.size() >= 64 && !var1.isEmpty() && !sx.isEmpty()) {
               this.Н4.add(sxxxxxxxx);
            }
         }

         this.Ей.clear();
      }

      List<FishingWaterSearch.WaterArea> Хй() {
         return List.copyOf(this.Н4);
      }

      List<FishingWaterSearch.WaterArea> Х1() {
         return List.copyOf(this.Ня);
      }

      WaterScanQueue(FishingWaterSearch.WorldAccess var1, BlockPos var2, int var3) {
         this.З = var1;
         this.М = var2;
         this.А7 = var3;

         for (int var4 = -var3; var4 <= var3; var4++) {
            for (int var5 = -var3; var5 <= var3; var5++) {
               this.НЦ.add(var2.offset(var4, 0, var5));
            }
         }

         this.НЦ.sort(Comparator.comparingDouble(var1x -> var1x.distSqr(var2)));
      }

      void Х7(int var1) {
         while (var1-- > 0) {
            if (this.Й.isEmpty()) {
               if (this.Аl == this.НЦ.size()) {
                  return;
               }

               BlockPos var7 = this.НЦ.get(this.Аl++);
               BlockPos var8 = this.З.А(var7.getX(), var7.getZ());
               if (var8 != null && this.ЕЪ.add(var8)) {
                  this.Й.add(var8);
               }
            } else {
               BlockPos var2 = this.Й.removeFirst();
               this.Ей.add(var2);

               for (Direction var4 : Plane.HORIZONTAL) {
                  for (int var5 = -1; var5 <= 1; var5++) {
                     BlockPos var6 = var2.relative(var4).offset(0, var5, 0);
                     if (Math.abs(var6.getX() - this.М.getX()) <= this.А7
                        && Math.abs(var6.getZ() - this.М.getZ()) <= this.А7
                        && !this.ЕЪ.contains(var6)
                        && this.З.Б(var6)
                        && (var5 == 0 || var5 < 0 && this.З.Ь(var2) || var5 > 0 && this.З.Ь(var6))) {
                        this.ЕЪ.add(var6);
                        this.Й.add(var6);
                     }
                  }
               }

               if (this.Й.isEmpty()) {
                  this.КЯ();
               }
            }
         }
      }

      boolean е_() {
         return this.Аl == this.НЦ.size() && this.Й.isEmpty();
      }
   }

   interface WorldAccess {
      boolean п(BlockPos var1);

      boolean Ъ(Vec3 var1);

      FishingWaterSearch.WaterCell ы(Vec3 var1, Vec3 var2);

      BlockPos А(int var1, int var2);

      default boolean р(Vec3 var1) {
         return this.п(BlockPos.containing(var1));
      }

      default Vec3 А(Vec3 var1) {
         return this.р(var1) ? var1 : null;
      }

      boolean Ь(BlockPos var1);

      boolean Б(BlockPos var1);
   }
}
