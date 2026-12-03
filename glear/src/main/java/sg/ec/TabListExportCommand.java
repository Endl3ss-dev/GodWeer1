package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import net.minecraft.ChatFormatting;
import net.minecraft.Optionull;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.PlayerTeam;

public class TabListExportCommand extends ClientCommand implements MinecraftAccess {
   private static final String Зцо = new String("parse");
   private static final String ЗцЪ = new String(" ");
   private static final String Зцй = new String("\n");
   private static final String ЗцЯ = new String(":");
   private static final String ЗцЦ = new String("-");
   private static final String Зц4 = new String("yyyy-MM-dd_HH-mm-ss");
   private static final Comparator<PlayerInfo> Щ = Comparator.<PlayerInfo>comparingInt(var0 -> -var0.getTabListOrder())
      .thenComparingInt(var0 -> var0.getGameMode() == GameType.SPECTATOR ? 1 : 0)
      .thenComparing(var0 -> (String)Optionull.mapOrDefault(var0.getTeam(), PlayerTeam::getName, ""))
      .thenComparing(var0 -> var0.getProfile().name(), String::compareToIgnoreCase);

   public TabListExportCommand() {
      super(Зцо);
   }

   @Override
   public void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1) {
      var1.executes(
         var0 -> {
            StringBuilder var1x = new StringBuilder();

            for (PlayerInfo var3 : MC.player.connection.getListedOnlinePlayers().stream().sorted(Щ).toList()) {
               if (PlayerNamePatterns.username().matcher(var3.getProfile().name()).matches()) {
                  var1x.append(ChatFormatting.stripFormatting(var3.getTeam().getPlayerPrefix().getString()))
                     .append(ЗцЪ)
                     .append(var3.getProfile().name())
                     .append(Зцй);
               }
            }

            new RawTextConfigFile(
                  "dimasik/parse/" + MC.player.connection.getServerData().ip.toLowerCase().replace(ЗцЯ, ЗцЦ),
                  LocalDateTime.now().format(DateTimeFormatter.ofPattern(Зц4)),
                  var1x.toString()
               )
               .save();
            return 1;
         }
      );
   }
}
