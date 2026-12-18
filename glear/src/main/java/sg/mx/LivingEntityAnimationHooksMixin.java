package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.BotWorldContexts;
import sg.ec.ClientProtocolVersion;
import sg.ec.DimasikClient;
import sg.ec.GlidingVelocityEvent;
import sg.ec.HandSwingDurationEvent;
import sg.ec.HoldMyItemsIntegration;
import sg.ec.ItemScriptRegistry;
import sg.ec.LivingEntityTravelEvent;
import sg.ec.LivingHandAnimationState;
import sg.ec.PlayerAfterJumpEvent;
import sg.ec.PlayerJumpEvent;
import sg.ec.SprintStartEvent;
import sg.ec.VisualEffectEvent;
import sg.ec.VisualEffectQueries;

@Mixin({LivingEntity.class})
public abstract class LivingEntityAnimationHooksMixin implements LivingHandAnimationState {
   @Shadow
   private InteractionHand swingingArm;
   @Unique
   private boolean hmiInteractOffhand;
   @Unique
   private boolean hmiInteractMainHand;
   @Unique
   private boolean hmiBlockBreaking;
   @Unique
   private int hmiMainSwingCount;
   @Unique
   private boolean hmiSwingMHand;
   @Unique
   private boolean hmiSwingOHand;
   @Unique
   private int hmiMainHandSwingTicks;
   @Unique
   private int hmiOffHandSwingTicks;
   @Unique
   private boolean hmiMainHandSwinging;
   @Unique
   private boolean hmiOffHandSwinging;
   @Unique
   private float hmiMainHandSwingProgress;
   @Unique
   private float hmiLastMainHandSwingProgress;
   @Unique
   private float hmiOffHandSwingProgress;
   @Unique
   private float hmiLastOffHandSwingProgress;
   @Unique
   private float fixedMaxHp = 1.0F;
   private static final double ЩьЮ = 3.0;

   // LiquidBounce MixinLivingEntity.hookJumpEvent/hookJumpYaw/hookAfterJumpEvent:
   // post PlayerJumpEvent(motion, yaw) before the jump, let listeners adjust the values
   // vanilla reads (or cancel the jump), then fire PlayerAfterJumpEvent on RETURN.
   @Unique
   private PlayerJumpEvent jumpEvent;

   @Shadow
   public abstract float getJumpPower();

