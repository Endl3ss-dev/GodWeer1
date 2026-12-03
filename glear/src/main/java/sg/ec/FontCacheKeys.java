package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import java.util.List;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FormattedText.StyledContentConsumer;
import net.minecraft.network.chat.contents.PlainTextContents;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;

public final class FontCacheKeys {
   private static final long COMPONENT_HASH_SEED = 1469598103934665603L;
   public static long preparedHits;
   public static long preparedStores;
   public static long splitHits;
   public static long splitStores;
   public static long widthHits;
   public static long widthStores;
   private static final long HASH_SEED = 1469598103934665603L;
   private static final long EMPTY_KEY = 0L;
   private static final long UNCACHED_KEY = 0L;
   private static final long UNSUPPORTED_CONTENT = -7046029254386353131L;
   private static final long STYLE_HASH_PRIME = 1099511628211L;
   private static final long NONLITERAL_CONTENT = -7046029254386353131L;
   private static final long CHARACTER_HASH_PRIME = 1099511628211L;
   private static final long UNSUPPORTED_SIBLING = -7046029254386353131L;
   private static final long UNSUPPORTED_TREE = -7046029254386353131L;
   private static final long UNSIGNED_INT_MASK = 4294967295L;
   private static final long MIX_PRIME = 1099511628211L;
   private static final int WIDTH_MISS = Integer.MIN_VALUE;
   public static volatile boolean enabled = true;

   public static FontCacheKeys.SequenceHasher hashSequenceWithFlags(FormattedCharSequence sequence) {
      FontCacheKeys.SequenceHasher hasher = new FontCacheKeys.SequenceHasher();
      sequence.accept(hasher);
      return hasher;
   }

   public static long hashText(FormattedText text) {
      if (text instanceof Component component) {
         long componentHash = hashLiteralComponent(component, 1469598103934665603L);
         if (componentHash != -7046029254386353131L) {
            return componentHash;
         }
      }

      FontCacheKeys.StyledTextHasher hasher = new FontCacheKeys.StyledTextHasher();
      text.visit(hasher, Style.EMPTY);
      return hasher.hash;
   }

   private static long hashLiteralComponent(Component component, long hash) {
      hash = (hash ^ (long)component.getStyle().hashCode()) * 1099511628211L;
      if (!(component.getContents() instanceof PlainTextContents contents)) {
         return -7046029254386353131L;
      } else {
         String var8 = contents.text();

         for (int siblings = 0; siblings < var8.length(); siblings++) {
            hash = (hash ^ (long)var8.charAt(siblings)) * 1099511628211L;
         }

         List siblings = component.getSiblings();

         for (int siblingIndex = 0; siblingIndex < siblings.size(); siblingIndex++) {
            hash = hashLiteralComponent((Component)siblings.get(siblingIndex), hash);
            if (hash == -7046029254386353131L) {
               return -7046029254386353131L;
            }
         }

         return hash;
      }
   }

   public static Long2IntOpenHashMap createWidthMap() {
      Long2IntOpenHashMap widthMap = new Long2IntOpenHashMap();
      widthMap.defaultReturnValue(Integer.MIN_VALUE);
      return widthMap;
   }

   public static long mix(long hash, int value) {
      return (hash ^ (long)value & 4294967295L) * 1099511628211L;
   }

   public static long hashSequence(FormattedCharSequence sequence) {
      return hashSequenceWithFlags(sequence).hash;
   }

   private FontCacheKeys() {
   }

   public static final class SequenceHasher implements FormattedCharSink {
      public long hash = 1469598103934665603L;
      public boolean obfuscated;
      private Style lastStyle;
      private int lastStyleHash;
      private boolean hasLastStyle;
      private static final long HASH_SEED = 1469598103934665603L;
      private static final long CODEPOINT_HASH_PRIME = 1099511628211L;
      private static final long STYLE_HASH_PRIME = 1099511628211L;

      public boolean accept(int index, Style style, int codePoint) {
         int styleHash;
         if (this.hasLastStyle && style == this.lastStyle) {
            styleHash = this.lastStyleHash;
         } else {
            styleHash = style == null ? 0 : style.hashCode();
            if (style != null && style.isObfuscated()) {
               this.obfuscated = true;
            }

            this.lastStyle = style;
            this.lastStyleHash = styleHash;
            this.hasLastStyle = true;
         }

         long nextHash = (this.hash ^ (long)codePoint) * 1099511628211L;
         nextHash = (nextHash ^ (long)styleHash) * 1099511628211L;
         this.hash = nextHash;
         return true;
      }
   }

   static final class StyledTextHasher implements StyledContentConsumer<Object> {
      long hash = 1469598103934665603L;
      private Style lastStyle;
      private int lastStyleHash;
      private boolean hasLastStyle;
      private static final long HASH_SEED = 1469598103934665603L;
      private static final long STYLE_HASH_PRIME = 1099511628211L;
      private static final long CHARACTER_HASH_PRIME = 1099511628211L;

      public Optional<Object> accept(Style style, String text) {
         int styleHash;
         if (this.hasLastStyle && style == this.lastStyle) {
            styleHash = this.lastStyleHash;
         } else {
            styleHash = style == null ? 0 : style.hashCode();
            this.lastStyle = style;
            this.lastStyleHash = styleHash;
            this.hasLastStyle = true;
         }

         long nextHash = (this.hash ^ (long)styleHash) * 1099511628211L;

         for (int index = 0; index < text.length(); index++) {
            nextHash = (nextHash ^ (long)text.charAt(index)) * 1099511628211L;
         }

         this.hash = nextHash;
         return Optional.empty();
      }
   }
}
