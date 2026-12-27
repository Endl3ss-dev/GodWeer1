package baritone.command.defaults;

import baritone.api.IBaritone;
import baritone.api.cache.IWaypoint;
import baritone.api.command.Command;
import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.datatypes.ForWaypoints;
import baritone.api.command.exception.CommandException;
import baritone.api.command.exception.CommandInvalidStateException;
import baritone.api.utils.BetterBlockPos;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class FarmCommand extends Command {
   public FarmCommand(IBaritone var1) {
      super(var1, "farm");
   }

   @Override
   public String getShortDesc() {
      return "Farm nearby crops";
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "The farm command starts farming nearby plants. It harvests mature crops and plants new ones.",
         "",
         "Usage:",
         "> farm - farms every crop it can find.",
         "> farm <range> - farm crops within range from the starting position.",
         "> farm <range> <waypoint> - farm crops within range from waypoint."
      );
   }

   @Override
   public Stream<String> tabComplete(String var1, IArgConsumer var2) {
      return Stream.empty();
   }

   @Override
   public void execute(String var1, IArgConsumer var2) throws CommandException {
      var2.requireMax(2);
      int var3 = 0;
      BetterBlockPos sx = null;
      if (var2.has(1)) {
         var3 = var2.getAs(Integer.class);
      }

      if (var2.has(1)) {
         IWaypoint[] sxx = var2.getDatatypeFor(ForWaypoints.INSTANCE);
         IWaypoint sxxx = null;
         switch (sxx.length) {
            case 0:
               throw new CommandInvalidStateException("No waypoints found");
            case 1:
               sxxx = sxx[0];
               sx = sxxx.getLocation();
               break;
            default:
               throw new CommandInvalidStateException("Multiple waypoints were found");
         }
      }

      this.baritone.getFarmProcess().farm(var3, sx);
      this.logDirect("Farming");
   }
}
