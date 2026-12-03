package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BellRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.entity.BellBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BellAttachType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.render.BowChargeModule;
import sg.ec.render.CarModule;
import sg.ec.DimasikClient;
import sg.ec.DisplayedItemQueryEvent;
import sg.ec.EatBobbingEvent;
import sg.ec.FirstPersonItemRenderEvent;
import sg.ec.FirstPersonMeleeRenderer;
import sg.ec.HandSwingEvent;
import sg.ec.render.HandsModule;
import sg.ec.HoldMyItemsClient;
import sg.ec.HoldMyItemsIntegration;
import sg.ec.ItemHandAnimationState;
import sg.ec.ItemLuaPrograms;
import sg.ec.ItemLuaScript;
import sg.ec.ItemModelContextQueue;
import sg.ec.ItemModelScriptContext;
import sg.ec.ItemScriptRegistry;
import sg.ec.ItemUseQueue;
import sg.ec.LivingHandAnimationState;
import sg.ec.ScriptParticle;
import sg.ec.ScriptParticleDispatcher;
import sg.ec.SharedBlockModelRenderer;
import sg.ec.render.SpearMaskirovkaModule;
import sg.ec.render.SwingAnimationsModule;
import sg.ec.render.ViewModelModule;
import sg.ec.WeaponModelReplacer;

@Mixin(
   value = {ItemInHandRenderer.class},
   priority = 1100
)
public abstract class ItemInHandAnimationHooksMixin {
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   private ItemStack mainHandItem;
   @Unique
   private boolean replacedMainHandLastTick;
   @Unique
   private boolean suppressMainHandSwapAnimation;
   @Unique
   private boolean hmiMainHandSwitchEvent;
   @Unique
   private boolean hmiOffHandSwitchEvent;
   @Unique
   private Item hmiPrevMainHand = Items.AIR;
   @Unique
   private Item hmiPrevOffHand = Items.AIR;
   @Unique
   private final ArrayList<ScriptParticle> hmiParticles = new ArrayList<>();
   @Unique
   private boolean hmiSwingMHand;
   @Unique
   private boolean hmiSwingOHand;
   @Unique
   private float hmiMainHandSwingProgress;
   @Unique
   private float hmiOffHandSwingProgress;
   private static final double ачц = 0.22;
   private static final double апЕ = 0.25;
   private static final double апЗ = 0.2;
   private static final String апН = new String("torch");
   private static final double апЩ = -0.05;
   private static final float апа = 1.75F;
   private static final float апс = 1.75F;
   private static final float апх = 1.75F;
   private static final double ап必 = -0.25;
   private static final double апП = -0.05;
   private static final float апф = 0.3F;
   private static final float апл = 0.3F;
   private static final float апД = 0.3F;
   private static final double апШ = -0.9;
   private static final double апР = -0.45;
   private static final double апз = -0.7;
   private static final float апр = -0.3F;
   private static final float апГ = 0.3F;
   private static final float апт = 0.3F;
   private static final float апА = 0.3F;
   private static final double апг = -0.9;
   private static final double апЖ = -0.45;
   private static final double апЭ = -0.7;
   private static final String апЙ = new String("ITEM");
   private static final double апФ = -0.05;
   private static final double апЮ = 0.2;
   private static final double апъ = 0.1;
   private static final float апЛ = -12.0F;
   private static final String апO = new String("ITEM");
   private static final String апТ = new String("SCREEN");
   private static final double апЧ = -0.35;
   private static final double апв = 0.2;
   private static final double апж = 1.5;
   private static final double апщ = -0.3;
   private static final double ап7 = -0.6;
   private static final float апl = 15.0F;
   private static final float апо = 0.5F;
   private static final float апЪ = 0.5F;
   private static final float апй = 0.5F;
   private static final float апЯ = 35.0F;
   private static final float апЦ = 0.5F;
   private static final float ап4 = 0.5F;
   private static final float апя = 0.5F;
   private static final float ап5 = -65.0F;
   private static final float апэ = 0.5F;
   private static final float ап2 = 0.5F;
   private static final float ап6 = 0.5F;
   private static final float ап8 = 0.9F;
   private static final float апю = 0.9F;
   private static final float апм = 0.9F;
   private static final double апь = 0.5;
   private static final double апи = -0.15;
   private static final double апе = -0.85;
   private static final float апМ = 15.0F;
   private static final float апч = 0.5F;
   private static final float апп = 0.5F;
   private static final float апЫ = 0.5F;
   private static final float ап诶 = 0.9F;
   private static final float апБ = 0.9F;
   private static final float ап西 = 0.9F;
   private static final float апК = -1.0F;
   private static final float ап弟 = -0.3F;
   private static final float апО = (float) Math.PI;
   private static final float апВ = 0.4F;
   private static final float апЬ = (float) (Math.PI * 2);
   private static final float апУ = -0.4F;
   private static final float апб = (float) Math.PI;
   private static final float апС = 0.64000005F;
   private static final float апд = 0.6F;
   private static final float апИ = -0.6F;
   private static final float ап9 = 0.71999997F;
   private static final float апк = 45.0F;
   private static final float ап3 = (float) Math.PI;
   private static final float ап衣 = (float) Math.PI;
   private static final float апХ = 70.0F;
   private static final float ап1 = -20.0F;
   private static final float апн = -1.0F;
   private static final float ап_ = 3.6F;
   private static final float ап0 = 3.5F;
   private static final float апу = 120.0F;
   private static final float апI = 200.0F;
   private static final float апы = -135.0F;
   private static final float апш = 5.6F;
   private static final String апц = new String("Обычный");
   private static final String аЫЕ = new String("HMI");

