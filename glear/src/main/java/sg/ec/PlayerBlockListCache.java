package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.YggdrasilUserApiService;
import java.lang.reflect.Field;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.util.Util;

public final class PlayerBlockListCache {
   private static final String READ_FAILURE_MESSAGE = new String("Cannot read the cached player block list");
   private static final String BLOCK_LIST_FIELD_NAME = new String("blockList");
   private final UserApiService service;
   private volatile Set<?> blockedPlayers = Set.of();
   private long nextRefreshNanos;
   private static final long REFRESH_INTERVAL_NANOS = TimeUnit.MINUTES.toNanos(2L);
   private static final Field BLOCK_LIST_FIELD = findBlockListField();
   private static final long REFRESH_INTERVAL_MINUTES = 2L;

   public PlayerBlockListCache(UserApiService service) {
      this.service = service;
   }

   public CompletableFuture<?> captureOnCompletion(CompletableFuture<?> pending) {
      this.nextRefreshNanos = System.nanoTime() + REFRESH_INTERVAL_NANOS;
      return pending.handleAsync((var1x, var2) -> {
         this.captureSnapshot();
         return null;
      }, Util.nonCriticalIoPool());
   }

   public static boolean isSupported(UserApiService service) {
      return BLOCK_LIST_FIELD != null && service instanceof YggdrasilUserApiService;
   }

   public CompletableFuture<?> refreshIfDue(CompletableFuture<?> pending) {
      if (pending.isDone() && System.nanoTime() - this.nextRefreshNanos >= 0L) {
         this.nextRefreshNanos = System.nanoTime() + REFRESH_INTERVAL_NANOS;
         return pending.handleAsync((var1x, var2) -> {
            this.service.refreshBlockList();
            this.captureSnapshot();
            return null;
         }, Util.nonCriticalIoPool());
      } else {
         return pending;
      }
   }

   private static Field findBlockListField() {
      try {
         Field field = YggdrasilUserApiService.class.getDeclaredField(BLOCK_LIST_FIELD_NAME);
         return field.trySetAccessible() ? field : null;
      } catch (SecurityException | NoSuchFieldException var11) {
         return null;
      }
   }

   private void captureSnapshot() {
      try {
         if (BLOCK_LIST_FIELD.get(this.service) instanceof Set players) {
            this.blockedPlayers = Set.copyOf(players);
         }
      } catch (IllegalAccessException var31) {
         throw new IllegalStateException(READ_FAILURE_MESSAGE, var31);
      }
   }

   public boolean isBlocked(UUID playerId) {
      return playerId != null
         && (playerId.getMostSignificantBits() != 0L || playerId.getLeastSignificantBits() != 0L)
         && this.blockedPlayers.contains(playerId);
   }
}
