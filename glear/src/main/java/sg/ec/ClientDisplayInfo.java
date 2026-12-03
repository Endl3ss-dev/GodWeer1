package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.sun.management.OperatingSystemMXBean;
import java.lang.management.ManagementFactory;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.minecraft.ChatFormatting;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.PlayerTeam;

public final class ClientDisplayInfo implements MinecraftAccess {
   private static final long BYTES_PER_MEBIBYTE = 1048576L;
   private static final double CPU_PERCENT_SCALE = 100.0;
   private static final String ZERO_SPEED_TEXT = new String("0.0");
   private static final String SPEED_FORMAT = new String("%.2f");
   private static final double TICKS_PER_SECOND = 20.0;
   private static final String CLOCK_ZONE = new String("Europe/Moscow");
   private static final String CLOCK_FORMAT = new String("HH:mm");
   private static final String UTILITY_CONSTRUCTOR_MESSAGE = new String("This is a utility class and cannot be instantiated");

   public static Component getDisplayName(LivingEntity entity) {
      return getDisplayName(entity, true, true, true);
   }

   public static String getSpeedText() {
      LocalPlayer player = MC.player;
      double deltaX = player.getX() - player.xo;
      double deltaZ = player.getZ() - player.zo;
      double deltaY = player.getY() - player.yo;
      double distancePerTick = Math.hypot(deltaX, deltaZ);
      distancePerTick = Math.hypot(distancePerTick, deltaY);
      return distancePerTick == 0.0 ? ZERO_SPEED_TEXT : String.format(Locale.US, SPEED_FORMAT, distancePerTick * 20.0);
   }

   public static int getProcessCpuPercent() {
      OperatingSystemMXBean osBean = (OperatingSystemMXBean)ManagementFactory.getOperatingSystemMXBean();
      double load = osBean.getProcessCpuLoad();
      return load < 0.0 ? 0 : (int)Math.round(load * 100.0);
   }

   public static String ИЬ() {
      return "";
   }

   public static int getLatency(Player player) {
      PlayerInfo playerInfo = MC.getConnection().getPlayerInfo(player.getUUID());
      return playerInfo != null ? playerInfo.getLatency() : 0;
   }

   public static String getClockText() {
      ZonedDateTime time = ZonedDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.of(CLOCK_ZONE));
      return time.format(DateTimeFormatter.ofPattern(CLOCK_FORMAT));
   }

   public static Component getDisplayName(LivingEntity entity, boolean includePrefix, boolean includeName, boolean includeSuffix) {
      PlayerTeam team = entity.getTeam();
      Component prefix = includePrefix && team != null ? team.getPlayerPrefix() : null;
      Component suffix = includeSuffix && team != null ? team.getPlayerSuffix() : null;
      MutableComponent name = null;
      if (includeName) {
         TextColor nameColor = entity.getDisplayName().getStyle().getColor();
         MutableComponent protectedName = Component.literal(NameProtectText.protectText(entity.getName().getString()));
         if (nameColor != null) {
            protectedName.setStyle(Style.EMPTY.withColor(nameColor));
         }

         name = protectedName;
      }

      return composeDisplayName(prefix, name, suffix);
   }

   public static int getUsedHeapMiB() {
      Runtime runtime = Runtime.getRuntime();
      long totalBytes = runtime.totalMemory();
      long freeBytes = runtime.freeMemory();
      long usedBytes = totalBytes - freeBytes;
      return (int)(usedBytes / 1048576L);
   }

   private ClientDisplayInfo() {
      throw new UnsupportedOperationException(UTILITY_CONSTRUCTOR_MESSAGE);
   }

   private static Component composeDisplayName(Component prefix, Component name, Component suffix) {
      MutableComponent result = Component.empty();
      if (prefix != null) {
         String prefixText = prefix.getString();
         if (prefixText.length() < 64) {
            result.append(prefix);
         }
      }

      if (name != null) {
         result.append(name);
      }

      if (suffix != null) {
         String suffixText = suffix.getString();
         if (suffixText.length() < 64) {
            String formattedSuffix = suffix.getString().replace('&', '§');
            if (!ChatFormatting.stripFormatting(formattedSuffix).isBlank()) {
               result.append(suffix);
            }
         }
      }

      return result;
   }
}
