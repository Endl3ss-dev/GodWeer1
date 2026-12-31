package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

public final class NukerBlockRegistry {
   private static final String хО0 = new String(":");
   private final Set<String> blocks = new LinkedHashSet<>();
   private static final String хОу = new String("[a-z0-9_.-]+:[a-z0-9/._-]+");
   private static final Pattern BLOCK_ID_PATTERN = Pattern.compile(хОу);

   public static String normalizeBlockId(String blockId) {
      if (blockId == null) {
         return null;
      } else {
         String normalized = blockId.trim();
         if (!normalized.contains(хО0)) {
            normalized = "minecraft:" + normalized;
         }

         return BLOCK_ID_PATTERN.matcher(normalized).matches() ? normalized : null;
      }
   }

   public synchronized void clearBlocks() {
      this.blocks.clear();
   }

   public synchronized boolean add(String blockId) {
      String normalized = normalizeBlockId(blockId);
      return normalized != null && this.blocks.add(normalized);
   }

   public synchronized List<String> copyBlocks() {
      return List.copyOf(this.blocks);
   }

   public synchronized boolean remove(String blockId) {
      return this.blocks.remove(normalizeBlockId(blockId));
   }

   public synchronized boolean contains(String blockId) {
      return this.blocks.contains(normalizeBlockId(blockId));
   }
}
