package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.combat.AimbotModule;
import sg.ec.AttackEntityEvent;
import sg.ec.BlockChangeAnimationRenderer;
import sg.ec.BlockDamageEvent;
import sg.ec.BlockDestroyDelayEvent;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.misc.GuiFixRWModule;
import sg.ec.InteractionCheckEvent;
import sg.ec.PlayerAttackEvent;
import sg.ec.UseItemOnBlockEvent;

@Mixin({MultiPlayerGameMode.class})
public abstract class GameModeInteractionHooksMixin {
   @Shadow
   private int destroyDelay;
   private static final String BEFORE_ATTACK_EVENT = new String("player:before_attack");
   private static final String BEFORE_USE_ITEM_EVENT = new String("player:before_use_item");
   private static final String BEFORE_USE_BLOCK_EVENT = new String("player:before_use_block");
   private static final String BEFORE_BREAK_BLOCK_EVENT = new String("player:before_break_block");

   @WrapMethod(
      method = {"destroyBlock"}
   )
   private boolean dimas$animateDestruction(BlockPos position, Operation<Boolean> original) {
      Minecraft client = Minecraft.getInstance();
      ClientLevel level = client.level;
      BlockState previousState = level == null ? null : level.getBlockState(position);
      boolean destroyed = (Boolean)original.call(new Object[]{position});
      if (destroyed && previousState != null && level.getBlockState(position) != previousState) {
         BlockChangeAnimationRenderer.method_32(level, client.player, position, previousState, true);
      }

      return destroyed;
   }

   @Inject(
      method = {"handleContainerInput"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void guiFixDrop(int containerId, int slot, int button, ContainerInput input, Player player, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && DimasikClient.getInstance().getManagers().getModules().getGuiMove().method_34(button, input)) {
         callback.cancel();
      } else if (!BotWorldContexts.isBackgroundContext() && GuiFixRWModule.ж(containerId, slot, button, input)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"releaseUsingItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void deferBowRelease(Player player, CallbackInfo callback) {
      DimasikClient client = DimasikClient.getInstance();
      if (client != null && client.getManagers() != null && client.getManagers().getModules() != null) {
         AimbotModule aimbot = client.getManagers().getModules().getAimbot();
         if (aimbot != null && aimbot.т(player)) {
            callback.cancel();
         }
      }
   }

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onAttackBlock(BlockPos position, Direction direction, CallbackInfoReturnable<Boolean> callback) {
      Minecraft client = Minecraft.getInstance();
      if (client.level != null) {
         BlockDamageEvent event = new BlockDamageEvent(client.level.getBlockState(position), position, BlockDamageEvent.Phase.START, direction);
         DimasikClient.getInstance().getEventBus().post(event);
         if (event.isCancelled()) {
            callback.setReturnValue(false);
         }
      }
   }

   @Inject(
      method = {"attack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void attackEntity(Player player, Entity target, CallbackInfo callback) {
      try {
         if (player != null && target != null) {
            PlayerAttackEvent event = new PlayerAttackEvent(player, target);
            DimasikClient.getInstance().getEventBus().post(event);
            if (event.isCancelled()) {
               callback.cancel();
               return;
            }

            DimasikClient.getInstance().getEventBus().post(new AttackEntityEvent(player, target, AttackEntityEvent.Stage.PRE));
         }
      } catch (Exception var5) {
      }
   }

   @Inject(
      method = {"attack"},
      at = {@At("RETURN")}
   )
   public void attackEntityPost(Player player, Entity target, CallbackInfo callback) {
      try {
         if (player != null && target != null) {
            DimasikClient.getInstance().getEventBus().post(new AttackEntityEvent(player, target, AttackEntityEvent.Stage.POST));
         }
      } catch (Exception var5) {
      }
   }

   @Inject(
      method = {"useItemOn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void interactBlock(LocalPlayer player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> callback) {
      UseItemOnBlockEvent event = new UseItemOnBlockEvent(player, hand, hit);
      DimasikClient.getInstance().getEventBus().post(event);
      if (event.isCancelled()) {
         callback.setReturnValue(InteractionResult.SUCCESS);
      } else {
         ClientLevel level = Minecraft.getInstance().level;
         if (level != null && !player.isShiftKeyDown()) {
            this.dimas$checkNoInteract(InteractionCheckEvent.TargetType.fromBlock(level.getBlockState(hit.getBlockPos()).getBlock()), callback);
         }
      }
   }

   @Inject(
      method = {"interact"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void noInteractEntity(Player player, Entity target, EntityHitResult hit, InteractionHand hand, CallbackInfoReturnable<InteractionResult> callback) {
      if (!player.isShiftKeyDown()) {
         this.dimas$checkNoInteract(InteractionCheckEvent.TargetType.fromEntity(target), callback);
      }
   }

   @Unique
   private void dimas$checkNoInteract(InteractionCheckEvent.TargetType targetType, CallbackInfoReturnable<InteractionResult> callback) {
      if (targetType != null) {
         InteractionCheckEvent event = new InteractionCheckEvent(targetType);
         DimasikClient.getInstance().getEventBus().post(event);
         if (event.isCancelled()) {
            callback.setReturnValue(InteractionResult.PASS);
         }
      }
   }

   @Inject(
      method = {"continueDestroyBlock"},
      at = {@At("HEAD")}
   )
   private void updateBlockBreakingProgress(BlockPos position, Direction direction, CallbackInfoReturnable<Boolean> callback) {
      BlockDestroyDelayEvent event = new BlockDestroyDelayEvent(this.destroyDelay);
      DimasikClient.getInstance().getEventBus().post(event);
      if (event.shouldClearDelay()) {
         this.destroyDelay = 0;
      }
   }

   @Inject(
      method = {"attack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void beforeAttack(Player player, Entity target, CallbackInfo callback) {
      Object[] var10000 = new Object[]{target.getId(), target.getName().getString(), target.getX(), target.getY(), target.getZ()};
      Object scriptResult = null;
   }

   @Inject(
      method = {"useItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void beforeUseItem(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> callback) {
      Object[] var10000 = new Object[]{hand.name()};
      Object scriptResult = null;
   }

   @Inject(
      method = {"useItemOn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void beforeUseBlock(LocalPlayer player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<InteractionResult> callback) {
      BlockPos position = hit.getBlockPos();
      Object[] var10000 = new Object[]{position.getX(), position.getY(), position.getZ(), hit.getDirection().name(), hand.name()};
      Object scriptResult = null;
   }

   @Inject(
      method = {"startDestroyBlock"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void beforeBreakBlock(BlockPos position, Direction direction, CallbackInfoReturnable<Boolean> callback) {
      Object[] var10000 = new Object[]{position.getX(), position.getY(), position.getZ(), direction.name()};
      Object scriptResult = null;
   }
}
