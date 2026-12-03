package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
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
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.math.Axis;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import sg.mx.RenderPipelinesAccessor;

public class ChinaHatModule extends Module {
   private static final int field_444_436__int = 64;
   private static final float фЛ = 0.0F;
   private static final int field_444_449__int = 0;
   private static final int ф7 = 0;
   private static final int фl = 0;
   private static final int фо = 0;
   private static final double field_429_430__double = 0.0;
   private final ModeSetting modeSetting;
   private final MultiToggleSetting displaySetting;
   private final SliderSetting radiusSetting;
   private final SliderSetting heightSetting;
   private final SliderSetting paddingSetting;
   private final SliderSetting speedSetting;
   private final SliderSetting opacitySetting;
   private final SliderSetting sizeSetting;
   private final SliderSetting trailLengthSetting;
   private final SliderSetting colorOffsetSetting;
   private final BooleanSetting alwaysShowSetting;
   private final BooleanSetting useThemeColorSetting;
   private final ColorSetting colorSetting;
   private final RenderPipeline Е0;
   private final RenderPipeline Еу;
   private final RenderPipeline ЕI;
   private final RenderPipeline Еы;
   private final Map<Integer, LinkedList<Vec3>[]> ЗШ;
   private final Vector4f П;
   private final Matrix4f Л;
   private final Matrix4f O;
   private final Matrix3f З;
   private final Vector4f ф;
   private final Vector4f л;
   private long ЩЦ;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private float фO;
   private float фТ;
   private float фЧ;
   private float фв;
   private float field_444_436__float;
   private float field_444_449__float;
   private static final String MODULE_NAME = new String("ChinaHat");
   private static final String MODULE_DESCRIPTION = new String("Конус над головой игрока");
   private static final String с西т = new String("Режим");
   private static final String с西А = new String("Обычный");
   private static final String с西г = new String("Градиент");
   private static final String с西Ж = new String("Контур");
   private static final String с西Э = new String("Cyber");
   private static final String с西Й = new String("Призраки 1");
   private static final String с西Ф = new String("Призраки 2");
   private static final String с西Ю = new String("Призраки 3");
   private static final String с西ъ = new String("Отображать");
   private static final String с西Л = new String("Себя");
   private static final String с西O = new String("Друзей");
   private static final String с西Т = new String("Игроков");
   private static final String с西Ч = new String("Радиус");
   private static final float с西в = 0.65F;
   private static final float с西ж = 0.3F;
   private static final float с西щ = 1.4F;
   private static final float с西7 = 0.05F;
   private static final String с西l = new String("Высота");
   private static final float с西о = 0.35F;
   private static final float с西Ъ = 0.1F;
   private static final float с西й = 0.9F;
   private static final float с西Я = 0.05F;
   private static final String с西Ц = new String("Отступ");
   private static final float с西4 = 0.08F;
   private static final float с西я = -0.2F;
   private static final float с西5 = 0.4F;
   private static final float с西э = 0.01F;
   private static final String с西2 = new String("Скорость");
   private static final float с西6 = 45.0F;
   private static final float с西8 = 180.0F;
   private static final String с西ю = new String("Прозрачность");
   private static final float с西м = 0.75F;
   private static final float с西ь = 0.15F;
   private static final float с西и = 0.05F;
   private static final String с西е = new String("Размер");
   private static final float с西М = 0.3F;
   private static final float с西ч = 0.05F;
   private static final float с西п = 0.01F;
   private static final String с西Ы = new String("Длина трейла");
   private static final float с西诶 = 25.0F;
   private static final float с西Б = 5.0F;
   private static final float с西西 = 100.0F;
   private static final String с西К = new String("Смещение цвета");
   private static final float с西弟 = 360.0F;
   private static final String с西О = new String("Всегда показывать");
   private static final String с西В = new String("Авто цвет под тему");
   private static final String с西Ь = new String("Цвет");
   private static final int с西У = -38006;
   private static final String с西б = new String("dimasik/china_hat");
   private static final String с西С = new String("target_esp_crystal");
   private static final String с西д = new String("target_esp_crystal");
   private static final String с西И = new String("dimasik/china_hat_ghost3");
   private static final String с西9 = new String("dead_chams");
   private static final String с西к = new String("dead_chams");
   private static final String с西3 = new String("Sampler0");
   private static final String с西衣 = new String("dimasik/pipeline/chinahat_cyber_glass");
   private static final String с西Х = new String("chinahat");
   private static final String с西1 = new String("chinahat");
   private static final String с西н = new String("dimasik/pipeline/chinahat_cyber_bloom");
   private static final String с西_ = new String("chinahat");
   private static final String с西0 = new String("chinahat");
   private static final long с西у = -1L;
   private static final String с西I = new String("Призраки");
   private static final String с西ы = new String("Призраки 1");
   private static final String с西ш = new String("Cyber");
   private static final long с西ц = -1L;
   private static final String сКЕ = new String("Призраки 3");
   private static final long сКЗ = -1L;
   private static final float сКН = 0.05F;
   private static final String сКЩ = new String("Призраки 2");
   private static final String сКа = new String("Призраки 1");
   private static final String сКс = new String("Контур");
   private static final int сКх = 9347071;
   private static final int сК必 = 6061823;
   private static final float сКП = 0.9375F;
   private static final String сКф = new String("chinaHatCyberGlass");
   private static final String сКл = new String("chinaHatCyberBloom");
   private static final double сКД = Math.PI;
   private static final double сКШ = 20.0;
   private static final double сКР = 1000.0;
   private static final float сКз = 10.0F;
   private static final float сКр = 0.3F;
   private static final float сКГ = 1.6F;
   private static final float сКт = 0.5F;
   private static final float сКА = 0.26F;
   private static final float сКг = 0.42F;
   private static final float сКЖ = (float) (Math.PI * 2);
   private static final float сКЭ = 6.0F;
   private static final float сКЙ = 4.0F;
   private static final float сКФ = 1.9F;
   private static final float сКЮ = 0.35F;
   private static final int сКъ = -15394268;
   private static final float сКЛ = 0.45F;
   private static final float сКO = 1.25F;
   private static final float сКТ = 0.5F;
   private static final float сКЧ = 0.22F;
   private static final float сКв = 0.42F;
   private static final float сКж = 0.38F;
   private static final float сКщ = 0.22F;
   private static final float сК7 = 0.44F;
   private static final float сКl = 0.02F;
   private static final float сКо = 0.42F;
   private static final float сКЪ = 0.18F;
   private static final float сКй = 0.36F;
   private static final float сКЯ = 0.4F;
   private static final float сКЦ = 0.2F;
   private static final float сК4 = 0.28F;
   private static final float сКя = 0.06F;
   private static final float сК5 = 0.48F;
   private static final float сКэ = 0.34F;
   private static final float сК2 = 0.06F;
   private static final float сК6 = 0.48F;
   private static final float сК8 = 0.2F;
   private static final float сКю = 0.28F;
   private static final float сКм = 0.36F;
   private static final float сКь = 0.4F;
   private static final float сКи = 0.42F;
   private static final float сКе = 0.18F;
   private static final float сКМ = 0.44F;
   private static final float сКч = 0.02F;
   private static final float сКп = 0.38F;
   private static final float сКЫ = 0.22F;
   private static final float сК诶 = 0.22F;
   private static final float сКБ = 0.42F;
   private static final float сК西 = 0.05F;
   private static final float сКК = 0.13F;
   private static final float сК弟 = 0.14F;
   private static final float сКО = 0.07F;
   private static final float сКВ = 0.11F;
   private static final float сКЬ = 0.13F;
   private static final float сКУ = 0.14F;
   private static final float сКб = 0.07F;
   private static final float сКС = 0.11F;
   private static final float сКд = 1.0E-5F;
   private static final float сКИ = 1.0E-5F;
   private static final float сК9 = 1.0E-5F;
   private static final double сКк = 0.004;
   private static final float сК3 = 45.0F;
   private static final double сК衣 = Math.PI * 2;
   private static final double сКХ = -1.0;
   private static final double сК1 = 0.8;
   private static final double сКн = 0.04;
   private static final float сК_ = 0.26F;
   private static final float сК0 = 0.16F;
   private static final float сКу = 0.35F;
   private static final double сКI = 1.8;
   private static final float сКы = 0.12F;
   private static final float сКш = 1.0E-5F;
   private static final float сКц = (float) (Math.PI * 2);
   private static final float с弟Е = 8.0F;
   private static final float с弟З = (float) (Math.PI * 2);
   private static final float с弟Н = 8.0F;
   private static final float с弟Щ = 0.5F;
   private static final float с弟а = 100.0F;
   private static final float с弟с = 90.0F;
   private static final float с弟х = 90.0F;
   private static final float с弟必 = 90.0F;
   private static final float с弟П = 0.8333334F;
   private static final float с弟ф = 0.12F;
   private static final float с弟л = -1.0F;
   private static final float с弟Д = 0.3F;
   private static final float с弟Ш = -1.0F;
   private static final float с弟Р = 0.3F;
   private static final String с弟з = new String("Градиент");
   private static final float с弟р = 0.95F;
   private static final float с弟Г = 0.9F;
   private static final float с弟т = (float) (Math.PI * 2);
   private static final float с弟А = 64.0F;
   private static final float с弟г = (float) (Math.PI * 2);
   private static final float с弟Ж = 64.0F;
   private static final float с弟Э = 0.01F;
   private static final float с弟Й = 0.030000001F;
   private static final float с弟Ф = 0.012F;
   private static final float с弟Ю = (float) (Math.PI * 2);
   private static final float с弟ъ = 64.0F;
   private static final float с弟Л = (float) (Math.PI * 2);
   private static final float с弟O = 64.0F;
   private static final float с弟Т = 0.012F;
   private static final float с弟Ч = 0.012F;
   private static final float с弟в = 0.012F;
   private static final float с弟ж = 0.012F;
   private static final String с弟щ = new String("Градиент");
   private static final String с弟7 = new String("Призраки 1");
   private static final String с弟l = new String("Призраки 2");
   private static final String с弟о = new String("Призраки 3");
   private static final String с弟Ъ = new String("Себя");
   private static final String с弟й = new String("Призраки 3");
   private static final String с弟Я = new String("Друзей");
   private static final String с弟Ц = new String("Игроков");
   private static final String с弟4 = new String("chinaHat");
   private static final String с弟я = new String("Sampler0");
   private static final long с弟5 = -1L;
   private static final String с弟э = new String("chinaHatGhost3");
   private static final String с弟2 = new String("chinaHatGhost3Vertices");
   private static final String с弟6 = new String("Градиент");
   private static final String с弟8 = new String("Cyber");
   private static final String с弟ю = new String("Градиент");
   private static final String с弟м = new String("Cyber");
   private static final String с弟ь = new String("Призраки 3");
   private static final String с弟и = new String("Призраки 3");
   private static final String с弟е = new String("Призраки 3");
   private static final String с弟М = new String("Призраки 3");
   private static final String с弟ч = new String("Cyber");
   private static final String с弟п = new String("Cyber");
   private static final String с弟Ы = new String("Cyber");
   private static final String с弟诶 = new String("Призраки 3");
   private static final String с弟Б = new String("Cyber");
   private static final String с弟西 = new String("Cyber");
   private static final String с弟К = new String("dimasik");
   private static final String с弟弟 = new String("images/fireflies/bloom.png");
   private static final Identifier 弟 = Identifier.fromNamespaceAndPath(с弟К, с弟弟);
   private static final BlendFunction с = new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE);

   public ChinaHatModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.modeSetting = new ModeSetting(
         с西т,
         new SettingOption(с西А),
         new SettingOption(с西г),
         new SettingOption(с西Ж),
         new SettingOption(с西Э),
         new SettingOption(с西Й),
         new SettingOption(с西Ф),
         new SettingOption(с西Ю)
      );
      this.displaySetting = new MultiToggleSetting(с西ъ, new SettingOption(с西Л, true), new SettingOption(с西O, false), new SettingOption(с西Т, false));
      this.radiusSetting = new SliderSetting(с西Ч, 0.65F, 0.3F, 1.4F).withStep(0.05F).visibleWhen(() -> !this.modeSetting.is(с弟西));
      this.heightSetting = new SliderSetting(с西l, 0.35F, 0.1F, 0.9F).withStep(0.05F).visibleWhen(() -> !this.modeSetting.is(с弟诶) && !this.modeSetting.is(с弟Б));
      this.paddingSetting = new SliderSetting(с西Ц, 0.08F, -0.2F, 0.4F).withStep(0.01F).visibleWhen(() -> !this.modeSetting.is(с弟Ы));
      this.speedSetting = new SliderSetting(с西2, 45.0F, 0.0F, 180.0F).withStep(1.0F).visibleWhen(() -> !this.modeSetting.is(с弟п));
      this.opacitySetting = new SliderSetting(с西ю, 0.75F, 0.15F, 1.0F).withStep(0.05F).visibleWhen(() -> !this.modeSetting.is(с弟ч));
      this.sizeSetting = new SliderSetting(с西е, 0.3F, 0.05F, 1.0F).withStep(0.01F).visibleWhen(() -> this.modeSetting.is(с弟М));
      this.trailLengthSetting = new SliderSetting(с西Ы, 25.0F, 5.0F, 100.0F).withStep(1.0F).visibleWhen(() -> this.modeSetting.is(с弟е));
      this.colorOffsetSetting = new SliderSetting(с西К, 0.0F, 0.0F, 360.0F).withStep(1.0F).visibleWhen(() -> this.modeSetting.is(с弟и));
      this.alwaysShowSetting = new BooleanSetting(с西О, false).visibleWhen(() -> this.modeSetting.is(с弟ь));
      this.useThemeColorSetting = new BooleanSetting(с西В, true).visibleWhen(() -> !this.modeSetting.is(с弟ю) && !this.modeSetting.is(с弟м));
      this.colorSetting = new ColorSetting(с西Ь, false, -38006)
         .visibleWhen(() -> !this.useThemeColorSetting.getValue() && !this.modeSetting.is(с弟6) && !this.modeSetting.is(с弟8));
      this.Е0 = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(с西б)
         .withVertexShader(ResourceIdentifiers.core(с西С))
         .withFragmentShader(ResourceIdentifiers.core(с西д))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .build();
      this.Еу = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(с西И)
         .withVertexShader(ResourceIdentifiers.core(с西9))
         .withFragmentShader(ResourceIdentifiers.core(с西к))
         .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(с西3)
         .build();
      this.ЕI = RenderPipelinesAccessor.register(
         RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET, RenderPipelines.GLOBALS_SNIPPET)
            .withLocation(с西衣)
            .withVertexShader(ResourceIdentifiers.core(с西Х))
            .withFragmentShader(ResourceIdentifiers.core(с西1))
            .withDepthTest(CompareOp.ALWAYS_PASS)
            .withDepthWrite(false)
            .withCull(false)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL, PrimitiveTopology.TRIANGLES)
            .build()
      );
      this.Еы = RenderPipelinesAccessor.register(
         RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET, RenderPipelines.GLOBALS_SNIPPET)
            .withLocation(с西н)
            .withVertexShader(ResourceIdentifiers.core(с西_))
            .withFragmentShader(ResourceIdentifiers.core(с西0))
            .withDepthTest(CompareOp.ALWAYS_PASS)
            .withDepthWrite(false)
            .withCull(false)
            .withBlend(с)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL, PrimitiveTopology.TRIANGLES)
            .build()
      );
      this.ЗШ = new HashMap<>();
      this.П = new Vector4f();
      this.Л = new Matrix4f();
      this.O = new Matrix4f();
      this.З = new Matrix3f();
      this.ф = new Vector4f();
      this.л = new Vector4f();
      this.ЩЦ = -1L;
      this.worldRenderEventListener = this::У;
      this.addSettings(
         new Setting[]{
            this.modeSetting,
            this.displaySetting,
            this.radiusSetting,
            this.heightSetting,
            this.paddingSetting,
            this.speedSetting,
            this.opacitySetting,
            this.sizeSetting,
            this.trailLengthSetting,
            this.colorOffsetSetting,
            this.alwaysShowSetting,
            this.useThemeColorSetting,
            this.colorSetting
         }
      );
   }

   private static boolean Ф(Vector4f var0) {
      float var1 = Mth.sqrt(var0.x * var0.x + var0.y * var0.y + var0.z * var0.z);
      if (!(var1 < 1.0E-5F) && Float.isFinite(var1)) {
         var0.x /= var1;
         var0.y /= var1;
         var0.z /= var1;
         return true;
      } else {
         return false;
      }
   }

   private void Й(WorldRenderEvent var1, float var2, Vec3 var3) {
      if (this.ЩЦ < 0L) {
         this.ЩЦ = System.currentTimeMillis();
      }

      Camera var4 = MC.gameRenderer.mainCamera();
      float var5 = this.radiusSetting.getValue();
      float var6 = this.sizeSetting.getValue();
      float var7 = this.speedSetting.getValue();
      float var8 = this.opacitySetting.getValue();
      int var9 = this.trailLengthSetting.getValue().intValue();
      float var10 = this.colorOffsetSetting.getValue();
      long var11 = System.currentTimeMillis();
      PoseStack var13 = var1.getPoseStack();
      BufferBuilder var14 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
      int var15 = 0;

      for (Player var17 : MC.level.players()) {
         if (this.Ъ(var17)) {
            ChinaHatModule.PoseParameters var18 = this.method_424__ChinaHatModule_ZgustoeQYfxujUdl_vh2m2u(var17, var2);
            this.Ф(this.Л, var3, var17, var2, var18, 0.0F, this.Ф(var17, var18, false));
            float var19 = var5 * var18.scale;
            float var20 = var6 * var18.scale;

            for (int var21 = 0; var21 < 2; var21++) {
               double var22 = (double)var21 * Math.PI;

               for (int var24 = 0; var24 < var9; var24++) {
                  float var25 = (1.0F - (float)var24 / (float)var9) * var8;
                  float var26 = var20 * (1.0F - (float)var24 / (float)var9);
                  double var27 = ((double)(var11 - this.ЩЦ) - (double)var24 * 20.0) / 1000.0;
                  double var29 = var27 * (double)(var7 / 10.0F) + var22;
                  this.П.set((float)(Math.sin(var29) * (double)var19), 0.0F, (float)(Math.cos(var29) * (double)var19), 1.0F);
                  this.Л.transform(this.П);
                  float var31 = this.П.x;
                  float var32 = this.П.y;
                  float var33 = this.П.z;
                  int var34 = (int)(var10 + (float)(var24 * 30));
                  int var35 = this.useThemeColorSetting.getValue() ? ColorUtils.animatedAccent(var34) : this.colorSetting.getValue();
                  int var36 = ColorUtils.withOpacity(var35, var25);
                  int var37 = ColorUtils.withOpacity(ColorUtils.lerpRgbaVector(var35, -1, 0.3F), var25);
                  var13.pushPose();
                  var13.translate(var31, var32, var33);
                  var13.mulPose(Axis.YP.rotationDegrees(-var4.yRot()));
                  var13.mulPose(Axis.XP.rotationDegrees(var4.xRot()));
                  Matrix4f var38 = var13.last().pose();
                  var15 += Ф(var14, var38, var26, var36);
                  var15 += Ф(var14, var38, var26 * 1.6F, var37);
                  var13.popPose();
               }
            }
         }
      }

      this.Ш(var14, var15);
   }

   @Override
   public void onDisable() {
      this.ЩЦ = -1L;
      this.ЗШ.clear();
      super.onDisable();
   }

   private void Й(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, Vector4f var6) {
      var1.addVertex(var2, var3, var4, var5).setUv(0.0F, 0.0F).setColor(var6.x, var6.y, var6.z, var6.w);
   }

   private void Ф(Vec3 var1, Player var2, float var3, float var4) {
      ChinaHatModule.PoseParameters var5 = this.method_424__ChinaHatModule_ZgustoeQYfxujUdl_vh2m2u(var2, var3);
      this.Ф(this.Л, var1, var2, var3, var5, var4, this.Ф(var2, var5, false));
      this.Л.invert();
      this.П.set(0.0F, 0.0F, 0.0F, 1.0F);
      this.Л.transform(this.П);
   }

   private int Ф(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, int var7) {
      Vector4f var8 = ColorUtils.normalizedArgb(var7);
      Vector4f var9 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(-15394268, Math.max(0.45F, var8.w)));
      float var11 = var6 * 1.25F;
      float[] var12 = new float[]{
         0.0F,
         var11 * 0.5F,
         var6 * 0.22F,
         var11 * 0.42F,
         var6 * 0.38F,
         var11 * 0.22F,
         var6 * 0.44F,
         var11 * 0.02F,
         var6 * 0.42F,
         -var11 * 0.18F,
         var6 * 0.36F,
         -var11 * 0.4F,
         var6 * 0.2F,
         -var11 * 0.28F,
         var6 * 0.06F,
         -var11 * 0.48F,
         0.0F,
         -var11 * 0.34F,
         -var6 * 0.06F,
         -var11 * 0.48F,
         -var6 * 0.2F,
         -var11 * 0.28F,
         -var6 * 0.36F,
         -var11 * 0.4F,
         -var6 * 0.42F,
         -var11 * 0.18F,
         -var6 * 0.44F,
         var11 * 0.02F,
         -var6 * 0.38F,
         var11 * 0.22F,
         -var6 * 0.22F,
         var11 * 0.42F
      };
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      float var16 = 0.0F;
      float var17 = 0.0F;
      float var18 = 0.0F;
      if (!this.Ф(var3, var4, var5, 1.0F, 1.0F)) {
         var13 = 1.0F;
         var17 = 1.0F;
      } else {
         var13 = this.фO;
         var14 = this.фТ;
         var15 = this.фЧ;
         var16 = this.фв;
         var17 = this.field_444_436__float;
         var18 = this.field_444_449__float;
      }

      int var19 = var12.length / 2;
      int var20 = 0;
      float var21 = 0.0F;
      float var22 = var11 * 0.05F;

      for (int var23 = 0; var23 < var19; var23++) {
         int var24 = (var23 + 1) % var19;
         var20 += this.Ф(var1, var2, var3, var4, var5, var21, var22, var13, var14, var15, var16, var17, var18, var8);
         var20 += this.Ф(var1, var2, var3, var4, var5, var12[var23 * 2], var12[var23 * 2 + 1], var13, var14, var15, var16, var17, var18, var8);
         var20 += this.Ф(var1, var2, var3, var4, var5, var12[var24 * 2], var12[var24 * 2 + 1], var13, var14, var15, var16, var17, var18, var8);
         var20 += this.Ф(var1, var2, var3, var4, var5, var21, var22, var13, var14, var15, var16, var17, var18, var8);
      }

      var20 += this.Ф(var1, var2, var3, var4, var5, -var6 * 0.13F, var11 * 0.14F, var6 * 0.07F, var11 * 0.11F, var13, var14, var15, var16, var17, var18, var9);
      return var20
         + this.Ф(var1, var2, var3, var4, var5, var6 * 0.13F, var11 * 0.14F, var6 * 0.07F, var11 * 0.11F, var13, var14, var15, var16, var17, var18, var9);
   }

   private int Ф(BufferBuilder var1, PoseStack var2, Vec3 var3, Player var4, float var5) {
      float var6 = this.Ф(var2, var3, var4, var5, 0.0F);
      Matrix4f var7 = var2.last().pose();
      this.O.set(var7).invert();
      this.ф.set(1.0F, 0.0F, 0.0F, 0.0F);
      this.O.transform(this.ф);
      this.л.set(0.0F, 1.0F, 0.0F, 0.0F);
      this.O.transform(this.л);
      if (Ф(this.ф) && Ф(this.л)) {
         float var8 = this.radiusSetting.getValue() * var6;
         float var9 = this.heightSetting.getValue() * var6;
         float var10 = this.opacitySetting.getValue();
         int var11 = this.О(0);
         int var12 = this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN_TWO) : this.О(48);
         double var13 = (double)System.currentTimeMillis() * 0.004 * (double)(this.speedSetting.getValue() / 45.0F);
         LinkedList[] var15 = this.Ф(var4.getId());
         int var16 = 0;

         for (int var17 = 0; var17 < var15.length; var17++) {
            double var18 = (double)var17 * ((Math.PI * 2) / (double)var15.length);
            double var20 = Math.sin(var13 + var18) * (double)var8;
            double var22 = Math.cos(var13 + var18) * (double)var8;
            double var24 = var17 % 2 == 0 ? 1.0 : -1.0;
            double var26 = Math.sin((var13 + var18) * 0.8) * var24 * (double)var9;
            LinkedList<Vec3> var28 = var15[var17];
            Vec3 var29 = new Vec3(var20, var26, var22);
            if (!var28.isEmpty()) {
               Vec3 var30 = var28.getFirst();
               double var31 = var30.distanceTo(var29);
               int var33 = Mth.clamp((int)Math.ceil(var31 / 0.04), 1, 6);

               for (int var34 = 1; var34 <= var33; var34++) {
                  var28.addFirst(var30.lerp(var29, (double)var34 / (double)var33));
               }
            } else {
               var28.addFirst(var29);
            }

            while (var28.size() > 24) {
               var28.removeLast();
            }

            int var42 = 0;
            int var43 = var28.size();

            for (Vec3 var44 : var28) {
               float var45 = 1.0F - (float)var42 / (float)var43;
               float var35 = (float)var44.x;
               float var36 = (float)var44.y;
               float var37 = (float)var44.z;
               int var38 = ColorUtils.lerpRgbaVector(var11, var12, var45);
               float var39 = var42 == 0 ? 0.26F : 0.16F;
               float var40 = var39 * var45 * Math.max(var10, 0.35F);
               float var41 = (float)(Math.pow((double)var45, 1.8) * (double)var10);
               var16 += this.Ф(var1, var7, var35, var36, var37, var40, var38, var41);
               if (var42 == 0) {
                  var16 += this.Ф(var1, var7, var35, var36, var37, 0.12F, -1, var10);
               }

               var42++;
            }
         }

         var2.popPose();
         return var16;
      } else {
         var2.popPose();
         return 0;
      }
   }

   private void Ф(WorldRenderEvent var1, float var2, Vec3 var3) {
      int var4 = 9347071;
      int var5 = 6061823;
      PoseStack var6 = var1.getPoseStack();
      BufferBuilder var7 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL);
      BufferBuilder var8 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL);
      int var9 = 0;
      int var10 = 0;

      for (Player var12 : MC.level.players()) {
         if (this.Ъ(var12)) {
            float var13 = this.Й(var6, var3, var12, var2, 0.0F) * 0.9375F;
            Matrix4f var14 = var6.last().pose();
            this.З.set(var6.last().normal());
            var9 += ChinaHatGeometry.щ(var7, var14, this.З, var4, var5, 1.0F, var13, var13);
            var10 += ChinaHatGeometry.Ц(var8, var14, this.З, var4, var5, 1.0F, var13, var13);
            var6.popPose();
         }
      }

      this.Ф(var7, var9, this.ЕI, сКф);
      this.Ф(var8, var10, this.Еы, сКл);
   }

   private float Й(PoseStack var1, Vec3 var2, Player var3, float var4, float var5) {
      ChinaHatModule.PoseParameters var6 = this.method_424__ChinaHatModule_ZgustoeQYfxujUdl_vh2m2u(var3, var4);
      var1.pushPose();
      this.Ф(var1, var2, var3, var4, var6, var5, this.Ф(var3, var6, true));
      return var6.scale;
   }

   private float Ф(PoseStack var1, Vec3 var2, Player var3, float var4, float var5) {
      ChinaHatModule.PoseParameters var6 = this.method_424__ChinaHatModule_ZgustoeQYfxujUdl_vh2m2u(var3, var4);
      var1.pushPose();
      this.Ф(var1, var2, var3, var4, var6, var5, this.Ф(var3, var6, false));
      return var6.scale;
   }

   private LinkedList<Vec3>[] Ф(int var1) {
      return this.ЗШ.computeIfAbsent(var1, var0 -> {
         LinkedList[] var1x = new LinkedList[5];

         for (int var2 = 0; var2 < var1x.length; var2++) {
            var1x[var2] = new LinkedList();
         }

         return var1x;
      });
   }

   private boolean Ъ(Player var1) {
      if (var1 != MC.player) {
         return DimasikClient.getInstance().getManagers().getFriends().containsName(var1.getName().getString())
            ? this.displaySetting.isSelected(с弟Я)
            : this.displaySetting.isSelected(с弟Ц);
      } else if (!this.displaySetting.isSelected(с弟Ъ)) {
         return false;
      } else {
         return !MC.options.getCameraType().isFirstPerson() ? true : this.modeSetting.is(с弟й) && this.alwaysShowSetting.getValue();
      }
   }

   private void Н(BufferBuilder var1, int var2) {
      this.Ф(var1, var2, this.Е0, с弟4);
   }

   private float Ф(Player var1, ChinaHatModule.PoseParameters var2, boolean var3) {
      boolean var4 = var2.xRot != 0.0F || var2.swimShift > 0.0F || var1.isFallFlying() || var1.isVisuallySwimming() || var1.isVisuallyCrawling();
      float var5 = (var4 ? var1.getDimensions(Pose.STANDING).height() : var1.getBbHeight()) * var2.scale;
      return var3 ? var5 * 0.8333334F - 0.12F : var5 + this.paddingSetting.getValue();
   }

   private int Ф(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, int var7, float var8) {
      Vector4f var9 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(var7, var8));
      Vector4f var10 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(var7, 0.0F));
      int vertexCount = 0;

      for (int var12 = 0; var12 < 8; var12++) {
         float var13 = (float) (Math.PI * 2) * (float)var12 / 8.0F;
         float var14 = (float) (Math.PI * 2) * (float)(var12 + 1) / 8.0F;
         float var15 = Mth.cos((double)var13);
         float var16 = Mth.sin((double)var13);
         float var17 = Mth.cos((double)var14);
         float var18 = Mth.sin((double)var14);
         this.Й(var1, var2, var3, var4, var5, var9);
         this.Й(
            var1,
            var2,
            var3 + this.ф.x * var15 * var6 + this.л.x * var16 * var6,
            var4 + this.ф.y * var15 * var6 + this.л.y * var16 * var6,
            var5 + this.ф.z * var15 * var6 + this.л.z * var16 * var6,
            var10
         );
         this.Й(
            var1,
            var2,
            var3 + this.ф.x * var17 * var6 + this.л.x * var18 * var6,
            var4 + this.ф.y * var17 * var6 + this.л.y * var18 * var6,
            var5 + this.ф.z * var17 * var6 + this.л.z * var18 * var6,
            var10
         );
         this.Й(var1, var2, var3, var4, var5, var9);
         vertexCount += 4;
      }

      return vertexCount;
   }

   private boolean ШУ() {
      return this.modeSetting.is(с弟7) || this.modeSetting.is(с弟l) || this.modeSetting.is(с弟о);
   }

   private int Ф(
      BufferBuilder var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      Vector4f var16
   ) {
      this.Ф(var1, var2, var3, var4, var5, var6 - var8, var7 - var9, var10, var11, var12, var13, var14, var15, var16);
      this.Ф(var1, var2, var3, var4, var5, var6 - var8, var7 + var9, var10, var11, var12, var13, var14, var15, var16);
      this.Ф(var1, var2, var3, var4, var5, var6 + var8, var7 + var9, var10, var11, var12, var13, var14, var15, var16);
      this.Ф(var1, var2, var3, var4, var5, var6 + var8, var7 - var9, var10, var11, var12, var13, var14, var15, var16);
      return 4;
   }

   private int О(int var1) {
      if (!this.modeSetting.is(с弟щ) && (!this.ШУ() || !this.useThemeColorSetting.getValue())) {
         return this.useThemeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue();
      } else {
         return ColorUtils.animatedAccent(var1 * 3);
      }
   }

   private void Ф(Matrix4f var1, Vec3 var2, Player var3, float var4, ChinaHatModule.PoseParameters var5, float var6, float var7) {
      Vec3 var8 = method_424__Vec3_1tpvibv(var3, var4);
      var1.translation((float)(var8.x - var2.x), (float)(var8.y - var2.y), (float)(var8.z - var2.z));
      var1.rotate(Axis.YP.rotationDegrees(-var5.bodyYaw));
      if (var5.xRot != 0.0F) {
         var1.rotate(Axis.XP.rotationDegrees(var5.xRot));
      }

      if (var5.swimShift > 0.0F) {
         var1.translate(0.0F, -1.0F * var5.swimShift * var5.scale, 0.3F * var5.swimShift * var5.scale);
      }

      var1.translate(0.0F, var7, 0.0F);
      if (var6 != 0.0F) {
         var1.rotate(Axis.YP.rotation(var6));
      }
   }

   private int Ф(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5) {
      int vertexCount = 0;
      boolean var7 = this.modeSetting.is(с弟з);
      Vector4f var8 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(this.О(0), var5 * (var7 ? 0.95F : 0.9F)));

      for (int var9 = 0; var9 < 64; var9++) {
         float var10 = (float) (Math.PI * 2) * (float)var9 / 64.0F;
         float var11 = (float) (Math.PI * 2) * (float)(var9 + 1) / 64.0F;
         float var12 = Mth.cos((double)var10) * var3;
         float var13 = Mth.sin((double)var10) * var3;
         float var14 = Mth.cos((double)var11) * var3;
         float var15 = Mth.sin((double)var11) * var3;
         Vector4f var16 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(this.О(var9), var5));
         Vector4f var17 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(this.О(var9 + 1), var5));
         this.Й(var1, var2, 0.0F, var4, 0.0F, var8);
         this.Й(var1, var2, var12, 0.0F, var13, var16);
         this.Й(var1, var2, var14, 0.0F, var15, var17);
         this.Й(var1, var2, 0.0F, var4, 0.0F, var8);
         vertexCount += 4;
      }

      return vertexCount;
   }

   private static Vec3 method_424__Vec3_1tpvibv(Player var0, float var1) {
      return new Vec3(Mth.lerp((double)var1, var0.xo, var0.getX()), Mth.lerp((double)var1, var0.yo, var0.getY()), Mth.lerp((double)var1, var0.zo, var0.getZ()));
   }

   private int Й(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5) {
      int vertexCount = 0;
      float var7 = Math.max(0.01F, var3 - 0.030000001F);
      float var8 = 0.012F;

      for (int var9 = 0; var9 < 64; var9++) {
         float var10 = (float) (Math.PI * 2) * (float)var9 / 64.0F;
         float var11 = (float) (Math.PI * 2) * (float)(var9 + 1) / 64.0F;
         Vector4f var12 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(this.О(var9), var5));
         Vector4f var13 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(this.О(var9 + 1), var5));
         float var14 = Mth.cos((double)var10) * var3;
         float var15 = Mth.sin((double)var10) * var3;
         float var16 = Mth.cos((double)var11) * var3;
         float var17 = Mth.sin((double)var11) * var3;
         float var18 = Mth.cos((double)var10) * var7;
         float var19 = Mth.sin((double)var10) * var7;
         float var20 = Mth.cos((double)var11) * var7;
         float var21 = Mth.sin((double)var11) * var7;
         this.Й(var1, var2, var14, 0.0F, var15, var12);
         this.Й(var1, var2, var16, 0.0F, var17, var13);
         this.Й(var1, var2, var20, 0.0F, var21, var13);
         this.Й(var1, var2, var18, 0.0F, var19, var12);
         vertexCount += 4;
         if (var9 % 4 == 0) {
            float var22 = -Mth.sin((double)var10);
            float var23 = Mth.cos((double)var10);
            Vector4f var24 = ColorUtils.normalizedArgb(ColorUtils.withOpacity(this.О(var9), var5));
            this.Й(var1, var2, var22 * var8, var4, var23 * var8, var24);
            this.Й(var1, var2, var14 + var22 * 0.012F, 0.0F, var15 + var23 * 0.012F, var12);
            this.Й(var1, var2, var14 - var22 * 0.012F, 0.0F, var15 - var23 * 0.012F, var12);
            this.Й(var1, var2, -var22 * var8, var4, -var23 * var8, var24);
            vertexCount += 4;
         }
      }

      return vertexCount;
   }

   private int Й(BufferBuilder var1, PoseStack var2, Vec3 var3, Player var4, float var5, float var6) {
      float var7 = this.Ф(var2, var3, var4, var5, var6);
      this.Ф(var3, var4, var5, var6);
      Matrix4f var8 = var2.last().pose();
      float var9 = this.radiusSetting.getValue() * var7;
      float var10 = this.heightSetting.getValue() * var7;
      float var11 = this.opacitySetting.getValue();
      float var12 = Mth.clamp(var9 * 0.5F, 0.26F, 0.42F);
      int var13 = 0;

      for (int var14 = 0; var14 < 6; var14++) {
         float var15 = (float) (Math.PI * 2) * (float)var14 / 6.0F;
         float var16 = Mth.sin((double)(var6 * 4.0F + (float)var14 * 1.9F)) * var10 * 0.35F;
         var13 += this.Ф(
            var1, var8, Mth.cos((double)var15) * var9, var16, Mth.sin((double)var15) * var9, var12, ColorUtils.withOpacity(this.О(var14 * 8), var11)
         );
      }

      var2.popPose();
      return var13;
   }

   private boolean Ф(float var1, float var2, float var3, float var4, float var5) {
      float var6 = this.П.x - var1;
      float var7 = this.П.y - var2;
      float var8 = this.П.z - var3;
      float var9 = Mth.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
      if (var9 < 1.0E-5F) {
         return false;
      } else {
         var6 /= var9;
         var7 /= var9;
         var8 /= var9;
         float var11 = 0.0F;
         float var12 = -var6;
         float var13 = Mth.sqrt(var8 * var8 + var12 * var12);
         float var10;
         if (var13 < 1.0E-5F) {
            var10 = var4;
            var11 = 0.0F;
            var12 = 0.0F;
         } else {
            float var14 = var4 / var13;
            var10 = var8 * var14;
            var12 *= var14;
         }

         float var24 = var7 * var12 - var8 * var11;
         float var15 = var8 * var10 - var6 * var12;
         float var16 = var6 * var11 - var7 * var10;
         float var17 = Mth.sqrt(var24 * var24 + var15 * var15 + var16 * var16);
         if (var17 < 1.0E-5F) {
            return false;
         } else {
            float var18 = var5 / var17;
            this.фO = var10;
            this.фТ = var11;
            this.фЧ = var12;
            this.фв = var24 * var18;
            this.field_444_436__float = var15 * var18;
            this.field_444_449__float = var16 * var18;
            return true;
         }
      }
   }

   private void Ф(PoseStack var1, Vec3 var2, Player var3, float var4, ChinaHatModule.PoseParameters var5, float var6, float var7) {
      Vec3 var8 = method_424__Vec3_1tpvibv(var3, var4);
      var1.translate(var8.x - var2.x, var8.y - var2.y, var8.z - var2.z);
      var1.mulPose(Axis.YP.rotationDegrees(-var5.bodyYaw));
      if (var5.xRot != 0.0F) {
         var1.mulPose(Axis.XP.rotationDegrees(var5.xRot));
      }

      if (var5.swimShift > 0.0F) {
         var1.translate(0.0F, -1.0F * var5.swimShift * var5.scale, 0.3F * var5.swimShift * var5.scale);
      }

      var1.translate(0.0F, var7, 0.0F);
      if (var6 != 0.0F) {
         var1.mulPose(Axis.YP.rotation(var6));
      }
   }

   private int Ф(
      BufferBuilder var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      Vector4f var14
   ) {
      this.Й(var1, var2, var3 + var8 * var6 + var11 * var7, var4 + var9 * var6 + var12 * var7, var5 + var10 * var6 + var13 * var7, var14);
      return 1;
   }

   private int Ф(BufferBuilder var1, PoseStack var2, Vec3 var3, Player var4, float var5, float var6) {
      float var7 = this.Ф(var2, var3, var4, var5, var6);
      Matrix4f var8 = var2.last().pose();
      float var9 = this.radiusSetting.getValue() * var7;
      float var10 = this.heightSetting.getValue() * var7;
      float var11 = this.opacitySetting.getValue();
      int var12 = this.modeSetting.is(сКс) ? this.Й(var1, var8, var9, var10, var11) : this.Ф(var1, var8, var9, var10, var11);
      var2.popPose();
      return var12;
   }

   private static int Ф(BufferBuilder var0, Matrix4f var1, float var2, int var3) {
      Vector4f var4 = ColorUtils.normalizedArgb(var3);
      var0.addVertex(var1, -var2, -var2, 0.0F).setUv(0.0F, 0.0F).setColor(var4.x, var4.y, var4.z, var4.w);
      var0.addVertex(var1, -var2, var2, 0.0F).setUv(0.0F, 1.0F).setColor(var4.x, var4.y, var4.z, var4.w);
      var0.addVertex(var1, var2, var2, 0.0F).setUv(1.0F, 1.0F).setColor(var4.x, var4.y, var4.z, var4.w);
      var0.addVertex(var1, var2, -var2, 0.0F).setUv(1.0F, 0.0F).setColor(var4.x, var4.y, var4.z, var4.w);
      return 4;
   }

   private ChinaHatModule.PoseParameters method_424__ChinaHatModule_ZgustoeQYfxujUdl_vh2m2u(Player var1, float var2) {
      float var3 = Mth.rotLerp(var2, var1.yBodyRotO, var1.yBodyRot);
      float var4 = Mth.lerp(var2, var1.xRotO, var1.getXRot());
      float var5 = var1.getSwimAmount(var2);
      float var6 = var1.isBaby() ? 0.5F : 1.0F;
      float var7 = 0.0F;
      float var8 = 0.0F;
      if (var1.isFallFlying()) {
         float var9 = (float)var1.getFallFlyingTicks() + var2;
         float var10 = Mth.clamp(var9 * var9 / 100.0F, 0.0F, 1.0F);
         if (!var1.isAutoSpinAttack()) {
            var7 = var10 * (var4 + 90.0F);
         }
      } else if (var5 > 0.0F) {
         float var11 = var1.isInWater() ? var4 + 90.0F : 90.0F;
         var7 = Mth.lerp(var5, 0.0F, var11);
         if (var1.isVisuallySwimming()) {
            var8 = var5;
         }
      }

      return new ChinaHatModule.PoseParameters(var3, var7, var8, var6);
   }

   private void У(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null) {
         if (с西I.equals(this.modeSetting.getPendingName())) {
            this.modeSetting.selectByName(с西ы);
         }

         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = var1.getCameraPosition();
         if (this.modeSetting.is(с西ш)) {
            this.ЗШ.clear();
            this.ЩЦ = -1L;
            this.Ф(var1, var2, var3);
         } else if (this.modeSetting.is(сКЕ)) {
            this.ЗШ.clear();
            this.Й(var1, var2, var3);
         } else {
            this.ЩЦ = -1L;
            float var4 = (float)Math.toRadians((double)(((float)MC.level.getGameTime() + var2) * this.speedSetting.getValue() * 0.05F));
            boolean var5 = this.modeSetting.is(сКЩ);
            if (!var5) {
               this.ЗШ.clear();
            }

            BufferBuilder var6 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var7 = 0;
            HashSet var8 = var5 ? new HashSet() : null;
            PoseStack var9 = var1.getPoseStack();

            for (Player var11 : MC.level.players()) {
               if (this.Ъ(var11)) {
                  if (var5) {
                     var8.add(var11.getId());
                     var7 += this.Ф(var6, var9, var3, var11, var2);
                  } else if (this.modeSetting.is(сКа)) {
                     var7 += this.Й(var6, var9, var3, var11, var2, var4);
                  } else {
                     var7 += this.Ф(var6, var9, var3, var11, var2, var4);
                  }
               }
            }

            if (var8 != null) {
               this.ЗШ.keySet().removeIf(var1x -> !var8.contains(var1x));
            }

            this.Н(var6, var7);
         }
      }
   }

   private void Ф(BufferBuilder var1, int var2, RenderPipeline var3, String var4) {
      MeshData var5 = var1.build();
      if (var5 != null) {
         if (var2 == 0) {
            var5.close();
         } else {
            GpuBuffer var6 = null;

            try {
               DrawState var7 = var5.drawState();
               int var8 = var7.indexCount();
               AutoStorageIndexBuffer var9 = RenderSystem.getSequentialBuffer(var7.primitiveTopology());
               GpuBuffer var10 = var9.getBuffer(var8);
               IndexType var11 = var9.type();
               var6 = RenderSystem.getDevice().createBuffer(() -> var4 + "Vertices", 32, var5.vertexBuffer());
               RenderTarget var12 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var13 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var14 = var13.createRenderPass(
                  () -> var4, var12.getColorTextureView(), Optional.empty(), var12.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setPipeline(var3);
                  var14.setVertexBuffer(0, var6.slice());
                  var14.setIndexBuffer(var10, var11);
                  var14.drawIndexed(var8, 1, 0, 0, 0);
               } catch (Throwable var22) {
                  if (var14 != null) {
                     try {
                        var14.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var14 != null) {
                  var14.close();
               }
            } finally {
               if (var6 != null) {
                  var6.close();
               }

               var5.close();
            }
         }
      }
   }

   private void Ш(BufferBuilder var1, int var2) {
      MeshData var3 = var1.build();
      if (var3 != null) {
         if (var2 == 0) {
            var3.close();
         } else {
            GpuBuffer var4 = null;

            try {
               DrawState var5 = var3.drawState();
               int var6 = var5.indexCount();
               AutoStorageIndexBuffer var7 = RenderSystem.getSequentialBuffer(var5.primitiveTopology());
               GpuBuffer var8 = var7.getBuffer(var6);
               IndexType var9 = var7.type();
               var4 = RenderSystem.getDevice().createBuffer(() -> с弟2, 32, var3.vertexBuffer());
               RenderTarget var10 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var12 = MC.getTextureManager().getTexture(弟);
               RenderPass var13 = var11.createRenderPass(
                  () -> с弟э, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var13);
                  var13.setPipeline(this.Еу);
                  var13.bindTexture(с弟я, var12.getTextureView(), var12.getSampler());
                  var13.setVertexBuffer(0, var4.slice());
                  var13.setIndexBuffer(var8, var9);
                  var13.drawIndexed(var6, 1, 0, 0, 0);
               } catch (Throwable var21) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var13 != null) {
                  var13.close();
               }
            } finally {
               if (var4 != null) {
                  var4.close();
               }

               var3.close();
            }
         }
      }
   }

   private static record PoseParameters(float bodyYaw, float xRot, float swimShift, float scale) {
   }
}
