package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.concurrent.CompletableFuture;
import net.minecraft.SharedConstants;
import net.minecraft.client.GameLoadCookie;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.NarratorStatus;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.LoadingOverlay;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import sg.ec.BlockDamageEvent;
import sg.ec.BotWorldContexts;
import sg.ec.BuildInfoFormatter;
import sg.ec.ClientWorldTickEvent;
import sg.ec.combat.CrystalAuraModule;
import sg.ec.DimasikClient;
import sg.ec.FilteredBlockRaycast;
import sg.ec.FixedRateFrameDispatcher;
import sg.ec.Frame240HzEvent;
import sg.ec.Frame40HzEvent;
import sg.ec.Frame60HzEvent;
import sg.ec.misc.FreeCamModule;
import sg.ec.HoldMyItemsIntegration;
import sg.ec.LivingHandAnimationState;
import sg.ec.misc.NukerModule;
import sg.ec.misc.OpenWallsModule;
import sg.ec.misc.PvpSafeModule;
import sg.ec.RenderFrameStartEvent;
import sg.ec.RenderResourceLifecycle;
import sg.ec.RuntimeBrandHider;
import sg.ec.ScriptManager;
import sg.ec.StartItemUseEvent;
import sg.ec.UnhookState;

@Mixin({Minecraft.class})
public class MinecraftClientLifecycleHooksMixin {
   @Unique
   private final FixedRateFrameDispatcher frame$40 = new FixedRateFrameDispatcher(false);
   @Unique
   private final FixedRateFrameDispatcher frame$60 = new FixedRateFrameDispatcher(false);
   @Unique
   private final FixedRateFrameDispatcher frame$240 = new FixedRateFrameDispatcher(false);
   @Shadow
   @Nullable
   public ClientLevel level;
   @Shadow
   public Gui gui;
   @Shadow
   private int rightClickDelay;

