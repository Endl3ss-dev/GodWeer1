package baritone.utils.accessor;

import net.minecraft.core.BlockPos;

public interface IPlayerControllerMP {
   BlockPos getCurrentBlock();

   boolean isHittingBlock();

   void setDestroyDelay(int var1);

   void setIsHittingBlock(boolean var1);

   void callSyncCurrentPlayItem();
}
