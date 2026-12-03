package sg.ec.render;

import sg.ec.Module;
import sg.ec.*;
import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import sg.mx.ItemStackRenderStateAccessor;
import sg.mx.ItemStackRenderStateLayerRenderStateAccessor;

public final class BowChargeModule extends Module {
   private final BooleanSetting inFirstPersonSetting;
   private final BooleanSetting inThirdPersonSetting;
   private final BooleanSetting shotImpulseSetting;
   private final BooleanSetting themeColorSetting;
   private final ColorSetting energyColorSetting;
   private final SliderSetting brightnessSetting;
   private final SliderSetting sizeSetting;
   private final SliderSetting threadCountSetting;
   private final SliderSetting impulseDurationSetting;
   private final BowChargeState chargeState;
   private final BowChargeRenderer field_417__tyOsnlUpYUUKR4Ss_1qjxbqk;
   private ClientLevel В;
   private LocalPlayer Э;
   private double сI;
   private double сы;
   private float ть;
   private float ти;
   private BowChargeGeometry.BowFrame field_417__fpMfOACG8rQedPbU_C_7FoGCIZNCSPVJSmu_xu2v74;
   private BowChargeGeometry.BowFrame Н;
   private BowChargeGeometry.BowFrame Щ;
   private BowChargeGeometry.BowFrame а;
   private GpuBufferSlice х;
   private InteractionHand з;
   private int тб;
   private final EventListener<ClientWorldTickEvent> clientWorldTickEventListener;
   private final EventListener<PacketSendObservedEvent> packetSendObservedEventListener;
   private final EventListener<WorldRenderEvent> worldRenderEventListener;
   private static final String MODULE_NAME = new String("BowCharge");
   private static final String MODULE_DESCRIPTION = new String("Энергетические нити при натяжении лука и импульс при выстреле");
   private static final String Зцэ = new String("В первом лице");
   private static final String Зц2 = new String("В третьем лице");
   private static final String Зц6 = new String("Импульс выстрела");
   private static final String Зц8 = new String("Цвет темы");
   private static final String Зцю = new String("Цвет энергии");
   private static final int Зцм = -9638913;
   private static final String Зць = new String("Яркость");
   private static final float Зци = 0.85F;
   private static final float Зце = 0.2F;
   private static final float ЗцМ = 0.05F;
   private static final String Зцч = new String("Размер");
   private static final float Зцп = 0.5F;
   private static final float ЗцЫ = 1.6F;
   private static final float Зц诶 = 0.05F;
   private static final String ЗцБ = new String("Количество нитей");
   private static final float Зц西 = 4.0F;
   private static final float ЗцК = 8.0F;
   private static final String Зц弟 = new String("Длительность импульса");
   private static final float ЗцО = 0.4F;
   private static final float ЗцВ = 0.15F;
   private static final float ЗцЬ = 0.8F;
   private static final float ЗцУ = 0.05F;
   private static final double Зцб = -100.0;
   private static final double ЗцС = -100.0;
   private static final double Зцд = 0.05;
   private static final double ЗцИ = 0.05;
   private static final double Зц9 = 0.05;
   private static final double Зцк = 0.62;
   private static final double Зц3 = 0.16;
   private static final double Зц衣 = -0.16;
   private static final double ЗцХ = -0.22;
   private static final double Зц1 = 0.48;

   private void 衣Б() {
      boolean var1 = this.рЕ();
      int sx = var1 && this.Э.getUsedItemHand() == InteractionHand.OFF_HAND ? 9 : this.Э.getInventory().getSelectedSlot();
      this.chargeState.update(var1, sx, var1 ? this.Э.getTicksUsingItem() : 0);
   }

   public void 衣4() {
      if (this.isEnabled()
         && this.inFirstPersonSetting.getValue()
         && this.field_417__fpMfOACG8rQedPbU_C_7FoGCIZNCSPVJSmu_xu2v74 != null
         && this.х != null
         && MC.player == this.Э
         && MC.level == this.В
         && this.Э != null
         && this.Э.isAlive()
         && MC.options.getCameraType().isFirstPerson()
         && !RainModule.г5()) {
         float var1 = MC.isPaused() ? 0.0F : this.ти;
         float var2 = (float)(this.сI + (double)var1 * 0.05);
         BowChargeGeometry.BowFrame var3 = this.рЕ() && this.chargeState.isActive() ? this.field_417__fpMfOACG8rQedPbU_C_7FoGCIZNCSPVJSmu_xu2v74 : null;
         BowChargeGeometry.BowFrame var4 = this.shotImpulseSetting.getValue() ? this.Щ : null;
         this.field_417__tyOsnlUpYUUKR4Ss_1qjxbqk
            .l(
               MC.gameRenderer.mainRenderTarget(),
               this.х,
               true,
               var3,
               this.chargeState.interpolatedPower(var1),
               var4,
               (float)(((double)var2 - this.сы) / (double)this.impulseDurationSetting.getValue().floatValue()),
               this.ть,
               var2,
               OptimizationModule.limitEffectCount(Math.round(this.threadCountSetting.getValue())),
               this.нж(),
               this.brightnessSetting.getValue(),
               this.sizeSetting.getValue()
            );
         this.field_417__fpMfOACG8rQedPbU_C_7FoGCIZNCSPVJSmu_xu2v74 = null;
         this.х = null;
      }
   }

