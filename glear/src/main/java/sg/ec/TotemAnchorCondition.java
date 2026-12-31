package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class TotemAnchorCondition extends TotemCondition {
   private final PlayerTickTimer lastSeenTimer = new PlayerTickTimer();
   private boolean seenAnchor = false;
   private static final String ANCHOR_OPTION = new String("Якорь");

   @Override
   public boolean shouldEquipTotem() {
      if (!this.module.getChecksSetting().isSelected(ANCHOR_OPTION)) {
         return false;
      } else {
         BlockState anchor = NearbyBlockLookup.find(Blocks.RESPAWN_ANCHOR, Math.round(this.module.getAnchorDistanceSetting().getValue()));
         if (anchor != null) {
            this.lastSeenTimer.reset();
            this.seenAnchor = true;
            return true;
         } else {
            return this.seenAnchor && !this.lastSeenTimer.hasElapsed(this.module.getAnchorSwapDelaySetting().getValue().intValue());
         }
      }
   }
}
