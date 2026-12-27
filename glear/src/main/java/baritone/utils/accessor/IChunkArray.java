package baritone.utils.accessor;

import java.util.concurrent.atomic.AtomicReferenceArray;
import net.minecraft.world.level.chunk.LevelChunk;

public interface IChunkArray {
   int centerZ();

   AtomicReferenceArray<LevelChunk> getChunks();

   int centerX();

   int viewDistance();

   void copyFrom(IChunkArray var1);
}