   private void А(PacketSendObservedEvent var1) {
      if (var1.packet() instanceof ServerboundPlayerActionPacket var2
         && var2.getAction() == Action.RELEASE_USE_ITEM
         && MC.isSameThread()
         && this.р7()
         && this.рЕ()) {
         this.衣Б();
         float var4 = this.chargeState.consume(!this.Э.getProjectile(this.Э.getUseItem()).isEmpty() || this.Э.hasInfiniteMaterials());
         if (var4 != 0.0F && this.shotImpulseSetting.getValue()) {
            this.сы = this.сI;
            this.ть = var4;
            this.з = this.Э.getUsedItemHand();
            this.Щ = this.Э.tickCount - this.тб <= 3 ? this.Н : null;
            this.а = this.М(1.0F, this.з);
         }
      }
   }

   private static BowChargeGeometry.BowFrame М(BowChargeGeometry.BowFrame var0, WorldRenderEvent var1) {
      return var0 == null
         ? null
         : new BowChargeGeometry.BowFrame(var0.center().subtract(var1.getCameraPosition()), var0.up(), var0.forward(), var0.side(), var0.halfHeight())
            .transform(var1.getViewRotationMatrix());
   }

   public void М(LivingEntity var1, ItemStack var2, ItemDisplayContext var3, PoseStack var4, ItemStackRenderState var5) {
      if (this.isEnabled()
         && this.inFirstPersonSetting.getValue()
         && this.Э != null
         && var1 == this.Э
         && !var5.isEmpty()
         && var2.getItem() instanceof BowItem
         && !RainModule.г5()) {
         HumanoidArm var6 = var3.leftHand() ? HumanoidArm.LEFT : HumanoidArm.RIGHT;
         InteractionHand var7 = var6 == this.Э.getMainArm() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
         if ((!this.рЕ() || var7 == this.Э.getUsedItemHand()) && (this.рЕ() || var7 == this.з)) {
            PoseStack var8 = new PoseStack();
            var8.mulPose(RenderSystem.getModelViewMatrixCopy());
            var8.mulPose(var4.last().pose());
            LayerRenderState var9 = ((ItemStackRenderStateAccessor)var5).dimasik$bowFirstLayer();
            ((ItemStackRenderStateLayerRenderStateAccessor)var9).dimasik$bowApplyTransform(var8.last());
            this.field_417__fpMfOACG8rQedPbU_C_7FoGCIZNCSPVJSmu_xu2v74 = BowChargeGeometry.Ъ(var8.last().pose());
            this.х = RenderSystem.getProjectionMatrixBuffer();
            if (this.chargeState.isActive()) {
               this.Н = this.field_417__fpMfOACG8rQedPbU_C_7FoGCIZNCSPVJSmu_xu2v74;
               this.тб = this.Э.tickCount;
            }
         }
      }
   }

   private void 衣р() {
      if (this.р7() && !MC.isPaused()) {
         this.сI += 0.05;
         this.衣Б();
         if (this.сI - this.сы > (double)this.impulseDurationSetting.getValue().floatValue()) {
            this.Щ = this.а = null;
         }
      }
   }

   private int нж() {
      return this.themeColorSetting.getValue() ? ThemeEditor.Я(ThemeColorRole.MAIN) : this.energyColorSetting.getValue();
   }

   @Override
   public void onDisable() {
      this.衣ы();
   }

   private boolean р7() {
      if (this.В != MC.level || this.Э != MC.player) {
         this.衣ы();
         this.В = MC.level;
         this.Э = MC.player;
      }

      return this.isEnabled() && this.В != null && this.Э != null && this.Э.isAlive() && !this.Э.isSpectator();
   }

   public void 衣ы() {
      this.chargeState.reset();
      this.field_417__tyOsnlUpYUUKR4Ss_1qjxbqk.close();
      this.В = null;
      this.Э = null;
      this.сI = 0.0;
      this.сы = -100.0;
      this.ть = 0.0F;
      this.field_417__fpMfOACG8rQedPbU_C_7FoGCIZNCSPVJSmu_xu2v74 = this.Н = this.Щ = this.а = null;
      this.х = null;
      this.тб = -100;
   }

