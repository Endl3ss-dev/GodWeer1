package sg.ec;

import sg.ec.combat.*;
import sg.ec.movement.*;
import sg.ec.render.*;
import sg.ec.misc.*;
import sg.ec.autobuy.*;


import com.mojang.blaze3d.vertex.VertexConsumer;
import it.unimi.dsi.fastutil.ints.Int2FloatMap;
import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector4f;

public final class SdfFontRenderer implements MinecraftAccess {
   private final String name;
   private final AbstractTexture texture;
   private final FontMetadata.Atlas atlas;
   private final FontMetadata.Metrics metrics;
   private final GlyphTable<SdfGlyph> glyphs = new GlyphTable<>();
   private final GlyphTable<Int2FloatMap> kernings = new GlyphTable<>();
   private static final float НыГ = Float.MAX_VALUE;
   private static final float Ныт = -Float.MAX_VALUE;

   public float getWidth(String text, float size, float spacing, float advanceScale) {
      int var5 = -1;
      float sx = 0.0F;

      for (int sxx = 0; sxx < text.length(); sxx++) {
         int sxxx = text.charAt(sxx);
         if (sxxx == 167 && sxx + 1 < text.length()) {
            sxx++;
         } else {
            String sxxxx = FontGlyphAliases.getReplacement(sxxx);
            if (sxxxx != null) {
               for (int sxxxxx = 0; sxxxxx < sxxxx.length(); sxxxxx++) {
                  int sxxxxxx = sxxxx.charAt(sxxxxx);
                  SdfGlyph sxxxxxxx = this.glyphs.get(sxxxxxx);
                  if (sxxxxxxx != null) {
                     Int2FloatMap sxxxxxxxx = this.kernings.get(var5);
                     if (sxxxxxxxx != null) {
                        sx += sxxxxxxxx.getOrDefault(sxxxxxx, 0.0F) * size;
                     }

                     sx += sxxxxxxx.getAdvance(size) * advanceScale + spacing;
                     var5 = sxxxxxx;
                  }
               }
            } else {
               SdfGlyph sxxxxxx = this.glyphs.get(sxxx);
               if (sxxxxxx != null) {
                  Int2FloatMap sxxxxxxx = this.kernings.get(var5);
                  if (sxxxxxxx != null) {
                     sx += sxxxxxxx.getOrDefault(sxxx, 0.0F) * size;
                  }

                  sx += sxxxxxx.getAdvance(size) * advanceScale + spacing;
                  var5 = sxxx;
               }
            }
         }
      }

      return sx;
   }

   public void render(VertexConsumer vertices, String text, float size, float spacing, float extraAdvance, float x, float y, int color) {
      int var9 = -1;

      for (int var10 = 0; var10 < text.length(); var10++) {
         char var11 = text.charAt(var10);
         String var12 = FontGlyphAliases.getReplacement(var11);
         if (var12 != null) {
            int var18 = FontGlyphAliases.getColor(var11, color);

            for (int var19 = 0; var19 < var12.length(); var19++) {
               char var15 = var12.charAt(var19);
               SdfGlyph var16 = this.glyphs.get(var15);
               if (var16 != null) {
                  Int2FloatMap var17 = this.kernings.get(var9);
                  if (var17 != null) {
                     x += var17.getOrDefault(var15, 0.0F) * size;
                  }

                  x += var16.render(vertices, size, x, y, var18) + spacing + extraAdvance;
                  var9 = var15;
               }
            }
         } else {
            SdfGlyph var13 = this.glyphs.get(var11);
            if (var13 != null) {
               Int2FloatMap var14 = this.kernings.get(var9);
               if (var14 != null) {
                  x += var14.getOrDefault(var11, 0.0F) * size;
               }

               x += var13.render(vertices, size, x, y, color) + spacing + extraAdvance;
               var9 = var11;
            }
         }
      }
   }

   public String getName() {
      return this.name;
   }

   public Vector4f getGlyphUv(int codePoint) {
      SdfGlyph var2 = this.glyphs.get(codePoint);
      return var2 == null ? null : var2.getUv();
   }

