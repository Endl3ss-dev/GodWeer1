package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotWorldContexts;
import sg.ec.CanStartSprintingEvent;
import sg.ec.DirectionalInput;
import sg.ec.DimasikClient;
import sg.ec.ItemUseSlowdownEvent;
import sg.ec.ObservedMovementPackets;
import sg.ec.PlayerMoveEvent;
import sg.ec.PlayerSyncEvent;
import sg.ec.PlayerTickEvent;
import sg.ec.SprintStateEvent;
import sg.ec.SprintSyncEvent;

@Mixin({LocalPlayer.class})
public abstract class LocalPlayerMovementSyncMixin extends AbstractClientPlayer {
   @Final
   @Shadow
   public ClientPacketListener connection;
   @Shadow
   public ClientInput input;
   @Unique
   private PlayerSyncEvent eventSync;
   @Unique
   private ObservedMovementPackets.Snapshot dimasik$movementProbe;
   private static final String BLOCKS_OPTION = new String("Блоки");
   private static final double POSITION_MATCH_TOLERANCE_SQUARED = 1.0E-10;

   public LocalPlayerMovementSyncMixin(ClientLevel level, GameProfile profile) {
      super(level, profile);
   }

   @Shadow
   protected abstract void updateAutoJump(float var1, float var2);

