package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
public final class TeleportSurfaceProbe {
   static final int аА = 65;
   static final double ЗЛ = 0.0;
   private static final int аг = 0;
   private static final double ЗO = 0.0;
   private static final double ЗТ = 0.0;
   private static final double ЗЧ = 0.0;
   private static final double Зв = 0.0;
   private static final double хЩХ = 0.5;
   private static final double хЩ1 = 1.0E-7;
   private static final double хЩн = 1.0E-7;
   private static final double хЩ_ = 65.0;
   private static final double хЩ0 = 1.0E-7;
   private static final double хЩу = Double.MAX_VALUE;
   private static final double хЩI = 0.25;
   private static final double хЩы = 0.29;
   private static final double хЩш = 0.29;
   private static final double хЩц = 0.29;
   private static final double хаЕ = 1.8;
   private static final double хаЗ = 0.29;
   private static final double хаН = 0.29;
   private static final double хаЩ = 0.29;
   private static final double хаа = 0.29;
   private static final double хас = 1.8;
   private static final double хах = 0.29;
   private static final double ха必 = 65.0000001;

   private boolean я(double var1, double var3, double var5, double var7) {
      return Math.hypot(var5 - var1, var7 - var3) <= 65.0000001;
   }

   double method_5f(int var1) {
      return (double)var1 + 0.5;
   }

   TeleportSurfaceProbe.SurfaceSample method_44f__gDxYuZV9yzDJJW86_VJK9MpHRtRumwiwv_1kopah8(ClientLevel var1, int var2, int var3) {
      int var4 = Math.min(var1.getHeight(Types.WORLD_SURFACE, var2, var3) - 1, var1.getMaxY());
      boolean var5 = false;

      for (int var6 = var4; var6 >= var1.getMinY(); var6--) {
         BlockPos var7 = new BlockPos(var2, var6, var3);
         BlockState var8 = var1.getBlockState(var7);
         if (var8.getFluidState().is(FluidTags.WATER)) {
            var5 = true;
         }

         if (!var8.getCollisionShape(var1, var7).isEmpty()) {
            return new TeleportSurfaceProbe.SurfaceSample(var6, var5);
         }
      }

      return null;
   }

   TeleportSurfaceProbe.SurfaceColumn я(ClientLevel var1, LocalPlayer var2, double var3, double var5, int var7, int var8) {
      double var9 = this.method_5f(var7);
      double var11 = this.method_5f(var8);
      double var13 = var9 - var3;
      double var15 = var11 - var5;
      double var17 = Math.hypot(var13, var15);
      if (var17 <= 1.0E-7) {
         return null;
      } else {
         for (double var19 = Math.min(var17, 65.0); var19 > 1.0E-7; var19 -= Math.min(1.0, var19)) {
            double var21 = var19 / var17;
            double var23 = var3 + var13 * var21;
            double var25 = var5 + var15 * var21;
            TeleportSurfaceProbe.SurfaceColumn var27 = this.я(var1, var2, var3, var5, var23, var25, var9, var11);
            if (var27 != null) {
               return var27;
            }
         }

         return null;
      }
   }

   private boolean я(ClientLevel var1, double var2, double var4) {
      int var6 = (int)Math.floor(var2) >> 4;
      int var7 = (int)Math.floor(var4) >> 4;
      return var1.getChunkSource().getChunk(var6, var7, ChunkStatus.FULL, false) != null;
   }

   private boolean з(ClientLevel var1, LocalPlayer var2, double var3, double var5, double var7) {
      AABB var9 = new AABB(var3 - 0.29, var5, var7 - 0.29, var3 + 0.29, var5 + 1.8, var7 + 0.29);
      return var1.noCollision(var2, var9);
   }

   boolean я(double var1, double var3, int var5, int var6) {
      return Math.hypot(this.method_5f(var5) - var1, this.method_5f(var6) - var3) <= 1.0E-7;
   }

   private boolean я(ClientLevel var1, LocalPlayer var2, double var3, double var5, double var7) {
      AABB var9 = new AABB(var3 - 0.29, var5 + 1.0, var7 - 0.29, var3 + 0.29, var5 + 1.8, var7 + 0.29);
      return var1.noCollision(var2, var9);
   }

   private TeleportSurfaceProbe.SurfaceColumn я(
      ClientLevel var1, LocalPlayer var2, double var3, double var5, double var7, double var9, double var11, double var13
   ) {
      int var15 = (int)Math.floor(var7);
      int var16 = (int)Math.floor(var9);
      double var17 = Math.hypot(var11 - var3, var13 - var5);
      TeleportSurfaceProbe.SurfaceColumn var19 = null;
      double var20 = Double.MAX_VALUE;

      for (int var22 = -1; var22 <= 1; var22++) {
         for (int var23 = -1; var23 <= 1; var23++) {
            int var24 = var15 + var22;
            int var25 = var16 + var23;
            double var26 = this.method_5f(var24);
            double var28 = this.method_5f(var25);
            if (this.я(var3, var5, var26, var28)) {
               double var30 = Math.hypot(var11 - var26, var13 - var28);
               if (!(var30 > var17 - 0.25) && this.я(var1, var26, var28)) {
                  TeleportSurfaceProbe.SurfaceSample var32 = this.method_44f__gDxYuZV9yzDJJW86_VJK9MpHRtRumwiwv_1kopah8(var1, var24, var25);
                  if (var32 != null && this.я(var1, var2, var26, (double)var32.y(), var28) && this.з(var1, var2, var26, (double)var32.y() + 1.0, var28)) {
                     double var33 = var26 - var7;
                     double var35 = var28 - var9;
                     double var37 = var33 * var33 + var35 * var35;
                     if (var37 < var20) {
                        var20 = var37;
                        var19 = new TeleportSurfaceProbe.SurfaceColumn(var26, var28, var32);
                     }
                  }
               }
            }
         }
      }

      return var19;
   }

   boolean method_44f__boolean(ClientLevel var1, int var2, int var3) {
      return var1.getChunkSource().getChunk(var2 >> 4, var3 >> 4, ChunkStatus.FULL, false) != null;
   }

   static record SurfaceColumn(double x, double z, TeleportSurfaceProbe.SurfaceSample surface) {
   }

   static record SurfaceSample(int y, boolean underwater) {
   }
}