   public void renderFaded(
      VertexConsumer vertices,
      String text,
      float size,
      float distanceRange,
      int samplerIndex,
      float spacing,
      float x,
      float y,
      int color,
      float fadeStart,
      float fadeEnd
   ) {
      int var12 = -1;

      for (int var13 = 0; var13 < text.length(); var13++) {
         char var14 = text.charAt(var13);
         String var15 = FontGlyphAliases.getReplacement(var14);
         if (var15 != null) {
            int var21 = FontGlyphAliases.getColor(var14, color);

            for (int var22 = 0; var22 < var15.length(); var22++) {
               char var18 = var15.charAt(var22);
               SdfGlyph var19 = this.glyphs.get(var18);
               if (var19 != null) {
                  Int2FloatMap var20 = this.kernings.get(var12);
                  if (var20 != null) {
                     x += var20.getOrDefault(var18, 0.0F) * size;
                  }

                  x += var19.renderFaded(vertices, size, distanceRange, samplerIndex, x, y, var21, fadeStart, fadeEnd) + spacing;
                  var12 = var18;
               }
            }
         } else {
            SdfGlyph var16 = this.glyphs.get(var14);
            if (var16 != null) {
               Int2FloatMap var17 = this.kernings.get(var12);
               if (var17 != null) {
                  x += var17.getOrDefault(var14, 0.0F) * size;
               }

               x += var16.renderFaded(vertices, size, distanceRange, samplerIndex, x, y, color, fadeStart, fadeEnd) + spacing;
               var12 = var14;
            }
         }
      }
   }

   public float getWidth(String text, float size, float spacing) {
      return this.getWidth(text, size, spacing, 1.0F);
   }

   public float getLineBoxHeight(float size) {
      return (this.metrics.getAscender() - this.metrics.getDescender()) * size;
   }

   public float getGlyphWidth(int codePoint, float size) {
      SdfGlyph var3 = this.glyphs.get(codePoint);
      return var3 == null ? 0.0F : var3.getWidth(size);
   }

   public void render(CustomVertexBuilder vertices, String text, float x, float y, float size, float spacing, float distanceRange, int color, int samplerIndex) {
      int var10 = -1;

      for (int var11 = 0; var11 < text.length(); var11++) {
         char var12 = text.charAt(var11);
         String var13 = FontGlyphAliases.getReplacement(var12);
         if (var13 != null) {
            int var19 = FontGlyphAliases.getColor(var12, color);

            for (int var20 = 0; var20 < var13.length(); var20++) {
               char var16 = var13.charAt(var20);
               SdfGlyph var17 = this.glyphs.get(var16);
               if (var17 != null) {
                  Int2FloatMap var18 = this.kernings.get(var10);
                  if (var18 != null) {
                     x += var18.getOrDefault(var16, 0.0F) * size;
                  }

                  x += var17.render(vertices, x, y, size, distanceRange, var19, samplerIndex) + spacing;
                  var10 = var16;
               }
            }
         } else {
            SdfGlyph var14 = this.glyphs.get(var12);
            if (var14 != null) {
               Int2FloatMap var15 = this.kernings.get(var10);
               if (var15 != null) {
                  x += var15.getOrDefault(var12, 0.0F) * size;
               }

               x += var14.render(vertices, x, y, size, distanceRange, color, samplerIndex) + spacing;
               var10 = var12;
            }
         }
      }
   }

   private SdfFontRenderer(
      String name,
      AbstractTexture texture,
      FontMetadata.Atlas atlas,
      FontMetadata.Metrics metrics,
      Map<Integer, SdfGlyph> glyphs,
      Map<Integer, Map<Integer, Float>> kernings
   ) {
      this.name = name;
      this.texture = texture;
      this.atlas = atlas;
      this.metrics = metrics;
      // Build once per font. Width, alignment and drawing can now look up a Cyrillic
      // glyph or kerning pair without boxing its code point on each visit.
      glyphs.forEach(this.glyphs::put);
      kernings.forEach((left, row) -> this.kernings.put(left, new Int2FloatOpenHashMap(row)));
   }

   public FontMetadata.Metrics getMetrics() {
      return this.metrics;
   }

   public AbstractTexture getTexture() {
      return this.texture;
   }

   public float getTextVerticalCenter(String text, float size) {
      float var3 = this.metrics.getBaselineOffset() * size;
      float var4 = Float.MAX_VALUE;
      float var5 = -Float.MAX_VALUE;

      for (int var6 = 0; var6 < text.length(); var6++) {
         SdfGlyph var7 = this.glyphs.get(text.charAt(var6));
         if (var7 != null && !(var7.getPlaneHeight() <= 0.0F)) {
            float var8 = var3 - var7.getPlaneTop() * size;
            var4 = Math.min(var4, var8);
            var5 = Math.max(var5, var8 + var7.getPlaneHeight() * size);
         }
      }

      return var4 > var5 ? var3 : (var4 + var5) / 2.0F;
   }

