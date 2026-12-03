package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import sg.mx.RenderPipelinesAccessor;
import sg.mx.RenderTypeAccessor;

public class InvokerModule extends Module {
   private static final String MODULE_NAME = new String("Invoker");
   private static final String MODULE_DESCRIPTION = new String("Три сферы вокруг игрока");
   private static final int П西 = 3;
   private static final int ПК = 0;
   private static final int П弟 = 0;
   private static final int ПО = 0;
   private static final float Пй = 0.0F;
   private static final float ПЯ = 0.0F;
   private static final float ПЦ = 0.0F;
   private static final String хзЮ = new String("Себя");
   private static final String хзъ = new String("Других");
   private static final String хзЛ = new String("От первого лица");
   private static final String хзO = new String("Каст");
   private static final float П4 = 0.0F;
   private static final String хзТ = new String("След");
   private static final String хзЧ = new String("None");
   private static final String хзв = new String("Trail");
   private static final String хзж = new String("Fire");
   private static final RenderPipeline field_415_421__RenderPipeline_1e5847u;
   public static final RenderType Щ;
   private static final RenderPipeline field_415_434__RenderPipeline_1e5847u;
   public static final RenderType field_430__RenderType_h4mr4j;
   private final BooleanSetting selfSetting = new BooleanSetting(хзЮ, true);
   private final BooleanSetting othersSetting = new BooleanSetting(хзъ, false);
   private final BooleanSetting inFirstPersonSetting = new BooleanSetting(хзЛ, false);
   private final BooleanSetting castSetting = new BooleanSetting(хзO, false);
   private final ModeSetting trailSetting = new ModeSetting(хзТ, new SettingOption(хзЧ), new SettingOption(хзв), new SettingOption(хзж));
   private final SliderSetting trailLengthSetting;
   private final SliderSetting trailStrengthSetting;
   private final Map<UUID, ArrayDeque<InvokerModule.PositionState>[]> Еш;
   private final Set<UUID> field_41c__Set_i9etj6;
   private final InvokerModule.TargetState[] З;
   private int ПВ;
   private final int[] щ;
   private final float[] е;
   private final float[] field_41c__floatArray1;
   private long Щх;
   private boolean аВ;
   private int ПЬ;
   private float Пя;
   private float П5;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private final EventListener<InputKeyEvent> inputKeyEventListener;
   private static final float хзр = 0.1F;
   private static final float хзГ = 0.1F;
   private static final float хзт = 0.1F;
   private static final double хзА = 0.56;
   private static final double хзг = 0.44;
   private static final double хзЖ = 0.65;
   private static final double хзЭ = 0.35;
   private static final String хзщ = new String("Длина следа");
   private static final String хзЪ = new String("Сила следа");
   private static final String хз2 = new String("None");
   private static final String хз6 = new String("Fire");
   private static final String хрН = new String("None");
   private static final String хрЩ = new String("None");
   private static final String хра = new String("dimasik");
   private static final String хрс = new String("images/particles/bloom.png");
   private static final String хрЛ = new String("dimasik/pipeline/invoker_sphere");
   private static final String хрO = new String("target_esp_crystal");
   private static final String хрТ = new String("target_esp_crystal");
   private static final float хз7 = 40.0F;
   private static final float хзl = 6.0F;
   private static final float хзо = 48.0F;
   private static final String хрЧ = new String("dimasik_invoker_sphere");
   private static final float хзй = 0.7F;
   private static final float хзЯ = 0.3F;
   private static final float хзЦ = 0.1F;
   private static final long хз4 = -1L;
   private static final long хзя = -1L;
   private static final float хз5 = 380.0F;
   private static final float хзэ = 1.70158F;
   private static final String хрв = new String("dimasik/pipeline/invoker_bloom");
   private static final String хрж = new String("dead_chams");
   private static final long хз8 = 1000000L;
   private static final float хзю = 1000.0F;
   private static final float хзм = 0.12F;
   private static final float хзь = 0.88F;
   private static final float хзи = 2.1F;
   private static final double хзе = 0.08F;
   private static final float хзМ = 3.0F;
   private static final float хзч = 1.2F;
   private static final float хзп = 0.1F;
   private static final float хзЫ = 2.8F;
   private static final double хз诶 = 0.085;
   private static final float хзБ = 0.45F;
   private static final float хз西 = 2.1F;
   private static final double хзК = 0.08F;
   private static final float хз弟 = 3.0F;
   private static final float хзО = 1.2F;
   private static final float хзВ = 0.1F;
   private static final float хзЬ = 2.8F;
   private static final double хзУ = 0.085;
   private static final float хзб = 0.01F;
   private static final float хзС = 0.02F;
   private static final float хзд = 0.8627451F;
   private static final float хзИ = 0.01F;
   private static final float хз9 = 0.02F;
   private static final float хзк = 0.6F;
   private static final float хз3 = 0.534902F;
   private static final float хз衣 = 0.09F;
   private static final float хзХ = 0.64F;
   private static final float хз1 = 0.09F;
   private static final float хзн = 0.55F;
   private static final float хз_ = 0.02F;
   private static final float хз0 = 0.5F;
   private static final float хзу = 0.01F;
   private static final float хзI = 0.5176471F;
   private static final float хзы = 0.74509805F;
   private static final float хзш = 0.25490198F;
   private static final float хзц = 0.48000002F;
   private static final float хрЕ = 0.55F;
   private static final float хрЗ = 0.7F;
   private static final String хрщ = new String("dead_chams");
   private static final String хр7 = new String("Sampler0");
   private static final String хрl = new String("dimasik_invoker_bloom");
   private static final String хро = new String("Sampler0");
   private static final float хрх = (float) (Math.PI * 2.0 / 3.0);
   private static final float хр必 = (float) (Math.PI * 4.0 / 3.0);
   private static final float хрП = 0.2509804F;
   private static final float хрф = 0.54901963F;
   private static final float хрл = 0.32156864F;
   private static final float хрД = 0.8235294F;
   private static final float хрШ = 0.3529412F;
   private static final float хрР = 0.14117648F;
   private static final double хрз = 10.0;
   private static final double хрр = Math.PI;
   private static final double хрГ = Math.PI / 2;
   private static final double хрт = 10.0;
   private static final double хрА = Math.PI;
   private static final double хрг = Math.PI / 2;
   private static final double хрЖ = 16.0;
   private static final double хрЭ = Math.PI;
   private static final double хрЙ = 2.0;
   private static final double хрФ = 16.0;
   private static final double хрЮ = Math.PI;
   private static final double хръ = 2.0;
   private static final Identifier field_41c__Identifier_1cexznr = Identifier.fromNamespaceAndPath(хра, хрс);
   private static final BlendFunction field_430__BlendFunction_iqyvbb = new BlendFunction(BlendFactor.SRC_ALPHA, BlendFactor.ONE);
   private static final float[] э = new float[]{0.0F, (float) (Math.PI * 2.0 / 3.0), (float) (Math.PI * 4.0 / 3.0)};
   private static final float[] field_32 = new float[]{1.0F, 0.2509804F, 0.54901963F};
   private static final float[] field_36 = new float[]{0.32156864F, 0.8235294F, 0.3529412F};
   private static final float[] field_38 = new float[]{0.14117648F, 1.0F, 1.0F};
   private static final float[] ю = new float[640];
   private static final float[] м = new float[640];
   private static final float[] ь = new float[640];
   private static final float[] и = new float[640];

