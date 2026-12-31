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
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.UUID;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class TargetBladeRenderer implements MinecraftAccess {
   private static final String ЕмЪ = new String("target_esp_crystal");
   private static final String Емй = new String("target_esp_crystal");
   private static final String ЕмЯ = new String("dead_chams");
   private static final String ЕмЦ = new String("dead_chams");
   private static final String Ем4 = new String("Sampler0");
   private static final String ЕьФ = new String("InSampler");
   private static final String ЕиЛ = new String("Sampler0");
   private static final String ЕиO = new String("Target blades");
   private static final String ЕиЧ = new String("Target blades geometry");
   private static final String Еив = new String("Target blades composite");
   private static final String Еиь = new String("target_blades");
   private static final String Еии = new String("target_blades_energy");
   private static final String Еие = new String("dimasik");
   private static TextureTarget 弟;
   private static UUID ъ;
   private static UUID Л;
   private static long хШ;
   private static long хР;
   private static float РФ;
   private static int з必;
   private static final String ЕиМ = new String("icons/world_render/bloom.png");
   private static final String Еич = new String("target_blades_glow");
   private static boolean 必н;
   private static final String Еип = new String("target_blades_glow_through");
   private static final String ЕиЫ = new String("dimasik/target_blades_composite");
   private static final String Еи诶 = new String("hands_fullscreen");
   private static final String ЕиБ = new String("target_blades_composite");
   private static final String Еи西 = new String("InSampler");
   private static final float Емя = 0.35F;
   private static final float Ем5 = 1.5F;
   private static final float Емэ = 0.8F;
   private static final long Ем2 = 65000000L;
   private static final float Ем6 = 0.01F;
   private static final float Ем8 = 1.0E9F;
   private static final float Емю = 0.05F;
   private static final float Емм = 0.55F;
   private static final float Емь = 0.72F;
   private static final float Еми = 0.17F;
   private static final double Еме = 0.57;
   private static final double ЕмМ = 0.7;
   private static final double Емч = Math.PI;
   private static final double Емп = 2.0;
   private static final double ЕмЫ = 0.27;
   private static final double Ем诶 = 0.54;
   private static final double ЕмБ = 2.0;
   private static final double Ем西 = 1.5;
   private static final double ЕмК = 1.7;
   private static final double Ем弟 = 0.09;
   private static final long ЕмО = 250000000L;
   private static final long ЕмВ = 250000000L;
   private static final double ЕмЬ = 0.5;
   private static final double ЕмУ = 0.5;
   private static final double Емб = 0.6;
   private static final double ЕмС = 1.1;
   private static final double Емд = 0.65;
   private static final float ЕмИ = 0.32F;
   private static final float Ем9 = 0.75F;
   private static final float Емк = 0.25F;
   private static final double Ем3 = 0.35;
   private static final float Ем衣 = 0.24F;
   private static final float ЕмХ = 0.7F;
   private static final float Ем1 = 0.018F;
   private static final float Емн = 0.2F;
   private static final float Ем_ = 0.025F;
   private static final float Ем0 = 0.2F;
   private static final float Ему = 0.26F;
   private static final float ЕмI = 0.22F;
   private static final float Емы = 0.23F;
   private static final float Емш = 0.04F;
   private static final float Емц = 0.8F;
   private static final float ЕьЕ = 0.23F;
   private static final double ЕьЗ = 1.6;
   private static final double ЕьН = 0.035;
   private static final float ЕьЩ = 0.012F;
   private static final float Еьа = 0.6F;
   private static final float Еьс = 0.36F;
   private static final double Еьх = 0.5;
   private static final double Еь必 = 0.5;
   private static final double ЕьП = 0.6;
   private static final double Еьф = 1.1;
   private static final float Еьл = 0.28F;
   private static final float ЕьД = 0.24F;
   private static final float ЕьШ = 0.14F;
   private static final double ЕьР = 0.39;
   private static final double Еьз = 1.0E-8;
   private static final float Еьр = 0.42F;
   private static final float ЕьГ = 1.25F;
   private static final float Еьт = 0.32F;
   private static final float ЕьА = 0.12F;
   private static final float Еьг = 0.19F;
   private static final float ЕьЖ = 1.05F;
   private static final float ЕьЭ = 0.38F;
   private static final float ЕьЙ = 0.14F;
   private static final Vec3[] Н = new Vec3[]{
      new Vec3(-0.09, 0.025, 0.0), new Vec3(0.0, 0.025, 0.042), new Vec3(0.09, 0.025, 0.0), new Vec3(0.0, 0.025, -0.042)
   };
   private static final float ЕьЮ = 1.02F;
   private static final double Еьъ = 0.5;
   private static final double ЕьЛ = 0.015;
   private static final double ЕьO = 0.4;
   private static final double ЕьТ = 0.16;
   private static final double ЕьЧ = 0.5;
   private static final float Еьв = 0.055F;
   private static final double Еьж = Math.PI;
   private static final double Еьщ = 2.0;
   private static final double Еь7 = 7.0;
   private static final double Еьl = 0.8;
   private static final double Еьо = 0.22;
   private static final double ЕьЪ = 0.65;
   private static final double Еьй = 0.75;
   private static final double ЕьЯ = 0.35;
   private static final double ЕьЦ = 0.65;
   private static final float Еь4 = 0.22F;
   private static final float Еья = 1.02F;
   private static final float Еь5 = -1.0F;
   private static final float Еьэ = 0.1F;
   private static final float Еь2 = 0.1F;
   private static final double Еь6 = 0.1;
   private static final double Еь8 = Math.PI;
   private static final double Еью = 0.5;
   private static final double Еьм = 0.12;
   private static final float Еьь = 0.22F;
   private static final float Еьи = 0.1F;
   private static final float Еье = 0.12F;
   private static final double ЕьМ = 0.12;
   private static final float Еьч = 0.55F;
   private static final float Еьп = 0.22F;
   private static final float ЕьЫ = 60.0F;
   private static final float Еь诶 = 0.22F;
   private static final float ЕьБ = 18.0F;
   private static final double Еь西 = 0.018;
   private static final float ЕьК = 0.55F;
   private static final float Еь弟 = 0.47F;
   private static final float ЕьО = 0.56F;
   private static final float ЕьВ = 0.42F;
   private static final float ЕьЬ = 0.32F;
   private static final float ЕьУ = -0.18F;
   private static final float Еьб = -0.025F;
   private static final float ЕьС = -0.045F;
   private static final float Еьд = 0.18F;
   private static final float ЕьИ = 0.025F;
   private static final float Еь9 = 0.045F;
   private static final float Еьк = -0.032F;
   private static final float Еь3 = -0.25F;
   private static final float Еь衣 = -0.032F;
   private static final float ЕьХ = 0.032F;
   private static final float Еь1 = -0.03F;
   private static final float Еьн = 0.032F;
   private static final float Еь_ = -0.08F;
   private static final float Еь0 = 0.065F;
   private static final float Еьу = -0.036F;
   private static final float ЕьI = 0.008F;
   private static final float Еьы = -0.036F;
   private static final float Еьш = 0.036F;
   private static final float Еьц = 0.008F;
   private static final float ЕиЕ = 0.036F;
   private static final float ЕиЗ = -0.045F;
   private static final float ЕиН = -0.3F;
   private static final float ЕиЩ = -0.045F;
   private static final float Еиа = 0.045F;
   private static final float Еис = -0.25F;
   private static final float Еих = 0.045F;
   private static final float Еи必 = 0.08F;
   private static final double ЕиП = 1.0E-10;
   private static final float Еиф = 0.001F;
   private static final double Еил = 0.9;
   private static final double ЕиД = Math.PI;
   private static final double ЕиШ = 2.0;
   private static final double ЕиР = 20.0;
   private static final double Еиз = Math.PI;
   private static final double Еир = 2.0;
   private static final double ЕиГ = 20.0;
   private static final double Еит = 0.012;
   private static final double ЕиА = 0.012;
   private static final float Еиг = 0.5F;
   private static final float ЕиЖ = 0.5F;
   private static final float ЕиЭ = 255.0F;
   private static final float ЕиЙ = 255.0F;
   private static final float ЕиФ = 255.0F;
   private static final double ЕиЮ = 0.5;
   private static final double Еиъ = 0.5;
   private static final Vec3[] field_429__Vec3_1tpvibvArray1 = new Vec3[]{
      new Vec3(-0.068, 0.55, 0.0), new Vec3(0.0, 0.55, 0.032), new Vec3(0.068, 0.55, 0.0), new Vec3(0.0, 0.55, -0.032)
   };
   private static final Vec3 Еж = new Vec3(0.0, 0.79, 0.0);
   private static final float ЕиТ = 3.0F;
   private static final Vec3[] а = new Vec3[]{
      new Vec3(0.0, 0.0, 0.0),
      new Vec3(1.0, 0.0, 0.0),
      new Vec3(1.0, 1.0, 0.0),
      new Vec3(0.0, 1.0, 0.0),
      new Vec3(0.0, 0.0, 1.0),
      new Vec3(1.0, 0.0, 1.0),
      new Vec3(1.0, 1.0, 1.0),
      new Vec3(0.0, 1.0, 1.0)
   };
   private static final int[][] field_429__intArray2 = new int[][]{{0, 1, 2, 3}, {5, 4, 7, 6}, {4, 0, 3, 7}, {1, 5, 6, 2}, {3, 2, 6, 7}, {4, 5, 1, 0}};
   private static final float Еиж = 0.36F;
   private static final double Еищ = -0.09;
   private static final double Еи7 = 0.025;
   private static final double Еиl = 0.025;
   private static final double Еио = 0.042;
   private static final double ЕиЪ = 0.09;
   private static final double Еий = 0.025;
   private static final double ЕиЯ = 0.025;
   private static final double ЕиЦ = -0.042;
   private static final double Еи4 = -0.068;
   private static final double Еия = 0.55;
   private static final double Еи5 = 0.55;
   private static final double Еиэ = 0.032;
   private static final double Еи2 = 0.068;
   private static final double Еи6 = 0.55;
   private static final double Еи8 = 0.55;
   private static final double Еию = -0.032;
   private static final double Еим = 0.79;
   private static final RenderPipeline Зl = ч(Еиь, true);
   private static final RenderPipeline Зо = ч(Еии, false);
   private static final Identifier н = Identifier.fromNamespaceAndPath(Еие, ЕиМ);
   private static final RenderPipeline ЗЪ = Г(Еич, CompareOp.GREATER_THAN_OR_EQUAL);
   private static final RenderPipeline Зй = Г(Еип, CompareOp.ALWAYS_PASS);
   private static final RenderPipeline ЗЯ = RenderPipelineBuilder.create()
      .withLocation(ЕиЫ)
      .withVertexShader(ResourceIdentifiers.core(Еи诶))
      .withFragmentShader(ResourceIdentifiers.core(ЕиБ))
      .withDepthTest(CompareOp.ALWAYS_PASS)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
      .withSampler(Еи西)
      .build();
   private static final List<TargetBladeRenderer.BladeState> Зп = new ArrayList<>();
   private static final List<TargetBladeRenderer.MotionSample> ЗЫ = new ArrayList<>();
   private static int зП = 10;
   private static float РЮ = 0.64F;
   private static final float ЕиК = 0.64F;

   private static void ч(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, int var6, float var7) {
      ч(var0, var1, var2, var3, var4, var6, var7);
      ч(var0, var1, var2, var4, var5, var6, var7);
   }

   private static void ч(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, float var5, float var6, int var7, float var8) {
      Vec3 var9 = var4.scale((double)var5 * 0.5);
      Vec3 var10 = var3.scale((double)var6 * 0.5);
      Vec3[] var11 = new Vec3[]{var2.subtract(var9).subtract(var10), var2.subtract(var9).add(var10), var2.add(var9).add(var10), var2.add(var9).subtract(var10)};
      Vector4f var12 = ColorUtils.normalizedArgb(var7);

      for (int var13 = 0; var13 < var11.length; var13++) {
         Vec3 var14 = var11[var13];
         var0.addVertex(var1, (float)var14.x, (float)var14.y, (float)var14.z)
            .setUv(var13 < 2 ? 0.0F : 1.0F, var13 != 0 && var13 != 3 ? 0.0F : 1.0F)
            .setColor(var12.x, var12.y, var12.z, var8);
      }
   }

   private static void ч(BufferBuilder var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, float var9) {
      Matrix4f var10 = new Matrix4f(var1).translate(var2, var3, var4).scale(var5 - var2, var6 - var3, var7 - var4);

      for (int var11 = 0; var11 < field_429__intArray2.length; var11++) {
         int[] var12 = field_429__intArray2[var11];
         int var13 = ColorUtils.lerpRgbaVector(var8, -1, var11 % 2 == 0 ? 0.0F : 0.08F);
         ч(var0, var10, а[var12[0]], а[var12[1]], а[var12[2]], а[var12[3]], var13, var9);
      }
   }

   private static void Ч(BufferBuilder var0, RenderPipeline var1, boolean var2) {
      ч(var0, var1, 弟, var2, false);
   }

   private static void в(RenderTarget var0) {
      if (弟 == null) {
         弟 = new TextureTarget(ЕиO, var0.width, var0.height, true, GpuFormat.RGBA8_UNORM);
      } else if (弟.width != var0.width || 弟.height != var0.height) {
         弟.resize(var0.width, var0.height);
      }
   }

   private static float ЮМ(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private static void ч(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, float var5, int var6, float var7) {
      Vec3 var8 = var3.subtract(var2).cross(var4.subtract(var2)).normalize().scale((double)var5);
      if (!(var8.lengthSqr() < 1.0E-10) && !(var7 <= 0.001F)) {
         ч(var0, var1, var2.add(var8), var3.add(var8), var3.subtract(var8), var2.subtract(var8), var6, var7);
      }
   }

   public static void н(LivingEntity var0) {
      long var1 = System.nanoTime();
      if (var0 != null && var0.isAlive() && var1 - хШ >= 65000000L) {
         Л = var0.getUUID();
         хШ = var1;
      }
   }

   private static BufferBuilder method_30__BufferBuilder_3vl8vv() {
      return ManagedVertexBuffer.shared().begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR);
   }

   public static void ч(int var0, float var1, boolean var2) {
      зП = Math.clamp((long)var0, 3, 16);
      РЮ = Math.clamp(var1, 0.35F, 1.5F) * 0.8F;
      必н = var2;
   }

   private static RenderPipeline ч(String var0, boolean var1) {
      RenderPipelineBuilder var2 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation("dimasik/" + var0)
         .withVertexShader(ResourceIdentifiers.core(ЕмЪ))
         .withFragmentShader(ResourceIdentifiers.core(Емй))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(var1)
         .withCull(false)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.TRIANGLES);
      if (var1) {
         var2.withoutBlend();
      } else {
         var2.withBlend(BlendFunction.TRANSLUCENT);
      }

      return var2.build();
   }

   private static void ч(TargetBladeRenderer.BladeState var0, Vec3 var1) {
      float var2 = РФ - var0.Аl;
      Vec3 var3 = var1.subtract(var0.Е西).normalize();
      if (!(var0.Аl < 0.0F) && !(var2 >= 1.02F)) {
         var0.Еб = var0.ЕЬ;
         if (var2 < 0.0F) {
            var0.ЕК = var0.Е弟;
         } else if (var2 < 0.1F) {
            var0.Еб = method_30(var0.ЕУ, var0.ЕЬ, ЮМ(var2 / 0.1F)).normalize();
            var0.ЕК = var0.Е弟.subtract(var0.Еб.scale(Math.sin((double)var2 / 0.1 * Math.PI * 0.5) * 0.12));
         } else if (var2 < 0.22F) {
            float var4 = (var2 - 0.1F) / 0.12F;
            var0.ЕК = method_30(var0.Е弟.subtract(var0.Еб.scale(0.12)), var0.ЕВ, var4 * var4 * var4);
         } else if (var2 < 0.55F) {
            var0.ЕК = var0.ЕВ.add(var0.Еб.scale(Math.sin((double)((var2 - 0.22F) * 60.0F)) * Math.exp((double)(-(var2 - 0.22F) * 18.0F)) * 0.018));
         } else {
            float var5 = ЮМ((var2 - 0.55F) / 0.47F);
            var0.ЕК = method_30(var0.ЕВ, var0.Е西, var5);
            var0.Еб = method_30(var0.ЕЬ, var3, var5).normalize();
         }
      } else {
         var0.Аl = -1.0F;
         var0.ЕК = var0.Е西;
         var0.Еб = var3;
      }
   }

   public static void ил() {
      if (弟 != null) {
         弟.destroyBuffers();
      }

      弟 = null;
      Л = null;
      ъ = null;
      Зп.clear();
      ЗЫ.clear();
      РФ = 0.0F;
      хШ = 0L;
      хР = 0L;
   }

   private static void Ч(LivingEntity var0, float var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < зП && var2 < 2; var3++) {
         int var4 = (з必 + var3) % зП;
         TargetBladeRenderer.BladeState var5 = Зп.get(var4);
         if (!(var5.Аl >= 0.0F) || !(РФ - var5.Аl < 1.02F)) {
            var5.Е弟 = var5.ЕК;
            Vec3 var6 = new Vec3(var5.ЕК.x, 0.0, var5.ЕК.z).normalize();
            double var7 = (double)var0.getBbWidth() * 0.5 / Math.max(Math.abs(var6.x), Math.abs(var6.z)) + 0.015;
            var5.ЕО = var6.scale(var7).add(0.0, (double)var1 * (0.4 + (double)(var4 % 3) * 0.16), 0.0);
            var5.ЕЬ = var5.ЕО.subtract(var5.Е弟).normalize();
            var5.ЕУ = var5.Еб == null ? var5.ЕЬ : var5.Еб;
            var5.ЕВ = var5.ЕО.subtract(var5.ЕЬ.scale((double)РЮ * 0.5));
            var5.Аl = РФ + (float)var2 * 0.055F;

            for (int var9 = 0; var9 < 7; var9++) {
               double var10 = (double)var9 * Math.PI * 2.0 / 7.0 + (double)var4;
               Vec3 var12 = var6.scale(0.8 + (double)(var9 % 3) * 0.22).add(Math.cos(var10) * 0.65, Math.sin(var10) * 0.75 + 0.35, Math.sin(var10) * 0.65);
               ЗЫ.add(new TargetBladeRenderer.MotionSample(var5.ЕО, var12, var5.Аl + 0.22F));
            }

            var2++;
         }
      }

      з必 = (з必 + 2) % зП;

      while (ЗЫ.size() > 70) {
         ЗЫ.removeFirst();
      }
   }

   private static void ч(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, float var4, int var5, float var6) {
      Vec3 var7 = Math.abs(var3.y) < 0.9 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var8 = var3.cross(var7).normalize();
      Vec3 var9 = var3.cross(var8).normalize();

      for (int var10 = 0; var10 < 20; var10++) {
         double var11 = (double)var10 * Math.PI * 2.0 / 20.0;
         double var13 = (double)(var10 + 1) * Math.PI * 2.0 / 20.0;
         Vec3 var15 = var8.scale(Math.cos(var11)).add(var9.scale(Math.sin(var11)));
         Vec3 var16 = var8.scale(Math.cos(var13)).add(var9.scale(Math.sin(var13)));
         ч(
            var0,
            var1,
            var2.add(var15.scale((double)var4)),
            var2.add(var16.scale((double)var4)),
            var2.add(var16.scale((double)var4 + 0.012)),
            var2.add(var15.scale((double)var4 + 0.012)),
            var5,
            var6
         );
      }
   }

   private static RenderPipeline Г(String var0, CompareOp var1) {
      return RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation("dimasik/" + var0)
         .withVertexShader(ResourceIdentifiers.core(ЕмЯ))
         .withFragmentShader(ResourceIdentifiers.core(ЕмЦ))
         .withDepthTest(var1)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(Ем4)
         .build();
   }

   public static boolean БЕ() {
      return 必н;
   }

   private static void ч(BufferBuilder var0, RenderPipeline var1, RenderTarget var2, boolean var3, boolean var4) {
      MeshData var5 = var0.build();

      label80: {
         try {
            if (var5 == null) {
               break label80;
            }

            DrawState var6 = var5.drawState();
            AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var6.primitiveTopology());
            GpuBuffer var8 = var7.getBuffer(var6.indexCount());
            GpuBufferSlice var9 = GpuStaging.uploadVertices(var5.vertexBuffer(), var6.format().getVertexSize());
            RenderPass var10 = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(
                  () -> ЕиЧ,
                  var2.getColorTextureView(),
                  var3 ? Optional.of(new Vector4f(0.0F)) : Optional.empty(),
                  var2.getDepthTextureView(),
                  var3 && 必н ? OptionalDouble.of(0.0) : OptionalDouble.empty()
               );

            try {
               RenderSystem.bindDefaultUniforms(var10);
               var10.setPipeline(var1);
               if (var4) {
                  AbstractTexture var11 = MC.getTextureManager().getTexture(н);
                  var10.bindTexture(ЕиЛ, var11.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               }

               var10.setVertexBuffer(0, var9);
               var10.setIndexBuffer(var8, var7.type());
               var10.drawIndexed(var6.indexCount(), 1, 0, 0, 0);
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
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var13) {
                  var16.addSuppressed(var13);
               }
            }

            throw var16;
         }

         if (var5 != null) {
            var5.close();
         }

         return;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   private static void ч(BufferBuilder var0, Matrix4f var1, int var2, float var3) {
      int var4 = ColorUtils.lerpRgbaVector(var2, -1, 0.56F);
      int var5 = ColorUtils.lerpRgbaVector(var2, -1, 0.42F);
      int var6 = ColorUtils.lerpRgbaVector(var2, -1, 0.32F);

      for (int var7 = 0; var7 < 4; var7++) {
         int var8 = (var7 + 1) % 4;
         int var9 = var7 % 2 == 0 ? var4 : var5;
         ч(var0, var1, Н[var7], field_429__Vec3_1tpvibvArray1[var7], field_429__Vec3_1tpvibvArray1[var8], Н[var8], var9, var3);
         ч(var0, var1, field_429__Vec3_1tpvibvArray1[var7], Еж, field_429__Vec3_1tpvibvArray1[var8], var9, var3);
      }

      ч(var0, var1, -0.18F, -0.025F, -0.045F, 0.18F, 0.025F, 0.045F, var5, var3);
      ч(var0, var1, -0.032F, -0.25F, -0.032F, 0.032F, -0.03F, 0.032F, var6, var3);

      for (int var10 = 0; var10 < 3; var10++) {
         float var11 = -0.08F - (float)var10 * 0.065F;
         ч(var0, var1, -0.036F, var11 - 0.008F, -0.036F, 0.036F, var11 + 0.008F, 0.036F, var4, var3);
      }

      ч(var0, var1, -0.045F, -0.3F, -0.045F, 0.045F, -0.25F, 0.045F, var4, var3);
   }

   private static Vec3 method_30(Vec3 var0, Vec3 var1, float var2) {
      return var0.add(var1.subtract(var0).scale((double)var2));
   }

   private TargetBladeRenderer() {
   }

   private static void ч(BufferBuilder var0, Matrix4f var1, Vec3 var2, Vec3 var3, Vec3 var4, int var5, float var6) {
      ч(var0, var1, var2, var5, var6);
      ч(var0, var1, var3, var5, var6);
      ч(var0, var1, var4, var5, var6);
   }

   public static void ч(WorldRenderEvent var0, LivingEntity var1, Vec3 var2, int var3, int var4, float var5) {
      if (MC.level != null && var0 != null && var1 != null && !(var5 <= 0.01F)) {
         RenderTarget var6 = MC.gameRenderer.mainRenderTarget();
         if (var6 != null && var6.getDepthTexture() != null && var6.width > 0 && var6.height > 0) {
            long var7 = System.nanoTime();
            float var9 = хР == 0L ? 0.0F : Math.clamp((float)(var7 - хР) / 1.0E9F, 0.0F, 0.05F);
            хР = var7;
            if (!MC.isPaused()) {
               РФ += var9;
            }

            if (!var1.getUUID().equals(ъ) || Зп.size() != зП) {
               ъ = var1.getUUID();
               Зп.clear();
               ЗЫ.clear();
               з必 = 0;

               for (int var10 = 0; var10 < зП; var10++) {
                  Зп.add(new TargetBladeRenderer.BladeState());
               }
            }

            float var29 = var1.getBbHeight();
            float var11 = var1.getBbWidth() * 0.55F + 0.72F * РЮ + 0.17F;
            Vec3 var12 = new Vec3(0.0, (double)var29 * 0.57, 0.0);
            Vec3 var13 = var2.subtract(var0.getCameraPosition());

            for (int var14 = 0; var14 < зП; var14++) {
               TargetBladeRenderer.BladeState var15 = Зп.get(var14);
               double var16 = (double)РФ * 0.7 + (double)var14 * Math.PI * 2.0 / (double)зП;
               var15.Е西 = new Vec3(
                  Math.cos(var16) * (double)var11,
                  (double)var29 * (0.27 + 0.54 * ((double)(var14 % 3) / 2.0)) + Math.sin((double)РФ * 1.5 + (double)var14 * 1.7) * 0.09,
                  Math.sin(var16) * (double)var11
               );
               if (var15.ЕК == null) {
                  var15.ЕК = var15.Е西;
               }
            }

            if (ъ.equals(Л)) {
               if (var7 - хШ < 250000000L) {
                  Ч(var1, var29);
               }

               Л = null;
            } else if (var7 - хШ > 250000000L) {
               Л = null;
            }

            Matrix4f var30 = new Matrix4f(var0.getPoseStack().last().pose()).translate((float)var13.x, (float)var13.y, (float)var13.z);
            BufferBuilder var31 = method_30__BufferBuilder_3vl8vv();

            for (int var32 = 0; var32 < зП; var32++) {
               TargetBladeRenderer.BladeState var17 = Зп.get(var32);
               ч(var17, var12);
               int var18 = ColorUtils.lerpRgbaVector(var3, var4, (float)(0.5 + 0.5 * Math.sin((double)РФ * 0.6 + (double)var32 * 1.1)));
               Vector3f var19 = new Vector3f((float)var17.Еб.x, (float)var17.Еб.y, (float)var17.Еб.z);
               Matrix4f var20 = new Matrix4f(var30)
                  .translate((float)var17.ЕК.x, (float)var17.ЕК.y, (float)var17.ЕК.z)
                  .rotate(new Quaternionf().rotationTo(new Vector3f(0.0F, 1.0F, 0.0F), var19))
                  .rotateY((float)Math.sin((double)(var17.Аl < 0.0F ? РФ : var17.Аl) * 0.65 + (double)var32) * 0.32F)
                  .scale(РЮ * (0.75F + var5 * 0.25F));
               ч(var31, var20, var18, var5);
               Vec3 var21 = var13.add(var17.ЕК).add(var17.Еб.scale((double)РЮ * 0.35));
               SurfaceLightingRenderer.addLight((float)var21.x, (float)var21.y, (float)var21.z, 0.24F, ColorUtils.withOpacity(var18, var5 * 0.7F));
               if (РФ - var17.Ао >= 0.018F) {
                  var17.Ю.addFirst(new TargetBladeRenderer.PositionSample(var17.ЕК, РФ));
                  var17.Ао = РФ;
               }

               while (!var17.Ю.isEmpty() && РФ - var17.Ю.getLast().time > 0.2F) {
                  var17.Ю.removeLast();
               }

               while (var17.Ю.size() > 12) {
                  var17.Ю.removeLast();
               }
            }

            в(var6);
            if (!必н) {
               弟.copyDepthFrom(var6);
            }

            Ч(var31, Зl, true);
            BufferBuilder var33 = method_30__BufferBuilder_3vl8vv();
            Vec3 var34 = var0.getCameraPosition().subtract(var2);

            for (TargetBladeRenderer.BladeState var38 : Зп) {
               TargetBladeRenderer.PositionSample var42 = null;

               for (TargetBladeRenderer.PositionSample var22 : var38.Ю) {
                  if (var42 != null) {
                     ч(var33, var30, var42.position, var22.position, var34, 0.025F * РЮ, var3, var5 * Math.max(0.0F, 1.0F - (РФ - var22.time) / 0.2F) * 0.26F);
                  }

                  var42 = var22;
               }

               float var46 = РФ - var38.Аl - 0.22F;
               if (var38.Аl >= 0.0F && var46 >= 0.0F && var46 < 0.23F) {
                  ч(var33, var30, var38.ЕО, var38.Еб, 0.04F + var46 * 0.8F, var3, var5 * (1.0F - var46 / 0.23F));
               }
            }

            ЗЫ.removeIf(var0x -> РФ - var0x.time > 0.36F);

            for (TargetBladeRenderer.MotionSample var39 : ЗЫ) {
               float var43 = РФ - var39.time;
               if (!(var43 < 0.0F)) {
                  Vec3 var47 = var39.position.add(var39.velocity.scale((double)var43)).add(0.0, (double)(-var43 * var43) * 1.6, 0.0);
                  ч(
                     var33,
                     var30,
                     var47,
                     var47.subtract(var39.velocity.scale(0.035)),
                     var34,
                     0.012F,
                     ColorUtils.lerpRgbaVector(var3, -1, 0.6F),
                     var5 * (1.0F - var43 / 0.36F)
                  );
               }
            }

            Ч(var33, Зо, false);
            BufferBuilder var37 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);

            for (int var40 = 0; var40 < зП; var40++) {
               TargetBladeRenderer.BladeState var44 = Зп.get(var40);
               int var48 = ColorUtils.lerpRgbaVector(var3, var4, (float)(0.5 + 0.5 * Math.sin((double)РФ * 0.6 + (double)var40 * 1.1)));
               int var49 = ColorUtils.lerpRgbaVector(var48, -1, 0.28F);
               float var23 = var44.Аl < 0.0F ? 0.0F : Math.max(0.0F, 1.0F - Math.abs(РФ - var44.Аl - 0.24F) / 0.14F);
               Vec3 var24 = var44.ЕК.add(var44.Еб.scale((double)РЮ * 0.39));
               Vec3 var25 = var44.Еб.cross(var34.subtract(var24));
               if (var25.lengthSqr() < 1.0E-8) {
                  Vector3f var26 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(MC.gameRenderer.mainCamera().rotation());
                  var25 = new Vec3((double)var26.x, (double)var26.y, (double)var26.z);
               }

               var25 = var25.normalize();
               ч(var37, var30, var24, var44.Еб, var25, РЮ * 0.42F, РЮ * 1.25F, var48, var5 * (0.32F + var23 * 0.12F));
               ч(var37, var30, var24, var44.Еб, var25, РЮ * 0.19F, РЮ * 1.05F, var49, var5 * (0.38F + var23 * 0.14F));
            }

            ч(var37, 必н ? Зй : ЗЪ, var6, false, true);
            RenderPass var41 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> Еив, var6.getColorTextureView(), Optional.empty());

            try {
               var41.setPipeline(ЗЯ);
               var41.bindTexture(ЕьФ, 弟.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
               var41.draw(3, 1, 0, 0);
            } catch (Throwable var28) {
               if (var41 != null) {
                  try {
                     var41.close();
                  } catch (Throwable var27) {
                     var28.addSuppressed(var27);
                  }
               }

               throw var28;
            }

            if (var41 != null) {
               var41.close();
            }
         }
      }
   }

   private static void ч(BufferBuilder var0, Matrix4f var1, Vec3 var2, int var3, float var4) {
      var0.addVertex(var1, (float)var2.x, (float)var2.y, (float)var2.z)
         .setUv(0.5F, 0.5F)
         .setColor((float)(var3 >> 16 & 0xFF) / 255.0F, (float)(var3 >> 8 & 0xFF) / 255.0F, (float)(var3 & 0xFF) / 255.0F, Math.clamp(var4, 0.0F, 1.0F));
   }

   private static final class BladeState {
      private Vec3 Е西;
      private Vec3 ЕК;
      private Vec3 Е弟;
      private Vec3 ЕО;
      private Vec3 ЕВ;
      private Vec3 ЕЬ;
      private Vec3 ЕУ;
      private Vec3 Еб;
      private float Аl = -1.0F;
      private float Ао = -1.0F;
      private final ArrayDeque<TargetBladeRenderer.PositionSample> Ю = new ArrayDeque<>();
      private static final float Нс必 = -1.0F;
      private static final float НсП = -1.0F;
   }

   private static record MotionSample(Vec3 position, Vec3 velocity, float time) {
   }

   private static record PositionSample(Vec3 position, float time) {
   }
}
