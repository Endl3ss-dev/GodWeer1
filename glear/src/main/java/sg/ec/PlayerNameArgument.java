package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.Player;

public class PlayerNameArgument implements MinecraftAccess, ArgumentType<String> {
   private final PlayerNameArgument.Scope scope;

   public PlayerNameArgument(PlayerNameArgument.Scope scope) {
      this.scope = scope;
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
      StringReader remaining = new StringReader(builder.getRemaining());
      if (this.scope == PlayerNameArgument.Scope.ALL) {
         for (PlayerInfo playerInfo : MC.player.connection.getListedOnlinePlayers()) {
            if (PlayerNamePatterns.username().matcher(playerInfo.getProfile().name()).matches()
               && playerInfo.getProfile().name().toLowerCase().startsWith(remaining.getString().toLowerCase())) {
               builder.suggest(playerInfo.getProfile().name());
            }
         }
      } else {
         for (Player player : MC.level.players()) {
            if (player.getGameProfile().name().toLowerCase().startsWith(remaining.getString().toLowerCase())) {
               builder.suggest(player.getGameProfile().name());
            }
         }
      }

      return builder.buildFuture();
   }

   public static PlayerNameArgument players(PlayerNameArgument.Scope scope) {
      return new PlayerNameArgument(scope);
   }

   public String parse(StringReader reader) throws CommandSyntaxException {
      return reader.readUnquotedString();
   }

   public static enum Scope {
      ALL,
      NEARBY;
   }
}
