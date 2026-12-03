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
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class BeautifulModule extends Module {
   private static final int рЯ = 208;
   private static final String MODULE_NAME = new String("Beautiful");
   private final SettingLabel ф;
   private final BooleanSetting wetSurfacesSetting;
   private final SliderSetting reflectionSetting;
   private final SliderSetting wetnessAmountSetting;
   private final ModeSetting wetnessQualitySetting;
   private final SettingLabel л;
   private final BooleanSetting rainSoundsSetting;
   private final SliderSetting rainVolumeSetting;
   private final RenderPipeline Зи;
   private final Matrix4f 诶;
   private final Matrix4f Б;
   private final float[] I;
   private final float[] ы;
   private final EventListener<WorldSceneEffectsEvent> worldSceneEffectsEventListener;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private TextureTarget field_31;
   private GpuBuffer К;
   private final BeautifulModule.AmbientLoop[] З;
   private int рЦ;
   private static final String MODULE_DESCRIPTION = new String("Мокрые поверхности, отражения и звуки дождя");
   private static final String с7к = new String("Мокрый мир");
   private static final String с73 = new String("Мокрые поверхности");
   private static final String с7衣 = new String("Отражение");
   private static final String с7_ = new String("Количество влаги");
   private static final float с7Х = 70.0F;
   private static final float с71 = 100.0F;
   private static final float с7н = 5.0F;
   private static final String с7ы = new String("Качество влаги");
   private static final float с70 = 60.0F;
   private static final float с7у = 100.0F;
   private static final float с7I = 5.0F;
   private static final String с7ш = new String("Низкое");
   private static final String с7ц = new String("Среднее");
   private static final String сlЕ = new String("Высокое");
   private static final String сlЗ = new String("Атмосфера");
   private static final String сlН = new String("Звуки дождя");
   private static final String сlЩ = new String("Громкость дождя");
   private static final String сlх = new String("dimasik/beautiful_wet_world");
   private static final float сlа = 0.65F;
   private static final float сlс = 0.05F;
   private static final String сl必 = new String("hands_fullscreen");
   private static final String сlП = new String("beautiful_wet_world");
   private static final String сlф = new String("WetWorld");
   private static final String сlл = new String("SceneSampler");
   private static final String сlД = new String("DepthSampler");
   private static final String сlз = new String("Низкое");
   private static final long сlШ = 3600000L;
   private static final float сlР = 1000.0F;
   private static final String сlГ = new String("Высокое");
   private static final float сlр = 14.0F;
   private static final String сlъ = new String("Beautiful wet world");
   private static final float сlт = 40.0F;
   private static final float сlА = 24.0F;
   private static final float сlг = 100.0F;
   private static final float сlЖ = 100.0F;
   private static final float сlЭ = 0.35F;
   private static final float сlЙ = 0.45F;
   private static final float сlФ = 0.98F;
   private static final float сlЮ = 24.0F;
   private static final String сlЛ = new String("WetWorld");
   private static final String сlO = new String("SceneSampler");
   private static final String сlТ = new String("DepthSampler");
   private static final String сlЧ = new String("Beautiful scene backup");
   private static final String сlй = new String("Beautiful wet world");
   private static final float сlв = 0.45F;
   private static final float сlж = 0.6F;
   private static final float сlщ = 0.9F;
   private static final float сl7 = 255.0F;
   private static final float сll = 255.0F;
   private static final float сlо = 255.0F;
   private static final float сlЪ = (float) (Math.PI / 180.0);
   private static final Vec3[] с = new Vec3[]{new Vec3(-4.0, 1.5, 0.0), new Vec3(4.0, 1.5, 0.0), new Vec3(0.0, 1.5, -4.0), new Vec3(0.0, 1.5, 4.0)};
   private static final double сlЯ = -4.0;
   private static final double сlЦ = 1.5;
   private static final double сl4 = 4.0;
   private static final double сlя = 1.5;
   private static final double сl5 = 1.5;
   private static final double сlэ = -4.0;
   private static final double сl2 = 1.5;
   private static final double сl6 = 4.0;

   private static void ц(CommandEncoder var0, RenderTarget var1, RenderTarget var2) {
      int var3 = Math.min(var1.width, var2.width);
      int sx = Math.min(var1.height, var2.height);
      var0.copyTextureToTexture(var1.getColorTexture(), var2.getColorTexture(), 0, 0, 0, 0, 0, var3, sx);
   }

   private void Т(WorldRenderEvent var1) {
      if (this.isEnabled()
         && this.wetSurfacesSetting.getValue()
         && !RainModule.г5()
         && MC.level != null
         && MC.player != null
         && MC.gameRenderer != null
         && var1.getViewRotationMatrix() != null
         && var1.getProjectionMatrix() != null
         && (!(this.reflectionSetting.getValue() <= 0.0F) || !(this.wetnessAmountSetting.getValue() <= 0.0F))) {
         Camera var2 = MC.gameRenderer.mainCamera();
         if (var2 != null && var2.getFluidInCamera() == FogType.NONE) {
            RenderTarget var3 = MC.gameRenderer.mainRenderTarget();
            if (var3 != null
               && var3.getColorTexture() != null
               && var3.getDepthTexture() != null
               && var3.getColorTextureView() != null
               && var3.getDepthTextureView() != null
               && !var3.getDepthTexture().isClosed()) {
               this.诶.set(var1.getProjectionMatrix()).mul(var1.getViewRotationMatrix());
               this.Б.set(this.诶).invert();
               Vec3 var4 = var2.position();
               float var5 = var1.getPartialTick();
               CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
               this.ц(var6, var3, var2, var4, var5);
            }
         }
      }
   }

   private static GpuBuffer ц(GpuBuffer var0, String var1, int var2) {
      return var0 != null && !var0.isClosed() ? var0 : RenderSystem.getDevice().createBuffer(() -> var1, 136, (long)var2);
   }

   public BeautifulModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.ф = new SettingLabel(с7к);
      this.wetSurfacesSetting = new BooleanSetting(с73, true);
      this.reflectionSetting = new SliderSetting(с7衣, 70.0F, 0.0F, 100.0F).withStep(5.0F).visibleWhen(this.wetSurfacesSetting::getValue);
      this.wetnessAmountSetting = new SliderSetting(с7_, 60.0F, 0.0F, 100.0F).withStep(5.0F).visibleWhen(this.wetSurfacesSetting::getValue);
      this.wetnessQualitySetting = new ModeSetting(с7ы, 1, new SettingOption(с7ш), new SettingOption(с7ц), new SettingOption(сlЕ))
         .visibleWhen(this.wetSurfacesSetting::getValue);
      this.л = new SettingLabel(сlЗ);
      this.rainSoundsSetting = new BooleanSetting(сlН, false);
      this.rainVolumeSetting = new SliderSetting(сlЩ, 0.65F, 0.0F, 1.0F).withStep(0.05F).visibleWhen(this.rainSoundsSetting::getValue);
      this.Зи = RenderPipelineBuilder.create()
         .withLocation(сlх)
         .withVertexShader(ResourceIdentifiers.core(сl必))
         .withFragmentShader(ResourceIdentifiers.core(сlП))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withoutBlend()
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(сlф, UniformType.UNIFORM_BUFFER)
         .withSampler(сlл)
         .withSampler(сlД)
         .build();
      this.诶 = new Matrix4f();
      this.Б = new Matrix4f();
      this.I = new float[3];
      this.ы = new float[3];
      this.worldSceneEffectsEventListener = this::Т;
      this.clientWorldTickEventListener = var1 -> this.method_34_434();
      this.З = new BeautifulModule.AmbientLoop[с.length];
      this.addSettings(
         new Setting[]{
            this.ф,
            this.wetSurfacesSetting,
            this.reflectionSetting,
            this.wetnessAmountSetting,
            this.wetnessQualitySetting,
            this.л,
            this.rainSoundsSetting,
            this.rainVolumeSetting
         }
      );
   }

   @Override
   public void onDisable() {
      this.method_34_414();
   }

   private static void method_5f(GpuBuffer var0) {
      if (var0 != null && !var0.isClosed()) {
         var0.close();
      }
   }

   private void ю(int var1, int var2) {
      int var3 = Math.max(1, var1);
      int var4 = Math.max(1, var2);
      if (this.field_31 == null) {
         this.field_31 = new TextureTarget(сlЧ, var3, var4, false, GpuFormat.RGBA8_UNORM);
      } else if (this.field_31.width != var3 || this.field_31.height != var4) {
         this.field_31.resize(var3, var4);
      }
   }

   private float[] ц(Camera var1, float var2) {
      float[] var3 = this.I;
      var3[0] = 0.45F;
      var3[1] = 0.6F;
      var3[2] = 0.9F;

      try {
         Object var4 = var1.attributeProbe().getValue(EnvironmentAttributes.SKY_COLOR, var2);
         if (var4 instanceof Integer var5) {
            var3[0] = (float)(var5 >> 16 & 0xFF) / 255.0F;
            var3[1] = (float)(var5 >> 8 & 0xFF) / 255.0F;
            var3[2] = (float)(var5 & 0xFF) / 255.0F;
         } else if (var4 instanceof Vector3f var6) {
            var3[0] = var6.x;
            var3[1] = var6.y;
            var3[2] = var6.z;
         } else if (var4 instanceof Vector4f var7) {
            var3[0] = var7.x;
            var3[1] = var7.y;
            var3[2] = var7.z;
         }
      } catch (Throwable var8) {
      }

      return var3;
   }

   private void method_34_41c() {
      if (this.field_31 != null) {
         this.field_31.destroyBuffers();
         this.field_31 = null;
      }
   }

   private float[] А(Camera var1, float var2) {
      float var3 = 0.0F;

      try {
         var3 = (Float)var1.attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, var2) * (float) (Math.PI / 180.0);
      } catch (Throwable var5) {
      }

      this.ы[0] = -Mth.sin((double)var3);
      this.ы[1] = Mth.cos((double)var3);
      this.ы[2] = 0.0F;
      return this.ы;
   }

   private void ц(CommandEncoder var1, RenderTarget var2, Camera var3, Vec3 var4, float var5) {
      this.ю(var2.width, var2.height);
      ц(var1, var2, this.field_31);
      float var6 = (float)(System.currentTimeMillis() % 3600000L) / 1000.0F;
      float var7 = this.wetnessQualitySetting.is(сlз) ? 14.0F : (this.wetnessQualitySetting.is(сlГ) ? 40.0F : 24.0F);
      float[] var8 = this.ц(var3, var5);
      float[] var9 = this.А(var3, var5);
      boolean var10 = MC.level.dimensionType().hasSkyLight();
      MemoryStack var11 = MemoryStack.stackPush();

      try {
         ByteBuffer var12 = Std140Builder.onStack(var11, 208)
            .putMat4f(this.诶)
            .putMat4f(this.Б)
            .putVec4((float)var4.x, (float)var4.y, (float)var4.z, var6)
            .putVec4(var8[0], var8[1], var8[2], this.reflectionSetting.getValue() / 100.0F)
            .putVec4(var9[0], var9[1], var9[2], this.wetnessAmountSetting.getValue() / 100.0F)
            .putVec4(0.35F, var10 ? 0.45F : 0.0F, var7, 0.98F)
            .putVec4(24.0F, 1.0F, 0.0F, 0.0F)
            .get();
         this.К = ц(this.К, сlъ, 208);
         var1.writeToBuffer(this.К.slice(), var12);
      } catch (Throwable var17) {
         if (var11 != null) {
            try {
               var11.close();
            } catch (Throwable var15) {
               var17.addSuppressed(var15);
            }
         }

         throw var17;
      }

      if (var11 != null) {
         var11.close();
      }

      RenderPass var18 = var1.createRenderPass(() -> сlй, var2.getColorTextureView(), Optional.empty());

      try {
         var18.setPipeline(this.Зи);
         var18.setUniform(сlЛ, this.К);
         var18.bindTexture(сlO, this.field_31.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var18.bindTexture(сlТ, var2.getDepthTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
         var18.draw(3, 1, 0, 0);
      } catch (Throwable var16) {
         if (var18 != null) {
            try {
               var18.close();
            } catch (Throwable var14) {
               var16.addSuppressed(var14);
            }
         }

         throw var16;
      }

      if (var18 != null) {
         var18.close();
      }
   }

   public void method_34_414() {
      this.method_34_447();
      this.method_34_41c();
      method_5f(this.К);
      this.К = null;
   }

   private void method_34_447() {
      for (int var1 = 0; var1 < this.З.length; var1++) {
         if (this.З[var1] != null) {
            this.З[var1].finish();
            MC.getSoundManager().stop(this.З[var1]);
            this.З[var1] = null;
         }
      }

      this.рЦ = 0;
   }

   private void method_34_434() {
      if (!this.isEnabled() || !this.rainSoundsSetting.getValue() || this.rainVolumeSetting.getValue() <= 0.0F || MC.level == null || MC.player == null) {
         this.method_34_447();
      } else if (!MC.isPaused()) {
         SoundManager var1 = MC.getSoundManager();
         if (this.рЦ > 0) {
            this.рЦ--;
         } else {
            for (int var2 = 0; var2 < this.З.length; var2++) {
               if (this.З[var2] == null || !var1.isActive(this.З[var2])) {
                  this.З[var2] = new BeautifulModule.AmbientLoop(var2);
                  var1.play(this.З[var2]);
                  this.рЦ = 20;
               }
            }
         }
      }
   }

   private final class AmbientLoop extends AbstractTickableSoundInstance {
      private final ClientLevel Н;
      private final Vec3 П;
      private static final float шЛ = 0.88F;
      private static final float шO = 0.07F;
      private static final float шТ = 0.2F;
      private static final float шЧ = 0.15F;
      private static final float шв = 0.38F;

      public void tick() {
         if (MinecraftAccess.MC.level == this.Н
            && MinecraftAccess.MC.player != null
            && BeautifulModule.this.isEnabled()
            && BeautifulModule.this.rainSoundsSetting.getValue()) {
            this.updatePosition();
            float var1 = MinecraftAccess.MC.gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE ? 1.0F : 0.2F;
            this.volume = Mth.lerp(0.15F, this.volume, BeautifulModule.this.rainVolumeSetting.getValue() * 0.38F * var1);
         } else {
            this.stop();
         }
      }

      public boolean canStartSilent() {
         return true;
      }

      private void finish() {
         this.stop();
      }

      private AmbientLoop(int var2) {
         Objects.requireNonNull(BeautifulModule.this);
         super(SoundEvents.WEATHER_RAIN, SoundSource.MASTER, RandomSource.create());
         this.Н = MinecraftAccess.MC.level;
         this.П = BeautifulModule.с[var2];
         this.looping = true;
         this.delay = 0;
         this.relative = false;
         this.attenuation = Attenuation.LINEAR;
         this.pitch = 0.88F + (float)var2 * 0.07F;
         this.volume = 0.0F;
         this.updatePosition();
      }

      private void updatePosition() {
         Vec3 var1 = MinecraftAccess.MC.gameRenderer.mainCamera().position().add(this.П);
         this.x = var1.x;
         this.y = var1.y;
         this.z = var1.z;
      }
   }
}
