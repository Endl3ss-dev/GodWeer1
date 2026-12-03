package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.util.AttributeKey;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.ConnectionProtocol;
import net.minecraft.network.ProtocolInfo;
import net.minecraft.network.VarInt;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatEndPacket;
import net.minecraft.world.inventory.MenuType;

public final class BotPacketDecodeRepair {
   private static final String ЗОТ = new String("PLAY");
   private static final String ЗОЧ = new String("packet_handler");
   private static final String ЗОж = new String("too many malformed packets in 10 seconds");
   private static final String ЗОщ = new String("SET_BORDER_LERP_SIZE");
   private static final String ЗО7 = new String("CHUNKS_BIOMES");
   private static final String ЗОl = new String("exceeds writerIndex");
   private static final long ЗОв = 10000000000L;
   private static final String ЗОо = new String("CHUNKS_BIOMES");
   private static final String ЗОЪ = new String("BIOMES_TRUNCATED");
   private static final String ЗОй = new String("BORDER_LERP_TRUNCATED");
   private static final String ЗОЯ = new String("OPEN_SCREEN");
   private static final String ЗОЦ = new String("PLAYER_COMBAT_END");
   private static final String ЗО4 = new String("PING");
   private static final String ЗОя = new String("packet_handler");
   private static final String ЗО5 = new String("was larger than I expected");
   private static final String ЗОэ = new String("PLAYER_COMBAT_END_PADDING");
   private static final String ЗО2 = new String("PING_PADDING");
   private static final String ЗО6 = new String("packet_handler");
   private static final String ЗО8 = new String("Expected non-null compound tag");
   private static final String ЗОю = new String("OPEN_SCREEN_TITLE");
   private static final String ЗОм = new String("Меню бота");
   private static final String ЗОь = new String("RECIPE");
   private static final String ЗОи = new String("UPDATE_RECIPES");
   private static final String ЗОе = new String("RECIPE_BOOK_ADD");
   private static final String ЗОМ = new String("RECIPE_BOOK_REMOVE");
   private static final String ЗОч = new String("RECIPE_BOOK_SETTINGS");
   private static final String ЗОп = new String("COMMANDS");
   private static final String ЗОЫ = new String("COMMAND_SUGGESTIONS");
   private static final String ЗО诶 = new String("CUSTOM_CHAT_COMPLETIONS");
   private static final String ЗОБ = new String("DAMAGE_EVENT");
   private static final String ЗО西 = new String("HURT_ANIMATION");
   private static final String ЗОК = new String("ANIMATE");
   private static final String ЗО弟 = new String("SOUND");
   private static final String ЗОО = new String("SOUND_ENTITY");
   private static final String ЗОВ = new String("LEVEL_PARTICLES");
   private static final String ЗОЬ = new String("SET_TITLE_TEXT");
   private static final String ЗОУ = new String("SET_SUBTITLE_TEXT");
   private static final String ЗОб = new String("SET_TITLES_ANIMATION");
   private static final String ЗОС = new String("CLEAR_TITLES");
   private static final String ЗОд = new String("TAB_LIST");
   private static final String ЗОИ = new String("BOSS_EVENT");
   private static final String ЗО9 = new String("AWARD_STATS");
   private static final String ЗОк = new String("UPDATE_ADVANCEMENTS");
   private static final String ЗО3 = new String("SELECT_ADVANCEMENTS_TAB");
   private static final String ЗО衣 = new String("SET_DISPLAY_OBJECTIVE");
   private static final String ЗОХ = new String("SET_OBJECTIVE");
   private static final String ЗО1 = new String("SET_SCORE");
   private static final String ЗОн = new String("RESET_SCORE");
   private static final String ЗО_ = new String("MAP_ITEM_DATA");
   private static final String ЗО0 = new String("OPEN_SCREEN_TITLE");
   private static final String ЗОу = new String("PING_PADDING");
   private static final String ЗОI = new String("PLAYER_COMBAT_END_PADDING");
   private static final String ЗОы = new String("PLAYER_COMBAT_END");
   private static final String ЗОш = new String("BORDER_LERP_TRUNCATED");
   private static final String ЗОц = new String("BIOMES_TRUNCATED");
   private static final String ЗВЕ = new String("(?:clientbound/)?minecraft:([a-z0-9_]+)");
   private static final String ЗВЗ = new String("Packet Type: ([A-Z0-9_]+)");
   private static final String ЗВН = new String("dimasik:bot-packet-recovery");
   private static final Set<String> ф = Set.of(
      ЗОь,
      ЗОи,
      ЗОе,
      ЗОМ,
      ЗОч,
      ЗОп,
      ЗОЫ,
      ЗО诶,
      ЗОБ,
      ЗО西,
      ЗОК,
      ЗО弟,
      ЗОО,
      ЗОВ,
      ЗОЬ,
      ЗОУ,
      ЗОб,
      ЗОС,
      ЗОд,
      ЗОИ,
      ЗО9,
      ЗОк,
      ЗО3,
      ЗО衣,
      ЗОХ,
      ЗО1,
      ЗОн,
      ЗО_,
      ЗО0,
      ЗОу,
      ЗОI,
      ЗОы,
      ЗОш,
      ЗОц
   );
   private static final Pattern Ж = Pattern.compile(ЗВЕ);
   private static final Pattern Э = Pattern.compile(ЗВЗ);
   private static final AttributeKey<BotPacketDecodeRepair.RepairBudget> З = AttributeKey.valueOf(ЗВН);

