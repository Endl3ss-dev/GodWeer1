package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.PlayerTeam;

public final class PlayerTeamPrefix {
   private static final String Щ7ц = new String("This is a utility class and cannot be instantiated");

   private PlayerTeamPrefix() {
      throw new UnsupportedOperationException(Щ7ц);
   }

   public static Component getPrefix(Player player) {
      PlayerTeam team = player.getTeam();
      return (Component)(team != null ? team.getPlayerPrefix() : Component.empty());
   }
}
