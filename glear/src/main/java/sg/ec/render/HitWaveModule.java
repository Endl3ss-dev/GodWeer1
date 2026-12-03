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
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class HitWaveModule extends Module {
   private static final int 必н = 6;
   private static final int 必_ = 0;
   private static final String MODULE_NAME = new String("HitWave");
   private final SliderSetting waveSpeedSetting;
   private final SliderSetting sonarRadiusSetting;
   private final SliderSetting blockImpulseSetting;
   private final SliderSetting brightnessSetting;
   private final SliderSetting glowSetting;
   private final BooleanSetting themeColorSetting;
   private final ColorSetting colorSetting;
   private final List<HitWaveModule.WaveInstance> Ем;
   private final RenderPipeline Еч;
   private final RenderPipeline Еп;
   private TextureTarget field_34;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_DESCRIPTION = new String("Запускает световую волну по всем прогруженным блокам");
   private static final String НсД = new String("Скорость волны");
   private static final String НсГ = new String("Радиус сонара");
   private static final float НсШ = 1.25F;
   private static final float НсР = 0.35F;
   private static final float Нсз = 3.5F;
   private static final float Нср = 0.05F;
   private static final String НсЭ = new String("Импульс блока");
   private static final float Нст = 48.0F;
   private static final float НсА = 8.0F;
   private static final float Нсг = 192.0F;
   private static final float НсЖ = 4.0F;
   private static final String НсЛ = new String("Яркость");
   private static final float НсЙ = 0.22F;
   private static final float НсФ = 0.08F;
   private static final float НсЮ = 0.7F;
   private static final float Нсъ = 0.02F;
   private static final String Нсж = new String("Свечение");
   private static final float НсO = 1.55F;
   private static final float НсТ = 0.4F;
   private static final float НсЧ = 2.8F;
   private static final float Нсв = 0.05F;
   private static final String Нсо = new String("Цвет темы");
   private static final float Нсщ = 8.5F;
   private static final float Нс7 = 14.0F;
   private static final float Нсl = 0.5F;
   private static final String НсЪ = new String("Цвет");
   private static final String НсЯ = new String("dimasik/hit_sonnar_mask");
   private static final int Нсй = -8950529;
   private static final String НсЦ = new String("hands_fullscreen");
   private static final String Нс4 = new String("hit_sonnar_mask");
   private static final String Нся = new String("HitSonnar");
   private static final String Нс5 = new String("DepthSampler");
   private static final String Нсэ = new String("dimasik/hit_sonnar");
   private static final String Нс2 = new String("hands_fullscreen");
   private static final String Нс6 = new String("hit_sonnar");
   private static final String Нс8 = new String("HitSonnar");
   private static final String Нсю = new String("DepthSampler");
   private static final String Нсб = new String("DepthSampler");
   private static final double Нсм = 0.001;
   private static final double Нсь = 0.45;
   private static final double Нси = -8.0;
   private static final double Нсе = 0.025;
   private static final double НсМ = 4096.0;
   private static final double Нсч = 4096.0;
   private static final long Нсп = 1000000L;
   private static final float НсЫ = 1000.0F;
   private static final float Нс诶 = 0.1F;
   private static final float НсБ = 255.0F;
   private static final float Нс西 = 255.0F;
   private static final float НсК = 255.0F;
   private static final float Нс弟 = 1.2F;
   private static final float НсО = 0.58F;
   private static final float НсВ = 1000.0F;
   private static final float НсЬ = 0.01F;
   private static final float НсУ = 0.002F;
   private static final String НсС = new String("HitSonnar");
   private static final String Нсд = new String("DepthSampler");
   private static final String НсИ = new String("HitSonnar");
   private static final String Нс9 = new String("hit-sonnar-surface-mask");
   private static final String Нс_ = new String("hitSonnarSurfaceCore");
   private static final float Нск = -10000.0F;
   private static final float Нс3 = -10000.0F;
   private static final float Нс衣 = 1000.0F;
   private static final float НсХ = 6.0F;
   private static final float Нс1 = 15.0F;
   private static final float Нсн = 10.0F;
   private static final String Нс0 = new String("hitSonnarSurfaceMask");
   private static final String Нсу = new String("hitSonnarSurfaceUniforms");
   private static final HitWaveModule.UniformParameters З = new HitWaveModule.UniformParameters(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);

   private void х(WorldRenderEvent var1) {
      this.пн();
      if (!this.Ем.isEmpty() && MC.level != null && var1.getProjectionMatrix() != null && var1.getViewRotationMatrix() != null) {
         RenderTarget var2 = MC.gameRenderer.mainRenderTarget();
         if (var2 != null && var2.getColorTexture() != null && var2.getDepthTexture() != null && !var2.getDepthTexture().isClosed()) {
            GpuTextureView sx = var2.getDepthTextureView();
            long sxx = System.currentTimeMillis();
            Vec3 sxxx = MC.gameRenderer.mainCamera().position();
            List<HitWaveModule.UniformParameters> sxxxx = this.р(sxx, sxxx);
            if (!sxxxx.isEmpty()) {
               this.У(var2.width, var2.height);
               int sxxxxx = this.рl();
               Matrix4f sxxxxxx = new Matrix4f(var1.getProjectionMatrix()).invert();
               Matrix4f sxxxxxxx = new Matrix4f(var1.getViewRotationMatrix()).invert();
               MemoryStack sxxxxxxxx = MemoryStack.stackPush();

               try {
                  Std140Builder sxxxxxxxxx = Std140Builder.onStack(sxxxxxxxx, 368)
                     .putMat4f(sxxxxxx)
                     .putMat4f(sxxxxxxx)
                     .putVec4(this.l(sxxx.x, 4096.0), (float)sxxx.y, this.l(sxxx.z, 4096.0), (float)(sxx % 1000000L) / 1000.0F)
                     .putVec4(
                        (float)sxxxx.size(),
                        this.blockImpulseSetting.getValue() / Math.max(this.waveSpeedSetting.getValue(), 0.1F),
                        this.brightnessSetting.getValue(),
                        this.sonarRadiusSetting.getValue()
                     )
                     .putVec4(
                        (float)ColorUtils.red(sxxxxx) / 255.0F, (float)ColorUtils.green(sxxxxx) / 255.0F, (float)ColorUtils.blue(sxxxxx) / 255.0F, this.р(var1)
                     );

                  for (int sxxxxxxxxxx = 0; sxxxxxxxxxx < 6; sxxxxxxxxxx++) {
                     HitWaveModule.UniformParameters sxxxxxxxxxxx = sxxxxxxxxxx < sxxxx.size() ? sxxxx.get(sxxxxxxxxxx) : З;
                     sxxxxxxxxx.putVec4(sxxxxxxxxxxx.x, sxxxxxxxxxxx.y, sxxxxxxxxxxx.z, sxxxxxxxxxxx.progress);
                  }

                  for (int sxxxxxxxxxx = 0; sxxxxxxxxxx < 6; sxxxxxxxxxx++) {
                     HitWaveModule.UniformParameters sxxxxxxxxxxx = sxxxxxxxxxx < sxxxx.size() ? sxxxx.get(sxxxxxxxxxx) : З;
                     sxxxxxxxxx.putVec4(sxxxxxxxxxxx.envelope, sxxxxxxxxxxx.seed, 0.0F, 0.0F);
                  }

                  ByteBuffer sxxxxxxxxxx = sxxxxxxxxx.get();
                  GpuBuffer sxxxxxxxxxxx = RenderSystem.getDevice().createBuffer(() -> Нсу, 128, sxxxxxxxxxx);

                  try {
                     this.р(sx, sxxxxxxxxxxx);
                     EntityEspGlowRenderer.method_30(
                        this.field_34, var2, sxxxxx, this.glowSetting.getValue(), 1.2F + this.brightnessSetting.getValue() * 0.58F, 1.0F
                     );
                     this.р(var2, sx, sxxxxxxxxxxx);
                  } catch (Throwable var19) {
                     if (sxxxxxxxxxxx != null) {
                        try {
                           sxxxxxxxxxxx.close();
                        } catch (Throwable var18) {
                           var19.addSuppressed(var18);
                        }
                     }

                     throw var19;
                  }

                  if (sxxxxxxxxxxx != null) {
                     sxxxxxxxxxxx.close();
                  }
               } catch (Throwable var20) {
                  if (sxxxxxxxx != null) {
                     try {
                        sxxxxxxxx.close();
                     } catch (Throwable var17) {
                        var20.addSuppressed(var17);
                     }
                  }

                  throw var20;
               }

               if (sxxxxxxxx != null) {
                  sxxxxxxxx.close();
               }
            }
         }
      }
   }

   private Vec3 р(AttackEntityEvent var1) {
      if (MC.hitResult instanceof EntityHitResult var2 && var2.getEntity() == var1.getTarget()) {
         return var2.getLocation();
      }

      Entity var5 = var1.getTarget();
      AABB var6 = var5.getBoundingBox().inflate(0.001);
      Vec3 var4 = var1.getPlayer().getEyePosition();
      return var6.clip(var4, var6.getCenter()).orElse(var6.getCenter());
   }

   private Vec3 Я(AttackEntityEvent var1) {
      Entity var2 = var1.getTarget();
      Vec3 var3 = new Vec3(var2.getX(), var2.getBoundingBox().minY + 0.45, var2.getZ());
      BlockHitResult var4 = MC.level.clip(new ClipContext(var3, var3.add(0.0, -8.0, 0.0), Block.COLLIDER, Fluid.NONE, var2));
      return var4.getType() == Type.BLOCK ? var4.getLocation().add(0.0, 0.025, 0.0) : this.р(var1);
   }

   private int рl() {
      return this.themeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue();
   }

   private float р(WorldRenderEvent var1) {
      if (MC.options.cloudStatus().get() == CloudStatus.OFF) {
         return -10000.0F;
      } else {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(false);
         int var3 = (Integer)MC.gameRenderer.mainCamera().attributeProbe().getValue(EnvironmentAttributes.CLOUD_COLOR, var2);
         return var3 >>> 24 == 0 ? -10000.0F : (Float)MC.gameRenderer.mainCamera().attributeProbe().getValue(EnvironmentAttributes.CLOUD_HEIGHT, var2);
      }
   }

   private void 衣(AttackEntityEvent var1) {
      if (var1.getStage() == AttackEntityEvent.Stage.POST && var1.getPlayer() == MC.player && var1.getTarget() != null && MC.level != null) {
         this.Ем
            .add(
               new HitWaveModule.WaveInstance(
                  this.Я(var1),
                  System.currentTimeMillis(),
                  this.waveSpeedSetting.getValue(),
                  this.blockImpulseSetting.getValue(),
                  ThreadLocalRandom.current().nextFloat(),
                  MC.level
               )
            );

         while (this.Ем.size() > 6) {
            this.Ем.removeFirst();
         }
      }
   }

   private float l(double var1, double var3) {
      double var5 = var1 % var3;
      return (float)(var5 < 0.0 ? var5 + var3 : var5);
   }

   private void р(GpuTextureView var1, GpuBuffer var2) {
      RenderPass var3 = RenderSystem.getDevice()
         .createCommandEncoder()
         .createRenderPass(() -> Нс0, this.field_34.getColorTextureView(), Optional.of(new Vector4f(0.0F)));

      try {
         var3.setPipeline(this.Еч);
         var3.bindTexture(Нсб, var1, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var3.setUniform(НсС, var2);
         var3.draw(3, 1, 0, 0);
      } catch (Throwable var7) {
         if (var3 != null) {
            try {
               var3.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }
         }

         throw var7;
      }

      if (var3 != null) {
         var3.close();
      }
   }

   private void пн() {
      long var1 = System.currentTimeMillis();
      Iterator var3 = this.Ем.iterator();

      while (var3.hasNext()) {
         HitWaveModule.WaveInstance var4 = (HitWaveModule.WaveInstance)var3.next();
         if (var4.world != MC.level || (float)(var1 - var4.startedAt) >= (var4.duration + var4.flashDuration) * 1000.0F) {
            var3.remove();
         }
      }
   }

   private void р(RenderTarget var1, GpuTextureView var2, GpuBuffer var3) {
      RenderPass var4 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> Нс_, var1.getColorTextureView(), Optional.empty());

      try {
         var4.setPipeline(this.Еп);
         var4.bindTexture(Нсд, var2, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var4.setUniform(НсИ, var3);
         var4.draw(3, 1, 0, 0);
      } catch (Throwable var8) {
         if (var4 != null) {
            try {
               var4.close();
            } catch (Throwable var7) {
               var8.addSuppressed(var7);
            }
         }

         throw var8;
      }

      if (var4 != null) {
         var4.close();
      }
   }

   @Override
   public void onEnable() {
      this.Ем.clear();
   }

   private float Чп(float var1) {
      return var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
   }

   @Override
   public void onDisable() {
      this.Ем.clear();
      if (this.field_34 != null) {
         this.field_34.destroyBuffers();
         this.field_34 = null;
      }
   }

   public HitWaveModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.waveSpeedSetting = new SliderSetting(НсД, 1.25F, 0.35F, 3.5F).withStep(0.05F);
      this.sonarRadiusSetting = new SliderSetting(НсГ, 48.0F, 8.0F, 192.0F).withStep(4.0F);
      this.blockImpulseSetting = new SliderSetting(НсЭ, 0.22F, 0.08F, 0.7F).withStep(0.02F);
      this.brightnessSetting = new SliderSetting(НсЛ, 1.55F, 0.4F, 2.8F).withStep(0.05F);
      this.glowSetting = new SliderSetting(Нсж, 8.5F, 2.0F, 14.0F).withStep(0.5F);
      this.themeColorSetting = new BooleanSetting(Нсо, true);
      this.colorSetting = new ColorSetting(НсЪ, false, -8950529).visibleWhen(() -> !this.themeColorSetting.getValue());
      this.Ем = new ArrayList<>();
      this.Еч = RenderPipelineBuilder.create()
         .withLocation(НсЯ)
         .withVertexShader(ResourceIdentifiers.core(НсЦ))
         .withFragmentShader(ResourceIdentifiers.core(Нс4))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(Нся, UniformType.UNIFORM_BUFFER)
         .withSampler(Нс5)
         .build();
      this.Еп = RenderPipelineBuilder.create()
         .withLocation(Нсэ)
         .withVertexShader(ResourceIdentifiers.core(Нс2))
         .withFragmentShader(ResourceIdentifiers.core(Нс6))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(Нс8, UniformType.UNIFORM_BUFFER)
         .withSampler(Нсю)
         .build();
      this.attackEntityEventListener = this::衣;
      this.worldRenderEventListener = this::х;
      this.addSettings(
         new Setting[]{
            this.waveSpeedSetting,
            this.sonarRadiusSetting,
            this.blockImpulseSetting,
            this.brightnessSetting,
            this.glowSetting,
            this.themeColorSetting,
            this.colorSetting
         }
      );
   }

   private void У(int var1, int var2) {
      if (this.field_34 == null) {
         this.field_34 = new TextureTarget(Нс9, var1, var2, false, GpuFormat.RGBA8_UNORM);
      } else if (this.field_34.width != var1 || this.field_34.height != var2) {
         this.field_34.resize(var1, var2);
      }
   }

   private List<HitWaveModule.UniformParameters> р(long var1, Vec3 var3) {
      ArrayList var4 = new ArrayList(6);

      for (HitWaveModule.WaveInstance var6 : this.Ем) {
         if (var6.world == MC.level && var4.size() < 6) {
            float var7 = (float)(var1 - var6.startedAt) / 1000.0F;
            float var8 = Mth.clamp(var7 / var6.duration, 0.0F, 1.0F);
            float var9 = 1.0F - this.Чп(Mth.clamp((var7 - var6.duration) / Math.max(var6.flashDuration, 0.01F), 0.0F, 1.0F));
            if (!(var9 <= 0.002F)) {
               Vec3 var10 = var6.position.subtract(var3);
               var4.add(new HitWaveModule.UniformParameters((float)var10.x, (float)var10.y, (float)var10.z, var8, var9, var6.seed, 0.0F, 0.0F));
            }
         }
      }

      return var4;
   }

   private static record UniformParameters(float x, float y, float z, float progress, float envelope, float seed, float unusedX, float unusedY) {
   }

   private static record WaveInstance(Vec3 position, long startedAt, float duration, float flashDuration, float seed, ClientLevel world) {
   }
}
