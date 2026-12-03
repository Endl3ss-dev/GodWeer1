package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.ArrayList;
import java.util.List;
import java.util.function.ToDoubleFunction;
public final class LyricWrapping {
   private static final String WORD_SEPARATOR = new String("\\s+");

   static List<LyricWrapping.WrappedLine> wrap(List<String> lines, float maxWidth, ToDoubleFunction<String> measureWidth) {
      List<LyricWrapping.WrappedLine> fragments = new ArrayList<>();

      for (int lineIndex = 0; lineIndex < lines.size(); lineIndex++) {
         String[] words = lines.get(lineIndex).strip().split(WORD_SEPARATOR);
         StringBuilder fragment = new StringBuilder();
         int firstWordIndex = 0;
         int wordCount = 0;

         for (int wordIndex = 0; wordIndex < words.length; wordIndex++) {
            String word = words[wordIndex];
            String extendedFragment = fragment.isEmpty() ? word : fragment + " " + word;
            if (!fragment.isEmpty() && measureWidth.applyAsDouble(extendedFragment) > (double)maxWidth) {
               fragments.add(new LyricWrapping.WrappedLine(fragment.toString(), lineIndex, firstWordIndex, wordCount));
               fragment.setLength(0);
               firstWordIndex = wordIndex;
               wordCount = 0;
            }

            if (!(measureWidth.applyAsDouble(word) > (double)maxWidth)) {
               if (!fragment.isEmpty()) {
                  fragment.append(' ');
               }

               fragment.append(word);
               wordCount++;
            } else {
               int start = 0;

               while (start < word.length()) {
                  int end = start;

                  int nextCodePoint;
                  do {
                     nextCodePoint = end + Character.charCount(word.codePointAt(end));
                     if (end > start && measureWidth.applyAsDouble(word.substring(start, nextCodePoint)) > (double)maxWidth) {
                        break;
                     }

                     end = nextCodePoint;
                  } while (nextCodePoint < word.length());

                  fragments.add(new LyricWrapping.WrappedLine(word.substring(start, end), lineIndex, wordIndex, 1));
                  start = end;
               }

               firstWordIndex = wordIndex + 1;
            }
         }

         if (!fragment.isEmpty()) {
            fragments.add(new LyricWrapping.WrappedLine(fragment.toString(), lineIndex, firstWordIndex, wordCount));
         }
      }

      return List.copyOf(fragments);
   }

   static int findFragment(List<LyricWrapping.WrappedLine> fragments, int lineIndex, int wordIndex, float wordProgress) {
      int firstFragment = -1;
      int matchingFragments = 0;

      for (int index = 0; index < fragments.size(); index++) {
         LyricWrapping.WrappedLine fragment = fragments.get(index);
         if (fragment.line() == lineIndex) {
            if (firstFragment < 0) {
               firstFragment = index;
            }

            if (wordIndex < 0) {
               return firstFragment;
            }

            if (wordIndex >= fragment.wordOffset() && wordIndex < fragment.wordOffset() + fragment.words() && matchingFragments++ == 0) {
               firstFragment = index;
            }
         }
      }

      return firstFragment < 0
         ? 0
         : firstFragment
            + (matchingFragments > 1 ? Math.min(matchingFragments - 1, (int)(Math.clamp(wordProgress, 0.0F, 1.0F) * (float)matchingFragments)) : 0);
   }

   private LyricWrapping() {
   }

   static record WrappedLine(String text, int line, int wordOffset, int words) {
   }
}
