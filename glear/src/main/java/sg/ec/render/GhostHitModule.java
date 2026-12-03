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
import java.awt.Color;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector4f;
import sg.mx.RenderTypeAccessor;

public class GhostHitModule extends Module {
   private final SubmitNodeStorage Щ = new SubmitNodeStorage();
   private static final String MODULE_NAME = new String("GhostHit");
   private static final int П3 = 65280;
   private static final long Щз = 0L;
   private static final String MODULE_DESCRIPTION = new String("Призрак цели при ударе и тотеме");
   private static final String ЕЬл = new String("Время жизни");
   private static boolean аб;
   private static final String ЕЬр = new String("Высота подъёма");
   private static final String ЕЬг = new String("Прозрачность");
   private final SliderSetting lifetimeSetting = new SliderSetting(ЕЬл, 1450.0F, 300.0F, 4000.0F).withStep(10.0F);
   private final SliderSetting riseHeightSetting = new SliderSetting(ЕЬр, 1.85F, 0.0F, 5.0F).withStep(0.05F);
   private final SliderSetting opacitySetting = new SliderSetting(ЕЬг, 0.55F, 0.05F, 1.0F).withStep(0.01F);
   private final SliderSetting glowSetting;
   private final SliderSetting glowSizeSetting;
   private final BooleanSetting edgeGlowSetting;
   private final SliderSetting edgeSharpnessSetting;
   private final BooleanSetting sparksSetting;
   private final SliderSetting sparkCountSetting;
   private final SliderSetting maxGhostsSetting;
   private final BooleanSetting totemSetting;
   private final BooleanSetting rainbowGlowSetting;
   private final BooleanSetting themeColorSetting;
   private final ColorSetting colorSetting;
   private final CopyOnWriteArrayList<GhostHitModule.GhostState> 必;
   private int ПХ;
   private final RenderPipeline Ек;
   private final EventListener<AttackEntityEvent> attackEntityEventListener;
   private final EventListener<PacketReceiveEvent> packetReceiveEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String ЕЬФ = new String("Свечение");
   private static final String ЕЬъ = new String("Размер свечения");
   private static final String ЕЬв = new String("Свечение по краям");
   private static final float ЕЬД = 1450.0F;
   private static final float ЕЬШ = 300.0F;
   private static final float ЕЬР = 4000.0F;
   private static final float ЕЬз = 10.0F;
   private static final String ЕЬж = new String("Резкость краёв");
   private static final float ЕЬГ = 1.85F;
   private static final float ЕЬт = 5.0F;
   private static final float ЕЬА = 0.05F;
   private static final String ЕЬЪ = new String("Искры");
   private static final float ЕЬЖ = 0.55F;
   private static final float ЕЬЭ = 0.05F;
   private static final float ЕЬЙ = 0.01F;
   private static final String ЕЬй = new String("Кол-во искр");
   private static final float ЕЬЮ = 0.05F;
   private static final String ЕЬ4 = new String("Макс. призраков");
   private static final float ЕЬЛ = 1.15F;
   private static final float ЕЬO = 0.4F;
   private static final float ЕЬТ = 2.5F;
   private static final float ЕЬЧ = 0.05F;
   private static final String ЕЬэ = new String("Тотем");
   private static final String ЕЬ2 = new String("Радужное свечение");
   private static final float ЕЬщ = 2.5F;
   private static final float ЕЬ7 = 0.5F;
   private static final float ЕЬl = 6.0F;
   private static final float ЕЬо = 0.1F;
   private static final String ЕЬ6 = new String("Цвет темы");
   private static final String ЕЬ8 = new String("Цвет");
   private static final float ЕЬЯ = 14.0F;
   private static final float ЕЬЦ = 40.0F;
   private static final String ЕЬм = new String("dimasik/ghost_hit");
   private static final float ЕЬя = 7.0F;
   private static final float ЕЬ5 = 20.0F;
   private static final String ЕЬь = new String("dead_chams");
   private static final String ЕЬи = new String("dead_chams");
   private static final String ЕЬе = new String("Sampler0");
   private static final String ЕУж = new String("Sampler0");
   private static final int ЕЬю = -10962689;
   private static final String ЕУ5 = new String("ghostHit");
   private static final String ЕУэ = new String("ghostHitVertices");
   private static final String ЕУ2 = new String("ghost_hit_model");
   private static final String ЕУ6 = new String("Sampler0");
   private static final long ЕЬМ = 2000000000L;
   private static final float ЕЬч = 1000000.0F;
   private static final int ЕЬп = 15728880;
   private static final float ЕЬЫ = 1.35F;
   private static final float ЕЬ诶 = 0.01F;
   private static final float ЕЬБ = 1.0E9F;
   private static final int ЕЬ西 = 16777215;
   private static final float ЕЬК = 0.14F;
   private static final float ЕЬ弟 = 0.82F;
   private static final float ЕЬО = 0.18F;
   private static final float ЕЬВ = 3.2F;
   private static final double ЕЬЬ = 0.9;
   private static final float ЕЬУ = 0.5F;
   private static final float ЕЬб = 0.01F;
   private static final float ЕЬС = 0.85F;
   private static final float ЕЬд = 0.15F;
   private static final float ЕЬИ = 3.4F;
   private static final float ЕЬ9 = 3.1F;
   private static final float ЕЬк = 5.2F;
   private static final float ЕЬ3 = 0.18F;
   private static final float ЕЬ衣 = 1.7F;
   private static final float ЕЬХ = 2.9F;
   private static final float ЕЬ1 = 0.35F;
   private static final double ЕЬн = 0.95;
   private static final double ЕЬ_ = 0.18;
   private static final float ЕЬ0 = 0.94F;
   private static final float ЕЬу = 0.06F;
   private static final float ЕЬI = 5.2F;
   private static final float ЕЬы = 1.15F;
   private static final float ЕЬш = 0.55F;
   private static final float ЕЬц = 0.18F;
   private static final float ЕУЕ = 0.55F;
   private static final float ЕУЗ = 0.28F;
   private static final float ЕУН = 0.09F;
   private static final int ЕУЩ = 65382;
   private static final float ЕУа = 0.9F;
   private static final float ЕУс = 1.15F;
   private static final float ЕУх = 0.34F;
   private static final float ЕУ必 = 0.11F;
   private static final float ЕУП = 0.28F;
   private static final float ЕУф = 0.65F;
   private static final float ЕУл = 0.075F;
   private static final int ЕУД = 65348;
   private static final double ЕУШ = Math.PI * 2;
   private static final double ЕУР = 0.025;
   private static final long ЕУз = 9176L;
   private static final float ЕУр = 0.4F;
   private static final float ЕУГ = 0.5F;
   private static final double ЕУт = Math.PI;
   private static final double ЕУА = 2.0;
   private static final double ЕУг = 0.25;
   private static final double ЕУЖ = 0.45;
   private static final double ЕУЭ = 2.5;
   private static final double ЕУЙ = 0.12;
   private static final float ЕУФ = 0.02F;
   private static final double ЕУЮ = 0.1;
   private static final double ЕУъ = 2.1;
   private static final double ЕУЛ = 0.1;
   private static final double ЕУO = 0.1;
   private static final float ЕУТ = 1.1F;
   private static final float ЕУЧ = 0.5F;
   private static final float ЕУв = 0.5F;
   private static final String ЕУ8 = new String("dimasik");
   private static final float ЕУщ = 1.0E9F;
   private static final float ЕУ7 = 0.08F;
   private static final int ЕУl = 65280;
   private static final long ЕУо = 8000000L;
   private static final long ЕУЪ = 40L;
   private static final long ЕУй = 360L;
   private static final float ЕУЯ = 360.0F;
   private static final int ЕУЦ = 16777215;
   private static final int ЕУ4 = 16777215;
   private static final float ЕУя = -1.0F;
   private static final String ЕУю = new String("images/targetesp/glow.png");
   private static final String ЕУм = new String("dimasik/ghost_hit_model");
   private static final String ЕУь = new String("ALPHA_CUTOUT");
   private static final String ЕУе = new String("PER_FACE_LIGHTING");
   private static final String ЕУМ = new String("Sampler1");
   private static final Identifier ч = Identifier.fromNamespaceAndPath(ЕУ8, ЕУю);
   private static final RenderPipeline Е9 = RenderPipelineBuilder.create(RenderPipelines.ENTITY_SNIPPET)
      .withLocation(ЕУм)
      .withShaderDefine(ЕУь, 0.1F)
      .withShaderDefine(ЕУе)
      .withSampler(ЕУМ)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static final Map<Identifier, RenderType> ЗН = new HashMap<>();
   private static final float ЕУи = 0.1F;
   private static int П衣 = 654311423;
   private static final Map<AvatarRenderState, Float> ЗЩ = Collections.synchronizedMap(new IdentityHashMap<>());
   private static final int ЕУч = 654311423;

