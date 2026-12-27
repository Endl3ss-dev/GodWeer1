package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.IndexType;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;
import sg.mx.RenderPipelinesAccessor;
import sg.mx.RenderTypeAccessor;

public final class PrismaticChamsRenderer {
   private static final int ЕВ = 112;
   private static final String НЛб = new String("Sampler0");
   private static final String НЛС = new String("ModelDepthSampler");
   private static final String НЛд = new String("TerrainDepthSampler");
   private static final String НЛИ = new String("PrismaticChams");
   private static final String НЛ9 = new String("Chams terrain depth");
   private static final String НЛХ = new String("Chams model depth");
   private static final String НЛ1 = new String("PrismaticChams");
   private static final String НЛ_ = new String("PrismaticChams");
   private static final String НЛ0 = new String("Sampler0");
   private static final String НЛу = new String("PrismaticChams");
   private static final String НЛы = new String("PrismaticChams");
   private static TextureTarget field_444__TextureTarget_1m9mgy2;
   private static TextureTarget л;
   private static boolean Ес;
   private static final int ЕЬ = 0;
   private static final String НЛш = new String("Sampler0");
   private static GpuTexture field_417__GpuTexture_vucbnf;
   private static GpuTextureView field_417__GpuTextureView_rzu2ww;
   private static GpuFormat field_417__GpuFormat_1vup0zc;
   private static int ЕУ;
   private static int Еб;
   private static boolean Ех;
   private static final String НЛц = new String("PrismaticChams");
   private static final String НOЕ = new String("ModelDepthSampler");
   private static final String НOЗ = new String("TerrainDepthSampler");
   private static final String НOН = new String("dimasik-prismatic-chams-screen");
   private static final String НOГ = new String("chamsEmissionMask");
   private static final float НЛк = 0.001F;
   private static final float НЛ3 = 0.001F;
   private static final float НЛ衣 = 1.5F;
   private static final String НOт = new String("prismaticChams");
   private static final String НOА = new String("chamsModelDepth");
   private static final float НЛн = 0.5F;
   private static final String НOг = new String("prismatic_chams");
   private static final String НOЖ = new String("dimasik");
   private static final String НOЭ = new String("pipeline/prismatic_chams_visible");
   private static final float НЛI = 0.5F;
   private static final String НOЙ = new String("Sampler0");
   private static final String НOФ = new String("ModelDepthSampler");
   private static final String НOЮ = new String("TerrainDepthSampler");
   private static final String НOъ = new String("PrismaticChams");
   private static final String НOЛ = new String("dimasik");
   private static final String НOO = new String("pipeline/prismatic_chams_depth");
   private static final float НOЩ = 1.0E9F;
   private static final float НOа = 1.0E-5F;
   private static final float НOс = -1.0E-5F;
   private static final float НOх = 1.0E-5F;
   private static final float НO必 = 0.5F;
   private static final float НOП = 0.5F;
   private static final float НOф = 0.5F;
   private static final float НOл = 0.5F;
   private static final int НOД = Integer.MIN_VALUE;
   private static final float НOШ = 17.0F;
   private static final float НOР = 31.0F;
   private static final int НOз = 65535;
   private static final float НOр = 65535.0F;
   private static final String НOТ = new String("Sampler0");
   private static final String НOЧ = new String("ModelDepthSampler");
   private static final String НOв = new String("TerrainDepthSampler");
   private static final String НOж = new String("PrismaticChams");
   private static final String НOщ = new String("dimasik/prismatic_chams_visible");
   private static final String НO7 = new String("prismatic_chams_through");
   private static final String НOl = new String("prismatic_chams_glow_visible");
   private static final String НOо = new String("prismatic_chams_glow_hidden");
   private static final String НOЪ = new String("prismatic_chams_glow_through");
   private static final String НOй = new String("dimasik/chams_model_depth");
   private static final String НOЯ = new String("CHAMS_DEPTH_ONLY");
   private static final String НOЦ = new String("PrismaticChams");
   private static final long field_33 = System.nanoTime();
   private static final Identifier field_444__Identifier_1cexznr = ResourceIdentifiers.core(НOг);
   private static final RenderPipeline Ю = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(Identifier.fromNamespaceAndPath(НOЖ, НOЭ))
         .withVertexShader(field_444__Identifier_1cexznr)
         .withFragmentShader(field_444__Identifier_1cexznr)
         .withSampler(НOЙ)
         .withSampler(НOФ)
         .withSampler(НOЮ)
         .withUniform(НOъ, UniformType.UNIFORM_BUFFER)
         .withVertexFormat(DefaultVertexFormat.ENTITY, PrimitiveTopology.QUADS)
         .withCull(false)
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withColorWrite(true, true)
         .withDepthWrite(true)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build()
   );
   private static final RenderPipeline ъ = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(Identifier.fromNamespaceAndPath(НOЛ, НOO))
         .withVertexShader(field_444__Identifier_1cexznr)
         .withFragmentShader(field_444__Identifier_1cexznr)
         .withSampler(НOТ)
         .withSampler(НOЧ)
         .withSampler(НOв)
         .withUniform(НOж, UniformType.UNIFORM_BUFFER)
         .withVertexFormat(DefaultVertexFormat.ENTITY, PrimitiveTopology.QUADS)
         .withCull(false)
         .withDepthTest(CompareOp.LESS_THAN)
         .withColorWrite(true, true)
         .withDepthWrite(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .build()
   );
   private static final RenderType field_417__RenderType_h4mr4j = RenderTypeAccessor.create(
      НOщ, RenderSetup.builder(Ю).useLightmap().useOverlay().sortOnUpload().createRenderSetup()
   );
   private static final RenderPipeline Л = П(НO7, CompareOp.ALWAYS_PASS, false);
   private static final RenderPipeline O = П(НOl, CompareOp.GREATER_THAN_OR_EQUAL, true);
   private static final RenderPipeline Т = П(НOо, CompareOp.LESS_THAN, true);
   private static final RenderPipeline Ч = П(НOЪ, CompareOp.ALWAYS_PASS, true);
   private static final ChamsGlowRenderer field_417__D6PWxUeG1rSUnca5_48ztwa = new ChamsGlowRenderer();
   private static final RenderPipeline в = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(НOй)
         .withVertexShader(field_444__Identifier_1cexznr)
         .withFragmentShader(field_444__Identifier_1cexznr)
         .withShaderDefine(НOЯ)
         .withUniform(НOЦ, UniformType.UNIFORM_BUFFER)
         .withVertexFormat(DefaultVertexFormat.ENTITY, PrimitiveTopology.QUADS)
         .withCull(false)
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(true)
         .withColorWrite(false, false)
         .withColorFormat(GpuFormat.RGBA8_UNORM)
         .withoutBlend()
         .build()
   );
   private static final List<PrismaticChamsRenderer.DeferredModel> Э = new ArrayList<>();

   private static Vec3 必() {
      Minecraft var0 = Minecraft.getInstance();
      return var0 != null && var0.gameRenderer != null && var0.gameRenderer.mainCamera() != null ? var0.gameRenderer.mainCamera().position() : Vec3.ZERO;
   }

   private static Vector4f method_5f__Vector4f_j3d7qt() {
      int var0 = Ех && ЕУ > 0 ? ЕУ : 0;
      int var1 = Ех && Еб > 0 ? Еб : 0;
      if (var0 <= 0 || var1 <= 0) {
         Minecraft var2 = Minecraft.getInstance();
         if (var2 != null && var2.getWindow() != null) {
            var0 = var2.getWindow().getWidth();
            var1 = var2.getWindow().getHeight();
         }
      }

      var0 = Math.max(1, var0);
      var1 = Math.max(1, var1);
      return new Vector4f((float)var0, (float)var1, 1.0F / (float)var0, 1.0F / (float)var1);
   }

   private static GpuBufferSlice П(ChamsModule var0, LivingEntityRenderState var1, Pose var2, float var3, float var4) {
      float[] var5 = var0.method_431__floatArray1();
      float[] var6 = var0.А();
      Vec3 var7 = 必();
      float var8 = (float)(System.nanoTime() - field_33) / 1.0E9F;
      float var9 = П(var1);
      float var10 = var0.АO() ? 0.0F : (var0.Аl() ? 1.0F : 2.0F);
      Vector4f var11 = method_5f__Vector4f_j3d7qt();
      Vector4f var12 = П(var2, var11);
      MemoryStack var13 = MemoryStack.stackPush();

      GpuBufferSlice var15;
      try {
         ByteBuffer var14 = Std140Builder.onStack(var13, 112)
            .putVec4(var5[0], var5[1], var5[2], var5[3])
            .putVec4(var6[0], var6[1], var6[2], var6[3])
            .putVec4((float)var7.x, (float)var7.y, (float)var7.z, var8)
            .putVec4(var0.ЭЭ(), var0.Эб(), var0.ЭА(), (float)var0.ЕЩ())
            .putVec4(var4, var3, var9, var10)
            .putVec4(var11.x, var11.y, var11.z, var11.w)
            .putVec4(var12.x, var12.y, var12.z, var12.w)
            .get();
         var15 = GpuStaging.uploadUniforms(var14);
      } catch (Throwable var17) {
         if (var13 != null) {
            try {
               var13.close();
            } catch (Throwable var16) {
               var17.addSuppressed(var16);
            }
         }

         throw var17;
      }

      if (var13 != null) {
         var13.close();
      }

      return var15;
   }

   private static void П0() {
      GpuTextureView var0 = field_417__GpuTextureView_rzu2ww;
      GpuTexture var1 = field_417__GpuTexture_vucbnf;
      field_417__GpuTextureView_rzu2ww = null;
      field_417__GpuTexture_vucbnf = null;
      field_417__GpuFormat_1vup0zc = null;
      ЕУ = 0;
      Еб = 0;
      if (var0 != null && !var0.isClosed()) {
         var0.close();
      }

      if (var1 != null && !var1.isClosed()) {
         var1.close();
      }
   }

   public static void ПO() {
      if (!Э.isEmpty() && !Ех) {
         ПЪ();
      }
   }

   private static void ПЪ() {
      if (!Ех) {
         Minecraft var0 = Minecraft.getInstance();
         if (var0 != null) {
            RenderTarget var1 = var0.gameRenderer.mainRenderTarget();
            if (var1 != null) {
               GpuTexture var2 = var1.getColorTexture();
               if (var2 != null && !var2.isClosed()) {
                  int var3 = Math.max(1, var2.getWidth(0));
                  int var4 = Math.max(1, var2.getHeight(0));
                  П(var2, var3, var4);
                  if (field_417__GpuTexture_vucbnf != null
                     && field_417__GpuTextureView_rzu2ww != null
                     && !field_417__GpuTexture_vucbnf.isClosed()
                     && !field_417__GpuTextureView_rzu2ww.isClosed()) {
                     RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var2, field_417__GpuTexture_vucbnf, 0, 0, 0, 0, 0, var3, var4);
                     ЕУ = var3;
                     Еб = var4;
                     Ех = true;
                  }
               }
            }
         }
      }
   }

   public static void Пя() {
      Ес = false;
      Ех = false;
      Э.clear();
   }

   private static Vector4f П(Pose var0, Vector4f var1) {
      Matrix4f var2 = ScreenProjection.getProjectionMatrixCopy();
      if (var2 == null) {
         var2 = new Matrix4f();
      }

      Vector4f var3 = new Vector4f(0.0F, 1.0F, 0.0F, 1.0F);
      П(var0).transform(var3);
      var2.transform(var3);
      float var4 = Math.abs(var3.w) < 1.0E-5F ? (var3.w < 0.0F ? -1.0E-5F : 1.0E-5F) : var3.w;
      float var5 = (var3.x / var4 * 0.5F + 0.5F) * var1.x;
      float var6 = (var3.y / var4 * 0.5F + 0.5F) * var1.y;
      return new Vector4f(var5, var6, 0.0F, 0.0F);
   }

   public static void Пв() {
      if (!Э.isEmpty()) {
         try {
            ChamsModule var0 = ChamsModule.method_42d__ChamsModule_gg2rer();
            if (var0 == null || var0.Эб() <= 0.001F) {
               return;
            }

            ПЪ();
            if (!Ех || field_417__GpuTextureView_rzu2ww == null || field_417__GpuTextureView_rzu2ww.isClosed()) {
               return;
            }

            RenderTarget var1 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
            boolean var2 = var0.ЕЩ() == 0 && var0.Эв() > 0.0F;
            if (var2) {
               field_417__D6PWxUeG1rSUnca5_48ztwa.Б(var1);
            }

            for (PrismaticChamsRenderer.DeferredModel var4 : Э) {
               float var5 = var0.method_42d__float(var4.state);
               if (!(var5 <= 0.001F)) {
                  П(var4.model, var4.state, var4.entry, var4.light, var4.overlay, var4.color, var4.depthPass, var5);
               }
            }

            if (var2) {
               field_417__D6PWxUeG1rSUnca5_48ztwa.к(var1, var0.Эв(), var0.ЭБ());
            }
         } finally {
            Э.clear();
         }
      }
   }

   public static void ПГ() {
      field_417__RenderType_h4mr4j.format();
   }

   public static void П(Model var0, LivingEntityRenderState var1, Pose var2, int var3, int var4, int var5, float var6) {
      if (var0 != null && var1 != null && var2 != null) {
         Э.add(new PrismaticChamsRenderer.DeferredModel(var0, var1, var2.copy(), var3, var4, var5, var6));
      }
   }

   private static Matrix4f П(Pose var0) {
      Matrix4f var1 = new Matrix4f();
      Matrix4f var2 = ScreenProjection.getViewRotationMatrixCopy();
      if (var2 != null) {
         var1.set(var2);
      }

      return var1.mul(var0.pose());
   }

   public static RenderType П() {
      return field_417__RenderType_h4mr4j;
   }

   public static void П5() {
      field_417__D6PWxUeG1rSUnca5_48ztwa.close();
      if (field_444__TextureTarget_1m9mgy2 != null) {
         field_444__TextureTarget_1m9mgy2.destroyBuffers();
      }

      if (л != null) {
         л.destroyBuffers();
      }

      л = null;
      field_444__TextureTarget_1m9mgy2 = null;
      Ес = false;
   }

   private static float П(LivingEntityRenderState var0) {
      int var1 = ChamsModule.method_42d__int(var0);
      int var2 = var1 == Integer.MIN_VALUE ? Float.floatToIntBits((float)var0.x * 17.0F + (float)var0.z * 31.0F) : var1;
      var2 ^= var2 << 13;
      var2 ^= var2 >>> 17;
      var2 ^= var2 << 5;
      return (float)(var2 & 65535) / 65535.0F;
   }

   private static void П(GpuTexture var0, int var1, int var2) {
      GpuFormat var3 = var0.getFormat();
      if (field_417__GpuTexture_vucbnf == null
         || field_417__GpuTextureView_rzu2ww == null
         || field_417__GpuTexture_vucbnf.isClosed()
         || field_417__GpuTextureView_rzu2ww.isClosed()
         || ЕУ != var1
         || Еб != var2
         || field_417__GpuFormat_1vup0zc != var3) {
         П0();
         field_417__GpuTexture_vucbnf = RenderSystem.getDevice().createTexture(НOН, 5, var3, var1, var2, 1, 1);
         field_417__GpuTextureView_rzu2ww = RenderSystem.getDevice().createTextureView(field_417__GpuTexture_vucbnf);
         field_417__GpuFormat_1vup0zc = var3;
         ЕУ = var1;
         Еб = var2;
      }
   }

   private static void П(Model var0, LivingEntityRenderState var1, Pose var2, int var3, int var4, int var5, float var6, float var7) {
      ChamsModule var8 = ChamsModule.method_42d__ChamsModule_gg2rer();
      if (var8 != null && var0 != null && var1 != null && var2 != null) {
         var0.setupAnim(var1);
         PoseStack var9 = new PoseStack();
         var9.mulPose(П(var2));
         BufferBuilder var10 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.ENTITY);
         var0.renderToBuffer(var9, var10, var3, var4, ARGB.opaque(var5));
         MeshData var11 = var10.build();
         if (var11 != null) {
            try {
               DrawState var12 = var11.drawState();
               int var13 = var12.indexCount();
               if (var13 <= 0) {
                  return;
               }

               AutoStorageIndexBuffer var14 = RenderSystem.getSequentialBuffer(var12.primitiveTopology());
               GpuBuffer var15 = var14.getBuffer(var13);
               IndexType var16 = var14.type();
               GpuBufferSlice var17 = GpuStaging.uploadVertices(var11.vertexBuffer(), var12.format().getVertexSize());
               RenderTarget var18 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
               if (var18 == null || var18.getColorTextureView() == null) {
                  return;
               }

               if (Ех && field_417__GpuTextureView_rzu2ww != null && !field_417__GpuTextureView_rzu2ww.isClosed()) {
                  boolean var19 = var6 > 1.5F;
                  GpuBufferSlice var20 = П(var8, var1, var2, var19 ? 1.0F : var6, var7);
                  GpuBufferSlice var21 = var19 ? П(var8, var1, var2, 0.0F, var7) : null;
                  CommandEncoder var22 = RenderSystem.getDevice().createCommandEncoder();
                  if (var8.ЕЩ() == 0) {
                     if (field_444__TextureTarget_1m9mgy2 == null) {
                        field_444__TextureTarget_1m9mgy2 = new TextureTarget(НЛХ, var18.width, var18.height, true, GpuFormat.RGBA8_UNORM);
                     } else if (field_444__TextureTarget_1m9mgy2.width != var18.width || field_444__TextureTarget_1m9mgy2.height != var18.height) {
                        field_444__TextureTarget_1m9mgy2.resize(var18.width, var18.height);
                     }

                     var22.clearDepthTexture(field_444__TextureTarget_1m9mgy2.getDepthTexture(), 0.0);
                     RenderPass var23 = var22.createRenderPass(
                        () -> НOА,
                        field_444__TextureTarget_1m9mgy2.getColorTextureView(),
                        Optional.empty(),
                        field_444__TextureTarget_1m9mgy2.getDepthTextureView(),
                        OptionalDouble.empty()
                     );

                     try {
                        RenderSystem.bindDefaultUniforms(var23);
                        var23.setPipeline(в);
                        var23.setUniform(НЛ1, var20);
                        var23.setVertexBuffer(0, var17);
                        var23.setIndexBuffer(var15, var16);
                        var23.drawIndexed(var13, 1, 0, 0, 0);
                     } catch (Throwable var39) {
                        if (var23 != null) {
                           try {
                              var23.close();
                           } catch (Throwable var38) {
                              var39.addSuppressed(var38);
                           }
                        }

                        throw var39;
                     }

                     if (var23 != null) {
                        var23.close();
                     }
                  }

                  RenderPipeline var43 = var19 ? ъ : (var6 > 0.5F ? Л : Ю);
                  RenderPass var24 = var22.createRenderPass(
                     () -> НOт, var18.getColorTextureView(), Optional.empty(), var18.getDepthTextureView(), OptionalDouble.empty()
                  );

                  try {
                     RenderSystem.bindDefaultUniforms(var24);
                     var24.setPipeline(var43);
                     var24.setUniform(НЛ_, var20);
                     var24.bindTexture(НЛ0, field_417__GpuTextureView_rzu2ww, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                     П(var24, var18);
                     var24.setVertexBuffer(0, var17);
                     var24.setIndexBuffer(var15, var16);
                     var24.drawIndexed(var13, 1, 0, 0, 0);
                     if (var19) {
                        var24.setPipeline(Ю);
                        var24.setUniform(НЛу, var21);
                        var24.drawIndexed(var13, 1, 0, 0, 0);
                     }
                  } catch (Throwable var41) {
                     if (var24 != null) {
                        try {
                           var24.close();
                        } catch (Throwable var37) {
                           var41.addSuppressed(var37);
                        }
                     }

                     throw var41;
                  }

                  if (var24 != null) {
                     var24.close();
                  }

                  if (var8.ЕЩ() == 0 && var8.Эв() > 0.0F && field_417__D6PWxUeG1rSUnca5_48ztwa.п() != null) {
                     GpuBufferSlice var44 = var19 ? var21 : П(var8, var1, var2, 0.0F, var7);
                     RenderPass var25 = var22.createRenderPass(
                        () -> НOГ,
                        field_417__D6PWxUeG1rSUnca5_48ztwa.п().getColorTextureView(),
                        Optional.empty(),
                        var18.getDepthTextureView(),
                        OptionalDouble.empty()
                     );

                     try {
                        RenderSystem.bindDefaultUniforms(var25);
                        var25.setPipeline(!var19 && var6 > 0.5F ? Ч : O);
                        var25.setUniform(НЛы, var44);
                        var25.bindTexture(НЛш, field_417__GpuTextureView_rzu2ww, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
                        П(var25, var18);
                        var25.setVertexBuffer(0, var17);
                        var25.setIndexBuffer(var15, var16);
                        var25.drawIndexed(var13, 1, 0, 0, 0);
                        if (var19) {
                           var25.setPipeline(Т);
                           var25.setUniform(НЛц, var20);
                           var25.drawIndexed(var13, 1, 0, 0, 0);
                        }
                     } catch (Throwable var40) {
                        if (var25 != null) {
                           try {
                              var25.close();
                           } catch (Throwable var36) {
                              var40.addSuppressed(var36);
                           }
                        }

                        throw var40;
                     }

                     if (var25 != null) {
                        var25.close();
                        return;
                     }
                  }

                  return;
               }
            } finally {
               var11.close();
            }

            return;
         }
      }
   }

   private PrismaticChamsRenderer() {
   }

   private static RenderPipeline П(String var0, CompareOp var1, boolean var2) {
      RenderPipelineBuilder var3 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation("dimasik/" + var0)
         .withVertexShader(field_444__Identifier_1cexznr)
         .withFragmentShader(field_444__Identifier_1cexznr)
         .withSampler(НЛб)
         .withSampler(НЛС)
         .withSampler(НЛд)
         .withUniform(НЛИ, UniformType.UNIFORM_BUFFER)
         .withVertexFormat(DefaultVertexFormat.ENTITY, PrimitiveTopology.QUADS)
         .withCull(false)
         .withDepthTest(var1)
         .withDepthWrite(false)
         .withBlend(BlendFunction.TRANSLUCENT);
      if (var2) {
         var3.withColorFormat(GpuFormat.RGBA16_FLOAT);
      }

      return RenderPipelinesAccessor.register(var3.build());
   }

   public static void П(RenderTarget var0) {
      ChamsModule var1 = ChamsModule.method_42d__ChamsModule_gg2rer();
      if (var1 != null && var1.ЕЩ() == 0 && var0 != null) {
         if (л == null) {
            л = new TextureTarget(НЛ9, var0.width, var0.height, true, GpuFormat.RGBA8_UNORM);
         } else if (л.width != var0.width || л.height != var0.height) {
            л.resize(var0.width, var0.height);
         }

         л.copyDepthFrom(var0);
         Ес = true;
      }
   }

   private static void П(RenderPass var0, RenderTarget var1) {
      GpuSampler var2 = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
      GpuTextureView var3 = field_444__TextureTarget_1m9mgy2 != null
         ? field_444__TextureTarget_1m9mgy2.getDepthTextureView()
         : field_417__GpuTextureView_rzu2ww;
      GpuTextureView var4 = Ес && л != null && л.width == var1.width && л.height == var1.height ? л.getDepthTextureView() : var3;
      var0.bindTexture(НOЕ, var3, var2);
      var0.bindTexture(НOЗ, var4, var2);
   }

   private static record DeferredModel(Model model, LivingEntityRenderState state, Pose entry, int light, int overlay, int color, float depthPass) {
   }
}
