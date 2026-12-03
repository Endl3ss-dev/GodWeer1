package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.LinkedHashMap;
import java.util.Map.Entry;

public final class TextWidthLruCache extends LinkedHashMap<String, Float> {
   private final int capacity;
   private static final float LOAD_FACTOR = 0.75F;

   public TextWidthLruCache(int capacity) {
      super(512, 0.75F, true);
      this.capacity = capacity;
   }

   @Override
   protected boolean removeEldestEntry(Entry<String, Float> eldest) {
      return this.size() > this.capacity;
   }
}
