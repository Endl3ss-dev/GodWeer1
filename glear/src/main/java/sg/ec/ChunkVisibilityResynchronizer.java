package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.status.ChunkStatus;

public final class ChunkVisibilityResynchronizer {
   static int replayLoadedChunks(ClientChunkCache chunks, int centerX, int centerZ, int viewDistance) {
      int radius = Math.clamp((long)viewDistance, 3, 96) + 3;
      LongOpenHashSet addedChunks = chunks.addedLoadedChunks();
      LongOpenHashSet removedChunks = chunks.removedLoadedChunks();
      LongOpenHashSet addedEmptySections = chunks.addedEmptySections();
      LongOpenHashSet removedEmptySections = chunks.removedEmptySections();
      int loadedCount = 0;

      for (int chunkX = centerX - radius; chunkX <= centerX + radius; chunkX++) {
         for (int chunkZ = centerZ - radius; chunkZ <= centerZ + radius; chunkZ++) {
            LevelChunk chunk = chunks.getChunk(chunkX, chunkZ, ChunkStatus.FULL, false);
            if (chunk != null) {
               long chunkKey = chunk.getPos().pack();
               removedChunks.remove(chunkKey);
               addedChunks.add(chunkKey);
               LevelChunkSection[] sections = chunk.getSections();

               for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
                  long sectionKey = SectionPos.asLong(chunkX, chunk.getSectionYFromSectionIndex(sectionIndex), chunkZ);
                  if (sections[sectionIndex].hasOnlyAir()) {
                     removedEmptySections.remove(sectionKey);
                     addedEmptySections.add(sectionKey);
                  } else {
                     addedEmptySections.remove(sectionKey);
                     removedEmptySections.add(sectionKey);
                  }
               }

               loadedCount++;
            }
         }
      }

      return loadedCount;
   }

   public static int replayLoadedChunks(ClientLevel level, int centerX, int centerZ, int viewDistance) {
      return replayLoadedChunks(level.getChunkSource(), centerX, centerZ, viewDistance);
   }

   private ChunkVisibilityResynchronizer() {
   }
}
