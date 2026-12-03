package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sg.ec.combat.AntiCrystalModule;
import sg.ec.BotWorldContexts;
import sg.ec.DimasikClient;
import sg.ec.EntityRemovedEvent;
import sg.ec.render.HitEffectModule;
import sg.ec.ScriptManager;

@Mixin({ClientLevel.class})
public class ClientLevelEventHooksMixin {
   @Inject(
      method = {"setServerVerifiedBlockState"},
      at = {@At("RETURN")}
   )
   private void antiCrystalServerBlock(BlockPos position, BlockState state, int flags, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()) {
         DimasikClient client = DimasikClient.getInstance();
         if (client != null && client.getManagers() != null && client.getManagers().getModules() != null) {
            AntiCrystalModule module = client.getManagers().getModules().getAntiCrystal();
            if (module != null) {
               module.ш((ClientLevel)(Object)this, position, state);
            }
         }
      }
   }

   @Inject(
      method = {"setServerVerifiedBlockState"},
      at = {@At("HEAD")}
   )
   private void scriptServerBlock(BlockPos position, BlockState state, int flags, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()) {
         ScriptManager.onServerBlockUpdate((ClientLevel)(Object)this, position, state);
      }
   }

   @Inject(
      method = {"onChunkLoaded"},
      at = {@At("HEAD")}
   )
   private void scriptChunkLoaded(ChunkPos chunkPos, CallbackInfo callback) {
      ScriptManager.onChunkUnloaded((ClientLevel)(Object)this, chunkPos.x(), chunkPos.z());
   }

   @Inject(
      method = {"unload"},
      at = {@At("HEAD")}
   )
   private void scriptChunkUnloaded(LevelChunk chunk, CallbackInfo callback) {
      ChunkPos position = chunk.getPos();
      ScriptManager.onChunkUnloaded((ClientLevel)(Object)this, position.x(), position.z());
   }

   @Inject(
      method = {"removeEntity"},
      at = {@At("HEAD")}
   )
   private void onRemoveEntity(int entityId, RemovalReason reason, CallbackInfo callback) {
      if (!BotWorldContexts.isBackgroundContext()) {
         ClientLevel level = (ClientLevel)(Object)this;
         Entity entity = level.getEntity(entityId);
         if (entity != null) {
            DimasikClient.getInstance().getEventBus().post(new EntityRemovedEvent(entity));
         }
      }
   }

   @Inject(
      method = {"playLocalSound(DDDLnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FFZ)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hitEffectMuteVanillaAttack(
      double x, double y, double z, SoundEvent sound, SoundSource source, float volume, float pitch, boolean distanceDelay, CallbackInfo callback
   ) {
      if (BotWorldContexts.isBackgroundContext() || HitEffectModule.б(sound)) {
         callback.cancel();
      }
   }

   @Inject(
      method = {"playLocalSound(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void hitEffectMuteVanillaAttackFromEntity(Entity entity, SoundEvent sound, SoundSource source, float volume, float pitch, CallbackInfo callback) {
      if (BotWorldContexts.isBackgroundContext() || HitEffectModule.б(sound)) {
         callback.cancel();
      }
   }
}
