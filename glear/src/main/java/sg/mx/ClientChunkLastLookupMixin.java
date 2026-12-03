package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ClientChunkCache.class})
public class ClientChunkLastLookupMixin {
   @Shadow
   @Final
   private LevelChunk emptyChunk;
   private LevelChunk lastChunk;

   @Inject(
      method = {"getChunk(IILnet/minecraft/world/level/chunk/status/ChunkStatus;Z)Lnet/minecraft/world/level/chunk/LevelChunk;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void fastGetChunk(int chunkX, int chunkZ, ChunkStatus status, boolean create, CallbackInfoReturnable<LevelChunk> result) {
      LevelChunk chunk = this.lastChunk;
      if (chunk != null && Minecraft.getInstance().isSameThread() && chunk.getPos().x() == chunkX && chunk.getPos().z() == chunkZ) {
         result.setReturnValue(chunk);
      }
   }

   @Inject(
      method = {"getChunk(IILnet/minecraft/world/level/chunk/status/ChunkStatus;Z)Lnet/minecraft/world/level/chunk/LevelChunk;"},
      at = {@At("RETURN")}
   )
   private void storeChunk(int chunkX, int chunkZ, ChunkStatus status, boolean create, CallbackInfoReturnable<LevelChunk> result) {
      if (Minecraft.getInstance().isSameThread()) {
         LevelChunk chunk = (LevelChunk)result.getReturnValue();
         if (chunk != null && chunk != this.emptyChunk) {
            this.lastChunk = chunk;
         }
      }
   }

   @Inject(
      method = {"drop", "updateViewCenter", "updateViewRadius"},
      at = {@At("HEAD")}
   )
   private void invalidate(CallbackInfo callback) {
      this.lastChunk = null;
   }

   @Inject(
      method = {"replaceWithPacketData"},
      at = {@At("HEAD")}
   )
   private void invalidateReplace(CallbackInfoReturnable<LevelChunk> result) {
      this.lastChunk = null;
   }
}