   public BowChargeModule() {
      super(MODULE_NAME, MODULE_DESCRIPTION, ModuleCategory.RENDER);
      this.inFirstPersonSetting = new BooleanSetting(Зцэ, true);
      this.inThirdPersonSetting = new BooleanSetting(Зц2, true);
      this.shotImpulseSetting = new BooleanSetting(Зц6, true);
      this.themeColorSetting = new BooleanSetting(Зц8, true);
      this.energyColorSetting = new ColorSetting(Зцю, false, -9638913).visibleWhen(() -> !this.themeColorSetting.getValue());
      this.brightnessSetting = new SliderSetting(Зць, 0.85F, 0.2F, 2.0F).withStep(0.05F);
      this.sizeSetting = new SliderSetting(Зцч, 1.0F, 0.5F, 1.6F).withStep(0.05F);
      this.threadCountSetting = new SliderSetting(ЗцБ, 4.0F, 2.0F, 8.0F).withStep(1.0F);
      this.impulseDurationSetting = new SliderSetting(Зц弟, 0.4F, 0.15F, 0.8F).withStep(0.05F).visibleWhen(this.shotImpulseSetting::getValue);
      this.chargeState = new BowChargeState();
      this.field_417__tyOsnlUpYUUKR4Ss_1qjxbqk = new BowChargeRenderer();
      this.сы = -100.0;
      this.з = InteractionHand.MAIN_HAND;
      this.тб = -100;
      this.clientWorldTickEventListener = var1 -> this.衣р();
      this.packetSendObservedEventListener = this::А;
      this.worldRenderEventListener = this::ь4;
      this.addSettings(
         new Setting[]{
            this.inFirstPersonSetting,
            this.inThirdPersonSetting,
            this.shotImpulseSetting,
            this.themeColorSetting,
            this.energyColorSetting,
            this.brightnessSetting,
            this.sizeSetting,
            this.threadCountSetting,
            this.impulseDurationSetting
         }
      );
   }

   private boolean рЕ() {
      return this.Э != null && this.Э.isUsingItem() && this.Э.getUseItem().getItem() instanceof BowItem;
   }

   private void ь4(WorldRenderEvent var1) {
      if (this.inThirdPersonSetting.getValue()
         && !RainModule.г5()
         && this.р7()
         && !MC.options.getCameraType().isFirstPerson()
         && var1.getProjectionMatrix() != null
         && var1.getViewRotationMatrix() != null) {
         this.衣Б();
         float var2 = MC.isPaused() ? 0.0F : var1.getPartialTick();
         float var3 = (float)(this.сI + (double)var2 * 0.05);
         BowChargeGeometry.BowFrame var4 = this.рЕ() && this.chargeState.isActive() ? this.М(var2, this.Э.getUsedItemHand()) : null;
         BowChargeGeometry.BowFrame var5 = this.shotImpulseSetting.getValue() ? this.а : null;
         if (var4 != null || var5 != null) {
            this.field_417__tyOsnlUpYUUKR4Ss_1qjxbqk
               .l(
                  MC.gameRenderer.mainRenderTarget(),
                  this.field_417__tyOsnlUpYUUKR4Ss_1qjxbqk.l(var1.getProjectionMatrix()),
                  false,
                  М(var4, var1),
                  this.chargeState.interpolatedPower(var2),
                  М(var5, var1),
                  (float)(((double)var3 - this.сы) / (double)this.impulseDurationSetting.getValue().floatValue()),
                  this.ть,
                  var3,
                  OptimizationModule.limitEffectCount(Math.round(this.threadCountSetting.getValue())),
                  this.нж(),
                  this.brightnessSetting.getValue(),
                  this.sizeSetting.getValue()
               );
         }
      }
   }

   public void ьН(float var1) {
      this.field_417__fpMfOACG8rQedPbU_C_7FoGCIZNCSPVJSmu_xu2v74 = null;
      this.х = null;
      this.ти = var1;
      if (this.р7()) {
         this.衣Б();
      }
   }

   private BowChargeGeometry.BowFrame М(float var1, InteractionHand var2) {
      Vec3 var3 = this.Э.getViewVector(var1).normalize();
      double var4 = Math.toRadians((double)this.Э.getViewYRot(var1));
      Vec3 var6 = new Vec3(-Math.cos(var4), 0.0, -Math.sin(var4));
      Vec3 var7 = var6.cross(var3).normalize();
      boolean var8 = this.Э.getMainArm() == HumanoidArm.RIGHT == (var2 == InteractionHand.MAIN_HAND);
      Vec3 var9 = this.Э.getEyePosition(var1).add(var3.scale(0.62)).add(var6.scale(var8 ? 0.16 : -0.16)).add(var7.scale(-0.22));
      return new BowChargeGeometry.BowFrame(var9, var7, var3, var6, 0.48);
   }
}
