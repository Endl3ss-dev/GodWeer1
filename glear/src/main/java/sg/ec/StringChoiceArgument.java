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
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class StringChoiceArgument implements ArgumentType<String> {
   private List<String> choices;

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
      StringReader remaining = new StringReader(builder.getRemaining());

      for (String choice : this.choices) {
         if (choice.toLowerCase().startsWith(remaining.getString().toLowerCase())) {
            builder.suggest(choice);
         }
      }

      return builder.buildFuture();
   }

   public String parse(StringReader reader) throws CommandSyntaxException {
      String input = reader.readUnquotedString();
      return this.choices.stream().filter(choice -> choice.equalsIgnoreCase(input)).findFirst().get();
   }

   public void setList(List<String> choices) {
      this.choices = choices;
   }
}
