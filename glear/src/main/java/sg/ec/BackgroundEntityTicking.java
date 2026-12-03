package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InterpolationHandler;
import net.minecraft.world.entity.projectile.FishingHook;
public final class BackgroundEntityTicking {
   private static void interpolateEntity(Entity entity) {
      entity.setOldPosAndRot();
      entity.tickCount++;
      InterpolationHandler interpolation = entity.getInterpolation();
      if (interpolation != null) {
         interpolation.interpolate();
      }
   }

   private static void tickEntity(ClientLevel level, Entity entity) {
      if (!entity.isRemoved() && !level.tickRateManager().isEntityFrozen(entity)) {
         level.guardEntityTick(level::tickNonPassenger, entity);
      }
   }

   static void clearChunkChanges(ClientLevel level) {
      ClientChunkCache chunks = level.getChunkSource();
      chunks.addedLoadedChunks().clear();
      chunks.removedLoadedChunks().clear();
      chunks.addedEmptySections().clear();
      chunks.removedEmptySections().clear();
   }

   private BackgroundEntityTicking() {
   }

   static void tick(ClientLevel level, LocalPlayer player) {
      Entity rootVehicle = player.getRootVehicle();
      tickEntity(level, rootVehicle);
      FishingHook fishingHook = player.fishing;
      if (fishingHook != null && fishingHook != rootVehicle && !rootVehicle.hasIndirectPassenger(fishingHook)) {
         tickEntity(level, fishingHook);
      }

      for (Entity entity : level.entitiesForRendering()) {
         if (entity != rootVehicle
            && entity != fishingHook
            && !rootVehicle.hasIndirectPassenger(entity)
            && (fishingHook == null || !fishingHook.hasIndirectPassenger(entity))
            && !entity.isRemoved()
            && !level.tickRateManager().isEntityFrozen(entity)) {
            level.guardEntityTick(BackgroundEntityTicking::interpolateEntity, entity);
         }
      }
   }
}
