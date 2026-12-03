package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Optional;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityPositionSyncPacket;
import net.minecraft.network.protocol.game.ClientboundMoveEntityPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InterpolationHandler;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.EntityAddedEvent;
import sg.ec.movement.NoPushModule;
import sg.ec.PearlTeleportCameraSmoother;
import sg.ec.PlayerPositionCorrectionEvent;
import sg.ec.ResolvedEntityTransform;
import sg.ec.ScriptManager;
import sg.ec.movement.SpearFlightModule;

@Mixin({ClientPacketListener.class})
public class ClientPacketEntityHooksMixin {
   @Shadow
   private ClientLevel level;
   private static final String Зяк = new String("Удочка");

   @ModifyExpressionValue(
      method = {"handleExplosion"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/game/ClientboundExplodePacket;playerKnockback()Ljava/util/Optional;"
      )}
   )
   private Optional<Vec3> velocityExplosionKnockback(Optional<Vec3> knockback) {
      DimasikClient client = DimasikClient.getInstance();
      return client != null && client.getManagers() != null && client.getManagers().getModules().getVelocity().shouldCancelCrystalKnockback()
         ? Optional.empty()
         : knockback;
   }

   @Inject(
      method = {"handleSetEntityMotion"},
      at = {@At("TAIL")}
   )
   private void spearFlightVelocity(ClientboundSetEntityMotionPacket packet, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()) {
         SpearFlightModule.й((ClientPacketListener)(Object)this, packet.id());
      }

      if (!BotWorldContexts.isBackgroundContext() && Minecraft.getInstance().player != null && packet.id() == Minecraft.getInstance().player.getId()) {
         DimasikClient.getInstance().getManagers().getModules().getSpeed().шУ();
      }
   }

   @Inject(
      method = {"handleContainerContent"},
      at = {@At("TAIL")}
   )
   private void scriptContainerContents(ClientboundContainerSetContentPacket packet, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext() && this.level == Minecraft.getInstance().level) {
         ScriptManager.onContainerContentsReceived(packet.containerId());
      }
   }

   @Inject(
      method = {"handleEntityEvent(Lnet/minecraft/network/protocol/game/ClientboundEntityEventPacket;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void cancelFishingPull(ClientboundEntityEventPacket packet, CallbackInfo callback) {
      Minecraft client = Minecraft.getInstance();
      if (client.level != null && client.player != null) {
         NoPushModule module = DimasikClient.getInstance().getManagers().getModules().getNoPush();
         if (module.isEnabled() && module.ignoredPushTypes.isSelected(Зяк) && packet.getEventId() == 31) {
            Entity entity = packet.getEntity(client.level);
            if (entity instanceof FishingHook) {
               callback.cancel();
            }
         }
      }
   }

   @Inject(
      method = {"handleMoveEntity"},
      at = {@At("TAIL")}
   )
   private void onEntity(ClientboundMoveEntityPacket packet, CallbackInfo callback) {
      Entity entity = packet.getEntity(this.level);
      if (entity != null) {
         InterpolationHandler interpolation = entity.getInterpolation();
         float yaw = packet.hasRotation() ? packet.getYRot() : (interpolation != null ? interpolation.yRot() : entity.getYRot());
         float pitch = packet.hasRotation() ? packet.getXRot() : (interpolation != null ? interpolation.xRot() : entity.getXRot());
         ((ResolvedEntityTransform)entity).setResolvedYaw(yaw);
         ((ResolvedEntityTransform)entity).setResolvedPitch(pitch);
         if (entity instanceof Player) {
            Vec3 position = interpolation != null ? interpolation.position() : entity.position();
            ((ResolvedEntityTransform)entity).setResolvedPos(position);
         }
      }
   }

   @Inject(
      method = {"handleEntityPositionSync"},
      at = {@At("TAIL")}
   )
   private void onEntityPositionSync(ClientboundEntityPositionSyncPacket packet, CallbackInfo callback) {
      Entity entity = this.level.getEntity(packet.id());
      if (entity != null) {
         float yaw = packet.values().yRot();
         float pitch = packet.values().xRot();
         if (entity instanceof Player) {
            Vec3 position = packet.values().position();
            ((ResolvedEntityTransform)entity).setResolvedPos(position);
            ((ResolvedEntityTransform)entity).setResolvedYaw(yaw);
            ((ResolvedEntityTransform)entity).setResolvedPitch(pitch);
         }
      }
   }

   @WrapOperation(
      method = {"handleMovePlayer"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientPacketListener;setValuesFromPositionPacket(Lnet/minecraft/world/entity/PositionMoveRotation;Ljava/util/Set;Lnet/minecraft/world/entity/Entity;Z)Z"
      )}
   )
   private boolean animatePearlTeleport(PositionMoveRotation values, Set<Relative> relatives, Entity entity, boolean onGround, Operation<Boolean> original) {
      Vec3 previousPosition = entity.position();
      boolean applied = (Boolean)original.call(new Object[]{values, relatives, entity, onGround});
      if (entity == Minecraft.getInstance().player) {
         PearlTeleportCameraSmoother.onPositionChanged(previousPosition, entity.position());
      }

      return applied;
   }

   @Inject(
      method = {"handleAddEntity"},
      at = {@At("TAIL")}
   )
   private void onAddEntity(ClientboundAddEntityPacket packet, CallbackInfo callback) {
      if (this.level != null && !BotWorldContexts.isBackgroundContext()) {
         Entity entity = this.level.getEntity(packet.getId());
         if (entity != null) {
            DimasikClient.getInstance().getEventBus().post(new EntityAddedEvent(entity));
         }
      }
   }

   @Inject(
      method = {"handleSoundEvent"},
      at = {@At("TAIL")}
   )
   private void confirmPearlTeleport(ClientboundSoundPacket packet, CallbackInfo callback) {
      if (packet.getSound().value() == SoundEvents.PLAYER_TELEPORT) {
         PearlTeleportCameraSmoother.onPositionConfirmed(new Vec3(packet.getX(), packet.getY(), packet.getZ()));
      }
   }

   @Inject(
      method = {"handleMovePlayer"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/player/Player;getY()D"
      )}
   )
   private void onPlayerPositionLook(ClientboundPlayerPositionPacket packet, CallbackInfo callback) {
      PlayerPositionCorrectionEvent event = new PlayerPositionCorrectionEvent();
      DimasikClient.getInstance().getEventBus().post(event);
   }
}
