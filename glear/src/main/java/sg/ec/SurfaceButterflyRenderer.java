package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class SurfaceButterflyRenderer implements MinecraftAccess {
   private static final String фГ = "surface_butterfly";
   private static final int л5 = 0;
   private static final int лэ = 0;
   private static final int л2 = 0;
   private static final String аай = new String("dimasik/surface_butterfly");
   private final RenderPipeline З必;
   private final List<SurfaceButterflyRenderer.ButterflyParticle> ЗП = new ArrayList<>();
   private final Random Р = new Random();
   private final MutableBlockPos Н = new MutableBlockPos();
   private final FrustumIntersection З = new FrustumIntersection();
   private final Matrix4f field_37 = new Matrix4f();
   private final Vector3f П = new Vector3f();
   private final Vector3f ф = new Vector3f();
   private ClientLevel field_34;
   private Vec3 ЕЕ;
   private GpuBuffer field_32;
   private int л6;
   private int л8;
   private int лю;
   private static final String ааЯ = new String("surface_particle");
   private static final String ааЦ = new String("surface_butterfly");
   private static final String асВ = new String("surface_butterfly");
   private static final float аа4 = 4.0F;
   private static final float аая = 72.0F;
   private static final float аа5 = 64.0F;
   private static final double ааэ = 2.0;
   private static final double аа2 = 2.0;
   private static final double аа6 = 2.0;
   private static final double аа8 = 0.12;
   private static final double ааю = 0.76;
   private static final double аам = 0.12;
   private static final double ааь = 0.76;
   private static final double ааи = 0.12;
   private static final double аае = 0.76;
   private static final double ааМ = 0.025;
   private static final double аач = 0.35;
   private static final double аап = Math.PI;
   private static final double ааЫ = 2.0;
   private static final float аа诶 = 0.13F;
   private static final float ааБ = 0.1F;
   private static final float аа西 = 180.0F;
   private static final float ааК = 0.75F;
   private static final float аа弟 = 0.5F;
   private static final float ааО = (float) (Math.PI * 2);
   private static final double ааВ = 0.17;
   private static final double ааЬ = 0.5;
   private static final double ааУ = Math.PI;
   private static final double ааб = 0.12;
   private static final double ааС = 0.075;
   private static final double аад = 0.55;
   private static final double ааИ = 0.06;
   private static final float аа9 = 14.0F;
   private static final float аак = 22.0F;
   private static final float аа3 = 12.0F;
   private static final double аа衣 = 2.0;
   private static final double ааХ = 0.2;
   private static final double аа1 = 0.6;
   private static final float аан = 0.005F;
   private static final float аа_ = 3.0F;
   private static final float аа0 = 0.5F;
   private static final float аау = 0.5F;
   private static final float ааI = 255.0F;
   private static final float ааы = 255.0F;
   private static final float ааш = 255.0F;
   private static final float аац = 0.25F;
   private static final float асЕ = 0.7F;
   private static final float асЗ = 0.5F;
   private static final float асН = 0.5F;
   private static final float асЩ = 0.6F;
   private static final double аса = 0.82;
   private static final float асс = 0.5F;
   private static final float асх = 0.5F;
   private static final float ас必 = 0.22F;
   private static final float асП = 0.28F;
   private static final float асф = 0.72F;
   private static final double асл = 1.9;
   private static final double асД = 1.9;
   private static final float асШ = 4.0F;
   private static final float асР = 5.0F;
   private static final float асз = 0.2F;
   private static final float аср = 0.18F;
   private static final double асГ = 0.004;
   private static final double аст = 0.085;
   private static final double асА = 0.65;
   private static final float асг = 3.0F;
   private static final float асЖ = 0.01F;
   private static final float асЭ = 0.18F;
   private static final float асЙ = 1.7F;
   private static final float асФ = 6.0F;
   private static final float асЮ = -1.25F;
   private static final float асъ = 2.5F;
   private static final float асЛ = (float) Math.PI;
   private static final float асO = 2.17F;
   private static final float асТ = 1.43F;
   private static final float асЧ = 0.7F;
   private static final double асв = 0.3;
   private static final double асж = 0.18;
   private static final double асщ = 1.12;
   private static final double ас7 = 0.12;
   private static final double асl = 0.2;
   private static final double асо = 0.16;
   private static final float асЪ = 1.9F;
   private static final float асй = 0.12F;
   private static final float асЯ = 0.88F;
   private static final double асЦ = 0.12;
   private static final double ас4 = 0.45;
   private static final double ася = 0.24;
   private static final double ас5 = 0.45;
   private static final double асэ = 0.24;
   private static final double ас2 = 0.45;
   private static final double ас6 = 0.24;
   private static final double ас8 = 0.22;
   private static final double асю = 0.4;
   private static final double асм = 0.22;
   private static final double ась = 0.4;
   private static final double аси = 0.22;
   private static final double асе = 0.4;
   private static final double асМ = 0.09;
   private static final float асч = 0.7F;
   private static final float асп = 0.4F;
   private static final double асЫ = 0.07;
   private static final float ас诶 = 0.4F;
   private static final double асБ = 1.0E-12;
   private static final float ас西 = 6.0F;
   private static final float асК = 6.0F;
   private static final float ас弟 = 7.0F;
   private static final float асО = 7.0F;
   private static final String асЬ = new String("surface_butterfly");
   private static final Direction[] а = Direction.values();

   private boolean ф(Vec3 observerPosition, float maxDistance) {
      int blockX = Mth.floor(observerPosition.x + (this.Р.nextDouble() * 2.0 - 1.0) * (double)maxDistance);
      int blockY = Mth.floor(observerPosition.y + (this.Р.nextDouble() * 2.0 - 1.0) * (double)maxDistance);
      int blockZ = Mth.floor(observerPosition.z + (this.Р.nextDouble() * 2.0 - 1.0) * (double)maxDistance);
      this.Н.set(blockX, blockY, blockZ);
      if (!this.field_34.hasChunkAt(this.Н)) {
         return false;
      } else {
         BlockState blockState = this.field_34.getBlockState(this.Н);
         if (blockState.isAir()) {
            return false;
         } else {
            VoxelShape shape = blockState.getShape(this.field_34, this.Н);
            if (shape.isEmpty()) {
               return false;
            } else {
               List<AABB> boxes = shape.toAabbs();
               AABB box = boxes.get(this.Р.nextInt(boxes.size()));
               Direction face = а[this.лю++ % а.length];
               Vec3 normal = new Vec3((double)face.getStepX(), (double)face.getStepY(), (double)face.getStepZ());
               double offsetX = Mth.lerp(0.12 + this.Р.nextDouble() * 0.76, box.minX, box.maxX);
               double offsetY = Mth.lerp(0.12 + this.Р.nextDouble() * 0.76, box.minY, box.maxY);
               double offsetZ = Mth.lerp(0.12 + this.Р.nextDouble() * 0.76, box.minZ, box.maxZ);
               switch (face) {
                  case DOWN:
                     offsetY = box.minY;
                     break;
                  case UP:
                     offsetY = box.maxY;
                     break;
                  case NORTH:
                     offsetZ = box.minZ;
                     break;
                  case SOUTH:
                     offsetZ = box.maxZ;
                     break;
                  case WEST:
                     offsetX = box.minX;
                     break;
                  case EAST:
                     offsetX = box.maxX;
               }

               Vec3 position = new Vec3((double)blockX + offsetX, (double)blockY + offsetY, (double)blockZ + offsetZ);
               if (!(position.distanceToSqr(observerPosition) > (double)(maxDistance * maxDistance))
                  && !this.诶(position.add(normal.scale(0.025)))
                  && !this.诶(position.add(normal.scale(0.35)))) {
                  Vec3 referenceAxis = face.getAxis() == Axis.Y ? new Vec3(1.0, 0.0, 0.0) : new Vec3(0.0, 1.0, 0.0);
                  Vec3 perpendicular = normal.cross(referenceAxis);
                  double angle = this.Р.nextDouble() * Math.PI * 2.0;
                  Vec3 tangent = referenceAxis.scale(Math.cos(angle)).add(perpendicular.scale(Math.sin(angle)));
                  Vec3 bitangent = normal.cross(tangent);
                  float scale = 0.13F + this.Р.nextFloat() * 0.1F;
                  this.ЗП
                     .add(
                        new SurfaceButterflyRenderer.ButterflyParticle(
                           this.Н.immutable(),
                           blockState,
                           position,
                           normal,
                           tangent,
                           bitangent,
                           this.л8,
                           Math.round(180.0F * (0.75F + this.Р.nextFloat() * 0.5F)),
                           scale,
                           this.Р.nextFloat() * (float) (Math.PI * 2)
                        )
                     );
                  return true;
               } else {
                  return false;
               }
            }
         }
      }
   }

   private void ф(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, float var6, float var7, float var8, float var9, float var10, float var11) {
      this.ф(var1, var2, var3.subtract(var4).subtract(var5), var6, 0.0F, var8, var9, var10, var11);
      this.ф(var1, var2, var3.subtract(var4).add(var5), var6, 1.0F, var8, var9, var10, var11);
      this.ф(var1, var2, var3.add(var4).add(var5), var7, 1.0F, var8, var9, var10, var11);
      this.ф(var1, var2, var3.add(var4).subtract(var5), var7, 0.0F, var8, var9, var10, var11);
   }

   private void ф(BufferBuilder var1, Matrix4f var2, Vec3 var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.ф(var1, var2, var3.x, var3.y, var3.z, var4, var5, var6, var7, var8, var9);
   }

   public void reset() {
      this.ЗП.clear();
      this.field_34 = null;
      this.ЕЕ = null;
      this.л8 = 0;
      if (this.field_32 != null) {
         this.field_32.close();
         this.field_32 = null;
      }

      this.л6 = 0;
   }

   public void tick(float var1, float var2) {
      if (MC.level != null && MC.player != null) {
         Vec3 var3 = MC.gameRenderer.mainCamera().position();
         if (this.field_34 != MC.level || this.ЕЕ != null && this.ЕЕ.distanceToSqr(var3) > (double)(var1 * var1 * 4.0F)) {
            this.reset();
            this.field_34 = MC.level;
         }

         this.ЕЕ = var3;
         this.л8++;
         int var4 = Math.round(72.0F * var2);
         Iterator<SurfaceButterflyRenderer.ButterflyParticle> var5 = this.ЗП.iterator();

         while (var5.hasNext()) {
            SurfaceButterflyRenderer.ButterflyParticle var6 = var5.next();
            if (this.л8 - var6.ав < var6.аж && (var6.ащ < 0 || this.л8 - var6.ащ < 12)) {
               if (var6.ащ < 0
                  && (
                     var6.l.distanceToSqr(var3) > (double)((var1 + 2.0F) * (var1 + 2.0F))
                        || !this.field_34.getBlockState(var6.ф).equals(var6.Н)
                        || this.诶(this.ф(var6, (float)this.л8))
                  )) {
                  var6.ащ = this.л8;
               }
            } else {
               var5.remove();
            }
         }

         if (this.ЗП.size() < var4) {
            int var8 = Math.round(64.0F * var2);
            int var7 = 0;

            while (var8-- > 0 && var7 < 5 && this.ЗП.size() < var4) {
               if (this.ф(var3, var1)) {
                  var7++;
               }
            }
         }
      } else {
         this.reset();
      }
   }

   private void ф(
      BufferBuilder var1,
      Matrix4f var2,
      Vec3 var3,
      SurfaceButterflyRenderer.ButterflyParticle var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float var9,
      float var10
   ) {
      double var11 = 0.0;
      double var13 = 0.0;
      double var15 = 0.0;
      float var17 = 0.0F;
      float var18 = var5 * 0.18F + var4.ар + (float)var6 * 1.7F;

      for (int var19 = 0; var19 <= 6; var19++) {
         float var20 = (float)var19 / 6.0F;
         float var21 = -1.25F + var20 * 2.5F;
         float var22 = Mth.sin((double)(var20 * (float) Math.PI));
         float var23 = Mth.sin((double)((float)var19 * 2.17F + var18)) * Mth.sin((double)((float)var19 * 1.43F - var18 * 0.7F));
         double var24 = (double)((float)var6 * var4.аз) * (0.3 + (double)Mth.cos((double)var21) + (double)var23 * 0.18 * (double)var22);
         double var26 = (double)var4.аз * ((double)Mth.sin((double)var21) * 1.12 + (double)var23 * 0.12 * (double)var22);
         double var28 = (double)var4.аз * (0.2 + 0.16 * (double)Mth.sin((double)(var18 + (float)var19 * 1.9F)));
         double var30 = var3.x + var4.Ъ.x * var24 + var4.й.x * var26 + var4.о.x * var28;
         double var32 = var3.y + var4.Ъ.y * var24 + var4.й.y * var26 + var4.о.y * var28;
         double var34 = var3.z + var4.Ъ.z * var24 + var4.й.z * var26 + var4.о.z * var28;
         float var36 = var10 * (0.12F + 0.88F * var22);
         if (var19 > 0) {
            this.ф(var1, var2, var11, var13, var15, var30, var32, var34, (double)var4.аз * 0.12, var7, var8, var9, var17, var36);
         }

         if (var19 == 3) {
            double var37 = var30 + (var4.Ъ.x * (double)var6 * 0.45 + var4.й.x * 0.24) * (double)var4.аз;
            double var39 = var32 + (var4.Ъ.y * (double)var6 * 0.45 + var4.й.y * 0.24) * (double)var4.аз;
            double var41 = var34 + (var4.Ъ.z * (double)var6 * 0.45 + var4.й.z * 0.24) * (double)var4.аз;
            double var43 = var37 + (var4.Ъ.x * (double)var6 * 0.22 + var4.й.x * 0.4) * (double)var4.аз;
            double var45 = var39 + (var4.Ъ.y * (double)var6 * 0.22 + var4.й.y * 0.4) * (double)var4.аз;
            double var47 = var41 + (var4.Ъ.z * (double)var6 * 0.22 + var4.й.z * 0.4) * (double)var4.аз;
            this.ф(var1, var2, var30, var32, var34, var37, var39, var41, (double)var4.аз * 0.09, var7, var8, var9, var10 * 0.7F, var10 * 0.4F);
            this.ф(var1, var2, var37, var39, var41, var43, var45, var47, (double)var4.аз * 0.07, var7, var8, var9, var10 * 0.4F, 0.0F);
         }

         var11 = var30;
         var13 = var32;
         var15 = var34;
         var17 = var36;
      }
   }

   private void ф(
      BufferBuilder var1,
      Matrix4f var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21
   ) {
      double var22 = var9 - var3;
      double var24 = var11 - var5;
      double var26 = var13 - var7;
      double var28 = var24 * var7 - var26 * var5;
      double var30 = var26 * var3 - var22 * var7;
      double var32 = var22 * var5 - var24 * var3;
      double var34 = var28 * var28 + var30 * var30 + var32 * var32;
      if (!(var34 < 1.0E-12)) {
         double var36 = var15 / Math.sqrt(var34);
         var28 *= var36;
         var30 *= var36;
         var32 *= var36;
         this.ф(var1, var2, var3 - var28, var5 - var30, var7 - var32, 6.0F, 0.0F, var17, var18, var19, var20);
         this.ф(var1, var2, var3 + var28, var5 + var30, var7 + var32, 6.0F, 1.0F, var17, var18, var19, var20);
         this.ф(var1, var2, var9 + var28, var11 + var30, var13 + var32, 7.0F, 1.0F, var17, var18, var19, var21);
         this.ф(var1, var2, var9 - var28, var11 - var30, var13 - var32, 7.0F, 0.0F, var17, var18, var19, var21);
      }
   }

   private void ф(
      BufferBuilder var1, Matrix4f var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, float var13, float var14
   ) {
      var1.addVertex(var2, (float)var3, (float)var5, (float)var7).setUv(var9, var10).setColor(var11, var12, var13, var14);
   }

   private boolean 诶(Vec3 var1) {
      BlockPos var2 = BlockPos.containing(var1);
      if (!this.field_34.hasChunkAt(var2)) {
         return true;
      } else {
         VoxelShape var3 = this.field_34.getBlockState(var2).getShape(this.field_34, var2);
         if (var3.isEmpty()) {
            return false;
         } else {
            double var4 = var1.x - (double)var2.getX();
            double var6 = var1.y - (double)var2.getY();
            double var8 = var1.z - (double)var2.getZ();

            for (AABB var11 : var3.toAabbs()) {
               if (var4 > var11.minX && var4 < var11.maxX && var6 > var11.minY && var6 < var11.maxY && var8 > var11.minZ && var8 < var11.maxZ) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   private void ф(BufferBuilder var1, Matrix4f var2, Vec3 var3, Vec3 var4, Vec3 var5, float var6, float var7, float var8, float var9) {
      this.ф(var1, var2, var3.subtract(var5), 0.0F, 0.0F, var6, var7, var8, var9);
      this.ф(var1, var2, var3.add(var5), 0.0F, 1.0F, var6, var7, var8, var9);
      this.ф(var1, var2, var3.add(var4).add(var5), 1.0F, 1.0F, var6, var7, var8, var9);
      this.ф(var1, var2, var3.add(var4).subtract(var5), 1.0F, 0.0F, var6, var7, var8, var9);
   }

   private Vec3 ф(SurfaceButterflyRenderer.ButterflyParticle var1, float var2) {
      float var3 = Math.max(0.0F, var2 - (float)var1.ав);
      float var4 = var3 / (float)var1.аж;
      double var5 = 0.17 + 0.5 * Math.sin(Math.PI * (double)Math.min(1.0F, var4));
      double var7 = 0.12 * Math.sin((double)var3 * 0.075 + (double)var1.ар);
      return var1.l.add(var1.о.scale(var5)).add(var1.Ъ.scale(var7)).add(var1.й.scale(var7 * 0.55 * Math.cos((double)var3 * 0.06 + (double)var1.ар)));
   }

   private void method_38(BufferBuilder var1) {
      MeshData var2 = var1.build();
      if (var2 != null) {
         MeshData var3 = var2;

         try {
            int var4 = var2.vertexBuffer().remaining();
            if (this.field_32 == null || this.field_32.isClosed() || this.л6 < var4) {
               if (this.field_32 != null && !this.field_32.isClosed()) {
                  this.field_32.close();
               }

               this.л6 = 4096;

               while (this.л6 < var4) {
                  this.л6 *= 2;
               }

               this.field_32 = RenderSystem.getDevice().createBuffer(() -> асЬ, 40, (long)this.л6);
            }

            CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
            var5.writeToBuffer(this.field_32.slice(0L, (long)var4), var2.vertexBuffer());
            AutoStorageIndexBuffer var6 = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
            int var7 = var2.drawState().indexCount();
            GpuBuffer var8 = var6.getBuffer(var7);
            RenderTarget var9 = MC.gameRenderer.mainRenderTarget();
            RenderPass var10 = var5.createRenderPass(
               () -> асВ, var9.getColorTextureView(), Optional.empty(), var9.getDepthTextureView(), OptionalDouble.empty()
            );

            try {
               RenderSystem.bindDefaultUniforms(var10);
               var10.setPipeline(this.З必);
               var10.setVertexBuffer(0, this.field_32.slice());
               var10.setIndexBuffer(var8, var6.type());
               var10.drawIndexed(var7, 1, 0, 0, 0);
            } catch (Throwable var15) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            if (var10 != null) {
               var10.close();
            }
         } catch (Throwable var16) {
            if (var2 != null) {
               try {
                  var3.close();
               } catch (Throwable var13) {
                  var16.addSuppressed(var13);
               }
            }

            throw var16;
         }

         if (var2 != null) {
            var2.close();
         }
      }
   }

   public void render(WorldRenderEvent var1, float var2) {
      if (MC.level != null && this.field_34 == MC.level && MC.player != null && !this.ЗП.isEmpty() && !RainModule.г5()) {
         float var3 = (float)this.л8 + var1.getDeltaTracker().getGameTimeDeltaPartialTick(false);
         Vec3 var4 = MC.gameRenderer.mainCamera().position();
         int var5 = ThemeEditor.Я(ThemeColorRole.MAIN);
         int var6 = ThemeEditor.Я(ThemeColorRole.MAIN_TWO);
         Matrix4f var7 = var1.getPoseStack().last().pose();
         this.З.set(this.field_37.set(var1.getProjectionMatrix()).mul(var7));
         this.П.set(1.0F, 0.0F, 0.0F).rotate(MC.gameRenderer.mainCamera().rotation());
         this.ф.set(0.0F, 1.0F, 0.0F).rotate(MC.gameRenderer.mainCamera().rotation());
         Vec3 var8 = new Vec3((double)this.П.x, (double)this.П.y, (double)this.П.z);
         Vec3 var9 = new Vec3((double)this.ф.x, (double)this.ф.y, (double)this.ф.z);
         BufferBuilder var10 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);

         for (SurfaceButterflyRenderer.ButterflyParticle var12 : this.ЗП) {
            float var13 = var3 - (float)var12.ав;
            float var14 = Math.clamp(var13 / 14.0F, 0.0F, 1.0F) * Math.clamp(((float)var12.аж - var13) / 22.0F, 0.0F, 1.0F);
            if (var12.ащ >= 0) {
               var14 *= Math.clamp(1.0F - (var3 - (float)var12.ащ) / 12.0F, 0.0F, 1.0F);
            }

            Vec3 var15 = this.ф(var12, var3).subtract(var4);
            double var16 = var15.length();
            var14 *= Math.clamp((float)(((double)(var2 + 1.0F) - var16) / 2.0), 0.0F, 1.0F);
            var14 *= Math.clamp((float)((var16 - 0.2) / 0.6), 0.0F, 1.0F);
            if (!(var14 <= 0.005F) && this.З.testSphere((float)var15.x, (float)var15.y, (float)var15.z, var12.аз * 3.0F)) {
               int var18 = ColorUtils.lerpRgbaVector(var5, var6, 0.5F + 0.5F * Mth.sin((double)var12.ар));
               float var19 = (float)ColorUtils.red(var18) / 255.0F;
               float var20 = (float)ColorUtils.green(var18) / 255.0F;
               float var21 = (float)ColorUtils.blue(var18) / 255.0F;
               float var22 = 0.25F + 0.7F * (0.5F + 0.5F * Mth.sin((double)(var13 * 0.6F + var12.ар)));
               Vec3 var23 = var12.Ъ.scale(Math.cos((double)var22) * (double)var12.аз);
               Vec3 var24 = var12.о.scale(Math.sin((double)var22) * (double)var12.аз);
               Vec3 var25 = var12.й.scale((double)var12.аз * 0.82);
               float var26 = 0.5F + 0.5F * Mth.sin((double)(var13 * 0.22F + var12.ар * 2.0F));
               float var27 = var26 * var26 * var26;
               float var28 = var14 * (0.28F + 0.72F * var27);
               this.ф(
                  var10,
                  var7,
                  var15,
                  var8.scale((double)var12.аз * 1.9),
                  var9.scale((double)var12.аз * 1.9),
                  4.0F,
                  5.0F,
                  var19,
                  var20,
                  var21,
                  var14 * (0.2F + 0.18F * var27)
               );
               this.ф(var10, var7, var15, var23.add(var24), var25, var19, var20, var21, var14);
               this.ф(var10, var7, var15, var23.reverse().add(var24), var25, var19, var20, var21, var14);
               this.ф(
                  var10,
                  var7,
                  var15.add(var12.о.scale(0.004)),
                  var12.Ъ.scale((double)var12.аз * 0.085),
                  var12.й.scale((double)var12.аз * 0.65),
                  2.0F,
                  3.0F,
                  var19,
                  var20,
                  var21,
                  var14
               );
               if (var28 > 0.01F) {
                  this.ф(var10, var7, var15, var12, var13, 1, var19, var20, var21, var28);
                  this.ф(var10, var7, var15, var12, var13, -1, var19, var20, var21, var28);
               }
            }
         }

         this.method_38(var10);
      }
   }

   public SurfaceButterflyRenderer() {
      this.З必 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(аай)
         .withVertexShader(ResourceIdentifiers.core(ааЯ))
         .withFragmentShader(ResourceIdentifiers.core(ааЦ))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
   }

   private static final class ButterflyParticle {
      final BlockPos ф;
      final BlockState Н;
      final Vec3 l;
      final Vec3 о;
      final Vec3 Ъ;
      final Vec3 й;
      final int ав;
      final int аж;
      final float аз;
      final float ар;
      int ащ = -1;

      ButterflyParticle(BlockPos var1, BlockState var2, Vec3 var3, Vec3 var4, Vec3 var5, Vec3 var6, int var7, int var8, float var9, float var10) {
         this.ф = var1;
         this.Н = var2;
         this.l = var3;
         this.о = var4;
         this.Ъ = var5;
         this.й = var6;
         this.ав = var7;
         this.аж = var8;
         this.аз = var9;
         this.ар = var10;
      }
   }
}
