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
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.client.Camera;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class PlayerAlertModule extends Module {
   private final SliderSetting crosshairDistanceSetting;
   private final SliderSetting arcWidthSetting;
   private final SliderSetting thicknessSetting;
   private final SliderSetting durationMillisSetting;
   private final SliderSetting eventRadiusSetting;
   private final SliderSetting displayDistanceSetting;
   private final BooleanSetting whenSelfHitSetting;
   private final BooleanSetting whenEnemyHitSetting;
   private final BooleanSetting greenHealingSetting;
   private final BooleanSetting ignoreFriendsSetting;
   private final BooleanSetting scaleByDamageSetting;
   private final BooleanSetting brightnessByProximitySetting;
   private final BooleanSetting glowSetting;
   private final ModeSetting colorSetting;
   private static final long ЩГ = 130L;
   private static final long Щт = 0L;
   private static final int Пн = 0;
   private static final int П_ = 0;
   private static final int П0 = 0;
   private final List<PlayerAlertModule.AlertState> ЕК;
   private final Map<UUID, Float> За;
   private float Пь;
   private float Пи;
   private float Пе;
   private long ЩА;
   private final RenderPipeline Е3;
   private final EventListener<HurtAnimationEvent> hurtAnimationEventListener;
   private final EventListener<HudRenderEvent> hudRenderEventListener;
   private static final String MODULE_NAME = new String("PlayerAlert");
   private static final String MODULE_DESCRIPTION = new String("Дуга-индикатор урона/хила вокруг прицела");
   private static final String ЩOи = new String("Дистанция от прицела");
   private static final float ЩOе = 38.0F;
   private static final float ЩOМ = 10.0F;
   private static final float ЩOч = 150.0F;
   private static final String ЩOп = new String("Ширина дуги");
   private static final float ЩOЫ = 60.0F;
   private static final float ЩO诶 = 15.0F;
   private static final float ЩOБ = 160.0F;
   private static final String ЩO西 = new String("Толщина");
   private static final float ЩOК = 5.0F;
   private static final float ЩO弟 = 25.0F;
   private static final float ЩOО = 0.5F;
   private static final String ЩOВ = new String("Длительность (мс)");
   private static final float ЩOЬ = 1500.0F;
   private static final float ЩOУ = 250.0F;
   private static final float ЩOб = 5000.0F;
   private static final float ЩOС = 50.0F;
   private static final String ЩOд = new String("Радиус событий");
   private static final float ЩOИ = 30.0F;
   private static final float ЩO9 = 4.0F;
   private static final float ЩOк = 64.0F;
   private static final String ЩO3 = new String("Показывать от дистанции");
   private static final float ЩO衣 = 80.0F;
   private static final String ЩOХ = new String("Когда бьют тебя");
   private static final String ЩO1 = new String("Когда бьют врага");
   private static final String ЩOн = new String("Хил (зелёным)");
   private static final String ЩO_ = new String("Игнорировать друзей");
   private static final String ЩO0 = new String("Размер от урона");
   private static final String ЩOу = new String("Яркость от близости");
   private static final String ЩOI = new String("Свечение");
   private static final String ЩOы = new String("Цвет");
   private static final String ЩOш = new String("Урон/Хил");
   private static final String ЩOц = new String("Тема клиента");
   private static final String ЩТЕ = new String("dimasik/sixth_sense");
   private static final String ЩТЗ = new String("sixth_sense");
   private static final String ЩТН = new String("sixth_sense");
   private static final float ЩТЩ = 0.5F;
   private static final float ЩТа = -0.05F;
   private static final float ЩТс = 0.05F;
   private static final float ЩТх = -0.05F;
   private static final float ЩТ必 = 0.05F;
   private static final float ЩТП = 0.5F;
   private static final double ЩТф = -1.0;
   private static final long ЩТл = 130L;
   private static final long ЩТД = 250L;
   private static final float ЩТШ = 180.0F;
   private static final float ЩТР = 180.0F;
   private static final float ЩТз = 270.0F;
   private static final float ЩТр = 60.0F;
   private static final float ЩТГ = 0.004F;
   private static final float ЩТт = 0.92F;
   private static final float ЩТА = 0.35F;
   private static final float ЩТг = 0.65F;
   private static final float ЩТЖ = 0.004F;
   private static final float ЩТЭ = 0.75F;
   private static final float ЩТЙ = 0.6F;
   private static final float ЩТФ = 0.85F;
   private static final float ЩТЮ = 0.3F;
   private static final float ЩТъ = 0.9F;
   private static final float ЩТЛ = 1.9F;
   private static final float ЩТO = 1.12F;
   private static final float ЩТТ = 0.3F;
   private static final float ЩТЧ = 0.3F;
   private static final float ЩТв = 0.7F;
   private static final float ЩТж = 0.7F;
   private static final float ЩТщ = 0.7F;
   private static final float ЩТ7 = 14.0F;
   private static final float ЩТl = 0.45F;
   private static final double ЩТо = 48.0;
   private static final float ЩТЪ = 0.85F;
   private static final float ЩТй = 0.25F;
   private static final float ЩТЯ = 0.75F;
   private static final String ЩТЦ = new String("Тема клиента");
   private static final float ЩТ4 = 0.9F;
   private static final float ЩТя = 255.0F;
   private static final float ЩТ5 = 255.0F;
   private static final float ЩТэ = 255.0F;
   private static final float ЩТ2 = 3.0F;
   private static final float ЩТ6 = -1.0F;
   private static final String ЩТ8 = new String("sixthSense");
   private static final String ЩТю = new String("sixthSenseVertices");

   private static float ю(float var0, float var1) {
      return 1.0F - var0 * 2.0F / var1;
   }

   private static float method_4f__float(float var0, float var1) {
      return -1.0F + var0 * 2.0F / var1;
   }

   private int Ь(BufferBuilder var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, float var11) {
      if (var11 <= 0.0F) {
         return 0;
      } else {
         int var12 = Math.max(20, (int)(var9 * 0.9F));
         float var13 = (float)ColorUtils.red(var10) / 255.0F;
         float var14 = (float)ColorUtils.green(var10) / 255.0F;
         float var15 = (float)ColorUtils.blue(var10) / 255.0F;
         float var16 = var8 - var9 / 2.0F;
         byte var17 = 0;

         for (int var18 = 0; var18 < var12; var18++) {
            float var19 = (float)var18 / (float)var12;
            float var20 = (float)(var18 + 1) / (float)var12;
            float var21 = (float)Math.toRadians((double)(var16 + var19 * var9));
            float var22 = (float)Math.toRadians((double)(var16 + var20 * var9));
            float var23 = Mth.cos((double)var21);
            float var24 = Mth.sin((double)var21);
            float var25 = Mth.cos((double)var22);
            float var26 = Mth.sin((double)var22);
            float var27 = ЭР(var19);
            float var28 = ЭР(var20);
            float var29 = var11 * var27;
            float var30 = var11 * var28;
            float var31 = method_4f__float(var2 + var23 * var7, var4);
            float var32 = ю(var3 + var24 * var7, var5);
            float var33 = method_4f__float(var2 + var23 * var6, var4);
            float var34 = ю(var3 + var24 * var6, var5);
            float var35 = method_4f__float(var2 + var25 * var7, var4);
            float var36 = ю(var3 + var26 * var7, var5);
            float var37 = method_4f__float(var2 + var25 * var6, var4);
            float var38 = ю(var3 + var26 * var6, var5);
            var1.addVertex(var31, var32, 0.0F).setColor(var13, var14, var15, var29);
            var1.addVertex(var33, var34, 0.0F).setColor(var13, var14, var15, var29);
            var1.addVertex(var35, var36, 0.0F).setColor(var13, var14, var15, var30);
            var1.addVertex(var33, var34, 0.0F).setColor(var13, var14, var15, var29);
            var1.addVertex(var37, var38, 0.0F).setColor(var13, var14, var15, var30);
            var1.addVertex(var35, var36, 0.0F).setColor(var13, var14, var15, var30);
            var17 = (byte)(var17 + 6);
         }

         return var17;
      }
   }

   public PlayerAlertModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.crosshairDistanceSetting = new SliderSetting(ЩOи, 38.0F, 10.0F, 150.0F).withStep(1.0F);
      this.arcWidthSetting = new SliderSetting(ЩOп, 60.0F, 15.0F, 160.0F).withStep(1.0F);
      this.thicknessSetting = new SliderSetting(ЩO西, 5.0F, 1.0F, 25.0F).withStep(0.5F);
      this.durationMillisSetting = new SliderSetting(ЩOВ, 1500.0F, 250.0F, 5000.0F).withStep(50.0F);
      this.eventRadiusSetting = new SliderSetting(ЩOд, 30.0F, 4.0F, 64.0F).withStep(1.0F);
      this.displayDistanceSetting = new SliderSetting(ЩO3, 0.0F, 0.0F, 80.0F).withStep(1.0F);
      this.whenSelfHitSetting = new BooleanSetting(ЩOХ, true);
      this.whenEnemyHitSetting = new BooleanSetting(ЩO1, true);
      this.greenHealingSetting = new BooleanSetting(ЩOн, true);
      this.ignoreFriendsSetting = new BooleanSetting(ЩO_, true);
      this.scaleByDamageSetting = new BooleanSetting(ЩO0, true);
      this.brightnessByProximitySetting = new BooleanSetting(ЩOу, true);
      this.glowSetting = new BooleanSetting(ЩOI, true);
      this.colorSetting = new ModeSetting(ЩOы, new SettingOption(ЩOш), new SettingOption(ЩOц));
      this.ЕК = new ArrayList<>();
      this.За = new HashMap<>();
      this.Пь = Float.NaN;
      this.Пи = 0.0F;
      this.Пе = 0.0F;
      this.ЩА = 0L;
      this.Е3 = RenderPipelineBuilder.create()
         .withLocation(ЩТЕ)
         .withVertexShader(ResourceIdentifiers.core(ЩТЗ))
         .withFragmentShader(ResourceIdentifiers.core(ЩТН))
         .withDepthTest(CompareOp.ALWAYS_PASS)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, PrimitiveTopology.TRIANGLES)
         .build();
      this.hurtAnimationEventListener = this::Ь;
      this.hudRenderEventListener = this::о;
      this.addSettings(
         new Setting[]{
            this.crosshairDistanceSetting,
            this.arcWidthSetting,
            this.thicknessSetting,
            this.durationMillisSetting,
            this.eventRadiusSetting,
            this.displayDistanceSetting,
            this.whenSelfHitSetting,
            this.whenEnemyHitSetting,
            this.greenHealingSetting,
            this.ignoreFriendsSetting,
            this.scaleByDamageSetting,
            this.brightnessByProximitySetting,
            this.glowSetting,
            this.colorSetting
         }
      );
   }

   @Override
   public void onDisable() {
      this.зУ();
   }

   private float Ь(float var1, double var2) {
      float var4 = Mth.clamp(var1 / 14.0F, 0.0F, 1.0F);
      float var5 = var2 < 0.0 ? 0.45F : Mth.clamp(1.0F - (float)(var2 / 48.0), 0.0F, 1.0F);
      float var6 = Math.max(var4, var5 * 0.85F);
      return Mth.clamp(0.25F + 0.75F * var6, 0.0F, 1.0F);
   }

   private static int method_34(int var0, int var1) {
      return ColorUtils.opaqueRgb(
         Math.min(255, ColorUtils.red(var0) + var1), Math.min(255, ColorUtils.green(var0) + var1), Math.min(255, ColorUtils.blue(var0) + var1)
      );
   }

   private LivingEntity method_39__LivingEntity_2zo57r() {
      Player var1 = null;
      double var2 = (double)this.eventRadiusSetting.getValue().floatValue();

      for (Player var5 : MC.level.players()) {
         if (var5 != MC.player
            && var5.isAlive()
            && (!this.ignoreFriendsSetting.getValue() || !DimasikClient.getInstance().getManagers().getFriends().containsName(var5.getName().getString()))) {
            double var6 = (double)MC.player.distanceTo(var5);
            if (var6 < var2) {
               var2 = var6;
               var1 = var5;
            }
         }
      }

      return var1;
   }

   private void о(HudRenderEvent var1) {
      if (MC.player != null && MC.level != null && !MC.gui.hud.isHidden()) {
         long var2 = System.currentTimeMillis();
         this.弟(var2);
         this.Т(var2);
         float var4 = this.durationMillisSetting.getValue();
         this.ЕК.removeIf(var3 -> (float)(var2 - var3.Ы) >= var4);
         if (!this.ЕК.isEmpty()) {
            Camera var5 = MC.gameRenderer.mainCamera();
            if (var5 != null) {
               float var6 = MC.getDeltaTracker().getGameTimeDeltaPartialTick(true);
               float var7 = (float)MC.getWindow().getGuiScaledWidth();
               float var8 = (float)MC.getWindow().getGuiScaledHeight();
               float var9 = var7 / 2.0F;
               float var10 = var8 / 2.0F;
               float var11 = var5.yRot();
               Vec3 var12 = var5.position();
               BufferBuilder var13 = ManagedVertexBuffer.shared().begin(PrimitiveTopology.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);
               int var14 = 0;

               for (PlayerAlertModule.AlertState var16 : this.ЕК) {
                  var14 += this.Ь(var13, var16, var9, var10, var7, var8, var11, var12, var6, var2, var4);
               }

               this.С(var13, var14);
            }
         }
      }
   }

   private float Ь(LivingEntity var1, float var2, Vec3 var3, float var4) {
      double var5 = Mth.lerp((double)var4, var1.xo, var1.getX()) - var3.x;
      double var7 = Mth.lerp((double)var4, var1.zo, var1.getZ()) - var3.z;
      double var9 = Math.toRadians((double)var2);
      double var11 = Math.sin(var9);
      double var13 = Math.cos(var9);
      double var15 = var5 * -var11 + var7 * var13;
      double var17 = var5 * -var13 + var7 * -var11;
      return (float)Math.toDegrees(Math.atan2(-var15, var17));
   }

   private void зУ() {
      this.ЕК.clear();
      this.За.clear();
      this.Пь = Float.NaN;
      this.ЩА = 0L;
   }

   private int Ь(boolean var1, float var2) {
      if (this.colorSetting.is(ЩТЦ)) {
         return ThemeEditor.Я(ThemeColorRole.MAIN);
      } else {
         return var1
            ? ColorUtils.lerpRgba(ColorUtils.opaqueRgb(18, 120, 40), ColorUtils.opaqueRgb(60, 235, 110), var2)
            : ColorUtils.lerpRgba(ColorUtils.opaqueRgb(160, 18, 14), ColorUtils.opaqueRgb(255, 60, 48), var2);
      }
   }

   private void С(BufferBuilder var1, int var2) {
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
               var4 = RenderSystem.getDevice().createBuffer(() -> ЩТю, 32, var3.vertexBuffer());
               RenderTarget var10 = MC.gameRenderer.mainRenderTarget();
               CommandEncoder var11 = RenderSystem.getDevice().createCommandEncoder();
               RenderPass var12 = var11.createRenderPass(() -> ЩТ8, var10.getColorTextureView(), Optional.empty());

               try {
                  RenderSystem.bindDefaultUniforms(var12);
                  var12.setPipeline(this.Е3);
                  var12.setVertexBuffer(0, var4.slice());
                  var12.setIndexBuffer(var8, var9);
                  var12.drawIndexed(var6, 1, 0, 0, 0);
               } catch (Throwable var20) {
                  if (var12 != null) {
                     try {
                        var12.close();
                     } catch (Throwable var19) {
                        var20.addSuppressed(var19);
                     }
                  }

                  throw var20;
               }

               if (var12 != null) {
                  var12.close();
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

   private int Ь(
      BufferBuilder var1,
      PlayerAlertModule.AlertState var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      Vec3 var8,
      float var9,
      long var10,
      float var12
   ) {
      float var13 = (float)(var10 - var2.Ы);
      float var14 = Mth.clamp(var13 / var12, 0.0F, 1.0F);
      float var15 = Mth.clamp(var13 / 60.0F, 0.0F, 1.0F);
      float var16 = (1.0F - var14) * (1.0F - var14);
      float var17 = var15 * var16;
      if (var17 <= 0.004F) {
         return 0;
      } else {
         double var19 = var2.Б;
         float var18;
         if (var2.З != null && var2.З.isAlive() && !var2.З.isRemoved()) {
            var18 = this.Ь(var2.З, var7, var8, var9);
            var19 = (double)MC.player.distanceTo(var2.З);
         } else if (var2.衣) {
            var18 = var2.Е诶;
         } else {
            var18 = var2.Е诶 + (var2.ЕБ - var7);
         }

         float var21 = this.Ь(var2.ЕЫ, var19);
         float var22 = 0.92F * var17 * (this.brightnessByProximitySetting.getValue() ? 0.35F + 0.65F * var21 : 1.0F);
         if (var22 <= 0.004F) {
            return 0;
         } else {
            float var23 = this.scaleByDamageSetting.getValue() ? 0.75F + 0.6F * var21 : 1.0F;
            float var24 = this.crosshairDistanceSetting.getValue();
            float var25 = this.thicknessSetting.getValue() * var23;
            float var26 = this.arcWidthSetting.getValue() * (0.85F + 0.3F * var23);
            int var27 = this.Ь(var2.field_33, var21);
            int var28 = 0;
            if (this.glowSetting.getValue()) {
               var28 += this.Ь(var1, var3, var4, var5, var6, var24 - var25 * 0.9F, var24 + var25 * 1.9F, var18, var26 * 1.12F, var27, var22 * 0.3F);
            }

            var28 += this.Ь(var1, var3, var4, var5, var6, var24, var24 + var25, var18, var26, var27, var22);
            return var28
               + this.Ь(var1, var3, var4, var5, var6, var24 + var25 * 0.3F, var24 + var25 * 0.7F, var18, var26 * 0.7F, method_34(var27, 60), var22 * 0.7F);
         }
      }
   }

   private void 弟(long var1) {
      float var3 = MC.player.getHealth() + MC.player.getAbsorptionAmount();
      if (!Float.isNaN(this.Пь) && MC.player.isAlive() && this.Пь > 0.5F) {
         float var4 = var3 - this.Пь;
         if (var4 < -0.05F && this.whenSelfHitSetting.getValue()) {
            this.Ь(false, -var4, this.method_39__LivingEntity_2zo57r(), 0, true);
         } else if (var4 > 0.05F && this.greenHealingSetting.getValue()) {
            this.Ь(true, var4, this.method_39__LivingEntity_2zo57r(), 1, false);
         }
      }

      this.Пь = var3;
   }

   private void Ь(HurtAnimationEvent var1) {
      if (MC.player != null && var1.getEntity() == MC.player) {
         this.Пи = var1.getDirection();
         this.Пе = MC.player.getYRot();
         this.ЩА = System.currentTimeMillis();
      }
   }

   private static float ЭР(float var0) {
      float var1 = 1.0F - Math.abs(var0 * 2.0F - 1.0F);
      return var1 * var1 * (3.0F - 2.0F * var1);
   }

   private void Т(long var1) {
      HashMap var3 = new HashMap();
      float var4 = this.eventRadiusSetting.getValue();

      for (Player var6 : MC.level.players()) {
         if (var6 != MC.player
            && !(MC.player.distanceTo(var6) > var4)
            && (!this.ignoreFriendsSetting.getValue() || !DimasikClient.getInstance().getManagers().getFriends().containsName(var6.getName().getString()))) {
            UUID var7 = var6.getUUID();
            float var8 = var6.getHealth() + var6.getAbsorptionAmount();
            var3.put(var7, var8);
            Float var9 = this.За.get(var7);
            if (var9 != null) {
               float var10 = var8 - var9;
               if (var10 < -0.05F && this.whenEnemyHitSetting.getValue()) {
                  this.Ь(false, -var10, var6, 1, false);
               } else if (var10 > 0.05F && var9 > 0.5F && this.greenHealingSetting.getValue()) {
                  this.Ь(true, var10, var6, 1, false);
               }
            }
         }
      }

      this.За.clear();
      this.За.putAll(var3);
   }

   private void Ь(boolean var1, float var2, LivingEntity var3, int var4, boolean var5) {
      long var6 = System.currentTimeMillis();
      double var8 = var3 != null ? (double)MC.player.distanceTo(var3) : -1.0;
      float var10 = this.displayDistanceSetting.getValue();
      if (!var5 || !(var10 > 0.0F) || !(var8 >= 0.0) || !(var8 < (double)var10)) {
         if (!this.ЕК.isEmpty()) {
            PlayerAlertModule.AlertState var11 = this.ЕК.get(this.ЕК.size() - 1);
            if (var6 - var11.Ы <= 130L && var11.field_33 == var1 && var11.З == var3) {
               var11.ЕЫ += var2;
               if (var3 != null) {
                  var11.Б = var8;
               }

               return;
            }
         }

         PlayerAlertModule.AlertState var12 = new PlayerAlertModule.AlertState(var6, var1, var2, var8);
         var12.З = var3;
         if (var3 == null) {
            if (var4 == 0 && var6 - this.ЩА <= 250L) {
               var12.Е诶 = this.Пи + 180.0F;
               var12.ЕБ = this.Пе;
            } else if (var4 == 0) {
               var12.Е诶 = MC.player.getHurtDir() + 180.0F;
               var12.ЕБ = MC.player.getYRot();
            } else {
               var12.Е诶 = 270.0F;
               var12.衣 = true;
            }
         }

         this.ЕК.add(var12);

         while (this.ЕК.size() > 24) {
            this.ЕК.remove(0);
         }
      }
   }

   @Override
   public void onEnable() {
      this.зУ();
   }

   private static final class AlertState {
      long Ы;
      boolean field_33;
      float ЕЫ;
      double Б;
      LivingEntity З;
      float Е诶;
      float ЕБ;
      boolean 衣;

      AlertState(long var1, boolean var3, float var4, double var5) {
         this.Ы = var1;
         this.field_33 = var3;
         this.ЕЫ = var4;
         this.Б = var5;
      }
   }
}
