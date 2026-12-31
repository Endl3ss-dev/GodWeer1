package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;

public final class WardenChestTracker implements MinecraftAccess {
   private static final String TIME_REGEX = new String("(\\d{2}):(\\d{2})");
   private final List<BlockPos> chestPositions = new ArrayList<>();
   private final List<WardenChestTracker.Countdown> countdowns = new ArrayList<>();
   private int lastUpdateTick = Integer.MIN_VALUE;
   private static final int INITIAL_UPDATE_TICK = Integer.MIN_VALUE;
   private static final int RESET_UPDATE_TICK = Integer.MIN_VALUE;
   private static final long INVALID_POSITION_TIME = -1L;
   private static final long MISSING_COUNTDOWN_TIME = -1L;
   private static final long UNPARSEABLE_TIME = -1L;
   private static final long SECONDS_PER_MINUTE = 60L;
   private static final long MILLIS_PER_SECOND = 1000L;
   private static final Pattern TIME_PATTERN = Pattern.compile(TIME_REGEX);

   private BlockPos findChestByColumn(BlockPos position) {
      for (BlockPos chest : this.chestPositions) {
         if (position.getX() == chest.getX() && position.getZ() == chest.getZ()) {
            return chest;
         }
      }

      return null;
   }

   public void update() {
      if (MC.player == null || MC.level == null) {
         this.chestPositions.clear();
         this.countdowns.clear();
         this.lastUpdateTick = Integer.MIN_VALUE;
      } else if (MC.player.tickCount != this.lastUpdateTick) {
         this.lastUpdateTick = MC.player.tickCount;
         this.scanChests();
         this.updateCountdowns();
      }
   }

   private static long parseTimerMillis(ArmorStand stand) {
      String name = stand.getCustomName() == null ? "" : stand.getCustomName().getString();
      Matcher matcher = TIME_PATTERN.matcher(name);
      return !matcher.find() ? -1L : ((long)Integer.parseInt(matcher.group(1)) * 60L + (long)Integer.parseInt(matcher.group(2))) * 1000L;
   }

   private void updateCountdowns() {
      if (WardenCityRegion.isOverworld(MC.level)) {
         for (Entity entity : MC.level.entitiesForRendering()) {
            if (entity instanceof ArmorStand) {
               ArmorStand stand = (ArmorStand)entity;
               long remainingMillis = parseTimerMillis(stand);
               if (remainingMillis >= 0L) {
                  BlockPos position = this.findChestByColumn(stand.blockPosition());
                  if (position != null) {
                     WardenChestTracker.Countdown countdown = this.getCountdown(position);
                     if (countdown != null) {
                        countdown.updateObservedTime(remainingMillis);
                     } else {
                        this.countdowns.add(new WardenChestTracker.Countdown(position, remainingMillis));
                     }
                  }
               }
            }
         }

         this.countdowns.removeIf(entry -> entry.remainingMillis() <= 0L);
      }
   }

   public WardenChestTracker.Countdown getCountdown(BlockPos position) {
      int serverNumber = ServerHudStatus.serverNumber();

      for (WardenChestTracker.Countdown countdown : this.countdowns) {
         if (countdown.position.equals(position) && countdown.serverNumber == serverNumber) {
            return countdown;
         }
      }

      return null;
   }

   private void scanChests() {
      this.chestPositions.clear();
      if (WardenCityRegion.isOverworld(MC.level)) {
         short minChunkX = -130;
         byte maxChunkX = -121;
         short minChunkZ = -130;
         byte maxChunkZ = -121;

         for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
            for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
               if (MC.level.hasChunk(chunkX, chunkZ)) {
                  LevelChunk chunk = (LevelChunk)MC.level.getChunk(chunkX, chunkZ, ChunkStatus.FULL, false);
                  if (chunk != null) {
                     for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
                        BlockPos position = blockEntity.getBlockPos();
                        if (WardenCityRegion.containsChestPosition(position)) {
                           BlockEntityType type = blockEntity.getType();
                           if (type == BlockEntityTypes.CHEST || type == BlockEntityTypes.TRAPPED_CHEST) {
                              this.chestPositions.add(position.immutable());
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public List<BlockPos> getChestPositions() {
      return this.chestPositions;
   }

   public long getRemainingMillis(BlockPos position) {
      if (position != null && MC.level != null) {
         for (Entity entity : MC.level.entitiesForRendering()) {
            if (entity instanceof ArmorStand) {
               ArmorStand stand = (ArmorStand)entity;
               if (stand.blockPosition().getX() == position.getX() && stand.blockPosition().getZ() == position.getZ()) {
                  long remainingMillis = parseTimerMillis(stand);
                  if (remainingMillis >= 0L) {
                     return remainingMillis;
                  }
               }
            }
         }

         WardenChestTracker.Countdown countdown = this.getCountdown(position);
         return countdown == null ? -1L : countdown.remainingMillis();
      } else {
         return -1L;
      }
   }

   public static final class Countdown {
      private final BlockPos position;
      private long initialMillis;
      private long observedAtMillis;
      private int serverNumber;
      private static final long OBSERVED_MILLIS_PER_SECOND = 1000L;
      private static final long ESTIMATED_MILLIS_PER_SECOND = 1000L;
      private static final long RESYNC_THRESHOLD_SECONDS = 5L;

      private void updateObservedTime(long remainingMillis) {
         if (Math.abs(remainingMillis / 1000L - this.remainingMillis() / 1000L) > 5L) {
            this.initialMillis = remainingMillis;
            this.observedAtMillis = System.currentTimeMillis();
            this.serverNumber = ServerHudStatus.serverNumber();
         }
      }

      private Countdown(BlockPos position, long remainingMillis) {
         this.position = position.immutable();
         this.initialMillis = remainingMillis;
         this.observedAtMillis = System.currentTimeMillis();
         this.serverNumber = ServerHudStatus.serverNumber();
      }

      public long remainingMillis() {
         return Math.max(0L, this.initialMillis - (System.currentTimeMillis() - this.observedAtMillis));
      }
   }
}
