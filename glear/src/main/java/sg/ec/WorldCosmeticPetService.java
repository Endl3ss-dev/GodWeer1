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
import net.minecraft.world.entity.player.Player;

public final class WorldCosmeticPetService extends ClientService {
   private final Map<UUID, CosmeticPetState> states = new HashMap<>();
   private final Map<UUID, CosmeticDefinition> cosmetics = new HashMap<>();
   private final EventListener<PlayerTickEvent> tickListener = this::onTick;
   private final EventListener<WorldRenderEvent> renderListener = EventListener.when(() -> !this.states.isEmpty(), this::onRender);
   private static final float MIN_RENDER_PROGRESS = 0.01F;
   private static final String EXCLUDED_PET_NAME = new String("clawd");

   private void onTick(PlayerTickEvent event) {
      if (MC.level == null) {
         this.states.values().forEach(CosmeticPetState::reset);
         this.states.clear();
         this.cosmetics.clear();
      } else {
         HashSet activePlayers = new HashSet();

         for (Player player : MC.level.players()) {
            if (player != null && !player.isRemoved() && this.shouldRender(player)) {
               CosmeticDefinition cosmetic = this.resolveCosmetic(player);
               if (cosmetic != null) {
                  activePlayers.add(player.getUUID());
                  CosmeticDefinition previous = this.cosmetics.put(player.getUUID(), cosmetic);
                  CosmeticPetState state = this.states.computeIfAbsent(player.getUUID(), uuid -> new CosmeticPetState());
                  if (previous != null && !previous.name().equals(cosmetic.name())) {
                     state.reset();
                  }

                  state.tick(player, cosmetic);
               }
            }
         }

         this.states.entrySet().removeIf(entry -> {
            if (activePlayers.contains(entry.getKey())) {
               return false;
            } else {
               entry.getValue().reset();
               this.cosmetics.remove(entry.getKey());
               return true;
            }
         });
      }
   }

   private boolean shouldRender(Player player) {
      return CosmeticSettings.shouldRenderForPlayer(player, MC);
   }

   private void onRender(WorldRenderEvent event) {
      if (MC.level != null) {
         for (Player player : MC.level.players()) {
            if (player != null && !player.isRemoved()) {
               CosmeticPetState state = this.states.get(player.getUUID());
               if (state == null || !this.shouldRender(player)) continue;
               CosmeticDefinition cosmetic = this.cosmetics.get(player.getUUID());
               if (cosmetic != null) {
                  float progress = MC.player != null && player.getUUID().equals(MC.player.getUUID()) ? CosmeticSettings.getPetProgress() : 1.0F;
                  if (!(progress < 0.01F)) {
                     state.render(event.getPoseStack(), event.getBuffers(), event.getCameraPosition(), event.getPartialTick(), cosmetic, progress);
                  }
               }
            }
         }
      }
   }

   private CosmeticDefinition resolveCosmetic(Player player) {
      CosmeticDefinition cosmetic = CosmeticSettings.getPlayerCosmetic(player, CosmeticCategory.PETS);
      return cosmetic != null && !cosmetic.name().equals(EXCLUDED_PET_NAME) && cosmetic.attach().isWorld() ? cosmetic : null;
   }
}
