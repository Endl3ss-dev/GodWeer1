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

public class ModuleNameArgument implements ArgumentType<String> {
   private static final String хОI = new String("\"");

   public static ModuleNameArgument modules() {
      return new ModuleNameArgument();
   }

   public String parse(StringReader reader) throws CommandSyntaxException {
      String name = reader.readString();
      return DimasikClient.getInstance()
         .getManagers()
         .getModules()
         .stream()
         .filter(module -> module.getName().equals(name.replace(хОI, "")))
         .findFirst()
         .get()
         .getName();
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
      for (Module module : DimasikClient.getInstance().getManagers().getModules()) {
         if (module.getName().toLowerCase().startsWith(builder.getRemaining().toLowerCase())) {
            builder.suggest("\"" + module.getName() + "\"");
         }
      }

      return builder.buildFuture();
   }
}