   @ModifyExpressionValue(
      method = {"pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/projectile/ProjectileUtil;getEntityHitResult(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;D)Lnet/minecraft/world/phys/EntityHitResult;"
      )}
   )
   private static EntityHitResult filterCrosshairTarget(EntityHitResult hit) {
      if (hit == null) {
         return null;
      } else {
         boolean protectFriends = DimasikClient.getInstance().getManagers().getModules().getNoFriendDamage().isEnabled();
         boolean friend = DimasikClient.getInstance().getManagers().getFriends().containsName(hit.getEntity().getName().getString());
         if (protectFriends && friend) {
            return null;
         } else {
            boolean ignoreEntities = DimasikClient.getInstance().getManagers().getModules().getNoEntityTrace().isEnabled();
            return ignoreEntities ? null : hit;
         }
      }
   }

   @Inject(
      method = {"moveTowardsClosestSpace"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void pushOutOfBlocks(double x, double z, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()
         && DimasikClient.getInstance().getManagers().getModules().getNoPush().isEnabled()
         && DimasikClient.getInstance().getManagers().getModules().getNoPush().ignoredPushTypes.isSelected(BLOCKS_OPTION)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;tick()V"
      )}
   )
   public void tick(CallbackInfo callback) {
      DimasikClient.getInstance().getEventBus().post(new PlayerTickEvent());
   }

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   public void postTicks(CallbackInfo callback) {
      if (this.connection.hasClientLoaded()) {
         DimasikClient.getInstance().getEventBus().post(new PlayerTickEvent.Post());
      }
   }

   @Inject(
      method = {"move"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/AbstractClientPlayer;move(Lnet/minecraft/world/entity/MoverType;Lnet/minecraft/world/phys/Vec3;)V"
      )},
      cancellable = true
   )
   public void onMoveHook(MoverType type, Vec3 movement, CallbackInfo callback) {
      PlayerMoveEvent event = new PlayerMoveEvent(movement);
      DimasikClient.getInstance().getEventBus().post(event);
      double previousX = this.getX();
      double previousZ = this.getZ();
      super.move(type, event.isCancelled() ? Vec3.ZERO : event.getMovement());
      this.updateAutoJump((float)(this.getX() - previousX), (float)(this.getZ() - previousZ));
      callback.cancel();
   }

   @ModifyExpressionValue(
      method = {"modifyInput"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;itemUseSpeedMultiplier()F"
      )}
   )
   private float modifyItemSlowdown(float slowdown) {
      ItemUseSlowdownEvent event = new ItemUseSlowdownEvent();
      DimasikClient.getInstance().getEventBus().post(event);
      return event.isCancelled() ? 1.0F : slowdown;
   }

   @Inject(
      method = {"sendPosition"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void sendMovementPackets(CallbackInfo callback) {
      if (BotWorldContexts.isBackgroundContext()) {
         this.eventSync = null;
         this.dimasik$movementProbe = null;
      } else {
         LocalPlayer player = (LocalPlayer)(Object)this;
         this.dimasik$movementProbe = ObservedMovementPackets.ш(
            this.connection.getConnection(),
            player.getX(),
            player.getY(),
            player.getZ(),
            player.getYRot(),
            player.getXRot(),
            player.onGround(),
            player.horizontalCollision
         );
         this.eventSync = new PlayerSyncEvent(player.position(), player.getYRot(), player.getXRot(), player.onGround());
         DimasikClient.getInstance().getEventBus().post(this.eventSync);
         if (this.eventSync.isCancelled()) {
            callback.cancel();
         }
      }
   }

   @Redirect(
      method = {"sendPosition"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;position()Lnet/minecraft/world/phys/Vec3;"
      )}
   )
   private Vec3 redirectGetEntityPos(LocalPlayer player) {
      return this.eventSync != null ? this.eventSync.getPosition() : player.position();
   }

   @Inject(
      method = {"sendPosition"},
      at = {@At("RETURN")}
   )
   public void postMovementSync(CallbackInfo callback) {
      if (this.eventSync != null && !this.eventSync.isCancelled()) {
         PlayerSyncEvent.Post event = new PlayerSyncEvent.Post(
            this.eventSync.getPosition(), this.eventSync.getYaw(), this.eventSync.getPitch(), this.eventSync.isOnGround()
         );
         ObservedMovementPackets.Observation probeResult = ObservedMovementPackets.ш(this.dimasik$movementProbe);
         event.setConnectionOpen(probeResult.connectionOpen());
         event.setMovementObserved(probeResult.movementObserved());
         event.setPositionMatched(
            probeResult.positionKnown() && this.position().distanceToSqr(new Vec3(probeResult.x(), probeResult.y(), probeResult.z())) < 1.0E-10
         );
         DimasikClient.getInstance().getEventBus().post(event);
      }
   }

   @Redirect(
      method = {"sendPosition"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getYRot()F"
      )}
   )
   public float getYaw(LocalPlayer player) {
      return this.eventSync != null ? this.eventSync.getYaw() : player.getYRot();
   }

   @Redirect(
      method = {"sendPosition"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;getXRot()F"
      )}
   )
   public float getPitch(LocalPlayer player) {
      return this.eventSync != null ? this.eventSync.getPitch() : player.getXRot();
   }

   @Inject(
      method = {"sendPosition"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void cancelFreeCamMovementPackets(CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()
         && DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers().getModules().getFreeCam().ый()) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"sendIsSprintingIfNeeded"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void cancelFreeCamSprintPackets(CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()
         && DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers().getModules().getFreeCam().ый()) {
         callback.cancel();
      }
   }

   @ModifyExpressionValue(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;canStartSprinting()Z"
      )}
   )
   private boolean resolveSprintState(boolean canStart) {
      boolean resolved = CanStartSprintingEvent.INSTANCE.resolve(canStart, (LocalPlayer)(Object)this);

      // LiquidBounce MixinLocalPlayer.hookSprint0 (Source.MOVEMENT_TICK).
      SprintStateEvent event = new SprintStateEvent(new DirectionalInput(this.input), resolved, SprintStateEvent.Source.MOVEMENT_TICK);
      DimasikClient.getInstance().getEventBus().post(event);
      return event.getSprint();
   }

   // LiquidBounce MixinLocalPlayer.hookSprint1 (Source.MOVEMENT_TICK).
   @ModifyExpressionValue(
      method = {"aiStep"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Input;sprint()Z"
      )}
   )
   private boolean dimasik$hookInputSprint(boolean original) {
      SprintStateEvent event = new SprintStateEvent(new DirectionalInput(this.input), original, SprintStateEvent.Source.MOVEMENT_TICK);
      DimasikClient.getInstance().getEventBus().post(event);
      return event.getSprint();
   }

   // LiquidBounce MixinLocalPlayer.hookNetworkSprint (Source.NETWORK).
   @ModifyExpressionValue(
      method = {"sendIsSprintingIfNeeded"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;isSprinting()Z"
      )}
   )
   private boolean dimasik$hookNetworkSprint(boolean original) {
      SprintStateEvent event = new SprintStateEvent(new DirectionalInput(this.input), original, SprintStateEvent.Source.NETWORK);
      DimasikClient.getInstance().getEventBus().post(event);
      return event.getSprint();
   }

   @Inject(
      method = {"sendPosition", "tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;sendIsSprintingIfNeeded()V",
         shift = Shift.AFTER
      )}
   )
   private void onSprintSync(CallbackInfo callback) {
      DimasikClient.getInstance().getEventBus().post(new SprintSyncEvent());
   }

   @Inject(
      method = {"applyInput"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void cancelFreeCamInput(CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()
         && DimasikClient.getInstance() != null
         && DimasikClient.getInstance().getManagers().getModules().getFreeCam().ый()) {
         LocalPlayer player = (LocalPlayer)(Object)this;
         player.input.keyPresses = Input.EMPTY;
         player.xxa = 0.0F;
         player.zza = 0.0F;
         player.yya = 0.0F;
         player.setJumping(false);
         callback.cancel();
      }
   }
}