   private void method_35(
      VertexConsumer var1,
      PoseStack var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      float var13 = var8 * 0.5F;
      var2.pushPose();
      var2.translate(var3, var4, var5);
      var2.mulPose(Axis.YP.rotationDegrees(-var6));
      var2.mulPose(Axis.XP.rotationDegrees(var7));
      Matrix4f var14 = var2.last().pose();
      var1.addVertex(var14, -var13, var13, 0.0F).setUv(0.0F, 1.0F).setColor(var9, var10, var11, var12);
      var1.addVertex(var14, var13, var13, 0.0F).setUv(1.0F, 1.0F).setColor(var9, var10, var11, var12);
      var1.addVertex(var14, var13, -var13, 0.0F).setUv(1.0F, 0.0F).setColor(var9, var10, var11, var12);
      var1.addVertex(var14, -var13, -var13, 0.0F).setUv(0.0F, 0.0F).setColor(var9, var10, var11, var12);
      var2.popPose();
   }

   private static ArrayDeque<InvokerModule.PositionState>[] method_35__ArrayDeque_tt8jl3Array1() {
      ArrayDeque[] var0 = new ArrayDeque[3];

      for (int var1 = 0; var1 < 3; var1++) {
         var0[var1] = new ArrayDeque();
      }

      return var0;
   }