   @WrapOperation(
      method = {"pick(F)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;raycastHitResult(FLnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/HitResult;"
      )}
   )
   private HitResult freeCamBlockPick(LocalPlayer player, float partialTick, Entity camera, Operation<HitResult> original) {
      if (!BotWorldContexts.isBackgroundContext()) {
         FreeCamModule freeCam = DimasikClient.getInstance().getManagers().getModules().getFreeCam();
         if (freeCam.ыЗ()) {
            return freeCam.Ю(partialTick);
         }
      }

      return (HitResult)original.call(new Object[]{player, partialTick, camera});
   }

   @Inject(
      method = {"updateTitle"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void dimasik$customWindowTitle(CallbackInfo callback) {
      if (UnhookState.诶Б()) {
         Minecraft.getInstance().getWindow().setTitle("Minecraft " + SharedConstants.getCurrentVersion().name());
      } else {
         Minecraft.getInstance().getWindow().setTitle("cracked by t.me/readysrs");
      }

      callback.cancel();
   }

   @Inject(
      method = {"reloadResourcePacks(ZLnet/minecraft/client/GameLoadCookie;)Ljava/util/concurrent/CompletableFuture;"},
      at = {@At("HEAD")}
   )
   private void dimasik$revealModForResourceReload(boolean force, GameLoadCookie cookie, CallbackInfoReturnable<CompletableFuture<Void>> callback) {
      RuntimeBrandHider unhook = dimasik$unhookManager();
      if (unhook != null) {
         unhook.гщ();
      }
   }

   @Inject(
      method = {"reloadResourcePacks(ZLnet/minecraft/client/GameLoadCookie;)Ljava/util/concurrent/CompletableFuture;"},
      at = {@At("RETURN")}
   )
   private void dimasik$concealModAfterResourceReload(boolean force, GameLoadCookie cookie, CallbackInfoReturnable<CompletableFuture<Void>> callback) {
      RuntimeBrandHider unhook = dimasik$unhookManager();
      if (unhook != null) {
         CompletableFuture reload = (CompletableFuture)callback.getReturnValue();
         if (reload == null) {
            unhook.гы();
         } else {
            reload.whenComplete((var1x, var2x) -> Minecraft.getInstance().execute(unhook::гы));
         }
      }
   }

   @Unique
   private static RuntimeBrandHider dimasik$unhookManager() {
      DimasikClient client = DimasikClient.getInstance();
      return client != null && client.getManagers() != null ? client.getManagers().method_445__L5T1QCCjVKEnCU1H_1uf0v18() : null;
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void tick(CallbackInfo callback) {
      Minecraft client = (Minecraft)(Object)this;
      if (client.options != null && client.options.narrator().get() != NarratorStatus.OFF) {
         client.options.narrator().set(NarratorStatus.OFF);
      }

      if (this.gui.overlay() instanceof LoadingOverlay overlay && !UnhookState.诶Б()) {
         overlay.tick();
         callback.cancel();
         return;
      }

      if (client.player != null && client.level != null) {
         DimasikClient.getInstance().getEventBus().post(new ClientWorldTickEvent());
      }
   }

   @Inject(
      method = {"runTick"},
      at = {@At("HEAD")}
   )
   private void render(boolean renderLevel, CallbackInfo callback) {
      BuildInfoFormatter.ъ((Minecraft)(Object)this);
      if (Minecraft.getInstance().player != null) {
         this.frame$40.dispatch(40, () -> DimasikClient.getInstance().getEventBus().post(new Frame40HzEvent()));
         this.frame$60.dispatch(60, () -> DimasikClient.getInstance().getEventBus().post(new Frame60HzEvent()));
         this.frame$240.dispatch(240, () -> DimasikClient.getInstance().getEventBus().post(new Frame240HzEvent()));
      }
   }

   @ModifyExpressionValue(
      method = {"renderFrame"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/Util;getNanos()J"
      )}
   )
   private long startRender(long nanos) {
      DimasikClient.getInstance().getEventBus().post(new RenderFrameStartEvent());
      return nanos;
   }

   @WrapOperation(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;useItemOn(Lnet/minecraft/client/player/LocalPlayer;Lnet/minecraft/world/InteractionHand;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;"
      )}
   )
   private InteractionResult openWallsInteract(
      MultiPlayerGameMode gameMode, LocalPlayer player, InteractionHand hand, BlockHitResult hit, Operation<InteractionResult> original
   ) {
      FreeCamModule freeCam = DimasikClient.getInstance().getManagers().getModules().getFreeCam();
      if (freeCam.ыЗ()) {
         return (InteractionResult)original.call(new Object[]{gameMode, player, hand, hit});
      } else {
         OpenWallsModule openWalls = DimasikClient.getInstance().getManagers().getModules().getOpenWalls();
         if (openWalls.isEnabled() && !player.getItemInHand(hand).is(Items.EXPERIENCE_BOTTLE)) {
            BlockHitResult replacementHit = FilteredBlockRaycast.trace(
               player, player.blockInteractionRange(), var1x -> openWalls.getInteractableBlockTypes().stream().anyMatch(var1xxx -> var1xxx.isInstance(var1x))
            );
            if (replacementHit.getType() == Type.BLOCK) {
               InteractionResult result = (InteractionResult)original.call(new Object[]{gameMode, player, hand, replacementHit});
               return InteractionResult.SUCCESS;
            } else {
               return (InteractionResult)original.call(new Object[]{gameMode, player, hand, hit});
            }
         } else {
            return (InteractionResult)original.call(new Object[]{gameMode, player, hand, hit});
         }
      }
   }

   @Inject(
      method = {"continueAttack"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void retainCrystalMining(boolean attacking, CallbackInfo callback) {
      if (ScriptManager.shouldRetainScriptMining(attacking)) {
         callback.cancel();
      } else {
         CrystalAuraModule crystalAura = DimasikClient.getInstance().getManagers().getModules().getCrystalAura();
         if (crystalAura != null && crystalAura.у西()) {
            callback.cancel();
         }

         NukerModule nuker = DimasikClient.getInstance().getManagers().getModules().getNuker();
         if (nuker != null && nuker.ЗН()) {
            callback.cancel();
         }
      }
   }

   @Redirect(
      method = {"continueAttack"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/MultiPlayerGameMode;continueDestroyBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/core/Direction;)Z"
      )}
   )
   private boolean hookBlockDamage(MultiPlayerGameMode gameMode, BlockPos position, Direction direction) {
      BlockState state = this.level.getBlockState(position);
      BlockDamageEvent event = new BlockDamageEvent(state, position, BlockDamageEvent.Phase.START, direction);
      DimasikClient.getInstance().getEventBus().post(event);
      if (event.isCancelled()) {
         return false;
      } else {
         boolean result = gameMode.continueDestroyBlock(position, direction);
         DimasikClient.getInstance().getEventBus().post(new BlockDamageEvent(state, position, BlockDamageEvent.Phase.STOP, direction));
         return result;
      }
   }

   @WrapOperation(
      method = {"handleKeybinds"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/KeyMapping;consumeClick()Z"
      )}
   )
   private boolean filterFreeCamPerspectiveClick(KeyMapping key, Operation<Boolean> original) {
      boolean clicked = (Boolean)original.call(new Object[]{key});
      return key == ((Minecraft)(Object)this).options.keyTogglePerspective
            && DimasikClient.getInstance() != null
            && DimasikClient.getInstance().getManagers().getModules().getFreeCam().isEnabled()
         ? false
         : clicked;
   }

   @Inject(
      method = {"startAttack"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;swing(Lnet/minecraft/world/InteractionHand;)V"
      )}
   )
   private void hmiAttackSwing(CallbackInfoReturnable<Boolean> var1) {
      Minecraft var2 = (Minecraft)(Object)this;
      if (HoldMyItemsIntegration.isEnabled() && var2.player instanceof LivingHandAnimationState var3) {
         var3.hMI5_0$resetMainHandSwing(false);
      }
   }

   @Redirect(
      method = {"startUseItem"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;swing(Lnet/minecraft/world/InteractionHand;)V"
      )}
   )
   private void hmiUseSwing(LocalPlayer player, InteractionHand hand) {
      if (HoldMyItemsIntegration.isEnabled() && player instanceof LivingHandAnimationState animation) {
         if (hand == InteractionHand.MAIN_HAND) {
            animation.hMI5_0$resetMainHandSwing(true);
         } else {
            animation.hMI5_0$resetOffHandSwing(true);
         }
      }

      player.swing(hand);
   }

   @Inject(
      method = {"startUseItem"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onUseItem(CallbackInfo callback) {
      StartItemUseEvent event = new StartItemUseEvent();
      DimasikClient.getInstance().getEventBus().post(event);
      if (event.isCancelled()) {
         this.rightClickDelay = 4;
         callback.cancel();
      }
   }

   @Inject(
      method = {"disconnectWithProgressScreen()V", "disconnectWithSavingScreen()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void blockPvpDisconnect(CallbackInfo callback) {
      if (PvpSafeModule.method_42b__boolean()) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"disconnectWithProgressScreen(Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void blockPvpTransferDisconnect(boolean transferring, CallbackInfo callback) {
      if (PvpSafeModule.method_42b__boolean()) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"disconnectWithProgressScreen()V", "disconnectWithSavingScreen()V", "disconnectWithProgressScreen(Z)V"},
      at = {@At("RETURN")}
   )
   private void resetWorldRenderResources(CallbackInfo callback) {
      if (!callback.isCancelled()) {
         RenderResourceLifecycle.reset();
      }
   }
}
