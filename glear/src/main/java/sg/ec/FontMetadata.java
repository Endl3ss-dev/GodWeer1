package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.google.gson.annotations.SerializedName;
import java.util.List;

public final class FontMetadata {
   private FontMetadata.Atlas atlas;
   private FontMetadata.Metrics metrics;
   private List<FontMetadata.Glyph> glyphs;
   @SerializedName("kerning")
   private List<FontMetadata.Kerning> kernings;

   public List<FontMetadata.Kerning> getKernings() {
      return this.kernings;
   }

   public FontMetadata.Metrics getMetrics() {
      return this.metrics;
   }

   public List<FontMetadata.Glyph> getGlyphs() {
      return this.glyphs;
   }

   public FontMetadata.Atlas getAtlas() {
      return this.atlas;
   }

   public static final class Atlas {
      @SerializedName("distanceRange")
      private float range;
      private float width;
      private float height;

      public float getDistanceRange() {
         return this.range;
      }

      public float getWidth() {
         return this.width;
      }

      public float getHeight() {
         return this.height;
      }
   }

   public static final class Bounds {
      private float left;
      private float top;
      private float right;
      private float bottom;

      public float getTop() {
         return this.top;
      }

      public float getBottom() {
         return this.bottom;
      }

      public float getLeft() {
         return this.left;
      }

      public float getRight() {
         return this.right;
      }
   }

   public static final class Glyph {
      private int unicode;
      private float advance;
      private FontMetadata.Bounds planeBounds;
      private FontMetadata.Bounds atlasBounds;

      public float getAdvance() {
         return this.advance;
      }

      public int getUnicode() {
         return this.unicode;
      }

      public FontMetadata.Bounds getAtlasBounds() {
         return this.atlasBounds;
      }

      public FontMetadata.Bounds getPlaneBounds() {
         return this.planeBounds;
      }
   }

   public static final class Kerning {
      @SerializedName("unicode1")
      private int leftChar;
      @SerializedName("unicode2")
      private int rightChar;
      private float advance;

      public int getRightChar() {
         return this.rightChar;
      }

      public float getAdvance() {
         return this.advance;
      }

      public int getLeftChar() {
         return this.leftChar;
      }
   }

   public static final class Metrics {
      private float lineHeight;
      private float ascender;
      private float descender;

      public float getDescender() {
         return this.descender;
      }

      public float getAscender() {
         return this.ascender;
      }

      public float getLineHeight() {
         return this.lineHeight;
      }

      public float getBaselineOffset() {
         return this.lineHeight + this.descender;
      }
   }
}
