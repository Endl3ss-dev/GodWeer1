package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;

public final class TargetBlockHistory {
   private static final int HISTORY_TICKS = 60;
   private final Set<BlockPos> blocks = new HashSet<>();
   private UUID targetId;
   private BlockPos anchor;
   private int lastTick = -1;
   private int expiresAtTick;
   private static final double MAX_ANCHOR_DISTANCE_SQUARED = 4.0;

   private boolean sameTarget(UUID targetId, BlockPos position) {
      return this.targetId != null && this.targetId.equals(targetId) && position != null && this.anchor.distSqr(position) <= 4.0;
   }

   public void clear() {
      this.blocks.clear();
      this.targetId = null;
      this.anchor = null;
      this.lastTick = -1;
      this.expiresAtTick = 0;
   }

   public boolean contains(UUID targetId, BlockPos position, BlockPos block, int tick) {
      return this.sameTarget(targetId, position) && tick >= this.lastTick && tick < this.expiresAtTick && this.blocks.contains(block);
   }

   public void update(UUID targetId, BlockPos position, int tick, boolean extend) {
      if (this.sameTarget(targetId, position) && tick >= this.lastTick && tick < this.expiresAtTick) {
         this.lastTick = tick;
         if (extend) {
            this.expiresAtTick = tick + 60;
         }
      } else {
         this.clear();
      }
   }

   public void remember(UUID targetId, BlockPos position, BlockPos block, int tick) {
      this.update(targetId, position, tick, false);
      if (targetId != null && position != null && block != null) {
         this.targetId = targetId;
         if (this.anchor == null) {
            this.anchor = position.immutable();
         }

         this.lastTick = tick;
         this.expiresAtTick = tick + 60;
         this.blocks.add(block.immutable());
      }
   }
}
