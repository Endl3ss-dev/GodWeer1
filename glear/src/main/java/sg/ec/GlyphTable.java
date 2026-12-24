package sg.ec;

import java.util.HashMap;
import java.util.Map;

/** Font-local lookup built at load time. Allocate only the Unicode pages a font actually uses. */
final class GlyphTable<T> {
   private final Object[][] pages = new Object[256][];
   private final Map<Integer, T> outsideBmp = new HashMap<>();

   void put(int codePoint, T value) {
      if ((codePoint >>> 16) != 0) {
         outsideBmp.put(codePoint, value);
         return;
      }
      int index = codePoint >>> 8;
      if (pages[index] == null) pages[index] = new Object[256];
      pages[index][codePoint & 255] = value;
   }

   @SuppressWarnings("unchecked") // Only put(int, T) writes to the pages.
   T get(int codePoint) {
      if ((codePoint >>> 16) != 0) return outsideBmp.get(codePoint);
      Object[] page = pages[codePoint >>> 8];
      return page == null ? null : (T)page[codePoint & 255];
   }
}
