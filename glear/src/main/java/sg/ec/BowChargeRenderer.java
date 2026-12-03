package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

public final class BowChargeRenderer implements AutoCloseable {
   private final RenderPipeline ЗO;
   private final RenderPipeline ЗТ;
   private GpuBuffer ч;
   private GpuBuffer п;
   private int Рч;
   private static final String ЩрД = new String("hand");
   private static final String ЩрШ = new String("world");
   private static final String ЩрР = new String("bow_charge");
   private static final String Щрз = new String("bow_charge");
   private static final String Щрр = new String("Projection");
   private static final long ЩрГ = 64L;
   private static final float Щрт = 255.0F;
   private static final float ЩрА = 255.0F;
   private static final float Щрг = 255.0F;
   private static final String ЩрЖ = new String("Projection");
   private static final double ЩрЭ = 0.001;
   private static final double ЩрЙ = -0.025;
   private static final double ЩрФ = -0.025;
   private static final double ЩрЮ = 0.5;
   private static final double Щръ = 1.0E-12;
   private static final double ЩрЛ = 1.0E-12;
   private static final double ЩрO = 3.0;
   private static final String ЩрТ = new String("BowCharge");
   private static final String ЩрЧ = new String("BowCharge vertices");
   private static final String Щрв = new String("BowCharge projection");

   private static void l(BufferBuilder var0, Vec3 var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      var0.addVertex((float)var1.x, (float)var1.y, (float)var1.z).setUv(var2, var3).setColor(var4, var5, var6, var7);
   }

   public GpuBufferSlice l(Matrix4f var1) {
      if (this.п == null || this.п.isClosed()) {
         this.п = RenderSystem.getDevice().createBuffer(() -> Щрв, 136, 64L);
      }

      MemoryStack var2 = MemoryStack.stackPush();

      try {
         RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.п.slice(), Std140Builder.onStack(var2, 64).putMat4f(var1).get());
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      return this.п.slice();
   }

   public BowChargeRenderer() {
      this.ЗO = Д(ЩрД, CompareOp.ALWAYS_PASS);
      this.ЗТ = Д(ЩрШ, CompareOp.GREATER_THAN_OR_EQUAL);
   }

   @Override
   public void close() {
      if (this.ч != null && !this.ч.isClosed()) {
         this.ч.close();
      }

      if (this.п != null && !this.п.isClosed()) {
         this.п.close();
      }

      this.ч = this.п = null;
      this.Рч = 0;
   }

   private static RenderPipeline Д(String var0, CompareOp var1) {
      return RenderPipelineBuilder.create()
         .withLocation("dimasik/bow_charge_" + var0)
         .withVertexShader(ResourceIdentifiers.core(ЩрР))
         .withFragmentShader(ResourceIdentifiers.core(Щрз))
         .withDepthTest(var1)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withUniform(Щрр, UniformType.UNIFORM_BUFFER)
         .build();
   }

   public void l(
      RenderTarget var1,
      GpuBufferSlice var2,
      boolean var3,
      BowChargeGeometry.BowFrame var4,
      float var5,
      BowChargeGeometry.BowFrame var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      float var12,
      float var13
   ) {
      if (SurfacePostEffectRenderer.isTargetReady(var1) && var2 != null && (var4 != null || var6 != null)) {
         BufferBuilder var14 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
         float var15 = (float)(var11 >> 16 & 0xFF) / 255.0F;
         float var16 = (float)(var11 >> 8 & 0xFF) / 255.0F;
         float var17 = (float)(var11 & 0xFF) / 255.0F;
         BowChargeGeometry.SegmentSink var18 = (var5x, var6x, var7x, var9x, var10x) -> l(
               var14,
               var5x,
               var6x,
               var7x,
               Math.min(1.0F, var9x * var12),
               var15 + (1.0F - var15) * var10x,
               var16 + (1.0F - var16) * var10x,
               var17 + (1.0F - var17) * var10x
            );
         if (var4 != null) {
            BowChargeGeometry.Ъ(var4.scaled(var13), var5, var9, var10, var18);
         }

         if (var6 != null) {
            BowChargeGeometry.Ъ(var6.scaled(var13), var7, var8, var18);
         }

         MeshData var19 = var14.build();
         if (var19 != null) {
            MeshData var20 = var19;

            try {
               int var21 = var19.vertexBuffer().remaining();
               if (this.ч == null || this.ч.isClosed() || this.Рч < var21) {
                  if (this.ч != null && !this.ч.isClosed()) {
                     this.ч.close();
                  }

                  this.Рч = 4096;

                  while (this.Рч < var21) {
                     this.Рч *= 2;
                  }

                  this.ч = RenderSystem.getDevice().createBuffer(() -> ЩрЧ, 40, (long)this.Рч);
               }

               CommandEncoder var22 = RenderSystem.getDevice().createCommandEncoder();
               var22.writeToBuffer(this.ч.slice(0L, (long)var21), var19.vertexBuffer());
               AutoStorageIndexBuffer var23 = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
               int var24 = var19.drawState().indexCount();
               GpuBuffer var25 = var23.getBuffer(var24);
               RenderPass var26 = var22.createRenderPass(
                  () -> ЩрТ, var1.getColorTextureView(), Optional.empty(), var3 ? null : var1.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  var26.setPipeline(var3 ? this.ЗO : this.ЗТ);
                  var26.setUniform(ЩрЖ, var2);
                  var26.setVertexBuffer(0, this.ч.slice(0L, (long)var21));
                  var26.setIndexBuffer(var25, var23.type());
                  var26.drawIndexed(var24, 1, 0, 0, 0);
               } catch (Throwable var31) {
                  if (var26 != null) {
                     try {
                        var26.close();
                     } catch (Throwable var30) {
                        var31.addSuppressed(var30);
                     }
                  }

                  throw var31;
               }

               if (var26 != null) {
                  var26.close();
               }
            } catch (Throwable var32) {
               if (var19 != null) {
                  try {
                     var20.close();
                  } catch (Throwable var29) {
                     var32.addSuppressed(var29);
                  }
               }

               throw var32;
            }

            if (var19 != null) {
               var19.close();
            }
         }
      }
   }

   private static void l(BufferBuilder var0, Vec3 var1, Vec3 var2, double var3, float var5, float var6, float var7, float var8) {
      if (!((double)var5 <= 0.001) && !(var1.z > -0.025) && !(var2.z > -0.025)) {
         Vec3 var9 = var2.subtract(var1);
         Vec3 var10 = var9.cross(var1.add(var2).scale(0.5));
         if (var10.lengthSqr() < 1.0E-12) {
            var10 = var9.cross(new Vec3(0.0, 1.0, 0.0));
         }

         if (!(var10.lengthSqr() < 1.0E-12)) {
            var10 = var10.normalize().scale(var3 * 3.0);
            l(var0, var1.subtract(var10), 0.0F, 0.0F, var6, var7, var8, var5);
            l(var0, var1.add(var10), 0.0F, 1.0F, var6, var7, var8, var5);
            l(var0, var2.add(var10), 1.0F, 1.0F, var6, var7, var8, var5);
            l(var0, var2.subtract(var10), 1.0F, 0.0F, var6, var7, var8, var5);
         }
      }
   }
}
