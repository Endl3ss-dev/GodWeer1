package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.Camera;
import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.phys.Vec3;

public final class PearlTeleportCameraSmoother {
   private static final long DURATION_NANOS = 320000000L;
   private static final long Не = 0L;
   private static LocalPlayer player;
   private static ClientLevel level;
   private static CameraType cameraType;
   private static Vec3 pendingPosition;
   private static Vec3 startPosition;
   private static long pendingSince;
   private static long startedAt;
   private static boolean active;
   private static final double Н_О = 0.25;
   private static final double Н_В = 16.0;
   private static final double Н_Ь = 16.0;
   private static final long Н_У = 250000000L;
   private static final double Н_б = 3.2E8;

   public static Vec3 smooth(Camera camera, Vec3 position) {
      if (startPosition == null) {
         return position;
      } else {
         Minecraft minecraft = Minecraft.getInstance();
         if (!isEnabled(minecraft) || !matchesContext(minecraft) || camera.entity() != player) {
            reset();
            return position;
         } else if (!active) {
            reset();
            return position;
         } else {
            double progress = Math.clamp((double)(System.nanoTime() - startedAt) / 3.2E8, 0.0, 1.0);
            if (progress >= 1.0) {
               reset();
               return position;
            } else {
               double inverseProgress = 1.0 - progress;
               double easedProgress = 1.0 - inverseProgress * inverseProgress * inverseProgress;
               return startPosition.lerp(position, easedProgress);
            }
         }
      }
   }

   public static boolean isActive() {
      return active;
   }

   public static void onPositionChanged(Vec3 oldPosition, Vec3 newPosition) {
      Minecraft minecraft = Minecraft.getInstance();
      if (!isEnabled(minecraft)) {
         reset();
      } else if (!(oldPosition.distanceToSqr(newPosition) < 0.25)) {
         reset();
         player = minecraft.player;
         level = minecraft.level;
         cameraType = minecraft.options.getCameraType();
         startPosition = minecraft.gameRenderer.mainCamera().position();
         pendingPosition = newPosition;
         pendingSince = System.nanoTime();

         for (Entity entity : level.entitiesForRendering()) {
            if (entity instanceof ThrownEnderpearl pearl
               && pearl.getOwner() == player
               && (pearl.position().distanceToSqr(newPosition) <= 16.0 || pearl.oldPosition().distanceToSqr(newPosition) <= 16.0)) {
               beginTransition();
               return;
            }
         }
      }
   }

   private static void beginTransition() {
      pendingPosition = null;
      startedAt = System.nanoTime();
      active = true;
      CameraPositionSmoother.reset();
   }

   private static boolean matchesContext(Minecraft minecraft) {
      return minecraft.player == player && minecraft.level == level && minecraft.options.getCameraType() == cameraType;
   }

   private static boolean isEnabled(Minecraft minecraft) {
      DimasikClient client = DimasikClient.getInstance();
      if (minecraft.player != null
         && minecraft.level != null
         && minecraft.player.isAlive()
         && minecraft.gameRenderer.mainCamera().entity() == minecraft.player
         && client != null
         && client.getManagers() != null
         && client.getManagers().getModules() != null) {
         ModuleRegistry modules = client.getManagers().getModules();
         BetterMinecraftModule betterMinecraft = modules.getBetterMinecraft();
         return betterMinecraft != null
            && betterMinecraft.isEnabled()
            && betterMinecraft.smoothPearlTeleportSetting.getValue()
            && !modules.getFreeCam().isEnabled();
      } else {
         return false;
      }
   }

   private PearlTeleportCameraSmoother() {
   }

   public static void onPositionConfirmed(Vec3 position) {
      Minecraft minecraft = Minecraft.getInstance();
      if (pendingPosition != null
         && isEnabled(minecraft)
         && matchesContext(minecraft)
         && System.nanoTime() - pendingSince <= 250000000L
         && pendingPosition.distanceToSqr(position) <= 1.0) {
         beginTransition();
      }
   }

   public static void reset() {
      player = null;
      level = null;
      cameraType = null;
      pendingPosition = null;
      startPosition = null;
      pendingSince = 0L;
      startedAt = 0L;
      active = false;
   }
}