   public static boolean а(Channel var0, String var1, String var2, Exception var3) {
      if (!ЗОщ.equals(var2) && !ЗО7.equals(var2)) {
         return в(var0, var1, var2, var3);
      } else {
         boolean var4 = false;
         Set sx = Collections.newSetFromMap(new IdentityHashMap());

         for (Throwable sxx = var3; sxx != null && sx.add(sxx); sxx = sxx.getCause()) {
            if (sxx instanceof IndexOutOfBoundsException && sxx.getMessage() != null && sxx.getMessage().contains(ЗОl)) {
               var4 = true;
            }
         }

         return var4 && в(var0, var1, ЗОо.equals(var2) ? ЗОЪ : ЗОй, var3);
      }
   }

   private static String в(Throwable var0, Pattern var1) {
      Set var2 = Collections.newSetFromMap(new IdentityHashMap());

      for (Throwable var3 = var0; var3 != null && var2.add(var3); var3 = var3.getCause()) {
         String var4 = var3.getMessage();
         if (var4 != null) {
            Matcher var5 = var1.matcher(var4);
            if (var5.find()) {
               return var5.group(1).toUpperCase(Locale.ROOT);
            }
         }
      }

      return null;
   }

   public static String а(Throwable var0) {
      return в(var0, Ж);
   }

   private BotPacketDecodeRepair() {
   }

   public static String Ч(Throwable var0) {
      return в(var0, Э);
   }

   public static void в(Channel var0, ProtocolInfo<?> var1, ByteBuf var2, List<Object> var3, BotPacketDecodeRepair.FailureHandler var4) throws Exception {
      в(var0, var1.id(), var1, var2, var3, var4);
   }

   public static boolean method_413__boolean(String var0) {
      return var0 != null && ф.contains(var0.toUpperCase(Locale.ROOT));
   }

