package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.List;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;

public final class BotWorldQueries {
   private static final String MARKER_GLYPHS = "ꔠꔶꕀꕁꕄꕅꕈꕠꕖꕒꕉꔨꔤꔲ";
   private static final String DISCONNECTED_MESSAGE = new String("Бот отключился");
   private static final String MARKER_LOOKUP_GLYPHS = new String("ꔠꔶꕀꕁꕄꕅꕈꕠꕖꕒꕉꔨꔤꔲ");

   public static long getContainerGeneration(BotSession bot) {
      return isReady(bot) ? bot.world().openedContainerRevision : 0L;
   }

   public static void requestInventory(BotSession bot, String playerName) {
      if (!isReady(bot)) {
         throw new IllegalStateException(DISCONNECTED_MESSAGE);
      } else {
         BotClientWorld world = bot.world();
         world.suppressScreen = true;
         BotContainerPresentation.clearWorld(world);
         BotSessionManager.method_418__C_0zMj2RMMYqjeJIkH_iwmmks().Ф(bot.nickname(), "/invsee " + playerName);
      }
   }

   private static boolean containsMarkerGlyph(String text) {
      return text != null && text.codePoints().anyMatch(var0x -> MARKER_LOOKUP_GLYPHS.indexOf(var0x) >= 0);
   }

   private BotWorldQueries() {
   }

   public static void closeInventory(BotSession bot) {
      if (bot != null) {
         BotClientWorld world = bot.world();
         if (world != null) {
            if (isReady(bot)) {
               BotWorldContexts.run(world, () -> {
                  if (world.player.containerMenu != world.player.inventoryMenu) {
                     world.player.closeContainer();
                  }
               });
            }

            world.suppressScreen = false;
         }
      }
   }

   public static boolean isReady(BotSession bot) {
      return bot != null && !bot.isClosed() && bot.isInPlay() && bot.world() != null && bot.world().isReady();
   }

   public static boolean hasScoreboardMarker(BotSession bot) {
      if (isReady(bot) && !BotContextOperations.isRegistered(bot)) {
         Scoreboard scoreboard = bot.world().level.getScoreboard();

         for (Objective objective : scoreboard.getObjectives()) {
            if (containsMarkerGlyph(objective.getDisplayName().getString())) {
               return true;
            }

            for (PlayerScoreEntry score : scoreboard.listPlayerScores(objective)) {
               if (containsMarkerGlyph(score.owner()) || score.display() != null && containsMarkerGlyph(score.display().getString())) {
                  return true;
               }
            }
         }

         for (PlayerTeam team : scoreboard.getPlayerTeams()) {
            if (containsMarkerGlyph(team.getPlayerPrefix().getString()) || containsMarkerGlyph(team.getPlayerSuffix().getString())) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static BotWorldQueries.ContainerSnapshot getContainerSnapshot(BotSession bot) {
      if (!isReady(bot)) {
         return null;
      } else {
         BotClientWorld world = bot.world();
         AbstractContainerMenu menu = world.player.containerMenu;
         if (menu != world.player.inventoryMenu && world.contentContainerRevision == world.openedContainerRevision) {
            int containerSlots = Math.max(0, menu.slots.size() - 36);
            return new BotWorldQueries.ContainerSnapshot(
               world.openedContainerRevision, menu.containerId, menu.slots.subList(0, containerSlots).stream().map(var0x -> var0x.getItem().copy()).toList()
            );
         } else {
            return null;
         }
      }
   }

   public static record ContainerSnapshot(long generation, int container, List<ItemStack> items) {
   }
}
