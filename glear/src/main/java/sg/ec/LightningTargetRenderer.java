package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.DynamicUniformStorage;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sg.mx.RenderPipelinesAccessor;

public final class LightningTargetRenderer {
   public static final String ап = "Auto";
   public static final String аЫ = null;
   public static final String а诶 = null;
   private static final String ЩЕх = new String("target/lightning_line");
   private static final String ЩЕ必 = new String("target/lightning");
   private static final String ЩЕП = new String("LightningLine");
   private static final String ЩЕф = new String("dimasik");
   private static final String ЩЕШ = new String("Lightning TargetESP disabled after a render failure");
   private static final String ЩЕн = new String("LightningLine");
   private static final String ЩЕ_ = new String("Dimasik TargetESP lightning blur horizontal");
   private static final String ЩЕу = new String("Dimasik TargetESP lightning blur vertical");
   private static final String ЩЕI = new String("LightningComposite");
   private static final String ЩЕы = new String("Sampler0");
   private static final String ЩЕш = new String("LightningBlur");
   private static final String ЩЕц = new String("Sampler0");
   private static GpuBuffer й;
   private static long НФ;
   private static GpuBuffer Я;
   private static GpuSampler field_417__GpuSampler_f3n2eg;
   private static TextureTarget ж;
   private static TextureTarget щ;
   private static TextureTarget field_37;
   private static long НЮ;
   private static float хВ;
   private static boolean Щ2;
   private static final String ЩЗЕ = new String("Always");
   private static final String ЩЗЗ = new String("Never");
   private static final String ЩЗх = new String("Dimasik TargetESP lightning capture");
   private static final String ЩЗ必 = new String("Dimasik TargetESP lightning blur A");
   private static final float ЩЕл = 12.0F;
   private static final float ЩЕД = 0.007843138F;
   private static final String ЩЗП = new String("Dimasik TargetESP lightning blur B");
   private static final float ЩЕР = 0.016666668F;
   private static final float ЩЕз = 1.0E9F;
   private static final float ЩЕр = 0.05F;
   private static final float ЩЕГ = 0.75F;
   private static final float ЩЕт = 0.16F;
   private static final double ЩЕА = 0.35;
   private static final int ЩЕг = -16777216;
   private static final int ЩЕЖ = 16718349;
   private static final float ЩЕЭ = 0.5F;
   private static final float ЩЕЙ = 0.085F;
   private static final float ЩЕФ = 10.0F;
   private static final float ЩЕЮ = 22.0F;
   private static final float ЩЕъ = 0.4F;
   private static final float ЩЕЛ = 9.0F;
   private static final float ЩЕO = 6.0F;
   private static final float ЩЕТ = 1.3F;
   private static final float ЩЕЧ = (float) (Math.PI * 2);
   private static final float ЩЕв = 0.08F;
   private static final float ЩЕж = 0.42F;
   private static final float ЩЕщ = 0.3F;
   private static final float ЩЕ7 = 0.55F;
   private static final float ЩЕl = 0.45F;
   private static final float ЩЕо = 0.01F;
   private static final float ЩЕЪ = 0.16F;
   private static final float ЩЕй = 1.7F;
   private static final float ЩЕЯ = 2.1F;
   private static final float ЩЕЦ = (float) Math.PI;
   private static final float ЩЕ4 = 0.6F;
   private static final float ЩЕя = 0.5F;
   private static final float ЩЕ5 = -1.0F;
   private static final float ЩЕэ = 0.85F;
   private static final float ЩЕ2 = 0.05F;
   private static final float ЩЕ6 = 0.67F;
   private static final float ЩЕ8 = 0.12F;
   private static final float ЩЕю = 0.9F;
   private static final float ЩЕм = 10.0F;
   private static final float ЩЕь = 0.5F;
   private static final float ЩЕи = 1.0E-4F;
   private static final float ЩЕе = 0.9F;
   private static final float ЩЕМ = 0.9F;
   private static final float ЩЕч = 1.0E-5F;
   private static final float ЩЕп = 0.3F;
   private static final float ЩЕЫ = 0.5F;
   private static final float ЩЕ诶 = 0.5F;
   private static final float ЩЕБ = 0.5F;
   private static final float ЩЕ西 = 0.5F;
   private static final float ЩЕК = 0.45F;
   private static final float ЩЕ弟 = 0.4F;
   private static final float ЩЕО = 0.4F;
   private static final float ЩЕВ = 0.4F;
   private static final float ЩЕЬ = 1.0E-5F;
   private static final float ЩЕУ = 0.75F;
   private static final float ЩЕб = 0.55F;
   private static final float ЩЕС = 0.7F;
   private static final float ЩЕд = 1.0E-5F;
   private static final float ЩЕИ = 3.0F;
   private static final int ЩЕ9 = 374761393;
   private static final int ЩЕк = 668265263;
   private static final int ЩЕ3 = 1274126177;
   private static final int ЩЕ衣 = 1274126177;
   private static final int ЩЕХ = 65535;
   private static final float ЩЕ1 = 32768.0F;
   private static final String ЩЗГ = new String("Dimasik TargetESP lightning fullscreen quad");
   private static final String ЩЗт = new String("Dimasik TargetESP lightning vertices");
   private static final float ЩЕ0 = 0.5F;
   private static final String ЩЗА = new String("Dimasik TargetESP lightning bloom composite");
   private static final String ЩЗг = new String("Dimasik TargetESP lightning");
   private static final String ЩЗЖ = new String("dimasik-target-lightning");
   private static final String ЩЗЭ = new String("target_lightning");
   private static final String ЩЗЙ = new String("target_lightning_depth");
   private static final String ЩЗФ = new String("esp/esp_fullscreen");
   private static final String ЩЗЮ = new String("target/lightning_blur");
   private static final double ЩЗН = 1.0E-8;
   private static final double ЩЗЩ = 0.5;
   private static final float ЩЗа = 36.0F;
   private static final int ЩЗс = 16777215;
   private static final String ЩЗъ = new String("Sampler0");
   private static final String ЩЗЛ = new String("LightningBlur");
   private static final String ЩЗO = new String("dimasik");
   private static final long ЩЗф = 8192L;
   private static final float ЩЗл = -1.0F;
   private static final float ЩЗД = -1.0F;
   private static final float ЩЗШ = -1.0F;
   private static final float ЩЗР = -1.0F;
   private static final long ЩЗз = 4L;
   private static final long ЩЗр = 4L;
   private static final String ЩЗТ = new String("pipeline/target_lightning_blur");
   private static final String ЩЗЧ = new String("esp/esp_fullscreen");
   private static final String ЩЗв = new String("target/lightning_composite");
   private static final String ЩЗж = new String("Sampler0");
   private static final String ЩЗщ = new String("LightningComposite");
   private static final String ЩЗ7 = new String("dimasik");
   private static final String ЩЗl = new String("pipeline/target_lightning_composite");
   private static final String ЩЗо = new String("Target lightning line UBO");
   private static final String ЩЗЪ = new String("Target lightning blur UBO");
   private static final String ЩЗй = new String("Target lightning composite UBO");
   private static final Minecraft 必 = Minecraft.getInstance();
   private static final Logger с = LoggerFactory.getLogger(ЩЗЖ);
   private static final List<Runnable> ЕЛ = new ArrayList<>();
   private static final BlendFunction field_41d__BlendFunction_iqyvbb = new BlendFunction(
      BlendFactor.SRC_ALPHA, BlendFactor.ONE, BlendFactor.ONE, BlendFactor.ZERO
   );
   private static final BlendFunction field_429__BlendFunction_iqyvbb = new BlendFunction(
      BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA, BlendFactor.ONE, BlendFactor.ONE_MINUS_SRC_ALPHA
   );
   private static final RenderPipeline Еэ = д(ЩЗЭ, CompareOp.ALWAYS_PASS);
   private static final RenderPipeline Е2 = д(ЩЗЙ, CompareOp.GREATER_THAN_OR_EQUAL);
   private static final RenderPipeline Е6 = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create()
         .withVertexShader(ResourceIdentifiers.core(ЩЗФ))
         .withFragmentShader(ResourceIdentifiers.core(ЩЗЮ))
         .withSampler(ЩЗъ)
         .withUniform(ЩЗЛ, UniformType.UNIFORM_BUFFER)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.TRIANGLE_STRIP)
         .withLocation(Identifier.fromNamespaceAndPath(ЩЗO, ЩЗТ))
         .build()
   );
   private static final RenderPipeline Е8 = RenderPipelinesAccessor.register(
      RenderPipelineBuilder.create()
         .withVertexShader(ResourceIdentifiers.core(ЩЗЧ))
         .withFragmentShader(ResourceIdentifiers.core(ЩЗв))
         .withSampler(ЩЗж)
         .withUniform(ЩЗщ, UniformType.UNIFORM_BUFFER)
         .withBlend(field_429__BlendFunction_iqyvbb)
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION, PrimitiveTopology.TRIANGLE_STRIP)
         .withLocation(Identifier.fromNamespaceAndPath(ЩЗ7, ЩЗl))
         .build()
   );
   private static final DynamicUniformStorage<LightningTargetRenderer.ProjectionContext> field_417__DynamicUniformStorage_ih8j0q = new DynamicUniformStorage(
      ЩЗо, 96, 256
   );
   private static final DynamicUniformStorage<LightningTargetRenderer.FloatValue> field_41d__DynamicUniformStorage_ih8j0q = new DynamicUniformStorage(
      ЩЗЪ, 16, 256
   );
   private static final DynamicUniformStorage<LightningTargetRenderer.FloatValue> field_429__DynamicUniformStorage_ih8j0q = new DynamicUniformStorage(
      ЩЗй, 16, 256
   );

   private static void IН() {
      for (int var0 = 0; var0 < ЕЛ.size(); var0++) {
         try {
            ЕЛ.get(var0).run();
         } catch (Throwable var2) {
         }
      }

      ЕЛ.clear();
   }

   private static void 弟(CommandEncoder var0, GpuTextureView var1, TextureTarget var2, float var3, String var4) {
      GpuBufferSlice var5 = field_41d__DynamicUniformStorage_ih8j0q.writeUniform(new LightningTargetRenderer.FloatValue(var3));
      RenderPass var6 = var0.createRenderPass(() -> var4, var2.getColorTextureView(), Optional.of(new Vector4f(0.0F)), null, OptionalDouble.empty());

      try {
         var6.setPipeline(Е6);
         var6.setUniform(ЩЕш, var5);
         var6.bindTexture(ЩЕц, var1, method_5f1f__GpuSampler_f3n2eg());
         var6.setVertexBuffer(0, Я.slice());
         var6.draw(4, 1, 0, 0);
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   public static void 弟(Camera var0, float var1, LivingEntity var2, float var3, int var4, boolean var5, String var6, boolean var7, float var8) {
      if (!Щ2 && var0 != null && var2 != null && !(var3 <= 0.007843138F) && 必.level != null && 必.player != null) {
         try {
            衣(var0, var1, var2, var3, var4, var5, var6, var7, var8);
         } catch (Throwable var10) {
            Щ2 = true;
            с.error(ЩЕШ, var10);
            IЩ();
         }
      }
   }

   private static Matrix4f method_433__Matrix4f_1s5ad83() {
      Matrix4f var0 = ScreenProjection.getProjectionMatrixCopy();
      Matrix4f var1 = ScreenProjection.getViewRotationMatrixCopy();
      return var0 != null && var1 != null ? var0.mul(var1) : null;
   }

   private static int 衣(int var0, int var1, float var2) {
      float var3 = Mth.clamp(var2, 0.0F, 1.0F);
      int var4 = Mth.lerpInt(var3, var0 >>> 24 & 0xFF, var1 >>> 24 & 0xFF);
      int var5 = Mth.lerpInt(var3, var0 >>> 16 & 0xFF, var1 >>> 16 & 0xFF);
      int var6 = Mth.lerpInt(var3, var0 >>> 8 & 0xFF, var1 >>> 8 & 0xFF);
      int var7 = Mth.lerpInt(var3, var0 & 0xFF, var1 & 0xFF);
      return var4 << 24 | var5 << 16 | var6 << 8 | var7;
   }

   private static void К(int var0, int var1) {
      int var2 = Math.max(1, var0 / 2);
      int var3 = Math.max(1, var1 / 2);
      if (ж == null || ж.width != var0 || ж.height != var1) {
         弟(ж);
         ж = new TextureTarget(ЩЗх, var0, var1, false, GpuFormat.RGBA8_UNORM);
      }

      if (щ == null || щ.width != var2 || щ.height != var3) {
         弟(щ);
         щ = new TextureTarget(ЩЗ必, var2, var3, false, GpuFormat.RGBA8_UNORM);
      }

      if (field_37 == null || field_37.width != var2 || field_37.height != var3) {
         弟(field_37);
         field_37 = new TextureTarget(ЩЗП, var2, var3, false, GpuFormat.RGBA8_UNORM);
      }
   }

   private static float 弟(int var0, int var1, int var2, int var3, float var4) {
      float var5 = 弟(var0, var1, var3 * 4 + var2);
      float var6 = 弟(var0, var1, (var3 + 1) * 4 + var2);
      float var7 = var4 * var4 * (3.0F - 2.0F * var4);
      return var5 + (var6 - var5) * var7;
   }

   private static void 衣(Camera var0, float var1, LivingEntity var2, float var3, int var4, boolean var5, String var6, boolean var7, float var8) {
      RenderTarget var9 = 必.gameRenderer.mainRenderTarget();
      if (var9 != null && var9.width > 0 && var9.height > 0) {
         К(var9.width, var9.height);
         弟(RenderSystem.getDevice());
         long var10 = System.nanoTime();
         float var12 = НЮ == 0L ? 0.016666668F : Math.min((float)(var10 - НЮ) / 1.0E9F, 0.05F);
         НЮ = var10;
         хВ += var12;
         Vec3 var13 = var0.position();
         float var14 = (float)(Mth.lerp((double)var1, var2.xOld, var2.getX()) - var13.x);
         float var15 = (float)(Mth.lerp((double)var1, var2.yOld, var2.getY()) - var13.y);
         float var16 = (float)(Mth.lerp((double)var1, var2.zOld, var2.getZ()) - var13.z);
         float var17 = var2.getBbHeight();
         float var18 = var2.getBbWidth() * 0.75F + 0.16F;
         int var19 = var4;
         if (var5 && var2.hurtTime > 0) {
            float var20 = Math.max(0.0F, (float)var2.hurtTime - var1);
            float var21 = Math.max(1.0F, (float)var2.hurtDuration);
            float var22 = Mth.clamp(var20 / var21, 0.0F, 1.0F);
            float var23 = (float)Math.pow((double)var22, 0.35);
            var19 = 衣(var4, var4 & 0xFF000000 | 16718349, var23);
         }

         boolean var30 = 弟(var6, var13, var2);
         RenderPipeline var31 = var30 ? Е2 : Еэ;
         Matrix4f var32 = method_433__Matrix4f_1s5ad83();
         if (var32 != null) {
            float var33 = var15 + var17 * 0.5F;
            double var24 = Math.sqrt((double)(var14 * var14 + var33 * var33 + var16 * var16));
            float var26 = 弟(0.085F, var24, var32, var9.height);
            MeshData var27 = 弟(var14, var15, var16, var17, var18, var19, var3, 10.0F, 1.0F);
            if (var27 != null) {
               弟(var27, var31, var32, var9.width, var9.height, ж.getColorTextureView(), var9.useDepth ? var9.getDepthTextureView() : null, true);
               弟(var9, var26, var3, var7, var8);
            }

            MeshData var28 = 弟(var14, var15, var16, var17, var18, var19, var3, 22.0F, 0.4F);
            弟(var28, var31, var32, var9.width, var9.height, var9.getColorTextureView(), var9.useDepth ? var9.getDepthTextureView() : null, false);
            MeshData var29 = 弟(var14, var15, var16, var17, var18, var19, var3, 9.0F, 1.0F);
            弟(var29, var31, var32, var9.width, var9.height, var9.getColorTextureView(), var9.useDepth ? var9.getDepthTextureView() : null, false);
         }
      }
   }

   private static void 弟(MeshData var0, RenderPipeline var1, Matrix4f var2, int var3, int var4, GpuTextureView var5, GpuTextureView var6, boolean var7) {
      if (var0 != null && var5 != null) {
         MeshData var8 = var0;

         label82: {
            try {
               ByteBuffer var9 = var0.vertexBuffer();
               int var10 = var9.remaining();
               if (var10 <= 0) {
                  break label82;
               }

               l(var10);
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               var11.writeToBuffer(й.slice(0L, (long)var10), var9);
               GpuBufferSlice var12 = field_417__DynamicUniformStorage_ih8j0q.writeUniform(
                  new LightningTargetRenderer.ProjectionContext(var2, (float)var3, (float)var4)
               );
               RenderPass var13 = var11.createRenderPass(
                  () -> ЩЗг, var5, var7 ? Optional.of(new Vector4f(0.0F)) : Optional.empty(), var6, OptionalDouble.empty()
               );

               try {
                  var13.setPipeline(var1);
                  var13.setUniform(ЩЕн, var12);
                  var13.setVertexBuffer(0, й.slice());
                  DrawState var14 = var0.drawState();
                  AutoStorageIndexBuffer var15 = RenderSystem.getSequentialBuffer(var14.primitiveTopology());
                  var13.setIndexBuffer(var15.getBuffer(var14.indexCount()), var15.type());
                  var13.drawIndexed(var14.indexCount(), 1, 0, 0, 0);
               } catch (Throwable var18) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var17) {
                        var18.addSuppressed(var17);
                     }
                  }

                  throw var18;
               }

               if (var13 != null) {
                  var13.close();
               }
            } catch (Throwable var19) {
               if (var0 != null) {
                  try {
                     var8.close();
                  } catch (Throwable var16) {
                     var19.addSuppressed(var16);
                  }
               }

               throw var19;
            }

            if (var0 != null) {
               var0.close();
            }

            return;
         }

         if (var0 != null) {
            var0.close();
         }
      }
   }

   public static void Iж() {
      field_417__DynamicUniformStorage_ih8j0q.endFrame();
      field_41d__DynamicUniformStorage_ih8j0q.endFrame();
      field_429__DynamicUniformStorage_ih8j0q.endFrame();
      IН();
   }

   private static MeshData 弟(float var0, float var1, float var2, float var3, float var4, int var5, float var6, float var7, float var8) {
      BufferBuilder var9 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.LINES, DefaultVertexFormat.POSITION_COLOR_NORMAL_LINE_WIDTH);
      byte var10 = 3;
      byte var11 = 3;
      float var12 = хВ * 6.0F;
      int var13 = (int)var12;
      float var14 = var12 - (float)var13;
      float var15 = 1.3F;
      float var16 = (float) (Math.PI * 2);

      for (int var17 = 0; var17 < var10; var17++) {
         float var18 = хВ * var15 + (float)var17 / (float)var10;
         int var19 = (int)Math.floor((double)var18);
         float var20 = var18 - (float)var19;
         float var21 = Mth.clamp(var20 / 0.08F, 0.0F, 1.0F);
         float var22 = 1.0F - Mth.clamp((var20 - 0.42F) / 0.3F, 0.0F, 1.0F);
         float var23 = Mth.clamp(0.55F + 0.45F * 弟(var17, 900, 0, var13, var14), 0.0F, 1.0F);
         float var24 = var21 * var22 * var23;
         if (!(var24 <= 0.01F)) {
            float var25 = var6 * var24 * var8;
            float var26 = var3 * 0.16F * (float)Math.sin((double)(хВ * 1.7F + (float)var17 * 2.1F));
            float var27 = 弟(var17, 11, var19) * (float) Math.PI;
            float var28 = 0.6F + 0.5F * Math.abs(弟(var17, 12, var19));
            float var29 = 弟(var17, 13, var19) >= 0.0F ? 1.0F : -1.0F;
            float var30 = var1 + var3 * (0.85F + 0.05F * 弟(var17, 14, var19));
            float var31 = var3 * 0.67F;
            float var32 = var4 * (1.0F + 0.12F * 弟(var17, 15, var19));
            float var33 = 0.0F;
            float var34 = 0.0F;
            float var35 = 0.0F;

            for (int var36 = 0; var36 <= var11; var36++) {
               float var37 = (float)var36 / (float)var11;
               float var38 = var27 + хВ * 0.9F + var29 * var28 * var16 * var37;
               float var39 = var0 + (float)Math.cos((double)var38) * var32;
               float var40 = var2 + (float)Math.sin((double)var38) * var32;
               float var41 = var30 - var31 * var37 + var26;
               if (var7 == 10.0F && var36 > 0 && var36 < var11) {
                  SurfaceLightingRenderer.addLight(var39, var41, var40, 0.5F, Ы(var5, var25));
               }

               if (var36 > 0) {
                  int var42 = (var17 * 131 + var36) * 17 + var19 * 101 | 1;
                  弟(var9, var33, var34, var35, var39, var41, var40, 4, var7, var25, var25, var5, var42, 0, var13, var14);
               }

               var33 = var39;
               var34 = var41;
               var35 = var40;
            }
         }
      }

      return var9.build();
   }

   private static void 衣(GpuBuffer var0) {
      if (var0 != null) {
         ЕЛ.add(() -> {
            if (!var0.isClosed()) {
               var0.close();
            }
         });
      }
   }

   private static GpuSampler method_5f1f__GpuSampler_f3n2eg() {
      if (field_417__GpuSampler_f3n2eg == null) {
         field_417__GpuSampler_f3n2eg = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
      }

      return field_417__GpuSampler_f3n2eg;
   }

   private LightningTargetRenderer() {
   }

   private static void 弟(RenderTarget var0, float var1, float var2, boolean var3, float var4) {
      if (ж != null && щ != null && field_37 != null && Я != null) {
         CommandEncoder var5 = RenderSystem.getDevice().createCommandEncoder();
         弟(var5, ж.getColorTextureView(), field_37, var1, ЩЕ_);
         弟(var5, field_37.getColorTextureView(), щ, -var1 * 0.5F, ЩЕу);
         if (var3) {
            GlowDistortionRenderer.З.У(щ, var4);
         }

         GpuBufferSlice var6 = field_429__DynamicUniformStorage_ih8j0q.writeUniform(new LightningTargetRenderer.FloatValue(var2));
         RenderPass var7 = var5.createRenderPass(() -> ЩЗА, var0.getColorTextureView(), Optional.empty(), null, OptionalDouble.empty());

         try {
            var7.setPipeline(Е8);
            var7.setUniform(ЩЕI, var6);
            var7.bindTexture(ЩЕы, щ.getColorTextureView(), method_5f1f__GpuSampler_f3n2eg());
            var7.setVertexBuffer(0, Я.slice());
            var7.draw(4, 1, 0, 0);
         } catch (Throwable var11) {
            if (var7 != null) {
               try {
                  var7.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var7 != null) {
            var7.close();
         }
      }
   }

   private static void IЩ() {
      弟(ж);
      弟(щ);
      弟(field_37);
      ж = null;
      щ = null;
      field_37 = null;
      衣(й);
      й = null;
      НФ = 0L;
      衣(Я);
      Я = null;
      field_417__GpuSampler_f3n2eg = null;
   }

   private static int Ы(int var0, float var1) {
      int var2 = Math.round((float)(var0 >>> 24 & 0xFF) * Mth.clamp(var1, 0.0F, 1.0F));
      return var2 << 24 | var0 & 16777215;
   }

   private static float 弟(int var0, int var1, int var2) {
      int var3 = var0 * 374761393 + var1 * 668265263 + var2 * 1274126177;
      var3 = (var3 ^ var3 >>> 13) * 1274126177;
      var3 ^= var3 >>> 16;
      return (float)(var3 & 65535) / 32768.0F - 1.0F;
   }

   public static void Iс() {
      IЩ();
      IН();
      НЮ = 0L;
      хВ = 0.0F;
      Щ2 = false;
   }

   private static void l(int var0) {
      if (й == null || й.isClosed() || НФ < (long)var0) {
         衣(й);
         long var1 = 8192L;

         while (var1 < (long)var0) {
            var1 <<= 1;
         }

         й = RenderSystem.getDevice().createBuffer(() -> ЩЗт, 40, var1);
         НФ = var1;
      }
   }

   private static boolean 弟(String var0, Vec3 var1, LivingEntity var2) {
      if (ЩЗЕ.equalsIgnoreCase(var0)) {
         return true;
      } else if (!ЩЗЗ.equalsIgnoreCase(var0) && 必.level != null) {
         AABB var3 = var2.getBoundingBox();
         Vec3 var4 = new Vec3(Mth.clamp(var1.x, var3.minX, var3.maxX), Mth.clamp(var1.y, var3.minY, var3.maxY), Mth.clamp(var1.z, var3.minZ, var3.maxZ));
         if (var4.distanceToSqr(var1) < 1.0E-8) {
            return false;
         } else {
            BlockHitResult var5 = 必.level.clip(new ClipContext(var1, var4, Block.OUTLINE, Fluid.NONE, 必.player));
            return var5.getType() != Type.MISS;
         }
      } else {
         return false;
      }
   }

   private static void 弟(TextureTarget var0) {
      if (var0 != null) {
         ЕЛ.add(var0::destroyBuffers);
      }
   }

   private static void 弟(GpuDevice var0) {
      if (Я == null || Я.isClosed()) {
         Я = null;
         float[] var1 = new float[]{-1.0F, -1.0F, 0.0F, 1.0F, -1.0F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F};
         ByteBuffer var2 = ByteBuffer.allocateDirect(var1.length * 4).order(ByteOrder.nativeOrder());

         for (float var6 : var1) {
            var2.putFloat(var6);
         }

         var2.flip();
         Я = var0.createBuffer(() -> ЩЗГ, 40, (long)var1.length * 4L);
         var0.createCommandEncoder().writeToBuffer(Я.slice(0L, (long)var1.length * 4L), var2);
      }
   }

   public static void 弟(Camera var0, float var1, LivingEntity var2, float var3, int var4, boolean var5, String var6) {
      弟(var0, var1, var2, var3, var4, var5, var6, false, 12.0F);
   }

   private static float 弟(float var0, double var1, Matrix4f var3, int var4) {
      float var5 = (float)Math.sqrt((double)(var3.m01() * var3.m01() + var3.m11() * var3.m11() + var3.m21() * var3.m21()));
      float var6 = var5 * (float)var4 / (2.0F * (float)Math.max(var1, 0.5));
      return Mth.clamp(var0 * var6, 1.0F, 36.0F);
   }

   private static RenderPipeline д(String var0, CompareOp var1) {
      return RenderPipelinesAccessor.register(
         RenderPipelineBuilder.create()
            .withVertexShader(ResourceIdentifiers.core(ЩЕх))
            .withFragmentShader(ResourceIdentifiers.core(ЩЕ必))
            .withUniform(ЩЕП, UniformType.UNIFORM_BUFFER)
            .withBlend(field_41d__BlendFunction_iqyvbb)
            .withDepthTest(var1)
            .withDepthWrite(false)
            .withCull(false)
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR_NORMAL_LINE_WIDTH, PrimitiveTopology.LINES)
            .withLocation(Identifier.fromNamespaceAndPath(ЩЕф, "pipeline/" + var0))
            .build()
      );
   }

   private static void 弟(BufferBuilder var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      float var10 = var4 - var1;
      float var11 = var5 - var2;
      float var12 = var6 - var3;
      float var13 = (float)Math.sqrt((double)(var10 * var10 + var11 * var11 + var12 * var12));
      if (!(var13 < 1.0E-5F)) {
         float var14 = 1.0F / var13;
         float var15 = var10 * var14;
         float var16 = var11 * var14;
         float var17 = var12 * var14;
         var0.addVertex(var1, var2, var3).setColor(var7).setNormal(var15, var16, var17).setLineWidth(var9);
         var0.addVertex(var4, var5, var6).setColor(var8).setNormal(var15, var16, var17).setLineWidth(var9);
      }
   }

   private static void 弟(
      BufferBuilder var0,
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      int var13,
      int var14,
      float var15
   ) {
      float var16 = var4 - var1;
      float var17 = var5 - var2;
      float var18 = var6 - var3;
      float var19 = (float)Math.sqrt((double)(var16 * var16 + var17 * var17 + var18 * var18));
      if (var7 > 0 && !(var19 < 1.0E-4F)) {
         float var20 = var16 / var19;
         float var21 = var17 / var19;
         float var22 = var18 / var19;
         float var23 = Math.abs(var21) < 0.9F ? 0.0F : 1.0F;
         float var24 = Math.abs(var21) < 0.9F ? 1.0F : 0.0F;
         float var25 = -var22 * var24;
         float var26 = var22 * var23;
         float var27 = var20 * var24 - var21 * var23;
         float var28 = (float)Math.sqrt((double)(var25 * var25 + var26 * var26 + var27 * var27));
         if (var28 < 1.0E-5F) {
            var28 = 1.0F;
         }

         var25 /= var28;
         var26 /= var28;
         var27 /= var28;
         float var29 = var21 * var27 - var22 * var26;
         float var30 = var22 * var25 - var20 * var27;
         float var31 = var20 * var26 - var21 * var25;
         float var32 = 弟(var12, 0, 0, var14, var15);
         float var33 = 弟(var12, 1, 0, var14, var15);
         float var34 = var19 * 0.3F;
         float var35 = (var1 + var4) * 0.5F + (var25 * var32 + var29 * var33) * var34;
         float var36 = (var2 + var5) * 0.5F + (var26 * var32 + var30 * var33) * var34;
         float var37 = (var3 + var6) * 0.5F + (var27 * var32 + var31 * var33) * var34;
         float var38 = (var9 + var10) * 0.5F;
         弟(var0, var1, var2, var3, var35, var36, var37, var7 - 1, var8, var9, var38, var11, var12 * 2 + 7, var13, var14, var15);
         弟(var0, var35, var36, var37, var4, var5, var6, var7 - 1, var8, var38, var10, var11, var12 * 2 + 9, var13, var14, var15);
         if (var13 < 2 && var7 >= 2 && 弟(var12, 2, 0, var14, var15) > 0.45F) {
            float var39 = 弟(var12, 3, 0, var14, var15);
            float var40 = 弟(var12, 4, 0, var14, var15);
            float var41 = var20 * 0.4F + var25 * var39 + var29 * var40;
            float var42 = var21 * 0.4F + var26 * var39 + var30 * var40;
            float var43 = var22 * 0.4F + var27 * var39 + var31 * var40;
            float var44 = (float)Math.sqrt((double)(var41 * var41 + var42 * var42 + var43 * var43));
            if (var44 < 1.0E-5F) {
               var44 = 1.0F;
            }

            float var45 = var19 * 0.75F / var44;
            弟(
               var0,
               var35,
               var36,
               var37,
               var35 + var41 * var45,
               var36 + var42 * var45,
               var37 + var43 * var45,
               Math.min(var7 - 1, 3),
               var8 * 0.55F,
               var38 * 0.7F,
               0.0F,
               var11,
               var12 * 3 + 13,
               var13 + 1,
               var14,
               var15
            );
         }
      } else {
         弟(var0, var1, var2, var3, var4, var5, var6, Ы(var11, var9), Ы(var11, var10), var8);
      }
   }

   private static record FloatValue(float value) implements DynamicUniform {
      public void write(ByteBuffer var1) {
         var1.putFloat(this.value).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
      }
   }

   private static record ProjectionContext(Matrix4f mvp, float screenWidth, float screenHeight) implements DynamicUniform {
      public void write(ByteBuffer var1) {
         this.mvp.get(var1);
         var1.position(var1.position() + 64);
         var1.putFloat(1.0F).putFloat(1.0F).putFloat(1.0F).putFloat(1.0F);
         var1.putFloat(this.screenWidth).putFloat(this.screenHeight).putFloat(0.0F).putFloat(0.0F);
      }
   }
}