   private int method_424__int(GhostHitModule.GhostState var1, long var2) {
      if (var1.НЭ) {
         return 65280;
      } else if (this.rainbowGlowSetting.getValue()) {
         float var4 = (float)((var2 / 8000000L + (long)var1.ао * 40L) % 360L) / 360.0F;
         return Color.HSBtoRGB(var4, 1.0F, 1.0F) & 16777215;
      } else {
         return (this.themeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.colorSetting.getValue()) & 16777215;
      }
   }

   @Override
   public void onEnable() {
      this.ЮК();
   }

   @Override
   public void onDisable() {
      this.ЮК();
      аб = false;
   }

   private float lЖ(float var1) {
      float var2 = 1.0F - var1;
      return this.riseHeightSetting.getValue() * (1.0F - var2 * var2 * var2);
   }

   private float method_424__float(GhostHitModule.GhostState var1, long var2) {
      return (float)(var2 - var1.З7) / 1.0E9F;
   }

   private void Ф(GhostHitModule.GhostState var1) {
      this.必.remove(var1);
      ЗЩ.remove(var1.З);
   }

   public GhostHitModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.glowSetting = new SliderSetting(ЕЬФ, 1.0F, 0.0F, 2.0F).withStep(0.05F);
      this.glowSizeSetting = new SliderSetting(ЕЬъ, 1.15F, 0.4F, 2.5F).withStep(0.05F).visibleWhen(() -> this.glowSetting.getValue() > 0.0F);
      this.edgeGlowSetting = new BooleanSetting(ЕЬв, true);
      this.edgeSharpnessSetting = new SliderSetting(ЕЬж, 2.5F, 0.5F, 6.0F).withStep(0.1F).visibleWhen(() -> this.edgeGlowSetting.getValue());
      this.sparksSetting = new BooleanSetting(ЕЬЪ, true);
      this.sparkCountSetting = new SliderSetting(ЕЬй, 14.0F, 2.0F, 40.0F).withStep(1.0F).visibleWhen(() -> this.sparksSetting.getValue());
      this.maxGhostsSetting = new SliderSetting(ЕЬ4, 7.0F, 1.0F, 20.0F).withStep(1.0F);
      this.totemSetting = new BooleanSetting(ЕЬэ, true);
      this.rainbowGlowSetting = new BooleanSetting(ЕЬ2, false);
      this.themeColorSetting = new BooleanSetting(ЕЬ6, true).visibleWhen(() -> !this.rainbowGlowSetting.getValue());
      this.colorSetting = new ColorSetting(ЕЬ8, false, -10962689).visibleWhen(() -> !this.rainbowGlowSetting.getValue() && !this.themeColorSetting.getValue());
      this.必 = new CopyOnWriteArrayList<>();
      this.Ек = RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
         .withLocation(ЕЬм)
         .withVertexShader(ResourceIdentifiers.core(ЕЬь))
         .withFragmentShader(ResourceIdentifiers.core(ЕЬи))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.ADDITIVE)
         .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
         .withSampler(ЕЬе)
         .build();
      this.attackEntityEventListener = this::Х;
      this.packetReceiveEventListener = this::method_32;
      this.worldRenderEventListener = this::衣;
      this.addSettings(
         new Setting[]{
            this.lifetimeSetting,
            this.riseHeightSetting,
            this.opacitySetting,
            this.glowSetting,
            this.glowSizeSetting,
            this.edgeGlowSetting,
            this.edgeSharpnessSetting,
            this.sparksSetting,
            this.sparkCountSetting,
            this.maxGhostsSetting,
            this.totemSetting,
            this.rainbowGlowSetting,
            this.themeColorSetting,
            this.colorSetting
         }
      );
   }

   private int Ф(
      BufferBuilder var1, PoseStack var2, GhostHitModule.GhostState var3, Vec3 var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      float var11 = this.glowSetting.getValue();
      float var12 = this.glowSizeSetting.getValue();
      float var13 = 0.85F + 0.15F * Mth.sin((double)(var9 * 3.4F + (float)var3.ао));
      double var14 = var3.Я.x - var4.x;
      double var16 = var3.Я.y + (double)var7 + 1.0 - var4.y;
      double var18 = var3.Я.z - var4.z;
      int var20 = 0;
      var20 += this.Ф(
         var1,
         var2,
         var14,
         var16,
         var18,
         3.1F * var12 * var13,
         5.2F * var12 * var13,
         0.0F,
         var5,
         var6,
         ColorUtils.withOpacity(var10, Mth.clamp(var11 * var8 * 0.18F, 0.0F, 1.0F))
      );
      return var20
         + this.Ф(
            var1,
            var2,
            var14,
            var16,
            var18,
            1.7F * var12 * var13,
            2.9F * var12 * var13,
            0.0F,
            var5,
            var6,
            ColorUtils.withOpacity(var10, Mth.clamp(var11 * var8 * 0.35F, 0.0F, 1.0F))
         );
   }

   private void З(Matrix4f var1) {
      WorldRenderBuffers.Buffer var2 = WorldRenderBuffers.shared();
      var2.flush();
      Matrix4fStack var3 = RenderSystem.getModelViewStack();
      var3.pushMatrix();

      try {
         var3.mul(var1);
         this.Ф(new PoseStack(), MC.gameRenderer.gameRenderState().levelRenderState, this.Щ, MC.getEntityRenderDispatcher());
         MC.gameRenderer.featureRenderDispatcher().renderAllFeatures(this.Щ);
         var2.flush();
      } finally {
         var3.popMatrix();
      }
   }

   private void lй(int var1) {
      for (GhostHitModule.GhostState var3 : this.必) {
         if (var3.аЪ == var1) {
            this.Ф(var3);
         }
      }
   }

   private void Х(AttackEntityEvent var1) {
      if (this.isEnabled()
         && MC.level != null
         && var1.getStage() == AttackEntityEvent.Stage.POST
         && var1.getPlayer() == MC.player
         && var1.getTarget() instanceof AbstractClientPlayer var2
         && var2.isAlive()) {
         this.Ф(var2, false);
      }
   }

   private void З(BufferBuilder var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, Vector4f var8) {
      var1.addVertex(var2, var3, var4, var5).setUv(var6, var7).setColor(var8.x, var8.y, var8.z, var8.w);
   }

   private float l0(float var1) {
      float var2 = Mth.clamp(var1 / 0.08F, 0.0F, 1.0F);
      float var3 = 1.0F - var1;
      return var2 * var3 * var3;
   }

   public static int и(int var0) {
      return аб ? П衣 : var0;
   }

   private int Ф(
      BufferBuilder var1,
      PoseStack var2,
      GhostHitModule.GhostState var3,
      Vec3 var4,
      float var5,
      float var6,
      double var7,
      float var9,
      float var10,
      float var11,
      int var12,
      int var13,
      float var14
   ) {
      int var15 = 0;

      for (int var16 = 0; var16 < var12; var16++) {
         double var17 = (double)var10 + (double)var16 * ((Math.PI * 2) / (double)var12);
         double var19 = var3.Я.x + Math.cos(var17) * (double)var9 - var4.x;
         double var21 = var7 + Math.sin(var17) * 0.025 - var4.y;
         double var23 = var3.Я.z + Math.sin(var17) * (double)var9 - var4.z;
         var15 += this.Ф(var1, var2, var19, var21, var23, var11, var11, 0.0F, var5, var6, ColorUtils.withOpacity(var13, var14));
      }

      return var15;
   }

   private void 衣(WorldRenderEvent var1) {
      if (MC.level != null && !this.必.isEmpty() && !RainModule.г5()) {
         this.З(var1.getViewRotationMatrix());
         boolean var2 = this.glowSetting.getValue() > 0.0F;
         boolean var3 = this.sparksSetting.getValue();
         boolean var4 = false;

         for (GhostHitModule.GhostState var6 : this.必) {
            if (var6.НЭ) {
               var4 = true;
               break;
            }
         }

         if (var2 || var3 || var4) {
            long var19 = System.nanoTime();
            Vec3 var7 = MC.gameRenderer.mainCamera().position();
            float var8 = MC.gameRenderer.mainCamera().yRot();
            float var9 = MC.gameRenderer.mainCamera().xRot();
            BufferBuilder var10 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            int var11 = 0;

            for (GhostHitModule.GhostState var13 : this.必) {
               if (var13.Р == MC.level) {
                  float var14 = (float)(var19 - var13.З7) / (float)var13.Зl;
                  if (!(var14 >= 1.0F)) {
                     float var15 = this.l0(var14);
                     if (!(var15 <= 0.01F)) {
                        float var16 = this.lЖ(var14);
                        float var17 = this.method_424__float(var13, var19);
                        int var18 = this.method_424__int(var13, var19);
                        if (var2) {
                           var11 += this.Ф(var10, var1.getPoseStack(), var13, var7, var8, var9, var16, var15, var17, var18);
                        }

                        if (var3) {
                           var11 += this.ь(var10, var1.getPoseStack(), var13, var7, var8, var9, var16, var15, var17, var18);
                        }

                        if (var13.НЭ) {
                           var11 += this.З(var10, var1.getPoseStack(), var13, var7, var8, var9, var16, var15, var17, var18);
                        }
                     }
                  }
               }
            }

            this.ь(var10, var11);
         }
      }
   }

   private void Ю6() {
      int var1 = Math.round(this.maxGhostsSetting.getValue());

      while (this.必.size() > var1) {
         GhostHitModule.GhostState var2 = this.必.get(0);
         this.必.remove(var2);
         ЗЩ.remove(var2.З);
      }
   }

   private void Ф(AbstractClientPlayer var1, boolean var2) {
      float var3 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
      if (MC.getEntityRenderDispatcher().extractEntity(var1, var3) instanceof AvatarRenderState var5) {
         this.method_424__void(var5);
         GhostHitModule.GhostState var6 = new GhostHitModule.GhostState(
            var5,
            new Vec3(var5.x, var5.y, var5.z),
            System.nanoTime(),
            var5.scale,
            MC.level,
            this.ПХ++,
            var1.getId(),
            var2,
            var2 ? 2000000000L : (long)(this.lifetimeSetting.getValue() * 1000000.0F)
         );
         this.必.add(var6);
         ЗЩ.put(var5, 0.0F);
         this.Ю6();
      }
   }

   private int З(
      BufferBuilder var1, PoseStack var2, GhostHitModule.GhostState var3, Vec3 var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      double var11 = var3.Я.y + (double)var7 + (double)var3.З.boundingBoxHeight * 0.95 + 0.18;
      double var13 = var3.Я.x - var4.x;
      double var15 = var11 - var4.y;
      double var17 = var3.Я.z - var4.z;
      float var19 = 0.94F + 0.06F * Mth.sin((double)(var9 * 5.2F + (float)var3.ао));
      float var20 = Mth.clamp(var8 * 1.15F, 0.0F, 1.0F);
      int var21 = 0;
      var21 += this.Ф(
         var1, var2, var13, var15, var17, 0.55F * var19, 0.18F * var19, 0.0F, var5, var6, ColorUtils.withOpacity(var10, Mth.clamp(var8 * 0.55F, 0.0F, 1.0F))
      );
      var21 += this.Ф(
         var1, var2, var13, var15, var17, 0.28F * var19, 0.09F * var19, 0.0F, var5, var6, ColorUtils.withOpacity(65382, Mth.clamp(var8 * 0.9F, 0.0F, 1.0F))
      );
      byte var22 = 32;
      float var23 = var9 * 1.15F;
      var21 += this.Ф(var1, var2, var3, var4, var5, var6, var11, 0.34F, var23, 0.11F, var22, var10, var20);
      return var21 + this.Ф(var1, var2, var3, var4, var5, var6, var11, 0.28F, -var23 * 0.65F, 0.075F, var22, 65348, var20);
   }

   private void ЮК() {
      this.必.clear();
      ЗЩ.clear();
      ЗН.clear();
   }

   private int Ф(
      BufferBuilder var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, float var12, float var13, int var14
   ) {
      if (var14 >>> 24 <= 1) {
         return 0;
      } else {
         Vector4f var15 = ColorUtils.normalizedArgb(var14);
         float var16 = var9 * 0.5F;
         float var17 = var10 * 0.5F;
         var2.pushPose();
         var2.translate(var3, var5, var7);
         var2.mulPose(Axis.YP.rotationDegrees(-var12));
         var2.mulPose(Axis.XP.rotationDegrees(var13));
         var2.mulPose(Axis.ZP.rotationDegrees(var11));
         Matrix4f var18 = var2.last().pose();
         this.З(var1, var18, -var16, -var17, 0.0F, 0.0F, 0.0F, var15);
         this.З(var1, var18, -var16, var17, 0.0F, 0.0F, 1.0F, var15);
         this.З(var1, var18, var16, var17, 0.0F, 1.0F, 1.0F, var15);
         this.З(var1, var18, var16, -var17, 0.0F, 1.0F, 0.0F, var15);
         var2.popPose();
         return 4;
      }
   }

   private void ь(BufferBuilder var1, int var2) {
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
               var4 = RenderSystem.getDevice().createBuffer(() -> ЕУэ, 32, var3.vertexBuffer());
               RenderTarget var10 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               AbstractTexture var12 = MC.getTextureManager().getTexture(ч);
               RenderPass var13 = var11.createRenderPass(
                  () -> ЕУ5, var10.getColorTextureView(), Optional.empty(), var10.getDepthTextureView(), OptionalDouble.empty()
               );

               try {
                  RenderSystem.bindDefaultUniforms(var13);
                  var13.setPipeline(this.Ек);
                  var13.bindTexture(ЕУж, var12.getTextureView(), var12.getSampler());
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

   private void Ф(PoseStack var1, LevelRenderState var2, SubmitNodeCollector var3, EntityRenderDispatcher var4) {
      if (MC.level != null && !this.必.isEmpty()) {
         long var5 = System.nanoTime();
         Vec3 var7 = var2.cameraRenderState.pos;

         for (GhostHitModule.GhostState var9 : this.必) {
            if (var9.Р != MC.level) {
               this.Ф(var9);
            } else {
               float var10 = (float)(var5 - var9.З7) / (float)var9.Зl;
               if (var10 >= 1.0F) {
                  this.Ф(var9);
               } else {
                  float var11 = (var9.НЭ ? Math.min(1.0F, this.opacitySetting.getValue() * 1.35F) : this.opacitySetting.getValue()) * this.l0(var10);
                  if (!(var11 <= 0.01F)) {
                     Vec3 var12 = var9.Я.add(0.0, (double)this.lЖ(var10), 0.0);
                     ЗЩ.put(var9.З, (float)(var5 - var9.З7) / 1.0E9F);
                     int var13 = var9.НЭ ? this.method_424__int(var9, var5) : 16777215;
                     if (this.edgeGlowSetting.getValue()) {
                        float var14 = 0.14F / this.edgeSharpnessSetting.getValue();
                        float var15 = 0.82F + 0.18F * Mth.sin((double)(this.method_424__float(var9, var5) * 3.2F + (float)var9.ао));
                        this.Ф(
                           var9,
                           var4,
                           var2,
                           var3,
                           var1,
                           var12.subtract(0.0, (double)var14 * 0.9, 0.0),
                           var7,
                           var9.аГ * (1.0F + var14),
                           ColorUtils.withOpacity(this.method_424__int(var9, var5), var11 * 0.5F * var15)
                        );
                     }

                     this.Ф(var9, var4, var2, var3, var1, var12, var7, var9.аГ, ColorUtils.withOpacity(var13, var11));
                  }
               }
            }
         }
      }
   }

   private int ь(
      BufferBuilder var1, PoseStack var2, GhostHitModule.GhostState var3, Vec3 var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      int var11 = Math.round(this.sparkCountSetting.getValue());
      Random var12 = new Random((long)var3.ао * 9176L + 1L);
      int var13 = 0;

      for (int var14 = 0; var14 < var11; var14++) {
         float var15 = var12.nextFloat();
         float var16 = (var9 * (0.4F + var12.nextFloat() * 0.5F) + var15) % 1.0F;
         double var17 = (double)var12.nextFloat() * Math.PI * 2.0;
         double var19 = 0.25 + (double)var12.nextFloat() * 0.45;
         double var21 = Math.sin((double)var9 * 2.5 + (double)var14) * 0.12;
         float var23 = (1.0F - var16) * var8;
         if (!(var23 <= 0.02F)) {
            double var24 = var3.Я.x + Math.cos(var17) * var19 + var21 - var4.x;
            double var26 = var3.Я.y + 0.1 + (double)var16 * ((double)var7 + 2.1) - var4.y;
            double var28 = var3.Я.z + Math.sin(var17) * var19 - var4.z;
            float var30 = (float)(0.1 + 0.1 * (double)(1.0F - var16));
            var13 += this.Ф(var1, var2, var24, var26, var28, var30, var30, 0.0F, var5, var6, ColorUtils.withOpacity(var10, Mth.clamp(var23 * 1.1F, 0.0F, 1.0F)));
         }
      }

      return var13;
   }

   public static boolean З(AvatarRenderState var0) {
      return ЗЩ.containsKey(var0);
   }

   public static float method_424__float(AvatarRenderState var0) {
      Float var1 = ЗЩ.get(var0);
      return var1 == null ? -1.0F : var1;
   }

   private void Ф(
      GhostHitModule.GhostState var1,
      EntityRenderDispatcher var2,
      LevelRenderState var3,
      SubmitNodeCollector var4,
      PoseStack var5,
      Vec3 var6,
      Vec3 var7,
      float var8,
      int var9
   ) {
      if (var9 >>> 24 != 0) {
         var1.З.scale = var8;
         П衣 = var9;
         аб = true;

         try {
            var2.submit(var1.З, var3.cameraRenderState, var6.x - var7.x, var6.y - var7.y, var6.z - var7.z, var5, var4);
         } finally {
            аб = false;
         }
      }
   }

   private void method_424__void(AvatarRenderState var1) {
      var1.isInvisible = true;
      var1.isInvisibleToPlayer = false;
      var1.displayFireAnimation = false;
      var1.outlineColor = 0;
      var1.nameTag = null;
      var1.nameTagAttachment = null;
      var1.scoreText = null;
      var1.leashStates = null;
      var1.shadowPieces.clear();
      var1.arrowCount = 0;
      var1.stingerCount = 0;
      var1.showHat = false;
      var1.showJacket = false;
      var1.showLeftPants = false;
      var1.showRightPants = false;
      var1.showLeftSleeve = false;
      var1.showRightSleeve = false;
      var1.showCape = false;
      var1.showExtraEars = false;
      var1.parrotOnLeftShoulder = null;
      var1.parrotOnRightShoulder = null;
      var1.headEquipment = ItemStack.EMPTY;
      var1.chestEquipment = ItemStack.EMPTY;
      var1.legsEquipment = ItemStack.EMPTY;
      var1.feetEquipment = ItemStack.EMPTY;
      var1.leftHandItemStack = ItemStack.EMPTY;
      var1.rightHandItemStack = ItemStack.EMPTY;
      var1.headItem.clear();
      var1.leftHandItemState.clear();
      var1.rightHandItemState.clear();
      var1.heldOnHead.clear();
      var1.lightCoords = 15728880;
      var1.isPassenger = false;
      var1.isAutoSpinAttack = false;
      var1.attackTime = 0.0F;
   }

   private void method_32(PacketReceiveEvent var1) {
      if (this.isEnabled()
         && this.totemSetting.getValue()
         && MC.level != null
         && var1.getPacket() instanceof ClientboundEntityEventPacket var2
         && var2.getEventId() == 35
         && var2.getEntity(MC.level) instanceof AbstractClientPlayer var4
         && var4 != MC.player) {
         MC.execute(() -> {
            if (this.isEnabled() && this.totemSetting.getValue() && MC.level != null && var4.level() == MC.level && var4.isAlive()) {
               this.lй(var4.getId());
               this.Ф(var4, true);
            }
         });
      }
   }

   public static RenderType Ф(Identifier var0) {
      return ЗН.computeIfAbsent(
         var0,
         var0x -> RenderTypeAccessor.create(ЕУ2, RenderSetup.builder(Е9).withTexture(ЕУ6, var0x).useLightmap().useOverlay().sortOnUpload().createRenderSetup())
      );
   }

   private static final class GhostState {
      private final AvatarRenderState З;
      private final Vec3 Я;
      private final long З7;
      private final float аГ;
      private final ClientLevel Р;
      private final int ао;
      private final int аЪ;
      private final boolean НЭ;
      private final long Зl;

      private GhostState(AvatarRenderState var1, Vec3 var2, long var3, float var5, ClientLevel var6, int var7, int var8, boolean var9, long var10) {
         this.З = var1;
         this.Я = var2;
         this.З7 = var3;
         this.аГ = var5;
         this.Р = var6;
         this.ао = var7;
         this.аЪ = var8;
         this.НЭ = var9;
         this.Зl = var10;
      }
   }
}
