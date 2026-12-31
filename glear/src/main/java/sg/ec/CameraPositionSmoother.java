package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;

public final class CameraPositionSmoother {
   private static final long DURATION_NANOS = 300000000L;
   private static LocalPlayer player;
   private static Vec3 lastPosition;
   private static Vec3 startPosition;
   private static long startedAt;
   private static boolean active;
   private static final double с0э = 3.0E8;
   private static final double с02 = 3.0;
   private static final double с06 = 2.0;

   public static Vec3 smooth(LocalPlayer currentPlayer, Vec3 position) {
      if (player != currentPlayer) {
         reset();
         player = currentPlayer;
      }

      if (active && startPosition != null) {
         double progress = (double)(System.nanoTime() - startedAt) / 3.0E8;
         if (progress >= 1.0) {
            active = false;
            startPosition = null;
            lastPosition = position;
            return position;
         } else {
            progress = Math.max(0.0, progress);
            double smoothstep = progress * progress * (3.0 - 2.0 * progress);
            lastPosition = new Vec3(
               startPosition.x + (position.x - startPosition.x) * smoothstep,
               startPosition.y + (position.y - startPosition.y) * smoothstep,
               startPosition.z + (position.z - startPosition.z) * smoothstep
            );
            return lastPosition;
         }
      } else {
         lastPosition = position;
         return position;
      }
   }

   private CameraPositionSmoother() {
   }

   public static void reset() {
      player = null;
      lastPosition = null;
      startPosition = null;
      startedAt = 0L;
      active = false;
   }

   public static void beginTransition(LocalPlayer currentPlayer) {
      if (currentPlayer != null && player == currentPlayer && lastPosition != null) {
         startPosition = lastPosition;
         startedAt = System.nanoTime();
         active = true;
      } else {
         active = false;
      }
   }
}
