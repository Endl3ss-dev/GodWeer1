package baritone.command.defaults;

import baritone.api.IBaritone;
import baritone.api.command.Command;
import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.exception.CommandException;
import baritone.api.utils.BetterBlockPos;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class RenderCommand extends Command {
   @Override
   public Stream<String> tabComplete(String var1, IArgConsumer var2) {
      return Stream.empty();
   }

   @Override
   public void execute(String var1, IArgConsumer var2) throws CommandException {
      var2.requireMax(0);
      BetterBlockPos var3 = this.ctx.playerFeet();
      int sx = ((Integer)this.ctx.minecraft().options.renderDistance().get() + 1) * 16;
      this.ctx
         .minecraft()
         .levelExtractor
         .setBlocksDirty(var3.x - sx, this.ctx.world().getMinY(), var3.z - sx, var3.x + sx, this.ctx.world().getMaxY(), var3.z + sx);
      this.logDirect("Done");
   }

   @Override
   public String getShortDesc() {
      return "Fix glitched chunks";
   }

   @Override
   public List<String> getLongDesc() {
      return Arrays.asList("The render command fixes glitched chunk rendering without having to reload all of them.", "", "Usage:", "> render");
   }

   public RenderCommand(IBaritone var1) {
      super(var1, "render");
   }
}
