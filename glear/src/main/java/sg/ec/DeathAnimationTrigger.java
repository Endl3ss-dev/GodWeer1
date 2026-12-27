package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSetHealthPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public final class DeathAnimationTrigger implements MinecraftAccess {
   private static final long сЫ = 120L;
   private static final long с诶 = 0L;
   private static final long сБ = 0L;
   private static final int РА = 0;
   private static final double аэ = 0.0;
   private static final long с西 = 0L;
   private static final long сК = 0L;
   private static final long с弟 = 0L;
   private static final long сО = 0L;
   private static volatile long combatKillAtMillis;
   private static volatile long zeroHealthAtMillis;
   private static volatile long totemAtMillis;
   private static volatile long ignoreZeroHealthUntilMillis;
   private static volatile long respawnAtMillis;
   private static volatile long loginAtMillis;
   private static volatile long damageAtMillis;
   private static volatile long suppressedUntilMillis;
   private static boolean triggerClaimed;
   private static long claimedAtMillis;
   private static Vec3 lastPosition = Vec3.ZERO;
   private static float lastYaw;
   private static Vec3 previousPosition = Vec3.ZERO;
   private static float previousYaw;
   private static float lastHealth = -1.0F;
   private static long positionJumpAtMillis;
   private static long healthRecoveryAtMillis;
   private static Vec3 deathPosition = Vec3.ZERO;
   private static float deathYaw;
   private static final long RETRIGGER_DELAY_MILLIS = 4000L;
   private static final long LOGIN_GRACE_MILLIS = 3000L;
   private static final long RESPAWN_WINDOW_MILLIS = 1500L;
   private static final long COMBAT_KILL_WINDOW_MILLIS = 1500L;
   private static final long ZERO_HEALTH_WINDOW_MILLIS = 1500L;
   private static final long RECOVERY_TOTEM_EXCLUSION_MILLIS = 400L;
   private static final long ZERO_HEALTH_TOTEM_EXCLUSION_MILLIS = 400L;
   private static final long POST_TOTEM_GRACE_MILLIS = 400L;
   private static final long ZERO_HEALTH_CONFIRM_MILLIS = 120L;
   private static final double POSITION_JUMP_DISTANCE_SQUARED = 64.0;
   private static final float MIN_RECOVERY_HEALTH = -0.5F;
   private static final float RECOVERED_MAX_HEALTH_FRACTION = 0.85F;
   private static final float HEALTH_RECOVERY_FRACTION = 0.5F;
   private static final long RECENT_DAMAGE_WINDOW_MILLIS = 5000L;
   private static final float LOW_HEALTH_FRACTION = 0.5F;
   private static final long JUMP_RECOVERY_MAX_INTERVAL_MILLIS = 700L;
   private static final long RECOVERY_DAMAGE_WINDOW_MILLIS = 1500L;
   private static final long ZERO_HEALTH_REFRESH_MILLIS = 1500L;
   private static final float UNKNOWN_HEALTH = -1.0F;

   private static void claimTrigger(long nowMillis, boolean usePreviousPosition) {
      triggerClaimed = true;
      claimedAtMillis = nowMillis;
      combatKillAtMillis = 0L;
      zeroHealthAtMillis = 0L;
      respawnAtMillis = 0L;
      positionJumpAtMillis = 0L;
      healthRecoveryAtMillis = 0L;
      damageAtMillis = 0L;
      LocalPlayer player = MC.player;
      if (lastPosition == Vec3.ZERO && player != null) {
         lastPosition = player.position();
         lastYaw = player.getYRot();
      }

      boolean usePreviousSnapshot = usePreviousPosition && previousPosition != Vec3.ZERO;
      deathPosition = usePreviousSnapshot ? previousPosition : lastPosition;
      deathYaw = usePreviousSnapshot ? previousYaw : lastYaw;
   }

   public static void onPacket(Packet<?> packet) {
      long nowMillis = System.currentTimeMillis();
      if (packet instanceof ClientboundPlayerCombatKillPacket killPacket) {
         LocalPlayer killedPlayer = MC.player;
         if (killedPlayer != null && killPacket.playerId() == killedPlayer.getId()) {
            combatKillAtMillis = nowMillis;
         }
      } else if (packet instanceof ClientboundRespawnPacket) {
         respawnAtMillis = nowMillis;
      } else if (packet instanceof ClientboundLoginPacket) {
         loginAtMillis = nowMillis;
         reset();
      } else if (packet instanceof ClientboundDamageEventPacket damagePacket) {
         LocalPlayer damagedPlayer = MC.player;
         if (damagedPlayer != null && damagePacket.entityId() == damagedPlayer.getId()) {
            damageAtMillis = nowMillis;
         }
      } else {
         if (packet instanceof ClientboundSetHealthPacket healthPacket && healthPacket.getHealth() <= 0.0F) {
            recordZeroHealth(nowMillis);
         }

         if (packet instanceof ClientboundEntityEventPacket entityPacket && entityPacket.getEventId() == 35) {
            onTotem(entityPacket.getEntity(MC.level));
         }
      }
   }

   public static void reset() {
      combatKillAtMillis = 0L;
      zeroHealthAtMillis = 0L;
      totemAtMillis = 0L;
      ignoreZeroHealthUntilMillis = 0L;
      respawnAtMillis = 0L;
      positionJumpAtMillis = 0L;
      healthRecoveryAtMillis = 0L;
      damageAtMillis = 0L;
      triggerClaimed = false;
      claimedAtMillis = 0L;
   }

   public static float getDeathYaw() {
      return deathYaw;
   }

   public static void onTotem(Entity entity) {
      if (entity != null && entity == MC.player) {
         totemAtMillis = System.currentTimeMillis();
      }
   }

   private DeathAnimationTrigger() {
   }

   public static void captureNow() {
      claimTrigger(System.currentTimeMillis(), false);
   }

   private static void trackPlayerState(LocalPlayer player, float health, long nowMillis) {
      Vec3 position = player.position();
      if (lastPosition != Vec3.ZERO) {
         if (lastPosition.distanceToSqr(position) > 64.0) {
            positionJumpAtMillis = nowMillis;
         }

         float maxHealth = Math.max(1.0F, player.getMaxHealth());
         boolean nearZeroHealth = lastHealth <= 0.0F && lastHealth >= -0.5F;
         if (nearZeroHealth && health >= maxHealth * 0.85F && health - lastHealth >= maxHealth * 0.5F) {
            healthRecoveryAtMillis = nowMillis;
         }
      }

      previousPosition = lastPosition;
      previousYaw = lastYaw;
      lastPosition = position;
      lastYaw = player.getYRot();
      lastHealth = health;
   }

   private static boolean hasRecentRecoveryEvidence(long nowMillis) {
      if (positionJumpAtMillis != 0L && healthRecoveryAtMillis != 0L) {
         return Math.abs(positionJumpAtMillis - healthRecoveryAtMillis) > 700L ? false : nowMillis - damageAtMillis <= 1500L;
      } else {
         return false;
      }
   }

   private static boolean hasDeathEvidence(long nowMillis) {
      if (zeroHealthAtMillis == 0L && combatKillAtMillis == 0L) {
         if (nowMillis - damageAtMillis <= 5000L) {
            return true;
         } else {
            LocalPlayer player = MC.player;
            if (player == null) {
               return false;
            } else {
               float maxHealth = Math.max(1.0F, player.getMaxHealth());
               return lastHealth >= 0.0F && lastHealth <= maxHealth * 0.5F;
            }
         }
      } else {
         return true;
      }
   }

   public static void suppressFor(long durationMillis) {
      suppressedUntilMillis = System.currentTimeMillis() + durationMillis;
      reset();
   }

   private static void recordZeroHealth(long nowMillis) {
      if (nowMillis >= ignoreZeroHealthUntilMillis) {
         long previousZeroHealthAt = zeroHealthAtMillis;
         if (previousZeroHealthAt == 0L || nowMillis - previousZeroHealthAt > 1500L) {
            zeroHealthAtMillis = nowMillis;
         }
      }
   }

   public static void recordCombatKillNow() {
      combatKillAtMillis = System.currentTimeMillis();
   }

   public static boolean consumeDeathSignal() {
      LocalPlayer player = MC.player;
      if (player == null || MC.level == null) {
         reset();
         return false;
      } else if (!player.isCreative() && !player.isSpectator()) {
         long nowMillis = System.currentTimeMillis();
         if (nowMillis < suppressedUntilMillis) {
            combatKillAtMillis = 0L;
            zeroHealthAtMillis = 0L;
            respawnAtMillis = 0L;
            positionJumpAtMillis = 0L;
            healthRecoveryAtMillis = 0L;
            return false;
         } else if (DeathAnimationState.isActive()) {
            combatKillAtMillis = 0L;
            zeroHealthAtMillis = 0L;
            respawnAtMillis = 0L;
            positionJumpAtMillis = 0L;
            healthRecoveryAtMillis = 0L;
            triggerClaimed = true;
            claimedAtMillis = nowMillis;
            return false;
         } else {
            float health = player.getHealth();
            boolean alive = health > 0.0F && player.deathTime <= 0;
            boolean hasDeathPacket = combatKillAtMillis != 0L || zeroHealthAtMillis != 0L || respawnAtMillis != 0L;
            if (player.hurtTime > 0) {
               damageAtMillis = nowMillis;
            }

            if (alive && !hasDeathPacket) {
               trackPlayerState(player, health, nowMillis);
            }

            if (triggerClaimed) {
               combatKillAtMillis = 0L;
               zeroHealthAtMillis = 0L;
               respawnAtMillis = 0L;
               positionJumpAtMillis = 0L;
               healthRecoveryAtMillis = 0L;
               if (alive && nowMillis - claimedAtMillis >= 4000L) {
                  triggerClaimed = false;
               }

               return false;
            } else if (nowMillis - loginAtMillis < 3000L) {
               combatKillAtMillis = 0L;
               zeroHealthAtMillis = 0L;
               respawnAtMillis = 0L;
               positionJumpAtMillis = 0L;
               healthRecoveryAtMillis = 0L;
               return false;
            } else {
               if (respawnAtMillis != 0L) {
                  if (nowMillis - respawnAtMillis > 1500L) {
                     respawnAtMillis = 0L;
                  } else if (!alive && hasDeathEvidence(nowMillis)) {
                     combatKillAtMillis = respawnAtMillis;
                     respawnAtMillis = 0L;
                  } else {
                     respawnAtMillis = 0L;
                  }
               }

               if (!alive && !player.isSpectator() && player.tickCount >= 20) {
                  recordZeroHealth(nowMillis);
               }

               if (combatKillAtMillis != 0L && nowMillis - combatKillAtMillis > 1500L) {
                  combatKillAtMillis = 0L;
               }

               if (zeroHealthAtMillis != 0L && nowMillis - zeroHealthAtMillis > 1500L) {
                  zeroHealthAtMillis = 0L;
               }

               boolean deathScreenOpen = MC.gui.screen() instanceof DeathScreen;
               if (combatKillAtMillis == 0L || alive && !deathScreenOpen) {
                  if (hasRecentRecoveryEvidence(nowMillis) && player.tickCount >= 20 && Math.abs(healthRecoveryAtMillis - totemAtMillis) > 400L) {
                     claimTrigger(nowMillis, true);
                     return true;
                  } else {
                     long zeroHealthAt = zeroHealthAtMillis;
                     if (zeroHealthAt == 0L || player.tickCount < 20) {
                        return false;
                     } else if (player.isSpectator() || player.isCreative()) {
                        zeroHealthAtMillis = 0L;
                        return false;
                     } else if (Math.abs(zeroHealthAt - totemAtMillis) <= 400L) {
                        zeroHealthAtMillis = 0L;
                        ignoreZeroHealthUntilMillis = totemAtMillis + 400L;
                        return false;
                     } else if (nowMillis - zeroHealthAt < 120L) {
                        return false;
                     } else {
                        claimTrigger(nowMillis, false);
                        return true;
                     }
                  }
               } else {
                  claimTrigger(nowMillis, false);
                  return true;
               }
            }
         }
      } else {
         reset();
         return false;
      }
   }

   public static Vec3 getDeathPosition() {
      return deathPosition;
   }
}
