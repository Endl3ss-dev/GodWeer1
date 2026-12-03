package baritone.command.manager;

import baritone.api.IBaritone;
import baritone.api.command.ICommand;
import baritone.api.command.argument.ICommandArgument;
import baritone.api.command.exception.CommandException;
import baritone.api.command.exception.CommandUnhandledException;
import baritone.api.command.exception.ICommandException;
import baritone.api.command.helpers.TabCompleteHelper;
import baritone.api.command.manager.ICommandManager;
import baritone.api.command.registry.Registry;
import baritone.api.utils.Pair;
import baritone.command.argument.ArgConsumer;
import baritone.command.argument.CommandArguments;
import baritone.command.defaults.DefaultCommands;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public class CommandManager implements ICommandManager {
   private final Registry<ICommand> registry = new Registry<>();
   private final baritone.Baritone baritone;

   @Override
   public Stream<String> tabComplete(Pair<String, List<ICommandArgument>> var1) {
      CommandManager.ExecutionWrapper var2 = this.from(var1);
      return var2 == null ? Stream.empty() : var2.tabComplete();
   }

   private CommandManager.ExecutionWrapper from(Pair<String, List<ICommandArgument>> var1) {
      String var2 = var1.first();
      ArgConsumer var3 = new ArgConsumer(this, var1.second());
      ICommand var4 = this.getCommand(var2);
      return var4 == null ? null : new CommandManager.ExecutionWrapper(var4, var2, var3);
   }

   public CommandManager(baritone.Baritone var1) {
      this.baritone = var1;
      DefaultCommands.createAll(var1).forEach(this.registry::register);
   }

   @Override
   public Registry<ICommand> getRegistry() {
      return this.registry;
   }

   @Override
   public Stream<String> tabComplete(String var1) {
      Pair var2 = expand(var1, true);
      String var3 = (String)var2.first();
      List var4 = (List)var2.second();
      return var4.isEmpty() ? new TabCompleteHelper().addCommands(this.baritone.getCommandManager()).filterPrefix(var3).stream() : this.tabComplete(var2);
   }

   @Override
   public boolean execute(Pair<String, List<ICommandArgument>> var1) {
      CommandManager.ExecutionWrapper var2 = this.from(var1);
      if (var2 != null) {
         var2.execute();
      }

      return var2 != null;
   }

   @Override
   public ICommand getCommand(String var1) {
      for (ICommand var3 : this.registry.entries) {
         if (var3.getNames().contains(var1.toLowerCase(Locale.US))) {
            return var3;
         }
      }

      return null;
   }

   @Override
   public IBaritone getBaritone() {
      return this.baritone;
   }

   @Override
   public boolean execute(String var1) {
      return this.execute(expand(var1));
   }

   private static Pair<String, List<ICommandArgument>> expand(String var0, boolean var1) {
      String var2 = var0.split("\\s", 2)[0];
      List var3 = CommandArguments.from(var0.substring(var2.length()), var1);
      return new Pair<>(var2, var3);
   }

   public static Pair<String, List<ICommandArgument>> expand(String var0) {
      return expand(var0, false);
   }

   private static final class ExecutionWrapper {
      private ICommand command;
      private String label;
      private ArgConsumer args;

      private Stream<String> tabComplete() {
         try {
            return this.command.tabComplete(this.label, this.args);
         } catch (CommandException var2) {
         } catch (Throwable var3) {
            var3.printStackTrace();
         }

         return Stream.empty();
      }

      private ExecutionWrapper(ICommand var1, String var2, ArgConsumer var3) {
         this.command = var1;
         this.label = var2;
         this.args = var3;
      }

      private void execute() {
         try {
            this.command.execute(this.label, this.args);
         } catch (Throwable var3) {
            ICommandException var2 = (ICommandException)(var3 instanceof ICommandException ? (ICommandException)var3 : new CommandUnhandledException(var3));
            var2.handle(this.command, this.args.getArgs());
         }
      }
   }
}
