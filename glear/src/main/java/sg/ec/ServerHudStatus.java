package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import sg.mx.BossHealthOverlayAccessor;
import sg.mx.PlayerTabOverlayAccessor;

public final class ServerHudStatus implements MinecraftAccess {
   private static final String PVP_ENGLISH = new String("pvp");
   private static final String PVP_RUSSIAN = new String("пвп");
   private static final String DUEL_RUSSIAN = new String("дуэль");
   private static final String TAB_SERVER_REGEX = new String("Анархия-\\s*(\\d+)");
   private static final String SIDEBAR_SERVER_REGEX = new String("(?:-|#)(\\d+)");
   private static final String TIME_REGEX = new String("(\\d+):(\\d+)");
   private static final String NUMBER_REGEX = new String("(\\d+)");
   private static final Pattern TAB_SERVER_NUMBER = Pattern.compile(TAB_SERVER_REGEX);
   private static final Pattern SIDEBAR_SERVER_NUMBER = Pattern.compile(SIDEBAR_SERVER_REGEX);
   private static final Pattern MINUTE_SECONDS = Pattern.compile(TIME_REGEX);
   private static final Pattern NUMBER = Pattern.compile(NUMBER_REGEX);

   public static int serverNumber() {
      if (MC.player != null && MC.gui.hud != null) {
         Component header = ((PlayerTabOverlayAccessor)MC.gui.hud.getTabList()).getHeader();
         if (header != null) {
            Matcher sx = TAB_SERVER_NUMBER.matcher(header.getString());
            if (sx.find()) {
               return Integer.parseInt(sx.group(1));
            }
         }

         if (MC.level == null) {
            return -1;
         } else {
            Objective sx = MC.level.getScoreboard().getDisplayObjective(DisplaySlot.SIDEBAR);
            if (sx == null) {
               return -1;
            } else {
               Matcher sidebarMatcher = SIDEBAR_SERVER_NUMBER.matcher(sx.getDisplayName().getString());
               return sidebarMatcher.find() ? Integer.parseInt(sidebarMatcher.group(1)) : -1;
            }
         }
      } else {
         return -1;
      }
   }

   public static boolean isPvpActive() {
      return pvpSeconds() >= 0;
   }

   public static int pvpSeconds() {
      if (MC.player != null && MC.gui.hud != null) {
         Map<UUID, LerpingBossEvent> bossBars = ((BossHealthOverlayAccessor)MC.gui.hud.getBossOverlay()).getBossBars();
         if (bossBars != null && !bossBars.isEmpty()) {
            for (LerpingBossEvent bossBar : bossBars.values()) {
               String text = bossBar.getName().getString().toLowerCase(Locale.ROOT);
               if (text.contains(PVP_ENGLISH) || text.contains(PVP_RUSSIAN) || text.contains(DUEL_RUSSIAN)) {
                  Matcher timeMatcher = MINUTE_SECONDS.matcher(text);
                  if (timeMatcher.find()) {
                     return Integer.parseInt(timeMatcher.group(1)) * 60 + Integer.parseInt(timeMatcher.group(2));
                  } else {
                     Matcher numberMatcher = NUMBER.matcher(text);
                     return numberMatcher.find() ? Integer.parseInt(numberMatcher.group(1)) : 0;
                  }
               }
            }

            return -1;
         } else {
            return -1;
         }
      } else {
         return -1;
      }
   }

   private ServerHudStatus() {
   }
}
