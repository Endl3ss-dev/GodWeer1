package baritone.command.defaults;

import baritone.api.IBaritone;
import baritone.api.command.Command;
import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.exception.CommandException;
import baritone.api.command.exception.CommandInvalidStateException;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalInverted;
import baritone.api.process.ICustomGoalProcess;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class InvertCommand extends Command {
   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "The invert command tells Baritone to head away from the current goal rather than towards it.", "", "Usage:", "> invert - Invert the current goal."
      );
   }

   @Override
   public Stream<String> tabComplete(String var1, IArgConsumer var2) {
      return Stream.empty();
   }

   @Override
   public void execute(String var1, IArgConsumer var2) throws CommandException {
      var2.requireMax(0);
      ICustomGoalProcess var3 = this.baritone.getCustomGoalProcess();
      Goal sx;
      if ((sx = var3.getGoal()) == null) {
         throw new CommandInvalidStateException("No goal");
      } else {
         if (sx instanceof GoalInverted) {
            sx = ((GoalInverted)sx).origin;
         } else {
            sx = new GoalInverted(sx);
         }

         var3.setGoalAndPath(sx);
         this.logDirect(String.format("Goal: %s", sx.toString()));
      }
   }

   public InvertCommand(IBaritone var1) {
      super(var1, "invert");
   }

   @Override
   public String getShortDesc() {
      return "Run away from the current goal";
   }
}
