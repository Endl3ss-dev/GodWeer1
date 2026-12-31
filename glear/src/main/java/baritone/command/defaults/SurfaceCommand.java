package baritone.command.defaults;

import baritone.api.IBaritone;
import baritone.api.command.Command;
import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.exception.CommandException;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.BetterBlockPos;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.world.level.block.AirBlock;

public class SurfaceCommand extends Command {
   @Override
   public List<String> getLongDesc() {
      return Arrays.asList(
         "The surface/top command tells Baritone to head towards the closest surface-like area.",
         "",
         "This can be the surface or the highest available air space, depending on circumstances.",
         "",
         "Usage:",
         "> surface - Used to get out of caves, mines, ...",
         "> top - Used to get out of caves, mines, ..."
      );
   }

   @Override
   public String getShortDesc() {
      return "Used to get out of caves, mines, ...";
   }

   @Override
   public Stream<String> tabComplete(String var1, IArgConsumer var2) {
      return Stream.empty();
   }

   @Override
   public void execute(String var1, IArgConsumer var2) throws CommandException {
      BetterBlockPos var3 = this.ctx.playerFeet();
      int sx = this.ctx.world().getSeaLevel();
      int sxx = this.ctx.world().getHeight();
      if (var3.getY() > sx && this.ctx.world().getBlockState(var3.above()).getBlock() instanceof AirBlock) {
         this.logDirect("Already at surface");
      } else {
         int sxxx = Math.max(var3.getY(), sx);

         for (int sxxxx = sxxx; sxxxx < sxx; sxxxx++) {
            BetterBlockPos sxxxxx = new BetterBlockPos(var3.getX(), sxxxx, var3.getZ());
            if (!(this.ctx.world().getBlockState(sxxxxx).getBlock() instanceof AirBlock) && sxxxxx.getY() > var3.getY()) {
               Goal sxxxxxx = new GoalBlock(sxxxxx.above());
               this.logDirect(String.format("Going to: %s", sxxxxxx.toString()));
               this.baritone.getCustomGoalProcess().setGoalAndPath(sxxxxxx);
               return;
            }
         }

         this.logDirect("No higher location found");
      }
   }

   protected SurfaceCommand(IBaritone var1) {
      super(var1, "surface", "top");
   }
}
