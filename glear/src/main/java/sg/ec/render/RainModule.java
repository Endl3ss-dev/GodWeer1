package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.ScissorState;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class RainModule extends Module {
   private static final int Рс = 32;
   private static final int Рх = 0;
   private static final int Р必 = 0;
   private static final int РП = 0;
   private static final int Рф = 0;
   private static final int Рл = 0;
   private static final double а4 = 0.0;
   private static final float Ши = 0.0F;
   private static final float Ше = 0.0F;
   private final SliderSetting reflectionStrengthSetting;
   private final SliderSetting distortionAndMotionSetting;
   private final SliderSetting reflectionSoftnessSetting;
   private final SliderSetting wetSurfaceDarkeningSetting;
   private final SliderSetting rainWaterActivitySetting;
   private final BooleanSetting walkingSplashesSetting;
   private final SliderSetting splashStrengthSetting;
   private final SliderSetting waveLifetimeSecondsSetting;
   private final BooleanSetting onlyDuringRainSetting;
   private final RenderPipeline ЗЙ;
   private final TextureTarget[] Щ;
   private final ProjectionMatrixBuffer[] field_417__ProjectionMatrixBuffer_2bmuvgArray1;
   private final Matrix4f[] field_417__Matrix4f_1s5ad83Array1;
   private final Matrix4f field_34;
   private final Matrix4f я;
   private final float[] field_5f;
   private TextureTarget 诶;
   private GpuBuffer field_435__GpuBuffer_wss5np;
   private ClientLevel и;
   private int РД;
   private int РШ;
   private int РР;
   private boolean 必о;
   private boolean 必Ъ;
   private boolean 必й;
   private Vec3 Ер;
   private boolean 必Я;
   private static boolean 必Ц;
   private static RenderTarget л;
   private static Matrix4f field_35;
   private static Matrix4f э;
   private final List<RainModule.RainParticle> Зя;
   private final List<RainModule.RainParticle> З5;
   private final float[] field_30;
   private final EventListener<PlayerTickEvent> playerTickEventListener;
   private ClientLevel field_435__ClientLevel_1pssm9g;
   private Vec3 ЕГ;
   private double ая;
   private boolean 必4;
   private int Рз;
   private int Рр;
   private int РГ;
   private static final String MODULE_NAME = new String("Rain");
   private static final String MODULE_DESCRIPTION = new String("Стабильные влажные отражения на поверхности");
   private static final String аъд = new String("Сила отражений");
   private static final float аъИ = 0.32F;
   private static final float аъ9 = 0.02F;
   private static final float аък = 0.01F;
   private static final String аъ3 = new String("Искажение и движение");
   private static final float аъ衣 = 0.4F;
   private static final float аъХ = 2.5F;
   private static final float аъ1 = 0.05F;
   private static final String аън = new String("Мягкость отражений");
   private static final float аъ_ = 0.72F;
   private static final float аъ0 = 0.2F;
   private static final float аъу = 0.02F;
   private static final String аъI = new String("Затемнение мокрой поверхности");
   private static final float аъы = 0.1F;
   private static final float аъш = 0.25F;
   private static final float аъц = 0.01F;
   private static final String аЛЕ = new String("Активность дождевой воды");
   private static final float аЛЗ = 1.35F;
   private static final float аЛН = 3.0F;
   private static final float аЛЩ = 0.05F;
   private static final String аЛа = new String("Брызги при ходьбе");
   private static final String аЛс = new String("Сила брызг");
   private static final float аЛх = 0.2F;
   private static final float аЛ必 = 0.05F;
   private static final String аЛП = new String("Время жизни волн (сек)");
   private static final float аЛф = 1.8F;
   private static final float аЛл = 0.6F;
   private static final float аЛД = 4.0F;
   private static final float аЛШ = 0.1F;
   private static final String аЛР = new String("Только во время дождя");
   private static final String аЛз = new String("dimasik/rain_effect");
   private static final String аЛр = new String("rain_effect");
   private static final String аЛГ = new String("rain_effect");
   private static final String аЛт = new String("RainEffectData");
   private static final String аЛА = new String("SceneSampler");
   private static final String аЛг = new String("MainDepthSampler");
   private static final String аЛЖ = new String("ReflectionSampler0");
   private static final String аЛЭ = new String("ReflectionSampler1");
   private static final String аЛЙ = new String("ReflectionSampler2");
   private static final float аЛФ = 0.01F;
   private static final String аЛЮ = new String("capture setup");
   private static final float аЛъ = -1.0F;
   private static final float аЛЛ = -1.0F;
   private static final float аЛO = 0.002F;
   private static final float аЛТ = 0.002F;
   private static final String аЛЧ = new String("reflection capture");
   private static final long аЛв = 240000L;
   private static final float аЛж = 20.0F;
   private static final String аЛщ = new String("SceneSampler");
   private static final String аЛ7 = new String("MainDepthSampler");
   private static final String аЛl = new String("RainEffectData");
   private static final String аЛо = new String("reflection composite");
   private static final long аЛЪ = 1408L;
   private static final double аЛй = 16.0;
   private static final float аЛЯ = 0.08F;
   private static final double аЛЦ = 0.008;
   private static final double аЛ4 = 0.54;
   private static final double аЛя = 0.44;
   private static final double аЛ5 = 0.5;
   private static final double аЛэ = 0.22;
   private static final double аЛ2 = -1.0;
   private static final double аЛ6 = 0.145;
   private static final double аЛ8 = 0.045;
   private static final double аЛю = 0.025;
   private static final double аЛм = 0.045;
   private static final float аЛь = 1.22F;
   private static final float аЛи = 0.86F;
   private static final float аЛе = 0.28F;
   private static final float аЛМ = 1000.0F;
   private static final float аЛч = 0.88F;
   private static final float аЛп = 0.24F;
   private static final double аЛЫ = 0.003;
   private static final float аЛ诶 = 4.0F;
   private static final float аЛБ = 4.0F;
   private static final double аЛ西 = Math.PI;
   private static final double аЛК = 2.0;
   private static final double аЛ弟 = 0.025;
   private static final double аЛО = 0.055;
   private static final float аЛВ = 1.8F;
   private static final double аЛЬ = 0.012;
   private static final double аЛУ = 0.018;
   private static final float аЛб = 1.5F;
   private static final double аЛС = 0.055;
   private static final double аЛд = 0.105;
   private static final float аЛИ = 0.75F;
   private static final float аЛ9 = 0.35F;
   private static final float аЛк = 1.45F;
   private static final double аЛ3 = 0.025;
   private static final double аЛ衣 = 0.11;
   private static final double аЛХ = 0.025;
   private static final float аЛ1 = 0.08F;
   private static final float аЛн = 0.01F;
   private static final float аЛ_ = 1.8F;
   private static final float аЛ0 = 1.25F;
   private static final double аЛу = Math.PI;
   private static final double аЛI = 2.0;
   private static final double аЛы = 2.0;
   private static final double аЛш = 11.0;
   private static final double аЛц = 14.0;
   private static final double аOЕ = 0.025;
   private static final double аOЗ = 0.08;
   private static final double аOН = Math.PI;
   private static final double аOЩ = 2.0;
   private static final double аOа = 0.006;
   private static final double аOс = 0.022;
   private static final float аOх = 2.4F;
   private static final double аO必 = 0.055;
   private static final double аOП = 0.075;
   private static final double аOф = 0.25;
   private static final double аOл = 0.015;
   private static final double аOД = 0.015;
   private static final double аOШ = 0.015;
   private static final double аOР = 0.015;
   private static final double аOз = 0.28;
   private static final double аOр = 0.72;
   private static final double аOГ = 9216.0;
   private static final int аOт = 73244475;
   private static final int аOА = 73244475;
   private static final int аOг = 16777215;
   private static final float аOЖ = 1.6777215E7F;
   private static final double аOЭ = 2304.0;
   private static final long аOЙ = 2304L;
   private static final float аOФ = 16.0F;
   private static final int аOЮ = Integer.MIN_VALUE;
   private static final int аOъ = Integer.MIN_VALUE;
   private static final float аOЛ = 16.0F;
   private static final float аOO = 16.0F;
   private static final double аOТ = 0.999;
   private static final double аOЧ = 0.001;
   private static final double аOв = 16.0;
   private static final double аOж = 16.0;
   private static final double аOщ = 0.45;
   private static final float аO7 = 0.55F;
   private static final float аOl = 0.55F;
   private static final String аOо = new String("Rain scene backup");
   private static final float аOЪ = 1.0E-6F;
   private static final float аOй = -1.0F;
   private static final float аOЯ = -1.0F;
   private static final float аOЦ = -1.0F;
   private static final float аO4 = 1.0E-6F;
   private static final float аOя = 0.68F;
   private static final float аO5 = 0.68F;
   private static final String аOэ = new String("resource release");
   private static final double аO2 = 16.0;
   private static final String аO6 = new String("Rain effect uniforms");
   private static final String аO8 = new String("Rain effect composite");

   private RainModule.SurfaceHeight ш(double var1, double var3, double var5) {
      int var7 = Mth.floor(var1);
      int sx = Mth.floor(var3);
      int sxx = Mth.floor(var5 + 0.25);
      double sxxx = var1 - (double)var7;
      double sxxxx = var3 - (double)sx;
      double sxxxxx = Double.NEGATIVE_INFINITY;
      MutableBlockPos sxxxxxx = new MutableBlockPos();

      for (int sxxxxxxx = sxx; sxxxxxxx >= sxx - 3; sxxxxxxx--) {
         sxxxxxx.set(var7, sxxxxxxx, sx);
         BlockState sxxxxxxxx = MC.level.getBlockState(sxxxxxx);
         if (!sxxxxxxxx.isAir()) {
            VoxelShape sxxxxxxxxx = sxxxxxxxx.getCollisionShape(MC.level, sxxxxxx);
            if (!sxxxxxxxxx.isEmpty()) {
               for (AABB sxxxxxxxxxx : sxxxxxxxxx.toAabbs()) {
                  if (!(sxxx < sxxxxxxxxxx.minX - 0.015)
                     && !(sxxx > sxxxxxxxxxx.maxX + 0.015)
                     && !(sxxxx < sxxxxxxxxxx.minZ - 0.015)
                     && !(sxxxx > sxxxxxxxxxx.maxZ + 0.015)) {
                     double sxxxxxxxxxxx = (double)sxxxxxxx + sxxxxxxxxxx.maxY;
                     if (sxxxxxxxxxxx <= var5 + 0.28 && var5 - sxxxxxxxxxxx <= 0.72) {
                        sxxxxx = Math.max(sxxxxx, sxxxxxxxxxxx);
                     }
                  }
               }
            }
         }
      }

      return Double.isFinite(sxxxxx) ? new RainModule.SurfaceHeight(sxxxxx) : null;
   }

   private void Зе() {
      this.и = null;
      this.РД = 0;
      this.РШ = 0;
      this.РР = 0;
      this.必о = false;
      this.必Ъ = false;
      this.必й = false;

      for (int var1 = 0; var1 < 3; var1++) {
         this.field_5f[var1] = Float.NaN;
         this.field_417__Matrix4f_1s5ad83Array1[var1].identity();
      }
   }

   public void ш(Camera var1, Matrix4f var2, Matrix4f var3) {
      if (this.гК() && this.必й && var1 != null && var2 != null && var3 != null) {
         RenderTarget var4 = MC.gameRenderer.mainRenderTarget();
         if (var4 != null
            && var4.getColorTexture() != null
            && var4.getDepthTexture() != null
            && var4.getColorTextureView() != null
            && var4.getDepthTextureView() != null) {
            Throwable var5 = null;

            try {
               this.Й(var4.width, var4.height);
               if (!this.必й) {
                  return;
               }

               п(var4, this.诶);
               Matrix4f var6 = this.field_34.set(var3).invert();
               Vec3 var7 = var1.position();
               Matrix4f var8 = this.я.set(var2).translate((float)(-var7.x), (float)(-var7.y), (float)(-var7.z)).invert();
               MemoryStack var9 = MemoryStack.stackPush();

               try {
                  Std140Builder var10 = Std140Builder.onStack(var9, 1408).putMat4f(var6).putMat4f(var8);

                  for (Matrix4f var14 : this.field_417__Matrix4f_1s5ad83Array1) {
                     var10.putMat4f(var14);
                  }

                  float var22 = ((float)(MC.level.getGameTime() % 240000L) + MC.getDeltaTracker().getGameTimeDeltaPartialTick(false)) / 20.0F;
                  var10.putVec4(this.field_5f[0], this.field_5f[1], this.field_5f[2], (float)this.РР)
                     .putVec4(
                        this.reflectionStrengthSetting.getValue(),
                        this.reflectionSoftnessSetting.getValue(),
                        this.wetSurfaceDarkeningSetting.getValue(),
                        this.пO()
                     )
                     .putVec4(this.distortionAndMotionSetting.getValue(), var22, this.rainWaterActivitySetting.getValue(), 0.0F);
                  this.ш(var10, var7);
                  ByteBuffer var23 = var10.get();
                  CommandEncoder var24 = RenderSystem.getDevice().createCommandEncoder();
                  this.field_435__GpuBuffer_wss5np = this.method_438__GpuBuffer_wss5np();
                  var24.writeToBuffer(this.field_435__GpuBuffer_wss5np.slice(), var23);
                  RenderPass var25 = var24.createRenderPass(() -> аO8, var4.getColorTextureView(), Optional.empty());

                  try {
                     var25.setPipeline(this.ЗЙ);
                     var25.bindTexture(аЛщ, this.诶.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
                     var25.bindTexture(аЛ7, var4.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));

                     for (int var15 = 0; var15 < 3; var15++) {
                        var25.bindTexture(
                           "ReflectionSampler" + var15, this.Щ[var15].getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR)
                        );
                     }

                     var25.setUniform(аЛl, this.field_435__GpuBuffer_wss5np);
                     var25.draw(3, 1, 0, 0);
                  } catch (Throwable var19) {
                     if (var25 != null) {
                        try {
                           var25.close();
                        } catch (Throwable var18) {
                           var19.addSuppressed(var18);
                        }
                     }

                     throw var19;
                  }

                  if (var25 != null) {
                     var25.close();
                  }
               } catch (Throwable var20) {
                  if (var9 != null) {
                     try {
                        var9.close();
                     } catch (Throwable var17) {
                        var20.addSuppressed(var17);
                     }
                  }

                  throw var20;
               }

               if (var9 != null) {
                  var9.close();
               }
            } catch (Throwable var211) {
               var5 = ш(var5, var211);
            }

            ш(аЛо, var5);
         }
      }
   }

   private void ш(Camera var1) {
      Vec3 var2 = var1.position();
      boolean var3 = this.и != null && this.и != MC.level;
      boolean var4 = this.Ер != null && this.Ер.distanceToSqr(var2) > 2304.0;
      this.Ер = var2;
      if (var3 || var4) {
         this.Зе();
      }

      boolean var5 = this.и == MC.level;
      long var6 = (long)Math.floor(var2.x) - (long)this.РД;
      long var8 = (long)Math.floor(var2.z) - (long)this.РШ;
      boolean var10 = var6 * var6 + var8 * var8 > 2304L;
      if (!var5 || !this.必о || var10) {
         int[] var11 = new int[3];

         for (int var12 = 0; var12 < 3; var12++) {
            var11[var12] = var5 && Float.isFinite(this.field_5f[var12]) ? Math.round(this.field_5f[var12] * 16.0F) : Integer.MIN_VALUE;
         }

         this.и = MC.level;
         this.РД = (int)Math.floor(var2.x);
         this.РШ = (int)Math.floor(var2.z);
         this.必Ъ = false;
         this.必й = false;
         Map<Integer, Integer> var21 = this.method_34__Map_i9eozg();
         if (var21.isEmpty()) {
            this.РР = 0;
            this.必о = false;
         } else {
            this.必о = true;
            ArrayList<Entry<Integer, Integer>> var13 = new ArrayList<>(var21.entrySet());
            ArrayList<Entry<Integer, Integer>> var14 = new ArrayList<>(3);

            for (int var15 = 0; var15 < 3; var15++) {
               var14.add(null);
            }

            HashSet<Integer> var22 = new HashSet<>();
            double var16 = MC.player == null ? var2.y : MC.player.getY();

            for (int var18 = 0; var18 < 3; var18++) {
               int var19 = var11[var18];
               if (var19 != Integer.MIN_VALUE) {
                  Entry<Integer, Integer> var20 = ш(var13, var19);
                  if (var20 != null && var22.add(var19)) {
                     var14.set(var18, var20);
                  }
               }
            }

            if (var14.get(0) == null) {
               Entry<Integer, Integer> var23 = var13.stream()
                  .filter(var1x -> !var22.contains(var1x.getKey()))
                  .min(Comparator.comparingDouble(var2x -> Math.abs((double)var2x.getKey().intValue() / 16.0 - var16)))
                  .orElse(null);
               if (var23 != null) {
                  var14.set(0, var23);
                  var22.add(var23.getKey());
               }
            }

            for (int var24 = 0; var24 < 3; var24++) {
               if (var14.get(var24) == null) {
                  Entry<Integer, Integer> var26 = var13.stream()
                     .filter(var1x -> !var22.contains(var1x.getKey()))
                     .max(Comparator.comparingDouble(var2x -> ш((Entry<Integer, Integer>)var2x, var16)))
                     .orElse(null);
                  if (var26 == null) {
                     break;
                  }

                  var14.set(var24, var26);
                  var22.add(var26.getKey());
               }
            }

            List<Entry<Integer, Integer>> var25 = var14.stream().filter(var0 -> var0 != null).toList();
            this.РР = Math.min(3, var25.size());
            float var27 = (float)var25.getFirst().getKey().intValue() / 16.0F;

            for (int var28 = 0; var28 < 3; var28++) {
               this.field_5f[var28] = var28 < this.РР ? (float)var25.get(var28).getKey().intValue() / 16.0F : var27;
            }

            this.必Ъ = this.РР > 0;
         }
      }
   }

   private static void И(RenderTarget var0, RenderTarget var1) {
      if (var0.getDepthTexture() != null && var1.getDepthTexture() != null) {
         var1.copyDepthFrom(var0);
      }
   }

   private static float щ(int var0) {
      int var1 = var0 * 73244475;
      var1 = (var1 ^ var1 >>> 16) * 73244475;
      var1 ^= var1 >>> 16;
      return (float)(var1 & 16777215) / 1.6777215E7F;
   }

   private static Throwable ш(Throwable var0, Runnable var1) {
      try {
         var1.run();
         return var0;
      } catch (Throwable var3) {
         return ш(var0, var3);
      }
   }

   private boolean гг() {
      if (!this.walkingSplashesSetting.getValue()) {
         return false;
      } else {
         long var1 = System.currentTimeMillis();

         for (RainModule.RainParticle var4 : this.Зя) {
            if (var4.Щл > var1) {
               return true;
            }
         }

         return false;
      }
   }

   public RainModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.reflectionStrengthSetting = new SliderSetting(аъд, 0.32F, 0.02F, 1.0F).withStep(0.01F);
      this.distortionAndMotionSetting = new SliderSetting(аъ3, 0.4F, 0.0F, 2.5F).withStep(0.05F);
      this.reflectionSoftnessSetting = new SliderSetting(аън, 0.72F, 0.2F, 1.0F).withStep(0.02F);
      this.wetSurfaceDarkeningSetting = new SliderSetting(аъI, 0.1F, 0.0F, 0.25F).withStep(0.01F);
      this.rainWaterActivitySetting = new SliderSetting(аЛЕ, 1.35F, 0.0F, 3.0F).withStep(0.05F);
      this.walkingSplashesSetting = new BooleanSetting(аЛа, true);
      this.splashStrengthSetting = new SliderSetting(аЛс, 1.0F, 0.2F, 2.0F).withStep(0.05F).visibleWhen(this.walkingSplashesSetting::getValue);
      this.waveLifetimeSecondsSetting = new SliderSetting(аЛП, 1.8F, 0.6F, 4.0F).withStep(0.1F).visibleWhen(this.walkingSplashesSetting::getValue);
      this.onlyDuringRainSetting = new BooleanSetting(аЛР, false);
      this.ЗЙ = RenderPipelineBuilder.create()
         .withLocation(аЛз)
         .withVertexShader(ResourceIdentifiers.core(аЛр))
         .withFragmentShader(ResourceIdentifiers.core(аЛГ))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(аЛт, UniformType.UNIFORM_BUFFER)
         .withSampler(аЛА)
         .withSampler(аЛг)
         .withSampler(аЛЖ)
         .withSampler(аЛЭ)
         .withSampler(аЛЙ)
         .build();
      this.Щ = new TextureTarget[3];
      this.field_417__ProjectionMatrixBuffer_2bmuvgArray1 = new ProjectionMatrixBuffer[3];
      this.field_417__Matrix4f_1s5ad83Array1 = new Matrix4f[3];
      this.field_34 = new Matrix4f();
      this.я = new Matrix4f();
      this.field_5f = new float[3];
      this.Зя = new ArrayList<>(32);
      this.З5 = new ArrayList<>(32);
      this.field_30 = new float[32];
      this.playerTickEventListener = this::ьА;
      this.必4 = true;
      this.addSettings(
         new Setting[]{
            this.reflectionStrengthSetting,
            this.distortionAndMotionSetting,
            this.reflectionSoftnessSetting,
            this.wetSurfaceDarkeningSetting,
            this.rainWaterActivitySetting,
            this.walkingSplashesSetting,
            this.splashStrengthSetting,
            this.waveLifetimeSecondsSetting,
            this.onlyDuringRainSetting
         }
      );

      for (int var1 = 0; var1 < 3; var1++) {
         this.field_417__Matrix4f_1s5ad83Array1[var1] = new Matrix4f();
         this.field_5f[var1] = Float.NaN;
      }
   }

   private void ш(Std140Builder var1, Vec3 var2) {
      long var3 = System.currentTimeMillis();
      this.З5.clear();

      for (RainModule.RainParticle var6 : this.Зя) {
         double var7 = var6.Нш - var2.x;
         double var9 = var6.ЩЕ - var2.z;
         if (var7 * var7 + var9 * var9 <= 9216.0 && var6.Щл > var3) {
            this.З5.add(var6);
         }
      }

      int var11 = Math.min(32, this.З5.size());

      for (int var12 = 0; var12 < var11; var12++) {
         this.field_30[var12] = this.З5.get(var12).method_32(var3);
      }

      for (int var13 = 0; var13 < 32; var13++) {
         if (var13 < var11) {
            RainModule.RainParticle var15 = this.З5.get(var13);
            var1.putVec4((float)(var15.Нш - var2.x), (float)(var15.ЩЕ - var2.z), (float)(var15.Нц - var2.y), this.field_30[var13]);
         } else {
            var1.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      for (int var14 = 0; var14 < 32; var14++) {
         if (var14 < var11) {
            RainModule.RainParticle var16 = this.З5.get(var14);
            var1.putVec4(var16.Пэ, var16.П2, var16.П6, var16.П8);
         } else {
            var1.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      var1.putVec4((float)var11, 1.0F, 0.0F, 0.0F);
   }

   private void Зб() {
      this.Зя.clear();
      this.З5.clear();
      this.field_435__ClientLevel_1pssm9g = null;
      this.ЕГ = null;
      this.ая = 0.0;
      this.必4 = true;
      this.РГ = 0;
   }

   private void ш(Vec3 var1, double var2, double var4, boolean var6) {
      float var7 = щ(++this.Рз);
      float var8 = щ(this.Рз * 31 + 17);
      double var9 = ((double)var7 - 0.5) * 0.22;
      double var11 = Math.cos(var9);
      double var13 = Math.sin(var9);
      double var15 = var2 * var11 - var4 * var13;
      double var17 = var2 * var13 + var4 * var11;
      double var21 = -var15;
      double var23 = this.必4 ? -1.0 : 1.0;
      double var25 = var23 * (0.145 + (double)var8 * 0.045);
      double var27 = 0.025 + (double)var7 * 0.045;
      double var29 = var1.x + var17 * var25 + var15 * var27;
      double var31 = var1.z + var21 * var25 + var17 * var27;
      RainModule.SurfaceHeight var33 = this.ш(var29, var31, var1.y);
      this.必4 = !this.必4;
      if (var33 != null) {
         float var34 = this.splashStrengthSetting.getValue() * (var6 ? 1.22F : 1.0F) * (0.86F + var8 * 0.28F);
         long var35 = (long)(this.waveLifetimeSecondsSetting.getValue() * 1000.0F * (0.88F + var7 * 0.24F));
         long var37 = System.currentTimeMillis();
         double var39 = var33.y() + 0.003;
         if (this.Зя.size() >= 32) {
            this.Зя.removeFirst();
         }

         this.Зя.add(new RainModule.RainParticle(var29, var39, var31, (float)var15, (float)var17, var7, var34, var37, var37 + var35));
         this.ш(var29, var39, var31, var15, var17, var7, var34, var6);
      }
   }

   private void ш(double var1, double var3, double var5, double var7, double var9, float var11, float var12, boolean var13) {
      if (MC.particleEngine != null) {
         int var14 = Math.clamp((long)Math.round(4.0F + var12 * 4.0F + (var13 ? 2.0F : 0.0F)), 4, 14);

         for (int var15 = 0; var15 < var14; var15++) {
            float var16 = щ(this.Рз * 193 + var15 * 47 + 3);
            float var17 = щ(this.Рз * 157 + var15 * 29 + 11);
            float var18 = щ(this.Рз * 101 + var15 * 61 + 23);
            double var19 = (double)var16 * Math.PI * 2.0;
            double var21 = Math.cos(var19);
            double var23 = Math.sin(var19);
            double var25 = (0.025 + (double)var17 * 0.055) * (double)Math.min(var12, 1.8F);
            double var27 = (0.012 + (double)var11 * 0.018) * (double)Math.min(var12, 1.5F);
            double var29 = var21 * var25 + var7 * var27;
            double var31 = var23 * var25 + var9 * var27;
            double var33 = (0.055 + (double)var18 * 0.105) * (double)Math.min(0.75F + var12 * 0.35F, 1.45F);
            double var35 = 0.025 + (double)щ(this.Рз * 83 + var15 * 37 + 41) * 0.11;
            Particle var37 = MC.particleEngine
               .createParticle(ParticleTypes.SPLASH, var1 + var21 * var35, var3 + 0.025, var5 + var23 * var35, var29, 0.0, var31);
            if (var37 != null) {
               var37.setParticleSpeed(var29, var33, var31);
            }
         }
      }
   }

   public static RenderTarget method_418__RenderTarget_rwzmmh() {
      return л;
   }

   public void ш(
      LevelRenderer var1,
      GraphicsResourceAllocator var2,
      DeltaTracker var3,
      Camera var4,
      Matrix4f var5,
      Matrix4f var6,
      Matrix4f var7,
      GpuBufferSlice var8,
      Vector4f var9,
      boolean var10
   ) {
      if (this.гК() && var1 != null && var2 != null && var3 != null && var4 != null && var5 != null && var6 != null && var7 != null) {
         RenderTarget var11;
         RainModule.RenderInputs var12;
         try {
            this.ш(var4);
            if (!this.必Ъ || this.РР == 0) {
               return;
            }

            var11 = MC.gameRenderer.mainRenderTarget();
            if (var11 == null || var11.getColorTexture() == null || var11.getDepthTexture() == null) {
               return;
            }

            this.Й(var11.width, var11.height);
            var12 = RainModule.RenderInputs.method_37__RainModule_qhevSGaedLkVNXSF_13zj1ud();
         } catch (Throwable var68) {
            ш(аЛЮ, var68);
            return;
         }

         Vec3 var13 = var4.position();
         boolean var14 = false;
         boolean var15 = false;
         boolean var16 = false;
         Throwable var17 = null;
         field_35 = new Matrix4f(var5);
         э = ш(var7);
         必Ц = true;

         try {
            try {
               п(var11, this.诶);
               var14 = true;
            } catch (Throwable var64) {
               var17 = ш(var17, var64);
            }

            try {
               И(var11, this.诶);
               var15 = true;
            } catch (Throwable var63) {
               var17 = ш(var17, var63);
            }

            if (var17 == null) {
               for (int var18 = 0; var18 < this.РР; var18++) {
                  float var19 = this.field_5f[var18];
                  TextureTarget var20 = this.Щ[var18];
                  Matrix4f var21 = ш(var6);
                  Matrix4f var22 = ш(var7);
                  Matrix4f var23 = new Matrix4f(var5).translate((float)(-var13.x), (float)(-var13.y), (float)(-var13.z));
                  Matrix4f var24 = new Matrix4f().translation(0.0F, var19 * 2.0F, 0.0F).scale(1.0F, -1.0F, 1.0F);
                  Matrix4f var25 = new Matrix4f().scaling(-1.0F, 1.0F, 1.0F).mul(var23).mul(var24);
                  Matrix4f var26 = new Matrix4f(var25).translate((float)var13.x, (float)var13.y, (float)var13.z);
                  Matrix4f var27 = ш(var21, var25, var19 + 0.002F);
                  Matrix4f var28 = ш(var22, var25, var19 + 0.002F);
                  this.field_417__Matrix4f_1s5ad83Array1[var18].set(new Matrix4f(var27).mul(var25));

                  RainModule.RenderInputs var29;
                  try {
                     var29 = RainModule.RenderInputs.method_37__RainModule_qhevSGaedLkVNXSF_13zj1ud();
                  } catch (Throwable var65) {
                     var17 = ш(var17, var65);
                     break;
                  }

                  Throwable var30 = null;

                  try {
                     И(var20);
                     л = var20;
                     RenderSystem.outputColorTextureOverride = var20.getColorTextureView();
                     RenderSystem.outputDepthTextureOverride = var20.getDepthTextureView();
                     RenderSystem.setProjectionMatrix(
                        this.field_417__ProjectionMatrixBuffer_2bmuvgArray1[var18].getBuffer(var27), RenderSystem.getProjectionType()
                     );
                     MC.levelExtractor.extract(var3, var4, var3.getGameTimeDeltaPartialTick(false));
                     CameraRenderState var31 = MC.gameRenderer.gameRenderState().levelRenderState.cameraRenderState;
                     var31.viewRotationMatrix.set(var26);
                     var31.projectionMatrix.set(var27);
                     var1.render(var2, var3, false, var31, var26, var8, var9 == null ? new Vector4f() : new Vector4f(var9), var10);
                  } catch (Throwable var611) {
                     var30 = ш(var30, var611);
                  } finally {
                     var30 = var29.method_37(var30);
                  }

                  if (var30 != null) {
                     var17 = ш(var17, var30);
                     break;
                  }
               }

               var16 = var17 == null;
            }
         } catch (Throwable var66) {
            var17 = ш(var17, var66);
         } finally {
            var17 = var12.method_37(var17);
            if (var14) {
               try {
                  п(this.诶, var11);
               } catch (Throwable var60) {
                  var17 = ш(var17, var60);
               }
            }

            if (var15) {
               try {
                  И(this.诶, var11);
               } catch (Throwable var591) {
                  var17 = ш(var17, var591);
               }
            }

            必Ц = false;
            field_35 = null;
            э = null;
            var17 = ш(var17, () -> MC.levelExtractor.extract(var3, var4, var3.getGameTimeDeltaPartialTick(false)));
         }

         if (this.必Я) {
            this.З4();
            var16 = false;
         }

         this.必й = this.isEnabled() && var16 && var17 == null;
         ш(аЛЧ, var17);
      }
   }

   public static Matrix4f method_438__Matrix4f_1s5ad83() {
      return field_35;
   }

   private static Matrix4f ш(Matrix4f var0) {
      return new Matrix4f(var0).scale(0.68F, 0.68F, 1.0F);
   }

   public static boolean г5() {
      return 必Ц;
   }

   private static Entry<Integer, Integer> ш(List<Entry<Integer, Integer>> var0, int var1) {
      for (Entry var3 : var0) {
         if ((Integer)var3.getKey() == var1) {
            return var3;
         }
      }

      return null;
   }

   private static void И(TextureTarget var0) {
      RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(var0.getColorTexture(), new Vector4f(0.0F), var0.getDepthTexture(), 0.0);
   }

   private static void ш(String var0, Throwable var1) {
      if (var1 != null) {
         if (var1 instanceof VirtualMachineError var3) {
            throw var3;
         }

         if (var1 instanceof LinkageError var2) {
            throw var2;
         }

         System.err.println("[Rain] " + var0 + " failed: " + var1.getMessage());
         var1.printStackTrace();
      }
   }

   @Override
   public void onEnable() {
      this.Зе();
      this.Ер = null;
      this.必Я = false;
      this.Зб();
      this.field_435__ClientLevel_1pssm9g = MC.level;
   }

   private static Throwable ш(Throwable var0, Throwable var1) {
      if (var0 == null) {
         return var1;
      } else if (п(var1) && !п(var0)) {
         var1.addSuppressed(var0);
         return var1;
      } else {
         if (var0 != var1) {
            var0.addSuppressed(var1);
         }

         return var0;
      }
   }

   private void Й(int var1, int var2) {
      int var3 = Math.max(1, var1);
      int var4 = Math.max(1, var2);
      int var5 = Math.max(1, Math.round((float)var3 * 0.55F));
      int var6 = Math.max(1, Math.round((float)var4 * 0.55F));
      boolean var7 = false;
      if (this.诶 == null) {
         this.诶 = new TextureTarget(аOо, var3, var4, true, GpuFormat.RGBA8_UNORM);
      } else if (this.诶.width != var3 || this.诶.height != var4) {
         this.诶.resize(var3, var4);
      }

      for (int var8 = 0; var8 < 3; var8++) {
         if (this.field_417__ProjectionMatrixBuffer_2bmuvgArray1[var8] == null) {
            this.field_417__ProjectionMatrixBuffer_2bmuvgArray1[var8] = new ProjectionMatrixBuffer("rain reflection " + var8);
         }

         if (this.Щ[var8] == null) {
            this.Щ[var8] = new TextureTarget("Rain reflection " + var8, var5, var6, true, GpuFormat.RGBA8_UNORM);
            var7 = true;
         } else if (this.Щ[var8].width != var5 || this.Щ[var8].height != var6) {
            this.Щ[var8].resize(var5, var6);
            var7 = true;
         }
      }

      if (var7) {
         this.必й = false;
      }
   }

   private GpuBuffer method_438__GpuBuffer_wss5np() {
      if (this.field_435__GpuBuffer_wss5np == null || this.field_435__GpuBuffer_wss5np.isClosed()) {
         this.field_435__GpuBuffer_wss5np = RenderSystem.getDevice().createBuffer(() -> аO6, 136, 1408L);
      }

      return this.field_435__GpuBuffer_wss5np;
   }

   private float пO() {
      if (!this.onlyDuringRainSetting.getValue()) {
         return 1.0F;
      } else {
         float var1 = MC.level == null ? 0.0F : MC.level.getRainLevel(MC.getDeltaTracker().getGameTimeDeltaPartialTick(false));
         if (DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null) {
            AmbienceModule var2 = DimasikClient.getInstance().getManagers().getModules().getAmbience();
            if (var2 != null) {
               if (var2.method_444__boolean()) {
                  return 1.0F;
               }

               if (var2.method_49__boolean()) {
                  return 0.0F;
               }
            }
         }

         return Math.clamp(var1, 0.0F, 1.0F);
      }
   }

   public void Зц() {
      this.必й = false;
      if (必Ц) {
         this.必Я = true;
      } else {
         this.З4();
      }
   }

   private static double ш(Entry<Integer, Integer> var0, double var1) {
      double var3 = Math.abs((double)var0.getKey().intValue() / 16.0 - var1);
      return (double)var0.getValue().intValue() * (1.0 + 0.45 / (1.0 + var3));
   }

   private void З4() {
      必Ц = false;
      л = null;
      field_35 = null;
      э = null;
      this.必Я = false;
      TextureTarget var1 = this.诶;
      this.诶 = null;
      GpuBuffer var2 = this.field_435__GpuBuffer_wss5np;
      this.field_435__GpuBuffer_wss5np = null;
      TextureTarget[] var3 = (TextureTarget[])this.Щ.clone();
      ProjectionMatrixBuffer[] var4 = (ProjectionMatrixBuffer[])this.field_417__ProjectionMatrixBuffer_2bmuvgArray1.clone();

      for (int var5 = 0; var5 < 3; var5++) {
         this.Щ[var5] = null;
      }

      for (int var15 = 0; var15 < 3; var15++) {
         this.field_417__ProjectionMatrixBuffer_2bmuvgArray1[var15] = null;
      }

      this.и = null;
      this.Ер = null;
      this.РР = 0;
      this.必о = false;
      this.必Ъ = false;
      this.必й = false;
      Throwable var16 = null;
      if (var2 != null && !var2.isClosed()) {
         try {
            var2.close();
         } catch (Throwable var14) {
            var16 = ш(var16, var14);
         }
      }

      if (var1 != null) {
         try {
            var1.destroyBuffers();
         } catch (Throwable var13) {
            var16 = ш(var16, var13);
         }
      }

      for (TextureTarget var9 : var3) {
         if (var9 != null) {
            try {
               var9.destroyBuffers();
            } catch (Throwable var12) {
               var16 = ш(var16, var12);
            }
         }
      }

      for (ProjectionMatrixBuffer var20 : var4) {
         if (var20 != null) {
            try {
               var20.close();
            } catch (Throwable var11) {
               var16 = ш(var16, var11);
            }
         }
      }

      ш(аOэ, var16);
   }

   @Override
   public void onDisable() {
      this.Зб();
      this.Зц();
   }

   public static Matrix4f method_42e__Matrix4f_1s5ad83() {
      return э;
   }

   private static Matrix4f ш(Matrix4f var0, Matrix4f var1, float var2) {
      Vector4f var3 = new Vector4f(0.0F, 1.0F, 0.0F, -var2);
      new Matrix4f(var1).invert().transpose().transform(var3);
      float var4 = (float)Math.sqrt((double)(var3.x * var3.x + var3.y * var3.y + var3.z * var3.z));
      if (var4 <= 1.0E-6F) {
         return new Matrix4f(var0);
      } else {
         var3.div(var4);
         boolean var5 = RenderSystem.getDevice().getDeviceInfo().isZZeroToOne();
         Vector4f var6 = new Vector4f(var3.x >= 0.0F ? 1.0F : -1.0F, var3.y >= 0.0F ? 1.0F : -1.0F, var5 ? 0.0F : -1.0F, 1.0F);
         new Matrix4f(var0).invert().transform(var6);
         float var7 = var3.dot(var6);
         if (Math.abs(var7) <= 1.0E-6F) {
            return new Matrix4f(var0);
         } else {
            Vector4f var8 = new Vector4f(var3).mul((var5 ? 1.0F : 2.0F) / var7);
            Matrix4f var9 = new Matrix4f(var0);
            var9.m02(var9.m03() - var8.x);
            var9.m12(var9.m13() - var8.y);
            var9.m22(var9.m23() - var8.z);
            var9.m32(var9.m33() - var8.w);
            return var9;
         }
      }
   }

   private Map<Integer, Integer> method_34__Map_i9eozg() {
      HashMap<Integer, Integer> var1 = new HashMap<>();
      MutableBlockPos var2 = new MutableBlockPos();
      MutableBlockPos var3 = new MutableBlockPos();

      for (byte var4 = -42; var4 <= 42; var4 = (byte)(var4 + 6)) {
         for (byte var5 = -42; var5 <= 42; var5 = (byte)(var5 + 6)) {
            int var6 = this.РД + var5;
            int var7 = this.РШ + var4;
            int var8 = MC.level.getHeight(Types.WORLD_SURFACE, var6, var7);

            for (int var9 = MC.level.getMinY(); var9 < var8; var9++) {
               var2.set(var6, var9, var7);
               BlockState var10 = MC.level.getBlockState(var2);
               if (!var10.isAir()) {
                  VoxelShape var11 = var10.getCollisionShape(MC.level, var2);
                  if (var11.isEmpty()) {
                     var11 = var10.getShape(MC.level, var2);
                  }

                  if (!var11.isEmpty()) {
                     double var12 = var11.max(Axis.Y);
                     var3.set(var6, var9 + 1, var7);
                     BlockState var14 = MC.level.getBlockState(var3);
                     VoxelShape var15 = var14.getCollisionShape(MC.level, var3);
                     if (var15.isEmpty()) {
                        var15 = var14.getShape(MC.level, var3);
                     }

                     boolean var16 = var12 < 0.999 || var15.isEmpty() || var15.min(Axis.Y) > 0.001;
                     if (var16) {
                        int var17 = (int)Math.round(((double)var9 + var12) * 16.0);
                        var1.merge(var17, 1, Integer::sum);
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   private void И(Vec3 var1, float var2) {
      float var3 = this.rainWaterActivitySetting.getValue();
      if (!(var2 <= 0.08F) && !(var3 <= 0.01F)) {
         this.РГ++;
         int var4 = var3 >= 1.8F ? 1 : 2;
         if (this.РГ % var4 == 0) {
            int var5 = Math.clamp((long)(1 + Mth.floor(var3 * var2 * 1.25F)), 1, 5);

            for (int var6 = 0; var6 < var5; var6++) {
               int var7 = ++this.Рр;
               float var8 = щ(var7 * 89 + 7);
               float var9 = щ(var7 * 131 + 19);
               double var10 = (double)var8 * Math.PI * 2.0;
               double var12 = 2.0 + Math.sqrt((double)var9) * 11.0;
               double var14 = var1.x + Math.cos(var10) * var12;
               double var16 = var1.z + Math.sin(var10) * var12;
               int var18 = MC.level.getHeight(Types.WORLD_SURFACE, Mth.floor(var14), Mth.floor(var16));
               RainModule.SurfaceHeight var19 = this.ш(var14, var16, (double)var18);
               if (var19 != null && !(Math.abs(var19.y() - var1.y) > 14.0)) {
                  double var20 = var19.y() + 0.025;
                  if (MC.level.canSeeSky(BlockPos.containing(var14, var20 + 0.08, var16))) {
                     float var22 = щ(var7 * 173 + 31);
                     float var23 = щ(var7 * 211 + 43);
                     double var24 = (double)var22 * Math.PI * 2.0;
                     double var26 = (0.006 + (double)var23 * 0.022) * (double)Math.min(var3, 2.4F);
                     double var28 = Math.cos(var24) * var26;
                     double var30 = Math.sin(var24) * var26;
                     double var32 = 0.055 + (double)щ(var7 * 251 + 59) * 0.075 * (double)Math.min(var3, 2.0F);
                     Particle var34 = MC.particleEngine.createParticle(ParticleTypes.SPLASH, var14, var20, var16, var28, 0.0, var30);
                     if (var34 != null) {
                        var34.setParticleSpeed(var28, var32, var30);
                     }
                  }
               }
            }
         }
      } else {
         this.РГ = 0;
      }
   }

   private void ьА(PlayerTickEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (this.field_435__ClientLevel_1pssm9g != MC.level) {
            this.Зб();
            this.field_435__ClientLevel_1pssm9g = MC.level;
         }

         long var2 = System.currentTimeMillis();
         this.Зя.removeIf(var2xx -> var2xx.Щл <= var2);
         Vec3 var4 = MC.player.position();
         float var5 = this.пO();
         this.И(var4, var5);
         if (!this.walkingSplashesSetting.getValue()) {
            this.Зя.clear();
            this.ЕГ = var4;
            this.ая = 0.0;
         } else if (this.ЕГ == null) {
            this.ЕГ = var4;
         } else {
            double var6 = var4.x - this.ЕГ.x;
            double var8 = var4.z - this.ЕГ.z;
            double var10 = var6 * var6 + var8 * var8;
            this.ЕГ = var4;
            if (var10 > 16.0) {
               this.ая = 0.0;
            } else if (MC.player.onGround() && !MC.player.isPassenger() && !MC.player.isSwimming() && !(var5 <= 0.08F)) {
               double var12 = Math.sqrt(var10);
               if (!(var12 < 0.008)) {
                  this.ая += var12;
                  double var14 = MC.player.isSprinting() ? 0.54 : 0.44;
                  if (!(this.ая < var14)) {
                     this.ая %= var14;
                     double var16 = var6 / var12;
                     double var18 = var8 / var12;
                     this.ш(var4, var16, var18, MC.player.isSprinting());
                  }
               }
            } else {
               this.ая = 0.0;
            }
         }
      } else {
         this.Зб();
      }
   }

   private static void п(RenderTarget var0, RenderTarget var1) {
      int var2 = Math.min(var0.width, var1.width);
      int var3 = Math.min(var0.height, var1.height);
      RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var0.getColorTexture(), var1.getColorTexture(), 0, 0, 0, 0, 0, var2, var3);
   }

   private static boolean п(Throwable var0) {
      return var0 instanceof VirtualMachineError || var0 instanceof LinkageError;
   }

   public boolean гК() {
      return this.isEnabled()
         && !必Ц
         && MC.level != null
         && MC.player != null
         && MC.gameRenderer != null
         && (!this.onlyDuringRainSetting.getValue() || this.пO() > 0.01F || this.гг());
   }

   private static final class RainParticle {
      private final double Нш;
      private final double Нц;
      private final double ЩЕ;
      private final float Пэ;
      private final float П2;
      private final float П6;
      private final float П8;
      private final long Щф;
      private final long Щл;

      private RainParticle(double var1, double var3, double var5, float var7, float var8, float var9, float var10, long var11, long var13) {
         this.Нш = var1;
         this.Нц = var3;
         this.ЩЕ = var5;
         this.Пэ = var7;
         this.П2 = var8;
         this.П6 = var9;
         this.П8 = var10;
         this.Щф = var11;
         this.Щл = var13;
      }

      private float method_32(long var1) {
         long var3 = Math.max(1L, this.Щл - this.Щф);
         return Math.clamp((float)(var1 - this.Щф) / (float)var3, 0.0F, 1.0F);
      }
   }

   private static final class RenderInputs {
      private final GpuTextureView с = RenderSystem.outputColorTextureOverride;
      private final GpuTextureView х = RenderSystem.outputDepthTextureOverride;
      private final GpuBufferSlice field_41d__GpuBufferSlice_1aasmwd = RenderSystem.getProjectionMatrixBuffer();
      private final ProjectionType field_41d__ProjectionType_1ohqmz8 = RenderSystem.getProjectionType();
      private final GpuBufferSlice Щ = RenderSystem.getShaderFog();
      private final GpuBufferSlice field_430__GpuBufferSlice_1aasmwd = RenderSystem.getShaderLights();
      private final GpuBuffer Ц = RenderSystem.getGlobalSettingsUniform();
      private final Matrix4f А = new Matrix4f(RenderSystem.getModelViewMatrixCopy());
      private final Matrix4f г;
      private final Matrix4f Ж;
      private final boolean ЩС;
      private final int хМ;
      private final int хч;
      private final int хп;
      private final int хЫ;
      private final RenderTarget field_430__RenderTarget_rwzmmh;

      private Throwable method_37(Throwable var1) {
         var1 = RainModule.ш(var1, () -> RainModule.л = this.field_430__RenderTarget_rwzmmh);
         var1 = RainModule.ш(var1, () -> RenderSystem.outputColorTextureOverride = this.с);
         var1 = RainModule.ш(var1, () -> RenderSystem.outputDepthTextureOverride = this.х);
         var1 = RainModule.ш(var1, () -> RenderSystem.setProjectionMatrix(this.field_41d__GpuBufferSlice_1aasmwd, this.field_41d__ProjectionType_1ohqmz8));
         var1 = RainModule.ш(var1, () -> RenderSystem.setShaderFog(this.Щ));
         var1 = RainModule.ш(var1, () -> RenderSystem.setShaderLights(this.field_430__GpuBufferSlice_1aasmwd));
         var1 = RainModule.ш(var1, () -> RenderSystem.setGlobalSettingsUniform(this.Ц));
         var1 = RainModule.ш(var1, () -> RenderSystem.getModelViewStack().set(this.А));
         CameraRenderState var2 = MinecraftAccess.MC.gameRenderer.gameRenderState().levelRenderState.cameraRenderState;
         var1 = RainModule.ш(var1, () -> var2.viewRotationMatrix.set(this.г));
         var1 = RainModule.ш(var1, () -> var2.projectionMatrix.set(this.Ж));
         var1 = RainModule.ш(var1, () -> RenderSystem.enableScissorForRenderTypeDraws(this.хМ, this.хч, this.хп, this.хЫ));
         if (!this.ЩС) {
            var1 = RainModule.ш(var1, RenderSystem::disableScissorForRenderTypeDraws);
         }

         return var1;
      }

      private static RainModule.RenderInputs method_37__RainModule_qhevSGaedLkVNXSF_13zj1ud() {
         return new RainModule.RenderInputs();
      }

      private RenderInputs() {
         CameraRenderState var1 = MinecraftAccess.MC.gameRenderer.gameRenderState().levelRenderState.cameraRenderState;
         this.г = new Matrix4f(var1.viewRotationMatrix);
         this.Ж = new Matrix4f(var1.projectionMatrix);
         ScissorState var2 = RenderSystem.getScissorStateForRenderTypeDraws();
         this.ЩС = var2.enabled();
         this.хМ = var2.x();
         this.хч = var2.y();
         this.хп = var2.width();
         this.хЫ = var2.height();
         this.field_430__RenderTarget_rwzmmh = RainModule.л;
      }
   }

   private static record SurfaceHeight(double y) {
   }
}
