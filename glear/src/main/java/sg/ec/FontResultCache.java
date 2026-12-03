package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.longs.Long2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Reference2LongLinkedOpenHashMap;
import java.util.List;
import net.minecraft.client.gui.Font.PreparedText;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class FontResultCache {
   private static final int CAPACITY = 2048;
   private final Long2ObjectLinkedOpenHashMap<PreparedText> preparedTexts = new Long2ObjectLinkedOpenHashMap();
   private final Long2ObjectLinkedOpenHashMap<List<FormattedCharSequence>> splitLines = new Long2ObjectLinkedOpenHashMap();
   private final Long2IntLinkedOpenHashMap sequenceWidths = createWidthMap();
   private final Long2IntLinkedOpenHashMap textWidths = createWidthMap();
   private final Reference2LongLinkedOpenHashMap<FormattedCharSequence> sequenceKeys = new Reference2LongLinkedOpenHashMap();
   private boolean sequenceObfuscated;
   private int fontRevision = -1;
   private Language language;
   private long pendingPreparedKey;
   private boolean pendingPrepared;
   private long pendingSplitKey;
   private boolean pendingSplit;
   private long pendingSequenceKey;
   private boolean pendingSequenceWidth;
   private long pendingTextKey;
   private boolean pendingTextWidth;
   private static final int SEQUENCE_WIDTH_MISS = Integer.MIN_VALUE;
   private static final int TEXT_WIDTH_MISS = Integer.MIN_VALUE;
   private static final int MAP_MISS = Integer.MIN_VALUE;

   public void lookupSplit(FormattedText text, int maxWidth, CallbackInfoReturnable<List<FormattedCharSequence>> result) {
      this.pendingSplit = false;
      if (FontCacheKeys.enabled) {
         this.ensureCurrentRevision();
         long key = FontCacheKeys.mix(FontCacheKeys.hashText(text), maxWidth);
         List cachedLines = (List)this.splitLines.getAndMoveToFirst(key);
         if (cachedLines != null) {
            FontCacheKeys.splitHits++;
            result.setReturnValue(cachedLines);
         } else {
            this.pendingSplitKey = key;
            this.pendingSplit = true;
         }
      }
   }

   private void ensureCurrentRevision() {
      int currentRevision = FontCacheRevision.revision;
      Language currentLanguage = Language.getInstance();
      if (currentRevision != this.fontRevision || currentLanguage != this.language) {
         this.sequenceKeys.clear();
         this.preparedTexts.clear();
         this.splitLines.clear();
         this.sequenceWidths.clear();
         this.textWidths.clear();
         this.fontRevision = currentRevision;
         this.language = currentLanguage;
      }
   }

   private static Long2IntLinkedOpenHashMap createWidthMap() {
      Long2IntLinkedOpenHashMap widthMap = new Long2IntLinkedOpenHashMap();
      widthMap.defaultReturnValue(Integer.MIN_VALUE);
      return widthMap;
   }

   public void storeSplit(List<FormattedCharSequence> lines) {
      if (this.pendingSplit) {
         this.pendingSplit = false;
         if (lines != null) {
            if (this.splitLines.size() >= 2048) {
               this.splitLines.removeLast();
            }

            this.splitLines.putAndMoveToFirst(this.pendingSplitKey, lines);
            FontCacheKeys.splitStores++;
         }
      }
   }

   public void lookupPrepared(
      FormattedCharSequence sequence,
      float x,
      float y,
      int color,
      boolean shadow,
      boolean inverseDepth,
      int backgroundColor,
      CallbackInfoReturnable<PreparedText> result
   ) {
      this.pendingPrepared = false;
      if (FontCacheKeys.enabled) {
         this.ensureCurrentRevision();
         long key = this.hashSequence(sequence);
         if (!this.sequenceObfuscated) {
            key = FontCacheKeys.mix(key, Float.floatToRawIntBits(x));
            key = FontCacheKeys.mix(key, Float.floatToRawIntBits(y));
            key = FontCacheKeys.mix(key, color);
            key = FontCacheKeys.mix(key, backgroundColor);
            key = FontCacheKeys.mix(key, (shadow ? 1 : 0) | (inverseDepth ? 2 : 0));
            PreparedText cachedText = (PreparedText)this.preparedTexts.getAndMoveToFirst(key);
            if (cachedText != null) {
               FontCacheKeys.preparedHits++;
               result.setReturnValue(cachedText);
            } else {
               this.pendingPreparedKey = key;
               this.pendingPrepared = true;
            }
         }
      }
   }

   public void storePrepared(PreparedText preparedText) {
      if (this.pendingPrepared) {
         this.pendingPrepared = false;
         if (preparedText != null) {
            if (this.preparedTexts.size() >= 2048) {
               this.preparedTexts.removeLast();
            }

            this.preparedTexts.putAndMoveToFirst(this.pendingPreparedKey, preparedText);
            FontCacheKeys.preparedStores++;
         }
      }
   }

   public void storeTextWidth(int width) {
      if (this.pendingTextWidth) {
         this.pendingTextWidth = false;
         if (this.textWidths.size() >= 2048) {
            this.textWidths.removeLastInt();
         }

         this.textWidths.putAndMoveToFirst(this.pendingTextKey, width);
         FontCacheKeys.widthStores++;
      }
   }

   public void lookupTextWidth(FormattedText text, CallbackInfoReturnable<Integer> result) {
      this.pendingTextWidth = false;
      if (FontCacheKeys.enabled) {
         this.ensureCurrentRevision();
         long key = FontCacheKeys.hashText(text);
         int cachedWidth = this.textWidths.getAndMoveToFirst(key);
         if (cachedWidth != Integer.MIN_VALUE) {
            FontCacheKeys.widthHits++;
            result.setReturnValue(cachedWidth);
         } else {
            this.pendingTextKey = key;
            this.pendingTextWidth = true;
         }
      }
   }

   public void storeSequenceWidth(int width) {
      if (this.pendingSequenceWidth) {
         this.pendingSequenceWidth = false;
         if (this.sequenceWidths.size() >= 2048) {
            this.sequenceWidths.removeLastInt();
         }

         this.sequenceWidths.putAndMoveToFirst(this.pendingSequenceKey, width);
         FontCacheKeys.widthStores++;
      }
   }

   private long hashSequence(FormattedCharSequence sequence) {
      long cachedKey = this.sequenceKeys.getAndMoveToFirst(sequence);
      this.sequenceObfuscated = false;
      if (cachedKey != 0L) {
         return cachedKey;
      } else {
         FontCacheKeys.SequenceHasher hasher = FontCacheKeys.hashSequenceWithFlags(sequence);
         this.sequenceObfuscated = hasher.obfuscated;
         if (!this.sequenceObfuscated && hasher.hash != 0L) {
            if (this.sequenceKeys.size() >= 2048) {
               this.sequenceKeys.removeLastLong();
            }

            this.sequenceKeys.putAndMoveToFirst(sequence, hasher.hash);
         }

         return hasher.hash;
      }
   }

   public void lookupSequenceWidth(FormattedCharSequence sequence, CallbackInfoReturnable<Integer> result) {
      this.pendingSequenceWidth = false;
      if (FontCacheKeys.enabled) {
         this.ensureCurrentRevision();
         long key = this.hashSequence(sequence);
         if (!this.sequenceObfuscated) {
            int cachedWidth = this.sequenceWidths.getAndMoveToFirst(key);
            if (cachedWidth != Integer.MIN_VALUE) {
               FontCacheKeys.widthHits++;
               result.setReturnValue(cachedWidth);
            } else {
               this.pendingSequenceKey = key;
               this.pendingSequenceWidth = true;
            }
         }
      }
   }
}