   private static float Шз(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      float var1 = 1.70158F;
      float var2 = var1 + 1.0F;
      float var3 = var0 - 1.0F;
      return 1.0F + var2 * var3 * var3 * var3 + var1 * var3 * var3;
   }

   public InvokerModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.trailLengthSetting = new SliderSetting(хзщ, 40.0F, 6.0F, 48.0F).withStep(1.0F).visibleWhen(() -> !this.trailSetting.is(хрЩ));
      this.trailStrengthSetting = new SliderSetting(хзЪ, 0.7F, 0.3F, 2.0F).withStep(0.1F).visibleWhen(() -> !this.trailSetting.is(хрН));
      this.Еш = new HashMap<>();
      this.field_41c__Set_i9etj6 = new HashSet<>();
      this.З = new InvokerModule.TargetState[96];
      this.щ = new int[]{0, 1, 2};
      this.е = new float[]{э[0], э[1], э[2]};
      this.field_41c__floatArray1 = new float[]{1.0F, 1.0F, 1.0F};
      this.Щх = -1L;
      this.ПЬ = -1;
      this.worldRenderEventListener = this::П;
      this.inputKeyEventListener = this::弟;
      this.addSettings(
         new Setting[]{
            this.selfSetting,
            this.othersSetting,
            this.inFirstPersonSetting,
            this.castSetting,
            this.trailSetting,
            this.trailLengthSetting,
            this.trailStrengthSetting
         }
      );

