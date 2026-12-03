package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import net.minecraft.util.FormattedCharSequence;

public final class VisualOrderSequenceCache {
   private static final int CAPACITY = 2048;
   private static final Long2ObjectOpenHashMap<FormattedCharSequence> sequences = new Long2ObjectOpenHashMap();

   public static synchronized FormattedCharSequence get(long key) {
      return (FormattedCharSequence)sequences.get(key);
   }

   private VisualOrderSequenceCache() {
   }

   public static synchronized void put(long key, FormattedCharSequence sequence) {
      if (sequences.size() >= 2048) {
         sequences.clear();
      }

      sequences.put(key, sequence);
   }

   public static synchronized void clear() {
      sequences.clear();
   }
}
