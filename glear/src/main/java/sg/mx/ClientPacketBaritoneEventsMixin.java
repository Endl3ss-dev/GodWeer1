package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;



import baritone.Baritone;
import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.event.events.BlockChangeEvent;
import baritone.api.event.events.ChatEvent;
import baritone.api.event.events.ChunkEvent;
import baritone.api.event.events.type.EventState;
import baritone.api.utils.Pair;
import baritone.cache.CachedChunk;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.CommonListenerCookie;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundForgetLevelChunkPacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPacketListener.class})
public abstract class ClientPacketBaritoneEventsMixin extends ClientCommonPacketListenerImpl {
   protected ClientPacketBaritoneEventsMixin(Minecraft client, Connection connection, CommonListenerCookie cookie) {
      super(client, connection, cookie);
   }

   @Inject(
      method = {"sendChat(Ljava/lang/String;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void sendChatMessage(String message, CallbackInfo callback) {
      ChatEvent event = new ChatEvent(message);
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForPlayer(this.minecraft.player);
      if (baritone != null) {
         baritone.getGameEventHandler().onSendChatMessage(event);
         if (event.isCancelled()) {
            callback.cancel();
         }
      }
   }

   @Inject(
      method = {"handleLevelChunkWithLight"},
      at = {@At("RETURN")}
   )
   private void postHandleChunkData(ClientboundLevelChunkWithLightPacket packet, CallbackInfo callback) {
      for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
         LocalPlayer player = baritone.getPlayerContext().player();
         if (player != null && player.connection == (ClientPacketListener)(Object)this) {
            baritone.getGameEventHandler()
               .onChunkEvent(
                  new ChunkEvent(
                     EventState.POST, !packet.isSkippable() ? ChunkEvent.Type.POPULATE_FULL : ChunkEvent.Type.POPULATE_PARTIAL, packet.getX(), packet.getZ()
                  )
               );
         }
      }
   }

   @Inject(
      method = {"handleForgetLevelChunk"},
      at = {@At("HEAD")}
   )
   private void preChunkUnload(ClientboundForgetLevelChunkPacket packet, CallbackInfo callback) {
      for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
         LocalPlayer player = baritone.getPlayerContext().player();
         if (player != null && player.connection == (ClientPacketListener)(Object)this) {
            baritone.getGameEventHandler().onChunkEvent(new ChunkEvent(EventState.PRE, ChunkEvent.Type.UNLOAD, packet.pos().x(), packet.pos().z()));
         }
      }
   }

   @Inject(
      method = {"handleForgetLevelChunk"},
      at = {@At("RETURN")}
   )
   private void postChunkUnload(ClientboundForgetLevelChunkPacket packet, CallbackInfo callback) {
      for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
         LocalPlayer player = baritone.getPlayerContext().player();
         if (player != null && player.connection == (ClientPacketListener)(Object)this) {
            baritone.getGameEventHandler().onChunkEvent(new ChunkEvent(EventState.POST, ChunkEvent.Type.UNLOAD, packet.pos().x(), packet.pos().z()));
         }
      }
   }

   @Inject(
      method = {"handleBlockUpdate"},
      at = {@At("RETURN")}
   )
   private void postHandleBlockChange(ClientboundBlockUpdatePacket packet, CallbackInfo callback) {
      if (Baritone.settings().repackOnAnyBlockChange.value && CachedChunk.BLOCKS_TO_KEEP_TRACK_OF.contains(packet.getBlockState().getBlock())) {
         for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
            LocalPlayer player = baritone.getPlayerContext().player();
            if (player != null && player.connection == (ClientPacketListener)(Object)this) {
               baritone.getGameEventHandler()
                  .onChunkEvent(new ChunkEvent(EventState.POST, ChunkEvent.Type.POPULATE_FULL, packet.getPos().getX() >> 4, packet.getPos().getZ() >> 4));
            }
         }
      }
   }

   @Inject(
      method = {"handleChunkBlocksUpdate"},
      at = {@At("RETURN")}
   )
   private void postHandleMultiBlockChange(ClientboundSectionBlocksUpdatePacket packet, CallbackInfo callback) {
      IBaritone baritone = BaritoneAPI.getProvider().getBaritoneForConnection((ClientPacketListener)(Object)this);
      if (baritone != null) {
         List<Pair<BlockPos, BlockState>> changes = new ArrayList<>();
         packet.runUpdates((var1x, var2x) -> changes.add(new Pair<>(var1x.immutable(), var2x)));
         if (!changes.isEmpty()) {
            baritone.getGameEventHandler().onBlockChange(new BlockChangeEvent(ChunkPos.containing(changes.get(0).first()), changes));
         }
      }
   }

   @Inject(
      method = {"handlePlayerCombatKill"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/player/LocalPlayer;shouldShowDeathScreen()Z"
      )}
   )
   private void onPlayerDeath(ClientboundPlayerCombatKillPacket packet, CallbackInfo callback) {
      for (IBaritone baritone : BaritoneAPI.getProvider().getAllBaritones()) {
         LocalPlayer player = baritone.getPlayerContext().player();
         if (player != null && player.connection == (ClientPacketListener)(Object)this) {
            baritone.getGameEventHandler().onPlayerDeath();
         }
      }
   }
}
