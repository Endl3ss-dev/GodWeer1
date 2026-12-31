package baritone.api.command.manager;

import baritone.api.IBaritone;
import baritone.api.command.ICommand;
import baritone.api.command.argument.ICommandArgument;
import baritone.api.command.registry.Registry;
import baritone.api.utils.Pair;
import java.util.List;
import java.util.stream.Stream;

public interface ICommandManager {
   ICommand getCommand(String var1);

   boolean execute(String var1);

   Stream<String> tabComplete(String var1);

   boolean execute(Pair<String, List<ICommandArgument>> var1);

   IBaritone getBaritone();

   Registry<ICommand> getRegistry();

   Stream<String> tabComplete(Pair<String, List<ICommandArgument>> var1);
}
