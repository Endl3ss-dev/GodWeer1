package sg.mx;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import baritone.utils.accessor.IChunkArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(
   targets = {"net.minecraft.client.multiplayer.ClientChunkCache$Storage"}
)
public abstract class ClientChunkStorageBaritoneMixin implements IChunkArray {
   @Final
   @Shadow
   AtomicReferenceArray<LevelChunk> chunks;
   @Final
   @Shadow
   int chunkRadius;
   @Final
   @Shadow
   private int viewRange;
   @Shadow
   int viewCenterX;
   @Shadow
   int viewCenterZ;
   @Shadow
   int chunkCount;
   private static final String Етж = new String("Doing this would mutate the client's REAL loaded chunks?!");

   @Shadow
   abstract boolean inRange(int var1, int var2);

   @Shadow
   abstract int getIndex(int var1, int var2);

   @Shadow
   protected abstract void replace(int var1, LevelChunk var2);

   @Override
   public int centerX() {
      return this.viewCenterX;
   }

   @Override
   public int centerZ() {
      return this.viewCenterZ;
   }

   @Override
   public int viewDistance() {
      return this.chunkRadius;
   }

   @Override
   public AtomicReferenceArray<LevelChunk> getChunks() {
      return this.chunks;
   }

   @Override
   public void copyFrom(IChunkArray source) {
      this.viewCenterX = source.centerX();
      this.viewCenterZ = source.centerZ();
      AtomicReferenceArray<LevelChunk> sourceChunks = source.getChunks();

      for (int sourceIndex = 0; sourceIndex < sourceChunks.length(); sourceIndex++) {
         LevelChunk chunk = sourceChunks.get(sourceIndex);
         if (chunk != null) {
            ChunkPos chunkPos = chunk.getPos();
            if (this.inRange(chunkPos.x(), chunkPos.z())) {
               int targetIndex = this.getIndex(chunkPos.x(), chunkPos.z());
               if (this.chunks.get(targetIndex) != null) {
                  throw new IllegalStateException(Етж);
               }

               this.replace(targetIndex, chunk);
            }
         }
      }
   }
}
