package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector2f;
import org.lwjgl.system.MemoryStack;

public final class ImpactNovaModule extends Module {
   public static final int рз = -65282;
   private static final int рр = 0;
   private static final int рГ = 0;
   private static final long хя = 0L;
   private static final float з弟 = 0.0F;
   private static final float зО = 0.0F;
   private static final float зВ = 0.0F;
   private static final String MODULE_NAME = new String("ImpactNova");
   private final ModeSetting appearanceSetting;
   private final BooleanSetting themeColorSetting;
   private final ColorSetting colorSetting;
   private final SliderSetting scaleSetting;
   private final SliderSetting strengthSetting;
   private final List<ImpactNovaModule.Impact> ЗХ;
   private final Random з;
   private final RenderPipeline Зю;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<EntityRenderStateEvent> entityRenderStateEventListener;
   private static final String MODULE_DESCRIPTION = new String("Шейдерная накладка на модель после удара");
   private static final String акщ = new String("Вид");
   private static final String ак7 = new String("Импульс");
   private static final String акl = new String("Сжигание");
   private static final String ако = new String("Цвет темы");
   private static final String акЪ = new String("Цвет");
   private static final String акЯ = new String("Масштаб");
   private static final int акй = -7643905;
   private static final String акя = new String("Сила");
   private static final float акЦ = 0.5F;
   private static final float ак4 = 0.1F;
   private static final String ак2 = new String("dimasik/impact_nova_model");
   private static final float ак5 = 0.3F;
   private static final float акэ = 0.1F;
   private static final String ак6 = new String("hands_fullscreen");
   private static final String ак8 = new String("impact_nova_model");
   private static final String акю = new String("ImpactNova");
   private static final String акм = new String("MaskSampler");
   private static final String ак3 = new String("MaskSampler");
   private static final double акь = 0.001;
   private static final int аки = -65282;
   private static final double аке = 0.25;
   private static final float акМ = 1000.0F;
   private static final float акч = 0.002F;
   private static final float акп = 0.2F;
   private static final float акЫ = 0.2F;
   private static final double ак诶 = 0.5;
   private static final float акБ = 1.0E-5F;
   private static final float ак西 = 0.55F;
   private static final float акК = 0.5F;
   private static final float ак弟 = 0.15F;
   private static final float акО = 0.03F;
   private static final float акВ = 0.5F;
   private static final float акЬ = 0.2F;
   private static final float акУ = 0.2F;
   private static final float акб = 0.12F;
   private static final float акС = 0.72F;
   private static final float акд = 0.28F;
   private static final float акИ = 255.0F;
   private static final float ак9 = 255.0F;
   private static final float акк = 255.0F;
   private static final String ак衣 = new String("ImpactNova");
   private static final String акХ = new String("Сжигание");
   private static final String аку = new String("impactNovaOverlay");
   private static final float ак1 = 6.0F;
   private static final float акн = 15.0F;
   private static final float ак_ = 10.0F;
   private static final long ак0 = 2000L;
   private static final String акI = new String("impactNovaUniforms");
   private static final ImpactNovaModule.UniformParameters З = new ImpactNovaModule.UniformParameters(
      0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F
   );

   private void ф(EntityRenderStateEvent var1) {
      if (this.isEnabled() && this.method_37(var1.getEntity())) {
         int var2 = var1.getRenderState().outlineColor;
         if (var2 == 0) {
            var1.getRenderState().outlineColor = -65282;
         }
      }
   }

   private float method_38(Vec3 var1, float var2) {
      float var3 = (float)Math.toRadians((double)var2);
      Vec3 var4 = new Vec3(Math.cos((double)var3), 0.0, Math.sin((double)var3));
      Vec3 var5 = new Vec3(-Math.sin((double)var3), 0.0, Math.cos((double)var3));
      Vec3 var6 = new Vec3(0.0, 1.0, 0.0);
      Vector2f var7 = ScreenProjection.projectNormalized(var1, false);
      if (var7 == null) {
         return 0.0F;
      } else {
         float var8 = 0.0F;

         for (Vec3 var12 : new Vec3[]{var4, var6, var5}) {
            Vector2f var13 = ScreenProjection.projectNormalized(var1.add(var12), false);
            if (var13 != null) {
               var8 = Math.max(var8, (float)Math.hypot((double)(var13.x - var7.x), (double)(var13.y - var7.y)));
            }
         }

         return var8;
      }
   }