      for (int var1 = 0; var1 < this.З.length; var1++) {
         this.З[var1] = new InvokerModule.TargetState();
      }
   }

   private float ЬВ() {
      return this.Щх < 0L ? 1.0F : Mth.clamp((float)(System.currentTimeMillis() - this.Щх) / 380.0F, 0.0F, 1.0F);
   }

   private static int method_35(int var0, double var1, double var3) {
      float var5 = (float)(Math.cos(var3) * Math.cos(var1));
      float var6 = (float)Math.sin(var1);
      float var7 = (float)(Math.sin(var3) * Math.cos(var1));
      ю[var0] = var5 * 0.1F;
      м[var0] = var6 * 0.1F;
      ь[var0] = var7 * 0.1F;
      и[var0] = (float)Mth.clamp(0.56 + 0.44 * Math.max(0.0, (double)var6 * 0.65 + (double)var7 * 0.35), 0.0, 1.0);
      return var0 + 1;
   }

   private static float method_30(float var0, float var1, float var2) {
      float var3 = var0 * var0 + var1 * var1 + var2 * var2;
      if (var3 < 0.09F) {
         return 0.0F;
      } else {
         return var3 >= 0.64F ? 1.0F : (var3 - 0.09F) / 0.55F;
      }
   }

   @Override
   public void onDisable() {
      this.Еш.clear();
      this.щ[0] = 0;
      this.щ[1] = 1;
      this.щ[2] = 2;
      this.дл();
      super.onDisable();
   }

   private void method_35(VertexConsumer var1, Matrix4f var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (!(var6 < 0.02F)) {
         for (int var11 = 0; var11 < 640; var11++) {
            float var12 = и[var11];
            var1.addVertex(var2, var3 + ю[var11] * var6, var4 + м[var11] * var6, var5 + ь[var11] * var6)
               .setUv(0.0F, 0.0F)
               .setColor(var7 * var12, var8 * var12, var9 * var12, var10);
         }
      }
   }

   private static float Ш4(float var0) {
      var0 = Mth.clamp(var0, 0.0F, 1.0F);
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private void дл() {
      for (int var1 = 0; var1 < 3; var1++) {
         this.е[var1] = э[var1];
         this.field_41c__floatArray1[var1] = 1.0F;
      }

      this.Щх = -1L;
      this.аВ = false;
      this.ПЬ = -1;
   }

   private void method_35(VertexConsumer var1, PoseStack var2, double var3, double var5, double var7, float var9, float var10, float var11, boolean var12) {
      for (int var13 = 0; var13 < this.ПВ; var13++) {
         InvokerModule.TargetState var14 = this.З[var13];
         ArrayDeque[] var15 = this.Еш.get(var14.Э);
         if (var15 != null && var14.ШХ >= 0) {
            ArrayDeque<InvokerModule.PositionState> var16 = var15[var14.ШХ];
            if (!var16.isEmpty()) {
               int var17 = var16.size();
               int var18 = 0;
               float var19 = field_32[var14.Ш1];
               float var20 = field_36[var14.Ш1];
               float var21 = field_38[var14.Ш1];

               for (InvokerModule.PositionState var23 : var16) {
                  float var24 = (float)(var23.сЗ - var3);
                  float var25 = (float)(var23.сН - var5);
                  float var26 = (float)(var23.сЩ - var7);
                  float var27 = method_30(var24, var25, var26);
                  if (var27 <= 0.01F) {
                     var18++;
                  } else {
                     float var28 = var17 <= 1 ? 0.0F : (float)var18 / (float)(var17 - 1);
                     float var29 = (1.0F - var28) * (1.0F - var28);
                     float var30 = Mth.clamp(0.5176471F * var29 * var11 * var27, 0.0F, 1.0F);
                     float var31 = var19;
                     float var32 = var20;
                     float var33 = var21;
                     if (var12) {
                        var31 = Math.min(1.0F, Mth.lerp(var29, var19, 1.0F));
                        var32 = Math.min(1.0F, Mth.lerp(var29, var20, 0.74509805F));
                        var33 = Math.min(1.0F, Mth.lerp(var29, var21, 0.25490198F));
                     }

                     this.method_35(var1, var2, var24, var25, var26, var9, var10, 0.48000002F * (0.55F + 0.7F * var29), var31, var32, var33, var30);
                     var18++;
                  }
               }
            }
         }
      }
   }

   private void method_35(UUID var1, int var2, double var3, double var5, double var7, int var9) {
      ArrayDeque[] var10 = this.Еш.computeIfAbsent(var1, var0 -> method_35__ArrayDeque_tt8jl3Array1());
      ArrayDeque var11 = var10[var2];
      InvokerModule.PositionState var12 = var11.size() >= var9 ? (InvokerModule.PositionState)var11.removeLast() : null;
      if (var12 == null) {
         var12 = new InvokerModule.PositionState();
      }

      var12.сЗ = var3;
      var12.сН = var5;
      var12.сЩ = var7;
      var11.addFirst(var12);

      while (var11.size() > var9) {
         var11.removeLast();
      }
   }

   private void 弟(InputKeyEvent var1) {
      if (this.castSetting.getValue() && MC.player != null && MC.gui.screen() == null && var1.getAction() == 1) {
         byte var2 = switch (var1.getKeyCode()) {
            case 65 -> 1;
            case 68 -> 2;
            case 87 -> 0;
            default -> -1;
         };
         if (var2 >= 0) {
            this.ШТ(var2);
         }
      }
   }

   private void П(WorldRenderEvent var1) {
      if (MC.player != null && MC.level != null) {
         float var2 = var1.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         Vec3 var3 = var1.getCameraPosition();
         Camera var4 = MC.gameRenderer.mainCamera();
         PoseStack var5 = var1.getPoseStack();
         Matrix4f var6 = var5.last().pose();
         boolean var7 = MC.options.getCameraType().isFirstPerson();
         boolean var8 = !this.trailSetting.is(хз2);
         boolean var9 = this.trailSetting.is(хз6);
         int var10 = this.trailLengthSetting.getValue().intValue();
         float var11 = this.trailStrengthSetting.getValue();
         float var12 = (float)(System.currentTimeMillis() % 1000000L) / 1000.0F;
         double var13 = var3.x;
         double var15 = var3.y;
         double var17 = var3.z;
         float var19 = var4.yRot();
         float var20 = var4.xRot();
         this.field_41c__Set_i9etj6.clear();
         this.ПВ = 0;

         for (Player var22 : MC.level.players()) {
            if (var22 != null && !var22.isSpectator()) {
               boolean var23 = var22 == MC.player;
               if (var23 ? this.selfSetting.getValue() && (!var7 || this.inFirstPersonSetting.getValue()) : this.othersSetting.getValue()) {
                  UUID var24 = var22.getUUID();
                  this.field_41c__Set_i9etj6.add(var24);
                  double var25 = Mth.lerp((double)var2, var22.xo, var22.getX());
                  double var27 = Mth.lerp((double)var2, var22.yo, var22.getY());
                  double var29 = Mth.lerp((double)var2, var22.zo, var22.getZ());
                  float var31 = Mth.lerp(var2, var22.yBodyRotO, var22.yBodyRot);
                  double var32 = Math.toRadians((double)var31);
                  double var34 = var27 + (double)var22.getBbHeight();
                  float var36 = this.castSetting.getValue() && var23 ? Ш4(this.ЬВ()) : 1.0F;
                  float var37 = this.castSetting.getValue() && var23 ? Шз(this.ЬВ()) : 1.0F;

                  for (int var38 = 0; var38 < 3 && this.ПВ < this.З.length; var38++) {
                     float var39 = э[var38];
                     float var40 = 1.0F;
                     float var41 = 1.0F;
                     if (this.castSetting.getValue() && var23) {
                        var39 = Mth.lerp(var36, this.е[var38], э[var38]);
                        var40 = Mth.lerp(var36, this.field_41c__floatArray1[var38], 1.0F);
                        if (this.аВ && var38 == 2) {
                           var41 = 0.12F + 0.88F * var37;
                        }
                     }

                     float var42 = 1.0F * var40 * (1.0F + (float)(Math.sin((double)(var12 * 2.1F + var39)) * 0.08F));
                     float var43 = var12 * 2.0F + var39 + (float)var32;
                     float var44 = (float)Math.sin((double)(var43 * 3.0F + var12 * 1.2F));
                     double var45 = var25 + Math.cos((double)var43) * (double)var42;
                     double var47 = var34 + (double)(var44 * 0.1F * var40) + Math.sin((double)(var12 * 2.8F + var39)) * 0.085 * (double)var40;
                     double var49 = var29 + Math.sin((double)var43) * (double)var42;
                     if (var8 && var40 > 0.45F) {
                        this.method_35(var24, var38, var45, var47, var49, var10);
                     }

                     InvokerModule.TargetState var51 = this.З[this.ПВ++];
                     var51.Э = var24;
                     var51.ШХ = var38;
                     var51.Ш1 = this.castSetting.getValue() && var23 ? this.щ[var38] : var38;
                     var51.ШЙ = var41;
                     var51.ай = var45;
                     var51.аЯ = var47;
                     var51.аЦ = var49;
                  }

                  if (this.castSetting.getValue() && var23 && this.ПЬ >= 0 && var36 < 1.0F && this.ПВ < this.З.length) {
                     float var64 = Mth.lerp(var36, this.П5, 0.0F);
                     float var65 = this.Пя;
                     float var66 = 1.0F * var64 * (1.0F + (float)(Math.sin((double)(var12 * 2.1F + var65)) * 0.08F));
                     float var67 = var12 * 2.0F + var65 + (float)var32;
                     float var68 = (float)Math.sin((double)(var67 * 3.0F + var12 * 1.2F));
                     InvokerModule.TargetState var69 = this.З[this.ПВ++];
                     var69.Э = var24;
                     var69.ШХ = -1;
                     var69.Ш1 = this.ПЬ;
                     var69.ШЙ = 1.0F - var36;
                     var69.ай = var25 + Math.cos((double)var67) * (double)var66;
                     var69.аЯ = var34 + (double)(var68 * 0.1F * var64) + Math.sin((double)(var12 * 2.8F + var65)) * 0.085 * (double)var64;
                     var69.аЦ = var29 + Math.sin((double)var67) * (double)var66;
                  }
               }
            }
         }

         this.Еш.keySet().removeIf(var1x -> !this.field_41c__Set_i9etj6.contains(var1x));
         if (this.ЬВ() >= 1.0F) {
            this.аВ = false;
            this.ПЬ = -1;
         }

         if (this.ПВ != 0) {
            VertexConsumer var52 = var1.getBuffers().getBuffer(Щ);

            for (int var53 = 0; var53 < this.ПВ; var53++) {
               InvokerModule.TargetState var55 = this.З[var53];
               float var57 = (float)(var55.ай - var13);
               float var59 = (float)(var55.аЯ - var15);
               float var26 = (float)(var55.аЦ - var17);
               float var62 = method_30(var57, var59, var26);
               if (!(var62 <= 0.01F) && !(var55.ШЙ < 0.02F)) {
                  this.method_35(var52, var6, var57, var59, var26, var55.ШЙ, field_32[var55.Ш1], field_36[var55.Ш1], field_38[var55.Ш1], 0.8627451F * var62);
               }
            }

            VertexConsumer var54 = var1.getBuffers().getBuffer(field_430__RenderType_h4mr4j);

            for (int var56 = 0; var56 < this.ПВ; var56++) {
               InvokerModule.TargetState var58 = this.З[var56];
               float var60 = (float)(var58.ай - var13);
               float var61 = (float)(var58.аЯ - var15);
               float var63 = (float)(var58.аЦ - var17);
               float var28 = method_30(var60, var61, var63);
               if (!(var28 <= 0.01F) && !(var58.ШЙ < 0.02F)) {
                  this.method_35(
                     var54,
                     var5,
                     var60,
                     var61,
                     var63,
                     var19,
                     var20,
                     0.6F * var58.ШЙ,
                     field_32[var58.Ш1],
                     field_36[var58.Ш1],
                     field_38[var58.Ш1],
                     0.534902F * var28
                  );
               }
            }

            if (var8) {
               this.method_35(var54, var5, var13, var15, var17, var19, var20, var11, var9);
            }
         }
      }
   }

   private void ШТ(int var1) {
      float var2 = Ш4(this.ЬВ());
      float[] var3 = new float[3];
      float[] var4 = new float[3];

      for (int var5 = 0; var5 < 3; var5++) {
         var3[var5] = Mth.lerp(var2, this.е[var5], э[var5]);
         var4[var5] = Mth.lerp(var2, this.field_41c__floatArray1[var5], 1.0F);
      }

      this.ПЬ = this.щ[0];
      this.Пя = var3[0];
      this.П5 = var4[0];
      this.е[0] = var3[1];
      this.е[1] = var3[2];
      this.е[2] = э[2];
      this.field_41c__floatArray1[0] = var4[1];
      this.field_41c__floatArray1[1] = var4[2];
      this.field_41c__floatArray1[2] = 0.0F;
      this.щ[0] = this.щ[1];
      this.щ[1] = this.щ[2];
      this.щ[2] = var1;
      this.аВ = true;
      this.Щх = System.currentTimeMillis();
   }

   static {
      int var0 = 0;

      for (int var1 = 0; var1 < 10; var1++) {
         double var2 = (double)var1 / 10.0 * Math.PI - (Math.PI / 2);
         double var4 = (double)(var1 + 1) / 10.0 * Math.PI - (Math.PI / 2);

         for (int var6 = 0; var6 < 16; var6++) {
            double var7 = (double)var6 / 16.0 * Math.PI * 2.0;
            double var9 = (double)(var6 + 1) / 16.0 * Math.PI * 2.0;
            var0 = method_35(var0, var2, var7);
            var0 = method_35(var0, var4, var7);
            var0 = method_35(var0, var4, var9);
            var0 = method_35(var0, var2, var9);
         }
      }

      field_415_421__RenderPipeline_1e5847u = RenderPipelinesAccessor.register(
         RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
            .withLocation(хрЛ)
            .withVertexShader(ResourceIdentifiers.core(хрO))
            .withFragmentShader(ResourceIdentifiers.core(хрТ))
            .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
            .withDepthWrite(true)
            .withCull(true)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
            .build()
      );
      Щ = RenderTypeAccessor.create(хрЧ, RenderSetup.builder(field_415_421__RenderPipeline_1e5847u).createRenderSetup());
      field_415_434__RenderPipeline_1e5847u = RenderPipelinesAccessor.register(
         RenderPipelineBuilder.create(RenderPipelineBuilder.PROJECTION_SNIPPET)
            .withLocation(хрв)
            .withVertexShader(ResourceIdentifiers.core(хрж))
            .withFragmentShader(ResourceIdentifiers.core(хрщ))
            .withDepthTest(CompareOp.GREATER_THAN_OR_EQUAL)
            .withDepthWrite(false)
            .withCull(false)
            .withBlend(field_430__BlendFunction_iqyvbb)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, PrimitiveTopology.QUADS)
            .withSampler(хр7)
            .build()
      );
      field_430__RenderType_h4mr4j = RenderTypeAccessor.create(
         хрl, RenderSetup.builder(field_415_434__RenderPipeline_1e5847u).withTexture(хро, field_41c__Identifier_1cexznr).createRenderSetup()
      );
   }

   private static final class PositionState {
      double сЗ;
      double сН;
      double сЩ;
   }

   private static final class TargetState {
      UUID Э;
      int ШХ;
      int Ш1;
      float ШЙ;
      double ай;
      double аЯ;
      double аЦ;
   }
}
