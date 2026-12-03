package baritone.behavior;


import baritone.Baritone;
import baritone.api.cache.IWaypoint;
import baritone.api.cache.Waypoint;
import baritone.api.command.IBaritoneChatControl;
import baritone.api.event.events.BlockInteractEvent;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.Helper;
import baritone.utils.BlockStateInterface;
import java.util.Set;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.RunCommand;
import net.minecraft.network.chat.HoverEvent.ShowText;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;

public class WaypointBehavior extends Behavior {
   @Override
   public void onBlockInteract(BlockInteractEvent var1) {
      if (Baritone.settings().doBedWaypoints.value && var1.getType() == BlockInteractEvent.Type.USE) {
         BetterBlockPos var2 = BetterBlockPos.from(var1.getPos());
         BlockState sx = BlockStateInterface.get(this.ctx, var2);
         if (sx.getBlock() instanceof BedBlock) {
            if (sx.getValue(BedBlock.PART) == BedPart.FOOT) {
               var2 = var2.relative((Direction)sx.getValue(BedBlock.FACING));
            }

            Set<IWaypoint> sxx = this.baritone.getWorldProvider().getCurrentWorld().getWaypoints().getByTag(IWaypoint.Tag.BED);
            boolean sxxx = sxx.stream().map(IWaypoint::getLocation).filter(var2::equals).findFirst().isPresent();
            if (!sxxx) {
               this.baritone.getWorldProvider().getCurrentWorld().getWaypoints().addWaypoint(new Waypoint("bed", IWaypoint.Tag.BED, var2));
            }
         }
      }
   }

   @Override
   public void onPlayerDeath() {
      if (Baritone.settings().doDeathWaypoints.value) {
         Waypoint var1 = new Waypoint("death", IWaypoint.Tag.DEATH, this.ctx.playerFeet());
         this.baritone.getWorldProvider().getCurrentWorld().getWaypoints().addWaypoint(var1);
         MutableComponent sx = Component.literal("Death position saved.");
         sx.setStyle(
            sx.getStyle()
               .withColor(ChatFormatting.WHITE)
               .withHoverEvent(new ShowText(Component.literal("Click to goto death")))
               .withClickEvent(
                  new RunCommand(
                     String.format("%s%s goto %s @ %d", IBaritoneChatControl.FORCE_COMMAND_PREFIX, "wp", var1.getTag().getName(), var1.getCreationTimestamp())
                  )
               )
         );
         Helper.HELPER.logDirect(sx);
      }
   }

   public WaypointBehavior(baritone.Baritone var1) {
      super(var1);
   }
}