   @Inject(
      method = {"jumpFromGround"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onLocalJump(CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && (Object)this == Minecraft.getInstance().player && DimasikClient.getInstance() != null) {
         this.jumpEvent = new PlayerJumpEvent(this.getJumpPower(), ((LivingEntity)(Object)this).getYRot());
         DimasikClient.getInstance().getEventBus().post(this.jumpEvent);
         if (this.jumpEvent.isCancelled()) {
            callback.cancel();
         }
      }
   }

   @ModifyExpressionValue(
      method = {"jumpFromGround"},
      at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getJumpPower()F")}
   )
   private float dimasik$hookJumpPower(float original) {
      return this.jumpEvent == null ? original : this.jumpEvent.getMotion();
   }

   @ModifyExpressionValue(
      method = {"jumpFromGround"},
      at = {@At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;getYRot()F")}
   )
   private float dimasik$hookJumpYaw(float original) {
      return this.jumpEvent == null ? original : this.jumpEvent.getYaw();
   }

   @Inject(
      method = {"jumpFromGround"},
      at = {@At("RETURN")}
   )
   private void onLocalJumpReturn(CallbackInfo callback) {
      this.jumpEvent = null;

      if (!BotWorldContexts.isBackgroundContext() && (Object)this == Minecraft.getInstance().player && DimasikClient.getInstance() != null) {
         DimasikClient.getInstance().getEventBus().post(new PlayerAfterJumpEvent());
      }
   }

   @Shadow
   public abstract float getMaxHealth();

   @Override
   public InteractionHand dimasik$getSwingingArm() {
      return this.swingingArm;
   }

   @ModifyReturnValue(
      method = {"isCurrentlyGlowing"},
      at = {@At("RETURN")}
   )
   private boolean removePlayerGlowing(boolean glowing) {
      return glowing && !VisualEffectQueries.isSuppressed(VisualEffectEvent.Type.GLOWING);
   }

   @Inject(
      method = {"getCurrentSwingDuration"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onGetHandSwingDuration(CallbackInfoReturnable<Integer> result) {
      if (!BotWorldContexts.isBackgroundContext()) {
         HandSwingDurationEvent event = new HandSwingDurationEvent(this.swingingArm, (Integer)result.getReturnValue());
         DimasikClient.getInstance().getEventBus().post(event);
         if (event.isCancelled()) {
            int duration = event.getDuration();
            result.setReturnValue(Math.max(1, 25 - duration * 2));
         }
      }
   }

   @ModifyReturnValue(
      method = {"updateFallFlyingMovement"},
      at = {@At("RETURN")}
   )
   private Vec3 onCalcGlidingVelocity(Vec3 velocity) {
      if (BotWorldContexts.isBackgroundContext()) {
         return velocity;
      } else if ((Object)this instanceof LocalPlayer) {
         GlidingVelocityEvent event = new GlidingVelocityEvent(velocity);
         DimasikClient.getInstance().getEventBus().post(event);
         return event.getVelocity();
      } else {
         return velocity;
      }
   }

   @Redirect(
      method = {"travelInWater"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;getAttributeValue(Lnet/minecraft/core/Holder;)D"
      )}
   )
   private double applyLegacyWaterMovement(LivingEntity entity, Holder<Attribute> attribute) {
      double value = entity.getAttributeValue(attribute);
      ProtocolVersion protocol = ClientProtocolVersion.getTargetVersion();
      if (!attribute.is(Attributes.WATER_MOVEMENT_EFFICIENCY) || protocol == null || !protocol.olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         return value;
      } else if (entity != Minecraft.getInstance().player) {
         return value;
      } else {
         ItemStack boots = entity.getItemBySlot(EquipmentSlot.FEET);
         if (boots.isEmpty()) {
            return value;
         } else {
            Holder depthStrider = entity.level().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.DEPTH_STRIDER);
            int enchantmentLevel = Math.min(3, EnchantmentHelper.getItemEnchantmentLevel(depthStrider, boots));
            return enchantmentLevel <= 0 ? value : Math.min(value, (double)Math.min(3, enchantmentLevel) / 3.0);
         }
      }
   }

   @Inject(
      method = {"baseTick"},
      at = {@At("HEAD")}
   )
   private void hmiTick(CallbackInfo callback) {
      if (HoldMyItemsIntegration.isEnabled()) {
         LivingEntity entity = (LivingEntity)(Object)this;
         this.hmiLastOffHandSwingProgress = this.hmiOffHandSwingProgress;
         this.hmiLastMainHandSwingProgress = this.hmiMainHandSwingProgress;
         int mainHandDuration = ItemScriptRegistry.itemSwingSpeed.getOrDefault(entity.getMainHandItem().getItem().toString(), 10);
         if (this.hmiMainHandSwinging) {
            this.hmiMainHandSwingTicks++;
            if (this.hmiMainHandSwingTicks >= mainHandDuration) {
               this.hmiMainHandSwingTicks = 0;
               this.hmiMainHandSwinging = false;
            }
         } else {
            if (this.hmiInteractMainHand) {
               this.hmiInteractMainHand = false;
            }

            if (this.hmiBlockBreaking) {
               this.hmiBlockBreaking = false;
            }

            this.hmiMainHandSwingTicks = 0;
         }

         this.hmiMainHandSwingProgress = (float)this.hmiMainHandSwingTicks / (float)mainHandDuration;
         int offHandDuration = ItemScriptRegistry.itemSwingSpeed.getOrDefault(entity.getOffhandItem().getItem().toString(), 10);
         if (this.hmiOffHandSwinging) {
            this.hmiOffHandSwingTicks++;
            if (this.hmiOffHandSwingTicks >= offHandDuration) {
               this.hmiOffHandSwingTicks = 0;
               this.hmiOffHandSwinging = false;
            }
         } else {
            if (this.hmiInteractOffhand) {
               this.hmiInteractOffhand = false;
            }

            this.hmiOffHandSwingTicks = 0;
         }

         this.hmiOffHandSwingProgress = (float)this.hmiOffHandSwingTicks / (float)offHandDuration;
      }
   }

   @Inject(
      method = {"swing(Lnet/minecraft/world/InteractionHand;Z)V"},
      at = {@At("HEAD")}
   )
   private void hmiSwingHand(InteractionHand hand, boolean fromServer, CallbackInfo callback) {
      if (HoldMyItemsIntegration.isEnabled()) {
         LivingEntity entity = (LivingEntity)(Object)this;
         if (hand == InteractionHand.OFF_HAND) {
            int offHandDuration = ItemScriptRegistry.itemSwingSpeed.getOrDefault(entity.getOffhandItem().getItem().toString(), 10);
            if (!this.hmiOffHandSwinging || this.hmiOffHandSwingTicks >= offHandDuration / 2 || this.hmiOffHandSwingTicks < 0) {
               this.hmiOffHandSwingTicks = -1;
               this.hmiOffHandSwinging = true;
            }
         } else {
            int mainHandDuration = ItemScriptRegistry.itemSwingSpeed.getOrDefault(entity.getMainHandItem().getItem().toString(), 10);
            if (!this.hmiMainHandSwinging || this.hmiMainHandSwingTicks >= mainHandDuration / 2 || this.hmiMainHandSwingTicks < 0) {
               this.hmiMainHandSwingTicks = -1;
               this.hmiMainHandSwinging = true;
               if (Minecraft.getInstance().gameMode.isDestroying()) {
                  this.hmiBlockBreaking = true;
               }
            }
         }
      }
   }

   @Override
   public float hMI5_0$getMainHandSwingProgress(float partialTick) {
      float progressDelta = this.hmiMainHandSwingProgress - this.hmiLastMainHandSwingProgress;
      if (progressDelta < 0.0F) {
         progressDelta++;
      }

      return this.hmiLastMainHandSwingProgress + progressDelta * partialTick;
   }

   @Override
   public float hMI5_0$getOffHandSwingProgress(float partialTick) {
      float progressDelta = this.hmiOffHandSwingProgress - this.hmiLastOffHandSwingProgress;
      if (progressDelta < 0.0F) {
         progressDelta++;
      }

      return this.hmiLastOffHandSwingProgress + progressDelta * partialTick;
   }

   @Override
   public boolean hMI5_0$getMHandEvent() {
      return this.hmiSwingMHand;
   }

   @Override
   public boolean hMI5_0$getOHandEvent() {
      return this.hmiSwingOHand;
   }

   @Override
   public boolean hMI5_0$getMInteract() {
      return this.hmiInteractMainHand;
   }

   @Override
   public boolean hMI5_0$getOInteract() {
      return this.hmiInteractOffhand;
   }

   @Override
   public boolean hMI5_0$getBlockBreak() {
      return this.hmiBlockBreaking;
   }

   @Override
   public int hMI5_0$getSwingCount() {
      return this.hmiMainSwingCount;
   }

   @Override
   public void hMI5_0$resetOffHandSwing(boolean interacting) {
      this.hmiOffHandSwingTicks = 0;
      this.hmiOffHandSwinging = true;
      this.hmiSwingOHand = !this.hmiSwingOHand;
      this.hmiInteractOffhand = interacting;
   }

   @Override
   public void hMI5_0$resetMainHandSwing(boolean interacting) {
      this.hmiMainHandSwingTicks = 0;
      this.hmiMainHandSwinging = true;
      this.hmiSwingMHand = !this.hmiSwingMHand;
      this.hmiMainSwingCount++;
      this.hmiInteractMainHand = interacting;
      if (Minecraft.getInstance().gameMode.isDestroying()) {
         this.hmiBlockBreaking = true;
      }
   }

   @Inject(
      method = {"travel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hookTravel(Vec3 movement, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()) {
         LivingEntity entity = (LivingEntity)(Object)this;
         LivingEntityTravelEvent event = new LivingEntityTravelEvent(entity);
         DimasikClient.getInstance().getEventBus().post(event);
         if (event.isCancelled()) {
            callback.cancel();
         }
      }
   }

   @Inject(
      method = {"setSprinting"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onSetSprinting(boolean sprinting, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()) {
         SprintStartEvent.INSTANCE.dispatch((LivingEntity)(Object)this, sprinting, callback);
      }
   }

   @Inject(
      method = {"getHealth"},
      at = {@At("HEAD")}
   )
   private void getHealths(CallbackInfoReturnable<Float> result) {
      this.fixedMaxHp = this.getMaxHealth();
   }

   @Override
   public float dimasik_26_2_main$getFixedMaxHp() {
      return this.fixedMaxHp;
   }
}