   public float getCapHeight(float size) {
      SdfGlyph var2 = this.glyphs.get(72);
      return (var2 != null ? var2.getPlaneTop() : this.metrics.getAscender()) * size;
   }

   public FontMetadata.Atlas getAtlas() {
      return this.atlas;
   }

   public float getVerticalCenter(float size) {
      return this.metrics.getBaselineOffset() * size - this.getCapHeight(size) / 2.0F;
   }

   public void render(VertexConsumer vertices, String text, float size, float distanceRange, int samplerIndex, float spacing, float x, float y, int color) {
      int var10 = -1;

      for (int var11 = 0; var11 < text.length(); var11++) {
         char var12 = text.charAt(var11);
         String var13 = FontGlyphAliases.getReplacement(var12);
         if (var13 != null) {
            int var19 = FontGlyphAliases.getColor(var12, color);

            for (int var20 = 0; var20 < var13.length(); var20++) {
               char var16 = var13.charAt(var20);
               SdfGlyph var17 = this.glyphs.get(var16);
               if (var17 != null) {
                  Int2FloatMap var18 = this.kernings.get(var10);
                  if (var18 != null) {
                     x += var18.getOrDefault(var16, 0.0F) * size;
                  }

                  x += var17.render(vertices, size, distanceRange, samplerIndex, x, y, var19) + spacing;
                  var10 = var16;
               }
            }
         } else {
            SdfGlyph var14 = this.glyphs.get(var12);
            if (var14 != null) {
               Int2FloatMap var15 = this.kernings.get(var10);
               if (var15 != null) {
                  x += var15.getOrDefault(var12, 0.0F) * size;
               }

               x += var14.render(vertices, size, distanceRange, samplerIndex, x, y, color) + spacing;
               var10 = var12;
            }
         }
      }
   }

   public static SdfFontRenderer.Builder builder() {
      return new SdfFontRenderer.Builder();
   }

   public static class Builder {
      private String name;
      private ResourceLocation metadataId;
      private ResourceLocation textureId;
      private static final String ИА = new String("?");
      private static final String Иг = new String("medium");
      private static final float ИЖ = -0.085F;

      public SdfFontRenderer.Builder texture(String textureName) {
         this.textureId = ResourceIdentifiers.font(textureName + ".png");
         return this;
      }

      private Builder() {
         this.name = ИА;
      }

      public SdfFontRenderer.Builder name(String name) {
         this.name = name;
         return this;
      }

      public SdfFontRenderer.Builder metadata(String metadataName) {
         this.metadataId = ResourceIdentifiers.font(metadataName + ".json");
         return this;
      }

      public SdfFontRenderer build() {
         FontMetadata var1 = ResourceText.readJson(this.metadataId, FontMetadata.class);
         AbstractTexture var2 = MinecraftAccess.MC.getTextureManager().getTexture(this.textureId);
         if (var1 == null) {
            throw new RuntimeException(
               "Failed to read font data file: " + this.metadataId.toString() + "; Are you sure this is json file? Try to check the correctness of its syntax."
            );
         } else {
            float var3 = var1.getAtlas().getWidth();
            float var4 = var1.getAtlas().getHeight();
            Map<Integer, SdfGlyph> var5 = var1.getGlyphs()
               .stream()
               .collect(Collectors.toMap(FontMetadata.Glyph::getUnicode, var2x -> new SdfGlyph(var2x, var3, var4)));
            Map<Integer, Map<Integer, Float>> var6 = new HashMap<>();
            if (var1.getKernings() != null) {
               var1.getKernings().forEach(var1x -> {
                  Map<Integer, Float> var2x = var6.computeIfAbsent(var1x.getLeftChar(), var0x -> new HashMap<>());
                  var2x.put(var1x.getRightChar(), var1x.getAdvance());
               });
            }

            if (Иг.equals(this.name)) {
               var6.computeIfAbsent(75, var0 -> new HashMap<>()).put(101, -0.085F);
            }

            return new SdfFontRenderer(this.name, var2, var1.getAtlas(), var1.getMetrics(), var5, var6);
         }
      }
   }
}
