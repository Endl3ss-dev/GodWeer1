package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.StringSplitter.WidthProvider;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.util.StringDecomposer;

public final class StyledTextWidthMeasurer {
   private final WidthProvider widthProvider;
   private final StyledTextWidthMeasurer.WidthAccumulator scratch;
   private final AtomicBoolean scratchInUse = new AtomicBoolean();

   private StyledTextWidthMeasurer.WidthAccumulator acquireAccumulator() {
      StyledTextWidthMeasurer.WidthAccumulator accumulator = this.scratchInUse.compareAndSet(false, true)
         ? this.scratch
         : new StyledTextWidthMeasurer.WidthAccumulator(this.widthProvider);
      accumulator.width = 0.0F;
      return accumulator;
   }

   public float measure(FormattedCharSequence sequence) {
      StyledTextWidthMeasurer.WidthAccumulator accumulator = this.acquireAccumulator();

      float var3;
      try {
         sequence.accept(accumulator);
         var3 = accumulator.width;
      } finally {
         this.releaseAccumulator(accumulator);
      }

      return var3;
   }

   private void releaseAccumulator(StyledTextWidthMeasurer.WidthAccumulator accumulator) {
      if (accumulator == this.scratch) {
         this.scratchInUse.set(false);
      }
   }

   public StyledTextWidthMeasurer(WidthProvider widthProvider) {
      this.widthProvider = widthProvider;
      this.scratch = new StyledTextWidthMeasurer.WidthAccumulator(widthProvider);
   }

   public float measure(FormattedText text) {
      StyledTextWidthMeasurer.WidthAccumulator accumulator = this.acquireAccumulator();

      float var3;
      try {
         StringDecomposer.iterateFormatted(text, Style.EMPTY, accumulator);
         var3 = accumulator.width;
      } finally {
         this.releaseAccumulator(accumulator);
      }

      return var3;
   }

   private static final class WidthAccumulator implements FormattedCharSink {
      private final WidthProvider widthProvider;
      private float width;

      private WidthAccumulator(WidthProvider widthProvider) {
         this.widthProvider = widthProvider;
      }

      public boolean accept(int index, Style style, int codePoint) {
         this.width = this.width + this.widthProvider.getWidth(codePoint, style);
         return true;
      }
   }
}
