package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.core.BlockPos;

public class ObsidianPlacedEvent extends CancellableEvent implements Event {
   BlockPos position;

   public BlockPos getPosition() {
      return this.position;
   }

   public ObsidianPlacedEvent(BlockPos position) {
      this.position = position;
   }
}
