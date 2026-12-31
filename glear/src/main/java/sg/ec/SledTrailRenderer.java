package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.IndexType;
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
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class SledTrailRenderer implements MinecraftAccess {
   private static final String З7ы = new String("trails_sled");
   public static final int Нч = 6;
   public static final int Нп = 0;
   private static final int НЫ = 0;
   private static final int Н诶 = 0;
   private static final long Е7 = 0L;
   private static final long Еl = 0L;
   private static final float НА = 0.0F;
   private static final float Нг = 0.0F;
   private static final float НЖ = 0.0F;
   private static final float НЭ = 0.0F;
   private static final float НЙ = 0.0F;
   private static final float НФ = 0.0F;
   private static final float НЮ = 0.0F;
   private static final double Е6 = 0.0;
   private static final float Нъ = 0.0F;
   private static final int НБ = 0;
   private static final int Н西 = 0;
   private static final float НЛ = 0.0F;
   private static final float НO = 0.0F;
   private static SledTrailRenderer.TrailHistory field_417__ck6v8zzT20X12HpB_eTY8Hq7wzBkdUr5h_g2pbg3;
   private static final String З7ш = new String("trails_sled");
   private static final String Зоа = new String("trailsSled");
   private static final String Зос = new String("trailsSledVertices");
   private static final String Зо必 = new String("trails_sled");
   private static final String ЗоП = new String("trails_sled_nodepth");
   private static final String Зоф = new String("trails_sled_glow");
   private static final String Зол = new String("trails_sled_glow_nodepth");
   public static final SledTrailRenderer field_417__ck6v8zzT20X12HpB_1qe0gex = new SledTrailRenderer();
   private static final Vector3f field_41d__Vector3f_j3d7py = new Vector3f();
   private static final Vector3f Щ = new Vector3f();
   private static final Vector3f а = new Vector3f();
   private static final Vector3f с = new Vector3f();
   private static final int[] Д = new int[40];
   private static final float[] field_428__floatArray1 = new float[40];
   private static final float[] field_420__floatArray1 = new float[40];
   private static final float[] field_437__floatArray1 = new float[40];
   private static final float[] р = new float[40];
   private static final float[] Г = new float[40];
   private static final float[] т = new float[40];
   private static final float[] А = new float[42];
   private static final float[] г = new float[42];
   private static final float[] Ж = new float[42];
   private static final float[] Э = new float[42];
   private static final float[] Й = new float[42];
   private static final float[] Ф = new float[42];
   private static final float[] Ю = new float[42];
   private static float НЧ;
   private static float Нв;
   private static float Нж;
   private static final float[] ъ = new float[42];
   private static float Н7;
   private static float Нl;
   private static float Но;
   private static final float[] Л = new float[42];
   private static float Нй;
   private static float НЯ;
   private static float НЦ;
   private static final int[] field_428__intArray1 = new int[42];
   private static final int[] field_420__intArray1 = new int[42];
   private static final int[] field_437__intArray1 = new int[42];
   private static int НК = -1;
   private static int Н弟 = -1;
   private static float НТ = 1.0F;
   private static float Нщ = 1.0F;
   private static final float З7ц = 0.25F;
   private static final long ЗlЕ = 250L;
   private static final double ЗlЗ = 190.0;
   private static final float ЗlН = 0.01F;
   private static final long ЗlЩ = 8L;
   private static final float Зlа = 255.0F;
   private static final float Зlс = 255.0F;
   private static final float Зlх = 255.0F;
   private static final float Зl必 = 255.0F;
   private static final float ЗlП = 255.0F;
   private static final float Зlф = 255.0F;
   private static final long Зlл = 8L;
   private static final long ЗlД = 80L;
   private static final float ЗlШ = 220.0F;
   private static final int ЗlР = 250000;
   private static final int Зlз = 250000;
   private static final float Зlр = 1.0E-4F;
   private static final float ЗlГ = 1.0E-4F;
   private static final float Зlт = 1.0E-9F;
   private static final float ЗlА = 0.5F;
   private static final float Зlг = 0.5F;
   private static final float ЗlЖ = 0.5F;
   private static final float ЗlЭ = -1.0F;
   private static final float ЗlЙ = 16.0F;
   private static final float ЗlФ = 16.0F;
   private static final float ЗlЮ = 0.5F;
   private static final float Зlъ = 0.5F;
   private static final float ЗlЛ = 0.02F;
   private static final float ЗlO = 0.02F;
   private static final float ЗlТ = 0.02F;
   private static final float ЗlЧ = 0.9F;
   private static final float Зlв = 0.65F;
   private static final float Зlж = 1.0E-6F;
   private static final float Зlщ = 0.75F;
   private static final float Зl7 = 3.0F;
   private static final float Зll = 1.0E-8F;
   private static final float Зlо = 0.002F;
   private static final float ЗlЪ = 1.0E-6F;
   private static final float Зlй = 1.0E-4F;
   private static final float ЗlЯ = 1.0E-5F;
   private static final float ЗlЦ = 1.0E-5F;
   private static final float Зl4 = 0.4F;
   private static final float Зlя = 0.45F;
   private static final int Зl5 = 16777215;
   private static final float Зlэ = 0.002F;
   private static final float Зl2 = 0.002F;
   private static final float Зl6 = 2.5F;
   private static final float Зl8 = 0.5F;
   private static final float Зlю = 2.5F;
   private static final float Зlм = 0.5F;
   private static final float Зlь = 0.5F;
   private static final float Зlи = 0.5F;
   private static final long Зlе = 1000L;
   private static final long ЗlМ = 80L;
   private static final long Зlч = -1L;
   private static final double Зlп = 0.85;
   private static final double ЗlЫ = 0.85;
   private static final double Зl诶 = 0.85;
   private static final double ЗlБ = 1.7;
   private static final double Зl西 = 0.9;
   private static final double ЗlК = 0.5;
   private static final double Зl弟 = 2.3;
   private static final double ЗlО = 1.1;
   private static final double ЗlВ = 1.3;
   private static final double ЗlЬ = 1.9;
   private static final double ЗlУ = 0.5;
   private static final double Зlб = 2.1;
   private static final double ЗlС = 0.7;
   private static final double Зlд = 1.1;
   private static final double ЗlИ = 2.1;
   private static final double Зl9 = 0.5;
   private static final double Зlк = 1.9;
   private static final double Зl3 = 1.3;
   private static final float Зl衣 = 1.0E-6F;
   private static final float ЗlХ = 4096.0F;
   private static final float Зl1 = 4096.0F;
   private static final float Зlн = 4096.0F;
   private static final float Зl_ = 4096.0F;
   private static final float Зl0 = 4096.0F;
   private static final float Зlу = 4096.0F;
   private static final float ЗlI = 255.0F;
   private static final float Зlы = 255.0F;
   private static final float Зlш = 255.0F;
   private static final float Зlц = 255.0F;
   private static final long ЗоЕ = -7046029254386353131L;
   private static final long ЗоЗ = 7146057691288625177L;
   private static final long ЗоН = -9143259669804075067L;
   private static final float ЗоЩ = 1.6777216E7F;
   private static float НЪ = 1.0F;
   private static final ManagedVertexBuffer field_41d__ManagedVertexBuffer_z2c1xf = new ManagedVertexBuffer(4194304);
   private static final int Зох = 4194304;
   private static final RenderPipeline 弟 = З(Зо必, false, true);
   private static final RenderPipeline О = З(ЗоП, false, false);
   private static final RenderPipeline В = З(Зоф, true, true);
   private static final RenderPipeline Ь = З(Зол, true, false);

   private SledTrailRenderer() {
   }

   private void а(SledTrailRenderer.TrailHistory var1, int var2, float var3, float var4, float var5, boolean var6, double var7, double var9, double var11) {
      var1.ЕЩ[var2] = var3;
      var1.Еа[var2] = var4;
      var1.Ес[var2] = var5;
      if (var6) {
         this.а(var7, var9, var11, с);
         с.mul(0.9F).fma(0.65F, field_41d__Vector3f_j3d7py);
         if (с.lengthSquared() > 1.0E-6F) {
            с.normalize();
         }

         int var13 = var2 * var1.р4 + var1.ря;
         var1.Ех[var13] = var3;
         var1.Е必[var13] = var4;
         var1.ЕП[var13] = var5;
         var1.Еф[var13] = с.x;
         var1.Ел[var13] = с.y;
         var1.ЕД[var13] = с.z;
      }
   }

   private int а(SledTrailRenderer.TrailHistory var1, long var2, int var4, long var5, double var7, double var9, double var11, float var13, float var14) {
      int var15 = 0;

      for (int var16 = 0; var16 < var4; var16++) {
         int var17 = var1.ря - var16;
         if (var17 < 0) {
            var17 += var1.р4;
         }

         if ((var2 & 1L << var17) != 0L) {
            Д[var15] = var17;
            field_428__floatArray1[var15] = (float)(var1.р[var17] - var7);
            field_420__floatArray1[var15] = (float)(var1.Г[var17] - var9);
            field_437__floatArray1[var15] = (float)(var1.т[var17] - var11);
            float var18 = (float)(var5 - var1.а[var17]);
            р[var15] = var18 / var1.ш[var17];
            Г[var15] = var13 * 0.75F * var1.ц[var17];
            float var19 = Mth.clamp(var18 / var14, 0.0F, 1.0F);
            т[var15] = var19 * var19 * (3.0F - 2.0F * var19);
            var15++;
         }
      }

      return var15;
   }

   private void а(BufferBuilder var1, int var2, boolean var3, SledTrailRenderer.TrailParameters var4) {
      MeshData var5 = var1.build();
      if (var5 != null) {
         if (var2 != 0 && var3) {
            GpuBuffer var6 = null;

            try {
               DrawState var7 = var5.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               var6 = RenderSystem.getDevice().createBuffer(() -> Зос, 32, var5.vertexBuffer());
               RenderTarget var12 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
               RenderPipeline var14 = var4.лл ? (var4.лД ? Ь : В) : (var4.лД ? О : 弟);
               RenderPass var15 = var13.createRenderPass(
                  () -> Зоа, var12.getColorTextureView(), Optional.empty(), var12.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var15);
                  var15.setPipeline(var14);
                  var15.setVertexBuffer(0, var6.slice());
                  var15.setIndexBuffer(var10, var11);
                  var15.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var23) {
                  if (var15 != null) {
                     try {
                        var15.close();
                     } catch (Throwable var22) {
                        var23.addSuppressed(var22);
                     }
                  }

                  throw var23;
               }

               if (var15 != null) {
                  var15.close();
                  return;
               }
            } finally {
               if (var6 != null) {
                  var6.close();
               }

               var5.close();
            }
         } else {
            var5.close();
         }
      }
   }

   public static void МЙ() {
      field_417__ck6v8zzT20X12HpB_eTY8Hq7wzBkdUr5h_g2pbg3 = null;
   }

   private int а(
      SledTrailRenderer.TrailHistory var1,
      SledTrailRenderer.TrailParameters var2,
      int var3,
      int var4,
      int var5,
      float var6,
      boolean var7,
      float var8,
      float var9,
      float var10
   ) {
      float var11 = var1.ЕЕ[var4];
      float var12 = var1.ЕН[var4] * var6;
      float var13 = var2.тэ * var1.ЕЗ[var4];
      int var14 = var4 * var3;
      int var15 = 0;
      НК = -1;
      Н弟 = -1;
      if (var7) {
         А[0] = var8 + var1.ЕЩ[var4];
         г[0] = var9 + var1.Еа[var4];
         Ж[0] = var10 + var1.Ес[var4];
         Э[0] = 0.0F;
         Й[0] = 0.0F;
         Ф[0] = var13;
         var15 = 1;
      }

      for (int var16 = 0; var16 < var5 && var15 < 42; var16++) {
         float var17 = р[var16] * var11;
         if (var17 >= 1.0F) {
            break;
         }

         int var18 = var14 + Д[var16];
         float var19 = var2.т6 * var17 * Mth.sqrt(var17);
         float var20 = 1.0F - var17;
         float var21 = т[var16];
         float var22 = field_428__floatArray1[var16] + var1.Ех[var18] + var1.Еф[var18] * var19;
         float var23 = field_420__floatArray1[var16] + var1.Е必[var18] + var1.Ел[var18] * var19 + var2.т8 * var17;
         float var24 = field_437__floatArray1[var16] + var1.ЕП[var18] + var1.ЕД[var18] * var19;
         if (var15 > 0) {
            float var25 = var22 - А[var15 - 1];
            float var26 = var23 - г[var15 - 1];
            float var27 = var24 - Ж[var15 - 1];
            if (var25 * var25 + var26 * var26 + var27 * var27 < 1.0E-8F) {
               continue;
            }
         }

         float var28 = Г[var16] * var12 * var21 * var20 * var20;
         А[var15] = var22;
         г[var15] = var23;
         Ж[var15] = var24;
         Э[var15] = var17;
         Й[var15] = var28;
         Ф[var15] = var13 * (1.0F - var2.т2 * var17);
         if (var28 > 0.002F) {
            if (НК < 0) {
               НК = var15;
            }

            Н弟 = var15;
         }

         var15++;
      }

      return var15;
   }

   private int а(float var1, float var2, float var3, float var4) {
      int var5 = Mth.clamp(Math.round(var4 * 255.0F), 0, 255);
      int var6 = Mth.clamp(Math.round(var1 * 255.0F), 0, 255);
      int var7 = Mth.clamp(Math.round(var2 * 255.0F), 0, 255);
      int var8 = Mth.clamp(Math.round(var3 * 255.0F), 0, 255);
      return var5 << 24 | var6 << 16 | var7 << 8 | var8;
   }

   public static void а(WorldRenderEvent var0, SledTrailRenderer.TrailParameters var1) {
      SledTrailRenderer.TrailHistory var2 = field_417__ck6v8zzT20X12HpB_eTY8Hq7wzBkdUr5h_g2pbg3;
      if (var2 != null) {
         long var3 = System.currentTimeMillis();
         if (!field_417__ck6v8zzT20X12HpB_1qe0gex.а(var2, var3, var1.тО)) {
            field_417__ck6v8zzT20X12HpB_eTY8Hq7wzBkdUr5h_g2pbg3 = null;
         } else {
            Camera var5 = MC.gameRenderer.mainCamera();
            if (var5 != null) {
               Vec3 var6 = var5.position();
               Matrix4f var7 = var0.getPoseStack().last().pose();
               НТ = var7.m00();
               НЧ = var7.m01();
               Нв = var7.m02();
               Нж = var7.m10();
               Нщ = var7.m11();
               Н7 = var7.m12();
               Нl = var7.m20();
               Но = var7.m21();
               НЪ = var7.m22();
               Нй = var7.m30();
               НЯ = var7.m31();
               НЦ = var7.m32();
               float var8 = (float)(var1.тЬ >>> 16 & 0xFF) / 255.0F;
               float var9 = (float)(var1.тЬ >>> 8 & 0xFF) / 255.0F;
               float var10 = (float)(var1.тЬ & 0xFF) / 255.0F;
               float var11 = (float)(var1.тУ >>> 16 & 0xFF) / 255.0F;
               float var12 = (float)(var1.тУ >>> 8 & 0xFF) / 255.0F;
               float var13 = (float)(var1.тУ & 0xFF) / 255.0F;
               int var14 = var2.р4;
               int var15 = Math.min(var14, var2.р5);
               int var16 = 0;
               boolean var17 = false;
               long var18 = Math.max(8L, (long)(var1.тО / Mth.clamp(var1.тВ, 6, 40)));
               float var20 = Math.max(1.0F, (float)var18 * 2.0F);
               boolean var21 = var3 - var2.хе <= 80L && var2.зц > 0.0F;
               float var22 = (float)(var2.сх - var6.x);
               float var23 = (float)(var2.с必 - var6.y);
               float var24 = (float)(var2.сП - var6.z);
               BufferBuilder var25 = field_41d__ManagedVertexBuffer_z2c1xf.begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
               int var26 = var2.рэ;

               for (int var27 = 0; var27 < var26; var27++) {
                  long var28 = var2.必[var27];
                  boolean var30 = var21 && var2.Щ[var27];
                  if (var28 != 0L || var30) {
                     int var31 = var28 == 0L ? 0 : field_417__ck6v8zzT20X12HpB_1qe0gex.а(var2, var28, var15, var3, var6.x, var6.y, var6.z, var1.тм, var20);
                     if (var31 != 0 || var30) {
                        float var32 = Mth.clamp((float)(var3 - var2.с[var27]) / 220.0F, 0.0F, 1.0F);
                        int var33 = var2.К[var27];
                        int var34 = var2.Ш[var27] * var2.Р[var27];
                        int var35 = var33 + var34;

                        for (int var36 = var33; var36 < var35 && var16 < 250000; var36++) {
                           int var37 = field_417__ck6v8zzT20X12HpB_1qe0gex.а(var2, var1, var14, var36, var31, var32, var30, var22, var23, var24);
                           if (var37 >= 2 && Н弟 >= 0) {
                              int var38 = НК > 0 ? НК - 1 : 0;
                              int var39 = Н弟 + 1 < var37 ? Н弟 + 1 : var37 - 1;
                              if (var39 > var38) {
                                 field_417__ck6v8zzT20X12HpB_1qe0gex.З(var37, var38, var39);
                                 int var40 = field_417__ck6v8zzT20X12HpB_1qe0gex.а(var25, var38, var39, var8, var9, var10, var11, var12, var13);
                                 var16 += var40;
                                 if (var40 > 0) {
                                    var17 = true;
                                 }
                              }
                           }
                        }

                        if (var16 >= 250000) {
                           break;
                        }
                     }
                  }
               }

               field_417__ck6v8zzT20X12HpB_1qe0gex.а(var25, var16, var17, var1);
            }
         }
      }
   }

   private void а(BufferBuilder var1, int var2, float var3, float var4, int var5, int var6, int var7, int var8) {
      float var9 = А[var2] - Ю[var2] * var3;
      float var10 = г[var2] - ъ[var2] * var3;
      float var11 = Ж[var2] - Л[var2] * var3;
      float var12 = А[var2] + Ю[var2] * var3;
      float var13 = г[var2] + ъ[var2] * var3;
      float var14 = Ж[var2] + Л[var2] * var3;
      float var15 = А[var2 + 1] - Ю[var2 + 1] * var4;
      float var16 = г[var2 + 1] - ъ[var2 + 1] * var4;
      float var17 = Ж[var2 + 1] - Л[var2 + 1] * var4;
      float var18 = А[var2 + 1] + Ю[var2 + 1] * var4;
      float var19 = г[var2 + 1] + ъ[var2 + 1] * var4;
      float var20 = Ж[var2 + 1] + Л[var2 + 1] * var4;
      this.а(var1, var9, var10, var11, var7);
      this.а(var1, А[var2], г[var2], Ж[var2], var5);
      this.а(var1, А[var2 + 1], г[var2 + 1], Ж[var2 + 1], var6);
      this.а(var1, var15, var16, var17, var8);
      this.а(var1, А[var2], г[var2], Ж[var2], var5);
      this.а(var1, var12, var13, var14, var7);
      this.а(var1, var18, var19, var20, var8);
      this.а(var1, А[var2 + 1], г[var2 + 1], Ж[var2 + 1], var6);
   }

   private void а(
      SledTrailRenderer.TrailHistory var1,
      PlayerSkinMeshBuilder.Mesh var2,
      int var3,
      SledTrailRenderer.TrailParameters var4,
      long var5,
      boolean var7,
      double var8,
      double var10,
      double var12
   ) {
      float[] var14 = var2.ф;
      float[] var15 = var2.л;
      int var16 = var2.field_41f__Identifier_1cexznr.hashCode();
      int var17 = var2.Ь();

      for (int var18 = 0; var18 < var17; var18++) {
         int var19 = var18 * 12;
         float var20 = var14[var19];
         float var21 = var14[var19 + 1];
         float var22 = var14[var19 + 2];
         float var23 = var14[var19 + 3] - var20;
         float var24 = var14[var19 + 4] - var21;
         float var25 = var14[var19 + 5] - var22;
         float var26 = var14[var19 + 9] - var20;
         float var27 = var14[var19 + 10] - var21;
         float var28 = var14[var19 + 11] - var22;
         float var29 = (float)Math.sqrt((double)(var23 * var23 + var24 * var24 + var25 * var25));
         float var30 = (float)Math.sqrt((double)(var26 * var26 + var27 * var27 + var28 * var28));
         if (!(var29 < 1.0E-4F) && !(var30 < 1.0E-4F)) {
            field_41d__Vector3f_j3d7py.set(var24 * var28 - var25 * var27, var25 * var26 - var23 * var28, var23 * var27 - var24 * var26);
            if (!(field_41d__Vector3f_j3d7py.lengthSquared() < 1.0E-9F)) {
               field_41d__Vector3f_j3d7py.normalize();
               float var31 = var20 + (var23 + var26) * 0.5F;
               float var32 = var21 + (var24 + var27) * 0.5F;
               float var33 = var22 + (var25 + var28) * 0.5F;
               if (field_41d__Vector3f_j3d7py.x * var31 + field_41d__Vector3f_j3d7py.y * var32 + field_41d__Vector3f_j3d7py.z * var33 < 0.0F) {
                  field_41d__Vector3f_j3d7py.mul(-1.0F);
               }

               int var34 = Mth.clamp(Math.round(var29 * 16.0F / var4.т5), 1, 24);
               int var35 = Mth.clamp(Math.round(var30 * 16.0F / var4.т5), 1, 24);
               int var36 = this.а(var16, var15, var18, var3);
               int var37 = var1.а(var36, var34, var35, var5);
               if (var37 >= 0) {
                  var1.Щ[var37] = true;
                  if (var7) {
                     var1.必[var37] = var1.必[var37] | 1L << var1.ря;
                     var1.х[var37] = var5;
                  }

                  Щ.set(var23, var24, var25);
                  а.set(var26, var27, var28);
                  int var38 = var1.К[var37];

                  for (int var39 = 0; var39 < var34; var39++) {
                     float var40 = ((float)var39 + 0.5F) / (float)var34;

                     for (int var41 = 0; var41 < var35; var41++) {
                        float var42 = ((float)var41 + 0.5F) / (float)var35;
                        float var43 = var2.ЕХ + var20 + Щ.x * var40 + а.x * var42 + field_41d__Vector3f_j3d7py.x * 0.02F;
                        float var44 = var2.Е1 + var21 + Щ.y * var40 + а.y * var42 + field_41d__Vector3f_j3d7py.y * 0.02F;
                        float var45 = var2.Ен + var22 + Щ.z * var40 + а.z * var42 + field_41d__Vector3f_j3d7py.z * 0.02F;
                        this.а(
                           var1, var38 + var39 * var35 + var41, var43, var44, var45, var7, var8 + (double)var43, var10 + (double)var44, var12 + (double)var45
                        );
                     }
                  }
               }
            }
         }
      }
   }

   float а(long var1, int var3) {
      long var4 = var1 * -7046029254386353131L + (long)var3 * 7146057691288625177L;
      var4 ^= var4 >>> 33;
      var4 *= -9143259669804075067L;
      var4 ^= var4 >>> 33;
      return (float)(var4 >>> 40) / 1.6777216E7F;
   }

   private int а(BufferBuilder var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      for (int var10 = var2; var10 <= var3; var10++) {
         float var11 = Mth.clamp(Э[var10] / 0.4F, 0.0F, 1.0F);
         float var12 = var4 + (var7 - var4) * var11;
         float var13 = var5 + (var8 - var5) * var11;
         float var14 = var6 + (var9 - var6) * var11;
         int var15 = this.а(var12, var13, var14, Й[var10]);
         field_428__intArray1[var10] = var15;
         field_420__intArray1[var10] = this.а(var12, var13, var14, Й[var10] * 0.45F);
         field_437__intArray1[var10] = var15 & 16777215;
      }

      byte var16 = 0;

      for (int var17 = var2; var17 < var3; var17++) {
         if (!(Й[var17] <= 0.002F) || !(Й[var17 + 1] <= 0.002F)) {
            if ((field_420__intArray1[var17] | field_420__intArray1[var17 + 1]) >>> 24 != 0) {
               this.а(
                  var1,
                  var17,
                  Ф[var17] * 2.5F * 0.5F,
                  Ф[var17 + 1] * 2.5F * 0.5F,
                  field_420__intArray1[var17],
                  field_420__intArray1[var17 + 1],
                  field_437__intArray1[var17],
                  field_437__intArray1[var17 + 1]
               );
               var16 = (byte)(var16 + 8);
            }

            if ((field_428__intArray1[var17] | field_428__intArray1[var17 + 1]) >>> 24 != 0) {
               this.а(
                  var1,
                  var17,
                  Ф[var17] * 0.5F,
                  Ф[var17 + 1] * 0.5F,
                  field_428__intArray1[var17],
                  field_428__intArray1[var17 + 1],
                  field_437__intArray1[var17],
                  field_437__intArray1[var17 + 1]
               );
               var16 = (byte)(var16 + 8);
            }
         }
      }

      return var16;
   }

   private void а(double var1, double var3, double var5, Vector3f var7) {
      double var8 = var1 * 0.85;
      double var10 = var3 * 0.85;
      double var12 = var5 * 0.85;
      var7.set(
         (float)((double)Mth.sin((double)((float)(var10 * 1.7 + var12 * 0.9))) + 0.5 * (double)Mth.cos((double)((float)(var12 * 2.3 - var8 * 1.1)))),
         (float)((double)Mth.sin((double)((float)(var12 * 1.3 + var8 * 1.9))) + 0.5 * (double)Mth.cos((double)((float)(var8 * 2.1 - var10 * 0.7)))),
         (float)((double)Mth.sin((double)((float)(var8 * 1.1 + var10 * 2.1))) + 0.5 * (double)Mth.cos((double)((float)(var10 * 1.9 - var12 * 1.3))))
      );
      if (var7.lengthSquared() > 1.0E-6F) {
         var7.normalize();
      }
   }

   private static RenderPipeline З(String var0, boolean var1, boolean var2) {
      return RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation("dimasik/" + var0)
         .withVertexShader(ResourceIdentifiers.core(З7ы))
         .withFragmentShader(ResourceIdentifiers.core(З7ш))
         .withBlend(var1 ? BlendFunction.LIGHTNING : BlendFunction.TRANSLUCENT)
         .withDepthTest(var2 ? CompareOp.GREATER_THAN_OR_EQUAL : CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.QUADS)
         .build();
   }

   private boolean а(SledTrailRenderer.TrailHistory var1, long var2, int var4) {
      if (var2 - var1.хе > (long)var4 + 1000L) {
         return false;
      } else {
         boolean var5 = var2 - var1.хе <= 80L;
         boolean var6 = false;
         int var7 = var1.рэ;

         for (int var8 = 0; var8 < var7; var8++) {
            if (var1.с[var8] >= 0L) {
               if (var1.Щ[var8] && var5) {
                  var6 = true;
               } else if (var1.必[var8] != 0L && var2 - var1.х[var8] <= (long)var4) {
                  var6 = true;
               } else {
                  var1.с[var8] = -1L;
                  var1.必[var8] = 0L;
               }
            }
         }

         return var6 || var5;
      }
   }

   public static void а(LivingEntity var0, float var1, SledTrailRenderer.TrailParameters var2) {
      int var3 = Mth.clamp(var2.тВ, 6, 40);
      SledTrailRenderer.TrailHistory var4 = field_417__ck6v8zzT20X12HpB_eTY8Hq7wzBkdUr5h_g2pbg3;
      if (var4 == null || var4.р4 != var3 || var4.зш != var2.т5) {
         var4 = new SledTrailRenderer.TrailHistory(var3, var2.т5);
         field_417__ck6v8zzT20X12HpB_eTY8Hq7wzBkdUr5h_g2pbg3 = var4;
      }

      long var5 = System.currentTimeMillis();
      var4.хе = var5;
      double var7 = Mth.lerp((double)var1, var0.xo, var0.getX());
      double var9 = Mth.lerp((double)var1, var0.yo, var0.getY());
      double var11 = Mth.lerp((double)var1, var0.zo, var0.getZ());
      double var13 = var0.getX() - var0.xo;
      double var15 = var0.getZ() - var0.zo;
      float var17 = (float)Math.sqrt(var13 * var13 + var15 * var15);
      float var18 = Mth.clamp((var17 - var2.тю) / 0.25F, 0.0F, 1.0F);
      long var19 = var4.хМ == 0L ? 0L : Mth.clamp(var5 - var4.хМ, 0L, 250L);
      var4.хМ = var5;
      float var21 = 1.0F - (float)Math.exp((double)(-var19) / 190.0);
      var4.рЕ = var4.рЕ + (var18 - var4.рЕ) * var21;
      float var22 = var4.рЕ;
      var4.зц = var22;
      if (!(var22 <= 0.01F)) {
         var4.сх = var7;
         var4.с必 = var9;
         var4.сП = var11;
         List<PlayerSkinMeshBuilder.Mesh> var23 = PlayerSkinMeshBuilder.в(var0, var1, true);
         if (!var23.isEmpty()) {
            long var24 = Math.max(8L, (long)(var2.тО / var3));
            boolean var26 = var5 - var4.хи >= var24;
            if (var26) {
               var4.а(var5, (float)var2.тО, var22, var7, var9, var11);
            }

            Arrays.fill(var4.Щ, 0, var4.рэ, false);
            int var27 = 0;

            for (PlayerSkinMeshBuilder.Mesh var29 : var23) {
               field_417__ck6v8zzT20X12HpB_1qe0gex.а(var4, var29, var27++, var2, var5, var26, var7, var9, var11);
            }
         }
      }
   }

   private void З(int var1, int var2, int var3) {
      for (int var4 = var2; var4 <= var3; var4++) {
         int var5 = var4 + 1 < var1 ? var4 + 1 : var1 - 1;
         int var6 = var4 > 0 ? var4 - 1 : 0;
         float var7 = А[var5] - А[var6];
         float var8 = г[var5] - г[var6];
         float var9 = Ж[var5] - Ж[var6];
         float var10 = (float)Math.sqrt((double)(var7 * var7 + var8 * var8 + var9 * var9));
         if (var10 < 1.0E-6F) {
            var7 = 0.0F;
            var8 = 1.0F;
            var9 = 0.0F;
            var10 = 1.0F;
         }

         var7 /= var10;
         var8 /= var10;
         var9 /= var10;
         float var11 = А[var4];
         float var12 = г[var4];
         float var13 = Ж[var4];
         float var14 = (float)Math.sqrt((double)(var11 * var11 + var12 * var12 + var13 * var13));
         if (var14 < 1.0E-4F) {
            var11 = 0.0F;
            var12 = 0.0F;
            var13 = 1.0F;
            var14 = 1.0F;
         }

         var11 /= var14;
         var12 /= var14;
         var13 /= var14;
         float var15 = var8 * var13 - var9 * var12;
         float var16 = var9 * var11 - var7 * var13;
         float var17 = var7 * var12 - var8 * var11;
         float var18 = (float)Math.sqrt((double)(var15 * var15 + var16 * var16 + var17 * var17));
         if (var18 < 1.0E-5F) {
            var15 = var8;
            var16 = -var7;
            var17 = 0.0F;
            var18 = (float)Math.sqrt((double)(var8 * var8 + var16 * var16));
            if (var18 < 1.0E-5F) {
               var15 = 1.0F;
               var16 = 0.0F;
               var17 = 0.0F;
               var18 = 1.0F;
            }
         }

         Ю[var4] = var15 / var18;
         ъ[var4] = var16 / var18;
         Л[var4] = var17 / var18;
      }
   }

   private void а(BufferBuilder var1, float var2, float var3, float var4, int var5) {
      Vector4f var6 = ColorUtils.normalizedArgb(var5);
      var1.addVertex(НТ * var2 + Нж * var3 + Нl * var4 + Нй, НЧ * var2 + Нщ * var3 + Но * var4 + НЯ, Нв * var2 + Н7 * var3 + НЪ * var4 + НЦ)
         .setColor(var6.x, var6.y, var6.z, var6.w);
   }

   private int а(int var1, float[] var2, int var3, int var4) {
      int var5 = var3 * 8;
      int var6 = var1 * 31 + var4 * 8 + var3;
      var6 = var6 * 31 + Math.round(var2[var5] * 4096.0F);
      var6 = var6 * 31 + Math.round(var2[var5 + 1] * 4096.0F);
      var6 = var6 * 31 + Math.round(var2[var5 + 2] * 4096.0F);
      var6 = var6 * 31 + Math.round(var2[var5 + 3] * 4096.0F);
      var6 = var6 * 31 + Math.round(var2[var5 + 6] * 4096.0F);
      return var6 * 31 + Math.round(var2[var5 + 7] * 4096.0F);
   }

   private static final class TrailHistory {
      final int р4;
      final float зш;
      final long[] а;
      final float[] ш;
      final float[] ц;
      final double[] р;
      final double[] Г;
      final double[] т;
      int ря = -1;
      int р5;
      long хи;
      long хе;
      final Int2IntOpenHashMap З = new Int2IntOpenHashMap();
      int рэ;
      int[] К = new int[16];
      byte[] Ш = new byte[16];
      byte[] Р = new byte[16];
      long[] с = new long[16];
      long[] х = new long[16];
      long[] 必 = new long[16];
      boolean[] Щ = new boolean[16];
      double сх;
      double с必;
      double сП;
      float зц;
      float рЕ;
      long хМ;
      int р2;
      float[] ЕЕ = new float[0];
      float[] ЕЗ = new float[0];
      float[] ЕН = new float[0];
      float[] ЕЩ = new float[0];
      float[] Еа = new float[0];
      float[] Ес = new float[0];
      float[] Ех = new float[0];
      float[] Е必 = new float[0];
      float[] ЕП = new float[0];
      float[] Еф = new float[0];
      float[] Ел = new float[0];
      float[] ЕД = new float[0];
      private static final long ЗЗЧ = -1L;
      private static final float ЗЗв = 0.55F;
      private static final float ЗЗж = 0.45F;
      private static final float ЗЗщ = 0.55F;
      private static final float ЗЗ7 = 0.9F;
      private static final float ЗЗl = 0.6F;
      private static final float ЗЗо = 0.4F;

      TrailHistory(int var1, float var2) {
         this.р4 = var1;
         this.зш = var2;
         this.а = new long[var1];
         this.ш = new float[var1];
         this.ц = new float[var1];
         this.р = new double[var1];
         this.Г = new double[var1];
         this.т = new double[var1];
         this.З.defaultReturnValue(-1);
      }

      int а(int var1, int var2, int var3, long var4) {
         int var6 = this.З.get(var1);
         if (var6 >= 0) {
            if (this.Ш[var6] == var2 && this.Р[var6] == var3) {
               if (this.с[var6] < 0L) {
                  this.с[var6] = var4;
                  this.х[var6] = var4;
                  this.必[var6] = 0L;
               }

               return var6;
            } else {
               return -1;
            }
         } else {
            int var7 = var2 * var3;
            if (this.р2 + var7 > 3000) {
               return -1;
            } else {
               if (this.рэ == this.К.length) {
                  int var8 = this.рэ * 2;
                  this.К = Arrays.copyOf(this.К, var8);
                  this.Ш = Arrays.copyOf(this.Ш, var8);
                  this.Р = Arrays.copyOf(this.Р, var8);
                  this.с = Arrays.copyOf(this.с, var8);
                  this.х = Arrays.copyOf(this.х, var8);
                  this.必 = Arrays.copyOf(this.必, var8);
                  this.Щ = Arrays.copyOf(this.Щ, var8);
               }

               this.Чф(this.р2 + var7);
               int var14 = this.рэ++;
               this.К[var14] = this.р2;
               this.Ш[var14] = (byte)var2;
               this.Р[var14] = (byte)var3;
               this.с[var14] = var4;
               this.х[var14] = var4;
               this.必[var14] = 0L;
               this.З.put(var1, var14);

               for (int var9 = 0; var9 < var2; var9++) {
                  for (int var10 = 0; var10 < var3; var10++) {
                     int var11 = this.р2 + var9 * var3 + var10;
                     long var12 = (long)var1 << 16 | (long)var9 << 8 | (long)var10;
                     this.ЕЕ[var11] = 1.0F / (0.55F + 0.45F * SledTrailRenderer.field_417__ck6v8zzT20X12HpB_1qe0gex.а(var12, 1));
                     this.ЕЗ[var11] = 0.55F + 0.9F * SledTrailRenderer.field_417__ck6v8zzT20X12HpB_1qe0gex.а(var12, 2);
                     this.ЕН[var11] = 0.6F + 0.4F * SledTrailRenderer.field_417__ck6v8zzT20X12HpB_1qe0gex.а(var12, 3);
                  }
               }

               this.р2 += var7;
               return var14;
            }
         }
      }

      void а(long var1, float var3, float var4, double var5, double var7, double var9) {
         this.ря = this.ря + 1 >= this.р4 ? 0 : this.ря + 1;
         this.р5++;
         this.хи = var1;
         this.а[this.ря] = var1;
         this.ш[this.ря] = Math.max(1.0F, var3);
         this.ц[this.ря] = var4;
         this.р[this.ря] = var5;
         this.Г[this.ря] = var7;
         this.т[this.ря] = var9;
         long var11 = ~(1L << this.ря);

         for (int var13 = 0; var13 < this.рэ; var13++) {
            this.必[var13] = this.必[var13] & var11;
         }
      }

      private void Чф(int var1) {
         if (this.ЕЕ.length < var1) {
            int var2 = Math.min(3000, Math.max(var1, Math.max(64, this.ЕЕ.length * 2)));
            this.ЕЕ = Arrays.copyOf(this.ЕЕ, var2);
            this.ЕЗ = Arrays.copyOf(this.ЕЗ, var2);
            this.ЕН = Arrays.copyOf(this.ЕН, var2);
            this.ЕЩ = Arrays.copyOf(this.ЕЩ, var2);
            this.Еа = Arrays.copyOf(this.Еа, var2);
            this.Ес = Arrays.copyOf(this.Ес, var2);
            int var3 = var2 * this.р4;
            this.Ех = Arrays.copyOf(this.Ех, var3);
            this.Е必 = Arrays.copyOf(this.Е必, var3);
            this.ЕП = Arrays.copyOf(this.ЕП, var3);
            this.Еф = Arrays.copyOf(this.Еф, var3);
            this.Ел = Arrays.copyOf(this.Ел, var3);
            this.ЕД = Arrays.copyOf(this.ЕД, var3);
         }
      }
   }

   public static final class TrailParameters {
      public final float т5;
      public final int тО;
      public final int тВ;
      public final float тэ;
      public final float т2;
      public final float т6;
      public final float т8;
      public final float тю;
      public final float тм;
      public final boolean лл;
      public final boolean лД;
      public final int тЬ;
      public final int тУ;

      public TrailParameters(
         float var1,
         int var2,
         int var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         boolean var10,
         boolean var11,
         int var12,
         int var13
      ) {
         this.т5 = var1;
         this.тО = var2;
         this.тВ = var3;
         this.тэ = var4;
         this.т2 = var5;
         this.т6 = var6;
         this.т8 = var7;
         this.тю = var8;
         this.тм = var9;
         this.лл = var10;
         this.лД = var11;
         this.тЬ = var12;
         this.тУ = var13;
      }
   }
}