   public void ф(RenderTarget var1, RenderTarget var2) {
      if (this.Iр()) {
         long var3 = System.currentTimeMillis();
         float var5 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         float var6 = (float)var1.width / (float)Math.max(var1.height, 1);
         ArrayList var7 = new ArrayList(8);

         for (ImpactNovaModule.Impact var9 : List.copyOf(this.ЗХ)) {
            if (var7.size() >= 8) {
               break;
            }

            if (!this.method_39(var9.target)) {
               float var10 = (float)(var3 - var9.startedAt) / 1000.0F;
               float var11 = Math.clamp(var10 / 2.0F, 0.0F, 1.0F);
               float var12 = this.ка(var11);
               if (!(var12 <= 0.002F)) {
                  ImpactNovaModule.UniformParameters var13 = this.method_38(var9, var5, var6, var11, var10, var12);
                  if (var13 != null) {
                     var7.add(var13);
                  }
               }
            }
         }

         if (!var7.isEmpty()) {
            this.method_38(var1, var2, var7);
         }
      }
   }

   private float к诶(float var1) {
      float var2 = 1.0F - var1;
      return 1.0F - var2 * var2 * var2;
   }

   private float кя(float var1) {
      return var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
   }

   public boolean Iр() {
      this.хГ();
      return this.isEnabled() && !this.ЗХ.isEmpty();
   }

   private void хГ() {
      long var1 = System.currentTimeMillis();
      Iterator var3 = this.ЗХ.iterator();

      while (var3.hasNext()) {
         ImpactNovaModule.Impact var4 = (ImpactNovaModule.Impact)var3.next();
         if (var4.target == null || var4.target.isRemoved() || var1 - var4.startedAt >= 2000L) {
            var3.remove();
         }
      }
   }