   private static Packet<?> в(Channel var0, ConnectionProtocol var1, ProtocolInfo<?> var2, ByteBuf var3, int var4, Exception var5) {
      String var6 = а(var5);
      boolean var7 = ЗОЦ.equals(var6);
      if (var2 != null
         && var0 != null
         && var1 == ConnectionProtocol.PLAY
         && (ЗО4.equals(var6) || var7)
         && var0.pipeline().get(ЗОя) instanceof BotNetworkConnection) {
         boolean var8 = false;

         for (Throwable var9 = var5; var9 != null; var9 = var9.getCause()) {
            if (var9 instanceof IOException && var9.getMessage() != null && var9.getMessage().contains(ЗО5)) {
               var8 = true;
            }
         }

         if (!var8) {
            return null;
         } else {
            ByteBuf var13 = var3.duplicate().readerIndex(var4);

            try {
               Packet var10 = (Packet)var2.codec().decode(var13);
               boolean var11 = var7 ? var10 instanceof ClientboundPlayerCombatEndPacket : var10 instanceof ClientboundPingPacket;
               if (!var11 || !var13.isReadable() || var13.readerIndex() != var3.readerIndex()) {
                  return null;
               } else if (var7 && var13.readableBytes() != 1) {
                  return null;
               } else {
                  return !в(var0, var1.name(), var7 ? ЗОэ : ЗО2, var5) ? null : var10;
               }
            } catch (Exception var121) {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   public static boolean в(Channel var0, String var1, String var2, Exception var3) {
      if (var0 != null && ЗОТ.equals(var1) && method_413__boolean(var2) && var0.pipeline().get(ЗОЧ) instanceof BotNetworkConnection var4) {
         BotPacketDecodeRepair.RepairBudget var8 = (BotPacketDecodeRepair.RepairBudget)var0.attr(З).get();
         if (var8 == null) {
            BotPacketDecodeRepair.RepairBudget var6 = new BotPacketDecodeRepair.RepairBudget();
            BotPacketDecodeRepair.RepairBudget var7 = (BotPacketDecodeRepair.RepairBudget)var0.attr(З).setIfAbsent(var6);
            var8 = var7 == null ? var6 : var7;
         }

         long var9 = System.nanoTime();
         if (var9 - var8.ЩП >= 10000000000L) {
            var8.ЩП = var9;
            var8.Пб = 0;
         }

         if (++var8.Пб > 128) {
            if (var8.Пб == 129) {
               var4.reportRecovery(ЗОж, var3);
            }

            return false;
         } else {
            if (var8.п.add(var2)) {
               var4.reportRecovery(var2, var3);
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private static ClientboundOpenScreenPacket в(Channel var0, ConnectionProtocol var1, ByteBuf var2, int var3, Exception var4) {
      if (var0 != null && var1 == ConnectionProtocol.PLAY && var0.pipeline().get(ЗО6) instanceof BotNetworkConnection var5) {
         boolean var14 = false;

         for (Throwable var7 = var4; var7 != null; var7 = var7.getCause()) {
            if (ЗО8.equals(var7.getMessage())) {
               var14 = true;
            }
         }

         if (!var14) {
            return null;
         } else {
            ByteBuf var15 = var2.duplicate().readerIndex(var3);

            try {
               VarInt.read(var15);
               int var8 = (Integer)ByteBufCodecs.CONTAINER_ID.decode(var15);
               int var9 = VarInt.read(var15);
               int var10 = var15.readableBytes();
               short var11 = var10 == 0 ? -1 : var15.getUnsignedByte(var15.readerIndex());
               var5.reportMenuHeader(var8, var9, var11, var10, var2.readerIndex() - var3);
               MenuType var12 = (MenuType)BuiltInRegistries.MENU.byId(var9);
               if (var12 == null) {
                  return null;
               } else if (var10 < 1 || var11 != 0) {
                  return null;
               } else if (var2.readerIndex() != var15.readerIndex() + 1) {
                  return null;
               } else {
                  return !в(var0, var1.name(), ЗОю, var4) ? null : new ClientboundOpenScreenPacket(var8, var12, Component.literal(ЗОм));
               }
            } catch (Exception var131) {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   private static void в(
      Channel var0, ConnectionProtocol var1, ProtocolInfo<?> var2, ByteBuf var3, List<Object> var4, BotPacketDecodeRepair.FailureHandler var5
   ) throws Exception {
      int var6 = var4.size();
      int var7 = var3.readerIndex();

      try {
         var5.хП();
      } catch (Exception var11) {
         Packet var9 = в(var0, var1, var2, var3, var7, var11);
         if (var9 != null) {
            var4.subList(var6, var4.size()).clear();
            var4.add(var9);
            var3.readerIndex(var3.writerIndex());
            return;
         }

         ClientboundOpenScreenPacket var10 = ЗОЯ.equals(а(var11)) ? в(var0, var1, var3, var7, var11) : null;
         if (var10 != null) {
            var4.subList(var6, var4.size()).clear();
            var4.add(var10);
            var3.readerIndex(var3.writerIndex());
            return;
         }

         if (!в(var0, var1.name(), а(var11), var11)) {
            throw var11;
         }

         var3.readerIndex(var3.writerIndex());
         var4.subList(var6, var4.size()).clear();
      }
   }

   public static void в(Channel var0, ConnectionProtocol var1, ByteBuf var2, List<Object> var3, BotPacketDecodeRepair.FailureHandler var4) throws Exception {
      в(var0, var1, null, var2, var3, var4);
   }

   @FunctionalInterface
   public interface FailureHandler {
      void хП() throws Exception;
   }

   private static final class RepairBudget {
      long ЩП = System.nanoTime();
      int Пб;
      final Set<String> п = new HashSet<>();
   }
}
