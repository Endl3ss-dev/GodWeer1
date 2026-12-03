package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;

public abstract class ClientCommand {
   private final String name;
   private final String[] aliases;
   private String description;
   private List<ClientCommand.HelpEntry> helpEntries = List.of();
   private static final String Ев6 = new String("help");
   private static final String Ев8 = new String(", ");
   private static final String Евю = new String("Описание отсутствует");
   private static final String Евм = new String("<...> — обязательно, [...] — необязательно");

   public void addHelp(LiteralArgumentBuilder<ClientSuggestionProvider> root, Supplier<String> prefix) {
      if (root.getCommand() == null) {
         root.executes(context -> this.printHelp(prefix.get()));
      }

      root.then(this.literal(Ев6).executes(context -> this.printHelp(prefix.get())));
   }

   public void setDescription(String description) {
      this.description = description;
   }

   public abstract void build(LiteralArgumentBuilder<ClientSuggestionProvider> var1);

   public String[] getAliases() {
      return this.aliases;
   }

   public int printHelp(String prefix) {
      String commandName = prefix + this.name;
      String aliasText = this.aliases.length == 0 ? "" : " | Алиасы: " + String.join(Ев8, Arrays.stream(this.aliases).map(alias -> prefix + alias).toList());
      ChatMessages.show("Помощь по " + commandName + aliasText);
      ChatMessages.show(this.description != null && !this.description.isBlank() ? this.description : Евю);
      ChatMessages.show(Евм);
      if (this.helpEntries.isEmpty()) {
         ChatMessages.show(commandName);
         return 1;
      } else {
         for (ClientCommand.HelpEntry entry : this.helpEntries) {
            String syntax = entry.syntax().isBlank() ? commandName : commandName + " " + entry.syntax();
            ChatMessages.show(syntax + " — " + entry.description());
         }

         return 1;
      }
   }

   protected <T> RequiredArgumentBuilder<ClientSuggestionProvider, T> argument(String name, ArgumentType<T> type) {
      return RequiredArgumentBuilder.argument(name, type);
   }

   public void setHelpEntries(ClientCommand.HelpEntry... entries) {
      this.helpEntries = List.copyOf(Arrays.asList(entries));
   }

   public ClientCommand(String name, String... aliases) {
      this.name = name;
      this.aliases = aliases;
   }

   public LiteralArgumentBuilder<ClientSuggestionProvider> literal(String name) {
      return LiteralArgumentBuilder.literal(name);
   }

   public String getDescription() {
      return this.description;
   }

   public List<ClientCommand.HelpEntry> getHelpEntries() {
      return this.helpEntries;
   }

   public String getName() {
      return this.name;
   }

   public static record HelpEntry(String syntax, String description) {
   }
}