   public boolean method_37(Entity var1) {
      if (this.isEnabled() && var1 != null) {
         if (this.method_39(var1)) {
            return false;
         } else {
            this.хГ();

            for (ImpactNovaModule.Impact var3 : this.ЗХ) {
               if (var3.target == var1) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public ImpactNovaModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.appearanceSetting = new ModeSetting(акщ, new SettingOption(ак7), new SettingOption(акl));
      this.themeColorSetting = new BooleanSetting(ако, true);
      this.colorSetting = new ColorSetting(акЪ, false, -7643905).visibleWhen(() -> !this.themeColorSetting.getValue());
      this.scaleSetting = new SliderSetting(акЯ, 1.0F, 0.5F, 2.0F).withStep(0.1F);
      this.strengthSetting = new SliderSetting(акя, 1.0F, 0.3F, 2.0F).withStep(0.1F);
      this.ЗХ = new ArrayList<>();
      this.з = new Random();
      this.Зю = RenderPipelineBuilder.create()
         .withLocation(ак2)
         .withVertexShader(ResourceIdentifiers.core(ак6))
         .withFragmentShader(ResourceIdentifiers.core(ак8))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(RenderPipelineBuilder.EMPTY_VERTEX_FORMAT, PrimitiveTopology.TRIANGLES)
         .withUniform(акю, UniformType.UNIFORM_BUFFER)
         .withSampler(акм)
         .build();
      this.attackEntityEventListener = this::ь;
      this.entityRenderStateEventListener = new EventListener<EntityRenderStateEvent>() {
         {
            Objects.requireNonNull(ImpactNovaModule.this);
         }

         @Override
         public int getPriority() {
            return 50;
         }

         public void onEvent(EntityRenderStateEvent event) {
            this.handleEvent(event);
         }

         public void handleEvent(EntityRenderStateEvent event) {
            ImpactNovaModule.this.ф(event);
         }
      };
      this.addSettings(new Setting[]{this.appearanceSetting, this.themeColorSetting, this.colorSetting, this.scaleSetting, this.strengthSetting});
   }

   private float[] method_38__floatArray1(Vec3 var1, float var2, float var3) {
      float var4 = Math.max(var2 * 0.5F, 0.15F);
      float var5 = 0.03F;
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.POSITIVE_INFINITY;
      float var8 = Float.NEGATIVE_INFINITY;
      float var9 = Float.NEGATIVE_INFINITY;
      int var10 = 0;

      for (float var14 : new float[]{0.0F, var3}) {
         for (float var18 : new float[]{-var4, var4}) {
            for (float var22 : new float[]{-var4, var4}) {
               Vector2f var23 = ScreenProjection.projectNormalized(var1.add((double)var18, (double)var14, (double)var22), false);
               if (var23 != null) {
                  var6 = Math.min(var6, var23.x);
                  var7 = Math.min(var7, var23.y);
                  var8 = Math.max(var8, var23.x);
                  var9 = Math.max(var9, var23.y);
                  var10++;
               }
            }
         }
      }

      return var10 < 2
         ? new float[]{0.0F, 0.0F, 0.0F, 0.0F}
         : new float[]{Math.max(0.0F, var6 - var5), Math.max(0.0F, var7 - var5), Math.min(1.0F, var8 + var5), Math.min(1.0F, var9 + var5)};
   }

   private float method_38__float(Vec3 var1, float var2, float var3) {
      float var4 = var2 * 0.5F;
      float var5 = Float.POSITIVE_INFINITY;
      float var6 = Float.POSITIVE_INFINITY;
      float var7 = Float.NEGATIVE_INFINITY;
      float var8 = Float.NEGATIVE_INFINITY;
      int var9 = 0;

      for (float var13 : new float[]{0.0F, var3}) {
         for (float var17 : new float[]{-var4, var4}) {
            for (float var21 : new float[]{-var4, var4}) {
               Vector2f var22 = ScreenProjection.projectNormalized(var1.add((double)var17, (double)var13, (double)var21), false);
               if (var22 != null) {
                  var5 = Math.min(var5, var22.x);
                  var6 = Math.min(var6, var22.y);
                  var7 = Math.max(var7, var22.x);
                  var8 = Math.max(var8, var22.y);
                  var9++;
               }
            }
         }
      }

      if (var9 < 2) {
         return 0.0F;
      } else {
         float var23 = (var7 - var5) / Math.max(var2, 0.2F);
         float var24 = (var8 - var6) / Math.max(var3, 0.2F);
         return Math.max(var23, var24);
      }
   }

   private Vec3 О(AttackEntityEvent var1) {
      if (MC.hitResult instanceof EntityHitResult var2 && var2.getEntity() == var1.getTarget()) {
         return var2.getLocation();
      }

      AABB var4 = var1.getTarget().getBoundingBox().inflate(0.001);
      Vec3 var5 = var1.getPlayer().getEyePosition();
      return var4.clip(var5, var4.getCenter()).orElse(var4.getCenter());
   }

   private float Ощ() {
      return this.appearanceSetting.is(акХ) ? 1.0F : 0.0F;
   }

   private ImpactNovaModule.UniformParameters method_38(ImpactNovaModule.Impact var1, float var2, float var3, float var4, float var5, float var6) {
      Entity var7 = var1.target;
      Vec3 var8 = this.Ы(var7);
      float var9 = Math.max(var7.getBbHeight(), 0.2F);
      float var10 = Math.max(var7.getBbWidth(), 0.2F);
      Vec3 var11 = var8.add(0.0, (double)var9 * 0.5, 0.0);
      Vector2f var12 = ScreenProjection.projectNormalized(var11, true);
      if (var12 == null) {
         return null;
      } else {
         float var13 = this.method_38(var11, var7.getYRot(var2));
         var13 = Math.max(var13, this.method_38__float(var8, var10, var9));
         if (var13 < 1.0E-5F) {
            return null;
         } else {
            Vector2f var14 = ScreenProjection.projectNormalized(var8.add(var1.localHit), false);
            if (var14 == null) {
               return null;
            } else {
               float[] var15 = this.method_38__floatArray1(var8, var10, var9);
               return new ImpactNovaModule.UniformParameters(
                  var12.x,
                  var12.y,
                  var13,
                  var1.seed,
                  var14.x,
                  var14.y,
                  var15[0],
                  var15[1],
                  var15[2],
                  var15[3],
                  var4,
                  var5,
                  var6,
                  this.к诶(Math.clamp(var4 / 0.55F, 0.0F, 1.0F))
               );
            }
         }
      }
   }

   private void ь(AttackEntityEvent var1) {
      if (var1.getStage() == AttackEntityEvent.Stage.POST && var1.getTarget() != null && var1.getPlayer() == MC.player) {
         Entity var2 = var1.getTarget();
         Vec3 var3 = this.О(var1).subtract(this.Ы(var2));
         this.ЗХ.add(new ImpactNovaModule.Impact(var2, var3, System.currentTimeMillis(), this.з.nextFloat()));

         while (this.ЗХ.size() > 8) {
            this.ЗХ.removeFirst();
         }
      }
   }

   private Vec3 Ы(Entity var1) {
      float var2 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      return new Vec3(Mth.lerp((double)var2, var1.xo, var1.getX()), Mth.lerp((double)var2, var1.yo, var1.getY()), Mth.lerp((double)var2, var1.zo, var1.getZ()));
   }

   private boolean method_39(Entity var1) {
      if (var1 != null && MC.gameRenderer != null) {
         Vec3 var2 = MC.gameRenderer.mainCamera().position();
         return var1.getBoundingBox().inflate(0.25).contains(var2);
      } else {
         return false;
      }
   }

   private float ка(float var1) {
      float var2 = this.кя(Math.clamp(var1 / 0.12F, 0.0F, 1.0F));
      float var3 = this.кя(Math.clamp((var1 - 0.72F) / 0.28F, 0.0F, 1.0F));
      return var2 * (1.0F - var3);
   }

   private void method_38(RenderTarget var1, RenderTarget var2, List<ImpactNovaModule.UniformParameters> var3) {
      CommandEncoder var4 = RenderSystem.getDevice().createCommandEncoder();
      GpuBuffer var5 = null;

      try {
         MemoryStack var6 = MemoryStack.stackPush();

         try {
            int var7 = this.themeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue();
            Std140Builder var8 = Std140Builder.onStack(var6, 560)
               .putVec4(this.Ощ(), this.strengthSetting.getValue(), (float)var3.size(), this.scaleSetting.getValue())
               .putVec4((float)ColorUtils.red(var7) / 255.0F, (float)ColorUtils.green(var7) / 255.0F, (float)ColorUtils.blue(var7) / 255.0F, 1.0F)
               .putVec4((float)var1.width, (float)var1.height, 0.0F, 0.0F);

            for (int var9 = 0; var9 < 8; var9++) {
               ImpactNovaModule.UniformParameters var10 = var9 < var3.size() ? var3.get(var9) : З;
               var8.putVec4(var10.centerU(), var10.centerV(), var10.blockScale(), var10.seed());
            }

            for (int var24 = 0; var24 < 8; var24++) {
               ImpactNovaModule.UniformParameters var28 = var24 < var3.size() ? var3.get(var24) : З;
               var8.putVec4(var28.hitU(), var28.hitV(), 0.0F, 0.0F);
            }

            for (int var25 = 0; var25 < 8; var25++) {
               ImpactNovaModule.UniformParameters var29 = var25 < var3.size() ? var3.get(var25) : З;
               var8.putVec4(var29.minU(), var29.minV(), var29.maxU(), var29.maxV());
            }

            for (int var26 = 0; var26 < 8; var26++) {
               ImpactNovaModule.UniformParameters var30 = var26 < var3.size() ? var3.get(var26) : З;
               var8.putVec4(var30.progress(), var30.age(), var30.envelope(), var30.growth());
            }

            ByteBuffer var27 = var8.get();
            var5 = RenderSystem.getDevice().createBuffer(() -> акI, 128, var27);
            RenderPass var31 = var4.createRenderPass(() -> аку, var2.getColorTextureView(), Optional.empty());

            try {
               var31.setPipeline(this.Зю);
               var31.bindTexture(ак3, var1.getColorTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST));
               var31.setUniform(ак衣, var5);
               var31.draw(3, 1, 0, 0);
            } catch (Throwable var21) {
               if (var31 != null) {
                  try {
                     var31.close();
                  } catch (Throwable var20) {
                     var21.addSuppressed(var20);
                  }
               }

               throw var21;
            }

            if (var31 != null) {
               var31.close();
            }
         } catch (Throwable var22) {
            if (var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var19) {
                  var22.addSuppressed(var19);
               }
            }

            throw var22;
         }

         if (var6 != null) {
            var6.close();
         }
      } finally {
         if (var5 != null) {
            var5.close();
         }
      }
   }

   @Override
   public void onDisable() {
      this.ЗХ.clear();
   }

   private static record Impact(Entity target, Vec3 localHit, long startedAt, float seed) {
   }

   private static record UniformParameters(
      float centerU,
      float centerV,
      float blockScale,
      float seed,
      float hitU,
      float hitV,
      float minU,
      float minV,
      float maxU,
      float maxV,
      float progress,
      float age,
      float envelope,
      float growth
   ) {
   }
}
