package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import dimasik.script.api.Block;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.state.BlockState;
public final class ScriptBlockUpdates {
   private static ClientLevel world;
   private static long revision;
   private static final String BLOCK_PLACED_EVENT = new String("blockPlaced");
   private static final String BLOCK_BROKEN_EVENT = new String("blockBroken");
   private static final String BLOCK_CHANGED_CLASSIFICATION = new String("blockChanged");
   private static int droppedUpdates;
   private static final String X_KEY = new String("x");
   private static final String Y_KEY = new String("y");
   private static final String Z_KEY = new String("z");
   private static final String TYPE_KEY = new String("type");
   private static final String PREVIOUS_TYPE_KEY = new String("previousType");
   private static final String AIR_KEY = new String("air");
   private static final String PREVIOUS_AIR_KEY = new String("previousAir");
   private static final String PREVIOUS_FROM_SERVER_KEY = new String("previousFromServer");
   private static final String SOURCE_KEY = new String("source");
   private static final String SERVER_SOURCE = new String("server");
   private static final String CHANGE_CLASSIFICATION_KEY = new String("_change");
   private static final String DRAIN_CLASSIFICATION_KEY = new String("_change");
   private static final String BLOCK_UPDATE_EVENT = new String("blockUpdate");
   private static final String BLOCK_CHANGED_EVENT = new String("blockChanged");
   private static final String GENERIC_CHANGE_EVENT = new String("blockChanged");
   private static final Map<BlockPos, BlockState> cachedStates = new LinkedHashMap<>();
   private static final Map<BlockPos, Long> serverRevisions = new HashMap<>();
   private static final ArrayDeque<Entry<BlockPos, Map<String, String>>> pendingUpdates = new ArrayDeque<>();

   private static boolean isChunkLoaded(BlockPos position) {
      return world != null && world.getChunkSource().hasChunk(position.getX() >> 4, position.getZ() >> 4);
   }

   static void onChunkUnloaded(ClientLevel level, int chunkX, int chunkZ) {
      if (level == world) {
         cachedStates.keySet().removeIf(var2x -> var2x.getX() >> 4 == chunkX && var2x.getZ() >> 4 == chunkZ);
         serverRevisions.keySet().removeIf(var2x -> var2x.getX() >> 4 == chunkX && var2x.getZ() >> 4 == chunkZ);
         pendingUpdates.removeIf(var2x -> var2x.getKey().getX() >> 4 == chunkX && var2x.getKey().getZ() >> 4 == chunkZ);
      }
   }

   static void rememberBeforeInteraction(BlockPos position) {
      syncWorld();
      if (isChunkLoaded(position) && !cachedStates.containsKey(position)) {
         cacheState(position.immutable(), world.getBlockState(position));
      }
   }

   static long getRevision() {
      syncWorld();
      return revision;
   }

   static void syncWorld() {
      ClientLevel currentWorld = Minecraft.getInstance().level;
      if (world != currentWorld) {
         world = currentWorld;
         cachedStates.clear();
         serverRevisions.clear();
         pendingUpdates.clear();
         droppedUpdates = 0;
      }
   }

   static void onServerBlockUpdate(ClientLevel level, BlockPos position, BlockState state) {
      if (Minecraft.getInstance().isSameThread() && level == Minecraft.getInstance().level) {
         syncWorld();
         BlockPos immutablePosition = position.immutable();
         BlockState cachedState = cachedStates.remove(immutablePosition);
         boolean previousFromServer = serverRevisions.containsKey(immutablePosition);
         BlockState previousState = cachedState == null ? level.getBlockState(position) : cachedState;
         serverRevisions.put(immutablePosition, ++revision);
         cacheState(immutablePosition, state);
         String classification = previousState.equals(state)
            ? ""
            : (
               previousState.isAir() && !state.isAir()
                  ? BLOCK_PLACED_EVENT
                  : (!previousState.isAir() && state.isAir() ? BLOCK_BROKEN_EVENT : BLOCK_CHANGED_CLASSIFICATION)
            );
         Map<String, String> eventData = Map.ofEntries(
            Map.entry(X_KEY, position.getX() + ""),
            Map.entry(Y_KEY, position.getY() + ""),
            Map.entry(Z_KEY, position.getZ() + ""),
            Map.entry(TYPE_KEY, BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString()),
            Map.entry(PREVIOUS_TYPE_KEY, BuiltInRegistries.BLOCK.getKey(previousState.getBlock()).toString()),
            Map.entry(AIR_KEY, state.isAir() + ""),
            Map.entry(PREVIOUS_AIR_KEY, previousState.isAir() + ""),
            Map.entry(PREVIOUS_FROM_SERVER_KEY, previousFromServer + ""),
            Map.entry(SOURCE_KEY, SERVER_SOURCE),
            Map.entry(CHANGE_CLASSIFICATION_KEY, classification)
         );
         if (pendingUpdates.size() == 1024) {
            pendingUpdates.removeFirst();
            droppedUpdates++;
         }

         pendingUpdates.addLast(Map.entry(immutablePosition, eventData));
      }
   }

   static int drainEvents(BiConsumer<String, Map<String, String>> dispatcher) {
      syncWorld();
      int droppedCount = droppedUpdates;
      droppedUpdates = 0;
      List<Entry<BlockPos, Map<String, String>>> updates = List.copyOf(pendingUpdates);
      pendingUpdates.clear();
      ClientLevel dispatchWorld = world;

      for (Entry update : updates) {
         if (Minecraft.getInstance().level != dispatchWorld) {
            break;
         }

         HashMap mutableData = new HashMap((Map)update.getValue());
         String classification = (String)mutableData.remove(DRAIN_CLASSIFICATION_KEY);
         Map eventData = Map.copyOf(mutableData);
         dispatcher.accept(BLOCK_UPDATE_EVENT, eventData);
         if (!classification.isEmpty()) {
            dispatcher.accept(BLOCK_CHANGED_EVENT, eventData);
            if (!classification.equals(GENERIC_CHANGE_EVENT)) {
               dispatcher.accept(classification, eventData);
            }
         }
      }

      return droppedCount;
   }

   private static void cacheState(BlockPos position, BlockState state) {
      cachedStates.put(position, state);
      if (cachedStates.size() > 4096) {
         BlockPos oldestPosition = cachedStates.keySet().iterator().next();
         cachedStates.remove(oldestPosition);
         serverRevisions.remove(oldestPosition);
      }
   }

   static Block findUpdatedBlock(int x, int y, int z, String blockType, long baselineRevision) {
      syncWorld();
      BlockPos position = new BlockPos(x, y, z);
      BlockState state = cachedStates.get(position);
      if (isChunkLoaded(position) && state != null && serverRevisions.getOrDefault(position, 0L) > baselineRevision) {
         String actualType = BuiltInRegistries.BLOCK.getKey(state.getBlock()).toString();
         return actualType.equals(blockType) ? new Block(true, x, y, z, actualType, state.isAir(), state.isSolidRender()) : null;
      } else {
         return null;
      }
   }
}