   @Inject(
      method = {"submitHandsWithItems"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bikeHands(float partialTick, PoseStack pose, SubmitNodeCollector collector, LocalPlayer player, int light, CallbackInfo callback) {
      if (CarModule.Е(partialTick, pose, collector, player, light)) {
         callback.cancel();
      }
   }

   @Shadow
   protected abstract void renderPlayerArm(PoseStack var1, SubmitNodeCollector var2, int var3, float var4, float var5, HumanoidArm var6);

   @Shadow
   protected abstract void submitArmWithItem(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10
   );

   @Shadow
   protected abstract void renderMap(PoseStack var1, SubmitNodeCollector var2, int var3, ItemStack var4);

   @Shadow
   public abstract void renderItem(LivingEntity var1, ItemStack var2, ItemDisplayContext var3, PoseStack var4, SubmitNodeCollector var5, int var6);

   @Inject(
      method = {"renderItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"
      )}
   )
   private void captureBowCharge(
      LivingEntity var1,
      ItemStack var2,
      ItemDisplayContext var3,
      PoseStack var4,
      SubmitNodeCollector var5,
      int var6,
      CallbackInfo var7,
      @Local ItemStackRenderState var8
   ) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         BowChargeModule var9 = DimasikClient.getInstance().getManagers().getModules().getBowCharge();
         if (var9 != null && var9.isEnabled()) {
            var9.М(var1, var2, var3, var4, var8);
         }
      }
   }

   @ModifyVariable(
      method = {"submitArmWithItem"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private ItemStack replaceCosmeticItem(ItemStack stack) {
      return SpearMaskirovkaModule.Ы(WeaponModelReplacer.applyModel(stack));
   }

   @Inject(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void applyViewModel(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getEventBus() != null) {
         DimasikClient.getInstance().getEventBus().post(new FirstPersonItemRenderEvent(var8, var6, var4));
      }

      ViewModelModule var12 = this.hmiViewModel();
      if (var12 != null && !HoldMyItemsIntegration.isEnabled()) {
         var12.Ч(var4, !var6.isEmpty(), var8);
      }
   }

   @Inject(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )}
   )
   private void applyViewModelScale(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         ViewModelModule var12 = DimasikClient.getInstance().getManagers().getModules().getViewModel();
         if (var12 != null && var12.isEnabled()) {
            var12.е(var4, var8);
         }
      }
   }

   @WrapOperation(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderPlayerArm(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IFFLnet/minecraft/world/entity/HumanoidArm;)V"
      )}
   )
   private void applyVanillaHandPartOffset(
      ItemInHandRenderer var1, PoseStack var2, SubmitNodeCollector var3, int var4, float var5, float var6, HumanoidArm var7, Operation<Void> var8
   ) {
      ViewModelModule var9 = this.hmiViewModel();
      if (var9 == null || HoldMyItemsIntegration.isEnabled()) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      } else if (!ViewModelModule.УП()) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      }
   }

   @WrapOperation(
      method = {"submitArmWithItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )}
   )
   private void applyVanillaItemPartOffset(
      ItemInHandRenderer var1,
      LivingEntity var2,
      ItemStack var3,
      ItemDisplayContext var4,
      PoseStack var5,
      SubmitNodeCollector var6,
      int var7,
      Operation<Void> var8
   ) {
      ViewModelModule var9 = this.hmiViewModel();
      if (var9 == null || HoldMyItemsIntegration.isEnabled()) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      } else if (!ViewModelModule.УЪ()) {
         var8.call(new Object[]{var1, var2, var3, var4, var5, var6, var7});
      }
   }

   @Unique
   private ViewModelModule hmiViewModel() {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         ViewModelModule var1 = DimasikClient.getInstance().getManagers().getModules().getViewModel();
         return var1 != null && var1.isEnabled() ? var1 : null;
      } else {
         return null;
      }
   }

   @Unique
   private InteractionHand hmiHand(HumanoidArm arm) {
      return this.minecraft.player != null && arm == this.minecraft.player.getMainArm() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
   }

   @Redirect(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;submitArmWithItem(Lnet/minecraft/client/player/AbstractClientPlayer;FFLnet/minecraft/world/InteractionHand;FLnet/minecraft/world/item/ItemStack;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )}
   )
   private void hmiRenderOverhaul(
      ItemInHandRenderer var1,
      AbstractClientPlayer var2,
      float var3,
      float var4,
      InteractionHand var5,
      float var6,
      ItemStack var7,
      float var8,
      PoseStack var9,
      SubmitNodeCollector var10,
      int var11
   ) {
      if (!FirstPersonMeleeRenderer.render(var2, var5, var8, var9, var10, var11)) {
         if (HoldMyItemsIntegration.isEnabled() && (!this.dimasik$mirrorHitToLeft(var2) || var5 != InteractionHand.OFF_HAND)) {
            if (!var2.isScoping()) {
               var7 = SpearMaskirovkaModule.Ы(WeaponModelReplacer.applyModel(var7));
               ((ItemHandAnimationState)(Object)var7).hMI5_0$setTransform(-1);
               boolean var12 = var5 == InteractionHand.MAIN_HAND;
               boolean var13 = false;
               boolean var14 = false;
               if (var12 && var2.isUsingItem() && var2.getUsedItemHand() != var5) {
                  ItemStack var15 = var2.getOffhandItem();
                  if (var15.getUseAnimation() == ItemUseAnimation.BOW
                     || var15.getUseAnimation() == ItemUseAnimation.BOW
                     || var15.getUseAnimation() == ItemUseAnimation.CROSSBOW && !CrossbowItem.isCharged(var15)) {
                     var7 = Items.AIR.getDefaultInstance();
                  }
               }

               if (!var12 && var2.isUsingItem() && var2.getUsedItemHand() != var5) {
                  ItemStack var33 = var2.getMainHandItem();
                  if (var33.getUseAnimation() == ItemUseAnimation.BOW || var33.getUseAnimation() == ItemUseAnimation.CROSSBOW && !CrossbowItem.isCharged(var33)
                     )
                   {
                     var7 = Items.AIR.getDefaultInstance();
                  }
               }

               if (var12) {
                  this.hmiMainHandSwitchEvent = var7.getItem() != this.hmiPrevMainHand;
               } else {
                  this.hmiOffHandSwitchEvent = var7.getItem() != this.hmiPrevOffHand;
               }

               var9.pushPose();
               ViewModelModule var34 = DimasikClient.getInstance().getManagers().getModules().getViewModel();
               boolean var16 = var34 != null && var34.isEnabled();
               if (var16) {
                  var34.е(var5, var7, var9);
               }

               if (var2 instanceof LivingHandAnimationState var17) {
                  this.hmiMainHandSwingProgress = var17.hMI5_0$getMainHandSwingProgress(var3);
                  this.hmiOffHandSwingProgress = var17.hMI5_0$getOffHandSwingProgress(var3);
                  var6 = var12 ? this.hmiMainHandSwingProgress : this.hmiOffHandSwingProgress;
                  if (var12 && this.dimasik$mirrorHitToLeft(var2)) {
                     var6 = 0.0F;
                     this.hmiMainHandSwingProgress = 0.0F;
                  }

                  this.hmiSwingMHand = var17.hMI5_0$getMHandEvent();
                  this.hmiSwingOHand = var17.hMI5_0$getOHandEvent();
                  var13 = var12 ? var17.hMI5_0$getMInteract() : var17.hMI5_0$getOInteract();
                  var14 = var17.hMI5_0$getBlockBreak();
               }

               HumanoidArm var35 = var12 ? var2.getMainArm() : var2.getMainArm().getOpposite();
               boolean var18 = var35 == HumanoidArm.RIGHT;
               int var19 = var18 ? 1 : -1;
               this.hmiScenePose(
                  var9,
                  var7,
                  var18,
                  var6,
                  var8,
                  var2,
                  var12,
                  var5,
                  this.hmiMainHandSwingProgress,
                  this.hmiOffHandSwingProgress,
                  this.hmiMainHandSwitchEvent,
                  this.hmiOffHandSwitchEvent,
                  this.hmiSwingMHand,
                  this.hmiSwingOHand,
                  var13,
                  var14,
                  this.hmiParticles
               );
               var9.pushPose();
               this.hmiHandRelativePose(
                  var9,
                  var7,
                  var18,
                  var6,
                  var8,
                  var2,
                  var12,
                  var5,
                  this.hmiMainHandSwingProgress,
                  this.hmiOffHandSwingProgress,
                  this.hmiMainHandSwitchEvent,
                  this.hmiOffHandSwitchEvent,
                  this.hmiSwingMHand,
                  this.hmiSwingOHand,
                  var13,
                  var14,
                  this.hmiParticles
               );
               int var20 = LightCoordsUtil.lightCoordsWithEmission(var11, Block.byItem(var7.getItem()).defaultBlockState().getLightEmission());
               if (!ViewModelModule.УП()) {
                  if (var16) {
                     var34.е(var5, false, var9);
                  }

                  if (var2.isInvisible()) {
                     this.hmiApplyArmMatrices(var9, var20, 0.0F, 0.0F, var35);
                  } else {
                     this.renderPlayerArm(var9, var10, var20, 0.0F, 0.0F, var35);
                  }
               }

               var9.popPose();
               var9.pushPose();
               if (var16) {
                  var34.е(var5, true, var9);
               }

               Block var21 = Block.byItem(var7.getItem());
               BlockState var22 = var21.defaultBlockState();
               boolean var23 = var21 != Blocks.AIR
                  && !var22.is(BlockTags.INSIDE_STEP_SOUND_BLOCKS)
                  && !var22.is(BlockTags.CROPS)
                  && var7.getUseAnimation() != ItemUseAnimation.EAT
                  && !var7.is(Items.REDSTONE)
                  && !var7.is(ItemTags.BANNERS)
                  && !var7.is(ItemTags.SKULLS)
                  && ItemScriptRegistry.renderAsBlock.getOrDefault(var7.getItem().toString(), true);
               if (!ViewModelModule.УЪ() && var23) {
                  var6 = 0.0F;
                  BlockState var37 = var22;
                  this.hmiItemPose(
                     var9,
                     var7,
                     var18,
                     var6,
                     var2,
                     var12,
                     var5,
                     var8,
                     this.hmiMainHandSwingProgress,
                     this.hmiOffHandSwingProgress,
                     this.hmiMainHandSwitchEvent,
                     this.hmiOffHandSwitchEvent,
                     this.hmiSwingMHand,
                     this.hmiSwingOHand,
                     var13,
                     var14,
                     this.hmiParticles
                  );
                  var9.translate(0.22 * (double)var19, 0.25, 0.2);
                  if (var7.is(Items.LEVER) || var22.is(BlockTags.BUTTONS)) {
                     var37 = (BlockState)var22.setValue(BlockStateProperties.ATTACH_FACE, AttachFace.FLOOR);
                  }

                  String var38 = var7.getHoverName().toString().toLowerCase();
                  if (!var38.contains(апН) && !(var21 instanceof LanternBlock) && !var37.is(BlockTags.ALL_HANGING_SIGNS)) {
                     var9.translate(-0.25 * (double)var19, -0.05, 0.0);
                  } else {
                     var9.translate(-0.05 * (double)var19, 0.0, 0.0);
                     var9.scale(1.75F, 1.75F, 1.75F);
                  }

                  var9.pushPose();
                  var9.scale(0.3F, 0.3F, 0.3F);
                  var9.translate(-0.9 * (double)var19, -0.45, -0.7);
                  var9.popPose();
                  if (!var18) {
                     var9.translate(-0.3F, 0.0F, 0.0F);
                  }

                  var9.scale(0.3F, 0.3F, 0.3F);
                  var9.translate(-0.9 * (double)var19, -0.45, -0.7);
                  if (var16) {
                     var34.е(var5, var9);
                  }

                  if (var7.is(Items.BELL)) {
                     BellBlockEntity var26 = new BellBlockEntity(BlockPos.ZERO, Blocks.BELL.defaultBlockState());
                     BellRenderState var27 = new BellRenderState();
                     var27.lightCoords = var11;
                     BlockEntityRenderer var28 = this.minecraft.getBlockEntityRenderDispatcher().getRenderer(var26);
                     var28.submit(var27, var9, var10, new CameraRenderState());
                     BlockState var29 = (BlockState)Blocks.BELL.defaultBlockState().setValue(BlockStateProperties.BELL_ATTACHMENT, BellAttachType.CEILING);
                     SharedBlockModelRenderer.INSTANCE.submit(var29, var9, var10, var11, this.minecraft.level, var2);
                  } else {
                     if (var37.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)) {
                        var9.pushPose();
                        var9.translate(0.0F, 1.0F, 0.0F);
                        SharedBlockModelRenderer.INSTANCE
                           .submit(
                              (BlockState)var37.setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER),
                              var9,
                              var10,
                              var11,
                              this.minecraft.level,
                              var2
                           );
                        var9.popPose();
                     }

                     SharedBlockModelRenderer.INSTANCE.submit(var37, var9, var10, var11, this.minecraft.level, var2);
                  }

                  var9.pushPose();
                  if (!var18) {
                     var9.translate(1.0F, 0.0F, 0.0F);
                  }

                  ScriptParticleDispatcher.renderAndUpdate(this.hmiParticles, var9, var10, апЙ, var5, var11, var2, var3);
                  var9.popPose();
               } else if (!ViewModelModule.УЪ()
                  && (
                     var7.getUseAnimation() == ItemUseAnimation.BLOCK
                        || var7.getUseAnimation() == ItemUseAnimation.BRUSH
                        || var7.getUseAnimation() == ItemUseAnimation.TRIDENT
                  )) {
                  this.hmiItemPose(
                     var9,
                     var7,
                     var18,
                     var6,
                     var2,
                     var12,
                     var5,
                     var8,
                     this.hmiMainHandSwingProgress,
                     this.hmiOffHandSwingProgress,
                     this.hmiMainHandSwitchEvent,
                     this.hmiOffHandSwitchEvent,
                     this.hmiSwingMHand,
                     this.hmiSwingOHand,
                     var13,
                     var14,
                     this.hmiParticles
                  );
                  if (var16) {
                     var34.е(var5, var9);
                  }

                  ItemStack var36 = new ItemStack(var7.getItem(), var7.getCount());
                  this.hmiCopyAppearanceComponents(var7, var36);
                  ItemStack var25 = var12 ? ItemScriptRegistry.mainHandItem : ItemScriptRegistry.offHandItem;
                  if (!var25.is(Items.AIR)) {
                     var36 = var25;
                  }

                  ItemUseQueue.offer(var7);
                  ItemModelContextQueue.enqueue(this.hmiContext(var18, var6, var2, var5, var12, var8, var13, var14, var7), var7);
                  this.renderItem(
                     var2, var36, var18 ? ItemDisplayContext.THIRD_PERSON_RIGHT_HAND : ItemDisplayContext.THIRD_PERSON_LEFT_HAND, var9, var10, var11
                  );
               } else if (!ViewModelModule.УЪ()) {
                  this.hmiItemPose(
                     var9,
                     var7,
                     var18,
                     var6,
                     var2,
                     var12,
                     var5,
                     var8,
                     this.hmiMainHandSwingProgress,
                     this.hmiOffHandSwingProgress,
                     this.hmiMainHandSwitchEvent,
                     this.hmiOffHandSwitchEvent,
                     this.hmiSwingMHand,
                     this.hmiSwingOHand,
                     var13,
                     var14,
                     this.hmiParticles
                  );
                  if (var7.has(DataComponents.MAP_ID)) {
                     var9.pushPose();
                     var9.translate(-0.05 * (double)var19, 0.2, 0.1);
                     var9.mulPose(Axis.YP.rotationDegrees(-12.0F * (float)var19));
                     if (var16) {
                        var34.е(var5, var9);
                     }

                     this.renderMap(var9, var10, var11, var7);
                     var9.popPose();
                  } else {
                     ItemStack var24 = var12 ? ItemScriptRegistry.mainHandItem : ItemScriptRegistry.offHandItem;
                     if (var24.is(Items.AIR)) {
                        var24 = var7;
                     }

                     ItemUseQueue.offer(var7);
                     ItemModelContextQueue.enqueue(this.hmiContext(var18, var6, var2, var5, var12, var8, var13, var14, var7), var7);
                     if (var16) {
                        var34.е(var5, var9);
                     }

                     this.renderItem(
                        var2, var24, var18 ? ItemDisplayContext.THIRD_PERSON_RIGHT_HAND : ItemDisplayContext.THIRD_PERSON_LEFT_HAND, var9, var10, var11
                     );
                  }

                  if (var18) {
                     HoldMyItemsClient.rightHandPose.set(var9.last().pose());
                  } else {
                     HoldMyItemsClient.leftHandPose.set(var9.last().pose());
                  }

                  var9.pushPose();
                  ScriptParticleDispatcher.renderAndUpdate(this.hmiParticles, var9, var10, апO, var5, var11, var2, var3);
                  var9.popPose();
               }

               var9.popPose();
               var9.popPose();
               if (var12) {
                  this.hmiPrevMainHand = var7.getItem();
               } else {
                  this.hmiPrevOffHand = var7.getItem();
               }

               if (!ViewModelModule.лэ && !HandsModule.captureActive) {
                  var9.pushPose();
                  ScriptParticleDispatcher.renderAndUpdate(this.hmiParticles, var9, var10, апТ, var5, var11, var2, var3);
                  var9.popPose();
               }

               HoldMyItemsClient.partialTick = var3;
               ItemScriptRegistry.offHandItem = Items.AIR.getDefaultInstance();
               ItemScriptRegistry.mainHandItem = Items.AIR.getDefaultInstance();
            }
         } else {
            var6 = this.dimasik$leftHandSwing(var2, var5, var6, var3);
            this.submitArmWithItem(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         }
      }
   }

   @Unique
   private ItemModelScriptContext hmiContext(
      boolean var1, float var2, AbstractClientPlayer var3, InteractionHand var4, boolean var5, float var6, boolean var7, boolean var8, ItemStack var9
   ) {
      return new ItemModelScriptContext(
         var1,
         var2,
         var3,
         var4,
         var5,
         HoldMyItemsClient.deltaTime,
         var6,
         this.hmiMainHandSwingProgress,
         this.hmiOffHandSwingProgress,
         this.hmiMainHandSwitchEvent,
         this.hmiOffHandSwitchEvent,
         this.hmiSwingMHand,
         this.hmiSwingOHand,
         var7,
         var8,
         var9
      );
   }

   @Unique
   private void hmiScenePose(
      PoseStack var1,
      ItemStack var2,
      boolean var3,
      float var4,
      float var5,
      AbstractClientPlayer var6,
      boolean var7,
      InteractionHand var8,
      float var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      List<ScriptParticle> var17
   ) {
      this.hmiExecute(ItemLuaPrograms.handPose, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);

      for (ItemLuaScript var19 : ItemLuaPrograms.handAddons) {
         this.hmiExecute(var19, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      }

      if (!var2.isEmpty()) {
         var1.translate(0.0, -0.35, 0.2);
      }
   }

   @Unique
   private void hmiHandRelativePose(
      PoseStack var1,
      ItemStack var2,
      boolean var3,
      float var4,
      float var5,
      AbstractClientPlayer var6,
      boolean var7,
      InteractionHand var8,
      float var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      List<ScriptParticle> var17
   ) {
      int var18 = var3 ? 1 : -1;
      this.hmiExecute(
         ItemLuaPrograms.handRelativePose, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17
      );

      for (ItemLuaScript var20 : ItemLuaPrograms.handRelativeAddons) {
         this.hmiExecute(var20, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      }

      if (!var2.isEmpty()) {
         var1.translate(1.5 * (double)var18, -0.3, -0.6);
         var1.rotateAround(Axis.XP.rotationDegrees(15.0F), 0.5F * (float)var18, 0.5F, 0.5F);
         var1.rotateAround(Axis.YP.rotationDegrees(35.0F * (float)var18), 0.5F * (float)var18, 0.5F, 0.5F);
         var1.rotateAround(Axis.ZP.rotationDegrees(-65.0F * (float)var18), 0.5F * (float)var18, 0.5F, 0.5F);
         var1.scale(0.9F, 0.9F, 0.9F);
      }
   }

   @Unique
   private void hmiItemPose(
      PoseStack var1,
      ItemStack var2,
      boolean var3,
      float var4,
      AbstractClientPlayer var5,
      boolean var6,
      InteractionHand var7,
      float var8,
      float var9,
      float var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      List<ScriptParticle> var17
   ) {
      int var18 = var3 ? 1 : -1;
      var1.translate(0.5 * (double)var18, -0.15, -0.85);
      var1.rotateAround(Axis.XP.rotationDegrees(15.0F), 0.5F, 0.5F, 0.5F);
      var1.scale(0.9F, 0.9F, 0.9F);
      this.hmiExecute(ItemLuaPrograms.itemPose, var1, var2, var3, var4, var8, var5, var6, var7, var9, var10, var11, var12, var13, var14, var15, var16, var17);

      for (ItemLuaScript var20 : ItemLuaPrograms.itemAddons) {
         this.hmiExecute(var20, var1, var2, var3, var4, var8, var5, var6, var7, var9, var10, var11, var12, var13, var14, var15, var16, var17);
      }
   }

   @Unique
   private void hmiExecute(
      ItemLuaScript var1,
      PoseStack var2,
      ItemStack var3,
      boolean var4,
      float var5,
      float var6,
      AbstractClientPlayer var7,
      boolean var8,
      InteractionHand var9,
      float var10,
      float var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      boolean var17,
      List<ScriptParticle> var18
   ) {
      if (var1 != null) {
         var1.execute(
            var2,
            var4,
            ItemScriptRegistry.registry,
            var5,
            var3,
            var7,
            var9,
            var8,
            HoldMyItemsClient.deltaTime,
            var6,
            var10,
            var11,
            var12,
            var13,
            var14,
            var15,
            var16,
            var17,
            var18
         );
      }
   }

   @Unique
   private void hmiApplyArmMatrices(PoseStack var1, int var2, float var3, float var4, HumanoidArm var5) {
      boolean var6 = var5 != HumanoidArm.LEFT;
      float var7 = var6 ? 1.0F : -1.0F;
      float var8 = Mth.sqrt(var4);
      float var9 = -0.3F * Mth.sin((double)(var8 * (float) Math.PI));
      float var10 = 0.4F * Mth.sin((double)(var8 * (float) (Math.PI * 2)));
      float var11 = -0.4F * Mth.sin((double)(var4 * (float) Math.PI));
      var1.translate(var7 * (var9 + 0.64000005F), var10 - 0.6F + var3 * -0.6F, var11 - 0.71999997F);
      var1.mulPose(Axis.YP.rotationDegrees(var7 * 45.0F));
      float var12 = Mth.sin((double)(var4 * var4 * (float) Math.PI));
      float var13 = Mth.sin((double)(var8 * (float) Math.PI));
      var1.mulPose(Axis.YP.rotationDegrees(var7 * var13 * 70.0F));
      var1.mulPose(Axis.ZP.rotationDegrees(var7 * var12 * -20.0F));
      var1.translate(var7 * -1.0F, 3.6F, 3.5F);
      var1.mulPose(Axis.ZP.rotationDegrees(var7 * 120.0F));
      var1.mulPose(Axis.XP.rotationDegrees(200.0F));
      var1.mulPose(Axis.YP.rotationDegrees(var7 * -135.0F));
      var1.translate(var7 * 5.6F, 0.0F, 0.0F);
   }

   @Unique
   private void hmiCopyAppearanceComponents(ItemStack source, ItemStack target) {
      hmiCopyComponent(source, target, DataComponents.ENCHANTMENTS);
      hmiCopyComponent(source, target, DataComponents.ITEM_MODEL);
      hmiCopyComponent(source, target, DataComponents.CUSTOM_MODEL_DATA);
      hmiCopyComponent(source, target, DataComponents.CUSTOM_DATA);
   }

   @Unique
   private static <T> void hmiCopyComponent(ItemStack source, ItemStack target, DataComponentType<T> componentType) {
      if (source.has(componentType)) {
         target.set(componentType, source.get(componentType));
      }
   }

   @ModifyExpressionValue(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer$HandRenderSelection;renderMainHand:Z"
      )}
   )
   private boolean hmiRenderMainHand(boolean original) {
      return HoldMyItemsIntegration.isEnabled() || original;
   }

   @ModifyExpressionValue(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer$HandRenderSelection;renderOffHand:Z"
      )}
   )
   private boolean hmiRenderOffHand(boolean original) {
      return HoldMyItemsIntegration.isEnabled() || original;
   }

   @Redirect(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getViewYRot(F)F"
      )}
   )
   public float redirectYaw(LocalPlayer player, float partialTick) {
      return DimasikClient.getInstance().getServices().getSmoothedMouseRotation().getTargetRotation().x;
   }

   @Redirect(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getViewXRot(F)F"
      )}
   )
   public float redirectPitch(LocalPlayer player, float partialTick) {
      return DimasikClient.getInstance().getServices().getSmoothedMouseRotation().getTargetRotation().y;
   }

   @Redirect(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;lerp(FFF)F",
         ordinal = 0
      )}
   )
   public float redirectRenderPitch(float partialTick, float start, float end) {
      return Mth.lerp(
         partialTick,
         DimasikClient.getInstance().getServices().getSmoothedMouseRotation().getPreviousRotation().y,
         DimasikClient.getInstance().getServices().getSmoothedMouseRotation().getSmoothedRotation().y
      );
   }

   @Redirect(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Mth;lerp(FFF)F",
         ordinal = 1
      )}
   )
   public float redirectRenderYaw(float partialTick, float start, float end) {
      return Mth.lerp(
         partialTick,
         DimasikClient.getInstance().getServices().getSmoothedMouseRotation().getPreviousRotation().x,
         DimasikClient.getInstance().getServices().getSmoothedMouseRotation().getSmoothedRotation().x
      );
   }

   @Inject(
      method = {"submitHandsWithItems(FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/player/LocalPlayer;I)V"},
      at = {@At("HEAD")}
   )
   private void beginHandsCapture(float partialTick, PoseStack pose, SubmitNodeCollector collector, LocalPlayer player, int light, CallbackInfo callback) {
      if (DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers() != null
         && DimasikClient.getInstance().getManagers().getModules() != null) {
         HandsModule var7 = DimasikClient.getInstance().getManagers().getModules().getHands();
         ViewModelModule var8 = DimasikClient.getInstance().getManagers().getModules().getViewModel();
         boolean var9 = var8 != null && var8.Уч();
         if (!var9 && var7 != null) {
            var7.beginCapture();
         }
      }
   }

   @Inject(
      method = {"swingArm"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void swingArm(float swingProgress, PoseStack pose, int light, HumanoidArm arm, CallbackInfo callback) {
      if (DimasikClient.getInstance() != null && DimasikClient.getInstance().getEventBus() != null) {
         HandSwingEvent var6 = new HandSwingEvent(pose, arm, swingProgress);
         DimasikClient.getInstance().getEventBus().post(var6);
         if (var6.isCancelled()) {
            callback.cancel();
         } else {
            SwingAnimationsModule var7 = this.dimasik$swingAnimations();
            if (var7 != null && var7.isEnabled() && var7.Ш1() && this.minecraft.player != null && arm == this.minecraft.player.getMainArm()) {
               callback.cancel();
            }
         }
      }
   }

   @Inject(
      method = {"applyItemArmAttackTransform"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void cancelVanillaSwingOffset(PoseStack pose, HumanoidArm arm, float swingProgress, CallbackInfo callback) {
      SwingAnimationsModule var5 = this.dimasik$swingAnimations();
      if (var5 != null && var5.isEnabled() && var5.Ш1()) {
         if (arm != HumanoidArm.LEFT) {
            callback.cancel();
         }
      } else if (this.isSwingAnimationsEnabled()) {
         callback.cancel();
      }
   }

   @ModifyVariable(
      method = {"applyItemArmTransform"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0
   )
   private float removeEquipProgress(float equipProgress) {
      return this.isSwingAnimationsEnabled() ? 0.0F : equipProgress;
   }

   @Unique
   private boolean dimasik$mirrorHitToLeft(AbstractClientPlayer player) {
      SwingAnimationsModule var2 = this.dimasik$swingAnimations();
      boolean var10000;
      if (var2 != null && var2.isEnabled() && var2.Ш1()) {
         if (player instanceof LivingHandAnimationState var3 && var3.dimasik$getSwingingArm() == InteractionHand.MAIN_HAND) {
            return true;
         }

         var10000 = false;
      } else {
         var10000 = false;
      }

      return var10000;
   }

   @Unique
   private float dimasik$leftHandSwing(AbstractClientPlayer player, InteractionHand hand, float partialTick, float swingProgress) {
      if (!this.dimasik$mirrorHitToLeft(player)) {
         return partialTick;
      } else {
         return hand == InteractionHand.MAIN_HAND ? 0.0F : player.getAttackAnim(swingProgress);
      }
   }

   @Unique
   private SwingAnimationsModule dimasik$swingAnimations() {
      return DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers() != null
            && DimasikClient.getInstance().getManagers().getModules() != null
         ? DimasikClient.getInstance().getManagers().getModules().getSwingAnimations()
         : null;
   }

   @Unique
   private boolean isSwingAnimationsEnabled() {
      DimasikClient var1 = DimasikClient.getInstance();
      if (var1 != null && var1.getManagers() != null && var1.getManagers().getModules() != null) {
         SwingAnimationsModule var2 = var1.getManagers().getModules().getSwingAnimations();
         if (var2 == null || !var2.isEnabled()) {
            return false;
         } else if (var2.swingsSetting.is(апц)) {
            return false;
         } else if (var2.swingsSetting.is(аЫЕ)) {
            return true;
         } else {
            return !var2.ШЕ()
               ? false
               : !var2.onlyWithAuraSetting.getValue()
                  || DimasikClient.getInstance().getManagers().getModules().getAttackAura().method_420__LivingEntity_2zo57r() != null;
         }
      } else {
         return false;
      }
   }

   @ModifyConstant(
      method = {"applyEatTransform"},
      constant = {@Constant(
         floatValue = 0.1F
      )}
   )
   private float modifyEatBobbing(float progress) {
      EatBobbingEvent var2 = new EatBobbingEvent(progress);
      DimasikClient.getInstance().getEventBus().post(var2);
      return var2.getAmplitude();
   }

   @ModifyExpressionValue(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getMainHandItem()Lnet/minecraft/world/item/ItemStack;"
      )}
   )
   private ItemStack replaceMainHandStack(ItemStack stack) {
      if (this.minecraft.player == null) {
         return stack;
      } else {
         DisplayedItemQueryEvent var2 = DisplayedItemQueryEvent.INSTANCE.queryMainHandStack(this.minecraft.player, stack);
         DimasikClient.getInstance().getEventBus().post(var2);
         ItemStack var3 = var2.getStack();
         boolean var4 = var3 != stack;
         if (var4 || this.replacedMainHandLastTick) {
            this.suppressMainHandSwapAnimation = true;
         }

         if (!ItemStack.isSameItemSameComponents(this.mainHandItem, var3)) {
            this.suppressMainHandSwapAnimation = false;
         }

         this.replacedMainHandLastTick = var4;
         return var3;
      }
   }

   @ModifyExpressionValue(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getItemSwapScale(F)F"
      )}
   )
   private float hideReplacedMainHandSwapAnimation(float swapScale) {
      if (!this.suppressMainHandSwapAnimation) {
         return swapScale;
      } else {
         if (swapScale >= 1.0F) {
            this.suppressMainHandSwapAnimation = false;
         }

         return 1.0F;
      }
   }
}
