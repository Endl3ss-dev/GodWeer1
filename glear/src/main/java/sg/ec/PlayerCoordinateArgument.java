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

public class PlayerCoordinateArgument implements ArgumentType<Integer>, MinecraftAccess {
   private final PlayerCoordinateArgument.Axis axis;

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
      if (this.axis == PlayerCoordinateArgument.Axis.X) {
         builder.suggest((int)Math.round(MC.player.getX()));
      } else if (this.axis == PlayerCoordinateArgument.Axis.Y) {
         builder.suggest((int)Math.round(MC.player.getY()));
      } else {
         builder.suggest((int)Math.round(MC.player.getZ()));
      }

      return builder.buildFuture();
   }

   public static PlayerCoordinateArgument coordinate(PlayerCoordinateArgument.Axis axis) {
      return new PlayerCoordinateArgument(axis);
   }

   public Integer parse(StringReader reader) throws CommandSyntaxException {
      return reader.readInt();
   }

   public PlayerCoordinateArgument(PlayerCoordinateArgument.Axis axis) {
      this.axis = axis;
   }

   public static enum Axis {
      X,
      Y,
      Z;
   }
}
