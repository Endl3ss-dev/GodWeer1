package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;

public final class ClawdPetService extends ClientService {
   private final Map<UUID, ClawdPetController> petsByPlayer = new HashMap<>();
   private Object lastWorld;
   private final EventListener<PlayerTickEvent> tickListener = this::onPlayerTick;
   private final EventListener<WorldRenderEvent> renderListener = this::onWorldRender;
   private final EventListener<StartItemUseEvent> startItemUseListener = event -> {
      ClawdPetController pet = this.getLocalPet();
      if (pet != null && !event.isCancelled() && pet.шк()) {
         event.setCancelled(true);
      }
   };
   private final EventListener<PlayerJumpEvent> jumpListener = event -> {
      ClawdPetController pet = this.getLocalPet();
      if (pet != null) {
         pet.уГ();
      }
   };
   private final EventListener<UseItemOnBlockEvent> useBlockListener = event -> {
      ClawdPetController pet = this.getLocalPet();
      if (pet != null && event.getPlayer() == MC.player && !event.isCancelled() && MC.player.getItemInHand(event.getHand()).getItem() instanceof BlockItem) {
         pet.х(ClawdPetController.AnimationState.USING_TOOL, 60);
      }
   };
   private final EventListener<AttackEntityEvent> attackListener = event -> {
      if (event.getStage() == AttackEntityEvent.Stage.POST && event.getTarget() != null) {
         ClawdPetController pet = this.petsByPlayer.get(event.getPlayer().getUUID());
         if (pet != null) {
            pet.у3();
         }
      }
   };
   private final EventListener<PacketReceiveEvent> packetListener = event -> {
      ClawdPetController pet = this.getLocalPet();
      if (pet != null && MC.level != null && event.getPacket() instanceof ClientboundEntityEventPacket packet && packet.getEventId() == 3) {
         Entity entity = packet.getEntity(MC.level);
         if (entity == MC.player) {
            pet.х(ClawdPetController.AnimationState.ERROR, 140);
         } else if (entity != null && entity.distanceToSqr(MC.player) < 144.0) {
            pet.х(ClawdPetController.AnimationState.DONE, 80);
         }
      }
   };
   private static final String PET_NAME = new String("clawd");
   private static final float MIN_RENDER_PROGRESS = 0.01F;
   private static final double NEARBY_DEATH_DISTANCE_SQUARED = 144.0;

   private void onPlayerTick(PlayerTickEvent event) {
      if (this.lastWorld != MC.level || MC.level == null) {
         this.petsByPlayer.values().forEach(ClawdPetController::мн);
         this.petsByPlayer.clear();
         this.lastWorld = MC.level;
      }

      if (MC.level != null) {
         HashSet activePlayers = new HashSet();

         for (Player player : MC.level.players()) {
            if (!player.isRemoved() && this.getClawdDefinition(player) != null) {
               activePlayers.add(player.getUUID());
               this.petsByPlayer.computeIfAbsent(player.getUUID(), uuid -> new ClawdPetController()).ш(player);
            }
         }

         this.petsByPlayer.entrySet().removeIf(entry -> {
            if (activePlayers.contains(entry.getKey())) {
               return false;
            } else {
               entry.getValue().мн();
               return true;
            }
         });
      }
   }

   private CosmeticDefinition getClawdDefinition(Player player) {
      if (!CosmeticSettings.shouldRenderForPlayer(player, MC)) {
         return null;
      } else {
         CosmeticDefinition definition = CosmeticSettings.getPlayerCosmetic(player, CosmeticCategory.PETS);
         return definition != null && definition.name().equals(PET_NAME) ? definition : null;
      }
   }

   private void onWorldRender(WorldRenderEvent event) {
      if (MC.level != null && this.lastWorld == MC.level) {
         for (Player player : MC.level.players()) {
            ClawdPetController pet = this.petsByPlayer.get(player.getUUID());
            // Controllers are created on tick. The local animation still advances without a pet.
            if (pet == null && MC.player != null && !player.getUUID().equals(MC.player.getUUID())) continue;
            CosmeticDefinition definition = this.getClawdDefinition(player);
            float progress = player == MC.player ? CosmeticSettings.getPetProgress() : 1.0F;
            if (definition != null && pet != null && progress >= 0.01F) {
               pet.х(event, definition, progress);
            }
         }
      }
   }

   private ClawdPetController getLocalPet() {
      return MC.player != null && this.getClawdDefinition(MC.player) != null ? this.petsByPlayer.get(MC.player.getUUID()) : null;
   }
}
